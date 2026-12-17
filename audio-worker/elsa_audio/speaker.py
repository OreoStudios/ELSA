from threading import Lock
import torch
from speechbrain.inference.speaker import EncoderClassifier
from .pcm import decode_pcm, SAMPLE_RATE

class SpeakerEncoder:
    def __init__(self):
        self.model = EncoderClassifier.from_hparams(
            source="speechbrain/spkrec-ecapa-voxceleb",
            run_opts={"device": "cpu"}
        )
        self.lock = Lock()

    def encode(self, payload: bytes) -> list[float]:
        samples = decode_pcm(payload)
        if len(samples) < 3 * SAMPLE_RATE:
            raise ValueError("At least three seconds of speech required")
        with self.lock, torch.inference_mode():
            vector = self.model.encode_batch(torch.from_numpy(samples).unsqueeze(0))
        vector = vector.flatten()
        if vector.numel() != 192 or not torch.isfinite(vector).all():
            raise ValueError("Invalid speaker embedding")
        return torch.nn.functional.normalize(vector, dim=0).tolist()
