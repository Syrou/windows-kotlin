@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.wifidirect.services

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIWiFiDirectService_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_WiFiDirectServiceConfigurationMethod: CValue<GUID> get() = guidOf(0xdc710fe1u, 0x7f04u, 0x515bu, 0x8ac11c5d3c0d2b28uL)

private fun abiIVectorView_1_6_8914(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_8915(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_WiFiDirectServiceConfigurationMethod(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_8914(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8915(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc710fe1u, 0x7f04u, 0x515bu, 0x8ac11c5d3c0d2b28uL)
    }
}

private fun abiIWiFiDirectService_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectService_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectService_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWiFiDirectService_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectService_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectService_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_WiFiDirectServiceProvisioningInfo: CValue<GUID> get() = guidOf(0xd7fa4dc4u, 0x4730u, 0x506eu, 0xbff0801eb4a831a8uL)

private fun abiIWiFiDirectService_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_WiFiDirectServiceSession: CValue<GUID> get() = guidOf(0xc2da4e97u, 0x728bu, 0x5401u, 0xa9d93a0185450af2uL)

private fun abiIWiFiDirectService_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectService_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWiFiDirectServiceStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWiFiDirectServiceStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_WiFiDirectService: CValue<GUID> get() = guidOf(0xc4fa2ae8u, 0x4ff7u, 0x5aa0u, 0xaf97ed85ea66f9aeuL)

private fun abiIWiFiDirectServiceStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class WiFiDirectService(ptr: COpaquePointer) : Inspectable(ptr) {
    val remoteServiceInfo: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectService_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val supportedConfigurationMethods: windows.devices.wifidirect.services.IVectorView_WiFiDirectServiceConfigurationMethod? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectService_7(ptr, out.ptr))
        out.value?.let { windows.devices.wifidirect.services.IVectorView_WiFiDirectServiceConfigurationMethod(it) }
    }
    var preferGroupOwnerMode: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWiFiDirectService_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIWiFiDirectService_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var sessionInfo: windows.storage.streams.IBuffer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectService_10(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiIWiFiDirectService_11(ptr, q0))
        }
    val serviceError: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWiFiDirectService_12(ptr, out.ptr))
        out.value
    }
    fun onSessionDeferred(handler: (windows.devices.wifidirect.services.WiFiDirectService?, windows.devices.wifidirect.services.WiFiDirectServiceSessionDeferredEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0xfc3dfc2cu, 0x9cfau, 0x5822u, 0xba3fff3afb65777euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.wifidirect.services.WiFiDirectService(it) }
            val p1 = lent(a1) { windows.devices.wifidirect.services.WiFiDirectServiceSessionDeferredEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun getProvisioningInfoAsync(selectedConfigurationMethod: Int): windows.devices.wifidirect.services.WiFiDirectServiceProvisioningInfo? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWiFiDirectService_15(ptr, selectedConfigurationMethod, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x94cb9568u, 0x40au, 0x5186u, 0xa3c952680ee17984uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.wifidirect.services.WiFiDirectServiceProvisioningInfo(it) }
            }
        }
    }
    suspend fun connectAsync(): windows.devices.wifidirect.services.WiFiDirectServiceSession? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWiFiDirectService_16(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb29de711u, 0x60b8u, 0x59dau, 0x8f4dfc79d8ccd422uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.wifidirect.services.WiFiDirectServiceSession(it) }
            }
        }
    }
    suspend fun connectAsync(pin: String): windows.devices.wifidirect.services.WiFiDirectServiceSession? {
        val operation = memScoped {
            val h0 = hstringOf(pin)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWiFiDirectService_17(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb29de711u, 0x60b8u, 0x59dau, 0x8f4dfc79d8ccd422uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.wifidirect.services.WiFiDirectServiceSession(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50aabbb8u, 0x5f71u, 0x45ecu, 0x84f1a1e4fc7879a3uL)
        fun getSelector(serviceName: String): String = memScoped {
            val h0 = hstringOf(serviceName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWiFiDirectServiceStatics_6(factory("Windows.Devices.WiFiDirect.Services.WiFiDirectService", guidOf(0x7db40045u, 0xfd74u, 0x4688u, 0xb7255dce86acf233uL)), h0, out.ptr))
            takeHstring(out.value)
        }
    
        fun getSelector(serviceName: String, serviceInfoFilter: Inspectable?): String = memScoped {
            val h0 = hstringOf(serviceName)
            val q1 = serviceInfoFilter?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWiFiDirectServiceStatics_7(factory("Windows.Devices.WiFiDirect.Services.WiFiDirectService", guidOf(0x7db40045u, 0xfd74u, 0x4688u, 0xb7255dce86acf233uL)), h0, q1, out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.wifidirect.services.WiFiDirectService? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWiFiDirectServiceStatics_8(factory("Windows.Devices.WiFiDirect.Services.WiFiDirectService", guidOf(0x7db40045u, 0xfd74u, 0x4688u, 0xb7255dce86acf233uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xf505a3c8u, 0x4837u, 0x5e0eu, 0x8a4d1e2af5477e5cuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.wifidirect.services.WiFiDirectService(it) }
                }
            }
        }
    
    }
}

object WiFiDirectServiceAdvertisementStatus {
    const val Created: Int = 0
    const val Started: Int = 1
    const val Stopped: Int = 2
    const val Aborted: Int = 3
}

private fun abiIWiFiDirectServiceAdvertiser_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

private fun abiIVector_1_6_8929(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_8930(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8914(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8915(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIVector_1_8_8931(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_8932(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_8933(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_8934(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_8935(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_8936(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_8937(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_8929(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_8930(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.wifidirect.services.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_8931(ptr, out.ptr))
        out.value?.let { windows.devices.wifidirect.services.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_8932(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_8933(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_8934(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_8935(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_8936(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_8937(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIWiFiDirectServiceAdvertiser_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectServiceAdvertiser_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectServiceAdvertiser_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectServiceAdvertiser_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectServiceAdvertiser_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWiFiDirectServiceAdvertiser_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectServiceAdvertiser_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IVector_WiFiDirectServiceConfigurationMethod: CValue<GUID> get() = guidOf(0xf6a6f91cu, 0x579u, 0x565du, 0xbe074538a55690beuL)

private fun abiIVector_1_10_8945(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_11_8946(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_13_8947(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class IVector_WiFiDirectServiceConfigurationMethod(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVector_1_6_8929(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_8930(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.wifidirect.services.IVectorView_WiFiDirectServiceConfigurationMethod? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_8931(ptr, out.ptr))
        out.value?.let { windows.devices.wifidirect.services.IVectorView_WiFiDirectServiceConfigurationMethod(it) }
    }
    operator fun set(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_10_8945(ptr, index, value0))
        Unit
    }
    fun insertAt(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_11_8946(ptr, index, value0))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_8934(ptr, index))
        Unit
    }
    fun append(value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_13_8947(ptr, value0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_8936(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_8937(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6a6f91cu, 0x579u, 0x565du, 0xbe074538a55690beuL)
    }
}

private fun abiIWiFiDirectServiceAdvertiser_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectServiceAdvertiser_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectServiceAdvertiser_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWiFiDirectServiceAdvertiser_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectServiceAdvertiser_18(self: COpaquePointer?, a0: UInt): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWiFiDirectServiceAdvertiser_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectServiceAdvertiser_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectServiceAdvertiser_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectServiceAdvertiser_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectServiceAdvertiser_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWiFiDirectServiceAdvertiser_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWiFiDirectServiceAdvertiser_31(self: COpaquePointer?): Int = method(self, 31).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWiFiDirectServiceAdvertiser_32(self: COpaquePointer?): Int = method(self, 32).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWiFiDirectServiceAdvertiserFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class WiFiDirectServiceAdvertiser(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(serviceName: String) : this(newWiFiDirectServiceAdvertiser0(serviceName))
    val serviceName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectServiceAdvertiser_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val serviceNamePrefixes: windows.devices.wifidirect.services.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectServiceAdvertiser_7(ptr, out.ptr))
        out.value?.let { windows.devices.wifidirect.services.IVector_String(it) }
    }
    var serviceInfo: windows.storage.streams.IBuffer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectServiceAdvertiser_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiIWiFiDirectServiceAdvertiser_9(ptr, q0))
        }
    var autoAcceptSession: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWiFiDirectServiceAdvertiser_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIWiFiDirectServiceAdvertiser_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var preferGroupOwnerMode: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWiFiDirectServiceAdvertiser_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIWiFiDirectServiceAdvertiser_13(ptr, (if (value) 1 else 0).toUByte()))
        }
    val preferredConfigurationMethods: windows.devices.wifidirect.services.IVector_WiFiDirectServiceConfigurationMethod? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectServiceAdvertiser_14(ptr, out.ptr))
        out.value?.let { windows.devices.wifidirect.services.IVector_WiFiDirectServiceConfigurationMethod(it) }
    }
    var serviceStatus: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWiFiDirectServiceAdvertiser_15(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIWiFiDirectServiceAdvertiser_16(ptr, value))
        }
    var customServiceStatusCode: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIWiFiDirectServiceAdvertiser_17(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIWiFiDirectServiceAdvertiser_18(ptr, value))
        }
    var deferredSessionInfo: windows.storage.streams.IBuffer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectServiceAdvertiser_19(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiIWiFiDirectServiceAdvertiser_20(ptr, q0))
        }
    val advertisementStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWiFiDirectServiceAdvertiser_21(ptr, out.ptr))
        out.value
    }
    val serviceError: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWiFiDirectServiceAdvertiser_22(ptr, out.ptr))
        out.value
    }
    fun onSessionRequested(handler: (windows.devices.wifidirect.services.WiFiDirectServiceAdvertiser?, windows.devices.wifidirect.services.WiFiDirectServiceSessionRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 23, 24, delegate2(guidOf(0xcb98fd74u, 0x871du, 0x5730u, 0x91fe81ef947fe78fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.wifidirect.services.WiFiDirectServiceAdvertiser(it) }
            val p1 = lent(a1) { windows.devices.wifidirect.services.WiFiDirectServiceSessionRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onAutoAcceptSessionConnected(handler: (windows.devices.wifidirect.services.WiFiDirectServiceAdvertiser?, windows.devices.wifidirect.services.WiFiDirectServiceAutoAcceptSessionConnectedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 25, 26, delegate2(guidOf(0x3be2d508u, 0xa856u, 0x5c09u, 0x9998522597b44b07uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.wifidirect.services.WiFiDirectServiceAdvertiser(it) }
            val p1 = lent(a1) { windows.devices.wifidirect.services.WiFiDirectServiceAutoAcceptSessionConnectedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onAdvertisementStatusChanged(handler: (windows.devices.wifidirect.services.WiFiDirectServiceAdvertiser?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 27, 28, delegate2(guidOf(0x67fc3121u, 0xc1a0u, 0x5c23u, 0xaf58ecb7f2a7d773uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.wifidirect.services.WiFiDirectServiceAdvertiser(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun connectAsync(deviceInfo: windows.devices.enumeration.DeviceInformation?): windows.devices.wifidirect.services.WiFiDirectServiceSession? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWiFiDirectServiceAdvertiser_29(ptr, deviceInfo?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb29de711u, 0x60b8u, 0x59dau, 0x8f4dfc79d8ccd422uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.wifidirect.services.WiFiDirectServiceSession(it) }
            }
        }
    }
    suspend fun connectAsync(deviceInfo: windows.devices.enumeration.DeviceInformation?, pin: String): windows.devices.wifidirect.services.WiFiDirectServiceSession? {
        val operation = memScoped {
            val h1 = hstringOf(pin)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWiFiDirectServiceAdvertiser_30(ptr, deviceInfo?.ptr, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb29de711u, 0x60b8u, 0x59dau, 0x8f4dfc79d8ccd422uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.wifidirect.services.WiFiDirectServiceSession(it) }
            }
        }
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIWiFiDirectServiceAdvertiser_31(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIWiFiDirectServiceAdvertiser_32(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4aa1ee1u, 0x9d8fu, 0x4f4fu, 0x93ee7ddea2e37f46uL)
    }
}

private fun newWiFiDirectServiceAdvertiser0(serviceName: String): COpaquePointer = memScoped {
    val h0 = hstringOf(serviceName)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWiFiDirectServiceAdvertiserFactory_6(factory("Windows.Devices.WiFiDirect.Services.WiFiDirectServiceAdvertiser", guidOf(0x3106ac0du, 0xb446u, 0x4f13u, 0x9f9a8ae925feba2buL)), h0, out.ptr))
    out.value!!
}

private fun abiIWiFiDirectServiceAutoAcceptSessionConnectedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectServiceAutoAcceptSessionConnectedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WiFiDirectServiceAutoAcceptSessionConnectedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val session: windows.devices.wifidirect.services.WiFiDirectServiceSession? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectServiceAutoAcceptSessionConnectedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.wifidirect.services.WiFiDirectServiceSession(it) }
    }
    val sessionInfo: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectServiceAutoAcceptSessionConnectedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcd9e01eu, 0x83dfu, 0x43e5u, 0x8f43cbe8479e84ebuL)
    }
}

object WiFiDirectServiceConfigurationMethod {
    const val Default: Int = 0
    const val PinDisplay: Int = 1
    const val PinEntry: Int = 2
}

object WiFiDirectServiceError {
    const val Success: Int = 0
    const val RadioNotAvailable: Int = 1
    const val ResourceInUse: Int = 2
    const val UnsupportedHardware: Int = 3
    const val NoHardware: Int = 4
}

object WiFiDirectServiceIPProtocol {
    const val Tcp: Int = 6
    const val Udp: Int = 17
}

private fun abiIWiFiDirectServiceProvisioningInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectServiceProvisioningInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WiFiDirectServiceProvisioningInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val selectedConfigurationMethod: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWiFiDirectServiceProvisioningInfo_6(ptr, out.ptr))
        out.value
    }
    val isGroupFormationNeeded: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWiFiDirectServiceProvisioningInfo_7(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8bdb7cfeu, 0x97d9u, 0x45a2u, 0x8e99db50910fb6a6uL)
    }
}

val IID_IVectorView_EndpointPair: CValue<GUID> get() = guidOf(0x8780a851u, 0x6d48u, 0x5006u, 0x928881f3d7045a96uL)

class IVectorView_EndpointPair(ptr: COpaquePointer) : ComVector<windows.networking.EndpointPair?>(ptr) {
    override operator fun get(index: UInt): windows.networking.EndpointPair? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8914(ptr, index, out.ptr))
        out.value?.let { windows.networking.EndpointPair(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8915(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8780a851u, 0x6d48u, 0x5006u, 0x928881f3d7045a96uL)
    }
}

private fun abiIWiFiDirectServiceRemotePortAddedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectServiceRemotePortAddedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WiFiDirectServiceRemotePortAddedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val endpointPairs: windows.devices.wifidirect.services.IVectorView_EndpointPair? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectServiceRemotePortAddedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.wifidirect.services.IVectorView_EndpointPair(it) }
    }
    val protocol: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWiFiDirectServiceRemotePortAddedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4cebac1u, 0x3fd3u, 0x4f0eu, 0xb7bd782906f44411uL)
    }
}

private fun abiIWiFiDirectServiceSession_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectServiceSession_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectServiceSession_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectServiceSession_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectServiceSession_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectServiceSession_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectServiceSession_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectServiceSession_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectServiceSession_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWiFiDirectServiceSession_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIClosable_6_8978(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class WiFiDirectServiceSession(ptr: COpaquePointer) : Inspectable(ptr) {
    val serviceName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectServiceSession_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWiFiDirectServiceSession_7(ptr, out.ptr))
        out.value
    }
    val errorStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWiFiDirectServiceSession_8(ptr, out.ptr))
        out.value
    }
    val sessionId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIWiFiDirectServiceSession_9(ptr, out.ptr))
        out.value
    }
    val advertisementId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIWiFiDirectServiceSession_10(ptr, out.ptr))
        out.value
    }
    val serviceAddress: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectServiceSession_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val sessionAddress: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectServiceSession_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getConnectionEndpointPairs(): windows.devices.wifidirect.services.IVectorView_EndpointPair? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectServiceSession_13(ptr, out.ptr))
        out.value?.let { windows.devices.wifidirect.services.IVectorView_EndpointPair(it) }
    }
    fun onSessionStatusChanged(handler: (windows.devices.wifidirect.services.WiFiDirectServiceSession?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x10c33301u, 0xe31cu, 0x5cceu, 0xb2a0c1dc2d8d0e13uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.wifidirect.services.WiFiDirectServiceSession(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun addStreamSocketListenerAsync(value0: windows.networking.sockets.StreamSocketListener?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWiFiDirectServiceSession_16(ptr, value0?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun addDatagramSocketAsync(value0: windows.networking.sockets.DatagramSocket?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWiFiDirectServiceSession_17(ptr, value0?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun onRemotePortAdded(handler: (windows.devices.wifidirect.services.WiFiDirectServiceSession?, windows.devices.wifidirect.services.WiFiDirectServiceRemotePortAddedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 18, 19, delegate2(guidOf(0x8326a337u, 0x3c19u, 0x57a7u, 0x80eccca2ea62ef12uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.wifidirect.services.WiFiDirectServiceSession(it) }
            val p1 = lent(a1) { windows.devices.wifidirect.services.WiFiDirectServiceRemotePortAddedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_8978(query(this@WiFiDirectServiceSession.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81142163u, 0xe426u, 0x47cbu, 0x8640e1b3588bf26fuL)
    }
}

private fun abiIWiFiDirectServiceSessionDeferredEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WiFiDirectServiceSessionDeferredEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val deferredSessionInfo: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectServiceSessionDeferredEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8dfc197fu, 0x1201u, 0x4f1fu, 0xb6f45df1b7b9fb2euL)
    }
}

object WiFiDirectServiceSessionErrorStatus {
    const val Ok: Int = 0
    const val Disassociated: Int = 1
    const val LocalClose: Int = 2
    const val RemoteClose: Int = 3
    const val SystemFailure: Int = 4
    const val NoResponseFromRemote: Int = 5
}

private fun abiIWiFiDirectServiceSessionRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectServiceSessionRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectServiceSessionRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WiFiDirectServiceSessionRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceInformation: windows.devices.enumeration.DeviceInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectServiceSessionRequest_6(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
    }
    val provisioningInfo: windows.devices.wifidirect.services.WiFiDirectServiceProvisioningInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectServiceSessionRequest_7(ptr, out.ptr))
        out.value?.let { windows.devices.wifidirect.services.WiFiDirectServiceProvisioningInfo(it) }
    }
    val sessionInfo: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectServiceSessionRequest_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_8978(query(this@WiFiDirectServiceSessionRequest.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0e27c8bu, 0x50cbu, 0x4a58u, 0x9bcfe472b99fba04uL)
    }
}

private fun abiIWiFiDirectServiceSessionRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WiFiDirectServiceSessionRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getSessionRequest(): windows.devices.wifidirect.services.WiFiDirectServiceSessionRequest? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectServiceSessionRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.wifidirect.services.WiFiDirectServiceSessionRequest(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x74bdcc11u, 0x53d6u, 0x4999u, 0xb4f86c8ecc1771e7uL)
    }
}

object WiFiDirectServiceSessionStatus {
    const val Closed: Int = 0
    const val Initiated: Int = 1
    const val Requested: Int = 2
    const val Open: Int = 3
}

object WiFiDirectServiceStatus {
    const val Available: Int = 0
    const val Busy: Int = 1
    const val Custom: Int = 2
}

