import pytest
from elsa_audio.pcm import decode_pcm, MAX_BYTES

def test_pcm_normalization():
    assert decode_pcm(b"\x00\x80\x00\x00").tolist() == [-1.0, 0.0]

@pytest.mark.parametrize("payload", [b"", b"x", b"\x00" * (MAX_BYTES + 2)])
def test_invalid_pcm(payload):
    with pytest.raises(ValueError):
        decode_pcm(payload)
