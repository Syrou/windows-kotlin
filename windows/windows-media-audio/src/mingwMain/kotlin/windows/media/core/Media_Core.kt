@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.core

import kotlinx.cinterop.*
import windows.runtime.*

object AudioDecoderDegradation {
    const val None: Int = 0
    const val DownmixTo2Channels: Int = 1
    const val DownmixTo6Channels: Int = 2
    const val DownmixTo8Channels: Int = 3
}

object AudioDecoderDegradationReason {
    const val None: Int = 0
    const val LicensingRequirement: Int = 1
    const val SpatialAudioNotSupported: Int = 2
}

private fun abiIAudioStreamDescriptor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamDescriptor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamDescriptor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamDescriptor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamDescriptor_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamDescriptor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_UInt32: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)

private fun abiIReference_1_6_13134(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_UInt32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIReference_1_6_13134(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)
    }
}

private fun abiIAudioStreamDescriptor2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioStreamDescriptor2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioStreamDescriptor2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioStreamDescriptor2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamDescriptor2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamDescriptor2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioStreamDescriptor3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioStreamDescriptorFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class AudioStreamDescriptor(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(encodingProperties: windows.media.mediaproperties.AudioEncodingProperties?) : this(newAudioStreamDescriptor0(encodingProperties))
    val encodingProperties: windows.media.mediaproperties.AudioEncodingProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioStreamDescriptor_6(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.AudioEncodingProperties(it) }
    }
    val isSelected: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaStreamDescriptor_6(query(this@AudioStreamDescriptor.ptr, guidOf(0x80f16e6eu, 0x92f7u, 0x451eu, 0x97d2afd80742da70uL)), out.ptr))
        out.value.toInt() != 0
    }
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamDescriptor_8(query(this@AudioStreamDescriptor.ptr, guidOf(0x80f16e6eu, 0x92f7u, 0x451eu, 0x97d2afd80742da70uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaStreamDescriptor_7(query(this@AudioStreamDescriptor.ptr, guidOf(0x80f16e6eu, 0x92f7u, 0x451eu, 0x97d2afd80742da70uL)), h0))
        }
    var language: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamDescriptor_10(query(this@AudioStreamDescriptor.ptr, guidOf(0x80f16e6eu, 0x92f7u, 0x451eu, 0x97d2afd80742da70uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaStreamDescriptor_9(query(this@AudioStreamDescriptor.ptr, guidOf(0x80f16e6eu, 0x92f7u, 0x451eu, 0x97d2afd80742da70uL)), h0))
        }
    var leadingEncoderPadding: windows.media.core.IReference_UInt32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioStreamDescriptor2_7(query(this@AudioStreamDescriptor.ptr, guidOf(0x2e68f1f6u, 0xa448u, 0x497bu, 0x884085082665acf9uL)), out.ptr))
        out.value?.let { windows.media.core.IReference_UInt32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)) }
            checkHresult(abiIAudioStreamDescriptor2_6(query(this@AudioStreamDescriptor.ptr, guidOf(0x2e68f1f6u, 0xa448u, 0x497bu, 0x884085082665acf9uL)), q0))
        }
    var trailingEncoderPadding: windows.media.core.IReference_UInt32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioStreamDescriptor2_9(query(this@AudioStreamDescriptor.ptr, guidOf(0x2e68f1f6u, 0xa448u, 0x497bu, 0x884085082665acf9uL)), out.ptr))
        out.value?.let { windows.media.core.IReference_UInt32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)) }
            checkHresult(abiIAudioStreamDescriptor2_8(query(this@AudioStreamDescriptor.ptr, guidOf(0x2e68f1f6u, 0xa448u, 0x497bu, 0x884085082665acf9uL)), q0))
        }
    var label: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamDescriptor2_7(query(this@AudioStreamDescriptor.ptr, guidOf(0x5073010fu, 0xe8b2u, 0x4071u, 0xb00bebf337a76b58uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaStreamDescriptor2_6(query(this@AudioStreamDescriptor.ptr, guidOf(0x5073010fu, 0xe8b2u, 0x4071u, 0xb00bebf337a76b58uL)), h0))
        }
    fun copy(): windows.media.core.AudioStreamDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioStreamDescriptor3_6(query(this@AudioStreamDescriptor.ptr, guidOf(0x4d220da1u, 0x8e83u, 0x44efu, 0x89732f63e993f36buL)), out.ptr))
        out.value?.let { windows.media.core.AudioStreamDescriptor(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e3692e4u, 0x4027u, 0x4847u, 0xa70bdf1d9a2a7b04uL)
    }
}

private fun newAudioStreamDescriptor0(encodingProperties: windows.media.mediaproperties.AudioEncodingProperties?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIAudioStreamDescriptorFactory_6(factory("Windows.Media.Core.AudioStreamDescriptor", guidOf(0x4a86ce9eu, 0x4cb1u, 0x4380u, 0x8e0c83504b7f5bf3uL)), encodingProperties?.ptr, out.ptr))
    out.value!!
}

private fun abiIMediaTrack_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaTrack_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaTrack_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaTrack_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaTrack_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioTrack_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioTrack_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioTrack_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioTrack_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AudioTrack(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaTrack_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val language: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaTrack_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val trackKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaTrack_8(ptr, out.ptr))
        out.value
    }
    var label: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaTrack_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaTrack_9(ptr, h0))
        }
    fun onOpenFailed(handler: (windows.media.core.AudioTrack?, windows.media.core.AudioTrackOpenFailedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@AudioTrack.ptr, guidOf(0xf23b6e77u, 0x3ef7u, 0x40deu, 0xb943068b1321701duL)), 6, 7, delegate2(guidOf(0xb5b7e554u, 0x2476u, 0x5667u, 0x9c9a1c7a7d09ace2uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.AudioTrack(it) }
            val p1 = lent(a1) { windows.media.core.AudioTrackOpenFailedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun getEncodingProperties(): windows.media.mediaproperties.AudioEncodingProperties? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioTrack_8(query(this@AudioTrack.ptr, guidOf(0xf23b6e77u, 0x3ef7u, 0x40deu, 0xb943068b1321701duL)), out.ptr))
        out.value?.let { windows.media.mediaproperties.AudioEncodingProperties(it) }
    }
    val playbackItem: windows.media.playback.MediaPlaybackItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioTrack_9(query(this@AudioTrack.ptr, guidOf(0xf23b6e77u, 0x3ef7u, 0x40deu, 0xb943068b1321701duL)), out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackItem(it) }
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioTrack_10(query(this@AudioTrack.ptr, guidOf(0xf23b6e77u, 0x3ef7u, 0x40deu, 0xb943068b1321701duL)), out.ptr))
        takeHstring(out.value)
    }
    val supportInfo: windows.media.core.AudioTrackSupportInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioTrack_11(query(this@AudioTrack.ptr, guidOf(0xf23b6e77u, 0x3ef7u, 0x40deu, 0xb943068b1321701duL)), out.ptr))
        out.value?.let { windows.media.core.AudioTrackSupportInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e1fafcu, 0xc931u, 0x491au, 0xb46bc10ee8c256b7uL)
    }
}

private fun abiIAudioTrackOpenFailedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AudioTrackOpenFailedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAudioTrackOpenFailedEventArgs_6(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeeddb9b9u, 0xbb7cu, 0x4112u, 0xbf769384676f824buL)
    }
}

private fun abiIAudioTrackSupportInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioTrackSupportInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioTrackSupportInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioTrackSupportInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AudioTrackSupportInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val decoderStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAudioTrackSupportInfo_6(ptr, out.ptr))
        out.value
    }
    val degradation: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAudioTrackSupportInfo_7(ptr, out.ptr))
        out.value
    }
    val degradationReason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAudioTrackSupportInfo_8(ptr, out.ptr))
        out.value
    }
    val mediaSourceStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAudioTrackSupportInfo_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x178beff7u, 0xcc39u, 0x44a6u, 0xb9514a5653f073fauL)
    }
}

private fun abiIChapterCue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChapterCue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCue_6(self: COpaquePointer?, a0: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMediaCue_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCue_8(self: COpaquePointer?, a0: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMediaCue_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCue_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ChapterCue(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Core.ChapterCue"))
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChapterCue_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIChapterCue_6(ptr, h0))
        }
    var startTime: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaCue_7(query(this@ChapterCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMediaCue_6(query(this@ChapterCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), byValue(s0, 8L)))
        }
    var duration: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaCue_9(query(this@ChapterCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMediaCue_8(query(this@ChapterCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), byValue(s0, 8L)))
        }
    var id: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCue_11(query(this@ChapterCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaCue_10(query(this@ChapterCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72a98001u, 0xd38au, 0x4c0au, 0x8fa675cddaf4664cuL)
    }
}

object CodecCategory {
    const val Encoder: Int = 0
    const val Decoder: Int = 1
}

private fun abiICodecInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_13167(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_13168(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_13167(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13168(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiICodecInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CodecInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICodecInfo_6(ptr, out.ptr))
        out.value
    }
    val category: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICodecInfo_7(ptr, out.ptr))
        out.value
    }
    val subtypes: windows.media.core.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICodecInfo_8(ptr, out.ptr))
        out.value?.let { windows.media.core.IVectorView_String(it) }
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICodecInfo_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isTrusted: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICodecInfo_10(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51e89f85u, 0xea97u, 0x499cu, 0x86ac4ce5e73f3a42uL)
    }
}

object CodecKind {
    const val Audio: Int = 0
    const val Video: Int = 1
}

val IID_IAsyncOperation_IVectorView_CodecInfo: CValue<GUID> get() = guidOf(0xc1c59efcu, 0x71dfu, 0x5534u, 0xb03fe18a8fbe78bbuL)

private fun abiICodecQuery_6(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

class IVectorView_CodecInfo(ptr: COpaquePointer) : ComVector<windows.media.core.CodecInfo?>(ptr) {
    override operator fun get(index: UInt): windows.media.core.CodecInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_13167(ptr, index, out.ptr))
        out.value?.let { windows.media.core.CodecInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13168(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1fd24a93u, 0xc3dau, 0x513du, 0xb2160c4c7f412b88uL)
    }
}

class CodecQuery(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Core.CodecQuery"))
    suspend fun findAllAsync(kind: Int, category: Int, subType: String): windows.media.core.IVectorView_CodecInfo? {
        val operation = memScoped {
            val h2 = hstringOf(subType)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecQuery_6(ptr, kind, category, h2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x58bf2d7cu, 0xae9bu, 0x5f1bu, 0x8b665ff1bbb1029auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.core.IVectorView_CodecInfo(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x222a953au, 0xaf61u, 0x4e04u, 0x808aa4634e2f3ac4uL)
    }
}

private fun abiICodecSubtypesStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_54(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICodecSubtypesStatics_56(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CodecSubtypes(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val videoFormatAv1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics2_6(factory("Windows.Media.Core.CodecSubtypes", guidOf(0x363b0930u, 0xde26u, 0x582eu, 0x8014f546d0753887uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatDV25: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_6(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatDV50: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_7(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatDvc: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_8(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatDvh1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_9(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatDvhD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_10(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatDvsd: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_11(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatDvsl: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_12(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatH263: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_13(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatH264: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_14(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatH265: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_15(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatH264ES: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_16(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatHevc: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_17(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatHevcES: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_18(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatM4S2: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_19(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatMjpg: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_20(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatMP43: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_21(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatMP4S: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_22(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatMP4V: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_23(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatMpeg2: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_24(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatVP80: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_25(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatVP90: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_26(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatMpg1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_27(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatMss1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_28(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatMss2: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_29(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatWmv1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_30(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatWmv2: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_31(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatWmv3: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_32(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormatWvc1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_33(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val videoFormat420O: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_34(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val audioFormatAac: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_35(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val audioFormatAdts: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_36(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val audioFormatAlac: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_37(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val audioFormatAmrNB: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_38(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val audioFormatAmrWB: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_39(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val audioFormatAmrWP: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_40(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val audioFormatDolbyAC3: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_41(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val audioFormatDolbyAC3Spdif: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_42(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val audioFormatDolbyDDPlus: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_43(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val audioFormatDrm: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_44(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val audioFormatDts: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_45(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val audioFormatFlac: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_46(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val audioFormatFloat: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_47(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val audioFormatMP3: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_48(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val audioFormatMPeg: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_49(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val audioFormatMsp1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_50(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val audioFormatOpus: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_51(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val audioFormatPcm: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_52(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val audioFormatWmaSpdif: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_53(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val audioFormatWMAudioLossless: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_54(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val audioFormatWMAudioV8: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_55(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val audioFormatWMAudioV9: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICodecSubtypesStatics_56(factory("Windows.Media.Core.CodecSubtypes", guidOf(0xa66ac4f2u, 0x888bu, 0x4224u, 0x8cf62a8d4eb02382uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIDataCue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCue2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DataCue(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Core.DataCue"))
    var data: windows.storage.streams.IBuffer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataCue_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiIDataCue_6(ptr, q0))
        }
    var startTime: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaCue_7(query(this@DataCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMediaCue_6(query(this@DataCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), byValue(s0, 8L)))
        }
    var duration: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaCue_9(query(this@DataCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMediaCue_8(query(this@DataCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), byValue(s0, 8L)))
        }
    var id: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCue_11(query(this@DataCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaCue_10(query(this@DataCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), h0))
        }
    val properties: windows.foundation.collections.PropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataCue2_6(query(this@DataCue.ptr, guidOf(0xbc561b15u, 0x95f2u, 0x49e8u, 0x96f18dd5dac68d93uL)), out.ptr))
        out.value?.let { windows.foundation.collections.PropertySet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c7f676du, 0x1fbcu, 0x4e2du, 0x9a87ee38bd1dc637uL)
    }
}

private fun abiIFaceDetectedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FaceDetectedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val resultFrame: windows.media.core.FaceDetectionEffectFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFaceDetectedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.core.FaceDetectionEffectFrame(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19918426u, 0xc65bu, 0x46bau, 0x85f813880576c90auL)
    }
}

private fun abiIFaceDetectionEffect_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaceDetectionEffect_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFaceDetectionEffect_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaceDetectionEffect_8(self: COpaquePointer?, a0: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMediaExtension_6_13233(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FaceDetectionEffect(ptr: COpaquePointer) : Inspectable(ptr) {
    var enabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFaceDetectionEffect_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIFaceDetectionEffect_6(ptr, (if (value) 1 else 0).toUByte()))
        }
    var desiredDetectionInterval: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIFaceDetectionEffect_9(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIFaceDetectionEffect_8(ptr, byValue(s0, 8L)))
        }
    fun onFaceDetected(handler: (windows.media.core.FaceDetectionEffect?, windows.media.core.FaceDetectedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x1f0d7a6u, 0xf9bdu, 0x5bc1u, 0xaaa9dff396f72f87uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.FaceDetectionEffect(it) }
            val p1 = lent(a1) { windows.media.core.FaceDetectedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun setProperties(configuration: Inspectable?): Unit = memScoped {
        val q0 = configuration?.let { query(it.ptr, guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)) }
        checkHresult(abiIMediaExtension_6_13233(query(this@FaceDetectionEffect.ptr, guidOf(0x7915118u, 0x45dfu, 0x442bu, 0x8a3ff7826a6370abuL)), q0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae15ebd2u, 0x542u, 0x42a9u, 0xbc90f283a29f46c1uL)
    }
}

private fun abiIVideoEffectDefinition_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoEffectDefinition_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaceDetectionEffectDefinition_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaceDetectionEffectDefinition_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFaceDetectionEffectDefinition_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaceDetectionEffectDefinition_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class FaceDetectionEffectDefinition(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Core.FaceDetectionEffectDefinition"))
    val activatableClassId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoEffectDefinition_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoEffectDefinition_7(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }
    var detectionMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFaceDetectionEffectDefinition_7(query(this@FaceDetectionEffectDefinition.ptr, guidOf(0x43dca081u, 0xb848u, 0x4f33u, 0xb7021fd2624fb016uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFaceDetectionEffectDefinition_6(query(this@FaceDetectionEffectDefinition.ptr, guidOf(0x43dca081u, 0xb848u, 0x4f33u, 0xb7021fd2624fb016uL)), value))
        }
    var synchronousDetectionEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFaceDetectionEffectDefinition_9(query(this@FaceDetectionEffectDefinition.ptr, guidOf(0x43dca081u, 0xb848u, 0x4f33u, 0xb7021fd2624fb016uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIFaceDetectionEffectDefinition_8(query(this@FaceDetectionEffectDefinition.ptr, guidOf(0x43dca081u, 0xb848u, 0x4f33u, 0xb7021fd2624fb016uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39f38cf0u, 0x8d0fu, 0x4f3eu, 0x84fc2d46a5297943uL)
    }
}

val IID_IVectorView_DetectedFace: CValue<GUID> get() = guidOf(0x39ef4411u, 0x618u, 0x5b8du, 0x8ea281c637f823f8uL)

class IVectorView_DetectedFace(ptr: COpaquePointer) : ComVector<windows.media.faceanalysis.DetectedFace?>(ptr) {
    override operator fun get(index: UInt): windows.media.faceanalysis.DetectedFace? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_13167(ptr, index, out.ptr))
        out.value?.let { windows.media.faceanalysis.DetectedFace(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13168(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39ef4411u, 0x618u, 0x5b8du, 0x8ea281c637f823f8uL)
    }
}

private fun abiIFaceDetectionEffectFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrame_6_13241(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrame_7_13242(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_TimeSpan: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)

class IReference_TimeSpan(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_13134(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)
    }
}

private fun abiIMediaFrame_9_13243(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrame_8_13244(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrame_11_13245(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrame_10_13246(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrame_13_13247(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrame_12_13248(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrame_15_13249(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrame_14_13250(self: COpaquePointer?, a0: UByte): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaFrame_16_13251(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_13252(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class FaceDetectionEffectFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    val detectedFaces: windows.media.core.IVectorView_DetectedFace? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFaceDetectionEffectFrame_6(ptr, out.ptr))
        out.value?.let { windows.media.core.IVectorView_DetectedFace(it) }
    }
    val type: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrame_6_13241(query(this@FaceDetectionEffectFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        takeHstring(out.value)
    }
    val isReadOnly: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaFrame_7_13242(query(this@FaceDetectionEffectFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        out.value.toInt() != 0
    }
    var relativeTime: windows.media.core.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrame_9_13243(query(this@FaceDetectionEffectFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        out.value?.let { windows.media.core.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIMediaFrame_8_13244(query(this@FaceDetectionEffectFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), q0))
        }
    var systemRelativeTime: windows.media.core.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrame_11_13245(query(this@FaceDetectionEffectFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        out.value?.let { windows.media.core.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIMediaFrame_10_13246(query(this@FaceDetectionEffectFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), q0))
        }
    var duration: windows.media.core.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrame_13_13247(query(this@FaceDetectionEffectFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        out.value?.let { windows.media.core.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIMediaFrame_12_13248(query(this@FaceDetectionEffectFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), q0))
        }
    var isDiscontinuous: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaFrame_15_13249(query(this@FaceDetectionEffectFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaFrame_14_13250(query(this@FaceDetectionEffectFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), (if (value) 1 else 0).toUByte()))
        }
    val extendedProperties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrame_16_13251(query(this@FaceDetectionEffectFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_13252(query(this@FaceDetectionEffectFrame.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ab08993u, 0x5dc8u, 0x447bu, 0xa2475270bd802eceuL)
    }
}

object FaceDetectionMode {
    const val HighPerformance: Int = 0
    const val Balanced: Int = 1
    const val HighQuality: Int = 2
}

private fun abiIHighDynamicRangeControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHighDynamicRangeControl_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class HighDynamicRangeControl(ptr: COpaquePointer) : Inspectable(ptr) {
    var enabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHighDynamicRangeControl_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIHighDynamicRangeControl_6(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55f1a7aeu, 0xd957u, 0x4dc9u, 0x9d1c8553a82a7d99uL)
    }
}

private fun abiIHighDynamicRangeOutput_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_FrameController: CValue<GUID> get() = guidOf(0xfcd6a2a3u, 0xb6ffu, 0x5572u, 0x912b99ebaf95165duL)

class IVectorView_FrameController(ptr: COpaquePointer) : ComVector<windows.media.devices.core.FrameController?>(ptr) {
    override operator fun get(index: UInt): windows.media.devices.core.FrameController? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_13167(ptr, index, out.ptr))
        out.value?.let { windows.media.devices.core.FrameController(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13168(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcd6a2a3u, 0xb6ffu, 0x5572u, 0x912b99ebaf95165duL)
    }
}

private fun abiIHighDynamicRangeOutput_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HighDynamicRangeOutput(ptr: COpaquePointer) : Inspectable(ptr) {
    val certainty: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIHighDynamicRangeOutput_6(ptr, out.ptr))
        out.value
    }
    val frameControllers: windows.media.core.IVectorView_FrameController? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHighDynamicRangeOutput_7(ptr, out.ptr))
        out.value?.let { windows.media.core.IVectorView_FrameController(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf57806bu, 0x253bu, 0x4119u, 0xbb403a90e51384f7uL)
    }
}

class IMediaCue(ptr: COpaquePointer) : Inspectable(ptr) {
    var startTime: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaCue_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMediaCue_6(ptr, byValue(s0, 8L)))
        }
    var duration: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaCue_9(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMediaCue_8(ptr, byValue(s0, 8L)))
        }
    var id: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCue_11(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaCue_10(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)
    }
}

class IMediaSource(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7bfb599u, 0xa09du, 0x4c21u, 0xbcdf20af4f86b3d9uL)
    }
}

class IMediaStreamDescriptor(ptr: COpaquePointer) : Inspectable(ptr) {
    val isSelected: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaStreamDescriptor_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamDescriptor_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaStreamDescriptor_7(ptr, h0))
        }
    var language: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamDescriptor_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaStreamDescriptor_9(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80f16e6eu, 0x92f7u, 0x451eu, 0x97d2afd80742da70uL)
    }
}

class IMediaStreamDescriptor2(ptr: COpaquePointer) : Inspectable(ptr) {
    var label: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamDescriptor2_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaStreamDescriptor2_6(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5073010fu, 0xe8b2u, 0x4071u, 0xb00bebf337a76b58uL)
    }
}

class IMediaTrack(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaTrack_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val language: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaTrack_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val trackKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaTrack_8(ptr, out.ptr))
        out.value
    }
    var label: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaTrack_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaTrack_9(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e1fafcu, 0xc931u, 0x491au, 0xb46bc10ee8c256b7uL)
    }
}

private fun abiISingleSelectMediaTrackList_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISingleSelectMediaTrackList_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class ISingleSelectMediaTrackList(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onSelectedIndexChanged(handler: (windows.media.core.ISingleSelectMediaTrackList?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x21eb6e39u, 0x728au, 0x56a9u, 0x8dce062ba4c81bf5uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.ISingleSelectMediaTrackList(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var selectedIndex: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISingleSelectMediaTrackList_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISingleSelectMediaTrackList_8(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77206f1fu, 0xc34fu, 0x494fu, 0x80772bad9ff4ecf1uL)
    }
}

val IID_IVectorView_TimedMetadataTrack: CValue<GUID> get() = guidOf(0x313ae7au, 0x2803u, 0x5d45u, 0xb5a1a0fc5cd55e7cuL)

class IVectorView_TimedMetadataTrack(ptr: COpaquePointer) : ComVector<windows.media.core.TimedMetadataTrack?>(ptr) {
    override operator fun get(index: UInt): windows.media.core.TimedMetadataTrack? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_13167(ptr, index, out.ptr))
        out.value?.let { windows.media.core.TimedMetadataTrack(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13168(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x313ae7au, 0x2803u, 0x5d45u, 0xb5a1a0fc5cd55e7cuL)
    }
}

private fun abiITimedMetadataTrackProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ITimedMetadataTrackProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val timedMetadataTracks: windows.media.core.IVectorView_TimedMetadataTrack? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimedMetadataTrackProvider_6(ptr, out.ptr))
        out.value?.let { windows.media.core.IVectorView_TimedMetadataTrack(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b7f2024u, 0xf74eu, 0x4adeu, 0x93c5219da05b6856uL)
    }
}

private fun abiIImageCue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class TimedTextPoint(val x: Double, val y: Double, val unit: Int) {
    fun write(memory: COpaquePointer) {
        fieldAt<DoubleVar>(memory, 0L).value = x
        fieldAt<DoubleVar>(memory, 8L).value = y
        fieldAt<IntVar>(memory, 16L).value = unit
    }

    companion object {
        fun read(memory: COpaquePointer): TimedTextPoint = TimedTextPoint(fieldAt<DoubleVar>(memory, 0L).value, fieldAt<DoubleVar>(memory, 8L).value, fieldAt<IntVar>(memory, 16L).value)
    }
}

private fun abiIImageCue_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIImageCue_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class TimedTextSize(val height: Double, val width: Double, val unit: Int) {
    fun write(memory: COpaquePointer) {
        fieldAt<DoubleVar>(memory, 0L).value = height
        fieldAt<DoubleVar>(memory, 8L).value = width
        fieldAt<IntVar>(memory, 16L).value = unit
    }

    companion object {
        fun read(memory: COpaquePointer): TimedTextSize = TimedTextSize(fieldAt<DoubleVar>(memory, 0L).value, fieldAt<DoubleVar>(memory, 8L).value, fieldAt<IntVar>(memory, 16L).value)
    }
}

private fun abiIImageCue_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIImageCue_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageCue_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ImageCue(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Core.ImageCue"))
    var position: windows.media.core.TimedTextPoint
        get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIImageCue_6(ptr, out))
        windows.media.core.TimedTextPoint.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(3)
            value.write(s0)
            checkHresult(abiIImageCue_7(ptr, byValue(s0, 24L)))
        }
    var extent: windows.media.core.TimedTextSize
        get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIImageCue_8(ptr, out))
        windows.media.core.TimedTextSize.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(3)
            value.write(s0)
            checkHresult(abiIImageCue_9(ptr, byValue(s0, 24L)))
        }
    var softwareBitmap: windows.graphics.imaging.SoftwareBitmap?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIImageCue_11(ptr, out.ptr))
        out.value?.let { windows.graphics.imaging.SoftwareBitmap(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIImageCue_10(ptr, value?.ptr))
        }
    var startTime: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaCue_7(query(this@ImageCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMediaCue_6(query(this@ImageCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), byValue(s0, 8L)))
        }
    var duration: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaCue_9(query(this@ImageCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMediaCue_8(query(this@ImageCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), byValue(s0, 8L)))
        }
    var id: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCue_11(query(this@ImageCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaCue_10(query(this@ImageCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x52828282u, 0x367bu, 0x440bu, 0x91163c84570dd270uL)
    }
}

private fun abiIInitializeMediaStreamSourceRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInitializeMediaStreamSourceRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInitializeMediaStreamSourceRequestedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InitializeMediaStreamSourceRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val source: windows.media.core.MediaStreamSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInitializeMediaStreamSourceRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.core.MediaStreamSource(it) }
    }
    val randomAccessStream: windows.storage.streams.IRandomAccessStream? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInitializeMediaStreamSourceRequestedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInitializeMediaStreamSourceRequestedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25bc45e1u, 0x9b08u, 0x4c2eu, 0xa8554542f1a75debuL)
    }
}

val IID_IVectorView_BitmapPixelFormat: CValue<GUID> get() = guidOf(0x76ac4bc2u, 0xc19cu, 0x559cu, 0xb2871694c0dc3a0duL)

class IVectorView_BitmapPixelFormat(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_13167(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13168(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76ac4bc2u, 0xc19cu, 0x559cu, 0xb2871694c0dc3a0duL)
    }
}

private fun abiILowLightFusionStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILowLightFusionStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_SoftwareBitmap: CValue<GUID> get() = guidOf(0x22d3a30fu, 0x898u, 0x5e94u, 0x99a3afa5951dfcd4uL)

val IID_IIterator_SoftwareBitmap: CValue<GUID> get() = guidOf(0xcd12e4c3u, 0x8ca8u, 0x5be6u, 0xb64b204a014fc620uL)

private fun abiIIterator_1_6_13271(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_13272(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_13273(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_SoftwareBitmap(ptr: COpaquePointer) : ComIterator<windows.graphics.imaging.SoftwareBitmap?>(ptr) {
    override val current: windows.graphics.imaging.SoftwareBitmap? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_13271(ptr, out.ptr))
        out.value?.let { windows.graphics.imaging.SoftwareBitmap(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_13272(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_13273(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd12e4c3u, 0x8ca8u, 0x5be6u, 0xb64b204a014fc620uL)
    }
}

private fun abiIIterable_1_6_13274(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_SoftwareBitmap(ptr: COpaquePointer) : ComIterable<windows.graphics.imaging.SoftwareBitmap?>(ptr) {
    override fun first(): windows.media.core.IIterator_SoftwareBitmap? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_13274(ptr, out.ptr))
        out.value?.let { windows.media.core.IIterator_SoftwareBitmap(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22d3a30fu, 0x898u, 0x5e94u, 0x99a3afa5951dfcd4uL)
    }
}

val IID_IAsyncOperationWithProgress_LowLightFusionResult_Double: CValue<GUID> get() = guidOf(0xa2302c2du, 0x66b5u, 0x59c7u, 0xab973f5793e21d43uL)

private fun abiILowLightFusionStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class LowLightFusion(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val supportedBitmapPixelFormats: windows.media.core.IVectorView_BitmapPixelFormat? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILowLightFusionStatics_6(factory("Windows.Media.Core.LowLightFusion", guidOf(0x5305016du, 0xc29eu, 0x40e2u, 0x87a99e1fd2f192f5uL)), out.ptr))
            out.value?.let { windows.media.core.IVectorView_BitmapPixelFormat(it) }
        }
    
        val maxSupportedFrameCount: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiILowLightFusionStatics_7(factory("Windows.Media.Core.LowLightFusion", guidOf(0x5305016du, 0xc29eu, 0x40e2u, 0x87a99e1fd2f192f5uL)), out.ptr))
            out.value
        }
    
        suspend fun fuseAsync(frameSet: Inspectable?): windows.media.core.LowLightFusionResult? {
            val operation = memScoped {
                val q0 = frameSet?.let { query(it.ptr, guidOf(0x22d3a30fu, 0x898u, 0x5e94u, 0x99a3afa5951dfcd4uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILowLightFusionStatics_8(factory("Windows.Media.Core.LowLightFusion", guidOf(0x5305016du, 0xc29eu, 0x40e2u, 0x87a99e1fd2f192f5uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 8, guidOf(0x4a952fc2u, 0xefceu, 0x5275u, 0x90d03689be26f666uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 10, address(out.ptr)))
                    out.value?.let { windows.media.core.LowLightFusionResult(it) }
                }
            }
        }
    
    }
}

private fun abiILowLightFusionResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LowLightFusionResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val frame: windows.graphics.imaging.SoftwareBitmap? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILowLightFusionResult_6(ptr, out.ptr))
        out.value?.let { windows.graphics.imaging.SoftwareBitmap(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_13252(query(this@LowLightFusionResult.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x78edbe35u, 0x27a0u, 0x42e0u, 0x9cd3738d2089de9cuL)
    }
}

private fun abiIMediaBinder_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaBinder_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaBinder_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaBinder(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Core.MediaBinder"))
    fun onBinding(handler: (windows.media.core.MediaBinder?, windows.media.core.MediaBindingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x5b133719u, 0xee98u, 0x59b2u, 0xb4321c9a5a56ab05uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.MediaBinder(it) }
            val p1 = lent(a1) { windows.media.core.MediaBindingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var token: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaBinder_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaBinder_9(ptr, h0))
        }
    val source: windows.media.core.MediaSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaBinder_10(ptr, out.ptr))
        out.value?.let { windows.media.core.MediaSource(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b7e40aau, 0xde07u, 0x424fu, 0x83f1f1de46c4fa2euL)
    }
}

private fun abiIMediaBindingEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaBindingEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaBindingEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaBindingEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaBindingEventArgs_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaBindingEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaBindingEventArgs2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaBindingEventArgs3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaBindingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onCanceled(handler: (windows.media.core.MediaBindingEventArgs?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x3f3b10e2u, 0xb2e9u, 0x55c6u, 0xabb34a258072ebb9uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.MediaBindingEventArgs(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val mediaBinder: windows.media.core.MediaBinder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaBindingEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.media.core.MediaBinder(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaBindingEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }
    fun setUri(uri: windows.foundation.Uri?): Unit = memScoped {
        checkHresult(abiIMediaBindingEventArgs_10(ptr, uri?.ptr))
        Unit
    }
    fun setStream(stream: Inspectable?, contentType: String): Unit = memScoped {
        val q0 = stream?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        val h1 = hstringOf(contentType)
        checkHresult(abiIMediaBindingEventArgs_11(ptr, q0, h1))
        Unit
    }
    fun setStreamReference(stream: Inspectable?, contentType: String): Unit = memScoped {
        val q0 = stream?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
        val h1 = hstringOf(contentType)
        checkHresult(abiIMediaBindingEventArgs_12(ptr, q0, h1))
        Unit
    }
    fun setAdaptiveMediaSource(mediaSource: windows.media.streaming.adaptive.AdaptiveMediaSource?): Unit = memScoped {
        checkHresult(abiIMediaBindingEventArgs2_6(query(this@MediaBindingEventArgs.ptr, guidOf(0x464ccebu, 0xbb5au, 0x482fu, 0xb8baf0284c696567uL)), mediaSource?.ptr))
        Unit
    }
    fun setStorageFile(file: Inspectable?): Unit = memScoped {
        val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
        checkHresult(abiIMediaBindingEventArgs2_7(query(this@MediaBindingEventArgs.ptr, guidOf(0x464ccebu, 0xbb5au, 0x482fu, 0xb8baf0284c696567uL)), q0))
        Unit
    }
    fun setDownloadOperation(downloadOperation: windows.networking.backgroundtransfer.DownloadOperation?): Unit = memScoped {
        checkHresult(abiIMediaBindingEventArgs3_6(query(this@MediaBindingEventArgs.ptr, guidOf(0xf8eb475eu, 0x19beu, 0x44fcu, 0xa5ed7aba315037f9uL)), downloadOperation?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb61cb25au, 0x1b6du, 0x4630u, 0xa86d2f0837f712e5uL)
    }
}

private fun abiIMediaCueEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaCueEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val cue: windows.media.core.IMediaCue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCueEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.core.IMediaCue(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd12f47f7u, 0x5fa4u, 0x4e68u, 0x9fe532160dcee57euL)
    }
}

object MediaDecoderStatus {
    const val FullySupported: Int = 0
    const val UnsupportedSubtype: Int = 1
    const val UnsupportedEncoderProperties: Int = 2
    const val Degraded: Int = 3
}

private fun abiIMediaSource2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaSource2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaSource2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IObservableVector_TimedTextSource: CValue<GUID> get() = guidOf(0x95e6c852u, 0x6e9cu, 0x50a9u, 0x8935054320242945uL)

class IObservableVector_TimedTextSource(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onVectorChanged(handler: (windows.media.core.IObservableVector_TimedTextSource?, windows.foundation.collections.IVectorChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xe12e6261u, 0xb198u, 0x56e0u, 0x9822ba2d3bb6f8feuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.IObservableVector_TimedTextSource(it) }
            val p1 = lent(a1) { windows.foundation.collections.IVectorChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95e6c852u, 0x6e9cu, 0x50a9u, 0x8935054320242945uL)
    }
}

private fun abiIMediaSource2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IObservableVector_TimedMetadataTrack: CValue<GUID> get() = guidOf(0x98ebeba8u, 0x6659u, 0x5af2u, 0xbe4f32fdeede3b77uL)

class IObservableVector_TimedMetadataTrack(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onVectorChanged(handler: (windows.media.core.IObservableVector_TimedMetadataTrack?, windows.foundation.collections.IVectorChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xbd1dc81cu, 0x23c4u, 0x5b4bu, 0xac38c5d34cdf34e4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.IObservableVector_TimedMetadataTrack(it) }
            val p1 = lent(a1) { windows.foundation.collections.IVectorChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98ebeba8u, 0x6659u, 0x5af2u, 0xbe4f32fdeede3b77uL)
    }
}

private fun abiIMediaSource2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaSource3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaSource3_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMediaSource4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaSource4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaSource4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaSource4_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaSource4_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaSource5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaSourceStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaSourceStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaSourceStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaSourceStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaSourceStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaSourceStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMediaSourceStatics_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMediaSourceStatics_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaSourceStatics3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaSourceStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaSourceStatics4_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class MediaSource(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onOpenOperationCompleted(handler: (windows.media.core.MediaSource?, windows.media.core.MediaSourceOpenOperationCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x425d53e3u, 0xfba6u, 0x5ea3u, 0xb713db4d70787436uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.MediaSource(it) }
            val p1 = lent(a1) { windows.media.core.MediaSourceOpenOperationCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val customProperties: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaSource2_8(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    val duration: windows.media.core.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaSource2_9(ptr, out.ptr))
        out.value?.let { windows.media.core.IReference_TimeSpan(it) }
    }
    val isOpen: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaSource2_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val externalTimedTextSources: windows.media.core.IObservableVector_TimedTextSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaSource2_11(ptr, out.ptr))
        out.value?.let { windows.media.core.IObservableVector_TimedTextSource(it) }
    }
    val externalTimedMetadataTracks: windows.media.core.IObservableVector_TimedMetadataTrack? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaSource2_12(ptr, out.ptr))
        out.value?.let { windows.media.core.IObservableVector_TimedMetadataTrack(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_13252(query(this@MediaSource.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    fun onStateChanged(handler: (windows.media.core.MediaSource?, windows.media.core.MediaSourceStateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MediaSource.ptr, guidOf(0xb59f0d9bu, 0x4b6eu, 0x41edu, 0xbbb47c7509a994aduL)), 6, 7, delegate2(guidOf(0x2274d3a6u, 0x1ba0u, 0x5230u, 0xbb86de90058b6403uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.MediaSource(it) }
            val p1 = lent(a1) { windows.media.core.MediaSourceStateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaSource3_8(query(this@MediaSource.ptr, guidOf(0xb59f0d9bu, 0x4b6eu, 0x41edu, 0xbbb47c7509a994aduL)), out.ptr))
        out.value
    }
    fun reset(): Unit = memScoped {
        checkHresult(abiIMediaSource3_9(query(this@MediaSource.ptr, guidOf(0xb59f0d9bu, 0x4b6eu, 0x41edu, 0xbbb47c7509a994aduL))))
        Unit
    }
    val adaptiveMediaSource: windows.media.streaming.adaptive.AdaptiveMediaSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaSource4_6(query(this@MediaSource.ptr, guidOf(0xbdafad57u, 0x8effu, 0x4c63u, 0x85a684de0ae3e4f2uL)), out.ptr))
        out.value?.let { windows.media.streaming.adaptive.AdaptiveMediaSource(it) }
    }
    val mediaStreamSource: windows.media.core.MediaStreamSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaSource4_7(query(this@MediaSource.ptr, guidOf(0xbdafad57u, 0x8effu, 0x4c63u, 0x85a684de0ae3e4f2uL)), out.ptr))
        out.value?.let { windows.media.core.MediaStreamSource(it) }
    }
    val mseStreamSource: windows.media.core.MseStreamSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaSource4_8(query(this@MediaSource.ptr, guidOf(0xbdafad57u, 0x8effu, 0x4c63u, 0x85a684de0ae3e4f2uL)), out.ptr))
        out.value?.let { windows.media.core.MseStreamSource(it) }
    }
    val uri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaSource4_9(query(this@MediaSource.ptr, guidOf(0xbdafad57u, 0x8effu, 0x4c63u, 0x85a684de0ae3e4f2uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    suspend fun openAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaSource4_10(query(this@MediaSource.ptr, guidOf(0xbdafad57u, 0x8effu, 0x4c63u, 0x85a684de0ae3e4f2uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val downloadOperation: windows.networking.backgroundtransfer.DownloadOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaSource5_6(query(this@MediaSource.ptr, guidOf(0x331a22aeu, 0xed2eu, 0x4a22u, 0x94c8b743a92b3022uL)), out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.DownloadOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2eb61048u, 0x655fu, 0x4c37u, 0xb813b4e45dfa0abeuL)
        fun createFromAdaptiveMediaSource(mediaSource: windows.media.streaming.adaptive.AdaptiveMediaSource?): windows.media.core.MediaSource? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaSourceStatics_6(factory("Windows.Media.Core.MediaSource", guidOf(0xf77d6fa4u, 0x4652u, 0x410eu, 0xb1d8e9a5e245a45cuL)), mediaSource?.ptr, out.ptr))
            out.value?.let { windows.media.core.MediaSource(it) }
        }
    
        fun createFromMediaStreamSource(mediaSource: windows.media.core.MediaStreamSource?): windows.media.core.MediaSource? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaSourceStatics_7(factory("Windows.Media.Core.MediaSource", guidOf(0xf77d6fa4u, 0x4652u, 0x410eu, 0xb1d8e9a5e245a45cuL)), mediaSource?.ptr, out.ptr))
            out.value?.let { windows.media.core.MediaSource(it) }
        }
    
        fun createFromMseStreamSource(mediaSource: windows.media.core.MseStreamSource?): windows.media.core.MediaSource? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaSourceStatics_8(factory("Windows.Media.Core.MediaSource", guidOf(0xf77d6fa4u, 0x4652u, 0x410eu, 0xb1d8e9a5e245a45cuL)), mediaSource?.ptr, out.ptr))
            out.value?.let { windows.media.core.MediaSource(it) }
        }
    
        fun createFromIMediaSource(mediaSource: Inspectable?): windows.media.core.MediaSource? = memScoped {
            val q0 = mediaSource?.let { query(it.ptr, guidOf(0xe7bfb599u, 0xa09du, 0x4c21u, 0xbcdf20af4f86b3d9uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaSourceStatics_9(factory("Windows.Media.Core.MediaSource", guidOf(0xf77d6fa4u, 0x4652u, 0x410eu, 0xb1d8e9a5e245a45cuL)), q0, out.ptr))
            out.value?.let { windows.media.core.MediaSource(it) }
        }
    
        fun createFromStorageFile(file: Inspectable?): windows.media.core.MediaSource? = memScoped {
            val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaSourceStatics_10(factory("Windows.Media.Core.MediaSource", guidOf(0xf77d6fa4u, 0x4652u, 0x410eu, 0xb1d8e9a5e245a45cuL)), q0, out.ptr))
            out.value?.let { windows.media.core.MediaSource(it) }
        }
    
        fun createFromStream(stream: Inspectable?, contentType: String): windows.media.core.MediaSource? = memScoped {
            val q0 = stream?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val h1 = hstringOf(contentType)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaSourceStatics_11(factory("Windows.Media.Core.MediaSource", guidOf(0xf77d6fa4u, 0x4652u, 0x410eu, 0xb1d8e9a5e245a45cuL)), q0, h1, out.ptr))
            out.value?.let { windows.media.core.MediaSource(it) }
        }
    
        fun createFromStreamReference(stream: Inspectable?, contentType: String): windows.media.core.MediaSource? = memScoped {
            val q0 = stream?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            val h1 = hstringOf(contentType)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaSourceStatics_12(factory("Windows.Media.Core.MediaSource", guidOf(0xf77d6fa4u, 0x4652u, 0x410eu, 0xb1d8e9a5e245a45cuL)), q0, h1, out.ptr))
            out.value?.let { windows.media.core.MediaSource(it) }
        }
    
        fun createFromUri(uri: windows.foundation.Uri?): windows.media.core.MediaSource? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaSourceStatics_13(factory("Windows.Media.Core.MediaSource", guidOf(0xf77d6fa4u, 0x4652u, 0x410eu, 0xb1d8e9a5e245a45cuL)), uri?.ptr, out.ptr))
            out.value?.let { windows.media.core.MediaSource(it) }
        }
    
        fun createFromMediaFrameSource(frameSource: windows.media.capture.frames.MediaFrameSource?): windows.media.core.MediaSource? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaSourceStatics3_6(factory("Windows.Media.Core.MediaSource", guidOf(0x453a30d6u, 0x2beau, 0x4122u, 0x9f73eace04526e35uL)), frameSource?.ptr, out.ptr))
            out.value?.let { windows.media.core.MediaSource(it) }
        }
    
        fun createFromMediaBinder(binder: windows.media.core.MediaBinder?): windows.media.core.MediaSource? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaSourceStatics2_6(factory("Windows.Media.Core.MediaSource", guidOf(0xeee161a4u, 0x7f13u, 0x4896u, 0xb8cbdf0de5bcb9f1uL)), binder?.ptr, out.ptr))
            out.value?.let { windows.media.core.MediaSource(it) }
        }
    
        fun createFromDownloadOperation(downloadOperation: windows.networking.backgroundtransfer.DownloadOperation?): windows.media.core.MediaSource? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaSourceStatics4_6(factory("Windows.Media.Core.MediaSource", guidOf(0x281b3bfcu, 0xe50au, 0x4428u, 0xa5009c4ed918d3f0uL)), downloadOperation?.ptr, out.ptr))
            out.value?.let { windows.media.core.MediaSource(it) }
        }
    
    }
}

private fun abiIMediaSourceAppServiceConnection_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMediaSourceAppServiceConnectionFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class MediaSourceAppServiceConnection(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(appServiceConnection: windows.applicationmodel.appservice.AppServiceConnection?) : this(newMediaSourceAppServiceConnection0(appServiceConnection))
    fun onInitializeMediaStreamSourceRequested(handler: (windows.media.core.MediaSourceAppServiceConnection?, windows.media.core.InitializeMediaStreamSourceRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xf6f1b895u, 0x9c61u, 0x5e2au, 0x88839ff8cc8b3d76uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.MediaSourceAppServiceConnection(it) }
            val p1 = lent(a1) { windows.media.core.InitializeMediaStreamSourceRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIMediaSourceAppServiceConnection_8(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61e1ea97u, 0x1916u, 0x4810u, 0xb7f4b642be829596uL)
    }
}

private fun newMediaSourceAppServiceConnection0(appServiceConnection: windows.applicationmodel.appservice.AppServiceConnection?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMediaSourceAppServiceConnectionFactory_6(factory("Windows.Media.Core.MediaSourceAppServiceConnection", guidOf(0x65b912ebu, 0x80b9u, 0x44f9u, 0x9c1ee120f6d92838uL)), appServiceConnection?.ptr, out.ptr))
    out.value!!
}

private fun abiIMediaSourceError_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaSourceError(ptr: COpaquePointer) : Inspectable(ptr) {
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaSourceError_6(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c0a8965u, 0x37c5u, 0x4e9du, 0x8d211cdee90cecc6uL)
    }
}

private fun abiIMediaSourceOpenOperationCompletedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaSourceOpenOperationCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val error: windows.media.core.MediaSourceError? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaSourceOpenOperationCompletedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.core.MediaSourceError(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc682cebu, 0xe281u, 0x477cu, 0xa8e01acd654114c8uL)
    }
}

object MediaSourceState {
    const val Initial: Int = 0
    const val Opening: Int = 1
    const val Opened: Int = 2
    const val Failed: Int = 3
    const val Closed: Int = 4
}

private fun abiIMediaSourceStateChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaSourceStateChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaSourceStateChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val oldState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaSourceStateChangedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val newState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaSourceStateChangedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa30af82u, 0x9071u, 0x4bacu, 0xbc39ca2a93b717a9uL)
    }
}

object MediaSourceStatus {
    const val FullySupported: Int = 0
    const val Unknown: Int = 1
}

private fun abiIMediaStreamSample_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSample_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSample_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSample_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSample_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSample_12(self: COpaquePointer?, a0: Long): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMediaStreamSample_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSample_14(self: COpaquePointer?, a0: Long): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMediaStreamSample_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSample_16(self: COpaquePointer?, a0: UByte): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaStreamSample_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSample_18(self: COpaquePointer?, a0: UByte): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaStreamSample2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSampleStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

val IID_IAsyncOperation_MediaStreamSample: CValue<GUID> get() = guidOf(0x3cdc5e86u, 0x4adau, 0x5ef7u, 0x967ae137a4621907uL)

private fun abiIMediaStreamSampleStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Long, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, address(a3))

private fun abiIMediaStreamSampleStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class MediaStreamSample(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onProcessed(handler: (windows.media.core.MediaStreamSample?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xd4dc5ef1u, 0xc1cbu, 0x5c32u, 0x803df2f9a7ad9916uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.MediaStreamSample(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val buffer: windows.storage.streams.Buffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamSample_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.Buffer(it) }
    }
    val timestamp: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaStreamSample_9(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val extendedProperties: windows.media.core.MediaStreamSamplePropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamSample_10(ptr, out.ptr))
        out.value?.let { windows.media.core.MediaStreamSamplePropertySet(it) }
    }
    val protection: windows.media.core.MediaStreamSampleProtectionProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamSample_11(ptr, out.ptr))
        out.value?.let { windows.media.core.MediaStreamSampleProtectionProperties(it) }
    }
    var decodeTimestamp: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaStreamSample_13(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMediaStreamSample_12(ptr, byValue(s0, 8L)))
        }
    var duration: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaStreamSample_15(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMediaStreamSample_14(ptr, byValue(s0, 8L)))
        }
    var keyFrame: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaStreamSample_17(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaStreamSample_16(ptr, (if (value) 1 else 0).toUByte()))
        }
    var discontinuous: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaStreamSample_19(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaStreamSample_18(ptr, (if (value) 1 else 0).toUByte()))
        }
    val direct3D11Surface: windows.graphics.directx.direct3d11.IDirect3DSurface? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamSample2_6(query(this@MediaStreamSample.ptr, guidOf(0x45078691u, 0xfce8u, 0x4746u, 0xa1c810c25d3d7cd3uL)), out.ptr))
        out.value?.let { windows.graphics.directx.direct3d11.IDirect3DSurface(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c8db627u, 0x4b80u, 0x4361u, 0x98376cb7481ad9d6uL)
        fun createFromBuffer(buffer: Inspectable?, timestamp: windows.foundation.TimeSpan): windows.media.core.MediaStreamSample? = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val s1 = allocArray<LongVar>(1)
            timestamp.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaStreamSampleStatics_6(factory("Windows.Media.Core.MediaStreamSample", guidOf(0xdfdf218fu, 0xa6cfu, 0x4579u, 0xbe4173dd941ad972uL)), q0, byValue(s1, 8L), out.ptr))
            out.value?.let { windows.media.core.MediaStreamSample(it) }
        }
    
        suspend fun createFromStreamAsync(stream: Inspectable?, count: UInt, timestamp: windows.foundation.TimeSpan): windows.media.core.MediaStreamSample? {
            val operation = memScoped {
                val q0 = stream?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val s2 = allocArray<LongVar>(1)
                timestamp.write(s2)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMediaStreamSampleStatics_7(factory("Windows.Media.Core.MediaStreamSample", guidOf(0xdfdf218fu, 0xa6cfu, 0x4579u, 0xbe4173dd941ad972uL)), q0, count, byValue(s2, 8L), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xdf7aacc9u, 0xa86cu, 0x5c7du, 0xbf98cc371c97c67buL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.media.core.MediaStreamSample(it) }
                }
            }
        }
    
        fun createFromDirect3D11Surface(surface: Inspectable?, timestamp: windows.foundation.TimeSpan): windows.media.core.MediaStreamSample? = memScoped {
            val q0 = surface?.let { query(it.ptr, guidOf(0xbf4a146u, 0x13c1u, 0x4694u, 0xbee37abf15eaf586uL)) }
            val s1 = allocArray<LongVar>(1)
            timestamp.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaStreamSampleStatics2_6(factory("Windows.Media.Core.MediaStreamSample", guidOf(0x9efe9521u, 0x6d46u, 0x494cu, 0xa2f8d662922e2dd7uL)), q0, byValue(s1, 8L), out.ptr))
            out.value?.let { windows.media.core.MediaStreamSample(it) }
        }
    
    }
}

private fun abiIMap_2_7_13335(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_Guid_Object: CValue<GUID> get() = guidOf(0xe4d2c732u, 0xbbc1u, 0x5ef4u, 0x869f5007ceb55f6euL)

private fun abiIMapView_2_7_13336(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IMapView_Guid_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_13336(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4d2c732u, 0xbbc1u, 0x5ef4u, 0x869f5007ceb55f6euL)
    }
}

private fun abiIMap_2_9_13337(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_13338(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterator_IKeyValuePair_Guid_Object: CValue<GUID> get() = guidOf(0x4f25059au, 0xb9au, 0x5f25u, 0x9b9e4b9f1d22ff65uL)

val IID_IKeyValuePair_Guid_Object: CValue<GUID> get() = guidOf(0x3bda1540u, 0xd089u, 0x5a1au, 0x8f0d94eba8068e58uL)

private fun abiIKeyValuePair_2_7_13339(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IKeyValuePair_Guid_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_13339(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3bda1540u, 0xd089u, 0x5a1au, 0x8f0d94eba8068e58uL)
    }
}

class IIterator_IKeyValuePair_Guid_Object(ptr: COpaquePointer) : ComIterator<windows.media.core.IKeyValuePair_Guid_Object?>(ptr) {
    override val current: windows.media.core.IKeyValuePair_Guid_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_13271(ptr, out.ptr))
        out.value?.let { windows.media.core.IKeyValuePair_Guid_Object(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_13272(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_13273(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f25059au, 0xb9au, 0x5f25u, 0x9b9e4b9f1d22ff65uL)
    }
}

class MediaStreamSamplePropertySet(ptr: COpaquePointer) : ComIterable<windows.media.core.IKeyValuePair_Guid_Object?>(ptr) {
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_13335(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.media.core.IMapView_Guid_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_13337(ptr, out.ptr))
        out.value?.let { windows.media.core.IMapView_Guid_Object(it) }
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_13338(ptr))
        Unit
    }
    override fun first(): windows.media.core.IIterator_IKeyValuePair_Guid_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_13274(query(this@MediaStreamSamplePropertySet.ptr, guidOf(0xf3b20528u, 0xe3b3u, 0x5331u, 0xb2d00c2623aee785uL)), out.ptr))
        out.value?.let { windows.media.core.IIterator_IKeyValuePair_Guid_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ee3189cu, 0x7dbfu, 0x5998u, 0xad075414fb82567cuL)
    }
}

class MediaStreamSampleProtectionProperties(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4eb88292u, 0xecdfu, 0x493eu, 0x841ddd4add7caca2uL)
    }
}

private fun abiIMediaStreamSource_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMediaStreamSource_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSource_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSource_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSource_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSource_20(self: COpaquePointer?, a0: Long): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMediaStreamSource_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSource_22(self: COpaquePointer?, a0: UByte): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaStreamSource_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSource_24(self: COpaquePointer?, a0: Long): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMediaStreamSource_26(self: COpaquePointer?, a0: Long, a1: Long): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, a1)

private fun abiIMediaStreamSource_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSource_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSource_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSource_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Double: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)

class IReference_Double(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIReference_1_6_13134(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)
    }
}

private fun abiIMediaStreamSource3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSource3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSource4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSource4_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaStreamSourceFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaStreamSourceFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class MediaStreamSource(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(descriptor: Inspectable?) : this(newMediaStreamSource0(descriptor))
    constructor(descriptor: Inspectable?, descriptor2: Inspectable?) : this(newMediaStreamSource1(descriptor, descriptor2))
    fun onClosed(handler: (windows.media.core.MediaStreamSource?, windows.media.core.MediaStreamSourceClosedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x238cc251u, 0xd0b8u, 0x5a34u, 0x81d40dd1f936a20duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.MediaStreamSource(it) }
            val p1 = lent(a1) { windows.media.core.MediaStreamSourceClosedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStarting(handler: (windows.media.core.MediaStreamSource?, windows.media.core.MediaStreamSourceStartingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xa93d5846u, 0xc660u, 0x586eu, 0xb6b5a52fb81f9240uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.MediaStreamSource(it) }
            val p1 = lent(a1) { windows.media.core.MediaStreamSourceStartingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPaused(handler: (windows.media.core.MediaStreamSource?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x6fd6ded7u, 0x421bu, 0x5ef5u, 0x8bf5edea45401665uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.MediaStreamSource(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSampleRequested(handler: (windows.media.core.MediaStreamSource?, windows.media.core.MediaStreamSourceSampleRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x4f1a3ae3u, 0xb8b7u, 0x5689u, 0x901db0b623f5a172uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.MediaStreamSource(it) }
            val p1 = lent(a1) { windows.media.core.MediaStreamSourceSampleRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSwitchStreamsRequested(handler: (windows.media.core.MediaStreamSource?, windows.media.core.MediaStreamSourceSwitchStreamsRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x452b2e4au, 0x5511u, 0x5b3cu, 0x8a8eee659576a4c1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.MediaStreamSource(it) }
            val p1 = lent(a1) { windows.media.core.MediaStreamSourceSwitchStreamsRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun notifyError(errorStatus: Int): Unit = memScoped {
        checkHresult(abiIMediaStreamSource_16(ptr, errorStatus))
        Unit
    }
    fun addStreamDescriptor(descriptor: Inspectable?): Unit = memScoped {
        val q0 = descriptor?.let { query(it.ptr, guidOf(0x80f16e6eu, 0x92f7u, 0x451eu, 0x97d2afd80742da70uL)) }
        checkHresult(abiIMediaStreamSource_17(ptr, q0))
        Unit
    }
    var mediaProtectionManager: windows.media.protection.MediaProtectionManager?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamSource_19(ptr, out.ptr))
        out.value?.let { windows.media.protection.MediaProtectionManager(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMediaStreamSource_18(ptr, value?.ptr))
        }
    var duration: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaStreamSource_21(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMediaStreamSource_20(ptr, byValue(s0, 8L)))
        }
    var canSeek: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaStreamSource_23(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaStreamSource_22(ptr, (if (value) 1 else 0).toUByte()))
        }
    var bufferTime: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaStreamSource_25(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMediaStreamSource_24(ptr, byValue(s0, 8L)))
        }
    fun setBufferedRange(startOffset: windows.foundation.TimeSpan, endOffset: windows.foundation.TimeSpan): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        startOffset.write(s0)
        val s1 = allocArray<LongVar>(1)
        endOffset.write(s1)
        checkHresult(abiIMediaStreamSource_26(ptr, byValue(s0, 8L), byValue(s1, 8L)))
        Unit
    }
    val musicProperties: windows.storage.fileproperties.MusicProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamSource_27(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.MusicProperties(it) }
    }
    val videoProperties: windows.storage.fileproperties.VideoProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamSource_28(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.VideoProperties(it) }
    }
    var thumbnail: windows.storage.streams.IRandomAccessStreamReference?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamSource_30(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            checkHresult(abiIMediaStreamSource_29(ptr, q0))
        }
    fun onSampleRendered(handler: (windows.media.core.MediaStreamSource?, windows.media.core.MediaStreamSourceSampleRenderedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MediaStreamSource.ptr, guidOf(0xec55d0adu, 0x2e6au, 0x4f74u, 0xadbbb562d1533849uL)), 6, 7, delegate2(guidOf(0x9d812c70u, 0x9f0du, 0x5ad5u, 0x8274f760c9ca0c38uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.MediaStreamSource(it) }
            val p1 = lent(a1) { windows.media.core.MediaStreamSourceSampleRenderedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var maxSupportedPlaybackRate: windows.media.core.IReference_Double?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamSource3_7(query(this@MediaStreamSource.ptr, guidOf(0x6a2a2746u, 0x3dddu, 0x4ddfu, 0xa12194045ecf9440uL)), out.ptr))
        out.value?.let { windows.media.core.IReference_Double(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)) }
            checkHresult(abiIMediaStreamSource3_6(query(this@MediaStreamSource.ptr, guidOf(0x6a2a2746u, 0x3dddu, 0x4ddfu, 0xa12194045ecf9440uL)), q0))
        }
    var isLive: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaStreamSource4_7(query(this@MediaStreamSource.ptr, guidOf(0x1d0cfcabu, 0x830du, 0x417cu, 0xa3a92454fd6415c7uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaStreamSource4_6(query(this@MediaStreamSource.ptr, guidOf(0x1d0cfcabu, 0x830du, 0x417cu, 0xa3a92454fd6415c7uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3712d543u, 0x45ebu, 0x4138u, 0xaa62c01e26f3843fuL)
    }
}

private fun newMediaStreamSource0(descriptor: Inspectable?): COpaquePointer = memScoped {
    val q0 = descriptor?.let { query(it.ptr, guidOf(0x80f16e6eu, 0x92f7u, 0x451eu, 0x97d2afd80742da70uL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMediaStreamSourceFactory_6(factory("Windows.Media.Core.MediaStreamSource", guidOf(0xef77e0d9u, 0xd158u, 0x4b7au, 0x863f203342fbfd41uL)), q0, out.ptr))
    out.value!!
}

private fun newMediaStreamSource1(descriptor: Inspectable?, descriptor2: Inspectable?): COpaquePointer = memScoped {
    val q0 = descriptor?.let { query(it.ptr, guidOf(0x80f16e6eu, 0x92f7u, 0x451eu, 0x97d2afd80742da70uL)) }
    val q1 = descriptor2?.let { query(it.ptr, guidOf(0x80f16e6eu, 0x92f7u, 0x451eu, 0x97d2afd80742da70uL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMediaStreamSourceFactory_7(factory("Windows.Media.Core.MediaStreamSource", guidOf(0xef77e0d9u, 0xd158u, 0x4b7au, 0x863f203342fbfd41uL)), q0, q1, out.ptr))
    out.value!!
}

private fun abiIMediaStreamSourceClosedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaStreamSourceClosedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.media.core.MediaStreamSourceClosedRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamSourceClosedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.core.MediaStreamSourceClosedRequest(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd8c7eb2u, 0x4816u, 0x4e24u, 0x88f0491ef7386406uL)
    }
}

object MediaStreamSourceClosedReason {
    const val Done: Int = 0
    const val UnknownError: Int = 1
    const val AppReportedError: Int = 2
    const val UnsupportedProtectionSystem: Int = 3
    const val ProtectionSystemFailure: Int = 4
    const val UnsupportedEncodingFormat: Int = 5
    const val MissingSampleRequestedEventHandler: Int = 6
}

private fun abiIMediaStreamSourceClosedRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaStreamSourceClosedRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val reason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaStreamSourceClosedRequest_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x907c00e9u, 0x18a3u, 0x4951u, 0x887a2c1eebd5c69euL)
    }
}

object MediaStreamSourceErrorStatus {
    const val Other: Int = 0
    const val OutOfMemory: Int = 1
    const val FailedToOpenFile: Int = 2
    const val FailedToConnectToServer: Int = 3
    const val ConnectionToServerLost: Int = 4
    const val UnspecifiedNetworkError: Int = 5
    const val DecodeError: Int = 6
    const val UnsupportedMediaFormat: Int = 7
}

private fun abiIMediaStreamSourceSampleRenderedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaStreamSourceSampleRenderedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val sampleLag: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaStreamSourceSampleRenderedEventArgs_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9d697b05u, 0xd4f2u, 0x4c7au, 0x9dfe8d6cd0b3ee84uL)
    }
}

private fun abiIMediaStreamSourceSampleRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSourceSampleRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSourceSampleRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSourceSampleRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSourceSampleRequest_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class MediaStreamSourceSampleRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val streamDescriptor: windows.media.core.IMediaStreamDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamSourceSampleRequest_6(ptr, out.ptr))
        out.value?.let { windows.media.core.IMediaStreamDescriptor(it) }
    }
    fun getDeferral(): windows.media.core.MediaStreamSourceSampleRequestDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamSourceSampleRequest_7(ptr, out.ptr))
        out.value?.let { windows.media.core.MediaStreamSourceSampleRequestDeferral(it) }
    }
    var sample: windows.media.core.MediaStreamSample?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamSourceSampleRequest_9(ptr, out.ptr))
        out.value?.let { windows.media.core.MediaStreamSample(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMediaStreamSourceSampleRequest_8(ptr, value?.ptr))
        }
    fun reportSampleProgress(progress: UInt): Unit = memScoped {
        checkHresult(abiIMediaStreamSourceSampleRequest_10(ptr, progress))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4db341a9u, 0x3501u, 0x4d9bu, 0x83f98f235c822532uL)
    }
}

private fun abiIMediaStreamSourceSampleRequestDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class MediaStreamSourceSampleRequestDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiIMediaStreamSourceSampleRequestDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7895cc02u, 0xf982u, 0x43c8u, 0x9d16c62d999319beuL)
    }
}

private fun abiIMediaStreamSourceSampleRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaStreamSourceSampleRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.media.core.MediaStreamSourceSampleRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamSourceSampleRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.core.MediaStreamSourceSampleRequest(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10f9bb9eu, 0x71c5u, 0x492fu, 0x847f0da1f35e81f8uL)
    }
}

private fun abiIMediaStreamSourceStartingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaStreamSourceStartingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.media.core.MediaStreamSourceStartingRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamSourceStartingEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.core.MediaStreamSourceStartingRequest(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf41468f2u, 0xc274u, 0x4940u, 0xa5bb28a572452fa7uL)
    }
}

private fun abiIMediaStreamSourceStartingRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSourceStartingRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSourceStartingRequest_8(self: COpaquePointer?, a0: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class MediaStreamSourceStartingRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val startPosition: windows.media.core.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamSourceStartingRequest_6(ptr, out.ptr))
        out.value?.let { windows.media.core.IReference_TimeSpan(it) }
    }
    fun getDeferral(): windows.media.core.MediaStreamSourceStartingRequestDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamSourceStartingRequest_7(ptr, out.ptr))
        out.value?.let { windows.media.core.MediaStreamSourceStartingRequestDeferral(it) }
    }
    fun setActualStartPosition(position: windows.foundation.TimeSpan): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        position.write(s0)
        checkHresult(abiIMediaStreamSourceStartingRequest_8(ptr, byValue(s0, 8L)))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a9093e4u, 0x35c4u, 0x4b1bu, 0xa7910d99db56dd1duL)
    }
}

private fun abiIMediaStreamSourceStartingRequestDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class MediaStreamSourceStartingRequestDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiIMediaStreamSourceStartingRequestDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f1356a5u, 0x6340u, 0x4dc4u, 0x9910068ed9f598f8uL)
    }
}

private fun abiIMediaStreamSourceSwitchStreamsRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSourceSwitchStreamsRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaStreamSourceSwitchStreamsRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaStreamSourceSwitchStreamsRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val oldStreamDescriptor: windows.media.core.IMediaStreamDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamSourceSwitchStreamsRequest_6(ptr, out.ptr))
        out.value?.let { windows.media.core.IMediaStreamDescriptor(it) }
    }
    val newStreamDescriptor: windows.media.core.IMediaStreamDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamSourceSwitchStreamsRequest_7(ptr, out.ptr))
        out.value?.let { windows.media.core.IMediaStreamDescriptor(it) }
    }
    fun getDeferral(): windows.media.core.MediaStreamSourceSwitchStreamsRequestDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamSourceSwitchStreamsRequest_8(ptr, out.ptr))
        out.value?.let { windows.media.core.MediaStreamSourceSwitchStreamsRequestDeferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41b8808eu, 0x38a9u, 0x4ec3u, 0x9ba0b69b85501e90uL)
    }
}

private fun abiIMediaStreamSourceSwitchStreamsRequestDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class MediaStreamSourceSwitchStreamsRequestDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiIMediaStreamSourceSwitchStreamsRequestDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbee3d835u, 0xa505u, 0x4f9au, 0xb9432b8cb1b4bbd9uL)
    }
}

private fun abiIMediaStreamSourceSwitchStreamsRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaStreamSourceSwitchStreamsRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.media.core.MediaStreamSourceSwitchStreamsRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamSourceSwitchStreamsRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.core.MediaStreamSourceSwitchStreamsRequest(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42202b72u, 0x6ea1u, 0x4677u, 0x981e350a0da412aauL)
    }
}

object MediaTrackKind {
    const val Audio: Int = 0
    const val Video: Int = 1
    const val TimedMetadata: Int = 2
}

object MseAppendMode {
    const val Segments: Int = 0
    const val Sequence: Int = 1
}

object MseEndOfStreamStatus {
    const val Success: Int = 0
    const val NetworkError: Int = 1
    const val DecodeError: Int = 2
    const val UnknownError: Int = 3
}

object MseReadyState {
    const val Closed: Int = 0
    const val Open: Int = 1
    const val Ended: Int = 2
}

private fun abiIMseSourceBuffer_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMseSourceBuffer_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMseSourceBuffer_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_MseTimeRange: CValue<GUID> get() = guidOf(0x87ff1dd1u, 0x7ec3u, 0x5bc5u, 0xb5580425d806bf4buL)

data class MseTimeRange(val start: windows.foundation.TimeSpan, val end: windows.foundation.TimeSpan) {
    fun write(memory: COpaquePointer) {
        start.write(shifted(memory, 0L))
        end.write(shifted(memory, 8L))
    }

    companion object {
        fun read(memory: COpaquePointer): MseTimeRange = MseTimeRange(windows.foundation.TimeSpan.read(shifted(memory, 0L)), windows.foundation.TimeSpan.read(shifted(memory, 8L)))
    }
}

class IVectorView_MseTimeRange(ptr: COpaquePointer) : ComVector<windows.media.core.MseTimeRange>(ptr) {
    override operator fun get(index: UInt): windows.media.core.MseTimeRange = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIVectorView_1_6_13167(ptr, index, out))
        windows.media.core.MseTimeRange.read(out)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13168(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x87ff1dd1u, 0x7ec3u, 0x5bc5u, 0xb5580425d806bf4buL)
    }
}

private fun abiIMseSourceBuffer_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMseSourceBuffer_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMseSourceBuffer_21(self: COpaquePointer?, a0: Long): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMseSourceBuffer_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMseSourceBuffer_23(self: COpaquePointer?, a0: Long): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMseSourceBuffer_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMseSourceBuffer_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMseSourceBuffer_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMseSourceBuffer_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMseSourceBuffer_28(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong())

private fun abiIMseSourceBuffer_29(self: COpaquePointer?): Int = method(self, 29).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMseSourceBuffer_30(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

class MseSourceBuffer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onUpdateStarting(handler: (windows.media.core.MseSourceBuffer?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x187fd3d7u, 0xbb9du, 0x541au, 0x94fd43c31dd84a67uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.MseSourceBuffer(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUpdated(handler: (windows.media.core.MseSourceBuffer?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x187fd3d7u, 0xbb9du, 0x541au, 0x94fd43c31dd84a67uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.MseSourceBuffer(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUpdateEnded(handler: (windows.media.core.MseSourceBuffer?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x187fd3d7u, 0xbb9du, 0x541au, 0x94fd43c31dd84a67uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.MseSourceBuffer(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onErrorOccurred(handler: (windows.media.core.MseSourceBuffer?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x187fd3d7u, 0xbb9du, 0x541au, 0x94fd43c31dd84a67uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.MseSourceBuffer(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onAborted(handler: (windows.media.core.MseSourceBuffer?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x187fd3d7u, 0xbb9du, 0x541au, 0x94fd43c31dd84a67uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.MseSourceBuffer(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var mode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMseSourceBuffer_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMseSourceBuffer_17(ptr, value))
        }
    val isUpdating: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMseSourceBuffer_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val buffered: windows.media.core.IVectorView_MseTimeRange? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMseSourceBuffer_19(ptr, out.ptr))
        out.value?.let { windows.media.core.IVectorView_MseTimeRange(it) }
    }
    var timestampOffset: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMseSourceBuffer_20(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMseSourceBuffer_21(ptr, byValue(s0, 8L)))
        }
    var appendWindowStart: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMseSourceBuffer_22(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMseSourceBuffer_23(ptr, byValue(s0, 8L)))
        }
    var appendWindowEnd: windows.media.core.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMseSourceBuffer_24(ptr, out.ptr))
        out.value?.let { windows.media.core.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIMseSourceBuffer_25(ptr, q0))
        }
    fun appendBuffer(buffer: Inspectable?): Unit = memScoped {
        val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIMseSourceBuffer_26(ptr, q0))
        Unit
    }
    fun appendStream(stream: Inspectable?): Unit = memScoped {
        val q0 = stream?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIMseSourceBuffer_27(ptr, q0))
        Unit
    }
    fun appendStream(stream: Inspectable?, maxSize: ULong): Unit = memScoped {
        val q0 = stream?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIMseSourceBuffer_28(ptr, q0, maxSize))
        Unit
    }
    fun abort(): Unit = memScoped {
        checkHresult(abiIMseSourceBuffer_29(ptr))
        Unit
    }
    fun remove(start: windows.foundation.TimeSpan, end: Inspectable?): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        start.write(s0)
        val q1 = end?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
        checkHresult(abiIMseSourceBuffer_30(ptr, byValue(s0, 8L), q1))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc1aa3e3u, 0xdf8du, 0x4079u, 0xa3fe6849184b4e2fuL)
    }
}

val IID_IVectorView_MseSourceBuffer: CValue<GUID> get() = guidOf(0x85318263u, 0x1360u, 0x5c78u, 0xb0ad52d6b45b19f3uL)

class IVectorView_MseSourceBuffer(ptr: COpaquePointer) : ComVector<windows.media.core.MseSourceBuffer?>(ptr) {
    override operator fun get(index: UInt): windows.media.core.MseSourceBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_13167(ptr, index, out.ptr))
        out.value?.let { windows.media.core.MseSourceBuffer(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13168(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85318263u, 0x1360u, 0x5c78u, 0xb0ad52d6b45b19f3uL)
    }
}

private fun abiIMseSourceBufferList_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MseSourceBufferList(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onSourceBufferAdded(handler: (windows.media.core.MseSourceBufferList?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xff01695u, 0xfbb2u, 0x5e95u, 0x8ec7da17d8e99f16uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.MseSourceBufferList(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSourceBufferRemoved(handler: (windows.media.core.MseSourceBufferList?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xff01695u, 0xfbb2u, 0x5e95u, 0x8ec7da17d8e99f16uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.MseSourceBufferList(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val buffers: windows.media.core.IVectorView_MseSourceBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMseSourceBufferList_10(ptr, out.ptr))
        out.value?.let { windows.media.core.IVectorView_MseSourceBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95fae8e7u, 0xa8e7u, 0x4ebfu, 0x8927145e940ba511uL)
    }
}

private fun abiIMseStreamSource_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMseStreamSource_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMseStreamSource_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMseStreamSource_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMseStreamSource_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMseStreamSource_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMseStreamSource_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMseStreamSource_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

val IID_IReference_MseTimeRange: CValue<GUID> get() = guidOf(0x2fffd101u, 0x16f8u, 0x596du, 0xa88e659b6f584641uL)

class IReference_MseTimeRange(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.media.core.MseTimeRange get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIReference_1_6_13134(ptr, out))
        windows.media.core.MseTimeRange.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2fffd101u, 0x16f8u, 0x596du, 0xa88e659b6f584641uL)
    }
}

private fun abiIMseStreamSource2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMseStreamSource2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMseStreamSourceStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class MseStreamSource(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Core.MseStreamSource"))
    fun onOpened(handler: (windows.media.core.MseStreamSource?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x724bf4efu, 0xde7au, 0x5dbdu, 0x815e522a87bc3344uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.MseStreamSource(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onEnded(handler: (windows.media.core.MseStreamSource?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x724bf4efu, 0xde7au, 0x5dbdu, 0x815e522a87bc3344uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.MseStreamSource(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onClosed(handler: (windows.media.core.MseStreamSource?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x724bf4efu, 0xde7au, 0x5dbdu, 0x815e522a87bc3344uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.MseStreamSource(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val sourceBuffers: windows.media.core.MseSourceBufferList? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMseStreamSource_12(ptr, out.ptr))
        out.value?.let { windows.media.core.MseSourceBufferList(it) }
    }
    val activeSourceBuffers: windows.media.core.MseSourceBufferList? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMseStreamSource_13(ptr, out.ptr))
        out.value?.let { windows.media.core.MseSourceBufferList(it) }
    }
    val readyState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMseStreamSource_14(ptr, out.ptr))
        out.value
    }
    var duration: windows.media.core.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMseStreamSource_15(ptr, out.ptr))
        out.value?.let { windows.media.core.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIMseStreamSource_16(ptr, q0))
        }
    fun addSourceBuffer(mimeType: String): windows.media.core.MseSourceBuffer? = memScoped {
        val h0 = hstringOf(mimeType)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMseStreamSource_17(ptr, h0, out.ptr))
        out.value?.let { windows.media.core.MseSourceBuffer(it) }
    }
    fun removeSourceBuffer(buffer: windows.media.core.MseSourceBuffer?): Unit = memScoped {
        checkHresult(abiIMseStreamSource_18(ptr, buffer?.ptr))
        Unit
    }
    fun endOfStream(status: Int): Unit = memScoped {
        checkHresult(abiIMseStreamSource_19(ptr, status))
        Unit
    }
    var liveSeekableRange: windows.media.core.IReference_MseTimeRange?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMseStreamSource2_6(query(this@MseStreamSource.ptr, guidOf(0x66f57d37u, 0xf9e7u, 0x418au, 0x9cdea020e956552buL)), out.ptr))
        out.value?.let { windows.media.core.IReference_MseTimeRange(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x2fffd101u, 0x16f8u, 0x596du, 0xa88e659b6f584641uL)) }
            checkHresult(abiIMseStreamSource2_7(query(this@MseStreamSource.ptr, guidOf(0x66f57d37u, 0xf9e7u, 0x418au, 0x9cdea020e956552buL)), q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0b4198du, 0x2f4u, 0x4923u, 0x88dd81bc3f360ffauL)
        fun isContentTypeSupported(contentType: String): Boolean = memScoped {
            val h0 = hstringOf(contentType)
            val out = alloc<UByteVar>()
            checkHresult(abiIMseStreamSourceStatics_6(factory("Windows.Media.Core.MseStreamSource", guidOf(0x465c679du, 0xd570u, 0x43ceu, 0xba210bff5f3fbd0auL)), h0, out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun abiISceneAnalysisEffect_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneAnalysisEffect_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneAnalysisEffect_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class SceneAnalysisEffect(ptr: COpaquePointer) : Inspectable(ptr) {
    val highDynamicRangeAnalyzer: windows.media.core.HighDynamicRangeControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISceneAnalysisEffect_6(ptr, out.ptr))
        out.value?.let { windows.media.core.HighDynamicRangeControl(it) }
    }
    var desiredAnalysisInterval: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISceneAnalysisEffect_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISceneAnalysisEffect_7(ptr, byValue(s0, 8L)))
        }
    fun onSceneAnalyzed(handler: (windows.media.core.SceneAnalysisEffect?, windows.media.core.SceneAnalyzedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x48630f8cu, 0xdbdeu, 0x569eu, 0xa0c87588d1d2bd03uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.SceneAnalysisEffect(it) }
            val p1 = lent(a1) { windows.media.core.SceneAnalyzedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun setProperties(configuration: Inspectable?): Unit = memScoped {
        val q0 = configuration?.let { query(it.ptr, guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)) }
        checkHresult(abiIMediaExtension_6_13233(query(this@SceneAnalysisEffect.ptr, guidOf(0x7915118u, 0x45dfu, 0x442bu, 0x8a3ff7826a6370abuL)), q0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc04ba319u, 0xca41u, 0x4813u, 0xbffd7b08b0ed2557uL)
    }
}

class SceneAnalysisEffectDefinition(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Core.SceneAnalysisEffectDefinition"))
    val activatableClassId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoEffectDefinition_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoEffectDefinition_7(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39f38cf0u, 0x8d0fu, 0x4f3eu, 0x84fc2d46a5297943uL)
    }
}

private fun abiISceneAnalysisEffectFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneAnalysisEffectFrame_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneAnalysisEffectFrame2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SceneAnalysisEffectFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    val frameControlValues: windows.media.capture.CapturedFrameControlValues? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISceneAnalysisEffectFrame_6(ptr, out.ptr))
        out.value?.let { windows.media.capture.CapturedFrameControlValues(it) }
    }
    val highDynamicRange: windows.media.core.HighDynamicRangeOutput? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISceneAnalysisEffectFrame_7(ptr, out.ptr))
        out.value?.let { windows.media.core.HighDynamicRangeOutput(it) }
    }
    val type: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrame_6_13241(query(this@SceneAnalysisEffectFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        takeHstring(out.value)
    }
    val isReadOnly: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaFrame_7_13242(query(this@SceneAnalysisEffectFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        out.value.toInt() != 0
    }
    var relativeTime: windows.media.core.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrame_9_13243(query(this@SceneAnalysisEffectFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        out.value?.let { windows.media.core.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIMediaFrame_8_13244(query(this@SceneAnalysisEffectFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), q0))
        }
    var systemRelativeTime: windows.media.core.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrame_11_13245(query(this@SceneAnalysisEffectFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        out.value?.let { windows.media.core.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIMediaFrame_10_13246(query(this@SceneAnalysisEffectFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), q0))
        }
    var duration: windows.media.core.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrame_13_13247(query(this@SceneAnalysisEffectFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        out.value?.let { windows.media.core.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIMediaFrame_12_13248(query(this@SceneAnalysisEffectFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), q0))
        }
    var isDiscontinuous: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaFrame_15_13249(query(this@SceneAnalysisEffectFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaFrame_14_13250(query(this@SceneAnalysisEffectFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), (if (value) 1 else 0).toUByte()))
        }
    val extendedProperties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrame_16_13251(query(this@SceneAnalysisEffectFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_13252(query(this@SceneAnalysisEffectFrame.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    val analysisRecommendation: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISceneAnalysisEffectFrame2_6(query(this@SceneAnalysisEffectFrame.ptr, guidOf(0x2d4e29beu, 0x61fu, 0x47aeu, 0x991502524b5f9a5fuL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8b10e4cu, 0x7fd9u, 0x42e1u, 0x85eb6572c297c987uL)
    }
}

object SceneAnalysisRecommendation {
    const val Standard: Int = 0
    const val Hdr: Int = 1
    const val LowLight: Int = 2
}

private fun abiISceneAnalyzedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SceneAnalyzedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val resultFrame: windows.media.core.SceneAnalysisEffectFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISceneAnalyzedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.core.SceneAnalysisEffectFrame(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x146b9588u, 0x2851u, 0x45e4u, 0xad5544cf8df8db4duL)
    }
}

private fun abiISpeechCue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechCue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Int32: CValue<GUID> get() = guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)

class IReference_Int32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_13134(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)
    }
}

private fun abiISpeechCue_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechCue_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechCue_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechCue_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpeechCue(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Core.SpeechCue"))
    var text: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechCue_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISpeechCue_7(ptr, h0))
        }
    var startPositionInInput: windows.media.core.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechCue_8(ptr, out.ptr))
        out.value?.let { windows.media.core.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiISpeechCue_9(ptr, q0))
        }
    var endPositionInInput: windows.media.core.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechCue_10(ptr, out.ptr))
        out.value?.let { windows.media.core.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiISpeechCue_11(ptr, q0))
        }
    var startTime: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaCue_7(query(this@SpeechCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMediaCue_6(query(this@SpeechCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), byValue(s0, 8L)))
        }
    var duration: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaCue_9(query(this@SpeechCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMediaCue_8(query(this@SpeechCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), byValue(s0, 8L)))
        }
    var id: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCue_11(query(this@SpeechCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaCue_10(query(this@SpeechCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaee254dcu, 0x1725u, 0x4badu, 0x8043a98499b017a2uL)
    }
}

object TimedMetadataKind {
    const val Caption: Int = 0
    const val Chapter: Int = 1
    const val Custom: Int = 2
    const val Data: Int = 3
    const val Description: Int = 4
    const val Subtitle: Int = 5
    const val ImageSubtitle: Int = 6
    const val Speech: Int = 7
}

private fun abiITimedMetadataStreamDescriptor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedMetadataStreamDescriptor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedMetadataStreamDescriptorFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class TimedMetadataStreamDescriptor(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(encodingProperties: windows.media.mediaproperties.TimedMetadataEncodingProperties?) : this(newTimedMetadataStreamDescriptor0(encodingProperties))
    val encodingProperties: windows.media.mediaproperties.TimedMetadataEncodingProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimedMetadataStreamDescriptor_6(query(this@TimedMetadataStreamDescriptor.ptr, guidOf(0x133336bfu, 0x296au, 0x463eu, 0x9ff901cd25691408uL)), out.ptr))
        out.value?.let { windows.media.mediaproperties.TimedMetadataEncodingProperties(it) }
    }
    fun copy(): windows.media.core.TimedMetadataStreamDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimedMetadataStreamDescriptor_7(query(this@TimedMetadataStreamDescriptor.ptr, guidOf(0x133336bfu, 0x296au, 0x463eu, 0x9ff901cd25691408uL)), out.ptr))
        out.value?.let { windows.media.core.TimedMetadataStreamDescriptor(it) }
    }
    var label: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamDescriptor2_7(query(this@TimedMetadataStreamDescriptor.ptr, guidOf(0x5073010fu, 0xe8b2u, 0x4071u, 0xb00bebf337a76b58uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaStreamDescriptor2_6(query(this@TimedMetadataStreamDescriptor.ptr, guidOf(0x5073010fu, 0xe8b2u, 0x4071u, 0xb00bebf337a76b58uL)), h0))
        }
    val isSelected: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaStreamDescriptor_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamDescriptor_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaStreamDescriptor_7(ptr, h0))
        }
    var language: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamDescriptor_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaStreamDescriptor_9(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80f16e6eu, 0x92f7u, 0x451eu, 0x97d2afd80742da70uL)
    }
}

private fun newTimedMetadataStreamDescriptor0(encodingProperties: windows.media.mediaproperties.TimedMetadataEncodingProperties?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiITimedMetadataStreamDescriptorFactory_6(factory("Windows.Media.Core.TimedMetadataStreamDescriptor", guidOf(0xc027de30u, 0x7362u, 0x4ff9u, 0x98b12dfd0b8d1caeuL)), encodingProperties?.ptr, out.ptr))
    out.value!!
}

val IID_IVectorView_IMediaCue: CValue<GUID> get() = guidOf(0x996421a1u, 0x625cu, 0x5d92u, 0xad688b3911d294b0uL)

class IVectorView_IMediaCue(ptr: COpaquePointer) : ComVector<windows.media.core.IMediaCue?>(ptr) {
    override operator fun get(index: UInt): windows.media.core.IMediaCue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_13167(ptr, index, out.ptr))
        out.value?.let { windows.media.core.IMediaCue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13168(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x996421a1u, 0x625cu, 0x5d92u, 0xad688b3911d294b0uL)
    }
}

private fun abiITimedMetadataTrack_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedMetadataTrack_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedMetadataTrack_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedMetadataTrack_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedMetadataTrack_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedMetadataTrack_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedMetadataTrack2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedMetadataTrack2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedMetadataTrackFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

class TimedMetadataTrack(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(id: String, language: String, kind: Int) : this(newTimedMetadataTrack0(id, language, kind))
    fun onCueEntered(handler: (windows.media.core.TimedMetadataTrack?, windows.media.core.MediaCueEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x4aac9411u, 0xc355u, 0x5c95u, 0x8c785a0f5ca1a54duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.TimedMetadataTrack(it) }
            val p1 = lent(a1) { windows.media.core.MediaCueEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCueExited(handler: (windows.media.core.TimedMetadataTrack?, windows.media.core.MediaCueEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x4aac9411u, 0xc355u, 0x5c95u, 0x8c785a0f5ca1a54duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.TimedMetadataTrack(it) }
            val p1 = lent(a1) { windows.media.core.MediaCueEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTrackFailed(handler: (windows.media.core.TimedMetadataTrack?, windows.media.core.TimedMetadataTrackFailedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x8dc73162u, 0x255bu, 0x532eu, 0xb0c79a6d70b4bb9euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.TimedMetadataTrack(it) }
            val p1 = lent(a1) { windows.media.core.TimedMetadataTrackFailedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val cues: windows.media.core.IVectorView_IMediaCue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimedMetadataTrack_12(ptr, out.ptr))
        out.value?.let { windows.media.core.IVectorView_IMediaCue(it) }
    }
    val activeCues: windows.media.core.IVectorView_IMediaCue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimedMetadataTrack_13(ptr, out.ptr))
        out.value?.let { windows.media.core.IVectorView_IMediaCue(it) }
    }
    val timedMetadataKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITimedMetadataTrack_14(ptr, out.ptr))
        out.value
    }
    val dispatchType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimedMetadataTrack_15(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun addCue(cue: Inspectable?): Unit = memScoped {
        val q0 = cue?.let { query(it.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)) }
        checkHresult(abiITimedMetadataTrack_16(ptr, q0))
        Unit
    }
    fun removeCue(cue: Inspectable?): Unit = memScoped {
        val q0 = cue?.let { query(it.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)) }
        checkHresult(abiITimedMetadataTrack_17(ptr, q0))
        Unit
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaTrack_6(query(this@TimedMetadataTrack.ptr, guidOf(0x3e1fafcu, 0xc931u, 0x491au, 0xb46bc10ee8c256b7uL)), out.ptr))
        takeHstring(out.value)
    }
    val language: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaTrack_7(query(this@TimedMetadataTrack.ptr, guidOf(0x3e1fafcu, 0xc931u, 0x491au, 0xb46bc10ee8c256b7uL)), out.ptr))
        takeHstring(out.value)
    }
    val trackKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaTrack_8(query(this@TimedMetadataTrack.ptr, guidOf(0x3e1fafcu, 0xc931u, 0x491au, 0xb46bc10ee8c256b7uL)), out.ptr))
        out.value
    }
    var label: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaTrack_10(query(this@TimedMetadataTrack.ptr, guidOf(0x3e1fafcu, 0xc931u, 0x491au, 0xb46bc10ee8c256b7uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaTrack_9(query(this@TimedMetadataTrack.ptr, guidOf(0x3e1fafcu, 0xc931u, 0x491au, 0xb46bc10ee8c256b7uL)), h0))
        }
    val playbackItem: windows.media.playback.MediaPlaybackItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimedMetadataTrack2_6(query(this@TimedMetadataTrack.ptr, guidOf(0x21b4b648u, 0x9f9du, 0x40bau, 0xa8f31a92753aef0buL)), out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackItem(it) }
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimedMetadataTrack2_7(query(this@TimedMetadataTrack.ptr, guidOf(0x21b4b648u, 0x9f9du, 0x40bau, 0xa8f31a92753aef0buL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e6aed9eu, 0xf67au, 0x49a9u, 0xb330cf03b0e9cf07uL)
    }
}

private fun newTimedMetadataTrack0(id: String, language: String, kind: Int): COpaquePointer = memScoped {
    val h0 = hstringOf(id)
    val h1 = hstringOf(language)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiITimedMetadataTrackFactory_6(factory("Windows.Media.Core.TimedMetadataTrack", guidOf(0x8dd57611u, 0x97b3u, 0x4e1fu, 0x852c0f482c81ad26uL)), h0, h1, kind, out.ptr))
    out.value!!
}

private fun abiITimedMetadataTrackError_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedMetadataTrackError_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TimedMetadataTrackError(ptr: COpaquePointer) : Inspectable(ptr) {
    val errorCode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITimedMetadataTrackError_6(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiITimedMetadataTrackError_7(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb3767915u, 0x4114u, 0x4819u, 0xb9d9dd76089e72f8uL)
    }
}

object TimedMetadataTrackErrorCode {
    const val None: Int = 0
    const val DataFormatError: Int = 1
    const val NetworkError: Int = 2
    const val InternalError: Int = 3
}

private fun abiITimedMetadataTrackFailedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TimedMetadataTrackFailedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val error: windows.media.core.TimedMetadataTrackError? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimedMetadataTrackFailedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.core.TimedMetadataTrackError(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa57fc9d1u, 0x6789u, 0x4d4du, 0xb07f84b4f31acb70uL)
    }
}

private fun abiITimedTextBouten_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextBouten_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITimedTextBouten_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextBouten_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiITimedTextBouten_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextBouten_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class TimedTextBouten(ptr: COpaquePointer) : Inspectable(ptr) {
    var type: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITimedTextBouten_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITimedTextBouten_7(ptr, value))
        }
    var color: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiITimedTextBouten_8(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiITimedTextBouten_9(ptr, byValue(s0, 4L)))
        }
    var position: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITimedTextBouten_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITimedTextBouten_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd9062783u, 0x5597u, 0x5092u, 0x820c8f738e0f774auL)
    }
}

object TimedTextBoutenPosition {
    const val Before: Int = 0
    const val After: Int = 1
    const val Outside: Int = 2
}

object TimedTextBoutenType {
    const val None: Int = 0
    const val Auto: Int = 1
    const val FilledCircle: Int = 2
    const val OpenCircle: Int = 3
    const val FilledDot: Int = 4
    const val OpenDot: Int = 5
    const val FilledSesame: Int = 6
    const val OpenSesame: Int = 7
}

private fun abiITimedTextCue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextCue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextCue_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextCue_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_TimedTextLine: CValue<GUID> get() = guidOf(0x284f0441u, 0xe96du, 0x58adu, 0x91887bf46514dfccuL)

private fun abiIVector_1_6_13446(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_13447(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_TimedTextLine: CValue<GUID> get() = guidOf(0x9532b5ccu, 0x73fcu, 0x5e3au, 0x8531794c30d7a1aeuL)

class IVectorView_TimedTextLine(ptr: COpaquePointer) : ComVector<windows.media.core.TimedTextLine?>(ptr) {
    override operator fun get(index: UInt): windows.media.core.TimedTextLine? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_13167(ptr, index, out.ptr))
        out.value?.let { windows.media.core.TimedTextLine(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13168(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9532b5ccu, 0x73fcu, 0x5e3au, 0x8531794c30d7a1aeuL)
    }
}

private fun abiIVector_1_8_13448(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_13449(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_13450(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_13451(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_13452(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_13453(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_13454(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_TimedTextLine(ptr: COpaquePointer) : ComVector<windows.media.core.TimedTextLine?>(ptr) {
    override operator fun get(index: UInt): windows.media.core.TimedTextLine? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_13446(ptr, index, out.ptr))
        out.value?.let { windows.media.core.TimedTextLine(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_13447(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.media.core.IVectorView_TimedTextLine? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_13448(ptr, out.ptr))
        out.value?.let { windows.media.core.IVectorView_TimedTextLine(it) }
    }
    operator fun set(index: UInt, value0: windows.media.core.TimedTextLine?): Unit = memScoped {
        checkHresult(abiIVector_1_10_13449(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.media.core.TimedTextLine?): Unit = memScoped {
        checkHresult(abiIVector_1_11_13450(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_13451(ptr, index))
        Unit
    }
    fun append(value0: windows.media.core.TimedTextLine?): Unit = memScoped {
        checkHresult(abiIVector_1_13_13452(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_13453(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_13454(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x284f0441u, 0xe96du, 0x58adu, 0x91887bf46514dfccuL)
    }
}

private fun abiITimedTextCue_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TimedTextCue(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Core.TimedTextCue"))
    var cueRegion: windows.media.core.TimedTextRegion?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimedTextCue_6(ptr, out.ptr))
        out.value?.let { windows.media.core.TimedTextRegion(it) }
    }
        set(value) = memScoped {
            checkHresult(abiITimedTextCue_7(ptr, value?.ptr))
        }
    var cueStyle: windows.media.core.TimedTextStyle?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimedTextCue_8(ptr, out.ptr))
        out.value?.let { windows.media.core.TimedTextStyle(it) }
    }
        set(value) = memScoped {
            checkHresult(abiITimedTextCue_9(ptr, value?.ptr))
        }
    val lines: windows.media.core.IVector_TimedTextLine? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimedTextCue_10(ptr, out.ptr))
        out.value?.let { windows.media.core.IVector_TimedTextLine(it) }
    }
    var startTime: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaCue_7(query(this@TimedTextCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMediaCue_6(query(this@TimedTextCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), byValue(s0, 8L)))
        }
    var duration: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaCue_9(query(this@TimedTextCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMediaCue_8(query(this@TimedTextCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), byValue(s0, 8L)))
        }
    var id: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCue_11(query(this@TimedTextCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaCue_10(query(this@TimedTextCue.ptr, guidOf(0xc7d15e5du, 0x59dcu, 0x431fu, 0xa0ee27744323b36duL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51c79e51u, 0x3b86u, 0x494du, 0xb359bb2ea7aca9a9uL)
    }
}

object TimedTextDisplayAlignment {
    const val Before: Int = 0
    const val After: Int = 1
    const val Center: Int = 2
}

data class TimedTextDouble(val value: Double, val unit: Int) {
    fun write(memory: COpaquePointer) {
        fieldAt<DoubleVar>(memory, 0L).value = value
        fieldAt<IntVar>(memory, 8L).value = unit
    }

    companion object {
        fun read(memory: COpaquePointer): TimedTextDouble = TimedTextDouble(fieldAt<DoubleVar>(memory, 0L).value, fieldAt<IntVar>(memory, 8L).value)
    }
}

object TimedTextFlowDirection {
    const val LeftToRight: Int = 0
    const val RightToLeft: Int = 1
}

object TimedTextFontStyle {
    const val Normal: Int = 0
    const val Oblique: Int = 1
    const val Italic: Int = 2
}

private fun abiITimedTextLine_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextLine_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_TimedTextSubformat: CValue<GUID> get() = guidOf(0x8786f392u, 0xf369u, 0x57eau, 0xa16e75870246a8c9uL)

val IID_IVectorView_TimedTextSubformat: CValue<GUID> get() = guidOf(0x411a0e26u, 0x42e2u, 0x5e65u, 0xb9c4980c4c3f31f7uL)

class IVectorView_TimedTextSubformat(ptr: COpaquePointer) : ComVector<windows.media.core.TimedTextSubformat?>(ptr) {
    override operator fun get(index: UInt): windows.media.core.TimedTextSubformat? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_13167(ptr, index, out.ptr))
        out.value?.let { windows.media.core.TimedTextSubformat(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13168(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x411a0e26u, 0x42e2u, 0x5e65u, 0xb9c4980c4c3f31f7uL)
    }
}

class IVector_TimedTextSubformat(ptr: COpaquePointer) : ComVector<windows.media.core.TimedTextSubformat?>(ptr) {
    override operator fun get(index: UInt): windows.media.core.TimedTextSubformat? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_13446(ptr, index, out.ptr))
        out.value?.let { windows.media.core.TimedTextSubformat(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_13447(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.media.core.IVectorView_TimedTextSubformat? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_13448(ptr, out.ptr))
        out.value?.let { windows.media.core.IVectorView_TimedTextSubformat(it) }
    }
    operator fun set(index: UInt, value0: windows.media.core.TimedTextSubformat?): Unit = memScoped {
        checkHresult(abiIVector_1_10_13449(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.media.core.TimedTextSubformat?): Unit = memScoped {
        checkHresult(abiIVector_1_11_13450(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_13451(ptr, index))
        Unit
    }
    fun append(value0: windows.media.core.TimedTextSubformat?): Unit = memScoped {
        checkHresult(abiIVector_1_13_13452(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_13453(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_13454(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8786f392u, 0xf369u, 0x57eau, 0xa16e75870246a8c9uL)
    }
}

private fun abiITimedTextLine_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TimedTextLine(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Core.TimedTextLine"))
    var text: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimedTextLine_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiITimedTextLine_7(ptr, h0))
        }
    val subformats: windows.media.core.IVector_TimedTextSubformat? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimedTextLine_8(ptr, out.ptr))
        out.value?.let { windows.media.core.IVector_TimedTextSubformat(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x978d7ce2u, 0x7308u, 0x4c66u, 0xbe5065777289f5dfuL)
    }
}

object TimedTextLineAlignment {
    const val Start: Int = 0
    const val End: Int = 1
    const val Center: Int = 2
}

data class TimedTextPadding(val before: Double, val after: Double, val start: Double, val end: Double, val unit: Int) {
    fun write(memory: COpaquePointer) {
        fieldAt<DoubleVar>(memory, 0L).value = before
        fieldAt<DoubleVar>(memory, 8L).value = after
        fieldAt<DoubleVar>(memory, 16L).value = start
        fieldAt<DoubleVar>(memory, 24L).value = end
        fieldAt<IntVar>(memory, 32L).value = unit
    }

    companion object {
        fun read(memory: COpaquePointer): TimedTextPadding = TimedTextPadding(fieldAt<DoubleVar>(memory, 0L).value, fieldAt<DoubleVar>(memory, 8L).value, fieldAt<DoubleVar>(memory, 16L).value, fieldAt<DoubleVar>(memory, 24L).value, fieldAt<IntVar>(memory, 32L).value)
    }
}

private fun abiITimedTextRegion_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextRegion_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextRegion_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextRegion_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiITimedTextRegion_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextRegion_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiITimedTextRegion_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextRegion_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiITimedTextRegion_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextRegion_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITimedTextRegion_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextRegion_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITimedTextRegion_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextRegion_19(self: COpaquePointer?, a0: Long): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiITimedTextRegion_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextRegion_21(self: COpaquePointer?, a0: UByte): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITimedTextRegion_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextRegion_23(self: COpaquePointer?, a0: Long): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiITimedTextRegion_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextRegion_25(self: COpaquePointer?, a0: Int): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITimedTextRegion_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextRegion_27(self: COpaquePointer?, a0: Int): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITimedTextRegion_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextRegion_29(self: COpaquePointer?, a0: Int): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class TimedTextRegion(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Core.TimedTextRegion"))
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimedTextRegion_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiITimedTextRegion_7(ptr, h0))
        }
    var position: windows.media.core.TimedTextPoint
        get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiITimedTextRegion_8(ptr, out))
        windows.media.core.TimedTextPoint.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(3)
            value.write(s0)
            checkHresult(abiITimedTextRegion_9(ptr, byValue(s0, 24L)))
        }
    var extent: windows.media.core.TimedTextSize
        get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiITimedTextRegion_10(ptr, out))
        windows.media.core.TimedTextSize.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(3)
            value.write(s0)
            checkHresult(abiITimedTextRegion_11(ptr, byValue(s0, 24L)))
        }
    var background: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiITimedTextRegion_12(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiITimedTextRegion_13(ptr, byValue(s0, 4L)))
        }
    var writingMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITimedTextRegion_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITimedTextRegion_15(ptr, value))
        }
    var displayAlignment: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITimedTextRegion_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITimedTextRegion_17(ptr, value))
        }
    var lineHeight: windows.media.core.TimedTextDouble
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiITimedTextRegion_18(ptr, out))
        windows.media.core.TimedTextDouble.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiITimedTextRegion_19(ptr, byValue(s0, 16L)))
        }
    var isOverflowClipped: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITimedTextRegion_20(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiITimedTextRegion_21(ptr, (if (value) 1 else 0).toUByte()))
        }
    var padding: windows.media.core.TimedTextPadding
        get() = memScoped {
        val out = allocArray<LongVar>(5)
        checkHresult(abiITimedTextRegion_22(ptr, out))
        windows.media.core.TimedTextPadding.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(5)
            value.write(s0)
            checkHresult(abiITimedTextRegion_23(ptr, byValue(s0, 40L)))
        }
    var textWrapping: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITimedTextRegion_24(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITimedTextRegion_25(ptr, value))
        }
    var zIndex: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITimedTextRegion_26(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITimedTextRegion_27(ptr, value))
        }
    var scrollMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITimedTextRegion_28(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITimedTextRegion_29(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ed0881fu, 0x8a06u, 0x4222u, 0x9f59b21bf40124b4uL)
    }
}

private fun abiITimedTextRuby_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextRuby_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextRuby_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextRuby_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITimedTextRuby_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextRuby_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITimedTextRuby_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextRuby_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class TimedTextRuby(ptr: COpaquePointer) : Inspectable(ptr) {
    var text: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimedTextRuby_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiITimedTextRuby_7(ptr, h0))
        }
    var position: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITimedTextRuby_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITimedTextRuby_9(ptr, value))
        }
    var align: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITimedTextRuby_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITimedTextRuby_11(ptr, value))
        }
    var reserve: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITimedTextRuby_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITimedTextRuby_13(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10335c29u, 0x5b3cu, 0x5693u, 0x9959d05a0bd24628uL)
    }
}

object TimedTextRubyAlign {
    const val Center: Int = 0
    const val Start: Int = 1
    const val End: Int = 2
    const val SpaceAround: Int = 3
    const val SpaceBetween: Int = 4
    const val WithBase: Int = 5
}

object TimedTextRubyPosition {
    const val Before: Int = 0
    const val After: Int = 1
    const val Outside: Int = 2
}

object TimedTextRubyReserve {
    const val None: Int = 0
    const val Before: Int = 1
    const val After: Int = 2
    const val Both: Int = 3
    const val Outside: Int = 4
}

object TimedTextScrollMode {
    const val Popon: Int = 0
    const val Rollup: Int = 1
}

private fun abiITimedTextSourceStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITimedTextSourceStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITimedTextSourceStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITimedTextSourceStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITimedTextSourceStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITimedTextSourceStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITimedTextSourceStatics2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiITimedTextSourceStatics2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class TimedTextSource(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onResolved(handler: (windows.media.core.TimedTextSource?, windows.media.core.TimedTextSourceResolveResultEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x220562au, 0x5de4u, 0x5ad2u, 0xac206cd26f111745uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.TimedTextSource(it) }
            val p1 = lent(a1) { windows.media.core.TimedTextSourceResolveResultEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc4ed9ba6u, 0x101fu, 0x404du, 0xa94982f33fcd93b7uL)
        fun createFromStream(stream: Inspectable?): windows.media.core.TimedTextSource? = memScoped {
            val q0 = stream?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITimedTextSourceStatics_6(factory("Windows.Media.Core.TimedTextSource", guidOf(0x7e311853u, 0x9abau, 0x4ac4u, 0xbb982fb176c3bfdduL)), q0, out.ptr))
            out.value?.let { windows.media.core.TimedTextSource(it) }
        }
    
        fun createFromUri(uri: windows.foundation.Uri?): windows.media.core.TimedTextSource? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITimedTextSourceStatics_7(factory("Windows.Media.Core.TimedTextSource", guidOf(0x7e311853u, 0x9abau, 0x4ac4u, 0xbb982fb176c3bfdduL)), uri?.ptr, out.ptr))
            out.value?.let { windows.media.core.TimedTextSource(it) }
        }
    
        fun createFromStream(stream: Inspectable?, defaultLanguage: String): windows.media.core.TimedTextSource? = memScoped {
            val q0 = stream?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val h1 = hstringOf(defaultLanguage)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITimedTextSourceStatics_8(factory("Windows.Media.Core.TimedTextSource", guidOf(0x7e311853u, 0x9abau, 0x4ac4u, 0xbb982fb176c3bfdduL)), q0, h1, out.ptr))
            out.value?.let { windows.media.core.TimedTextSource(it) }
        }
    
        fun createFromUri(uri: windows.foundation.Uri?, defaultLanguage: String): windows.media.core.TimedTextSource? = memScoped {
            val h1 = hstringOf(defaultLanguage)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITimedTextSourceStatics_9(factory("Windows.Media.Core.TimedTextSource", guidOf(0x7e311853u, 0x9abau, 0x4ac4u, 0xbb982fb176c3bfdduL)), uri?.ptr, h1, out.ptr))
            out.value?.let { windows.media.core.TimedTextSource(it) }
        }
    
        fun createFromStreamWithIndex(stream: Inspectable?, indexStream: Inspectable?): windows.media.core.TimedTextSource? = memScoped {
            val q0 = stream?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q1 = indexStream?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITimedTextSourceStatics2_6(factory("Windows.Media.Core.TimedTextSource", guidOf(0xb66b7602u, 0x923eu, 0x43fau, 0x9633587075812db5uL)), q0, q1, out.ptr))
            out.value?.let { windows.media.core.TimedTextSource(it) }
        }
    
        fun createFromUriWithIndex(uri: windows.foundation.Uri?, indexUri: windows.foundation.Uri?): windows.media.core.TimedTextSource? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITimedTextSourceStatics2_7(factory("Windows.Media.Core.TimedTextSource", guidOf(0xb66b7602u, 0x923eu, 0x43fau, 0x9633587075812db5uL)), uri?.ptr, indexUri?.ptr, out.ptr))
            out.value?.let { windows.media.core.TimedTextSource(it) }
        }
    
        fun createFromStreamWithIndex(stream: Inspectable?, indexStream: Inspectable?, defaultLanguage: String): windows.media.core.TimedTextSource? = memScoped {
            val q0 = stream?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q1 = indexStream?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val h2 = hstringOf(defaultLanguage)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITimedTextSourceStatics2_8(factory("Windows.Media.Core.TimedTextSource", guidOf(0xb66b7602u, 0x923eu, 0x43fau, 0x9633587075812db5uL)), q0, q1, h2, out.ptr))
            out.value?.let { windows.media.core.TimedTextSource(it) }
        }
    
        fun createFromUriWithIndex(uri: windows.foundation.Uri?, indexUri: windows.foundation.Uri?, defaultLanguage: String): windows.media.core.TimedTextSource? = memScoped {
            val h2 = hstringOf(defaultLanguage)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITimedTextSourceStatics2_9(factory("Windows.Media.Core.TimedTextSource", guidOf(0xb66b7602u, 0x923eu, 0x43fau, 0x9633587075812db5uL)), uri?.ptr, indexUri?.ptr, h2, out.ptr))
            out.value?.let { windows.media.core.TimedTextSource(it) }
        }
    
    }
}

private fun abiITimedTextSourceResolveResultEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextSourceResolveResultEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TimedTextSourceResolveResultEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val error: windows.media.core.TimedMetadataTrackError? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimedTextSourceResolveResultEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.core.TimedMetadataTrackError(it) }
    }
    val tracks: windows.media.core.IVectorView_TimedMetadataTrack? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimedTextSourceResolveResultEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.media.core.IVectorView_TimedMetadataTrack(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x48907c9cu, 0xdcd8u, 0x4c33u, 0x9ad36cdce7b1c566uL)
    }
}

private fun abiITimedTextStyle_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextStyle_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextStyle_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextStyle_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextStyle_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextStyle_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiITimedTextStyle_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextStyle_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITimedTextStyle_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextStyle_15(self: COpaquePointer?, a0: Long): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiITimedTextStyle_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextStyle_17(self: COpaquePointer?, a0: Long): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiITimedTextStyle_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextStyle_19(self: COpaquePointer?, a0: UByte): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITimedTextStyle_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextStyle_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITimedTextStyle_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextStyle_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITimedTextStyle_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextStyle_25(self: COpaquePointer?, a0: Long): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiITimedTextStyle_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextStyle_27(self: COpaquePointer?, a0: Long): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiITimedTextStyle_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextStyle_29(self: COpaquePointer?, a0: Long): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiITimedTextStyle2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextStyle2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITimedTextStyle2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextStyle2_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITimedTextStyle2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextStyle2_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITimedTextStyle2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextStyle2_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITimedTextStyle3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextStyle3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextStyle3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextStyle3_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITimedTextStyle3_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextStyle3_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

class TimedTextStyle(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Core.TimedTextStyle"))
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimedTextStyle_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiITimedTextStyle_7(ptr, h0))
        }
    var fontFamily: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimedTextStyle_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiITimedTextStyle_9(ptr, h0))
        }
    var fontSize: windows.media.core.TimedTextDouble
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiITimedTextStyle_10(ptr, out))
        windows.media.core.TimedTextDouble.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiITimedTextStyle_11(ptr, byValue(s0, 16L)))
        }
    var fontWeight: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITimedTextStyle_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITimedTextStyle_13(ptr, value))
        }
    var foreground: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiITimedTextStyle_14(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiITimedTextStyle_15(ptr, byValue(s0, 4L)))
        }
    var background: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiITimedTextStyle_16(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiITimedTextStyle_17(ptr, byValue(s0, 4L)))
        }
    var isBackgroundAlwaysShown: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITimedTextStyle_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiITimedTextStyle_19(ptr, (if (value) 1 else 0).toUByte()))
        }
    var flowDirection: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITimedTextStyle_20(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITimedTextStyle_21(ptr, value))
        }
    var lineAlignment: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITimedTextStyle_22(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITimedTextStyle_23(ptr, value))
        }
    var outlineColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiITimedTextStyle_24(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiITimedTextStyle_25(ptr, byValue(s0, 4L)))
        }
    var outlineThickness: windows.media.core.TimedTextDouble
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiITimedTextStyle_26(ptr, out))
        windows.media.core.TimedTextDouble.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiITimedTextStyle_27(ptr, byValue(s0, 16L)))
        }
    var outlineRadius: windows.media.core.TimedTextDouble
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiITimedTextStyle_28(ptr, out))
        windows.media.core.TimedTextDouble.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiITimedTextStyle_29(ptr, byValue(s0, 16L)))
        }
    var fontStyle: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITimedTextStyle2_6(query(this@TimedTextStyle.ptr, guidOf(0x655f492du, 0x6111u, 0x4787u, 0x89cc686fece57e14uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITimedTextStyle2_7(query(this@TimedTextStyle.ptr, guidOf(0x655f492du, 0x6111u, 0x4787u, 0x89cc686fece57e14uL)), value))
        }
    var isUnderlineEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITimedTextStyle2_8(query(this@TimedTextStyle.ptr, guidOf(0x655f492du, 0x6111u, 0x4787u, 0x89cc686fece57e14uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiITimedTextStyle2_9(query(this@TimedTextStyle.ptr, guidOf(0x655f492du, 0x6111u, 0x4787u, 0x89cc686fece57e14uL)), (if (value) 1 else 0).toUByte()))
        }
    var isLineThroughEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITimedTextStyle2_10(query(this@TimedTextStyle.ptr, guidOf(0x655f492du, 0x6111u, 0x4787u, 0x89cc686fece57e14uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiITimedTextStyle2_11(query(this@TimedTextStyle.ptr, guidOf(0x655f492du, 0x6111u, 0x4787u, 0x89cc686fece57e14uL)), (if (value) 1 else 0).toUByte()))
        }
    var isOverlineEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITimedTextStyle2_12(query(this@TimedTextStyle.ptr, guidOf(0x655f492du, 0x6111u, 0x4787u, 0x89cc686fece57e14uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiITimedTextStyle2_13(query(this@TimedTextStyle.ptr, guidOf(0x655f492du, 0x6111u, 0x4787u, 0x89cc686fece57e14uL)), (if (value) 1 else 0).toUByte()))
        }
    val ruby: windows.media.core.TimedTextRuby? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimedTextStyle3_6(query(this@TimedTextStyle.ptr, guidOf(0xf803f93bu, 0x3e99u, 0x595eu, 0xbbb778a2fa13c270uL)), out.ptr))
        out.value?.let { windows.media.core.TimedTextRuby(it) }
    }
    val bouten: windows.media.core.TimedTextBouten? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimedTextStyle3_7(query(this@TimedTextStyle.ptr, guidOf(0xf803f93bu, 0x3e99u, 0x595eu, 0xbbb778a2fa13c270uL)), out.ptr))
        out.value?.let { windows.media.core.TimedTextBouten(it) }
    }
    var isTextCombined: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITimedTextStyle3_8(query(this@TimedTextStyle.ptr, guidOf(0xf803f93bu, 0x3e99u, 0x595eu, 0xbbb778a2fa13c270uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiITimedTextStyle3_9(query(this@TimedTextStyle.ptr, guidOf(0xf803f93bu, 0x3e99u, 0x595eu, 0xbbb778a2fa13c270uL)), (if (value) 1 else 0).toUByte()))
        }
    var fontAngleInDegrees: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiITimedTextStyle3_10(query(this@TimedTextStyle.ptr, guidOf(0xf803f93bu, 0x3e99u, 0x595eu, 0xbbb778a2fa13c270uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITimedTextStyle3_11(query(this@TimedTextStyle.ptr, guidOf(0xf803f93bu, 0x3e99u, 0x595eu, 0xbbb778a2fa13c270uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1bb2384du, 0xa825u, 0x40c2u, 0xa7f5281eaedf3b55uL)
    }
}

private fun abiITimedTextSubformat_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextSubformat_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITimedTextSubformat_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextSubformat_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITimedTextSubformat_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedTextSubformat_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TimedTextSubformat(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Core.TimedTextSubformat"))
    var startIndex: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITimedTextSubformat_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITimedTextSubformat_7(ptr, value))
        }
    var length: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITimedTextSubformat_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITimedTextSubformat_9(ptr, value))
        }
    var subformatStyle: windows.media.core.TimedTextStyle?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimedTextSubformat_10(ptr, out.ptr))
        out.value?.let { windows.media.core.TimedTextStyle(it) }
    }
        set(value) = memScoped {
            checkHresult(abiITimedTextSubformat_11(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd713502fu, 0x3261u, 0x4722u, 0xa0c2b937b2390f14uL)
    }
}

object TimedTextUnit {
    const val Pixels: Int = 0
    const val Percentage: Int = 1
}

object TimedTextWeight {
    const val Normal: Int = 400
    const val Bold: Int = 700
}

object TimedTextWrapping {
    const val NoWrap: Int = 0
    const val Wrap: Int = 1
}

object TimedTextWritingMode {
    const val LeftRightTopBottom: Int = 0
    const val RightLeftTopBottom: Int = 1
    const val TopBottomRightLeft: Int = 2
    const val TopBottomLeftRight: Int = 3
    const val LeftRight: Int = 4
    const val RightLeft: Int = 5
    const val TopBottom: Int = 6
}

private fun abiIVideoStabilizationEffect_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoStabilizationEffect_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVideoStabilizationEffect_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class VideoStabilizationEffect(ptr: COpaquePointer) : Inspectable(ptr) {
    var enabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVideoStabilizationEffect_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVideoStabilizationEffect_6(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun onEnabledChanged(handler: (windows.media.core.VideoStabilizationEffect?, windows.media.core.VideoStabilizationEffectEnabledChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x897592e2u, 0xbfccu, 0x5f16u, 0x88342c9c4f20559buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.VideoStabilizationEffect(it) }
            val p1 = lent(a1) { windows.media.core.VideoStabilizationEffectEnabledChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun getRecommendedStreamConfiguration(controller: windows.media.devices.VideoDeviceController?, desiredProperties: windows.media.mediaproperties.VideoEncodingProperties?): windows.media.capture.VideoStreamConfiguration? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoStabilizationEffect_10(ptr, controller?.ptr, desiredProperties?.ptr, out.ptr))
        out.value?.let { windows.media.capture.VideoStreamConfiguration(it) }
    }
    fun setProperties(configuration: Inspectable?): Unit = memScoped {
        val q0 = configuration?.let { query(it.ptr, guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)) }
        checkHresult(abiIMediaExtension_6_13233(query(this@VideoStabilizationEffect.ptr, guidOf(0x7915118u, 0x45dfu, 0x442bu, 0x8a3ff7826a6370abuL)), q0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x808a650u, 0x9698u, 0x4e57u, 0x877bbd7cb2ee0f8auL)
    }
}

class VideoStabilizationEffectDefinition(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Core.VideoStabilizationEffectDefinition"))
    val activatableClassId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoEffectDefinition_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoEffectDefinition_7(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39f38cf0u, 0x8d0fu, 0x4f3eu, 0x84fc2d46a5297943uL)
    }
}

private fun abiIVideoStabilizationEffectEnabledChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VideoStabilizationEffectEnabledChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val reason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVideoStabilizationEffectEnabledChangedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x187eff28u, 0x67bbu, 0x4713u, 0xb9004168da164529uL)
    }
}

object VideoStabilizationEffectEnabledChangedReason {
    const val Programmatic: Int = 0
    const val PixelRateTooHigh: Int = 1
    const val RunningSlowly: Int = 2
}

private fun abiIVideoStreamDescriptor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoStreamDescriptor2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoStreamDescriptorFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class VideoStreamDescriptor(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(encodingProperties: windows.media.mediaproperties.VideoEncodingProperties?) : this(newVideoStreamDescriptor0(encodingProperties))
    val encodingProperties: windows.media.mediaproperties.VideoEncodingProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoStreamDescriptor_6(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.VideoEncodingProperties(it) }
    }
    val isSelected: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaStreamDescriptor_6(query(this@VideoStreamDescriptor.ptr, guidOf(0x80f16e6eu, 0x92f7u, 0x451eu, 0x97d2afd80742da70uL)), out.ptr))
        out.value.toInt() != 0
    }
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamDescriptor_8(query(this@VideoStreamDescriptor.ptr, guidOf(0x80f16e6eu, 0x92f7u, 0x451eu, 0x97d2afd80742da70uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaStreamDescriptor_7(query(this@VideoStreamDescriptor.ptr, guidOf(0x80f16e6eu, 0x92f7u, 0x451eu, 0x97d2afd80742da70uL)), h0))
        }
    var language: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamDescriptor_10(query(this@VideoStreamDescriptor.ptr, guidOf(0x80f16e6eu, 0x92f7u, 0x451eu, 0x97d2afd80742da70uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaStreamDescriptor_9(query(this@VideoStreamDescriptor.ptr, guidOf(0x80f16e6eu, 0x92f7u, 0x451eu, 0x97d2afd80742da70uL)), h0))
        }
    var label: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaStreamDescriptor2_7(query(this@VideoStreamDescriptor.ptr, guidOf(0x5073010fu, 0xe8b2u, 0x4071u, 0xb00bebf337a76b58uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaStreamDescriptor2_6(query(this@VideoStreamDescriptor.ptr, guidOf(0x5073010fu, 0xe8b2u, 0x4071u, 0xb00bebf337a76b58uL)), h0))
        }
    fun copy(): windows.media.core.VideoStreamDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoStreamDescriptor2_6(query(this@VideoStreamDescriptor.ptr, guidOf(0x8b306e10u, 0x453eu, 0x4088u, 0x832dc36fa4f94af3uL)), out.ptr))
        out.value?.let { windows.media.core.VideoStreamDescriptor(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12ee0d55u, 0x9c2bu, 0x4440u, 0x80572c7a90f0cbecuL)
    }
}

private fun newVideoStreamDescriptor0(encodingProperties: windows.media.mediaproperties.VideoEncodingProperties?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIVideoStreamDescriptorFactory_6(factory("Windows.Media.Core.VideoStreamDescriptor", guidOf(0x494ef6d1u, 0xbb75u, 0x43d2u, 0x9e5e7b79a3afced4uL)), encodingProperties?.ptr, out.ptr))
    out.value!!
}

private fun abiIVideoTrack_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoTrack_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoTrack_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoTrack_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VideoTrack(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaTrack_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val language: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaTrack_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val trackKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaTrack_8(ptr, out.ptr))
        out.value
    }
    var label: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaTrack_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaTrack_9(ptr, h0))
        }
    fun onOpenFailed(handler: (windows.media.core.VideoTrack?, windows.media.core.VideoTrackOpenFailedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@VideoTrack.ptr, guidOf(0x99f3b7f3u, 0xe298u, 0x4396u, 0xbb6aa51be6a2a20auL)), 6, 7, delegate2(guidOf(0xb1e4bd43u, 0x541bu, 0x53f3u, 0xad6cddaac4813023uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.core.VideoTrack(it) }
            val p1 = lent(a1) { windows.media.core.VideoTrackOpenFailedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun getEncodingProperties(): windows.media.mediaproperties.VideoEncodingProperties? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoTrack_8(query(this@VideoTrack.ptr, guidOf(0x99f3b7f3u, 0xe298u, 0x4396u, 0xbb6aa51be6a2a20auL)), out.ptr))
        out.value?.let { windows.media.mediaproperties.VideoEncodingProperties(it) }
    }
    val playbackItem: windows.media.playback.MediaPlaybackItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoTrack_9(query(this@VideoTrack.ptr, guidOf(0x99f3b7f3u, 0xe298u, 0x4396u, 0xbb6aa51be6a2a20auL)), out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackItem(it) }
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoTrack_10(query(this@VideoTrack.ptr, guidOf(0x99f3b7f3u, 0xe298u, 0x4396u, 0xbb6aa51be6a2a20auL)), out.ptr))
        takeHstring(out.value)
    }
    val supportInfo: windows.media.core.VideoTrackSupportInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoTrack_11(query(this@VideoTrack.ptr, guidOf(0x99f3b7f3u, 0xe298u, 0x4396u, 0xbb6aa51be6a2a20auL)), out.ptr))
        out.value?.let { windows.media.core.VideoTrackSupportInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e1fafcu, 0xc931u, 0x491au, 0xb46bc10ee8c256b7uL)
    }
}

private fun abiIVideoTrackOpenFailedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VideoTrackOpenFailedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVideoTrackOpenFailedEventArgs_6(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7679e231u, 0x4f9u, 0x4c82u, 0xa4ee8602c8bb4754uL)
    }
}

private fun abiIVideoTrackSupportInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoTrackSupportInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VideoTrackSupportInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val decoderStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVideoTrackSupportInfo_6(ptr, out.ptr))
        out.value
    }
    val mediaSourceStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVideoTrackSupportInfo_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4bb534a0u, 0xfc5fu, 0x450du, 0x8ff0778d590486deuL)
    }
}

