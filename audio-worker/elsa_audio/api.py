import os
from functools import lru_cache
from secrets import compare_digest
from fastapi import FastAPI, HTTPException, Request
from starlette.concurrency import run_in_threadpool
from .pcm import MAX_BYTES
from .perception import AudioPerception

from .voice_api import router as voice_router

app = FastAPI(docs_url=None, redoc_url=None, openapi_url=None)
app.include_router(voice_router)

@lru_cache(maxsize=1)
def engine():
    return AudioPerception(os.getenv("ELSA_WHISPER_MODEL", "base"))

@app.get("/health")
def health():
    return {"status": "alive"}

@app.post("/transcribe")
async def transcribe(request: Request):
    token = os.getenv("ELSA_AUDIO_TOKEN")
    supplied = request.headers.get("authorization", "")
    if not token or not compare_digest(supplied, "Bearer " + token):
        raise HTTPException(401, "Unauthorized")
    if request.headers.get("content-type") != "application/octet-stream":
        raise HTTPException(415, "Expected raw PCM")
    payload = bytearray()
    async for chunk in request.stream():
        if len(payload) + len(chunk) > MAX_BYTES:
            raise HTTPException(413, "Audio too large")
        payload.extend(chunk)
    if not payload or len(payload) % 2:
        raise HTTPException(400, "Invalid PCM")
    def process():
        return engine().transcribe(bytes(payload))
    return await run_in_threadpool(process)
