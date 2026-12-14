@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networking.windowswebservices

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(193)

const val WS_HTTP_HEADER_MAPPING_COMMA_SEPARATOR: Int = 1

const val WS_HTTP_HEADER_MAPPING_SEMICOLON_SEPARATOR: Int = 2

const val WS_HTTP_HEADER_MAPPING_QUOTED_VALUE: Int = 4

const val WS_HTTP_RESPONSE_MAPPING_STATUS_CODE: Int = 1

const val WS_HTTP_RESPONSE_MAPPING_STATUS_TEXT: Int = 2

const val WS_HTTP_REQUEST_MAPPING_VERB: Int = 2

const val WS_MATCH_URL_DNS_HOST: Int = 1

const val WS_MATCH_URL_DNS_FULLY_QUALIFIED_HOST: Int = 2

const val WS_MATCH_URL_NETBIOS_HOST: Int = 4

const val WS_MATCH_URL_LOCAL_HOST: Int = 8

const val WS_MATCH_URL_HOST_ADDRESSES: Int = 16

const val WS_MATCH_URL_THIS_HOST: Int = 31

const val WS_MATCH_URL_PORT: Int = 32

const val WS_MATCH_URL_EXACT_PATH: Int = 64

const val WS_MATCH_URL_PREFIX_PATH: Int = 128

const val WS_MATCH_URL_NO_QUERY: Int = 256

const val WS_MUST_UNDERSTAND_HEADER_ATTRIBUTE: Int = 1

const val WS_RELAY_HEADER_ATTRIBUTE: Int = 2

const val WS_HTTP_HEADER_AUTH_SCHEME_NONE: Int = 1

const val WS_HTTP_HEADER_AUTH_SCHEME_BASIC: Int = 2

const val WS_HTTP_HEADER_AUTH_SCHEME_DIGEST: Int = 4

const val WS_HTTP_HEADER_AUTH_SCHEME_NTLM: Int = 8

const val WS_HTTP_HEADER_AUTH_SCHEME_NEGOTIATE: Int = 16

const val WS_HTTP_HEADER_AUTH_SCHEME_PASSPORT: Int = 32

const val WS_CERT_FAILURE_CN_MISMATCH: Int = 1

const val WS_CERT_FAILURE_INVALID_DATE: Int = 2

const val WS_CERT_FAILURE_UNTRUSTED_ROOT: Int = 4

const val WS_CERT_FAILURE_WRONG_USAGE: Int = 8

const val WS_CERT_FAILURE_REVOCATION_OFFLINE: Int = 16

const val WS_STRUCT_ABSTRACT: Int = 1

const val WS_STRUCT_IGNORE_TRAILING_ELEMENT_CONTENT: Int = 2

const val WS_STRUCT_IGNORE_UNHANDLED_ATTRIBUTES: Int = 4

const val WS_FIELD_POINTER: Int = 1

const val WS_FIELD_OPTIONAL: Int = 2

const val WS_FIELD_NILLABLE: Int = 4

const val WS_FIELD_NILLABLE_ITEM: Int = 8

const val WS_FIELD_OTHER_NAMESPACE: Int = 16

const val WS_SERVICE_OPERATION_MESSAGE_NILLABLE_ELEMENT: Int = 1

const val WS_URL_FLAGS_ALLOW_HOST_WILDCARDS: Int = 1

const val WS_URL_FLAGS_NO_PATH_COLLAPSE: Int = 2

const val WS_URL_FLAGS_ZERO_TERMINATE: Int = 4

fun WsStartReaderCanonicalization(reader: CPointer<*>?, writeCallback: CPointer<*>?, writeCallbackState: CPointer<*>?, properties: CPointer<*>?, propertyCount: UInt, error: CPointer<*>?): Int = proc(procs, 0, "webservices.dll", "WsStartReaderCanonicalization").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(reader), address(writeCallback), address(writeCallbackState), address(properties), propertyCount.toInt(), address(error))

fun WsStartReaderCanonicalization(reader: CValuesRef<*>?, writeCallback: CValuesRef<*>?, writeCallbackState: CValuesRef<*>?, properties: CValuesRef<*>?, propertyCount: UInt, error: CValuesRef<*>?): Int = memScoped { WsStartReaderCanonicalization(reader?.getPointer(this), writeCallback?.getPointer(this), writeCallbackState?.getPointer(this), properties?.getPointer(this), propertyCount, error?.getPointer(this)) }

fun WsEndReaderCanonicalization(reader: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 1, "webservices.dll", "WsEndReaderCanonicalization").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(reader), address(error))

fun WsEndReaderCanonicalization(reader: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsEndReaderCanonicalization(reader?.getPointer(this), error?.getPointer(this)) }

fun WsStartWriterCanonicalization(writer: CPointer<*>?, writeCallback: CPointer<*>?, writeCallbackState: CPointer<*>?, properties: CPointer<*>?, propertyCount: UInt, error: CPointer<*>?): Int = proc(procs, 2, "webservices.dll", "WsStartWriterCanonicalization").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(writer), address(writeCallback), address(writeCallbackState), address(properties), propertyCount.toInt(), address(error))

fun WsStartWriterCanonicalization(writer: CValuesRef<*>?, writeCallback: CValuesRef<*>?, writeCallbackState: CValuesRef<*>?, properties: CValuesRef<*>?, propertyCount: UInt, error: CValuesRef<*>?): Int = memScoped { WsStartWriterCanonicalization(writer?.getPointer(this), writeCallback?.getPointer(this), writeCallbackState?.getPointer(this), properties?.getPointer(this), propertyCount, error?.getPointer(this)) }

fun WsEndWriterCanonicalization(writer: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 3, "webservices.dll", "WsEndWriterCanonicalization").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(writer), address(error))

fun WsEndWriterCanonicalization(writer: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsEndWriterCanonicalization(writer?.getPointer(this), error?.getPointer(this)) }

fun WsCreateXmlBuffer(heap: CPointer<*>?, properties: CPointer<*>?, propertyCount: UInt, buffer: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 4, "webservices.dll", "WsCreateXmlBuffer").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(heap), address(properties), propertyCount.toInt(), address(buffer), address(error))

fun WsCreateXmlBuffer(heap: CValuesRef<*>?, properties: CValuesRef<*>?, propertyCount: UInt, buffer: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsCreateXmlBuffer(heap?.getPointer(this), properties?.getPointer(this), propertyCount, buffer?.getPointer(this), error?.getPointer(this)) }

fun WsRemoveNode(nodePosition: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 5, "webservices.dll", "WsRemoveNode").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(nodePosition), address(error))

fun WsRemoveNode(nodePosition: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsRemoveNode(nodePosition?.getPointer(this), error?.getPointer(this)) }

fun WsCreateReader(properties: CPointer<*>?, propertyCount: UInt, reader: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 6, "webservices.dll", "WsCreateReader").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(properties), propertyCount.toInt(), address(reader), address(error))

fun WsCreateReader(properties: CValuesRef<*>?, propertyCount: UInt, reader: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsCreateReader(properties?.getPointer(this), propertyCount, reader?.getPointer(this), error?.getPointer(this)) }

fun WsSetInput(reader: CPointer<*>?, encoding: CPointer<*>?, input: CPointer<*>?, properties: CPointer<*>?, propertyCount: UInt, error: CPointer<*>?): Int = proc(procs, 7, "webservices.dll", "WsSetInput").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(reader), address(encoding), address(input), address(properties), propertyCount.toInt(), address(error))

fun WsSetInput(reader: CValuesRef<*>?, encoding: CValuesRef<*>?, input: CValuesRef<*>?, properties: CValuesRef<*>?, propertyCount: UInt, error: CValuesRef<*>?): Int = memScoped { WsSetInput(reader?.getPointer(this), encoding?.getPointer(this), input?.getPointer(this), properties?.getPointer(this), propertyCount, error?.getPointer(this)) }

fun WsSetInputToBuffer(reader: CPointer<*>?, buffer: CPointer<*>?, properties: CPointer<*>?, propertyCount: UInt, error: CPointer<*>?): Int = proc(procs, 8, "webservices.dll", "WsSetInputToBuffer").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(reader), address(buffer), address(properties), propertyCount.toInt(), address(error))

fun WsSetInputToBuffer(reader: CValuesRef<*>?, buffer: CValuesRef<*>?, properties: CValuesRef<*>?, propertyCount: UInt, error: CValuesRef<*>?): Int = memScoped { WsSetInputToBuffer(reader?.getPointer(this), buffer?.getPointer(this), properties?.getPointer(this), propertyCount, error?.getPointer(this)) }

fun WsFreeReader(reader: CPointer<*>?): Unit = proc(procs, 9, "webservices.dll", "WsFreeReader").toCPointer<CFunction<(Long) -> Unit>>()!!(address(reader))

fun WsFreeReader(reader: CValuesRef<*>?): Unit = memScoped { WsFreeReader(reader?.getPointer(this)) }

fun WsGetReaderProperty(reader: CPointer<*>?, id: Int, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 10, "webservices.dll", "WsGetReaderProperty").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(reader), id, address(value0), valueSize.toInt(), address(error))

fun WsGetReaderProperty(reader: CValuesRef<*>?, id: Int, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsGetReaderProperty(reader?.getPointer(this), id, value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsGetReaderNode(xmlReader: CPointer<*>?, node: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 11, "webservices.dll", "WsGetReaderNode").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(xmlReader), address(node), address(error))

fun WsGetReaderNode(xmlReader: CValuesRef<*>?, node: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsGetReaderNode(xmlReader?.getPointer(this), node?.getPointer(this), error?.getPointer(this)) }

fun WsFillReader(reader: CPointer<*>?, minSize: UInt, asyncContext: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 12, "webservices.dll", "WsFillReader").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(reader), minSize.toInt(), address(asyncContext), address(error))

fun WsFillReader(reader: CValuesRef<*>?, minSize: UInt, asyncContext: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsFillReader(reader?.getPointer(this), minSize, asyncContext?.getPointer(this), error?.getPointer(this)) }

fun WsReadStartElement(reader: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 13, "webservices.dll", "WsReadStartElement").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(reader), address(error))

fun WsReadStartElement(reader: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsReadStartElement(reader?.getPointer(this), error?.getPointer(this)) }

fun WsReadToStartElement(reader: CPointer<*>?, localName: CPointer<*>?, ns: CPointer<*>?, found: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 14, "webservices.dll", "WsReadToStartElement").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(reader), address(localName), address(ns), address(found), address(error))

fun WsReadToStartElement(reader: CValuesRef<*>?, localName: CValuesRef<*>?, ns: CValuesRef<*>?, found: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsReadToStartElement(reader?.getPointer(this), localName?.getPointer(this), ns?.getPointer(this), found?.getPointer(this), error?.getPointer(this)) }

fun WsReadStartAttribute(reader: CPointer<*>?, attributeIndex: UInt, error: CPointer<*>?): Int = proc(procs, 15, "webservices.dll", "WsReadStartAttribute").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(reader), attributeIndex.toInt(), address(error))

fun WsReadStartAttribute(reader: CValuesRef<*>?, attributeIndex: UInt, error: CValuesRef<*>?): Int = memScoped { WsReadStartAttribute(reader?.getPointer(this), attributeIndex, error?.getPointer(this)) }

fun WsReadEndAttribute(reader: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 16, "webservices.dll", "WsReadEndAttribute").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(reader), address(error))

fun WsReadEndAttribute(reader: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsReadEndAttribute(reader?.getPointer(this), error?.getPointer(this)) }

fun WsReadNode(reader: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 17, "webservices.dll", "WsReadNode").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(reader), address(error))

fun WsReadNode(reader: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsReadNode(reader?.getPointer(this), error?.getPointer(this)) }

fun WsSkipNode(reader: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 18, "webservices.dll", "WsSkipNode").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(reader), address(error))

fun WsSkipNode(reader: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsSkipNode(reader?.getPointer(this), error?.getPointer(this)) }

fun WsReadEndElement(reader: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 19, "webservices.dll", "WsReadEndElement").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(reader), address(error))

fun WsReadEndElement(reader: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsReadEndElement(reader?.getPointer(this), error?.getPointer(this)) }

fun WsFindAttribute(reader: CPointer<*>?, localName: CPointer<*>?, ns: CPointer<*>?, required: Int, attributeIndex: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 20, "webservices.dll", "WsFindAttribute").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(reader), address(localName), address(ns), required, address(attributeIndex), address(error))

fun WsFindAttribute(reader: CValuesRef<*>?, localName: CValuesRef<*>?, ns: CValuesRef<*>?, required: Int, attributeIndex: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsFindAttribute(reader?.getPointer(this), localName?.getPointer(this), ns?.getPointer(this), required, attributeIndex?.getPointer(this), error?.getPointer(this)) }

fun WsReadValue(reader: CPointer<*>?, valueType: Int, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 21, "webservices.dll", "WsReadValue").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(reader), valueType, address(value0), valueSize.toInt(), address(error))

fun WsReadValue(reader: CValuesRef<*>?, valueType: Int, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsReadValue(reader?.getPointer(this), valueType, value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsReadChars(reader: CPointer<*>?, chars: CPointer<*>?, maxCharCount: UInt, actualCharCount: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 22, "webservices.dll", "WsReadChars").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(reader), address(chars), maxCharCount.toInt(), address(actualCharCount), address(error))

fun WsReadChars(reader: CValuesRef<*>?, chars: CValuesRef<*>?, maxCharCount: UInt, actualCharCount: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsReadChars(reader?.getPointer(this), chars?.getPointer(this), maxCharCount, actualCharCount?.getPointer(this), error?.getPointer(this)) }

fun WsReadCharsUtf8(reader: CPointer<*>?, bytes: CPointer<*>?, maxByteCount: UInt, actualByteCount: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 23, "webservices.dll", "WsReadCharsUtf8").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(reader), address(bytes), maxByteCount.toInt(), address(actualByteCount), address(error))

fun WsReadCharsUtf8(reader: CValuesRef<*>?, bytes: CValuesRef<*>?, maxByteCount: UInt, actualByteCount: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsReadCharsUtf8(reader?.getPointer(this), bytes?.getPointer(this), maxByteCount, actualByteCount?.getPointer(this), error?.getPointer(this)) }

fun WsReadBytes(reader: CPointer<*>?, bytes: CPointer<*>?, maxByteCount: UInt, actualByteCount: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 24, "webservices.dll", "WsReadBytes").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(reader), address(bytes), maxByteCount.toInt(), address(actualByteCount), address(error))

fun WsReadBytes(reader: CValuesRef<*>?, bytes: CValuesRef<*>?, maxByteCount: UInt, actualByteCount: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsReadBytes(reader?.getPointer(this), bytes?.getPointer(this), maxByteCount, actualByteCount?.getPointer(this), error?.getPointer(this)) }

fun WsReadArray(reader: CPointer<*>?, localName: CPointer<*>?, ns: CPointer<*>?, valueType: Int, array: CPointer<*>?, arraySize: UInt, itemOffset: UInt, itemCount: UInt, actualItemCount: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 25, "webservices.dll", "WsReadArray").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(reader), address(localName), address(ns), valueType, address(array), arraySize.toInt(), itemOffset.toInt(), itemCount.toInt(), address(actualItemCount), address(error))

fun WsReadArray(reader: CValuesRef<*>?, localName: CValuesRef<*>?, ns: CValuesRef<*>?, valueType: Int, array: CValuesRef<*>?, arraySize: UInt, itemOffset: UInt, itemCount: UInt, actualItemCount: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsReadArray(reader?.getPointer(this), localName?.getPointer(this), ns?.getPointer(this), valueType, array?.getPointer(this), arraySize, itemOffset, itemCount, actualItemCount?.getPointer(this), error?.getPointer(this)) }

fun WsGetReaderPosition(reader: CPointer<*>?, nodePosition: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 26, "webservices.dll", "WsGetReaderPosition").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(reader), address(nodePosition), address(error))

fun WsGetReaderPosition(reader: CValuesRef<*>?, nodePosition: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsGetReaderPosition(reader?.getPointer(this), nodePosition?.getPointer(this), error?.getPointer(this)) }

fun WsSetReaderPosition(reader: CPointer<*>?, nodePosition: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 27, "webservices.dll", "WsSetReaderPosition").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(reader), address(nodePosition), address(error))

fun WsSetReaderPosition(reader: CValuesRef<*>?, nodePosition: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsSetReaderPosition(reader?.getPointer(this), nodePosition?.getPointer(this), error?.getPointer(this)) }

fun WsMoveReader(reader: CPointer<*>?, moveTo: Int, found: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 28, "webservices.dll", "WsMoveReader").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(reader), moveTo, address(found), address(error))

fun WsMoveReader(reader: CValuesRef<*>?, moveTo: Int, found: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsMoveReader(reader?.getPointer(this), moveTo, found?.getPointer(this), error?.getPointer(this)) }

fun WsCreateWriter(properties: CPointer<*>?, propertyCount: UInt, writer: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 29, "webservices.dll", "WsCreateWriter").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(properties), propertyCount.toInt(), address(writer), address(error))

fun WsCreateWriter(properties: CValuesRef<*>?, propertyCount: UInt, writer: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsCreateWriter(properties?.getPointer(this), propertyCount, writer?.getPointer(this), error?.getPointer(this)) }

fun WsFreeWriter(writer: CPointer<*>?): Unit = proc(procs, 30, "webservices.dll", "WsFreeWriter").toCPointer<CFunction<(Long) -> Unit>>()!!(address(writer))

fun WsFreeWriter(writer: CValuesRef<*>?): Unit = memScoped { WsFreeWriter(writer?.getPointer(this)) }

fun WsSetOutput(writer: CPointer<*>?, encoding: CPointer<*>?, output: CPointer<*>?, properties: CPointer<*>?, propertyCount: UInt, error: CPointer<*>?): Int = proc(procs, 31, "webservices.dll", "WsSetOutput").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(writer), address(encoding), address(output), address(properties), propertyCount.toInt(), address(error))

fun WsSetOutput(writer: CValuesRef<*>?, encoding: CValuesRef<*>?, output: CValuesRef<*>?, properties: CValuesRef<*>?, propertyCount: UInt, error: CValuesRef<*>?): Int = memScoped { WsSetOutput(writer?.getPointer(this), encoding?.getPointer(this), output?.getPointer(this), properties?.getPointer(this), propertyCount, error?.getPointer(this)) }

fun WsSetOutputToBuffer(writer: CPointer<*>?, buffer: CPointer<*>?, properties: CPointer<*>?, propertyCount: UInt, error: CPointer<*>?): Int = proc(procs, 32, "webservices.dll", "WsSetOutputToBuffer").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(writer), address(buffer), address(properties), propertyCount.toInt(), address(error))

fun WsSetOutputToBuffer(writer: CValuesRef<*>?, buffer: CValuesRef<*>?, properties: CValuesRef<*>?, propertyCount: UInt, error: CValuesRef<*>?): Int = memScoped { WsSetOutputToBuffer(writer?.getPointer(this), buffer?.getPointer(this), properties?.getPointer(this), propertyCount, error?.getPointer(this)) }

fun WsGetWriterProperty(writer: CPointer<*>?, id: Int, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 33, "webservices.dll", "WsGetWriterProperty").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(writer), id, address(value0), valueSize.toInt(), address(error))

fun WsGetWriterProperty(writer: CValuesRef<*>?, id: Int, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsGetWriterProperty(writer?.getPointer(this), id, value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsFlushWriter(writer: CPointer<*>?, minSize: UInt, asyncContext: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 34, "webservices.dll", "WsFlushWriter").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(writer), minSize.toInt(), address(asyncContext), address(error))

fun WsFlushWriter(writer: CValuesRef<*>?, minSize: UInt, asyncContext: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsFlushWriter(writer?.getPointer(this), minSize, asyncContext?.getPointer(this), error?.getPointer(this)) }

fun WsWriteStartElement(writer: CPointer<*>?, prefix: CPointer<*>?, localName: CPointer<*>?, ns: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 35, "webservices.dll", "WsWriteStartElement").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(writer), address(prefix), address(localName), address(ns), address(error))

fun WsWriteStartElement(writer: CValuesRef<*>?, prefix: CValuesRef<*>?, localName: CValuesRef<*>?, ns: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsWriteStartElement(writer?.getPointer(this), prefix?.getPointer(this), localName?.getPointer(this), ns?.getPointer(this), error?.getPointer(this)) }

fun WsWriteEndStartElement(writer: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 36, "webservices.dll", "WsWriteEndStartElement").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(writer), address(error))

fun WsWriteEndStartElement(writer: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsWriteEndStartElement(writer?.getPointer(this), error?.getPointer(this)) }

fun WsWriteXmlnsAttribute(writer: CPointer<*>?, prefix: CPointer<*>?, ns: CPointer<*>?, singleQuote: Int, error: CPointer<*>?): Int = proc(procs, 37, "webservices.dll", "WsWriteXmlnsAttribute").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(writer), address(prefix), address(ns), singleQuote, address(error))

fun WsWriteXmlnsAttribute(writer: CValuesRef<*>?, prefix: CValuesRef<*>?, ns: CValuesRef<*>?, singleQuote: Int, error: CValuesRef<*>?): Int = memScoped { WsWriteXmlnsAttribute(writer?.getPointer(this), prefix?.getPointer(this), ns?.getPointer(this), singleQuote, error?.getPointer(this)) }

fun WsWriteStartAttribute(writer: CPointer<*>?, prefix: CPointer<*>?, localName: CPointer<*>?, ns: CPointer<*>?, singleQuote: Int, error: CPointer<*>?): Int = proc(procs, 38, "webservices.dll", "WsWriteStartAttribute").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(writer), address(prefix), address(localName), address(ns), singleQuote, address(error))

fun WsWriteStartAttribute(writer: CValuesRef<*>?, prefix: CValuesRef<*>?, localName: CValuesRef<*>?, ns: CValuesRef<*>?, singleQuote: Int, error: CValuesRef<*>?): Int = memScoped { WsWriteStartAttribute(writer?.getPointer(this), prefix?.getPointer(this), localName?.getPointer(this), ns?.getPointer(this), singleQuote, error?.getPointer(this)) }

fun WsWriteEndAttribute(writer: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 39, "webservices.dll", "WsWriteEndAttribute").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(writer), address(error))

fun WsWriteEndAttribute(writer: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsWriteEndAttribute(writer?.getPointer(this), error?.getPointer(this)) }

fun WsWriteValue(writer: CPointer<*>?, valueType: Int, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 40, "webservices.dll", "WsWriteValue").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(writer), valueType, address(value0), valueSize.toInt(), address(error))

fun WsWriteValue(writer: CValuesRef<*>?, valueType: Int, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsWriteValue(writer?.getPointer(this), valueType, value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsWriteXmlBuffer(writer: CPointer<*>?, xmlBuffer: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 41, "webservices.dll", "WsWriteXmlBuffer").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(writer), address(xmlBuffer), address(error))

fun WsWriteXmlBuffer(writer: CValuesRef<*>?, xmlBuffer: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsWriteXmlBuffer(writer?.getPointer(this), xmlBuffer?.getPointer(this), error?.getPointer(this)) }

fun WsReadXmlBuffer(reader: CPointer<*>?, heap: CPointer<*>?, xmlBuffer: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 42, "webservices.dll", "WsReadXmlBuffer").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(reader), address(heap), address(xmlBuffer), address(error))

fun WsReadXmlBuffer(reader: CValuesRef<*>?, heap: CValuesRef<*>?, xmlBuffer: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsReadXmlBuffer(reader?.getPointer(this), heap?.getPointer(this), xmlBuffer?.getPointer(this), error?.getPointer(this)) }

fun WsWriteXmlBufferToBytes(writer: CPointer<*>?, xmlBuffer: CPointer<*>?, encoding: CPointer<*>?, properties: CPointer<*>?, propertyCount: UInt, heap: CPointer<*>?, bytes: CPointer<*>?, byteCount: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 43, "webservices.dll", "WsWriteXmlBufferToBytes").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(writer), address(xmlBuffer), address(encoding), address(properties), propertyCount.toInt(), address(heap), address(bytes), address(byteCount), address(error))

fun WsWriteXmlBufferToBytes(writer: CValuesRef<*>?, xmlBuffer: CValuesRef<*>?, encoding: CValuesRef<*>?, properties: CValuesRef<*>?, propertyCount: UInt, heap: CValuesRef<*>?, bytes: CValuesRef<*>?, byteCount: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsWriteXmlBufferToBytes(writer?.getPointer(this), xmlBuffer?.getPointer(this), encoding?.getPointer(this), properties?.getPointer(this), propertyCount, heap?.getPointer(this), bytes?.getPointer(this), byteCount?.getPointer(this), error?.getPointer(this)) }

fun WsReadXmlBufferFromBytes(reader: CPointer<*>?, encoding: CPointer<*>?, properties: CPointer<*>?, propertyCount: UInt, bytes: CPointer<*>?, byteCount: UInt, heap: CPointer<*>?, xmlBuffer: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 44, "webservices.dll", "WsReadXmlBufferFromBytes").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(reader), address(encoding), address(properties), propertyCount.toInt(), address(bytes), byteCount.toInt(), address(heap), address(xmlBuffer), address(error))

fun WsReadXmlBufferFromBytes(reader: CValuesRef<*>?, encoding: CValuesRef<*>?, properties: CValuesRef<*>?, propertyCount: UInt, bytes: CValuesRef<*>?, byteCount: UInt, heap: CValuesRef<*>?, xmlBuffer: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsReadXmlBufferFromBytes(reader?.getPointer(this), encoding?.getPointer(this), properties?.getPointer(this), propertyCount, bytes?.getPointer(this), byteCount, heap?.getPointer(this), xmlBuffer?.getPointer(this), error?.getPointer(this)) }

fun WsWriteArray(writer: CPointer<*>?, localName: CPointer<*>?, ns: CPointer<*>?, valueType: Int, array: CPointer<*>?, arraySize: UInt, itemOffset: UInt, itemCount: UInt, error: CPointer<*>?): Int = proc(procs, 45, "webservices.dll", "WsWriteArray").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Int, Int, Long) -> Int>>()!!(address(writer), address(localName), address(ns), valueType, address(array), arraySize.toInt(), itemOffset.toInt(), itemCount.toInt(), address(error))

fun WsWriteArray(writer: CValuesRef<*>?, localName: CValuesRef<*>?, ns: CValuesRef<*>?, valueType: Int, array: CValuesRef<*>?, arraySize: UInt, itemOffset: UInt, itemCount: UInt, error: CValuesRef<*>?): Int = memScoped { WsWriteArray(writer?.getPointer(this), localName?.getPointer(this), ns?.getPointer(this), valueType, array?.getPointer(this), arraySize, itemOffset, itemCount, error?.getPointer(this)) }

fun WsWriteQualifiedName(writer: CPointer<*>?, prefix: CPointer<*>?, localName: CPointer<*>?, ns: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 46, "webservices.dll", "WsWriteQualifiedName").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(writer), address(prefix), address(localName), address(ns), address(error))

fun WsWriteQualifiedName(writer: CValuesRef<*>?, prefix: CValuesRef<*>?, localName: CValuesRef<*>?, ns: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsWriteQualifiedName(writer?.getPointer(this), prefix?.getPointer(this), localName?.getPointer(this), ns?.getPointer(this), error?.getPointer(this)) }

fun WsWriteChars(writer: CPointer<*>?, chars: CPointer<*>?, charCount: UInt, error: CPointer<*>?): Int = proc(procs, 47, "webservices.dll", "WsWriteChars").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(writer), address(chars), charCount.toInt(), address(error))

fun WsWriteChars(writer: CValuesRef<*>?, chars: CValuesRef<*>?, charCount: UInt, error: CValuesRef<*>?): Int = memScoped { WsWriteChars(writer?.getPointer(this), chars?.getPointer(this), charCount, error?.getPointer(this)) }

fun WsWriteCharsUtf8(writer: CPointer<*>?, bytes: CPointer<*>?, byteCount: UInt, error: CPointer<*>?): Int = proc(procs, 48, "webservices.dll", "WsWriteCharsUtf8").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(writer), address(bytes), byteCount.toInt(), address(error))

fun WsWriteCharsUtf8(writer: CValuesRef<*>?, bytes: CValuesRef<*>?, byteCount: UInt, error: CValuesRef<*>?): Int = memScoped { WsWriteCharsUtf8(writer?.getPointer(this), bytes?.getPointer(this), byteCount, error?.getPointer(this)) }

fun WsWriteBytes(writer: CPointer<*>?, bytes: CPointer<*>?, byteCount: UInt, error: CPointer<*>?): Int = proc(procs, 49, "webservices.dll", "WsWriteBytes").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(writer), address(bytes), byteCount.toInt(), address(error))

fun WsWriteBytes(writer: CValuesRef<*>?, bytes: CValuesRef<*>?, byteCount: UInt, error: CValuesRef<*>?): Int = memScoped { WsWriteBytes(writer?.getPointer(this), bytes?.getPointer(this), byteCount, error?.getPointer(this)) }

fun WsPushBytes(writer: CPointer<*>?, callback: CPointer<*>?, callbackState: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 50, "webservices.dll", "WsPushBytes").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(writer), address(callback), address(callbackState), address(error))

fun WsPushBytes(writer: CValuesRef<*>?, callback: CValuesRef<*>?, callbackState: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsPushBytes(writer?.getPointer(this), callback?.getPointer(this), callbackState?.getPointer(this), error?.getPointer(this)) }

fun WsPullBytes(writer: CPointer<*>?, callback: CPointer<*>?, callbackState: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 51, "webservices.dll", "WsPullBytes").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(writer), address(callback), address(callbackState), address(error))

fun WsPullBytes(writer: CValuesRef<*>?, callback: CValuesRef<*>?, callbackState: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsPullBytes(writer?.getPointer(this), callback?.getPointer(this), callbackState?.getPointer(this), error?.getPointer(this)) }

fun WsWriteEndElement(writer: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 52, "webservices.dll", "WsWriteEndElement").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(writer), address(error))

fun WsWriteEndElement(writer: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsWriteEndElement(writer?.getPointer(this), error?.getPointer(this)) }

fun WsWriteText(writer: CPointer<*>?, text: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 53, "webservices.dll", "WsWriteText").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(writer), address(text), address(error))

fun WsWriteText(writer: CValuesRef<*>?, text: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsWriteText(writer?.getPointer(this), text?.getPointer(this), error?.getPointer(this)) }

fun WsWriteStartCData(writer: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 54, "webservices.dll", "WsWriteStartCData").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(writer), address(error))

fun WsWriteStartCData(writer: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsWriteStartCData(writer?.getPointer(this), error?.getPointer(this)) }

fun WsWriteEndCData(writer: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 55, "webservices.dll", "WsWriteEndCData").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(writer), address(error))

fun WsWriteEndCData(writer: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsWriteEndCData(writer?.getPointer(this), error?.getPointer(this)) }

fun WsWriteNode(writer: CPointer<*>?, node: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 56, "webservices.dll", "WsWriteNode").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(writer), address(node), address(error))

fun WsWriteNode(writer: CValuesRef<*>?, node: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsWriteNode(writer?.getPointer(this), node?.getPointer(this), error?.getPointer(this)) }

fun WsGetPrefixFromNamespace(writer: CPointer<*>?, ns: CPointer<*>?, required: Int, prefix: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 57, "webservices.dll", "WsGetPrefixFromNamespace").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(writer), address(ns), required, address(prefix), address(error))

fun WsGetPrefixFromNamespace(writer: CValuesRef<*>?, ns: CValuesRef<*>?, required: Int, prefix: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsGetPrefixFromNamespace(writer?.getPointer(this), ns?.getPointer(this), required, prefix?.getPointer(this), error?.getPointer(this)) }

fun WsGetWriterPosition(writer: CPointer<*>?, nodePosition: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 58, "webservices.dll", "WsGetWriterPosition").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(writer), address(nodePosition), address(error))

fun WsGetWriterPosition(writer: CValuesRef<*>?, nodePosition: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsGetWriterPosition(writer?.getPointer(this), nodePosition?.getPointer(this), error?.getPointer(this)) }

fun WsSetWriterPosition(writer: CPointer<*>?, nodePosition: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 59, "webservices.dll", "WsSetWriterPosition").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(writer), address(nodePosition), address(error))

fun WsSetWriterPosition(writer: CValuesRef<*>?, nodePosition: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsSetWriterPosition(writer?.getPointer(this), nodePosition?.getPointer(this), error?.getPointer(this)) }

fun WsMoveWriter(writer: CPointer<*>?, moveTo: Int, found: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 60, "webservices.dll", "WsMoveWriter").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(writer), moveTo, address(found), address(error))

fun WsMoveWriter(writer: CValuesRef<*>?, moveTo: Int, found: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsMoveWriter(writer?.getPointer(this), moveTo, found?.getPointer(this), error?.getPointer(this)) }

fun WsTrimXmlWhitespace(chars: CPointer<*>?, charCount: UInt, trimmedChars: CPointer<*>?, trimmedCount: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 61, "webservices.dll", "WsTrimXmlWhitespace").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(chars), charCount.toInt(), address(trimmedChars), address(trimmedCount), address(error))

fun WsTrimXmlWhitespace(chars: CValuesRef<*>?, charCount: UInt, trimmedChars: CValuesRef<*>?, trimmedCount: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsTrimXmlWhitespace(chars?.getPointer(this), charCount, trimmedChars?.getPointer(this), trimmedCount?.getPointer(this), error?.getPointer(this)) }

fun WsVerifyXmlNCName(ncNameChars: CPointer<*>?, ncNameCharCount: UInt, error: CPointer<*>?): Int = proc(procs, 62, "webservices.dll", "WsVerifyXmlNCName").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ncNameChars), ncNameCharCount.toInt(), address(error))

fun WsVerifyXmlNCName(ncNameChars: CValuesRef<*>?, ncNameCharCount: UInt, error: CValuesRef<*>?): Int = memScoped { WsVerifyXmlNCName(ncNameChars?.getPointer(this), ncNameCharCount, error?.getPointer(this)) }

fun WsXmlStringEquals(string1: CPointer<*>?, string2: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 63, "webservices.dll", "WsXmlStringEquals").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(string1), address(string2), address(error))

fun WsXmlStringEquals(string1: CValuesRef<*>?, string2: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsXmlStringEquals(string1?.getPointer(this), string2?.getPointer(this), error?.getPointer(this)) }

fun WsGetNamespaceFromPrefix(reader: CPointer<*>?, prefix: CPointer<*>?, required: Int, ns: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 64, "webservices.dll", "WsGetNamespaceFromPrefix").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(reader), address(prefix), required, address(ns), address(error))

fun WsGetNamespaceFromPrefix(reader: CValuesRef<*>?, prefix: CValuesRef<*>?, required: Int, ns: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsGetNamespaceFromPrefix(reader?.getPointer(this), prefix?.getPointer(this), required, ns?.getPointer(this), error?.getPointer(this)) }

fun WsReadQualifiedName(reader: CPointer<*>?, heap: CPointer<*>?, prefix: CPointer<*>?, localName: CPointer<*>?, ns: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 65, "webservices.dll", "WsReadQualifiedName").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(reader), address(heap), address(prefix), address(localName), address(ns), address(error))

fun WsReadQualifiedName(reader: CValuesRef<*>?, heap: CValuesRef<*>?, prefix: CValuesRef<*>?, localName: CValuesRef<*>?, ns: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsReadQualifiedName(reader?.getPointer(this), heap?.getPointer(this), prefix?.getPointer(this), localName?.getPointer(this), ns?.getPointer(this), error?.getPointer(this)) }

fun WsGetXmlAttribute(reader: CPointer<*>?, localName: CPointer<*>?, heap: CPointer<*>?, valueChars: CPointer<*>?, valueCharCount: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 66, "webservices.dll", "WsGetXmlAttribute").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(reader), address(localName), address(heap), address(valueChars), address(valueCharCount), address(error))

fun WsGetXmlAttribute(reader: CValuesRef<*>?, localName: CValuesRef<*>?, heap: CValuesRef<*>?, valueChars: CValuesRef<*>?, valueCharCount: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsGetXmlAttribute(reader?.getPointer(this), localName?.getPointer(this), heap?.getPointer(this), valueChars?.getPointer(this), valueCharCount?.getPointer(this), error?.getPointer(this)) }

fun WsCopyNode(writer: CPointer<*>?, reader: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 67, "webservices.dll", "WsCopyNode").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(writer), address(reader), address(error))

fun WsCopyNode(writer: CValuesRef<*>?, reader: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsCopyNode(writer?.getPointer(this), reader?.getPointer(this), error?.getPointer(this)) }

fun WsAsyncExecute(asyncState: CPointer<*>?, operation0: CPointer<*>?, callbackModel: Int, callbackState: CPointer<*>?, asyncContext: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 68, "webservices.dll", "WsAsyncExecute").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(asyncState), address(operation0), callbackModel, address(callbackState), address(asyncContext), address(error))

fun WsAsyncExecute(asyncState: CValuesRef<*>?, operation0: CValuesRef<*>?, callbackModel: Int, callbackState: CValuesRef<*>?, asyncContext: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsAsyncExecute(asyncState?.getPointer(this), operation0?.getPointer(this), callbackModel, callbackState?.getPointer(this), asyncContext?.getPointer(this), error?.getPointer(this)) }

fun WsCreateChannel(channelType: Int, channelBinding: Int, properties: CPointer<*>?, propertyCount: UInt, securityDescription: CPointer<*>?, channel: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 69, "webservices.dll", "WsCreateChannel").toCPointer<CFunction<(Int, Int, Long, Int, Long, Long, Long) -> Int>>()!!(channelType, channelBinding, address(properties), propertyCount.toInt(), address(securityDescription), address(channel), address(error))

fun WsCreateChannel(channelType: Int, channelBinding: Int, properties: CValuesRef<*>?, propertyCount: UInt, securityDescription: CValuesRef<*>?, channel: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsCreateChannel(channelType, channelBinding, properties?.getPointer(this), propertyCount, securityDescription?.getPointer(this), channel?.getPointer(this), error?.getPointer(this)) }

fun WsOpenChannel(channel: CPointer<*>?, endpointAddress: CPointer<*>?, asyncContext: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 70, "webservices.dll", "WsOpenChannel").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(channel), address(endpointAddress), address(asyncContext), address(error))

fun WsOpenChannel(channel: CValuesRef<*>?, endpointAddress: CValuesRef<*>?, asyncContext: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsOpenChannel(channel?.getPointer(this), endpointAddress?.getPointer(this), asyncContext?.getPointer(this), error?.getPointer(this)) }

fun WsSendMessage(channel: CPointer<*>?, message: CPointer<*>?, messageDescription: CPointer<*>?, writeOption: Int, bodyValue: CPointer<*>?, bodyValueSize: UInt, asyncContext: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 71, "webservices.dll", "WsSendMessage").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(channel), address(message), address(messageDescription), writeOption, address(bodyValue), bodyValueSize.toInt(), address(asyncContext), address(error))

fun WsSendMessage(channel: CValuesRef<*>?, message: CValuesRef<*>?, messageDescription: CValuesRef<*>?, writeOption: Int, bodyValue: CValuesRef<*>?, bodyValueSize: UInt, asyncContext: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsSendMessage(channel?.getPointer(this), message?.getPointer(this), messageDescription?.getPointer(this), writeOption, bodyValue?.getPointer(this), bodyValueSize, asyncContext?.getPointer(this), error?.getPointer(this)) }

fun WsReceiveMessage(channel: CPointer<*>?, message: CPointer<*>?, messageDescriptions: CPointer<*>?, messageDescriptionCount: UInt, receiveOption: Int, readBodyOption: Int, heap: CPointer<*>?, value0: CPointer<*>?, valueSize: UInt, index: CPointer<*>?, asyncContext: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 72, "webservices.dll", "WsReceiveMessage").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(channel), address(message), address(messageDescriptions), messageDescriptionCount.toInt(), receiveOption, readBodyOption, address(heap), address(value0), valueSize.toInt(), address(index), address(asyncContext), address(error))

fun WsReceiveMessage(channel: CValuesRef<*>?, message: CValuesRef<*>?, messageDescriptions: CValuesRef<*>?, messageDescriptionCount: UInt, receiveOption: Int, readBodyOption: Int, heap: CValuesRef<*>?, value0: CValuesRef<*>?, valueSize: UInt, index: CValuesRef<*>?, asyncContext: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsReceiveMessage(channel?.getPointer(this), message?.getPointer(this), messageDescriptions?.getPointer(this), messageDescriptionCount, receiveOption, readBodyOption, heap?.getPointer(this), value0?.getPointer(this), valueSize, index?.getPointer(this), asyncContext?.getPointer(this), error?.getPointer(this)) }

fun WsRequestReply(channel: CPointer<*>?, requestMessage: CPointer<*>?, requestMessageDescription: CPointer<*>?, writeOption: Int, requestBodyValue: CPointer<*>?, requestBodyValueSize: UInt, replyMessage: CPointer<*>?, replyMessageDescription: CPointer<*>?, readOption: Int, heap: CPointer<*>?, value0: CPointer<*>?, valueSize: UInt, asyncContext: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 73, "webservices.dll", "WsRequestReply").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(channel), address(requestMessage), address(requestMessageDescription), writeOption, address(requestBodyValue), requestBodyValueSize.toInt(), address(replyMessage), address(replyMessageDescription), readOption, address(heap), address(value0), valueSize.toInt(), address(asyncContext), address(error))

fun WsRequestReply(channel: CValuesRef<*>?, requestMessage: CValuesRef<*>?, requestMessageDescription: CValuesRef<*>?, writeOption: Int, requestBodyValue: CValuesRef<*>?, requestBodyValueSize: UInt, replyMessage: CValuesRef<*>?, replyMessageDescription: CValuesRef<*>?, readOption: Int, heap: CValuesRef<*>?, value0: CValuesRef<*>?, valueSize: UInt, asyncContext: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsRequestReply(channel?.getPointer(this), requestMessage?.getPointer(this), requestMessageDescription?.getPointer(this), writeOption, requestBodyValue?.getPointer(this), requestBodyValueSize, replyMessage?.getPointer(this), replyMessageDescription?.getPointer(this), readOption, heap?.getPointer(this), value0?.getPointer(this), valueSize, asyncContext?.getPointer(this), error?.getPointer(this)) }

fun WsSendReplyMessage(channel: CPointer<*>?, replyMessage: CPointer<*>?, replyMessageDescription: CPointer<*>?, writeOption: Int, replyBodyValue: CPointer<*>?, replyBodyValueSize: UInt, requestMessage: CPointer<*>?, asyncContext: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 74, "webservices.dll", "WsSendReplyMessage").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(channel), address(replyMessage), address(replyMessageDescription), writeOption, address(replyBodyValue), replyBodyValueSize.toInt(), address(requestMessage), address(asyncContext), address(error))

fun WsSendReplyMessage(channel: CValuesRef<*>?, replyMessage: CValuesRef<*>?, replyMessageDescription: CValuesRef<*>?, writeOption: Int, replyBodyValue: CValuesRef<*>?, replyBodyValueSize: UInt, requestMessage: CValuesRef<*>?, asyncContext: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsSendReplyMessage(channel?.getPointer(this), replyMessage?.getPointer(this), replyMessageDescription?.getPointer(this), writeOption, replyBodyValue?.getPointer(this), replyBodyValueSize, requestMessage?.getPointer(this), asyncContext?.getPointer(this), error?.getPointer(this)) }

fun WsSendFaultMessageForError(channel: CPointer<*>?, replyMessage: CPointer<*>?, faultError: CPointer<*>?, faultErrorCode: Int, faultDisclosure: Int, requestMessage: CPointer<*>?, asyncContext: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 75, "webservices.dll", "WsSendFaultMessageForError").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(channel), address(replyMessage), address(faultError), faultErrorCode, faultDisclosure, address(requestMessage), address(asyncContext), address(error))

fun WsSendFaultMessageForError(channel: CValuesRef<*>?, replyMessage: CValuesRef<*>?, faultError: CValuesRef<*>?, faultErrorCode: Int, faultDisclosure: Int, requestMessage: CValuesRef<*>?, asyncContext: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsSendFaultMessageForError(channel?.getPointer(this), replyMessage?.getPointer(this), faultError?.getPointer(this), faultErrorCode, faultDisclosure, requestMessage?.getPointer(this), asyncContext?.getPointer(this), error?.getPointer(this)) }

fun WsGetChannelProperty(channel: CPointer<*>?, id: Int, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 76, "webservices.dll", "WsGetChannelProperty").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(channel), id, address(value0), valueSize.toInt(), address(error))

fun WsGetChannelProperty(channel: CValuesRef<*>?, id: Int, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsGetChannelProperty(channel?.getPointer(this), id, value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsSetChannelProperty(channel: CPointer<*>?, id: Int, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 77, "webservices.dll", "WsSetChannelProperty").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(channel), id, address(value0), valueSize.toInt(), address(error))

fun WsSetChannelProperty(channel: CValuesRef<*>?, id: Int, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsSetChannelProperty(channel?.getPointer(this), id, value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsWriteMessageStart(channel: CPointer<*>?, message: CPointer<*>?, asyncContext: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 78, "webservices.dll", "WsWriteMessageStart").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(channel), address(message), address(asyncContext), address(error))

fun WsWriteMessageStart(channel: CValuesRef<*>?, message: CValuesRef<*>?, asyncContext: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsWriteMessageStart(channel?.getPointer(this), message?.getPointer(this), asyncContext?.getPointer(this), error?.getPointer(this)) }

fun WsWriteMessageEnd(channel: CPointer<*>?, message: CPointer<*>?, asyncContext: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 79, "webservices.dll", "WsWriteMessageEnd").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(channel), address(message), address(asyncContext), address(error))

fun WsWriteMessageEnd(channel: CValuesRef<*>?, message: CValuesRef<*>?, asyncContext: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsWriteMessageEnd(channel?.getPointer(this), message?.getPointer(this), asyncContext?.getPointer(this), error?.getPointer(this)) }

fun WsReadMessageStart(channel: CPointer<*>?, message: CPointer<*>?, asyncContext: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 80, "webservices.dll", "WsReadMessageStart").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(channel), address(message), address(asyncContext), address(error))

fun WsReadMessageStart(channel: CValuesRef<*>?, message: CValuesRef<*>?, asyncContext: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsReadMessageStart(channel?.getPointer(this), message?.getPointer(this), asyncContext?.getPointer(this), error?.getPointer(this)) }

fun WsReadMessageEnd(channel: CPointer<*>?, message: CPointer<*>?, asyncContext: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 81, "webservices.dll", "WsReadMessageEnd").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(channel), address(message), address(asyncContext), address(error))

fun WsReadMessageEnd(channel: CValuesRef<*>?, message: CValuesRef<*>?, asyncContext: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsReadMessageEnd(channel?.getPointer(this), message?.getPointer(this), asyncContext?.getPointer(this), error?.getPointer(this)) }

fun WsCloseChannel(channel: CPointer<*>?, asyncContext: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 82, "webservices.dll", "WsCloseChannel").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(channel), address(asyncContext), address(error))

fun WsCloseChannel(channel: CValuesRef<*>?, asyncContext: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsCloseChannel(channel?.getPointer(this), asyncContext?.getPointer(this), error?.getPointer(this)) }

fun WsAbortChannel(channel: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 83, "webservices.dll", "WsAbortChannel").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(channel), address(error))

fun WsAbortChannel(channel: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsAbortChannel(channel?.getPointer(this), error?.getPointer(this)) }

fun WsFreeChannel(channel: CPointer<*>?): Unit = proc(procs, 84, "webservices.dll", "WsFreeChannel").toCPointer<CFunction<(Long) -> Unit>>()!!(address(channel))

fun WsFreeChannel(channel: CValuesRef<*>?): Unit = memScoped { WsFreeChannel(channel?.getPointer(this)) }

fun WsResetChannel(channel: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 85, "webservices.dll", "WsResetChannel").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(channel), address(error))

fun WsResetChannel(channel: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsResetChannel(channel?.getPointer(this), error?.getPointer(this)) }

fun WsAbandonMessage(channel: CPointer<*>?, message: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 86, "webservices.dll", "WsAbandonMessage").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(channel), address(message), address(error))

fun WsAbandonMessage(channel: CValuesRef<*>?, message: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsAbandonMessage(channel?.getPointer(this), message?.getPointer(this), error?.getPointer(this)) }

fun WsShutdownSessionChannel(channel: CPointer<*>?, asyncContext: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 87, "webservices.dll", "WsShutdownSessionChannel").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(channel), address(asyncContext), address(error))

fun WsShutdownSessionChannel(channel: CValuesRef<*>?, asyncContext: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsShutdownSessionChannel(channel?.getPointer(this), asyncContext?.getPointer(this), error?.getPointer(this)) }

fun WsGetOperationContextProperty(context: CPointer<*>?, id: Int, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 88, "webservices.dll", "WsGetOperationContextProperty").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(context), id, address(value0), valueSize.toInt(), address(error))

fun WsGetOperationContextProperty(context: CValuesRef<*>?, id: Int, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsGetOperationContextProperty(context?.getPointer(this), id, value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsGetDictionary(encoding: Int, dictionary: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 89, "webservices.dll", "WsGetDictionary").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(encoding, address(dictionary), address(error))

fun WsGetDictionary(encoding: Int, dictionary: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsGetDictionary(encoding, dictionary?.getPointer(this), error?.getPointer(this)) }

fun WsReadEndpointAddressExtension(reader: CPointer<*>?, endpointAddress: CPointer<*>?, extensionType: Int, readOption: Int, heap: CPointer<*>?, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 90, "webservices.dll", "WsReadEndpointAddressExtension").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Int, Long) -> Int>>()!!(address(reader), address(endpointAddress), extensionType, readOption, address(heap), address(value0), valueSize.toInt(), address(error))

fun WsReadEndpointAddressExtension(reader: CValuesRef<*>?, endpointAddress: CValuesRef<*>?, extensionType: Int, readOption: Int, heap: CValuesRef<*>?, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsReadEndpointAddressExtension(reader?.getPointer(this), endpointAddress?.getPointer(this), extensionType, readOption, heap?.getPointer(this), value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsCreateError(properties: CPointer<*>?, propertyCount: UInt, error: CPointer<*>?): Int = proc(procs, 91, "webservices.dll", "WsCreateError").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(properties), propertyCount.toInt(), address(error))

fun WsCreateError(properties: CValuesRef<*>?, propertyCount: UInt, error: CValuesRef<*>?): Int = memScoped { WsCreateError(properties?.getPointer(this), propertyCount, error?.getPointer(this)) }

fun WsAddErrorString(error: CPointer<*>?, string: CPointer<*>?): Int = proc(procs, 92, "webservices.dll", "WsAddErrorString").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(error), address(string))

fun WsAddErrorString(error: CValuesRef<*>?, string: CValuesRef<*>?): Int = memScoped { WsAddErrorString(error?.getPointer(this), string?.getPointer(this)) }

fun WsGetErrorString(error: CPointer<*>?, index: UInt, string: CPointer<*>?): Int = proc(procs, 93, "webservices.dll", "WsGetErrorString").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(error), index.toInt(), address(string))

fun WsGetErrorString(error: CValuesRef<*>?, index: UInt, string: CValuesRef<*>?): Int = memScoped { WsGetErrorString(error?.getPointer(this), index, string?.getPointer(this)) }

fun WsCopyError(source: CPointer<*>?, destination: CPointer<*>?): Int = proc(procs, 94, "webservices.dll", "WsCopyError").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(source), address(destination))

fun WsCopyError(source: CValuesRef<*>?, destination: CValuesRef<*>?): Int = memScoped { WsCopyError(source?.getPointer(this), destination?.getPointer(this)) }

fun WsGetErrorProperty(error: CPointer<*>?, id: Int, buffer: CPointer<*>?, bufferSize: UInt): Int = proc(procs, 95, "webservices.dll", "WsGetErrorProperty").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(error), id, address(buffer), bufferSize.toInt())

fun WsGetErrorProperty(error: CValuesRef<*>?, id: Int, buffer: CValuesRef<*>?, bufferSize: UInt): Int = memScoped { WsGetErrorProperty(error?.getPointer(this), id, buffer?.getPointer(this), bufferSize) }

fun WsSetErrorProperty(error: CPointer<*>?, id: Int, value0: CPointer<*>?, valueSize: UInt): Int = proc(procs, 96, "webservices.dll", "WsSetErrorProperty").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(error), id, address(value0), valueSize.toInt())

fun WsSetErrorProperty(error: CValuesRef<*>?, id: Int, value0: CValuesRef<*>?, valueSize: UInt): Int = memScoped { WsSetErrorProperty(error?.getPointer(this), id, value0?.getPointer(this), valueSize) }

fun WsResetError(error: CPointer<*>?): Int = proc(procs, 97, "webservices.dll", "WsResetError").toCPointer<CFunction<(Long) -> Int>>()!!(address(error))

fun WsResetError(error: CValuesRef<*>?): Int = memScoped { WsResetError(error?.getPointer(this)) }

fun WsFreeError(error: CPointer<*>?): Unit = proc(procs, 98, "webservices.dll", "WsFreeError").toCPointer<CFunction<(Long) -> Unit>>()!!(address(error))

fun WsFreeError(error: CValuesRef<*>?): Unit = memScoped { WsFreeError(error?.getPointer(this)) }

fun WsGetFaultErrorProperty(error: CPointer<*>?, id: Int, buffer: CPointer<*>?, bufferSize: UInt): Int = proc(procs, 99, "webservices.dll", "WsGetFaultErrorProperty").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(error), id, address(buffer), bufferSize.toInt())

fun WsGetFaultErrorProperty(error: CValuesRef<*>?, id: Int, buffer: CValuesRef<*>?, bufferSize: UInt): Int = memScoped { WsGetFaultErrorProperty(error?.getPointer(this), id, buffer?.getPointer(this), bufferSize) }

fun WsSetFaultErrorProperty(error: CPointer<*>?, id: Int, value0: CPointer<*>?, valueSize: UInt): Int = proc(procs, 100, "webservices.dll", "WsSetFaultErrorProperty").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(error), id, address(value0), valueSize.toInt())

fun WsSetFaultErrorProperty(error: CValuesRef<*>?, id: Int, value0: CValuesRef<*>?, valueSize: UInt): Int = memScoped { WsSetFaultErrorProperty(error?.getPointer(this), id, value0?.getPointer(this), valueSize) }

fun WsCreateFaultFromError(error: CPointer<*>?, faultErrorCode: Int, faultDisclosure: Int, heap: CPointer<*>?, fault: CPointer<*>?): Int = proc(procs, 101, "webservices.dll", "WsCreateFaultFromError").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(error), faultErrorCode, faultDisclosure, address(heap), address(fault))

fun WsCreateFaultFromError(error: CValuesRef<*>?, faultErrorCode: Int, faultDisclosure: Int, heap: CValuesRef<*>?, fault: CValuesRef<*>?): Int = memScoped { WsCreateFaultFromError(error?.getPointer(this), faultErrorCode, faultDisclosure, heap?.getPointer(this), fault?.getPointer(this)) }

fun WsSetFaultErrorDetail(error: CPointer<*>?, faultDetailDescription: CPointer<*>?, writeOption: Int, value0: CPointer<*>?, valueSize: UInt): Int = proc(procs, 102, "webservices.dll", "WsSetFaultErrorDetail").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(error), address(faultDetailDescription), writeOption, address(value0), valueSize.toInt())

fun WsSetFaultErrorDetail(error: CValuesRef<*>?, faultDetailDescription: CValuesRef<*>?, writeOption: Int, value0: CValuesRef<*>?, valueSize: UInt): Int = memScoped { WsSetFaultErrorDetail(error?.getPointer(this), faultDetailDescription?.getPointer(this), writeOption, value0?.getPointer(this), valueSize) }

fun WsGetFaultErrorDetail(error: CPointer<*>?, faultDetailDescription: CPointer<*>?, readOption: Int, heap: CPointer<*>?, value0: CPointer<*>?, valueSize: UInt): Int = proc(procs, 103, "webservices.dll", "WsGetFaultErrorDetail").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(error), address(faultDetailDescription), readOption, address(heap), address(value0), valueSize.toInt())

fun WsGetFaultErrorDetail(error: CValuesRef<*>?, faultDetailDescription: CValuesRef<*>?, readOption: Int, heap: CValuesRef<*>?, value0: CValuesRef<*>?, valueSize: UInt): Int = memScoped { WsGetFaultErrorDetail(error?.getPointer(this), faultDetailDescription?.getPointer(this), readOption, heap?.getPointer(this), value0?.getPointer(this), valueSize) }

fun WsCreateHeap(maxSize: ULong, trimSize: ULong, properties: CPointer<*>?, propertyCount: UInt, heap: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 104, "webservices.dll", "WsCreateHeap").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(maxSize.toLong(), trimSize.toLong(), address(properties), propertyCount.toInt(), address(heap), address(error))

fun WsCreateHeap(maxSize: ULong, trimSize: ULong, properties: CValuesRef<*>?, propertyCount: UInt, heap: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsCreateHeap(maxSize, trimSize, properties?.getPointer(this), propertyCount, heap?.getPointer(this), error?.getPointer(this)) }

fun WsAlloc(heap: CPointer<*>?, size: ULong, ptr0: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 105, "webservices.dll", "WsAlloc").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(heap), size.toLong(), address(ptr0), address(error))

fun WsAlloc(heap: CValuesRef<*>?, size: ULong, ptr0: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsAlloc(heap?.getPointer(this), size, ptr0?.getPointer(this), error?.getPointer(this)) }

fun WsGetHeapProperty(heap: CPointer<*>?, id: Int, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 106, "webservices.dll", "WsGetHeapProperty").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(heap), id, address(value0), valueSize.toInt(), address(error))

fun WsGetHeapProperty(heap: CValuesRef<*>?, id: Int, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsGetHeapProperty(heap?.getPointer(this), id, value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsResetHeap(heap: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 107, "webservices.dll", "WsResetHeap").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(heap), address(error))

fun WsResetHeap(heap: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsResetHeap(heap?.getPointer(this), error?.getPointer(this)) }

fun WsFreeHeap(heap: CPointer<*>?): Unit = proc(procs, 108, "webservices.dll", "WsFreeHeap").toCPointer<CFunction<(Long) -> Unit>>()!!(address(heap))

fun WsFreeHeap(heap: CValuesRef<*>?): Unit = memScoped { WsFreeHeap(heap?.getPointer(this)) }

fun WsCreateListener(channelType: Int, channelBinding: Int, properties: CPointer<*>?, propertyCount: UInt, securityDescription: CPointer<*>?, listener: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 109, "webservices.dll", "WsCreateListener").toCPointer<CFunction<(Int, Int, Long, Int, Long, Long, Long) -> Int>>()!!(channelType, channelBinding, address(properties), propertyCount.toInt(), address(securityDescription), address(listener), address(error))

fun WsCreateListener(channelType: Int, channelBinding: Int, properties: CValuesRef<*>?, propertyCount: UInt, securityDescription: CValuesRef<*>?, listener: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsCreateListener(channelType, channelBinding, properties?.getPointer(this), propertyCount, securityDescription?.getPointer(this), listener?.getPointer(this), error?.getPointer(this)) }

fun WsOpenListener(listener: CPointer<*>?, url: CPointer<*>?, asyncContext: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 110, "webservices.dll", "WsOpenListener").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(listener), address(url), address(asyncContext), address(error))

fun WsOpenListener(listener: CValuesRef<*>?, url: CValuesRef<*>?, asyncContext: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsOpenListener(listener?.getPointer(this), url?.getPointer(this), asyncContext?.getPointer(this), error?.getPointer(this)) }

fun WsAcceptChannel(listener: CPointer<*>?, channel: CPointer<*>?, asyncContext: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 111, "webservices.dll", "WsAcceptChannel").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(listener), address(channel), address(asyncContext), address(error))

fun WsAcceptChannel(listener: CValuesRef<*>?, channel: CValuesRef<*>?, asyncContext: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsAcceptChannel(listener?.getPointer(this), channel?.getPointer(this), asyncContext?.getPointer(this), error?.getPointer(this)) }

fun WsCloseListener(listener: CPointer<*>?, asyncContext: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 112, "webservices.dll", "WsCloseListener").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(listener), address(asyncContext), address(error))

fun WsCloseListener(listener: CValuesRef<*>?, asyncContext: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsCloseListener(listener?.getPointer(this), asyncContext?.getPointer(this), error?.getPointer(this)) }

fun WsAbortListener(listener: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 113, "webservices.dll", "WsAbortListener").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(listener), address(error))

fun WsAbortListener(listener: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsAbortListener(listener?.getPointer(this), error?.getPointer(this)) }

fun WsResetListener(listener: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 114, "webservices.dll", "WsResetListener").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(listener), address(error))

fun WsResetListener(listener: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsResetListener(listener?.getPointer(this), error?.getPointer(this)) }

fun WsFreeListener(listener: CPointer<*>?): Unit = proc(procs, 115, "webservices.dll", "WsFreeListener").toCPointer<CFunction<(Long) -> Unit>>()!!(address(listener))

fun WsFreeListener(listener: CValuesRef<*>?): Unit = memScoped { WsFreeListener(listener?.getPointer(this)) }

fun WsGetListenerProperty(listener: CPointer<*>?, id: Int, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 116, "webservices.dll", "WsGetListenerProperty").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(listener), id, address(value0), valueSize.toInt(), address(error))

fun WsGetListenerProperty(listener: CValuesRef<*>?, id: Int, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsGetListenerProperty(listener?.getPointer(this), id, value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsSetListenerProperty(listener: CPointer<*>?, id: Int, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 117, "webservices.dll", "WsSetListenerProperty").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(listener), id, address(value0), valueSize.toInt(), address(error))

fun WsSetListenerProperty(listener: CValuesRef<*>?, id: Int, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsSetListenerProperty(listener?.getPointer(this), id, value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsCreateChannelForListener(listener: CPointer<*>?, properties: CPointer<*>?, propertyCount: UInt, channel: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 118, "webservices.dll", "WsCreateChannelForListener").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(listener), address(properties), propertyCount.toInt(), address(channel), address(error))

fun WsCreateChannelForListener(listener: CValuesRef<*>?, properties: CValuesRef<*>?, propertyCount: UInt, channel: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsCreateChannelForListener(listener?.getPointer(this), properties?.getPointer(this), propertyCount, channel?.getPointer(this), error?.getPointer(this)) }

fun WsCreateMessage(envelopeVersion: Int, addressingVersion: Int, properties: CPointer<*>?, propertyCount: UInt, message: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 119, "webservices.dll", "WsCreateMessage").toCPointer<CFunction<(Int, Int, Long, Int, Long, Long) -> Int>>()!!(envelopeVersion, addressingVersion, address(properties), propertyCount.toInt(), address(message), address(error))

fun WsCreateMessage(envelopeVersion: Int, addressingVersion: Int, properties: CValuesRef<*>?, propertyCount: UInt, message: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsCreateMessage(envelopeVersion, addressingVersion, properties?.getPointer(this), propertyCount, message?.getPointer(this), error?.getPointer(this)) }

fun WsCreateMessageForChannel(channel: CPointer<*>?, properties: CPointer<*>?, propertyCount: UInt, message: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 120, "webservices.dll", "WsCreateMessageForChannel").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(channel), address(properties), propertyCount.toInt(), address(message), address(error))

fun WsCreateMessageForChannel(channel: CValuesRef<*>?, properties: CValuesRef<*>?, propertyCount: UInt, message: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsCreateMessageForChannel(channel?.getPointer(this), properties?.getPointer(this), propertyCount, message?.getPointer(this), error?.getPointer(this)) }

fun WsInitializeMessage(message: CPointer<*>?, initialization: Int, sourceMessage: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 121, "webservices.dll", "WsInitializeMessage").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(message), initialization, address(sourceMessage), address(error))

fun WsInitializeMessage(message: CValuesRef<*>?, initialization: Int, sourceMessage: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsInitializeMessage(message?.getPointer(this), initialization, sourceMessage?.getPointer(this), error?.getPointer(this)) }

fun WsResetMessage(message: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 122, "webservices.dll", "WsResetMessage").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(message), address(error))

fun WsResetMessage(message: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsResetMessage(message?.getPointer(this), error?.getPointer(this)) }

fun WsFreeMessage(message: CPointer<*>?): Unit = proc(procs, 123, "webservices.dll", "WsFreeMessage").toCPointer<CFunction<(Long) -> Unit>>()!!(address(message))

fun WsFreeMessage(message: CValuesRef<*>?): Unit = memScoped { WsFreeMessage(message?.getPointer(this)) }

fun WsGetHeaderAttributes(message: CPointer<*>?, reader: CPointer<*>?, headerAttributes: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 124, "webservices.dll", "WsGetHeaderAttributes").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(message), address(reader), address(headerAttributes), address(error))

fun WsGetHeaderAttributes(message: CValuesRef<*>?, reader: CValuesRef<*>?, headerAttributes: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsGetHeaderAttributes(message?.getPointer(this), reader?.getPointer(this), headerAttributes?.getPointer(this), error?.getPointer(this)) }

fun WsGetHeader(message: CPointer<*>?, headerType: Int, valueType: Int, readOption: Int, heap: CPointer<*>?, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 125, "webservices.dll", "WsGetHeader").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long, Int, Long) -> Int>>()!!(address(message), headerType, valueType, readOption, address(heap), address(value0), valueSize.toInt(), address(error))

fun WsGetHeader(message: CValuesRef<*>?, headerType: Int, valueType: Int, readOption: Int, heap: CValuesRef<*>?, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsGetHeader(message?.getPointer(this), headerType, valueType, readOption, heap?.getPointer(this), value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsGetCustomHeader(message: CPointer<*>?, customHeaderDescription: CPointer<*>?, repeatingOption: Int, headerIndex: UInt, readOption: Int, heap: CPointer<*>?, value0: CPointer<*>?, valueSize: UInt, headerAttributes: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 126, "webservices.dll", "WsGetCustomHeader").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(message), address(customHeaderDescription), repeatingOption, headerIndex.toInt(), readOption, address(heap), address(value0), valueSize.toInt(), address(headerAttributes), address(error))

fun WsGetCustomHeader(message: CValuesRef<*>?, customHeaderDescription: CValuesRef<*>?, repeatingOption: Int, headerIndex: UInt, readOption: Int, heap: CValuesRef<*>?, value0: CValuesRef<*>?, valueSize: UInt, headerAttributes: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsGetCustomHeader(message?.getPointer(this), customHeaderDescription?.getPointer(this), repeatingOption, headerIndex, readOption, heap?.getPointer(this), value0?.getPointer(this), valueSize, headerAttributes?.getPointer(this), error?.getPointer(this)) }

fun WsRemoveHeader(message: CPointer<*>?, headerType: Int, error: CPointer<*>?): Int = proc(procs, 127, "webservices.dll", "WsRemoveHeader").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(message), headerType, address(error))

fun WsRemoveHeader(message: CValuesRef<*>?, headerType: Int, error: CValuesRef<*>?): Int = memScoped { WsRemoveHeader(message?.getPointer(this), headerType, error?.getPointer(this)) }

fun WsSetHeader(message: CPointer<*>?, headerType: Int, valueType: Int, writeOption: Int, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 128, "webservices.dll", "WsSetHeader").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Long) -> Int>>()!!(address(message), headerType, valueType, writeOption, address(value0), valueSize.toInt(), address(error))

fun WsSetHeader(message: CValuesRef<*>?, headerType: Int, valueType: Int, writeOption: Int, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsSetHeader(message?.getPointer(this), headerType, valueType, writeOption, value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsRemoveCustomHeader(message: CPointer<*>?, headerName: CPointer<*>?, headerNs: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 129, "webservices.dll", "WsRemoveCustomHeader").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(message), address(headerName), address(headerNs), address(error))

fun WsRemoveCustomHeader(message: CValuesRef<*>?, headerName: CValuesRef<*>?, headerNs: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsRemoveCustomHeader(message?.getPointer(this), headerName?.getPointer(this), headerNs?.getPointer(this), error?.getPointer(this)) }

fun WsAddCustomHeader(message: CPointer<*>?, headerDescription: CPointer<*>?, writeOption: Int, value0: CPointer<*>?, valueSize: UInt, headerAttributes: UInt, error: CPointer<*>?): Int = proc(procs, 130, "webservices.dll", "WsAddCustomHeader").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(message), address(headerDescription), writeOption, address(value0), valueSize.toInt(), headerAttributes.toInt(), address(error))

fun WsAddCustomHeader(message: CValuesRef<*>?, headerDescription: CValuesRef<*>?, writeOption: Int, value0: CValuesRef<*>?, valueSize: UInt, headerAttributes: UInt, error: CValuesRef<*>?): Int = memScoped { WsAddCustomHeader(message?.getPointer(this), headerDescription?.getPointer(this), writeOption, value0?.getPointer(this), valueSize, headerAttributes, error?.getPointer(this)) }

fun WsAddMappedHeader(message: CPointer<*>?, headerName: CPointer<*>?, valueType: Int, writeOption: Int, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 131, "webservices.dll", "WsAddMappedHeader").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(message), address(headerName), valueType, writeOption, address(value0), valueSize.toInt(), address(error))

fun WsAddMappedHeader(message: CValuesRef<*>?, headerName: CValuesRef<*>?, valueType: Int, writeOption: Int, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsAddMappedHeader(message?.getPointer(this), headerName?.getPointer(this), valueType, writeOption, value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsRemoveMappedHeader(message: CPointer<*>?, headerName: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 132, "webservices.dll", "WsRemoveMappedHeader").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(message), address(headerName), address(error))

fun WsRemoveMappedHeader(message: CValuesRef<*>?, headerName: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsRemoveMappedHeader(message?.getPointer(this), headerName?.getPointer(this), error?.getPointer(this)) }

fun WsGetMappedHeader(message: CPointer<*>?, headerName: CPointer<*>?, repeatingOption: Int, headerIndex: UInt, valueType: Int, readOption: Int, heap: CPointer<*>?, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 133, "webservices.dll", "WsGetMappedHeader").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Long, Long, Int, Long) -> Int>>()!!(address(message), address(headerName), repeatingOption, headerIndex.toInt(), valueType, readOption, address(heap), address(value0), valueSize.toInt(), address(error))

fun WsGetMappedHeader(message: CValuesRef<*>?, headerName: CValuesRef<*>?, repeatingOption: Int, headerIndex: UInt, valueType: Int, readOption: Int, heap: CValuesRef<*>?, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsGetMappedHeader(message?.getPointer(this), headerName?.getPointer(this), repeatingOption, headerIndex, valueType, readOption, heap?.getPointer(this), value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsWriteBody(message: CPointer<*>?, bodyDescription: CPointer<*>?, writeOption: Int, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 134, "webservices.dll", "WsWriteBody").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(message), address(bodyDescription), writeOption, address(value0), valueSize.toInt(), address(error))

fun WsWriteBody(message: CValuesRef<*>?, bodyDescription: CValuesRef<*>?, writeOption: Int, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsWriteBody(message?.getPointer(this), bodyDescription?.getPointer(this), writeOption, value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsReadBody(message: CPointer<*>?, bodyDescription: CPointer<*>?, readOption: Int, heap: CPointer<*>?, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 135, "webservices.dll", "WsReadBody").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(message), address(bodyDescription), readOption, address(heap), address(value0), valueSize.toInt(), address(error))

fun WsReadBody(message: CValuesRef<*>?, bodyDescription: CValuesRef<*>?, readOption: Int, heap: CValuesRef<*>?, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsReadBody(message?.getPointer(this), bodyDescription?.getPointer(this), readOption, heap?.getPointer(this), value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsWriteEnvelopeStart(message: CPointer<*>?, writer: CPointer<*>?, doneCallback: CPointer<*>?, doneCallbackState: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 136, "webservices.dll", "WsWriteEnvelopeStart").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(message), address(writer), address(doneCallback), address(doneCallbackState), address(error))

fun WsWriteEnvelopeStart(message: CValuesRef<*>?, writer: CValuesRef<*>?, doneCallback: CValuesRef<*>?, doneCallbackState: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsWriteEnvelopeStart(message?.getPointer(this), writer?.getPointer(this), doneCallback?.getPointer(this), doneCallbackState?.getPointer(this), error?.getPointer(this)) }

fun WsWriteEnvelopeEnd(message: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 137, "webservices.dll", "WsWriteEnvelopeEnd").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(message), address(error))

fun WsWriteEnvelopeEnd(message: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsWriteEnvelopeEnd(message?.getPointer(this), error?.getPointer(this)) }

fun WsReadEnvelopeStart(message: CPointer<*>?, reader: CPointer<*>?, doneCallback: CPointer<*>?, doneCallbackState: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 138, "webservices.dll", "WsReadEnvelopeStart").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(message), address(reader), address(doneCallback), address(doneCallbackState), address(error))

fun WsReadEnvelopeStart(message: CValuesRef<*>?, reader: CValuesRef<*>?, doneCallback: CValuesRef<*>?, doneCallbackState: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsReadEnvelopeStart(message?.getPointer(this), reader?.getPointer(this), doneCallback?.getPointer(this), doneCallbackState?.getPointer(this), error?.getPointer(this)) }

fun WsReadEnvelopeEnd(message: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 139, "webservices.dll", "WsReadEnvelopeEnd").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(message), address(error))

fun WsReadEnvelopeEnd(message: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsReadEnvelopeEnd(message?.getPointer(this), error?.getPointer(this)) }

fun WsGetMessageProperty(message: CPointer<*>?, id: Int, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 140, "webservices.dll", "WsGetMessageProperty").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(message), id, address(value0), valueSize.toInt(), address(error))

fun WsGetMessageProperty(message: CValuesRef<*>?, id: Int, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsGetMessageProperty(message?.getPointer(this), id, value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsSetMessageProperty(message: CPointer<*>?, id: Int, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 141, "webservices.dll", "WsSetMessageProperty").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(message), id, address(value0), valueSize.toInt(), address(error))

fun WsSetMessageProperty(message: CValuesRef<*>?, id: Int, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsSetMessageProperty(message?.getPointer(this), id, value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsAddressMessage(message: CPointer<*>?, address0: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 142, "webservices.dll", "WsAddressMessage").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(message), address(address0), address(error))

fun WsAddressMessage(message: CValuesRef<*>?, address0: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsAddressMessage(message?.getPointer(this), address0?.getPointer(this), error?.getPointer(this)) }

fun WsCheckMustUnderstandHeaders(message: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 143, "webservices.dll", "WsCheckMustUnderstandHeaders").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(message), address(error))

fun WsCheckMustUnderstandHeaders(message: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsCheckMustUnderstandHeaders(message?.getPointer(this), error?.getPointer(this)) }

fun WsMarkHeaderAsUnderstood(message: CPointer<*>?, headerPosition: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 144, "webservices.dll", "WsMarkHeaderAsUnderstood").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(message), address(headerPosition), address(error))

fun WsMarkHeaderAsUnderstood(message: CValuesRef<*>?, headerPosition: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsMarkHeaderAsUnderstood(message?.getPointer(this), headerPosition?.getPointer(this), error?.getPointer(this)) }

fun WsFillBody(message: CPointer<*>?, minSize: UInt, asyncContext: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 145, "webservices.dll", "WsFillBody").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(message), minSize.toInt(), address(asyncContext), address(error))

fun WsFillBody(message: CValuesRef<*>?, minSize: UInt, asyncContext: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsFillBody(message?.getPointer(this), minSize, asyncContext?.getPointer(this), error?.getPointer(this)) }

fun WsFlushBody(message: CPointer<*>?, minSize: UInt, asyncContext: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 146, "webservices.dll", "WsFlushBody").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(message), minSize.toInt(), address(asyncContext), address(error))

fun WsFlushBody(message: CValuesRef<*>?, minSize: UInt, asyncContext: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsFlushBody(message?.getPointer(this), minSize, asyncContext?.getPointer(this), error?.getPointer(this)) }

fun WsRequestSecurityToken(channel: CPointer<*>?, properties: CPointer<*>?, propertyCount: UInt, token: CPointer<*>?, asyncContext: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 147, "webservices.dll", "WsRequestSecurityToken").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(channel), address(properties), propertyCount.toInt(), address(token), address(asyncContext), address(error))

fun WsRequestSecurityToken(channel: CValuesRef<*>?, properties: CValuesRef<*>?, propertyCount: UInt, token: CValuesRef<*>?, asyncContext: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsRequestSecurityToken(channel?.getPointer(this), properties?.getPointer(this), propertyCount, token?.getPointer(this), asyncContext?.getPointer(this), error?.getPointer(this)) }

fun WsGetSecurityTokenProperty(securityToken: CPointer<*>?, id: Int, value0: CPointer<*>?, valueSize: UInt, heap: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 148, "webservices.dll", "WsGetSecurityTokenProperty").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(securityToken), id, address(value0), valueSize.toInt(), address(heap), address(error))

fun WsGetSecurityTokenProperty(securityToken: CValuesRef<*>?, id: Int, value0: CValuesRef<*>?, valueSize: UInt, heap: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsGetSecurityTokenProperty(securityToken?.getPointer(this), id, value0?.getPointer(this), valueSize, heap?.getPointer(this), error?.getPointer(this)) }

fun WsCreateXmlSecurityToken(tokenXml: CPointer<*>?, tokenKey: CPointer<*>?, properties: CPointer<*>?, propertyCount: UInt, token: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 149, "webservices.dll", "WsCreateXmlSecurityToken").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(tokenXml), address(tokenKey), address(properties), propertyCount.toInt(), address(token), address(error))

fun WsCreateXmlSecurityToken(tokenXml: CValuesRef<*>?, tokenKey: CValuesRef<*>?, properties: CValuesRef<*>?, propertyCount: UInt, token: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsCreateXmlSecurityToken(tokenXml?.getPointer(this), tokenKey?.getPointer(this), properties?.getPointer(this), propertyCount, token?.getPointer(this), error?.getPointer(this)) }

fun WsFreeSecurityToken(token: CPointer<*>?): Unit = proc(procs, 150, "webservices.dll", "WsFreeSecurityToken").toCPointer<CFunction<(Long) -> Unit>>()!!(address(token))

fun WsFreeSecurityToken(token: CValuesRef<*>?): Unit = memScoped { WsFreeSecurityToken(token?.getPointer(this)) }

fun WsRevokeSecurityContext(securityContext: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 151, "webservices.dll", "WsRevokeSecurityContext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(securityContext), address(error))

fun WsRevokeSecurityContext(securityContext: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsRevokeSecurityContext(securityContext?.getPointer(this), error?.getPointer(this)) }

fun WsGetSecurityContextProperty(securityContext: CPointer<*>?, id: Int, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 152, "webservices.dll", "WsGetSecurityContextProperty").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(securityContext), id, address(value0), valueSize.toInt(), address(error))

fun WsGetSecurityContextProperty(securityContext: CValuesRef<*>?, id: Int, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsGetSecurityContextProperty(securityContext?.getPointer(this), id, value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsReadElement(reader: CPointer<*>?, elementDescription: CPointer<*>?, readOption: Int, heap: CPointer<*>?, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 153, "webservices.dll", "WsReadElement").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(reader), address(elementDescription), readOption, address(heap), address(value0), valueSize.toInt(), address(error))

fun WsReadElement(reader: CValuesRef<*>?, elementDescription: CValuesRef<*>?, readOption: Int, heap: CValuesRef<*>?, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsReadElement(reader?.getPointer(this), elementDescription?.getPointer(this), readOption, heap?.getPointer(this), value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsReadAttribute(reader: CPointer<*>?, attributeDescription: CPointer<*>?, readOption: Int, heap: CPointer<*>?, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 154, "webservices.dll", "WsReadAttribute").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(reader), address(attributeDescription), readOption, address(heap), address(value0), valueSize.toInt(), address(error))

fun WsReadAttribute(reader: CValuesRef<*>?, attributeDescription: CValuesRef<*>?, readOption: Int, heap: CValuesRef<*>?, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsReadAttribute(reader?.getPointer(this), attributeDescription?.getPointer(this), readOption, heap?.getPointer(this), value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsReadType(reader: CPointer<*>?, typeMapping: Int, type: Int, typeDescription: CPointer<*>?, readOption: Int, heap: CPointer<*>?, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 155, "webservices.dll", "WsReadType").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(reader), typeMapping, type, address(typeDescription), readOption, address(heap), address(value0), valueSize.toInt(), address(error))

fun WsReadType(reader: CValuesRef<*>?, typeMapping: Int, type: Int, typeDescription: CValuesRef<*>?, readOption: Int, heap: CValuesRef<*>?, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsReadType(reader?.getPointer(this), typeMapping, type, typeDescription?.getPointer(this), readOption, heap?.getPointer(this), value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsWriteElement(writer: CPointer<*>?, elementDescription: CPointer<*>?, writeOption: Int, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 156, "webservices.dll", "WsWriteElement").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(writer), address(elementDescription), writeOption, address(value0), valueSize.toInt(), address(error))

fun WsWriteElement(writer: CValuesRef<*>?, elementDescription: CValuesRef<*>?, writeOption: Int, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsWriteElement(writer?.getPointer(this), elementDescription?.getPointer(this), writeOption, value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsWriteAttribute(writer: CPointer<*>?, attributeDescription: CPointer<*>?, writeOption: Int, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 157, "webservices.dll", "WsWriteAttribute").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(writer), address(attributeDescription), writeOption, address(value0), valueSize.toInt(), address(error))

fun WsWriteAttribute(writer: CValuesRef<*>?, attributeDescription: CValuesRef<*>?, writeOption: Int, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsWriteAttribute(writer?.getPointer(this), attributeDescription?.getPointer(this), writeOption, value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsWriteType(writer: CPointer<*>?, typeMapping: Int, type: Int, typeDescription: CPointer<*>?, writeOption: Int, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 158, "webservices.dll", "WsWriteType").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(writer), typeMapping, type, address(typeDescription), writeOption, address(value0), valueSize.toInt(), address(error))

fun WsWriteType(writer: CValuesRef<*>?, typeMapping: Int, type: Int, typeDescription: CValuesRef<*>?, writeOption: Int, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsWriteType(writer?.getPointer(this), typeMapping, type, typeDescription?.getPointer(this), writeOption, value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsRegisterOperationForCancel(context: CPointer<*>?, cancelCallback: CPointer<*>?, freestateCallback: CPointer<*>?, userState: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 159, "webservices.dll", "WsRegisterOperationForCancel").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(context), address(cancelCallback), address(freestateCallback), address(userState), address(error))

fun WsRegisterOperationForCancel(context: CValuesRef<*>?, cancelCallback: CValuesRef<*>?, freestateCallback: CValuesRef<*>?, userState: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsRegisterOperationForCancel(context?.getPointer(this), cancelCallback?.getPointer(this), freestateCallback?.getPointer(this), userState?.getPointer(this), error?.getPointer(this)) }

fun WsGetServiceHostProperty(serviceHost: CPointer<*>?, id: Int, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 160, "webservices.dll", "WsGetServiceHostProperty").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(serviceHost), id, address(value0), valueSize.toInt(), address(error))

fun WsGetServiceHostProperty(serviceHost: CValuesRef<*>?, id: Int, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsGetServiceHostProperty(serviceHost?.getPointer(this), id, value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsCreateServiceHost(endpoints: CPointer<*>?, endpointCount: UShort, serviceProperties: CPointer<*>?, servicePropertyCount: UInt, serviceHost: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 161, "webservices.dll", "WsCreateServiceHost").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(endpoints), endpointCount.toInt(), address(serviceProperties), servicePropertyCount.toInt(), address(serviceHost), address(error))

fun WsCreateServiceHost(endpoints: CValuesRef<*>?, endpointCount: UShort, serviceProperties: CValuesRef<*>?, servicePropertyCount: UInt, serviceHost: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsCreateServiceHost(endpoints?.getPointer(this), endpointCount, serviceProperties?.getPointer(this), servicePropertyCount, serviceHost?.getPointer(this), error?.getPointer(this)) }

fun WsOpenServiceHost(serviceHost: CPointer<*>?, asyncContext: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 162, "webservices.dll", "WsOpenServiceHost").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(serviceHost), address(asyncContext), address(error))

fun WsOpenServiceHost(serviceHost: CValuesRef<*>?, asyncContext: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsOpenServiceHost(serviceHost?.getPointer(this), asyncContext?.getPointer(this), error?.getPointer(this)) }

fun WsCloseServiceHost(serviceHost: CPointer<*>?, asyncContext: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 163, "webservices.dll", "WsCloseServiceHost").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(serviceHost), address(asyncContext), address(error))

fun WsCloseServiceHost(serviceHost: CValuesRef<*>?, asyncContext: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsCloseServiceHost(serviceHost?.getPointer(this), asyncContext?.getPointer(this), error?.getPointer(this)) }

fun WsAbortServiceHost(serviceHost: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 164, "webservices.dll", "WsAbortServiceHost").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(serviceHost), address(error))

fun WsAbortServiceHost(serviceHost: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsAbortServiceHost(serviceHost?.getPointer(this), error?.getPointer(this)) }

fun WsFreeServiceHost(serviceHost: CPointer<*>?): Unit = proc(procs, 165, "webservices.dll", "WsFreeServiceHost").toCPointer<CFunction<(Long) -> Unit>>()!!(address(serviceHost))

fun WsFreeServiceHost(serviceHost: CValuesRef<*>?): Unit = memScoped { WsFreeServiceHost(serviceHost?.getPointer(this)) }

fun WsResetServiceHost(serviceHost: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 166, "webservices.dll", "WsResetServiceHost").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(serviceHost), address(error))

fun WsResetServiceHost(serviceHost: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsResetServiceHost(serviceHost?.getPointer(this), error?.getPointer(this)) }

fun WsGetServiceProxyProperty(serviceProxy: CPointer<*>?, id: Int, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 167, "webservices.dll", "WsGetServiceProxyProperty").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(serviceProxy), id, address(value0), valueSize.toInt(), address(error))

fun WsGetServiceProxyProperty(serviceProxy: CValuesRef<*>?, id: Int, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsGetServiceProxyProperty(serviceProxy?.getPointer(this), id, value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsCreateServiceProxy(channelType: Int, channelBinding: Int, securityDescription: CPointer<*>?, properties: CPointer<*>?, propertyCount: UInt, channelProperties: CPointer<*>?, channelPropertyCount: UInt, serviceProxy: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 168, "webservices.dll", "WsCreateServiceProxy").toCPointer<CFunction<(Int, Int, Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(channelType, channelBinding, address(securityDescription), address(properties), propertyCount.toInt(), address(channelProperties), channelPropertyCount.toInt(), address(serviceProxy), address(error))

fun WsCreateServiceProxy(channelType: Int, channelBinding: Int, securityDescription: CValuesRef<*>?, properties: CValuesRef<*>?, propertyCount: UInt, channelProperties: CValuesRef<*>?, channelPropertyCount: UInt, serviceProxy: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsCreateServiceProxy(channelType, channelBinding, securityDescription?.getPointer(this), properties?.getPointer(this), propertyCount, channelProperties?.getPointer(this), channelPropertyCount, serviceProxy?.getPointer(this), error?.getPointer(this)) }

fun WsOpenServiceProxy(serviceProxy: CPointer<*>?, address0: CPointer<*>?, asyncContext: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 169, "webservices.dll", "WsOpenServiceProxy").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(serviceProxy), address(address0), address(asyncContext), address(error))

fun WsOpenServiceProxy(serviceProxy: CValuesRef<*>?, address0: CValuesRef<*>?, asyncContext: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsOpenServiceProxy(serviceProxy?.getPointer(this), address0?.getPointer(this), asyncContext?.getPointer(this), error?.getPointer(this)) }

fun WsCloseServiceProxy(serviceProxy: CPointer<*>?, asyncContext: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 170, "webservices.dll", "WsCloseServiceProxy").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(serviceProxy), address(asyncContext), address(error))

fun WsCloseServiceProxy(serviceProxy: CValuesRef<*>?, asyncContext: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsCloseServiceProxy(serviceProxy?.getPointer(this), asyncContext?.getPointer(this), error?.getPointer(this)) }

fun WsAbortServiceProxy(serviceProxy: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 171, "webservices.dll", "WsAbortServiceProxy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(serviceProxy), address(error))

fun WsAbortServiceProxy(serviceProxy: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsAbortServiceProxy(serviceProxy?.getPointer(this), error?.getPointer(this)) }

fun WsFreeServiceProxy(serviceProxy: CPointer<*>?): Unit = proc(procs, 172, "webservices.dll", "WsFreeServiceProxy").toCPointer<CFunction<(Long) -> Unit>>()!!(address(serviceProxy))

fun WsFreeServiceProxy(serviceProxy: CValuesRef<*>?): Unit = memScoped { WsFreeServiceProxy(serviceProxy?.getPointer(this)) }

fun WsResetServiceProxy(serviceProxy: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 173, "webservices.dll", "WsResetServiceProxy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(serviceProxy), address(error))

fun WsResetServiceProxy(serviceProxy: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsResetServiceProxy(serviceProxy?.getPointer(this), error?.getPointer(this)) }

fun WsAbandonCall(serviceProxy: CPointer<*>?, callId: UInt, error: CPointer<*>?): Int = proc(procs, 174, "webservices.dll", "WsAbandonCall").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(serviceProxy), callId.toInt(), address(error))

fun WsAbandonCall(serviceProxy: CValuesRef<*>?, callId: UInt, error: CValuesRef<*>?): Int = memScoped { WsAbandonCall(serviceProxy?.getPointer(this), callId, error?.getPointer(this)) }

fun WsCall(serviceProxy: CPointer<*>?, operation0: CPointer<*>?, arguments: CPointer<*>?, heap: CPointer<*>?, callProperties: CPointer<*>?, callPropertyCount: UInt, asyncContext: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 175, "webservices.dll", "WsCall").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(serviceProxy), address(operation0), address(arguments), address(heap), address(callProperties), callPropertyCount.toInt(), address(asyncContext), address(error))

fun WsCall(serviceProxy: CValuesRef<*>?, operation0: CValuesRef<*>?, arguments: CValuesRef<*>?, heap: CValuesRef<*>?, callProperties: CValuesRef<*>?, callPropertyCount: UInt, asyncContext: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsCall(serviceProxy?.getPointer(this), operation0?.getPointer(this), arguments?.getPointer(this), heap?.getPointer(this), callProperties?.getPointer(this), callPropertyCount, asyncContext?.getPointer(this), error?.getPointer(this)) }

fun WsDecodeUrl(url: CPointer<*>?, flags: UInt, heap: CPointer<*>?, outUrl: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 176, "webservices.dll", "WsDecodeUrl").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(url), flags.toInt(), address(heap), address(outUrl), address(error))

fun WsDecodeUrl(url: CValuesRef<*>?, flags: UInt, heap: CValuesRef<*>?, outUrl: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsDecodeUrl(url?.getPointer(this), flags, heap?.getPointer(this), outUrl?.getPointer(this), error?.getPointer(this)) }

fun WsEncodeUrl(url: CPointer<*>?, flags: UInt, heap: CPointer<*>?, outUrl: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 177, "webservices.dll", "WsEncodeUrl").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(url), flags.toInt(), address(heap), address(outUrl), address(error))

fun WsEncodeUrl(url: CValuesRef<*>?, flags: UInt, heap: CValuesRef<*>?, outUrl: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsEncodeUrl(url?.getPointer(this), flags, heap?.getPointer(this), outUrl?.getPointer(this), error?.getPointer(this)) }

fun WsCombineUrl(baseUrl: CPointer<*>?, referenceUrl: CPointer<*>?, flags: UInt, heap: CPointer<*>?, resultUrl: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 178, "webservices.dll", "WsCombineUrl").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(baseUrl), address(referenceUrl), flags.toInt(), address(heap), address(resultUrl), address(error))

fun WsCombineUrl(baseUrl: CValuesRef<*>?, referenceUrl: CValuesRef<*>?, flags: UInt, heap: CValuesRef<*>?, resultUrl: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsCombineUrl(baseUrl?.getPointer(this), referenceUrl?.getPointer(this), flags, heap?.getPointer(this), resultUrl?.getPointer(this), error?.getPointer(this)) }

fun WsDateTimeToFileTime(dateTime: CPointer<*>?, fileTime: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 179, "webservices.dll", "WsDateTimeToFileTime").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(dateTime), address(fileTime), address(error))

fun WsDateTimeToFileTime(dateTime: CValuesRef<*>?, fileTime: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsDateTimeToFileTime(dateTime?.getPointer(this), fileTime?.getPointer(this), error?.getPointer(this)) }

fun WsFileTimeToDateTime(fileTime: CPointer<*>?, dateTime: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 180, "webservices.dll", "WsFileTimeToDateTime").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(fileTime), address(dateTime), address(error))

fun WsFileTimeToDateTime(fileTime: CValuesRef<*>?, dateTime: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsFileTimeToDateTime(fileTime?.getPointer(this), dateTime?.getPointer(this), error?.getPointer(this)) }

fun WsCreateMetadata(properties: CPointer<*>?, propertyCount: UInt, metadata: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 181, "webservices.dll", "WsCreateMetadata").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(properties), propertyCount.toInt(), address(metadata), address(error))

fun WsCreateMetadata(properties: CValuesRef<*>?, propertyCount: UInt, metadata: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsCreateMetadata(properties?.getPointer(this), propertyCount, metadata?.getPointer(this), error?.getPointer(this)) }

fun WsReadMetadata(metadata: CPointer<*>?, reader: CPointer<*>?, url: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 182, "webservices.dll", "WsReadMetadata").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(metadata), address(reader), address(url), address(error))

fun WsReadMetadata(metadata: CValuesRef<*>?, reader: CValuesRef<*>?, url: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsReadMetadata(metadata?.getPointer(this), reader?.getPointer(this), url?.getPointer(this), error?.getPointer(this)) }

fun WsFreeMetadata(metadata: CPointer<*>?): Unit = proc(procs, 183, "webservices.dll", "WsFreeMetadata").toCPointer<CFunction<(Long) -> Unit>>()!!(address(metadata))

fun WsFreeMetadata(metadata: CValuesRef<*>?): Unit = memScoped { WsFreeMetadata(metadata?.getPointer(this)) }

fun WsResetMetadata(metadata: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 184, "webservices.dll", "WsResetMetadata").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(metadata), address(error))

fun WsResetMetadata(metadata: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsResetMetadata(metadata?.getPointer(this), error?.getPointer(this)) }

fun WsGetMetadataProperty(metadata: CPointer<*>?, id: Int, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 185, "webservices.dll", "WsGetMetadataProperty").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(metadata), id, address(value0), valueSize.toInt(), address(error))

fun WsGetMetadataProperty(metadata: CValuesRef<*>?, id: Int, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsGetMetadataProperty(metadata?.getPointer(this), id, value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsGetMissingMetadataDocumentAddress(metadata: CPointer<*>?, address0: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 186, "webservices.dll", "WsGetMissingMetadataDocumentAddress").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(metadata), address(address0), address(error))

fun WsGetMissingMetadataDocumentAddress(metadata: CValuesRef<*>?, address0: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsGetMissingMetadataDocumentAddress(metadata?.getPointer(this), address0?.getPointer(this), error?.getPointer(this)) }

fun WsGetMetadataEndpoints(metadata: CPointer<*>?, endpoints: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 187, "webservices.dll", "WsGetMetadataEndpoints").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(metadata), address(endpoints), address(error))

fun WsGetMetadataEndpoints(metadata: CValuesRef<*>?, endpoints: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsGetMetadataEndpoints(metadata?.getPointer(this), endpoints?.getPointer(this), error?.getPointer(this)) }

fun WsMatchPolicyAlternative(policy: CPointer<*>?, alternativeIndex: UInt, policyConstraints: CPointer<*>?, matchRequired: Int, heap: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 188, "webservices.dll", "WsMatchPolicyAlternative").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(policy), alternativeIndex.toInt(), address(policyConstraints), matchRequired, address(heap), address(error))

fun WsMatchPolicyAlternative(policy: CValuesRef<*>?, alternativeIndex: UInt, policyConstraints: CValuesRef<*>?, matchRequired: Int, heap: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsMatchPolicyAlternative(policy?.getPointer(this), alternativeIndex, policyConstraints?.getPointer(this), matchRequired, heap?.getPointer(this), error?.getPointer(this)) }

fun WsGetPolicyProperty(policy: CPointer<*>?, id: Int, value0: CPointer<*>?, valueSize: UInt, error: CPointer<*>?): Int = proc(procs, 189, "webservices.dll", "WsGetPolicyProperty").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(policy), id, address(value0), valueSize.toInt(), address(error))

fun WsGetPolicyProperty(policy: CValuesRef<*>?, id: Int, value0: CValuesRef<*>?, valueSize: UInt, error: CValuesRef<*>?): Int = memScoped { WsGetPolicyProperty(policy?.getPointer(this), id, value0?.getPointer(this), valueSize, error?.getPointer(this)) }

fun WsGetPolicyAlternativeCount(policy: CPointer<*>?, count: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 190, "webservices.dll", "WsGetPolicyAlternativeCount").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(policy), address(count), address(error))

fun WsGetPolicyAlternativeCount(policy: CValuesRef<*>?, count: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsGetPolicyAlternativeCount(policy?.getPointer(this), count?.getPointer(this), error?.getPointer(this)) }

fun WsCreateServiceProxyFromTemplate(channelType: Int, properties: CPointer<*>?, propertyCount: UInt, templateType: Int, templateValue: CPointer<*>?, templateSize: UInt, templateDescription: CPointer<*>?, templateDescriptionSize: UInt, serviceProxy: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 191, "webservices.dll", "WsCreateServiceProxyFromTemplate").toCPointer<CFunction<(Int, Long, Int, Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(channelType, address(properties), propertyCount.toInt(), templateType, address(templateValue), templateSize.toInt(), address(templateDescription), templateDescriptionSize.toInt(), address(serviceProxy), address(error))

fun WsCreateServiceProxyFromTemplate(channelType: Int, properties: CValuesRef<*>?, propertyCount: UInt, templateType: Int, templateValue: CValuesRef<*>?, templateSize: UInt, templateDescription: CValuesRef<*>?, templateDescriptionSize: UInt, serviceProxy: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsCreateServiceProxyFromTemplate(channelType, properties?.getPointer(this), propertyCount, templateType, templateValue?.getPointer(this), templateSize, templateDescription?.getPointer(this), templateDescriptionSize, serviceProxy?.getPointer(this), error?.getPointer(this)) }

fun WsCreateServiceEndpointFromTemplate(channelType: Int, properties: CPointer<*>?, propertyCount: UInt, addressUrl: CPointer<*>?, contract: CPointer<*>?, authorizationCallback: CPointer<*>?, heap: CPointer<*>?, templateType: Int, templateValue: CPointer<*>?, templateSize: UInt, templateDescription: CPointer<*>?, templateDescriptionSize: UInt, serviceEndpoint: CPointer<*>?, error: CPointer<*>?): Int = proc(procs, 192, "webservices.dll", "WsCreateServiceEndpointFromTemplate").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long, Long, Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(channelType, address(properties), propertyCount.toInt(), address(addressUrl), address(contract), address(authorizationCallback), address(heap), templateType, address(templateValue), templateSize.toInt(), address(templateDescription), templateDescriptionSize.toInt(), address(serviceEndpoint), address(error))

fun WsCreateServiceEndpointFromTemplate(channelType: Int, properties: CValuesRef<*>?, propertyCount: UInt, addressUrl: CValuesRef<*>?, contract: CValuesRef<*>?, authorizationCallback: CValuesRef<*>?, heap: CValuesRef<*>?, templateType: Int, templateValue: CValuesRef<*>?, templateSize: UInt, templateDescription: CValuesRef<*>?, templateDescriptionSize: UInt, serviceEndpoint: CValuesRef<*>?, error: CValuesRef<*>?): Int = memScoped { WsCreateServiceEndpointFromTemplate(channelType, properties?.getPointer(this), propertyCount, addressUrl?.getPointer(this), contract?.getPointer(this), authorizationCallback?.getPointer(this), heap?.getPointer(this), templateType, templateValue?.getPointer(this), templateSize, templateDescription?.getPointer(this), templateDescriptionSize, serviceEndpoint?.getPointer(this), error?.getPointer(this)) }

private fun abiIContentPrefetcherTaskTrigger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentPrefetcherTaskTrigger_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IContentPrefetcherTaskTrigger(ptr: COpaquePointer) : windows.win32.system.winrt.IInspectable(ptr) {
    fun TriggerContentPrefetcherTask(packageFullName: CPointer<*>?): Int = checkHresult(abiIContentPrefetcherTaskTrigger_6(ptr, packageFullName))
    fun TriggerContentPrefetcherTask(packageFullName: CValuesRef<*>?): Int = memScoped { TriggerContentPrefetcherTask(packageFullName?.getPointer(this)) }
    fun IsRegisteredForContentPrefetch(packageFullName: CPointer<*>?, isRegistered: CPointer<*>?): Int = checkHresult(abiIContentPrefetcherTaskTrigger_7(ptr, packageFullName, isRegistered))
    fun IsRegisteredForContentPrefetch(packageFullName: CValuesRef<*>?, isRegistered: CValuesRef<*>?): Int = memScoped { IsRegisteredForContentPrefetch(packageFullName?.getPointer(this), isRegistered?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b35a14au, 0x6094u, 0x4799u, 0xa60ee474e15d4dc9uL)
    }
}

interface IContentPrefetcherTaskTriggerImpl : windows.win32.system.winrt.IInspectableImpl {
    fun TriggerContentPrefetcherTask(packageFullName: COpaquePointer?): Int
    fun IsRegisteredForContentPrefetch(packageFullName: COpaquePointer?, isRegistered: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b35a14au, 0x6094u, 0x4799u, 0xa60ee474e15d4dc9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1b35a14au, 0x6094u, 0x4799u, 0xa60ee474e15d4dc9uL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IContentPrefetcherTaskTriggerImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContentPrefetcherTaskTriggerImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContentPrefetcherTaskTriggerImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContentPrefetcherTaskTriggerImpl).TriggerContentPrefetcherTask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IContentPrefetcherTaskTriggerImpl).IsRegisteredForContentPrefetch(a0, a1) } },
            ))
        }
    }
}

typealias WS_ADDRESSING_VERSION = Int

const val WS_ADDRESSING_VERSION_0_9: Int = 1

const val WS_ADDRESSING_VERSION_1_0: Int = 2

const val WS_ADDRESSING_VERSION_TRANSPORT: Int = 3

class WS_ANY_ATTRIBUTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val localName: WS_XML_STRING get() = memberAt(0L)
    val ns: WS_XML_STRING get() = memberAt(32L)
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class WS_ANY_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var attributes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var attributeCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class WS_ASYNC_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var callback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var callbackState: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WS_ASYNC_OPERATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var function: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class WS_ASYNC_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var internal0: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var internal1: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var internal2: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var internal3: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var internal4: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class WS_ATTRIBUTE_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var attributeLocalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var attributeNs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var type: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var typeDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias WS_BINDING_TEMPLATE_TYPE = Int

const val WS_HTTP_BINDING_TEMPLATE_TYPE: Int = 0

const val WS_HTTP_SSL_BINDING_TEMPLATE_TYPE: Int = 1

const val WS_HTTP_HEADER_AUTH_BINDING_TEMPLATE_TYPE: Int = 2

const val WS_HTTP_SSL_HEADER_AUTH_BINDING_TEMPLATE_TYPE: Int = 3

const val WS_HTTP_SSL_USERNAME_BINDING_TEMPLATE_TYPE: Int = 4

const val WS_HTTP_SSL_KERBEROS_APREQ_BINDING_TEMPLATE_TYPE: Int = 5

const val WS_TCP_BINDING_TEMPLATE_TYPE: Int = 6

const val WS_TCP_SSPI_BINDING_TEMPLATE_TYPE: Int = 7

const val WS_TCP_SSPI_USERNAME_BINDING_TEMPLATE_TYPE: Int = 8

const val WS_TCP_SSPI_KERBEROS_APREQ_BINDING_TEMPLATE_TYPE: Int = 9

const val WS_HTTP_SSL_USERNAME_SECURITY_CONTEXT_BINDING_TEMPLATE_TYPE: Int = 10

const val WS_HTTP_SSL_KERBEROS_APREQ_SECURITY_CONTEXT_BINDING_TEMPLATE_TYPE: Int = 11

const val WS_TCP_SSPI_USERNAME_SECURITY_CONTEXT_BINDING_TEMPLATE_TYPE: Int = 12

const val WS_TCP_SSPI_KERBEROS_APREQ_SECURITY_CONTEXT_BINDING_TEMPLATE_TYPE: Int = 13

class WS_BOOL_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var value: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class WS_BUFFERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var bufferCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var buffers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WS_BYTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bytes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WS_BYTES_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var minByteCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var maxByteCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class WS_BYTE_ARRAY_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var minByteCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var maxByteCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias WS_CALLBACK_MODEL = Int

const val WS_SHORT_CALLBACK: Int = 0

const val WS_LONG_CALLBACK: Int = 1

class WS_CALL_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var id: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var valueSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias WS_CALL_PROPERTY_ID = Int

const val WS_CALL_PROPERTY_CHECK_MUST_UNDERSTAND: Int = 0

const val WS_CALL_PROPERTY_SEND_MESSAGE_CONTEXT: Int = 1

const val WS_CALL_PROPERTY_RECEIVE_MESSAGE_CONTEXT: Int = 2

const val WS_CALL_PROPERTY_CALL_ID: Int = 3

class WS_CAPI_ASYMMETRIC_SECURITY_KEY_HANDLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val keyHandle: WS_SECURITY_KEY_HANDLE get() = memberAt(0L)
    var provider: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var keySpec: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class WS_CERTIFICATE_VALIDATION_CALLBACK_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var callback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var state: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WS_CERT_CREDENTIAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var credentialType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias WS_CERT_CREDENTIAL_TYPE = Int

const val WS_SUBJECT_NAME_CERT_CREDENTIAL_TYPE: Int = 1

const val WS_THUMBPRINT_CERT_CREDENTIAL_TYPE: Int = 2

const val WS_CUSTOM_CERT_CREDENTIAL_TYPE: Int = 3

class WS_CERT_ENDPOINT_IDENTITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val identity: WS_ENDPOINT_IDENTITY get() = memberAt(0L)
    val rawCertificateData: WS_BYTES get() = memberAt(8L)
}

class WS_CERT_MESSAGE_SECURITY_BINDING_CONSTRAINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val bindingConstraint: WS_SECURITY_BINDING_CONSTRAINT get() = memberAt(0L)
    var bindingUsage: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class WS_CERT_SIGNED_SAML_AUTHENTICATOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val authenticator: WS_SAML_AUTHENTICATOR get() = memberAt(0L)
    var trustedIssuerCerts: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var trustedIssuerCertCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var decryptionCert: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var samlValidator: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var samlValidatorCallbackState: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

typealias WS_CHANNEL = Long

typealias WS_CHANNEL_BINDING = Int

const val WS_HTTP_CHANNEL_BINDING: Int = 0

const val WS_TCP_CHANNEL_BINDING: Int = 1

const val WS_UDP_CHANNEL_BINDING: Int = 2

const val WS_CUSTOM_CHANNEL_BINDING: Int = 3

const val WS_NAMEDPIPE_CHANNEL_BINDING: Int = 4

class WS_CHANNEL_DECODER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var createContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var createDecoderCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var decoderGetContentTypeCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var decoderStartCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var decoderDecodeCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var decoderEndCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var freeDecoderCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class WS_CHANNEL_ENCODER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var createContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var createEncoderCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var encoderGetContentTypeCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var encoderStartCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var encoderEncodeCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var encoderEndCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var freeEncoderCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class WS_CHANNEL_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var properties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var propertyCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class WS_CHANNEL_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var id: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var valueSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class WS_CHANNEL_PROPERTY_CONSTRAINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _out_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        val channelProperty: WS_CHANNEL_PROPERTY get() = memberAt(0L)
    }

    var id: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var allowedValues: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var allowedValuesSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val out: _out_e__Struct get() = memberAt(24L)
}

typealias WS_CHANNEL_PROPERTY_ID = Int

const val WS_CHANNEL_PROPERTY_MAX_BUFFERED_MESSAGE_SIZE: Int = 0

const val WS_CHANNEL_PROPERTY_MAX_STREAMED_MESSAGE_SIZE: Int = 1

const val WS_CHANNEL_PROPERTY_MAX_STREAMED_START_SIZE: Int = 2

const val WS_CHANNEL_PROPERTY_MAX_STREAMED_FLUSH_SIZE: Int = 3

const val WS_CHANNEL_PROPERTY_ENCODING: Int = 4

const val WS_CHANNEL_PROPERTY_ENVELOPE_VERSION: Int = 5

const val WS_CHANNEL_PROPERTY_ADDRESSING_VERSION: Int = 6

const val WS_CHANNEL_PROPERTY_MAX_SESSION_DICTIONARY_SIZE: Int = 7

const val WS_CHANNEL_PROPERTY_STATE: Int = 8

const val WS_CHANNEL_PROPERTY_ASYNC_CALLBACK_MODEL: Int = 9

const val WS_CHANNEL_PROPERTY_IP_VERSION: Int = 10

const val WS_CHANNEL_PROPERTY_RESOLVE_TIMEOUT: Int = 11

const val WS_CHANNEL_PROPERTY_CONNECT_TIMEOUT: Int = 12

const val WS_CHANNEL_PROPERTY_SEND_TIMEOUT: Int = 13

const val WS_CHANNEL_PROPERTY_RECEIVE_RESPONSE_TIMEOUT: Int = 14

const val WS_CHANNEL_PROPERTY_RECEIVE_TIMEOUT: Int = 15

const val WS_CHANNEL_PROPERTY_CLOSE_TIMEOUT: Int = 16

const val WS_CHANNEL_PROPERTY_ENABLE_TIMEOUTS: Int = 17

const val WS_CHANNEL_PROPERTY_TRANSFER_MODE: Int = 18

const val WS_CHANNEL_PROPERTY_MULTICAST_INTERFACE: Int = 19

const val WS_CHANNEL_PROPERTY_MULTICAST_HOPS: Int = 20

const val WS_CHANNEL_PROPERTY_REMOTE_ADDRESS: Int = 21

const val WS_CHANNEL_PROPERTY_REMOTE_IP_ADDRESS: Int = 22

const val WS_CHANNEL_PROPERTY_HTTP_CONNECTION_ID: Int = 23

const val WS_CHANNEL_PROPERTY_CUSTOM_CHANNEL_CALLBACKS: Int = 24

const val WS_CHANNEL_PROPERTY_CUSTOM_CHANNEL_PARAMETERS: Int = 25

const val WS_CHANNEL_PROPERTY_CUSTOM_CHANNEL_INSTANCE: Int = 26

const val WS_CHANNEL_PROPERTY_TRANSPORT_URL: Int = 27

const val WS_CHANNEL_PROPERTY_NO_DELAY: Int = 28

const val WS_CHANNEL_PROPERTY_SEND_KEEP_ALIVES: Int = 29

const val WS_CHANNEL_PROPERTY_KEEP_ALIVE_TIME: Int = 30

const val WS_CHANNEL_PROPERTY_KEEP_ALIVE_INTERVAL: Int = 31

const val WS_CHANNEL_PROPERTY_MAX_HTTP_SERVER_CONNECTIONS: Int = 32

const val WS_CHANNEL_PROPERTY_IS_SESSION_SHUT_DOWN: Int = 33

const val WS_CHANNEL_PROPERTY_CHANNEL_TYPE: Int = 34

const val WS_CHANNEL_PROPERTY_TRIM_BUFFERED_MESSAGE_SIZE: Int = 35

const val WS_CHANNEL_PROPERTY_ENCODER: Int = 36

const val WS_CHANNEL_PROPERTY_DECODER: Int = 37

const val WS_CHANNEL_PROPERTY_PROTECTION_LEVEL: Int = 38

const val WS_CHANNEL_PROPERTY_COOKIE_MODE: Int = 39

const val WS_CHANNEL_PROPERTY_HTTP_PROXY_SETTING_MODE: Int = 40

const val WS_CHANNEL_PROPERTY_CUSTOM_HTTP_PROXY: Int = 41

const val WS_CHANNEL_PROPERTY_HTTP_MESSAGE_MAPPING: Int = 42

const val WS_CHANNEL_PROPERTY_ENABLE_HTTP_REDIRECT: Int = 43

const val WS_CHANNEL_PROPERTY_HTTP_REDIRECT_CALLBACK_CONTEXT: Int = 44

const val WS_CHANNEL_PROPERTY_FAULTS_AS_ERRORS: Int = 45

const val WS_CHANNEL_PROPERTY_ALLOW_UNSECURED_FAULTS: Int = 46

const val WS_CHANNEL_PROPERTY_HTTP_SERVER_SPN: Int = 47

const val WS_CHANNEL_PROPERTY_HTTP_PROXY_SPN: Int = 48

const val WS_CHANNEL_PROPERTY_MAX_HTTP_REQUEST_HEADERS_BUFFER_SIZE: Int = 49

typealias WS_CHANNEL_STATE = Int

const val WS_CHANNEL_STATE_CREATED: Int = 0

const val WS_CHANNEL_STATE_OPENING: Int = 1

const val WS_CHANNEL_STATE_ACCEPTING: Int = 2

const val WS_CHANNEL_STATE_OPEN: Int = 3

const val WS_CHANNEL_STATE_FAULTED: Int = 4

const val WS_CHANNEL_STATE_CLOSING: Int = 5

const val WS_CHANNEL_STATE_CLOSED: Int = 6

typealias WS_CHANNEL_TYPE = Int

const val WS_CHANNEL_TYPE_INPUT: Int = 1

const val WS_CHANNEL_TYPE_OUTPUT: Int = 2

const val WS_CHANNEL_TYPE_SESSION: Int = 4

const val WS_CHANNEL_TYPE_INPUT_SESSION: Int = 5

const val WS_CHANNEL_TYPE_OUTPUT_SESSION: Int = 6

const val WS_CHANNEL_TYPE_DUPLEX: Int = 3

const val WS_CHANNEL_TYPE_DUPLEX_SESSION: Int = 7

const val WS_CHANNEL_TYPE_REQUEST: Int = 8

const val WS_CHANNEL_TYPE_REPLY: Int = 16

typealias WS_CHARSET = Int

const val WS_CHARSET_AUTO: Int = 0

const val WS_CHARSET_UTF8: Int = 1

const val WS_CHARSET_UTF16LE: Int = 2

const val WS_CHARSET_UTF16BE: Int = 3

class WS_CHAR_ARRAY_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var minCharCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var maxCharCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class WS_CONTRACT_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var operationCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var operations: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias WS_COOKIE_MODE = Int

const val WS_MANUAL_COOKIE_MODE: Int = 1

const val WS_AUTO_COOKIE_MODE: Int = 2

class WS_CUSTOM_CERT_CREDENTIAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val credential: WS_CERT_CREDENTIAL get() = memberAt(0L)
    var getCertCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var getCertCallbackState: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var certIssuerListNotificationCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var certIssuerListNotificationCallbackState: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class WS_CUSTOM_CHANNEL_CALLBACKS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var createChannelCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var freeChannelCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var resetChannelCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var openChannelCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var closeChannelCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var abortChannelCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var getChannelPropertyCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var setChannelPropertyCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var writeMessageStartCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var writeMessageEndCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var readMessageStartCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var readMessageEndCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var abandonMessageCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var shutdownSessionChannelCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
}

class WS_CUSTOM_HTTP_PROXY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val servers: WS_STRING get() = memberAt(0L)
    val bypass: WS_STRING get() = memberAt(16L)
}

class WS_CUSTOM_LISTENER_CALLBACKS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var createListenerCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var freeListenerCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var resetListenerCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var openListenerCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var closeListenerCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var abortListenerCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var getListenerPropertyCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var setListenerPropertyCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var createChannelForListenerCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var acceptChannelCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class WS_CUSTOM_TYPE_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var alignment: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var readCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var writeCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var descriptionData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var isDefaultValueCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class WS_DATETIME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ticks: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var format: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class WS_DATETIME_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val minValue: WS_DATETIME get() = memberAt(0L)
    val maxValue: WS_DATETIME get() = memberAt(16L)
}

typealias WS_DATETIME_FORMAT = Int

const val WS_DATETIME_FORMAT_UTC: Int = 0

const val WS_DATETIME_FORMAT_LOCAL: Int = 1

const val WS_DATETIME_FORMAT_NONE: Int = 2

class WS_DECIMAL_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val minValue: platform.windows.DECIMAL get() = memberAt(0L)
    val maxValue: platform.windows.DECIMAL get() = memberAt(16L)
}

class WS_DEFAULT_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var valueSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class WS_DEFAULT_WINDOWS_INTEGRATED_AUTH_CREDENTIAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    val credential: WS_WINDOWS_INTEGRATED_AUTH_CREDENTIAL get() = memberAt(0L)
}

class WS_DISALLOWED_USER_AGENT_SUBSTRINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var subStringCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var subStrings: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WS_DNS_ENDPOINT_IDENTITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val identity: WS_ENDPOINT_IDENTITY get() = memberAt(0L)
    val dns: WS_STRING get() = memberAt(8L)
}

class WS_DOUBLE_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var minValue: Double
        get() = memberAt<DoubleVar>(0L).value
        set(value) {
            memberAt<DoubleVar>(0L).value = value
        }
    var maxValue: Double
        get() = memberAt<DoubleVar>(8L).value
        set(value) {
            memberAt<DoubleVar>(8L).value = value
        }
}

class WS_DURATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var negative: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var years: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var months: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var days: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var hours: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var minutes: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var seconds: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var milliseconds: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ticks: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class WS_DURATION_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val minValue: WS_DURATION get() = memberAt(0L)
    val maxValue: WS_DURATION get() = memberAt(36L)
    var comparer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class WS_ELEMENT_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var elementLocalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var elementNs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var type: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var typeDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias WS_ENCODING = Int

const val WS_ENCODING_XML_BINARY_1: Int = 0

const val WS_ENCODING_XML_BINARY_SESSION_1: Int = 1

const val WS_ENCODING_XML_MTOM_UTF8: Int = 2

const val WS_ENCODING_XML_MTOM_UTF16BE: Int = 3

const val WS_ENCODING_XML_MTOM_UTF16LE: Int = 4

const val WS_ENCODING_XML_UTF8: Int = 5

const val WS_ENCODING_XML_UTF16BE: Int = 6

const val WS_ENCODING_XML_UTF16LE: Int = 7

const val WS_ENCODING_RAW: Int = 8

class WS_ENDPOINT_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val url: WS_STRING get() = memberAt(0L)
    var headers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var extensions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var identity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class WS_ENDPOINT_ADDRESS_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var addressingVersion: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias WS_ENDPOINT_ADDRESS_EXTENSION_TYPE = Int

const val WS_ENDPOINT_ADDRESS_EXTENSION_METADATA_ADDRESS: Int = 1

class WS_ENDPOINT_IDENTITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var identityType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias WS_ENDPOINT_IDENTITY_TYPE = Int

const val WS_DNS_ENDPOINT_IDENTITY_TYPE: Int = 1

const val WS_UPN_ENDPOINT_IDENTITY_TYPE: Int = 2

const val WS_SPN_ENDPOINT_IDENTITY_TYPE: Int = 3

const val WS_RSA_ENDPOINT_IDENTITY_TYPE: Int = 4

const val WS_CERT_ENDPOINT_IDENTITY_TYPE: Int = 5

const val WS_UNKNOWN_ENDPOINT_IDENTITY_TYPE: Int = 6

class WS_ENDPOINT_POLICY_EXTENSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _out_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var assertionValue: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    val policyExtension: WS_POLICY_EXTENSION get() = memberAt(0L)
    var assertionName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var assertionNs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val out: _out_e__Struct get() = memberAt(24L)
}

class WS_ENUM_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var values: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var valueCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var maxByteCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var nameIndices: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WS_ENUM_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var value: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias WS_ENVELOPE_VERSION = Int

const val WS_ENVELOPE_VERSION_SOAP_1_1: Int = 1

const val WS_ENVELOPE_VERSION_SOAP_1_2: Int = 2

const val WS_ENVELOPE_VERSION_NONE: Int = 3

typealias WS_ERROR = Long

class WS_ERROR_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var id: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var valueSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias WS_ERROR_PROPERTY_ID = Int

const val WS_ERROR_PROPERTY_STRING_COUNT: Int = 0

const val WS_ERROR_PROPERTY_ORIGINAL_ERROR_CODE: Int = 1

const val WS_ERROR_PROPERTY_LANGID: Int = 2

typealias WS_EXCEPTION_CODE = Int

const val WS_EXCEPTION_CODE_USAGE_FAILURE: Int = -1069744128

const val WS_EXCEPTION_CODE_INTERNAL_FAILURE: Int = -1069744127

typealias WS_EXTENDED_PROTECTION_POLICY = Int

const val WS_EXTENDED_PROTECTION_POLICY_NEVER: Int = 1

const val WS_EXTENDED_PROTECTION_POLICY_WHEN_SUPPORTED: Int = 2

const val WS_EXTENDED_PROTECTION_POLICY_ALWAYS: Int = 3

typealias WS_EXTENDED_PROTECTION_SCENARIO = Int

const val WS_EXTENDED_PROTECTION_SCENARIO_BOUND_SERVER: Int = 1

const val WS_EXTENDED_PROTECTION_SCENARIO_TERMINATED_SSL: Int = 2

class WS_FAULT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var code: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var reasons: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var reasonCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val actor: WS_STRING get() = memberAt(24L)
    val node: WS_STRING get() = memberAt(40L)
    var detail: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class WS_FAULT_CODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val value: WS_XML_QNAME get() = memberAt(0L)
    var subCode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class WS_FAULT_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var envelopeVersion: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class WS_FAULT_DETAIL_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var action: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var detailElementDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias WS_FAULT_DISCLOSURE = Int

const val WS_MINIMAL_FAULT_DISCLOSURE: Int = 0

const val WS_FULL_FAULT_DISCLOSURE: Int = 1

typealias WS_FAULT_ERROR_PROPERTY_ID = Int

const val WS_FAULT_ERROR_PROPERTY_FAULT: Int = 0

const val WS_FAULT_ERROR_PROPERTY_ACTION: Int = 1

const val WS_FAULT_ERROR_PROPERTY_HEADER: Int = 2

class WS_FAULT_REASON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val text: WS_STRING get() = memberAt(0L)
    val lang: WS_STRING get() = memberAt(16L)
}

class WS_FIELD_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var mapping: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var localName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ns: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var type: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var typeDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var offset: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var options: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var defaultValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var countOffset: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var itemLocalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var itemNs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var itemRange: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

typealias WS_FIELD_MAPPING = Int

const val WS_TYPE_ATTRIBUTE_FIELD_MAPPING: Int = 0

const val WS_ATTRIBUTE_FIELD_MAPPING: Int = 1

const val WS_ELEMENT_FIELD_MAPPING: Int = 2

const val WS_REPEATING_ELEMENT_FIELD_MAPPING: Int = 3

const val WS_TEXT_FIELD_MAPPING: Int = 4

const val WS_NO_FIELD_MAPPING: Int = 5

const val WS_XML_ATTRIBUTE_FIELD_MAPPING: Int = 6

const val WS_ELEMENT_CHOICE_FIELD_MAPPING: Int = 7

const val WS_REPEATING_ELEMENT_CHOICE_FIELD_MAPPING: Int = 8

const val WS_ANY_ELEMENT_FIELD_MAPPING: Int = 9

const val WS_REPEATING_ANY_ELEMENT_FIELD_MAPPING: Int = 10

const val WS_ANY_CONTENT_FIELD_MAPPING: Int = 11

const val WS_ANY_ATTRIBUTES_FIELD_MAPPING: Int = 12

class WS_FLOAT_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var minValue: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var maxValue: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
}

class WS_GUID_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val value: GUID get() = memberAt(0L)
}

typealias WS_HEADER_TYPE = Int

const val WS_ACTION_HEADER: Int = 1

const val WS_TO_HEADER: Int = 2

const val WS_MESSAGE_ID_HEADER: Int = 3

const val WS_RELATES_TO_HEADER: Int = 4

const val WS_FROM_HEADER: Int = 5

const val WS_REPLY_TO_HEADER: Int = 6

const val WS_FAULT_TO_HEADER: Int = 7

typealias WS_HEAP = Long

class WS_HEAP_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var properties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var propertyCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class WS_HEAP_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var id: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var valueSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias WS_HEAP_PROPERTY_ID = Int

const val WS_HEAP_PROPERTY_MAX_SIZE: Int = 0

const val WS_HEAP_PROPERTY_TRIM_SIZE: Int = 1

const val WS_HEAP_PROPERTY_REQUESTED_SIZE: Int = 2

const val WS_HEAP_PROPERTY_ACTUAL_SIZE: Int = 3

class WS_HOST_NAMES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hostNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var hostNameCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class WS_HTTPS_URL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val url: WS_URL get() = memberAt(0L)
    val host: WS_STRING get() = memberAt(8L)
    var port: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    val portAsString: WS_STRING get() = memberAt(32L)
    val path: WS_STRING get() = memberAt(48L)
    val query: WS_STRING get() = memberAt(64L)
    val fragment: WS_STRING get() = memberAt(80L)
}

class WS_HTTP_BINDING_TEMPLATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
}

class WS_HTTP_HEADER_AUTH_BINDING_TEMPLATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
    val securityProperties: WS_SECURITY_PROPERTIES get() = memberAt(16L)
    val httpHeaderAuthSecurityBinding: WS_HTTP_HEADER_AUTH_SECURITY_BINDING_TEMPLATE get() = memberAt(32L)
}

class WS_HTTP_HEADER_AUTH_POLICY_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
    val securityProperties: WS_SECURITY_PROPERTIES get() = memberAt(16L)
    val httpHeaderAuthSecurityBinding: WS_HTTP_HEADER_AUTH_SECURITY_BINDING_POLICY_DESCRIPTION get() = memberAt(32L)
}

class WS_HTTP_HEADER_AUTH_SECURITY_BINDING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val binding: WS_SECURITY_BINDING get() = memberAt(0L)
    var clientCredential: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class WS_HTTP_HEADER_AUTH_SECURITY_BINDING_CONSTRAINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val bindingConstraint: WS_SECURITY_BINDING_CONSTRAINT get() = memberAt(0L)
}

class WS_HTTP_HEADER_AUTH_SECURITY_BINDING_POLICY_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val securityBindingProperties: WS_SECURITY_BINDING_PROPERTIES get() = memberAt(0L)
}

class WS_HTTP_HEADER_AUTH_SECURITY_BINDING_TEMPLATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val securityBindingProperties: WS_SECURITY_BINDING_PROPERTIES get() = memberAt(0L)
    var clientCredential: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias WS_HTTP_HEADER_AUTH_TARGET = Int

const val WS_HTTP_HEADER_AUTH_TARGET_SERVICE: Int = 1

const val WS_HTTP_HEADER_AUTH_TARGET_PROXY: Int = 2

class WS_HTTP_HEADER_MAPPING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val headerName: WS_XML_STRING get() = memberAt(0L)
    var headerMappingOptions: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class WS_HTTP_MESSAGE_MAPPING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var requestMappingOptions: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var responseMappingOptions: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var requestHeaderMappings: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var requestHeaderMappingCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var responseHeaderMappings: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var responseHeaderMappingCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class WS_HTTP_POLICY_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
}

typealias WS_HTTP_PROXY_SETTING_MODE = Int

const val WS_HTTP_PROXY_SETTING_MODE_AUTO: Int = 1

const val WS_HTTP_PROXY_SETTING_MODE_NONE: Int = 2

const val WS_HTTP_PROXY_SETTING_MODE_CUSTOM: Int = 3

class WS_HTTP_REDIRECT_CALLBACK_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var callback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var state: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WS_HTTP_SSL_BINDING_TEMPLATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
    val securityProperties: WS_SECURITY_PROPERTIES get() = memberAt(16L)
    val sslTransportSecurityBinding: WS_SSL_TRANSPORT_SECURITY_BINDING_TEMPLATE get() = memberAt(32L)
}

class WS_HTTP_SSL_HEADER_AUTH_BINDING_TEMPLATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
    val securityProperties: WS_SECURITY_PROPERTIES get() = memberAt(16L)
    val sslTransportSecurityBinding: WS_SSL_TRANSPORT_SECURITY_BINDING_TEMPLATE get() = memberAt(32L)
    val httpHeaderAuthSecurityBinding: WS_HTTP_HEADER_AUTH_SECURITY_BINDING_TEMPLATE get() = memberAt(56L)
}

class WS_HTTP_SSL_HEADER_AUTH_POLICY_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
    val securityProperties: WS_SECURITY_PROPERTIES get() = memberAt(16L)
    val sslTransportSecurityBinding: WS_SSL_TRANSPORT_SECURITY_BINDING_POLICY_DESCRIPTION get() = memberAt(32L)
    val httpHeaderAuthSecurityBinding: WS_HTTP_HEADER_AUTH_SECURITY_BINDING_POLICY_DESCRIPTION get() = memberAt(48L)
}

class WS_HTTP_SSL_KERBEROS_APREQ_BINDING_TEMPLATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
    val securityProperties: WS_SECURITY_PROPERTIES get() = memberAt(16L)
    val sslTransportSecurityBinding: WS_SSL_TRANSPORT_SECURITY_BINDING_TEMPLATE get() = memberAt(32L)
    val kerberosApreqMessageSecurityBinding: WS_KERBEROS_APREQ_MESSAGE_SECURITY_BINDING_TEMPLATE get() = memberAt(56L)
}

class WS_HTTP_SSL_KERBEROS_APREQ_POLICY_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
    val securityProperties: WS_SECURITY_PROPERTIES get() = memberAt(16L)
    val sslTransportSecurityBinding: WS_SSL_TRANSPORT_SECURITY_BINDING_POLICY_DESCRIPTION get() = memberAt(32L)
    val kerberosApreqMessageSecurityBinding: WS_KERBEROS_APREQ_MESSAGE_SECURITY_BINDING_POLICY_DESCRIPTION get() = memberAt(48L)
}

class WS_HTTP_SSL_KERBEROS_APREQ_SECURITY_CONTEXT_BINDING_TEMPLATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
    val securityProperties: WS_SECURITY_PROPERTIES get() = memberAt(16L)
    val sslTransportSecurityBinding: WS_SSL_TRANSPORT_SECURITY_BINDING_TEMPLATE get() = memberAt(32L)
    val kerberosApreqMessageSecurityBinding: WS_KERBEROS_APREQ_MESSAGE_SECURITY_BINDING_TEMPLATE get() = memberAt(56L)
    val securityContextSecurityBinding: WS_SECURITY_CONTEXT_SECURITY_BINDING_TEMPLATE get() = memberAt(80L)
}

class WS_HTTP_SSL_KERBEROS_APREQ_SECURITY_CONTEXT_POLICY_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
    val securityProperties: WS_SECURITY_PROPERTIES get() = memberAt(16L)
    val sslTransportSecurityBinding: WS_SSL_TRANSPORT_SECURITY_BINDING_POLICY_DESCRIPTION get() = memberAt(32L)
    val kerberosApreqMessageSecurityBinding: WS_KERBEROS_APREQ_MESSAGE_SECURITY_BINDING_POLICY_DESCRIPTION get() = memberAt(48L)
    val securityContextSecurityBinding: WS_SECURITY_CONTEXT_SECURITY_BINDING_POLICY_DESCRIPTION get() = memberAt(72L)
}

class WS_HTTP_SSL_POLICY_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
    val securityProperties: WS_SECURITY_PROPERTIES get() = memberAt(16L)
    val sslTransportSecurityBinding: WS_SSL_TRANSPORT_SECURITY_BINDING_POLICY_DESCRIPTION get() = memberAt(32L)
}

class WS_HTTP_SSL_USERNAME_BINDING_TEMPLATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
    val securityProperties: WS_SECURITY_PROPERTIES get() = memberAt(16L)
    val sslTransportSecurityBinding: WS_SSL_TRANSPORT_SECURITY_BINDING_TEMPLATE get() = memberAt(32L)
    val usernameMessageSecurityBinding: WS_USERNAME_MESSAGE_SECURITY_BINDING_TEMPLATE get() = memberAt(56L)
}

class WS_HTTP_SSL_USERNAME_POLICY_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
    val securityProperties: WS_SECURITY_PROPERTIES get() = memberAt(16L)
    val sslTransportSecurityBinding: WS_SSL_TRANSPORT_SECURITY_BINDING_POLICY_DESCRIPTION get() = memberAt(32L)
    val usernameMessageSecurityBinding: WS_USERNAME_MESSAGE_SECURITY_BINDING_POLICY_DESCRIPTION get() = memberAt(48L)
}

class WS_HTTP_SSL_USERNAME_SECURITY_CONTEXT_BINDING_TEMPLATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
    val securityProperties: WS_SECURITY_PROPERTIES get() = memberAt(16L)
    val sslTransportSecurityBinding: WS_SSL_TRANSPORT_SECURITY_BINDING_TEMPLATE get() = memberAt(32L)
    val usernameMessageSecurityBinding: WS_USERNAME_MESSAGE_SECURITY_BINDING_TEMPLATE get() = memberAt(56L)
    val securityContextSecurityBinding: WS_SECURITY_CONTEXT_SECURITY_BINDING_TEMPLATE get() = memberAt(96L)
}

class WS_HTTP_SSL_USERNAME_SECURITY_CONTEXT_POLICY_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
    val securityProperties: WS_SECURITY_PROPERTIES get() = memberAt(16L)
    val sslTransportSecurityBinding: WS_SSL_TRANSPORT_SECURITY_BINDING_POLICY_DESCRIPTION get() = memberAt(32L)
    val usernameMessageSecurityBinding: WS_USERNAME_MESSAGE_SECURITY_BINDING_POLICY_DESCRIPTION get() = memberAt(48L)
    val securityContextSecurityBinding: WS_SECURITY_CONTEXT_SECURITY_BINDING_POLICY_DESCRIPTION get() = memberAt(72L)
}

class WS_HTTP_URL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val url: WS_URL get() = memberAt(0L)
    val host: WS_STRING get() = memberAt(8L)
    var port: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    val portAsString: WS_STRING get() = memberAt(32L)
    val path: WS_STRING get() = memberAt(48L)
    val query: WS_STRING get() = memberAt(64L)
    val fragment: WS_STRING get() = memberAt(80L)
}

class WS_INT16_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var minValue: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    var maxValue: Short
        get() = memberAt<ShortVar>(2L).value
        set(value) {
            memberAt<ShortVar>(2L).value = value
        }
}

class WS_INT32_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var minValue: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var maxValue: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class WS_INT64_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var minValue: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var maxValue: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

class WS_INT8_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var minValue: Byte
        get() = memberAt<ByteVar>(0L).value
        set(value) {
            memberAt<ByteVar>(0L).value = value
        }
    var maxValue: Byte
        get() = memberAt<ByteVar>(1L).value
        set(value) {
            memberAt<ByteVar>(1L).value = value
        }
}

typealias WS_IP_VERSION = Int

const val WS_IP_VERSION_4: Int = 1

const val WS_IP_VERSION_6: Int = 2

const val WS_IP_VERSION_AUTO: Int = 3

class WS_ISSUED_TOKEN_MESSAGE_SECURITY_BINDING_CONSTRAINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    class _out_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var issuerAddress: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var requestSecurityTokenTemplate: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(8L).value
            set(value) {
                memberAt<COpaquePointerVar>(8L).value = value
            }
    }

    val bindingConstraint: WS_SECURITY_BINDING_CONSTRAINT get() = memberAt(0L)
    var bindingUsage: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var claimConstraints: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var claimConstraintCount: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var requestSecurityTokenPropertyConstraints: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var requestSecurityTokenPropertyConstraintCount: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    val out: _out_e__Struct get() = memberAt(64L)
}

class WS_ITEM_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var minItemCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var maxItemCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class WS_KERBEROS_APREQ_MESSAGE_SECURITY_BINDING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val binding: WS_SECURITY_BINDING get() = memberAt(0L)
    var bindingUsage: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var clientCredential: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class WS_KERBEROS_APREQ_MESSAGE_SECURITY_BINDING_CONSTRAINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val bindingConstraint: WS_SECURITY_BINDING_CONSTRAINT get() = memberAt(0L)
    var bindingUsage: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class WS_KERBEROS_APREQ_MESSAGE_SECURITY_BINDING_POLICY_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val securityBindingProperties: WS_SECURITY_BINDING_PROPERTIES get() = memberAt(0L)
    var bindingUsage: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class WS_KERBEROS_APREQ_MESSAGE_SECURITY_BINDING_TEMPLATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val securityBindingProperties: WS_SECURITY_BINDING_PROPERTIES get() = memberAt(0L)
    var clientCredential: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias WS_LISTENER = Long

class WS_LISTENER_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var properties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var propertyCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class WS_LISTENER_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var id: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var valueSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias WS_LISTENER_PROPERTY_ID = Int

const val WS_LISTENER_PROPERTY_LISTEN_BACKLOG: Int = 0

const val WS_LISTENER_PROPERTY_IP_VERSION: Int = 1

const val WS_LISTENER_PROPERTY_STATE: Int = 2

const val WS_LISTENER_PROPERTY_ASYNC_CALLBACK_MODEL: Int = 3

const val WS_LISTENER_PROPERTY_CHANNEL_TYPE: Int = 4

const val WS_LISTENER_PROPERTY_CHANNEL_BINDING: Int = 5

const val WS_LISTENER_PROPERTY_CONNECT_TIMEOUT: Int = 6

const val WS_LISTENER_PROPERTY_IS_MULTICAST: Int = 7

const val WS_LISTENER_PROPERTY_MULTICAST_INTERFACES: Int = 8

const val WS_LISTENER_PROPERTY_MULTICAST_LOOPBACK: Int = 9

const val WS_LISTENER_PROPERTY_CLOSE_TIMEOUT: Int = 10

const val WS_LISTENER_PROPERTY_TO_HEADER_MATCHING_OPTIONS: Int = 11

const val WS_LISTENER_PROPERTY_TRANSPORT_URL_MATCHING_OPTIONS: Int = 12

const val WS_LISTENER_PROPERTY_CUSTOM_LISTENER_CALLBACKS: Int = 13

const val WS_LISTENER_PROPERTY_CUSTOM_LISTENER_PARAMETERS: Int = 14

const val WS_LISTENER_PROPERTY_CUSTOM_LISTENER_INSTANCE: Int = 15

const val WS_LISTENER_PROPERTY_DISALLOWED_USER_AGENT: Int = 16

typealias WS_LISTENER_STATE = Int

const val WS_LISTENER_STATE_CREATED: Int = 0

const val WS_LISTENER_STATE_OPENING: Int = 1

const val WS_LISTENER_STATE_OPEN: Int = 2

const val WS_LISTENER_STATE_FAULTED: Int = 3

const val WS_LISTENER_STATE_CLOSING: Int = 4

const val WS_LISTENER_STATE_CLOSED: Int = 5

typealias WS_MESSAGE = Long

class WS_MESSAGE_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var action: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var bodyElementDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias WS_MESSAGE_INITIALIZATION = Int

const val WS_BLANK_MESSAGE: Int = 0

const val WS_DUPLICATE_MESSAGE: Int = 1

const val WS_REQUEST_MESSAGE: Int = 2

const val WS_REPLY_MESSAGE: Int = 3

const val WS_FAULT_MESSAGE: Int = 4

class WS_MESSAGE_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var properties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var propertyCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class WS_MESSAGE_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var id: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var valueSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias WS_MESSAGE_PROPERTY_ID = Int

const val WS_MESSAGE_PROPERTY_STATE: Int = 0

const val WS_MESSAGE_PROPERTY_HEAP: Int = 1

const val WS_MESSAGE_PROPERTY_ENVELOPE_VERSION: Int = 2

const val WS_MESSAGE_PROPERTY_ADDRESSING_VERSION: Int = 3

const val WS_MESSAGE_PROPERTY_HEADER_BUFFER: Int = 4

const val WS_MESSAGE_PROPERTY_HEADER_POSITION: Int = 5

const val WS_MESSAGE_PROPERTY_BODY_READER: Int = 6

const val WS_MESSAGE_PROPERTY_BODY_WRITER: Int = 7

const val WS_MESSAGE_PROPERTY_IS_ADDRESSED: Int = 8

const val WS_MESSAGE_PROPERTY_HEAP_PROPERTIES: Int = 9

const val WS_MESSAGE_PROPERTY_XML_READER_PROPERTIES: Int = 10

const val WS_MESSAGE_PROPERTY_XML_WRITER_PROPERTIES: Int = 11

const val WS_MESSAGE_PROPERTY_IS_FAULT: Int = 12

const val WS_MESSAGE_PROPERTY_MAX_PROCESSED_HEADERS: Int = 13

const val WS_MESSAGE_PROPERTY_USERNAME: Int = 14

const val WS_MESSAGE_PROPERTY_ENCODED_CERT: Int = 15

const val WS_MESSAGE_PROPERTY_TRANSPORT_SECURITY_WINDOWS_TOKEN: Int = 16

const val WS_MESSAGE_PROPERTY_HTTP_HEADER_AUTH_WINDOWS_TOKEN: Int = 17

const val WS_MESSAGE_PROPERTY_MESSAGE_SECURITY_WINDOWS_TOKEN: Int = 18

const val WS_MESSAGE_PROPERTY_SAML_ASSERTION: Int = 19

const val WS_MESSAGE_PROPERTY_SECURITY_CONTEXT: Int = 20

const val WS_MESSAGE_PROPERTY_PROTECTION_LEVEL: Int = 21

typealias WS_MESSAGE_SECURITY_USAGE = Int

const val WS_SUPPORTING_MESSAGE_SECURITY_USAGE: Int = 1

typealias WS_MESSAGE_STATE = Int

const val WS_MESSAGE_STATE_EMPTY: Int = 1

const val WS_MESSAGE_STATE_INITIALIZED: Int = 2

const val WS_MESSAGE_STATE_READING: Int = 3

const val WS_MESSAGE_STATE_WRITING: Int = 4

const val WS_MESSAGE_STATE_DONE: Int = 5

typealias WS_METADATA = Long

class WS_METADATA_ENDPOINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    val endpointAddress: WS_ENDPOINT_ADDRESS get() = memberAt(0L)
    var endpointPolicy: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var portName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var serviceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var serviceNs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var bindingName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var bindingNs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var portTypeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var portTypeNs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
}

class WS_METADATA_ENDPOINTS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var endpoints: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var endpointCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias WS_METADATA_EXCHANGE_TYPE = Int

const val WS_METADATA_EXCHANGE_TYPE_NONE: Int = 0

const val WS_METADATA_EXCHANGE_TYPE_MEX: Int = 1

const val WS_METADATA_EXCHANGE_TYPE_HTTP_GET: Int = 2

class WS_METADATA_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var id: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var valueSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias WS_METADATA_PROPERTY_ID = Int

const val WS_METADATA_PROPERTY_STATE: Int = 1

const val WS_METADATA_PROPERTY_HEAP_PROPERTIES: Int = 2

const val WS_METADATA_PROPERTY_POLICY_PROPERTIES: Int = 3

const val WS_METADATA_PROPERTY_HEAP_REQUESTED_SIZE: Int = 4

const val WS_METADATA_PROPERTY_MAX_DOCUMENTS: Int = 5

const val WS_METADATA_PROPERTY_HOST_NAMES: Int = 6

const val WS_METADATA_PROPERTY_VERIFY_HOST_NAMES: Int = 7

typealias WS_METADATA_STATE = Int

const val WS_METADATA_STATE_CREATED: Int = 1

const val WS_METADATA_STATE_RESOLVED: Int = 2

const val WS_METADATA_STATE_FAULTED: Int = 3

typealias WS_MOVE_TO = Int

const val WS_MOVE_TO_ROOT_ELEMENT: Int = 0

const val WS_MOVE_TO_NEXT_ELEMENT: Int = 1

const val WS_MOVE_TO_PREVIOUS_ELEMENT: Int = 2

const val WS_MOVE_TO_CHILD_ELEMENT: Int = 3

const val WS_MOVE_TO_END_ELEMENT: Int = 4

const val WS_MOVE_TO_PARENT_ELEMENT: Int = 5

const val WS_MOVE_TO_NEXT_NODE: Int = 6

const val WS_MOVE_TO_PREVIOUS_NODE: Int = 7

const val WS_MOVE_TO_FIRST_NODE: Int = 8

const val WS_MOVE_TO_BOF: Int = 9

const val WS_MOVE_TO_EOF: Int = 10

const val WS_MOVE_TO_CHILD_NODE: Int = 11

class WS_NAMEDPIPE_SSPI_TRANSPORT_SECURITY_BINDING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val binding: WS_SECURITY_BINDING get() = memberAt(0L)
    var clientCredential: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class WS_NCRYPT_ASYMMETRIC_SECURITY_KEY_HANDLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val keyHandle: WS_SECURITY_KEY_HANDLE get() = memberAt(0L)
    var asymmetricKey: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class WS_NETPIPE_URL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val url: WS_URL get() = memberAt(0L)
    val host: WS_STRING get() = memberAt(8L)
    var port: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    val portAsString: WS_STRING get() = memberAt(32L)
    val path: WS_STRING get() = memberAt(48L)
    val query: WS_STRING get() = memberAt(64L)
    val fragment: WS_STRING get() = memberAt(80L)
}

class WS_NETTCP_URL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val url: WS_URL get() = memberAt(0L)
    val host: WS_STRING get() = memberAt(8L)
    var port: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    val portAsString: WS_STRING get() = memberAt(32L)
    val path: WS_STRING get() = memberAt(48L)
    val query: WS_STRING get() = memberAt(64L)
    val fragment: WS_STRING get() = memberAt(80L)
}

class WS_OPAQUE_WINDOWS_INTEGRATED_AUTH_CREDENTIAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val credential: WS_WINDOWS_INTEGRATED_AUTH_CREDENTIAL get() = memberAt(0L)
    var opaqueAuthIdentity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias WS_OPERATION_CONTEXT = Long

typealias WS_OPERATION_CONTEXT_PROPERTY_ID = Int

const val WS_OPERATION_CONTEXT_PROPERTY_CHANNEL: Int = 0

const val WS_OPERATION_CONTEXT_PROPERTY_CONTRACT_DESCRIPTION: Int = 1

const val WS_OPERATION_CONTEXT_PROPERTY_HOST_USER_STATE: Int = 2

const val WS_OPERATION_CONTEXT_PROPERTY_CHANNEL_USER_STATE: Int = 3

const val WS_OPERATION_CONTEXT_PROPERTY_INPUT_MESSAGE: Int = 4

const val WS_OPERATION_CONTEXT_PROPERTY_OUTPUT_MESSAGE: Int = 5

const val WS_OPERATION_CONTEXT_PROPERTY_HEAP: Int = 6

const val WS_OPERATION_CONTEXT_PROPERTY_LISTENER: Int = 7

const val WS_OPERATION_CONTEXT_PROPERTY_ENDPOINT_ADDRESS: Int = 8

class WS_OPERATION_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var versionInfo: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var inputMessageDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var outputMessageDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var inputMessageOptions: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var outputMessageOptions: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var parameterCount: UShort
        get() = memberAt<UShortVar>(32L).value
        set(value) {
            memberAt<UShortVar>(32L).value = value
        }
    var parameterDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var stubCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var style: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
}

typealias WS_OPERATION_STYLE = Int

const val WS_NON_RPC_LITERAL_OPERATION: Int = 0

const val WS_RPC_LITERAL_OPERATION: Int = 1

class WS_PARAMETER_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var parameterType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var inputMessageIndex: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var outputMessageIndex: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

typealias WS_PARAMETER_TYPE = Int

const val WS_PARAMETER_TYPE_NORMAL: Int = 0

const val WS_PARAMETER_TYPE_ARRAY: Int = 1

const val WS_PARAMETER_TYPE_ARRAY_COUNT: Int = 2

const val WS_PARAMETER_TYPE_MESSAGES: Int = 3

typealias WS_POLICY = Long

class WS_POLICY_CONSTRAINTS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var channelBinding: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var channelPropertyConstraints: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var channelPropertyConstraintCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var securityConstraints: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var policyExtensions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var policyExtensionCount: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class WS_POLICY_EXTENSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias WS_POLICY_EXTENSION_TYPE = Int

const val WS_ENDPOINT_POLICY_EXTENSION_TYPE: Int = 1

class WS_POLICY_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var properties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var propertyCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class WS_POLICY_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var id: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var valueSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias WS_POLICY_PROPERTY_ID = Int

const val WS_POLICY_PROPERTY_STATE: Int = 1

const val WS_POLICY_PROPERTY_MAX_ALTERNATIVES: Int = 2

const val WS_POLICY_PROPERTY_MAX_DEPTH: Int = 3

const val WS_POLICY_PROPERTY_MAX_EXTENSIONS: Int = 4

typealias WS_POLICY_STATE = Int

const val WS_POLICY_STATE_CREATED: Int = 1

const val WS_POLICY_STATE_FAULTED: Int = 2

typealias WS_PROTECTION_LEVEL = Int

const val WS_PROTECTION_LEVEL_NONE: Int = 1

const val WS_PROTECTION_LEVEL_SIGN: Int = 2

const val WS_PROTECTION_LEVEL_SIGN_AND_ENCRYPT: Int = 3

class WS_PROXY_MESSAGE_CALLBACK_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var callback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var state: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WS_PROXY_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var id: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var valueSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias WS_PROXY_PROPERTY_ID = Int

const val WS_PROXY_PROPERTY_CALL_TIMEOUT: Int = 0

const val WS_PROXY_PROPERTY_MESSAGE_PROPERTIES: Int = 1

const val WS_PROXY_PROPERTY_MAX_CALL_POOL_SIZE: Int = 2

const val WS_PROXY_PROPERTY_STATE: Int = 3

const val WS_PROXY_PROPERTY_MAX_PENDING_CALLS: Int = 4

const val WS_PROXY_PROPERTY_MAX_CLOSE_TIMEOUT: Int = 5

const val WS_PROXY_FAULT_LANG_ID: Int = 6

class WS_RAW_SYMMETRIC_SECURITY_KEY_HANDLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val keyHandle: WS_SECURITY_KEY_HANDLE get() = memberAt(0L)
    val rawKeyBytes: WS_BYTES get() = memberAt(8L)
}

typealias WS_READ_OPTION = Int

const val WS_READ_REQUIRED_VALUE: Int = 1

const val WS_READ_REQUIRED_POINTER: Int = 2

const val WS_READ_OPTIONAL_POINTER: Int = 3

const val WS_READ_NILLABLE_POINTER: Int = 4

const val WS_READ_NILLABLE_VALUE: Int = 5

typealias WS_RECEIVE_OPTION = Int

const val WS_RECEIVE_REQUIRED_MESSAGE: Int = 1

const val WS_RECEIVE_OPTIONAL_MESSAGE: Int = 2

typealias WS_REPEATING_HEADER_OPTION = Int

const val WS_REPEATING_HEADER: Int = 1

const val WS_SINGLETON_HEADER: Int = 2

typealias WS_REQUEST_SECURITY_TOKEN_ACTION = Int

const val WS_REQUEST_SECURITY_TOKEN_ACTION_ISSUE: Int = 1

const val WS_REQUEST_SECURITY_TOKEN_ACTION_NEW_CONTEXT: Int = 2

const val WS_REQUEST_SECURITY_TOKEN_ACTION_RENEW_CONTEXT: Int = 3

class WS_REQUEST_SECURITY_TOKEN_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var id: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var valueSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class WS_REQUEST_SECURITY_TOKEN_PROPERTY_CONSTRAINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _out_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        val requestSecurityTokenProperty: WS_REQUEST_SECURITY_TOKEN_PROPERTY get() = memberAt(0L)
    }

    var id: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var allowedValues: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var allowedValuesSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val out: _out_e__Struct get() = memberAt(24L)
}

typealias WS_REQUEST_SECURITY_TOKEN_PROPERTY_ID = Int

const val WS_REQUEST_SECURITY_TOKEN_PROPERTY_APPLIES_TO: Int = 1

const val WS_REQUEST_SECURITY_TOKEN_PROPERTY_TRUST_VERSION: Int = 2

const val WS_REQUEST_SECURITY_TOKEN_PROPERTY_SECURE_CONVERSATION_VERSION: Int = 3

const val WS_REQUEST_SECURITY_TOKEN_PROPERTY_ISSUED_TOKEN_TYPE: Int = 4

const val WS_REQUEST_SECURITY_TOKEN_PROPERTY_REQUEST_ACTION: Int = 5

const val WS_REQUEST_SECURITY_TOKEN_PROPERTY_EXISTING_TOKEN: Int = 6

const val WS_REQUEST_SECURITY_TOKEN_PROPERTY_ISSUED_TOKEN_KEY_TYPE: Int = 7

const val WS_REQUEST_SECURITY_TOKEN_PROPERTY_ISSUED_TOKEN_KEY_SIZE: Int = 8

const val WS_REQUEST_SECURITY_TOKEN_PROPERTY_ISSUED_TOKEN_KEY_ENTROPY: Int = 9

const val WS_REQUEST_SECURITY_TOKEN_PROPERTY_LOCAL_REQUEST_PARAMETERS: Int = 10

const val WS_REQUEST_SECURITY_TOKEN_PROPERTY_SERVICE_REQUEST_PARAMETERS: Int = 11

const val WS_REQUEST_SECURITY_TOKEN_PROPERTY_MESSAGE_PROPERTIES: Int = 12

const val WS_REQUEST_SECURITY_TOKEN_PROPERTY_BEARER_KEY_TYPE_VERSION: Int = 13

class WS_RSA_ENDPOINT_IDENTITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val identity: WS_ENDPOINT_IDENTITY get() = memberAt(0L)
    val modulus: WS_BYTES get() = memberAt(8L)
    val exponent: WS_BYTES get() = memberAt(24L)
}

class WS_SAML_AUTHENTICATOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var authenticatorType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias WS_SAML_AUTHENTICATOR_TYPE = Int

const val WS_CERT_SIGNED_SAML_AUTHENTICATOR_TYPE: Int = 1

class WS_SAML_MESSAGE_SECURITY_BINDING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val binding: WS_SECURITY_BINDING get() = memberAt(0L)
    var bindingUsage: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var authenticator: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias WS_SECURE_CONVERSATION_VERSION = Int

const val WS_SECURE_CONVERSATION_VERSION_FEBRUARY_2005: Int = 1

const val WS_SECURE_CONVERSATION_VERSION_1_3: Int = 2

typealias WS_SECURE_PROTOCOL = Int

const val WS_SECURE_PROTOCOL_SSL2: Int = 1

const val WS_SECURE_PROTOCOL_SSL3: Int = 2

const val WS_SECURE_PROTOCOL_TLS1_0: Int = 4

const val WS_SECURE_PROTOCOL_TLS1_1: Int = 8

const val WS_SECURE_PROTOCOL_TLS1_2: Int = 16

typealias WS_SECURITY_ALGORITHM_ID = Int

const val WS_SECURITY_ALGORITHM_DEFAULT: Int = 0

const val WS_SECURITY_ALGORITHM_CANONICALIZATION_EXCLUSIVE: Int = 1

const val WS_SECURITY_ALGORITHM_CANONICALIZATION_EXCLUSIVE_WITH_COMMENTS: Int = 2

const val WS_SECURITY_ALGORITHM_DIGEST_SHA1: Int = 3

const val WS_SECURITY_ALGORITHM_DIGEST_SHA_256: Int = 4

const val WS_SECURITY_ALGORITHM_DIGEST_SHA_384: Int = 5

const val WS_SECURITY_ALGORITHM_DIGEST_SHA_512: Int = 6

const val WS_SECURITY_ALGORITHM_SYMMETRIC_SIGNATURE_HMAC_SHA1: Int = 7

const val WS_SECURITY_ALGORITHM_SYMMETRIC_SIGNATURE_HMAC_SHA_256: Int = 8

const val WS_SECURITY_ALGORITHM_SYMMETRIC_SIGNATURE_HMAC_SHA_384: Int = 9

const val WS_SECURITY_ALGORITHM_SYMMETRIC_SIGNATURE_HMAC_SHA_512: Int = 10

const val WS_SECURITY_ALGORITHM_ASYMMETRIC_SIGNATURE_RSA_SHA1: Int = 11

const val WS_SECURITY_ALGORITHM_ASYMMETRIC_SIGNATURE_DSA_SHA1: Int = 12

const val WS_SECURITY_ALGORITHM_ASYMMETRIC_SIGNATURE_RSA_SHA_256: Int = 13

const val WS_SECURITY_ALGORITHM_ASYMMETRIC_SIGNATURE_RSA_SHA_384: Int = 14

const val WS_SECURITY_ALGORITHM_ASYMMETRIC_SIGNATURE_RSA_SHA_512: Int = 15

const val WS_SECURITY_ALGORITHM_ASYMMETRIC_KEYWRAP_RSA_1_5: Int = 16

const val WS_SECURITY_ALGORITHM_ASYMMETRIC_KEYWRAP_RSA_OAEP: Int = 17

const val WS_SECURITY_ALGORITHM_KEY_DERIVATION_P_SHA1: Int = 18

class WS_SECURITY_ALGORITHM_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var id: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var valueSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias WS_SECURITY_ALGORITHM_PROPERTY_ID = Int

class WS_SECURITY_ALGORITHM_SUITE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var canonicalizationAlgorithm: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var digestAlgorithm: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var symmetricSignatureAlgorithm: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var asymmetricSignatureAlgorithm: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var encryptionAlgorithm: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var keyDerivationAlgorithm: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var symmetricKeyWrapAlgorithm: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var asymmetricKeyWrapAlgorithm: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var minSymmetricKeyLength: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var maxSymmetricKeyLength: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var minAsymmetricKeyLength: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var maxAsymmetricKeyLength: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var properties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var propertyCount: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
}

typealias WS_SECURITY_ALGORITHM_SUITE_NAME = Int

const val WS_SECURITY_ALGORITHM_SUITE_NAME_BASIC256: Int = 1

const val WS_SECURITY_ALGORITHM_SUITE_NAME_BASIC192: Int = 2

const val WS_SECURITY_ALGORITHM_SUITE_NAME_BASIC128: Int = 3

const val WS_SECURITY_ALGORITHM_SUITE_NAME_BASIC256_RSA15: Int = 4

const val WS_SECURITY_ALGORITHM_SUITE_NAME_BASIC192_RSA15: Int = 5

const val WS_SECURITY_ALGORITHM_SUITE_NAME_BASIC128_RSA15: Int = 6

const val WS_SECURITY_ALGORITHM_SUITE_NAME_BASIC256_SHA256: Int = 7

const val WS_SECURITY_ALGORITHM_SUITE_NAME_BASIC192_SHA256: Int = 8

const val WS_SECURITY_ALGORITHM_SUITE_NAME_BASIC128_SHA256: Int = 9

const val WS_SECURITY_ALGORITHM_SUITE_NAME_BASIC256_SHA256_RSA15: Int = 10

const val WS_SECURITY_ALGORITHM_SUITE_NAME_BASIC192_SHA256_RSA15: Int = 11

const val WS_SECURITY_ALGORITHM_SUITE_NAME_BASIC128_SHA256_RSA15: Int = 12

typealias WS_SECURITY_BEARER_KEY_TYPE_VERSION = Int

const val WS_SECURITY_BEARER_KEY_TYPE_VERSION_1_3_ORIGINAL_SPECIFICATION: Int = 1

const val WS_SECURITY_BEARER_KEY_TYPE_VERSION_1_3_ORIGINAL_SCHEMA: Int = 2

const val WS_SECURITY_BEARER_KEY_TYPE_VERSION_1_3_ERRATA_01: Int = 3

class WS_SECURITY_BINDING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var bindingType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var properties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var propertyCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class WS_SECURITY_BINDING_CONSTRAINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var propertyConstraints: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var propertyConstraintCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias WS_SECURITY_BINDING_CONSTRAINT_TYPE = Int

const val WS_SSL_TRANSPORT_SECURITY_BINDING_CONSTRAINT_TYPE: Int = 1

const val WS_TCP_SSPI_TRANSPORT_SECURITY_BINDING_CONSTRAINT_TYPE: Int = 2

const val WS_HTTP_HEADER_AUTH_SECURITY_BINDING_CONSTRAINT_TYPE: Int = 3

const val WS_USERNAME_MESSAGE_SECURITY_BINDING_CONSTRAINT_TYPE: Int = 4

const val WS_KERBEROS_APREQ_MESSAGE_SECURITY_BINDING_CONSTRAINT_TYPE: Int = 5

const val WS_ISSUED_TOKEN_MESSAGE_SECURITY_BINDING_CONSTRAINT_TYPE: Int = 6

const val WS_CERT_MESSAGE_SECURITY_BINDING_CONSTRAINT_TYPE: Int = 7

const val WS_SECURITY_CONTEXT_MESSAGE_SECURITY_BINDING_CONSTRAINT_TYPE: Int = 8

class WS_SECURITY_BINDING_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var properties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var propertyCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class WS_SECURITY_BINDING_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var id: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var valueSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class WS_SECURITY_BINDING_PROPERTY_CONSTRAINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _out_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        val securityBindingProperty: WS_SECURITY_BINDING_PROPERTY get() = memberAt(0L)
    }

    var id: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var allowedValues: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var allowedValuesSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val out: _out_e__Struct get() = memberAt(24L)
}

typealias WS_SECURITY_BINDING_PROPERTY_ID = Int

const val WS_SECURITY_BINDING_PROPERTY_REQUIRE_SSL_CLIENT_CERT: Int = 1

const val WS_SECURITY_BINDING_PROPERTY_WINDOWS_INTEGRATED_AUTH_PACKAGE: Int = 2

const val WS_SECURITY_BINDING_PROPERTY_REQUIRE_SERVER_AUTH: Int = 3

const val WS_SECURITY_BINDING_PROPERTY_ALLOW_ANONYMOUS_CLIENTS: Int = 4

const val WS_SECURITY_BINDING_PROPERTY_ALLOWED_IMPERSONATION_LEVEL: Int = 5

const val WS_SECURITY_BINDING_PROPERTY_HTTP_HEADER_AUTH_SCHEME: Int = 6

const val WS_SECURITY_BINDING_PROPERTY_HTTP_HEADER_AUTH_TARGET: Int = 7

const val WS_SECURITY_BINDING_PROPERTY_HTTP_HEADER_AUTH_BASIC_REALM: Int = 8

const val WS_SECURITY_BINDING_PROPERTY_HTTP_HEADER_AUTH_DIGEST_REALM: Int = 9

const val WS_SECURITY_BINDING_PROPERTY_HTTP_HEADER_AUTH_DIGEST_DOMAIN: Int = 10

const val WS_SECURITY_BINDING_PROPERTY_SECURITY_CONTEXT_KEY_SIZE: Int = 11

const val WS_SECURITY_BINDING_PROPERTY_SECURITY_CONTEXT_KEY_ENTROPY_MODE: Int = 12

const val WS_SECURITY_BINDING_PROPERTY_MESSAGE_PROPERTIES: Int = 13

const val WS_SECURITY_BINDING_PROPERTY_SECURITY_CONTEXT_MAX_PENDING_CONTEXTS: Int = 14

const val WS_SECURITY_BINDING_PROPERTY_SECURITY_CONTEXT_MAX_ACTIVE_CONTEXTS: Int = 15

const val WS_SECURITY_BINDING_PROPERTY_SECURE_CONVERSATION_VERSION: Int = 16

const val WS_SECURITY_BINDING_PROPERTY_SECURITY_CONTEXT_SUPPORT_RENEW: Int = 17

const val WS_SECURITY_BINDING_PROPERTY_SECURITY_CONTEXT_RENEWAL_INTERVAL: Int = 18

const val WS_SECURITY_BINDING_PROPERTY_SECURITY_CONTEXT_ROLLOVER_INTERVAL: Int = 19

const val WS_SECURITY_BINDING_PROPERTY_CERT_FAILURES_TO_IGNORE: Int = 20

const val WS_SECURITY_BINDING_PROPERTY_DISABLE_CERT_REVOCATION_CHECK: Int = 21

const val WS_SECURITY_BINDING_PROPERTY_DISALLOWED_SECURE_PROTOCOLS: Int = 22

const val WS_SECURITY_BINDING_PROPERTY_CERTIFICATE_VALIDATION_CALLBACK_CONTEXT: Int = 23

typealias WS_SECURITY_BINDING_TYPE = Int

const val WS_SSL_TRANSPORT_SECURITY_BINDING_TYPE: Int = 1

const val WS_TCP_SSPI_TRANSPORT_SECURITY_BINDING_TYPE: Int = 2

const val WS_HTTP_HEADER_AUTH_SECURITY_BINDING_TYPE: Int = 3

const val WS_USERNAME_MESSAGE_SECURITY_BINDING_TYPE: Int = 4

const val WS_KERBEROS_APREQ_MESSAGE_SECURITY_BINDING_TYPE: Int = 5

const val WS_XML_TOKEN_MESSAGE_SECURITY_BINDING_TYPE: Int = 6

const val WS_SAML_MESSAGE_SECURITY_BINDING_TYPE: Int = 7

const val WS_SECURITY_CONTEXT_MESSAGE_SECURITY_BINDING_TYPE: Int = 8

const val WS_NAMEDPIPE_SSPI_TRANSPORT_SECURITY_BINDING_TYPE: Int = 9

class WS_SECURITY_CONSTRAINTS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var securityPropertyConstraints: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var securityPropertyConstraintCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var securityBindingConstraints: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var securityBindingConstraintCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias WS_SECURITY_CONTEXT = Long

class WS_SECURITY_CONTEXT_MESSAGE_SECURITY_BINDING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val binding: WS_SECURITY_BINDING get() = memberAt(0L)
    var bindingUsage: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var bootstrapSecurityDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class WS_SECURITY_CONTEXT_MESSAGE_SECURITY_BINDING_CONSTRAINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val bindingConstraint: WS_SECURITY_BINDING_CONSTRAINT get() = memberAt(0L)
    var bindingUsage: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var bootstrapSecurityConstraint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class WS_SECURITY_CONTEXT_MESSAGE_SECURITY_BINDING_POLICY_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val securityBindingProperties: WS_SECURITY_BINDING_PROPERTIES get() = memberAt(0L)
    var bindingUsage: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class WS_SECURITY_CONTEXT_MESSAGE_SECURITY_BINDING_TEMPLATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val securityBindingProperties: WS_SECURITY_BINDING_PROPERTIES get() = memberAt(0L)
}

class WS_SECURITY_CONTEXT_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var id: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var valueSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias WS_SECURITY_CONTEXT_PROPERTY_ID = Int

const val WS_SECURITY_CONTEXT_PROPERTY_IDENTIFIER: Int = 1

const val WS_SECURITY_CONTEXT_PROPERTY_USERNAME: Int = 2

const val WS_SECURITY_CONTEXT_PROPERTY_MESSAGE_SECURITY_WINDOWS_TOKEN: Int = 3

const val WS_SECURITY_CONTEXT_PROPERTY_SAML_ASSERTION: Int = 4

class WS_SECURITY_CONTEXT_SECURITY_BINDING_POLICY_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val securityContextMessageSecurityBinding: WS_SECURITY_CONTEXT_MESSAGE_SECURITY_BINDING_POLICY_DESCRIPTION get() = memberAt(0L)
    val securityProperties: WS_SECURITY_PROPERTIES get() = memberAt(24L)
}

class WS_SECURITY_CONTEXT_SECURITY_BINDING_TEMPLATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val securityContextMessageSecurityBinding: WS_SECURITY_CONTEXT_MESSAGE_SECURITY_BINDING_TEMPLATE get() = memberAt(0L)
    val securityProperties: WS_SECURITY_PROPERTIES get() = memberAt(16L)
}

class WS_SECURITY_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var securityBindings: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var securityBindingCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var properties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var propertyCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias WS_SECURITY_HEADER_LAYOUT = Int

const val WS_SECURITY_HEADER_LAYOUT_STRICT: Int = 1

const val WS_SECURITY_HEADER_LAYOUT_LAX: Int = 2

const val WS_SECURITY_HEADER_LAYOUT_LAX_WITH_TIMESTAMP_FIRST: Int = 3

const val WS_SECURITY_HEADER_LAYOUT_LAX_WITH_TIMESTAMP_LAST: Int = 4

typealias WS_SECURITY_HEADER_VERSION = Int

const val WS_SECURITY_HEADER_VERSION_1_0: Int = 1

const val WS_SECURITY_HEADER_VERSION_1_1: Int = 2

typealias WS_SECURITY_KEY_ENTROPY_MODE = Int

const val WS_SECURITY_KEY_ENTROPY_MODE_CLIENT_ONLY: Int = 1

const val WS_SECURITY_KEY_ENTROPY_MODE_SERVER_ONLY: Int = 2

const val WS_SECURITY_KEY_ENTROPY_MODE_COMBINED: Int = 3

class WS_SECURITY_KEY_HANDLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var keyHandleType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias WS_SECURITY_KEY_HANDLE_TYPE = Int

const val WS_RAW_SYMMETRIC_SECURITY_KEY_HANDLE_TYPE: Int = 1

const val WS_NCRYPT_ASYMMETRIC_SECURITY_KEY_HANDLE_TYPE: Int = 2

const val WS_CAPI_ASYMMETRIC_SECURITY_KEY_HANDLE_TYPE: Int = 3

typealias WS_SECURITY_KEY_TYPE = Int

const val WS_SECURITY_KEY_TYPE_NONE: Int = 1

const val WS_SECURITY_KEY_TYPE_SYMMETRIC: Int = 2

const val WS_SECURITY_KEY_TYPE_ASYMMETRIC: Int = 3

class WS_SECURITY_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var properties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var propertyCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class WS_SECURITY_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var id: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var valueSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class WS_SECURITY_PROPERTY_CONSTRAINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _out_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        val securityProperty: WS_SECURITY_PROPERTY get() = memberAt(0L)
    }

    var id: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var allowedValues: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var allowedValuesSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val out: _out_e__Struct get() = memberAt(24L)
}

typealias WS_SECURITY_PROPERTY_ID = Int

const val WS_SECURITY_PROPERTY_TRANSPORT_PROTECTION_LEVEL: Int = 1

const val WS_SECURITY_PROPERTY_ALGORITHM_SUITE: Int = 2

const val WS_SECURITY_PROPERTY_ALGORITHM_SUITE_NAME: Int = 3

const val WS_SECURITY_PROPERTY_MAX_ALLOWED_LATENCY: Int = 4

const val WS_SECURITY_PROPERTY_TIMESTAMP_VALIDITY_DURATION: Int = 5

const val WS_SECURITY_PROPERTY_MAX_ALLOWED_CLOCK_SKEW: Int = 6

const val WS_SECURITY_PROPERTY_TIMESTAMP_USAGE: Int = 7

const val WS_SECURITY_PROPERTY_SECURITY_HEADER_LAYOUT: Int = 8

const val WS_SECURITY_PROPERTY_SECURITY_HEADER_VERSION: Int = 9

const val WS_SECURITY_PROPERTY_EXTENDED_PROTECTION_POLICY: Int = 10

const val WS_SECURITY_PROPERTY_EXTENDED_PROTECTION_SCENARIO: Int = 11

const val WS_SECURITY_PROPERTY_SERVICE_IDENTITIES: Int = 12

typealias WS_SECURITY_TIMESTAMP_USAGE = Int

const val WS_SECURITY_TIMESTAMP_USAGE_ALWAYS: Int = 1

const val WS_SECURITY_TIMESTAMP_USAGE_NEVER: Int = 2

const val WS_SECURITY_TIMESTAMP_USAGE_REQUESTS_ONLY: Int = 3

typealias WS_SECURITY_TOKEN = Long

typealias WS_SECURITY_TOKEN_PROPERTY_ID = Int

const val WS_SECURITY_TOKEN_PROPERTY_KEY_TYPE: Int = 1

const val WS_SECURITY_TOKEN_PROPERTY_VALID_FROM_TIME: Int = 2

const val WS_SECURITY_TOKEN_PROPERTY_VALID_TILL_TIME: Int = 3

const val WS_SECURITY_TOKEN_PROPERTY_SERIALIZED_XML: Int = 4

const val WS_SECURITY_TOKEN_PROPERTY_ATTACHED_REFERENCE_XML: Int = 5

const val WS_SECURITY_TOKEN_PROPERTY_UNATTACHED_REFERENCE_XML: Int = 6

const val WS_SECURITY_TOKEN_PROPERTY_SYMMETRIC_KEY: Int = 7

typealias WS_SECURITY_TOKEN_REFERENCE_MODE = Int

const val WS_SECURITY_TOKEN_REFERENCE_MODE_LOCAL_ID: Int = 1

const val WS_SECURITY_TOKEN_REFERENCE_MODE_XML_BUFFER: Int = 2

const val WS_SECURITY_TOKEN_REFERENCE_MODE_CERT_THUMBPRINT: Int = 3

const val WS_SECURITY_TOKEN_REFERENCE_MODE_SECURITY_CONTEXT_ID: Int = 4

const val WS_SECURITY_TOKEN_REFERENCE_MODE_SAML_ASSERTION_ID: Int = 5

typealias WS_SERVICE_CANCEL_REASON = Int

const val WS_SERVICE_HOST_ABORT: Int = 0

const val WS_SERVICE_CHANNEL_FAULTED: Int = 1

class WS_SERVICE_CONTRACT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var contractDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var defaultMessageHandlerCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var methodTable: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WS_SERVICE_ENDPOINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    val address: WS_ENDPOINT_ADDRESS get() = memberAt(0L)
    var channelBinding: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var channelType: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var securityDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var contract: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var authorizationCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var properties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var propertyCount: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(88L)
}

class WS_SERVICE_ENDPOINT_METADATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var portName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var bindingName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var bindingNs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WS_SERVICE_ENDPOINT_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var id: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var valueSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias WS_SERVICE_ENDPOINT_PROPERTY_ID = Int

const val WS_SERVICE_ENDPOINT_PROPERTY_ACCEPT_CHANNEL_CALLBACK: Int = 0

const val WS_SERVICE_ENDPOINT_PROPERTY_CLOSE_CHANNEL_CALLBACK: Int = 1

const val WS_SERVICE_ENDPOINT_PROPERTY_MAX_ACCEPTING_CHANNELS: Int = 2

const val WS_SERVICE_ENDPOINT_PROPERTY_MAX_CONCURRENCY: Int = 3

const val WS_SERVICE_ENDPOINT_PROPERTY_BODY_HEAP_MAX_SIZE: Int = 4

const val WS_SERVICE_ENDPOINT_PROPERTY_BODY_HEAP_TRIM_SIZE: Int = 5

const val WS_SERVICE_ENDPOINT_PROPERTY_MESSAGE_PROPERTIES: Int = 6

const val WS_SERVICE_ENDPOINT_PROPERTY_MAX_CALL_POOL_SIZE: Int = 7

const val WS_SERVICE_ENDPOINT_PROPERTY_MAX_CHANNEL_POOL_SIZE: Int = 8

const val WS_SERVICE_ENDPOINT_PROPERTY_LISTENER_PROPERTIES: Int = 9

const val WS_SERVICE_ENDPOINT_PROPERTY_CHECK_MUST_UNDERSTAND: Int = 10

const val WS_SERVICE_ENDPOINT_PROPERTY_METADATA_EXCHANGE_TYPE: Int = 11

const val WS_SERVICE_ENDPOINT_PROPERTY_METADATA: Int = 12

const val WS_SERVICE_ENDPOINT_PROPERTY_METADATA_EXCHANGE_URL_SUFFIX: Int = 13

const val WS_SERVICE_ENDPOINT_PROPERTY_MAX_CHANNELS: Int = 14

const val WS_SERVICE_ENDPOINT_PROPERTY_MAX_CHANNELS_PER_IP: Int = 15

typealias WS_SERVICE_HOST = Long

typealias WS_SERVICE_HOST_STATE = Int

const val WS_SERVICE_HOST_STATE_CREATED: Int = 0

const val WS_SERVICE_HOST_STATE_OPENING: Int = 1

const val WS_SERVICE_HOST_STATE_OPEN: Int = 2

const val WS_SERVICE_HOST_STATE_CLOSING: Int = 3

const val WS_SERVICE_HOST_STATE_CLOSED: Int = 4

const val WS_SERVICE_HOST_STATE_FAULTED: Int = 5

class WS_SERVICE_METADATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var documentCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var documents: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var serviceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var serviceNs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class WS_SERVICE_METADATA_DOCUMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var content: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WS_SERVICE_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var id: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var valueSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class WS_SERVICE_PROPERTY_ACCEPT_CALLBACK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var callback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class WS_SERVICE_PROPERTY_CLOSE_CALLBACK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var callback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

typealias WS_SERVICE_PROPERTY_ID = Int

const val WS_SERVICE_PROPERTY_HOST_USER_STATE: Int = 0

const val WS_SERVICE_PROPERTY_FAULT_DISCLOSURE: Int = 1

const val WS_SERVICE_PROPERTY_FAULT_LANGID: Int = 2

const val WS_SERVICE_PROPERTY_HOST_STATE: Int = 3

const val WS_SERVICE_PROPERTY_METADATA: Int = 4

const val WS_SERVICE_PROPERTY_CLOSE_TIMEOUT: Int = 5

typealias WS_SERVICE_PROXY = Long

typealias WS_SERVICE_PROXY_STATE = Int

const val WS_SERVICE_PROXY_STATE_CREATED: Int = 0

const val WS_SERVICE_PROXY_STATE_OPENING: Int = 1

const val WS_SERVICE_PROXY_STATE_OPEN: Int = 2

const val WS_SERVICE_PROXY_STATE_CLOSING: Int = 3

const val WS_SERVICE_PROXY_STATE_CLOSED: Int = 4

const val WS_SERVICE_PROXY_STATE_FAULTED: Int = 5

class WS_SERVICE_SECURITY_IDENTITIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var serviceIdentities: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var serviceIdentityCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class WS_SOAPUDP_URL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val url: WS_URL get() = memberAt(0L)
    val host: WS_STRING get() = memberAt(8L)
    var port: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    val portAsString: WS_STRING get() = memberAt(32L)
    val path: WS_STRING get() = memberAt(48L)
    val query: WS_STRING get() = memberAt(64L)
    val fragment: WS_STRING get() = memberAt(80L)
}

class WS_SPN_ENDPOINT_IDENTITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val identity: WS_ENDPOINT_IDENTITY get() = memberAt(0L)
    val spn: WS_STRING get() = memberAt(8L)
}

class WS_SSL_TRANSPORT_SECURITY_BINDING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val binding: WS_SECURITY_BINDING get() = memberAt(0L)
    var localCertCredential: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class WS_SSL_TRANSPORT_SECURITY_BINDING_CONSTRAINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _out_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var clientCertCredentialRequired: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
    }

    val bindingConstraint: WS_SECURITY_BINDING_CONSTRAINT get() = memberAt(0L)
    val out: _out_e__Struct get() = memberAt(24L)
}

class WS_SSL_TRANSPORT_SECURITY_BINDING_POLICY_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val securityBindingProperties: WS_SECURITY_BINDING_PROPERTIES get() = memberAt(0L)
}

class WS_SSL_TRANSPORT_SECURITY_BINDING_TEMPLATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val securityBindingProperties: WS_SECURITY_BINDING_PROPERTIES get() = memberAt(0L)
    var localCertCredential: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WS_SSPI_TRANSPORT_SECURITY_BINDING_POLICY_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val securityBindingProperties: WS_SECURITY_BINDING_PROPERTIES get() = memberAt(0L)
}

class WS_STRING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var chars: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WS_STRING_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var minCharCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var maxCharCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class WS_STRING_USERNAME_CREDENTIAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val credential: WS_USERNAME_CREDENTIAL get() = memberAt(0L)
    val username: WS_STRING get() = memberAt(8L)
    val password: WS_STRING get() = memberAt(24L)
}

class WS_STRING_WINDOWS_INTEGRATED_AUTH_CREDENTIAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val credential: WS_WINDOWS_INTEGRATED_AUTH_CREDENTIAL get() = memberAt(0L)
    val username: WS_STRING get() = memberAt(8L)
    val password: WS_STRING get() = memberAt(24L)
    val domain: WS_STRING get() = memberAt(40L)
}

class WS_STRUCT_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var alignment: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fields: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var fieldCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var typeLocalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var typeNs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var parentType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var subTypes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var subTypeCount: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var structOptions: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
}

class WS_SUBJECT_NAME_CERT_CREDENTIAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val credential: WS_CERT_CREDENTIAL get() = memberAt(0L)
    var storeLocation: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val storeName: WS_STRING get() = memberAt(8L)
    val subjectName: WS_STRING get() = memberAt(24L)
}

class WS_TCP_BINDING_TEMPLATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
}

class WS_TCP_POLICY_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
}

class WS_TCP_SSPI_BINDING_TEMPLATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
    val securityProperties: WS_SECURITY_PROPERTIES get() = memberAt(16L)
    val sspiTransportSecurityBinding: WS_TCP_SSPI_TRANSPORT_SECURITY_BINDING_TEMPLATE get() = memberAt(32L)
}

class WS_TCP_SSPI_KERBEROS_APREQ_BINDING_TEMPLATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
    val securityProperties: WS_SECURITY_PROPERTIES get() = memberAt(16L)
    val sspiTransportSecurityBinding: WS_TCP_SSPI_TRANSPORT_SECURITY_BINDING_TEMPLATE get() = memberAt(32L)
    val kerberosApreqMessageSecurityBinding: WS_KERBEROS_APREQ_MESSAGE_SECURITY_BINDING_TEMPLATE get() = memberAt(56L)
}

class WS_TCP_SSPI_KERBEROS_APREQ_POLICY_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
    val securityProperties: WS_SECURITY_PROPERTIES get() = memberAt(16L)
    val sspiTransportSecurityBinding: WS_SSPI_TRANSPORT_SECURITY_BINDING_POLICY_DESCRIPTION get() = memberAt(32L)
    val kerberosApreqMessageSecurityBinding: WS_KERBEROS_APREQ_MESSAGE_SECURITY_BINDING_POLICY_DESCRIPTION get() = memberAt(48L)
}

class WS_TCP_SSPI_KERBEROS_APREQ_SECURITY_CONTEXT_BINDING_TEMPLATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
    val securityProperties: WS_SECURITY_PROPERTIES get() = memberAt(16L)
    val sspiTransportSecurityBinding: WS_TCP_SSPI_TRANSPORT_SECURITY_BINDING_TEMPLATE get() = memberAt(32L)
    val kerberosApreqMessageSecurityBinding: WS_KERBEROS_APREQ_MESSAGE_SECURITY_BINDING_TEMPLATE get() = memberAt(56L)
    val securityContextSecurityBinding: WS_SECURITY_CONTEXT_SECURITY_BINDING_TEMPLATE get() = memberAt(80L)
}

class WS_TCP_SSPI_KERBEROS_APREQ_SECURITY_CONTEXT_POLICY_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
    val securityProperties: WS_SECURITY_PROPERTIES get() = memberAt(16L)
    val sspiTransportSecurityBinding: WS_SSPI_TRANSPORT_SECURITY_BINDING_POLICY_DESCRIPTION get() = memberAt(32L)
    val kerberosApreqMessageSecurityBinding: WS_KERBEROS_APREQ_MESSAGE_SECURITY_BINDING_POLICY_DESCRIPTION get() = memberAt(48L)
    val securityContextSecurityBinding: WS_SECURITY_CONTEXT_SECURITY_BINDING_POLICY_DESCRIPTION get() = memberAt(72L)
}

class WS_TCP_SSPI_POLICY_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
    val securityProperties: WS_SECURITY_PROPERTIES get() = memberAt(16L)
    val sspiTransportSecurityBinding: WS_SSPI_TRANSPORT_SECURITY_BINDING_POLICY_DESCRIPTION get() = memberAt(32L)
}

class WS_TCP_SSPI_TRANSPORT_SECURITY_BINDING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val binding: WS_SECURITY_BINDING get() = memberAt(0L)
    var clientCredential: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class WS_TCP_SSPI_TRANSPORT_SECURITY_BINDING_CONSTRAINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val bindingConstraint: WS_SECURITY_BINDING_CONSTRAINT get() = memberAt(0L)
}

class WS_TCP_SSPI_TRANSPORT_SECURITY_BINDING_TEMPLATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val securityBindingProperties: WS_SECURITY_BINDING_PROPERTIES get() = memberAt(0L)
    var clientCredential: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WS_TCP_SSPI_USERNAME_BINDING_TEMPLATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
    val securityProperties: WS_SECURITY_PROPERTIES get() = memberAt(16L)
    val sspiTransportSecurityBinding: WS_TCP_SSPI_TRANSPORT_SECURITY_BINDING_TEMPLATE get() = memberAt(32L)
    val usernameMessageSecurityBinding: WS_USERNAME_MESSAGE_SECURITY_BINDING_TEMPLATE get() = memberAt(56L)
}

class WS_TCP_SSPI_USERNAME_POLICY_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
    val securityProperties: WS_SECURITY_PROPERTIES get() = memberAt(16L)
    val sspiTransportSecurityBinding: WS_SSPI_TRANSPORT_SECURITY_BINDING_POLICY_DESCRIPTION get() = memberAt(32L)
    val usernameMessageSecurityBinding: WS_USERNAME_MESSAGE_SECURITY_BINDING_POLICY_DESCRIPTION get() = memberAt(48L)
}

class WS_TCP_SSPI_USERNAME_SECURITY_CONTEXT_BINDING_TEMPLATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
    val securityProperties: WS_SECURITY_PROPERTIES get() = memberAt(16L)
    val sspiTransportSecurityBinding: WS_TCP_SSPI_TRANSPORT_SECURITY_BINDING_TEMPLATE get() = memberAt(32L)
    val usernameMessageSecurityBinding: WS_USERNAME_MESSAGE_SECURITY_BINDING_TEMPLATE get() = memberAt(56L)
    val securityContextSecurityBinding: WS_SECURITY_CONTEXT_SECURITY_BINDING_TEMPLATE get() = memberAt(96L)
}

class WS_TCP_SSPI_USERNAME_SECURITY_CONTEXT_POLICY_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    val channelProperties: WS_CHANNEL_PROPERTIES get() = memberAt(0L)
    val securityProperties: WS_SECURITY_PROPERTIES get() = memberAt(16L)
    val sspiTransportSecurityBinding: WS_SSPI_TRANSPORT_SECURITY_BINDING_POLICY_DESCRIPTION get() = memberAt(32L)
    val usernameMessageSecurityBinding: WS_USERNAME_MESSAGE_SECURITY_BINDING_POLICY_DESCRIPTION get() = memberAt(48L)
    val securityContextSecurityBinding: WS_SECURITY_CONTEXT_SECURITY_BINDING_POLICY_DESCRIPTION get() = memberAt(72L)
}

class WS_THUMBPRINT_CERT_CREDENTIAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val credential: WS_CERT_CREDENTIAL get() = memberAt(0L)
    var storeLocation: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val storeName: WS_STRING get() = memberAt(8L)
    val thumbprint: WS_STRING get() = memberAt(24L)
}

class WS_TIMESPAN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var ticks: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
}

class WS_TIMESPAN_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val minValue: WS_TIMESPAN get() = memberAt(0L)
    val maxValue: WS_TIMESPAN get() = memberAt(8L)
}

typealias WS_TRACE_API = Int

const val WS_TRACE_API_NONE: Int = -1

const val WS_TRACE_API_START_READER_CANONICALIZATION: Int = 0

const val WS_TRACE_API_END_READER_CANONICALIZATION: Int = 1

const val WS_TRACE_API_START_WRITER_CANONICALIZATION: Int = 2

const val WS_TRACE_API_END_WRITER_CANONICALIZATION: Int = 3

const val WS_TRACE_API_CREATE_XML_BUFFER: Int = 4

const val WS_TRACE_API_REMOVE_NODE: Int = 5

const val WS_TRACE_API_CREATE_READER: Int = 6

const val WS_TRACE_API_SET_INPUT: Int = 7

const val WS_TRACE_API_SET_INPUT_TO_BUFFER: Int = 8

const val WS_TRACE_API_FREE_XML_READER: Int = 9

const val WS_TRACE_API_GET_READER_PROPERTY: Int = 10

const val WS_TRACE_API_GET_READER_NODE: Int = 11

const val WS_TRACE_API_FILL_READER: Int = 12

const val WS_TRACE_API_READ_START_ELEMENT: Int = 13

const val WS_TRACE_API_READ_TO_START_ELEMENT: Int = 14

const val WS_TRACE_API_READ_START_ATTRIBUTE: Int = 15

const val WS_TRACE_API_READ_END_ATTRIBUTE: Int = 16

const val WS_TRACE_API_READ_NODE: Int = 17

const val WS_TRACE_API_SKIP_NODE: Int = 18

const val WS_TRACE_API_READ_END_ELEMENT: Int = 19

const val WS_TRACE_API_FIND_ATTRIBUTE: Int = 20

const val WS_TRACE_API_READ_ELEMENT_VALUE: Int = 21

const val WS_TRACE_API_READ_CHARS: Int = 22

const val WS_TRACE_API_READ_CHARS_UTF8: Int = 23

const val WS_TRACE_API_READ_BYTES: Int = 24

const val WS_TRACE_API_READ_ARRAY: Int = 25

const val WS_TRACE_API_GET_READER_POSITION: Int = 26

const val WS_TRACE_API_SET_READER_POSITION: Int = 27

const val WS_TRACE_API_MOVE_READER: Int = 28

const val WS_TRACE_API_CREATE_WRITER: Int = 29

const val WS_TRACE_API_FREE_XML_WRITER: Int = 30

const val WS_TRACE_API_SET_OUTPUT: Int = 31

const val WS_TRACE_API_SET_OUTPUT_TO_BUFFER: Int = 32

const val WS_TRACE_API_GET_WRITER_PROPERTY: Int = 33

const val WS_TRACE_API_FLUSH_WRITER: Int = 34

const val WS_TRACE_API_WRITE_START_ELEMENT: Int = 35

const val WS_TRACE_API_WRITE_END_START_ELEMENT: Int = 36

const val WS_TRACE_API_WRITE_XMLNS_ATTRIBUTE: Int = 37

const val WS_TRACE_API_WRITE_START_ATTRIBUTE: Int = 38

const val WS_TRACE_API_WRITE_END_ATTRIBUTE: Int = 39

const val WS_TRACE_API_WRITE_VALUE: Int = 40

const val WS_TRACE_API_WRITE_XML_BUFFER: Int = 41

const val WS_TRACE_API_READ_XML_BUFFER: Int = 42

const val WS_TRACE_API_WRITE_XML_BUFFER_TO_BYTES: Int = 43

const val WS_TRACE_API_READ_XML_BUFFER_FROM_BYTES: Int = 44

const val WS_TRACE_API_WRITE_ARRAY: Int = 45

const val WS_TRACE_API_WRITE_QUALIFIED_NAME: Int = 46

const val WS_TRACE_API_WRITE_CHARS: Int = 47

const val WS_TRACE_API_WRITE_CHARS_UTF8: Int = 48

const val WS_TRACE_API_WRITE_BYTES: Int = 49

const val WS_TRACE_API_PUSH_BYTES: Int = 50

const val WS_TRACE_API_PULL_BYTES: Int = 51

const val WS_TRACE_API_WRITE_END_ELEMENT: Int = 52

const val WS_TRACE_API_WRITE_TEXT: Int = 53

const val WS_TRACE_API_WRITE_START_CDATA: Int = 54

const val WS_TRACE_API_WRITE_END_CDATA: Int = 55

const val WS_TRACE_API_WRITE_NODE: Int = 56

const val WS_TRACE_API_PREFIX_FROM_NAMESPACE: Int = 57

const val WS_TRACE_API_GET_WRITER_POSITION: Int = 58

const val WS_TRACE_API_SET_WRITER_POSITION: Int = 59

const val WS_TRACE_API_MOVE_WRITER: Int = 60

const val WS_TRACE_API_TRIM_XML_WHITESPACE: Int = 61

const val WS_TRACE_API_VERIFY_XML_NCNAME: Int = 62

const val WS_TRACE_API_XML_STRING_EQUALS: Int = 63

const val WS_TRACE_API_NAMESPACE_FROM_PREFIX: Int = 64

const val WS_TRACE_API_READ_QUALIFIED_NAME: Int = 65

const val WS_TRACE_API_GET_XML_ATTRIBUTE: Int = 66

const val WS_TRACE_API_COPY_NODE: Int = 67

const val WS_TRACE_API_ASYNC_EXECUTE: Int = 68

const val WS_TRACE_API_CREATE_CHANNEL: Int = 69

const val WS_TRACE_API_OPEN_CHANNEL: Int = 70

const val WS_TRACE_API_SEND_MESSAGE: Int = 71

const val WS_TRACE_API_RECEIVE_MESSAGE: Int = 72

const val WS_TRACE_API_REQUEST_REPLY: Int = 73

const val WS_TRACE_API_SEND_REPLY_MESSAGE: Int = 74

const val WS_TRACE_API_SEND_FAULT_MESSAGE_FOR_ERROR: Int = 75

const val WS_TRACE_API_GET_CHANNEL_PROPERTY: Int = 76

const val WS_TRACE_API_SET_CHANNEL_PROPERTY: Int = 77

const val WS_TRACE_API_WRITE_MESSAGE_START: Int = 78

const val WS_TRACE_API_WRITE_MESSAGE_END: Int = 79

const val WS_TRACE_API_READ_MESSAGE_START: Int = 80

const val WS_TRACE_API_READ_MESSAGE_END: Int = 81

const val WS_TRACE_API_CLOSE_CHANNEL: Int = 82

const val WS_TRACE_API_ABORT_CHANNEL: Int = 83

const val WS_TRACE_API_FREE_CHANNEL: Int = 84

const val WS_TRACE_API_RESET_CHANNEL: Int = 85

const val WS_TRACE_API_ABANDON_MESSAGE: Int = 86

const val WS_TRACE_API_SHUTDOWN_SESSION_CHANNEL: Int = 87

const val WS_TRACE_API_GET_CONTEXT_PROPERTY: Int = 88

const val WS_TRACE_API_GET_DICTIONARY: Int = 89

const val WS_TRACE_API_READ_ENDPOINT_ADDRESS_EXTENSION: Int = 90

const val WS_TRACE_API_CREATE_ERROR: Int = 91

const val WS_TRACE_API_ADD_ERROR_STRING: Int = 92

const val WS_TRACE_API_GET_ERROR_STRING: Int = 93

const val WS_TRACE_API_COPY_ERROR: Int = 94

const val WS_TRACE_API_GET_ERROR_PROPERTY: Int = 95

const val WS_TRACE_API_SET_ERROR_PROPERTY: Int = 96

const val WS_TRACE_API_RESET_ERROR: Int = 97

const val WS_TRACE_API_FREE_ERROR: Int = 98

const val WS_TRACE_API_GET_FAULT_ERROR_PROPERTY: Int = 99

const val WS_TRACE_API_SET_FAULT_ERROR_PROPERTY: Int = 100

const val WS_TRACE_API_CREATE_FAULT_FROM_ERROR: Int = 101

const val WS_TRACE_API_SET_FAULT_ERROR_DETAIL: Int = 102

const val WS_TRACE_API_GET_FAULT_ERROR_DETAIL: Int = 103

const val WS_TRACE_API_CREATE_HEAP: Int = 104

const val WS_TRACE_API_ALLOC: Int = 105

const val WS_TRACE_API_GET_HEAP_PROPERTY: Int = 106

const val WS_TRACE_API_RESET_HEAP: Int = 107

const val WS_TRACE_API_FREE_HEAP: Int = 108

const val WS_TRACE_API_CREATE_LISTENER: Int = 109

const val WS_TRACE_API_OPEN_LISTENER: Int = 110

const val WS_TRACE_API_ACCEPT_CHANNEL: Int = 111

const val WS_TRACE_API_CLOSE_LISTENER: Int = 112

const val WS_TRACE_API_ABORT_LISTENER: Int = 113

const val WS_TRACE_API_RESET_LISTENER: Int = 114

const val WS_TRACE_API_FREE_LISTENER: Int = 115

const val WS_TRACE_API_GET_LISTENER_PROPERTY: Int = 116

const val WS_TRACE_API_SET_LISTENER_PROPERTY: Int = 117

const val WS_TRACE_API_CREATE_CHANNEL_FOR_LISTENER: Int = 118

const val WS_TRACE_API_CREATE_MESSAGE: Int = 119

const val WS_TRACE_API_CREATE_MESSAGE_FOR_CHANNEL: Int = 120

const val WS_TRACE_API_INITIALIZE_MESSAGE: Int = 121

const val WS_TRACE_API_RESET_MESSAGE: Int = 122

const val WS_TRACE_API_FREE_MESSAGE: Int = 123

const val WS_TRACE_API_GET_HEADER_ATTRIBUTES: Int = 124

const val WS_TRACE_API_GET_HEADER: Int = 125

const val WS_TRACE_API_GET_CUSTOM_HEADER: Int = 126

const val WS_TRACE_API_REMOVE_HEADER: Int = 127

const val WS_TRACE_API_SET_HEADER: Int = 128

const val WS_TRACE_API_REMOVE_CUSTOM_HEADER: Int = 129

const val WS_TRACE_API_ADD_CUSTOM_HEADER: Int = 130

const val WS_TRACE_API_ADD_MAPPED_HEADER: Int = 131

const val WS_TRACE_API_REMOVE_MAPPED_HEADER: Int = 132

const val WS_TRACE_API_GET_MAPPED_HEADER: Int = 133

const val WS_TRACE_API_WRITE_BODY: Int = 134

const val WS_TRACE_API_READ_BODY: Int = 135

const val WS_TRACE_API_WRITE_ENVELOPE_START: Int = 136

const val WS_TRACE_API_WRITE_ENVELOPE_END: Int = 137

const val WS_TRACE_API_READ_ENVELOPE_START: Int = 138

const val WS_TRACE_API_READ_ENVELOPE_END: Int = 139

const val WS_TRACE_API_GET_MESSAGE_PROPERTY: Int = 140

const val WS_TRACE_API_SET_MESSAGE_PROPERTY: Int = 141

const val WS_TRACE_API_ADDRESS_MESSAGE: Int = 142

const val WS_TRACE_API_CHECK_MUST_UNDERSTAND_HEADERS: Int = 143

const val WS_TRACE_API_MARK_HEADER_AS_UNDERSTOOD: Int = 144

const val WS_TRACE_API_FILL_BODY: Int = 145

const val WS_TRACE_API_FLUSH_BODY: Int = 146

const val WS_TRACE_API_REQUEST_SECURITY_TOKEN: Int = 147

const val WS_TRACE_API_GET_SECURITY_TOKEN_PROPERTY: Int = 148

const val WS_TRACE_API_CREATE_XML_SECURITY_TOKEN: Int = 149

const val WS_TRACE_API_FREE_SECURITY_TOKEN: Int = 150

const val WS_TRACE_API_REVOKE_SECURITY_CONTEXT: Int = 151

const val WS_TRACE_API_GET_SECURITY_CONTEXT_PROPERTY: Int = 152

const val WS_TRACE_API_READ_ELEMENT_TYPE: Int = 153

const val WS_TRACE_API_READ_ATTRIBUTE_TYPE: Int = 154

const val WS_TRACE_API_READ_TYPE: Int = 155

const val WS_TRACE_API_WRITE_ELEMENT_TYPE: Int = 156

const val WS_TRACE_API_WRITE_ATTRIBUTE_TYPE: Int = 157

const val WS_TRACE_API_WRITE_TYPE: Int = 158

const val WS_TRACE_API_SERVICE_REGISTER_FOR_CANCEL: Int = 159

const val WS_TRACE_API_GET_SERVICE_HOST_PROPERTY: Int = 160

const val WS_TRACE_API_CREATE_SERVICE_HOST: Int = 161

const val WS_TRACE_API_OPEN_SERVICE_HOST: Int = 162

const val WS_TRACE_API_CLOSE_SERVICE_HOST: Int = 163

const val WS_TRACE_API_ABORT_SERVICE_HOST: Int = 164

const val WS_TRACE_API_FREE_SERVICE_HOST: Int = 165

const val WS_TRACE_API_RESET_SERVICE_HOST: Int = 166

const val WS_TRACE_API_GET_SERVICE_PROXY_PROPERTY: Int = 167

const val WS_TRACE_API_CREATE_SERVICE_PROXY: Int = 168

const val WS_TRACE_API_OPEN_SERVICE_PROXY: Int = 169

const val WS_TRACE_API_CLOSE_SERVICE_PROXY: Int = 170

const val WS_TRACE_API_ABORT_SERVICE_PROXY: Int = 171

const val WS_TRACE_API_FREE_SERVICE_PROXY: Int = 172

const val WS_TRACE_API_RESET_SERVICE_PROXY: Int = 173

const val WS_TRACE_API_ABORT_CALL: Int = 174

const val WS_TRACE_API_CALL: Int = 175

const val WS_TRACE_API_DECODE_URL: Int = 176

const val WS_TRACE_API_ENCODE_URL: Int = 177

const val WS_TRACE_API_COMBINE_URL: Int = 178

const val WS_TRACE_API_DATETIME_TO_FILETIME: Int = 179

const val WS_TRACE_API_FILETIME_TO_DATETIME: Int = 180

const val WS_TRACE_API_DUMP_MEMORY: Int = 181

const val WS_TRACE_API_SET_AUTOFAIL: Int = 182

const val WS_TRACE_API_CREATE_METADATA: Int = 183

const val WS_TRACE_API_READ_METADATA: Int = 184

const val WS_TRACE_API_FREE_METADATA: Int = 185

const val WS_TRACE_API_RESET_METADATA: Int = 186

const val WS_TRACE_API_GET_METADATA_PROPERTY: Int = 187

const val WS_TRACE_API_GET_MISSING_METADATA_DOCUMENT_ADDRESS: Int = 188

const val WS_TRACE_API_GET_METADATA_ENDPOINTS: Int = 189

const val WS_TRACE_API_MATCH_POLICY_ALTERNATIVE: Int = 190

const val WS_TRACE_API_GET_POLICY_PROPERTY: Int = 191

const val WS_TRACE_API_GET_POLICY_ALTERNATIVE_COUNT: Int = 192

const val WS_TRACE_API_WS_CREATE_SERVICE_PROXY_FROM_TEMPLATE: Int = 193

const val WS_TRACE_API_WS_CREATE_SERVICE_HOST_FROM_TEMPLATE: Int = 194

typealias WS_TRANSFER_MODE = Int

const val WS_STREAMED_INPUT_TRANSFER_MODE: Int = 1

const val WS_STREAMED_OUTPUT_TRANSFER_MODE: Int = 2

const val WS_BUFFERED_TRANSFER_MODE: Int = 0

const val WS_STREAMED_TRANSFER_MODE: Int = 3

typealias WS_TRUST_VERSION = Int

const val WS_TRUST_VERSION_FEBRUARY_2005: Int = 1

const val WS_TRUST_VERSION_1_3: Int = 2

typealias WS_TYPE = Int

const val WS_BOOL_TYPE: Int = 0

const val WS_INT8_TYPE: Int = 1

const val WS_INT16_TYPE: Int = 2

const val WS_INT32_TYPE: Int = 3

const val WS_INT64_TYPE: Int = 4

const val WS_UINT8_TYPE: Int = 5

const val WS_UINT16_TYPE: Int = 6

const val WS_UINT32_TYPE: Int = 7

const val WS_UINT64_TYPE: Int = 8

const val WS_FLOAT_TYPE: Int = 9

const val WS_DOUBLE_TYPE: Int = 10

const val WS_DECIMAL_TYPE: Int = 11

const val WS_DATETIME_TYPE: Int = 12

const val WS_TIMESPAN_TYPE: Int = 13

const val WS_GUID_TYPE: Int = 14

const val WS_UNIQUE_ID_TYPE: Int = 15

const val WS_STRING_TYPE: Int = 16

const val WS_WSZ_TYPE: Int = 17

const val WS_BYTES_TYPE: Int = 18

const val WS_XML_STRING_TYPE: Int = 19

const val WS_XML_QNAME_TYPE: Int = 20

const val WS_XML_BUFFER_TYPE: Int = 21

const val WS_CHAR_ARRAY_TYPE: Int = 22

const val WS_UTF8_ARRAY_TYPE: Int = 23

const val WS_BYTE_ARRAY_TYPE: Int = 24

const val WS_DESCRIPTION_TYPE: Int = 25

const val WS_STRUCT_TYPE: Int = 26

const val WS_CUSTOM_TYPE: Int = 27

const val WS_ENDPOINT_ADDRESS_TYPE: Int = 28

const val WS_FAULT_TYPE: Int = 29

const val WS_VOID_TYPE: Int = 30

const val WS_ENUM_TYPE: Int = 31

const val WS_DURATION_TYPE: Int = 32

const val WS_UNION_TYPE: Int = 33

const val WS_ANY_ATTRIBUTES_TYPE: Int = 34

typealias WS_TYPE_MAPPING = Int

const val WS_ELEMENT_TYPE_MAPPING: Int = 1

const val WS_ATTRIBUTE_TYPE_MAPPING: Int = 2

const val WS_ELEMENT_CONTENT_TYPE_MAPPING: Int = 3

const val WS_ANY_ELEMENT_TYPE_MAPPING: Int = 4

class WS_UINT16_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var minValue: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var maxValue: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class WS_UINT32_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var minValue: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var maxValue: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class WS_UINT64_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var minValue: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var maxValue: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class WS_UINT8_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var minValue: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var maxValue: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
}

class WS_UNION_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var alignment: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fields: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var fieldCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var enumOffset: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var noneEnumValue: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var valueIndices: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class WS_UNION_FIELD_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var value: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val field: WS_FIELD_DESCRIPTION get() = memberAt(8L)
}

class WS_UNIQUE_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val uri: WS_STRING get() = memberAt(0L)
    val guid: GUID get() = memberAt(16L)
}

class WS_UNIQUE_ID_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var minCharCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var maxCharCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class WS_UNKNOWN_ENDPOINT_IDENTITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val identity: WS_ENDPOINT_IDENTITY get() = memberAt(0L)
    var element: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WS_UPN_ENDPOINT_IDENTITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val identity: WS_ENDPOINT_IDENTITY get() = memberAt(0L)
    val upn: WS_STRING get() = memberAt(8L)
}

class WS_URL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var scheme: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias WS_URL_SCHEME_TYPE = Int

const val WS_URL_HTTP_SCHEME_TYPE: Int = 0

const val WS_URL_HTTPS_SCHEME_TYPE: Int = 1

const val WS_URL_NETTCP_SCHEME_TYPE: Int = 2

const val WS_URL_SOAPUDP_SCHEME_TYPE: Int = 3

const val WS_URL_NETPIPE_SCHEME_TYPE: Int = 4

class WS_USERNAME_CREDENTIAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var credentialType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias WS_USERNAME_CREDENTIAL_TYPE = Int

const val WS_STRING_USERNAME_CREDENTIAL_TYPE: Int = 1

class WS_USERNAME_MESSAGE_SECURITY_BINDING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val binding: WS_SECURITY_BINDING get() = memberAt(0L)
    var bindingUsage: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var clientCredential: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var passwordValidator: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var passwordValidatorCallbackState: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class WS_USERNAME_MESSAGE_SECURITY_BINDING_CONSTRAINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val bindingConstraint: WS_SECURITY_BINDING_CONSTRAINT get() = memberAt(0L)
    var bindingUsage: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class WS_USERNAME_MESSAGE_SECURITY_BINDING_POLICY_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val securityBindingProperties: WS_SECURITY_BINDING_PROPERTIES get() = memberAt(0L)
    var bindingUsage: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class WS_USERNAME_MESSAGE_SECURITY_BINDING_TEMPLATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val securityBindingProperties: WS_SECURITY_BINDING_PROPERTIES get() = memberAt(0L)
    var clientCredential: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var passwordValidator: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var passwordValidatorCallbackState: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class WS_UTF8_ARRAY_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var minByteCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var maxByteCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias WS_VALUE_TYPE = Int

const val WS_BOOL_VALUE_TYPE: Int = 0

const val WS_INT8_VALUE_TYPE: Int = 1

const val WS_INT16_VALUE_TYPE: Int = 2

const val WS_INT32_VALUE_TYPE: Int = 3

const val WS_INT64_VALUE_TYPE: Int = 4

const val WS_UINT8_VALUE_TYPE: Int = 5

const val WS_UINT16_VALUE_TYPE: Int = 6

const val WS_UINT32_VALUE_TYPE: Int = 7

const val WS_UINT64_VALUE_TYPE: Int = 8

const val WS_FLOAT_VALUE_TYPE: Int = 9

const val WS_DOUBLE_VALUE_TYPE: Int = 10

const val WS_DECIMAL_VALUE_TYPE: Int = 11

const val WS_DATETIME_VALUE_TYPE: Int = 12

const val WS_TIMESPAN_VALUE_TYPE: Int = 13

const val WS_GUID_VALUE_TYPE: Int = 14

const val WS_DURATION_VALUE_TYPE: Int = 15

class WS_VOID_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class WS_WINDOWS_INTEGRATED_AUTH_CREDENTIAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var credentialType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias WS_WINDOWS_INTEGRATED_AUTH_CREDENTIAL_TYPE = Int

const val WS_STRING_WINDOWS_INTEGRATED_AUTH_CREDENTIAL_TYPE: Int = 1

const val WS_DEFAULT_WINDOWS_INTEGRATED_AUTH_CREDENTIAL_TYPE: Int = 2

const val WS_OPAQUE_WINDOWS_INTEGRATED_AUTH_CREDENTIAL_TYPE: Int = 3

typealias WS_WINDOWS_INTEGRATED_AUTH_PACKAGE = Int

const val WS_WINDOWS_INTEGRATED_AUTH_PACKAGE_KERBEROS: Int = 1

const val WS_WINDOWS_INTEGRATED_AUTH_PACKAGE_NTLM: Int = 2

const val WS_WINDOWS_INTEGRATED_AUTH_PACKAGE_SPNEGO: Int = 3

typealias WS_WRITE_OPTION = Int

const val WS_WRITE_REQUIRED_VALUE: Int = 1

const val WS_WRITE_REQUIRED_POINTER: Int = 2

const val WS_WRITE_NILLABLE_VALUE: Int = 3

const val WS_WRITE_NILLABLE_POINTER: Int = 4

class WS_WSZ_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var minCharCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var maxCharCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class WS_XML_ATTRIBUTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var singleQuote: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var isXmlNs: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var prefix: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var localName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ns: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class WS_XML_BASE64_TEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val text: WS_XML_TEXT get() = memberAt(0L)
    var bytes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var length: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class WS_XML_BOOL_TEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val text: WS_XML_TEXT get() = memberAt(0L)
    var value: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias WS_XML_BUFFER = Long

class WS_XML_BUFFER_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var id: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var valueSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias WS_XML_BUFFER_PROPERTY_ID = Int

typealias WS_XML_CANONICALIZATION_ALGORITHM = Int

const val WS_EXCLUSIVE_XML_CANONICALIZATION_ALGORITHM: Int = 0

const val WS_EXCLUSIVE_WITH_COMMENTS_XML_CANONICALIZATION_ALGORITHM: Int = 1

const val WS_INCLUSIVE_XML_CANONICALIZATION_ALGORITHM: Int = 2

const val WS_INCLUSIVE_WITH_COMMENTS_XML_CANONICALIZATION_ALGORITHM: Int = 3

class WS_XML_CANONICALIZATION_INCLUSIVE_PREFIXES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var prefixCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var prefixes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WS_XML_CANONICALIZATION_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var id: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var valueSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias WS_XML_CANONICALIZATION_PROPERTY_ID = Int

const val WS_XML_CANONICALIZATION_PROPERTY_ALGORITHM: Int = 0

const val WS_XML_CANONICALIZATION_PROPERTY_INCLUSIVE_PREFIXES: Int = 1

const val WS_XML_CANONICALIZATION_PROPERTY_OMITTED_ELEMENT: Int = 2

const val WS_XML_CANONICALIZATION_PROPERTY_OUTPUT_BUFFER_SIZE: Int = 3

class WS_XML_COMMENT_NODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val node: WS_XML_NODE get() = memberAt(0L)
    val value: WS_XML_STRING get() = memberAt(8L)
}

class WS_XML_DATETIME_TEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val text: WS_XML_TEXT get() = memberAt(0L)
    val value: WS_DATETIME get() = memberAt(8L)
}

class WS_XML_DECIMAL_TEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val text: WS_XML_TEXT get() = memberAt(0L)
    val value: platform.windows.DECIMAL get() = memberAt(8L)
}

class WS_XML_DICTIONARY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val guid: GUID get() = memberAt(0L)
    var strings: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var stringCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var isConst: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
}

class WS_XML_DOUBLE_TEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val text: WS_XML_TEXT get() = memberAt(0L)
    var value: Double
        get() = memberAt<DoubleVar>(8L).value
        set(value) {
            memberAt<DoubleVar>(8L).value = value
        }
}

class WS_XML_ELEMENT_NODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val node: WS_XML_NODE get() = memberAt(0L)
    var prefix: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var localName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ns: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var attributeCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var attributes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var isEmpty: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
}

class WS_XML_FLOAT_TEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val text: WS_XML_TEXT get() = memberAt(0L)
    var value: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
}

class WS_XML_GUID_TEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val text: WS_XML_TEXT get() = memberAt(0L)
    val value: GUID get() = memberAt(4L)
}

class WS_XML_INT32_TEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val text: WS_XML_TEXT get() = memberAt(0L)
    var value: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class WS_XML_INT64_TEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val text: WS_XML_TEXT get() = memberAt(0L)
    var value: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

class WS_XML_LIST_TEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val text: WS_XML_TEXT get() = memberAt(0L)
    var itemCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var items: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WS_XML_NODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var nodeType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class WS_XML_NODE_POSITION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var buffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var node: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias WS_XML_NODE_TYPE = Int

const val WS_XML_NODE_TYPE_ELEMENT: Int = 1

const val WS_XML_NODE_TYPE_TEXT: Int = 2

const val WS_XML_NODE_TYPE_END_ELEMENT: Int = 3

const val WS_XML_NODE_TYPE_COMMENT: Int = 4

const val WS_XML_NODE_TYPE_CDATA: Int = 6

const val WS_XML_NODE_TYPE_END_CDATA: Int = 7

const val WS_XML_NODE_TYPE_EOF: Int = 8

const val WS_XML_NODE_TYPE_BOF: Int = 9

class WS_XML_QNAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val localName: WS_XML_STRING get() = memberAt(0L)
    val ns: WS_XML_STRING get() = memberAt(32L)
}

class WS_XML_QNAME_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var minLocalNameByteCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var maxLocalNameByteCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var minNsByteCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var maxNsByteCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class WS_XML_QNAME_TEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val text: WS_XML_TEXT get() = memberAt(0L)
    var prefix: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var localName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ns: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias WS_XML_READER = Long

class WS_XML_READER_BINARY_ENCODING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val encoding: WS_XML_READER_ENCODING get() = memberAt(0L)
    var staticDictionary: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dynamicDictionary: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WS_XML_READER_BUFFER_INPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val input: WS_XML_READER_INPUT get() = memberAt(0L)
    var encodedData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var encodedDataSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class WS_XML_READER_ENCODING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var encodingType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias WS_XML_READER_ENCODING_TYPE = Int

const val WS_XML_READER_ENCODING_TYPE_TEXT: Int = 1

const val WS_XML_READER_ENCODING_TYPE_BINARY: Int = 2

const val WS_XML_READER_ENCODING_TYPE_MTOM: Int = 3

const val WS_XML_READER_ENCODING_TYPE_RAW: Int = 4

class WS_XML_READER_INPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var inputType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias WS_XML_READER_INPUT_TYPE = Int

const val WS_XML_READER_INPUT_TYPE_BUFFER: Int = 1

const val WS_XML_READER_INPUT_TYPE_STREAM: Int = 2

class WS_XML_READER_MTOM_ENCODING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val encoding: WS_XML_READER_ENCODING get() = memberAt(0L)
    var textEncoding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var readMimeHeader: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    val startInfo: WS_STRING get() = memberAt(24L)
    val boundary: WS_STRING get() = memberAt(40L)
    val startUri: WS_STRING get() = memberAt(56L)
}

class WS_XML_READER_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var properties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var propertyCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class WS_XML_READER_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var id: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var valueSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias WS_XML_READER_PROPERTY_ID = Int

const val WS_XML_READER_PROPERTY_MAX_DEPTH: Int = 0

const val WS_XML_READER_PROPERTY_ALLOW_FRAGMENT: Int = 1

const val WS_XML_READER_PROPERTY_MAX_ATTRIBUTES: Int = 2

const val WS_XML_READER_PROPERTY_READ_DECLARATION: Int = 3

const val WS_XML_READER_PROPERTY_CHARSET: Int = 4

const val WS_XML_READER_PROPERTY_ROW: Int = 5

const val WS_XML_READER_PROPERTY_COLUMN: Int = 6

const val WS_XML_READER_PROPERTY_UTF8_TRIM_SIZE: Int = 7

const val WS_XML_READER_PROPERTY_STREAM_BUFFER_SIZE: Int = 8

const val WS_XML_READER_PROPERTY_IN_ATTRIBUTE: Int = 9

const val WS_XML_READER_PROPERTY_STREAM_MAX_ROOT_MIME_PART_SIZE: Int = 10

const val WS_XML_READER_PROPERTY_STREAM_MAX_MIME_HEADERS_SIZE: Int = 11

const val WS_XML_READER_PROPERTY_MAX_MIME_PARTS: Int = 12

const val WS_XML_READER_PROPERTY_ALLOW_INVALID_CHARACTER_REFERENCES: Int = 13

const val WS_XML_READER_PROPERTY_MAX_NAMESPACES: Int = 14

class WS_XML_READER_RAW_ENCODING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    val encoding: WS_XML_READER_ENCODING get() = memberAt(0L)
}

class WS_XML_READER_STREAM_INPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val input: WS_XML_READER_INPUT get() = memberAt(0L)
    var readCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var readCallbackState: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WS_XML_READER_TEXT_ENCODING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val encoding: WS_XML_READER_ENCODING get() = memberAt(0L)
    var charSet: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class WS_XML_SECURITY_TOKEN_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var id: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var valueSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias WS_XML_SECURITY_TOKEN_PROPERTY_ID = Int

const val WS_XML_SECURITY_TOKEN_PROPERTY_ATTACHED_REFERENCE: Int = 1

const val WS_XML_SECURITY_TOKEN_PROPERTY_UNATTACHED_REFERENCE: Int = 2

const val WS_XML_SECURITY_TOKEN_PROPERTY_VALID_FROM_TIME: Int = 3

const val WS_XML_SECURITY_TOKEN_PROPERTY_VALID_TILL_TIME: Int = 4

class WS_XML_STRING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bytes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dictionary: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var id: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class WS_XML_STRING_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var minByteCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var maxByteCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class WS_XML_TEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var textType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class WS_XML_TEXT_NODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val node: WS_XML_NODE get() = memberAt(0L)
    var text: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias WS_XML_TEXT_TYPE = Int

const val WS_XML_TEXT_TYPE_UTF8: Int = 1

const val WS_XML_TEXT_TYPE_UTF16: Int = 2

const val WS_XML_TEXT_TYPE_BASE64: Int = 3

const val WS_XML_TEXT_TYPE_BOOL: Int = 4

const val WS_XML_TEXT_TYPE_INT32: Int = 5

const val WS_XML_TEXT_TYPE_INT64: Int = 6

const val WS_XML_TEXT_TYPE_UINT64: Int = 7

const val WS_XML_TEXT_TYPE_FLOAT: Int = 8

const val WS_XML_TEXT_TYPE_DOUBLE: Int = 9

const val WS_XML_TEXT_TYPE_DECIMAL: Int = 10

const val WS_XML_TEXT_TYPE_GUID: Int = 11

const val WS_XML_TEXT_TYPE_UNIQUE_ID: Int = 12

const val WS_XML_TEXT_TYPE_DATETIME: Int = 13

const val WS_XML_TEXT_TYPE_TIMESPAN: Int = 14

const val WS_XML_TEXT_TYPE_QNAME: Int = 15

const val WS_XML_TEXT_TYPE_LIST: Int = 16

class WS_XML_TIMESPAN_TEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val text: WS_XML_TEXT get() = memberAt(0L)
    val value: WS_TIMESPAN get() = memberAt(8L)
}

class WS_XML_TOKEN_MESSAGE_SECURITY_BINDING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val binding: WS_SECURITY_BINDING get() = memberAt(0L)
    var bindingUsage: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var xmlToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class WS_XML_UINT64_TEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val text: WS_XML_TEXT get() = memberAt(0L)
    var value: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class WS_XML_UNIQUE_ID_TEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val text: WS_XML_TEXT get() = memberAt(0L)
    val value: GUID get() = memberAt(4L)
}

class WS_XML_UTF16_TEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val text: WS_XML_TEXT get() = memberAt(0L)
    var bytes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var byteCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class WS_XML_UTF8_TEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val text: WS_XML_TEXT get() = memberAt(0L)
    val value: WS_XML_STRING get() = memberAt(8L)
}

typealias WS_XML_WRITER = Long

class WS_XML_WRITER_BINARY_ENCODING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val encoding: WS_XML_WRITER_ENCODING get() = memberAt(0L)
    var staticDictionary: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dynamicStringCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dynamicStringCallbackState: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class WS_XML_WRITER_BUFFER_OUTPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    val output: WS_XML_WRITER_OUTPUT get() = memberAt(0L)
}

class WS_XML_WRITER_ENCODING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var encodingType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias WS_XML_WRITER_ENCODING_TYPE = Int

const val WS_XML_WRITER_ENCODING_TYPE_TEXT: Int = 1

const val WS_XML_WRITER_ENCODING_TYPE_BINARY: Int = 2

const val WS_XML_WRITER_ENCODING_TYPE_MTOM: Int = 3

const val WS_XML_WRITER_ENCODING_TYPE_RAW: Int = 4

class WS_XML_WRITER_MTOM_ENCODING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val encoding: WS_XML_WRITER_ENCODING get() = memberAt(0L)
    var textEncoding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var writeMimeHeader: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    val boundary: WS_STRING get() = memberAt(24L)
    val startInfo: WS_STRING get() = memberAt(40L)
    val startUri: WS_STRING get() = memberAt(56L)
    var maxInlineByteCount: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

class WS_XML_WRITER_OUTPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var outputType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias WS_XML_WRITER_OUTPUT_TYPE = Int

const val WS_XML_WRITER_OUTPUT_TYPE_BUFFER: Int = 1

const val WS_XML_WRITER_OUTPUT_TYPE_STREAM: Int = 2

class WS_XML_WRITER_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var properties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var propertyCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class WS_XML_WRITER_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var id: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var valueSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias WS_XML_WRITER_PROPERTY_ID = Int

const val WS_XML_WRITER_PROPERTY_MAX_DEPTH: Int = 0

const val WS_XML_WRITER_PROPERTY_ALLOW_FRAGMENT: Int = 1

const val WS_XML_WRITER_PROPERTY_MAX_ATTRIBUTES: Int = 2

const val WS_XML_WRITER_PROPERTY_WRITE_DECLARATION: Int = 3

const val WS_XML_WRITER_PROPERTY_INDENT: Int = 4

const val WS_XML_WRITER_PROPERTY_BUFFER_TRIM_SIZE: Int = 5

const val WS_XML_WRITER_PROPERTY_CHARSET: Int = 6

const val WS_XML_WRITER_PROPERTY_BUFFERS: Int = 7

const val WS_XML_WRITER_PROPERTY_BUFFER_MAX_SIZE: Int = 8

const val WS_XML_WRITER_PROPERTY_BYTES: Int = 9

const val WS_XML_WRITER_PROPERTY_IN_ATTRIBUTE: Int = 10

const val WS_XML_WRITER_PROPERTY_MAX_MIME_PARTS_BUFFER_SIZE: Int = 11

const val WS_XML_WRITER_PROPERTY_INITIAL_BUFFER: Int = 12

const val WS_XML_WRITER_PROPERTY_ALLOW_INVALID_CHARACTER_REFERENCES: Int = 13

const val WS_XML_WRITER_PROPERTY_MAX_NAMESPACES: Int = 14

const val WS_XML_WRITER_PROPERTY_BYTES_WRITTEN: Int = 15

const val WS_XML_WRITER_PROPERTY_BYTES_TO_CLOSE: Int = 16

const val WS_XML_WRITER_PROPERTY_COMPRESS_EMPTY_ELEMENTS: Int = 17

const val WS_XML_WRITER_PROPERTY_EMIT_UNCOMPRESSED_EMPTY_ELEMENTS: Int = 18

class WS_XML_WRITER_RAW_ENCODING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    val encoding: WS_XML_WRITER_ENCODING get() = memberAt(0L)
}

class WS_XML_WRITER_STREAM_OUTPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val output: WS_XML_WRITER_OUTPUT get() = memberAt(0L)
    var writeCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var writeCallbackState: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WS_XML_WRITER_TEXT_ENCODING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val encoding: WS_XML_WRITER_ENCODING get() = memberAt(0L)
    var charSet: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

