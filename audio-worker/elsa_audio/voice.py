import io
import wave
from threading import Lock
import numpy as np
from kokoro import KPipeline

class EmotionalVoice:
    def __init__(self):
        self.pipeline = KPipeline(lang_code="f", device="cpu")
        self.lock = Lock()

    def synthesize(self, text: str, speed: float, gain_db: float,
                   pause_ms: int) -> bytes:
        if not text.strip() or len(text) > 1000:
            raise ValueError("Invalid text")
        if not 0.75 <= speed <= 1.25 or not -6 <= gain_db <= 6:
            raise ValueError("Invalid prosody")
        if not 0 <= pause_ms <= 1000:
            raise ValueError("Invalid pause")
        chunks = []
        with self.lock:
            for _, _, audio in self.pipeline(text, voice="ff_siwis", speed=speed):
                chunks.append(np.asarray(audio, dtype=np.float32))
        if not chunks:
            raise ValueError("No audio generated")
        silence = np.zeros(24 * pause_ms, dtype=np.float32)
        parts = []
        for index, chunk in enumerate(chunks):
            if index:
                parts.append(silence)
            parts.append(chunk)
        samples = np.concatenate(parts) * (10 ** (gain_db / 20))
        pcm = (np.clip(samples, -1, 1) * 32767).astype("<i2")
        output = io.BytesIO()
        with wave.open(output, "wb") as wav:
            wav.setnchannels(1)
            wav.setsampwidth(2)
            wav.setframerate(24000)
            wav.writeframes(pcm.tobytes())
        return output.getvalue()
