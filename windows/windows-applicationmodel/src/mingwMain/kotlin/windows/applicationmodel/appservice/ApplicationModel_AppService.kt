@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.appservice

import kotlinx.cinterop.*
import windows.runtime.*

val IID_IAsyncOperation_IVectorView_AppInfo: CValue<GUID> get() = guidOf(0x7543d91u, 0x8610u, 0x5152u, 0xb0e443d6e4cdd0cbuL)

private fun abiIAppServiceCatalogStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVectorView_1_6_659(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_660(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_AppInfo(ptr: COpaquePointer) : ComVector<windows.applicationmodel.AppInfo?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.AppInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_659(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.AppInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_660(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8246ed12u, 0x33e8u, 0x52b3u, 0xa5c519779de9999euL)
    }
}

class AppServiceCatalog(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun findAppServiceProvidersAsync(appServiceName: String): windows.applicationmodel.appservice.IVectorView_AppInfo? {
            val operation = memScoped {
                val h0 = hstringOf(appServiceName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAppServiceCatalogStatics_6(factory("Windows.ApplicationModel.AppService.AppServiceCatalog", guidOf(0xef0d2507u, 0xd132u, 0x4c85u, 0x83953c31d5a1e941uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x7f25b6fu, 0xf054u, 0x5649u, 0xa5ceb348ddc618b6uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.appservice.IVectorView_AppInfo(it) }
                }
            }
        }
    
    }
}

private fun abiIAppServiceClosedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppServiceClosedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppServiceClosedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde6016f6u, 0xcb03u, 0x4d35u, 0xac8dcc6303239731uL)
    }
}

object AppServiceClosedStatus {
    const val Completed: Int = 0
    const val Canceled: Int = 1
    const val ResourceLimitsExceeded: Int = 2
    const val Unknown: Int = 3
}

private fun abiIAppServiceConnection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppServiceConnection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppServiceConnection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppServiceConnection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_AppServiceConnectionStatus: CValue<GUID> get() = guidOf(0xd0e6663u, 0x2639u, 0x5a9au, 0x9cbc30d7d4ce533buL)

private fun abiIAppServiceConnection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_AppServiceResponse: CValue<GUID> get() = guidOf(0x48755a7cu, 0xc88fu, 0x5ef0u, 0x9b4c876fcc2610b4uL)

private fun abiIAppServiceConnection_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppServiceConnection2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppServiceConnection2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppServiceConnection2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_671(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IAsyncOperation_StatelessAppServiceResponse: CValue<GUID> get() = guidOf(0xb2a1524eu, 0xbeabu, 0x5bebu, 0xaae9b43501c3a488uL)

private fun abiIAppServiceConnectionStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class AppServiceConnection(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.AppService.AppServiceConnection"))
    var appServiceName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppServiceConnection_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppServiceConnection_7(ptr, h0))
        }
    var packageFamilyName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppServiceConnection_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppServiceConnection_9(ptr, h0))
        }
    suspend fun openAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppServiceConnection_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb6c6bbf2u, 0x72cau, 0x5799u, 0xa651d1990670097buL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun sendMessageAsync(message: windows.foundation.collections.ValueSet?): windows.applicationmodel.appservice.AppServiceResponse? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppServiceConnection_11(ptr, message?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7ea7d7ecu, 0xe164u, 0x52c3u, 0x8e32bba7126d9028uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.appservice.AppServiceResponse(it) }
            }
        }
    }
    fun onRequestReceived(handler: (windows.applicationmodel.appservice.AppServiceConnection?, windows.applicationmodel.appservice.AppServiceRequestReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x18c67d61u, 0x4176u, 0x5553u, 0xb18dd8f57fe79552uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.appservice.AppServiceConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.appservice.AppServiceRequestReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onServiceClosed(handler: (windows.applicationmodel.appservice.AppServiceConnection?, windows.applicationmodel.appservice.AppServiceClosedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xe4efa98du, 0x4bfcu, 0x5e61u, 0xa233688f5f06521fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.appservice.AppServiceConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.appservice.AppServiceClosedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun openRemoteAsync(remoteSystemConnectionRequest: windows.system.remotesystems.RemoteSystemConnectionRequest?): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppServiceConnection2_6(query(this@AppServiceConnection.ptr, guidOf(0x8bdfcd5fu, 0x2302u, 0x4fbdu, 0x806152511c2f8bf9uL)), remoteSystemConnectionRequest?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb6c6bbf2u, 0x72cau, 0x5799u, 0xa651d1990670097buL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    var user: windows.system.User?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppServiceConnection2_7(query(this@AppServiceConnection.ptr, guidOf(0x8bdfcd5fu, 0x2302u, 0x4fbdu, 0x806152511c2f8bf9uL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIAppServiceConnection2_8(query(this@AppServiceConnection.ptr, guidOf(0x8bdfcd5fu, 0x2302u, 0x4fbdu, 0x806152511c2f8bf9uL)), value?.ptr))
        }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_671(query(this@AppServiceConnection.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9dd474a2u, 0x871fu, 0x4d52u, 0x89a99e090531bd27uL)
        suspend fun sendStatelessMessageAsync(connection: windows.applicationmodel.appservice.AppServiceConnection?, connectionRequest: windows.system.remotesystems.RemoteSystemConnectionRequest?, message: windows.foundation.collections.ValueSet?): windows.applicationmodel.appservice.StatelessAppServiceResponse? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAppServiceConnectionStatics_6(factory("Windows.ApplicationModel.AppService.AppServiceConnection", guidOf(0xadc56ce9u, 0xd408u, 0x5673u, 0x8637827a4b274168uL)), connection?.ptr, connectionRequest?.ptr, message?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x4d1ee4edu, 0x4d79u, 0x53fau, 0xa9d7c9c9354e4f55uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.appservice.StatelessAppServiceResponse(it) }
                }
            }
        }
    
    }
}

object AppServiceConnectionStatus {
    const val Success: Int = 0
    const val AppNotInstalled: Int = 1
    const val AppUnavailable: Int = 2
    const val AppServiceUnavailable: Int = 3
    const val Unknown: Int = 4
    const val RemoteSystemUnavailable: Int = 5
    const val RemoteSystemNotSupportedByApp: Int = 6
    const val NotAuthorized: Int = 7
    const val AuthenticationError: Int = 8
    const val NetworkNotAvailable: Int = 9
    const val DisabledByPolicy: Int = 10
    const val WebServiceUnavailable: Int = 11
}

private fun abiIAppServiceDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class AppServiceDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiIAppServiceDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e1b5322u, 0xeab0u, 0x4248u, 0xae04fdf93838e472uL)
    }
}

private fun abiIAppServiceRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_AppServiceResponseStatus: CValue<GUID> get() = guidOf(0x98fdb842u, 0x5a0bu, 0x539au, 0xa35c55ac5f228612uL)

private fun abiIAppServiceRequest_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class AppServiceRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val message: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppServiceRequest_6(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    suspend fun sendResponseAsync(message: windows.foundation.collections.ValueSet?): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppServiceRequest_7(ptr, message?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb824383du, 0x32e0u, 0x5579u, 0x8670a06a61457f20uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20e58d9du, 0x18deu, 0x4b01u, 0x80ba90a76204e3c8uL)
    }
}

private fun abiIAppServiceRequestReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppServiceRequestReceivedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppServiceRequestReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.appservice.AppServiceRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppServiceRequestReceivedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appservice.AppServiceRequest(it) }
    }
    fun getDeferral(): windows.applicationmodel.appservice.AppServiceDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppServiceRequestReceivedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appservice.AppServiceDeferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e122360u, 0xff65u, 0x44aeu, 0x9e45857fe4180681uL)
    }
}

private fun abiIAppServiceResponse_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppServiceResponse_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppServiceResponse(ptr: COpaquePointer) : Inspectable(ptr) {
    val message: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppServiceResponse_6(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppServiceResponse_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d503cecu, 0x9aa3u, 0x4e68u, 0x95599de63e372ce4uL)
    }
}

object AppServiceResponseStatus {
    const val Success: Int = 0
    const val Failure: Int = 1
    const val ResourceLimitsExceeded: Int = 2
    const val Unknown: Int = 3
    const val RemoteSystemUnavailable: Int = 4
    const val MessageSizeTooLarge: Int = 5
    const val AppUnavailable: Int = 6
    const val AuthenticationError: Int = 7
    const val NetworkNotAvailable: Int = 8
    const val DisabledByPolicy: Int = 9
    const val WebServiceUnavailable: Int = 10
}

private fun abiIAppServiceTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppServiceTriggerDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppServiceTriggerDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppServiceTriggerDetails2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIAppServiceTriggerDetails3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppServiceTriggerDetails4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppServiceTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppServiceTriggerDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val callerPackageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppServiceTriggerDetails_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val appServiceConnection: windows.applicationmodel.appservice.AppServiceConnection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppServiceTriggerDetails_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appservice.AppServiceConnection(it) }
    }
    val isRemoteSystemConnection: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppServiceTriggerDetails2_6(query(this@AppServiceTriggerDetails.ptr, guidOf(0xe83d54b2u, 0x28ccu, 0x43f2u, 0xb465c0482e59e2dcuL)), out.ptr))
        out.value.toInt() != 0
    }
    suspend fun checkCallerForCapabilityAsync(capabilityName: String): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(capabilityName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppServiceTriggerDetails3_6(query(this@AppServiceTriggerDetails.ptr, guidOf(0xfbd71e21u, 0x7939u, 0x4e68u, 0x9e3c7780147aabb6uL)), h0, out.ptr))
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
    val callerRemoteConnectionToken: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppServiceTriggerDetails4_6(query(this@AppServiceTriggerDetails.ptr, guidOf(0x1185b180u, 0x8861u, 0x5e30u, 0xab551cf4d08bbf6duL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88a2dcacu, 0xad28u, 0x41b8u, 0x80bbbdf1b2169e19uL)
    }
}

private fun abiIStatelessAppServiceResponse_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStatelessAppServiceResponse_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StatelessAppServiceResponse(ptr: COpaquePointer) : Inspectable(ptr) {
    val message: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStatelessAppServiceResponse_6(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStatelessAppServiceResponse_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43754af7u, 0xa9ecu, 0x52feu, 0x82e7939b68dc9388uL)
    }
}

object StatelessAppServiceResponseStatus {
    const val Success: Int = 0
    const val AppNotInstalled: Int = 1
    const val AppUnavailable: Int = 2
    const val AppServiceUnavailable: Int = 3
    const val RemoteSystemUnavailable: Int = 4
    const val RemoteSystemNotSupportedByApp: Int = 5
    const val NotAuthorized: Int = 6
    const val ResourceLimitsExceeded: Int = 7
    const val MessageSizeTooLarge: Int = 8
    const val Failure: Int = 9
    const val Unknown: Int = 10
    const val AuthenticationError: Int = 11
    const val NetworkNotAvailable: Int = 12
    const val DisabledByPolicy: Int = 13
    const val WebServiceUnavailable: Int = 14
}

