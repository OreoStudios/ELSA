# Local inference
Use Ollama with a CPU-compatible quantized qwen3:4b model. Install Ollama and run ollama pull qwen3:4b before local inference. Set ELSA_OLLAMA_URL to the trusted local endpoint if necessary. No paid API is required.
The inference gateway is replaceable; cognition does not depend on Ollama directly. This initial synchronous text path is not a continuous cognitive loop. No tools, external actions, memory retrieval or public chat endpoint are enabled.
Real-model smoke tests, bounded concurrency, timeout verification and latency benchmarks remain pending.
