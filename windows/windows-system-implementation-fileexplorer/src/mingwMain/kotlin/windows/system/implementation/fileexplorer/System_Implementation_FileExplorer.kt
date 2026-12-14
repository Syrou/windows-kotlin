@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.system.implementation.fileexplorer

import kotlinx.cinterop.*
import windows.runtime.*

class ISysStorageProviderEventSource(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onEventReceived(handler: (windows.system.implementation.fileexplorer.ISysStorageProviderEventSource?, windows.system.implementation.fileexplorer.SysStorageProviderEventReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xda34b79fu, 0x979cu, 0x5e94u, 0x82fbd6c964e97ef6uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.implementation.fileexplorer.ISysStorageProviderEventSource(it) }
            val p1 = lent(a1) { windows.system.implementation.fileexplorer.SysStorageProviderEventReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f36c476u, 0x9546u, 0x536au, 0x83812f9a2c08cedduL)
    }
}

private fun abiISysStorageProviderHandlerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISysStorageProviderHandlerFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class ISysStorageProviderHandlerFactory(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getHttpRequestProvider(syncRootId: String): windows.system.implementation.fileexplorer.ISysStorageProviderHttpRequestProvider? = memScoped {
        val h0 = hstringOf(syncRootId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISysStorageProviderHandlerFactory_6(ptr, h0, out.ptr))
        out.value?.let { windows.system.implementation.fileexplorer.ISysStorageProviderHttpRequestProvider(it) }
    }
    fun getEventSource(syncRootId: String, eventName: String): windows.system.implementation.fileexplorer.ISysStorageProviderEventSource? = memScoped {
        val h0 = hstringOf(syncRootId)
        val h1 = hstringOf(eventName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISysStorageProviderHandlerFactory_7(ptr, h0, h1, out.ptr))
        out.value?.let { windows.system.implementation.fileexplorer.ISysStorageProviderEventSource(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee798431u, 0x8213u, 0x5e89u, 0xa62314d8c72b8a61uL)
    }
}

val IID_IAsyncOperation_HttpResponseMessage: CValue<GUID> get() = guidOf(0xc3fdb0bbu, 0xef3eu, 0x57d5u, 0x8135fb9d30e48543uL)

private fun abiISysStorageProviderHttpRequestProvider_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ISysStorageProviderHttpRequestProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun sendRequestAsync(request: windows.web.http.HttpRequestMessage?): windows.web.http.HttpResponseMessage? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISysStorageProviderHttpRequestProvider_6(ptr, request?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xcfe26c2bu, 0xec28u, 0x5d16u, 0xb2b767fba5666944uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.web.http.HttpResponseMessage(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb6fefb6u, 0xe76au, 0x5c25u, 0xa33e3e78a6e0e0ceuL)
    }
}

private fun abiISysStorageProviderEventReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISysStorageProviderEventReceivedEventArgsFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SysStorageProviderEventReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(json: String) : this(newSysStorageProviderEventReceivedEventArgs0(json))
    val json: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISysStorageProviderEventReceivedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe132d1b9u, 0x7b9du, 0x5820u, 0x97284262b5289142uL)
    }
}

private fun newSysStorageProviderEventReceivedEventArgs0(json: String): COpaquePointer = memScoped {
    val h0 = hstringOf(json)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISysStorageProviderEventReceivedEventArgsFactory_6(factory("Windows.System.Implementation.FileExplorer.SysStorageProviderEventReceivedEventArgs", guidOf(0xde1a780eu, 0xe975u, 0x5f68u, 0xbcc6fb46281c6a61uL)), h0, out.ptr))
    out.value!!
}

