package fr.oreostudios.elsa.mobile

import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaRecorder

class LocalCapture : AutoCloseable {
    private var recorder: AudioRecord? = null
    @Volatile private var running = false
    private var worker: Thread? = null

    fun start() {
        val size = AudioRecord.getMinBufferSize(16000,
            AudioFormat.CHANNEL_IN_MONO, AudioFormat.ENCODING_PCM_16BIT)
        require(size > 0)
        val audio = try {
            AudioRecord(MediaRecorder.AudioSource.VOICE_RECOGNITION,
                16000, AudioFormat.CHANNEL_IN_MONO,
                AudioFormat.ENCODING_PCM_16BIT, size * 2)
        } catch (e: SecurityException) {
            throw IllegalStateException("Microphone permission denied", e)
        }
        recorder = audio
        try {
            check(audio.state == AudioRecord.STATE_INITIALIZED)
            audio.startRecording()
            check(audio.recordingState == AudioRecord.RECORDSTATE_RECORDING)
            running = true
            worker = Thread {
                val buffer = ByteArray(size)
                while (running) {
                    val count = audio.read(buffer, 0, buffer.size)
                    buffer.fill(0)
                    if (count < 0) break
                }
                running = false
            }.also { it.start() }
        } catch (e: Exception) {
            close()
            throw e
        }
    }

    override fun close() {
        running = false
        recorder?.let { runCatching { it.stop() } }
        worker?.join(500)
        recorder?.release()
        recorder = null
        worker = null
    }
}
