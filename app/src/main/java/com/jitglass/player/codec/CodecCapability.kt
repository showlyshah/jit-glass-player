package com.jitglass.player.codec

enum class SupportState {
    NOT_INTEGRATED,
    INTEGRATED_UNTESTED,
    TESTED_PLAYBACK,
    UNSUPPORTED_ON_DEVICE,
    RESTRICTED_BY_LICENCE
}

data class CodecCapability(
    val codec: String,
    val aliases: List<String> = emptyList(),
    val containers: List<String> = emptyList(),
    val decoder: String,
    val state: SupportState = SupportState.NOT_INTEGRATED,
    val notes: String = ""
)

/**
 * Registry entries describe targets, not promises. Update state only after
 * decoder integration and device/file playback tests.
 */
object CodecRegistry {
    val targets = listOf(
        CodecCapability("MP3", listOf("MPEG-1/2 Audio Layer III"), listOf("MP3", "MP4"), "Media3/native"),
        CodecCapability("AAC", listOf("AAC-LC", "HE-AAC", "HE-AACv2", "xHE-AAC", "AAC-LATM"), listOf("ADTS", "MP4", "MPEG-TS"), "Media3/native or FFmpeg"),
        CodecCapability("FLAC", containers = listOf("FLAC", "OGG", "MP4"), decoder = "Media3/native or FFmpeg"),
        CodecCapability("ALAC", containers = listOf("MP4", "CAF"), decoder = "FFmpeg"),
        CodecCapability("Vorbis", containers = listOf("OGG", "WebM"), decoder = "Media3/native or FFmpeg"),
        CodecCapability("Opus", containers = listOf("OGG", "WebM", "MP4"), decoder = "Media3/native or FFmpeg"),
        CodecCapability("PCM family", listOf("signed/unsigned integer", "float", "LE/BE variants"), listOf("WAV", "AIFF", "CAF", "AU"), "Media3/native or FFmpeg"),
        CodecCapability("DSD", listOf("DSF", "DFF"), listOf("DSF", "DFF", "SACD ISO"), "Specialist DSD decoder"),
        CodecCapability("MIDI", listOf("SMF", "KAR"), listOf("MIDI"), "MIDI synthesizer + SoundFont"),
        CodecCapability("Tracker modules", listOf("MOD", "XM", "IT", "S3M"), listOf("Module files"), "libopenmpt or equivalent"),
        CodecCapability("Game audio", listOf("NSF", "SPC", "VGM", "VGZ", "GBS"), listOf("Game music files"), "Specialist emulator decoders"),
        CodecCapability("Dolby/DTS", listOf("AC-3", "E-AC-3", "TrueHD", "DTS", "DTS-HD", "MLP"), listOf("MKA", "MKV", "MP4", "TS"), "Platform/licensed decoder or FFmpeg"),
        CodecCapability("Telephony", listOf("G.711 A-law/μ-law", "G.722", "G.723.1", "G.726", "G.729", "iLBC", "GSM-FR"), listOf("WAV", "AU", "3GP", "RTP captures"), "FFmpeg/specialist decoder"),
        CodecCapability("Legacy codecs", listOf("WMA", "Musepack", "Speex", "RealAudio", "ATRAC", "TwinVQ", "Shorten", "TTA", "WavPack", "APE", "TAK"), listOf("Codec-dependent"), "FFmpeg/specialist decoder")
    )
}
