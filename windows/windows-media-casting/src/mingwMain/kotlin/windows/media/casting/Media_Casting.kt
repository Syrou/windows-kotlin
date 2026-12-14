@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.casting

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiICastingConnection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICastingConnection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICastingConnection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICastingConnection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_CastingConnectionErrorStatus: CValue<GUID> get() = guidOf(0x25c821bcu, 0xdeb8u, 0x5850u, 0x8af2d3ac35426bd2uL)

private fun abiICastingConnection_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICastingConnection_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_12970(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class CastingConnection(ptr: COpaquePointer) : Inspectable(ptr) {
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICastingConnection_6(ptr, out.ptr))
        out.value
    }
    val device: windows.media.casting.CastingDevice? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICastingConnection_7(ptr, out.ptr))
        out.value?.let { windows.media.casting.CastingDevice(it) }
    }
    var source: windows.media.casting.CastingSource?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICastingConnection_8(ptr, out.ptr))
        out.value?.let { windows.media.casting.CastingSource(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICastingConnection_9(ptr, value?.ptr))
        }
    fun onStateChanged(handler: (windows.media.casting.CastingConnection?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xf1576170u, 0x9b08u, 0x5a9bu, 0x87d2c1ac47bc6681uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.casting.CastingConnection(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onErrorOccurred(handler: (windows.media.casting.CastingConnection?, windows.media.casting.CastingConnectionErrorOccurredEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x78afbbd0u, 0x9811u, 0x5f0eu, 0x956647c3e8cdd929uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.casting.CastingConnection(it) }
            val p1 = lent(a1) { windows.media.casting.CastingConnectionErrorOccurredEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun requestStartCastingAsync(value0: windows.media.casting.CastingSource?): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICastingConnection_14(ptr, value0?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7216a94au, 0xa10au, 0x5763u, 0x8e96bf33c582ed92uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun disconnectAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICastingConnection_15(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7216a94au, 0xa10au, 0x5763u, 0x8e96bf33c582ed92uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_12970(query(this@CastingConnection.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd951653u, 0xc2f1u, 0x4498u, 0x8b785fb4cd3640dduL)
    }
}

private fun abiICastingConnectionErrorOccurredEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICastingConnectionErrorOccurredEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CastingConnectionErrorOccurredEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val errorStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICastingConnectionErrorOccurredEventArgs_6(ptr, out.ptr))
        out.value
    }
    val message: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICastingConnectionErrorOccurredEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7fb3c69u, 0x8719u, 0x4f00u, 0x81fb961863c79a32uL)
    }
}

object CastingConnectionErrorStatus {
    const val Succeeded: Int = 0
    const val DeviceDidNotRespond: Int = 1
    const val DeviceError: Int = 2
    const val DeviceLocked: Int = 3
    const val ProtectedPlaybackFailed: Int = 4
    const val InvalidCastingSource: Int = 5
    const val Unknown: Int = 6
}

object CastingConnectionState {
    const val Disconnected: Int = 0
    const val Connected: Int = 1
    const val Rendering: Int = 2
    const val Disconnecting: Int = 3
    const val Connecting: Int = 4
}

private fun abiICastingDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICastingDevice_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICastingDevice_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_CastingPlaybackTypes: CValue<GUID> get() = guidOf(0xdff10e53u, 0x4c5eu, 0x5dbau, 0x9269cd61881bb8b3uL)

private fun abiICastingDevice_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICastingDevice_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICastingDeviceStatics_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

val IID_IAsyncOperation_String: CValue<GUID> get() = guidOf(0x3e1fe603u, 0xf897u, 0x5263u, 0xb3280806426b8a79uL)

private fun abiICastingDeviceStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_CastingDevice: CValue<GUID> get() = guidOf(0x1b4ee058u, 0x4c69u, 0x5e70u, 0x8834c1d171cc1b22uL)

private fun abiICastingDeviceStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiICastingDeviceStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class CastingDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICastingDevice_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val friendlyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICastingDevice_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val icon: windows.storage.streams.IRandomAccessStreamWithContentType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICastingDevice_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamWithContentType(it) }
    }
    suspend fun getSupportedCastingPlaybackTypesAsync(): UInt {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICastingDevice_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb55e550cu, 0xdfa8u, 0x50beu, 0xbe8f5d42c9dac120uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun createCastingConnection(): windows.media.casting.CastingConnection? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICastingDevice_10(ptr, out.ptr))
        out.value?.let { windows.media.casting.CastingConnection(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde721c83u, 0x4a43u, 0x4ad1u, 0xa6d22492a796c3f2uL)
        fun getDeviceSelector(type: UInt): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICastingDeviceStatics_6(factory("Windows.Media.Casting.CastingDevice", guidOf(0xe7d958d7u, 0x4d13u, 0x4237u, 0xa3654c4f6a4cfd2fuL)), type, out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun getDeviceSelectorFromCastingSourceAsync(castingSource: windows.media.casting.CastingSource?): String {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICastingDeviceStatics_7(factory("Windows.Media.Casting.CastingDevice", guidOf(0xe7d958d7u, 0x4d13u, 0x4237u, 0xa3654c4f6a4cfd2fuL)), castingSource?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    takeHstring(out.value)
                }
            }
        }
    
        suspend fun fromIdAsync(value0: String): windows.media.casting.CastingDevice? {
            val operation = memScoped {
                val h0 = hstringOf(value0)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICastingDeviceStatics_8(factory("Windows.Media.Casting.CastingDevice", guidOf(0xe7d958d7u, 0x4d13u, 0x4237u, 0xa3654c4f6a4cfd2fuL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xf0c69b9eu, 0x14cbu, 0x510au, 0x8ef07e86d771baafuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.media.casting.CastingDevice(it) }
                }
            }
        }
    
        suspend fun deviceInfoSupportsCastingAsync(device: windows.devices.enumeration.DeviceInformation?): Boolean {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICastingDeviceStatics_9(factory("Windows.Media.Casting.CastingDevice", guidOf(0xe7d958d7u, 0x4d13u, 0x4237u, 0xa3654c4f6a4cfd2fuL)), device?.ptr, out.ptr))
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
    
    }
}

private fun abiICastingDevicePicker_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICastingDevicePicker_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICastingDevicePicker_12(self: COpaquePointer?, a0: Long): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICastingDevicePicker_13(self: COpaquePointer?, a0: Long, a1: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiICastingDevicePicker_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class CastingDevicePicker(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Casting.CastingDevicePicker"))
    val filter: windows.media.casting.CastingDevicePickerFilter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICastingDevicePicker_6(ptr, out.ptr))
        out.value?.let { windows.media.casting.CastingDevicePickerFilter(it) }
    }
    val appearance: windows.devices.enumeration.DevicePickerAppearance? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICastingDevicePicker_7(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.DevicePickerAppearance(it) }
    }
    fun onCastingDeviceSelected(handler: (windows.media.casting.CastingDevicePicker?, windows.media.casting.CastingDeviceSelectedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xb3655b33u, 0xc4adu, 0x5f4cu, 0xa187b2e4c770a16buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.casting.CastingDevicePicker(it) }
            val p1 = lent(a1) { windows.media.casting.CastingDeviceSelectedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCastingDevicePickerDismissed(handler: (windows.media.casting.CastingDevicePicker?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xa64b972bu, 0xaa63u, 0x5c61u, 0x9cdecd6ffea8a247uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.casting.CastingDevicePicker(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun show(selection: windows.foundation.Rect): Unit = memScoped {
        val s0 = allocArray<LongVar>(2)
        selection.write(s0)
        checkHresult(abiICastingDevicePicker_12(ptr, byValue(s0, 16L)))
        Unit
    }
    fun show(selection: windows.foundation.Rect, preferredPlacement: Int): Unit = memScoped {
        val s0 = allocArray<LongVar>(2)
        selection.write(s0)
        checkHresult(abiICastingDevicePicker_13(ptr, byValue(s0, 16L), preferredPlacement))
        Unit
    }
    fun hide(): Unit = memScoped {
        checkHresult(abiICastingDevicePicker_14(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcd39924u, 0x591u, 0x49beu, 0xaacb4b82ee756a95uL)
    }
}

private fun abiICastingDevicePickerFilter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICastingDevicePickerFilter_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICastingDevicePickerFilter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICastingDevicePickerFilter_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICastingDevicePickerFilter_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICastingDevicePickerFilter_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IVector_CastingSource: CValue<GUID> get() = guidOf(0xc2e3dea8u, 0x92e0u, 0x50afu, 0x9c9383b3e86b73b4uL)

private fun abiIVector_1_6_12993(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_12994(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_CastingSource: CValue<GUID> get() = guidOf(0x7828da61u, 0xdea4u, 0x5485u, 0xb27a8f78e0472402uL)

private fun abiIVectorView_1_6_12995(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_12996(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_CastingSource(ptr: COpaquePointer) : ComVector<windows.media.casting.CastingSource?>(ptr) {
    override operator fun get(index: UInt): windows.media.casting.CastingSource? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_12995(ptr, index, out.ptr))
        out.value?.let { windows.media.casting.CastingSource(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_12996(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7828da61u, 0xdea4u, 0x5485u, 0xb27a8f78e0472402uL)
    }
}

private fun abiIVector_1_8_12997(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_12998(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_12999(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_13000(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_13001(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_13002(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_13003(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_CastingSource(ptr: COpaquePointer) : ComVector<windows.media.casting.CastingSource?>(ptr) {
    override operator fun get(index: UInt): windows.media.casting.CastingSource? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_12993(ptr, index, out.ptr))
        out.value?.let { windows.media.casting.CastingSource(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_12994(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.media.casting.IVectorView_CastingSource? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_12997(ptr, out.ptr))
        out.value?.let { windows.media.casting.IVectorView_CastingSource(it) }
    }
    operator fun set(index: UInt, value0: windows.media.casting.CastingSource?): Unit = memScoped {
        checkHresult(abiIVector_1_10_12998(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.media.casting.CastingSource?): Unit = memScoped {
        checkHresult(abiIVector_1_11_12999(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_13000(ptr, index))
        Unit
    }
    fun append(value0: windows.media.casting.CastingSource?): Unit = memScoped {
        checkHresult(abiIVector_1_13_13001(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_13002(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_13003(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2e3dea8u, 0x92e0u, 0x50afu, 0x9c9383b3e86b73b4uL)
    }
}

private fun abiICastingDevicePickerFilter_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CastingDevicePickerFilter(ptr: COpaquePointer) : Inspectable(ptr) {
    var supportsAudio: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICastingDevicePickerFilter_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICastingDevicePickerFilter_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var supportsVideo: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICastingDevicePickerFilter_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICastingDevicePickerFilter_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var supportsPictures: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICastingDevicePickerFilter_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICastingDevicePickerFilter_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    val supportedCastingSources: windows.media.casting.IVector_CastingSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICastingDevicePickerFilter_12(ptr, out.ptr))
        out.value?.let { windows.media.casting.IVector_CastingSource(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe8c619cu, 0xb563u, 0x4354u, 0xae339fdaad8c6291uL)
    }
}

private fun abiICastingDeviceSelectedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CastingDeviceSelectedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val selectedCastingDevice: windows.media.casting.CastingDevice? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICastingDeviceSelectedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.casting.CastingDevice(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc439e86u, 0xdd57u, 0x4d0du, 0x9400af45e4fb3663uL)
    }
}

object CastingPlaybackTypes {
    const val None: Int = 0
    const val Audio: Int = 1
    const val Video: Int = 2
    const val Picture: Int = 4
}

private fun abiICastingSource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICastingSource_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CastingSource(ptr: COpaquePointer) : Inspectable(ptr) {
    var preferredSourceUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICastingSource_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICastingSource_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf429ea72u, 0x3467u, 0x47e6u, 0xa027522923e9d727uL)
    }
}

