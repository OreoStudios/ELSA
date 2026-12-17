import numpy as np

SAMPLE_RATE = 16000
MAX_BYTES = SAMPLE_RATE * 2 * 30

def decode_pcm(payload: bytes) -> np.ndarray:
    if not payload or len(payload) > MAX_BYTES or len(payload) % 2:
        raise ValueError("Invalid PCM payload")
    return np.frombuffer(payload, dtype="<i2").astype(np.float32) / 32768.0
