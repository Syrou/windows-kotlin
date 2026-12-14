@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networking.websocket

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(13)

const val WEB_SOCKET_MAX_CLOSE_REASON_LENGTH: UInt = 0x7bu

fun WebSocketCreateClientHandle(pProperties: CPointer<*>?, ulPropertyCount: UInt, phWebSocket: CPointer<*>?): Int = proc(procs, 0, "websocket.dll", "WebSocketCreateClientHandle").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pProperties), ulPropertyCount.toInt(), address(phWebSocket))

fun WebSocketCreateClientHandle(pProperties: CValuesRef<*>?, ulPropertyCount: UInt, phWebSocket: CValuesRef<*>?): Int = memScoped { WebSocketCreateClientHandle(pProperties?.getPointer(this), ulPropertyCount, phWebSocket?.getPointer(this)) }

fun WebSocketBeginClientHandshake(hWebSocket: CPointer<*>?, pszSubprotocols: CPointer<*>?, ulSubprotocolCount: UInt, pszExtensions: CPointer<*>?, ulExtensionCount: UInt, pInitialHeaders: CPointer<*>?, ulInitialHeaderCount: UInt, pAdditionalHeaders: CPointer<*>?, pulAdditionalHeaderCount: CPointer<*>?): Int = proc(procs, 1, "websocket.dll", "WebSocketBeginClientHandshake").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(hWebSocket), address(pszSubprotocols), ulSubprotocolCount.toInt(), address(pszExtensions), ulExtensionCount.toInt(), address(pInitialHeaders), ulInitialHeaderCount.toInt(), address(pAdditionalHeaders), address(pulAdditionalHeaderCount))

fun WebSocketBeginClientHandshake(hWebSocket: CValuesRef<*>?, pszSubprotocols: CValuesRef<*>?, ulSubprotocolCount: UInt, pszExtensions: CValuesRef<*>?, ulExtensionCount: UInt, pInitialHeaders: CValuesRef<*>?, ulInitialHeaderCount: UInt, pAdditionalHeaders: CValuesRef<*>?, pulAdditionalHeaderCount: CValuesRef<*>?): Int = memScoped { WebSocketBeginClientHandshake(hWebSocket?.getPointer(this), pszSubprotocols?.getPointer(this), ulSubprotocolCount, pszExtensions?.getPointer(this), ulExtensionCount, pInitialHeaders?.getPointer(this), ulInitialHeaderCount, pAdditionalHeaders?.getPointer(this), pulAdditionalHeaderCount?.getPointer(this)) }

fun WebSocketEndClientHandshake(hWebSocket: CPointer<*>?, pResponseHeaders: CPointer<*>?, ulReponseHeaderCount: UInt, pulSelectedExtensions: CPointer<*>?, pulSelectedExtensionCount: CPointer<*>?, pulSelectedSubprotocol: CPointer<*>?): Int = proc(procs, 2, "websocket.dll", "WebSocketEndClientHandshake").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(hWebSocket), address(pResponseHeaders), ulReponseHeaderCount.toInt(), address(pulSelectedExtensions), address(pulSelectedExtensionCount), address(pulSelectedSubprotocol))

fun WebSocketEndClientHandshake(hWebSocket: CValuesRef<*>?, pResponseHeaders: CValuesRef<*>?, ulReponseHeaderCount: UInt, pulSelectedExtensions: CValuesRef<*>?, pulSelectedExtensionCount: CValuesRef<*>?, pulSelectedSubprotocol: CValuesRef<*>?): Int = memScoped { WebSocketEndClientHandshake(hWebSocket?.getPointer(this), pResponseHeaders?.getPointer(this), ulReponseHeaderCount, pulSelectedExtensions?.getPointer(this), pulSelectedExtensionCount?.getPointer(this), pulSelectedSubprotocol?.getPointer(this)) }

fun WebSocketCreateServerHandle(pProperties: CPointer<*>?, ulPropertyCount: UInt, phWebSocket: CPointer<*>?): Int = proc(procs, 3, "websocket.dll", "WebSocketCreateServerHandle").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pProperties), ulPropertyCount.toInt(), address(phWebSocket))

fun WebSocketCreateServerHandle(pProperties: CValuesRef<*>?, ulPropertyCount: UInt, phWebSocket: CValuesRef<*>?): Int = memScoped { WebSocketCreateServerHandle(pProperties?.getPointer(this), ulPropertyCount, phWebSocket?.getPointer(this)) }

fun WebSocketBeginServerHandshake(hWebSocket: CPointer<*>?, pszSubprotocolSelected: CPointer<*>?, pszExtensionSelected: CPointer<*>?, ulExtensionSelectedCount: UInt, pRequestHeaders: CPointer<*>?, ulRequestHeaderCount: UInt, pResponseHeaders: CPointer<*>?, pulResponseHeaderCount: CPointer<*>?): Int = proc(procs, 4, "websocket.dll", "WebSocketBeginServerHandshake").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(hWebSocket), address(pszSubprotocolSelected), address(pszExtensionSelected), ulExtensionSelectedCount.toInt(), address(pRequestHeaders), ulRequestHeaderCount.toInt(), address(pResponseHeaders), address(pulResponseHeaderCount))

fun WebSocketBeginServerHandshake(hWebSocket: CValuesRef<*>?, pszSubprotocolSelected: CValuesRef<*>?, pszExtensionSelected: CValuesRef<*>?, ulExtensionSelectedCount: UInt, pRequestHeaders: CValuesRef<*>?, ulRequestHeaderCount: UInt, pResponseHeaders: CValuesRef<*>?, pulResponseHeaderCount: CValuesRef<*>?): Int = memScoped { WebSocketBeginServerHandshake(hWebSocket?.getPointer(this), pszSubprotocolSelected?.getPointer(this), pszExtensionSelected?.getPointer(this), ulExtensionSelectedCount, pRequestHeaders?.getPointer(this), ulRequestHeaderCount, pResponseHeaders?.getPointer(this), pulResponseHeaderCount?.getPointer(this)) }

fun WebSocketEndServerHandshake(hWebSocket: CPointer<*>?): Int = proc(procs, 5, "websocket.dll", "WebSocketEndServerHandshake").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWebSocket))

fun WebSocketEndServerHandshake(hWebSocket: CValuesRef<*>?): Int = memScoped { WebSocketEndServerHandshake(hWebSocket?.getPointer(this)) }

fun WebSocketSend(hWebSocket: CPointer<*>?, BufferType: Int, pBuffer: CPointer<*>?, Context: CPointer<*>?): Int = proc(procs, 6, "websocket.dll", "WebSocketSend").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hWebSocket), BufferType, address(pBuffer), address(Context))

fun WebSocketSend(hWebSocket: CValuesRef<*>?, BufferType: Int, pBuffer: CValuesRef<*>?, Context: CValuesRef<*>?): Int = memScoped { WebSocketSend(hWebSocket?.getPointer(this), BufferType, pBuffer?.getPointer(this), Context?.getPointer(this)) }

fun WebSocketReceive(hWebSocket: CPointer<*>?, pBuffer: CPointer<*>?, pvContext: CPointer<*>?): Int = proc(procs, 7, "websocket.dll", "WebSocketReceive").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hWebSocket), address(pBuffer), address(pvContext))

fun WebSocketReceive(hWebSocket: CValuesRef<*>?, pBuffer: CValuesRef<*>?, pvContext: CValuesRef<*>?): Int = memScoped { WebSocketReceive(hWebSocket?.getPointer(this), pBuffer?.getPointer(this), pvContext?.getPointer(this)) }

fun WebSocketGetAction(hWebSocket: CPointer<*>?, eActionQueue: Int, pDataBuffers: CPointer<*>?, pulDataBufferCount: CPointer<*>?, pAction: CPointer<*>?, pBufferType: CPointer<*>?, pvApplicationContext: CPointer<*>?, pvActionContext: CPointer<*>?): Int = proc(procs, 8, "websocket.dll", "WebSocketGetAction").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hWebSocket), eActionQueue, address(pDataBuffers), address(pulDataBufferCount), address(pAction), address(pBufferType), address(pvApplicationContext), address(pvActionContext))

fun WebSocketGetAction(hWebSocket: CValuesRef<*>?, eActionQueue: Int, pDataBuffers: CValuesRef<*>?, pulDataBufferCount: CValuesRef<*>?, pAction: CValuesRef<*>?, pBufferType: CValuesRef<*>?, pvApplicationContext: CValuesRef<*>?, pvActionContext: CValuesRef<*>?): Int = memScoped { WebSocketGetAction(hWebSocket?.getPointer(this), eActionQueue, pDataBuffers?.getPointer(this), pulDataBufferCount?.getPointer(this), pAction?.getPointer(this), pBufferType?.getPointer(this), pvApplicationContext?.getPointer(this), pvActionContext?.getPointer(this)) }

fun WebSocketCompleteAction(hWebSocket: CPointer<*>?, pvActionContext: CPointer<*>?, ulBytesTransferred: UInt): Unit = proc(procs, 9, "websocket.dll", "WebSocketCompleteAction").toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(hWebSocket), address(pvActionContext), ulBytesTransferred.toInt())

fun WebSocketCompleteAction(hWebSocket: CValuesRef<*>?, pvActionContext: CValuesRef<*>?, ulBytesTransferred: UInt): Unit = memScoped { WebSocketCompleteAction(hWebSocket?.getPointer(this), pvActionContext?.getPointer(this), ulBytesTransferred) }

fun WebSocketAbortHandle(hWebSocket: CPointer<*>?): Unit = proc(procs, 10, "websocket.dll", "WebSocketAbortHandle").toCPointer<CFunction<(Long) -> Unit>>()!!(address(hWebSocket))

fun WebSocketAbortHandle(hWebSocket: CValuesRef<*>?): Unit = memScoped { WebSocketAbortHandle(hWebSocket?.getPointer(this)) }

fun WebSocketDeleteHandle(hWebSocket: CPointer<*>?): Unit = proc(procs, 11, "websocket.dll", "WebSocketDeleteHandle").toCPointer<CFunction<(Long) -> Unit>>()!!(address(hWebSocket))

fun WebSocketDeleteHandle(hWebSocket: CValuesRef<*>?): Unit = memScoped { WebSocketDeleteHandle(hWebSocket?.getPointer(this)) }

fun WebSocketGetGlobalProperty(eType: Int, pvValue: CPointer<*>?, ulSize: CPointer<*>?): Int = proc(procs, 12, "websocket.dll", "WebSocketGetGlobalProperty").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(eType, address(pvValue), address(ulSize))

fun WebSocketGetGlobalProperty(eType: Int, pvValue: CValuesRef<*>?, ulSize: CValuesRef<*>?): Int = memScoped { WebSocketGetGlobalProperty(eType, pvValue?.getPointer(this), ulSize?.getPointer(this)) }

typealias WEB_SOCKET_ACTION = Int

const val WEB_SOCKET_NO_ACTION: Int = 0

const val WEB_SOCKET_SEND_TO_NETWORK_ACTION: Int = 1

const val WEB_SOCKET_INDICATE_SEND_COMPLETE_ACTION: Int = 2

const val WEB_SOCKET_RECEIVE_FROM_NETWORK_ACTION: Int = 3

const val WEB_SOCKET_INDICATE_RECEIVE_COMPLETE_ACTION: Int = 4

typealias WEB_SOCKET_ACTION_QUEUE = Int

const val WEB_SOCKET_SEND_ACTION_QUEUE: Int = 1

const val WEB_SOCKET_RECEIVE_ACTION_QUEUE: Int = 2

const val WEB_SOCKET_ALL_ACTION_QUEUE: Int = 3

class WEB_SOCKET_BUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Data_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var pbBuffer: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var ulBufferLength: UInt
            get() = memberAt<UIntVar>(8L).value
            set(value) {
                memberAt<UIntVar>(8L).value = value
            }
    }

    class _CloseStatus_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var pbReason: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var ulReasonLength: UInt
            get() = memberAt<UIntVar>(8L).value
            set(value) {
                memberAt<UIntVar>(8L).value = value
            }
        var usStatus: UShort
            get() = memberAt<UShortVar>(12L).value
            set(value) {
                memberAt<UShortVar>(12L).value = value
            }
    }

    val Data: _Data_e__Struct get() = memberAt(0L)
    val CloseStatus: _CloseStatus_e__Struct get() = memberAt(0L)
}

typealias WEB_SOCKET_BUFFER_TYPE = Int

const val WEB_SOCKET_UTF8_MESSAGE_BUFFER_TYPE: Int = -2147483648

const val WEB_SOCKET_UTF8_FRAGMENT_BUFFER_TYPE: Int = -2147483647

const val WEB_SOCKET_BINARY_MESSAGE_BUFFER_TYPE: Int = -2147483646

const val WEB_SOCKET_BINARY_FRAGMENT_BUFFER_TYPE: Int = -2147483645

const val WEB_SOCKET_CLOSE_BUFFER_TYPE: Int = -2147483644

const val WEB_SOCKET_PING_PONG_BUFFER_TYPE: Int = -2147483643

const val WEB_SOCKET_UNSOLICITED_PONG_BUFFER_TYPE: Int = -2147483642

typealias WEB_SOCKET_CLOSE_STATUS = Int

const val WEB_SOCKET_SUCCESS_CLOSE_STATUS: Int = 1000

const val WEB_SOCKET_ENDPOINT_UNAVAILABLE_CLOSE_STATUS: Int = 1001

const val WEB_SOCKET_PROTOCOL_ERROR_CLOSE_STATUS: Int = 1002

const val WEB_SOCKET_INVALID_DATA_TYPE_CLOSE_STATUS: Int = 1003

const val WEB_SOCKET_EMPTY_CLOSE_STATUS: Int = 1005

const val WEB_SOCKET_ABORTED_CLOSE_STATUS: Int = 1006

const val WEB_SOCKET_INVALID_PAYLOAD_CLOSE_STATUS: Int = 1007

const val WEB_SOCKET_POLICY_VIOLATION_CLOSE_STATUS: Int = 1008

const val WEB_SOCKET_MESSAGE_TOO_BIG_CLOSE_STATUS: Int = 1009

const val WEB_SOCKET_UNSUPPORTED_EXTENSIONS_CLOSE_STATUS: Int = 1010

const val WEB_SOCKET_SERVER_ERROR_CLOSE_STATUS: Int = 1011

const val WEB_SOCKET_SECURE_HANDSHAKE_ERROR_CLOSE_STATUS: Int = 1015

typealias WEB_SOCKET_HANDLE = COpaquePointer?

class WEB_SOCKET_HTTP_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pcName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ulNameLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pcValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ulValueLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class WEB_SOCKET_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pvValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ulValueSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias WEB_SOCKET_PROPERTY_TYPE = Int

const val WEB_SOCKET_RECEIVE_BUFFER_SIZE_PROPERTY_TYPE: Int = 0

const val WEB_SOCKET_SEND_BUFFER_SIZE_PROPERTY_TYPE: Int = 1

const val WEB_SOCKET_DISABLE_MASKING_PROPERTY_TYPE: Int = 2

const val WEB_SOCKET_ALLOCATED_BUFFER_PROPERTY_TYPE: Int = 3

const val WEB_SOCKET_DISABLE_UTF8_VERIFICATION_PROPERTY_TYPE: Int = 4

const val WEB_SOCKET_KEEPALIVE_INTERVAL_PROPERTY_TYPE: Int = 5

const val WEB_SOCKET_SUPPORTED_VERSIONS_PROPERTY_TYPE: Int = 6

