@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.playto

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiICurrentTimeChangeRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CurrentTimeChangeRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val time: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICurrentTimeChangeRequestedEventArgs_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x99711324u, 0xedc7u, 0x4bf5u, 0x91f63c8627db59e5uL)
    }
}

private fun abiIMuteChangeRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MuteChangeRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val mute: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMuteChangeRequestedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4b4f5f6u, 0xaf1fu, 0x4f1eu, 0xb4377da32400e1d4uL)
    }
}

private fun abiIPlayToConnection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PlayToConnection(ptr: COpaquePointer) : Inspectable(ptr) {
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPlayToConnection_6(ptr, out.ptr))
        out.value
    }
    fun onStateChanged(handler: (windows.media.playto.PlayToConnection?, windows.media.playto.PlayToConnectionStateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0xdef77c1cu, 0x9363u, 0x5b47u, 0xb9f8a236c50d372euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playto.PlayToConnection(it) }
            val p1 = lent(a1) { windows.media.playto.PlayToConnectionStateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTransferred(handler: (windows.media.playto.PlayToConnection?, windows.media.playto.PlayToConnectionTransferredEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x7278e7f2u, 0x360u, 0x5571u, 0x8c3eea032767c473uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playto.PlayToConnection(it) }
            val p1 = lent(a1) { windows.media.playto.PlayToConnectionTransferredEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onError(handler: (windows.media.playto.PlayToConnection?, windows.media.playto.PlayToConnectionErrorEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0x8f599f3du, 0x3655u, 0x5993u, 0xa119741ec4ee6e42uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playto.PlayToConnection(it) }
            val p1 = lent(a1) { windows.media.playto.PlayToConnectionErrorEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x112fbfc8u, 0xf235u, 0x4fdeu, 0x8d419bf27c9e9a40uL)
    }
}

object PlayToConnectionError {
    const val None: Int = 0
    const val DeviceNotResponding: Int = 1
    const val DeviceError: Int = 2
    const val DeviceLocked: Int = 3
    const val ProtectedPlaybackFailed: Int = 4
}

private fun abiIPlayToConnectionErrorEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayToConnectionErrorEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PlayToConnectionErrorEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val code: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPlayToConnectionErrorEventArgs_6(ptr, out.ptr))
        out.value
    }
    val message: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayToConnectionErrorEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf5eada6u, 0x88e6u, 0x445fu, 0x9d40d9b9f8939896uL)
    }
}

object PlayToConnectionState {
    const val Disconnected: Int = 0
    const val Connected: Int = 1
    const val Rendering: Int = 2
}

private fun abiIPlayToConnectionStateChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayToConnectionStateChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PlayToConnectionStateChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val previousState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPlayToConnectionStateChangedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val currentState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPlayToConnectionStateChangedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68c4b50fu, 0xc20u, 0x4980u, 0x860258c62238d423uL)
    }
}

private fun abiIPlayToConnectionTransferredEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayToConnectionTransferredEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PlayToConnectionTransferredEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val previousSource: windows.media.playto.PlayToSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayToConnectionTransferredEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.playto.PlayToSource(it) }
    }
    val currentSource: windows.media.playto.PlayToSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayToConnectionTransferredEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.media.playto.PlayToSource(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfae3193au, 0x683u, 0x47d9u, 0x8df018cbb48984d8uL)
    }
}

private fun abiIPlayToManager_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayToManager_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPlayToManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayToManagerStatics_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class PlayToManager(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onSourceRequested(handler: (windows.media.playto.PlayToManager?, windows.media.playto.PlayToSourceRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x6ac9f3a4u, 0x39b6u, 0x51d8u, 0x8e08f137908e922fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playto.PlayToManager(it) }
            val p1 = lent(a1) { windows.media.playto.PlayToSourceRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSourceSelected(handler: (windows.media.playto.PlayToManager?, windows.media.playto.PlayToSourceSelectedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xbf87431au, 0x7451u, 0x52a5u, 0xa5e2bfaf408e0c88uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playto.PlayToManager(it) }
            val p1 = lent(a1) { windows.media.playto.PlayToSourceSelectedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var defaultSourceSelection: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPlayToManager_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPlayToManager_10(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf56a206eu, 0x1b77u, 0x42efu, 0x8f0db949f8d9b260uL)
        fun getForCurrentView(): windows.media.playto.PlayToManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlayToManagerStatics_6(factory("Windows.Media.PlayTo.PlayToManager", guidOf(0x64e6a887u, 0x3982u, 0x4f3bu, 0xba206155e435325buL)), out.ptr))
            out.value?.let { windows.media.playto.PlayToManager(it) }
        }
    
        fun showPlayToUI(): Unit = memScoped {
            checkHresult(abiIPlayToManagerStatics_7(factory("Windows.Media.PlayTo.PlayToManager", guidOf(0x64e6a887u, 0x3982u, 0x4f3bu, 0xba206155e435325buL))))
            Unit
        }
    
    }
}

private fun abiIPlayToReceiver_24(self: COpaquePointer?, a0: Double, a1: UByte): Int = method(self, 24).toCPointer<CFunction<(Long, Double, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIPlayToReceiver_25(self: COpaquePointer?, a0: Double): Int = method(self, 25).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIPlayToReceiver_26(self: COpaquePointer?): Int = method(self, 26).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPlayToReceiver_27(self: COpaquePointer?, a0: Long): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIPlayToReceiver_28(self: COpaquePointer?, a0: Long): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIPlayToReceiver_29(self: COpaquePointer?): Int = method(self, 29).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPlayToReceiver_30(self: COpaquePointer?): Int = method(self, 30).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPlayToReceiver_31(self: COpaquePointer?): Int = method(self, 31).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPlayToReceiver_32(self: COpaquePointer?): Int = method(self, 32).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPlayToReceiver_33(self: COpaquePointer?): Int = method(self, 33).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPlayToReceiver_34(self: COpaquePointer?): Int = method(self, 34).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPlayToReceiver_35(self: COpaquePointer?): Int = method(self, 35).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPlayToReceiver_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayToReceiver_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayToReceiver_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayToReceiver_38(self: COpaquePointer?, a0: UByte): Int = method(self, 38).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPlayToReceiver_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayToReceiver_40(self: COpaquePointer?, a0: UByte): Int = method(self, 40).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPlayToReceiver_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayToReceiver_42(self: COpaquePointer?, a0: UByte): Int = method(self, 42).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPlayToReceiver_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayToReceiver_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayToReceiver_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PlayToReceiver(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.PlayTo.PlayToReceiver"))
    fun onPlayRequested(handler: (windows.media.playto.PlayToReceiver?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x7a89b9c2u, 0x78d4u, 0x5866u, 0x88f14cdc0a0e75b8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playto.PlayToReceiver(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPauseRequested(handler: (windows.media.playto.PlayToReceiver?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x7a89b9c2u, 0x78d4u, 0x5866u, 0x88f14cdc0a0e75b8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playto.PlayToReceiver(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSourceChangeRequested(handler: (windows.media.playto.PlayToReceiver?, windows.media.playto.SourceChangeRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x1466d074u, 0xb7b4u, 0x5814u, 0xb2d7847c5ae7d87duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playto.PlayToReceiver(it) }
            val p1 = lent(a1) { windows.media.playto.SourceChangeRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPlaybackRateChangeRequested(handler: (windows.media.playto.PlayToReceiver?, windows.media.playto.PlaybackRateChangeRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xe7594396u, 0x58c3u, 0x5316u, 0xbc4f1d13eadbeffduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playto.PlayToReceiver(it) }
            val p1 = lent(a1) { windows.media.playto.PlaybackRateChangeRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCurrentTimeChangeRequested(handler: (windows.media.playto.PlayToReceiver?, windows.media.playto.CurrentTimeChangeRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x42abdf9fu, 0x14a6u, 0x5c1fu, 0x839b86029505b1d0uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playto.PlayToReceiver(it) }
            val p1 = lent(a1) { windows.media.playto.CurrentTimeChangeRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onMuteChangeRequested(handler: (windows.media.playto.PlayToReceiver?, windows.media.playto.MuteChangeRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0x674cf85u, 0xb6fdu, 0x5926u, 0x9b7235fe517a3f44uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playto.PlayToReceiver(it) }
            val p1 = lent(a1) { windows.media.playto.MuteChangeRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onVolumeChangeRequested(handler: (windows.media.playto.PlayToReceiver?, windows.media.playto.VolumeChangeRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 18, 19, delegate2(guidOf(0x9c3f7c84u, 0x9b4du, 0x5cdcu, 0x81441c2f617b6edeuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playto.PlayToReceiver(it) }
            val p1 = lent(a1) { windows.media.playto.VolumeChangeRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTimeUpdateRequested(handler: (windows.media.playto.PlayToReceiver?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 20, 21, delegate2(guidOf(0x7a89b9c2u, 0x78d4u, 0x5866u, 0x88f14cdc0a0e75b8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playto.PlayToReceiver(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStopRequested(handler: (windows.media.playto.PlayToReceiver?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 22, 23, delegate2(guidOf(0x7a89b9c2u, 0x78d4u, 0x5866u, 0x88f14cdc0a0e75b8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.playto.PlayToReceiver(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun notifyVolumeChange(volume: Double, mute: Boolean): Unit = memScoped {
        checkHresult(abiIPlayToReceiver_24(ptr, volume, (if (mute) 1 else 0).toUByte()))
        Unit
    }
    fun notifyRateChange(rate: Double): Unit = memScoped {
        checkHresult(abiIPlayToReceiver_25(ptr, rate))
        Unit
    }
    fun notifyLoadedMetadata(): Unit = memScoped {
        checkHresult(abiIPlayToReceiver_26(ptr))
        Unit
    }
    fun notifyTimeUpdate(currentTime: windows.foundation.TimeSpan): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        currentTime.write(s0)
        checkHresult(abiIPlayToReceiver_27(ptr, byValue(s0, 8L)))
        Unit
    }
    fun notifyDurationChange(duration: windows.foundation.TimeSpan): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        duration.write(s0)
        checkHresult(abiIPlayToReceiver_28(ptr, byValue(s0, 8L)))
        Unit
    }
    fun notifySeeking(): Unit = memScoped {
        checkHresult(abiIPlayToReceiver_29(ptr))
        Unit
    }
    fun notifySeeked(): Unit = memScoped {
        checkHresult(abiIPlayToReceiver_30(ptr))
        Unit
    }
    fun notifyPaused(): Unit = memScoped {
        checkHresult(abiIPlayToReceiver_31(ptr))
        Unit
    }
    fun notifyPlaying(): Unit = memScoped {
        checkHresult(abiIPlayToReceiver_32(ptr))
        Unit
    }
    fun notifyEnded(): Unit = memScoped {
        checkHresult(abiIPlayToReceiver_33(ptr))
        Unit
    }
    fun notifyError(): Unit = memScoped {
        checkHresult(abiIPlayToReceiver_34(ptr))
        Unit
    }
    fun notifyStopped(): Unit = memScoped {
        checkHresult(abiIPlayToReceiver_35(ptr))
        Unit
    }
    var friendlyName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayToReceiver_36(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPlayToReceiver_37(ptr, h0))
        }
    var supportsImage: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPlayToReceiver_39(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPlayToReceiver_38(ptr, (if (value) 1 else 0).toUByte()))
        }
    var supportsAudio: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPlayToReceiver_41(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPlayToReceiver_40(ptr, (if (value) 1 else 0).toUByte()))
        }
    var supportsVideo: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPlayToReceiver_43(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPlayToReceiver_42(ptr, (if (value) 1 else 0).toUByte()))
        }
    val properties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayToReceiver_44(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }
    suspend fun startAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlayToReceiver_45(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun stopAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlayToReceiver_46(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac15cf47u, 0xa162u, 0x4aa6u, 0xaf1b3aa35f3b9069uL)
    }
}

private fun abiIPlayToSource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayToSource_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayToSource_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayToSource_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPlayToSourceWithPreferredSourceUri_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayToSourceWithPreferredSourceUri_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PlayToSource(ptr: COpaquePointer) : Inspectable(ptr) {
    val connection: windows.media.playto.PlayToConnection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayToSource_6(ptr, out.ptr))
        out.value?.let { windows.media.playto.PlayToConnection(it) }
    }
    var next: windows.media.playto.PlayToSource?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayToSource_7(ptr, out.ptr))
        out.value?.let { windows.media.playto.PlayToSource(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPlayToSource_8(ptr, value?.ptr))
        }
    fun playNext(): Unit = memScoped {
        checkHresult(abiIPlayToSource_9(ptr))
        Unit
    }
    var preferredSourceUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayToSourceWithPreferredSourceUri_6(query(this@PlayToSource.ptr, guidOf(0xaab253ebu, 0x3301u, 0x4dc4u, 0xafbab2f2ed9635a0uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPlayToSourceWithPreferredSourceUri_7(query(this@PlayToSource.ptr, guidOf(0xaab253ebu, 0x3301u, 0x4dc4u, 0xafbab2f2ed9635a0uL)), value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7f138a08u, 0xfbb7u, 0x4b09u, 0x8356aa5f4e335c31uL)
    }
}

private fun abiIPlayToSourceDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class PlayToSourceDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiIPlayToSourceDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4100891du, 0x278eu, 0x4f29u, 0x859ba9e501053e7duL)
    }
}

private fun abiIPlayToSourceRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayToSourceRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayToSourceRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayToSourceRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PlayToSourceRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val deadline: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPlayToSourceRequest_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    fun displayErrorString(errorString: String): Unit = memScoped {
        val h0 = hstringOf(errorString)
        checkHresult(abiIPlayToSourceRequest_7(ptr, h0))
        Unit
    }
    fun getDeferral(): windows.media.playto.PlayToSourceDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayToSourceRequest_8(ptr, out.ptr))
        out.value?.let { windows.media.playto.PlayToSourceDeferral(it) }
    }
    fun setSource(value0: windows.media.playto.PlayToSource?): Unit = memScoped {
        checkHresult(abiIPlayToSourceRequest_9(ptr, value0?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf8584665u, 0x64f4u, 0x44a0u, 0xac0d468d2b8fda83uL)
    }
}

private fun abiIPlayToSourceRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PlayToSourceRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val sourceRequest: windows.media.playto.PlayToSourceRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayToSourceRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.playto.PlayToSourceRequest(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc5cdc330u, 0x29dfu, 0x4ec6u, 0x9da99fbdfcfc1b3euL)
    }
}

private fun abiIPlayToSourceSelectedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayToSourceSelectedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayToSourceSelectedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayToSourceSelectedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayToSourceSelectedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PlayToSourceSelectedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val friendlyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayToSourceSelectedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val icon: windows.storage.streams.IRandomAccessStreamWithContentType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayToSourceSelectedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamWithContentType(it) }
    }
    val supportsImage: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPlayToSourceSelectedEventArgs_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val supportsAudio: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPlayToSourceSelectedEventArgs_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val supportsVideo: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPlayToSourceSelectedEventArgs_10(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9d8511u, 0x5202u, 0x4dcbu, 0x8c67abda12bb3c12uL)
    }
}

private fun abiIPlaybackRateChangeRequestedEventArgs_6_14729(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PlaybackRateChangeRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val rate: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPlaybackRateChangeRequestedEventArgs_6_14729(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5661aeu, 0x2c88u, 0x4ccau, 0x8540d586095d13a5uL)
    }
}

private fun abiISourceChangeRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISourceChangeRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISourceChangeRequestedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISourceChangeRequestedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISourceChangeRequestedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISourceChangeRequestedEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

private fun abiIReference_1_6_14736(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_14736(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiISourceChangeRequestedEventArgs_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISourceChangeRequestedEventArgs_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_UInt32: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)

class IReference_UInt32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIReference_1_6_14736(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)
    }
}

private fun abiISourceChangeRequestedEventArgs_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_Object: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)

private fun abiIMapView_2_6_14740(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_14741(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_14742(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_14740(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_14741(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_14742(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)
    }
}

private fun abiISourceChangeRequestedEventArgs_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SourceChangeRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val stream: windows.storage.streams.IRandomAccessStreamWithContentType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISourceChangeRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamWithContentType(it) }
    }
    val title: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISourceChangeRequestedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val author: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISourceChangeRequestedEventArgs_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val album: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISourceChangeRequestedEventArgs_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val genre: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISourceChangeRequestedEventArgs_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISourceChangeRequestedEventArgs_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val date: windows.media.playto.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISourceChangeRequestedEventArgs_12(ptr, out.ptr))
        out.value?.let { windows.media.playto.IReference_DateTime(it) }
    }
    val thumbnail: windows.storage.streams.IRandomAccessStreamReference? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISourceChangeRequestedEventArgs_13(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
    val rating: windows.media.playto.IReference_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISourceChangeRequestedEventArgs_14(ptr, out.ptr))
        out.value?.let { windows.media.playto.IReference_UInt32(it) }
    }
    val properties: windows.media.playto.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISourceChangeRequestedEventArgs_15(ptr, out.ptr))
        out.value?.let { windows.media.playto.IMapView_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb3f3a96u, 0x7aa6u, 0x4a8bu, 0x86e754f6c6d34f64uL)
    }
}

private fun abiIVolumeChangeRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VolumeChangeRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val volume: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIVolumeChangeRequestedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f026d5cu, 0xcf75u, 0x4c2bu, 0x913e6d7c6c329179uL)
    }
}

