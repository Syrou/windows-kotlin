@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.control

import kotlinx.cinterop.*
import windows.runtime.*

class CurrentSessionChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6969cb39u, 0xbfau, 0x5fe0u, 0x8d7309cc5e5408e1uL)
    }
}

private fun abiIGlobalSystemMediaTransportControlsSession_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_GlobalSystemMediaTransportControlsSessionMediaProperties: CValue<GUID> get() = guidOf(0xb185e6f3u, 0xe0d8u, 0x51cbu, 0x913fc98d48c93c46uL)

private fun abiIGlobalSystemMediaTransportControlsSession_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSession_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSession_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIGlobalSystemMediaTransportControlsSession_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSession_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSession_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSession_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSession_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSession_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSession_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSession_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSession_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSession_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSession_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSession_21(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGlobalSystemMediaTransportControlsSession_22(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGlobalSystemMediaTransportControlsSession_23(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIGlobalSystemMediaTransportControlsSession_24(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

class GlobalSystemMediaTransportControlsSession(ptr: COpaquePointer) : Inspectable(ptr) {
    val sourceAppUserModelId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSession_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun tryGetMediaPropertiesAsync(): windows.media.control.GlobalSystemMediaTransportControlsSessionMediaProperties? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlobalSystemMediaTransportControlsSession_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x84593a3du, 0x951au, 0x55b6u, 0x83535205e577797buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.control.GlobalSystemMediaTransportControlsSessionMediaProperties(it) }
            }
        }
    }
    fun getTimelineProperties(): windows.media.control.GlobalSystemMediaTransportControlsSessionTimelineProperties? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSession_8(ptr, out.ptr))
        out.value?.let { windows.media.control.GlobalSystemMediaTransportControlsSessionTimelineProperties(it) }
    }
    fun getPlaybackInfo(): windows.media.control.GlobalSystemMediaTransportControlsSessionPlaybackInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSession_9(ptr, out.ptr))
        out.value?.let { windows.media.control.GlobalSystemMediaTransportControlsSessionPlaybackInfo(it) }
    }
    suspend fun tryPlayAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlobalSystemMediaTransportControlsSession_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryPauseAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlobalSystemMediaTransportControlsSession_11(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryStopAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlobalSystemMediaTransportControlsSession_12(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryRecordAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlobalSystemMediaTransportControlsSession_13(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryFastForwardAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlobalSystemMediaTransportControlsSession_14(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryRewindAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlobalSystemMediaTransportControlsSession_15(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun trySkipNextAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlobalSystemMediaTransportControlsSession_16(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun trySkipPreviousAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlobalSystemMediaTransportControlsSession_17(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryChangeChannelUpAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlobalSystemMediaTransportControlsSession_18(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryChangeChannelDownAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlobalSystemMediaTransportControlsSession_19(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryTogglePlayPauseAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlobalSystemMediaTransportControlsSession_20(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryChangeAutoRepeatModeAsync(requestedAutoRepeatMode: Int): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlobalSystemMediaTransportControlsSession_21(ptr, requestedAutoRepeatMode, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryChangePlaybackRateAsync(requestedPlaybackRate: Double): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlobalSystemMediaTransportControlsSession_22(ptr, requestedPlaybackRate, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryChangeShuffleActiveAsync(requestedShuffleState: Boolean): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlobalSystemMediaTransportControlsSession_23(ptr, (if (requestedShuffleState) 1 else 0).toUByte(), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryChangePlaybackPositionAsync(requestedPlaybackPosition: Long): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlobalSystemMediaTransportControlsSession_24(ptr, requestedPlaybackPosition, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    fun onTimelinePropertiesChanged(handler: (windows.media.control.GlobalSystemMediaTransportControlsSession?, windows.media.control.TimelinePropertiesChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 25, 26, delegate2(guidOf(0xe8bf62afu, 0xfac1u, 0x5fffu, 0x90530bf191ae777euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.control.GlobalSystemMediaTransportControlsSession(it) }
            val p1 = lent(a1) { windows.media.control.TimelinePropertiesChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPlaybackInfoChanged(handler: (windows.media.control.GlobalSystemMediaTransportControlsSession?, windows.media.control.PlaybackInfoChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 27, 28, delegate2(guidOf(0x2bdf1426u, 0xd41fu, 0x5896u, 0x897fefc0b0fa7392uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.control.GlobalSystemMediaTransportControlsSession(it) }
            val p1 = lent(a1) { windows.media.control.PlaybackInfoChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onMediaPropertiesChanged(handler: (windows.media.control.GlobalSystemMediaTransportControlsSession?, windows.media.control.MediaPropertiesChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 29, 30, delegate2(guidOf(0xf2ce2b7u, 0xafa7u, 0x5ed0u, 0x8cb68c40cf9b3a5fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.control.GlobalSystemMediaTransportControlsSession(it) }
            val p1 = lent(a1) { windows.media.control.MediaPropertiesChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7148c835u, 0x9b14u, 0x5ae2u, 0xab85dc9b1c14e1a8uL)
    }
}

private fun abiIGlobalSystemMediaTransportControlsSessionManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_GlobalSystemMediaTransportControlsSession: CValue<GUID> get() = guidOf(0x9b2672dau, 0x5088u, 0x5a1du, 0xacd9a3fc5ef1cfa4uL)

private fun abiIVectorView_1_6_13086(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_13087(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_GlobalSystemMediaTransportControlsSession(ptr: COpaquePointer) : ComVector<windows.media.control.GlobalSystemMediaTransportControlsSession?>(ptr) {
    override operator fun get(index: UInt): windows.media.control.GlobalSystemMediaTransportControlsSession? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_13086(ptr, index, out.ptr))
        out.value?.let { windows.media.control.GlobalSystemMediaTransportControlsSession(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13087(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b2672dau, 0x5088u, 0x5a1du, 0xacd9a3fc5ef1cfa4uL)
    }
}

private fun abiIGlobalSystemMediaTransportControlsSessionManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_GlobalSystemMediaTransportControlsSessionManager: CValue<GUID> get() = guidOf(0x3eec115eu, 0x7346u, 0x5c27u, 0x8c5fda78514a277buL)

private fun abiIGlobalSystemMediaTransportControlsSessionManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GlobalSystemMediaTransportControlsSessionManager(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getCurrentSession(): windows.media.control.GlobalSystemMediaTransportControlsSession? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionManager_6(ptr, out.ptr))
        out.value?.let { windows.media.control.GlobalSystemMediaTransportControlsSession(it) }
    }
    fun getSessions(): windows.media.control.IVectorView_GlobalSystemMediaTransportControlsSession? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionManager_7(ptr, out.ptr))
        out.value?.let { windows.media.control.IVectorView_GlobalSystemMediaTransportControlsSession(it) }
    }
    fun onCurrentSessionChanged(handler: (windows.media.control.GlobalSystemMediaTransportControlsSessionManager?, windows.media.control.CurrentSessionChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x228bd0edu, 0x1fa2u, 0x5e9bu, 0xa6ec42566173103buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.control.GlobalSystemMediaTransportControlsSessionManager(it) }
            val p1 = lent(a1) { windows.media.control.CurrentSessionChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSessionsChanged(handler: (windows.media.control.GlobalSystemMediaTransportControlsSessionManager?, windows.media.control.SessionsChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x2e2a8630u, 0xdc8cu, 0x530au, 0x9746bc984d4b029euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.control.GlobalSystemMediaTransportControlsSessionManager(it) }
            val p1 = lent(a1) { windows.media.control.SessionsChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcace8eacu, 0xe86eu, 0x504au, 0xab315ff8ff1bce49uL)
        suspend fun requestAsync(): windows.media.control.GlobalSystemMediaTransportControlsSessionManager? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIGlobalSystemMediaTransportControlsSessionManagerStatics_6(factory("Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager", guidOf(0x2050c4eeu, 0x11a0u, 0x57deu, 0xaed7c97c70338245uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x10f0074eu, 0x923du, 0x5510u, 0x8f4adde37754ca0euL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.media.control.GlobalSystemMediaTransportControlsSessionManager(it) }
                }
            }
        }
    
    }
}

private fun abiIGlobalSystemMediaTransportControlsSessionMediaProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionMediaProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionMediaProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionMediaProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionMediaProperties_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionMediaProperties_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_13086(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13087(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIGlobalSystemMediaTransportControlsSessionMediaProperties_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionMediaProperties_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_MediaPlaybackType: CValue<GUID> get() = guidOf(0xe289f7d8u, 0x6ba7u, 0x50abu, 0x9f136e4e51d15ca4uL)

private fun abiIReference_1_6_13098(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_MediaPlaybackType(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_13098(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe289f7d8u, 0x6ba7u, 0x50abu, 0x9f136e4e51d15ca4uL)
    }
}

private fun abiIGlobalSystemMediaTransportControlsSessionMediaProperties_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionMediaProperties_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GlobalSystemMediaTransportControlsSessionMediaProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    val title: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionMediaProperties_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val subtitle: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionMediaProperties_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val albumArtist: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionMediaProperties_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val artist: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionMediaProperties_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val albumTitle: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionMediaProperties_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val trackNumber: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionMediaProperties_11(ptr, out.ptr))
        out.value
    }
    val genres: windows.media.control.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionMediaProperties_12(ptr, out.ptr))
        out.value?.let { windows.media.control.IVectorView_String(it) }
    }
    val albumTrackCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionMediaProperties_13(ptr, out.ptr))
        out.value
    }
    val playbackType: windows.media.control.IReference_MediaPlaybackType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionMediaProperties_14(ptr, out.ptr))
        out.value?.let { windows.media.control.IReference_MediaPlaybackType(it) }
    }
    val thumbnail: windows.storage.streams.IRandomAccessStreamReference? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionMediaProperties_15(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68856cf6u, 0xadb4u, 0x54b2u, 0xac1605837907acb6uL)
    }
}

private fun abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GlobalSystemMediaTransportControlsSessionPlaybackControls(ptr: COpaquePointer) : Inspectable(ptr) {
    val isPlayEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isPauseEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isStopEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isRecordEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isFastForwardEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isRewindEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isNextEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isPreviousEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isChannelUpEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isChannelDownEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_15(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isPlayPauseToggleEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isShuffleEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_17(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isRepeatEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isPlaybackRateEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_19(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isPlaybackPositionEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionPlaybackControls_20(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6501a3e6u, 0xbc7au, 0x503au, 0xbb1b68f158f3fb03uL)
    }
}

private fun abiIGlobalSystemMediaTransportControlsSessionPlaybackInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionPlaybackInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionPlaybackInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_MediaPlaybackAutoRepeatMode: CValue<GUID> get() = guidOf(0x50a7f41fu, 0x58d5u, 0x5c4du, 0x94758dd1acd65836uL)

class IReference_MediaPlaybackAutoRepeatMode(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_13098(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50a7f41fu, 0x58d5u, 0x5c4du, 0x94758dd1acd65836uL)
    }
}

private fun abiIGlobalSystemMediaTransportControlsSessionPlaybackInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Double: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)

class IReference_Double(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIReference_1_6_13098(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)
    }
}

private fun abiIGlobalSystemMediaTransportControlsSessionPlaybackInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Boolean: CValue<GUID> get() = guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)

class IReference_Boolean(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReference_1_6_13098(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)
    }
}

private fun abiIGlobalSystemMediaTransportControlsSessionPlaybackInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GlobalSystemMediaTransportControlsSessionPlaybackInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val controls: windows.media.control.GlobalSystemMediaTransportControlsSessionPlaybackControls? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionPlaybackInfo_6(ptr, out.ptr))
        out.value?.let { windows.media.control.GlobalSystemMediaTransportControlsSessionPlaybackControls(it) }
    }
    val playbackStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionPlaybackInfo_7(ptr, out.ptr))
        out.value
    }
    val playbackType: windows.media.control.IReference_MediaPlaybackType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionPlaybackInfo_8(ptr, out.ptr))
        out.value?.let { windows.media.control.IReference_MediaPlaybackType(it) }
    }
    val autoRepeatMode: windows.media.control.IReference_MediaPlaybackAutoRepeatMode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionPlaybackInfo_9(ptr, out.ptr))
        out.value?.let { windows.media.control.IReference_MediaPlaybackAutoRepeatMode(it) }
    }
    val playbackRate: windows.media.control.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionPlaybackInfo_10(ptr, out.ptr))
        out.value?.let { windows.media.control.IReference_Double(it) }
    }
    val isShuffleActive: windows.media.control.IReference_Boolean? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionPlaybackInfo_11(ptr, out.ptr))
        out.value?.let { windows.media.control.IReference_Boolean(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94b4b6cfu, 0xe8bau, 0x51adu, 0x87a7c10ade106127uL)
    }
}

object GlobalSystemMediaTransportControlsSessionPlaybackStatus {
    const val Closed: Int = 0
    const val Opened: Int = 1
    const val Changing: Int = 2
    const val Stopped: Int = 3
    const val Playing: Int = 4
    const val Paused: Int = 5
}

private fun abiIGlobalSystemMediaTransportControlsSessionTimelineProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionTimelineProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionTimelineProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionTimelineProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionTimelineProperties_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalSystemMediaTransportControlsSessionTimelineProperties_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GlobalSystemMediaTransportControlsSessionTimelineProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    val startTime: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionTimelineProperties_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val endTime: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionTimelineProperties_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val minSeekTime: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionTimelineProperties_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val maxSeekTime: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionTimelineProperties_9(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val position: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionTimelineProperties_10(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val lastUpdatedTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGlobalSystemMediaTransportControlsSessionTimelineProperties_11(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xede34136u, 0x6f25u, 0x588du, 0x8ecfea5b6735aaa5uL)
    }
}

class MediaPropertiesChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d3741cbu, 0xadf0u, 0x5cefu, 0x91bacfabcdd77678uL)
    }
}

class PlaybackInfoChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x786756c2u, 0xbc0du, 0x50a5u, 0x8807054291fef139uL)
    }
}

class SessionsChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbbf0cd32u, 0x42c4u, 0x5a58u, 0xb317f34bbfbd26e0uL)
    }
}

class TimelinePropertiesChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29033a2fu, 0xc923u, 0x5a77u, 0xbcaf055ff415ad32uL)
    }
}

