@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.devices.alljoyn

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(547)

const val QCC_TRUE: UInt = 0x1u

const val QCC_FALSE: UInt = 0x0u

const val ALLJOYN_MESSAGE_FLAG_NO_REPLY_EXPECTED: UInt = 0x1u

const val ALLJOYN_MESSAGE_FLAG_AUTO_START: UInt = 0x2u

const val ALLJOYN_MESSAGE_FLAG_ALLOW_REMOTE_MSG: UInt = 0x4u

const val ALLJOYN_MESSAGE_FLAG_SESSIONLESS: UInt = 0x10u

const val ALLJOYN_MESSAGE_FLAG_GLOBAL_BROADCAST: UInt = 0x20u

const val ALLJOYN_MESSAGE_FLAG_ENCRYPTED: UInt = 0x80u

const val ALLJOYN_TRAFFIC_TYPE_MESSAGES: UInt = 0x1u

const val ALLJOYN_TRAFFIC_TYPE_RAW_UNRELIABLE: UInt = 0x2u

const val ALLJOYN_TRAFFIC_TYPE_RAW_RELIABLE: UInt = 0x4u

const val ALLJOYN_PROXIMITY_ANY: UInt = 0xffu

const val ALLJOYN_PROXIMITY_PHYSICAL: UInt = 0x1u

const val ALLJOYN_PROXIMITY_NETWORK: UInt = 0x2u

const val ALLJOYN_NAMED_PIPE_CONNECT_SPEC: String = "npipe:"

const val ALLJOYN_READ_READY: UInt = 0x1u

const val ALLJOYN_WRITE_READY: UInt = 0x2u

const val ALLJOYN_DISCONNECTED: UInt = 0x4u

const val ALLJOYN_LITTLE_ENDIAN: UByte = 108u

const val ALLJOYN_BIG_ENDIAN: UByte = 66u

const val ALLJOYN_MESSAGE_DEFAULT_TIMEOUT: UInt = 0x61a8u

const val ALLJOYN_CRED_PASSWORD: UShort = 1u

const val ALLJOYN_CRED_USER_NAME: UShort = 2u

const val ALLJOYN_CRED_CERT_CHAIN: UShort = 4u

const val ALLJOYN_CRED_PRIVATE_KEY: UShort = 8u

const val ALLJOYN_CRED_LOGON_ENTRY: UShort = 16u

const val ALLJOYN_CRED_EXPIRATION: UShort = 32u

const val ALLJOYN_CRED_NEW_PASSWORD: UShort = 4097u

const val ALLJOYN_CRED_ONE_TIME_PWD: UShort = 8193u

const val ALLJOYN_PROP_ACCESS_READ: UByte = 1u

const val ALLJOYN_PROP_ACCESS_WRITE: UByte = 2u

const val ALLJOYN_PROP_ACCESS_RW: UByte = 3u

const val ALLJOYN_MEMBER_ANNOTATE_NO_REPLY: UByte = 1u

const val ALLJOYN_MEMBER_ANNOTATE_DEPRECATED: UByte = 2u

const val ALLJOYN_MEMBER_ANNOTATE_SESSIONCAST: UByte = 4u

const val ALLJOYN_MEMBER_ANNOTATE_SESSIONLESS: UByte = 8u

const val ALLJOYN_MEMBER_ANNOTATE_UNICAST: UByte = 16u

const val ALLJOYN_MEMBER_ANNOTATE_GLOBAL_BROADCAST: UByte = 32u

fun AllJoynConnectToBus(connectionSpec: CPointer<*>?): COpaquePointer? = proc(procs, 0, "MSAJApi.dll", "AllJoynConnectToBus").toCPointer<CFunction<(Long) -> Long>>()!!(address(connectionSpec)).toCPointer<COpaque>()

fun AllJoynConnectToBus(connectionSpec: CValuesRef<*>?): COpaquePointer? = memScoped { AllJoynConnectToBus(connectionSpec?.getPointer(this)) }

fun AllJoynCloseBusHandle(busHandle: CPointer<*>?): Int = proc(procs, 1, "MSAJApi.dll", "AllJoynCloseBusHandle").toCPointer<CFunction<(Long) -> Int>>()!!(address(busHandle))

fun AllJoynCloseBusHandle(busHandle: CValuesRef<*>?): Int = memScoped { AllJoynCloseBusHandle(busHandle?.getPointer(this)) }

fun AllJoynSendToBus(connectedBusHandle: CPointer<*>?, buffer: CPointer<*>?, bytesToWrite: UInt, bytesTransferred: CPointer<*>?, reserved: CPointer<*>?): Int = proc(procs, 2, "MSAJApi.dll", "AllJoynSendToBus").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(connectedBusHandle), address(buffer), bytesToWrite.toInt(), address(bytesTransferred), address(reserved))

fun AllJoynSendToBus(connectedBusHandle: CValuesRef<*>?, buffer: CValuesRef<*>?, bytesToWrite: UInt, bytesTransferred: CValuesRef<*>?, reserved: CValuesRef<*>?): Int = memScoped { AllJoynSendToBus(connectedBusHandle?.getPointer(this), buffer?.getPointer(this), bytesToWrite, bytesTransferred?.getPointer(this), reserved?.getPointer(this)) }

fun AllJoynReceiveFromBus(connectedBusHandle: CPointer<*>?, buffer: CPointer<*>?, bytesToRead: UInt, bytesTransferred: CPointer<*>?, reserved: CPointer<*>?): Int = proc(procs, 3, "MSAJApi.dll", "AllJoynReceiveFromBus").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(connectedBusHandle), address(buffer), bytesToRead.toInt(), address(bytesTransferred), address(reserved))

fun AllJoynReceiveFromBus(connectedBusHandle: CValuesRef<*>?, buffer: CValuesRef<*>?, bytesToRead: UInt, bytesTransferred: CValuesRef<*>?, reserved: CValuesRef<*>?): Int = memScoped { AllJoynReceiveFromBus(connectedBusHandle?.getPointer(this), buffer?.getPointer(this), bytesToRead, bytesTransferred?.getPointer(this), reserved?.getPointer(this)) }

fun AllJoynEventSelect(connectedBusHandle: CPointer<*>?, eventHandle: CPointer<*>?, eventTypes: UInt): Int = proc(procs, 4, "MSAJApi.dll", "AllJoynEventSelect").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(connectedBusHandle), address(eventHandle), eventTypes.toInt())

fun AllJoynEventSelect(connectedBusHandle: CValuesRef<*>?, eventHandle: CValuesRef<*>?, eventTypes: UInt): Int = memScoped { AllJoynEventSelect(connectedBusHandle?.getPointer(this), eventHandle?.getPointer(this), eventTypes) }

fun AllJoynEnumEvents(connectedBusHandle: CPointer<*>?, eventToReset: CPointer<*>?, eventTypes: CPointer<*>?): Int = proc(procs, 5, "MSAJApi.dll", "AllJoynEnumEvents").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(connectedBusHandle), address(eventToReset), address(eventTypes))

fun AllJoynEnumEvents(connectedBusHandle: CValuesRef<*>?, eventToReset: CValuesRef<*>?, eventTypes: CValuesRef<*>?): Int = memScoped { AllJoynEnumEvents(connectedBusHandle?.getPointer(this), eventToReset?.getPointer(this), eventTypes?.getPointer(this)) }

fun AllJoynCreateBus(outBufferSize: UInt, inBufferSize: UInt, lpSecurityAttributes: CPointer<*>?): COpaquePointer? = proc(procs, 6, "MSAJApi.dll", "AllJoynCreateBus").toCPointer<CFunction<(Int, Int, Long) -> Long>>()!!(outBufferSize.toInt(), inBufferSize.toInt(), address(lpSecurityAttributes)).toCPointer<COpaque>()

fun AllJoynCreateBus(outBufferSize: UInt, inBufferSize: UInt, lpSecurityAttributes: CValuesRef<*>?): COpaquePointer? = memScoped { AllJoynCreateBus(outBufferSize, inBufferSize, lpSecurityAttributes?.getPointer(this)) }

fun AllJoynAcceptBusConnection(serverBusHandle: CPointer<*>?, abortEvent: CPointer<*>?): UInt = proc(procs, 7, "MSAJApi.dll", "AllJoynAcceptBusConnection").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(serverBusHandle), address(abortEvent)).toUInt()

fun AllJoynAcceptBusConnection(serverBusHandle: CValuesRef<*>?, abortEvent: CValuesRef<*>?): UInt = memScoped { AllJoynAcceptBusConnection(serverBusHandle?.getPointer(this), abortEvent?.getPointer(this)) }

fun alljoyn_unity_deferred_callbacks_process(): Int = proc(procs, 8, "MSAJApi.dll", "alljoyn_unity_deferred_callbacks_process").toCPointer<CFunction<() -> Int>>()!!()

fun alljoyn_unity_set_deferred_callback_mainthread_only(mainthread_only: Int): Unit = proc(procs, 9, "MSAJApi.dll", "alljoyn_unity_set_deferred_callback_mainthread_only").toCPointer<CFunction<(Int) -> Unit>>()!!(mainthread_only)

fun QCC_StatusText(status: Int): COpaquePointer? = proc(procs, 10, "MSAJApi.dll", "QCC_StatusText").toCPointer<CFunction<(Int) -> Long>>()!!(status).toCPointer<COpaque>()

fun alljoyn_msgarg_create(): Long = proc(procs, 11, "MSAJApi.dll", "alljoyn_msgarg_create").toCPointer<CFunction<() -> Long>>()!!()

fun alljoyn_msgarg_create_and_set(signature: CPointer<*>?): Long = proc(procs, 12, "MSAJApi.dll", "alljoyn_msgarg_create_and_set").toCPointer<CFunction<(Long) -> Long>>()!!(address(signature))

fun alljoyn_msgarg_create_and_set(signature: CValuesRef<*>?): Long = memScoped { alljoyn_msgarg_create_and_set(signature?.getPointer(this)) }

fun alljoyn_msgarg_destroy(arg: Long): Unit = proc(procs, 13, "MSAJApi.dll", "alljoyn_msgarg_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(arg)

fun alljoyn_msgarg_array_create(size: ULong): Long = proc(procs, 14, "MSAJApi.dll", "alljoyn_msgarg_array_create").toCPointer<CFunction<(Long) -> Long>>()!!(size.toLong())

fun alljoyn_msgarg_array_element(arg: Long, index: ULong): Long = proc(procs, 15, "MSAJApi.dll", "alljoyn_msgarg_array_element").toCPointer<CFunction<(Long, Long) -> Long>>()!!(arg, index.toLong())

fun alljoyn_msgarg_set(arg: Long, signature: CPointer<*>?): Int = proc(procs, 16, "MSAJApi.dll", "alljoyn_msgarg_set").toCPointer<CFunction<(Long, Long) -> Int>>()!!(arg, address(signature))

fun alljoyn_msgarg_set(arg: Long, signature: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_set(arg, signature?.getPointer(this)) }

fun alljoyn_msgarg_get(arg: Long, signature: CPointer<*>?): Int = proc(procs, 17, "MSAJApi.dll", "alljoyn_msgarg_get").toCPointer<CFunction<(Long, Long) -> Int>>()!!(arg, address(signature))

fun alljoyn_msgarg_get(arg: Long, signature: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_get(arg, signature?.getPointer(this)) }

fun alljoyn_msgarg_copy(source: Long): Long = proc(procs, 18, "MSAJApi.dll", "alljoyn_msgarg_copy").toCPointer<CFunction<(Long) -> Long>>()!!(source)

fun alljoyn_msgarg_clone(destination: Long, source: Long): Unit = proc(procs, 19, "MSAJApi.dll", "alljoyn_msgarg_clone").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(destination, source)

fun alljoyn_msgarg_equal(lhv: Long, rhv: Long): Int = proc(procs, 20, "MSAJApi.dll", "alljoyn_msgarg_equal").toCPointer<CFunction<(Long, Long) -> Int>>()!!(lhv, rhv)

fun alljoyn_msgarg_array_set(args: Long, numArgs: CPointer<*>?, signature: CPointer<*>?): Int = proc(procs, 21, "MSAJApi.dll", "alljoyn_msgarg_array_set").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(args, address(numArgs), address(signature))

fun alljoyn_msgarg_array_set(args: Long, numArgs: CValuesRef<*>?, signature: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_array_set(args, numArgs?.getPointer(this), signature?.getPointer(this)) }

fun alljoyn_msgarg_array_get(args: Long, numArgs: ULong, signature: CPointer<*>?): Int = proc(procs, 22, "MSAJApi.dll", "alljoyn_msgarg_array_get").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(args, numArgs.toLong(), address(signature))

fun alljoyn_msgarg_array_get(args: Long, numArgs: ULong, signature: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_array_get(args, numArgs, signature?.getPointer(this)) }

fun alljoyn_msgarg_tostring(arg: Long, str: CPointer<*>?, buf: ULong, indent: ULong): ULong = proc(procs, 23, "MSAJApi.dll", "alljoyn_msgarg_tostring").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(arg, address(str), buf.toLong(), indent.toLong()).toULong()

fun alljoyn_msgarg_tostring(arg: Long, str: CValuesRef<*>?, buf: ULong, indent: ULong): ULong = memScoped { alljoyn_msgarg_tostring(arg, str?.getPointer(this), buf, indent) }

fun alljoyn_msgarg_array_tostring(args: Long, numArgs: ULong, str: CPointer<*>?, buf: ULong, indent: ULong): ULong = proc(procs, 24, "MSAJApi.dll", "alljoyn_msgarg_array_tostring").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Long>>()!!(args, numArgs.toLong(), address(str), buf.toLong(), indent.toLong()).toULong()

fun alljoyn_msgarg_array_tostring(args: Long, numArgs: ULong, str: CValuesRef<*>?, buf: ULong, indent: ULong): ULong = memScoped { alljoyn_msgarg_array_tostring(args, numArgs, str?.getPointer(this), buf, indent) }

fun alljoyn_msgarg_signature(arg: Long, str: CPointer<*>?, buf: ULong): ULong = proc(procs, 25, "MSAJApi.dll", "alljoyn_msgarg_signature").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(arg, address(str), buf.toLong()).toULong()

fun alljoyn_msgarg_signature(arg: Long, str: CValuesRef<*>?, buf: ULong): ULong = memScoped { alljoyn_msgarg_signature(arg, str?.getPointer(this), buf) }

fun alljoyn_msgarg_array_signature(values: Long, numValues: ULong, str: CPointer<*>?, buf: ULong): ULong = proc(procs, 26, "MSAJApi.dll", "alljoyn_msgarg_array_signature").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(values, numValues.toLong(), address(str), buf.toLong()).toULong()

fun alljoyn_msgarg_array_signature(values: Long, numValues: ULong, str: CValuesRef<*>?, buf: ULong): ULong = memScoped { alljoyn_msgarg_array_signature(values, numValues, str?.getPointer(this), buf) }

fun alljoyn_msgarg_hassignature(arg: Long, signature: CPointer<*>?): Int = proc(procs, 27, "MSAJApi.dll", "alljoyn_msgarg_hassignature").toCPointer<CFunction<(Long, Long) -> Int>>()!!(arg, address(signature))

fun alljoyn_msgarg_hassignature(arg: Long, signature: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_hassignature(arg, signature?.getPointer(this)) }

fun alljoyn_msgarg_getdictelement(arg: Long, elemSig: CPointer<*>?): Int = proc(procs, 28, "MSAJApi.dll", "alljoyn_msgarg_getdictelement").toCPointer<CFunction<(Long, Long) -> Int>>()!!(arg, address(elemSig))

fun alljoyn_msgarg_getdictelement(arg: Long, elemSig: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_getdictelement(arg, elemSig?.getPointer(this)) }

fun alljoyn_msgarg_gettype(arg: Long): Int = proc(procs, 29, "MSAJApi.dll", "alljoyn_msgarg_gettype").toCPointer<CFunction<(Long) -> Int>>()!!(arg)

fun alljoyn_msgarg_clear(arg: Long): Unit = proc(procs, 30, "MSAJApi.dll", "alljoyn_msgarg_clear").toCPointer<CFunction<(Long) -> Unit>>()!!(arg)

fun alljoyn_msgarg_stabilize(arg: Long): Unit = proc(procs, 31, "MSAJApi.dll", "alljoyn_msgarg_stabilize").toCPointer<CFunction<(Long) -> Unit>>()!!(arg)

fun alljoyn_msgarg_array_set_offset(args: Long, argOffset: ULong, numArgs: CPointer<*>?, signature: CPointer<*>?): Int = proc(procs, 32, "MSAJApi.dll", "alljoyn_msgarg_array_set_offset").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(args, argOffset.toLong(), address(numArgs), address(signature))

fun alljoyn_msgarg_array_set_offset(args: Long, argOffset: ULong, numArgs: CValuesRef<*>?, signature: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_array_set_offset(args, argOffset, numArgs?.getPointer(this), signature?.getPointer(this)) }

fun alljoyn_msgarg_set_and_stabilize(arg: Long, signature: CPointer<*>?): Int = proc(procs, 33, "MSAJApi.dll", "alljoyn_msgarg_set_and_stabilize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(arg, address(signature))

fun alljoyn_msgarg_set_and_stabilize(arg: Long, signature: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_set_and_stabilize(arg, signature?.getPointer(this)) }

fun alljoyn_msgarg_set_uint8(arg: Long, y: UByte): Int = proc(procs, 34, "MSAJApi.dll", "alljoyn_msgarg_set_uint8").toCPointer<CFunction<(Long, Int) -> Int>>()!!(arg, y.toInt())

fun alljoyn_msgarg_set_bool(arg: Long, b: Int): Int = proc(procs, 35, "MSAJApi.dll", "alljoyn_msgarg_set_bool").toCPointer<CFunction<(Long, Int) -> Int>>()!!(arg, b)

fun alljoyn_msgarg_set_int16(arg: Long, n: Short): Int = proc(procs, 36, "MSAJApi.dll", "alljoyn_msgarg_set_int16").toCPointer<CFunction<(Long, Int) -> Int>>()!!(arg, n.toInt())

fun alljoyn_msgarg_set_uint16(arg: Long, q: UShort): Int = proc(procs, 37, "MSAJApi.dll", "alljoyn_msgarg_set_uint16").toCPointer<CFunction<(Long, Int) -> Int>>()!!(arg, q.toInt())

fun alljoyn_msgarg_set_int32(arg: Long, i: Int): Int = proc(procs, 38, "MSAJApi.dll", "alljoyn_msgarg_set_int32").toCPointer<CFunction<(Long, Int) -> Int>>()!!(arg, i)

fun alljoyn_msgarg_set_uint32(arg: Long, u: UInt): Int = proc(procs, 39, "MSAJApi.dll", "alljoyn_msgarg_set_uint32").toCPointer<CFunction<(Long, Int) -> Int>>()!!(arg, u.toInt())

fun alljoyn_msgarg_set_int64(arg: Long, x: Long): Int = proc(procs, 40, "MSAJApi.dll", "alljoyn_msgarg_set_int64").toCPointer<CFunction<(Long, Long) -> Int>>()!!(arg, x)

fun alljoyn_msgarg_set_uint64(arg: Long, t: ULong): Int = proc(procs, 41, "MSAJApi.dll", "alljoyn_msgarg_set_uint64").toCPointer<CFunction<(Long, Long) -> Int>>()!!(arg, t.toLong())

fun alljoyn_msgarg_set_double(arg: Long, d: Double): Int = proc(procs, 42, "MSAJApi.dll", "alljoyn_msgarg_set_double").toCPointer<CFunction<(Long, Double) -> Int>>()!!(arg, d)

fun alljoyn_msgarg_set_string(arg: Long, s: CPointer<*>?): Int = proc(procs, 43, "MSAJApi.dll", "alljoyn_msgarg_set_string").toCPointer<CFunction<(Long, Long) -> Int>>()!!(arg, address(s))

fun alljoyn_msgarg_set_string(arg: Long, s: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_set_string(arg, s?.getPointer(this)) }

fun alljoyn_msgarg_set_objectpath(arg: Long, o: CPointer<*>?): Int = proc(procs, 44, "MSAJApi.dll", "alljoyn_msgarg_set_objectpath").toCPointer<CFunction<(Long, Long) -> Int>>()!!(arg, address(o))

fun alljoyn_msgarg_set_objectpath(arg: Long, o: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_set_objectpath(arg, o?.getPointer(this)) }

fun alljoyn_msgarg_set_signature(arg: Long, g: CPointer<*>?): Int = proc(procs, 45, "MSAJApi.dll", "alljoyn_msgarg_set_signature").toCPointer<CFunction<(Long, Long) -> Int>>()!!(arg, address(g))

fun alljoyn_msgarg_set_signature(arg: Long, g: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_set_signature(arg, g?.getPointer(this)) }

fun alljoyn_msgarg_get_uint8(arg: Long, y: CPointer<*>?): Int = proc(procs, 46, "MSAJApi.dll", "alljoyn_msgarg_get_uint8").toCPointer<CFunction<(Long, Long) -> Int>>()!!(arg, address(y))

fun alljoyn_msgarg_get_uint8(arg: Long, y: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_get_uint8(arg, y?.getPointer(this)) }

fun alljoyn_msgarg_get_bool(arg: Long, b: CPointer<*>?): Int = proc(procs, 47, "MSAJApi.dll", "alljoyn_msgarg_get_bool").toCPointer<CFunction<(Long, Long) -> Int>>()!!(arg, address(b))

fun alljoyn_msgarg_get_bool(arg: Long, b: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_get_bool(arg, b?.getPointer(this)) }

fun alljoyn_msgarg_get_int16(arg: Long, n: CPointer<*>?): Int = proc(procs, 48, "MSAJApi.dll", "alljoyn_msgarg_get_int16").toCPointer<CFunction<(Long, Long) -> Int>>()!!(arg, address(n))

fun alljoyn_msgarg_get_int16(arg: Long, n: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_get_int16(arg, n?.getPointer(this)) }

fun alljoyn_msgarg_get_uint16(arg: Long, q: CPointer<*>?): Int = proc(procs, 49, "MSAJApi.dll", "alljoyn_msgarg_get_uint16").toCPointer<CFunction<(Long, Long) -> Int>>()!!(arg, address(q))

fun alljoyn_msgarg_get_uint16(arg: Long, q: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_get_uint16(arg, q?.getPointer(this)) }

fun alljoyn_msgarg_get_int32(arg: Long, i: CPointer<*>?): Int = proc(procs, 50, "MSAJApi.dll", "alljoyn_msgarg_get_int32").toCPointer<CFunction<(Long, Long) -> Int>>()!!(arg, address(i))

fun alljoyn_msgarg_get_int32(arg: Long, i: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_get_int32(arg, i?.getPointer(this)) }

fun alljoyn_msgarg_get_uint32(arg: Long, u: CPointer<*>?): Int = proc(procs, 51, "MSAJApi.dll", "alljoyn_msgarg_get_uint32").toCPointer<CFunction<(Long, Long) -> Int>>()!!(arg, address(u))

fun alljoyn_msgarg_get_uint32(arg: Long, u: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_get_uint32(arg, u?.getPointer(this)) }

fun alljoyn_msgarg_get_int64(arg: Long, x: CPointer<*>?): Int = proc(procs, 52, "MSAJApi.dll", "alljoyn_msgarg_get_int64").toCPointer<CFunction<(Long, Long) -> Int>>()!!(arg, address(x))

fun alljoyn_msgarg_get_int64(arg: Long, x: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_get_int64(arg, x?.getPointer(this)) }

fun alljoyn_msgarg_get_uint64(arg: Long, t: CPointer<*>?): Int = proc(procs, 53, "MSAJApi.dll", "alljoyn_msgarg_get_uint64").toCPointer<CFunction<(Long, Long) -> Int>>()!!(arg, address(t))

fun alljoyn_msgarg_get_uint64(arg: Long, t: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_get_uint64(arg, t?.getPointer(this)) }

fun alljoyn_msgarg_get_double(arg: Long, d: CPointer<*>?): Int = proc(procs, 54, "MSAJApi.dll", "alljoyn_msgarg_get_double").toCPointer<CFunction<(Long, Long) -> Int>>()!!(arg, address(d))

fun alljoyn_msgarg_get_double(arg: Long, d: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_get_double(arg, d?.getPointer(this)) }

fun alljoyn_msgarg_get_string(arg: Long, s: CPointer<*>?): Int = proc(procs, 55, "MSAJApi.dll", "alljoyn_msgarg_get_string").toCPointer<CFunction<(Long, Long) -> Int>>()!!(arg, address(s))

fun alljoyn_msgarg_get_string(arg: Long, s: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_get_string(arg, s?.getPointer(this)) }

fun alljoyn_msgarg_get_objectpath(arg: Long, o: CPointer<*>?): Int = proc(procs, 56, "MSAJApi.dll", "alljoyn_msgarg_get_objectpath").toCPointer<CFunction<(Long, Long) -> Int>>()!!(arg, address(o))

fun alljoyn_msgarg_get_objectpath(arg: Long, o: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_get_objectpath(arg, o?.getPointer(this)) }

fun alljoyn_msgarg_get_signature(arg: Long, g: CPointer<*>?): Int = proc(procs, 57, "MSAJApi.dll", "alljoyn_msgarg_get_signature").toCPointer<CFunction<(Long, Long) -> Int>>()!!(arg, address(g))

fun alljoyn_msgarg_get_signature(arg: Long, g: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_get_signature(arg, g?.getPointer(this)) }

fun alljoyn_msgarg_get_variant(arg: Long, v: Long): Int = proc(procs, 58, "MSAJApi.dll", "alljoyn_msgarg_get_variant").toCPointer<CFunction<(Long, Long) -> Int>>()!!(arg, v)

fun alljoyn_msgarg_set_uint8_array(arg: Long, length: ULong, ay: CPointer<*>?): Int = proc(procs, 59, "MSAJApi.dll", "alljoyn_msgarg_set_uint8_array").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(arg, length.toLong(), address(ay))

fun alljoyn_msgarg_set_uint8_array(arg: Long, length: ULong, ay: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_set_uint8_array(arg, length, ay?.getPointer(this)) }

fun alljoyn_msgarg_set_bool_array(arg: Long, length: ULong, ab: CPointer<*>?): Int = proc(procs, 60, "MSAJApi.dll", "alljoyn_msgarg_set_bool_array").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(arg, length.toLong(), address(ab))

fun alljoyn_msgarg_set_bool_array(arg: Long, length: ULong, ab: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_set_bool_array(arg, length, ab?.getPointer(this)) }

fun alljoyn_msgarg_set_int16_array(arg: Long, length: ULong, an: CPointer<*>?): Int = proc(procs, 61, "MSAJApi.dll", "alljoyn_msgarg_set_int16_array").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(arg, length.toLong(), address(an))

fun alljoyn_msgarg_set_int16_array(arg: Long, length: ULong, an: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_set_int16_array(arg, length, an?.getPointer(this)) }

fun alljoyn_msgarg_set_uint16_array(arg: Long, length: ULong, aq: CPointer<*>?): Int = proc(procs, 62, "MSAJApi.dll", "alljoyn_msgarg_set_uint16_array").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(arg, length.toLong(), address(aq))

fun alljoyn_msgarg_set_uint16_array(arg: Long, length: ULong, aq: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_set_uint16_array(arg, length, aq?.getPointer(this)) }

fun alljoyn_msgarg_set_int32_array(arg: Long, length: ULong, ai: CPointer<*>?): Int = proc(procs, 63, "MSAJApi.dll", "alljoyn_msgarg_set_int32_array").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(arg, length.toLong(), address(ai))

fun alljoyn_msgarg_set_int32_array(arg: Long, length: ULong, ai: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_set_int32_array(arg, length, ai?.getPointer(this)) }

fun alljoyn_msgarg_set_uint32_array(arg: Long, length: ULong, au: CPointer<*>?): Int = proc(procs, 64, "MSAJApi.dll", "alljoyn_msgarg_set_uint32_array").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(arg, length.toLong(), address(au))

fun alljoyn_msgarg_set_uint32_array(arg: Long, length: ULong, au: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_set_uint32_array(arg, length, au?.getPointer(this)) }

fun alljoyn_msgarg_set_int64_array(arg: Long, length: ULong, ax: CPointer<*>?): Int = proc(procs, 65, "MSAJApi.dll", "alljoyn_msgarg_set_int64_array").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(arg, length.toLong(), address(ax))

fun alljoyn_msgarg_set_int64_array(arg: Long, length: ULong, ax: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_set_int64_array(arg, length, ax?.getPointer(this)) }

fun alljoyn_msgarg_set_uint64_array(arg: Long, length: ULong, at: CPointer<*>?): Int = proc(procs, 66, "MSAJApi.dll", "alljoyn_msgarg_set_uint64_array").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(arg, length.toLong(), address(at))

fun alljoyn_msgarg_set_uint64_array(arg: Long, length: ULong, at: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_set_uint64_array(arg, length, at?.getPointer(this)) }

fun alljoyn_msgarg_set_double_array(arg: Long, length: ULong, ad: CPointer<*>?): Int = proc(procs, 67, "MSAJApi.dll", "alljoyn_msgarg_set_double_array").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(arg, length.toLong(), address(ad))

fun alljoyn_msgarg_set_double_array(arg: Long, length: ULong, ad: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_set_double_array(arg, length, ad?.getPointer(this)) }

fun alljoyn_msgarg_set_string_array(arg: Long, length: ULong, `as`: CPointer<*>?): Int = proc(procs, 68, "MSAJApi.dll", "alljoyn_msgarg_set_string_array").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(arg, length.toLong(), address(`as`))

fun alljoyn_msgarg_set_string_array(arg: Long, length: ULong, `as`: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_set_string_array(arg, length, `as`?.getPointer(this)) }

fun alljoyn_msgarg_set_objectpath_array(arg: Long, length: ULong, ao: CPointer<*>?): Int = proc(procs, 69, "MSAJApi.dll", "alljoyn_msgarg_set_objectpath_array").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(arg, length.toLong(), address(ao))

fun alljoyn_msgarg_set_objectpath_array(arg: Long, length: ULong, ao: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_set_objectpath_array(arg, length, ao?.getPointer(this)) }

fun alljoyn_msgarg_set_signature_array(arg: Long, length: ULong, ag: CPointer<*>?): Int = proc(procs, 70, "MSAJApi.dll", "alljoyn_msgarg_set_signature_array").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(arg, length.toLong(), address(ag))

fun alljoyn_msgarg_set_signature_array(arg: Long, length: ULong, ag: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_set_signature_array(arg, length, ag?.getPointer(this)) }

fun alljoyn_msgarg_get_uint8_array(arg: Long, length: CPointer<*>?, ay: CPointer<*>?): Int = proc(procs, 71, "MSAJApi.dll", "alljoyn_msgarg_get_uint8_array").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(arg, address(length), address(ay))

fun alljoyn_msgarg_get_uint8_array(arg: Long, length: CValuesRef<*>?, ay: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_get_uint8_array(arg, length?.getPointer(this), ay?.getPointer(this)) }

fun alljoyn_msgarg_get_bool_array(arg: Long, length: CPointer<*>?, ab: CPointer<*>?): Int = proc(procs, 72, "MSAJApi.dll", "alljoyn_msgarg_get_bool_array").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(arg, address(length), address(ab))

fun alljoyn_msgarg_get_bool_array(arg: Long, length: CValuesRef<*>?, ab: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_get_bool_array(arg, length?.getPointer(this), ab?.getPointer(this)) }

fun alljoyn_msgarg_get_int16_array(arg: Long, length: CPointer<*>?, an: CPointer<*>?): Int = proc(procs, 73, "MSAJApi.dll", "alljoyn_msgarg_get_int16_array").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(arg, address(length), address(an))

fun alljoyn_msgarg_get_int16_array(arg: Long, length: CValuesRef<*>?, an: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_get_int16_array(arg, length?.getPointer(this), an?.getPointer(this)) }

fun alljoyn_msgarg_get_uint16_array(arg: Long, length: CPointer<*>?, aq: CPointer<*>?): Int = proc(procs, 74, "MSAJApi.dll", "alljoyn_msgarg_get_uint16_array").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(arg, address(length), address(aq))

fun alljoyn_msgarg_get_uint16_array(arg: Long, length: CValuesRef<*>?, aq: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_get_uint16_array(arg, length?.getPointer(this), aq?.getPointer(this)) }

fun alljoyn_msgarg_get_int32_array(arg: Long, length: CPointer<*>?, ai: CPointer<*>?): Int = proc(procs, 75, "MSAJApi.dll", "alljoyn_msgarg_get_int32_array").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(arg, address(length), address(ai))

fun alljoyn_msgarg_get_int32_array(arg: Long, length: CValuesRef<*>?, ai: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_get_int32_array(arg, length?.getPointer(this), ai?.getPointer(this)) }

fun alljoyn_msgarg_get_uint32_array(arg: Long, length: CPointer<*>?, au: CPointer<*>?): Int = proc(procs, 76, "MSAJApi.dll", "alljoyn_msgarg_get_uint32_array").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(arg, address(length), address(au))

fun alljoyn_msgarg_get_uint32_array(arg: Long, length: CValuesRef<*>?, au: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_get_uint32_array(arg, length?.getPointer(this), au?.getPointer(this)) }

fun alljoyn_msgarg_get_int64_array(arg: Long, length: CPointer<*>?, ax: CPointer<*>?): Int = proc(procs, 77, "MSAJApi.dll", "alljoyn_msgarg_get_int64_array").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(arg, address(length), address(ax))

fun alljoyn_msgarg_get_int64_array(arg: Long, length: CValuesRef<*>?, ax: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_get_int64_array(arg, length?.getPointer(this), ax?.getPointer(this)) }

fun alljoyn_msgarg_get_uint64_array(arg: Long, length: CPointer<*>?, at: CPointer<*>?): Int = proc(procs, 78, "MSAJApi.dll", "alljoyn_msgarg_get_uint64_array").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(arg, address(length), address(at))

fun alljoyn_msgarg_get_uint64_array(arg: Long, length: CValuesRef<*>?, at: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_get_uint64_array(arg, length?.getPointer(this), at?.getPointer(this)) }

fun alljoyn_msgarg_get_double_array(arg: Long, length: CPointer<*>?, ad: CPointer<*>?): Int = proc(procs, 79, "MSAJApi.dll", "alljoyn_msgarg_get_double_array").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(arg, address(length), address(ad))

fun alljoyn_msgarg_get_double_array(arg: Long, length: CValuesRef<*>?, ad: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_get_double_array(arg, length?.getPointer(this), ad?.getPointer(this)) }

fun alljoyn_msgarg_get_variant_array(arg: Long, signature: CPointer<*>?, length: CPointer<*>?, av: CPointer<*>?): Int = proc(procs, 80, "MSAJApi.dll", "alljoyn_msgarg_get_variant_array").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(arg, address(signature), address(length), address(av))

fun alljoyn_msgarg_get_variant_array(arg: Long, signature: CValuesRef<*>?, length: CValuesRef<*>?, av: CValuesRef<*>?): Int = memScoped { alljoyn_msgarg_get_variant_array(arg, signature?.getPointer(this), length?.getPointer(this), av?.getPointer(this)) }

fun alljoyn_msgarg_get_array_numberofelements(arg: Long): ULong = proc(procs, 81, "MSAJApi.dll", "alljoyn_msgarg_get_array_numberofelements").toCPointer<CFunction<(Long) -> Long>>()!!(arg).toULong()

fun alljoyn_msgarg_get_array_element(arg: Long, index: ULong, element: CPointer<*>?): Unit = proc(procs, 82, "MSAJApi.dll", "alljoyn_msgarg_get_array_element").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(arg, index.toLong(), address(element))

fun alljoyn_msgarg_get_array_element(arg: Long, index: ULong, element: CValuesRef<*>?): Unit = memScoped { alljoyn_msgarg_get_array_element(arg, index, element?.getPointer(this)) }

fun alljoyn_msgarg_get_array_elementsignature(arg: Long, index: ULong): COpaquePointer? = proc(procs, 83, "MSAJApi.dll", "alljoyn_msgarg_get_array_elementsignature").toCPointer<CFunction<(Long, Long) -> Long>>()!!(arg, index.toLong()).toCPointer<COpaque>()

fun alljoyn_msgarg_getkey(arg: Long): Long = proc(procs, 84, "MSAJApi.dll", "alljoyn_msgarg_getkey").toCPointer<CFunction<(Long) -> Long>>()!!(arg)

fun alljoyn_msgarg_getvalue(arg: Long): Long = proc(procs, 85, "MSAJApi.dll", "alljoyn_msgarg_getvalue").toCPointer<CFunction<(Long) -> Long>>()!!(arg)

fun alljoyn_msgarg_setdictentry(arg: Long, key: Long, value0: Long): Int = proc(procs, 86, "MSAJApi.dll", "alljoyn_msgarg_setdictentry").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(arg, key, value0)

fun alljoyn_msgarg_setstruct(arg: Long, struct_members: Long, num_members: ULong): Int = proc(procs, 87, "MSAJApi.dll", "alljoyn_msgarg_setstruct").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(arg, struct_members, num_members.toLong())

fun alljoyn_msgarg_getnummembers(arg: Long): ULong = proc(procs, 88, "MSAJApi.dll", "alljoyn_msgarg_getnummembers").toCPointer<CFunction<(Long) -> Long>>()!!(arg).toULong()

fun alljoyn_msgarg_getmember(arg: Long, index: ULong): Long = proc(procs, 89, "MSAJApi.dll", "alljoyn_msgarg_getmember").toCPointer<CFunction<(Long, Long) -> Long>>()!!(arg, index.toLong())

fun alljoyn_aboutdata_create_empty(): Long = proc(procs, 90, "MSAJApi.dll", "alljoyn_aboutdata_create_empty").toCPointer<CFunction<() -> Long>>()!!()

fun alljoyn_aboutdata_create(defaultLanguage: CPointer<*>?): Long = proc(procs, 91, "MSAJApi.dll", "alljoyn_aboutdata_create").toCPointer<CFunction<(Long) -> Long>>()!!(address(defaultLanguage))

fun alljoyn_aboutdata_create(defaultLanguage: CValuesRef<*>?): Long = memScoped { alljoyn_aboutdata_create(defaultLanguage?.getPointer(this)) }

fun alljoyn_aboutdata_create_full(arg: Long, language: CPointer<*>?): Long = proc(procs, 92, "MSAJApi.dll", "alljoyn_aboutdata_create_full").toCPointer<CFunction<(Long, Long) -> Long>>()!!(arg, address(language))

fun alljoyn_aboutdata_create_full(arg: Long, language: CValuesRef<*>?): Long = memScoped { alljoyn_aboutdata_create_full(arg, language?.getPointer(this)) }

fun alljoyn_aboutdata_destroy(data: Long): Unit = proc(procs, 93, "MSAJApi.dll", "alljoyn_aboutdata_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(data)

fun alljoyn_aboutdata_createfromxml(data: Long, aboutDataXml: CPointer<*>?): Int = proc(procs, 94, "MSAJApi.dll", "alljoyn_aboutdata_createfromxml").toCPointer<CFunction<(Long, Long) -> Int>>()!!(data, address(aboutDataXml))

fun alljoyn_aboutdata_createfromxml(data: Long, aboutDataXml: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_createfromxml(data, aboutDataXml?.getPointer(this)) }

fun alljoyn_aboutdata_isvalid(data: Long, language: CPointer<*>?): UByte = proc(procs, 95, "MSAJApi.dll", "alljoyn_aboutdata_isvalid").toCPointer<CFunction<(Long, Long) -> Int>>()!!(data, address(language)).toUByte()

fun alljoyn_aboutdata_isvalid(data: Long, language: CValuesRef<*>?): UByte = memScoped { alljoyn_aboutdata_isvalid(data, language?.getPointer(this)) }

fun alljoyn_aboutdata_createfrommsgarg(data: Long, arg: Long, language: CPointer<*>?): Int = proc(procs, 96, "MSAJApi.dll", "alljoyn_aboutdata_createfrommsgarg").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(data, arg, address(language))

fun alljoyn_aboutdata_createfrommsgarg(data: Long, arg: Long, language: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_createfrommsgarg(data, arg, language?.getPointer(this)) }

fun alljoyn_aboutdata_setappid(data: Long, appId: CPointer<*>?, num: ULong): Int = proc(procs, 97, "MSAJApi.dll", "alljoyn_aboutdata_setappid").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(data, address(appId), num.toLong())

fun alljoyn_aboutdata_setappid(data: Long, appId: CValuesRef<*>?, num: ULong): Int = memScoped { alljoyn_aboutdata_setappid(data, appId?.getPointer(this), num) }

fun alljoyn_aboutdata_setappid_fromstring(data: Long, appId: CPointer<*>?): Int = proc(procs, 98, "MSAJApi.dll", "alljoyn_aboutdata_setappid_fromstring").toCPointer<CFunction<(Long, Long) -> Int>>()!!(data, address(appId))

fun alljoyn_aboutdata_setappid_fromstring(data: Long, appId: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_setappid_fromstring(data, appId?.getPointer(this)) }

fun alljoyn_aboutdata_getappid(data: Long, appId: CPointer<*>?, num: CPointer<*>?): Int = proc(procs, 99, "MSAJApi.dll", "alljoyn_aboutdata_getappid").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(data, address(appId), address(num))

fun alljoyn_aboutdata_getappid(data: Long, appId: CValuesRef<*>?, num: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_getappid(data, appId?.getPointer(this), num?.getPointer(this)) }

fun alljoyn_aboutdata_setdefaultlanguage(data: Long, defaultLanguage: CPointer<*>?): Int = proc(procs, 100, "MSAJApi.dll", "alljoyn_aboutdata_setdefaultlanguage").toCPointer<CFunction<(Long, Long) -> Int>>()!!(data, address(defaultLanguage))

fun alljoyn_aboutdata_setdefaultlanguage(data: Long, defaultLanguage: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_setdefaultlanguage(data, defaultLanguage?.getPointer(this)) }

fun alljoyn_aboutdata_getdefaultlanguage(data: Long, defaultLanguage: CPointer<*>?): Int = proc(procs, 101, "MSAJApi.dll", "alljoyn_aboutdata_getdefaultlanguage").toCPointer<CFunction<(Long, Long) -> Int>>()!!(data, address(defaultLanguage))

fun alljoyn_aboutdata_getdefaultlanguage(data: Long, defaultLanguage: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_getdefaultlanguage(data, defaultLanguage?.getPointer(this)) }

fun alljoyn_aboutdata_setdevicename(data: Long, deviceName: CPointer<*>?, language: CPointer<*>?): Int = proc(procs, 102, "MSAJApi.dll", "alljoyn_aboutdata_setdevicename").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(data, address(deviceName), address(language))

fun alljoyn_aboutdata_setdevicename(data: Long, deviceName: CValuesRef<*>?, language: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_setdevicename(data, deviceName?.getPointer(this), language?.getPointer(this)) }

fun alljoyn_aboutdata_getdevicename(data: Long, deviceName: CPointer<*>?, language: CPointer<*>?): Int = proc(procs, 103, "MSAJApi.dll", "alljoyn_aboutdata_getdevicename").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(data, address(deviceName), address(language))

fun alljoyn_aboutdata_getdevicename(data: Long, deviceName: CValuesRef<*>?, language: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_getdevicename(data, deviceName?.getPointer(this), language?.getPointer(this)) }

fun alljoyn_aboutdata_setdeviceid(data: Long, deviceId: CPointer<*>?): Int = proc(procs, 104, "MSAJApi.dll", "alljoyn_aboutdata_setdeviceid").toCPointer<CFunction<(Long, Long) -> Int>>()!!(data, address(deviceId))

fun alljoyn_aboutdata_setdeviceid(data: Long, deviceId: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_setdeviceid(data, deviceId?.getPointer(this)) }

fun alljoyn_aboutdata_getdeviceid(data: Long, deviceId: CPointer<*>?): Int = proc(procs, 105, "MSAJApi.dll", "alljoyn_aboutdata_getdeviceid").toCPointer<CFunction<(Long, Long) -> Int>>()!!(data, address(deviceId))

fun alljoyn_aboutdata_getdeviceid(data: Long, deviceId: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_getdeviceid(data, deviceId?.getPointer(this)) }

fun alljoyn_aboutdata_setappname(data: Long, appName: CPointer<*>?, language: CPointer<*>?): Int = proc(procs, 106, "MSAJApi.dll", "alljoyn_aboutdata_setappname").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(data, address(appName), address(language))

fun alljoyn_aboutdata_setappname(data: Long, appName: CValuesRef<*>?, language: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_setappname(data, appName?.getPointer(this), language?.getPointer(this)) }

fun alljoyn_aboutdata_getappname(data: Long, appName: CPointer<*>?, language: CPointer<*>?): Int = proc(procs, 107, "MSAJApi.dll", "alljoyn_aboutdata_getappname").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(data, address(appName), address(language))

fun alljoyn_aboutdata_getappname(data: Long, appName: CValuesRef<*>?, language: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_getappname(data, appName?.getPointer(this), language?.getPointer(this)) }

fun alljoyn_aboutdata_setmanufacturer(data: Long, manufacturer: CPointer<*>?, language: CPointer<*>?): Int = proc(procs, 108, "MSAJApi.dll", "alljoyn_aboutdata_setmanufacturer").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(data, address(manufacturer), address(language))

fun alljoyn_aboutdata_setmanufacturer(data: Long, manufacturer: CValuesRef<*>?, language: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_setmanufacturer(data, manufacturer?.getPointer(this), language?.getPointer(this)) }

fun alljoyn_aboutdata_getmanufacturer(data: Long, manufacturer: CPointer<*>?, language: CPointer<*>?): Int = proc(procs, 109, "MSAJApi.dll", "alljoyn_aboutdata_getmanufacturer").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(data, address(manufacturer), address(language))

fun alljoyn_aboutdata_getmanufacturer(data: Long, manufacturer: CValuesRef<*>?, language: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_getmanufacturer(data, manufacturer?.getPointer(this), language?.getPointer(this)) }

fun alljoyn_aboutdata_setmodelnumber(data: Long, modelNumber: CPointer<*>?): Int = proc(procs, 110, "MSAJApi.dll", "alljoyn_aboutdata_setmodelnumber").toCPointer<CFunction<(Long, Long) -> Int>>()!!(data, address(modelNumber))

fun alljoyn_aboutdata_setmodelnumber(data: Long, modelNumber: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_setmodelnumber(data, modelNumber?.getPointer(this)) }

fun alljoyn_aboutdata_getmodelnumber(data: Long, modelNumber: CPointer<*>?): Int = proc(procs, 111, "MSAJApi.dll", "alljoyn_aboutdata_getmodelnumber").toCPointer<CFunction<(Long, Long) -> Int>>()!!(data, address(modelNumber))

fun alljoyn_aboutdata_getmodelnumber(data: Long, modelNumber: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_getmodelnumber(data, modelNumber?.getPointer(this)) }

fun alljoyn_aboutdata_setsupportedlanguage(data: Long, language: CPointer<*>?): Int = proc(procs, 112, "MSAJApi.dll", "alljoyn_aboutdata_setsupportedlanguage").toCPointer<CFunction<(Long, Long) -> Int>>()!!(data, address(language))

fun alljoyn_aboutdata_setsupportedlanguage(data: Long, language: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_setsupportedlanguage(data, language?.getPointer(this)) }

fun alljoyn_aboutdata_getsupportedlanguages(data: Long, languageTags: CPointer<*>?, num: ULong): ULong = proc(procs, 113, "MSAJApi.dll", "alljoyn_aboutdata_getsupportedlanguages").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(data, address(languageTags), num.toLong()).toULong()

fun alljoyn_aboutdata_getsupportedlanguages(data: Long, languageTags: CValuesRef<*>?, num: ULong): ULong = memScoped { alljoyn_aboutdata_getsupportedlanguages(data, languageTags?.getPointer(this), num) }

fun alljoyn_aboutdata_setdescription(data: Long, description: CPointer<*>?, language: CPointer<*>?): Int = proc(procs, 114, "MSAJApi.dll", "alljoyn_aboutdata_setdescription").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(data, address(description), address(language))

fun alljoyn_aboutdata_setdescription(data: Long, description: CValuesRef<*>?, language: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_setdescription(data, description?.getPointer(this), language?.getPointer(this)) }

fun alljoyn_aboutdata_getdescription(data: Long, description: CPointer<*>?, language: CPointer<*>?): Int = proc(procs, 115, "MSAJApi.dll", "alljoyn_aboutdata_getdescription").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(data, address(description), address(language))

fun alljoyn_aboutdata_getdescription(data: Long, description: CValuesRef<*>?, language: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_getdescription(data, description?.getPointer(this), language?.getPointer(this)) }

fun alljoyn_aboutdata_setdateofmanufacture(data: Long, dateOfManufacture: CPointer<*>?): Int = proc(procs, 116, "MSAJApi.dll", "alljoyn_aboutdata_setdateofmanufacture").toCPointer<CFunction<(Long, Long) -> Int>>()!!(data, address(dateOfManufacture))

fun alljoyn_aboutdata_setdateofmanufacture(data: Long, dateOfManufacture: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_setdateofmanufacture(data, dateOfManufacture?.getPointer(this)) }

fun alljoyn_aboutdata_getdateofmanufacture(data: Long, dateOfManufacture: CPointer<*>?): Int = proc(procs, 117, "MSAJApi.dll", "alljoyn_aboutdata_getdateofmanufacture").toCPointer<CFunction<(Long, Long) -> Int>>()!!(data, address(dateOfManufacture))

fun alljoyn_aboutdata_getdateofmanufacture(data: Long, dateOfManufacture: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_getdateofmanufacture(data, dateOfManufacture?.getPointer(this)) }

fun alljoyn_aboutdata_setsoftwareversion(data: Long, softwareVersion: CPointer<*>?): Int = proc(procs, 118, "MSAJApi.dll", "alljoyn_aboutdata_setsoftwareversion").toCPointer<CFunction<(Long, Long) -> Int>>()!!(data, address(softwareVersion))

fun alljoyn_aboutdata_setsoftwareversion(data: Long, softwareVersion: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_setsoftwareversion(data, softwareVersion?.getPointer(this)) }

fun alljoyn_aboutdata_getsoftwareversion(data: Long, softwareVersion: CPointer<*>?): Int = proc(procs, 119, "MSAJApi.dll", "alljoyn_aboutdata_getsoftwareversion").toCPointer<CFunction<(Long, Long) -> Int>>()!!(data, address(softwareVersion))

fun alljoyn_aboutdata_getsoftwareversion(data: Long, softwareVersion: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_getsoftwareversion(data, softwareVersion?.getPointer(this)) }

fun alljoyn_aboutdata_getajsoftwareversion(data: Long, ajSoftwareVersion: CPointer<*>?): Int = proc(procs, 120, "MSAJApi.dll", "alljoyn_aboutdata_getajsoftwareversion").toCPointer<CFunction<(Long, Long) -> Int>>()!!(data, address(ajSoftwareVersion))

fun alljoyn_aboutdata_getajsoftwareversion(data: Long, ajSoftwareVersion: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_getajsoftwareversion(data, ajSoftwareVersion?.getPointer(this)) }

fun alljoyn_aboutdata_sethardwareversion(data: Long, hardwareVersion: CPointer<*>?): Int = proc(procs, 121, "MSAJApi.dll", "alljoyn_aboutdata_sethardwareversion").toCPointer<CFunction<(Long, Long) -> Int>>()!!(data, address(hardwareVersion))

fun alljoyn_aboutdata_sethardwareversion(data: Long, hardwareVersion: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_sethardwareversion(data, hardwareVersion?.getPointer(this)) }

fun alljoyn_aboutdata_gethardwareversion(data: Long, hardwareVersion: CPointer<*>?): Int = proc(procs, 122, "MSAJApi.dll", "alljoyn_aboutdata_gethardwareversion").toCPointer<CFunction<(Long, Long) -> Int>>()!!(data, address(hardwareVersion))

fun alljoyn_aboutdata_gethardwareversion(data: Long, hardwareVersion: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_gethardwareversion(data, hardwareVersion?.getPointer(this)) }

fun alljoyn_aboutdata_setsupporturl(data: Long, supportUrl: CPointer<*>?): Int = proc(procs, 123, "MSAJApi.dll", "alljoyn_aboutdata_setsupporturl").toCPointer<CFunction<(Long, Long) -> Int>>()!!(data, address(supportUrl))

fun alljoyn_aboutdata_setsupporturl(data: Long, supportUrl: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_setsupporturl(data, supportUrl?.getPointer(this)) }

fun alljoyn_aboutdata_getsupporturl(data: Long, supportUrl: CPointer<*>?): Int = proc(procs, 124, "MSAJApi.dll", "alljoyn_aboutdata_getsupporturl").toCPointer<CFunction<(Long, Long) -> Int>>()!!(data, address(supportUrl))

fun alljoyn_aboutdata_getsupporturl(data: Long, supportUrl: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_getsupporturl(data, supportUrl?.getPointer(this)) }

fun alljoyn_aboutdata_setfield(data: Long, name: CPointer<*>?, value0: Long, language: CPointer<*>?): Int = proc(procs, 125, "MSAJApi.dll", "alljoyn_aboutdata_setfield").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(data, address(name), value0, address(language))

fun alljoyn_aboutdata_setfield(data: Long, name: CValuesRef<*>?, value0: Long, language: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_setfield(data, name?.getPointer(this), value0, language?.getPointer(this)) }

fun alljoyn_aboutdata_getfield(data: Long, name: CPointer<*>?, value0: CPointer<*>?, language: CPointer<*>?): Int = proc(procs, 126, "MSAJApi.dll", "alljoyn_aboutdata_getfield").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(data, address(name), address(value0), address(language))

fun alljoyn_aboutdata_getfield(data: Long, name: CValuesRef<*>?, value0: CValuesRef<*>?, language: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_getfield(data, name?.getPointer(this), value0?.getPointer(this), language?.getPointer(this)) }

fun alljoyn_aboutdata_getfields(data: Long, fields: CPointer<*>?, num_fields: ULong): ULong = proc(procs, 127, "MSAJApi.dll", "alljoyn_aboutdata_getfields").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(data, address(fields), num_fields.toLong()).toULong()

fun alljoyn_aboutdata_getfields(data: Long, fields: CValuesRef<*>?, num_fields: ULong): ULong = memScoped { alljoyn_aboutdata_getfields(data, fields?.getPointer(this), num_fields) }

fun alljoyn_aboutdata_getaboutdata(data: Long, msgArg: Long, language: CPointer<*>?): Int = proc(procs, 128, "MSAJApi.dll", "alljoyn_aboutdata_getaboutdata").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(data, msgArg, address(language))

fun alljoyn_aboutdata_getaboutdata(data: Long, msgArg: Long, language: CValuesRef<*>?): Int = memScoped { alljoyn_aboutdata_getaboutdata(data, msgArg, language?.getPointer(this)) }

fun alljoyn_aboutdata_getannouncedaboutdata(data: Long, msgArg: Long): Int = proc(procs, 129, "MSAJApi.dll", "alljoyn_aboutdata_getannouncedaboutdata").toCPointer<CFunction<(Long, Long) -> Int>>()!!(data, msgArg)

fun alljoyn_aboutdata_isfieldrequired(data: Long, fieldName: CPointer<*>?): UByte = proc(procs, 130, "MSAJApi.dll", "alljoyn_aboutdata_isfieldrequired").toCPointer<CFunction<(Long, Long) -> Int>>()!!(data, address(fieldName)).toUByte()

fun alljoyn_aboutdata_isfieldrequired(data: Long, fieldName: CValuesRef<*>?): UByte = memScoped { alljoyn_aboutdata_isfieldrequired(data, fieldName?.getPointer(this)) }

fun alljoyn_aboutdata_isfieldannounced(data: Long, fieldName: CPointer<*>?): UByte = proc(procs, 131, "MSAJApi.dll", "alljoyn_aboutdata_isfieldannounced").toCPointer<CFunction<(Long, Long) -> Int>>()!!(data, address(fieldName)).toUByte()

fun alljoyn_aboutdata_isfieldannounced(data: Long, fieldName: CValuesRef<*>?): UByte = memScoped { alljoyn_aboutdata_isfieldannounced(data, fieldName?.getPointer(this)) }

fun alljoyn_aboutdata_isfieldlocalized(data: Long, fieldName: CPointer<*>?): UByte = proc(procs, 132, "MSAJApi.dll", "alljoyn_aboutdata_isfieldlocalized").toCPointer<CFunction<(Long, Long) -> Int>>()!!(data, address(fieldName)).toUByte()

fun alljoyn_aboutdata_isfieldlocalized(data: Long, fieldName: CValuesRef<*>?): UByte = memScoped { alljoyn_aboutdata_isfieldlocalized(data, fieldName?.getPointer(this)) }

fun alljoyn_aboutdata_getfieldsignature(data: Long, fieldName: CPointer<*>?): COpaquePointer? = proc(procs, 133, "MSAJApi.dll", "alljoyn_aboutdata_getfieldsignature").toCPointer<CFunction<(Long, Long) -> Long>>()!!(data, address(fieldName)).toCPointer<COpaque>()

fun alljoyn_aboutdata_getfieldsignature(data: Long, fieldName: CValuesRef<*>?): COpaquePointer? = memScoped { alljoyn_aboutdata_getfieldsignature(data, fieldName?.getPointer(this)) }

fun alljoyn_abouticon_create(): Long = proc(procs, 134, "MSAJApi.dll", "alljoyn_abouticon_create").toCPointer<CFunction<() -> Long>>()!!()

fun alljoyn_abouticon_destroy(icon: Long): Unit = proc(procs, 135, "MSAJApi.dll", "alljoyn_abouticon_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(icon)

fun alljoyn_abouticon_getcontent(icon: Long, data: CPointer<*>?, size: CPointer<*>?): Unit = proc(procs, 136, "MSAJApi.dll", "alljoyn_abouticon_getcontent").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(icon, address(data), address(size))

fun alljoyn_abouticon_getcontent(icon: Long, data: CValuesRef<*>?, size: CValuesRef<*>?): Unit = memScoped { alljoyn_abouticon_getcontent(icon, data?.getPointer(this), size?.getPointer(this)) }

fun alljoyn_abouticon_setcontent(icon: Long, type: CPointer<*>?, data: CPointer<*>?, csize: ULong, ownsData: UByte): Int = proc(procs, 137, "MSAJApi.dll", "alljoyn_abouticon_setcontent").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(icon, address(type), address(data), csize.toLong(), ownsData.toInt())

fun alljoyn_abouticon_setcontent(icon: Long, type: CValuesRef<*>?, data: CValuesRef<*>?, csize: ULong, ownsData: UByte): Int = memScoped { alljoyn_abouticon_setcontent(icon, type?.getPointer(this), data?.getPointer(this), csize, ownsData) }

fun alljoyn_abouticon_geturl(icon: Long, type: CPointer<*>?, url: CPointer<*>?): Unit = proc(procs, 138, "MSAJApi.dll", "alljoyn_abouticon_geturl").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(icon, address(type), address(url))

fun alljoyn_abouticon_geturl(icon: Long, type: CValuesRef<*>?, url: CValuesRef<*>?): Unit = memScoped { alljoyn_abouticon_geturl(icon, type?.getPointer(this), url?.getPointer(this)) }

fun alljoyn_abouticon_seturl(icon: Long, type: CPointer<*>?, url: CPointer<*>?): Int = proc(procs, 139, "MSAJApi.dll", "alljoyn_abouticon_seturl").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(icon, address(type), address(url))

fun alljoyn_abouticon_seturl(icon: Long, type: CValuesRef<*>?, url: CValuesRef<*>?): Int = memScoped { alljoyn_abouticon_seturl(icon, type?.getPointer(this), url?.getPointer(this)) }

fun alljoyn_abouticon_clear(icon: Long): Unit = proc(procs, 140, "MSAJApi.dll", "alljoyn_abouticon_clear").toCPointer<CFunction<(Long) -> Unit>>()!!(icon)

fun alljoyn_abouticon_setcontent_frommsgarg(icon: Long, arg: Long): Int = proc(procs, 141, "MSAJApi.dll", "alljoyn_abouticon_setcontent_frommsgarg").toCPointer<CFunction<(Long, Long) -> Int>>()!!(icon, arg)

fun alljoyn_permissionconfigurator_getdefaultclaimcapabilities(): UShort = proc(procs, 142, "MSAJApi.dll", "alljoyn_permissionconfigurator_getdefaultclaimcapabilities").toCPointer<CFunction<() -> Int>>()!!().toUShort()

fun alljoyn_permissionconfigurator_getapplicationstate(configurator: Long, state: CPointer<*>?): Int = proc(procs, 143, "MSAJApi.dll", "alljoyn_permissionconfigurator_getapplicationstate").toCPointer<CFunction<(Long, Long) -> Int>>()!!(configurator, address(state))

fun alljoyn_permissionconfigurator_getapplicationstate(configurator: Long, state: CValuesRef<*>?): Int = memScoped { alljoyn_permissionconfigurator_getapplicationstate(configurator, state?.getPointer(this)) }

fun alljoyn_permissionconfigurator_setapplicationstate(configurator: Long, state: Int): Int = proc(procs, 144, "MSAJApi.dll", "alljoyn_permissionconfigurator_setapplicationstate").toCPointer<CFunction<(Long, Int) -> Int>>()!!(configurator, state)

fun alljoyn_permissionconfigurator_getpublickey(configurator: Long, publicKey: CPointer<*>?): Int = proc(procs, 145, "MSAJApi.dll", "alljoyn_permissionconfigurator_getpublickey").toCPointer<CFunction<(Long, Long) -> Int>>()!!(configurator, address(publicKey))

fun alljoyn_permissionconfigurator_getpublickey(configurator: Long, publicKey: CValuesRef<*>?): Int = memScoped { alljoyn_permissionconfigurator_getpublickey(configurator, publicKey?.getPointer(this)) }

fun alljoyn_permissionconfigurator_publickey_destroy(publicKey: CPointer<*>?): Unit = proc(procs, 146, "MSAJApi.dll", "alljoyn_permissionconfigurator_publickey_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(address(publicKey))

fun alljoyn_permissionconfigurator_publickey_destroy(publicKey: CValuesRef<*>?): Unit = memScoped { alljoyn_permissionconfigurator_publickey_destroy(publicKey?.getPointer(this)) }

fun alljoyn_permissionconfigurator_getmanifesttemplate(configurator: Long, manifestTemplateXml: CPointer<*>?): Int = proc(procs, 147, "MSAJApi.dll", "alljoyn_permissionconfigurator_getmanifesttemplate").toCPointer<CFunction<(Long, Long) -> Int>>()!!(configurator, address(manifestTemplateXml))

fun alljoyn_permissionconfigurator_getmanifesttemplate(configurator: Long, manifestTemplateXml: CValuesRef<*>?): Int = memScoped { alljoyn_permissionconfigurator_getmanifesttemplate(configurator, manifestTemplateXml?.getPointer(this)) }

fun alljoyn_permissionconfigurator_manifesttemplate_destroy(manifestTemplateXml: CPointer<*>?): Unit = proc(procs, 148, "MSAJApi.dll", "alljoyn_permissionconfigurator_manifesttemplate_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(address(manifestTemplateXml))

fun alljoyn_permissionconfigurator_manifesttemplate_destroy(manifestTemplateXml: CValuesRef<*>?): Unit = memScoped { alljoyn_permissionconfigurator_manifesttemplate_destroy(manifestTemplateXml?.getPointer(this)) }

fun alljoyn_permissionconfigurator_setmanifesttemplatefromxml(configurator: Long, manifestTemplateXml: CPointer<*>?): Int = proc(procs, 149, "MSAJApi.dll", "alljoyn_permissionconfigurator_setmanifesttemplatefromxml").toCPointer<CFunction<(Long, Long) -> Int>>()!!(configurator, address(manifestTemplateXml))

fun alljoyn_permissionconfigurator_setmanifesttemplatefromxml(configurator: Long, manifestTemplateXml: CValuesRef<*>?): Int = memScoped { alljoyn_permissionconfigurator_setmanifesttemplatefromxml(configurator, manifestTemplateXml?.getPointer(this)) }

fun alljoyn_permissionconfigurator_getclaimcapabilities(configurator: Long, claimCapabilities: CPointer<*>?): Int = proc(procs, 150, "MSAJApi.dll", "alljoyn_permissionconfigurator_getclaimcapabilities").toCPointer<CFunction<(Long, Long) -> Int>>()!!(configurator, address(claimCapabilities))

fun alljoyn_permissionconfigurator_getclaimcapabilities(configurator: Long, claimCapabilities: CValuesRef<*>?): Int = memScoped { alljoyn_permissionconfigurator_getclaimcapabilities(configurator, claimCapabilities?.getPointer(this)) }

fun alljoyn_permissionconfigurator_setclaimcapabilities(configurator: Long, claimCapabilities: UShort): Int = proc(procs, 151, "MSAJApi.dll", "alljoyn_permissionconfigurator_setclaimcapabilities").toCPointer<CFunction<(Long, Int) -> Int>>()!!(configurator, claimCapabilities.toInt())

fun alljoyn_permissionconfigurator_getclaimcapabilitiesadditionalinfo(configurator: Long, additionalInfo: CPointer<*>?): Int = proc(procs, 152, "MSAJApi.dll", "alljoyn_permissionconfigurator_getclaimcapabilitiesadditionalinfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(configurator, address(additionalInfo))

fun alljoyn_permissionconfigurator_getclaimcapabilitiesadditionalinfo(configurator: Long, additionalInfo: CValuesRef<*>?): Int = memScoped { alljoyn_permissionconfigurator_getclaimcapabilitiesadditionalinfo(configurator, additionalInfo?.getPointer(this)) }

fun alljoyn_permissionconfigurator_setclaimcapabilitiesadditionalinfo(configurator: Long, additionalInfo: UShort): Int = proc(procs, 153, "MSAJApi.dll", "alljoyn_permissionconfigurator_setclaimcapabilitiesadditionalinfo").toCPointer<CFunction<(Long, Int) -> Int>>()!!(configurator, additionalInfo.toInt())

fun alljoyn_permissionconfigurator_reset(configurator: Long): Int = proc(procs, 154, "MSAJApi.dll", "alljoyn_permissionconfigurator_reset").toCPointer<CFunction<(Long) -> Int>>()!!(configurator)

fun alljoyn_permissionconfigurator_claim(configurator: Long, caKey: CPointer<*>?, identityCertificateChain: CPointer<*>?, groupId: CPointer<*>?, groupSize: ULong, groupAuthority: CPointer<*>?, manifestsXmls: CPointer<*>?, manifestsCount: ULong): Int = proc(procs, 155, "MSAJApi.dll", "alljoyn_permissionconfigurator_claim").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(configurator, address(caKey), address(identityCertificateChain), address(groupId), groupSize.toLong(), address(groupAuthority), address(manifestsXmls), manifestsCount.toLong())

fun alljoyn_permissionconfigurator_claim(configurator: Long, caKey: CValuesRef<*>?, identityCertificateChain: CValuesRef<*>?, groupId: CValuesRef<*>?, groupSize: ULong, groupAuthority: CValuesRef<*>?, manifestsXmls: CValuesRef<*>?, manifestsCount: ULong): Int = memScoped { alljoyn_permissionconfigurator_claim(configurator, caKey?.getPointer(this), identityCertificateChain?.getPointer(this), groupId?.getPointer(this), groupSize, groupAuthority?.getPointer(this), manifestsXmls?.getPointer(this), manifestsCount) }

fun alljoyn_permissionconfigurator_updateidentity(configurator: Long, identityCertificateChain: CPointer<*>?, manifestsXmls: CPointer<*>?, manifestsCount: ULong): Int = proc(procs, 156, "MSAJApi.dll", "alljoyn_permissionconfigurator_updateidentity").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(configurator, address(identityCertificateChain), address(manifestsXmls), manifestsCount.toLong())

fun alljoyn_permissionconfigurator_updateidentity(configurator: Long, identityCertificateChain: CValuesRef<*>?, manifestsXmls: CValuesRef<*>?, manifestsCount: ULong): Int = memScoped { alljoyn_permissionconfigurator_updateidentity(configurator, identityCertificateChain?.getPointer(this), manifestsXmls?.getPointer(this), manifestsCount) }

fun alljoyn_permissionconfigurator_getidentity(configurator: Long, identityCertificateChain: CPointer<*>?): Int = proc(procs, 157, "MSAJApi.dll", "alljoyn_permissionconfigurator_getidentity").toCPointer<CFunction<(Long, Long) -> Int>>()!!(configurator, address(identityCertificateChain))

fun alljoyn_permissionconfigurator_getidentity(configurator: Long, identityCertificateChain: CValuesRef<*>?): Int = memScoped { alljoyn_permissionconfigurator_getidentity(configurator, identityCertificateChain?.getPointer(this)) }

fun alljoyn_permissionconfigurator_certificatechain_destroy(certificateChain: CPointer<*>?): Unit = proc(procs, 158, "MSAJApi.dll", "alljoyn_permissionconfigurator_certificatechain_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(address(certificateChain))

fun alljoyn_permissionconfigurator_certificatechain_destroy(certificateChain: CValuesRef<*>?): Unit = memScoped { alljoyn_permissionconfigurator_certificatechain_destroy(certificateChain?.getPointer(this)) }

fun alljoyn_permissionconfigurator_getmanifests(configurator: Long, manifestArray: CPointer<*>?): Int = proc(procs, 159, "MSAJApi.dll", "alljoyn_permissionconfigurator_getmanifests").toCPointer<CFunction<(Long, Long) -> Int>>()!!(configurator, address(manifestArray))

fun alljoyn_permissionconfigurator_getmanifests(configurator: Long, manifestArray: CValuesRef<*>?): Int = memScoped { alljoyn_permissionconfigurator_getmanifests(configurator, manifestArray?.getPointer(this)) }

fun alljoyn_permissionconfigurator_manifestarray_cleanup(manifestArray: CPointer<*>?): Unit = proc(procs, 160, "MSAJApi.dll", "alljoyn_permissionconfigurator_manifestarray_cleanup").toCPointer<CFunction<(Long) -> Unit>>()!!(address(manifestArray))

fun alljoyn_permissionconfigurator_manifestarray_cleanup(manifestArray: CValuesRef<*>?): Unit = memScoped { alljoyn_permissionconfigurator_manifestarray_cleanup(manifestArray?.getPointer(this)) }

fun alljoyn_permissionconfigurator_installmanifests(configurator: Long, manifestsXmls: CPointer<*>?, manifestsCount: ULong, append: Int): Int = proc(procs, 161, "MSAJApi.dll", "alljoyn_permissionconfigurator_installmanifests").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(configurator, address(manifestsXmls), manifestsCount.toLong(), append)

fun alljoyn_permissionconfigurator_installmanifests(configurator: Long, manifestsXmls: CValuesRef<*>?, manifestsCount: ULong, append: Int): Int = memScoped { alljoyn_permissionconfigurator_installmanifests(configurator, manifestsXmls?.getPointer(this), manifestsCount, append) }

fun alljoyn_permissionconfigurator_getidentitycertificateid(configurator: Long, certificateId: CPointer<*>?): Int = proc(procs, 162, "MSAJApi.dll", "alljoyn_permissionconfigurator_getidentitycertificateid").toCPointer<CFunction<(Long, Long) -> Int>>()!!(configurator, address(certificateId))

fun alljoyn_permissionconfigurator_getidentitycertificateid(configurator: Long, certificateId: CValuesRef<*>?): Int = memScoped { alljoyn_permissionconfigurator_getidentitycertificateid(configurator, certificateId?.getPointer(this)) }

fun alljoyn_permissionconfigurator_certificateid_cleanup(certificateId: CPointer<*>?): Unit = proc(procs, 163, "MSAJApi.dll", "alljoyn_permissionconfigurator_certificateid_cleanup").toCPointer<CFunction<(Long) -> Unit>>()!!(address(certificateId))

fun alljoyn_permissionconfigurator_certificateid_cleanup(certificateId: CValuesRef<*>?): Unit = memScoped { alljoyn_permissionconfigurator_certificateid_cleanup(certificateId?.getPointer(this)) }

fun alljoyn_permissionconfigurator_updatepolicy(configurator: Long, policyXml: CPointer<*>?): Int = proc(procs, 164, "MSAJApi.dll", "alljoyn_permissionconfigurator_updatepolicy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(configurator, address(policyXml))

fun alljoyn_permissionconfigurator_updatepolicy(configurator: Long, policyXml: CValuesRef<*>?): Int = memScoped { alljoyn_permissionconfigurator_updatepolicy(configurator, policyXml?.getPointer(this)) }

fun alljoyn_permissionconfigurator_getpolicy(configurator: Long, policyXml: CPointer<*>?): Int = proc(procs, 165, "MSAJApi.dll", "alljoyn_permissionconfigurator_getpolicy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(configurator, address(policyXml))

fun alljoyn_permissionconfigurator_getpolicy(configurator: Long, policyXml: CValuesRef<*>?): Int = memScoped { alljoyn_permissionconfigurator_getpolicy(configurator, policyXml?.getPointer(this)) }

fun alljoyn_permissionconfigurator_getdefaultpolicy(configurator: Long, policyXml: CPointer<*>?): Int = proc(procs, 166, "MSAJApi.dll", "alljoyn_permissionconfigurator_getdefaultpolicy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(configurator, address(policyXml))

fun alljoyn_permissionconfigurator_getdefaultpolicy(configurator: Long, policyXml: CValuesRef<*>?): Int = memScoped { alljoyn_permissionconfigurator_getdefaultpolicy(configurator, policyXml?.getPointer(this)) }

fun alljoyn_permissionconfigurator_policy_destroy(policyXml: CPointer<*>?): Unit = proc(procs, 167, "MSAJApi.dll", "alljoyn_permissionconfigurator_policy_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(address(policyXml))

fun alljoyn_permissionconfigurator_policy_destroy(policyXml: CValuesRef<*>?): Unit = memScoped { alljoyn_permissionconfigurator_policy_destroy(policyXml?.getPointer(this)) }

fun alljoyn_permissionconfigurator_resetpolicy(configurator: Long): Int = proc(procs, 168, "MSAJApi.dll", "alljoyn_permissionconfigurator_resetpolicy").toCPointer<CFunction<(Long) -> Int>>()!!(configurator)

fun alljoyn_permissionconfigurator_getmembershipsummaries(configurator: Long, certificateIds: CPointer<*>?): Int = proc(procs, 169, "MSAJApi.dll", "alljoyn_permissionconfigurator_getmembershipsummaries").toCPointer<CFunction<(Long, Long) -> Int>>()!!(configurator, address(certificateIds))

fun alljoyn_permissionconfigurator_getmembershipsummaries(configurator: Long, certificateIds: CValuesRef<*>?): Int = memScoped { alljoyn_permissionconfigurator_getmembershipsummaries(configurator, certificateIds?.getPointer(this)) }

fun alljoyn_permissionconfigurator_certificateidarray_cleanup(certificateIdArray: CPointer<*>?): Unit = proc(procs, 170, "MSAJApi.dll", "alljoyn_permissionconfigurator_certificateidarray_cleanup").toCPointer<CFunction<(Long) -> Unit>>()!!(address(certificateIdArray))

fun alljoyn_permissionconfigurator_certificateidarray_cleanup(certificateIdArray: CValuesRef<*>?): Unit = memScoped { alljoyn_permissionconfigurator_certificateidarray_cleanup(certificateIdArray?.getPointer(this)) }

fun alljoyn_permissionconfigurator_installmembership(configurator: Long, membershipCertificateChain: CPointer<*>?): Int = proc(procs, 171, "MSAJApi.dll", "alljoyn_permissionconfigurator_installmembership").toCPointer<CFunction<(Long, Long) -> Int>>()!!(configurator, address(membershipCertificateChain))

fun alljoyn_permissionconfigurator_installmembership(configurator: Long, membershipCertificateChain: CValuesRef<*>?): Int = memScoped { alljoyn_permissionconfigurator_installmembership(configurator, membershipCertificateChain?.getPointer(this)) }

fun alljoyn_permissionconfigurator_removemembership(configurator: Long, serial: CPointer<*>?, serialLen: ULong, issuerPublicKey: CPointer<*>?, issuerAki: CPointer<*>?, issuerAkiLen: ULong): Int = proc(procs, 172, "MSAJApi.dll", "alljoyn_permissionconfigurator_removemembership").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(configurator, address(serial), serialLen.toLong(), address(issuerPublicKey), address(issuerAki), issuerAkiLen.toLong())

fun alljoyn_permissionconfigurator_removemembership(configurator: Long, serial: CValuesRef<*>?, serialLen: ULong, issuerPublicKey: CValuesRef<*>?, issuerAki: CValuesRef<*>?, issuerAkiLen: ULong): Int = memScoped { alljoyn_permissionconfigurator_removemembership(configurator, serial?.getPointer(this), serialLen, issuerPublicKey?.getPointer(this), issuerAki?.getPointer(this), issuerAkiLen) }

fun alljoyn_permissionconfigurator_startmanagement(configurator: Long): Int = proc(procs, 173, "MSAJApi.dll", "alljoyn_permissionconfigurator_startmanagement").toCPointer<CFunction<(Long) -> Int>>()!!(configurator)

fun alljoyn_permissionconfigurator_endmanagement(configurator: Long): Int = proc(procs, 174, "MSAJApi.dll", "alljoyn_permissionconfigurator_endmanagement").toCPointer<CFunction<(Long) -> Int>>()!!(configurator)

fun alljoyn_applicationstatelistener_create(callbacks: CPointer<*>?, context: CPointer<*>?): Long = proc(procs, 175, "MSAJApi.dll", "alljoyn_applicationstatelistener_create").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(callbacks), address(context))

fun alljoyn_applicationstatelistener_create(callbacks: CValuesRef<*>?, context: CValuesRef<*>?): Long = memScoped { alljoyn_applicationstatelistener_create(callbacks?.getPointer(this), context?.getPointer(this)) }

fun alljoyn_applicationstatelistener_destroy(listener: Long): Unit = proc(procs, 176, "MSAJApi.dll", "alljoyn_applicationstatelistener_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(listener)

fun alljoyn_keystorelistener_create(callbacks: CPointer<*>?, context: CPointer<*>?): Long = proc(procs, 177, "MSAJApi.dll", "alljoyn_keystorelistener_create").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(callbacks), address(context))

fun alljoyn_keystorelistener_create(callbacks: CValuesRef<*>?, context: CValuesRef<*>?): Long = memScoped { alljoyn_keystorelistener_create(callbacks?.getPointer(this), context?.getPointer(this)) }

fun alljoyn_keystorelistener_with_synchronization_create(callbacks: CPointer<*>?, context: CPointer<*>?): Long = proc(procs, 178, "MSAJApi.dll", "alljoyn_keystorelistener_with_synchronization_create").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(callbacks), address(context))

fun alljoyn_keystorelistener_with_synchronization_create(callbacks: CValuesRef<*>?, context: CValuesRef<*>?): Long = memScoped { alljoyn_keystorelistener_with_synchronization_create(callbacks?.getPointer(this), context?.getPointer(this)) }

fun alljoyn_keystorelistener_destroy(listener: Long): Unit = proc(procs, 179, "MSAJApi.dll", "alljoyn_keystorelistener_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(listener)

fun alljoyn_keystorelistener_putkeys(listener: Long, keyStore: Long, source: CPointer<*>?, password: CPointer<*>?): Int = proc(procs, 180, "MSAJApi.dll", "alljoyn_keystorelistener_putkeys").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(listener, keyStore, address(source), address(password))

fun alljoyn_keystorelistener_putkeys(listener: Long, keyStore: Long, source: CValuesRef<*>?, password: CValuesRef<*>?): Int = memScoped { alljoyn_keystorelistener_putkeys(listener, keyStore, source?.getPointer(this), password?.getPointer(this)) }

fun alljoyn_keystorelistener_getkeys(listener: Long, keyStore: Long, sink: CPointer<*>?, sink_sz: CPointer<*>?): Int = proc(procs, 181, "MSAJApi.dll", "alljoyn_keystorelistener_getkeys").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(listener, keyStore, address(sink), address(sink_sz))

fun alljoyn_keystorelistener_getkeys(listener: Long, keyStore: Long, sink: CValuesRef<*>?, sink_sz: CValuesRef<*>?): Int = memScoped { alljoyn_keystorelistener_getkeys(listener, keyStore, sink?.getPointer(this), sink_sz?.getPointer(this)) }

fun alljoyn_sessionopts_create(traffic: UByte, isMultipoint: Int, proximity: UByte, transports: UShort): Long = proc(procs, 182, "MSAJApi.dll", "alljoyn_sessionopts_create").toCPointer<CFunction<(Int, Int, Int, Int) -> Long>>()!!(traffic.toInt(), isMultipoint, proximity.toInt(), transports.toInt())

fun alljoyn_sessionopts_destroy(opts: Long): Unit = proc(procs, 183, "MSAJApi.dll", "alljoyn_sessionopts_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(opts)

fun alljoyn_sessionopts_get_traffic(opts: Long): UByte = proc(procs, 184, "MSAJApi.dll", "alljoyn_sessionopts_get_traffic").toCPointer<CFunction<(Long) -> Int>>()!!(opts).toUByte()

fun alljoyn_sessionopts_set_traffic(opts: Long, traffic: UByte): Unit = proc(procs, 185, "MSAJApi.dll", "alljoyn_sessionopts_set_traffic").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(opts, traffic.toInt())

fun alljoyn_sessionopts_get_multipoint(opts: Long): Int = proc(procs, 186, "MSAJApi.dll", "alljoyn_sessionopts_get_multipoint").toCPointer<CFunction<(Long) -> Int>>()!!(opts)

fun alljoyn_sessionopts_set_multipoint(opts: Long, isMultipoint: Int): Unit = proc(procs, 187, "MSAJApi.dll", "alljoyn_sessionopts_set_multipoint").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(opts, isMultipoint)

fun alljoyn_sessionopts_get_proximity(opts: Long): UByte = proc(procs, 188, "MSAJApi.dll", "alljoyn_sessionopts_get_proximity").toCPointer<CFunction<(Long) -> Int>>()!!(opts).toUByte()

fun alljoyn_sessionopts_set_proximity(opts: Long, proximity: UByte): Unit = proc(procs, 189, "MSAJApi.dll", "alljoyn_sessionopts_set_proximity").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(opts, proximity.toInt())

fun alljoyn_sessionopts_get_transports(opts: Long): UShort = proc(procs, 190, "MSAJApi.dll", "alljoyn_sessionopts_get_transports").toCPointer<CFunction<(Long) -> Int>>()!!(opts).toUShort()

fun alljoyn_sessionopts_set_transports(opts: Long, transports: UShort): Unit = proc(procs, 191, "MSAJApi.dll", "alljoyn_sessionopts_set_transports").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(opts, transports.toInt())

fun alljoyn_sessionopts_iscompatible(one: Long, other: Long): Int = proc(procs, 192, "MSAJApi.dll", "alljoyn_sessionopts_iscompatible").toCPointer<CFunction<(Long, Long) -> Int>>()!!(one, other)

fun alljoyn_sessionopts_cmp(one: Long, other: Long): Int = proc(procs, 193, "MSAJApi.dll", "alljoyn_sessionopts_cmp").toCPointer<CFunction<(Long, Long) -> Int>>()!!(one, other)

fun alljoyn_message_create(bus: Long): Long = proc(procs, 194, "MSAJApi.dll", "alljoyn_message_create").toCPointer<CFunction<(Long) -> Long>>()!!(bus)

fun alljoyn_message_destroy(msg: Long): Unit = proc(procs, 195, "MSAJApi.dll", "alljoyn_message_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(msg)

fun alljoyn_message_isbroadcastsignal(msg: Long): Int = proc(procs, 196, "MSAJApi.dll", "alljoyn_message_isbroadcastsignal").toCPointer<CFunction<(Long) -> Int>>()!!(msg)

fun alljoyn_message_isglobalbroadcast(msg: Long): Int = proc(procs, 197, "MSAJApi.dll", "alljoyn_message_isglobalbroadcast").toCPointer<CFunction<(Long) -> Int>>()!!(msg)

fun alljoyn_message_issessionless(msg: Long): Int = proc(procs, 198, "MSAJApi.dll", "alljoyn_message_issessionless").toCPointer<CFunction<(Long) -> Int>>()!!(msg)

fun alljoyn_message_getflags(msg: Long): UByte = proc(procs, 199, "MSAJApi.dll", "alljoyn_message_getflags").toCPointer<CFunction<(Long) -> Int>>()!!(msg).toUByte()

fun alljoyn_message_isexpired(msg: Long, tillExpireMS: CPointer<*>?): Int = proc(procs, 200, "MSAJApi.dll", "alljoyn_message_isexpired").toCPointer<CFunction<(Long, Long) -> Int>>()!!(msg, address(tillExpireMS))

fun alljoyn_message_isexpired(msg: Long, tillExpireMS: CValuesRef<*>?): Int = memScoped { alljoyn_message_isexpired(msg, tillExpireMS?.getPointer(this)) }

fun alljoyn_message_isunreliable(msg: Long): Int = proc(procs, 201, "MSAJApi.dll", "alljoyn_message_isunreliable").toCPointer<CFunction<(Long) -> Int>>()!!(msg)

fun alljoyn_message_isencrypted(msg: Long): Int = proc(procs, 202, "MSAJApi.dll", "alljoyn_message_isencrypted").toCPointer<CFunction<(Long) -> Int>>()!!(msg)

fun alljoyn_message_getauthmechanism(msg: Long): COpaquePointer? = proc(procs, 203, "MSAJApi.dll", "alljoyn_message_getauthmechanism").toCPointer<CFunction<(Long) -> Long>>()!!(msg).toCPointer<COpaque>()

fun alljoyn_message_gettype(msg: Long): Int = proc(procs, 204, "MSAJApi.dll", "alljoyn_message_gettype").toCPointer<CFunction<(Long) -> Int>>()!!(msg)

fun alljoyn_message_getargs(msg: Long, numArgs: CPointer<*>?, args: CPointer<*>?): Unit = proc(procs, 205, "MSAJApi.dll", "alljoyn_message_getargs").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(msg, address(numArgs), address(args))

fun alljoyn_message_getargs(msg: Long, numArgs: CValuesRef<*>?, args: CValuesRef<*>?): Unit = memScoped { alljoyn_message_getargs(msg, numArgs?.getPointer(this), args?.getPointer(this)) }

fun alljoyn_message_getarg(msg: Long, argN: ULong): Long = proc(procs, 206, "MSAJApi.dll", "alljoyn_message_getarg").toCPointer<CFunction<(Long, Long) -> Long>>()!!(msg, argN.toLong())

fun alljoyn_message_parseargs(msg: Long, signature: CPointer<*>?): Int = proc(procs, 207, "MSAJApi.dll", "alljoyn_message_parseargs").toCPointer<CFunction<(Long, Long) -> Int>>()!!(msg, address(signature))

fun alljoyn_message_parseargs(msg: Long, signature: CValuesRef<*>?): Int = memScoped { alljoyn_message_parseargs(msg, signature?.getPointer(this)) }

fun alljoyn_message_getcallserial(msg: Long): UInt = proc(procs, 208, "MSAJApi.dll", "alljoyn_message_getcallserial").toCPointer<CFunction<(Long) -> Int>>()!!(msg).toUInt()

fun alljoyn_message_getsignature(msg: Long): COpaquePointer? = proc(procs, 209, "MSAJApi.dll", "alljoyn_message_getsignature").toCPointer<CFunction<(Long) -> Long>>()!!(msg).toCPointer<COpaque>()

fun alljoyn_message_getobjectpath(msg: Long): COpaquePointer? = proc(procs, 210, "MSAJApi.dll", "alljoyn_message_getobjectpath").toCPointer<CFunction<(Long) -> Long>>()!!(msg).toCPointer<COpaque>()

fun alljoyn_message_getinterface(msg: Long): COpaquePointer? = proc(procs, 211, "MSAJApi.dll", "alljoyn_message_getinterface").toCPointer<CFunction<(Long) -> Long>>()!!(msg).toCPointer<COpaque>()

fun alljoyn_message_getmembername(msg: Long): COpaquePointer? = proc(procs, 212, "MSAJApi.dll", "alljoyn_message_getmembername").toCPointer<CFunction<(Long) -> Long>>()!!(msg).toCPointer<COpaque>()

fun alljoyn_message_getreplyserial(msg: Long): UInt = proc(procs, 213, "MSAJApi.dll", "alljoyn_message_getreplyserial").toCPointer<CFunction<(Long) -> Int>>()!!(msg).toUInt()

fun alljoyn_message_getsender(msg: Long): COpaquePointer? = proc(procs, 214, "MSAJApi.dll", "alljoyn_message_getsender").toCPointer<CFunction<(Long) -> Long>>()!!(msg).toCPointer<COpaque>()

fun alljoyn_message_getreceiveendpointname(msg: Long): COpaquePointer? = proc(procs, 215, "MSAJApi.dll", "alljoyn_message_getreceiveendpointname").toCPointer<CFunction<(Long) -> Long>>()!!(msg).toCPointer<COpaque>()

fun alljoyn_message_getdestination(msg: Long): COpaquePointer? = proc(procs, 216, "MSAJApi.dll", "alljoyn_message_getdestination").toCPointer<CFunction<(Long) -> Long>>()!!(msg).toCPointer<COpaque>()

fun alljoyn_message_getcompressiontoken(msg: Long): UInt = proc(procs, 217, "MSAJApi.dll", "alljoyn_message_getcompressiontoken").toCPointer<CFunction<(Long) -> Int>>()!!(msg).toUInt()

fun alljoyn_message_getsessionid(msg: Long): UInt = proc(procs, 218, "MSAJApi.dll", "alljoyn_message_getsessionid").toCPointer<CFunction<(Long) -> Int>>()!!(msg).toUInt()

fun alljoyn_message_geterrorname(msg: Long, errorMessage: CPointer<*>?, errorMessage_size: CPointer<*>?): COpaquePointer? = proc(procs, 219, "MSAJApi.dll", "alljoyn_message_geterrorname").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(msg, address(errorMessage), address(errorMessage_size)).toCPointer<COpaque>()

fun alljoyn_message_geterrorname(msg: Long, errorMessage: CValuesRef<*>?, errorMessage_size: CValuesRef<*>?): COpaquePointer? = memScoped { alljoyn_message_geterrorname(msg, errorMessage?.getPointer(this), errorMessage_size?.getPointer(this)) }

fun alljoyn_message_tostring(msg: Long, str: CPointer<*>?, buf: ULong): ULong = proc(procs, 220, "MSAJApi.dll", "alljoyn_message_tostring").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(msg, address(str), buf.toLong()).toULong()

fun alljoyn_message_tostring(msg: Long, str: CValuesRef<*>?, buf: ULong): ULong = memScoped { alljoyn_message_tostring(msg, str?.getPointer(this), buf) }

fun alljoyn_message_description(msg: Long, str: CPointer<*>?, buf: ULong): ULong = proc(procs, 221, "MSAJApi.dll", "alljoyn_message_description").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(msg, address(str), buf.toLong()).toULong()

fun alljoyn_message_description(msg: Long, str: CValuesRef<*>?, buf: ULong): ULong = memScoped { alljoyn_message_description(msg, str?.getPointer(this), buf) }

fun alljoyn_message_gettimestamp(msg: Long): UInt = proc(procs, 222, "MSAJApi.dll", "alljoyn_message_gettimestamp").toCPointer<CFunction<(Long) -> Int>>()!!(msg).toUInt()

fun alljoyn_message_eql(one: Long, other: Long): Int = proc(procs, 223, "MSAJApi.dll", "alljoyn_message_eql").toCPointer<CFunction<(Long, Long) -> Int>>()!!(one, other)

fun alljoyn_message_setendianess(endian: Byte): Unit = proc(procs, 224, "MSAJApi.dll", "alljoyn_message_setendianess").toCPointer<CFunction<(Int) -> Unit>>()!!(endian.toInt())

fun alljoyn_authlistener_requestcredentialsresponse(listener: Long, authContext: CPointer<*>?, accept: Int, credentials: Long): Int = proc(procs, 225, "MSAJApi.dll", "alljoyn_authlistener_requestcredentialsresponse").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(listener, address(authContext), accept, credentials)

fun alljoyn_authlistener_requestcredentialsresponse(listener: Long, authContext: CValuesRef<*>?, accept: Int, credentials: Long): Int = memScoped { alljoyn_authlistener_requestcredentialsresponse(listener, authContext?.getPointer(this), accept, credentials) }

fun alljoyn_authlistener_verifycredentialsresponse(listener: Long, authContext: CPointer<*>?, accept: Int): Int = proc(procs, 226, "MSAJApi.dll", "alljoyn_authlistener_verifycredentialsresponse").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(listener, address(authContext), accept)

fun alljoyn_authlistener_verifycredentialsresponse(listener: Long, authContext: CValuesRef<*>?, accept: Int): Int = memScoped { alljoyn_authlistener_verifycredentialsresponse(listener, authContext?.getPointer(this), accept) }

fun alljoyn_authlistener_create(callbacks: CPointer<*>?, context: CPointer<*>?): Long = proc(procs, 227, "MSAJApi.dll", "alljoyn_authlistener_create").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(callbacks), address(context))

fun alljoyn_authlistener_create(callbacks: CValuesRef<*>?, context: CValuesRef<*>?): Long = memScoped { alljoyn_authlistener_create(callbacks?.getPointer(this), context?.getPointer(this)) }

fun alljoyn_authlistenerasync_create(callbacks: CPointer<*>?, context: CPointer<*>?): Long = proc(procs, 228, "MSAJApi.dll", "alljoyn_authlistenerasync_create").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(callbacks), address(context))

fun alljoyn_authlistenerasync_create(callbacks: CValuesRef<*>?, context: CValuesRef<*>?): Long = memScoped { alljoyn_authlistenerasync_create(callbacks?.getPointer(this), context?.getPointer(this)) }

fun alljoyn_authlistener_destroy(listener: Long): Unit = proc(procs, 229, "MSAJApi.dll", "alljoyn_authlistener_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(listener)

fun alljoyn_authlistenerasync_destroy(listener: Long): Unit = proc(procs, 230, "MSAJApi.dll", "alljoyn_authlistenerasync_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(listener)

fun alljoyn_authlistener_setsharedsecret(listener: Long, sharedSecret: CPointer<*>?, sharedSecretSize: ULong): Int = proc(procs, 231, "MSAJApi.dll", "alljoyn_authlistener_setsharedsecret").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(listener, address(sharedSecret), sharedSecretSize.toLong())

fun alljoyn_authlistener_setsharedsecret(listener: Long, sharedSecret: CValuesRef<*>?, sharedSecretSize: ULong): Int = memScoped { alljoyn_authlistener_setsharedsecret(listener, sharedSecret?.getPointer(this), sharedSecretSize) }

fun alljoyn_credentials_create(): Long = proc(procs, 232, "MSAJApi.dll", "alljoyn_credentials_create").toCPointer<CFunction<() -> Long>>()!!()

fun alljoyn_credentials_destroy(cred: Long): Unit = proc(procs, 233, "MSAJApi.dll", "alljoyn_credentials_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(cred)

fun alljoyn_credentials_isset(cred: Long, creds: UShort): Int = proc(procs, 234, "MSAJApi.dll", "alljoyn_credentials_isset").toCPointer<CFunction<(Long, Int) -> Int>>()!!(cred, creds.toInt())

fun alljoyn_credentials_setpassword(cred: Long, pwd: CPointer<*>?): Unit = proc(procs, 235, "MSAJApi.dll", "alljoyn_credentials_setpassword").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(cred, address(pwd))

fun alljoyn_credentials_setpassword(cred: Long, pwd: CValuesRef<*>?): Unit = memScoped { alljoyn_credentials_setpassword(cred, pwd?.getPointer(this)) }

fun alljoyn_credentials_setusername(cred: Long, userName: CPointer<*>?): Unit = proc(procs, 236, "MSAJApi.dll", "alljoyn_credentials_setusername").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(cred, address(userName))

fun alljoyn_credentials_setusername(cred: Long, userName: CValuesRef<*>?): Unit = memScoped { alljoyn_credentials_setusername(cred, userName?.getPointer(this)) }

fun alljoyn_credentials_setcertchain(cred: Long, certChain: CPointer<*>?): Unit = proc(procs, 237, "MSAJApi.dll", "alljoyn_credentials_setcertchain").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(cred, address(certChain))

fun alljoyn_credentials_setcertchain(cred: Long, certChain: CValuesRef<*>?): Unit = memScoped { alljoyn_credentials_setcertchain(cred, certChain?.getPointer(this)) }

fun alljoyn_credentials_setprivatekey(cred: Long, pk: CPointer<*>?): Unit = proc(procs, 238, "MSAJApi.dll", "alljoyn_credentials_setprivatekey").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(cred, address(pk))

fun alljoyn_credentials_setprivatekey(cred: Long, pk: CValuesRef<*>?): Unit = memScoped { alljoyn_credentials_setprivatekey(cred, pk?.getPointer(this)) }

fun alljoyn_credentials_setlogonentry(cred: Long, logonEntry: CPointer<*>?): Unit = proc(procs, 239, "MSAJApi.dll", "alljoyn_credentials_setlogonentry").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(cred, address(logonEntry))

fun alljoyn_credentials_setlogonentry(cred: Long, logonEntry: CValuesRef<*>?): Unit = memScoped { alljoyn_credentials_setlogonentry(cred, logonEntry?.getPointer(this)) }

fun alljoyn_credentials_setexpiration(cred: Long, expiration: UInt): Unit = proc(procs, 240, "MSAJApi.dll", "alljoyn_credentials_setexpiration").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(cred, expiration.toInt())

fun alljoyn_credentials_getpassword(cred: Long): COpaquePointer? = proc(procs, 241, "MSAJApi.dll", "alljoyn_credentials_getpassword").toCPointer<CFunction<(Long) -> Long>>()!!(cred).toCPointer<COpaque>()

fun alljoyn_credentials_getusername(cred: Long): COpaquePointer? = proc(procs, 242, "MSAJApi.dll", "alljoyn_credentials_getusername").toCPointer<CFunction<(Long) -> Long>>()!!(cred).toCPointer<COpaque>()

fun alljoyn_credentials_getcertchain(cred: Long): COpaquePointer? = proc(procs, 243, "MSAJApi.dll", "alljoyn_credentials_getcertchain").toCPointer<CFunction<(Long) -> Long>>()!!(cred).toCPointer<COpaque>()

fun alljoyn_credentials_getprivateKey(cred: Long): COpaquePointer? = proc(procs, 244, "MSAJApi.dll", "alljoyn_credentials_getprivateKey").toCPointer<CFunction<(Long) -> Long>>()!!(cred).toCPointer<COpaque>()

fun alljoyn_credentials_getlogonentry(cred: Long): COpaquePointer? = proc(procs, 245, "MSAJApi.dll", "alljoyn_credentials_getlogonentry").toCPointer<CFunction<(Long) -> Long>>()!!(cred).toCPointer<COpaque>()

fun alljoyn_credentials_getexpiration(cred: Long): UInt = proc(procs, 246, "MSAJApi.dll", "alljoyn_credentials_getexpiration").toCPointer<CFunction<(Long) -> Int>>()!!(cred).toUInt()

fun alljoyn_credentials_clear(cred: Long): Unit = proc(procs, 247, "MSAJApi.dll", "alljoyn_credentials_clear").toCPointer<CFunction<(Long) -> Unit>>()!!(cred)

fun alljoyn_buslistener_create(callbacks: CPointer<*>?, context: CPointer<*>?): Long = proc(procs, 248, "MSAJApi.dll", "alljoyn_buslistener_create").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(callbacks), address(context))

fun alljoyn_buslistener_create(callbacks: CValuesRef<*>?, context: CValuesRef<*>?): Long = memScoped { alljoyn_buslistener_create(callbacks?.getPointer(this), context?.getPointer(this)) }

fun alljoyn_buslistener_destroy(listener: Long): Unit = proc(procs, 249, "MSAJApi.dll", "alljoyn_buslistener_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(listener)

fun alljoyn_interfacedescription_member_getannotationscount(member: CValue<alljoyn_interfacedescription_member>): ULong = memScoped { proc(procs, 250, "MSAJApi.dll", "alljoyn_interfacedescription_member_getannotationscount").toCPointer<CFunction<(Long) -> Long>>()!!(byValue(member.getPointer(this), sizeOf<alljoyn_interfacedescription_member>())).toULong() }

fun alljoyn_interfacedescription_member_getannotationatindex(member: CValue<alljoyn_interfacedescription_member>, index: ULong, name: CPointer<*>?, name_size: CPointer<*>?, value0: CPointer<*>?, value_size: CPointer<*>?): Unit = memScoped { proc(procs, 251, "MSAJApi.dll", "alljoyn_interfacedescription_member_getannotationatindex").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Unit>>()!!(byValue(member.getPointer(this), sizeOf<alljoyn_interfacedescription_member>()), index.toLong(), address(name), address(name_size), address(value0), address(value_size)) }

fun alljoyn_interfacedescription_member_getannotationatindex(member: CValue<alljoyn_interfacedescription_member>, index: ULong, name: CValuesRef<*>?, name_size: CValuesRef<*>?, value0: CValuesRef<*>?, value_size: CValuesRef<*>?): Unit = memScoped { alljoyn_interfacedescription_member_getannotationatindex(member, index, name?.getPointer(this), name_size?.getPointer(this), value0?.getPointer(this), value_size?.getPointer(this)) }

fun alljoyn_interfacedescription_member_getannotation(member: CValue<alljoyn_interfacedescription_member>, name: CPointer<*>?, value0: CPointer<*>?, value_size: CPointer<*>?): Int = memScoped { proc(procs, 252, "MSAJApi.dll", "alljoyn_interfacedescription_member_getannotation").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(byValue(member.getPointer(this), sizeOf<alljoyn_interfacedescription_member>()), address(name), address(value0), address(value_size)) }

fun alljoyn_interfacedescription_member_getannotation(member: CValue<alljoyn_interfacedescription_member>, name: CValuesRef<*>?, value0: CValuesRef<*>?, value_size: CValuesRef<*>?): Int = memScoped { alljoyn_interfacedescription_member_getannotation(member, name?.getPointer(this), value0?.getPointer(this), value_size?.getPointer(this)) }

fun alljoyn_interfacedescription_member_getargannotationscount(member: CValue<alljoyn_interfacedescription_member>, argName: CPointer<*>?): ULong = memScoped { proc(procs, 253, "MSAJApi.dll", "alljoyn_interfacedescription_member_getargannotationscount").toCPointer<CFunction<(Long, Long) -> Long>>()!!(byValue(member.getPointer(this), sizeOf<alljoyn_interfacedescription_member>()), address(argName)).toULong() }

fun alljoyn_interfacedescription_member_getargannotationscount(member: CValue<alljoyn_interfacedescription_member>, argName: CValuesRef<*>?): ULong = memScoped { alljoyn_interfacedescription_member_getargannotationscount(member, argName?.getPointer(this)) }

fun alljoyn_interfacedescription_member_getargannotationatindex(member: CValue<alljoyn_interfacedescription_member>, argName: CPointer<*>?, index: ULong, name: CPointer<*>?, name_size: CPointer<*>?, value0: CPointer<*>?, value_size: CPointer<*>?): Unit = memScoped { proc(procs, 254, "MSAJApi.dll", "alljoyn_interfacedescription_member_getargannotationatindex").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Unit>>()!!(byValue(member.getPointer(this), sizeOf<alljoyn_interfacedescription_member>()), address(argName), index.toLong(), address(name), address(name_size), address(value0), address(value_size)) }

fun alljoyn_interfacedescription_member_getargannotationatindex(member: CValue<alljoyn_interfacedescription_member>, argName: CValuesRef<*>?, index: ULong, name: CValuesRef<*>?, name_size: CValuesRef<*>?, value0: CValuesRef<*>?, value_size: CValuesRef<*>?): Unit = memScoped { alljoyn_interfacedescription_member_getargannotationatindex(member, argName?.getPointer(this), index, name?.getPointer(this), name_size?.getPointer(this), value0?.getPointer(this), value_size?.getPointer(this)) }

fun alljoyn_interfacedescription_member_getargannotation(member: CValue<alljoyn_interfacedescription_member>, argName: CPointer<*>?, name: CPointer<*>?, value0: CPointer<*>?, value_size: CPointer<*>?): Int = memScoped { proc(procs, 255, "MSAJApi.dll", "alljoyn_interfacedescription_member_getargannotation").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(byValue(member.getPointer(this), sizeOf<alljoyn_interfacedescription_member>()), address(argName), address(name), address(value0), address(value_size)) }

fun alljoyn_interfacedescription_member_getargannotation(member: CValue<alljoyn_interfacedescription_member>, argName: CValuesRef<*>?, name: CValuesRef<*>?, value0: CValuesRef<*>?, value_size: CValuesRef<*>?): Int = memScoped { alljoyn_interfacedescription_member_getargannotation(member, argName?.getPointer(this), name?.getPointer(this), value0?.getPointer(this), value_size?.getPointer(this)) }

fun alljoyn_interfacedescription_property_getannotationscount(property: CValue<alljoyn_interfacedescription_property>): ULong = memScoped { proc(procs, 256, "MSAJApi.dll", "alljoyn_interfacedescription_property_getannotationscount").toCPointer<CFunction<(Long) -> Long>>()!!(byValue(property.getPointer(this), sizeOf<alljoyn_interfacedescription_property>())).toULong() }

fun alljoyn_interfacedescription_property_getannotationatindex(property: CValue<alljoyn_interfacedescription_property>, index: ULong, name: CPointer<*>?, name_size: CPointer<*>?, value0: CPointer<*>?, value_size: CPointer<*>?): Unit = memScoped { proc(procs, 257, "MSAJApi.dll", "alljoyn_interfacedescription_property_getannotationatindex").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Unit>>()!!(byValue(property.getPointer(this), sizeOf<alljoyn_interfacedescription_property>()), index.toLong(), address(name), address(name_size), address(value0), address(value_size)) }

fun alljoyn_interfacedescription_property_getannotationatindex(property: CValue<alljoyn_interfacedescription_property>, index: ULong, name: CValuesRef<*>?, name_size: CValuesRef<*>?, value0: CValuesRef<*>?, value_size: CValuesRef<*>?): Unit = memScoped { alljoyn_interfacedescription_property_getannotationatindex(property, index, name?.getPointer(this), name_size?.getPointer(this), value0?.getPointer(this), value_size?.getPointer(this)) }

fun alljoyn_interfacedescription_property_getannotation(property: CValue<alljoyn_interfacedescription_property>, name: CPointer<*>?, value0: CPointer<*>?, value_size: CPointer<*>?): Int = memScoped { proc(procs, 258, "MSAJApi.dll", "alljoyn_interfacedescription_property_getannotation").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(byValue(property.getPointer(this), sizeOf<alljoyn_interfacedescription_property>()), address(name), address(value0), address(value_size)) }

fun alljoyn_interfacedescription_property_getannotation(property: CValue<alljoyn_interfacedescription_property>, name: CValuesRef<*>?, value0: CValuesRef<*>?, value_size: CValuesRef<*>?): Int = memScoped { alljoyn_interfacedescription_property_getannotation(property, name?.getPointer(this), value0?.getPointer(this), value_size?.getPointer(this)) }

fun alljoyn_interfacedescription_activate(iface: Long): Unit = proc(procs, 259, "MSAJApi.dll", "alljoyn_interfacedescription_activate").toCPointer<CFunction<(Long) -> Unit>>()!!(iface)

fun alljoyn_interfacedescription_addannotation(iface: Long, name: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 260, "MSAJApi.dll", "alljoyn_interfacedescription_addannotation").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(iface, address(name), address(value0))

fun alljoyn_interfacedescription_addannotation(iface: Long, name: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { alljoyn_interfacedescription_addannotation(iface, name?.getPointer(this), value0?.getPointer(this)) }

fun alljoyn_interfacedescription_getannotation(iface: Long, name: CPointer<*>?, value0: CPointer<*>?, value_size: CPointer<*>?): Int = proc(procs, 261, "MSAJApi.dll", "alljoyn_interfacedescription_getannotation").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(iface, address(name), address(value0), address(value_size))

fun alljoyn_interfacedescription_getannotation(iface: Long, name: CValuesRef<*>?, value0: CValuesRef<*>?, value_size: CValuesRef<*>?): Int = memScoped { alljoyn_interfacedescription_getannotation(iface, name?.getPointer(this), value0?.getPointer(this), value_size?.getPointer(this)) }

fun alljoyn_interfacedescription_getannotationscount(iface: Long): ULong = proc(procs, 262, "MSAJApi.dll", "alljoyn_interfacedescription_getannotationscount").toCPointer<CFunction<(Long) -> Long>>()!!(iface).toULong()

fun alljoyn_interfacedescription_getannotationatindex(iface: Long, index: ULong, name: CPointer<*>?, name_size: CPointer<*>?, value0: CPointer<*>?, value_size: CPointer<*>?): Unit = proc(procs, 263, "MSAJApi.dll", "alljoyn_interfacedescription_getannotationatindex").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Unit>>()!!(iface, index.toLong(), address(name), address(name_size), address(value0), address(value_size))

fun alljoyn_interfacedescription_getannotationatindex(iface: Long, index: ULong, name: CValuesRef<*>?, name_size: CValuesRef<*>?, value0: CValuesRef<*>?, value_size: CValuesRef<*>?): Unit = memScoped { alljoyn_interfacedescription_getannotationatindex(iface, index, name?.getPointer(this), name_size?.getPointer(this), value0?.getPointer(this), value_size?.getPointer(this)) }

fun alljoyn_interfacedescription_getmember(iface: Long, name: CPointer<*>?, member: CPointer<*>?): Int = proc(procs, 264, "MSAJApi.dll", "alljoyn_interfacedescription_getmember").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(iface, address(name), address(member))

fun alljoyn_interfacedescription_getmember(iface: Long, name: CValuesRef<*>?, member: CValuesRef<*>?): Int = memScoped { alljoyn_interfacedescription_getmember(iface, name?.getPointer(this), member?.getPointer(this)) }

fun alljoyn_interfacedescription_addmember(iface: Long, type: Int, name: CPointer<*>?, inputSig: CPointer<*>?, outSig: CPointer<*>?, argNames: CPointer<*>?, annotation: UByte): Int = proc(procs, 265, "MSAJApi.dll", "alljoyn_interfacedescription_addmember").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Int) -> Int>>()!!(iface, type, address(name), address(inputSig), address(outSig), address(argNames), annotation.toInt())

fun alljoyn_interfacedescription_addmember(iface: Long, type: Int, name: CValuesRef<*>?, inputSig: CValuesRef<*>?, outSig: CValuesRef<*>?, argNames: CValuesRef<*>?, annotation: UByte): Int = memScoped { alljoyn_interfacedescription_addmember(iface, type, name?.getPointer(this), inputSig?.getPointer(this), outSig?.getPointer(this), argNames?.getPointer(this), annotation) }

fun alljoyn_interfacedescription_addmemberannotation(iface: Long, member: CPointer<*>?, name: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 266, "MSAJApi.dll", "alljoyn_interfacedescription_addmemberannotation").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(iface, address(member), address(name), address(value0))

fun alljoyn_interfacedescription_addmemberannotation(iface: Long, member: CValuesRef<*>?, name: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { alljoyn_interfacedescription_addmemberannotation(iface, member?.getPointer(this), name?.getPointer(this), value0?.getPointer(this)) }

fun alljoyn_interfacedescription_getmemberannotation(iface: Long, member: CPointer<*>?, name: CPointer<*>?, value0: CPointer<*>?, value_size: CPointer<*>?): Int = proc(procs, 267, "MSAJApi.dll", "alljoyn_interfacedescription_getmemberannotation").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(iface, address(member), address(name), address(value0), address(value_size))

fun alljoyn_interfacedescription_getmemberannotation(iface: Long, member: CValuesRef<*>?, name: CValuesRef<*>?, value0: CValuesRef<*>?, value_size: CValuesRef<*>?): Int = memScoped { alljoyn_interfacedescription_getmemberannotation(iface, member?.getPointer(this), name?.getPointer(this), value0?.getPointer(this), value_size?.getPointer(this)) }

fun alljoyn_interfacedescription_getmembers(iface: Long, members: CPointer<*>?, numMembers: ULong): ULong = proc(procs, 268, "MSAJApi.dll", "alljoyn_interfacedescription_getmembers").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(iface, address(members), numMembers.toLong()).toULong()

fun alljoyn_interfacedescription_getmembers(iface: Long, members: CValuesRef<*>?, numMembers: ULong): ULong = memScoped { alljoyn_interfacedescription_getmembers(iface, members?.getPointer(this), numMembers) }

fun alljoyn_interfacedescription_hasmember(iface: Long, name: CPointer<*>?, inSig: CPointer<*>?, outSig: CPointer<*>?): Int = proc(procs, 269, "MSAJApi.dll", "alljoyn_interfacedescription_hasmember").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(iface, address(name), address(inSig), address(outSig))

fun alljoyn_interfacedescription_hasmember(iface: Long, name: CValuesRef<*>?, inSig: CValuesRef<*>?, outSig: CValuesRef<*>?): Int = memScoped { alljoyn_interfacedescription_hasmember(iface, name?.getPointer(this), inSig?.getPointer(this), outSig?.getPointer(this)) }

fun alljoyn_interfacedescription_addmethod(iface: Long, name: CPointer<*>?, inputSig: CPointer<*>?, outSig: CPointer<*>?, argNames: CPointer<*>?, annotation: UByte, accessPerms: CPointer<*>?): Int = proc(procs, 270, "MSAJApi.dll", "alljoyn_interfacedescription_addmethod").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(iface, address(name), address(inputSig), address(outSig), address(argNames), annotation.toInt(), address(accessPerms))

fun alljoyn_interfacedescription_addmethod(iface: Long, name: CValuesRef<*>?, inputSig: CValuesRef<*>?, outSig: CValuesRef<*>?, argNames: CValuesRef<*>?, annotation: UByte, accessPerms: CValuesRef<*>?): Int = memScoped { alljoyn_interfacedescription_addmethod(iface, name?.getPointer(this), inputSig?.getPointer(this), outSig?.getPointer(this), argNames?.getPointer(this), annotation, accessPerms?.getPointer(this)) }

fun alljoyn_interfacedescription_getmethod(iface: Long, name: CPointer<*>?, member: CPointer<*>?): Int = proc(procs, 271, "MSAJApi.dll", "alljoyn_interfacedescription_getmethod").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(iface, address(name), address(member))

fun alljoyn_interfacedescription_getmethod(iface: Long, name: CValuesRef<*>?, member: CValuesRef<*>?): Int = memScoped { alljoyn_interfacedescription_getmethod(iface, name?.getPointer(this), member?.getPointer(this)) }

fun alljoyn_interfacedescription_addsignal(iface: Long, name: CPointer<*>?, sig: CPointer<*>?, argNames: CPointer<*>?, annotation: UByte, accessPerms: CPointer<*>?): Int = proc(procs, 272, "MSAJApi.dll", "alljoyn_interfacedescription_addsignal").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(iface, address(name), address(sig), address(argNames), annotation.toInt(), address(accessPerms))

fun alljoyn_interfacedescription_addsignal(iface: Long, name: CValuesRef<*>?, sig: CValuesRef<*>?, argNames: CValuesRef<*>?, annotation: UByte, accessPerms: CValuesRef<*>?): Int = memScoped { alljoyn_interfacedescription_addsignal(iface, name?.getPointer(this), sig?.getPointer(this), argNames?.getPointer(this), annotation, accessPerms?.getPointer(this)) }

fun alljoyn_interfacedescription_getsignal(iface: Long, name: CPointer<*>?, member: CPointer<*>?): Int = proc(procs, 273, "MSAJApi.dll", "alljoyn_interfacedescription_getsignal").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(iface, address(name), address(member))

fun alljoyn_interfacedescription_getsignal(iface: Long, name: CValuesRef<*>?, member: CValuesRef<*>?): Int = memScoped { alljoyn_interfacedescription_getsignal(iface, name?.getPointer(this), member?.getPointer(this)) }

fun alljoyn_interfacedescription_getproperty(iface: Long, name: CPointer<*>?, property: CPointer<*>?): Int = proc(procs, 274, "MSAJApi.dll", "alljoyn_interfacedescription_getproperty").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(iface, address(name), address(property))

fun alljoyn_interfacedescription_getproperty(iface: Long, name: CValuesRef<*>?, property: CValuesRef<*>?): Int = memScoped { alljoyn_interfacedescription_getproperty(iface, name?.getPointer(this), property?.getPointer(this)) }

fun alljoyn_interfacedescription_getproperties(iface: Long, props: CPointer<*>?, numProps: ULong): ULong = proc(procs, 275, "MSAJApi.dll", "alljoyn_interfacedescription_getproperties").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(iface, address(props), numProps.toLong()).toULong()

fun alljoyn_interfacedescription_getproperties(iface: Long, props: CValuesRef<*>?, numProps: ULong): ULong = memScoped { alljoyn_interfacedescription_getproperties(iface, props?.getPointer(this), numProps) }

fun alljoyn_interfacedescription_addproperty(iface: Long, name: CPointer<*>?, signature: CPointer<*>?, access: UByte): Int = proc(procs, 276, "MSAJApi.dll", "alljoyn_interfacedescription_addproperty").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(iface, address(name), address(signature), access.toInt())

fun alljoyn_interfacedescription_addproperty(iface: Long, name: CValuesRef<*>?, signature: CValuesRef<*>?, access: UByte): Int = memScoped { alljoyn_interfacedescription_addproperty(iface, name?.getPointer(this), signature?.getPointer(this), access) }

fun alljoyn_interfacedescription_addpropertyannotation(iface: Long, property: CPointer<*>?, name: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 277, "MSAJApi.dll", "alljoyn_interfacedescription_addpropertyannotation").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(iface, address(property), address(name), address(value0))

fun alljoyn_interfacedescription_addpropertyannotation(iface: Long, property: CValuesRef<*>?, name: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { alljoyn_interfacedescription_addpropertyannotation(iface, property?.getPointer(this), name?.getPointer(this), value0?.getPointer(this)) }

fun alljoyn_interfacedescription_getpropertyannotation(iface: Long, property: CPointer<*>?, name: CPointer<*>?, value0: CPointer<*>?, str_size: CPointer<*>?): Int = proc(procs, 278, "MSAJApi.dll", "alljoyn_interfacedescription_getpropertyannotation").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(iface, address(property), address(name), address(value0), address(str_size))

fun alljoyn_interfacedescription_getpropertyannotation(iface: Long, property: CValuesRef<*>?, name: CValuesRef<*>?, value0: CValuesRef<*>?, str_size: CValuesRef<*>?): Int = memScoped { alljoyn_interfacedescription_getpropertyannotation(iface, property?.getPointer(this), name?.getPointer(this), value0?.getPointer(this), str_size?.getPointer(this)) }

fun alljoyn_interfacedescription_hasproperty(iface: Long, name: CPointer<*>?): Int = proc(procs, 279, "MSAJApi.dll", "alljoyn_interfacedescription_hasproperty").toCPointer<CFunction<(Long, Long) -> Int>>()!!(iface, address(name))

fun alljoyn_interfacedescription_hasproperty(iface: Long, name: CValuesRef<*>?): Int = memScoped { alljoyn_interfacedescription_hasproperty(iface, name?.getPointer(this)) }

fun alljoyn_interfacedescription_hasproperties(iface: Long): Int = proc(procs, 280, "MSAJApi.dll", "alljoyn_interfacedescription_hasproperties").toCPointer<CFunction<(Long) -> Int>>()!!(iface)

fun alljoyn_interfacedescription_getname(iface: Long): COpaquePointer? = proc(procs, 281, "MSAJApi.dll", "alljoyn_interfacedescription_getname").toCPointer<CFunction<(Long) -> Long>>()!!(iface).toCPointer<COpaque>()

fun alljoyn_interfacedescription_introspect(iface: Long, str: CPointer<*>?, buf: ULong, indent: ULong): ULong = proc(procs, 282, "MSAJApi.dll", "alljoyn_interfacedescription_introspect").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(iface, address(str), buf.toLong(), indent.toLong()).toULong()

fun alljoyn_interfacedescription_introspect(iface: Long, str: CValuesRef<*>?, buf: ULong, indent: ULong): ULong = memScoped { alljoyn_interfacedescription_introspect(iface, str?.getPointer(this), buf, indent) }

fun alljoyn_interfacedescription_issecure(iface: Long): Int = proc(procs, 283, "MSAJApi.dll", "alljoyn_interfacedescription_issecure").toCPointer<CFunction<(Long) -> Int>>()!!(iface)

fun alljoyn_interfacedescription_getsecuritypolicy(iface: Long): Int = proc(procs, 284, "MSAJApi.dll", "alljoyn_interfacedescription_getsecuritypolicy").toCPointer<CFunction<(Long) -> Int>>()!!(iface)

fun alljoyn_interfacedescription_setdescriptionlanguage(iface: Long, language: CPointer<*>?): Unit = proc(procs, 285, "MSAJApi.dll", "alljoyn_interfacedescription_setdescriptionlanguage").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(iface, address(language))

fun alljoyn_interfacedescription_setdescriptionlanguage(iface: Long, language: CValuesRef<*>?): Unit = memScoped { alljoyn_interfacedescription_setdescriptionlanguage(iface, language?.getPointer(this)) }

fun alljoyn_interfacedescription_getdescriptionlanguages(iface: Long, languages: CPointer<*>?, size: ULong): ULong = proc(procs, 286, "MSAJApi.dll", "alljoyn_interfacedescription_getdescriptionlanguages").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(iface, address(languages), size.toLong()).toULong()

fun alljoyn_interfacedescription_getdescriptionlanguages(iface: Long, languages: CValuesRef<*>?, size: ULong): ULong = memScoped { alljoyn_interfacedescription_getdescriptionlanguages(iface, languages?.getPointer(this), size) }

fun alljoyn_interfacedescription_getdescriptionlanguages2(iface: Long, languages: CPointer<*>?, languagesSize: ULong): ULong = proc(procs, 287, "MSAJApi.dll", "alljoyn_interfacedescription_getdescriptionlanguages2").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(iface, address(languages), languagesSize.toLong()).toULong()

fun alljoyn_interfacedescription_getdescriptionlanguages2(iface: Long, languages: CValuesRef<*>?, languagesSize: ULong): ULong = memScoped { alljoyn_interfacedescription_getdescriptionlanguages2(iface, languages?.getPointer(this), languagesSize) }

fun alljoyn_interfacedescription_setdescription(iface: Long, description: CPointer<*>?): Unit = proc(procs, 288, "MSAJApi.dll", "alljoyn_interfacedescription_setdescription").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(iface, address(description))

fun alljoyn_interfacedescription_setdescription(iface: Long, description: CValuesRef<*>?): Unit = memScoped { alljoyn_interfacedescription_setdescription(iface, description?.getPointer(this)) }

fun alljoyn_interfacedescription_setdescriptionforlanguage(iface: Long, description: CPointer<*>?, languageTag: CPointer<*>?): Int = proc(procs, 289, "MSAJApi.dll", "alljoyn_interfacedescription_setdescriptionforlanguage").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(iface, address(description), address(languageTag))

fun alljoyn_interfacedescription_setdescriptionforlanguage(iface: Long, description: CValuesRef<*>?, languageTag: CValuesRef<*>?): Int = memScoped { alljoyn_interfacedescription_setdescriptionforlanguage(iface, description?.getPointer(this), languageTag?.getPointer(this)) }

fun alljoyn_interfacedescription_getdescriptionforlanguage(iface: Long, description: CPointer<*>?, maxLanguageLength: ULong, languageTag: CPointer<*>?): ULong = proc(procs, 290, "MSAJApi.dll", "alljoyn_interfacedescription_getdescriptionforlanguage").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(iface, address(description), maxLanguageLength.toLong(), address(languageTag)).toULong()

fun alljoyn_interfacedescription_getdescriptionforlanguage(iface: Long, description: CValuesRef<*>?, maxLanguageLength: ULong, languageTag: CValuesRef<*>?): ULong = memScoped { alljoyn_interfacedescription_getdescriptionforlanguage(iface, description?.getPointer(this), maxLanguageLength, languageTag?.getPointer(this)) }

fun alljoyn_interfacedescription_setmemberdescription(iface: Long, member: CPointer<*>?, description: CPointer<*>?): Int = proc(procs, 291, "MSAJApi.dll", "alljoyn_interfacedescription_setmemberdescription").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(iface, address(member), address(description))

fun alljoyn_interfacedescription_setmemberdescription(iface: Long, member: CValuesRef<*>?, description: CValuesRef<*>?): Int = memScoped { alljoyn_interfacedescription_setmemberdescription(iface, member?.getPointer(this), description?.getPointer(this)) }

fun alljoyn_interfacedescription_setmemberdescriptionforlanguage(iface: Long, member: CPointer<*>?, description: CPointer<*>?, languageTag: CPointer<*>?): Int = proc(procs, 292, "MSAJApi.dll", "alljoyn_interfacedescription_setmemberdescriptionforlanguage").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(iface, address(member), address(description), address(languageTag))

fun alljoyn_interfacedescription_setmemberdescriptionforlanguage(iface: Long, member: CValuesRef<*>?, description: CValuesRef<*>?, languageTag: CValuesRef<*>?): Int = memScoped { alljoyn_interfacedescription_setmemberdescriptionforlanguage(iface, member?.getPointer(this), description?.getPointer(this), languageTag?.getPointer(this)) }

fun alljoyn_interfacedescription_getmemberdescriptionforlanguage(iface: Long, member: CPointer<*>?, description: CPointer<*>?, maxLanguageLength: ULong, languageTag: CPointer<*>?): ULong = proc(procs, 293, "MSAJApi.dll", "alljoyn_interfacedescription_getmemberdescriptionforlanguage").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Long>>()!!(iface, address(member), address(description), maxLanguageLength.toLong(), address(languageTag)).toULong()

fun alljoyn_interfacedescription_getmemberdescriptionforlanguage(iface: Long, member: CValuesRef<*>?, description: CValuesRef<*>?, maxLanguageLength: ULong, languageTag: CValuesRef<*>?): ULong = memScoped { alljoyn_interfacedescription_getmemberdescriptionforlanguage(iface, member?.getPointer(this), description?.getPointer(this), maxLanguageLength, languageTag?.getPointer(this)) }

fun alljoyn_interfacedescription_setargdescription(iface: Long, member: CPointer<*>?, argName: CPointer<*>?, description: CPointer<*>?): Int = proc(procs, 294, "MSAJApi.dll", "alljoyn_interfacedescription_setargdescription").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(iface, address(member), address(argName), address(description))

fun alljoyn_interfacedescription_setargdescription(iface: Long, member: CValuesRef<*>?, argName: CValuesRef<*>?, description: CValuesRef<*>?): Int = memScoped { alljoyn_interfacedescription_setargdescription(iface, member?.getPointer(this), argName?.getPointer(this), description?.getPointer(this)) }

fun alljoyn_interfacedescription_setargdescriptionforlanguage(iface: Long, member: CPointer<*>?, arg: CPointer<*>?, description: CPointer<*>?, languageTag: CPointer<*>?): Int = proc(procs, 295, "MSAJApi.dll", "alljoyn_interfacedescription_setargdescriptionforlanguage").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(iface, address(member), address(arg), address(description), address(languageTag))

fun alljoyn_interfacedescription_setargdescriptionforlanguage(iface: Long, member: CValuesRef<*>?, arg: CValuesRef<*>?, description: CValuesRef<*>?, languageTag: CValuesRef<*>?): Int = memScoped { alljoyn_interfacedescription_setargdescriptionforlanguage(iface, member?.getPointer(this), arg?.getPointer(this), description?.getPointer(this), languageTag?.getPointer(this)) }

fun alljoyn_interfacedescription_getargdescriptionforlanguage(iface: Long, member: CPointer<*>?, arg: CPointer<*>?, description: CPointer<*>?, maxLanguageLength: ULong, languageTag: CPointer<*>?): ULong = proc(procs, 296, "MSAJApi.dll", "alljoyn_interfacedescription_getargdescriptionforlanguage").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Long>>()!!(iface, address(member), address(arg), address(description), maxLanguageLength.toLong(), address(languageTag)).toULong()

fun alljoyn_interfacedescription_getargdescriptionforlanguage(iface: Long, member: CValuesRef<*>?, arg: CValuesRef<*>?, description: CValuesRef<*>?, maxLanguageLength: ULong, languageTag: CValuesRef<*>?): ULong = memScoped { alljoyn_interfacedescription_getargdescriptionforlanguage(iface, member?.getPointer(this), arg?.getPointer(this), description?.getPointer(this), maxLanguageLength, languageTag?.getPointer(this)) }

fun alljoyn_interfacedescription_setpropertydescription(iface: Long, name: CPointer<*>?, description: CPointer<*>?): Int = proc(procs, 297, "MSAJApi.dll", "alljoyn_interfacedescription_setpropertydescription").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(iface, address(name), address(description))

fun alljoyn_interfacedescription_setpropertydescription(iface: Long, name: CValuesRef<*>?, description: CValuesRef<*>?): Int = memScoped { alljoyn_interfacedescription_setpropertydescription(iface, name?.getPointer(this), description?.getPointer(this)) }

fun alljoyn_interfacedescription_setpropertydescriptionforlanguage(iface: Long, name: CPointer<*>?, description: CPointer<*>?, languageTag: CPointer<*>?): Int = proc(procs, 298, "MSAJApi.dll", "alljoyn_interfacedescription_setpropertydescriptionforlanguage").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(iface, address(name), address(description), address(languageTag))

fun alljoyn_interfacedescription_setpropertydescriptionforlanguage(iface: Long, name: CValuesRef<*>?, description: CValuesRef<*>?, languageTag: CValuesRef<*>?): Int = memScoped { alljoyn_interfacedescription_setpropertydescriptionforlanguage(iface, name?.getPointer(this), description?.getPointer(this), languageTag?.getPointer(this)) }

fun alljoyn_interfacedescription_getpropertydescriptionforlanguage(iface: Long, property: CPointer<*>?, description: CPointer<*>?, maxLanguageLength: ULong, languageTag: CPointer<*>?): ULong = proc(procs, 299, "MSAJApi.dll", "alljoyn_interfacedescription_getpropertydescriptionforlanguage").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Long>>()!!(iface, address(property), address(description), maxLanguageLength.toLong(), address(languageTag)).toULong()

fun alljoyn_interfacedescription_getpropertydescriptionforlanguage(iface: Long, property: CValuesRef<*>?, description: CValuesRef<*>?, maxLanguageLength: ULong, languageTag: CValuesRef<*>?): ULong = memScoped { alljoyn_interfacedescription_getpropertydescriptionforlanguage(iface, property?.getPointer(this), description?.getPointer(this), maxLanguageLength, languageTag?.getPointer(this)) }

fun alljoyn_interfacedescription_setdescriptiontranslationcallback(iface: Long, translationCallback: CPointer<*>?): Unit = proc(procs, 300, "MSAJApi.dll", "alljoyn_interfacedescription_setdescriptiontranslationcallback").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(iface, address(translationCallback))

fun alljoyn_interfacedescription_setdescriptiontranslationcallback(iface: Long, translationCallback: CValuesRef<*>?): Unit = memScoped { alljoyn_interfacedescription_setdescriptiontranslationcallback(iface, translationCallback?.getPointer(this)) }

fun alljoyn_interfacedescription_getdescriptiontranslationcallback(iface: Long): COpaquePointer? = proc(procs, 301, "MSAJApi.dll", "alljoyn_interfacedescription_getdescriptiontranslationcallback").toCPointer<CFunction<(Long) -> Long>>()!!(iface).toCPointer<COpaque>()

fun alljoyn_interfacedescription_hasdescription(iface: Long): Int = proc(procs, 302, "MSAJApi.dll", "alljoyn_interfacedescription_hasdescription").toCPointer<CFunction<(Long) -> Int>>()!!(iface)

fun alljoyn_interfacedescription_addargannotation(iface: Long, member: CPointer<*>?, argName: CPointer<*>?, name: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 303, "MSAJApi.dll", "alljoyn_interfacedescription_addargannotation").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(iface, address(member), address(argName), address(name), address(value0))

fun alljoyn_interfacedescription_addargannotation(iface: Long, member: CValuesRef<*>?, argName: CValuesRef<*>?, name: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { alljoyn_interfacedescription_addargannotation(iface, member?.getPointer(this), argName?.getPointer(this), name?.getPointer(this), value0?.getPointer(this)) }

fun alljoyn_interfacedescription_getmemberargannotation(iface: Long, member: CPointer<*>?, argName: CPointer<*>?, name: CPointer<*>?, value0: CPointer<*>?, value_size: CPointer<*>?): Int = proc(procs, 304, "MSAJApi.dll", "alljoyn_interfacedescription_getmemberargannotation").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(iface, address(member), address(argName), address(name), address(value0), address(value_size))

fun alljoyn_interfacedescription_getmemberargannotation(iface: Long, member: CValuesRef<*>?, argName: CValuesRef<*>?, name: CValuesRef<*>?, value0: CValuesRef<*>?, value_size: CValuesRef<*>?): Int = memScoped { alljoyn_interfacedescription_getmemberargannotation(iface, member?.getPointer(this), argName?.getPointer(this), name?.getPointer(this), value0?.getPointer(this), value_size?.getPointer(this)) }

fun alljoyn_interfacedescription_eql(one: Long, other: Long): Int = proc(procs, 305, "MSAJApi.dll", "alljoyn_interfacedescription_eql").toCPointer<CFunction<(Long, Long) -> Int>>()!!(one, other)

fun alljoyn_interfacedescription_member_eql(one: CValue<alljoyn_interfacedescription_member>, other: CValue<alljoyn_interfacedescription_member>): Int = memScoped { proc(procs, 306, "MSAJApi.dll", "alljoyn_interfacedescription_member_eql").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(one.getPointer(this), sizeOf<alljoyn_interfacedescription_member>()), byValue(other.getPointer(this), sizeOf<alljoyn_interfacedescription_member>())) }

fun alljoyn_interfacedescription_property_eql(one: CValue<alljoyn_interfacedescription_property>, other: CValue<alljoyn_interfacedescription_property>): Int = memScoped { proc(procs, 307, "MSAJApi.dll", "alljoyn_interfacedescription_property_eql").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(one.getPointer(this), sizeOf<alljoyn_interfacedescription_property>()), byValue(other.getPointer(this), sizeOf<alljoyn_interfacedescription_property>())) }

fun alljoyn_busobject_create(path: CPointer<*>?, isPlaceholder: Int, callbacks_in: CPointer<*>?, context_in: CPointer<*>?): Long = proc(procs, 308, "MSAJApi.dll", "alljoyn_busobject_create").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(path), isPlaceholder, address(callbacks_in), address(context_in))

fun alljoyn_busobject_create(path: CValuesRef<*>?, isPlaceholder: Int, callbacks_in: CValuesRef<*>?, context_in: CValuesRef<*>?): Long = memScoped { alljoyn_busobject_create(path?.getPointer(this), isPlaceholder, callbacks_in?.getPointer(this), context_in?.getPointer(this)) }

fun alljoyn_busobject_destroy(bus: Long): Unit = proc(procs, 309, "MSAJApi.dll", "alljoyn_busobject_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(bus)

fun alljoyn_busobject_getpath(bus: Long): COpaquePointer? = proc(procs, 310, "MSAJApi.dll", "alljoyn_busobject_getpath").toCPointer<CFunction<(Long) -> Long>>()!!(bus).toCPointer<COpaque>()

fun alljoyn_busobject_emitpropertychanged(bus: Long, ifcName: CPointer<*>?, propName: CPointer<*>?, `val`: Long, id: UInt): Unit = proc(procs, 311, "MSAJApi.dll", "alljoyn_busobject_emitpropertychanged").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Unit>>()!!(bus, address(ifcName), address(propName), `val`, id.toInt())

fun alljoyn_busobject_emitpropertychanged(bus: Long, ifcName: CValuesRef<*>?, propName: CValuesRef<*>?, `val`: Long, id: UInt): Unit = memScoped { alljoyn_busobject_emitpropertychanged(bus, ifcName?.getPointer(this), propName?.getPointer(this), `val`, id) }

fun alljoyn_busobject_emitpropertieschanged(bus: Long, ifcName: CPointer<*>?, propNames: CPointer<*>?, numProps: ULong, id: UInt): Unit = proc(procs, 312, "MSAJApi.dll", "alljoyn_busobject_emitpropertieschanged").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Unit>>()!!(bus, address(ifcName), address(propNames), numProps.toLong(), id.toInt())

fun alljoyn_busobject_emitpropertieschanged(bus: Long, ifcName: CValuesRef<*>?, propNames: CValuesRef<*>?, numProps: ULong, id: UInt): Unit = memScoped { alljoyn_busobject_emitpropertieschanged(bus, ifcName?.getPointer(this), propNames?.getPointer(this), numProps, id) }

fun alljoyn_busobject_getname(bus: Long, buffer: CPointer<*>?, bufferSz: ULong): ULong = proc(procs, 313, "MSAJApi.dll", "alljoyn_busobject_getname").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(bus, address(buffer), bufferSz.toLong()).toULong()

fun alljoyn_busobject_getname(bus: Long, buffer: CValuesRef<*>?, bufferSz: ULong): ULong = memScoped { alljoyn_busobject_getname(bus, buffer?.getPointer(this), bufferSz) }

fun alljoyn_busobject_addinterface(bus: Long, iface: Long): Int = proc(procs, 314, "MSAJApi.dll", "alljoyn_busobject_addinterface").toCPointer<CFunction<(Long, Long) -> Int>>()!!(bus, iface)

fun alljoyn_busobject_addmethodhandler(bus: Long, member: CValue<alljoyn_interfacedescription_member>, handler0: CPointer<*>?, context: CPointer<*>?): Int = memScoped { proc(procs, 315, "MSAJApi.dll", "alljoyn_busobject_addmethodhandler").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(bus, byValue(member.getPointer(this), sizeOf<alljoyn_interfacedescription_member>()), address(handler0), address(context)) }

fun alljoyn_busobject_addmethodhandler(bus: Long, member: CValue<alljoyn_interfacedescription_member>, handler0: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { alljoyn_busobject_addmethodhandler(bus, member, handler0?.getPointer(this), context?.getPointer(this)) }

fun alljoyn_busobject_addmethodhandlers(bus: Long, entries: CPointer<*>?, numEntries: ULong): Int = proc(procs, 316, "MSAJApi.dll", "alljoyn_busobject_addmethodhandlers").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(bus, address(entries), numEntries.toLong())

fun alljoyn_busobject_addmethodhandlers(bus: Long, entries: CValuesRef<*>?, numEntries: ULong): Int = memScoped { alljoyn_busobject_addmethodhandlers(bus, entries?.getPointer(this), numEntries) }

fun alljoyn_busobject_methodreply_args(bus: Long, msg: Long, args: Long, numArgs: ULong): Int = proc(procs, 317, "MSAJApi.dll", "alljoyn_busobject_methodreply_args").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(bus, msg, args, numArgs.toLong())

fun alljoyn_busobject_methodreply_err(bus: Long, msg: Long, error: CPointer<*>?, errorMessage: CPointer<*>?): Int = proc(procs, 318, "MSAJApi.dll", "alljoyn_busobject_methodreply_err").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(bus, msg, address(error), address(errorMessage))

fun alljoyn_busobject_methodreply_err(bus: Long, msg: Long, error: CValuesRef<*>?, errorMessage: CValuesRef<*>?): Int = memScoped { alljoyn_busobject_methodreply_err(bus, msg, error?.getPointer(this), errorMessage?.getPointer(this)) }

fun alljoyn_busobject_methodreply_status(bus: Long, msg: Long, status: Int): Int = proc(procs, 319, "MSAJApi.dll", "alljoyn_busobject_methodreply_status").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(bus, msg, status)

fun alljoyn_busobject_getbusattachment(bus: Long): Long = proc(procs, 320, "MSAJApi.dll", "alljoyn_busobject_getbusattachment").toCPointer<CFunction<(Long) -> Long>>()!!(bus)

fun alljoyn_busobject_signal(bus: Long, destination: CPointer<*>?, sessionId: UInt, signal: CValue<alljoyn_interfacedescription_member>, args: Long, numArgs: ULong, timeToLive: UShort, flags: UByte, msg: Long): Int = memScoped { proc(procs, 321, "MSAJApi.dll", "alljoyn_busobject_signal").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Int, Int, Long) -> Int>>()!!(bus, address(destination), sessionId.toInt(), byValue(signal.getPointer(this), sizeOf<alljoyn_interfacedescription_member>()), args, numArgs.toLong(), timeToLive.toInt(), flags.toInt(), msg) }

fun alljoyn_busobject_signal(bus: Long, destination: CValuesRef<*>?, sessionId: UInt, signal: CValue<alljoyn_interfacedescription_member>, args: Long, numArgs: ULong, timeToLive: UShort, flags: UByte, msg: Long): Int = memScoped { alljoyn_busobject_signal(bus, destination?.getPointer(this), sessionId, signal, args, numArgs, timeToLive, flags, msg) }

fun alljoyn_busobject_cancelsessionlessmessage_serial(bus: Long, serialNumber: UInt): Int = proc(procs, 322, "MSAJApi.dll", "alljoyn_busobject_cancelsessionlessmessage_serial").toCPointer<CFunction<(Long, Int) -> Int>>()!!(bus, serialNumber.toInt())

fun alljoyn_busobject_cancelsessionlessmessage(bus: Long, msg: Long): Int = proc(procs, 323, "MSAJApi.dll", "alljoyn_busobject_cancelsessionlessmessage").toCPointer<CFunction<(Long, Long) -> Int>>()!!(bus, msg)

fun alljoyn_busobject_issecure(bus: Long): Int = proc(procs, 324, "MSAJApi.dll", "alljoyn_busobject_issecure").toCPointer<CFunction<(Long) -> Int>>()!!(bus)

fun alljoyn_busobject_getannouncedinterfacenames(bus: Long, interfaces: CPointer<*>?, numInterfaces: ULong): ULong = proc(procs, 325, "MSAJApi.dll", "alljoyn_busobject_getannouncedinterfacenames").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(bus, address(interfaces), numInterfaces.toLong()).toULong()

fun alljoyn_busobject_getannouncedinterfacenames(bus: Long, interfaces: CValuesRef<*>?, numInterfaces: ULong): ULong = memScoped { alljoyn_busobject_getannouncedinterfacenames(bus, interfaces?.getPointer(this), numInterfaces) }

fun alljoyn_busobject_setannounceflag(bus: Long, iface: Long, isAnnounced: Int): Int = proc(procs, 326, "MSAJApi.dll", "alljoyn_busobject_setannounceflag").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(bus, iface, isAnnounced)

fun alljoyn_busobject_addinterface_announced(bus: Long, iface: Long): Int = proc(procs, 327, "MSAJApi.dll", "alljoyn_busobject_addinterface_announced").toCPointer<CFunction<(Long, Long) -> Int>>()!!(bus, iface)

fun alljoyn_proxybusobject_create(bus: Long, service: CPointer<*>?, path: CPointer<*>?, sessionId: UInt): Long = proc(procs, 328, "MSAJApi.dll", "alljoyn_proxybusobject_create").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(bus, address(service), address(path), sessionId.toInt())

fun alljoyn_proxybusobject_create(bus: Long, service: CValuesRef<*>?, path: CValuesRef<*>?, sessionId: UInt): Long = memScoped { alljoyn_proxybusobject_create(bus, service?.getPointer(this), path?.getPointer(this), sessionId) }

fun alljoyn_proxybusobject_create_secure(bus: Long, service: CPointer<*>?, path: CPointer<*>?, sessionId: UInt): Long = proc(procs, 329, "MSAJApi.dll", "alljoyn_proxybusobject_create_secure").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(bus, address(service), address(path), sessionId.toInt())

fun alljoyn_proxybusobject_create_secure(bus: Long, service: CValuesRef<*>?, path: CValuesRef<*>?, sessionId: UInt): Long = memScoped { alljoyn_proxybusobject_create_secure(bus, service?.getPointer(this), path?.getPointer(this), sessionId) }

fun alljoyn_proxybusobject_destroy(proxyObj: Long): Unit = proc(procs, 330, "MSAJApi.dll", "alljoyn_proxybusobject_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(proxyObj)

fun alljoyn_proxybusobject_addinterface(proxyObj: Long, iface: Long): Int = proc(procs, 331, "MSAJApi.dll", "alljoyn_proxybusobject_addinterface").toCPointer<CFunction<(Long, Long) -> Int>>()!!(proxyObj, iface)

fun alljoyn_proxybusobject_addinterface_by_name(proxyObj: Long, name: CPointer<*>?): Int = proc(procs, 332, "MSAJApi.dll", "alljoyn_proxybusobject_addinterface_by_name").toCPointer<CFunction<(Long, Long) -> Int>>()!!(proxyObj, address(name))

fun alljoyn_proxybusobject_addinterface_by_name(proxyObj: Long, name: CValuesRef<*>?): Int = memScoped { alljoyn_proxybusobject_addinterface_by_name(proxyObj, name?.getPointer(this)) }

fun alljoyn_proxybusobject_getchildren(proxyObj: Long, children: CPointer<*>?, numChildren: ULong): ULong = proc(procs, 333, "MSAJApi.dll", "alljoyn_proxybusobject_getchildren").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(proxyObj, address(children), numChildren.toLong()).toULong()

fun alljoyn_proxybusobject_getchildren(proxyObj: Long, children: CValuesRef<*>?, numChildren: ULong): ULong = memScoped { alljoyn_proxybusobject_getchildren(proxyObj, children?.getPointer(this), numChildren) }

fun alljoyn_proxybusobject_getchild(proxyObj: Long, path: CPointer<*>?): Long = proc(procs, 334, "MSAJApi.dll", "alljoyn_proxybusobject_getchild").toCPointer<CFunction<(Long, Long) -> Long>>()!!(proxyObj, address(path))

fun alljoyn_proxybusobject_getchild(proxyObj: Long, path: CValuesRef<*>?): Long = memScoped { alljoyn_proxybusobject_getchild(proxyObj, path?.getPointer(this)) }

fun alljoyn_proxybusobject_addchild(proxyObj: Long, child: Long): Int = proc(procs, 335, "MSAJApi.dll", "alljoyn_proxybusobject_addchild").toCPointer<CFunction<(Long, Long) -> Int>>()!!(proxyObj, child)

fun alljoyn_proxybusobject_removechild(proxyObj: Long, path: CPointer<*>?): Int = proc(procs, 336, "MSAJApi.dll", "alljoyn_proxybusobject_removechild").toCPointer<CFunction<(Long, Long) -> Int>>()!!(proxyObj, address(path))

fun alljoyn_proxybusobject_removechild(proxyObj: Long, path: CValuesRef<*>?): Int = memScoped { alljoyn_proxybusobject_removechild(proxyObj, path?.getPointer(this)) }

fun alljoyn_proxybusobject_introspectremoteobject(proxyObj: Long): Int = proc(procs, 337, "MSAJApi.dll", "alljoyn_proxybusobject_introspectremoteobject").toCPointer<CFunction<(Long) -> Int>>()!!(proxyObj)

fun alljoyn_proxybusobject_introspectremoteobjectasync(proxyObj: Long, callback: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 338, "MSAJApi.dll", "alljoyn_proxybusobject_introspectremoteobjectasync").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(proxyObj, address(callback), address(context))

fun alljoyn_proxybusobject_introspectremoteobjectasync(proxyObj: Long, callback: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { alljoyn_proxybusobject_introspectremoteobjectasync(proxyObj, callback?.getPointer(this), context?.getPointer(this)) }

fun alljoyn_proxybusobject_getproperty(proxyObj: Long, iface: CPointer<*>?, property: CPointer<*>?, value0: Long): Int = proc(procs, 339, "MSAJApi.dll", "alljoyn_proxybusobject_getproperty").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(proxyObj, address(iface), address(property), value0)

fun alljoyn_proxybusobject_getproperty(proxyObj: Long, iface: CValuesRef<*>?, property: CValuesRef<*>?, value0: Long): Int = memScoped { alljoyn_proxybusobject_getproperty(proxyObj, iface?.getPointer(this), property?.getPointer(this), value0) }

fun alljoyn_proxybusobject_getpropertyasync(proxyObj: Long, iface: CPointer<*>?, property: CPointer<*>?, callback: CPointer<*>?, timeout: UInt, context: CPointer<*>?): Int = proc(procs, 340, "MSAJApi.dll", "alljoyn_proxybusobject_getpropertyasync").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(proxyObj, address(iface), address(property), address(callback), timeout.toInt(), address(context))

fun alljoyn_proxybusobject_getpropertyasync(proxyObj: Long, iface: CValuesRef<*>?, property: CValuesRef<*>?, callback: CValuesRef<*>?, timeout: UInt, context: CValuesRef<*>?): Int = memScoped { alljoyn_proxybusobject_getpropertyasync(proxyObj, iface?.getPointer(this), property?.getPointer(this), callback?.getPointer(this), timeout, context?.getPointer(this)) }

fun alljoyn_proxybusobject_getallproperties(proxyObj: Long, iface: CPointer<*>?, values: Long): Int = proc(procs, 341, "MSAJApi.dll", "alljoyn_proxybusobject_getallproperties").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(proxyObj, address(iface), values)

fun alljoyn_proxybusobject_getallproperties(proxyObj: Long, iface: CValuesRef<*>?, values: Long): Int = memScoped { alljoyn_proxybusobject_getallproperties(proxyObj, iface?.getPointer(this), values) }

fun alljoyn_proxybusobject_getallpropertiesasync(proxyObj: Long, iface: CPointer<*>?, callback: CPointer<*>?, timeout: UInt, context: CPointer<*>?): Int = proc(procs, 342, "MSAJApi.dll", "alljoyn_proxybusobject_getallpropertiesasync").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(proxyObj, address(iface), address(callback), timeout.toInt(), address(context))

fun alljoyn_proxybusobject_getallpropertiesasync(proxyObj: Long, iface: CValuesRef<*>?, callback: CValuesRef<*>?, timeout: UInt, context: CValuesRef<*>?): Int = memScoped { alljoyn_proxybusobject_getallpropertiesasync(proxyObj, iface?.getPointer(this), callback?.getPointer(this), timeout, context?.getPointer(this)) }

fun alljoyn_proxybusobject_setproperty(proxyObj: Long, iface: CPointer<*>?, property: CPointer<*>?, value0: Long): Int = proc(procs, 343, "MSAJApi.dll", "alljoyn_proxybusobject_setproperty").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(proxyObj, address(iface), address(property), value0)

fun alljoyn_proxybusobject_setproperty(proxyObj: Long, iface: CValuesRef<*>?, property: CValuesRef<*>?, value0: Long): Int = memScoped { alljoyn_proxybusobject_setproperty(proxyObj, iface?.getPointer(this), property?.getPointer(this), value0) }

fun alljoyn_proxybusobject_registerpropertieschangedlistener(proxyObj: Long, iface: CPointer<*>?, properties: CPointer<*>?, numProperties: ULong, callback: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 344, "MSAJApi.dll", "alljoyn_proxybusobject_registerpropertieschangedlistener").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(proxyObj, address(iface), address(properties), numProperties.toLong(), address(callback), address(context))

fun alljoyn_proxybusobject_registerpropertieschangedlistener(proxyObj: Long, iface: CValuesRef<*>?, properties: CValuesRef<*>?, numProperties: ULong, callback: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { alljoyn_proxybusobject_registerpropertieschangedlistener(proxyObj, iface?.getPointer(this), properties?.getPointer(this), numProperties, callback?.getPointer(this), context?.getPointer(this)) }

fun alljoyn_proxybusobject_unregisterpropertieschangedlistener(proxyObj: Long, iface: CPointer<*>?, callback: CPointer<*>?): Int = proc(procs, 345, "MSAJApi.dll", "alljoyn_proxybusobject_unregisterpropertieschangedlistener").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(proxyObj, address(iface), address(callback))

fun alljoyn_proxybusobject_unregisterpropertieschangedlistener(proxyObj: Long, iface: CValuesRef<*>?, callback: CValuesRef<*>?): Int = memScoped { alljoyn_proxybusobject_unregisterpropertieschangedlistener(proxyObj, iface?.getPointer(this), callback?.getPointer(this)) }

fun alljoyn_proxybusobject_setpropertyasync(proxyObj: Long, iface: CPointer<*>?, property: CPointer<*>?, value0: Long, callback: CPointer<*>?, timeout: UInt, context: CPointer<*>?): Int = proc(procs, 346, "MSAJApi.dll", "alljoyn_proxybusobject_setpropertyasync").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(proxyObj, address(iface), address(property), value0, address(callback), timeout.toInt(), address(context))

fun alljoyn_proxybusobject_setpropertyasync(proxyObj: Long, iface: CValuesRef<*>?, property: CValuesRef<*>?, value0: Long, callback: CValuesRef<*>?, timeout: UInt, context: CValuesRef<*>?): Int = memScoped { alljoyn_proxybusobject_setpropertyasync(proxyObj, iface?.getPointer(this), property?.getPointer(this), value0, callback?.getPointer(this), timeout, context?.getPointer(this)) }

fun alljoyn_proxybusobject_methodcall(proxyObj: Long, ifaceName: CPointer<*>?, methodName: CPointer<*>?, args: Long, numArgs: ULong, replyMsg: Long, timeout: UInt, flags: UByte): Int = proc(procs, 347, "MSAJApi.dll", "alljoyn_proxybusobject_methodcall").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(proxyObj, address(ifaceName), address(methodName), args, numArgs.toLong(), replyMsg, timeout.toInt(), flags.toInt())

fun alljoyn_proxybusobject_methodcall(proxyObj: Long, ifaceName: CValuesRef<*>?, methodName: CValuesRef<*>?, args: Long, numArgs: ULong, replyMsg: Long, timeout: UInt, flags: UByte): Int = memScoped { alljoyn_proxybusobject_methodcall(proxyObj, ifaceName?.getPointer(this), methodName?.getPointer(this), args, numArgs, replyMsg, timeout, flags) }

fun alljoyn_proxybusobject_methodcall_member(proxyObj: Long, method0: CValue<alljoyn_interfacedescription_member>, args: Long, numArgs: ULong, replyMsg: Long, timeout: UInt, flags: UByte): Int = memScoped { proc(procs, 348, "MSAJApi.dll", "alljoyn_proxybusobject_methodcall_member").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(proxyObj, byValue(method0.getPointer(this), sizeOf<alljoyn_interfacedescription_member>()), args, numArgs.toLong(), replyMsg, timeout.toInt(), flags.toInt()) }

fun alljoyn_proxybusobject_methodcall_noreply(proxyObj: Long, ifaceName: CPointer<*>?, methodName: CPointer<*>?, args: Long, numArgs: ULong, flags: UByte): Int = proc(procs, 349, "MSAJApi.dll", "alljoyn_proxybusobject_methodcall_noreply").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(proxyObj, address(ifaceName), address(methodName), args, numArgs.toLong(), flags.toInt())

fun alljoyn_proxybusobject_methodcall_noreply(proxyObj: Long, ifaceName: CValuesRef<*>?, methodName: CValuesRef<*>?, args: Long, numArgs: ULong, flags: UByte): Int = memScoped { alljoyn_proxybusobject_methodcall_noreply(proxyObj, ifaceName?.getPointer(this), methodName?.getPointer(this), args, numArgs, flags) }

fun alljoyn_proxybusobject_methodcall_member_noreply(proxyObj: Long, method0: CValue<alljoyn_interfacedescription_member>, args: Long, numArgs: ULong, flags: UByte): Int = memScoped { proc(procs, 350, "MSAJApi.dll", "alljoyn_proxybusobject_methodcall_member_noreply").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(proxyObj, byValue(method0.getPointer(this), sizeOf<alljoyn_interfacedescription_member>()), args, numArgs.toLong(), flags.toInt()) }

fun alljoyn_proxybusobject_methodcallasync(proxyObj: Long, ifaceName: CPointer<*>?, methodName: CPointer<*>?, replyFunc: CPointer<*>?, args: Long, numArgs: ULong, context: CPointer<*>?, timeout: UInt, flags: UByte): Int = proc(procs, 351, "MSAJApi.dll", "alljoyn_proxybusobject_methodcallasync").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(proxyObj, address(ifaceName), address(methodName), address(replyFunc), args, numArgs.toLong(), address(context), timeout.toInt(), flags.toInt())

fun alljoyn_proxybusobject_methodcallasync(proxyObj: Long, ifaceName: CValuesRef<*>?, methodName: CValuesRef<*>?, replyFunc: CValuesRef<*>?, args: Long, numArgs: ULong, context: CValuesRef<*>?, timeout: UInt, flags: UByte): Int = memScoped { alljoyn_proxybusobject_methodcallasync(proxyObj, ifaceName?.getPointer(this), methodName?.getPointer(this), replyFunc?.getPointer(this), args, numArgs, context?.getPointer(this), timeout, flags) }

fun alljoyn_proxybusobject_methodcallasync_member(proxyObj: Long, method0: CValue<alljoyn_interfacedescription_member>, replyFunc: CPointer<*>?, args: Long, numArgs: ULong, context: CPointer<*>?, timeout: UInt, flags: UByte): Int = memScoped { proc(procs, 352, "MSAJApi.dll", "alljoyn_proxybusobject_methodcallasync_member").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(proxyObj, byValue(method0.getPointer(this), sizeOf<alljoyn_interfacedescription_member>()), address(replyFunc), args, numArgs.toLong(), address(context), timeout.toInt(), flags.toInt()) }

fun alljoyn_proxybusobject_methodcallasync_member(proxyObj: Long, method0: CValue<alljoyn_interfacedescription_member>, replyFunc: CValuesRef<*>?, args: Long, numArgs: ULong, context: CValuesRef<*>?, timeout: UInt, flags: UByte): Int = memScoped { alljoyn_proxybusobject_methodcallasync_member(proxyObj, method0, replyFunc?.getPointer(this), args, numArgs, context?.getPointer(this), timeout, flags) }

fun alljoyn_proxybusobject_parsexml(proxyObj: Long, xml: CPointer<*>?, identifier: CPointer<*>?): Int = proc(procs, 353, "MSAJApi.dll", "alljoyn_proxybusobject_parsexml").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(proxyObj, address(xml), address(identifier))

fun alljoyn_proxybusobject_parsexml(proxyObj: Long, xml: CValuesRef<*>?, identifier: CValuesRef<*>?): Int = memScoped { alljoyn_proxybusobject_parsexml(proxyObj, xml?.getPointer(this), identifier?.getPointer(this)) }

fun alljoyn_proxybusobject_secureconnection(proxyObj: Long, forceAuth: Int): Int = proc(procs, 354, "MSAJApi.dll", "alljoyn_proxybusobject_secureconnection").toCPointer<CFunction<(Long, Int) -> Int>>()!!(proxyObj, forceAuth)

fun alljoyn_proxybusobject_secureconnectionasync(proxyObj: Long, forceAuth: Int): Int = proc(procs, 355, "MSAJApi.dll", "alljoyn_proxybusobject_secureconnectionasync").toCPointer<CFunction<(Long, Int) -> Int>>()!!(proxyObj, forceAuth)

fun alljoyn_proxybusobject_getinterface(proxyObj: Long, iface: CPointer<*>?): Long = proc(procs, 356, "MSAJApi.dll", "alljoyn_proxybusobject_getinterface").toCPointer<CFunction<(Long, Long) -> Long>>()!!(proxyObj, address(iface))

fun alljoyn_proxybusobject_getinterface(proxyObj: Long, iface: CValuesRef<*>?): Long = memScoped { alljoyn_proxybusobject_getinterface(proxyObj, iface?.getPointer(this)) }

fun alljoyn_proxybusobject_getinterfaces(proxyObj: Long, ifaces: CPointer<*>?, numIfaces: ULong): ULong = proc(procs, 357, "MSAJApi.dll", "alljoyn_proxybusobject_getinterfaces").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(proxyObj, address(ifaces), numIfaces.toLong()).toULong()

fun alljoyn_proxybusobject_getinterfaces(proxyObj: Long, ifaces: CValuesRef<*>?, numIfaces: ULong): ULong = memScoped { alljoyn_proxybusobject_getinterfaces(proxyObj, ifaces?.getPointer(this), numIfaces) }

fun alljoyn_proxybusobject_getpath(proxyObj: Long): COpaquePointer? = proc(procs, 358, "MSAJApi.dll", "alljoyn_proxybusobject_getpath").toCPointer<CFunction<(Long) -> Long>>()!!(proxyObj).toCPointer<COpaque>()

fun alljoyn_proxybusobject_getservicename(proxyObj: Long): COpaquePointer? = proc(procs, 359, "MSAJApi.dll", "alljoyn_proxybusobject_getservicename").toCPointer<CFunction<(Long) -> Long>>()!!(proxyObj).toCPointer<COpaque>()

fun alljoyn_proxybusobject_getuniquename(proxyObj: Long): COpaquePointer? = proc(procs, 360, "MSAJApi.dll", "alljoyn_proxybusobject_getuniquename").toCPointer<CFunction<(Long) -> Long>>()!!(proxyObj).toCPointer<COpaque>()

fun alljoyn_proxybusobject_getsessionid(proxyObj: Long): UInt = proc(procs, 361, "MSAJApi.dll", "alljoyn_proxybusobject_getsessionid").toCPointer<CFunction<(Long) -> Int>>()!!(proxyObj).toUInt()

fun alljoyn_proxybusobject_implementsinterface(proxyObj: Long, iface: CPointer<*>?): Int = proc(procs, 362, "MSAJApi.dll", "alljoyn_proxybusobject_implementsinterface").toCPointer<CFunction<(Long, Long) -> Int>>()!!(proxyObj, address(iface))

fun alljoyn_proxybusobject_implementsinterface(proxyObj: Long, iface: CValuesRef<*>?): Int = memScoped { alljoyn_proxybusobject_implementsinterface(proxyObj, iface?.getPointer(this)) }

fun alljoyn_proxybusobject_copy(source: Long): Long = proc(procs, 363, "MSAJApi.dll", "alljoyn_proxybusobject_copy").toCPointer<CFunction<(Long) -> Long>>()!!(source)

fun alljoyn_proxybusobject_isvalid(proxyObj: Long): Int = proc(procs, 364, "MSAJApi.dll", "alljoyn_proxybusobject_isvalid").toCPointer<CFunction<(Long) -> Int>>()!!(proxyObj)

fun alljoyn_proxybusobject_issecure(proxyObj: Long): Int = proc(procs, 365, "MSAJApi.dll", "alljoyn_proxybusobject_issecure").toCPointer<CFunction<(Long) -> Int>>()!!(proxyObj)

fun alljoyn_proxybusobject_enablepropertycaching(proxyObj: Long): Unit = proc(procs, 366, "MSAJApi.dll", "alljoyn_proxybusobject_enablepropertycaching").toCPointer<CFunction<(Long) -> Unit>>()!!(proxyObj)

fun alljoyn_permissionconfigurationlistener_create(callbacks: CPointer<*>?, context: CPointer<*>?): Long = proc(procs, 367, "MSAJApi.dll", "alljoyn_permissionconfigurationlistener_create").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(callbacks), address(context))

fun alljoyn_permissionconfigurationlistener_create(callbacks: CValuesRef<*>?, context: CValuesRef<*>?): Long = memScoped { alljoyn_permissionconfigurationlistener_create(callbacks?.getPointer(this), context?.getPointer(this)) }

fun alljoyn_permissionconfigurationlistener_destroy(listener: Long): Unit = proc(procs, 368, "MSAJApi.dll", "alljoyn_permissionconfigurationlistener_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(listener)

fun alljoyn_sessionlistener_create(callbacks: CPointer<*>?, context: CPointer<*>?): Long = proc(procs, 369, "MSAJApi.dll", "alljoyn_sessionlistener_create").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(callbacks), address(context))

fun alljoyn_sessionlistener_create(callbacks: CValuesRef<*>?, context: CValuesRef<*>?): Long = memScoped { alljoyn_sessionlistener_create(callbacks?.getPointer(this), context?.getPointer(this)) }

fun alljoyn_sessionlistener_destroy(listener: Long): Unit = proc(procs, 370, "MSAJApi.dll", "alljoyn_sessionlistener_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(listener)

fun alljoyn_sessionportlistener_create(callbacks: CPointer<*>?, context: CPointer<*>?): Long = proc(procs, 371, "MSAJApi.dll", "alljoyn_sessionportlistener_create").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(callbacks), address(context))

fun alljoyn_sessionportlistener_create(callbacks: CValuesRef<*>?, context: CValuesRef<*>?): Long = memScoped { alljoyn_sessionportlistener_create(callbacks?.getPointer(this), context?.getPointer(this)) }

fun alljoyn_sessionportlistener_destroy(listener: Long): Unit = proc(procs, 372, "MSAJApi.dll", "alljoyn_sessionportlistener_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(listener)

fun alljoyn_aboutlistener_create(callback: CPointer<*>?, context: CPointer<*>?): Long = proc(procs, 373, "MSAJApi.dll", "alljoyn_aboutlistener_create").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(callback), address(context))

fun alljoyn_aboutlistener_create(callback: CValuesRef<*>?, context: CValuesRef<*>?): Long = memScoped { alljoyn_aboutlistener_create(callback?.getPointer(this), context?.getPointer(this)) }

fun alljoyn_aboutlistener_destroy(listener: Long): Unit = proc(procs, 374, "MSAJApi.dll", "alljoyn_aboutlistener_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(listener)

fun alljoyn_busattachment_create(applicationName: CPointer<*>?, allowRemoteMessages: Int): Long = proc(procs, 375, "MSAJApi.dll", "alljoyn_busattachment_create").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(applicationName), allowRemoteMessages)

fun alljoyn_busattachment_create(applicationName: CValuesRef<*>?, allowRemoteMessages: Int): Long = memScoped { alljoyn_busattachment_create(applicationName?.getPointer(this), allowRemoteMessages) }

fun alljoyn_busattachment_create_concurrency(applicationName: CPointer<*>?, allowRemoteMessages: Int, concurrency: UInt): Long = proc(procs, 376, "MSAJApi.dll", "alljoyn_busattachment_create_concurrency").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(applicationName), allowRemoteMessages, concurrency.toInt())

fun alljoyn_busattachment_create_concurrency(applicationName: CValuesRef<*>?, allowRemoteMessages: Int, concurrency: UInt): Long = memScoped { alljoyn_busattachment_create_concurrency(applicationName?.getPointer(this), allowRemoteMessages, concurrency) }

fun alljoyn_busattachment_destroy(bus: Long): Unit = proc(procs, 377, "MSAJApi.dll", "alljoyn_busattachment_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(bus)

fun alljoyn_busattachment_start(bus: Long): Int = proc(procs, 378, "MSAJApi.dll", "alljoyn_busattachment_start").toCPointer<CFunction<(Long) -> Int>>()!!(bus)

fun alljoyn_busattachment_stop(bus: Long): Int = proc(procs, 379, "MSAJApi.dll", "alljoyn_busattachment_stop").toCPointer<CFunction<(Long) -> Int>>()!!(bus)

fun alljoyn_busattachment_join(bus: Long): Int = proc(procs, 380, "MSAJApi.dll", "alljoyn_busattachment_join").toCPointer<CFunction<(Long) -> Int>>()!!(bus)

fun alljoyn_busattachment_getconcurrency(bus: Long): UInt = proc(procs, 381, "MSAJApi.dll", "alljoyn_busattachment_getconcurrency").toCPointer<CFunction<(Long) -> Int>>()!!(bus).toUInt()

fun alljoyn_busattachment_getconnectspec(bus: Long): COpaquePointer? = proc(procs, 382, "MSAJApi.dll", "alljoyn_busattachment_getconnectspec").toCPointer<CFunction<(Long) -> Long>>()!!(bus).toCPointer<COpaque>()

fun alljoyn_busattachment_enableconcurrentcallbacks(bus: Long): Unit = proc(procs, 383, "MSAJApi.dll", "alljoyn_busattachment_enableconcurrentcallbacks").toCPointer<CFunction<(Long) -> Unit>>()!!(bus)

fun alljoyn_busattachment_createinterface(bus: Long, name: CPointer<*>?, iface: CPointer<*>?): Int = proc(procs, 384, "MSAJApi.dll", "alljoyn_busattachment_createinterface").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(bus, address(name), address(iface))

fun alljoyn_busattachment_createinterface(bus: Long, name: CValuesRef<*>?, iface: CValuesRef<*>?): Int = memScoped { alljoyn_busattachment_createinterface(bus, name?.getPointer(this), iface?.getPointer(this)) }

fun alljoyn_busattachment_createinterface_secure(bus: Long, name: CPointer<*>?, iface: CPointer<*>?, secPolicy: Int): Int = proc(procs, 385, "MSAJApi.dll", "alljoyn_busattachment_createinterface_secure").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(bus, address(name), address(iface), secPolicy)

fun alljoyn_busattachment_createinterface_secure(bus: Long, name: CValuesRef<*>?, iface: CValuesRef<*>?, secPolicy: Int): Int = memScoped { alljoyn_busattachment_createinterface_secure(bus, name?.getPointer(this), iface?.getPointer(this), secPolicy) }

fun alljoyn_busattachment_connect(bus: Long, connectSpec: CPointer<*>?): Int = proc(procs, 386, "MSAJApi.dll", "alljoyn_busattachment_connect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(bus, address(connectSpec))

fun alljoyn_busattachment_connect(bus: Long, connectSpec: CValuesRef<*>?): Int = memScoped { alljoyn_busattachment_connect(bus, connectSpec?.getPointer(this)) }

fun alljoyn_busattachment_registerbuslistener(bus: Long, listener: Long): Unit = proc(procs, 387, "MSAJApi.dll", "alljoyn_busattachment_registerbuslistener").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(bus, listener)

fun alljoyn_busattachment_unregisterbuslistener(bus: Long, listener: Long): Unit = proc(procs, 388, "MSAJApi.dll", "alljoyn_busattachment_unregisterbuslistener").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(bus, listener)

fun alljoyn_busattachment_findadvertisedname(bus: Long, namePrefix: CPointer<*>?): Int = proc(procs, 389, "MSAJApi.dll", "alljoyn_busattachment_findadvertisedname").toCPointer<CFunction<(Long, Long) -> Int>>()!!(bus, address(namePrefix))

fun alljoyn_busattachment_findadvertisedname(bus: Long, namePrefix: CValuesRef<*>?): Int = memScoped { alljoyn_busattachment_findadvertisedname(bus, namePrefix?.getPointer(this)) }

fun alljoyn_busattachment_findadvertisednamebytransport(bus: Long, namePrefix: CPointer<*>?, transports: UShort): Int = proc(procs, 390, "MSAJApi.dll", "alljoyn_busattachment_findadvertisednamebytransport").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(bus, address(namePrefix), transports.toInt())

fun alljoyn_busattachment_findadvertisednamebytransport(bus: Long, namePrefix: CValuesRef<*>?, transports: UShort): Int = memScoped { alljoyn_busattachment_findadvertisednamebytransport(bus, namePrefix?.getPointer(this), transports) }

fun alljoyn_busattachment_cancelfindadvertisedname(bus: Long, namePrefix: CPointer<*>?): Int = proc(procs, 391, "MSAJApi.dll", "alljoyn_busattachment_cancelfindadvertisedname").toCPointer<CFunction<(Long, Long) -> Int>>()!!(bus, address(namePrefix))

fun alljoyn_busattachment_cancelfindadvertisedname(bus: Long, namePrefix: CValuesRef<*>?): Int = memScoped { alljoyn_busattachment_cancelfindadvertisedname(bus, namePrefix?.getPointer(this)) }

fun alljoyn_busattachment_cancelfindadvertisednamebytransport(bus: Long, namePrefix: CPointer<*>?, transports: UShort): Int = proc(procs, 392, "MSAJApi.dll", "alljoyn_busattachment_cancelfindadvertisednamebytransport").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(bus, address(namePrefix), transports.toInt())

fun alljoyn_busattachment_cancelfindadvertisednamebytransport(bus: Long, namePrefix: CValuesRef<*>?, transports: UShort): Int = memScoped { alljoyn_busattachment_cancelfindadvertisednamebytransport(bus, namePrefix?.getPointer(this), transports) }

fun alljoyn_busattachment_advertisename(bus: Long, name: CPointer<*>?, transports: UShort): Int = proc(procs, 393, "MSAJApi.dll", "alljoyn_busattachment_advertisename").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(bus, address(name), transports.toInt())

fun alljoyn_busattachment_advertisename(bus: Long, name: CValuesRef<*>?, transports: UShort): Int = memScoped { alljoyn_busattachment_advertisename(bus, name?.getPointer(this), transports) }

fun alljoyn_busattachment_canceladvertisename(bus: Long, name: CPointer<*>?, transports: UShort): Int = proc(procs, 394, "MSAJApi.dll", "alljoyn_busattachment_canceladvertisename").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(bus, address(name), transports.toInt())

fun alljoyn_busattachment_canceladvertisename(bus: Long, name: CValuesRef<*>?, transports: UShort): Int = memScoped { alljoyn_busattachment_canceladvertisename(bus, name?.getPointer(this), transports) }

fun alljoyn_busattachment_getinterface(bus: Long, name: CPointer<*>?): Long = proc(procs, 395, "MSAJApi.dll", "alljoyn_busattachment_getinterface").toCPointer<CFunction<(Long, Long) -> Long>>()!!(bus, address(name))

fun alljoyn_busattachment_getinterface(bus: Long, name: CValuesRef<*>?): Long = memScoped { alljoyn_busattachment_getinterface(bus, name?.getPointer(this)) }

fun alljoyn_busattachment_joinsession(bus: Long, sessionHost: CPointer<*>?, sessionPort: UShort, listener: Long, sessionId: CPointer<*>?, opts: Long): Int = proc(procs, 396, "MSAJApi.dll", "alljoyn_busattachment_joinsession").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(bus, address(sessionHost), sessionPort.toInt(), listener, address(sessionId), opts)

fun alljoyn_busattachment_joinsession(bus: Long, sessionHost: CValuesRef<*>?, sessionPort: UShort, listener: Long, sessionId: CValuesRef<*>?, opts: Long): Int = memScoped { alljoyn_busattachment_joinsession(bus, sessionHost?.getPointer(this), sessionPort, listener, sessionId?.getPointer(this), opts) }

fun alljoyn_busattachment_joinsessionasync(bus: Long, sessionHost: CPointer<*>?, sessionPort: UShort, listener: Long, opts: Long, callback: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 397, "MSAJApi.dll", "alljoyn_busattachment_joinsessionasync").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(bus, address(sessionHost), sessionPort.toInt(), listener, opts, address(callback), address(context))

fun alljoyn_busattachment_joinsessionasync(bus: Long, sessionHost: CValuesRef<*>?, sessionPort: UShort, listener: Long, opts: Long, callback: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { alljoyn_busattachment_joinsessionasync(bus, sessionHost?.getPointer(this), sessionPort, listener, opts, callback?.getPointer(this), context?.getPointer(this)) }

fun alljoyn_busattachment_registerbusobject(bus: Long, obj: Long): Int = proc(procs, 398, "MSAJApi.dll", "alljoyn_busattachment_registerbusobject").toCPointer<CFunction<(Long, Long) -> Int>>()!!(bus, obj)

fun alljoyn_busattachment_registerbusobject_secure(bus: Long, obj: Long): Int = proc(procs, 399, "MSAJApi.dll", "alljoyn_busattachment_registerbusobject_secure").toCPointer<CFunction<(Long, Long) -> Int>>()!!(bus, obj)

fun alljoyn_busattachment_unregisterbusobject(bus: Long, `object`: Long): Unit = proc(procs, 400, "MSAJApi.dll", "alljoyn_busattachment_unregisterbusobject").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(bus, `object`)

fun alljoyn_busattachment_requestname(bus: Long, requestedName: CPointer<*>?, flags: UInt): Int = proc(procs, 401, "MSAJApi.dll", "alljoyn_busattachment_requestname").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(bus, address(requestedName), flags.toInt())

fun alljoyn_busattachment_requestname(bus: Long, requestedName: CValuesRef<*>?, flags: UInt): Int = memScoped { alljoyn_busattachment_requestname(bus, requestedName?.getPointer(this), flags) }

fun alljoyn_busattachment_releasename(bus: Long, name: CPointer<*>?): Int = proc(procs, 402, "MSAJApi.dll", "alljoyn_busattachment_releasename").toCPointer<CFunction<(Long, Long) -> Int>>()!!(bus, address(name))

fun alljoyn_busattachment_releasename(bus: Long, name: CValuesRef<*>?): Int = memScoped { alljoyn_busattachment_releasename(bus, name?.getPointer(this)) }

fun alljoyn_busattachment_bindsessionport(bus: Long, sessionPort: CPointer<*>?, opts: Long, listener: Long): Int = proc(procs, 403, "MSAJApi.dll", "alljoyn_busattachment_bindsessionport").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(bus, address(sessionPort), opts, listener)

fun alljoyn_busattachment_bindsessionport(bus: Long, sessionPort: CValuesRef<*>?, opts: Long, listener: Long): Int = memScoped { alljoyn_busattachment_bindsessionport(bus, sessionPort?.getPointer(this), opts, listener) }

fun alljoyn_busattachment_unbindsessionport(bus: Long, sessionPort: UShort): Int = proc(procs, 404, "MSAJApi.dll", "alljoyn_busattachment_unbindsessionport").toCPointer<CFunction<(Long, Int) -> Int>>()!!(bus, sessionPort.toInt())

fun alljoyn_busattachment_enablepeersecurity(bus: Long, authMechanisms: CPointer<*>?, listener: Long, keyStoreFileName: CPointer<*>?, isShared: Int): Int = proc(procs, 405, "MSAJApi.dll", "alljoyn_busattachment_enablepeersecurity").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(bus, address(authMechanisms), listener, address(keyStoreFileName), isShared)

fun alljoyn_busattachment_enablepeersecurity(bus: Long, authMechanisms: CValuesRef<*>?, listener: Long, keyStoreFileName: CValuesRef<*>?, isShared: Int): Int = memScoped { alljoyn_busattachment_enablepeersecurity(bus, authMechanisms?.getPointer(this), listener, keyStoreFileName?.getPointer(this), isShared) }

fun alljoyn_busattachment_enablepeersecuritywithpermissionconfigurationlistener(bus: Long, authMechanisms: CPointer<*>?, authListener: Long, keyStoreFileName: CPointer<*>?, isShared: Int, permissionConfigurationListener: Long): Int = proc(procs, 406, "MSAJApi.dll", "alljoyn_busattachment_enablepeersecuritywithpermissionconfigurationlistener").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(bus, address(authMechanisms), authListener, address(keyStoreFileName), isShared, permissionConfigurationListener)

fun alljoyn_busattachment_enablepeersecuritywithpermissionconfigurationlistener(bus: Long, authMechanisms: CValuesRef<*>?, authListener: Long, keyStoreFileName: CValuesRef<*>?, isShared: Int, permissionConfigurationListener: Long): Int = memScoped { alljoyn_busattachment_enablepeersecuritywithpermissionconfigurationlistener(bus, authMechanisms?.getPointer(this), authListener, keyStoreFileName?.getPointer(this), isShared, permissionConfigurationListener) }

fun alljoyn_busattachment_ispeersecurityenabled(bus: Long): Int = proc(procs, 407, "MSAJApi.dll", "alljoyn_busattachment_ispeersecurityenabled").toCPointer<CFunction<(Long) -> Int>>()!!(bus)

fun alljoyn_busattachment_createinterfacesfromxml(bus: Long, xml: CPointer<*>?): Int = proc(procs, 408, "MSAJApi.dll", "alljoyn_busattachment_createinterfacesfromxml").toCPointer<CFunction<(Long, Long) -> Int>>()!!(bus, address(xml))

fun alljoyn_busattachment_createinterfacesfromxml(bus: Long, xml: CValuesRef<*>?): Int = memScoped { alljoyn_busattachment_createinterfacesfromxml(bus, xml?.getPointer(this)) }

fun alljoyn_busattachment_getinterfaces(bus: Long, ifaces: CPointer<*>?, numIfaces: ULong): ULong = proc(procs, 409, "MSAJApi.dll", "alljoyn_busattachment_getinterfaces").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(bus, address(ifaces), numIfaces.toLong()).toULong()

fun alljoyn_busattachment_getinterfaces(bus: Long, ifaces: CValuesRef<*>?, numIfaces: ULong): ULong = memScoped { alljoyn_busattachment_getinterfaces(bus, ifaces?.getPointer(this), numIfaces) }

fun alljoyn_busattachment_deleteinterface(bus: Long, iface: Long): Int = proc(procs, 410, "MSAJApi.dll", "alljoyn_busattachment_deleteinterface").toCPointer<CFunction<(Long, Long) -> Int>>()!!(bus, iface)

fun alljoyn_busattachment_isstarted(bus: Long): Int = proc(procs, 411, "MSAJApi.dll", "alljoyn_busattachment_isstarted").toCPointer<CFunction<(Long) -> Int>>()!!(bus)

fun alljoyn_busattachment_isstopping(bus: Long): Int = proc(procs, 412, "MSAJApi.dll", "alljoyn_busattachment_isstopping").toCPointer<CFunction<(Long) -> Int>>()!!(bus)

fun alljoyn_busattachment_isconnected(bus: Long): Int = proc(procs, 413, "MSAJApi.dll", "alljoyn_busattachment_isconnected").toCPointer<CFunction<(Long) -> Int>>()!!(bus)

fun alljoyn_busattachment_disconnect(bus: Long, unused: CPointer<*>?): Int = proc(procs, 414, "MSAJApi.dll", "alljoyn_busattachment_disconnect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(bus, address(unused))

fun alljoyn_busattachment_disconnect(bus: Long, unused: CValuesRef<*>?): Int = memScoped { alljoyn_busattachment_disconnect(bus, unused?.getPointer(this)) }

fun alljoyn_busattachment_getdbusproxyobj(bus: Long): Long = proc(procs, 415, "MSAJApi.dll", "alljoyn_busattachment_getdbusproxyobj").toCPointer<CFunction<(Long) -> Long>>()!!(bus)

fun alljoyn_busattachment_getalljoynproxyobj(bus: Long): Long = proc(procs, 416, "MSAJApi.dll", "alljoyn_busattachment_getalljoynproxyobj").toCPointer<CFunction<(Long) -> Long>>()!!(bus)

fun alljoyn_busattachment_getalljoyndebugobj(bus: Long): Long = proc(procs, 417, "MSAJApi.dll", "alljoyn_busattachment_getalljoyndebugobj").toCPointer<CFunction<(Long) -> Long>>()!!(bus)

fun alljoyn_busattachment_getuniquename(bus: Long): COpaquePointer? = proc(procs, 418, "MSAJApi.dll", "alljoyn_busattachment_getuniquename").toCPointer<CFunction<(Long) -> Long>>()!!(bus).toCPointer<COpaque>()

fun alljoyn_busattachment_getglobalguidstring(bus: Long): COpaquePointer? = proc(procs, 419, "MSAJApi.dll", "alljoyn_busattachment_getglobalguidstring").toCPointer<CFunction<(Long) -> Long>>()!!(bus).toCPointer<COpaque>()

fun alljoyn_busattachment_registersignalhandler(bus: Long, signal_handler: CPointer<*>?, member: CValue<alljoyn_interfacedescription_member>, srcPath: CPointer<*>?): Int = memScoped { proc(procs, 420, "MSAJApi.dll", "alljoyn_busattachment_registersignalhandler").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(bus, address(signal_handler), byValue(member.getPointer(this), sizeOf<alljoyn_interfacedescription_member>()), address(srcPath)) }

fun alljoyn_busattachment_registersignalhandler(bus: Long, signal_handler: CValuesRef<*>?, member: CValue<alljoyn_interfacedescription_member>, srcPath: CValuesRef<*>?): Int = memScoped { alljoyn_busattachment_registersignalhandler(bus, signal_handler?.getPointer(this), member, srcPath?.getPointer(this)) }

fun alljoyn_busattachment_registersignalhandlerwithrule(bus: Long, signal_handler: CPointer<*>?, member: CValue<alljoyn_interfacedescription_member>, matchRule: CPointer<*>?): Int = memScoped { proc(procs, 421, "MSAJApi.dll", "alljoyn_busattachment_registersignalhandlerwithrule").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(bus, address(signal_handler), byValue(member.getPointer(this), sizeOf<alljoyn_interfacedescription_member>()), address(matchRule)) }

fun alljoyn_busattachment_registersignalhandlerwithrule(bus: Long, signal_handler: CValuesRef<*>?, member: CValue<alljoyn_interfacedescription_member>, matchRule: CValuesRef<*>?): Int = memScoped { alljoyn_busattachment_registersignalhandlerwithrule(bus, signal_handler?.getPointer(this), member, matchRule?.getPointer(this)) }

fun alljoyn_busattachment_unregistersignalhandler(bus: Long, signal_handler: CPointer<*>?, member: CValue<alljoyn_interfacedescription_member>, srcPath: CPointer<*>?): Int = memScoped { proc(procs, 422, "MSAJApi.dll", "alljoyn_busattachment_unregistersignalhandler").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(bus, address(signal_handler), byValue(member.getPointer(this), sizeOf<alljoyn_interfacedescription_member>()), address(srcPath)) }

fun alljoyn_busattachment_unregistersignalhandler(bus: Long, signal_handler: CValuesRef<*>?, member: CValue<alljoyn_interfacedescription_member>, srcPath: CValuesRef<*>?): Int = memScoped { alljoyn_busattachment_unregistersignalhandler(bus, signal_handler?.getPointer(this), member, srcPath?.getPointer(this)) }

fun alljoyn_busattachment_unregistersignalhandlerwithrule(bus: Long, signal_handler: CPointer<*>?, member: CValue<alljoyn_interfacedescription_member>, matchRule: CPointer<*>?): Int = memScoped { proc(procs, 423, "MSAJApi.dll", "alljoyn_busattachment_unregistersignalhandlerwithrule").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(bus, address(signal_handler), byValue(member.getPointer(this), sizeOf<alljoyn_interfacedescription_member>()), address(matchRule)) }

fun alljoyn_busattachment_unregistersignalhandlerwithrule(bus: Long, signal_handler: CValuesRef<*>?, member: CValue<alljoyn_interfacedescription_member>, matchRule: CValuesRef<*>?): Int = memScoped { alljoyn_busattachment_unregistersignalhandlerwithrule(bus, signal_handler?.getPointer(this), member, matchRule?.getPointer(this)) }

fun alljoyn_busattachment_unregisterallhandlers(bus: Long): Int = proc(procs, 424, "MSAJApi.dll", "alljoyn_busattachment_unregisterallhandlers").toCPointer<CFunction<(Long) -> Int>>()!!(bus)

fun alljoyn_busattachment_registerkeystorelistener(bus: Long, listener: Long): Int = proc(procs, 425, "MSAJApi.dll", "alljoyn_busattachment_registerkeystorelistener").toCPointer<CFunction<(Long, Long) -> Int>>()!!(bus, listener)

fun alljoyn_busattachment_reloadkeystore(bus: Long): Int = proc(procs, 426, "MSAJApi.dll", "alljoyn_busattachment_reloadkeystore").toCPointer<CFunction<(Long) -> Int>>()!!(bus)

fun alljoyn_busattachment_clearkeystore(bus: Long): Unit = proc(procs, 427, "MSAJApi.dll", "alljoyn_busattachment_clearkeystore").toCPointer<CFunction<(Long) -> Unit>>()!!(bus)

fun alljoyn_busattachment_clearkeys(bus: Long, guid: CPointer<*>?): Int = proc(procs, 428, "MSAJApi.dll", "alljoyn_busattachment_clearkeys").toCPointer<CFunction<(Long, Long) -> Int>>()!!(bus, address(guid))

fun alljoyn_busattachment_clearkeys(bus: Long, guid: CValuesRef<*>?): Int = memScoped { alljoyn_busattachment_clearkeys(bus, guid?.getPointer(this)) }

fun alljoyn_busattachment_setkeyexpiration(bus: Long, guid: CPointer<*>?, timeout: UInt): Int = proc(procs, 429, "MSAJApi.dll", "alljoyn_busattachment_setkeyexpiration").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(bus, address(guid), timeout.toInt())

fun alljoyn_busattachment_setkeyexpiration(bus: Long, guid: CValuesRef<*>?, timeout: UInt): Int = memScoped { alljoyn_busattachment_setkeyexpiration(bus, guid?.getPointer(this), timeout) }

fun alljoyn_busattachment_getkeyexpiration(bus: Long, guid: CPointer<*>?, timeout: CPointer<*>?): Int = proc(procs, 430, "MSAJApi.dll", "alljoyn_busattachment_getkeyexpiration").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(bus, address(guid), address(timeout))

fun alljoyn_busattachment_getkeyexpiration(bus: Long, guid: CValuesRef<*>?, timeout: CValuesRef<*>?): Int = memScoped { alljoyn_busattachment_getkeyexpiration(bus, guid?.getPointer(this), timeout?.getPointer(this)) }

fun alljoyn_busattachment_addlogonentry(bus: Long, authMechanism: CPointer<*>?, userName: CPointer<*>?, password: CPointer<*>?): Int = proc(procs, 431, "MSAJApi.dll", "alljoyn_busattachment_addlogonentry").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(bus, address(authMechanism), address(userName), address(password))

fun alljoyn_busattachment_addlogonentry(bus: Long, authMechanism: CValuesRef<*>?, userName: CValuesRef<*>?, password: CValuesRef<*>?): Int = memScoped { alljoyn_busattachment_addlogonentry(bus, authMechanism?.getPointer(this), userName?.getPointer(this), password?.getPointer(this)) }

fun alljoyn_busattachment_addmatch(bus: Long, rule: CPointer<*>?): Int = proc(procs, 432, "MSAJApi.dll", "alljoyn_busattachment_addmatch").toCPointer<CFunction<(Long, Long) -> Int>>()!!(bus, address(rule))

fun alljoyn_busattachment_addmatch(bus: Long, rule: CValuesRef<*>?): Int = memScoped { alljoyn_busattachment_addmatch(bus, rule?.getPointer(this)) }

fun alljoyn_busattachment_removematch(bus: Long, rule: CPointer<*>?): Int = proc(procs, 433, "MSAJApi.dll", "alljoyn_busattachment_removematch").toCPointer<CFunction<(Long, Long) -> Int>>()!!(bus, address(rule))

fun alljoyn_busattachment_removematch(bus: Long, rule: CValuesRef<*>?): Int = memScoped { alljoyn_busattachment_removematch(bus, rule?.getPointer(this)) }

fun alljoyn_busattachment_setsessionlistener(bus: Long, sessionId: UInt, listener: Long): Int = proc(procs, 434, "MSAJApi.dll", "alljoyn_busattachment_setsessionlistener").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(bus, sessionId.toInt(), listener)

fun alljoyn_busattachment_leavesession(bus: Long, sessionId: UInt): Int = proc(procs, 435, "MSAJApi.dll", "alljoyn_busattachment_leavesession").toCPointer<CFunction<(Long, Int) -> Int>>()!!(bus, sessionId.toInt())

fun alljoyn_busattachment_secureconnection(bus: Long, name: CPointer<*>?, forceAuth: Int): Int = proc(procs, 436, "MSAJApi.dll", "alljoyn_busattachment_secureconnection").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(bus, address(name), forceAuth)

fun alljoyn_busattachment_secureconnection(bus: Long, name: CValuesRef<*>?, forceAuth: Int): Int = memScoped { alljoyn_busattachment_secureconnection(bus, name?.getPointer(this), forceAuth) }

fun alljoyn_busattachment_secureconnectionasync(bus: Long, name: CPointer<*>?, forceAuth: Int): Int = proc(procs, 437, "MSAJApi.dll", "alljoyn_busattachment_secureconnectionasync").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(bus, address(name), forceAuth)

fun alljoyn_busattachment_secureconnectionasync(bus: Long, name: CValuesRef<*>?, forceAuth: Int): Int = memScoped { alljoyn_busattachment_secureconnectionasync(bus, name?.getPointer(this), forceAuth) }

fun alljoyn_busattachment_removesessionmember(bus: Long, sessionId: UInt, memberName: CPointer<*>?): Int = proc(procs, 438, "MSAJApi.dll", "alljoyn_busattachment_removesessionmember").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(bus, sessionId.toInt(), address(memberName))

fun alljoyn_busattachment_removesessionmember(bus: Long, sessionId: UInt, memberName: CValuesRef<*>?): Int = memScoped { alljoyn_busattachment_removesessionmember(bus, sessionId, memberName?.getPointer(this)) }

fun alljoyn_busattachment_setlinktimeout(bus: Long, sessionid: UInt, linkTimeout: CPointer<*>?): Int = proc(procs, 439, "MSAJApi.dll", "alljoyn_busattachment_setlinktimeout").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(bus, sessionid.toInt(), address(linkTimeout))

fun alljoyn_busattachment_setlinktimeout(bus: Long, sessionid: UInt, linkTimeout: CValuesRef<*>?): Int = memScoped { alljoyn_busattachment_setlinktimeout(bus, sessionid, linkTimeout?.getPointer(this)) }

fun alljoyn_busattachment_setlinktimeoutasync(bus: Long, sessionid: UInt, linkTimeout: UInt, callback: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 440, "MSAJApi.dll", "alljoyn_busattachment_setlinktimeoutasync").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(bus, sessionid.toInt(), linkTimeout.toInt(), address(callback), address(context))

fun alljoyn_busattachment_setlinktimeoutasync(bus: Long, sessionid: UInt, linkTimeout: UInt, callback: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { alljoyn_busattachment_setlinktimeoutasync(bus, sessionid, linkTimeout, callback?.getPointer(this), context?.getPointer(this)) }

fun alljoyn_busattachment_namehasowner(bus: Long, name: CPointer<*>?, hasOwner: CPointer<*>?): Int = proc(procs, 441, "MSAJApi.dll", "alljoyn_busattachment_namehasowner").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(bus, address(name), address(hasOwner))

fun alljoyn_busattachment_namehasowner(bus: Long, name: CValuesRef<*>?, hasOwner: CValuesRef<*>?): Int = memScoped { alljoyn_busattachment_namehasowner(bus, name?.getPointer(this), hasOwner?.getPointer(this)) }

fun alljoyn_busattachment_getpeerguid(bus: Long, name: CPointer<*>?, guid: CPointer<*>?, guidSz: CPointer<*>?): Int = proc(procs, 442, "MSAJApi.dll", "alljoyn_busattachment_getpeerguid").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(bus, address(name), address(guid), address(guidSz))

fun alljoyn_busattachment_getpeerguid(bus: Long, name: CValuesRef<*>?, guid: CValuesRef<*>?, guidSz: CValuesRef<*>?): Int = memScoped { alljoyn_busattachment_getpeerguid(bus, name?.getPointer(this), guid?.getPointer(this), guidSz?.getPointer(this)) }

fun alljoyn_busattachment_setdaemondebug(bus: Long, module: CPointer<*>?, level: UInt): Int = proc(procs, 443, "MSAJApi.dll", "alljoyn_busattachment_setdaemondebug").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(bus, address(module), level.toInt())

fun alljoyn_busattachment_setdaemondebug(bus: Long, module: CValuesRef<*>?, level: UInt): Int = memScoped { alljoyn_busattachment_setdaemondebug(bus, module?.getPointer(this), level) }

fun alljoyn_busattachment_gettimestamp(): UInt = proc(procs, 444, "MSAJApi.dll", "alljoyn_busattachment_gettimestamp").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun alljoyn_busattachment_ping(bus: Long, name: CPointer<*>?, timeout: UInt): Int = proc(procs, 445, "MSAJApi.dll", "alljoyn_busattachment_ping").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(bus, address(name), timeout.toInt())

fun alljoyn_busattachment_ping(bus: Long, name: CValuesRef<*>?, timeout: UInt): Int = memScoped { alljoyn_busattachment_ping(bus, name?.getPointer(this), timeout) }

fun alljoyn_busattachment_registeraboutlistener(bus: Long, aboutListener: Long): Unit = proc(procs, 446, "MSAJApi.dll", "alljoyn_busattachment_registeraboutlistener").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(bus, aboutListener)

fun alljoyn_busattachment_unregisteraboutlistener(bus: Long, aboutListener: Long): Unit = proc(procs, 447, "MSAJApi.dll", "alljoyn_busattachment_unregisteraboutlistener").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(bus, aboutListener)

fun alljoyn_busattachment_unregisterallaboutlisteners(bus: Long): Unit = proc(procs, 448, "MSAJApi.dll", "alljoyn_busattachment_unregisterallaboutlisteners").toCPointer<CFunction<(Long) -> Unit>>()!!(bus)

fun alljoyn_busattachment_whoimplements_interfaces(bus: Long, implementsInterfaces: CPointer<*>?, numberInterfaces: ULong): Int = proc(procs, 449, "MSAJApi.dll", "alljoyn_busattachment_whoimplements_interfaces").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(bus, address(implementsInterfaces), numberInterfaces.toLong())

fun alljoyn_busattachment_whoimplements_interfaces(bus: Long, implementsInterfaces: CValuesRef<*>?, numberInterfaces: ULong): Int = memScoped { alljoyn_busattachment_whoimplements_interfaces(bus, implementsInterfaces?.getPointer(this), numberInterfaces) }

fun alljoyn_busattachment_whoimplements_interface(bus: Long, implementsInterface: CPointer<*>?): Int = proc(procs, 450, "MSAJApi.dll", "alljoyn_busattachment_whoimplements_interface").toCPointer<CFunction<(Long, Long) -> Int>>()!!(bus, address(implementsInterface))

fun alljoyn_busattachment_whoimplements_interface(bus: Long, implementsInterface: CValuesRef<*>?): Int = memScoped { alljoyn_busattachment_whoimplements_interface(bus, implementsInterface?.getPointer(this)) }

fun alljoyn_busattachment_cancelwhoimplements_interfaces(bus: Long, implementsInterfaces: CPointer<*>?, numberInterfaces: ULong): Int = proc(procs, 451, "MSAJApi.dll", "alljoyn_busattachment_cancelwhoimplements_interfaces").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(bus, address(implementsInterfaces), numberInterfaces.toLong())

fun alljoyn_busattachment_cancelwhoimplements_interfaces(bus: Long, implementsInterfaces: CValuesRef<*>?, numberInterfaces: ULong): Int = memScoped { alljoyn_busattachment_cancelwhoimplements_interfaces(bus, implementsInterfaces?.getPointer(this), numberInterfaces) }

fun alljoyn_busattachment_cancelwhoimplements_interface(bus: Long, implementsInterface: CPointer<*>?): Int = proc(procs, 452, "MSAJApi.dll", "alljoyn_busattachment_cancelwhoimplements_interface").toCPointer<CFunction<(Long, Long) -> Int>>()!!(bus, address(implementsInterface))

fun alljoyn_busattachment_cancelwhoimplements_interface(bus: Long, implementsInterface: CValuesRef<*>?): Int = memScoped { alljoyn_busattachment_cancelwhoimplements_interface(bus, implementsInterface?.getPointer(this)) }

fun alljoyn_busattachment_getpermissionconfigurator(bus: Long): Long = proc(procs, 453, "MSAJApi.dll", "alljoyn_busattachment_getpermissionconfigurator").toCPointer<CFunction<(Long) -> Long>>()!!(bus)

fun alljoyn_busattachment_registerapplicationstatelistener(bus: Long, listener: Long): Int = proc(procs, 454, "MSAJApi.dll", "alljoyn_busattachment_registerapplicationstatelistener").toCPointer<CFunction<(Long, Long) -> Int>>()!!(bus, listener)

fun alljoyn_busattachment_unregisterapplicationstatelistener(bus: Long, listener: Long): Int = proc(procs, 455, "MSAJApi.dll", "alljoyn_busattachment_unregisterapplicationstatelistener").toCPointer<CFunction<(Long, Long) -> Int>>()!!(bus, listener)

fun alljoyn_busattachment_deletedefaultkeystore(applicationName: CPointer<*>?): Int = proc(procs, 456, "MSAJApi.dll", "alljoyn_busattachment_deletedefaultkeystore").toCPointer<CFunction<(Long) -> Int>>()!!(address(applicationName))

fun alljoyn_busattachment_deletedefaultkeystore(applicationName: CValuesRef<*>?): Int = memScoped { alljoyn_busattachment_deletedefaultkeystore(applicationName?.getPointer(this)) }

fun alljoyn_abouticonobj_create(bus: Long, icon: Long): Long = proc(procs, 457, "MSAJApi.dll", "alljoyn_abouticonobj_create").toCPointer<CFunction<(Long, Long) -> Long>>()!!(bus, icon)

fun alljoyn_abouticonobj_destroy(icon: Long): Unit = proc(procs, 458, "MSAJApi.dll", "alljoyn_abouticonobj_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(icon)

fun alljoyn_abouticonproxy_create(bus: Long, busName: CPointer<*>?, sessionId: UInt): Long = proc(procs, 459, "MSAJApi.dll", "alljoyn_abouticonproxy_create").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(bus, address(busName), sessionId.toInt())

fun alljoyn_abouticonproxy_create(bus: Long, busName: CValuesRef<*>?, sessionId: UInt): Long = memScoped { alljoyn_abouticonproxy_create(bus, busName?.getPointer(this), sessionId) }

fun alljoyn_abouticonproxy_destroy(proxy: Long): Unit = proc(procs, 460, "MSAJApi.dll", "alljoyn_abouticonproxy_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(proxy)

fun alljoyn_abouticonproxy_geticon(proxy: Long, icon: Long): Int = proc(procs, 461, "MSAJApi.dll", "alljoyn_abouticonproxy_geticon").toCPointer<CFunction<(Long, Long) -> Int>>()!!(proxy, icon)

fun alljoyn_abouticonproxy_getversion(proxy: Long, version: CPointer<*>?): Int = proc(procs, 462, "MSAJApi.dll", "alljoyn_abouticonproxy_getversion").toCPointer<CFunction<(Long, Long) -> Int>>()!!(proxy, address(version))

fun alljoyn_abouticonproxy_getversion(proxy: Long, version: CValuesRef<*>?): Int = memScoped { alljoyn_abouticonproxy_getversion(proxy, version?.getPointer(this)) }

fun alljoyn_aboutdatalistener_create(callbacks: CPointer<*>?, context: CPointer<*>?): Long = proc(procs, 463, "MSAJApi.dll", "alljoyn_aboutdatalistener_create").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(callbacks), address(context))

fun alljoyn_aboutdatalistener_create(callbacks: CValuesRef<*>?, context: CValuesRef<*>?): Long = memScoped { alljoyn_aboutdatalistener_create(callbacks?.getPointer(this), context?.getPointer(this)) }

fun alljoyn_aboutdatalistener_destroy(listener: Long): Unit = proc(procs, 464, "MSAJApi.dll", "alljoyn_aboutdatalistener_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(listener)

fun alljoyn_aboutobj_create(bus: Long, isAnnounced: Int): Long = proc(procs, 465, "MSAJApi.dll", "alljoyn_aboutobj_create").toCPointer<CFunction<(Long, Int) -> Long>>()!!(bus, isAnnounced)

fun alljoyn_aboutobj_destroy(obj: Long): Unit = proc(procs, 466, "MSAJApi.dll", "alljoyn_aboutobj_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(obj)

fun alljoyn_aboutobj_announce(obj: Long, sessionPort: UShort, aboutData: Long): Int = proc(procs, 467, "MSAJApi.dll", "alljoyn_aboutobj_announce").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(obj, sessionPort.toInt(), aboutData)

fun alljoyn_aboutobj_announce_using_datalistener(obj: Long, sessionPort: UShort, aboutListener: Long): Int = proc(procs, 468, "MSAJApi.dll", "alljoyn_aboutobj_announce_using_datalistener").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(obj, sessionPort.toInt(), aboutListener)

fun alljoyn_aboutobj_unannounce(obj: Long): Int = proc(procs, 469, "MSAJApi.dll", "alljoyn_aboutobj_unannounce").toCPointer<CFunction<(Long) -> Int>>()!!(obj)

fun alljoyn_aboutobjectdescription_create(): Long = proc(procs, 470, "MSAJApi.dll", "alljoyn_aboutobjectdescription_create").toCPointer<CFunction<() -> Long>>()!!()

fun alljoyn_aboutobjectdescription_create_full(arg: Long): Long = proc(procs, 471, "MSAJApi.dll", "alljoyn_aboutobjectdescription_create_full").toCPointer<CFunction<(Long) -> Long>>()!!(arg)

fun alljoyn_aboutobjectdescription_createfrommsgarg(description: Long, arg: Long): Int = proc(procs, 472, "MSAJApi.dll", "alljoyn_aboutobjectdescription_createfrommsgarg").toCPointer<CFunction<(Long, Long) -> Int>>()!!(description, arg)

fun alljoyn_aboutobjectdescription_destroy(description: Long): Unit = proc(procs, 473, "MSAJApi.dll", "alljoyn_aboutobjectdescription_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(description)

fun alljoyn_aboutobjectdescription_getpaths(description: Long, paths: CPointer<*>?, numPaths: ULong): ULong = proc(procs, 474, "MSAJApi.dll", "alljoyn_aboutobjectdescription_getpaths").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(description, address(paths), numPaths.toLong()).toULong()

fun alljoyn_aboutobjectdescription_getpaths(description: Long, paths: CValuesRef<*>?, numPaths: ULong): ULong = memScoped { alljoyn_aboutobjectdescription_getpaths(description, paths?.getPointer(this), numPaths) }

fun alljoyn_aboutobjectdescription_getinterfaces(description: Long, path: CPointer<*>?, interfaces: CPointer<*>?, numInterfaces: ULong): ULong = proc(procs, 475, "MSAJApi.dll", "alljoyn_aboutobjectdescription_getinterfaces").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(description, address(path), address(interfaces), numInterfaces.toLong()).toULong()

fun alljoyn_aboutobjectdescription_getinterfaces(description: Long, path: CValuesRef<*>?, interfaces: CValuesRef<*>?, numInterfaces: ULong): ULong = memScoped { alljoyn_aboutobjectdescription_getinterfaces(description, path?.getPointer(this), interfaces?.getPointer(this), numInterfaces) }

fun alljoyn_aboutobjectdescription_getinterfacepaths(description: Long, interfaceName: CPointer<*>?, paths: CPointer<*>?, numPaths: ULong): ULong = proc(procs, 476, "MSAJApi.dll", "alljoyn_aboutobjectdescription_getinterfacepaths").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(description, address(interfaceName), address(paths), numPaths.toLong()).toULong()

fun alljoyn_aboutobjectdescription_getinterfacepaths(description: Long, interfaceName: CValuesRef<*>?, paths: CValuesRef<*>?, numPaths: ULong): ULong = memScoped { alljoyn_aboutobjectdescription_getinterfacepaths(description, interfaceName?.getPointer(this), paths?.getPointer(this), numPaths) }

fun alljoyn_aboutobjectdescription_clear(description: Long): Unit = proc(procs, 477, "MSAJApi.dll", "alljoyn_aboutobjectdescription_clear").toCPointer<CFunction<(Long) -> Unit>>()!!(description)

fun alljoyn_aboutobjectdescription_haspath(description: Long, path: CPointer<*>?): UByte = proc(procs, 478, "MSAJApi.dll", "alljoyn_aboutobjectdescription_haspath").toCPointer<CFunction<(Long, Long) -> Int>>()!!(description, address(path)).toUByte()

fun alljoyn_aboutobjectdescription_haspath(description: Long, path: CValuesRef<*>?): UByte = memScoped { alljoyn_aboutobjectdescription_haspath(description, path?.getPointer(this)) }

fun alljoyn_aboutobjectdescription_hasinterface(description: Long, interfaceName: CPointer<*>?): UByte = proc(procs, 479, "MSAJApi.dll", "alljoyn_aboutobjectdescription_hasinterface").toCPointer<CFunction<(Long, Long) -> Int>>()!!(description, address(interfaceName)).toUByte()

fun alljoyn_aboutobjectdescription_hasinterface(description: Long, interfaceName: CValuesRef<*>?): UByte = memScoped { alljoyn_aboutobjectdescription_hasinterface(description, interfaceName?.getPointer(this)) }

fun alljoyn_aboutobjectdescription_hasinterfaceatpath(description: Long, path: CPointer<*>?, interfaceName: CPointer<*>?): UByte = proc(procs, 480, "MSAJApi.dll", "alljoyn_aboutobjectdescription_hasinterfaceatpath").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(description, address(path), address(interfaceName)).toUByte()

fun alljoyn_aboutobjectdescription_hasinterfaceatpath(description: Long, path: CValuesRef<*>?, interfaceName: CValuesRef<*>?): UByte = memScoped { alljoyn_aboutobjectdescription_hasinterfaceatpath(description, path?.getPointer(this), interfaceName?.getPointer(this)) }

fun alljoyn_aboutobjectdescription_getmsgarg(description: Long, msgArg: Long): Int = proc(procs, 481, "MSAJApi.dll", "alljoyn_aboutobjectdescription_getmsgarg").toCPointer<CFunction<(Long, Long) -> Int>>()!!(description, msgArg)

fun alljoyn_aboutproxy_create(bus: Long, busName: CPointer<*>?, sessionId: UInt): Long = proc(procs, 482, "MSAJApi.dll", "alljoyn_aboutproxy_create").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(bus, address(busName), sessionId.toInt())

fun alljoyn_aboutproxy_create(bus: Long, busName: CValuesRef<*>?, sessionId: UInt): Long = memScoped { alljoyn_aboutproxy_create(bus, busName?.getPointer(this), sessionId) }

fun alljoyn_aboutproxy_destroy(proxy: Long): Unit = proc(procs, 483, "MSAJApi.dll", "alljoyn_aboutproxy_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(proxy)

fun alljoyn_aboutproxy_getobjectdescription(proxy: Long, objectDesc: Long): Int = proc(procs, 484, "MSAJApi.dll", "alljoyn_aboutproxy_getobjectdescription").toCPointer<CFunction<(Long, Long) -> Int>>()!!(proxy, objectDesc)

fun alljoyn_aboutproxy_getaboutdata(proxy: Long, language: CPointer<*>?, data: Long): Int = proc(procs, 485, "MSAJApi.dll", "alljoyn_aboutproxy_getaboutdata").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(proxy, address(language), data)

fun alljoyn_aboutproxy_getaboutdata(proxy: Long, language: CValuesRef<*>?, data: Long): Int = memScoped { alljoyn_aboutproxy_getaboutdata(proxy, language?.getPointer(this), data) }

fun alljoyn_aboutproxy_getversion(proxy: Long, version: CPointer<*>?): Int = proc(procs, 486, "MSAJApi.dll", "alljoyn_aboutproxy_getversion").toCPointer<CFunction<(Long, Long) -> Int>>()!!(proxy, address(version))

fun alljoyn_aboutproxy_getversion(proxy: Long, version: CValuesRef<*>?): Int = memScoped { alljoyn_aboutproxy_getversion(proxy, version?.getPointer(this)) }

fun alljoyn_pinglistener_create(callback: CPointer<*>?, context: CPointer<*>?): Long = proc(procs, 487, "MSAJApi.dll", "alljoyn_pinglistener_create").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(callback), address(context))

fun alljoyn_pinglistener_create(callback: CValuesRef<*>?, context: CValuesRef<*>?): Long = memScoped { alljoyn_pinglistener_create(callback?.getPointer(this), context?.getPointer(this)) }

fun alljoyn_pinglistener_destroy(listener: Long): Unit = proc(procs, 488, "MSAJApi.dll", "alljoyn_pinglistener_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(listener)

fun alljoyn_autopinger_create(bus: Long): Long = proc(procs, 489, "MSAJApi.dll", "alljoyn_autopinger_create").toCPointer<CFunction<(Long) -> Long>>()!!(bus)

fun alljoyn_autopinger_destroy(autopinger: Long): Unit = proc(procs, 490, "MSAJApi.dll", "alljoyn_autopinger_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(autopinger)

fun alljoyn_autopinger_pause(autopinger: Long): Unit = proc(procs, 491, "MSAJApi.dll", "alljoyn_autopinger_pause").toCPointer<CFunction<(Long) -> Unit>>()!!(autopinger)

fun alljoyn_autopinger_resume(autopinger: Long): Unit = proc(procs, 492, "MSAJApi.dll", "alljoyn_autopinger_resume").toCPointer<CFunction<(Long) -> Unit>>()!!(autopinger)

fun alljoyn_autopinger_addpinggroup(autopinger: Long, group: CPointer<*>?, listener: Long, pinginterval: UInt): Unit = proc(procs, 493, "MSAJApi.dll", "alljoyn_autopinger_addpinggroup").toCPointer<CFunction<(Long, Long, Long, Int) -> Unit>>()!!(autopinger, address(group), listener, pinginterval.toInt())

fun alljoyn_autopinger_addpinggroup(autopinger: Long, group: CValuesRef<*>?, listener: Long, pinginterval: UInt): Unit = memScoped { alljoyn_autopinger_addpinggroup(autopinger, group?.getPointer(this), listener, pinginterval) }

fun alljoyn_autopinger_removepinggroup(autopinger: Long, group: CPointer<*>?): Unit = proc(procs, 494, "MSAJApi.dll", "alljoyn_autopinger_removepinggroup").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(autopinger, address(group))

fun alljoyn_autopinger_removepinggroup(autopinger: Long, group: CValuesRef<*>?): Unit = memScoped { alljoyn_autopinger_removepinggroup(autopinger, group?.getPointer(this)) }

fun alljoyn_autopinger_setpinginterval(autopinger: Long, group: CPointer<*>?, pinginterval: UInt): Int = proc(procs, 495, "MSAJApi.dll", "alljoyn_autopinger_setpinginterval").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(autopinger, address(group), pinginterval.toInt())

fun alljoyn_autopinger_setpinginterval(autopinger: Long, group: CValuesRef<*>?, pinginterval: UInt): Int = memScoped { alljoyn_autopinger_setpinginterval(autopinger, group?.getPointer(this), pinginterval) }

fun alljoyn_autopinger_adddestination(autopinger: Long, group: CPointer<*>?, destination: CPointer<*>?): Int = proc(procs, 496, "MSAJApi.dll", "alljoyn_autopinger_adddestination").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(autopinger, address(group), address(destination))

fun alljoyn_autopinger_adddestination(autopinger: Long, group: CValuesRef<*>?, destination: CValuesRef<*>?): Int = memScoped { alljoyn_autopinger_adddestination(autopinger, group?.getPointer(this), destination?.getPointer(this)) }

fun alljoyn_autopinger_removedestination(autopinger: Long, group: CPointer<*>?, destination: CPointer<*>?, removeall: Int): Int = proc(procs, 497, "MSAJApi.dll", "alljoyn_autopinger_removedestination").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(autopinger, address(group), address(destination), removeall)

fun alljoyn_autopinger_removedestination(autopinger: Long, group: CValuesRef<*>?, destination: CValuesRef<*>?, removeall: Int): Int = memScoped { alljoyn_autopinger_removedestination(autopinger, group?.getPointer(this), destination?.getPointer(this), removeall) }

fun alljoyn_getversion(): COpaquePointer? = proc(procs, 498, "MSAJApi.dll", "alljoyn_getversion").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun alljoyn_getbuildinfo(): COpaquePointer? = proc(procs, 499, "MSAJApi.dll", "alljoyn_getbuildinfo").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun alljoyn_getnumericversion(): UInt = proc(procs, 500, "MSAJApi.dll", "alljoyn_getnumericversion").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun alljoyn_init(): Int = proc(procs, 501, "MSAJApi.dll", "alljoyn_init").toCPointer<CFunction<() -> Int>>()!!()

fun alljoyn_shutdown(): Int = proc(procs, 502, "MSAJApi.dll", "alljoyn_shutdown").toCPointer<CFunction<() -> Int>>()!!()

fun alljoyn_routerinit(): Int = proc(procs, 503, "MSAJApi.dll", "alljoyn_routerinit").toCPointer<CFunction<() -> Int>>()!!()

fun alljoyn_routerinitwithconfig(configXml: CPointer<*>?): Int = proc(procs, 504, "MSAJApi.dll", "alljoyn_routerinitwithconfig").toCPointer<CFunction<(Long) -> Int>>()!!(address(configXml))

fun alljoyn_routerinitwithconfig(configXml: CValuesRef<*>?): Int = memScoped { alljoyn_routerinitwithconfig(configXml?.getPointer(this)) }

fun alljoyn_routershutdown(): Int = proc(procs, 505, "MSAJApi.dll", "alljoyn_routershutdown").toCPointer<CFunction<() -> Int>>()!!()

fun alljoyn_proxybusobject_ref_create(proxy: Long): Long = proc(procs, 506, "MSAJApi.dll", "alljoyn_proxybusobject_ref_create").toCPointer<CFunction<(Long) -> Long>>()!!(proxy)

fun alljoyn_proxybusobject_ref_get(ref: Long): Long = proc(procs, 507, "MSAJApi.dll", "alljoyn_proxybusobject_ref_get").toCPointer<CFunction<(Long) -> Long>>()!!(ref)

fun alljoyn_proxybusobject_ref_incref(ref: Long): Unit = proc(procs, 508, "MSAJApi.dll", "alljoyn_proxybusobject_ref_incref").toCPointer<CFunction<(Long) -> Unit>>()!!(ref)

fun alljoyn_proxybusobject_ref_decref(ref: Long): Unit = proc(procs, 509, "MSAJApi.dll", "alljoyn_proxybusobject_ref_decref").toCPointer<CFunction<(Long) -> Unit>>()!!(ref)

fun alljoyn_observerlistener_create(callback: CPointer<*>?, context: CPointer<*>?): Long = proc(procs, 510, "MSAJApi.dll", "alljoyn_observerlistener_create").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(callback), address(context))

fun alljoyn_observerlistener_create(callback: CValuesRef<*>?, context: CValuesRef<*>?): Long = memScoped { alljoyn_observerlistener_create(callback?.getPointer(this), context?.getPointer(this)) }

fun alljoyn_observerlistener_destroy(listener: Long): Unit = proc(procs, 511, "MSAJApi.dll", "alljoyn_observerlistener_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(listener)

fun alljoyn_observer_create(bus: Long, mandatoryInterfaces: CPointer<*>?, numMandatoryInterfaces: ULong): Long = proc(procs, 512, "MSAJApi.dll", "alljoyn_observer_create").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(bus, address(mandatoryInterfaces), numMandatoryInterfaces.toLong())

fun alljoyn_observer_create(bus: Long, mandatoryInterfaces: CValuesRef<*>?, numMandatoryInterfaces: ULong): Long = memScoped { alljoyn_observer_create(bus, mandatoryInterfaces?.getPointer(this), numMandatoryInterfaces) }

fun alljoyn_observer_destroy(observer: Long): Unit = proc(procs, 513, "MSAJApi.dll", "alljoyn_observer_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(observer)

fun alljoyn_observer_registerlistener(observer: Long, listener: Long, triggerOnExisting: Int): Unit = proc(procs, 514, "MSAJApi.dll", "alljoyn_observer_registerlistener").toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(observer, listener, triggerOnExisting)

fun alljoyn_observer_unregisterlistener(observer: Long, listener: Long): Unit = proc(procs, 515, "MSAJApi.dll", "alljoyn_observer_unregisterlistener").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(observer, listener)

fun alljoyn_observer_unregisteralllisteners(observer: Long): Unit = proc(procs, 516, "MSAJApi.dll", "alljoyn_observer_unregisteralllisteners").toCPointer<CFunction<(Long) -> Unit>>()!!(observer)

fun alljoyn_observer_get(observer: Long, uniqueBusName: CPointer<*>?, objectPath: CPointer<*>?): Long = proc(procs, 517, "MSAJApi.dll", "alljoyn_observer_get").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(observer, address(uniqueBusName), address(objectPath))

fun alljoyn_observer_get(observer: Long, uniqueBusName: CValuesRef<*>?, objectPath: CValuesRef<*>?): Long = memScoped { alljoyn_observer_get(observer, uniqueBusName?.getPointer(this), objectPath?.getPointer(this)) }

fun alljoyn_observer_getfirst(observer: Long): Long = proc(procs, 518, "MSAJApi.dll", "alljoyn_observer_getfirst").toCPointer<CFunction<(Long) -> Long>>()!!(observer)

fun alljoyn_observer_getnext(observer: Long, proxyref: Long): Long = proc(procs, 519, "MSAJApi.dll", "alljoyn_observer_getnext").toCPointer<CFunction<(Long, Long) -> Long>>()!!(observer, proxyref)

fun alljoyn_passwordmanager_setcredentials(authMechanism: CPointer<*>?, password: CPointer<*>?): Int = proc(procs, 520, "MSAJApi.dll", "alljoyn_passwordmanager_setcredentials").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(authMechanism), address(password))

fun alljoyn_passwordmanager_setcredentials(authMechanism: CValuesRef<*>?, password: CValuesRef<*>?): Int = memScoped { alljoyn_passwordmanager_setcredentials(authMechanism?.getPointer(this), password?.getPointer(this)) }

fun alljoyn_securityapplicationproxy_getpermissionmanagementsessionport(): UShort = proc(procs, 521, "MSAJApi.dll", "alljoyn_securityapplicationproxy_getpermissionmanagementsessionport").toCPointer<CFunction<() -> Int>>()!!().toUShort()

fun alljoyn_securityapplicationproxy_create(bus: Long, appBusName: CPointer<*>?, sessionId: UInt): Long = proc(procs, 522, "MSAJApi.dll", "alljoyn_securityapplicationproxy_create").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(bus, address(appBusName), sessionId.toInt())

fun alljoyn_securityapplicationproxy_create(bus: Long, appBusName: CValuesRef<*>?, sessionId: UInt): Long = memScoped { alljoyn_securityapplicationproxy_create(bus, appBusName?.getPointer(this), sessionId) }

fun alljoyn_securityapplicationproxy_destroy(proxy: Long): Unit = proc(procs, 523, "MSAJApi.dll", "alljoyn_securityapplicationproxy_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(proxy)

fun alljoyn_securityapplicationproxy_claim(proxy: Long, caKey: CPointer<*>?, identityCertificateChain: CPointer<*>?, groupId: CPointer<*>?, groupSize: ULong, groupAuthority: CPointer<*>?, manifestsXmls: CPointer<*>?, manifestsCount: ULong): Int = proc(procs, 524, "MSAJApi.dll", "alljoyn_securityapplicationproxy_claim").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(proxy, address(caKey), address(identityCertificateChain), address(groupId), groupSize.toLong(), address(groupAuthority), address(manifestsXmls), manifestsCount.toLong())

fun alljoyn_securityapplicationproxy_claim(proxy: Long, caKey: CValuesRef<*>?, identityCertificateChain: CValuesRef<*>?, groupId: CValuesRef<*>?, groupSize: ULong, groupAuthority: CValuesRef<*>?, manifestsXmls: CValuesRef<*>?, manifestsCount: ULong): Int = memScoped { alljoyn_securityapplicationproxy_claim(proxy, caKey?.getPointer(this), identityCertificateChain?.getPointer(this), groupId?.getPointer(this), groupSize, groupAuthority?.getPointer(this), manifestsXmls?.getPointer(this), manifestsCount) }

fun alljoyn_securityapplicationproxy_getmanifesttemplate(proxy: Long, manifestTemplateXml: CPointer<*>?): Int = proc(procs, 525, "MSAJApi.dll", "alljoyn_securityapplicationproxy_getmanifesttemplate").toCPointer<CFunction<(Long, Long) -> Int>>()!!(proxy, address(manifestTemplateXml))

fun alljoyn_securityapplicationproxy_getmanifesttemplate(proxy: Long, manifestTemplateXml: CValuesRef<*>?): Int = memScoped { alljoyn_securityapplicationproxy_getmanifesttemplate(proxy, manifestTemplateXml?.getPointer(this)) }

fun alljoyn_securityapplicationproxy_manifesttemplate_destroy(manifestTemplateXml: CPointer<*>?): Unit = proc(procs, 526, "MSAJApi.dll", "alljoyn_securityapplicationproxy_manifesttemplate_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(address(manifestTemplateXml))

fun alljoyn_securityapplicationproxy_manifesttemplate_destroy(manifestTemplateXml: CValuesRef<*>?): Unit = memScoped { alljoyn_securityapplicationproxy_manifesttemplate_destroy(manifestTemplateXml?.getPointer(this)) }

fun alljoyn_securityapplicationproxy_getapplicationstate(proxy: Long, applicationState: CPointer<*>?): Int = proc(procs, 527, "MSAJApi.dll", "alljoyn_securityapplicationproxy_getapplicationstate").toCPointer<CFunction<(Long, Long) -> Int>>()!!(proxy, address(applicationState))

fun alljoyn_securityapplicationproxy_getapplicationstate(proxy: Long, applicationState: CValuesRef<*>?): Int = memScoped { alljoyn_securityapplicationproxy_getapplicationstate(proxy, applicationState?.getPointer(this)) }

fun alljoyn_securityapplicationproxy_getclaimcapabilities(proxy: Long, capabilities: CPointer<*>?): Int = proc(procs, 528, "MSAJApi.dll", "alljoyn_securityapplicationproxy_getclaimcapabilities").toCPointer<CFunction<(Long, Long) -> Int>>()!!(proxy, address(capabilities))

fun alljoyn_securityapplicationproxy_getclaimcapabilities(proxy: Long, capabilities: CValuesRef<*>?): Int = memScoped { alljoyn_securityapplicationproxy_getclaimcapabilities(proxy, capabilities?.getPointer(this)) }

fun alljoyn_securityapplicationproxy_getclaimcapabilitiesadditionalinfo(proxy: Long, additionalInfo: CPointer<*>?): Int = proc(procs, 529, "MSAJApi.dll", "alljoyn_securityapplicationproxy_getclaimcapabilitiesadditionalinfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(proxy, address(additionalInfo))

fun alljoyn_securityapplicationproxy_getclaimcapabilitiesadditionalinfo(proxy: Long, additionalInfo: CValuesRef<*>?): Int = memScoped { alljoyn_securityapplicationproxy_getclaimcapabilitiesadditionalinfo(proxy, additionalInfo?.getPointer(this)) }

fun alljoyn_securityapplicationproxy_getpolicy(proxy: Long, policyXml: CPointer<*>?): Int = proc(procs, 530, "MSAJApi.dll", "alljoyn_securityapplicationproxy_getpolicy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(proxy, address(policyXml))

fun alljoyn_securityapplicationproxy_getpolicy(proxy: Long, policyXml: CValuesRef<*>?): Int = memScoped { alljoyn_securityapplicationproxy_getpolicy(proxy, policyXml?.getPointer(this)) }

fun alljoyn_securityapplicationproxy_getdefaultpolicy(proxy: Long, policyXml: CPointer<*>?): Int = proc(procs, 531, "MSAJApi.dll", "alljoyn_securityapplicationproxy_getdefaultpolicy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(proxy, address(policyXml))

fun alljoyn_securityapplicationproxy_getdefaultpolicy(proxy: Long, policyXml: CValuesRef<*>?): Int = memScoped { alljoyn_securityapplicationproxy_getdefaultpolicy(proxy, policyXml?.getPointer(this)) }

fun alljoyn_securityapplicationproxy_policy_destroy(policyXml: CPointer<*>?): Unit = proc(procs, 532, "MSAJApi.dll", "alljoyn_securityapplicationproxy_policy_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(address(policyXml))

fun alljoyn_securityapplicationproxy_policy_destroy(policyXml: CValuesRef<*>?): Unit = memScoped { alljoyn_securityapplicationproxy_policy_destroy(policyXml?.getPointer(this)) }

fun alljoyn_securityapplicationproxy_updatepolicy(proxy: Long, policyXml: CPointer<*>?): Int = proc(procs, 533, "MSAJApi.dll", "alljoyn_securityapplicationproxy_updatepolicy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(proxy, address(policyXml))

fun alljoyn_securityapplicationproxy_updatepolicy(proxy: Long, policyXml: CValuesRef<*>?): Int = memScoped { alljoyn_securityapplicationproxy_updatepolicy(proxy, policyXml?.getPointer(this)) }

fun alljoyn_securityapplicationproxy_updateidentity(proxy: Long, identityCertificateChain: CPointer<*>?, manifestsXmls: CPointer<*>?, manifestsCount: ULong): Int = proc(procs, 534, "MSAJApi.dll", "alljoyn_securityapplicationproxy_updateidentity").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(proxy, address(identityCertificateChain), address(manifestsXmls), manifestsCount.toLong())

fun alljoyn_securityapplicationproxy_updateidentity(proxy: Long, identityCertificateChain: CValuesRef<*>?, manifestsXmls: CValuesRef<*>?, manifestsCount: ULong): Int = memScoped { alljoyn_securityapplicationproxy_updateidentity(proxy, identityCertificateChain?.getPointer(this), manifestsXmls?.getPointer(this), manifestsCount) }

fun alljoyn_securityapplicationproxy_installmembership(proxy: Long, membershipCertificateChain: CPointer<*>?): Int = proc(procs, 535, "MSAJApi.dll", "alljoyn_securityapplicationproxy_installmembership").toCPointer<CFunction<(Long, Long) -> Int>>()!!(proxy, address(membershipCertificateChain))

fun alljoyn_securityapplicationproxy_installmembership(proxy: Long, membershipCertificateChain: CValuesRef<*>?): Int = memScoped { alljoyn_securityapplicationproxy_installmembership(proxy, membershipCertificateChain?.getPointer(this)) }

fun alljoyn_securityapplicationproxy_reset(proxy: Long): Int = proc(procs, 536, "MSAJApi.dll", "alljoyn_securityapplicationproxy_reset").toCPointer<CFunction<(Long) -> Int>>()!!(proxy)

fun alljoyn_securityapplicationproxy_resetpolicy(proxy: Long): Int = proc(procs, 537, "MSAJApi.dll", "alljoyn_securityapplicationproxy_resetpolicy").toCPointer<CFunction<(Long) -> Int>>()!!(proxy)

fun alljoyn_securityapplicationproxy_startmanagement(proxy: Long): Int = proc(procs, 538, "MSAJApi.dll", "alljoyn_securityapplicationproxy_startmanagement").toCPointer<CFunction<(Long) -> Int>>()!!(proxy)

fun alljoyn_securityapplicationproxy_endmanagement(proxy: Long): Int = proc(procs, 539, "MSAJApi.dll", "alljoyn_securityapplicationproxy_endmanagement").toCPointer<CFunction<(Long) -> Int>>()!!(proxy)

fun alljoyn_securityapplicationproxy_geteccpublickey(proxy: Long, eccPublicKey: CPointer<*>?): Int = proc(procs, 540, "MSAJApi.dll", "alljoyn_securityapplicationproxy_geteccpublickey").toCPointer<CFunction<(Long, Long) -> Int>>()!!(proxy, address(eccPublicKey))

fun alljoyn_securityapplicationproxy_geteccpublickey(proxy: Long, eccPublicKey: CValuesRef<*>?): Int = memScoped { alljoyn_securityapplicationproxy_geteccpublickey(proxy, eccPublicKey?.getPointer(this)) }

fun alljoyn_securityapplicationproxy_eccpublickey_destroy(eccPublicKey: CPointer<*>?): Unit = proc(procs, 541, "MSAJApi.dll", "alljoyn_securityapplicationproxy_eccpublickey_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(address(eccPublicKey))

fun alljoyn_securityapplicationproxy_eccpublickey_destroy(eccPublicKey: CValuesRef<*>?): Unit = memScoped { alljoyn_securityapplicationproxy_eccpublickey_destroy(eccPublicKey?.getPointer(this)) }

fun alljoyn_securityapplicationproxy_signmanifest(unsignedManifestXml: CPointer<*>?, identityCertificatePem: CPointer<*>?, signingPrivateKeyPem: CPointer<*>?, signedManifestXml: CPointer<*>?): Int = proc(procs, 542, "MSAJApi.dll", "alljoyn_securityapplicationproxy_signmanifest").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(unsignedManifestXml), address(identityCertificatePem), address(signingPrivateKeyPem), address(signedManifestXml))

fun alljoyn_securityapplicationproxy_signmanifest(unsignedManifestXml: CValuesRef<*>?, identityCertificatePem: CValuesRef<*>?, signingPrivateKeyPem: CValuesRef<*>?, signedManifestXml: CValuesRef<*>?): Int = memScoped { alljoyn_securityapplicationproxy_signmanifest(unsignedManifestXml?.getPointer(this), identityCertificatePem?.getPointer(this), signingPrivateKeyPem?.getPointer(this), signedManifestXml?.getPointer(this)) }

fun alljoyn_securityapplicationproxy_manifest_destroy(signedManifestXml: CPointer<*>?): Unit = proc(procs, 543, "MSAJApi.dll", "alljoyn_securityapplicationproxy_manifest_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(address(signedManifestXml))

fun alljoyn_securityapplicationproxy_manifest_destroy(signedManifestXml: CValuesRef<*>?): Unit = memScoped { alljoyn_securityapplicationproxy_manifest_destroy(signedManifestXml?.getPointer(this)) }

fun alljoyn_securityapplicationproxy_computemanifestdigest(unsignedManifestXml: CPointer<*>?, identityCertificatePem: CPointer<*>?, digest: CPointer<*>?, digestSize: CPointer<*>?): Int = proc(procs, 544, "MSAJApi.dll", "alljoyn_securityapplicationproxy_computemanifestdigest").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(unsignedManifestXml), address(identityCertificatePem), address(digest), address(digestSize))

fun alljoyn_securityapplicationproxy_computemanifestdigest(unsignedManifestXml: CValuesRef<*>?, identityCertificatePem: CValuesRef<*>?, digest: CValuesRef<*>?, digestSize: CValuesRef<*>?): Int = memScoped { alljoyn_securityapplicationproxy_computemanifestdigest(unsignedManifestXml?.getPointer(this), identityCertificatePem?.getPointer(this), digest?.getPointer(this), digestSize?.getPointer(this)) }

fun alljoyn_securityapplicationproxy_digest_destroy(digest: CPointer<*>?): Unit = proc(procs, 545, "MSAJApi.dll", "alljoyn_securityapplicationproxy_digest_destroy").toCPointer<CFunction<(Long) -> Unit>>()!!(address(digest))

fun alljoyn_securityapplicationproxy_digest_destroy(digest: CValuesRef<*>?): Unit = memScoped { alljoyn_securityapplicationproxy_digest_destroy(digest?.getPointer(this)) }

fun alljoyn_securityapplicationproxy_setmanifestsignature(unsignedManifestXml: CPointer<*>?, identityCertificatePem: CPointer<*>?, signature: CPointer<*>?, signatureSize: ULong, signedManifestXml: CPointer<*>?): Int = proc(procs, 546, "MSAJApi.dll", "alljoyn_securityapplicationproxy_setmanifestsignature").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(unsignedManifestXml), address(identityCertificatePem), address(signature), signatureSize.toLong(), address(signedManifestXml))

fun alljoyn_securityapplicationproxy_setmanifestsignature(unsignedManifestXml: CValuesRef<*>?, identityCertificatePem: CValuesRef<*>?, signature: CValuesRef<*>?, signatureSize: ULong, signedManifestXml: CValuesRef<*>?): Int = memScoped { alljoyn_securityapplicationproxy_setmanifestsignature(unsignedManifestXml?.getPointer(this), identityCertificatePem?.getPointer(this), signature?.getPointer(this), signatureSize, signedManifestXml?.getPointer(this)) }

typealias QStatus = Int

const val ER_OK: Int = 0

const val ER_FAIL: Int = 1

const val ER_UTF_CONVERSION_FAILED: Int = 2

const val ER_BUFFER_TOO_SMALL: Int = 3

const val ER_OS_ERROR: Int = 4

const val ER_OUT_OF_MEMORY: Int = 5

const val ER_SOCKET_BIND_ERROR: Int = 6

const val ER_INIT_FAILED: Int = 7

const val ER_WOULDBLOCK: Int = 8

const val ER_NOT_IMPLEMENTED: Int = 9

const val ER_TIMEOUT: Int = 10

const val ER_SOCK_OTHER_END_CLOSED: Int = 11

const val ER_BAD_ARG_1: Int = 12

const val ER_BAD_ARG_2: Int = 13

const val ER_BAD_ARG_3: Int = 14

const val ER_BAD_ARG_4: Int = 15

const val ER_BAD_ARG_5: Int = 16

const val ER_BAD_ARG_6: Int = 17

const val ER_BAD_ARG_7: Int = 18

const val ER_BAD_ARG_8: Int = 19

const val ER_INVALID_ADDRESS: Int = 20

const val ER_INVALID_DATA: Int = 21

const val ER_READ_ERROR: Int = 22

const val ER_WRITE_ERROR: Int = 23

const val ER_OPEN_FAILED: Int = 24

const val ER_PARSE_ERROR: Int = 25

const val ER_END_OF_DATA: Int = 26

const val ER_CONN_REFUSED: Int = 27

const val ER_BAD_ARG_COUNT: Int = 28

const val ER_WARNING: Int = 29

const val ER_EOF: Int = 30

const val ER_DEADLOCK: Int = 31

const val ER_COMMON_ERRORS: Int = 4096

const val ER_STOPPING_THREAD: Int = 4097

const val ER_ALERTED_THREAD: Int = 4098

const val ER_XML_MALFORMED: Int = 4099

const val ER_AUTH_FAIL: Int = 4100

const val ER_AUTH_USER_REJECT: Int = 4101

const val ER_NO_SUCH_ALARM: Int = 4102

const val ER_TIMER_FALLBEHIND: Int = 4103

const val ER_SSL_ERRORS: Int = 4104

const val ER_SSL_INIT: Int = 4105

const val ER_SSL_CONNECT: Int = 4106

const val ER_SSL_VERIFY: Int = 4107

const val ER_EXTERNAL_THREAD: Int = 4108

const val ER_CRYPTO_ERROR: Int = 4109

const val ER_CRYPTO_TRUNCATED: Int = 4110

const val ER_CRYPTO_KEY_UNAVAILABLE: Int = 4111

const val ER_BAD_HOSTNAME: Int = 4112

const val ER_CRYPTO_KEY_UNUSABLE: Int = 4113

const val ER_EMPTY_KEY_BLOB: Int = 4114

const val ER_CORRUPT_KEYBLOB: Int = 4115

const val ER_INVALID_KEY_ENCODING: Int = 4116

const val ER_DEAD_THREAD: Int = 4117

const val ER_THREAD_RUNNING: Int = 4118

const val ER_THREAD_STOPPING: Int = 4119

const val ER_BAD_STRING_ENCODING: Int = 4120

const val ER_CRYPTO_INSUFFICIENT_SECURITY: Int = 4121

const val ER_CRYPTO_ILLEGAL_PARAMETERS: Int = 4122

const val ER_CRYPTO_HASH_UNINITIALIZED: Int = 4123

const val ER_THREAD_NO_WAIT: Int = 4124

const val ER_TIMER_EXITING: Int = 4125

const val ER_INVALID_GUID: Int = 4126

const val ER_THREADPOOL_EXHAUSTED: Int = 4127

const val ER_THREADPOOL_STOPPING: Int = 4128

const val ER_INVALID_STREAM: Int = 4129

const val ER_TIMER_FULL: Int = 4130

const val ER_IODISPATCH_STOPPING: Int = 4131

const val ER_SLAP_INVALID_PACKET_LEN: Int = 4132

const val ER_SLAP_HDR_CHECKSUM_ERROR: Int = 4133

const val ER_SLAP_INVALID_PACKET_TYPE: Int = 4134

const val ER_SLAP_LEN_MISMATCH: Int = 4135

const val ER_SLAP_PACKET_TYPE_MISMATCH: Int = 4136

const val ER_SLAP_CRC_ERROR: Int = 4137

const val ER_SLAP_ERROR: Int = 4138

const val ER_SLAP_OTHER_END_CLOSED: Int = 4139

const val ER_TIMER_NOT_ALLOWED: Int = 4140

const val ER_NOT_CONN: Int = 4141

const val ER_XML_CONVERTER_ERROR: Int = 8192

const val ER_XML_INVALID_RULES_COUNT: Int = 8193

const val ER_XML_INTERFACE_MEMBERS_MISSING: Int = 8194

const val ER_XML_INVALID_MEMBER_TYPE: Int = 8195

const val ER_XML_INVALID_MEMBER_ACTION: Int = 8196

const val ER_XML_MEMBER_DENY_ACTION_WITH_OTHER: Int = 8197

const val ER_XML_INVALID_ANNOTATIONS_COUNT: Int = 8198

const val ER_XML_INVALID_ELEMENT_NAME: Int = 8199

const val ER_XML_INVALID_ATTRIBUTE_VALUE: Int = 8200

const val ER_XML_INVALID_SECURITY_LEVEL_ANNOTATION_VALUE: Int = 8201

const val ER_XML_INVALID_ELEMENT_CHILDREN_COUNT: Int = 8202

const val ER_XML_INVALID_POLICY_VERSION: Int = 8203

const val ER_XML_INVALID_POLICY_SERIAL_NUMBER: Int = 8204

const val ER_XML_INVALID_ACL_PEER_TYPE: Int = 8205

const val ER_XML_INVALID_ACL_PEER_CHILDREN_COUNT: Int = 8206

const val ER_XML_ACL_ALL_TYPE_PEER_WITH_OTHERS: Int = 8207

const val ER_XML_INVALID_ACL_PEER_PUBLIC_KEY: Int = 8208

const val ER_XML_ACL_PEER_NOT_UNIQUE: Int = 8209

const val ER_XML_ACL_PEER_PUBLIC_KEY_SET: Int = 8210

const val ER_XML_ACLS_MISSING: Int = 8211

const val ER_XML_ACL_PEERS_MISSING: Int = 8212

const val ER_XML_INVALID_OBJECT_PATH: Int = 8213

const val ER_XML_INVALID_INTERFACE_NAME: Int = 8214

const val ER_XML_INVALID_MEMBER_NAME: Int = 8215

const val ER_XML_INVALID_MANIFEST_VERSION: Int = 8216

const val ER_XML_INVALID_OID: Int = 8217

const val ER_XML_INVALID_BASE64: Int = 8218

const val ER_XML_INTERFACE_NAME_NOT_UNIQUE: Int = 8219

const val ER_XML_MEMBER_NAME_NOT_UNIQUE: Int = 8220

const val ER_XML_OBJECT_PATH_NOT_UNIQUE: Int = 8221

const val ER_XML_ANNOTATION_NOT_UNIQUE: Int = 8222

const val ER_NONE: Int = 65535

const val ER_BUS_ERRORS: Int = 36864

const val ER_BUS_READ_ERROR: Int = 36865

const val ER_BUS_WRITE_ERROR: Int = 36866

const val ER_BUS_BAD_VALUE_TYPE: Int = 36867

const val ER_BUS_BAD_HEADER_FIELD: Int = 36868

const val ER_BUS_BAD_SIGNATURE: Int = 36869

const val ER_BUS_BAD_OBJ_PATH: Int = 36870

const val ER_BUS_BAD_MEMBER_NAME: Int = 36871

const val ER_BUS_BAD_INTERFACE_NAME: Int = 36872

const val ER_BUS_BAD_ERROR_NAME: Int = 36873

const val ER_BUS_BAD_BUS_NAME: Int = 36874

const val ER_BUS_NAME_TOO_LONG: Int = 36875

const val ER_BUS_BAD_LENGTH: Int = 36876

const val ER_BUS_BAD_VALUE: Int = 36877

const val ER_BUS_BAD_HDR_FLAGS: Int = 36878

const val ER_BUS_BAD_BODY_LEN: Int = 36879

const val ER_BUS_BAD_HEADER_LEN: Int = 36880

const val ER_BUS_UNKNOWN_SERIAL: Int = 36881

const val ER_BUS_UNKNOWN_PATH: Int = 36882

const val ER_BUS_UNKNOWN_INTERFACE: Int = 36883

const val ER_BUS_ESTABLISH_FAILED: Int = 36884

const val ER_BUS_UNEXPECTED_SIGNATURE: Int = 36885

const val ER_BUS_INTERFACE_MISSING: Int = 36886

const val ER_BUS_PATH_MISSING: Int = 36887

const val ER_BUS_MEMBER_MISSING: Int = 36888

const val ER_BUS_REPLY_SERIAL_MISSING: Int = 36889

const val ER_BUS_ERROR_NAME_MISSING: Int = 36890

const val ER_BUS_INTERFACE_NO_SUCH_MEMBER: Int = 36891

const val ER_BUS_NO_SUCH_OBJECT: Int = 36892

const val ER_BUS_OBJECT_NO_SUCH_MEMBER: Int = 36893

const val ER_BUS_OBJECT_NO_SUCH_INTERFACE: Int = 36894

const val ER_BUS_NO_SUCH_INTERFACE: Int = 36895

const val ER_BUS_MEMBER_NO_SUCH_SIGNATURE: Int = 36896

const val ER_BUS_NOT_NUL_TERMINATED: Int = 36897

const val ER_BUS_NO_SUCH_PROPERTY: Int = 36898

const val ER_BUS_SET_WRONG_SIGNATURE: Int = 36899

const val ER_BUS_PROPERTY_VALUE_NOT_SET: Int = 36900

const val ER_BUS_PROPERTY_ACCESS_DENIED: Int = 36901

const val ER_BUS_NO_TRANSPORTS: Int = 36902

const val ER_BUS_BAD_TRANSPORT_ARGS: Int = 36903

const val ER_BUS_NO_ROUTE: Int = 36904

const val ER_BUS_NO_ENDPOINT: Int = 36905

const val ER_BUS_BAD_SEND_PARAMETER: Int = 36906

const val ER_BUS_UNMATCHED_REPLY_SERIAL: Int = 36907

const val ER_BUS_BAD_SENDER_ID: Int = 36908

const val ER_BUS_TRANSPORT_NOT_STARTED: Int = 36909

const val ER_BUS_EMPTY_MESSAGE: Int = 36910

const val ER_BUS_NOT_OWNER: Int = 36911

const val ER_BUS_SET_PROPERTY_REJECTED: Int = 36912

const val ER_BUS_CONNECT_FAILED: Int = 36913

const val ER_BUS_REPLY_IS_ERROR_MESSAGE: Int = 36914

const val ER_BUS_NOT_AUTHENTICATING: Int = 36915

const val ER_BUS_NO_LISTENER: Int = 36916

const val ER_BUS_NOT_ALLOWED: Int = 36918

const val ER_BUS_WRITE_QUEUE_FULL: Int = 36919

const val ER_BUS_ENDPOINT_CLOSING: Int = 36920

const val ER_BUS_INTERFACE_MISMATCH: Int = 36921

const val ER_BUS_MEMBER_ALREADY_EXISTS: Int = 36922

const val ER_BUS_PROPERTY_ALREADY_EXISTS: Int = 36923

const val ER_BUS_IFACE_ALREADY_EXISTS: Int = 36924

const val ER_BUS_ERROR_RESPONSE: Int = 36925

const val ER_BUS_BAD_XML: Int = 36926

const val ER_BUS_BAD_CHILD_PATH: Int = 36927

const val ER_BUS_OBJ_ALREADY_EXISTS: Int = 36928

const val ER_BUS_OBJ_NOT_FOUND: Int = 36929

const val ER_BUS_CANNOT_EXPAND_MESSAGE: Int = 36930

const val ER_BUS_NOT_COMPRESSED: Int = 36931

const val ER_BUS_ALREADY_CONNECTED: Int = 36932

const val ER_BUS_NOT_CONNECTED: Int = 36933

const val ER_BUS_ALREADY_LISTENING: Int = 36934

const val ER_BUS_KEY_UNAVAILABLE: Int = 36935

const val ER_BUS_TRUNCATED: Int = 36936

const val ER_BUS_KEY_STORE_NOT_LOADED: Int = 36937

const val ER_BUS_NO_AUTHENTICATION_MECHANISM: Int = 36938

const val ER_BUS_BUS_ALREADY_STARTED: Int = 36939

const val ER_BUS_BUS_NOT_STARTED: Int = 36940

const val ER_BUS_KEYBLOB_OP_INVALID: Int = 36941

const val ER_BUS_INVALID_HEADER_CHECKSUM: Int = 36942

const val ER_BUS_MESSAGE_NOT_ENCRYPTED: Int = 36943

const val ER_BUS_INVALID_HEADER_SERIAL: Int = 36944

const val ER_BUS_TIME_TO_LIVE_EXPIRED: Int = 36945

const val ER_BUS_HDR_EXPANSION_INVALID: Int = 36946

const val ER_BUS_MISSING_COMPRESSION_TOKEN: Int = 36947

const val ER_BUS_NO_PEER_GUID: Int = 36948

const val ER_BUS_MESSAGE_DECRYPTION_FAILED: Int = 36949

const val ER_BUS_SECURITY_FATAL: Int = 36950

const val ER_BUS_KEY_EXPIRED: Int = 36951

const val ER_BUS_CORRUPT_KEYSTORE: Int = 36952

const val ER_BUS_NO_CALL_FOR_REPLY: Int = 36953

const val ER_BUS_NOT_A_COMPLETE_TYPE: Int = 36954

const val ER_BUS_POLICY_VIOLATION: Int = 36955

const val ER_BUS_NO_SUCH_SERVICE: Int = 36956

const val ER_BUS_TRANSPORT_NOT_AVAILABLE: Int = 36957

const val ER_BUS_INVALID_AUTH_MECHANISM: Int = 36958

const val ER_BUS_KEYSTORE_VERSION_MISMATCH: Int = 36959

const val ER_BUS_BLOCKING_CALL_NOT_ALLOWED: Int = 36960

const val ER_BUS_SIGNATURE_MISMATCH: Int = 36961

const val ER_BUS_STOPPING: Int = 36962

const val ER_BUS_METHOD_CALL_ABORTED: Int = 36963

const val ER_BUS_CANNOT_ADD_INTERFACE: Int = 36964

const val ER_BUS_CANNOT_ADD_HANDLER: Int = 36965

const val ER_BUS_KEYSTORE_NOT_LOADED: Int = 36966

const val ER_BUS_NO_SUCH_HANDLE: Int = 36971

const val ER_BUS_HANDLES_NOT_ENABLED: Int = 36972

const val ER_BUS_HANDLES_MISMATCH: Int = 36973

const val ER_BUS_NO_SESSION: Int = 36975

const val ER_BUS_ELEMENT_NOT_FOUND: Int = 36976

const val ER_BUS_NOT_A_DICTIONARY: Int = 36977

const val ER_BUS_WAIT_FAILED: Int = 36978

const val ER_BUS_BAD_SESSION_OPTS: Int = 36980

const val ER_BUS_CONNECTION_REJECTED: Int = 36981

const val ER_DBUS_REQUEST_NAME_REPLY_PRIMARY_OWNER: Int = 36982

const val ER_DBUS_REQUEST_NAME_REPLY_IN_QUEUE: Int = 36983

const val ER_DBUS_REQUEST_NAME_REPLY_EXISTS: Int = 36984

const val ER_DBUS_REQUEST_NAME_REPLY_ALREADY_OWNER: Int = 36985

const val ER_DBUS_RELEASE_NAME_REPLY_RELEASED: Int = 36986

const val ER_DBUS_RELEASE_NAME_REPLY_NON_EXISTENT: Int = 36987

const val ER_DBUS_RELEASE_NAME_REPLY_NOT_OWNER: Int = 36988

const val ER_DBUS_START_REPLY_ALREADY_RUNNING: Int = 36990

const val ER_ALLJOYN_BINDSESSIONPORT_REPLY_ALREADY_EXISTS: Int = 36992

const val ER_ALLJOYN_BINDSESSIONPORT_REPLY_FAILED: Int = 36993

const val ER_ALLJOYN_JOINSESSION_REPLY_NO_SESSION: Int = 36995

const val ER_ALLJOYN_JOINSESSION_REPLY_UNREACHABLE: Int = 36996

const val ER_ALLJOYN_JOINSESSION_REPLY_CONNECT_FAILED: Int = 36997

const val ER_ALLJOYN_JOINSESSION_REPLY_REJECTED: Int = 36998

const val ER_ALLJOYN_JOINSESSION_REPLY_BAD_SESSION_OPTS: Int = 36999

const val ER_ALLJOYN_JOINSESSION_REPLY_FAILED: Int = 37000

const val ER_ALLJOYN_LEAVESESSION_REPLY_NO_SESSION: Int = 37002

const val ER_ALLJOYN_LEAVESESSION_REPLY_FAILED: Int = 37003

const val ER_ALLJOYN_ADVERTISENAME_REPLY_TRANSPORT_NOT_AVAILABLE: Int = 37004

const val ER_ALLJOYN_ADVERTISENAME_REPLY_ALREADY_ADVERTISING: Int = 37005

const val ER_ALLJOYN_ADVERTISENAME_REPLY_FAILED: Int = 37006

const val ER_ALLJOYN_CANCELADVERTISENAME_REPLY_FAILED: Int = 37008

const val ER_ALLJOYN_FINDADVERTISEDNAME_REPLY_TRANSPORT_NOT_AVAILABLE: Int = 37009

const val ER_ALLJOYN_FINDADVERTISEDNAME_REPLY_ALREADY_DISCOVERING: Int = 37010

const val ER_ALLJOYN_FINDADVERTISEDNAME_REPLY_FAILED: Int = 37011

const val ER_ALLJOYN_CANCELFINDADVERTISEDNAME_REPLY_FAILED: Int = 37013

const val ER_BUS_UNEXPECTED_DISPOSITION: Int = 37014

const val ER_BUS_INTERFACE_ACTIVATED: Int = 37015

const val ER_ALLJOYN_UNBINDSESSIONPORT_REPLY_BAD_PORT: Int = 37016

const val ER_ALLJOYN_UNBINDSESSIONPORT_REPLY_FAILED: Int = 37017

const val ER_ALLJOYN_BINDSESSIONPORT_REPLY_INVALID_OPTS: Int = 37018

const val ER_ALLJOYN_JOINSESSION_REPLY_ALREADY_JOINED: Int = 37019

const val ER_BUS_SELF_CONNECT: Int = 37020

const val ER_BUS_SECURITY_NOT_ENABLED: Int = 37021

const val ER_BUS_LISTENER_ALREADY_SET: Int = 37022

const val ER_BUS_PEER_AUTH_VERSION_MISMATCH: Int = 37023

const val ER_ALLJOYN_SETLINKTIMEOUT_REPLY_NOT_SUPPORTED: Int = 37024

const val ER_ALLJOYN_SETLINKTIMEOUT_REPLY_NO_DEST_SUPPORT: Int = 37025

const val ER_ALLJOYN_SETLINKTIMEOUT_REPLY_FAILED: Int = 37026

const val ER_ALLJOYN_ACCESS_PERMISSION_WARNING: Int = 37027

const val ER_ALLJOYN_ACCESS_PERMISSION_ERROR: Int = 37028

const val ER_BUS_DESTINATION_NOT_AUTHENTICATED: Int = 37029

const val ER_BUS_ENDPOINT_REDIRECTED: Int = 37030

const val ER_BUS_AUTHENTICATION_PENDING: Int = 37031

const val ER_BUS_NOT_AUTHORIZED: Int = 37032

const val ER_PACKET_BUS_NO_SUCH_CHANNEL: Int = 37033

const val ER_PACKET_BAD_FORMAT: Int = 37034

const val ER_PACKET_CONNECT_TIMEOUT: Int = 37035

const val ER_PACKET_CHANNEL_FAIL: Int = 37036

const val ER_PACKET_TOO_LARGE: Int = 37037

const val ER_PACKET_BAD_PARAMETER: Int = 37038

const val ER_PACKET_BAD_CRC: Int = 37039

const val ER_RENDEZVOUS_SERVER_DEACTIVATED_USER: Int = 37067

const val ER_RENDEZVOUS_SERVER_UNKNOWN_USER: Int = 37068

const val ER_UNABLE_TO_CONNECT_TO_RENDEZVOUS_SERVER: Int = 37069

const val ER_NOT_CONNECTED_TO_RENDEZVOUS_SERVER: Int = 37070

const val ER_UNABLE_TO_SEND_MESSAGE_TO_RENDEZVOUS_SERVER: Int = 37071

const val ER_INVALID_RENDEZVOUS_SERVER_INTERFACE_MESSAGE: Int = 37072

const val ER_INVALID_PERSISTENT_CONNECTION_MESSAGE_RESPONSE: Int = 37073

const val ER_INVALID_ON_DEMAND_CONNECTION_MESSAGE_RESPONSE: Int = 37074

const val ER_INVALID_HTTP_METHOD_USED_FOR_RENDEZVOUS_SERVER_INTERFACE_MESSAGE: Int = 37075

const val ER_RENDEZVOUS_SERVER_ERR500_INTERNAL_ERROR: Int = 37076

const val ER_RENDEZVOUS_SERVER_ERR503_STATUS_UNAVAILABLE: Int = 37077

const val ER_RENDEZVOUS_SERVER_ERR401_UNAUTHORIZED_REQUEST: Int = 37078

const val ER_RENDEZVOUS_SERVER_UNRECOVERABLE_ERROR: Int = 37079

const val ER_RENDEZVOUS_SERVER_ROOT_CERTIFICATE_UNINITIALIZED: Int = 37080

const val ER_BUS_NO_SUCH_ANNOTATION: Int = 37081

const val ER_BUS_ANNOTATION_ALREADY_EXISTS: Int = 37082

const val ER_SOCK_CLOSING: Int = 37083

const val ER_NO_SUCH_DEVICE: Int = 37084

const val ER_P2P: Int = 37085

const val ER_P2P_TIMEOUT: Int = 37086

const val ER_P2P_NOT_CONNECTED: Int = 37087

const val ER_BAD_TRANSPORT_MASK: Int = 37088

const val ER_PROXIMITY_CONNECTION_ESTABLISH_FAIL: Int = 37089

const val ER_PROXIMITY_NO_PEERS_FOUND: Int = 37090

const val ER_BUS_OBJECT_NOT_REGISTERED: Int = 37091

const val ER_P2P_DISABLED: Int = 37092

const val ER_P2P_BUSY: Int = 37093

const val ER_BUS_INCOMPATIBLE_DAEMON: Int = 37094

const val ER_P2P_NO_GO: Int = 37095

const val ER_P2P_NO_STA: Int = 37096

const val ER_P2P_FORBIDDEN: Int = 37097

const val ER_ALLJOYN_ONAPPSUSPEND_REPLY_FAILED: Int = 37098

const val ER_ALLJOYN_ONAPPSUSPEND_REPLY_UNSUPPORTED: Int = 37099

const val ER_ALLJOYN_ONAPPRESUME_REPLY_FAILED: Int = 37100

const val ER_ALLJOYN_ONAPPRESUME_REPLY_UNSUPPORTED: Int = 37101

const val ER_BUS_NO_SUCH_MESSAGE: Int = 37102

const val ER_ALLJOYN_REMOVESESSIONMEMBER_REPLY_NO_SESSION: Int = 37103

const val ER_ALLJOYN_REMOVESESSIONMEMBER_NOT_BINDER: Int = 37104

const val ER_ALLJOYN_REMOVESESSIONMEMBER_NOT_MULTIPOINT: Int = 37105

const val ER_ALLJOYN_REMOVESESSIONMEMBER_NOT_FOUND: Int = 37106

const val ER_ALLJOYN_REMOVESESSIONMEMBER_INCOMPATIBLE_REMOTE_DAEMON: Int = 37107

const val ER_ALLJOYN_REMOVESESSIONMEMBER_REPLY_FAILED: Int = 37108

const val ER_BUS_REMOVED_BY_BINDER: Int = 37109

const val ER_BUS_MATCH_RULE_NOT_FOUND: Int = 37110

const val ER_ALLJOYN_PING_FAILED: Int = 37111

const val ER_ALLJOYN_PING_REPLY_UNREACHABLE: Int = 37112

const val ER_UDP_MSG_TOO_LONG: Int = 37113

const val ER_UDP_DEMUX_NO_ENDPOINT: Int = 37114

const val ER_UDP_NO_NETWORK: Int = 37115

const val ER_UDP_UNEXPECTED_LENGTH: Int = 37116

const val ER_UDP_UNEXPECTED_FLOW: Int = 37117

const val ER_UDP_DISCONNECT: Int = 37118

const val ER_UDP_NOT_IMPLEMENTED: Int = 37119

const val ER_UDP_NO_LISTENER: Int = 37120

const val ER_UDP_STOPPING: Int = 37121

const val ER_ARDP_BACKPRESSURE: Int = 37122

const val ER_UDP_BACKPRESSURE: Int = 37123

const val ER_ARDP_INVALID_STATE: Int = 37124

const val ER_ARDP_TTL_EXPIRED: Int = 37125

const val ER_ARDP_PERSIST_TIMEOUT: Int = 37126

const val ER_ARDP_PROBE_TIMEOUT: Int = 37127

const val ER_ARDP_REMOTE_CONNECTION_RESET: Int = 37128

const val ER_UDP_BUSHELLO: Int = 37129

const val ER_UDP_MESSAGE: Int = 37130

const val ER_UDP_INVALID: Int = 37131

const val ER_UDP_UNSUPPORTED: Int = 37132

const val ER_UDP_ENDPOINT_STALLED: Int = 37133

const val ER_ARDP_INVALID_RESPONSE: Int = 37134

const val ER_ARDP_INVALID_CONNECTION: Int = 37135

const val ER_UDP_LOCAL_DISCONNECT: Int = 37136

const val ER_UDP_EARLY_EXIT: Int = 37137

const val ER_UDP_LOCAL_DISCONNECT_FAIL: Int = 37138

const val ER_ARDP_DISCONNECTING: Int = 37139

const val ER_ALLJOYN_PING_REPLY_INCOMPATIBLE_REMOTE_ROUTING_NODE: Int = 37140

const val ER_ALLJOYN_PING_REPLY_TIMEOUT: Int = 37141

const val ER_ALLJOYN_PING_REPLY_UNKNOWN_NAME: Int = 37142

const val ER_ALLJOYN_PING_REPLY_FAILED: Int = 37143

const val ER_TCP_MAX_UNTRUSTED: Int = 37144

const val ER_ALLJOYN_PING_REPLY_IN_PROGRESS: Int = 37145

const val ER_LANGUAGE_NOT_SUPPORTED: Int = 37146

const val ER_ABOUT_FIELD_ALREADY_SPECIFIED: Int = 37147

const val ER_UDP_NOT_DISCONNECTED: Int = 37148

const val ER_UDP_ENDPOINT_NOT_STARTED: Int = 37149

const val ER_UDP_ENDPOINT_REMOVED: Int = 37150

const val ER_ARDP_VERSION_NOT_SUPPORTED: Int = 37151

const val ER_CONNECTION_LIMIT_EXCEEDED: Int = 37152

const val ER_ARDP_WRITE_BLOCKED: Int = 37153

const val ER_PERMISSION_DENIED: Int = 37154

const val ER_ABOUT_DEFAULT_LANGUAGE_NOT_SPECIFIED: Int = 37155

const val ER_ABOUT_SESSIONPORT_NOT_BOUND: Int = 37156

const val ER_ABOUT_ABOUTDATA_MISSING_REQUIRED_FIELD: Int = 37157

const val ER_ABOUT_INVALID_ABOUTDATA_LISTENER: Int = 37158

const val ER_BUS_PING_GROUP_NOT_FOUND: Int = 37159

const val ER_BUS_REMOVED_BY_BINDER_SELF: Int = 37160

const val ER_INVALID_CONFIG: Int = 37161

const val ER_ABOUT_INVALID_ABOUTDATA_FIELD_VALUE: Int = 37162

const val ER_ABOUT_INVALID_ABOUTDATA_FIELD_APPID_SIZE: Int = 37163

const val ER_BUS_TRANSPORT_ACCESS_DENIED: Int = 37164

const val ER_INVALID_CERTIFICATE: Int = 37165

const val ER_CERTIFICATE_NOT_FOUND: Int = 37166

const val ER_DUPLICATE_CERTIFICATE: Int = 37167

const val ER_UNKNOWN_CERTIFICATE: Int = 37168

const val ER_MISSING_DIGEST_IN_CERTIFICATE: Int = 37169

const val ER_DIGEST_MISMATCH: Int = 37170

const val ER_DUPLICATE_KEY: Int = 37171

const val ER_NO_COMMON_TRUST: Int = 37172

const val ER_MANIFEST_NOT_FOUND: Int = 37173

const val ER_INVALID_CERT_CHAIN: Int = 37174

const val ER_NO_TRUST_ANCHOR: Int = 37175

const val ER_INVALID_APPLICATION_STATE: Int = 37176

const val ER_FEATURE_NOT_AVAILABLE: Int = 37177

const val ER_KEY_STORE_ALREADY_INITIALIZED: Int = 37178

const val ER_KEY_STORE_ID_NOT_YET_SET: Int = 37179

const val ER_POLICY_NOT_NEWER: Int = 37180

const val ER_MANIFEST_REJECTED: Int = 37181

const val ER_INVALID_CERTIFICATE_USAGE: Int = 37182

const val ER_INVALID_SIGNAL_EMISSION_TYPE: Int = 37183

const val ER_APPLICATION_STATE_LISTENER_ALREADY_EXISTS: Int = 37184

const val ER_APPLICATION_STATE_LISTENER_NO_SUCH_LISTENER: Int = 37185

const val ER_MANAGEMENT_ALREADY_STARTED: Int = 37186

const val ER_MANAGEMENT_NOT_STARTED: Int = 37187

const val ER_BUS_DESCRIPTION_ALREADY_EXISTS: Int = 37188

typealias alljoyn_about_announceflag = Int

const val UNANNOUNCED: Int = 0

const val ANNOUNCED: Int = 1

typealias alljoyn_aboutdata = Long

typealias alljoyn_aboutdatalistener = Long

class alljoyn_aboutdatalistener_callbacks(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var about_datalistener_getaboutdata: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var about_datalistener_getannouncedaboutdata: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias alljoyn_abouticon = Long

typealias alljoyn_abouticonobj = Long

typealias alljoyn_abouticonproxy = Long

typealias alljoyn_aboutlistener = Long

class alljoyn_aboutlistener_callback(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var about_listener_announced: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

typealias alljoyn_aboutobj = Long

typealias alljoyn_aboutobjectdescription = Long

typealias alljoyn_aboutproxy = Long

typealias alljoyn_applicationstate = Int

const val NOT_CLAIMABLE: Int = 0

const val CLAIMABLE: Int = 1

const val CLAIMED: Int = 2

const val NEED_UPDATE: Int = 3

typealias alljoyn_applicationstatelistener = Long

class alljoyn_applicationstatelistener_callbacks(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var state: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

typealias alljoyn_authlistener = Long

class alljoyn_authlistener_callbacks(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var request_credentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var verify_credentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var security_violation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var authentication_complete: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class alljoyn_authlistenerasync_callbacks(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var request_credentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var verify_credentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var security_violation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var authentication_complete: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias alljoyn_autopinger = Long

typealias alljoyn_busattachment = Long

typealias alljoyn_buslistener = Long

class alljoyn_buslistener_callbacks(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var listener_registered: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var listener_unregistered: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var found_advertised_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lost_advertised_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var name_owner_changed: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var bus_stopping: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var bus_disconnected: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var property_changed: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

typealias alljoyn_busobject = Long

class alljoyn_busobject_callbacks(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var property_get: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var property_set: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var object_registered: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var object_unregistered: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class alljoyn_busobject_methodentry(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var member: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var method_handler: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class alljoyn_certificateid(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var serial: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var serialLen: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var issuerPublicKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var issuerAki: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var issuerAkiLen: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
}

class alljoyn_certificateidarray(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var count: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ids: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias alljoyn_claimcapability_masks = Int

const val CAPABLE_ECDHE_NULL: Int = 1

const val CAPABLE_ECDHE_ECDSA: Int = 4

const val CAPABLE_ECDHE_SPEKE: Int = 8

typealias alljoyn_claimcapabilityadditionalinfo_masks = Int

const val PASSWORD_GENERATED_BY_SECURITY_MANAGER: Int = 1

const val PASSWORD_GENERATED_BY_APPLICATION: Int = 2

typealias alljoyn_credentials = Long

typealias alljoyn_interfacedescription = Long

class alljoyn_interfacedescription_member(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var iface: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var memberType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var signature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var returnSignature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var argNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var internal_member: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class alljoyn_interfacedescription_property(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var signature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var access: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var internal_property: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias alljoyn_interfacedescription_securitypolicy = Int

const val AJ_IFC_SECURITY_INHERIT: Int = 0

const val AJ_IFC_SECURITY_REQUIRED: Int = 1

const val AJ_IFC_SECURITY_OFF: Int = 2

typealias alljoyn_keystore = Long

typealias alljoyn_keystorelistener = Long

class alljoyn_keystorelistener_callbacks(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var load_request: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var store_request: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class alljoyn_keystorelistener_with_synchronization_callbacks(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var load_request: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var store_request: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var acquire_exclusive_lock: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var release_exclusive_lock: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class alljoyn_manifestarray(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var count: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var xmls: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias alljoyn_message = Long

typealias alljoyn_messagetype = Int

const val ALLJOYN_MESSAGE_INVALID: Int = 0

const val ALLJOYN_MESSAGE_METHOD_CALL: Int = 1

const val ALLJOYN_MESSAGE_METHOD_RET: Int = 2

const val ALLJOYN_MESSAGE_ERROR: Int = 3

const val ALLJOYN_MESSAGE_SIGNAL: Int = 4

typealias alljoyn_msgarg = Long

typealias alljoyn_observer = Long

typealias alljoyn_observerlistener = Long

class alljoyn_observerlistener_callback(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var object_discovered: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var object_lost: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias alljoyn_permissionconfigurationlistener = Long

class alljoyn_permissionconfigurationlistener_callbacks(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var factory_reset: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var policy_changed: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var start_management: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var end_management: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias alljoyn_permissionconfigurator = Long

typealias alljoyn_pinglistener = Long

class alljoyn_pinglistener_callback(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var destination_found: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var destination_lost: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias alljoyn_proxybusobject = Long

typealias alljoyn_proxybusobject_ref = Long

typealias alljoyn_securityapplicationproxy = Long

typealias alljoyn_sessionlistener = Long

class alljoyn_sessionlistener_callbacks(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var session_lost: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var session_member_added: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var session_member_removed: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias alljoyn_sessionlostreason = Int

const val ALLJOYN_SESSIONLOST_INVALID: Int = 0

const val ALLJOYN_SESSIONLOST_REMOTE_END_LEFT_SESSION: Int = 1

const val ALLJOYN_SESSIONLOST_REMOTE_END_CLOSED_ABRUPTLY: Int = 2

const val ALLJOYN_SESSIONLOST_REMOVED_BY_BINDER: Int = 3

const val ALLJOYN_SESSIONLOST_LINK_TIMEOUT: Int = 4

const val ALLJOYN_SESSIONLOST_REASON_OTHER: Int = 5

typealias alljoyn_sessionopts = Long

typealias alljoyn_sessionportlistener = Long

class alljoyn_sessionportlistener_callbacks(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var accept_session_joiner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var session_joined: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias alljoyn_typeid = Int

const val ALLJOYN_INVALID: Int = 0

const val ALLJOYN_ARRAY: Int = 97

const val ALLJOYN_BOOLEAN: Int = 98

const val ALLJOYN_DOUBLE: Int = 100

const val ALLJOYN_DICT_ENTRY: Int = 101

const val ALLJOYN_SIGNATURE: Int = 103

const val ALLJOYN_HANDLE: Int = 104

const val ALLJOYN_INT32: Int = 105

const val ALLJOYN_INT16: Int = 110

const val ALLJOYN_OBJECT_PATH: Int = 111

const val ALLJOYN_UINT16: Int = 113

const val ALLJOYN_STRUCT: Int = 114

const val ALLJOYN_STRING: Int = 115

const val ALLJOYN_UINT64: Int = 116

const val ALLJOYN_UINT32: Int = 117

const val ALLJOYN_VARIANT: Int = 118

const val ALLJOYN_INT64: Int = 120

const val ALLJOYN_BYTE: Int = 121

const val ALLJOYN_STRUCT_OPEN: Int = 40

const val ALLJOYN_STRUCT_CLOSE: Int = 41

const val ALLJOYN_DICT_ENTRY_OPEN: Int = 123

const val ALLJOYN_DICT_ENTRY_CLOSE: Int = 125

const val ALLJOYN_BOOLEAN_ARRAY: Int = 25185

const val ALLJOYN_DOUBLE_ARRAY: Int = 25697

const val ALLJOYN_INT32_ARRAY: Int = 26977

const val ALLJOYN_INT16_ARRAY: Int = 28257

const val ALLJOYN_UINT16_ARRAY: Int = 29025

const val ALLJOYN_UINT64_ARRAY: Int = 29793

const val ALLJOYN_UINT32_ARRAY: Int = 30049

const val ALLJOYN_INT64_ARRAY: Int = 30817

const val ALLJOYN_BYTE_ARRAY: Int = 31073

const val ALLJOYN_WILDCARD: Int = 42

