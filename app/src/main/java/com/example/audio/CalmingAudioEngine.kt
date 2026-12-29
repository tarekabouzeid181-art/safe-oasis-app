package com.example.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import com.example.data.model.CalmingTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.sin
import kotlin.random.Random

class CalmingAudioEngine {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private var ambientJob: Job? = null
    private var chimeJob: Job? = null

    private val _isPlaying = MutableStateFlow(false)
    val isPlaying: StateFlow<Boolean> = _isPlaying.asStateFlow()

    private val _activeTrack = MutableStateFlow(CalmingTrack.OCEAN_WAVES)
    val activeTrack: StateFlow<CalmingTrack> = _activeTrack.asStateFlow()

    fun toggle(track: CalmingTrack) {
        if (_isPlaying.value && _activeTrack.value == track) {
            stop()
        } else {
            play(track)
        }
    }

    fun play(track: CalmingTrack) {
        stop()
        _activeTrack.value = track
        _isPlaying.value = true
        ambientJob = scope.launch {
            val sampleRate = 22050
            val bufferSamples = 2048
            val minBuf = AudioTrack.getMinBufferSize(
                sampleRate,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT
            ).coerceAtLeast(bufferSamples * 2)

            var trackPlayer: AudioTrack? = null
            try {
                trackPlayer = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setSampleRate(sampleRate)
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(minBuf)
                    .setTransferMode(AudioTrack.MODE_STREAM)
                    .build()

                trackPlayer.play()
                val pcm = ShortArray(bufferSamples)
                var sampleIndex = 0L
                var smoothNoise = 0.0
                var smoothNoise2 = 0.0
                val rng = Random(42)

                while (isActive) {
                    for (i in 0 until bufferSamples) {
                        val t = sampleIndex.toDouble() / sampleRate
                        val white = rng.nextDouble(-1.0, 1.0)
                        smoothNoise = smoothNoise * 0.96 + white * 0.04
                        smoothNoise2 = smoothNoise2 * 0.992 + white * 0.008

                        val signal = when (track) {
                            CalmingTrack.OCEAN_WAVES -> {
                                val swell = 0.35 + 0.65 * ((sin(2.0 * PI * 0.11 * t) + 1.0) * 0.5)
                                val surf = smoothNoise * swell * 0.55
                                val deepHum = sin(2.0 * PI * 110.0 * t) * 0.04 * swell
                                surf + deepHum
                            }
                            CalmingTrack.SOFT_RAIN -> {
                                val rainBed = smoothNoise * 0.35 + smoothNoise2 * 0.25
                                val dropPulse = if ((sampleIndex % 16500L) < 1200L) {
                                    val dt = (sampleIndex % 16500L) / 1200.0
                                    sin(2.0 * PI * 523.25 * t) * (1.0 - dt) * 0.08
                                } else 0.0
                                rainBed + dropPulse
                            }
                            CalmingTrack.FOREST_BREEZE -> {
                                val breeze = (sin(2.0 * PI * 0.16 * t) + 1.0) * 0.5
                                val wind = smoothNoise2 * (0.25 + 0.45 * breeze)
                                val pad1 = sin(2.0 * PI * 174.61 * t) * 0.06
                                val pad2 = sin(2.0 * PI * 261.63 * t) * 0.04
                                wind + pad1 + pad2
                            }
                        }
                        val clamped = (signal * 9000.0).coerceIn(-32000.0, 32000.0).toInt().toShort()
                        pcm[i] = clamped
                        sampleIndex++
                    }
                    trackPlayer.write(pcm, 0, pcm.size)
                }
            } catch (_: Exception) {
                // Gracefully no-op on environments without audio hardware
            } finally {
                try {
                    trackPlayer?.stop()
                    trackPlayer?.release()
                } catch (_: Exception) {
                }
            }
        }
    }

    fun playGentleChime(frequencyHz: Double = 440.0) {
        chimeJob?.cancel()
        chimeJob = scope.launch {
            val sampleRate = 22050
            val totalSamples = (sampleRate * 0.45).toInt()
            var player: AudioTrack? = null
            try {
                val pcm = ShortArray(totalSamples)
                for (i in 0 until totalSamples) {
                    val t = i.toDouble() / sampleRate
                    val env = kotlin.math.exp(-t * 6.5) * (1.0 - kotlin.math.exp(-t * 80.0))
                    val wave = sin(2.0 * PI * frequencyHz * t) * 0.7 +
                        sin(2.0 * PI * (frequencyHz * 1.5) * t) * 0.25
                    pcm[i] = (wave * env * 12000.0).coerceIn(-32000.0, 32000.0).toInt().toShort()
                }
                player = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setSampleRate(sampleRate)
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(pcm.size * 2)
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()
                player.write(pcm, 0, pcm.size)
                player.play()
                kotlinx.coroutines.delay(480)
            } catch (_: Exception) {
            } finally {
                try {
                    player?.stop()
                    player?.release()
                } catch (_: Exception) {
                }
            }
        }
    }

    fun stop() {
        ambientJob?.cancel()
        ambientJob = null
        _isPlaying.value = false
    }

    fun release() {
        stop()
        chimeJob?.cancel()
    }
}
