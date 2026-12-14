@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.winrt

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(66)

typealias ACTIVATIONTYPE = Int

const val ACTIVATIONTYPE_UNCATEGORIZED: Int = 0

const val ACTIVATIONTYPE_FROM_MONIKER: Int = 1

const val ACTIVATIONTYPE_FROM_DATA: Int = 2

const val ACTIVATIONTYPE_FROM_STORAGE: Int = 4

const val ACTIVATIONTYPE_FROM_STREAM: Int = 8

const val ACTIVATIONTYPE_FROM_FILE: Int = 16

typealias APARTMENT_SHUTDOWN_REGISTRATION_COOKIE = COpaquePointer?

typealias AgileReferenceOptions = Int

const val AGILEREFERENCE_DEFAULT: Int = 0

const val AGILEREFERENCE_DELAYEDMARSHAL: Int = 1

const val MAX_ERROR_MESSAGE_CHARS: UInt = 0x200u

const val CastingSourceInfo_Property_PreferredSourceUriScheme: String = "PreferredSourceUriScheme"

const val CastingSourceInfo_Property_CastingTypes: String = "CastingTypes"

const val CastingSourceInfo_Property_ProtectedMedia: String = "ProtectedMedia"

fun CoDecodeProxy(dwClientPid: UInt, ui64ProxyAddress: ULong, pServerInformation: CPointer<*>?): Int = proc(procs, 0, "OLE32.dll", "CoDecodeProxy").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwClientPid.toInt(), ui64ProxyAddress.toLong(), address(pServerInformation))

fun CoDecodeProxy(dwClientPid: UInt, ui64ProxyAddress: ULong, pServerInformation: CValuesRef<*>?): Int = memScoped { CoDecodeProxy(dwClientPid, ui64ProxyAddress, pServerInformation?.getPointer(this)) }

fun RoGetAgileReference(options: Int, riid: CPointer<*>?, pUnk: CPointer<*>?, ppAgileReference: CPointer<*>?): Int = proc(procs, 1, "OLE32.dll", "RoGetAgileReference").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(options, address(riid), address(pUnk), address(ppAgileReference))

fun RoGetAgileReference(options: Int, riid: CValuesRef<*>?, pUnk: CValuesRef<*>?, ppAgileReference: CValuesRef<*>?): Int = memScoped { RoGetAgileReference(options, riid?.getPointer(this), pUnk?.getPointer(this), ppAgileReference?.getPointer(this)) }

fun HSTRING_UserSize(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 2, "api-ms-win-core-winrt-string-l1-1-0.dll", "HSTRING_UserSize").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun HSTRING_UserSize(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { HSTRING_UserSize(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun HSTRING_UserMarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 3, "api-ms-win-core-winrt-string-l1-1-0.dll", "HSTRING_UserMarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HSTRING_UserMarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HSTRING_UserMarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HSTRING_UserUnmarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 4, "api-ms-win-core-winrt-string-l1-1-0.dll", "HSTRING_UserUnmarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HSTRING_UserUnmarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HSTRING_UserUnmarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HSTRING_UserFree(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 5, "api-ms-win-core-winrt-string-l1-1-0.dll", "HSTRING_UserFree").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun HSTRING_UserFree(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { HSTRING_UserFree(param0?.getPointer(this), param1?.getPointer(this)) }

fun HSTRING_UserSize64(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 6, "api-ms-win-core-winrt-string-l1-1-0.dll", "HSTRING_UserSize64").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun HSTRING_UserSize64(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { HSTRING_UserSize64(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun HSTRING_UserMarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 7, "api-ms-win-core-winrt-string-l1-1-0.dll", "HSTRING_UserMarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HSTRING_UserMarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HSTRING_UserMarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HSTRING_UserUnmarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 8, "api-ms-win-core-winrt-string-l1-1-0.dll", "HSTRING_UserUnmarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HSTRING_UserUnmarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HSTRING_UserUnmarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HSTRING_UserFree64(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 9, "api-ms-win-core-winrt-string-l1-1-0.dll", "HSTRING_UserFree64").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun HSTRING_UserFree64(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { HSTRING_UserFree64(param0?.getPointer(this), param1?.getPointer(this)) }

fun WindowsCreateString(sourceString: CPointer<*>?, length: UInt, string: CPointer<*>?): Int = proc(procs, 10, "api-ms-win-core-winrt-string-l1-1-0.dll", "WindowsCreateString").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(sourceString), length.toInt(), address(string))

fun WindowsCreateString(sourceString: CValuesRef<*>?, length: UInt, string: CValuesRef<*>?): Int = memScoped { WindowsCreateString(sourceString?.getPointer(this), length, string?.getPointer(this)) }

fun WindowsCreateStringReference(sourceString: CPointer<*>?, length: UInt, hstringHeader: CPointer<*>?, string: CPointer<*>?): Int = proc(procs, 11, "api-ms-win-core-winrt-string-l1-1-0.dll", "WindowsCreateStringReference").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(sourceString), length.toInt(), address(hstringHeader), address(string))

fun WindowsCreateStringReference(sourceString: CValuesRef<*>?, length: UInt, hstringHeader: CValuesRef<*>?, string: CValuesRef<*>?): Int = memScoped { WindowsCreateStringReference(sourceString?.getPointer(this), length, hstringHeader?.getPointer(this), string?.getPointer(this)) }

fun WindowsDeleteString(string: CPointer<*>?): Int = proc(procs, 12, "api-ms-win-core-winrt-string-l1-1-0.dll", "WindowsDeleteString").toCPointer<CFunction<(Long) -> Int>>()!!(address(string))

fun WindowsDeleteString(string: CValuesRef<*>?): Int = memScoped { WindowsDeleteString(string?.getPointer(this)) }

fun WindowsDuplicateString(string: CPointer<*>?, newString: CPointer<*>?): Int = proc(procs, 13, "api-ms-win-core-winrt-string-l1-1-0.dll", "WindowsDuplicateString").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(string), address(newString))

fun WindowsDuplicateString(string: CValuesRef<*>?, newString: CValuesRef<*>?): Int = memScoped { WindowsDuplicateString(string?.getPointer(this), newString?.getPointer(this)) }

fun WindowsGetStringLen(string: CPointer<*>?): UInt = proc(procs, 14, "api-ms-win-core-winrt-string-l1-1-0.dll", "WindowsGetStringLen").toCPointer<CFunction<(Long) -> Int>>()!!(address(string)).toUInt()

fun WindowsGetStringLen(string: CValuesRef<*>?): UInt = memScoped { WindowsGetStringLen(string?.getPointer(this)) }

fun WindowsGetStringRawBuffer(string: CPointer<*>?, length: CPointer<*>?): COpaquePointer? = proc(procs, 15, "api-ms-win-core-winrt-string-l1-1-0.dll", "WindowsGetStringRawBuffer").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(string), address(length)).toCPointer<COpaque>()

fun WindowsGetStringRawBuffer(string: CValuesRef<*>?, length: CValuesRef<*>?): COpaquePointer? = memScoped { WindowsGetStringRawBuffer(string?.getPointer(this), length?.getPointer(this)) }

fun WindowsIsStringEmpty(string: CPointer<*>?): Int = proc(procs, 16, "api-ms-win-core-winrt-string-l1-1-0.dll", "WindowsIsStringEmpty").toCPointer<CFunction<(Long) -> Int>>()!!(address(string))

fun WindowsIsStringEmpty(string: CValuesRef<*>?): Int = memScoped { WindowsIsStringEmpty(string?.getPointer(this)) }

fun WindowsStringHasEmbeddedNull(string: CPointer<*>?, hasEmbedNull: CPointer<*>?): Int = proc(procs, 17, "api-ms-win-core-winrt-string-l1-1-0.dll", "WindowsStringHasEmbeddedNull").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(string), address(hasEmbedNull))

fun WindowsStringHasEmbeddedNull(string: CValuesRef<*>?, hasEmbedNull: CValuesRef<*>?): Int = memScoped { WindowsStringHasEmbeddedNull(string?.getPointer(this), hasEmbedNull?.getPointer(this)) }

fun WindowsCompareStringOrdinal(string1: CPointer<*>?, string2: CPointer<*>?, result: CPointer<*>?): Int = proc(procs, 18, "api-ms-win-core-winrt-string-l1-1-0.dll", "WindowsCompareStringOrdinal").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(string1), address(string2), address(result))

fun WindowsCompareStringOrdinal(string1: CValuesRef<*>?, string2: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { WindowsCompareStringOrdinal(string1?.getPointer(this), string2?.getPointer(this), result?.getPointer(this)) }

fun WindowsSubstring(string: CPointer<*>?, startIndex: UInt, newString: CPointer<*>?): Int = proc(procs, 19, "api-ms-win-core-winrt-string-l1-1-0.dll", "WindowsSubstring").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(string), startIndex.toInt(), address(newString))

fun WindowsSubstring(string: CValuesRef<*>?, startIndex: UInt, newString: CValuesRef<*>?): Int = memScoped { WindowsSubstring(string?.getPointer(this), startIndex, newString?.getPointer(this)) }

fun WindowsSubstringWithSpecifiedLength(string: CPointer<*>?, startIndex: UInt, length: UInt, newString: CPointer<*>?): Int = proc(procs, 20, "api-ms-win-core-winrt-string-l1-1-0.dll", "WindowsSubstringWithSpecifiedLength").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(string), startIndex.toInt(), length.toInt(), address(newString))

fun WindowsSubstringWithSpecifiedLength(string: CValuesRef<*>?, startIndex: UInt, length: UInt, newString: CValuesRef<*>?): Int = memScoped { WindowsSubstringWithSpecifiedLength(string?.getPointer(this), startIndex, length, newString?.getPointer(this)) }

fun WindowsConcatString(string1: CPointer<*>?, string2: CPointer<*>?, newString: CPointer<*>?): Int = proc(procs, 21, "api-ms-win-core-winrt-string-l1-1-0.dll", "WindowsConcatString").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(string1), address(string2), address(newString))

fun WindowsConcatString(string1: CValuesRef<*>?, string2: CValuesRef<*>?, newString: CValuesRef<*>?): Int = memScoped { WindowsConcatString(string1?.getPointer(this), string2?.getPointer(this), newString?.getPointer(this)) }

fun WindowsReplaceString(string: CPointer<*>?, stringReplaced: CPointer<*>?, stringReplaceWith: CPointer<*>?, newString: CPointer<*>?): Int = proc(procs, 22, "api-ms-win-core-winrt-string-l1-1-0.dll", "WindowsReplaceString").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(string), address(stringReplaced), address(stringReplaceWith), address(newString))

fun WindowsReplaceString(string: CValuesRef<*>?, stringReplaced: CValuesRef<*>?, stringReplaceWith: CValuesRef<*>?, newString: CValuesRef<*>?): Int = memScoped { WindowsReplaceString(string?.getPointer(this), stringReplaced?.getPointer(this), stringReplaceWith?.getPointer(this), newString?.getPointer(this)) }

fun WindowsTrimStringStart(string: CPointer<*>?, trimString: CPointer<*>?, newString: CPointer<*>?): Int = proc(procs, 23, "api-ms-win-core-winrt-string-l1-1-0.dll", "WindowsTrimStringStart").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(string), address(trimString), address(newString))

fun WindowsTrimStringStart(string: CValuesRef<*>?, trimString: CValuesRef<*>?, newString: CValuesRef<*>?): Int = memScoped { WindowsTrimStringStart(string?.getPointer(this), trimString?.getPointer(this), newString?.getPointer(this)) }

fun WindowsTrimStringEnd(string: CPointer<*>?, trimString: CPointer<*>?, newString: CPointer<*>?): Int = proc(procs, 24, "api-ms-win-core-winrt-string-l1-1-0.dll", "WindowsTrimStringEnd").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(string), address(trimString), address(newString))

fun WindowsTrimStringEnd(string: CValuesRef<*>?, trimString: CValuesRef<*>?, newString: CValuesRef<*>?): Int = memScoped { WindowsTrimStringEnd(string?.getPointer(this), trimString?.getPointer(this), newString?.getPointer(this)) }

fun WindowsPreallocateStringBuffer(length: UInt, charBuffer: CPointer<*>?, bufferHandle: CPointer<*>?): Int = proc(procs, 25, "api-ms-win-core-winrt-string-l1-1-0.dll", "WindowsPreallocateStringBuffer").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(length.toInt(), address(charBuffer), address(bufferHandle))

fun WindowsPreallocateStringBuffer(length: UInt, charBuffer: CValuesRef<*>?, bufferHandle: CValuesRef<*>?): Int = memScoped { WindowsPreallocateStringBuffer(length, charBuffer?.getPointer(this), bufferHandle?.getPointer(this)) }

fun WindowsPromoteStringBuffer(bufferHandle: CPointer<*>?, string: CPointer<*>?): Int = proc(procs, 26, "api-ms-win-core-winrt-string-l1-1-0.dll", "WindowsPromoteStringBuffer").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(bufferHandle), address(string))

fun WindowsPromoteStringBuffer(bufferHandle: CValuesRef<*>?, string: CValuesRef<*>?): Int = memScoped { WindowsPromoteStringBuffer(bufferHandle?.getPointer(this), string?.getPointer(this)) }

fun WindowsDeleteStringBuffer(bufferHandle: CPointer<*>?): Int = proc(procs, 27, "api-ms-win-core-winrt-string-l1-1-0.dll", "WindowsDeleteStringBuffer").toCPointer<CFunction<(Long) -> Int>>()!!(address(bufferHandle))

fun WindowsDeleteStringBuffer(bufferHandle: CValuesRef<*>?): Int = memScoped { WindowsDeleteStringBuffer(bufferHandle?.getPointer(this)) }

fun WindowsInspectString(targetHString: ULong, machine: UShort, callback: CPointer<*>?, context: CPointer<*>?, length: CPointer<*>?, targetStringAddress: CPointer<*>?): Int = proc(procs, 28, "api-ms-win-core-winrt-string-l1-1-0.dll", "WindowsInspectString").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(targetHString.toLong(), machine.toInt(), address(callback), address(context), address(length), address(targetStringAddress))

fun WindowsInspectString(targetHString: ULong, machine: UShort, callback: CValuesRef<*>?, context: CValuesRef<*>?, length: CValuesRef<*>?, targetStringAddress: CValuesRef<*>?): Int = memScoped { WindowsInspectString(targetHString, machine, callback?.getPointer(this), context?.getPointer(this), length?.getPointer(this), targetStringAddress?.getPointer(this)) }

fun WindowsInspectString2(targetHString: ULong, machine: UShort, callback: CPointer<*>?, context: CPointer<*>?, length: CPointer<*>?, targetStringAddress: CPointer<*>?): Int = proc(procs, 29, "api-ms-win-core-winrt-string-l1-1-1.dll", "WindowsInspectString2").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(targetHString.toLong(), machine.toInt(), address(callback), address(context), address(length), address(targetStringAddress))

fun WindowsInspectString2(targetHString: ULong, machine: UShort, callback: CValuesRef<*>?, context: CValuesRef<*>?, length: CValuesRef<*>?, targetStringAddress: CValuesRef<*>?): Int = memScoped { WindowsInspectString2(targetHString, machine, callback?.getPointer(this), context?.getPointer(this), length?.getPointer(this), targetStringAddress?.getPointer(this)) }

fun CreateDispatcherQueueController(options: CValue<DispatcherQueueOptions>, dispatcherQueueController: CPointer<*>?): Int = memScoped { proc(procs, 30, "CoreMessaging.dll", "CreateDispatcherQueueController").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(options.getPointer(this), sizeOf<DispatcherQueueOptions>()), address(dispatcherQueueController)) }

fun CreateDispatcherQueueController(options: CValue<DispatcherQueueOptions>, dispatcherQueueController: CValuesRef<*>?): Int = memScoped { CreateDispatcherQueueController(options, dispatcherQueueController?.getPointer(this)) }

fun RoInitialize(initType: Int): Int = proc(procs, 31, "api-ms-win-core-winrt-l1-1-0.dll", "RoInitialize").toCPointer<CFunction<(Int) -> Int>>()!!(initType)

fun RoUninitialize(): Unit = proc(procs, 32, "api-ms-win-core-winrt-l1-1-0.dll", "RoUninitialize").toCPointer<CFunction<() -> Unit>>()!!()

fun RoActivateInstance(activatableClassId: CPointer<*>?, instance: CPointer<*>?): Int = proc(procs, 33, "api-ms-win-core-winrt-l1-1-0.dll", "RoActivateInstance").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(activatableClassId), address(instance))

fun RoActivateInstance(activatableClassId: CValuesRef<*>?, instance: CValuesRef<*>?): Int = memScoped { RoActivateInstance(activatableClassId?.getPointer(this), instance?.getPointer(this)) }

fun RoRegisterActivationFactories(activatableClassIds: CPointer<*>?, activationFactoryCallbacks: CPointer<*>?, count: UInt, cookie: CPointer<*>?): Int = proc(procs, 34, "api-ms-win-core-winrt-l1-1-0.dll", "RoRegisterActivationFactories").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(activatableClassIds), address(activationFactoryCallbacks), count.toInt(), address(cookie))

fun RoRegisterActivationFactories(activatableClassIds: CValuesRef<*>?, activationFactoryCallbacks: CValuesRef<*>?, count: UInt, cookie: CValuesRef<*>?): Int = memScoped { RoRegisterActivationFactories(activatableClassIds?.getPointer(this), activationFactoryCallbacks?.getPointer(this), count, cookie?.getPointer(this)) }

fun RoRevokeActivationFactories(cookie: Long): Unit = proc(procs, 35, "api-ms-win-core-winrt-l1-1-0.dll", "RoRevokeActivationFactories").toCPointer<CFunction<(Long) -> Unit>>()!!(cookie)

fun RoGetActivationFactory(activatableClassId: CPointer<*>?, iid: CPointer<*>?, factory: CPointer<*>?): Int = proc(procs, 36, "api-ms-win-core-winrt-l1-1-0.dll", "RoGetActivationFactory").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(activatableClassId), address(iid), address(factory))

fun RoGetActivationFactory(activatableClassId: CValuesRef<*>?, iid: CValuesRef<*>?, factory: CValuesRef<*>?): Int = memScoped { RoGetActivationFactory(activatableClassId?.getPointer(this), iid?.getPointer(this), factory?.getPointer(this)) }

fun RoRegisterForApartmentShutdown(callbackObject: CPointer<*>?, apartmentIdentifier: CPointer<*>?, regCookie: CPointer<*>?): Int = proc(procs, 37, "api-ms-win-core-winrt-l1-1-0.dll", "RoRegisterForApartmentShutdown").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(callbackObject), address(apartmentIdentifier), address(regCookie))

fun RoRegisterForApartmentShutdown(callbackObject: CValuesRef<*>?, apartmentIdentifier: CValuesRef<*>?, regCookie: CValuesRef<*>?): Int = memScoped { RoRegisterForApartmentShutdown(callbackObject?.getPointer(this), apartmentIdentifier?.getPointer(this), regCookie?.getPointer(this)) }

fun RoUnregisterForApartmentShutdown(regCookie: CPointer<*>?): Int = proc(procs, 38, "api-ms-win-core-winrt-l1-1-0.dll", "RoUnregisterForApartmentShutdown").toCPointer<CFunction<(Long) -> Int>>()!!(address(regCookie))

fun RoUnregisterForApartmentShutdown(regCookie: CValuesRef<*>?): Int = memScoped { RoUnregisterForApartmentShutdown(regCookie?.getPointer(this)) }

fun RoGetApartmentIdentifier(apartmentIdentifier: CPointer<*>?): Int = proc(procs, 39, "api-ms-win-core-winrt-l1-1-0.dll", "RoGetApartmentIdentifier").toCPointer<CFunction<(Long) -> Int>>()!!(address(apartmentIdentifier))

fun RoGetApartmentIdentifier(apartmentIdentifier: CValuesRef<*>?): Int = memScoped { RoGetApartmentIdentifier(apartmentIdentifier?.getPointer(this)) }

fun RoGetBufferMarshaler(bufferMarshaler: CPointer<*>?): Int = proc(procs, 40, "api-ms-win-core-winrt-robuffer-l1-1-0.dll", "RoGetBufferMarshaler").toCPointer<CFunction<(Long) -> Int>>()!!(address(bufferMarshaler))

fun RoGetBufferMarshaler(bufferMarshaler: CValuesRef<*>?): Int = memScoped { RoGetBufferMarshaler(bufferMarshaler?.getPointer(this)) }

fun RoGetErrorReportingFlags(pflags: CPointer<*>?): Int = proc(procs, 41, "api-ms-win-core-winrt-error-l1-1-0.dll", "RoGetErrorReportingFlags").toCPointer<CFunction<(Long) -> Int>>()!!(address(pflags))

fun RoGetErrorReportingFlags(pflags: CValuesRef<*>?): Int = memScoped { RoGetErrorReportingFlags(pflags?.getPointer(this)) }

fun RoSetErrorReportingFlags(flags: UInt): Int = proc(procs, 42, "api-ms-win-core-winrt-error-l1-1-0.dll", "RoSetErrorReportingFlags").toCPointer<CFunction<(Int) -> Int>>()!!(flags.toInt())

fun RoResolveRestrictedErrorInfoReference(reference: CPointer<*>?, ppRestrictedErrorInfo: CPointer<*>?): Int = proc(procs, 43, "api-ms-win-core-winrt-error-l1-1-0.dll", "RoResolveRestrictedErrorInfoReference").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(reference), address(ppRestrictedErrorInfo))

fun RoResolveRestrictedErrorInfoReference(reference: CValuesRef<*>?, ppRestrictedErrorInfo: CValuesRef<*>?): Int = memScoped { RoResolveRestrictedErrorInfoReference(reference?.getPointer(this), ppRestrictedErrorInfo?.getPointer(this)) }

fun SetRestrictedErrorInfo(pRestrictedErrorInfo: CPointer<*>?): Int = proc(procs, 44, "api-ms-win-core-winrt-error-l1-1-0.dll", "SetRestrictedErrorInfo").toCPointer<CFunction<(Long) -> Int>>()!!(address(pRestrictedErrorInfo))

fun SetRestrictedErrorInfo(pRestrictedErrorInfo: CValuesRef<*>?): Int = memScoped { SetRestrictedErrorInfo(pRestrictedErrorInfo?.getPointer(this)) }

fun GetRestrictedErrorInfo(ppRestrictedErrorInfo: CPointer<*>?): Int = proc(procs, 45, "api-ms-win-core-winrt-error-l1-1-0.dll", "GetRestrictedErrorInfo").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppRestrictedErrorInfo))

fun GetRestrictedErrorInfo(ppRestrictedErrorInfo: CValuesRef<*>?): Int = memScoped { GetRestrictedErrorInfo(ppRestrictedErrorInfo?.getPointer(this)) }

fun RoOriginateErrorW(error: Int, cchMax: UInt, message: CPointer<*>?): Int = proc(procs, 46, "api-ms-win-core-winrt-error-l1-1-0.dll", "RoOriginateErrorW").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(error, cchMax.toInt(), address(message))

fun RoOriginateErrorW(error: Int, cchMax: UInt, message: CValuesRef<*>?): Int = memScoped { RoOriginateErrorW(error, cchMax, message?.getPointer(this)) }

fun RoOriginateError(error: Int, message: CPointer<*>?): Int = proc(procs, 47, "api-ms-win-core-winrt-error-l1-1-0.dll", "RoOriginateError").toCPointer<CFunction<(Int, Long) -> Int>>()!!(error, address(message))

fun RoOriginateError(error: Int, message: CValuesRef<*>?): Int = memScoped { RoOriginateError(error, message?.getPointer(this)) }

fun RoTransformErrorW(oldError: Int, newError: Int, cchMax: UInt, message: CPointer<*>?): Int = proc(procs, 48, "api-ms-win-core-winrt-error-l1-1-0.dll", "RoTransformErrorW").toCPointer<CFunction<(Int, Int, Int, Long) -> Int>>()!!(oldError, newError, cchMax.toInt(), address(message))

fun RoTransformErrorW(oldError: Int, newError: Int, cchMax: UInt, message: CValuesRef<*>?): Int = memScoped { RoTransformErrorW(oldError, newError, cchMax, message?.getPointer(this)) }

fun RoTransformError(oldError: Int, newError: Int, message: CPointer<*>?): Int = proc(procs, 49, "api-ms-win-core-winrt-error-l1-1-0.dll", "RoTransformError").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(oldError, newError, address(message))

fun RoTransformError(oldError: Int, newError: Int, message: CValuesRef<*>?): Int = memScoped { RoTransformError(oldError, newError, message?.getPointer(this)) }

fun RoCaptureErrorContext(hr: Int): Int = proc(procs, 50, "api-ms-win-core-winrt-error-l1-1-0.dll", "RoCaptureErrorContext").toCPointer<CFunction<(Int) -> Int>>()!!(hr)

fun RoFailFastWithErrorContext(hrError: Int): Unit = proc(procs, 51, "api-ms-win-core-winrt-error-l1-1-0.dll", "RoFailFastWithErrorContext").toCPointer<CFunction<(Int) -> Unit>>()!!(hrError)

fun RoOriginateLanguageException(error: Int, message: CPointer<*>?, languageException: CPointer<*>?): Int = proc(procs, 52, "api-ms-win-core-winrt-error-l1-1-1.dll", "RoOriginateLanguageException").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(error, address(message), address(languageException))

fun RoOriginateLanguageException(error: Int, message: CValuesRef<*>?, languageException: CValuesRef<*>?): Int = memScoped { RoOriginateLanguageException(error, message?.getPointer(this), languageException?.getPointer(this)) }

fun RoClearError(): Unit = proc(procs, 53, "api-ms-win-core-winrt-error-l1-1-1.dll", "RoClearError").toCPointer<CFunction<() -> Unit>>()!!()

fun RoReportUnhandledError(pRestrictedErrorInfo: CPointer<*>?): Int = proc(procs, 54, "api-ms-win-core-winrt-error-l1-1-1.dll", "RoReportUnhandledError").toCPointer<CFunction<(Long) -> Int>>()!!(address(pRestrictedErrorInfo))

fun RoReportUnhandledError(pRestrictedErrorInfo: CValuesRef<*>?): Int = memScoped { RoReportUnhandledError(pRestrictedErrorInfo?.getPointer(this)) }

fun RoInspectThreadErrorInfo(targetTebAddress: ULong, machine: UShort, readMemoryCallback: CPointer<*>?, context: CPointer<*>?, targetErrorInfoAddress: CPointer<*>?): Int = proc(procs, 55, "api-ms-win-core-winrt-error-l1-1-1.dll", "RoInspectThreadErrorInfo").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(targetTebAddress.toLong(), machine.toInt(), address(readMemoryCallback), address(context), address(targetErrorInfoAddress))

fun RoInspectThreadErrorInfo(targetTebAddress: ULong, machine: UShort, readMemoryCallback: CValuesRef<*>?, context: CValuesRef<*>?, targetErrorInfoAddress: CValuesRef<*>?): Int = memScoped { RoInspectThreadErrorInfo(targetTebAddress, machine, readMemoryCallback?.getPointer(this), context?.getPointer(this), targetErrorInfoAddress?.getPointer(this)) }

fun RoInspectCapturedStackBackTrace(targetErrorInfoAddress: ULong, machine: UShort, readMemoryCallback: CPointer<*>?, context: CPointer<*>?, frameCount: CPointer<*>?, targetBackTraceAddress: CPointer<*>?): Int = proc(procs, 56, "api-ms-win-core-winrt-error-l1-1-1.dll", "RoInspectCapturedStackBackTrace").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(targetErrorInfoAddress.toLong(), machine.toInt(), address(readMemoryCallback), address(context), address(frameCount), address(targetBackTraceAddress))

fun RoInspectCapturedStackBackTrace(targetErrorInfoAddress: ULong, machine: UShort, readMemoryCallback: CValuesRef<*>?, context: CValuesRef<*>?, frameCount: CValuesRef<*>?, targetBackTraceAddress: CValuesRef<*>?): Int = memScoped { RoInspectCapturedStackBackTrace(targetErrorInfoAddress, machine, readMemoryCallback?.getPointer(this), context?.getPointer(this), frameCount?.getPointer(this), targetBackTraceAddress?.getPointer(this)) }

fun RoGetMatchingRestrictedErrorInfo(hrIn: Int, ppRestrictedErrorInfo: CPointer<*>?): Int = proc(procs, 57, "api-ms-win-core-winrt-error-l1-1-1.dll", "RoGetMatchingRestrictedErrorInfo").toCPointer<CFunction<(Int, Long) -> Int>>()!!(hrIn, address(ppRestrictedErrorInfo))

fun RoGetMatchingRestrictedErrorInfo(hrIn: Int, ppRestrictedErrorInfo: CValuesRef<*>?): Int = memScoped { RoGetMatchingRestrictedErrorInfo(hrIn, ppRestrictedErrorInfo?.getPointer(this)) }

fun RoReportFailedDelegate(punkDelegate: CPointer<*>?, pRestrictedErrorInfo: CPointer<*>?): Int = proc(procs, 58, "api-ms-win-core-winrt-error-l1-1-1.dll", "RoReportFailedDelegate").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(punkDelegate), address(pRestrictedErrorInfo))

fun RoReportFailedDelegate(punkDelegate: CValuesRef<*>?, pRestrictedErrorInfo: CValuesRef<*>?): Int = memScoped { RoReportFailedDelegate(punkDelegate?.getPointer(this), pRestrictedErrorInfo?.getPointer(this)) }

fun IsErrorPropagationEnabled(): Int = proc(procs, 59, "api-ms-win-core-winrt-error-l1-1-1.dll", "IsErrorPropagationEnabled").toCPointer<CFunction<() -> Int>>()!!()

fun RoGetServerActivatableClasses(serverName: CPointer<*>?, activatableClassIds: CPointer<*>?, count: CPointer<*>?): Int = proc(procs, 60, "api-ms-win-core-winrt-registration-l1-1-0.dll", "RoGetServerActivatableClasses").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(serverName), address(activatableClassIds), address(count))

fun RoGetServerActivatableClasses(serverName: CValuesRef<*>?, activatableClassIds: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { RoGetServerActivatableClasses(serverName?.getPointer(this), activatableClassIds?.getPointer(this), count?.getPointer(this)) }

fun CreateRandomAccessStreamOnFile(filePath: CPointer<*>?, accessMode: UInt, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 61, "api-ms-win-shcore-stream-winrt-l1-1-0.dll", "CreateRandomAccessStreamOnFile").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(filePath), accessMode.toInt(), address(riid), address(ppv))

fun CreateRandomAccessStreamOnFile(filePath: CValuesRef<*>?, accessMode: UInt, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateRandomAccessStreamOnFile(filePath?.getPointer(this), accessMode, riid?.getPointer(this), ppv?.getPointer(this)) }

fun CreateRandomAccessStreamOverStream(stream: CPointer<*>?, options: Int, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 62, "api-ms-win-shcore-stream-winrt-l1-1-0.dll", "CreateRandomAccessStreamOverStream").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(stream), options, address(riid), address(ppv))

fun CreateRandomAccessStreamOverStream(stream: CValuesRef<*>?, options: Int, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateRandomAccessStreamOverStream(stream?.getPointer(this), options, riid?.getPointer(this), ppv?.getPointer(this)) }

fun CreateStreamOverRandomAccessStream(randomAccessStream: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 63, "api-ms-win-shcore-stream-winrt-l1-1-0.dll", "CreateStreamOverRandomAccessStream").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(randomAccessStream), address(riid), address(ppv))

fun CreateStreamOverRandomAccessStream(randomAccessStream: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateStreamOverRandomAccessStream(randomAccessStream?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

fun CreateControlInput(riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 64, "Windows.UI.dll", "CreateControlInput").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(riid), address(ppv))

fun CreateControlInput(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateControlInput(riid?.getPointer(this), ppv?.getPointer(this)) }

fun CreateControlInputEx(pCoreWindow: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 65, "Windows.UI.dll", "CreateControlInputEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pCoreWindow), address(riid), address(ppv))

fun CreateControlInputEx(pCoreWindow: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateControlInputEx(pCoreWindow?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

typealias BSOS_OPTIONS = Int

const val BSOS_DEFAULT: Int = 0

const val BSOS_PREFERDESTINATIONSTREAM: Int = 1

typealias CASTING_CONNECTION_ERROR_STATUS = Int

const val CASTING_CONNECTION_ERROR_STATUS_SUCCEEDED: Int = 0

const val CASTING_CONNECTION_ERROR_STATUS_DEVICE_DID_NOT_RESPOND: Int = 1

const val CASTING_CONNECTION_ERROR_STATUS_DEVICE_ERROR: Int = 2

const val CASTING_CONNECTION_ERROR_STATUS_DEVICE_LOCKED: Int = 3

const val CASTING_CONNECTION_ERROR_STATUS_PROTECTED_PLAYBACK_FAILED: Int = 4

const val CASTING_CONNECTION_ERROR_STATUS_INVALID_CASTING_SOURCE: Int = 5

const val CASTING_CONNECTION_ERROR_STATUS_UNKNOWN: Int = 6

typealias CASTING_CONNECTION_STATE = Int

const val CASTING_CONNECTION_STATE_DISCONNECTED: Int = 0

const val CASTING_CONNECTION_STATE_CONNECTED: Int = 1

const val CASTING_CONNECTION_STATE_RENDERING: Int = 2

const val CASTING_CONNECTION_STATE_DISCONNECTING: Int = 3

const val CASTING_CONNECTION_STATE_CONNECTING: Int = 4

typealias DISPATCHERQUEUE_THREAD_APARTMENTTYPE = Int

const val DQTAT_COM_NONE: Int = 0

const val DQTAT_COM_ASTA: Int = 1

const val DQTAT_COM_STA: Int = 2

typealias DISPATCHERQUEUE_THREAD_TYPE = Int

const val DQTYPE_THREAD_DEDICATED: Int = 1

const val DQTYPE_THREAD_CURRENT: Int = 2

class DispatcherQueueOptions(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var threadType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var apartmentType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class EventRegistrationToken(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var value: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
}

typealias HSTRING = COpaquePointer?

typealias HSTRING_BUFFER = COpaquePointer?

class HSTRING_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var length: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var padding1: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var padding2: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var data: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
}

private fun abiIAccountsSettingsPaneInterop_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAccountsSettingsPaneInterop_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAccountsSettingsPaneInterop_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IAccountsSettingsPaneInterop(ptr: COpaquePointer) : IInspectable(ptr) {
    fun GetForWindow(appWindow: CPointer<*>?, riid: CPointer<*>?, accountsSettingsPane: CPointer<*>?): Int = checkHresult(abiIAccountsSettingsPaneInterop_6(ptr, appWindow, riid, accountsSettingsPane))
    fun GetForWindow(appWindow: CValuesRef<*>?, riid: CValuesRef<*>?, accountsSettingsPane: CValuesRef<*>?): Int = memScoped { GetForWindow(appWindow?.getPointer(this), riid?.getPointer(this), accountsSettingsPane?.getPointer(this)) }
    fun ShowManageAccountsForWindowAsync(appWindow: CPointer<*>?, riid: CPointer<*>?, asyncAction: CPointer<*>?): Int = checkHresult(abiIAccountsSettingsPaneInterop_7(ptr, appWindow, riid, asyncAction))
    fun ShowManageAccountsForWindowAsync(appWindow: CValuesRef<*>?, riid: CValuesRef<*>?, asyncAction: CValuesRef<*>?): Int = memScoped { ShowManageAccountsForWindowAsync(appWindow?.getPointer(this), riid?.getPointer(this), asyncAction?.getPointer(this)) }
    fun ShowAddAccountForWindowAsync(appWindow: CPointer<*>?, riid: CPointer<*>?, asyncAction: CPointer<*>?): Int = checkHresult(abiIAccountsSettingsPaneInterop_8(ptr, appWindow, riid, asyncAction))
    fun ShowAddAccountForWindowAsync(appWindow: CValuesRef<*>?, riid: CValuesRef<*>?, asyncAction: CValuesRef<*>?): Int = memScoped { ShowAddAccountForWindowAsync(appWindow?.getPointer(this), riid?.getPointer(this), asyncAction?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3ee12adu, 0x3865u, 0x4362u, 0x9746b75a682df0e6uL)
    }
}

interface IAccountsSettingsPaneInteropImpl : IInspectableImpl {
    fun GetForWindow(appWindow: COpaquePointer?, riid: COpaquePointer?, accountsSettingsPane: COpaquePointer?): Int
    fun ShowManageAccountsForWindowAsync(appWindow: COpaquePointer?, riid: COpaquePointer?, asyncAction: COpaquePointer?): Int
    fun ShowAddAccountForWindowAsync(appWindow: COpaquePointer?, riid: COpaquePointer?, asyncAction: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3ee12adu, 0x3865u, 0x4362u, 0x9746b75a682df0e6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd3ee12adu, 0x3865u, 0x4362u, 0x9746b75a682df0e6uL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAccountsSettingsPaneInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAccountsSettingsPaneInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAccountsSettingsPaneInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAccountsSettingsPaneInteropImpl).GetForWindow(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAccountsSettingsPaneInteropImpl).ShowManageAccountsForWindowAsync(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAccountsSettingsPaneInteropImpl).ShowAddAccountForWindowAsync(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIActivationFactory_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IActivationFactory(ptr: COpaquePointer) : IInspectable(ptr) {
    fun ActivateInstance(instance: CPointer<*>?): Int = checkHresult(abiIActivationFactory_6(ptr, instance))
    fun ActivateInstance(instance: CValuesRef<*>?): Int = memScoped { ActivateInstance(instance?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x35u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IActivationFactoryImpl : IInspectableImpl {
    fun ActivateInstance(instance: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x35u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x35u, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActivationFactoryImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActivationFactoryImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActivationFactoryImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActivationFactoryImpl).ActivateInstance(a0) } },
            ))
        }
    }
}

private fun abiIAgileReference_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IAgileReference(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Resolve(riid: CPointer<*>?, ppvObjectReference: CPointer<*>?): Int = checkHresult(abiIAgileReference_3(ptr, riid, ppvObjectReference))
    fun Resolve(riid: CValuesRef<*>?, ppvObjectReference: CValuesRef<*>?): Int = memScoped { Resolve(riid?.getPointer(this), ppvObjectReference?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc03f6a43u, 0x65a4u, 0x9818u, 0x987ee0b810d2a6f2uL)
    }
}

interface IAgileReferenceImpl {
    fun Resolve(riid: COpaquePointer?, ppvObjectReference: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc03f6a43u, 0x65a4u, 0x9818u, 0x987ee0b810d2a6f2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc03f6a43u, 0x65a4u, 0x9818u, 0x987ee0b810d2a6f2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAgileReferenceImpl).Resolve(a0, a1) } },
            ))
        }
    }
}

private fun abiIApartmentShutdown_3(self: COpaquePointer?, a0: ULong): Unit = method(self, 3).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), a0.toLong())

open class IApartmentShutdown(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnUninitialize(ui64ApartmentIdentifier: ULong): Unit = abiIApartmentShutdown_3(ptr, ui64ApartmentIdentifier)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2f05a09u, 0x27a2u, 0x42b5u, 0xbc0eac163ef49d9buL)
    }
}

interface IApartmentShutdownImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2f05a09u, 0x27a2u, 0x42b5u, 0xbc0eac163ef49d9buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa2f05a09u, 0x27a2u, 0x42b5u, 0xbc0eac163ef49d9buL)), listOf(
                null,
            ))
        }
    }
}

private fun abiIAppServiceConnectionExtendedExecution_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IAppServiceConnectionExtendedExecution(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OpenForExtendedExecutionAsync(riid: CPointer<*>?, operation0: CPointer<*>?): Int = checkHresult(abiIAppServiceConnectionExtendedExecution_3(ptr, riid, operation0))
    fun OpenForExtendedExecutionAsync(riid: CValuesRef<*>?, operation0: CValuesRef<*>?): Int = memScoped { OpenForExtendedExecutionAsync(riid?.getPointer(this), operation0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x65219584u, 0xf9cbu, 0x4ae3u, 0x81f9a28a6ca450d9uL)
    }
}

interface IAppServiceConnectionExtendedExecutionImpl {
    fun OpenForExtendedExecutionAsync(riid: COpaquePointer?, operation0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x65219584u, 0xf9cbu, 0x4ae3u, 0x81f9a28a6ca450d9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x65219584u, 0xf9cbu, 0x4ae3u, 0x81f9a28a6ca450d9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppServiceConnectionExtendedExecutionImpl).OpenForExtendedExecutionAsync(a0, a1) } },
            ))
        }
    }
}

private fun abiIBufferByteAccess_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IBufferByteAccess(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Buffer(value0: CPointer<*>?): Int = checkHresult(abiIBufferByteAccess_3(ptr, value0))
    fun Buffer(value0: CValuesRef<*>?): Int = memScoped { Buffer(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x905a0fefu, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)
    }
}

interface IBufferByteAccessImpl {
    fun Buffer(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x905a0fefu, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x905a0fefu, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBufferByteAccessImpl).Buffer(a0) } },
            ))
        }
    }
}

private fun abiICastingController_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICastingController_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICastingController_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICastingController_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICastingController_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ICastingController(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(castingEngine: CPointer<*>?, castingSource: CPointer<*>?): Int = checkHresult(abiICastingController_3(ptr, castingEngine, castingSource))
    fun Initialize(castingEngine: CValuesRef<*>?, castingSource: CValuesRef<*>?): Int = memScoped { Initialize(castingEngine?.getPointer(this), castingSource?.getPointer(this)) }
    fun Connect(): Int = checkHresult(abiICastingController_4(ptr))
    fun Disconnect(): Int = checkHresult(abiICastingController_5(ptr))
    fun Advise(eventHandler: CPointer<*>?, cookie: CPointer<*>?): Int = checkHresult(abiICastingController_6(ptr, eventHandler, cookie))
    fun Advise(eventHandler: CValuesRef<*>?, cookie: CValuesRef<*>?): Int = memScoped { Advise(eventHandler?.getPointer(this), cookie?.getPointer(this)) }
    fun UnAdvise(cookie: UInt): Int = checkHresult(abiICastingController_7(ptr, cookie))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0a56423u, 0xa664u, 0x4fbdu, 0x8b43409a45e8d9a1uL)
    }
}

interface ICastingControllerImpl {
    fun Initialize(castingEngine: COpaquePointer?, castingSource: COpaquePointer?): Int
    fun Connect(): Int
    fun Disconnect(): Int
    fun Advise(eventHandler: COpaquePointer?, cookie: COpaquePointer?): Int
    fun UnAdvise(cookie: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0a56423u, 0xa664u, 0x4fbdu, 0x8b43409a45e8d9a1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf0a56423u, 0xa664u, 0x4fbdu, 0x8b43409a45e8d9a1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICastingControllerImpl).Initialize(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICastingControllerImpl).Connect() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICastingControllerImpl).Disconnect() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICastingControllerImpl).Advise(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICastingControllerImpl).UnAdvise(a0) } },
            ))
        }
    }
}

private fun abiICastingEventHandler_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICastingEventHandler_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class ICastingEventHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnStateChanged(newState: Int): Int = checkHresult(abiICastingEventHandler_3(ptr, newState))
    fun OnError(errorStatus: Int, errorMessage: CPointer<*>?): Int = checkHresult(abiICastingEventHandler_4(ptr, errorStatus, errorMessage))
    fun OnError(errorStatus: Int, errorMessage: CValuesRef<*>?): Int = memScoped { OnError(errorStatus, errorMessage?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc79a6cb7u, 0xbebdu, 0x47a6u, 0xa2ad4d45ad79c7bcuL)
    }
}

interface ICastingEventHandlerImpl {
    fun OnStateChanged(newState: Int): Int
    fun OnError(errorStatus: Int, errorMessage: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc79a6cb7u, 0xbebdu, 0x47a6u, 0xa2ad4d45ad79c7bcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc79a6cb7u, 0xbebdu, 0x47a6u, 0xa2ad4d45ad79c7bcuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICastingEventHandlerImpl).OnStateChanged(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICastingEventHandlerImpl).OnError(a0, a1) } },
            ))
        }
    }
}

private fun abiICastingSourceInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICastingSourceInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICastingSourceInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetController(controller: CPointer<*>?): Int = checkHresult(abiICastingSourceInfo_3(ptr, controller))
    fun GetController(controller: CValuesRef<*>?): Int = memScoped { GetController(controller?.getPointer(this)) }
    fun GetProperties(props: CPointer<*>?): Int = checkHresult(abiICastingSourceInfo_4(ptr, props))
    fun GetProperties(props: CValuesRef<*>?): Int = memScoped { GetProperties(props?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45101ab7u, 0x7c3au, 0x4bceu, 0x950012c09024b298uL)
    }
}

interface ICastingSourceInfoImpl {
    fun GetController(controller: COpaquePointer?): Int
    fun GetProperties(props: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45101ab7u, 0x7c3au, 0x4bceu, 0x950012c09024b298uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x45101ab7u, 0x7c3au, 0x4bceu, 0x950012c09024b298uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICastingSourceInfoImpl).GetController(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICastingSourceInfoImpl).GetProperties(a0) } },
            ))
        }
    }
}

private fun abiICoreInputInterop_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreInputInterop_4(self: COpaquePointer?, a0: UByte): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ICoreInputInterop(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetInputSource(value0: CPointer<*>?): Int = checkHresult(abiICoreInputInterop_3(ptr, value0))
    fun SetInputSource(value0: CValuesRef<*>?): Int = memScoped { SetInputSource(value0?.getPointer(this)) }
    fun put_MessageHandled(value0: UByte): Int = checkHresult(abiICoreInputInterop_4(ptr, value0))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40bfe3e3u, 0xb75au, 0x4479u, 0xac96475365749bb8uL)
    }
}

interface ICoreInputInteropImpl {
    fun SetInputSource(value0: COpaquePointer?): Int
    fun put_MessageHandled(value0: UByte): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40bfe3e3u, 0xb75au, 0x4479u, 0xac96475365749bb8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x40bfe3e3u, 0xb75au, 0x4479u, 0xac96475365749bb8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICoreInputInteropImpl).SetInputSource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UByte -> implemented(self) { (it as ICoreInputInteropImpl).put_MessageHandled(a0) } },
            ))
        }
    }
}

private fun abiICoreInputInterop2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreInputInterop2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class ICoreInputInterop2(ptr: COpaquePointer) : IInspectable(ptr) {
    fun get_WindowHandle(window: CPointer<*>?): Int = checkHresult(abiICoreInputInterop2_6(ptr, window))
    fun get_WindowHandle(window: CValuesRef<*>?): Int = memScoped { get_WindowHandle(window?.getPointer(this)) }
    fun ChangeHostingContext(newParentWindow: CPointer<*>?, newViewInstanceId: UInt): Int = checkHresult(abiICoreInputInterop2_7(ptr, newParentWindow, newViewInstanceId))
    fun ChangeHostingContext(newParentWindow: CValuesRef<*>?, newViewInstanceId: UInt): Int = memScoped { ChangeHostingContext(newParentWindow?.getPointer(this), newViewInstanceId) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8a2acd7u, 0xa0f0u, 0x40eeu, 0x8ee7c82f59cc5cd4uL)
    }
}

interface ICoreInputInterop2Impl : IInspectableImpl {
    fun get_WindowHandle(window: COpaquePointer?): Int
    fun ChangeHostingContext(newParentWindow: COpaquePointer?, newViewInstanceId: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8a2acd7u, 0xa0f0u, 0x40eeu, 0x8ee7c82f59cc5cd4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb8a2acd7u, 0xa0f0u, 0x40eeu, 0x8ee7c82f59cc5cd4uL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICoreInputInterop2Impl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICoreInputInterop2Impl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICoreInputInterop2Impl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICoreInputInterop2Impl).get_WindowHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ICoreInputInterop2Impl).ChangeHostingContext(a0, a1) } },
            ))
        }
    }
}

private fun abiICoreWindowAdapterInterop_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowAdapterInterop_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowAdapterInterop_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowAdapterInterop_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowAdapterInterop_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowAdapterInterop_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowAdapterInterop_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowAdapterInterop_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICoreWindowAdapterInterop(ptr: COpaquePointer) : IInspectable(ptr) {
    fun get_AppActivationClientAdapter(value0: CPointer<*>?): Int = checkHresult(abiICoreWindowAdapterInterop_6(ptr, value0))
    fun get_AppActivationClientAdapter(value0: CValuesRef<*>?): Int = memScoped { get_AppActivationClientAdapter(value0?.getPointer(this)) }
    fun get_ApplicationViewClientAdapter(value0: CPointer<*>?): Int = checkHresult(abiICoreWindowAdapterInterop_7(ptr, value0))
    fun get_ApplicationViewClientAdapter(value0: CValuesRef<*>?): Int = memScoped { get_ApplicationViewClientAdapter(value0?.getPointer(this)) }
    fun get_CoreApplicationViewClientAdapter(value0: CPointer<*>?): Int = checkHresult(abiICoreWindowAdapterInterop_8(ptr, value0))
    fun get_CoreApplicationViewClientAdapter(value0: CValuesRef<*>?): Int = memScoped { get_CoreApplicationViewClientAdapter(value0?.getPointer(this)) }
    fun get_HoloViewClientAdapter(value0: CPointer<*>?): Int = checkHresult(abiICoreWindowAdapterInterop_9(ptr, value0))
    fun get_HoloViewClientAdapter(value0: CValuesRef<*>?): Int = memScoped { get_HoloViewClientAdapter(value0?.getPointer(this)) }
    fun get_PositionerClientAdapter(value0: CPointer<*>?): Int = checkHresult(abiICoreWindowAdapterInterop_10(ptr, value0))
    fun get_PositionerClientAdapter(value0: CValuesRef<*>?): Int = memScoped { get_PositionerClientAdapter(value0?.getPointer(this)) }
    fun get_SystemNavigationClientAdapter(value0: CPointer<*>?): Int = checkHresult(abiICoreWindowAdapterInterop_11(ptr, value0))
    fun get_SystemNavigationClientAdapter(value0: CValuesRef<*>?): Int = memScoped { get_SystemNavigationClientAdapter(value0?.getPointer(this)) }
    fun get_TitleBarClientAdapter(value0: CPointer<*>?): Int = checkHresult(abiICoreWindowAdapterInterop_12(ptr, value0))
    fun get_TitleBarClientAdapter(value0: CValuesRef<*>?): Int = memScoped { get_TitleBarClientAdapter(value0?.getPointer(this)) }
    fun SetWindowClientAdapter(value0: CPointer<*>?): Int = checkHresult(abiICoreWindowAdapterInterop_13(ptr, value0))
    fun SetWindowClientAdapter(value0: CValuesRef<*>?): Int = memScoped { SetWindowClientAdapter(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7a5b6fd1u, 0xcd73u, 0x4b6cu, 0x9cf42e869eaf470auL)
    }
}

interface ICoreWindowAdapterInteropImpl : IInspectableImpl {
    fun get_AppActivationClientAdapter(value0: COpaquePointer?): Int
    fun get_ApplicationViewClientAdapter(value0: COpaquePointer?): Int
    fun get_CoreApplicationViewClientAdapter(value0: COpaquePointer?): Int
    fun get_HoloViewClientAdapter(value0: COpaquePointer?): Int
    fun get_PositionerClientAdapter(value0: COpaquePointer?): Int
    fun get_SystemNavigationClientAdapter(value0: COpaquePointer?): Int
    fun get_TitleBarClientAdapter(value0: COpaquePointer?): Int
    fun SetWindowClientAdapter(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7a5b6fd1u, 0xcd73u, 0x4b6cu, 0x9cf42e869eaf470auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7a5b6fd1u, 0xcd73u, 0x4b6cu, 0x9cf42e869eaf470auL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICoreWindowAdapterInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICoreWindowAdapterInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICoreWindowAdapterInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICoreWindowAdapterInteropImpl).get_AppActivationClientAdapter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICoreWindowAdapterInteropImpl).get_ApplicationViewClientAdapter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICoreWindowAdapterInteropImpl).get_CoreApplicationViewClientAdapter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICoreWindowAdapterInteropImpl).get_HoloViewClientAdapter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICoreWindowAdapterInteropImpl).get_PositionerClientAdapter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICoreWindowAdapterInteropImpl).get_SystemNavigationClientAdapter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICoreWindowAdapterInteropImpl).get_TitleBarClientAdapter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICoreWindowAdapterInteropImpl).SetWindowClientAdapter(a0) } },
            ))
        }
    }
}

private fun abiICoreWindowComponentInterop_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiICoreWindowComponentInterop_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICoreWindowComponentInterop(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ConfigureComponentInput(hostViewInstanceId: UInt, hwndHost: CPointer<*>?, inputSourceVisual: CPointer<*>?): Int = checkHresult(abiICoreWindowComponentInterop_3(ptr, hostViewInstanceId, hwndHost, inputSourceVisual))
    fun ConfigureComponentInput(hostViewInstanceId: UInt, hwndHost: CValuesRef<*>?, inputSourceVisual: CValuesRef<*>?): Int = memScoped { ConfigureComponentInput(hostViewInstanceId, hwndHost?.getPointer(this), inputSourceVisual?.getPointer(this)) }
    fun GetViewInstanceId(componentViewInstanceId: CPointer<*>?): Int = checkHresult(abiICoreWindowComponentInterop_4(ptr, componentViewInstanceId))
    fun GetViewInstanceId(componentViewInstanceId: CValuesRef<*>?): Int = memScoped { GetViewInstanceId(componentViewInstanceId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x576ab31u, 0xa310u, 0x4c40u, 0xba31fd37e0298dfauL)
    }
}

interface ICoreWindowComponentInteropImpl {
    fun ConfigureComponentInput(hostViewInstanceId: UInt, hwndHost: COpaquePointer?, inputSourceVisual: COpaquePointer?): Int
    fun GetViewInstanceId(componentViewInstanceId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x576ab31u, 0xa310u, 0x4c40u, 0xba31fd37e0298dfauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x576ab31u, 0xa310u, 0x4c40u, 0xba31fd37e0298dfauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICoreWindowComponentInteropImpl).ConfigureComponentInput(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICoreWindowComponentInteropImpl).GetViewInstanceId(a0) } },
            ))
        }
    }
}

private fun abiICoreWindowInterop_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWindowInterop_4(self: COpaquePointer?, a0: UByte): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ICoreWindowInterop(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_WindowHandle(hwnd: CPointer<*>?): Int = checkHresult(abiICoreWindowInterop_3(ptr, hwnd))
    fun get_WindowHandle(hwnd: CValuesRef<*>?): Int = memScoped { get_WindowHandle(hwnd?.getPointer(this)) }
    fun put_MessageHandled(value0: UByte): Int = checkHresult(abiICoreWindowInterop_4(ptr, value0))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45d64a29u, 0xa63eu, 0x4cb6u, 0xb4985781d298cb4fuL)
    }
}

interface ICoreWindowInteropImpl {
    fun get_WindowHandle(hwnd: COpaquePointer?): Int
    fun put_MessageHandled(value0: UByte): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45d64a29u, 0xa63eu, 0x4cb6u, 0xb4985781d298cb4fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x45d64a29u, 0xa63eu, 0x4cb6u, 0xb4985781d298cb4fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICoreWindowInteropImpl).get_WindowHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UByte -> implemented(self) { (it as ICoreWindowInteropImpl).put_MessageHandled(a0) } },
            ))
        }
    }
}

private fun abiICorrelationVectorInformation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorrelationVectorInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorrelationVectorInformation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICorrelationVectorInformation(ptr: COpaquePointer) : IInspectable(ptr) {
    fun get_LastCorrelationVectorForThread(cv: CPointer<*>?): Int = checkHresult(abiICorrelationVectorInformation_6(ptr, cv))
    fun get_LastCorrelationVectorForThread(cv: CValuesRef<*>?): Int = memScoped { get_LastCorrelationVectorForThread(cv?.getPointer(this)) }
    fun get_NextCorrelationVectorForThread(cv: CPointer<*>?): Int = checkHresult(abiICorrelationVectorInformation_7(ptr, cv))
    fun get_NextCorrelationVectorForThread(cv: CValuesRef<*>?): Int = memScoped { get_NextCorrelationVectorForThread(cv?.getPointer(this)) }
    fun put_NextCorrelationVectorForThread(cv: CPointer<*>?): Int = checkHresult(abiICorrelationVectorInformation_8(ptr, cv))
    fun put_NextCorrelationVectorForThread(cv: CValuesRef<*>?): Int = memScoped { put_NextCorrelationVectorForThread(cv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x83c78b3cu, 0xd88bu, 0x4950u, 0xaa6e22b8d22aabd3uL)
    }
}

interface ICorrelationVectorInformationImpl : IInspectableImpl {
    fun get_LastCorrelationVectorForThread(cv: COpaquePointer?): Int
    fun get_NextCorrelationVectorForThread(cv: COpaquePointer?): Int
    fun put_NextCorrelationVectorForThread(cv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x83c78b3cu, 0xd88bu, 0x4950u, 0xaa6e22b8d22aabd3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x83c78b3cu, 0xd88bu, 0x4950u, 0xaa6e22b8d22aabd3uL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorrelationVectorInformationImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorrelationVectorInformationImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorrelationVectorInformationImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorrelationVectorInformationImpl).get_LastCorrelationVectorForThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorrelationVectorInformationImpl).get_NextCorrelationVectorForThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorrelationVectorInformationImpl).put_NextCorrelationVectorForThread(a0) } },
            ))
        }
    }
}

private fun abiICorrelationVectorSource_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICorrelationVectorSource(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_CorrelationVector(cv: CPointer<*>?): Int = checkHresult(abiICorrelationVectorSource_3(ptr, cv))
    fun get_CorrelationVector(cv: CValuesRef<*>?): Int = memScoped { get_CorrelationVector(cv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x152b8a3bu, 0xb9b9u, 0x4685u, 0xb56e974847bc7545uL)
    }
}

interface ICorrelationVectorSourceImpl {
    fun get_CorrelationVector(cv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x152b8a3bu, 0xb9b9u, 0x4685u, 0xb56e974847bc7545uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x152b8a3bu, 0xb9b9u, 0x4685u, 0xb56e974847bc7545uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorrelationVectorSourceImpl).get_CorrelationVector(a0) } },
            ))
        }
    }
}

private fun abiIDragDropManagerInterop_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IDragDropManagerInterop(ptr: COpaquePointer) : IInspectable(ptr) {
    fun GetForWindow(hwnd: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIDragDropManagerInterop_6(ptr, hwnd, riid, ppv))
    fun GetForWindow(hwnd: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetForWindow(hwnd?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ad8cba7u, 0x4c01u, 0x4dacu, 0x9074827894292d63uL)
    }
}

interface IDragDropManagerInteropImpl : IInspectableImpl {
    fun GetForWindow(hwnd: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ad8cba7u, 0x4c01u, 0x4dacu, 0x9074827894292d63uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5ad8cba7u, 0x4c01u, 0x4dacu, 0x9074827894292d63uL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDragDropManagerInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDragDropManagerInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDragDropManagerInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDragDropManagerInteropImpl).GetForWindow(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIHolographicSpaceInterop_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IHolographicSpaceInterop(ptr: COpaquePointer) : IInspectable(ptr) {
    fun CreateForWindow(window: CPointer<*>?, riid: CPointer<*>?, holographicSpace: CPointer<*>?): Int = checkHresult(abiIHolographicSpaceInterop_6(ptr, window, riid, holographicSpace))
    fun CreateForWindow(window: CValuesRef<*>?, riid: CValuesRef<*>?, holographicSpace: CValuesRef<*>?): Int = memScoped { CreateForWindow(window?.getPointer(this), riid?.getPointer(this), holographicSpace?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c4ee536u, 0x6a98u, 0x4b86u, 0xa170587013d6fd4buL)
    }
}

interface IHolographicSpaceInteropImpl : IInspectableImpl {
    fun CreateForWindow(window: COpaquePointer?, riid: COpaquePointer?, holographicSpace: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c4ee536u, 0x6a98u, 0x4b86u, 0xa170587013d6fd4buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5c4ee536u, 0x6a98u, 0x4b86u, 0xa170587013d6fd4buL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IHolographicSpaceInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHolographicSpaceInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHolographicSpaceInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IHolographicSpaceInteropImpl).CreateForWindow(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIInputPaneInterop_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IInputPaneInterop(ptr: COpaquePointer) : IInspectable(ptr) {
    fun GetForWindow(appWindow: CPointer<*>?, riid: CPointer<*>?, inputPane: CPointer<*>?): Int = checkHresult(abiIInputPaneInterop_6(ptr, appWindow, riid, inputPane))
    fun GetForWindow(appWindow: CValuesRef<*>?, riid: CValuesRef<*>?, inputPane: CValuesRef<*>?): Int = memScoped { GetForWindow(appWindow?.getPointer(this), riid?.getPointer(this), inputPane?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75cf2c57u, 0x9195u, 0x4931u, 0x8332f0b409e916afuL)
    }
}

interface IInputPaneInteropImpl : IInspectableImpl {
    fun GetForWindow(appWindow: COpaquePointer?, riid: COpaquePointer?, inputPane: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75cf2c57u, 0x9195u, 0x4931u, 0x8332f0b409e916afuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x75cf2c57u, 0x9195u, 0x4931u, 0x8332f0b409e916afuL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInputPaneInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInputPaneInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInputPaneInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IInputPaneInteropImpl).GetForWindow(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIInspectable_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInspectable_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInspectable_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IInspectable(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetIids(iidCount: CPointer<*>?, iids: CPointer<*>?): Int = checkHresult(abiIInspectable_3(ptr, iidCount, iids))
    fun GetIids(iidCount: CValuesRef<*>?, iids: CValuesRef<*>?): Int = memScoped { GetIids(iidCount?.getPointer(this), iids?.getPointer(this)) }
    fun GetRuntimeClassName(className: CPointer<*>?): Int = checkHresult(abiIInspectable_4(ptr, className))
    fun GetRuntimeClassName(className: CValuesRef<*>?): Int = memScoped { GetRuntimeClassName(className?.getPointer(this)) }
    fun GetTrustLevel(trustLevel: CPointer<*>?): Int = checkHresult(abiIInspectable_5(ptr, trustLevel))
    fun GetTrustLevel(trustLevel: CValuesRef<*>?): Int = memScoped { GetTrustLevel(trustLevel?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)
    }
}

interface IInspectableImpl {
    fun GetIids(iidCount: COpaquePointer?, iids: COpaquePointer?): Int
    fun GetRuntimeClassName(className: COpaquePointer?): Int
    fun GetTrustLevel(trustLevel: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInspectableImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInspectableImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInspectableImpl).GetTrustLevel(a0) } },
            ))
        }
    }
}

private fun abiILanguageExceptionErrorInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ILanguageExceptionErrorInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetLanguageException(languageException: CPointer<*>?): Int = checkHresult(abiILanguageExceptionErrorInfo_3(ptr, languageException))
    fun GetLanguageException(languageException: CValuesRef<*>?): Int = memScoped { GetLanguageException(languageException?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a2dbf3u, 0xdf83u, 0x116cu, 0x9460812abf6e07duL)
    }
}

interface ILanguageExceptionErrorInfoImpl {
    fun GetLanguageException(languageException: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a2dbf3u, 0xdf83u, 0x116cu, 0x9460812abf6e07duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4a2dbf3u, 0xdf83u, 0x116cu, 0x9460812abf6e07duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILanguageExceptionErrorInfoImpl).GetLanguageException(a0) } },
            ))
        }
    }
}

private fun abiILanguageExceptionErrorInfo2_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILanguageExceptionErrorInfo2_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILanguageExceptionErrorInfo2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ILanguageExceptionErrorInfo2(ptr: COpaquePointer) : ILanguageExceptionErrorInfo(ptr) {
    fun GetPreviousLanguageExceptionErrorInfo(previousLanguageExceptionErrorInfo: CPointer<*>?): Int = checkHresult(abiILanguageExceptionErrorInfo2_4(ptr, previousLanguageExceptionErrorInfo))
    fun GetPreviousLanguageExceptionErrorInfo(previousLanguageExceptionErrorInfo: CValuesRef<*>?): Int = memScoped { GetPreviousLanguageExceptionErrorInfo(previousLanguageExceptionErrorInfo?.getPointer(this)) }
    fun CapturePropagationContext(languageException: CPointer<*>?): Int = checkHresult(abiILanguageExceptionErrorInfo2_5(ptr, languageException))
    fun CapturePropagationContext(languageException: CValuesRef<*>?): Int = memScoped { CapturePropagationContext(languageException?.getPointer(this)) }
    fun GetPropagationContextHead(propagatedLanguageExceptionErrorInfoHead: CPointer<*>?): Int = checkHresult(abiILanguageExceptionErrorInfo2_6(ptr, propagatedLanguageExceptionErrorInfoHead))
    fun GetPropagationContextHead(propagatedLanguageExceptionErrorInfoHead: CValuesRef<*>?): Int = memScoped { GetPropagationContextHead(propagatedLanguageExceptionErrorInfoHead?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5746e5c4u, 0x5b97u, 0x424cu, 0xb6202822915734dduL)
    }
}

interface ILanguageExceptionErrorInfo2Impl : ILanguageExceptionErrorInfoImpl {
    fun GetPreviousLanguageExceptionErrorInfo(previousLanguageExceptionErrorInfo: COpaquePointer?): Int
    fun CapturePropagationContext(languageException: COpaquePointer?): Int
    fun GetPropagationContextHead(propagatedLanguageExceptionErrorInfoHead: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5746e5c4u, 0x5b97u, 0x424cu, 0xb6202822915734dduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5746e5c4u, 0x5b97u, 0x424cu, 0xb6202822915734dduL), guidOf(0x4a2dbf3u, 0xdf83u, 0x116cu, 0x9460812abf6e07duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILanguageExceptionErrorInfo2Impl).GetLanguageException(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILanguageExceptionErrorInfo2Impl).GetPreviousLanguageExceptionErrorInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILanguageExceptionErrorInfo2Impl).CapturePropagationContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILanguageExceptionErrorInfo2Impl).GetPropagationContextHead(a0) } },
            ))
        }
    }
}

private fun abiILanguageExceptionStackBackTrace_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class ILanguageExceptionStackBackTrace(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetStackBackTrace(maxFramesToCapture: UInt, stackBackTrace: CPointer<*>?, framesCaptured: CPointer<*>?): Int = checkHresult(abiILanguageExceptionStackBackTrace_3(ptr, maxFramesToCapture, stackBackTrace, framesCaptured))
    fun GetStackBackTrace(maxFramesToCapture: UInt, stackBackTrace: CValuesRef<*>?, framesCaptured: CValuesRef<*>?): Int = memScoped { GetStackBackTrace(maxFramesToCapture, stackBackTrace?.getPointer(this), framesCaptured?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcbe53fb5u, 0xf967u, 0x4258u, 0x8d3442f5e25833deuL)
    }
}

interface ILanguageExceptionStackBackTraceImpl {
    fun GetStackBackTrace(maxFramesToCapture: UInt, stackBackTrace: COpaquePointer?, framesCaptured: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcbe53fb5u, 0xf967u, 0x4258u, 0x8d3442f5e25833deuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcbe53fb5u, 0xf967u, 0x4258u, 0x8d3442f5e25833deuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ILanguageExceptionStackBackTraceImpl).GetStackBackTrace(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiILanguageExceptionTransform_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ILanguageExceptionTransform(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetTransformedRestrictedErrorInfo(restrictedErrorInfo: CPointer<*>?): Int = checkHresult(abiILanguageExceptionTransform_3(ptr, restrictedErrorInfo))
    fun GetTransformedRestrictedErrorInfo(restrictedErrorInfo: CValuesRef<*>?): Int = memScoped { GetTransformedRestrictedErrorInfo(restrictedErrorInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfeb5a271u, 0xa6cdu, 0x45ceu, 0x880a696706badc65uL)
    }
}

interface ILanguageExceptionTransformImpl {
    fun GetTransformedRestrictedErrorInfo(restrictedErrorInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfeb5a271u, 0xa6cdu, 0x45ceu, 0x880a696706badc65uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfeb5a271u, 0xa6cdu, 0x45ceu, 0x880a696706badc65uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILanguageExceptionTransformImpl).GetTransformedRestrictedErrorInfo(a0) } },
            ))
        }
    }
}

private fun abiIMemoryBufferByteAccess_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IMemoryBufferByteAccess(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetBuffer(value0: CPointer<*>?, capacity: CPointer<*>?): Int = checkHresult(abiIMemoryBufferByteAccess_3(ptr, value0, capacity))
    fun GetBuffer(value0: CValuesRef<*>?, capacity: CValuesRef<*>?): Int = memScoped { GetBuffer(value0?.getPointer(this), capacity?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b0d3235u, 0x4dbau, 0x4d44u, 0x865e8f1d0e4fd04duL)
    }
}

interface IMemoryBufferByteAccessImpl {
    fun GetBuffer(value0: COpaquePointer?, capacity: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b0d3235u, 0x4dbau, 0x4d44u, 0x865e8f1d0e4fd04duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5b0d3235u, 0x4dbau, 0x4d44u, 0x865e8f1d0e4fd04duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMemoryBufferByteAccessImpl).GetBuffer(a0, a1) } },
            ))
        }
    }
}

private fun abiIMessageDispatcher_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IMessageDispatcher(ptr: COpaquePointer) : IInspectable(ptr) {
    fun PumpMessages(): Int = checkHresult(abiIMessageDispatcher_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5f84c8fu, 0xcfd0u, 0x4cd6u, 0xb66bc5d26ff1689duL)
    }
}

interface IMessageDispatcherImpl : IInspectableImpl {
    fun PumpMessages(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5f84c8fu, 0xcfd0u, 0x4cd6u, 0xb66bc5d26ff1689duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf5f84c8fu, 0xcfd0u, 0x4cd6u, 0xb66bc5d26ff1689duL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMessageDispatcherImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMessageDispatcherImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMessageDispatcherImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMessageDispatcherImpl).PumpMessages() } },
            ))
        }
    }
}

private fun abiIPlayToManagerInterop_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPlayToManagerInterop_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPlayToManagerInterop(ptr: COpaquePointer) : IInspectable(ptr) {
    fun GetForWindow(appWindow: CPointer<*>?, riid: CPointer<*>?, playToManager: CPointer<*>?): Int = checkHresult(abiIPlayToManagerInterop_6(ptr, appWindow, riid, playToManager))
    fun GetForWindow(appWindow: CValuesRef<*>?, riid: CValuesRef<*>?, playToManager: CValuesRef<*>?): Int = memScoped { GetForWindow(appWindow?.getPointer(this), riid?.getPointer(this), playToManager?.getPointer(this)) }
    fun ShowPlayToUIForWindow(appWindow: CPointer<*>?): Int = checkHresult(abiIPlayToManagerInterop_7(ptr, appWindow))
    fun ShowPlayToUIForWindow(appWindow: CValuesRef<*>?): Int = memScoped { ShowPlayToUIForWindow(appWindow?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24394699u, 0x1f2cu, 0x4eb3u, 0x8cd70ec1da42a540uL)
    }
}

interface IPlayToManagerInteropImpl : IInspectableImpl {
    fun GetForWindow(appWindow: COpaquePointer?, riid: COpaquePointer?, playToManager: COpaquePointer?): Int
    fun ShowPlayToUIForWindow(appWindow: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24394699u, 0x1f2cu, 0x4eb3u, 0x8cd70ec1da42a540uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x24394699u, 0x1f2cu, 0x4eb3u, 0x8cd70ec1da42a540uL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPlayToManagerInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPlayToManagerInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPlayToManagerInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPlayToManagerInteropImpl).GetForWindow(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPlayToManagerInteropImpl).ShowPlayToUIForWindow(a0) } },
            ))
        }
    }
}

private fun abiIRestrictedErrorInfo_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIRestrictedErrorInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRestrictedErrorInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetErrorDetails(description: CPointer<*>?, error: CPointer<*>?, restrictedDescription: CPointer<*>?, capabilitySid: CPointer<*>?): Int = checkHresult(abiIRestrictedErrorInfo_3(ptr, description, error, restrictedDescription, capabilitySid))
    fun GetErrorDetails(description: CValuesRef<*>?, error: CValuesRef<*>?, restrictedDescription: CValuesRef<*>?, capabilitySid: CValuesRef<*>?): Int = memScoped { GetErrorDetails(description?.getPointer(this), error?.getPointer(this), restrictedDescription?.getPointer(this), capabilitySid?.getPointer(this)) }
    fun GetReference(reference: CPointer<*>?): Int = checkHresult(abiIRestrictedErrorInfo_4(ptr, reference))
    fun GetReference(reference: CValuesRef<*>?): Int = memScoped { GetReference(reference?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82ba7092u, 0x4c88u, 0x427du, 0xa7bc16dd93feb67euL)
    }
}

interface IRestrictedErrorInfoImpl {
    fun GetErrorDetails(description: COpaquePointer?, error: COpaquePointer?, restrictedDescription: COpaquePointer?, capabilitySid: COpaquePointer?): Int
    fun GetReference(reference: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82ba7092u, 0x4c88u, 0x427du, 0xa7bc16dd93feb67euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x82ba7092u, 0x4c88u, 0x427du, 0xa7bc16dd93feb67euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IRestrictedErrorInfoImpl).GetErrorDetails(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRestrictedErrorInfoImpl).GetReference(a0) } },
            ))
        }
    }
}

private fun abiIShareWindowCommandEventArgsInterop_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IShareWindowCommandEventArgsInterop(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetWindow(value0: CPointer<*>?): Int = checkHresult(abiIShareWindowCommandEventArgsInterop_3(ptr, value0))
    fun GetWindow(value0: CValuesRef<*>?): Int = memScoped { GetWindow(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6571a721u, 0x643du, 0x43d4u, 0xaca46b6f5f30f1aduL)
    }
}

interface IShareWindowCommandEventArgsInteropImpl {
    fun GetWindow(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6571a721u, 0x643du, 0x43d4u, 0xaca46b6f5f30f1aduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6571a721u, 0x643du, 0x43d4u, 0xaca46b6f5f30f1aduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IShareWindowCommandEventArgsInteropImpl).GetWindow(a0) } },
            ))
        }
    }
}

private fun abiIShareWindowCommandSourceInterop_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IShareWindowCommandSourceInterop(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetForWindow(appWindow: CPointer<*>?, riid: CPointer<*>?, shareWindowCommandSource: CPointer<*>?): Int = checkHresult(abiIShareWindowCommandSourceInterop_3(ptr, appWindow, riid, shareWindowCommandSource))
    fun GetForWindow(appWindow: CValuesRef<*>?, riid: CValuesRef<*>?, shareWindowCommandSource: CValuesRef<*>?): Int = memScoped { GetForWindow(appWindow?.getPointer(this), riid?.getPointer(this), shareWindowCommandSource?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x461a191fu, 0x8424u, 0x43a6u, 0xa0fa3451a22f56abuL)
    }
}

interface IShareWindowCommandSourceInteropImpl {
    fun GetForWindow(appWindow: COpaquePointer?, riid: COpaquePointer?, shareWindowCommandSource: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x461a191fu, 0x8424u, 0x43a6u, 0xa0fa3451a22f56abuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x461a191fu, 0x8424u, 0x43a6u, 0xa0fa3451a22f56abuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IShareWindowCommandSourceInteropImpl).GetForWindow(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISpatialInteractionManagerInterop_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ISpatialInteractionManagerInterop(ptr: COpaquePointer) : IInspectable(ptr) {
    fun GetForWindow(window: CPointer<*>?, riid: CPointer<*>?, spatialInteractionManager: CPointer<*>?): Int = checkHresult(abiISpatialInteractionManagerInterop_6(ptr, window, riid, spatialInteractionManager))
    fun GetForWindow(window: CValuesRef<*>?, riid: CValuesRef<*>?, spatialInteractionManager: CValuesRef<*>?): Int = memScoped { GetForWindow(window?.getPointer(this), riid?.getPointer(this), spatialInteractionManager?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c4ee536u, 0x6a98u, 0x4b86u, 0xa170587013d6fd4buL)
    }
}

interface ISpatialInteractionManagerInteropImpl : IInspectableImpl {
    fun GetForWindow(window: COpaquePointer?, riid: COpaquePointer?, spatialInteractionManager: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c4ee536u, 0x6a98u, 0x4b86u, 0xa170587013d6fd4buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5c4ee536u, 0x6a98u, 0x4b86u, 0xa170587013d6fd4buL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpatialInteractionManagerInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialInteractionManagerInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialInteractionManagerInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpatialInteractionManagerInteropImpl).GetForWindow(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISystemMediaTransportControlsInterop_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ISystemMediaTransportControlsInterop(ptr: COpaquePointer) : IInspectable(ptr) {
    fun GetForWindow(appWindow: CPointer<*>?, riid: CPointer<*>?, mediaTransportControl: CPointer<*>?): Int = checkHresult(abiISystemMediaTransportControlsInterop_6(ptr, appWindow, riid, mediaTransportControl))
    fun GetForWindow(appWindow: CValuesRef<*>?, riid: CValuesRef<*>?, mediaTransportControl: CValuesRef<*>?): Int = memScoped { GetForWindow(appWindow?.getPointer(this), riid?.getPointer(this), mediaTransportControl?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xddb0472du, 0xc911u, 0x4a1fu, 0x86d9dc3d71a95f5auL)
    }
}

interface ISystemMediaTransportControlsInteropImpl : IInspectableImpl {
    fun GetForWindow(appWindow: COpaquePointer?, riid: COpaquePointer?, mediaTransportControl: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xddb0472du, 0xc911u, 0x4a1fu, 0x86d9dc3d71a95f5auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xddb0472du, 0xc911u, 0x4a1fu, 0x86d9dc3d71a95f5auL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISystemMediaTransportControlsInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMediaTransportControlsInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMediaTransportControlsInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISystemMediaTransportControlsInteropImpl).GetForWindow(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIUIViewSettingsInterop_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IUIViewSettingsInterop(ptr: COpaquePointer) : IInspectable(ptr) {
    fun GetForWindow(hwnd: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIUIViewSettingsInterop_6(ptr, hwnd, riid, ppv))
    fun GetForWindow(hwnd: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetForWindow(hwnd?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3694dbf9u, 0x8f68u, 0x44beu, 0x8ff5195c98ede8a6uL)
    }
}

interface IUIViewSettingsInteropImpl : IInspectableImpl {
    fun GetForWindow(hwnd: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3694dbf9u, 0x8f68u, 0x44beu, 0x8ff5195c98ede8a6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3694dbf9u, 0x8f68u, 0x44beu, 0x8ff5195c98ede8a6uL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIViewSettingsInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIViewSettingsInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIViewSettingsInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIViewSettingsInteropImpl).GetForWindow(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIUserActivityInterop_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IUserActivityInterop(ptr: COpaquePointer) : IInspectable(ptr) {
    fun CreateSessionForWindow(window: CPointer<*>?, iid: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiIUserActivityInterop_6(ptr, window, iid, value0))
    fun CreateSessionForWindow(window: CValuesRef<*>?, iid: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { CreateSessionForWindow(window?.getPointer(this), iid?.getPointer(this), value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ade314du, 0xe0au, 0x40d9u, 0x824c9a088a50059fuL)
    }
}

interface IUserActivityInteropImpl : IInspectableImpl {
    fun CreateSessionForWindow(window: COpaquePointer?, iid: COpaquePointer?, value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ade314du, 0xe0au, 0x40d9u, 0x824c9a088a50059fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1ade314du, 0xe0au, 0x40d9u, 0x824c9a088a50059fuL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUserActivityInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUserActivityInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUserActivityInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUserActivityInteropImpl).CreateSessionForWindow(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIUserActivityRequestManagerInterop_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IUserActivityRequestManagerInterop(ptr: COpaquePointer) : IInspectable(ptr) {
    fun GetForWindow(window: CPointer<*>?, iid: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiIUserActivityRequestManagerInterop_6(ptr, window, iid, value0))
    fun GetForWindow(window: CValuesRef<*>?, iid: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { GetForWindow(window?.getPointer(this), iid?.getPointer(this), value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd69f876u, 0x9699u, 0x4715u, 0x9095e37ea30dfa1buL)
    }
}

interface IUserActivityRequestManagerInteropImpl : IInspectableImpl {
    fun GetForWindow(window: COpaquePointer?, iid: COpaquePointer?, value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd69f876u, 0x9699u, 0x4715u, 0x9095e37ea30dfa1buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdd69f876u, 0x9699u, 0x4715u, 0x9095e37ea30dfa1buL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUserActivityRequestManagerInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUserActivityRequestManagerInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUserActivityRequestManagerInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUserActivityRequestManagerInteropImpl).GetForWindow(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIUserActivitySourceHostInterop_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUserActivitySourceHostInterop(ptr: COpaquePointer) : IInspectable(ptr) {
    fun SetActivitySourceHost(activitySourceHost: CPointer<*>?): Int = checkHresult(abiIUserActivitySourceHostInterop_6(ptr, activitySourceHost))
    fun SetActivitySourceHost(activitySourceHost: CValuesRef<*>?): Int = memScoped { SetActivitySourceHost(activitySourceHost?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc15df8bcu, 0x8844u, 0x487au, 0xb85b7578e0f61419uL)
    }
}

interface IUserActivitySourceHostInteropImpl : IInspectableImpl {
    fun SetActivitySourceHost(activitySourceHost: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc15df8bcu, 0x8844u, 0x487au, 0xb85b7578e0f61419uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc15df8bcu, 0x8844u, 0x487au, 0xb85b7578e0f61419uL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUserActivitySourceHostInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUserActivitySourceHostInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUserActivitySourceHostInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUserActivitySourceHostInteropImpl).SetActivitySourceHost(a0) } },
            ))
        }
    }
}

private fun abiIUserConsentVerifierInterop_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IUserConsentVerifierInterop(ptr: COpaquePointer) : IInspectable(ptr) {
    fun RequestVerificationForWindowAsync(appWindow: CPointer<*>?, message: CPointer<*>?, riid: CPointer<*>?, asyncOperation: CPointer<*>?): Int = checkHresult(abiIUserConsentVerifierInterop_6(ptr, appWindow, message, riid, asyncOperation))
    fun RequestVerificationForWindowAsync(appWindow: CValuesRef<*>?, message: CValuesRef<*>?, riid: CValuesRef<*>?, asyncOperation: CValuesRef<*>?): Int = memScoped { RequestVerificationForWindowAsync(appWindow?.getPointer(this), message?.getPointer(this), riid?.getPointer(this), asyncOperation?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39e050c3u, 0x4e74u, 0x441au, 0x8dc0b81104df949cuL)
    }
}

interface IUserConsentVerifierInteropImpl : IInspectableImpl {
    fun RequestVerificationForWindowAsync(appWindow: COpaquePointer?, message: COpaquePointer?, riid: COpaquePointer?, asyncOperation: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39e050c3u, 0x4e74u, 0x441au, 0x8dc0b81104df949cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x39e050c3u, 0x4e74u, 0x441au, 0x8dc0b81104df949cuL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUserConsentVerifierInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUserConsentVerifierInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUserConsentVerifierInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUserConsentVerifierInteropImpl).RequestVerificationForWindowAsync(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWeakReference_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWeakReference(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Resolve(riid: CPointer<*>?, objectReference: CPointer<*>?): Int = checkHresult(abiIWeakReference_3(ptr, riid, objectReference))
    fun Resolve(riid: CValuesRef<*>?, objectReference: CValuesRef<*>?): Int = memScoped { Resolve(riid?.getPointer(this), objectReference?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x37u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IWeakReferenceImpl {
    fun Resolve(riid: COpaquePointer?, objectReference: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x37u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x37u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWeakReferenceImpl).Resolve(a0, a1) } },
            ))
        }
    }
}

private fun abiIWeakReferenceSource_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWeakReferenceSource(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetWeakReference(weakReference: CPointer<*>?): Int = checkHresult(abiIWeakReferenceSource_3(ptr, weakReference))
    fun GetWeakReference(weakReference: CValuesRef<*>?): Int = memScoped { GetWeakReference(weakReference?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IWeakReferenceSourceImpl {
    fun GetWeakReference(weakReference: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x38u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWeakReferenceSourceImpl).GetWeakReference(a0) } },
            ))
        }
    }
}

private fun abiIWebAuthenticationCoreManagerInterop_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIWebAuthenticationCoreManagerInterop_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

open class IWebAuthenticationCoreManagerInterop(ptr: COpaquePointer) : IInspectable(ptr) {
    fun RequestTokenForWindowAsync(appWindow: CPointer<*>?, request: CPointer<*>?, riid: CPointer<*>?, asyncInfo: CPointer<*>?): Int = checkHresult(abiIWebAuthenticationCoreManagerInterop_6(ptr, appWindow, request, riid, asyncInfo))
    fun RequestTokenForWindowAsync(appWindow: CValuesRef<*>?, request: CValuesRef<*>?, riid: CValuesRef<*>?, asyncInfo: CValuesRef<*>?): Int = memScoped { RequestTokenForWindowAsync(appWindow?.getPointer(this), request?.getPointer(this), riid?.getPointer(this), asyncInfo?.getPointer(this)) }
    fun RequestTokenWithWebAccountForWindowAsync(appWindow: CPointer<*>?, request: CPointer<*>?, webAccount: CPointer<*>?, riid: CPointer<*>?, asyncInfo: CPointer<*>?): Int = checkHresult(abiIWebAuthenticationCoreManagerInterop_7(ptr, appWindow, request, webAccount, riid, asyncInfo))
    fun RequestTokenWithWebAccountForWindowAsync(appWindow: CValuesRef<*>?, request: CValuesRef<*>?, webAccount: CValuesRef<*>?, riid: CValuesRef<*>?, asyncInfo: CValuesRef<*>?): Int = memScoped { RequestTokenWithWebAccountForWindowAsync(appWindow?.getPointer(this), request?.getPointer(this), webAccount?.getPointer(this), riid?.getPointer(this), asyncInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4b8e804u, 0x811eu, 0x4436u, 0xb69c44cb67b72084uL)
    }
}

interface IWebAuthenticationCoreManagerInteropImpl : IInspectableImpl {
    fun RequestTokenForWindowAsync(appWindow: COpaquePointer?, request: COpaquePointer?, riid: COpaquePointer?, asyncInfo: COpaquePointer?): Int
    fun RequestTokenWithWebAccountForWindowAsync(appWindow: COpaquePointer?, request: COpaquePointer?, webAccount: COpaquePointer?, riid: COpaquePointer?, asyncInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4b8e804u, 0x811eu, 0x4436u, 0xb69c44cb67b72084uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf4b8e804u, 0x811eu, 0x4436u, 0xb69c44cb67b72084uL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWebAuthenticationCoreManagerInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWebAuthenticationCoreManagerInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWebAuthenticationCoreManagerInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWebAuthenticationCoreManagerInteropImpl).RequestTokenForWindowAsync(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWebAuthenticationCoreManagerInteropImpl).RequestTokenWithWebAccountForWindowAsync(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

typealias RO_ERROR_REPORTING_FLAGS = Int

const val RO_ERROR_REPORTING_NONE: Int = 0

const val RO_ERROR_REPORTING_SUPPRESSEXCEPTIONS: Int = 1

const val RO_ERROR_REPORTING_FORCEEXCEPTIONS: Int = 2

const val RO_ERROR_REPORTING_USESETERRORINFO: Int = 4

const val RO_ERROR_REPORTING_SUPPRESSSETERRORINFO: Int = 8

typealias RO_INIT_TYPE = Int

const val RO_INIT_SINGLETHREADED: Int = 0

const val RO_INIT_MULTITHREADED: Int = 1

typealias RO_REGISTRATION_COOKIE = Long

class ServerInformation(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwServerPid: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwServerTid: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ui64ServerAddress: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

typealias TrustLevel = Int

const val BaseTrust: Int = 0

const val PartialTrust: Int = 1

const val FullTrust: Int = 2

