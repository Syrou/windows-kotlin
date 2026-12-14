@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.web.http

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIHttpContent_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperationWithProgress_UInt64_UInt64: CValue<GUID> get() = guidOf(0x8f1db6e3u, 0x6556u, 0x5516u, 0x825c1021ee27cd0cuL)

private fun abiIHttpContent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperationWithProgress_IBuffer_UInt64: CValue<GUID> get() = guidOf(0xad960e7fu, 0xd73bu, 0x56e4u, 0xa58c6ec7678cfd88uL)

private fun abiIHttpContent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperationWithProgress_IInputStream_UInt64: CValue<GUID> get() = guidOf(0x455aa601u, 0xf13eu, 0x5deeu, 0xb9cb16b531996327uL)

private fun abiIHttpContent_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperationWithProgress_String_UInt64: CValue<GUID> get() = guidOf(0xc8bbcb29u, 0x6b64u, 0x5ce2u, 0xa831038f6e02199euL)

private fun abiIHttpContent_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContent_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIClosable_6_31889(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIStringable_6_31890(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpBufferContentFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpBufferContentFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

class HttpBufferContent(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(content: Inspectable?) : this(newHttpBufferContent0(content))
    constructor(content: Inspectable?, offset: UInt, count: UInt) : this(newHttpBufferContent1(content, offset, count))
    val headers: windows.web.http.headers.HttpContentHeaderCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContent_6(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpContentHeaderCollection(it) }
    }
    suspend fun bufferAllAsync(): ULong {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xd2024e41u, 0x5500u, 0x5b5au, 0xba46cb7009596a2fuL)) { op ->
            memScoped {
                val out = alloc<ULongVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun readAsBufferAsync(): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xabc81235u, 0x39c7u, 0x59bfu, 0x99482d14a93d40fduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }
    suspend fun readAsInputStreamAsync(): windows.storage.streams.IInputStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x8db69706u, 0x3dd1u, 0x5a28u, 0x986a93be0776d9c3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.storage.streams.IInputStream(it) }
            }
        }
    }
    suspend fun readAsStringAsync(): String {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xbd75eebeu, 0xe7b5u, 0x5af6u, 0x8415a4b9c9045202uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    suspend fun writeToStreamAsync(outputStream: Inspectable?): ULong {
        val operation = memScoped {
            val q0 = outputStream?.let { query(it.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_12(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xd2024e41u, 0x5500u, 0x5b5au, 0xba46cb7009596a2fuL)) { op ->
            memScoped {
                val out = alloc<ULongVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_31889(query(this@HttpBufferContent.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_31890(query(this@HttpBufferContent.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b14a441u, 0xfba7u, 0x4bd2u, 0xaf0a839de7c295dauL)
    }
}

private fun newHttpBufferContent0(content: Inspectable?): COpaquePointer = memScoped {
    val q0 = content?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpBufferContentFactory_6(factory("Windows.Web.Http.HttpBufferContent", guidOf(0xbc20c193u, 0xc41fu, 0x4ff7u, 0x91236435736eadc2uL)), q0, out.ptr))
    out.value!!
}

private fun newHttpBufferContent1(content: Inspectable?, offset: UInt, count: UInt): COpaquePointer = memScoped {
    val q0 = content?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpBufferContentFactory_7(factory("Windows.Web.Http.HttpBufferContent", guidOf(0xbc20c193u, 0xc41fu, 0x4ff7u, 0x91236435736eadc2uL)), q0, offset, count, out.ptr))
    out.value!!
}

val IID_IAsyncOperationWithProgress_HttpResponseMessage_HttpProgress: CValue<GUID> get() = guidOf(0x5d144364u, 0x77d7u, 0x5ecau, 0x8b09936a69446652uL)

private fun abiIHttpClient_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpClient_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpClient_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

val IID_IAsyncOperationWithProgress_IBuffer_HttpProgress: CValue<GUID> get() = guidOf(0x88d9bb75u, 0xafb4u, 0x5f32u, 0x9d7ed3bf3785354cuL)

private fun abiIHttpClient_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperationWithProgress_IInputStream_HttpProgress: CValue<GUID> get() = guidOf(0xb97c784u, 0xdf17u, 0x571fu, 0x8337447dff068a9cuL)

private fun abiIHttpClient_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperationWithProgress_String_HttpProgress: CValue<GUID> get() = guidOf(0x91ecbe45u, 0xe889u, 0x5518u, 0xbd8dc5bde163109buL)

private fun abiIHttpClient_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpClient_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIHttpClient_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIHttpClient_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpClient_15(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIHttpClient_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperationWithProgress_HttpRequestResult_HttpProgress: CValue<GUID> get() = guidOf(0x97388336u, 0x2eacu, 0x5d76u, 0xb228d32ef9a38175uL)

private fun abiIHttpClient2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpClient2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpClient2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

val IID_IAsyncOperationWithProgress_HttpGetBufferResult_HttpProgress: CValue<GUID> get() = guidOf(0xb128fbc4u, 0x19c0u, 0x5fe1u, 0xaec6d2e64bd22862uL)

private fun abiIHttpClient2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperationWithProgress_HttpGetInputStreamResult_HttpProgress: CValue<GUID> get() = guidOf(0x6e1ce5acu, 0xc10bu, 0x5d09u, 0xad43f4ddeada857auL)

private fun abiIHttpClient2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperationWithProgress_HttpGetStringResult_HttpProgress: CValue<GUID> get() = guidOf(0x7382f299u, 0xbbbdu, 0x5bd3u, 0xb1438887c627929buL)

private fun abiIHttpClient2_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpClient2_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIHttpClient2_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIHttpClient2_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpClient2_15(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIHttpClient3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpClient3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpClientFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class HttpClient(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Web.Http.HttpClient"))
    constructor(filter: Inspectable?) : this(newHttpClient0(filter))
    suspend fun deleteAsync(uri: windows.foundation.Uri?): windows.web.http.HttpResponseMessage? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpClient_6(ptr, uri?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xbeadb572u, 0xf9a3u, 0x5e93u, 0xb6cae311b65933fcuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.web.http.HttpResponseMessage(it) }
            }
        }
    }
    suspend fun getAsync(uri: windows.foundation.Uri?): windows.web.http.HttpResponseMessage? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpClient_7(ptr, uri?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xbeadb572u, 0xf9a3u, 0x5e93u, 0xb6cae311b65933fcuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.web.http.HttpResponseMessage(it) }
            }
        }
    }
    suspend fun getAsync(uri: windows.foundation.Uri?, completionOption: Int): windows.web.http.HttpResponseMessage? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpClient_8(ptr, uri?.ptr, completionOption, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xbeadb572u, 0xf9a3u, 0x5e93u, 0xb6cae311b65933fcuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.web.http.HttpResponseMessage(it) }
            }
        }
    }
    suspend fun getBufferAsync(uri: windows.foundation.Uri?): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpClient_9(ptr, uri?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xb0cf2f85u, 0x6992u, 0x52beu, 0x8f0b93964b14d963uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }
    suspend fun getInputStreamAsync(uri: windows.foundation.Uri?): windows.storage.streams.IInputStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpClient_10(ptr, uri?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x504a34ecu, 0x5499u, 0x5a16u, 0xbffc3ccb64a3547auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.storage.streams.IInputStream(it) }
            }
        }
    }
    suspend fun getStringAsync(uri: windows.foundation.Uri?): String {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpClient_11(ptr, uri?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x98ab9acbu, 0x38dbu, 0x588fu, 0xa5f99f484b2200cduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    suspend fun postAsync(uri: windows.foundation.Uri?, content: Inspectable?): windows.web.http.HttpResponseMessage? {
        val operation = memScoped {
            val q1 = content?.let { query(it.ptr, guidOf(0x6b14a441u, 0xfba7u, 0x4bd2u, 0xaf0a839de7c295dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpClient_12(ptr, uri?.ptr, q1, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xbeadb572u, 0xf9a3u, 0x5e93u, 0xb6cae311b65933fcuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.web.http.HttpResponseMessage(it) }
            }
        }
    }
    suspend fun putAsync(uri: windows.foundation.Uri?, content: Inspectable?): windows.web.http.HttpResponseMessage? {
        val operation = memScoped {
            val q1 = content?.let { query(it.ptr, guidOf(0x6b14a441u, 0xfba7u, 0x4bd2u, 0xaf0a839de7c295dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpClient_13(ptr, uri?.ptr, q1, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xbeadb572u, 0xf9a3u, 0x5e93u, 0xb6cae311b65933fcuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.web.http.HttpResponseMessage(it) }
            }
        }
    }
    suspend fun sendRequestAsync(request: windows.web.http.HttpRequestMessage?): windows.web.http.HttpResponseMessage? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpClient_14(ptr, request?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xbeadb572u, 0xf9a3u, 0x5e93u, 0xb6cae311b65933fcuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.web.http.HttpResponseMessage(it) }
            }
        }
    }
    suspend fun sendRequestAsync(request: windows.web.http.HttpRequestMessage?, completionOption: Int): windows.web.http.HttpResponseMessage? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpClient_15(ptr, request?.ptr, completionOption, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xbeadb572u, 0xf9a3u, 0x5e93u, 0xb6cae311b65933fcuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.web.http.HttpResponseMessage(it) }
            }
        }
    }
    val defaultRequestHeaders: windows.web.http.headers.HttpRequestHeaderCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpClient_16(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpRequestHeaderCollection(it) }
    }
    suspend fun tryDeleteAsync(uri: windows.foundation.Uri?): windows.web.http.HttpRequestResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpClient2_6(query(this@HttpClient.ptr, guidOf(0xcdd83348u, 0xe8b7u, 0x4cecu, 0xb1b0dc455fe72c92uL)), uri?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xfdfc3d8fu, 0x8bbu, 0x5d82u, 0xbfdeae092e7e3fe1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.web.http.HttpRequestResult(it) }
            }
        }
    }
    suspend fun tryGetAsync(uri: windows.foundation.Uri?): windows.web.http.HttpRequestResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpClient2_7(query(this@HttpClient.ptr, guidOf(0xcdd83348u, 0xe8b7u, 0x4cecu, 0xb1b0dc455fe72c92uL)), uri?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xfdfc3d8fu, 0x8bbu, 0x5d82u, 0xbfdeae092e7e3fe1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.web.http.HttpRequestResult(it) }
            }
        }
    }
    suspend fun tryGetAsync(uri: windows.foundation.Uri?, completionOption: Int): windows.web.http.HttpRequestResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpClient2_8(query(this@HttpClient.ptr, guidOf(0xcdd83348u, 0xe8b7u, 0x4cecu, 0xb1b0dc455fe72c92uL)), uri?.ptr, completionOption, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xfdfc3d8fu, 0x8bbu, 0x5d82u, 0xbfdeae092e7e3fe1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.web.http.HttpRequestResult(it) }
            }
        }
    }
    suspend fun tryGetBufferAsync(uri: windows.foundation.Uri?): windows.web.http.HttpGetBufferResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpClient2_9(query(this@HttpClient.ptr, guidOf(0xcdd83348u, 0xe8b7u, 0x4cecu, 0xb1b0dc455fe72c92uL)), uri?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6bec534au, 0x1901u, 0x5fa2u, 0x96869a510f6b1217uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.web.http.HttpGetBufferResult(it) }
            }
        }
    }
    suspend fun tryGetInputStreamAsync(uri: windows.foundation.Uri?): windows.web.http.HttpGetInputStreamResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpClient2_10(query(this@HttpClient.ptr, guidOf(0xcdd83348u, 0xe8b7u, 0x4cecu, 0xb1b0dc455fe72c92uL)), uri?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x789b1519u, 0x4ae1u, 0x5475u, 0xbb016734cad478ffuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.web.http.HttpGetInputStreamResult(it) }
            }
        }
    }
    suspend fun tryGetStringAsync(uri: windows.foundation.Uri?): windows.web.http.HttpGetStringResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpClient2_11(query(this@HttpClient.ptr, guidOf(0xcdd83348u, 0xe8b7u, 0x4cecu, 0xb1b0dc455fe72c92uL)), uri?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x625df3b5u, 0xbff7u, 0x517au, 0x93591dc28fb0f586uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.web.http.HttpGetStringResult(it) }
            }
        }
    }
    suspend fun tryPostAsync(uri: windows.foundation.Uri?, content: Inspectable?): windows.web.http.HttpRequestResult? {
        val operation = memScoped {
            val q1 = content?.let { query(it.ptr, guidOf(0x6b14a441u, 0xfba7u, 0x4bd2u, 0xaf0a839de7c295dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpClient2_12(query(this@HttpClient.ptr, guidOf(0xcdd83348u, 0xe8b7u, 0x4cecu, 0xb1b0dc455fe72c92uL)), uri?.ptr, q1, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xfdfc3d8fu, 0x8bbu, 0x5d82u, 0xbfdeae092e7e3fe1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.web.http.HttpRequestResult(it) }
            }
        }
    }
    suspend fun tryPutAsync(uri: windows.foundation.Uri?, content: Inspectable?): windows.web.http.HttpRequestResult? {
        val operation = memScoped {
            val q1 = content?.let { query(it.ptr, guidOf(0x6b14a441u, 0xfba7u, 0x4bd2u, 0xaf0a839de7c295dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpClient2_13(query(this@HttpClient.ptr, guidOf(0xcdd83348u, 0xe8b7u, 0x4cecu, 0xb1b0dc455fe72c92uL)), uri?.ptr, q1, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xfdfc3d8fu, 0x8bbu, 0x5d82u, 0xbfdeae092e7e3fe1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.web.http.HttpRequestResult(it) }
            }
        }
    }
    suspend fun trySendRequestAsync(request: windows.web.http.HttpRequestMessage?): windows.web.http.HttpRequestResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpClient2_14(query(this@HttpClient.ptr, guidOf(0xcdd83348u, 0xe8b7u, 0x4cecu, 0xb1b0dc455fe72c92uL)), request?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xfdfc3d8fu, 0x8bbu, 0x5d82u, 0xbfdeae092e7e3fe1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.web.http.HttpRequestResult(it) }
            }
        }
    }
    suspend fun trySendRequestAsync(request: windows.web.http.HttpRequestMessage?, completionOption: Int): windows.web.http.HttpRequestResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpClient2_15(query(this@HttpClient.ptr, guidOf(0xcdd83348u, 0xe8b7u, 0x4cecu, 0xb1b0dc455fe72c92uL)), request?.ptr, completionOption, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xfdfc3d8fu, 0x8bbu, 0x5d82u, 0xbfdeae092e7e3fe1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.web.http.HttpRequestResult(it) }
            }
        }
    }
    var defaultPrivacyAnnotation: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpClient3_6(query(this@HttpClient.ptr, guidOf(0x1172fd01u, 0x9899u, 0x4194u, 0x963f8f9d72a7ec15uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIHttpClient3_7(query(this@HttpClient.ptr, guidOf(0x1172fd01u, 0x9899u, 0x4194u, 0x963f8f9d72a7ec15uL)), h0))
        }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_31889(query(this@HttpClient.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_31890(query(this@HttpClient.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fda1151u, 0x3574u, 0x4880u, 0xa8bae6b1e0061f3duL)
    }
}

private fun newHttpClient0(filter: Inspectable?): COpaquePointer = memScoped {
    val q0 = filter?.let { query(it.ptr, guidOf(0xa4cb6dd5u, 0x902u, 0x439eu, 0xbfd7e12552b165ceuL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpClientFactory_6(factory("Windows.Web.Http.HttpClient", guidOf(0xc30c4ecau, 0xe3fau, 0x4f99u, 0xafb463cc65009462uL)), q0, out.ptr))
    out.value!!
}

object HttpCompletionOption {
    const val ResponseContentRead: Int = 0
    const val ResponseHeadersRead: Int = 1
}

private fun abiIHttpCookie_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpCookie_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpCookie_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

private fun abiIReference_1_6_31920(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_31920(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIHttpCookie_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpCookie_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpCookie_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpCookie_12(self: COpaquePointer?, a0: UByte): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHttpCookie_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpCookie_14(self: COpaquePointer?, a0: UByte): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHttpCookie_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpCookie_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpCookieFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class HttpCookie(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(name: String, domain: String, path: String) : this(newHttpCookie0(name, domain, path))
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpCookie_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val domain: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpCookie_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val path: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpCookie_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    var expires: windows.web.http.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpCookie_9(ptr, out.ptr))
        out.value?.let { windows.web.http.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIHttpCookie_10(ptr, q0))
        }
    var httpOnly: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpCookie_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIHttpCookie_12(ptr, (if (value) 1 else 0).toUByte()))
        }
    var secure: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpCookie_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIHttpCookie_14(ptr, (if (value) 1 else 0).toUByte()))
        }
    var value: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpCookie_15(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIHttpCookie_16(ptr, h0))
        }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_31890(query(this@HttpCookie.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f5488e2u, 0xcc2du, 0x4779u, 0x86a788f10687d249uL)
    }
}

private fun newHttpCookie0(name: String, domain: String, path: String): COpaquePointer = memScoped {
    val h0 = hstringOf(name)
    val h1 = hstringOf(domain)
    val h2 = hstringOf(path)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpCookieFactory_6(factory("Windows.Web.Http.HttpCookie", guidOf(0x6a0585a9u, 0x931cu, 0x4cd1u, 0xa96dc21701785c5fuL)), h0, h1, h2, out.ptr))
    out.value!!
}

private fun abiIVectorView_1_6_31930(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_31931(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterator_HttpCookie: CValue<GUID> get() = guidOf(0x626bc177u, 0x8403u, 0x5030u, 0xa88c7485cc89d730uL)

private fun abiIIterator_1_6_31932(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_31933(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_31934(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_HttpCookie(ptr: COpaquePointer) : ComIterator<windows.web.http.HttpCookie?>(ptr) {
    override val current: windows.web.http.HttpCookie? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_31932(ptr, out.ptr))
        out.value?.let { windows.web.http.HttpCookie(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_31933(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_31934(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x626bc177u, 0x8403u, 0x5030u, 0xa88c7485cc89d730uL)
    }
}

private fun abiIIterable_1_6_31935(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HttpCookieCollection(ptr: COpaquePointer) : ComVector<windows.web.http.HttpCookie?>(ptr) {
    override operator fun get(index: UInt): windows.web.http.HttpCookie? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_31930(ptr, index, out.ptr))
        out.value?.let { windows.web.http.HttpCookie(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_31931(ptr, out.ptr))
        out.value
    }
    fun first(): windows.web.http.IIterator_HttpCookie? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_31935(query(this@HttpCookieCollection.ptr, guidOf(0xeb9fa36u, 0x88deu, 0x590du, 0x8ea0b613d0ab015fuL)), out.ptr))
        out.value?.let { windows.web.http.IIterator_HttpCookie(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64c4f6u, 0x3fcau, 0x5823u, 0x9d9286c40b28adbcuL)
    }
}

private fun abiIHttpCookieManager_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpCookieManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIHttpCookieManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpCookieManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class HttpCookieManager(ptr: COpaquePointer) : Inspectable(ptr) {
    fun setCookie(cookie: windows.web.http.HttpCookie?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpCookieManager_6(ptr, cookie?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun setCookie(cookie: windows.web.http.HttpCookie?, thirdParty: Boolean): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpCookieManager_7(ptr, cookie?.ptr, (if (thirdParty) 1 else 0).toUByte(), out.ptr))
        out.value.toInt() != 0
    }
    fun deleteCookie(cookie: windows.web.http.HttpCookie?): Unit = memScoped {
        checkHresult(abiIHttpCookieManager_8(ptr, cookie?.ptr))
        Unit
    }
    fun getCookies(uri: windows.foundation.Uri?): windows.web.http.HttpCookieCollection? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpCookieManager_9(ptr, uri?.ptr, out.ptr))
        out.value?.let { windows.web.http.HttpCookieCollection(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7a431780u, 0xcd4fu, 0x4e57u, 0xa84a5b0a53d6bb96uL)
    }
}

val IID_IIterable_IKeyValuePair_String_String: CValue<GUID> get() = guidOf(0xe9bdaaf0u, 0xcbf6u, 0x5c72u, 0xbe9029cbf3a1319buL)

val IID_IIterator_IKeyValuePair_String_String: CValue<GUID> get() = guidOf(0x5eb86f1u, 0x7140u, 0x5517u, 0xb88dcbaebe57e6b1uL)

val IID_IKeyValuePair_String_String: CValue<GUID> get() = guidOf(0x60310303u, 0x49c5u, 0x52e6u, 0xabc6a9b36eccc716uL)

private fun abiIKeyValuePair_2_6_31940(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyValuePair_2_7_31941(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IKeyValuePair_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6_31940(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_31941(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60310303u, 0x49c5u, 0x52e6u, 0xabc6a9b36eccc716uL)
    }
}

class IIterator_IKeyValuePair_String_String(ptr: COpaquePointer) : ComIterator<windows.web.http.IKeyValuePair_String_String?>(ptr) {
    override val current: windows.web.http.IKeyValuePair_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_31932(ptr, out.ptr))
        out.value?.let { windows.web.http.IKeyValuePair_String_String(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_31933(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_31934(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5eb86f1u, 0x7140u, 0x5517u, 0xb88dcbaebe57e6b1uL)
    }
}

class IIterable_IKeyValuePair_String_String(ptr: COpaquePointer) : ComIterable<windows.web.http.IKeyValuePair_String_String?>(ptr) {
    override fun first(): windows.web.http.IIterator_IKeyValuePair_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_31935(ptr, out.ptr))
        out.value?.let { windows.web.http.IIterator_IKeyValuePair_String_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe9bdaaf0u, 0xcbf6u, 0x5c72u, 0xbe9029cbf3a1319buL)
    }
}

private fun abiIHttpFormUrlEncodedContentFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class HttpFormUrlEncodedContent(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(content: Inspectable?) : this(newHttpFormUrlEncodedContent0(content))
    val headers: windows.web.http.headers.HttpContentHeaderCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContent_6(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpContentHeaderCollection(it) }
    }
    suspend fun bufferAllAsync(): ULong {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xd2024e41u, 0x5500u, 0x5b5au, 0xba46cb7009596a2fuL)) { op ->
            memScoped {
                val out = alloc<ULongVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun readAsBufferAsync(): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xabc81235u, 0x39c7u, 0x59bfu, 0x99482d14a93d40fduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }
    suspend fun readAsInputStreamAsync(): windows.storage.streams.IInputStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x8db69706u, 0x3dd1u, 0x5a28u, 0x986a93be0776d9c3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.storage.streams.IInputStream(it) }
            }
        }
    }
    suspend fun readAsStringAsync(): String {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xbd75eebeu, 0xe7b5u, 0x5af6u, 0x8415a4b9c9045202uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    suspend fun writeToStreamAsync(outputStream: Inspectable?): ULong {
        val operation = memScoped {
            val q0 = outputStream?.let { query(it.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_12(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xd2024e41u, 0x5500u, 0x5b5au, 0xba46cb7009596a2fuL)) { op ->
            memScoped {
                val out = alloc<ULongVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_31889(query(this@HttpFormUrlEncodedContent.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_31890(query(this@HttpFormUrlEncodedContent.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b14a441u, 0xfba7u, 0x4bd2u, 0xaf0a839de7c295dauL)
    }
}

private fun newHttpFormUrlEncodedContent0(content: Inspectable?): COpaquePointer = memScoped {
    val q0 = content?.let { query(it.ptr, guidOf(0xe9bdaaf0u, 0xcbf6u, 0x5c72u, 0xbe9029cbf3a1319buL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpFormUrlEncodedContentFactory_6(factory("Windows.Web.Http.HttpFormUrlEncodedContent", guidOf(0x43f0138cu, 0x2f73u, 0x4302u, 0xb5f3eae9238a5e01uL)), q0, out.ptr))
    out.value!!
}

private fun abiIHttpGetBufferResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpGetBufferResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpGetBufferResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpGetBufferResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpGetBufferResult_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HttpGetBufferResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHttpGetBufferResult_6(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val requestMessage: windows.web.http.HttpRequestMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpGetBufferResult_7(ptr, out.ptr))
        out.value?.let { windows.web.http.HttpRequestMessage(it) }
    }
    val responseMessage: windows.web.http.HttpResponseMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpGetBufferResult_8(ptr, out.ptr))
        out.value?.let { windows.web.http.HttpResponseMessage(it) }
    }
    val succeeded: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpGetBufferResult_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val value: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpGetBufferResult_10(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_31889(query(this@HttpGetBufferResult.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_31890(query(this@HttpGetBufferResult.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x53d08e7cu, 0xe209u, 0x404eu, 0x9a49742d8236fd3auL)
    }
}

private fun abiIHttpGetInputStreamResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpGetInputStreamResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpGetInputStreamResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpGetInputStreamResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpGetInputStreamResult_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HttpGetInputStreamResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHttpGetInputStreamResult_6(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val requestMessage: windows.web.http.HttpRequestMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpGetInputStreamResult_7(ptr, out.ptr))
        out.value?.let { windows.web.http.HttpRequestMessage(it) }
    }
    val responseMessage: windows.web.http.HttpResponseMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpGetInputStreamResult_8(ptr, out.ptr))
        out.value?.let { windows.web.http.HttpResponseMessage(it) }
    }
    val succeeded: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpGetInputStreamResult_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val value: windows.storage.streams.IInputStream? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpGetInputStreamResult_10(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_31889(query(this@HttpGetInputStreamResult.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_31890(query(this@HttpGetInputStreamResult.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5d63463u, 0x13aau, 0x4ee0u, 0xbe95a0c39fe91203uL)
    }
}

private fun abiIHttpGetStringResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpGetStringResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpGetStringResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpGetStringResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpGetStringResult_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HttpGetStringResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHttpGetStringResult_6(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val requestMessage: windows.web.http.HttpRequestMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpGetStringResult_7(ptr, out.ptr))
        out.value?.let { windows.web.http.HttpRequestMessage(it) }
    }
    val responseMessage: windows.web.http.HttpResponseMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpGetStringResult_8(ptr, out.ptr))
        out.value?.let { windows.web.http.HttpResponseMessage(it) }
    }
    val succeeded: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpGetStringResult_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val value: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpGetStringResult_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_31889(query(this@HttpGetStringResult.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_31890(query(this@HttpGetStringResult.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9bac466du, 0x8509u, 0x4775u, 0xb16d8953f47a7f5fuL)
    }
}

private fun abiIHttpMethod_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpMethodStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpMethodStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpMethodStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpMethodStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpMethodStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpMethodStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpMethodStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpMethodFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class HttpMethod(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(method0: String) : this(newHttpMethod0(method0))
    val method: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpMethod_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_31890(query(this@HttpMethod.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x728d4022u, 0x700du, 0x4fe0u, 0xafa540299c58dbfduL)
        val delete: windows.web.http.HttpMethod? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpMethodStatics_6(factory("Windows.Web.Http.HttpMethod", guidOf(0x64d171f0u, 0xd99au, 0x4153u, 0x8dc6d68cc4cce317uL)), out.ptr))
            out.value?.let { windows.web.http.HttpMethod(it) }
        }
    
        val get: windows.web.http.HttpMethod? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpMethodStatics_7(factory("Windows.Web.Http.HttpMethod", guidOf(0x64d171f0u, 0xd99au, 0x4153u, 0x8dc6d68cc4cce317uL)), out.ptr))
            out.value?.let { windows.web.http.HttpMethod(it) }
        }
    
        val head: windows.web.http.HttpMethod? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpMethodStatics_8(factory("Windows.Web.Http.HttpMethod", guidOf(0x64d171f0u, 0xd99au, 0x4153u, 0x8dc6d68cc4cce317uL)), out.ptr))
            out.value?.let { windows.web.http.HttpMethod(it) }
        }
    
        val options: windows.web.http.HttpMethod? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpMethodStatics_9(factory("Windows.Web.Http.HttpMethod", guidOf(0x64d171f0u, 0xd99au, 0x4153u, 0x8dc6d68cc4cce317uL)), out.ptr))
            out.value?.let { windows.web.http.HttpMethod(it) }
        }
    
        val patch: windows.web.http.HttpMethod? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpMethodStatics_10(factory("Windows.Web.Http.HttpMethod", guidOf(0x64d171f0u, 0xd99au, 0x4153u, 0x8dc6d68cc4cce317uL)), out.ptr))
            out.value?.let { windows.web.http.HttpMethod(it) }
        }
    
        val post: windows.web.http.HttpMethod? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpMethodStatics_11(factory("Windows.Web.Http.HttpMethod", guidOf(0x64d171f0u, 0xd99au, 0x4153u, 0x8dc6d68cc4cce317uL)), out.ptr))
            out.value?.let { windows.web.http.HttpMethod(it) }
        }
    
        val put: windows.web.http.HttpMethod? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpMethodStatics_12(factory("Windows.Web.Http.HttpMethod", guidOf(0x64d171f0u, 0xd99au, 0x4153u, 0x8dc6d68cc4cce317uL)), out.ptr))
            out.value?.let { windows.web.http.HttpMethod(it) }
        }
    
    }
}

private fun newHttpMethod0(method0: String): COpaquePointer = memScoped {
    val h0 = hstringOf(method0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpMethodFactory_6(factory("Windows.Web.Http.HttpMethod", guidOf(0x3c51d10du, 0x36d7u, 0x40f8u, 0xa86de759caf2f83fuL)), h0, out.ptr))
    out.value!!
}

private fun abiIHttpMultipartContent_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterator_IHttpContent: CValue<GUID> get() = guidOf(0x59f44f31u, 0x695eu, 0x5af7u, 0xa3c585c01939cec8uL)

class IIterator_IHttpContent(ptr: COpaquePointer) : ComIterator<windows.web.http.IHttpContent?>(ptr) {
    override val current: windows.web.http.IHttpContent? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_31932(ptr, out.ptr))
        out.value?.let { windows.web.http.IHttpContent(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_31933(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_31934(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59f44f31u, 0x695eu, 0x5af7u, 0xa3c585c01939cec8uL)
    }
}

private fun abiIHttpMultipartContentFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpMultipartContentFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class HttpMultipartContent(ptr: COpaquePointer) : ComIterable<windows.web.http.IHttpContent?>(ptr) {
    constructor() : this(activate("Windows.Web.Http.HttpMultipartContent"))
    constructor(subtype: String) : this(newHttpMultipartContent0(subtype))
    constructor(subtype: String, boundary: String) : this(newHttpMultipartContent1(subtype, boundary))
    fun add(content: Inspectable?): Unit = memScoped {
        val q0 = content?.let { query(it.ptr, guidOf(0x6b14a441u, 0xfba7u, 0x4bd2u, 0xaf0a839de7c295dauL)) }
        checkHresult(abiIHttpMultipartContent_6(query(this@HttpMultipartContent.ptr, guidOf(0xdf916affu, 0x9926u, 0x4ac9u, 0xaaf1e0d04ef09bb9uL)), q0))
        Unit
    }
    val headers: windows.web.http.headers.HttpContentHeaderCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContent_6(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpContentHeaderCollection(it) }
    }
    suspend fun bufferAllAsync(): ULong {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xd2024e41u, 0x5500u, 0x5b5au, 0xba46cb7009596a2fuL)) { op ->
            memScoped {
                val out = alloc<ULongVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun readAsBufferAsync(): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xabc81235u, 0x39c7u, 0x59bfu, 0x99482d14a93d40fduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }
    suspend fun readAsInputStreamAsync(): windows.storage.streams.IInputStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x8db69706u, 0x3dd1u, 0x5a28u, 0x986a93be0776d9c3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.storage.streams.IInputStream(it) }
            }
        }
    }
    suspend fun readAsStringAsync(): String {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xbd75eebeu, 0xe7b5u, 0x5af6u, 0x8415a4b9c9045202uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    suspend fun writeToStreamAsync(outputStream: Inspectable?): ULong {
        val operation = memScoped {
            val q0 = outputStream?.let { query(it.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_12(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xd2024e41u, 0x5500u, 0x5b5au, 0xba46cb7009596a2fuL)) { op ->
            memScoped {
                val out = alloc<ULongVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_31889(query(this@HttpMultipartContent.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    override fun first(): windows.web.http.IIterator_IHttpContent? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_31935(query(this@HttpMultipartContent.ptr, guidOf(0xf102157fu, 0xb482u, 0x5736u, 0x9d12c683bc494942uL)), out.ptr))
        out.value?.let { windows.web.http.IIterator_IHttpContent(it) }
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_31890(query(this@HttpMultipartContent.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b14a441u, 0xfba7u, 0x4bd2u, 0xaf0a839de7c295dauL)
    }
}

private fun newHttpMultipartContent0(subtype: String): COpaquePointer = memScoped {
    val h0 = hstringOf(subtype)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpMultipartContentFactory_6(factory("Windows.Web.Http.HttpMultipartContent", guidOf(0x7eb42e62u, 0x222u, 0x4f20u, 0xb37247d5db5d33b4uL)), h0, out.ptr))
    out.value!!
}

private fun newHttpMultipartContent1(subtype: String, boundary: String): COpaquePointer = memScoped {
    val h0 = hstringOf(subtype)
    val h1 = hstringOf(boundary)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpMultipartContentFactory_7(factory("Windows.Web.Http.HttpMultipartContent", guidOf(0x7eb42e62u, 0x222u, 0x4f20u, 0xb37247d5db5d33b4uL)), h0, h1, out.ptr))
    out.value!!
}

private fun abiIHttpMultipartFormDataContent_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpMultipartFormDataContent_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpMultipartFormDataContent_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIHttpMultipartFormDataContentFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class HttpMultipartFormDataContent(ptr: COpaquePointer) : ComIterable<windows.web.http.IHttpContent?>(ptr) {
    constructor(boundary: String) : this(newHttpMultipartFormDataContent0(boundary))
    constructor() : this(activate("Windows.Web.Http.HttpMultipartFormDataContent"))
    fun add(content: Inspectable?): Unit = memScoped {
        val q0 = content?.let { query(it.ptr, guidOf(0x6b14a441u, 0xfba7u, 0x4bd2u, 0xaf0a839de7c295dauL)) }
        checkHresult(abiIHttpMultipartFormDataContent_6(query(this@HttpMultipartFormDataContent.ptr, guidOf(0x64d337e2u, 0xe967u, 0x4624u, 0xb6d1cf74604a4a42uL)), q0))
        Unit
    }
    fun add(content: Inspectable?, name: String): Unit = memScoped {
        val q0 = content?.let { query(it.ptr, guidOf(0x6b14a441u, 0xfba7u, 0x4bd2u, 0xaf0a839de7c295dauL)) }
        val h1 = hstringOf(name)
        checkHresult(abiIHttpMultipartFormDataContent_7(query(this@HttpMultipartFormDataContent.ptr, guidOf(0x64d337e2u, 0xe967u, 0x4624u, 0xb6d1cf74604a4a42uL)), q0, h1))
        Unit
    }
    fun add(content: Inspectable?, name: String, fileName: String): Unit = memScoped {
        val q0 = content?.let { query(it.ptr, guidOf(0x6b14a441u, 0xfba7u, 0x4bd2u, 0xaf0a839de7c295dauL)) }
        val h1 = hstringOf(name)
        val h2 = hstringOf(fileName)
        checkHresult(abiIHttpMultipartFormDataContent_8(query(this@HttpMultipartFormDataContent.ptr, guidOf(0x64d337e2u, 0xe967u, 0x4624u, 0xb6d1cf74604a4a42uL)), q0, h1, h2))
        Unit
    }
    val headers: windows.web.http.headers.HttpContentHeaderCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContent_6(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpContentHeaderCollection(it) }
    }
    suspend fun bufferAllAsync(): ULong {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xd2024e41u, 0x5500u, 0x5b5au, 0xba46cb7009596a2fuL)) { op ->
            memScoped {
                val out = alloc<ULongVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun readAsBufferAsync(): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xabc81235u, 0x39c7u, 0x59bfu, 0x99482d14a93d40fduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }
    suspend fun readAsInputStreamAsync(): windows.storage.streams.IInputStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x8db69706u, 0x3dd1u, 0x5a28u, 0x986a93be0776d9c3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.storage.streams.IInputStream(it) }
            }
        }
    }
    suspend fun readAsStringAsync(): String {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xbd75eebeu, 0xe7b5u, 0x5af6u, 0x8415a4b9c9045202uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    suspend fun writeToStreamAsync(outputStream: Inspectable?): ULong {
        val operation = memScoped {
            val q0 = outputStream?.let { query(it.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_12(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xd2024e41u, 0x5500u, 0x5b5au, 0xba46cb7009596a2fuL)) { op ->
            memScoped {
                val out = alloc<ULongVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_31889(query(this@HttpMultipartFormDataContent.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    override fun first(): windows.web.http.IIterator_IHttpContent? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_31935(query(this@HttpMultipartFormDataContent.ptr, guidOf(0xf102157fu, 0xb482u, 0x5736u, 0x9d12c683bc494942uL)), out.ptr))
        out.value?.let { windows.web.http.IIterator_IHttpContent(it) }
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_31890(query(this@HttpMultipartFormDataContent.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b14a441u, 0xfba7u, 0x4bd2u, 0xaf0a839de7c295dauL)
    }
}

private fun newHttpMultipartFormDataContent0(boundary: String): COpaquePointer = memScoped {
    val h0 = hstringOf(boundary)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpMultipartFormDataContentFactory_6(factory("Windows.Web.Http.HttpMultipartFormDataContent", guidOf(0xa04d7311u, 0x5017u, 0x4622u, 0x93a849b24a4fcbfcuL)), h0, out.ptr))
    out.value!!
}

object HttpProgressStage {
    const val None: Int = 0
    const val DetectingProxy: Int = 10
    const val ResolvingName: Int = 20
    const val ConnectingToServer: Int = 30
    const val NegotiatingSsl: Int = 40
    const val SendingHeaders: Int = 50
    const val SendingContent: Int = 60
    const val WaitingForResponse: Int = 70
    const val ReceivingHeaders: Int = 80
    const val ReceivingContent: Int = 90
}

private fun abiIHttpRequestMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestMessage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestMessage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestMessage_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMap_String_Object: CValue<GUID> get() = guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)

private fun abiIMap_2_6_31979(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_31980(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_31981(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_Object: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)

private fun abiIMapView_2_6_31982(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_31983(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_31984(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_31982(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_31983(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_31984(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)
    }
}

private fun abiIMap_2_9_31985(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_31986(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_31987(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_31988(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IMap_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_31979(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_31980(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_31981(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.web.http.IMapView_String_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_31985(ptr, out.ptr))
        out.value?.let { windows.web.http.IMapView_String_Object(it) }
    }
    fun insert(key: String, value0: Inspectable?): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_31986(ptr, h0, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_31987(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_31988(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)
    }
}

private fun abiIHttpRequestMessage_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestMessage_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestMessage_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestMessage_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestMessage2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestMessage2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestMessageFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class HttpRequestMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Web.Http.HttpRequestMessage"))
    constructor(method0: windows.web.http.HttpMethod?, uri: windows.foundation.Uri?) : this(newHttpRequestMessage0(method0, uri))
    var content: windows.web.http.IHttpContent?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpRequestMessage_6(ptr, out.ptr))
        out.value?.let { windows.web.http.IHttpContent(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x6b14a441u, 0xfba7u, 0x4bd2u, 0xaf0a839de7c295dauL)) }
            checkHresult(abiIHttpRequestMessage_7(ptr, q0))
        }
    val headers: windows.web.http.headers.HttpRequestHeaderCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpRequestMessage_8(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpRequestHeaderCollection(it) }
    }
    var method: windows.web.http.HttpMethod?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpRequestMessage_9(ptr, out.ptr))
        out.value?.let { windows.web.http.HttpMethod(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIHttpRequestMessage_10(ptr, value?.ptr))
        }
    val properties: windows.web.http.IMap_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpRequestMessage_11(ptr, out.ptr))
        out.value?.let { windows.web.http.IMap_String_Object(it) }
    }
    var requestUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpRequestMessage_12(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIHttpRequestMessage_13(ptr, value?.ptr))
        }
    val transportInformation: windows.web.http.HttpTransportInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpRequestMessage_14(ptr, out.ptr))
        out.value?.let { windows.web.http.HttpTransportInformation(it) }
    }
    var privacyAnnotation: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpRequestMessage2_6(query(this@HttpRequestMessage.ptr, guidOf(0xc3c60489u, 0x62c2u, 0x4a3fu, 0x9554226e7c60bd96uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIHttpRequestMessage2_7(query(this@HttpRequestMessage.ptr, guidOf(0xc3c60489u, 0x62c2u, 0x4a3fu, 0x9554226e7c60bd96uL)), h0))
        }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_31889(query(this@HttpRequestMessage.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_31890(query(this@HttpRequestMessage.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5762b3cu, 0x74d4u, 0x4811u, 0xb5dc9f8b4e2f9abfuL)
    }
}

private fun newHttpRequestMessage0(method0: windows.web.http.HttpMethod?, uri: windows.foundation.Uri?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpRequestMessageFactory_6(factory("Windows.Web.Http.HttpRequestMessage", guidOf(0x5bac994eu, 0x3886u, 0x412eu, 0xaec352ec7f25616fuL)), method0?.ptr, uri?.ptr, out.ptr))
    out.value!!
}

private fun abiIHttpRequestResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HttpRequestResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHttpRequestResult_6(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val requestMessage: windows.web.http.HttpRequestMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpRequestResult_7(ptr, out.ptr))
        out.value?.let { windows.web.http.HttpRequestMessage(it) }
    }
    val responseMessage: windows.web.http.HttpResponseMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpRequestResult_8(ptr, out.ptr))
        out.value?.let { windows.web.http.HttpResponseMessage(it) }
    }
    val succeeded: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpRequestResult_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_31889(query(this@HttpRequestResult.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_31890(query(this@HttpRequestResult.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6acf4da8u, 0xb5ebu, 0x4a35u, 0xa9024217fbe820c5uL)
    }
}

private fun abiIHttpResponseMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpResponseMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpResponseMessage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpResponseMessage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpResponseMessage_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpResponseMessage_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpResponseMessage_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpResponseMessage_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpResponseMessage_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpResponseMessage_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIHttpResponseMessage_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpResponseMessage_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIHttpResponseMessage_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpResponseMessage_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIHttpResponseMessage_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpResponseMessageFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class HttpResponseMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(statusCode: Int) : this(newHttpResponseMessage0(statusCode))
    constructor() : this(activate("Windows.Web.Http.HttpResponseMessage"))
    var content: windows.web.http.IHttpContent?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpResponseMessage_6(ptr, out.ptr))
        out.value?.let { windows.web.http.IHttpContent(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x6b14a441u, 0xfba7u, 0x4bd2u, 0xaf0a839de7c295dauL)) }
            checkHresult(abiIHttpResponseMessage_7(ptr, q0))
        }
    val headers: windows.web.http.headers.HttpResponseHeaderCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpResponseMessage_8(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpResponseHeaderCollection(it) }
    }
    val isSuccessStatusCode: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpResponseMessage_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var reasonPhrase: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpResponseMessage_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIHttpResponseMessage_11(ptr, h0))
        }
    var requestMessage: windows.web.http.HttpRequestMessage?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpResponseMessage_12(ptr, out.ptr))
        out.value?.let { windows.web.http.HttpRequestMessage(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIHttpResponseMessage_13(ptr, value?.ptr))
        }
    var source: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHttpResponseMessage_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHttpResponseMessage_15(ptr, value))
        }
    var statusCode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHttpResponseMessage_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHttpResponseMessage_17(ptr, value))
        }
    var version: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHttpResponseMessage_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHttpResponseMessage_19(ptr, value))
        }
    fun ensureSuccessStatusCode(): windows.web.http.HttpResponseMessage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpResponseMessage_20(ptr, out.ptr))
        out.value?.let { windows.web.http.HttpResponseMessage(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_31889(query(this@HttpResponseMessage.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_31890(query(this@HttpResponseMessage.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfee200fbu, 0x8664u, 0x44e0u, 0x95d942696199bffcuL)
    }
}

private fun newHttpResponseMessage0(statusCode: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpResponseMessageFactory_6(factory("Windows.Web.Http.HttpResponseMessage", guidOf(0x52a8af99u, 0xf095u, 0x43dau, 0xb60f7cfc2bc7ea2fuL)), statusCode, out.ptr))
    out.value!!
}

object HttpResponseMessageSource {
    const val None: Int = 0
    const val Cache: Int = 1
    const val Network: Int = 2
}

object HttpStatusCode {
    const val None: Int = 0
    const val Continue: Int = 100
    const val SwitchingProtocols: Int = 101
    const val Processing: Int = 102
    const val Ok: Int = 200
    const val Created: Int = 201
    const val Accepted: Int = 202
    const val NonAuthoritativeInformation: Int = 203
    const val NoContent: Int = 204
    const val ResetContent: Int = 205
    const val PartialContent: Int = 206
    const val MultiStatus: Int = 207
    const val AlreadyReported: Int = 208
    const val IMUsed: Int = 226
    const val MultipleChoices: Int = 300
    const val MovedPermanently: Int = 301
    const val Found: Int = 302
    const val SeeOther: Int = 303
    const val NotModified: Int = 304
    const val UseProxy: Int = 305
    const val TemporaryRedirect: Int = 307
    const val PermanentRedirect: Int = 308
    const val BadRequest: Int = 400
    const val Unauthorized: Int = 401
    const val PaymentRequired: Int = 402
    const val Forbidden: Int = 403
    const val NotFound: Int = 404
    const val MethodNotAllowed: Int = 405
    const val NotAcceptable: Int = 406
    const val ProxyAuthenticationRequired: Int = 407
    const val RequestTimeout: Int = 408
    const val Conflict: Int = 409
    const val Gone: Int = 410
    const val LengthRequired: Int = 411
    const val PreconditionFailed: Int = 412
    const val RequestEntityTooLarge: Int = 413
    const val RequestUriTooLong: Int = 414
    const val UnsupportedMediaType: Int = 415
    const val RequestedRangeNotSatisfiable: Int = 416
    const val ExpectationFailed: Int = 417
    const val UnprocessableEntity: Int = 422
    const val Locked: Int = 423
    const val FailedDependency: Int = 424
    const val UpgradeRequired: Int = 426
    const val PreconditionRequired: Int = 428
    const val TooManyRequests: Int = 429
    const val RequestHeaderFieldsTooLarge: Int = 431
    const val InternalServerError: Int = 500
    const val NotImplemented: Int = 501
    const val BadGateway: Int = 502
    const val ServiceUnavailable: Int = 503
    const val GatewayTimeout: Int = 504
    const val HttpVersionNotSupported: Int = 505
    const val VariantAlsoNegotiates: Int = 506
    const val InsufficientStorage: Int = 507
    const val LoopDetected: Int = 508
    const val NotExtended: Int = 510
    const val NetworkAuthenticationRequired: Int = 511
}

private fun abiIHttpStreamContentFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class HttpStreamContent(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(content: Inspectable?) : this(newHttpStreamContent0(content))
    val headers: windows.web.http.headers.HttpContentHeaderCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContent_6(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpContentHeaderCollection(it) }
    }
    suspend fun bufferAllAsync(): ULong {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xd2024e41u, 0x5500u, 0x5b5au, 0xba46cb7009596a2fuL)) { op ->
            memScoped {
                val out = alloc<ULongVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun readAsBufferAsync(): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xabc81235u, 0x39c7u, 0x59bfu, 0x99482d14a93d40fduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }
    suspend fun readAsInputStreamAsync(): windows.storage.streams.IInputStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x8db69706u, 0x3dd1u, 0x5a28u, 0x986a93be0776d9c3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.storage.streams.IInputStream(it) }
            }
        }
    }
    suspend fun readAsStringAsync(): String {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xbd75eebeu, 0xe7b5u, 0x5af6u, 0x8415a4b9c9045202uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    suspend fun writeToStreamAsync(outputStream: Inspectable?): ULong {
        val operation = memScoped {
            val q0 = outputStream?.let { query(it.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_12(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xd2024e41u, 0x5500u, 0x5b5au, 0xba46cb7009596a2fuL)) { op ->
            memScoped {
                val out = alloc<ULongVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_31889(query(this@HttpStreamContent.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_31890(query(this@HttpStreamContent.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b14a441u, 0xfba7u, 0x4bd2u, 0xaf0a839de7c295dauL)
    }
}

private fun newHttpStreamContent0(content: Inspectable?): COpaquePointer = memScoped {
    val q0 = content?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpStreamContentFactory_6(factory("Windows.Web.Http.HttpStreamContent", guidOf(0xf3e64d9du, 0xf725u, 0x407eu, 0x942f0eda189809f4uL)), q0, out.ptr))
    out.value!!
}

private fun abiIHttpStringContentFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpStringContentFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIHttpStringContentFactory_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

class HttpStringContent(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(content: String) : this(newHttpStringContent0(content))
    constructor(content: String, encoding: Int) : this(newHttpStringContent1(content, encoding))
    constructor(content: String, encoding: Int, mediaType: String) : this(newHttpStringContent2(content, encoding, mediaType))
    val headers: windows.web.http.headers.HttpContentHeaderCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContent_6(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpContentHeaderCollection(it) }
    }
    suspend fun bufferAllAsync(): ULong {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xd2024e41u, 0x5500u, 0x5b5au, 0xba46cb7009596a2fuL)) { op ->
            memScoped {
                val out = alloc<ULongVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun readAsBufferAsync(): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xabc81235u, 0x39c7u, 0x59bfu, 0x99482d14a93d40fduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }
    suspend fun readAsInputStreamAsync(): windows.storage.streams.IInputStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x8db69706u, 0x3dd1u, 0x5a28u, 0x986a93be0776d9c3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.storage.streams.IInputStream(it) }
            }
        }
    }
    suspend fun readAsStringAsync(): String {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xbd75eebeu, 0xe7b5u, 0x5af6u, 0x8415a4b9c9045202uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    suspend fun writeToStreamAsync(outputStream: Inspectable?): ULong {
        val operation = memScoped {
            val q0 = outputStream?.let { query(it.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_12(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xd2024e41u, 0x5500u, 0x5b5au, 0xba46cb7009596a2fuL)) { op ->
            memScoped {
                val out = alloc<ULongVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_31889(query(this@HttpStringContent.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_31890(query(this@HttpStringContent.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b14a441u, 0xfba7u, 0x4bd2u, 0xaf0a839de7c295dauL)
    }
}

private fun newHttpStringContent0(content: String): COpaquePointer = memScoped {
    val h0 = hstringOf(content)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpStringContentFactory_6(factory("Windows.Web.Http.HttpStringContent", guidOf(0x46649d5bu, 0x2e93u, 0x48ebu, 0x8e6119677878e57fuL)), h0, out.ptr))
    out.value!!
}

private fun newHttpStringContent1(content: String, encoding: Int): COpaquePointer = memScoped {
    val h0 = hstringOf(content)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpStringContentFactory_7(factory("Windows.Web.Http.HttpStringContent", guidOf(0x46649d5bu, 0x2e93u, 0x48ebu, 0x8e6119677878e57fuL)), h0, encoding, out.ptr))
    out.value!!
}

private fun newHttpStringContent2(content: String, encoding: Int, mediaType: String): COpaquePointer = memScoped {
    val h0 = hstringOf(content)
    val h2 = hstringOf(mediaType)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpStringContentFactory_8(factory("Windows.Web.Http.HttpStringContent", guidOf(0x46649d5bu, 0x2e93u, 0x48ebu, 0x8e6119677878e57fuL)), h0, encoding, h2, out.ptr))
    out.value!!
}

private fun abiIHttpTransportInformation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpTransportInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_ChainValidationResult: CValue<GUID> get() = guidOf(0xcb383486u, 0xc2bcu, 0x5756u, 0x912d6a708a07e5bduL)

class IVectorView_ChainValidationResult(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_31930(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_31931(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb383486u, 0xc2bcu, 0x5756u, 0x912d6a708a07e5bduL)
    }
}

private fun abiIHttpTransportInformation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Certificate: CValue<GUID> get() = guidOf(0x963f7013u, 0x77c2u, 0x51c5u, 0x8038b5bcef633edbuL)

class IVectorView_Certificate(ptr: COpaquePointer) : ComVector<windows.security.cryptography.certificates.Certificate?>(ptr) {
    override operator fun get(index: UInt): windows.security.cryptography.certificates.Certificate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_31930(ptr, index, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.Certificate(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_31931(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x963f7013u, 0x77c2u, 0x51c5u, 0x8038b5bcef633edbuL)
    }
}

private fun abiIHttpTransportInformation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HttpTransportInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    val serverCertificate: windows.security.cryptography.certificates.Certificate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpTransportInformation_6(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.Certificate(it) }
    }
    val serverCertificateErrorSeverity: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHttpTransportInformation_7(ptr, out.ptr))
        out.value
    }
    val serverCertificateErrors: windows.web.http.IVectorView_ChainValidationResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpTransportInformation_8(ptr, out.ptr))
        out.value?.let { windows.web.http.IVectorView_ChainValidationResult(it) }
    }
    val serverIntermediateCertificates: windows.web.http.IVectorView_Certificate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpTransportInformation_9(ptr, out.ptr))
        out.value?.let { windows.web.http.IVectorView_Certificate(it) }
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_31890(query(this@HttpTransportInformation.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70127198u, 0xc6a7u, 0x4ed0u, 0x833a83fd8b8f178duL)
    }
}

object HttpVersion {
    const val None: Int = 0
    const val Http10: Int = 1
    const val Http11: Int = 2
    const val Http20: Int = 3
}

class IHttpContent(ptr: COpaquePointer) : Inspectable(ptr) {
    val headers: windows.web.http.headers.HttpContentHeaderCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContent_6(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpContentHeaderCollection(it) }
    }
    suspend fun bufferAllAsync(): ULong {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xd2024e41u, 0x5500u, 0x5b5au, 0xba46cb7009596a2fuL)) { op ->
            memScoped {
                val out = alloc<ULongVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun readAsBufferAsync(): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xabc81235u, 0x39c7u, 0x59bfu, 0x99482d14a93d40fduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }
    suspend fun readAsInputStreamAsync(): windows.storage.streams.IInputStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x8db69706u, 0x3dd1u, 0x5a28u, 0x986a93be0776d9c3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.storage.streams.IInputStream(it) }
            }
        }
    }
    suspend fun readAsStringAsync(): String {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xbd75eebeu, 0xe7b5u, 0x5af6u, 0x8415a4b9c9045202uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    suspend fun writeToStreamAsync(outputStream: Inspectable?): ULong {
        val operation = memScoped {
            val q0 = outputStream?.let { query(it.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContent_12(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xd2024e41u, 0x5500u, 0x5b5au, 0xba46cb7009596a2fuL)) { op ->
            memScoped {
                val out = alloc<ULongVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b14a441u, 0xfba7u, 0x4bd2u, 0xaf0a839de7c295dauL)
    }
}

