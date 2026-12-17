import os
from functools import lru_cache
from secrets import compare_digest
from fastapi import APIRouter, HTTPException, Header, Response
from pydantic import BaseModel, Field
from .voice import EmotionalVoice

router = APIRouter()

class VoiceRequest(BaseModel):
    text: str = Field(min_length=1, max_length=1000)
    speed: float = Field(default=1, ge=0.75, le=1.25)
    gain_db: float = Field(default=0, ge=-6, le=6)
    pause_ms: int = Field(default=120, ge=0, le=1000)

@lru_cache(maxsize=1)
def engine():
    return EmotionalVoice()

@router.post("/synthesize")
def synthesize(body: VoiceRequest, authorization: str = Header(default="")):
    token = os.getenv("ELSA_AUDIO_TOKEN")
    if not token or not compare_digest(authorization, "Bearer " + token):
        raise HTTPException(401, "Unauthorized")
    if not body.text.strip():
        raise HTTPException(400, "Invalid text")
    audio = engine().synthesize(body.text, body.speed, body.gain_db, body.pause_ms)
    return Response(content=audio, media_type="audio/wav")
