@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.dialprotocol

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIDialApp_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_DialAppLaunchResult: CValue<GUID> get() = guidOf(0x4512c15eu, 0x1fc4u, 0x5648u, 0xbd4951533a3fe6b4uL)

private fun abiIDialApp_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_DialAppStopResult: CValue<GUID> get() = guidOf(0x8598f24eu, 0xd62u, 0x517au, 0x961c31fca73acedduL)

private fun abiIDialApp_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_DialAppStateDetails: CValue<GUID> get() = guidOf(0xe50a07a2u, 0x2cefu, 0x5fc7u, 0xb14cd6dd8517c58euL)

private fun abiIDialApp_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DialApp(ptr: COpaquePointer) : Inspectable(ptr) {
    val appName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDialApp_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun requestLaunchAsync(appArgument: String): Int {
        val operation = memScoped {
            val h0 = hstringOf(appArgument)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDialApp_7(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x164c0aa8u, 0x3d2bu, 0x579bu, 0x94a3cc4925c695ecuL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun stopAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDialApp_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc755f54au, 0xef7bu, 0x563au, 0x9b14462e72d9665auL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun getAppStateAsync(): windows.media.dialprotocol.DialAppStateDetails? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDialApp_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x38c62dd5u, 0x1f16u, 0x55c0u, 0x8ec7ca0fc841d614uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.dialprotocol.DialAppStateDetails(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x555ffbd3u, 0x45b7u, 0x49f3u, 0xbbd7302db6084646uL)
    }
}

object DialAppLaunchResult {
    const val Launched: Int = 0
    const val FailedToLaunch: Int = 1
    const val NotFound: Int = 2
    const val NetworkFailure: Int = 3
}

object DialAppState {
    const val Unknown: Int = 0
    const val Stopped: Int = 1
    const val Running: Int = 2
    const val NetworkFailure: Int = 3
}

private fun abiIDialAppStateDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDialAppStateDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DialAppStateDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDialAppStateDetails_6(ptr, out.ptr))
        out.value
    }
    val fullXml: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDialAppStateDetails_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xddc4a4a1u, 0xf5deu, 0x400du, 0xbea48c8466bb2961uL)
    }
}

object DialAppStopResult {
    const val Stopped: Int = 0
    const val StopFailed: Int = 1
    const val OperationNotSupported: Int = 2
    const val NetworkFailure: Int = 3
}

private fun abiIDialDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDialDevice_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDialDevice2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDialDevice2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDialDeviceStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_DialDevice: CValue<GUID> get() = guidOf(0x471cada5u, 0x1ee4u, 0x51c0u, 0xb6b5bf72f5f50422uL)

private fun abiIDialDeviceStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIDialDeviceStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class DialDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDialDevice_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getDialApp(appName: String): windows.media.dialprotocol.DialApp? = memScoped {
        val h0 = hstringOf(appName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDialDevice_7(ptr, h0, out.ptr))
        out.value?.let { windows.media.dialprotocol.DialApp(it) }
    }
    val friendlyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDialDevice2_6(query(this@DialDevice.ptr, guidOf(0xbab7f3d5u, 0x5bfbu, 0x4ebau, 0x8b32b57c5c5ee5c9uL)), out.ptr))
        takeHstring(out.value)
    }
    val thumbnail: windows.storage.streams.IRandomAccessStreamReference? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDialDevice2_7(query(this@DialDevice.ptr, guidOf(0xbab7f3d5u, 0x5bfbu, 0x4ebau, 0x8b32b57c5c5ee5c9uL)), out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfff0edafu, 0x759fu, 0x41d2u, 0xa20a7f29ce0b3784uL)
        fun getDeviceSelector(appName: String): String = memScoped {
            val h0 = hstringOf(appName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDialDeviceStatics_6(factory("Windows.Media.DialProtocol.DialDevice", guidOf(0xaa69cc95u, 0x1f8u, 0x4758u, 0x84612bbd1cdc3cf3uL)), h0, out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(value0: String): windows.media.dialprotocol.DialDevice? {
            val operation = memScoped {
                val h0 = hstringOf(value0)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDialDeviceStatics_7(factory("Windows.Media.DialProtocol.DialDevice", guidOf(0xaa69cc95u, 0x1f8u, 0x4758u, 0x84612bbd1cdc3cf3uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x81bc7d1bu, 0x7d06u, 0x555fu, 0x811b42ec0fa71b55uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.media.dialprotocol.DialDevice(it) }
                }
            }
        }
    
        suspend fun deviceInfoSupportsDialAsync(device: windows.devices.enumeration.DeviceInformation?): Boolean {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDialDeviceStatics_8(factory("Windows.Media.DialProtocol.DialDevice", guidOf(0xaa69cc95u, 0x1f8u, 0x4758u, 0x84612bbd1cdc3cf3uL)), device?.ptr, out.ptr))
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

object DialDeviceDisplayStatus {
    const val None: Int = 0
    const val Connecting: Int = 1
    const val Connected: Int = 2
    const val Disconnecting: Int = 3
    const val Disconnected: Int = 4
    const val Error: Int = 5
}

private fun abiIDialDevicePicker_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDialDevicePicker_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDialDevicePicker_14(self: COpaquePointer?, a0: Long): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDialDevicePicker_15(self: COpaquePointer?, a0: Long, a1: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIDialDevicePicker_16(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDialDevicePicker_17(self: COpaquePointer?, a0: Long, a1: Int, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIDialDevicePicker_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDialDevicePicker_19(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

class DialDevicePicker(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.DialProtocol.DialDevicePicker"))
    val filter: windows.media.dialprotocol.DialDevicePickerFilter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDialDevicePicker_6(ptr, out.ptr))
        out.value?.let { windows.media.dialprotocol.DialDevicePickerFilter(it) }
    }
    val appearance: windows.devices.enumeration.DevicePickerAppearance? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDialDevicePicker_7(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.DevicePickerAppearance(it) }
    }
    fun onDialDeviceSelected(handler: (windows.media.dialprotocol.DialDevicePicker?, windows.media.dialprotocol.DialDeviceSelectedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x8375c0d7u, 0xe7c3u, 0x56bcu, 0x988046b69ca10d45uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.dialprotocol.DialDevicePicker(it) }
            val p1 = lent(a1) { windows.media.dialprotocol.DialDeviceSelectedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDisconnectButtonClicked(handler: (windows.media.dialprotocol.DialDevicePicker?, windows.media.dialprotocol.DialDisconnectButtonClickedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x13492af0u, 0x1c7fu, 0x57e8u, 0xb57ea5ae8f2c462euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.dialprotocol.DialDevicePicker(it) }
            val p1 = lent(a1) { windows.media.dialprotocol.DialDisconnectButtonClickedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDialDevicePickerDismissed(handler: (windows.media.dialprotocol.DialDevicePicker?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xdac94028u, 0x1b44u, 0x5f45u, 0xb9e3abcf4ab044bfuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.dialprotocol.DialDevicePicker(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun show(selection: windows.foundation.Rect): Unit = memScoped {
        val s0 = allocArray<LongVar>(2)
        selection.write(s0)
        checkHresult(abiIDialDevicePicker_14(ptr, byValue(s0, 16L)))
        Unit
    }
    fun show(selection: windows.foundation.Rect, preferredPlacement: Int): Unit = memScoped {
        val s0 = allocArray<LongVar>(2)
        selection.write(s0)
        checkHresult(abiIDialDevicePicker_15(ptr, byValue(s0, 16L), preferredPlacement))
        Unit
    }
    suspend fun pickSingleDialDeviceAsync(selection: windows.foundation.Rect): windows.media.dialprotocol.DialDevice? {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(2)
            selection.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDialDevicePicker_16(ptr, byValue(s0, 16L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x81bc7d1bu, 0x7d06u, 0x555fu, 0x811b42ec0fa71b55uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.dialprotocol.DialDevice(it) }
            }
        }
    }
    suspend fun pickSingleDialDeviceAsync(selection: windows.foundation.Rect, preferredPlacement: Int): windows.media.dialprotocol.DialDevice? {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(2)
            selection.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDialDevicePicker_17(ptr, byValue(s0, 16L), preferredPlacement, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x81bc7d1bu, 0x7d06u, 0x555fu, 0x811b42ec0fa71b55uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.dialprotocol.DialDevice(it) }
            }
        }
    }
    fun hide(): Unit = memScoped {
        checkHresult(abiIDialDevicePicker_18(ptr))
        Unit
    }
    fun setDisplayStatus(device: windows.media.dialprotocol.DialDevice?, status: Int): Unit = memScoped {
        checkHresult(abiIDialDevicePicker_19(ptr, device?.ptr, status))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xba7e520au, 0xff59u, 0x4f4bu, 0xbdacd89f495ad6e1uL)
    }
}

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

private fun abiIVector_1_6_13980(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_13981(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_13982(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_13983(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_13982(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13983(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIVector_1_8_13984(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_13985(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_13986(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_13987(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_13988(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_13989(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_13990(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_13980(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_13981(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.media.dialprotocol.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_13984(ptr, out.ptr))
        out.value?.let { windows.media.dialprotocol.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_13985(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_13986(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_13987(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_13988(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_13989(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_13990(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIDialDevicePickerFilter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DialDevicePickerFilter(ptr: COpaquePointer) : Inspectable(ptr) {
    val supportedAppNames: windows.media.dialprotocol.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDialDevicePickerFilter_6(ptr, out.ptr))
        out.value?.let { windows.media.dialprotocol.IVector_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc17c93bau, 0x86c0u, 0x485du, 0xb8d60f9a8f641590uL)
    }
}

private fun abiIDialDeviceSelectedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DialDeviceSelectedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val selectedDialDevice: windows.media.dialprotocol.DialDevice? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDialDeviceSelectedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.dialprotocol.DialDevice(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x480b92adu, 0xac76u, 0x47ebu, 0x9c06a19304da0247uL)
    }
}

private fun abiIDialDisconnectButtonClickedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DialDisconnectButtonClickedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val device: windows.media.dialprotocol.DialDevice? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDialDisconnectButtonClickedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.dialprotocol.DialDevice(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x52765152u, 0x9c81u, 0x4e55u, 0xadc20ebe99cde3b6uL)
    }
}

val IID_IAsyncOperation_IMap_String_String: CValue<GUID> get() = guidOf(0x84e30b9cu, 0x351du, 0x5fcbu, 0x8b0abc145407f915uL)

private fun abiIDialReceiverApp_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_6_13995(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_13996(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_13997(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_String: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)

private fun abiIMapView_2_6_13998(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_13999(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_14000(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_13998(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_13999(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_14000(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)
    }
}

private fun abiIMap_2_9_14001(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_14002(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_14003(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_14004(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IMap_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_13995(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_13996(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_13997(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.media.dialprotocol.IMapView_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_14001(ptr, out.ptr))
        out.value?.let { windows.media.dialprotocol.IMapView_String_String(it) }
    }
    fun insert(key: String, value0: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val h1 = hstringOf(value0)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_14002(ptr, h0, h1, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_14003(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_14004(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)
    }
}

val IID_IIterable_IKeyValuePair_String_String: CValue<GUID> get() = guidOf(0xe9bdaaf0u, 0xcbf6u, 0x5c72u, 0xbe9029cbf3a1319buL)

val IID_IIterator_IKeyValuePair_String_String: CValue<GUID> get() = guidOf(0x5eb86f1u, 0x7140u, 0x5517u, 0xb88dcbaebe57e6b1uL)

val IID_IKeyValuePair_String_String: CValue<GUID> get() = guidOf(0x60310303u, 0x49c5u, 0x52e6u, 0xabc6a9b36eccc716uL)

private fun abiIKeyValuePair_2_6_14005(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyValuePair_2_7_14006(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IKeyValuePair_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6_14005(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_14006(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60310303u, 0x49c5u, 0x52e6u, 0xabc6a9b36eccc716uL)
    }
}

private fun abiIIterator_1_6_14007(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_14008(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_14009(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_IKeyValuePair_String_String(ptr: COpaquePointer) : ComIterator<windows.media.dialprotocol.IKeyValuePair_String_String?>(ptr) {
    override val current: windows.media.dialprotocol.IKeyValuePair_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_14007(ptr, out.ptr))
        out.value?.let { windows.media.dialprotocol.IKeyValuePair_String_String(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_14008(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_14009(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5eb86f1u, 0x7140u, 0x5517u, 0xb88dcbaebe57e6b1uL)
    }
}

private fun abiIIterable_1_6_14010(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_IKeyValuePair_String_String(ptr: COpaquePointer) : ComIterable<windows.media.dialprotocol.IKeyValuePair_String_String?>(ptr) {
    override fun first(): windows.media.dialprotocol.IIterator_IKeyValuePair_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_14010(ptr, out.ptr))
        out.value?.let { windows.media.dialprotocol.IIterator_IKeyValuePair_String_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe9bdaaf0u, 0xcbf6u, 0x5c72u, 0xbe9029cbf3a1319buL)
    }
}

private fun abiIDialReceiverApp_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_String: CValue<GUID> get() = guidOf(0x3e1fe603u, 0xf897u, 0x5263u, 0xb3280806426b8a79uL)

private fun abiIDialReceiverApp2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDialReceiverAppStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DialReceiverApp(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getAdditionalDataAsync(): windows.media.dialprotocol.IMap_String_String? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDialReceiverApp_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x39bb624eu, 0xb5c6u, 0x5785u, 0xba463f45aaf3ef35uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.dialprotocol.IMap_String_String(it) }
            }
        }
    }
    suspend fun setAdditionalDataAsync(additionalData: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = additionalData?.let { query(it.ptr, guidOf(0xe9bdaaf0u, 0xcbf6u, 0x5c72u, 0xbe9029cbf3a1319buL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDialReceiverApp_7(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun getUniqueDeviceNameAsync(): String {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDialReceiverApp2_6(query(this@DialReceiverApp.ptr, guidOf(0x530c5805u, 0x9130u, 0x42acu, 0xa5041977dcb2ea8auL)), out.ptr))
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

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd3e7c57u, 0x5045u, 0x470eu, 0xb3044dd9b13e7d11uL)
        val current: windows.media.dialprotocol.DialReceiverApp? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDialReceiverAppStatics_6(factory("Windows.Media.DialProtocol.DialReceiverApp", guidOf(0x53183a3cu, 0x4c36u, 0x4d02u, 0xb28af2a9da38ec52uL)), out.ptr))
            out.value?.let { windows.media.dialprotocol.DialReceiverApp(it) }
        }
    
    }
}

