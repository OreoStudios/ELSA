from threading import Lock
import torch
from faster_whisper import WhisperModel
from silero_vad import load_silero_vad, get_speech_timestamps
from .pcm import decode_pcm, SAMPLE_RATE

class AudioPerception:
    def __init__(self, model_name: str = "base"):
        self.vad = load_silero_vad()
        self.asr = WhisperModel(model_name, device="cpu", compute_type="int8")
        self.lock = Lock()

    def transcribe(self, payload: bytes) -> dict:
        audio = decode_pcm(payload)
        with self.lock:
            regions = get_speech_timestamps(
                torch.from_numpy(audio), self.vad, sampling_rate=SAMPLE_RATE
            )
            if not regions:
                return {"speech": False, "text": "", "language": None}
            segments, info = self.asr.transcribe(
                audio, beam_size=1, vad_filter=True,
                condition_on_previous_text=False
            )
            text = " ".join(segment.text.strip() for segment in segments)
            return {"speech": True, "text": text, "language": info.language}
