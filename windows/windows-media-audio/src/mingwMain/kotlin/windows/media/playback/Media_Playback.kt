@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.playback

import kotlinx.cinterop.*
import windows.runtime.*

object AutoLoadedDisplayPropertyKind {
    const val None: Int = 0
    const val MusicOrVideo: Int = 1
    const val Music: Int = 2
    const val Video: Int = 3
}

private fun abiIBackgroundMediaPlayerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundMediaPlayerStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundMediaPlayerStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundMediaPlayerStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundMediaPlayerStatics_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class BackgroundMediaPlayer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val current: windows.media.playback.MediaPlayer? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBackgroundMediaPlayerStatics_6(factory("Windows.Media.Playback.BackgroundMediaPlayer", guidOf(0x856ddbc1u, 0x55f7u, 0x471fu, 0xa0f268ac4c904592uL)), out.ptr))
            out.value?.let { windows.media.playback.MediaPlayer(it) }
        }
    
        fun onMessageReceivedFromBackground(handler: (Inspectable?, windows.media.playback.MediaPlayerDataReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Media.Playback.BackgroundMediaPlayer", guidOf(0x856ddbc1u, 0x55f7u, 0x471fu, 0xa0f268ac4c904592uL)), 7, 8, delegate2(guidOf(0x78fc818u, 0x19f5u, 0x5b8au, 0xac8225193bea56eeuL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.media.playback.MediaPlayerDataReceivedEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onMessageReceivedFromForeground(handler: (Inspectable?, windows.media.playback.MediaPlayerDataReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Media.Playback.BackgroundMediaPlayer", guidOf(0x856ddbc1u, 0x55f7u, 0x471fu, 0xa0f268ac4c904592uL)), 9, 10, delegate2(guidOf(0x78fc818u, 0x19f5u, 0x5b8au, 0xac8225193bea56eeuL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.media.playback.MediaPlayerDataReceivedEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun sendMessageToBackground(value0: windows.foundation.collections.ValueSet?): Unit = memScoped {
            checkHresult(abiIBackgroundMediaPlayerStatics_11(factory("Windows.Media.Playback.BackgroundMediaPlayer", guidOf(0x856ddbc1u, 0x55f7u, 0x471fu, 0xa0f268ac4c904592uL)), value0?.ptr))
            Unit
        }
    
        fun sendMessageToForeground(value0: windows.foundation.collections.ValueSet?): Unit = memScoped {
            checkHresult(abiIBackgroundMediaPlayerStatics_12(factory("Windows.Media.Playback.BackgroundMediaPlayer", guidOf(0x856ddbc1u, 0x55f7u, 0x471fu, 0xa0f268ac4c904592uL)), value0?.ptr))
            Unit
        }
    
        fun isMediaPlaying(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIBackgroundMediaPlayerStatics_13(factory("Windows.Media.Playback.BackgroundMediaPlayer", guidOf(0x856ddbc1u, 0x55f7u, 0x471fu, 0xa0f268ac4c904592uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun shutdown(): Unit = memScoped {
            checkHresult(abiIBackgroundMediaPlayerStatics_14(factory("Windows.Media.Playback.BackgroundMediaPlayer", guidOf(0x856ddbc1u, 0x55f7u, 0x471fu, 0xa0f268ac4c904592uL))))
            Unit
        }
    
    }
}

private fun abiICurrentMediaPlaybackItemChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrentMediaPlaybackItemChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrentMediaPlaybackItemChangedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CurrentMediaPlaybackItemChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val newItem: windows.media.playback.MediaPlaybackItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICurrentMediaPlaybackItemChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackItem(it) }
    }
    val oldItem: windows.media.playback.MediaPlaybackItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICurrentMediaPlaybackItemChangedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackItem(it) }
    }
    val reason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICurrentMediaPlaybackItemChangedEventArgs2_6(query(this@CurrentMediaPlaybackItemChangedEventArgs.ptr, guidOf(0x1d80a51eu, 0x996eu, 0x40a9u, 0xbe48e66ec90b2b7duL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1743a892u, 0x5c43u, 0x4a15u, 0x967a572d2d0f26c6uL)
    }
}

object FailedMediaStreamKind {
    const val Unknown: Int = 0
    const val Audio: Int = 1
    const val Video: Int = 2
}

private fun abiIMediaEnginePlaybackSource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEnginePlaybackSource_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IMediaEnginePlaybackSource(ptr: COpaquePointer) : Inspectable(ptr) {
    val currentItem: windows.media.playback.MediaPlaybackItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaEnginePlaybackSource_6(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackItem(it) }
    }
    fun setPlaybackSource(source: Inspectable?): Unit = memScoped {
        val q0 = source?.let { query(it.ptr, guidOf(0xef9dc2bcu, 0x9317u, 0x4696u, 0xb0512bad643177b5uL)) }
        checkHresult(abiIMediaEnginePlaybackSource_7(ptr, q0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c1d0ba7u, 0x3856u, 0x48b9u, 0x8dc6244bf107bf8cuL)
    }
}

class IMediaPlaybackSource(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef9dc2bcu, 0x9317u, 0x4696u, 0xb0512bad643177b5uL)
    }
}

private fun abiIMediaBreak_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_TimeSpan: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)

private fun abiIReference_1_6_14756(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_TimeSpan(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_14756(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)
    }
}

private fun abiIMediaBreak_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaBreak_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaBreak_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaBreak_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaBreak_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaBreakFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMediaBreakFactory_7(self: COpaquePointer?, a0: Int, a1: Long, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class MediaBreak(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(insertionMethod: Int) : this(newMediaBreak0(insertionMethod))
    constructor(insertionMethod: Int, presentationPosition: windows.foundation.TimeSpan) : this(newMediaBreak1(insertionMethod, presentationPosition))
    val playbackList: windows.media.playback.MediaPlaybackList? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaBreak_6(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackList(it) }
    }
    val presentationPosition: windows.media.playback.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaBreak_7(ptr, out.ptr))
        out.value?.let { windows.media.playback.IReference_TimeSpan(it) }
    }
    val insertionMethod: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaBreak_8(ptr, out.ptr))
        out.value
    }
    val customProperties: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaBreak_9(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    var canStart: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaBreak_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaBreak_11(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x714be270u, 0xdefu, 0x4ebcu, 0xa4896b34930e1558uL)
    }
}

private fun newMediaBreak0(insertionMethod: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMediaBreakFactory_6(factory("Windows.Media.Playback.MediaBreak", guidOf(0x4516e002u, 0x18e0u, 0x4079u, 0x8b5fd33495c15d2euL)), insertionMethod, out.ptr))
    out.value!!
}

private fun newMediaBreak1(insertionMethod: Int, presentationPosition: windows.foundation.TimeSpan): COpaquePointer = memScoped {
    val s1 = allocArray<LongVar>(1)
    presentationPosition.write(s1)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMediaBreakFactory_7(factory("Windows.Media.Playback.MediaBreak", guidOf(0x4516e002u, 0x18e0u, 0x4079u, 0x8b5fd33495c15d2euL)), insertionMethod, byValue(s1, 8L), out.ptr))
    out.value!!
}

private fun abiIMediaBreakEndedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaBreakEndedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val mediaBreak: windows.media.playback.MediaBreak? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaBreakEndedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaBreak(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x32b93276u, 0x1c5du, 0x4feeu, 0x8732236dc3a88580uL)
    }
}

object MediaBreakInsertionMethod {
    const val Interrupt: Int = 0
    const val Replace: Int = 1
}

private fun abiIMediaBreakManager_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaBreakManager_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaBreakManager_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaBreakManager_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class MediaBreakManager(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onBreaksSeekedOver(handler: (windows.media.playback.MediaBreakManager?, windows.media.playback.MediaBreakSeekedOverEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xa6954c30u, 0x99dcu, 0x5f84u, 0xb4827d0692c0277buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaBreakManager(it) }
            val p1 = lent(a1) { windows.media.playback.MediaBreakSeekedOverEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onBreakStarted(handler: (windows.media.playback.MediaBreakManager?, windows.media.playback.MediaBreakStartedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x4bf2cca1u, 0xcd9du, 0x5d88u, 0x9e471881201bb72duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaBreakManager(it) }
            val p1 = lent(a1) { windows.media.playback.MediaBreakStartedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onBreakEnded(handler: (windows.media.playback.MediaBreakManager?, windows.media.playback.MediaBreakEndedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x4afafa9u, 0xd83au, 0x5ccbu, 0x8cab82c9d92a19abuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaBreakManager(it) }
            val p1 = lent(a1) { windows.media.playback.MediaBreakEndedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onBreakSkipped(handler: (windows.media.playback.MediaBreakManager?, windows.media.playback.MediaBreakSkippedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xc530fa5du, 0x1a56u, 0x582au, 0xa2541b1ae17b8d2duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaBreakManager(it) }
            val p1 = lent(a1) { windows.media.playback.MediaBreakSkippedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val currentBreak: windows.media.playback.MediaBreak? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaBreakManager_14(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaBreak(it) }
    }
    val playbackSession: windows.media.playback.MediaPlaybackSession? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaBreakManager_15(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackSession(it) }
    }
    fun playBreak(value0: windows.media.playback.MediaBreak?): Unit = memScoped {
        checkHresult(abiIMediaBreakManager_16(ptr, value0?.ptr))
        Unit
    }
    fun skipCurrentBreak(): Unit = memScoped {
        checkHresult(abiIMediaBreakManager_17(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa854ddb1u, 0xfeb4u, 0x4d9bu, 0x9d970fdbe58e5e39uL)
    }
}

private fun abiIMediaBreakSchedule_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaBreakSchedule_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_MediaBreak: CValue<GUID> get() = guidOf(0xc296f3f9u, 0x1268u, 0x59a2u, 0xb7c32f588ed4a017uL)

private fun abiIVectorView_1_6_14771(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_14772(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_MediaBreak(ptr: COpaquePointer) : ComVector<windows.media.playback.MediaBreak?>(ptr) {
    override operator fun get(index: UInt): windows.media.playback.MediaBreak? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14771(ptr, index, out.ptr))
        out.value?.let { windows.media.playback.MediaBreak(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14772(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc296f3f9u, 0x1268u, 0x59a2u, 0xb7c32f588ed4a017uL)
    }
}

private fun abiIMediaBreakSchedule_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaBreakSchedule_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaBreakSchedule_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaBreakSchedule_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaBreakSchedule_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaBreakSchedule_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaBreakSchedule(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onScheduleChanged(handler: (windows.media.playback.MediaBreakSchedule?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x3c57acbfu, 0xca07u, 0x586au, 0x8adb8047dc9165a6uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaBreakSchedule(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun insertMidrollBreak(mediaBreak: windows.media.playback.MediaBreak?): Unit = memScoped {
        checkHresult(abiIMediaBreakSchedule_8(ptr, mediaBreak?.ptr))
        Unit
    }
    fun removeMidrollBreak(mediaBreak: windows.media.playback.MediaBreak?): Unit = memScoped {
        checkHresult(abiIMediaBreakSchedule_9(ptr, mediaBreak?.ptr))
        Unit
    }
    val midrollBreaks: windows.media.playback.IVectorView_MediaBreak? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaBreakSchedule_10(ptr, out.ptr))
        out.value?.let { windows.media.playback.IVectorView_MediaBreak(it) }
    }
    var prerollBreak: windows.media.playback.MediaBreak?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaBreakSchedule_12(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaBreak(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMediaBreakSchedule_11(ptr, value?.ptr))
        }
    var postrollBreak: windows.media.playback.MediaBreak?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaBreakSchedule_14(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaBreak(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMediaBreakSchedule_13(ptr, value?.ptr))
        }
    val playbackItem: windows.media.playback.MediaPlaybackItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaBreakSchedule_15(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackItem(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa19a5813u, 0x98b6u, 0x41d8u, 0x83daf971d22b7bbauL)
    }
}

private fun abiIMediaBreakSeekedOverEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaBreakSeekedOverEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaBreakSeekedOverEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaBreakSeekedOverEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val seekedOverBreaks: windows.media.playback.IVectorView_MediaBreak? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaBreakSeekedOverEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.playback.IVectorView_MediaBreak(it) }
    }
    val oldPosition: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaBreakSeekedOverEventArgs_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val newPosition: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaBreakSeekedOverEventArgs_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5aa6746u, 0x606u, 0x4492u, 0xb9d3c3c8fde0a4eauL)
    }
}

private fun abiIMediaBreakSkippedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaBreakSkippedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val mediaBreak: windows.media.playback.MediaBreak? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaBreakSkippedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaBreak(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ee94c05u, 0x2f54u, 0x4a3eu, 0xa3ab24c3b270b4a3uL)
    }
}

private fun abiIMediaBreakStartedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaBreakStartedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val mediaBreak: windows.media.playback.MediaBreak? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaBreakStartedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaBreak(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa87efe71u, 0xdfd4u, 0x454au, 0x956e0a4a648395f8uL)
    }
}

object MediaCommandEnablingRule {
    const val Auto: Int = 0
    const val Always: Int = 1
    const val Never: Int = 2
}

private fun abiIMediaItemDisplayProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaItemDisplayProperties_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMediaItemDisplayProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaItemDisplayProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaItemDisplayProperties_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaItemDisplayProperties_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaItemDisplayProperties_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class MediaItemDisplayProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    var type: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaItemDisplayProperties_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaItemDisplayProperties_7(ptr, value))
        }
    val musicProperties: windows.media.MusicDisplayProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaItemDisplayProperties_8(ptr, out.ptr))
        out.value?.let { windows.media.MusicDisplayProperties(it) }
    }
    val videoProperties: windows.media.VideoDisplayProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaItemDisplayProperties_9(ptr, out.ptr))
        out.value?.let { windows.media.VideoDisplayProperties(it) }
    }
    var thumbnail: windows.storage.streams.RandomAccessStreamReference?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaItemDisplayProperties_10(ptr, out.ptr))
        out.value?.let { windows.storage.streams.RandomAccessStreamReference(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMediaItemDisplayProperties_11(ptr, value?.ptr))
        }
    fun clearAll(): Unit = memScoped {
        checkHresult(abiIMediaItemDisplayProperties_12(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e3c1b48u, 0x7097u, 0x4384u, 0xa217c1291dfa8c16uL)
    }
}

val IID_IIterator_AudioTrack: CValue<GUID> get() = guidOf(0x138064efu, 0x8693u, 0x5303u, 0x8a75eba494d06342uL)

private fun abiIIterator_1_6_14791(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_14792(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_14793(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_AudioTrack(ptr: COpaquePointer) : ComIterator<windows.media.core.AudioTrack?>(ptr) {
    override val current: windows.media.core.AudioTrack? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_14791(ptr, out.ptr))
        out.value?.let { windows.media.core.AudioTrack(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_14792(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_14793(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x138064efu, 0x8693u, 0x5303u, 0x8a75eba494d06342uL)
    }
}

private fun abiIIterable_1_6_14794(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISingleSelectMediaTrackList_9_14795(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISingleSelectMediaTrackList_8_14796(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class MediaPlaybackAudioTrackList(ptr: COpaquePointer) : ComVector<windows.media.core.AudioTrack?>(ptr) {
    override operator fun get(index: UInt): windows.media.core.AudioTrack? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14771(ptr, index, out.ptr))
        out.value?.let { windows.media.core.AudioTrack(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14772(ptr, out.ptr))
        out.value
    }
    fun first(): windows.media.playback.IIterator_AudioTrack? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_14794(query(this@MediaPlaybackAudioTrackList.ptr, guidOf(0xb3be50a8u, 0x9856u, 0x5656u, 0xab6dcd58f9de0a4fuL)), out.ptr))
        out.value?.let { windows.media.playback.IIterator_AudioTrack(it) }
    }
    fun onSelectedIndexChanged(handler: (windows.media.core.ISingleSelectMediaTrackList?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MediaPlaybackAudioTrackList.ptr, guidOf(0x77206f1fu, 0xc34fu, 0x494fu, 0x80772bad9ff4ecf1uL)), 6, 7, delegate2(guidOf(0x21eb6e39u, 0x728au, 0x56a9u, 0x8dce062ba4c81bf5uL)) { a0, a1 ->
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
        checkHresult(abiISingleSelectMediaTrackList_9_14795(query(this@MediaPlaybackAudioTrackList.ptr, guidOf(0x77206f1fu, 0xc34fu, 0x494fu, 0x80772bad9ff4ecf1uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISingleSelectMediaTrackList_8_14796(query(this@MediaPlaybackAudioTrackList.ptr, guidOf(0x77206f1fu, 0xc34fu, 0x494fu, 0x80772bad9ff4ecf1uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe71ffa4au, 0x14a7u, 0x5068u, 0x891c6e717af8bf8duL)
    }
}

private fun abiIMediaPlaybackCommandManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManager_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaPlaybackCommandManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManager_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManager_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManager_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManager_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManager_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManager_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManager_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManager_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManager_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaPlaybackCommandManager(ptr: COpaquePointer) : Inspectable(ptr) {
    var isEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlaybackCommandManager_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlaybackCommandManager_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    val mediaPlayer: windows.media.playback.MediaPlayer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackCommandManager_8(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlayer(it) }
    }
    val playBehavior: windows.media.playback.MediaPlaybackCommandManagerCommandBehavior? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackCommandManager_9(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackCommandManagerCommandBehavior(it) }
    }
    val pauseBehavior: windows.media.playback.MediaPlaybackCommandManagerCommandBehavior? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackCommandManager_10(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackCommandManagerCommandBehavior(it) }
    }
    val nextBehavior: windows.media.playback.MediaPlaybackCommandManagerCommandBehavior? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackCommandManager_11(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackCommandManagerCommandBehavior(it) }
    }
    val previousBehavior: windows.media.playback.MediaPlaybackCommandManagerCommandBehavior? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackCommandManager_12(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackCommandManagerCommandBehavior(it) }
    }
    val fastForwardBehavior: windows.media.playback.MediaPlaybackCommandManagerCommandBehavior? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackCommandManager_13(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackCommandManagerCommandBehavior(it) }
    }
    val rewindBehavior: windows.media.playback.MediaPlaybackCommandManagerCommandBehavior? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackCommandManager_14(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackCommandManagerCommandBehavior(it) }
    }
    val shuffleBehavior: windows.media.playback.MediaPlaybackCommandManagerCommandBehavior? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackCommandManager_15(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackCommandManagerCommandBehavior(it) }
    }
    val autoRepeatModeBehavior: windows.media.playback.MediaPlaybackCommandManagerCommandBehavior? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackCommandManager_16(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackCommandManagerCommandBehavior(it) }
    }
    val positionBehavior: windows.media.playback.MediaPlaybackCommandManagerCommandBehavior? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackCommandManager_17(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackCommandManagerCommandBehavior(it) }
    }
    val rateBehavior: windows.media.playback.MediaPlaybackCommandManagerCommandBehavior? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackCommandManager_18(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackCommandManagerCommandBehavior(it) }
    }
    fun onPlayReceived(handler: (windows.media.playback.MediaPlaybackCommandManager?, windows.media.playback.MediaPlaybackCommandManagerPlayReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 19, 20, delegate2(guidOf(0x76d59f7cu, 0xedf3u, 0x5ddeu, 0x95296f806bdb1fcbuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackCommandManager(it) }
            val p1 = lent(a1) { windows.media.playback.MediaPlaybackCommandManagerPlayReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPauseReceived(handler: (windows.media.playback.MediaPlaybackCommandManager?, windows.media.playback.MediaPlaybackCommandManagerPauseReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 21, 22, delegate2(guidOf(0x79eb2ad3u, 0x781u, 0x5f64u, 0xb0cd31e1145d109fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackCommandManager(it) }
            val p1 = lent(a1) { windows.media.playback.MediaPlaybackCommandManagerPauseReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onNextReceived(handler: (windows.media.playback.MediaPlaybackCommandManager?, windows.media.playback.MediaPlaybackCommandManagerNextReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 23, 24, delegate2(guidOf(0xce41af40u, 0x93a6u, 0x52bfu, 0x9cad4d5fffd10ee0uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackCommandManager(it) }
            val p1 = lent(a1) { windows.media.playback.MediaPlaybackCommandManagerNextReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPreviousReceived(handler: (windows.media.playback.MediaPlaybackCommandManager?, windows.media.playback.MediaPlaybackCommandManagerPreviousReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 25, 26, delegate2(guidOf(0x25726db4u, 0x8913u, 0x5967u, 0x90eb10f09f30dd33uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackCommandManager(it) }
            val p1 = lent(a1) { windows.media.playback.MediaPlaybackCommandManagerPreviousReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onFastForwardReceived(handler: (windows.media.playback.MediaPlaybackCommandManager?, windows.media.playback.MediaPlaybackCommandManagerFastForwardReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 27, 28, delegate2(guidOf(0xd7cd6ce3u, 0x516fu, 0x5b34u, 0xbeaf3ee90b622872uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackCommandManager(it) }
            val p1 = lent(a1) { windows.media.playback.MediaPlaybackCommandManagerFastForwardReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRewindReceived(handler: (windows.media.playback.MediaPlaybackCommandManager?, windows.media.playback.MediaPlaybackCommandManagerRewindReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 29, 30, delegate2(guidOf(0x3c37e026u, 0x8d0bu, 0x5d73u, 0xa6509f18abbc353duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackCommandManager(it) }
            val p1 = lent(a1) { windows.media.playback.MediaPlaybackCommandManagerRewindReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onShuffleReceived(handler: (windows.media.playback.MediaPlaybackCommandManager?, windows.media.playback.MediaPlaybackCommandManagerShuffleReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 31, 32, delegate2(guidOf(0x6c972f91u, 0xf626u, 0x5799u, 0xba865e941f0202c8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackCommandManager(it) }
            val p1 = lent(a1) { windows.media.playback.MediaPlaybackCommandManagerShuffleReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onAutoRepeatModeReceived(handler: (windows.media.playback.MediaPlaybackCommandManager?, windows.media.playback.MediaPlaybackCommandManagerAutoRepeatModeReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 33, 34, delegate2(guidOf(0x824845b8u, 0xc5dfu, 0x560bu, 0xa722c15b25d4463auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackCommandManager(it) }
            val p1 = lent(a1) { windows.media.playback.MediaPlaybackCommandManagerAutoRepeatModeReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPositionReceived(handler: (windows.media.playback.MediaPlaybackCommandManager?, windows.media.playback.MediaPlaybackCommandManagerPositionReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 35, 36, delegate2(guidOf(0xd863b1c4u, 0x7442u, 0x53c4u, 0x94d220d8973df585uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackCommandManager(it) }
            val p1 = lent(a1) { windows.media.playback.MediaPlaybackCommandManagerPositionReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRateReceived(handler: (windows.media.playback.MediaPlaybackCommandManager?, windows.media.playback.MediaPlaybackCommandManagerRateReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 37, 38, delegate2(guidOf(0x3f8a8ea1u, 0xff9au, 0x5613u, 0x984633799f6b8c8auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackCommandManager(it) }
            val p1 = lent(a1) { windows.media.playback.MediaPlaybackCommandManagerRateReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5acee5a6u, 0x5cb6u, 0x4a5au, 0x8521cc86b1c1ed37uL)
    }
}

private fun abiIMediaPlaybackCommandManagerAutoRepeatModeReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManagerAutoRepeatModeReceivedEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaPlaybackCommandManagerAutoRepeatModeReceivedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManagerAutoRepeatModeReceivedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaPlaybackCommandManagerAutoRepeatModeReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlaybackCommandManagerAutoRepeatModeReceivedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlaybackCommandManagerAutoRepeatModeReceivedEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    val autoRepeatMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaPlaybackCommandManagerAutoRepeatModeReceivedEventArgs_8(ptr, out.ptr))
        out.value
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackCommandManagerAutoRepeatModeReceivedEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d6f4f23u, 0x5230u, 0x4411u, 0xa0e9bad94c2a045cuL)
    }
}

private fun abiIMediaPlaybackCommandManagerCommandBehavior_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManagerCommandBehavior_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManagerCommandBehavior_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManagerCommandBehavior_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class MediaPlaybackCommandManagerCommandBehavior(ptr: COpaquePointer) : Inspectable(ptr) {
    val commandManager: windows.media.playback.MediaPlaybackCommandManager? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackCommandManagerCommandBehavior_6(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackCommandManager(it) }
    }
    val isEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlaybackCommandManagerCommandBehavior_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var enablingRule: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaPlaybackCommandManagerCommandBehavior_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlaybackCommandManagerCommandBehavior_9(ptr, value))
        }
    fun onIsEnabledChanged(handler: (windows.media.playback.MediaPlaybackCommandManagerCommandBehavior?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x2675973au, 0xeb2du, 0x56a1u, 0x82a0340b0ff041e6uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackCommandManagerCommandBehavior(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x786c1e78u, 0xce78u, 0x4a10u, 0xafd6843fcbb90c2euL)
    }
}

private fun abiIMediaPlaybackCommandManagerFastForwardReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManagerFastForwardReceivedEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaPlaybackCommandManagerFastForwardReceivedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaPlaybackCommandManagerFastForwardReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlaybackCommandManagerFastForwardReceivedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlaybackCommandManagerFastForwardReceivedEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackCommandManagerFastForwardReceivedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30f064d9u, 0xb491u, 0x4d0au, 0xbc213098bd1332e9uL)
    }
}

private fun abiIMediaPlaybackCommandManagerNextReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManagerNextReceivedEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaPlaybackCommandManagerNextReceivedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaPlaybackCommandManagerNextReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlaybackCommandManagerNextReceivedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlaybackCommandManagerNextReceivedEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackCommandManagerNextReceivedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe1504433u, 0xa2b0u, 0x45d4u, 0xb9de5f42ac14a839uL)
    }
}

private fun abiIMediaPlaybackCommandManagerPauseReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManagerPauseReceivedEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaPlaybackCommandManagerPauseReceivedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaPlaybackCommandManagerPauseReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlaybackCommandManagerPauseReceivedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlaybackCommandManagerPauseReceivedEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackCommandManagerPauseReceivedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ceccd1cu, 0xc25cu, 0x4221u, 0xb16cc3c98ce012d6uL)
    }
}

private fun abiIMediaPlaybackCommandManagerPlayReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManagerPlayReceivedEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaPlaybackCommandManagerPlayReceivedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaPlaybackCommandManagerPlayReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlaybackCommandManagerPlayReceivedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlaybackCommandManagerPlayReceivedEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackCommandManagerPlayReceivedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9af0004eu, 0x578bu, 0x4c56u, 0xa00616159d888a48uL)
    }
}

private fun abiIMediaPlaybackCommandManagerPositionReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManagerPositionReceivedEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaPlaybackCommandManagerPositionReceivedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManagerPositionReceivedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaPlaybackCommandManagerPositionReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlaybackCommandManagerPositionReceivedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlaybackCommandManagerPositionReceivedEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    val position: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaPlaybackCommandManagerPositionReceivedEventArgs_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackCommandManagerPositionReceivedEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5591a754u, 0xd627u, 0x4bddu, 0xa90d86a015b24902uL)
    }
}

private fun abiIMediaPlaybackCommandManagerPreviousReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManagerPreviousReceivedEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaPlaybackCommandManagerPreviousReceivedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaPlaybackCommandManagerPreviousReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlaybackCommandManagerPreviousReceivedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlaybackCommandManagerPreviousReceivedEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackCommandManagerPreviousReceivedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x525e3081u, 0x4632u, 0x4f76u, 0x99b1d771623f6287uL)
    }
}

private fun abiIMediaPlaybackCommandManagerRateReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManagerRateReceivedEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaPlaybackCommandManagerRateReceivedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManagerRateReceivedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaPlaybackCommandManagerRateReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlaybackCommandManagerRateReceivedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlaybackCommandManagerRateReceivedEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    val playbackRate: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMediaPlaybackCommandManagerRateReceivedEventArgs_8(ptr, out.ptr))
        out.value
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackCommandManagerRateReceivedEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18ea3939u, 0x4a16u, 0x4169u, 0x8b053eb9f5ff78ebuL)
    }
}

private fun abiIMediaPlaybackCommandManagerRewindReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManagerRewindReceivedEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaPlaybackCommandManagerRewindReceivedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaPlaybackCommandManagerRewindReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlaybackCommandManagerRewindReceivedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlaybackCommandManagerRewindReceivedEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackCommandManagerRewindReceivedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f085947u, 0xa3c0u, 0x425du, 0xaaef97ba7898b141uL)
    }
}

private fun abiIMediaPlaybackCommandManagerShuffleReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManagerShuffleReceivedEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaPlaybackCommandManagerShuffleReceivedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackCommandManagerShuffleReceivedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaPlaybackCommandManagerShuffleReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlaybackCommandManagerShuffleReceivedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlaybackCommandManagerShuffleReceivedEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    val isShuffleRequested: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlaybackCommandManagerShuffleReceivedEventArgs_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackCommandManagerShuffleReceivedEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50a05cefu, 0x63eeu, 0x4a96u, 0xb7b5fee08b9ff90cuL)
    }
}

private fun abiIMediaPlaybackItem_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackItem_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackItem_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackItem_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackItem2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackItem2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackItem2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackItem2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackItem2_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaPlaybackItem2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackItem2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackItem3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackItem3_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaPlaybackItem3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackItem3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackItem3_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMediaPlaybackItemFactory2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIMediaPlaybackItemFactory2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Long, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiIMediaPlaybackItemFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaPlaybackItemStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class MediaPlaybackItem(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(source: windows.media.core.MediaSource?, startTime: windows.foundation.TimeSpan) : this(newMediaPlaybackItem0(source, startTime))
    constructor(source: windows.media.core.MediaSource?, startTime: windows.foundation.TimeSpan, durationLimit: windows.foundation.TimeSpan) : this(newMediaPlaybackItem1(source, startTime, durationLimit))
    constructor(source: windows.media.core.MediaSource?) : this(newMediaPlaybackItem0(source))
    fun onAudioTracksChanged(handler: (windows.media.playback.MediaPlaybackItem?, windows.foundation.collections.IVectorChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x2dd51918u, 0x4525u, 0x5be5u, 0xa6c1409bc72863a6uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackItem(it) }
            val p1 = lent(a1) { windows.foundation.collections.IVectorChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onVideoTracksChanged(handler: (windows.media.playback.MediaPlaybackItem?, windows.foundation.collections.IVectorChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x2dd51918u, 0x4525u, 0x5be5u, 0xa6c1409bc72863a6uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackItem(it) }
            val p1 = lent(a1) { windows.foundation.collections.IVectorChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTimedMetadataTracksChanged(handler: (windows.media.playback.MediaPlaybackItem?, windows.foundation.collections.IVectorChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x2dd51918u, 0x4525u, 0x5be5u, 0xa6c1409bc72863a6uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackItem(it) }
            val p1 = lent(a1) { windows.foundation.collections.IVectorChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val source: windows.media.core.MediaSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackItem_12(ptr, out.ptr))
        out.value?.let { windows.media.core.MediaSource(it) }
    }
    val audioTracks: windows.media.playback.MediaPlaybackAudioTrackList? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackItem_13(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackAudioTrackList(it) }
    }
    val videoTracks: windows.media.playback.MediaPlaybackVideoTrackList? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackItem_14(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackVideoTrackList(it) }
    }
    val timedMetadataTracks: windows.media.playback.MediaPlaybackTimedMetadataTrackList? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackItem_15(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackTimedMetadataTrackList(it) }
    }
    val breakSchedule: windows.media.playback.MediaBreakSchedule? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackItem2_6(query(this@MediaPlaybackItem.ptr, guidOf(0xd859d171u, 0xd7efu, 0x4b81u, 0xac1ff40493cbb091uL)), out.ptr))
        out.value?.let { windows.media.playback.MediaBreakSchedule(it) }
    }
    val startTime: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaPlaybackItem2_7(query(this@MediaPlaybackItem.ptr, guidOf(0xd859d171u, 0xd7efu, 0x4b81u, 0xac1ff40493cbb091uL)), out))
        windows.foundation.TimeSpan.read(out)
    }
    val durationLimit: windows.media.playback.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackItem2_8(query(this@MediaPlaybackItem.ptr, guidOf(0xd859d171u, 0xd7efu, 0x4b81u, 0xac1ff40493cbb091uL)), out.ptr))
        out.value?.let { windows.media.playback.IReference_TimeSpan(it) }
    }
    var canSkip: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlaybackItem2_9(query(this@MediaPlaybackItem.ptr, guidOf(0xd859d171u, 0xd7efu, 0x4b81u, 0xac1ff40493cbb091uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlaybackItem2_10(query(this@MediaPlaybackItem.ptr, guidOf(0xd859d171u, 0xd7efu, 0x4b81u, 0xac1ff40493cbb091uL)), (if (value) 1 else 0).toUByte()))
        }
    fun getDisplayProperties(): windows.media.playback.MediaItemDisplayProperties? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackItem2_11(query(this@MediaPlaybackItem.ptr, guidOf(0xd859d171u, 0xd7efu, 0x4b81u, 0xac1ff40493cbb091uL)), out.ptr))
        out.value?.let { windows.media.playback.MediaItemDisplayProperties(it) }
    }
    fun applyDisplayProperties(value0: windows.media.playback.MediaItemDisplayProperties?): Unit = memScoped {
        checkHresult(abiIMediaPlaybackItem2_12(query(this@MediaPlaybackItem.ptr, guidOf(0xd859d171u, 0xd7efu, 0x4b81u, 0xac1ff40493cbb091uL)), value0?.ptr))
        Unit
    }
    var isDisabledInPlaybackList: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlaybackItem3_6(query(this@MediaPlaybackItem.ptr, guidOf(0xd328220u, 0xb80au, 0x4d09u, 0x9ff8f87094a1c831uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlaybackItem3_7(query(this@MediaPlaybackItem.ptr, guidOf(0xd328220u, 0xb80au, 0x4d09u, 0x9ff8f87094a1c831uL)), (if (value) 1 else 0).toUByte()))
        }
    val totalDownloadProgress: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMediaPlaybackItem3_8(query(this@MediaPlaybackItem.ptr, guidOf(0xd328220u, 0xb80au, 0x4d09u, 0x9ff8f87094a1c831uL)), out.ptr))
        out.value
    }
    var autoLoadedDisplayProperties: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaPlaybackItem3_9(query(this@MediaPlaybackItem.ptr, guidOf(0xd328220u, 0xb80au, 0x4d09u, 0x9ff8f87094a1c831uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlaybackItem3_10(query(this@MediaPlaybackItem.ptr, guidOf(0xd328220u, 0xb80au, 0x4d09u, 0x9ff8f87094a1c831uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x47097d2u, 0xe4afu, 0x48abu, 0xb2836929e674ece2uL)
        fun findFromMediaSource(source: windows.media.core.MediaSource?): windows.media.playback.MediaPlaybackItem? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaPlaybackItemStatics_6(factory("Windows.Media.Playback.MediaPlaybackItem", guidOf(0x4b1be7f4u, 0x4345u, 0x403cu, 0x8a67f5de91df4c86uL)), source?.ptr, out.ptr))
            out.value?.let { windows.media.playback.MediaPlaybackItem(it) }
        }
    
    }
}

private fun newMediaPlaybackItem0(source: windows.media.core.MediaSource?, startTime: windows.foundation.TimeSpan): COpaquePointer = memScoped {
    val s1 = allocArray<LongVar>(1)
    startTime.write(s1)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMediaPlaybackItemFactory2_6(factory("Windows.Media.Playback.MediaPlaybackItem", guidOf(0xd77cdf3au, 0xb947u, 0x4972u, 0xb35dadfb931a71e6uL)), source?.ptr, byValue(s1, 8L), out.ptr))
    out.value!!
}

private fun newMediaPlaybackItem1(source: windows.media.core.MediaSource?, startTime: windows.foundation.TimeSpan, durationLimit: windows.foundation.TimeSpan): COpaquePointer = memScoped {
    val s1 = allocArray<LongVar>(1)
    startTime.write(s1)
    val s2 = allocArray<LongVar>(1)
    durationLimit.write(s2)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMediaPlaybackItemFactory2_7(factory("Windows.Media.Playback.MediaPlaybackItem", guidOf(0xd77cdf3au, 0xb947u, 0x4972u, 0xb35dadfb931a71e6uL)), source?.ptr, byValue(s1, 8L), byValue(s2, 8L), out.ptr))
    out.value!!
}

private fun newMediaPlaybackItem0(source: windows.media.core.MediaSource?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMediaPlaybackItemFactory_6(factory("Windows.Media.Playback.MediaPlaybackItem", guidOf(0x7133fce1u, 0x1769u, 0x4ff9u, 0xa7c138d2c4d42360uL)), source?.ptr, out.ptr))
    out.value!!
}

object MediaPlaybackItemChangedReason {
    const val InitialItem: Int = 0
    const val EndOfStream: Int = 1
    const val Error: Int = 2
    const val AppRequested: Int = 3
}

private fun abiIMediaPlaybackItemError_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackItemError_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaPlaybackItemError(ptr: COpaquePointer) : Inspectable(ptr) {
    val errorCode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaPlaybackItemError_6(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaPlaybackItemError_7(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69fbef2bu, 0xdcd6u, 0x4df9u, 0xa450dbf4c6f1c2c2uL)
    }
}

object MediaPlaybackItemErrorCode {
    const val None: Int = 0
    const val Aborted: Int = 1
    const val NetworkError: Int = 2
    const val DecodeError: Int = 3
    const val SourceNotSupportedError: Int = 4
    const val EncryptionError: Int = 5
}

private fun abiIMediaPlaybackItemFailedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackItemFailedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaPlaybackItemFailedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val item: windows.media.playback.MediaPlaybackItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackItemFailedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackItem(it) }
    }
    val error: windows.media.playback.MediaPlaybackItemError? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackItemFailedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackItemError(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7703134au, 0xe9a7u, 0x47c3u, 0x862cc656d30683d4uL)
    }
}

private fun abiIMediaPlaybackItemOpenedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaPlaybackItemOpenedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val item: windows.media.playback.MediaPlaybackItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackItemOpenedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackItem(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcbd9bd82u, 0x3037u, 0x4fbeu, 0xae8f39fc39edf4efuL)
    }
}

val IID_IObservableVector_MediaPlaybackItem: CValue<GUID> get() = guidOf(0xfabf4843u, 0x39ebu, 0x5c3du, 0xa12bfca189b46e8euL)

class IObservableVector_MediaPlaybackItem(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onVectorChanged(handler: (windows.media.playback.IObservableVector_MediaPlaybackItem?, windows.foundation.collections.IVectorChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x891bdddeu, 0x6bf3u, 0x5d1fu, 0x80ab5a342a16a0bbuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.IObservableVector_MediaPlaybackItem(it) }
            val p1 = lent(a1) { windows.foundation.collections.IVectorChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfabf4843u, 0x39ebu, 0x5c3du, 0xa12bfca189b46e8euL)
    }
}

private fun abiIMediaPlaybackList_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackList_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackList_14(self: COpaquePointer?, a0: UByte): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaPlaybackList_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackList_16(self: COpaquePointer?, a0: UByte): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaPlaybackList_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackList_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackList_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackList_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackList_21(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMediaPlaybackList2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackList2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackList2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackList2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_MediaPlaybackItem: CValue<GUID> get() = guidOf(0xb6a4c9feu, 0xc73du, 0x5ebau, 0xb5ab6f8deaca30b9uL)

class IVectorView_MediaPlaybackItem(ptr: COpaquePointer) : ComVector<windows.media.playback.MediaPlaybackItem?>(ptr) {
    override operator fun get(index: UInt): windows.media.playback.MediaPlaybackItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14771(ptr, index, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14772(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6a4c9feu, 0xc73du, 0x5ebau, 0xb5ab6f8deaca30b9uL)
    }
}

private fun abiIMediaPlaybackList2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_MediaPlaybackItem: CValue<GUID> get() = guidOf(0x8b8ab4a4u, 0x253u, 0x56e9u, 0xa23294e335aefa8fuL)

val IID_IIterator_MediaPlaybackItem: CValue<GUID> get() = guidOf(0xab074059u, 0x8c08u, 0x53e7u, 0x965402d2598fff55uL)

class IIterator_MediaPlaybackItem(ptr: COpaquePointer) : ComIterator<windows.media.playback.MediaPlaybackItem?>(ptr) {
    override val current: windows.media.playback.MediaPlaybackItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_14791(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackItem(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_14792(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_14793(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab074059u, 0x8c08u, 0x53e7u, 0x965402d2598fff55uL)
    }
}

class IIterable_MediaPlaybackItem(ptr: COpaquePointer) : ComIterable<windows.media.playback.MediaPlaybackItem?>(ptr) {
    override fun first(): windows.media.playback.IIterator_MediaPlaybackItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_14794(ptr, out.ptr))
        out.value?.let { windows.media.playback.IIterator_MediaPlaybackItem(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8b8ab4a4u, 0x253u, 0x56e9u, 0xa23294e335aefa8fuL)
    }
}

private fun abiIMediaPlaybackList2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_UInt32: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)

class IReference_UInt32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIReference_1_6_14756(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)
    }
}

private fun abiIMediaPlaybackList3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackList3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaPlaybackList(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Playback.MediaPlaybackList"))
    fun onItemFailed(handler: (windows.media.playback.MediaPlaybackList?, windows.media.playback.MediaPlaybackItemFailedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x23319e7du, 0x34b1u, 0x57b7u, 0x97e5844948ba4719uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackList(it) }
            val p1 = lent(a1) { windows.media.playback.MediaPlaybackItemFailedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCurrentItemChanged(handler: (windows.media.playback.MediaPlaybackList?, windows.media.playback.CurrentMediaPlaybackItemChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x404c5f9du, 0x250du, 0x5f8cu, 0x96276b4105c32d09uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackList(it) }
            val p1 = lent(a1) { windows.media.playback.CurrentMediaPlaybackItemChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onItemOpened(handler: (windows.media.playback.MediaPlaybackList?, windows.media.playback.MediaPlaybackItemOpenedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x6732bbefu, 0x3311u, 0x5f83u, 0x9c9d82a5cf3cd82auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackList(it) }
            val p1 = lent(a1) { windows.media.playback.MediaPlaybackItemOpenedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val items: windows.media.playback.IObservableVector_MediaPlaybackItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackList_12(ptr, out.ptr))
        out.value?.let { windows.media.playback.IObservableVector_MediaPlaybackItem(it) }
    }
    var autoRepeatEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlaybackList_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlaybackList_14(ptr, (if (value) 1 else 0).toUByte()))
        }
    var shuffleEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlaybackList_15(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlaybackList_16(ptr, (if (value) 1 else 0).toUByte()))
        }
    val currentItem: windows.media.playback.MediaPlaybackItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackList_17(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackItem(it) }
    }
    val currentItemIndex: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMediaPlaybackList_18(ptr, out.ptr))
        out.value
    }
    fun moveNext(): windows.media.playback.MediaPlaybackItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackList_19(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackItem(it) }
    }
    fun movePrevious(): windows.media.playback.MediaPlaybackItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackList_20(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackItem(it) }
    }
    fun moveTo(itemIndex: UInt): windows.media.playback.MediaPlaybackItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackList_21(ptr, itemIndex, out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackItem(it) }
    }
    var maxPrefetchTime: windows.media.playback.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackList2_6(query(this@MediaPlaybackList.ptr, guidOf(0xe09b478u, 0x600au, 0x4274u, 0xa14b0b6723d0f48buL)), out.ptr))
        out.value?.let { windows.media.playback.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIMediaPlaybackList2_7(query(this@MediaPlaybackList.ptr, guidOf(0xe09b478u, 0x600au, 0x4274u, 0xa14b0b6723d0f48buL)), q0))
        }
    var startingItem: windows.media.playback.MediaPlaybackItem?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackList2_8(query(this@MediaPlaybackList.ptr, guidOf(0xe09b478u, 0x600au, 0x4274u, 0xa14b0b6723d0f48buL)), out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackItem(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlaybackList2_9(query(this@MediaPlaybackList.ptr, guidOf(0xe09b478u, 0x600au, 0x4274u, 0xa14b0b6723d0f48buL)), value?.ptr))
        }
    val shuffledItems: windows.media.playback.IVectorView_MediaPlaybackItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackList2_10(query(this@MediaPlaybackList.ptr, guidOf(0xe09b478u, 0x600au, 0x4274u, 0xa14b0b6723d0f48buL)), out.ptr))
        out.value?.let { windows.media.playback.IVectorView_MediaPlaybackItem(it) }
    }
    fun setShuffledItems(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0x8b8ab4a4u, 0x253u, 0x56e9u, 0xa23294e335aefa8fuL)) }
        checkHresult(abiIMediaPlaybackList2_11(query(this@MediaPlaybackList.ptr, guidOf(0xe09b478u, 0x600au, 0x4274u, 0xa14b0b6723d0f48buL)), q0))
        Unit
    }
    var maxPlayedItemsToKeepOpen: windows.media.playback.IReference_UInt32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackList3_6(query(this@MediaPlaybackList.ptr, guidOf(0xdd24bba9u, 0xbc47u, 0x4463u, 0xaa90c18b7e5ffde1uL)), out.ptr))
        out.value?.let { windows.media.playback.IReference_UInt32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)) }
            checkHresult(abiIMediaPlaybackList3_7(query(this@MediaPlaybackList.ptr, guidOf(0xdd24bba9u, 0xbc47u, 0x4463u, 0xaa90c18b7e5ffde1uL)), q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7f77ee9cu, 0xdc42u, 0x4e26u, 0xa98d7850df8ec925uL)
    }
}

private fun abiIMediaPlaybackSession_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackSession_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackSession_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackSession_29(self: COpaquePointer?, a0: Long): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMediaPlaybackSession_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackSession_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackSession_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackSession_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackSession_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackSession_35(self: COpaquePointer?, a0: Double): Int = method(self, 35).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIMediaPlaybackSession_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackSession_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackSession_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackSession_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackSession_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackSession_41(self: COpaquePointer?, a0: Long): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMediaPlaybackSession_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackSession_43(self: COpaquePointer?, a0: Int): Int = method(self, 43).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMediaPlaybackSession2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackSession2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackSession2_16(self: COpaquePointer?, a0: UByte): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IVectorView_MediaTimeRange: CValue<GUID> get() = guidOf(0x2628205bu, 0xa57au, 0x5179u, 0x92e69b6e13cb8d0duL)

class IVectorView_MediaTimeRange(ptr: COpaquePointer) : ComVector<windows.media.MediaTimeRange>(ptr) {
    override operator fun get(index: UInt): windows.media.MediaTimeRange = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIVectorView_1_6_14771(ptr, index, out))
        windows.media.MediaTimeRange.read(out)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14772(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2628205bu, 0xa57au, 0x5179u, 0x92e69b6e13cb8d0duL)
    }
}

private fun abiIMediaPlaybackSession2_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackSession2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackSession2_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackSession2_20(self: COpaquePointer?, a0: Double, a1: Double, a2: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Double, Double, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIMediaPlaybackSession3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackSession3_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMediaPlaybackSession3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaPlaybackSession(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onPlaybackStateChanged(handler: (windows.media.playback.MediaPlaybackSession?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x7c70f38du, 0x2aa1u, 0x5522u, 0xa6d634b52b988ae7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackSession(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPlaybackRateChanged(handler: (windows.media.playback.MediaPlaybackSession?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x7c70f38du, 0x2aa1u, 0x5522u, 0xa6d634b52b988ae7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackSession(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSeekCompleted(handler: (windows.media.playback.MediaPlaybackSession?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x7c70f38du, 0x2aa1u, 0x5522u, 0xa6d634b52b988ae7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackSession(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onBufferingStarted(handler: (windows.media.playback.MediaPlaybackSession?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x7c70f38du, 0x2aa1u, 0x5522u, 0xa6d634b52b988ae7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackSession(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onBufferingEnded(handler: (windows.media.playback.MediaPlaybackSession?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x7c70f38du, 0x2aa1u, 0x5522u, 0xa6d634b52b988ae7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackSession(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onBufferingProgressChanged(handler: (windows.media.playback.MediaPlaybackSession?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0x7c70f38du, 0x2aa1u, 0x5522u, 0xa6d634b52b988ae7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackSession(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDownloadProgressChanged(handler: (windows.media.playback.MediaPlaybackSession?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 18, 19, delegate2(guidOf(0x7c70f38du, 0x2aa1u, 0x5522u, 0xa6d634b52b988ae7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackSession(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onNaturalDurationChanged(handler: (windows.media.playback.MediaPlaybackSession?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 20, 21, delegate2(guidOf(0x7c70f38du, 0x2aa1u, 0x5522u, 0xa6d634b52b988ae7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackSession(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPositionChanged(handler: (windows.media.playback.MediaPlaybackSession?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 22, 23, delegate2(guidOf(0x7c70f38du, 0x2aa1u, 0x5522u, 0xa6d634b52b988ae7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackSession(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onNaturalVideoSizeChanged(handler: (windows.media.playback.MediaPlaybackSession?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 24, 25, delegate2(guidOf(0x7c70f38du, 0x2aa1u, 0x5522u, 0xa6d634b52b988ae7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackSession(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val mediaPlayer: windows.media.playback.MediaPlayer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackSession_26(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlayer(it) }
    }
    val naturalDuration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaPlaybackSession_27(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    var position: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaPlaybackSession_28(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMediaPlaybackSession_29(ptr, byValue(s0, 8L)))
        }
    val playbackState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaPlaybackSession_30(ptr, out.ptr))
        out.value
    }
    val canSeek: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlaybackSession_31(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canPause: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlaybackSession_32(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isProtected: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlaybackSession_33(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var playbackRate: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMediaPlaybackSession_34(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlaybackSession_35(ptr, value))
        }
    val bufferingProgress: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMediaPlaybackSession_36(ptr, out.ptr))
        out.value
    }
    val downloadProgress: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMediaPlaybackSession_37(ptr, out.ptr))
        out.value
    }
    val naturalVideoHeight: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMediaPlaybackSession_38(ptr, out.ptr))
        out.value
    }
    val naturalVideoWidth: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMediaPlaybackSession_39(ptr, out.ptr))
        out.value
    }
    var normalizedSourceRect: windows.foundation.Rect
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIMediaPlaybackSession_40(ptr, out))
        windows.foundation.Rect.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIMediaPlaybackSession_41(ptr, byValue(s0, 16L)))
        }
    var stereoscopicVideoPackingMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaPlaybackSession_42(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlaybackSession_43(ptr, value))
        }
    fun onBufferedRangesChanged(handler: (windows.media.playback.MediaPlaybackSession?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MediaPlaybackSession.ptr, guidOf(0xf8ba7c79u, 0x1fc8u, 0x4097u, 0xad70c0fa18cc0050uL)), 6, 7, delegate2(guidOf(0x7c70f38du, 0x2aa1u, 0x5522u, 0xa6d634b52b988ae7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackSession(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPlayedRangesChanged(handler: (windows.media.playback.MediaPlaybackSession?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MediaPlaybackSession.ptr, guidOf(0xf8ba7c79u, 0x1fc8u, 0x4097u, 0xad70c0fa18cc0050uL)), 8, 9, delegate2(guidOf(0x7c70f38du, 0x2aa1u, 0x5522u, 0xa6d634b52b988ae7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackSession(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSeekableRangesChanged(handler: (windows.media.playback.MediaPlaybackSession?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MediaPlaybackSession.ptr, guidOf(0xf8ba7c79u, 0x1fc8u, 0x4097u, 0xad70c0fa18cc0050uL)), 10, 11, delegate2(guidOf(0x7c70f38du, 0x2aa1u, 0x5522u, 0xa6d634b52b988ae7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackSession(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSupportedPlaybackRatesChanged(handler: (windows.media.playback.MediaPlaybackSession?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MediaPlaybackSession.ptr, guidOf(0xf8ba7c79u, 0x1fc8u, 0x4097u, 0xad70c0fa18cc0050uL)), 12, 13, delegate2(guidOf(0x7c70f38du, 0x2aa1u, 0x5522u, 0xa6d634b52b988ae7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackSession(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val sphericalVideoProjection: windows.media.playback.MediaPlaybackSphericalVideoProjection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackSession2_14(query(this@MediaPlaybackSession.ptr, guidOf(0xf8ba7c79u, 0x1fc8u, 0x4097u, 0xad70c0fa18cc0050uL)), out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackSphericalVideoProjection(it) }
    }
    var isMirroring: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlaybackSession2_15(query(this@MediaPlaybackSession.ptr, guidOf(0xf8ba7c79u, 0x1fc8u, 0x4097u, 0xad70c0fa18cc0050uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlaybackSession2_16(query(this@MediaPlaybackSession.ptr, guidOf(0xf8ba7c79u, 0x1fc8u, 0x4097u, 0xad70c0fa18cc0050uL)), (if (value) 1 else 0).toUByte()))
        }
    fun getBufferedRanges(): windows.media.playback.IVectorView_MediaTimeRange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackSession2_17(query(this@MediaPlaybackSession.ptr, guidOf(0xf8ba7c79u, 0x1fc8u, 0x4097u, 0xad70c0fa18cc0050uL)), out.ptr))
        out.value?.let { windows.media.playback.IVectorView_MediaTimeRange(it) }
    }
    fun getPlayedRanges(): windows.media.playback.IVectorView_MediaTimeRange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackSession2_18(query(this@MediaPlaybackSession.ptr, guidOf(0xf8ba7c79u, 0x1fc8u, 0x4097u, 0xad70c0fa18cc0050uL)), out.ptr))
        out.value?.let { windows.media.playback.IVectorView_MediaTimeRange(it) }
    }
    fun getSeekableRanges(): windows.media.playback.IVectorView_MediaTimeRange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackSession2_19(query(this@MediaPlaybackSession.ptr, guidOf(0xf8ba7c79u, 0x1fc8u, 0x4097u, 0xad70c0fa18cc0050uL)), out.ptr))
        out.value?.let { windows.media.playback.IVectorView_MediaTimeRange(it) }
    }
    fun isSupportedPlaybackRateRange(rate1: Double, rate2: Double): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlaybackSession2_20(query(this@MediaPlaybackSession.ptr, guidOf(0xf8ba7c79u, 0x1fc8u, 0x4097u, 0xad70c0fa18cc0050uL)), rate1, rate2, out.ptr))
        out.value.toInt() != 0
    }
    var playbackRotation: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaPlaybackSession3_6(query(this@MediaPlaybackSession.ptr, guidOf(0x7ba2b41au, 0xa3e2u, 0x405fu, 0xb77ba4812c238b66uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlaybackSession3_7(query(this@MediaPlaybackSession.ptr, guidOf(0x7ba2b41au, 0xa3e2u, 0x405fu, 0xb77ba4812c238b66uL)), value))
        }
    fun getOutputDegradationPolicyState(): windows.media.playback.MediaPlaybackSessionOutputDegradationPolicyState? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlaybackSession3_8(query(this@MediaPlaybackSession.ptr, guidOf(0x7ba2b41au, 0xa3e2u, 0x405fu, 0xb77ba4812c238b66uL)), out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackSessionOutputDegradationPolicyState(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc32b683du, 0x407u, 0x41bau, 0x89468b345a5a5435uL)
    }
}

private fun abiIMediaPlaybackSessionBufferingStartedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaPlaybackSessionBufferingStartedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val isPlaybackInterruption: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlaybackSessionBufferingStartedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd6aafedu, 0x74e2u, 0x43b5u, 0xb11576236c33791auL)
    }
}

private fun abiIMediaPlaybackSessionOutputDegradationPolicyState_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaPlaybackSessionOutputDegradationPolicyState(ptr: COpaquePointer) : Inspectable(ptr) {
    val videoConstrictionReason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaPlaybackSessionOutputDegradationPolicyState_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x558e727du, 0xf633u, 0x49f9u, 0x965aabaa1db709beuL)
    }
}

object MediaPlaybackSessionVideoConstrictionReason {
    const val None: Int = 0
    const val VirtualMachine: Int = 1
    const val UnsupportedDisplayAdapter: Int = 2
    const val UnsignedDriver: Int = 3
    const val FrameServerEnabled: Int = 4
    const val OutputProtectionFailed: Int = 5
    const val Unknown: Int = 6
}

private fun abiIMediaPlaybackSphericalVideoProjection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackSphericalVideoProjection_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaPlaybackSphericalVideoProjection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackSphericalVideoProjection_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMediaPlaybackSphericalVideoProjection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackSphericalVideoProjection_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIMediaPlaybackSphericalVideoProjection_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackSphericalVideoProjection_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMediaPlaybackSphericalVideoProjection_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlaybackSphericalVideoProjection_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class MediaPlaybackSphericalVideoProjection(ptr: COpaquePointer) : Inspectable(ptr) {
    var isEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlaybackSphericalVideoProjection_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlaybackSphericalVideoProjection_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var frameFormat: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaPlaybackSphericalVideoProjection_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlaybackSphericalVideoProjection_9(ptr, value))
        }
    var horizontalFieldOfViewInDegrees: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMediaPlaybackSphericalVideoProjection_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlaybackSphericalVideoProjection_11(ptr, value))
        }
    var viewOrientation: windows.foundation.numerics.Quaternion
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIMediaPlaybackSphericalVideoProjection_12(ptr, out))
        windows.foundation.numerics.Quaternion.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIMediaPlaybackSphericalVideoProjection_13(ptr, byValue(s0, 16L)))
        }
    var projectionMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaPlaybackSphericalVideoProjection_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlaybackSphericalVideoProjection_15(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd405b37cu, 0x6f0eu, 0x4661u, 0xb8eed487ba9752d5uL)
    }
}

object MediaPlaybackState {
    const val None: Int = 0
    const val Opening: Int = 1
    const val Buffering: Int = 2
    const val Playing: Int = 3
    const val Paused: Int = 4
}

val IID_IIterator_TimedMetadataTrack: CValue<GUID> get() = guidOf(0x859354e5u, 0x77bu, 0x5d53u, 0xb2971a07b97f09c3uL)

class IIterator_TimedMetadataTrack(ptr: COpaquePointer) : ComIterator<windows.media.core.TimedMetadataTrack?>(ptr) {
    override val current: windows.media.core.TimedMetadataTrack? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_14791(ptr, out.ptr))
        out.value?.let { windows.media.core.TimedMetadataTrack(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_14792(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_14793(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x859354e5u, 0x77bu, 0x5d53u, 0xb2971a07b97f09c3uL)
    }
}

private fun abiIMediaPlaybackTimedMetadataTrackList_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMediaPlaybackTimedMetadataTrackList_9(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

class MediaPlaybackTimedMetadataTrackList(ptr: COpaquePointer) : ComVector<windows.media.core.TimedMetadataTrack?>(ptr) {
    override operator fun get(index: UInt): windows.media.core.TimedMetadataTrack? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14771(ptr, index, out.ptr))
        out.value?.let { windows.media.core.TimedMetadataTrack(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14772(ptr, out.ptr))
        out.value
    }
    fun first(): windows.media.playback.IIterator_TimedMetadataTrack? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_14794(query(this@MediaPlaybackTimedMetadataTrackList.ptr, guidOf(0x150a4454u, 0x3bbu, 0x5dd1u, 0x81536a600e851f71uL)), out.ptr))
        out.value?.let { windows.media.playback.IIterator_TimedMetadataTrack(it) }
    }
    fun onPresentationModeChanged(handler: (windows.media.playback.MediaPlaybackTimedMetadataTrackList?, windows.media.playback.TimedMetadataPresentationModeChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MediaPlaybackTimedMetadataTrackList.ptr, guidOf(0x72b41319u, 0xbbfbu, 0x46a3u, 0x93729c9c744b9438uL)), 6, 7, delegate2(guidOf(0x40213c85u, 0xbf23u, 0x5f78u, 0xb9c4e03f3be2b41cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlaybackTimedMetadataTrackList(it) }
            val p1 = lent(a1) { windows.media.playback.TimedMetadataPresentationModeChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun getPresentationMode(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaPlaybackTimedMetadataTrackList_8(query(this@MediaPlaybackTimedMetadataTrackList.ptr, guidOf(0x72b41319u, 0xbbfbu, 0x46a3u, 0x93729c9c744b9438uL)), index, out.ptr))
        out.value
    }
    fun setPresentationMode(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIMediaPlaybackTimedMetadataTrackList_9(query(this@MediaPlaybackTimedMetadataTrackList.ptr, guidOf(0x72b41319u, 0xbbfbu, 0x46a3u, 0x93729c9c744b9438uL)), index, value0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x313ae7au, 0x2803u, 0x5d45u, 0xb5a1a0fc5cd55e7cuL)
    }
}

val IID_IIterator_VideoTrack: CValue<GUID> get() = guidOf(0xa7c8d22cu, 0xb59du, 0x5d7au, 0x8d7067f898a0b877uL)

class IIterator_VideoTrack(ptr: COpaquePointer) : ComIterator<windows.media.core.VideoTrack?>(ptr) {
    override val current: windows.media.core.VideoTrack? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_14791(ptr, out.ptr))
        out.value?.let { windows.media.core.VideoTrack(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_14792(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_14793(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7c8d22cu, 0xb59du, 0x5d7au, 0x8d7067f898a0b877uL)
    }
}

class MediaPlaybackVideoTrackList(ptr: COpaquePointer) : ComVector<windows.media.core.VideoTrack?>(ptr) {
    override operator fun get(index: UInt): windows.media.core.VideoTrack? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14771(ptr, index, out.ptr))
        out.value?.let { windows.media.core.VideoTrack(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14772(ptr, out.ptr))
        out.value
    }
    fun first(): windows.media.playback.IIterator_VideoTrack? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_14794(query(this@MediaPlaybackVideoTrackList.ptr, guidOf(0x84413442u, 0xa2e3u, 0x5e0fu, 0x936dbc40b0fb2dcduL)), out.ptr))
        out.value?.let { windows.media.playback.IIterator_VideoTrack(it) }
    }
    fun onSelectedIndexChanged(handler: (windows.media.core.ISingleSelectMediaTrackList?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MediaPlaybackVideoTrackList.ptr, guidOf(0x77206f1fu, 0xc34fu, 0x494fu, 0x80772bad9ff4ecf1uL)), 6, 7, delegate2(guidOf(0x21eb6e39u, 0x728au, 0x56a9u, 0x8dce062ba4c81bf5uL)) { a0, a1 ->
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
        checkHresult(abiISingleSelectMediaTrackList_9_14795(query(this@MediaPlaybackVideoTrackList.ptr, guidOf(0x77206f1fu, 0xc34fu, 0x494fu, 0x80772bad9ff4ecf1uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISingleSelectMediaTrackList_8_14796(query(this@MediaPlaybackVideoTrackList.ptr, guidOf(0x77206f1fu, 0xc34fu, 0x494fu, 0x80772bad9ff4ecf1uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x200c6224u, 0xb43u, 0x54fbu, 0x995ffd8688bf24deuL)
    }
}

private fun abiIMediaPlayer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaPlayer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer_10(self: COpaquePointer?, a0: Long): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMediaPlayer_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer_16(self: COpaquePointer?, a0: UByte): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaPlayer_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer_19(self: COpaquePointer?, a0: UByte): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaPlayer_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer_21(self: COpaquePointer?, a0: Double): Int = method(self, 21).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIMediaPlayer_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer_23(self: COpaquePointer?, a0: Double): Int = method(self, 23).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIMediaPlayer_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer_45(self: COpaquePointer?): Int = method(self, 45).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMediaPlayer_46(self: COpaquePointer?): Int = method(self, 46).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMediaPlayer_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayerSource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayerSource_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayerSource_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayerSource_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayerSource_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayerSource2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayerSource2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer2_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMediaPlayer2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer2_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMediaPlayerEffects_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIMediaPlayerEffects_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIClosable_6_14969(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMediaPlayer3_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer3_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIMediaPlayer3_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer3_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaPlayer3_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer3_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMediaPlayer3_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer3_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer3_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer3_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer3_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer3_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer3_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer3_23(self: COpaquePointer?, a0: Long): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMediaPlayer3_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer3_25(self: COpaquePointer?): Int = method(self, 25).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMediaPlayer3_26(self: COpaquePointer?): Int = method(self, 26).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMediaPlayer3_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer4_6(self: COpaquePointer?, a0: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMediaPlayer4_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaPlayerEffects2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIMediaPlayer5_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer5_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaPlayer5_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayer5_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIMediaPlayer5_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaPlayer6_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaPlayer6_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIMediaPlayer7_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaPlayer(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Playback.MediaPlayer"))
    var autoPlay: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlayer_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlayer_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    val naturalDuration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaPlayer_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    var position: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaPlayer_9(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMediaPlayer_10(ptr, byValue(s0, 8L)))
        }
    val bufferingProgress: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMediaPlayer_11(ptr, out.ptr))
        out.value
    }
    val currentState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaPlayer_12(ptr, out.ptr))
        out.value
    }
    val canSeek: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlayer_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canPause: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlayer_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var isLoopingEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlayer_15(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlayer_16(ptr, (if (value) 1 else 0).toUByte()))
        }
    val isProtected: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlayer_17(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var isMuted: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlayer_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlayer_19(ptr, (if (value) 1 else 0).toUByte()))
        }
    var playbackRate: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMediaPlayer_20(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlayer_21(ptr, value))
        }
    var volume: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMediaPlayer_22(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlayer_23(ptr, value))
        }
    val playbackMediaMarkers: windows.media.playback.PlaybackMediaMarkerSequence? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlayer_24(ptr, out.ptr))
        out.value?.let { windows.media.playback.PlaybackMediaMarkerSequence(it) }
    }
    fun onMediaOpened(handler: (windows.media.playback.MediaPlayer?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 25, 26, delegate2(guidOf(0xf1a6a51eu, 0xd078u, 0x5c40u, 0xba3f348870ba5c87uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlayer(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onMediaEnded(handler: (windows.media.playback.MediaPlayer?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 27, 28, delegate2(guidOf(0xf1a6a51eu, 0xd078u, 0x5c40u, 0xba3f348870ba5c87uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlayer(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onMediaFailed(handler: (windows.media.playback.MediaPlayer?, windows.media.playback.MediaPlayerFailedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 29, 30, delegate2(guidOf(0x362c45a7u, 0x3a0au, 0x5e27u, 0x99cecff6d1b770e1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlayer(it) }
            val p1 = lent(a1) { windows.media.playback.MediaPlayerFailedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCurrentStateChanged(handler: (windows.media.playback.MediaPlayer?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 31, 32, delegate2(guidOf(0xf1a6a51eu, 0xd078u, 0x5c40u, 0xba3f348870ba5c87uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlayer(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPlaybackMediaMarkerReached(handler: (windows.media.playback.MediaPlayer?, windows.media.playback.PlaybackMediaMarkerReachedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 33, 34, delegate2(guidOf(0x67a4f43cu, 0xc254u, 0x57f0u, 0xa39da475a342d21duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlayer(it) }
            val p1 = lent(a1) { windows.media.playback.PlaybackMediaMarkerReachedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onMediaPlayerRateChanged(handler: (windows.media.playback.MediaPlayer?, windows.media.playback.MediaPlayerRateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 35, 36, delegate2(guidOf(0xba51d31au, 0x5688u, 0x5d4du, 0xaf42122070b1eefauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlayer(it) }
            val p1 = lent(a1) { windows.media.playback.MediaPlayerRateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onVolumeChanged(handler: (windows.media.playback.MediaPlayer?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 37, 38, delegate2(guidOf(0xf1a6a51eu, 0xd078u, 0x5c40u, 0xba3f348870ba5c87uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlayer(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSeekCompleted(handler: (windows.media.playback.MediaPlayer?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 39, 40, delegate2(guidOf(0xf1a6a51eu, 0xd078u, 0x5c40u, 0xba3f348870ba5c87uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlayer(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onBufferingStarted(handler: (windows.media.playback.MediaPlayer?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 41, 42, delegate2(guidOf(0xf1a6a51eu, 0xd078u, 0x5c40u, 0xba3f348870ba5c87uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlayer(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onBufferingEnded(handler: (windows.media.playback.MediaPlayer?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 43, 44, delegate2(guidOf(0xf1a6a51eu, 0xd078u, 0x5c40u, 0xba3f348870ba5c87uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlayer(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun play(): Unit = memScoped {
        checkHresult(abiIMediaPlayer_45(ptr))
        Unit
    }
    fun pause(): Unit = memScoped {
        checkHresult(abiIMediaPlayer_46(ptr))
        Unit
    }
    fun setUriSource(value0: windows.foundation.Uri?): Unit = memScoped {
        checkHresult(abiIMediaPlayer_47(ptr, value0?.ptr))
        Unit
    }
    var protectionManager: windows.media.protection.MediaProtectionManager?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlayerSource_6(query(this@MediaPlayer.ptr, guidOf(0xbd4f8897u, 0x1423u, 0x4c3eu, 0x82c50fb1af94f715uL)), out.ptr))
        out.value?.let { windows.media.protection.MediaProtectionManager(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlayerSource_7(query(this@MediaPlayer.ptr, guidOf(0xbd4f8897u, 0x1423u, 0x4c3eu, 0x82c50fb1af94f715uL)), value?.ptr))
        }
    fun setFileSource(file: Inspectable?): Unit = memScoped {
        val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
        checkHresult(abiIMediaPlayerSource_8(query(this@MediaPlayer.ptr, guidOf(0xbd4f8897u, 0x1423u, 0x4c3eu, 0x82c50fb1af94f715uL)), q0))
        Unit
    }
    fun setStreamSource(stream: Inspectable?): Unit = memScoped {
        val q0 = stream?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIMediaPlayerSource_9(query(this@MediaPlayer.ptr, guidOf(0xbd4f8897u, 0x1423u, 0x4c3eu, 0x82c50fb1af94f715uL)), q0))
        Unit
    }
    fun setMediaSource(source: Inspectable?): Unit = memScoped {
        val q0 = source?.let { query(it.ptr, guidOf(0xe7bfb599u, 0xa09du, 0x4c21u, 0xbcdf20af4f86b3d9uL)) }
        checkHresult(abiIMediaPlayerSource_10(query(this@MediaPlayer.ptr, guidOf(0xbd4f8897u, 0x1423u, 0x4c3eu, 0x82c50fb1af94f715uL)), q0))
        Unit
    }
    var source: windows.media.playback.IMediaPlaybackSource?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlayerSource2_6(query(this@MediaPlayer.ptr, guidOf(0x82449b9fu, 0x7322u, 0x4c0bu, 0xb03b3e69a48260c5uL)), out.ptr))
        out.value?.let { windows.media.playback.IMediaPlaybackSource(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xef9dc2bcu, 0x9317u, 0x4696u, 0xb0512bad643177b5uL)) }
            checkHresult(abiIMediaPlayerSource2_7(query(this@MediaPlayer.ptr, guidOf(0x82449b9fu, 0x7322u, 0x4c0bu, 0xb03b3e69a48260c5uL)), q0))
        }
    val systemMediaTransportControls: windows.media.SystemMediaTransportControls? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlayer2_6(query(this@MediaPlayer.ptr, guidOf(0x3c841218u, 0x2123u, 0x4fc5u, 0x90822f883f77bdf5uL)), out.ptr))
        out.value?.let { windows.media.SystemMediaTransportControls(it) }
    }
    var audioCategory: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaPlayer2_7(query(this@MediaPlayer.ptr, guidOf(0x3c841218u, 0x2123u, 0x4fc5u, 0x90822f883f77bdf5uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlayer2_8(query(this@MediaPlayer.ptr, guidOf(0x3c841218u, 0x2123u, 0x4fc5u, 0x90822f883f77bdf5uL)), value))
        }
    var audioDeviceType: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaPlayer2_9(query(this@MediaPlayer.ptr, guidOf(0x3c841218u, 0x2123u, 0x4fc5u, 0x90822f883f77bdf5uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlayer2_10(query(this@MediaPlayer.ptr, guidOf(0x3c841218u, 0x2123u, 0x4fc5u, 0x90822f883f77bdf5uL)), value))
        }
    fun addAudioEffect(activatableClassId: String, effectOptional: Boolean, configuration: Inspectable?): Unit = memScoped {
        val h0 = hstringOf(activatableClassId)
        val q2 = configuration?.let { query(it.ptr, guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)) }
        checkHresult(abiIMediaPlayerEffects_6(query(this@MediaPlayer.ptr, guidOf(0x85a1dedau, 0xcab6u, 0x4cc0u, 0x8be36035f4de2591uL)), h0, (if (effectOptional) 1 else 0).toUByte(), q2))
        Unit
    }
    fun removeAllEffects(): Unit = memScoped {
        checkHresult(abiIMediaPlayerEffects_7(query(this@MediaPlayer.ptr, guidOf(0x85a1dedau, 0xcab6u, 0x4cc0u, 0x8be36035f4de2591uL))))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_14969(query(this@MediaPlayer.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    fun onIsMutedChanged(handler: (windows.media.playback.MediaPlayer?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MediaPlayer.ptr, guidOf(0xee0660dau, 0x31bu, 0x4febu, 0xbd9b92e0a0a8d299uL)), 6, 7, delegate2(guidOf(0xf1a6a51eu, 0xd078u, 0x5c40u, 0xba3f348870ba5c87uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlayer(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSourceChanged(handler: (windows.media.playback.MediaPlayer?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MediaPlayer.ptr, guidOf(0xee0660dau, 0x31bu, 0x4febu, 0xbd9b92e0a0a8d299uL)), 8, 9, delegate2(guidOf(0xf1a6a51eu, 0xd078u, 0x5c40u, 0xba3f348870ba5c87uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlayer(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var audioBalance: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMediaPlayer3_10(query(this@MediaPlayer.ptr, guidOf(0xee0660dau, 0x31bu, 0x4febu, 0xbd9b92e0a0a8d299uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlayer3_11(query(this@MediaPlayer.ptr, guidOf(0xee0660dau, 0x31bu, 0x4febu, 0xbd9b92e0a0a8d299uL)), value))
        }
    var realTimePlayback: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlayer3_12(query(this@MediaPlayer.ptr, guidOf(0xee0660dau, 0x31bu, 0x4febu, 0xbd9b92e0a0a8d299uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlayer3_13(query(this@MediaPlayer.ptr, guidOf(0xee0660dau, 0x31bu, 0x4febu, 0xbd9b92e0a0a8d299uL)), (if (value) 1 else 0).toUByte()))
        }
    var stereoscopicVideoRenderMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaPlayer3_14(query(this@MediaPlayer.ptr, guidOf(0xee0660dau, 0x31bu, 0x4febu, 0xbd9b92e0a0a8d299uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlayer3_15(query(this@MediaPlayer.ptr, guidOf(0xee0660dau, 0x31bu, 0x4febu, 0xbd9b92e0a0a8d299uL)), value))
        }
    val breakManager: windows.media.playback.MediaBreakManager? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlayer3_16(query(this@MediaPlayer.ptr, guidOf(0xee0660dau, 0x31bu, 0x4febu, 0xbd9b92e0a0a8d299uL)), out.ptr))
        out.value?.let { windows.media.playback.MediaBreakManager(it) }
    }
    val commandManager: windows.media.playback.MediaPlaybackCommandManager? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlayer3_17(query(this@MediaPlayer.ptr, guidOf(0xee0660dau, 0x31bu, 0x4febu, 0xbd9b92e0a0a8d299uL)), out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackCommandManager(it) }
    }
    var audioDevice: windows.devices.enumeration.DeviceInformation?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlayer3_18(query(this@MediaPlayer.ptr, guidOf(0xee0660dau, 0x31bu, 0x4febu, 0xbd9b92e0a0a8d299uL)), out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlayer3_19(query(this@MediaPlayer.ptr, guidOf(0xee0660dau, 0x31bu, 0x4febu, 0xbd9b92e0a0a8d299uL)), value?.ptr))
        }
    var timelineController: windows.media.MediaTimelineController?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlayer3_20(query(this@MediaPlayer.ptr, guidOf(0xee0660dau, 0x31bu, 0x4febu, 0xbd9b92e0a0a8d299uL)), out.ptr))
        out.value?.let { windows.media.MediaTimelineController(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlayer3_21(query(this@MediaPlayer.ptr, guidOf(0xee0660dau, 0x31bu, 0x4febu, 0xbd9b92e0a0a8d299uL)), value?.ptr))
        }
    var timelineControllerPositionOffset: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaPlayer3_22(query(this@MediaPlayer.ptr, guidOf(0xee0660dau, 0x31bu, 0x4febu, 0xbd9b92e0a0a8d299uL)), out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMediaPlayer3_23(query(this@MediaPlayer.ptr, guidOf(0xee0660dau, 0x31bu, 0x4febu, 0xbd9b92e0a0a8d299uL)), byValue(s0, 8L)))
        }
    val playbackSession: windows.media.playback.MediaPlaybackSession? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlayer3_24(query(this@MediaPlayer.ptr, guidOf(0xee0660dau, 0x31bu, 0x4febu, 0xbd9b92e0a0a8d299uL)), out.ptr))
        out.value?.let { windows.media.playback.MediaPlaybackSession(it) }
    }
    fun stepForwardOneFrame(): Unit = memScoped {
        checkHresult(abiIMediaPlayer3_25(query(this@MediaPlayer.ptr, guidOf(0xee0660dau, 0x31bu, 0x4febu, 0xbd9b92e0a0a8d299uL))))
        Unit
    }
    fun stepBackwardOneFrame(): Unit = memScoped {
        checkHresult(abiIMediaPlayer3_26(query(this@MediaPlayer.ptr, guidOf(0xee0660dau, 0x31bu, 0x4febu, 0xbd9b92e0a0a8d299uL))))
        Unit
    }
    fun getAsCastingSource(): windows.media.casting.CastingSource? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlayer3_27(query(this@MediaPlayer.ptr, guidOf(0xee0660dau, 0x31bu, 0x4febu, 0xbd9b92e0a0a8d299uL)), out.ptr))
        out.value?.let { windows.media.casting.CastingSource(it) }
    }
    fun setSurfaceSize(size: windows.foundation.Size): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        size.write(s0)
        checkHresult(abiIMediaPlayer4_6(query(this@MediaPlayer.ptr, guidOf(0x80035db0u, 0x7448u, 0x4770u, 0xafcf2a57450914c5uL)), byValue(s0, 8L)))
        Unit
    }
    fun getSurface(compositor: windows.ui.composition.Compositor?): windows.media.playback.MediaPlayerSurface? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlayer4_7(query(this@MediaPlayer.ptr, guidOf(0x80035db0u, 0x7448u, 0x4770u, 0xafcf2a57450914c5uL)), compositor?.ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlayerSurface(it) }
    }
    fun addVideoEffect(activatableClassId: String, effectOptional: Boolean, effectConfiguration: Inspectable?): Unit = memScoped {
        val h0 = hstringOf(activatableClassId)
        val q2 = effectConfiguration?.let { query(it.ptr, guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)) }
        checkHresult(abiIMediaPlayerEffects2_6(query(this@MediaPlayer.ptr, guidOf(0xfa419a79u, 0x1bbeu, 0x46c5u, 0xae1f8ee69fb3c2c7uL)), h0, (if (effectOptional) 1 else 0).toUByte(), q2))
        Unit
    }
    fun onVideoFrameAvailable(handler: (windows.media.playback.MediaPlayer?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MediaPlayer.ptr, guidOf(0xcfe537fdu, 0xf86au, 0x4446u, 0xbf4dc8e792b7b4b3uL)), 6, 7, delegate2(guidOf(0xf1a6a51eu, 0xd078u, 0x5c40u, 0xba3f348870ba5c87uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlayer(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var isVideoFrameServerEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlayer5_8(query(this@MediaPlayer.ptr, guidOf(0xcfe537fdu, 0xf86au, 0x4446u, 0xbf4dc8e792b7b4b3uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaPlayer5_9(query(this@MediaPlayer.ptr, guidOf(0xcfe537fdu, 0xf86au, 0x4446u, 0xbf4dc8e792b7b4b3uL)), (if (value) 1 else 0).toUByte()))
        }
    fun copyFrameToVideoSurface(destination: Inspectable?): Unit = memScoped {
        val q0 = destination?.let { query(it.ptr, guidOf(0xbf4a146u, 0x13c1u, 0x4694u, 0xbee37abf15eaf586uL)) }
        checkHresult(abiIMediaPlayer5_10(query(this@MediaPlayer.ptr, guidOf(0xcfe537fdu, 0xf86au, 0x4446u, 0xbf4dc8e792b7b4b3uL)), q0))
        Unit
    }
    fun copyFrameToVideoSurface(destination: Inspectable?, targetRectangle: windows.foundation.Rect): Unit = memScoped {
        val q0 = destination?.let { query(it.ptr, guidOf(0xbf4a146u, 0x13c1u, 0x4694u, 0xbee37abf15eaf586uL)) }
        val s1 = allocArray<LongVar>(2)
        targetRectangle.write(s1)
        checkHresult(abiIMediaPlayer5_11(query(this@MediaPlayer.ptr, guidOf(0xcfe537fdu, 0xf86au, 0x4446u, 0xbf4dc8e792b7b4b3uL)), q0, byValue(s1, 16L)))
        Unit
    }
    fun copyFrameToStereoscopicVideoSurfaces(destinationLeftEye: Inspectable?, destinationRightEye: Inspectable?): Unit = memScoped {
        val q0 = destinationLeftEye?.let { query(it.ptr, guidOf(0xbf4a146u, 0x13c1u, 0x4694u, 0xbee37abf15eaf586uL)) }
        val q1 = destinationRightEye?.let { query(it.ptr, guidOf(0xbf4a146u, 0x13c1u, 0x4694u, 0xbee37abf15eaf586uL)) }
        checkHresult(abiIMediaPlayer5_12(query(this@MediaPlayer.ptr, guidOf(0xcfe537fdu, 0xf86au, 0x4446u, 0xbf4dc8e792b7b4b3uL)), q0, q1))
        Unit
    }
    fun onSubtitleFrameChanged(handler: (windows.media.playback.MediaPlayer?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MediaPlayer.ptr, guidOf(0xe0caa086u, 0xae65u, 0x414cu, 0xb0108bc55f00e692uL)), 6, 7, delegate2(guidOf(0xf1a6a51eu, 0xd078u, 0x5c40u, 0xba3f348870ba5c87uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playback.MediaPlayer(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun renderSubtitlesToSurface(destination: Inspectable?): Boolean = memScoped {
        val q0 = destination?.let { query(it.ptr, guidOf(0xbf4a146u, 0x13c1u, 0x4694u, 0xbee37abf15eaf586uL)) }
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlayer6_8(query(this@MediaPlayer.ptr, guidOf(0xe0caa086u, 0xae65u, 0x414cu, 0xb0108bc55f00e692uL)), q0, out.ptr))
        out.value.toInt() != 0
    }
    fun renderSubtitlesToSurface(destination: Inspectable?, targetRectangle: windows.foundation.Rect): Boolean = memScoped {
        val q0 = destination?.let { query(it.ptr, guidOf(0xbf4a146u, 0x13c1u, 0x4694u, 0xbee37abf15eaf586uL)) }
        val s1 = allocArray<LongVar>(2)
        targetRectangle.write(s1)
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaPlayer6_9(query(this@MediaPlayer.ptr, guidOf(0xe0caa086u, 0xae65u, 0x414cu, 0xb0108bc55f00e692uL)), q0, byValue(s1, 16L), out.ptr))
        out.value.toInt() != 0
    }
    val audioStateMonitor: windows.media.audio.AudioStateMonitor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlayer7_6(query(this@MediaPlayer.ptr, guidOf(0x5d1dc478u, 0x4500u, 0x4531u, 0xb3f4777a71491f7fuL)), out.ptr))
        out.value?.let { windows.media.audio.AudioStateMonitor(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x381a83cbu, 0x6fffu, 0x499bu, 0x8d642885dfc1249euL)
    }
}

object MediaPlayerAudioCategory {
    const val Other: Int = 0
    const val Communications: Int = 3
    const val Alerts: Int = 4
    const val SoundEffects: Int = 5
    const val GameEffects: Int = 6
    const val GameMedia: Int = 7
    const val GameChat: Int = 8
    const val Speech: Int = 9
    const val Movie: Int = 10
    const val Media: Int = 11
}

object MediaPlayerAudioDeviceType {
    const val Console: Int = 0
    const val Multimedia: Int = 1
    const val Communications: Int = 2
}

private fun abiIMediaPlayerDataReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaPlayerDataReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val data: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlayerDataReceivedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc75a9405u, 0xc801u, 0x412au, 0x835b83fc0e622a8euL)
    }
}

object MediaPlayerError {
    const val Unknown: Int = 0
    const val Aborted: Int = 1
    const val NetworkError: Int = 2
    const val DecodingError: Int = 3
    const val SourceNotSupported: Int = 4
}

private fun abiIMediaPlayerFailedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayerFailedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayerFailedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaPlayerFailedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val error: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaPlayerFailedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val extendedErrorCode: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaPlayerFailedEventArgs_7(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val errorMessage: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlayerFailedEventArgs_8(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2744e9b9u, 0xa7e3u, 0x4f16u, 0xbac47914ebc08301uL)
    }
}

private fun abiIMediaPlayerRateChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaPlayerRateChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val newRate: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMediaPlayerRateChangedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40600d58u, 0x3b61u, 0x4bb2u, 0x989ffc65608b6cabuL)
    }
}

object MediaPlayerState {
    const val Closed: Int = 0
    const val Opening: Int = 1
    const val Buffering: Int = 2
    const val Playing: Int = 3
    const val Paused: Int = 4
    const val Stopped: Int = 5
}

private fun abiIMediaPlayerSurface_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayerSurface_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaPlayerSurface_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaPlayerSurface(ptr: COpaquePointer) : Inspectable(ptr) {
    val compositionSurface: windows.ui.composition.ICompositionSurface? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlayerSurface_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.ICompositionSurface(it) }
    }
    val compositor: windows.ui.composition.Compositor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlayerSurface_7(ptr, out.ptr))
        out.value?.let { windows.ui.composition.Compositor(it) }
    }
    val mediaPlayer: windows.media.playback.MediaPlayer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaPlayerSurface_8(ptr, out.ptr))
        out.value?.let { windows.media.playback.MediaPlayer(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_14969(query(this@MediaPlayerSurface.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed653bcu, 0xb736u, 0x49c3u, 0x830b764a3845313auL)
    }
}

private fun abiIPlaybackMediaMarker_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaybackMediaMarker_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaybackMediaMarker_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaybackMediaMarkerFactory_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPlaybackMediaMarkerFactory_7(self: COpaquePointer?, a0: Long, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

class PlaybackMediaMarker(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(value0: windows.foundation.TimeSpan) : this(newPlaybackMediaMarker0(value0))
    constructor(value0: windows.foundation.TimeSpan, mediaMarketType: String, text: String) : this(newPlaybackMediaMarker1(value0, mediaMarketType, text))
    val time: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPlaybackMediaMarker_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val mediaMarkerType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlaybackMediaMarker_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val text: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlaybackMediaMarker_8(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc4d22f5cu, 0x3c1cu, 0x4444u, 0xb6b9778b0422d41auL)
    }
}

private fun newPlaybackMediaMarker0(value0: windows.foundation.TimeSpan): COpaquePointer = memScoped {
    val s0 = allocArray<LongVar>(1)
    value0.write(s0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPlaybackMediaMarkerFactory_6(factory("Windows.Media.Playback.PlaybackMediaMarker", guidOf(0x8c530a78u, 0xe0aeu, 0x4e1au, 0xa8c8e23f982a937buL)), byValue(s0, 8L), out.ptr))
    out.value!!
}

private fun newPlaybackMediaMarker1(value0: windows.foundation.TimeSpan, mediaMarketType: String, text: String): COpaquePointer = memScoped {
    val s0 = allocArray<LongVar>(1)
    value0.write(s0)
    val h1 = hstringOf(mediaMarketType)
    val h2 = hstringOf(text)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPlaybackMediaMarkerFactory_7(factory("Windows.Media.Playback.PlaybackMediaMarker", guidOf(0x8c530a78u, 0xe0aeu, 0x4e1au, 0xa8c8e23f982a937buL)), byValue(s0, 8L), h1, h2, out.ptr))
    out.value!!
}

private fun abiIPlaybackMediaMarkerReachedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PlaybackMediaMarkerReachedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val playbackMediaMarker: windows.media.playback.PlaybackMediaMarker? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlaybackMediaMarkerReachedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.playback.PlaybackMediaMarker(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x578cd1b9u, 0x90e2u, 0x4e60u, 0xabc48740b01f6196uL)
    }
}

private fun abiIPlaybackMediaMarkerSequence_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaybackMediaMarkerSequence_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaybackMediaMarkerSequence_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterator_PlaybackMediaMarker: CValue<GUID> get() = guidOf(0x28607d6bu, 0xdaa4u, 0x5eefu, 0x9f81cc08a8297182uL)

class IIterator_PlaybackMediaMarker(ptr: COpaquePointer) : ComIterator<windows.media.playback.PlaybackMediaMarker?>(ptr) {
    override val current: windows.media.playback.PlaybackMediaMarker? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_14791(ptr, out.ptr))
        out.value?.let { windows.media.playback.PlaybackMediaMarker(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_14792(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_14793(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28607d6bu, 0xdaa4u, 0x5eefu, 0x9f81cc08a8297182uL)
    }
}

class PlaybackMediaMarkerSequence(ptr: COpaquePointer) : ComIterable<windows.media.playback.PlaybackMediaMarker?>(ptr) {
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPlaybackMediaMarkerSequence_6(ptr, out.ptr))
        out.value
    }
    fun insert(value0: windows.media.playback.PlaybackMediaMarker?): Unit = memScoped {
        checkHresult(abiIPlaybackMediaMarkerSequence_7(ptr, value0?.ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIPlaybackMediaMarkerSequence_8(ptr))
        Unit
    }
    override fun first(): windows.media.playback.IIterator_PlaybackMediaMarker? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_14794(query(this@PlaybackMediaMarkerSequence.ptr, guidOf(0xdeeccfe9u, 0x6c01u, 0x576fu, 0x95f293515ae40ebfuL)), out.ptr))
        out.value?.let { windows.media.playback.IIterator_PlaybackMediaMarker(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2810ceeu, 0x638bu, 0x46cfu, 0x88171d111fe9d8c4uL)
    }
}

object SphericalVideoProjectionMode {
    const val Spherical: Int = 0
    const val Flat: Int = 1
}

object StereoscopicVideoRenderMode {
    const val Mono: Int = 0
    const val Stereo: Int = 1
}

private fun abiITimedMetadataPresentationModeChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedMetadataPresentationModeChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedMetadataPresentationModeChangedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TimedMetadataPresentationModeChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val track: windows.media.core.TimedMetadataTrack? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimedMetadataPresentationModeChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.core.TimedMetadataTrack(it) }
    }
    val oldPresentationMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITimedMetadataPresentationModeChangedEventArgs_7(ptr, out.ptr))
        out.value
    }
    val newPresentationMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITimedMetadataPresentationModeChangedEventArgs_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd1636099u, 0x65dfu, 0x45aeu, 0x8cefdc0b53fdc2bbuL)
    }
}

object TimedMetadataTrackPresentationMode {
    const val Disabled: Int = 0
    const val Hidden: Int = 1
    const val ApplicationPresented: Int = 2
    const val PlatformPresented: Int = 3
}

