@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.js

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(85)

const val JS_SOURCE_CONTEXT_NONE: ULong = 0xffffffffffffffffuL

fun JsCreateContext(runtime: CPointer<*>?, debugApplication: CPointer<*>?, newContext: CPointer<*>?): UInt = proc(procs, 0, "chakra.dll", "JsCreateContext").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(runtime), address(debugApplication), address(newContext)).toUInt()

fun JsCreateContext(runtime: CValuesRef<*>?, debugApplication: CValuesRef<*>?, newContext: CValuesRef<*>?): UInt = memScoped { JsCreateContext(runtime?.getPointer(this), debugApplication?.getPointer(this), newContext?.getPointer(this)) }

fun JsStartDebugging(debugApplication: CPointer<*>?): UInt = proc(procs, 1, "chakra.dll", "JsStartDebugging").toCPointer<CFunction<(Long) -> Int>>()!!(address(debugApplication)).toUInt()

fun JsStartDebugging(debugApplication: CValuesRef<*>?): UInt = memScoped { JsStartDebugging(debugApplication?.getPointer(this)) }

fun JsCreateRuntime(attributes: Int, runtimeVersion: Int, threadService: CPointer<*>?, runtime: CPointer<*>?): UInt = proc(procs, 2, "chakra.dll", "JsCreateRuntime").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(attributes, runtimeVersion, address(threadService), address(runtime)).toUInt()

fun JsCreateRuntime(attributes: Int, runtimeVersion: Int, threadService: CValuesRef<*>?, runtime: CValuesRef<*>?): UInt = memScoped { JsCreateRuntime(attributes, runtimeVersion, threadService?.getPointer(this), runtime?.getPointer(this)) }

fun JsCollectGarbage(runtime: CPointer<*>?): UInt = proc(procs, 3, "chakra.dll", "JsCollectGarbage").toCPointer<CFunction<(Long) -> Int>>()!!(address(runtime)).toUInt()

fun JsCollectGarbage(runtime: CValuesRef<*>?): UInt = memScoped { JsCollectGarbage(runtime?.getPointer(this)) }

fun JsDisposeRuntime(runtime: CPointer<*>?): UInt = proc(procs, 4, "chakra.dll", "JsDisposeRuntime").toCPointer<CFunction<(Long) -> Int>>()!!(address(runtime)).toUInt()

fun JsDisposeRuntime(runtime: CValuesRef<*>?): UInt = memScoped { JsDisposeRuntime(runtime?.getPointer(this)) }

fun JsGetRuntimeMemoryUsage(runtime: CPointer<*>?, memoryUsage: CPointer<*>?): UInt = proc(procs, 5, "chakra.dll", "JsGetRuntimeMemoryUsage").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(runtime), address(memoryUsage)).toUInt()

fun JsGetRuntimeMemoryUsage(runtime: CValuesRef<*>?, memoryUsage: CValuesRef<*>?): UInt = memScoped { JsGetRuntimeMemoryUsage(runtime?.getPointer(this), memoryUsage?.getPointer(this)) }

fun JsGetRuntimeMemoryLimit(runtime: CPointer<*>?, memoryLimit: CPointer<*>?): UInt = proc(procs, 6, "chakra.dll", "JsGetRuntimeMemoryLimit").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(runtime), address(memoryLimit)).toUInt()

fun JsGetRuntimeMemoryLimit(runtime: CValuesRef<*>?, memoryLimit: CValuesRef<*>?): UInt = memScoped { JsGetRuntimeMemoryLimit(runtime?.getPointer(this), memoryLimit?.getPointer(this)) }

fun JsSetRuntimeMemoryLimit(runtime: CPointer<*>?, memoryLimit: ULong): UInt = proc(procs, 7, "chakra.dll", "JsSetRuntimeMemoryLimit").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(runtime), memoryLimit.toLong()).toUInt()

fun JsSetRuntimeMemoryLimit(runtime: CValuesRef<*>?, memoryLimit: ULong): UInt = memScoped { JsSetRuntimeMemoryLimit(runtime?.getPointer(this), memoryLimit) }

fun JsSetRuntimeMemoryAllocationCallback(runtime: CPointer<*>?, callbackState: CPointer<*>?, allocationCallback: CPointer<*>?): UInt = proc(procs, 8, "chakra.dll", "JsSetRuntimeMemoryAllocationCallback").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(runtime), address(callbackState), address(allocationCallback)).toUInt()

fun JsSetRuntimeMemoryAllocationCallback(runtime: CValuesRef<*>?, callbackState: CValuesRef<*>?, allocationCallback: CValuesRef<*>?): UInt = memScoped { JsSetRuntimeMemoryAllocationCallback(runtime?.getPointer(this), callbackState?.getPointer(this), allocationCallback?.getPointer(this)) }

fun JsSetRuntimeBeforeCollectCallback(runtime: CPointer<*>?, callbackState: CPointer<*>?, beforeCollectCallback: CPointer<*>?): UInt = proc(procs, 9, "chakra.dll", "JsSetRuntimeBeforeCollectCallback").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(runtime), address(callbackState), address(beforeCollectCallback)).toUInt()

fun JsSetRuntimeBeforeCollectCallback(runtime: CValuesRef<*>?, callbackState: CValuesRef<*>?, beforeCollectCallback: CValuesRef<*>?): UInt = memScoped { JsSetRuntimeBeforeCollectCallback(runtime?.getPointer(this), callbackState?.getPointer(this), beforeCollectCallback?.getPointer(this)) }

fun JsAddRef(ref: CPointer<*>?, count: CPointer<*>?): UInt = proc(procs, 10, "chakra.dll", "JsAddRef").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ref), address(count)).toUInt()

fun JsAddRef(ref: CValuesRef<*>?, count: CValuesRef<*>?): UInt = memScoped { JsAddRef(ref?.getPointer(this), count?.getPointer(this)) }

fun JsRelease(ref: CPointer<*>?, count: CPointer<*>?): UInt = proc(procs, 11, "chakra.dll", "JsRelease").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ref), address(count)).toUInt()

fun JsRelease(ref: CValuesRef<*>?, count: CValuesRef<*>?): UInt = memScoped { JsRelease(ref?.getPointer(this), count?.getPointer(this)) }

fun JsGetCurrentContext(currentContext: CPointer<*>?): UInt = proc(procs, 12, "chakra.dll", "JsGetCurrentContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(currentContext)).toUInt()

fun JsGetCurrentContext(currentContext: CValuesRef<*>?): UInt = memScoped { JsGetCurrentContext(currentContext?.getPointer(this)) }

fun JsSetCurrentContext(context: CPointer<*>?): UInt = proc(procs, 13, "chakra.dll", "JsSetCurrentContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(context)).toUInt()

fun JsSetCurrentContext(context: CValuesRef<*>?): UInt = memScoped { JsSetCurrentContext(context?.getPointer(this)) }

fun JsGetRuntime(context: CPointer<*>?, runtime: CPointer<*>?): UInt = proc(procs, 14, "chakra.dll", "JsGetRuntime").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(context), address(runtime)).toUInt()

fun JsGetRuntime(context: CValuesRef<*>?, runtime: CValuesRef<*>?): UInt = memScoped { JsGetRuntime(context?.getPointer(this), runtime?.getPointer(this)) }

fun JsIdle(nextIdleTick: CPointer<*>?): UInt = proc(procs, 15, "chakra.dll", "JsIdle").toCPointer<CFunction<(Long) -> Int>>()!!(address(nextIdleTick)).toUInt()

fun JsIdle(nextIdleTick: CValuesRef<*>?): UInt = memScoped { JsIdle(nextIdleTick?.getPointer(this)) }

fun JsParseScript(script: CPointer<*>?, sourceContext: ULong, sourceUrl: CPointer<*>?, result: CPointer<*>?): UInt = proc(procs, 16, "chakra.dll", "JsParseScript").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(script), sourceContext.toLong(), address(sourceUrl), address(result)).toUInt()

fun JsParseScript(script: CValuesRef<*>?, sourceContext: ULong, sourceUrl: CValuesRef<*>?, result: CValuesRef<*>?): UInt = memScoped { JsParseScript(script?.getPointer(this), sourceContext, sourceUrl?.getPointer(this), result?.getPointer(this)) }

fun JsRunScript(script: CPointer<*>?, sourceContext: ULong, sourceUrl: CPointer<*>?, result: CPointer<*>?): UInt = proc(procs, 17, "chakra.dll", "JsRunScript").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(script), sourceContext.toLong(), address(sourceUrl), address(result)).toUInt()

fun JsRunScript(script: CValuesRef<*>?, sourceContext: ULong, sourceUrl: CValuesRef<*>?, result: CValuesRef<*>?): UInt = memScoped { JsRunScript(script?.getPointer(this), sourceContext, sourceUrl?.getPointer(this), result?.getPointer(this)) }

fun JsSerializeScript(script: CPointer<*>?, buffer: CPointer<*>?, bufferSize: CPointer<*>?): UInt = proc(procs, 18, "chakra.dll", "JsSerializeScript").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(script), address(buffer), address(bufferSize)).toUInt()

fun JsSerializeScript(script: CValuesRef<*>?, buffer: CValuesRef<*>?, bufferSize: CValuesRef<*>?): UInt = memScoped { JsSerializeScript(script?.getPointer(this), buffer?.getPointer(this), bufferSize?.getPointer(this)) }

fun JsParseSerializedScript(script: CPointer<*>?, buffer: CPointer<*>?, sourceContext: ULong, sourceUrl: CPointer<*>?, result: CPointer<*>?): UInt = proc(procs, 19, "chakra.dll", "JsParseSerializedScript").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(script), address(buffer), sourceContext.toLong(), address(sourceUrl), address(result)).toUInt()

fun JsParseSerializedScript(script: CValuesRef<*>?, buffer: CValuesRef<*>?, sourceContext: ULong, sourceUrl: CValuesRef<*>?, result: CValuesRef<*>?): UInt = memScoped { JsParseSerializedScript(script?.getPointer(this), buffer?.getPointer(this), sourceContext, sourceUrl?.getPointer(this), result?.getPointer(this)) }

fun JsRunSerializedScript(script: CPointer<*>?, buffer: CPointer<*>?, sourceContext: ULong, sourceUrl: CPointer<*>?, result: CPointer<*>?): UInt = proc(procs, 20, "chakra.dll", "JsRunSerializedScript").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(script), address(buffer), sourceContext.toLong(), address(sourceUrl), address(result)).toUInt()

fun JsRunSerializedScript(script: CValuesRef<*>?, buffer: CValuesRef<*>?, sourceContext: ULong, sourceUrl: CValuesRef<*>?, result: CValuesRef<*>?): UInt = memScoped { JsRunSerializedScript(script?.getPointer(this), buffer?.getPointer(this), sourceContext, sourceUrl?.getPointer(this), result?.getPointer(this)) }

fun JsGetPropertyIdFromName(name: CPointer<*>?, propertyId: CPointer<*>?): UInt = proc(procs, 21, "chakra.dll", "JsGetPropertyIdFromName").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(name), address(propertyId)).toUInt()

fun JsGetPropertyIdFromName(name: CValuesRef<*>?, propertyId: CValuesRef<*>?): UInt = memScoped { JsGetPropertyIdFromName(name?.getPointer(this), propertyId?.getPointer(this)) }

fun JsGetPropertyNameFromId(propertyId: CPointer<*>?, name: CPointer<*>?): UInt = proc(procs, 22, "chakra.dll", "JsGetPropertyNameFromId").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(propertyId), address(name)).toUInt()

fun JsGetPropertyNameFromId(propertyId: CValuesRef<*>?, name: CValuesRef<*>?): UInt = memScoped { JsGetPropertyNameFromId(propertyId?.getPointer(this), name?.getPointer(this)) }

fun JsGetUndefinedValue(undefinedValue: CPointer<*>?): UInt = proc(procs, 23, "chakra.dll", "JsGetUndefinedValue").toCPointer<CFunction<(Long) -> Int>>()!!(address(undefinedValue)).toUInt()

fun JsGetUndefinedValue(undefinedValue: CValuesRef<*>?): UInt = memScoped { JsGetUndefinedValue(undefinedValue?.getPointer(this)) }

fun JsGetNullValue(nullValue: CPointer<*>?): UInt = proc(procs, 24, "chakra.dll", "JsGetNullValue").toCPointer<CFunction<(Long) -> Int>>()!!(address(nullValue)).toUInt()

fun JsGetNullValue(nullValue: CValuesRef<*>?): UInt = memScoped { JsGetNullValue(nullValue?.getPointer(this)) }

fun JsGetTrueValue(trueValue: CPointer<*>?): UInt = proc(procs, 25, "chakra.dll", "JsGetTrueValue").toCPointer<CFunction<(Long) -> Int>>()!!(address(trueValue)).toUInt()

fun JsGetTrueValue(trueValue: CValuesRef<*>?): UInt = memScoped { JsGetTrueValue(trueValue?.getPointer(this)) }

fun JsGetFalseValue(falseValue: CPointer<*>?): UInt = proc(procs, 26, "chakra.dll", "JsGetFalseValue").toCPointer<CFunction<(Long) -> Int>>()!!(address(falseValue)).toUInt()

fun JsGetFalseValue(falseValue: CValuesRef<*>?): UInt = memScoped { JsGetFalseValue(falseValue?.getPointer(this)) }

fun JsBoolToBoolean(value0: UByte, booleanValue: CPointer<*>?): UInt = proc(procs, 27, "chakra.dll", "JsBoolToBoolean").toCPointer<CFunction<(Int, Long) -> Int>>()!!(value0.toInt(), address(booleanValue)).toUInt()

fun JsBoolToBoolean(value0: UByte, booleanValue: CValuesRef<*>?): UInt = memScoped { JsBoolToBoolean(value0, booleanValue?.getPointer(this)) }

fun JsBooleanToBool(value0: CPointer<*>?, boolValue: CPointer<*>?): UInt = proc(procs, 28, "chakra.dll", "JsBooleanToBool").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(value0), address(boolValue)).toUInt()

fun JsBooleanToBool(value0: CValuesRef<*>?, boolValue: CValuesRef<*>?): UInt = memScoped { JsBooleanToBool(value0?.getPointer(this), boolValue?.getPointer(this)) }

fun JsConvertValueToBoolean(value0: CPointer<*>?, booleanValue: CPointer<*>?): UInt = proc(procs, 29, "chakra.dll", "JsConvertValueToBoolean").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(value0), address(booleanValue)).toUInt()

fun JsConvertValueToBoolean(value0: CValuesRef<*>?, booleanValue: CValuesRef<*>?): UInt = memScoped { JsConvertValueToBoolean(value0?.getPointer(this), booleanValue?.getPointer(this)) }

fun JsGetValueType(value0: CPointer<*>?, type: CPointer<*>?): UInt = proc(procs, 30, "chakra.dll", "JsGetValueType").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(value0), address(type)).toUInt()

fun JsGetValueType(value0: CValuesRef<*>?, type: CValuesRef<*>?): UInt = memScoped { JsGetValueType(value0?.getPointer(this), type?.getPointer(this)) }

fun JsDoubleToNumber(doubleValue: Double, value0: CPointer<*>?): UInt = proc(procs, 31, "chakra.dll", "JsDoubleToNumber").toCPointer<CFunction<(Double, Long) -> Int>>()!!(doubleValue, address(value0)).toUInt()

fun JsDoubleToNumber(doubleValue: Double, value0: CValuesRef<*>?): UInt = memScoped { JsDoubleToNumber(doubleValue, value0?.getPointer(this)) }

fun JsIntToNumber(intValue: Int, value0: CPointer<*>?): UInt = proc(procs, 32, "chakra.dll", "JsIntToNumber").toCPointer<CFunction<(Int, Long) -> Int>>()!!(intValue, address(value0)).toUInt()

fun JsIntToNumber(intValue: Int, value0: CValuesRef<*>?): UInt = memScoped { JsIntToNumber(intValue, value0?.getPointer(this)) }

fun JsNumberToDouble(value0: CPointer<*>?, doubleValue: CPointer<*>?): UInt = proc(procs, 33, "chakra.dll", "JsNumberToDouble").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(value0), address(doubleValue)).toUInt()

fun JsNumberToDouble(value0: CValuesRef<*>?, doubleValue: CValuesRef<*>?): UInt = memScoped { JsNumberToDouble(value0?.getPointer(this), doubleValue?.getPointer(this)) }

fun JsConvertValueToNumber(value0: CPointer<*>?, numberValue: CPointer<*>?): UInt = proc(procs, 34, "chakra.dll", "JsConvertValueToNumber").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(value0), address(numberValue)).toUInt()

fun JsConvertValueToNumber(value0: CValuesRef<*>?, numberValue: CValuesRef<*>?): UInt = memScoped { JsConvertValueToNumber(value0?.getPointer(this), numberValue?.getPointer(this)) }

fun JsGetStringLength(stringValue: CPointer<*>?, length: CPointer<*>?): UInt = proc(procs, 35, "chakra.dll", "JsGetStringLength").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(stringValue), address(length)).toUInt()

fun JsGetStringLength(stringValue: CValuesRef<*>?, length: CValuesRef<*>?): UInt = memScoped { JsGetStringLength(stringValue?.getPointer(this), length?.getPointer(this)) }

fun JsPointerToString(stringValue: CPointer<*>?, stringLength: ULong, value0: CPointer<*>?): UInt = proc(procs, 36, "chakra.dll", "JsPointerToString").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(stringValue), stringLength.toLong(), address(value0)).toUInt()

fun JsPointerToString(stringValue: CValuesRef<*>?, stringLength: ULong, value0: CValuesRef<*>?): UInt = memScoped { JsPointerToString(stringValue?.getPointer(this), stringLength, value0?.getPointer(this)) }

fun JsStringToPointer(value0: CPointer<*>?, stringValue: CPointer<*>?, stringLength: CPointer<*>?): UInt = proc(procs, 37, "chakra.dll", "JsStringToPointer").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(value0), address(stringValue), address(stringLength)).toUInt()

fun JsStringToPointer(value0: CValuesRef<*>?, stringValue: CValuesRef<*>?, stringLength: CValuesRef<*>?): UInt = memScoped { JsStringToPointer(value0?.getPointer(this), stringValue?.getPointer(this), stringLength?.getPointer(this)) }

fun JsConvertValueToString(value0: CPointer<*>?, stringValue: CPointer<*>?): UInt = proc(procs, 38, "chakra.dll", "JsConvertValueToString").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(value0), address(stringValue)).toUInt()

fun JsConvertValueToString(value0: CValuesRef<*>?, stringValue: CValuesRef<*>?): UInt = memScoped { JsConvertValueToString(value0?.getPointer(this), stringValue?.getPointer(this)) }

fun JsVariantToValue(variant: CPointer<*>?, value0: CPointer<*>?): UInt = proc(procs, 39, "chakra.dll", "JsVariantToValue").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(variant), address(value0)).toUInt()

fun JsVariantToValue(variant: CValuesRef<*>?, value0: CValuesRef<*>?): UInt = memScoped { JsVariantToValue(variant?.getPointer(this), value0?.getPointer(this)) }

fun JsValueToVariant(`object`: CPointer<*>?, variant: CPointer<*>?): UInt = proc(procs, 40, "chakra.dll", "JsValueToVariant").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(`object`), address(variant)).toUInt()

fun JsValueToVariant(`object`: CValuesRef<*>?, variant: CValuesRef<*>?): UInt = memScoped { JsValueToVariant(`object`?.getPointer(this), variant?.getPointer(this)) }

fun JsGetGlobalObject(globalObject: CPointer<*>?): UInt = proc(procs, 41, "chakra.dll", "JsGetGlobalObject").toCPointer<CFunction<(Long) -> Int>>()!!(address(globalObject)).toUInt()

fun JsGetGlobalObject(globalObject: CValuesRef<*>?): UInt = memScoped { JsGetGlobalObject(globalObject?.getPointer(this)) }

fun JsCreateObject(`object`: CPointer<*>?): UInt = proc(procs, 42, "chakra.dll", "JsCreateObject").toCPointer<CFunction<(Long) -> Int>>()!!(address(`object`)).toUInt()

fun JsCreateObject(`object`: CValuesRef<*>?): UInt = memScoped { JsCreateObject(`object`?.getPointer(this)) }

fun JsCreateExternalObject(data: CPointer<*>?, finalizeCallback: CPointer<*>?, `object`: CPointer<*>?): UInt = proc(procs, 43, "chakra.dll", "JsCreateExternalObject").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(data), address(finalizeCallback), address(`object`)).toUInt()

fun JsCreateExternalObject(data: CValuesRef<*>?, finalizeCallback: CValuesRef<*>?, `object`: CValuesRef<*>?): UInt = memScoped { JsCreateExternalObject(data?.getPointer(this), finalizeCallback?.getPointer(this), `object`?.getPointer(this)) }

fun JsConvertValueToObject(value0: CPointer<*>?, `object`: CPointer<*>?): UInt = proc(procs, 44, "chakra.dll", "JsConvertValueToObject").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(value0), address(`object`)).toUInt()

fun JsConvertValueToObject(value0: CValuesRef<*>?, `object`: CValuesRef<*>?): UInt = memScoped { JsConvertValueToObject(value0?.getPointer(this), `object`?.getPointer(this)) }

fun JsGetPrototype(`object`: CPointer<*>?, prototypeObject: CPointer<*>?): UInt = proc(procs, 45, "chakra.dll", "JsGetPrototype").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(`object`), address(prototypeObject)).toUInt()

fun JsGetPrototype(`object`: CValuesRef<*>?, prototypeObject: CValuesRef<*>?): UInt = memScoped { JsGetPrototype(`object`?.getPointer(this), prototypeObject?.getPointer(this)) }

fun JsSetPrototype(`object`: CPointer<*>?, prototypeObject: CPointer<*>?): UInt = proc(procs, 46, "chakra.dll", "JsSetPrototype").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(`object`), address(prototypeObject)).toUInt()

fun JsSetPrototype(`object`: CValuesRef<*>?, prototypeObject: CValuesRef<*>?): UInt = memScoped { JsSetPrototype(`object`?.getPointer(this), prototypeObject?.getPointer(this)) }

fun JsGetExtensionAllowed(`object`: CPointer<*>?, value0: CPointer<*>?): UInt = proc(procs, 47, "chakra.dll", "JsGetExtensionAllowed").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(`object`), address(value0)).toUInt()

fun JsGetExtensionAllowed(`object`: CValuesRef<*>?, value0: CValuesRef<*>?): UInt = memScoped { JsGetExtensionAllowed(`object`?.getPointer(this), value0?.getPointer(this)) }

fun JsPreventExtension(`object`: CPointer<*>?): UInt = proc(procs, 48, "chakra.dll", "JsPreventExtension").toCPointer<CFunction<(Long) -> Int>>()!!(address(`object`)).toUInt()

fun JsPreventExtension(`object`: CValuesRef<*>?): UInt = memScoped { JsPreventExtension(`object`?.getPointer(this)) }

fun JsGetProperty(`object`: CPointer<*>?, propertyId: CPointer<*>?, value0: CPointer<*>?): UInt = proc(procs, 49, "chakra.dll", "JsGetProperty").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(`object`), address(propertyId), address(value0)).toUInt()

fun JsGetProperty(`object`: CValuesRef<*>?, propertyId: CValuesRef<*>?, value0: CValuesRef<*>?): UInt = memScoped { JsGetProperty(`object`?.getPointer(this), propertyId?.getPointer(this), value0?.getPointer(this)) }

fun JsGetOwnPropertyDescriptor(`object`: CPointer<*>?, propertyId: CPointer<*>?, propertyDescriptor: CPointer<*>?): UInt = proc(procs, 50, "chakra.dll", "JsGetOwnPropertyDescriptor").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(`object`), address(propertyId), address(propertyDescriptor)).toUInt()

fun JsGetOwnPropertyDescriptor(`object`: CValuesRef<*>?, propertyId: CValuesRef<*>?, propertyDescriptor: CValuesRef<*>?): UInt = memScoped { JsGetOwnPropertyDescriptor(`object`?.getPointer(this), propertyId?.getPointer(this), propertyDescriptor?.getPointer(this)) }

fun JsGetOwnPropertyNames(`object`: CPointer<*>?, propertyNames: CPointer<*>?): UInt = proc(procs, 51, "chakra.dll", "JsGetOwnPropertyNames").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(`object`), address(propertyNames)).toUInt()

fun JsGetOwnPropertyNames(`object`: CValuesRef<*>?, propertyNames: CValuesRef<*>?): UInt = memScoped { JsGetOwnPropertyNames(`object`?.getPointer(this), propertyNames?.getPointer(this)) }

fun JsSetProperty(`object`: CPointer<*>?, propertyId: CPointer<*>?, value0: CPointer<*>?, useStrictRules: UByte): UInt = proc(procs, 52, "chakra.dll", "JsSetProperty").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(`object`), address(propertyId), address(value0), useStrictRules.toInt()).toUInt()

fun JsSetProperty(`object`: CValuesRef<*>?, propertyId: CValuesRef<*>?, value0: CValuesRef<*>?, useStrictRules: UByte): UInt = memScoped { JsSetProperty(`object`?.getPointer(this), propertyId?.getPointer(this), value0?.getPointer(this), useStrictRules) }

fun JsHasProperty(`object`: CPointer<*>?, propertyId: CPointer<*>?, hasProperty: CPointer<*>?): UInt = proc(procs, 53, "chakra.dll", "JsHasProperty").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(`object`), address(propertyId), address(hasProperty)).toUInt()

fun JsHasProperty(`object`: CValuesRef<*>?, propertyId: CValuesRef<*>?, hasProperty: CValuesRef<*>?): UInt = memScoped { JsHasProperty(`object`?.getPointer(this), propertyId?.getPointer(this), hasProperty?.getPointer(this)) }

fun JsDeleteProperty(`object`: CPointer<*>?, propertyId: CPointer<*>?, useStrictRules: UByte, result: CPointer<*>?): UInt = proc(procs, 54, "chakra.dll", "JsDeleteProperty").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(`object`), address(propertyId), useStrictRules.toInt(), address(result)).toUInt()

fun JsDeleteProperty(`object`: CValuesRef<*>?, propertyId: CValuesRef<*>?, useStrictRules: UByte, result: CValuesRef<*>?): UInt = memScoped { JsDeleteProperty(`object`?.getPointer(this), propertyId?.getPointer(this), useStrictRules, result?.getPointer(this)) }

fun JsDefineProperty(`object`: CPointer<*>?, propertyId: CPointer<*>?, propertyDescriptor: CPointer<*>?, result: CPointer<*>?): UInt = proc(procs, 55, "chakra.dll", "JsDefineProperty").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(`object`), address(propertyId), address(propertyDescriptor), address(result)).toUInt()

fun JsDefineProperty(`object`: CValuesRef<*>?, propertyId: CValuesRef<*>?, propertyDescriptor: CValuesRef<*>?, result: CValuesRef<*>?): UInt = memScoped { JsDefineProperty(`object`?.getPointer(this), propertyId?.getPointer(this), propertyDescriptor?.getPointer(this), result?.getPointer(this)) }

fun JsHasIndexedProperty(`object`: CPointer<*>?, index: CPointer<*>?, result: CPointer<*>?): UInt = proc(procs, 56, "chakra.dll", "JsHasIndexedProperty").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(`object`), address(index), address(result)).toUInt()

fun JsHasIndexedProperty(`object`: CValuesRef<*>?, index: CValuesRef<*>?, result: CValuesRef<*>?): UInt = memScoped { JsHasIndexedProperty(`object`?.getPointer(this), index?.getPointer(this), result?.getPointer(this)) }

fun JsGetIndexedProperty(`object`: CPointer<*>?, index: CPointer<*>?, result: CPointer<*>?): UInt = proc(procs, 57, "chakra.dll", "JsGetIndexedProperty").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(`object`), address(index), address(result)).toUInt()

fun JsGetIndexedProperty(`object`: CValuesRef<*>?, index: CValuesRef<*>?, result: CValuesRef<*>?): UInt = memScoped { JsGetIndexedProperty(`object`?.getPointer(this), index?.getPointer(this), result?.getPointer(this)) }

fun JsSetIndexedProperty(`object`: CPointer<*>?, index: CPointer<*>?, value0: CPointer<*>?): UInt = proc(procs, 58, "chakra.dll", "JsSetIndexedProperty").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(`object`), address(index), address(value0)).toUInt()

fun JsSetIndexedProperty(`object`: CValuesRef<*>?, index: CValuesRef<*>?, value0: CValuesRef<*>?): UInt = memScoped { JsSetIndexedProperty(`object`?.getPointer(this), index?.getPointer(this), value0?.getPointer(this)) }

fun JsDeleteIndexedProperty(`object`: CPointer<*>?, index: CPointer<*>?): UInt = proc(procs, 59, "chakra.dll", "JsDeleteIndexedProperty").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(`object`), address(index)).toUInt()

fun JsDeleteIndexedProperty(`object`: CValuesRef<*>?, index: CValuesRef<*>?): UInt = memScoped { JsDeleteIndexedProperty(`object`?.getPointer(this), index?.getPointer(this)) }

fun JsEquals(object1: CPointer<*>?, object2: CPointer<*>?, result: CPointer<*>?): UInt = proc(procs, 60, "chakra.dll", "JsEquals").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(object1), address(object2), address(result)).toUInt()

fun JsEquals(object1: CValuesRef<*>?, object2: CValuesRef<*>?, result: CValuesRef<*>?): UInt = memScoped { JsEquals(object1?.getPointer(this), object2?.getPointer(this), result?.getPointer(this)) }

fun JsStrictEquals(object1: CPointer<*>?, object2: CPointer<*>?, result: CPointer<*>?): UInt = proc(procs, 61, "chakra.dll", "JsStrictEquals").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(object1), address(object2), address(result)).toUInt()

fun JsStrictEquals(object1: CValuesRef<*>?, object2: CValuesRef<*>?, result: CValuesRef<*>?): UInt = memScoped { JsStrictEquals(object1?.getPointer(this), object2?.getPointer(this), result?.getPointer(this)) }

fun JsHasExternalData(`object`: CPointer<*>?, value0: CPointer<*>?): UInt = proc(procs, 62, "chakra.dll", "JsHasExternalData").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(`object`), address(value0)).toUInt()

fun JsHasExternalData(`object`: CValuesRef<*>?, value0: CValuesRef<*>?): UInt = memScoped { JsHasExternalData(`object`?.getPointer(this), value0?.getPointer(this)) }

fun JsGetExternalData(`object`: CPointer<*>?, externalData: CPointer<*>?): UInt = proc(procs, 63, "chakra.dll", "JsGetExternalData").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(`object`), address(externalData)).toUInt()

fun JsGetExternalData(`object`: CValuesRef<*>?, externalData: CValuesRef<*>?): UInt = memScoped { JsGetExternalData(`object`?.getPointer(this), externalData?.getPointer(this)) }

fun JsSetExternalData(`object`: CPointer<*>?, externalData: CPointer<*>?): UInt = proc(procs, 64, "chakra.dll", "JsSetExternalData").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(`object`), address(externalData)).toUInt()

fun JsSetExternalData(`object`: CValuesRef<*>?, externalData: CValuesRef<*>?): UInt = memScoped { JsSetExternalData(`object`?.getPointer(this), externalData?.getPointer(this)) }

fun JsCreateArray(length: UInt, result: CPointer<*>?): UInt = proc(procs, 65, "chakra.dll", "JsCreateArray").toCPointer<CFunction<(Int, Long) -> Int>>()!!(length.toInt(), address(result)).toUInt()

fun JsCreateArray(length: UInt, result: CValuesRef<*>?): UInt = memScoped { JsCreateArray(length, result?.getPointer(this)) }

fun JsCallFunction(function: CPointer<*>?, arguments: CPointer<*>?, argumentCount: UShort, result: CPointer<*>?): UInt = proc(procs, 66, "chakra.dll", "JsCallFunction").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(function), address(arguments), argumentCount.toInt(), address(result)).toUInt()

fun JsCallFunction(function: CValuesRef<*>?, arguments: CValuesRef<*>?, argumentCount: UShort, result: CValuesRef<*>?): UInt = memScoped { JsCallFunction(function?.getPointer(this), arguments?.getPointer(this), argumentCount, result?.getPointer(this)) }

fun JsConstructObject(function: CPointer<*>?, arguments: CPointer<*>?, argumentCount: UShort, result: CPointer<*>?): UInt = proc(procs, 67, "chakra.dll", "JsConstructObject").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(function), address(arguments), argumentCount.toInt(), address(result)).toUInt()

fun JsConstructObject(function: CValuesRef<*>?, arguments: CValuesRef<*>?, argumentCount: UShort, result: CValuesRef<*>?): UInt = memScoped { JsConstructObject(function?.getPointer(this), arguments?.getPointer(this), argumentCount, result?.getPointer(this)) }

fun JsCreateFunction(nativeFunction: CPointer<*>?, callbackState: CPointer<*>?, function: CPointer<*>?): UInt = proc(procs, 68, "chakra.dll", "JsCreateFunction").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(nativeFunction), address(callbackState), address(function)).toUInt()

fun JsCreateFunction(nativeFunction: CValuesRef<*>?, callbackState: CValuesRef<*>?, function: CValuesRef<*>?): UInt = memScoped { JsCreateFunction(nativeFunction?.getPointer(this), callbackState?.getPointer(this), function?.getPointer(this)) }

fun JsCreateError(message: CPointer<*>?, error: CPointer<*>?): UInt = proc(procs, 69, "chakra.dll", "JsCreateError").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(message), address(error)).toUInt()

fun JsCreateError(message: CValuesRef<*>?, error: CValuesRef<*>?): UInt = memScoped { JsCreateError(message?.getPointer(this), error?.getPointer(this)) }

fun JsCreateRangeError(message: CPointer<*>?, error: CPointer<*>?): UInt = proc(procs, 70, "chakra.dll", "JsCreateRangeError").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(message), address(error)).toUInt()

fun JsCreateRangeError(message: CValuesRef<*>?, error: CValuesRef<*>?): UInt = memScoped { JsCreateRangeError(message?.getPointer(this), error?.getPointer(this)) }

fun JsCreateReferenceError(message: CPointer<*>?, error: CPointer<*>?): UInt = proc(procs, 71, "chakra.dll", "JsCreateReferenceError").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(message), address(error)).toUInt()

fun JsCreateReferenceError(message: CValuesRef<*>?, error: CValuesRef<*>?): UInt = memScoped { JsCreateReferenceError(message?.getPointer(this), error?.getPointer(this)) }

fun JsCreateSyntaxError(message: CPointer<*>?, error: CPointer<*>?): UInt = proc(procs, 72, "chakra.dll", "JsCreateSyntaxError").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(message), address(error)).toUInt()

fun JsCreateSyntaxError(message: CValuesRef<*>?, error: CValuesRef<*>?): UInt = memScoped { JsCreateSyntaxError(message?.getPointer(this), error?.getPointer(this)) }

fun JsCreateTypeError(message: CPointer<*>?, error: CPointer<*>?): UInt = proc(procs, 73, "chakra.dll", "JsCreateTypeError").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(message), address(error)).toUInt()

fun JsCreateTypeError(message: CValuesRef<*>?, error: CValuesRef<*>?): UInt = memScoped { JsCreateTypeError(message?.getPointer(this), error?.getPointer(this)) }

fun JsCreateURIError(message: CPointer<*>?, error: CPointer<*>?): UInt = proc(procs, 74, "chakra.dll", "JsCreateURIError").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(message), address(error)).toUInt()

fun JsCreateURIError(message: CValuesRef<*>?, error: CValuesRef<*>?): UInt = memScoped { JsCreateURIError(message?.getPointer(this), error?.getPointer(this)) }

fun JsHasException(hasException: CPointer<*>?): UInt = proc(procs, 75, "chakra.dll", "JsHasException").toCPointer<CFunction<(Long) -> Int>>()!!(address(hasException)).toUInt()

fun JsHasException(hasException: CValuesRef<*>?): UInt = memScoped { JsHasException(hasException?.getPointer(this)) }

fun JsGetAndClearException(exception: CPointer<*>?): UInt = proc(procs, 76, "chakra.dll", "JsGetAndClearException").toCPointer<CFunction<(Long) -> Int>>()!!(address(exception)).toUInt()

fun JsGetAndClearException(exception: CValuesRef<*>?): UInt = memScoped { JsGetAndClearException(exception?.getPointer(this)) }

fun JsSetException(exception: CPointer<*>?): UInt = proc(procs, 77, "chakra.dll", "JsSetException").toCPointer<CFunction<(Long) -> Int>>()!!(address(exception)).toUInt()

fun JsSetException(exception: CValuesRef<*>?): UInt = memScoped { JsSetException(exception?.getPointer(this)) }

fun JsDisableRuntimeExecution(runtime: CPointer<*>?): UInt = proc(procs, 78, "chakra.dll", "JsDisableRuntimeExecution").toCPointer<CFunction<(Long) -> Int>>()!!(address(runtime)).toUInt()

fun JsDisableRuntimeExecution(runtime: CValuesRef<*>?): UInt = memScoped { JsDisableRuntimeExecution(runtime?.getPointer(this)) }

fun JsEnableRuntimeExecution(runtime: CPointer<*>?): UInt = proc(procs, 79, "chakra.dll", "JsEnableRuntimeExecution").toCPointer<CFunction<(Long) -> Int>>()!!(address(runtime)).toUInt()

fun JsEnableRuntimeExecution(runtime: CValuesRef<*>?): UInt = memScoped { JsEnableRuntimeExecution(runtime?.getPointer(this)) }

fun JsIsRuntimeExecutionDisabled(runtime: CPointer<*>?, isDisabled: CPointer<*>?): UInt = proc(procs, 80, "chakra.dll", "JsIsRuntimeExecutionDisabled").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(runtime), address(isDisabled)).toUInt()

fun JsIsRuntimeExecutionDisabled(runtime: CValuesRef<*>?, isDisabled: CValuesRef<*>?): UInt = memScoped { JsIsRuntimeExecutionDisabled(runtime?.getPointer(this), isDisabled?.getPointer(this)) }

fun JsStartProfiling(callback: CPointer<*>?, eventMask: Int, context: UInt): UInt = proc(procs, 81, "chakra.dll", "JsStartProfiling").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(callback), eventMask, context.toInt()).toUInt()

fun JsStartProfiling(callback: CValuesRef<*>?, eventMask: Int, context: UInt): UInt = memScoped { JsStartProfiling(callback?.getPointer(this), eventMask, context) }

fun JsStopProfiling(reason: Int): UInt = proc(procs, 82, "chakra.dll", "JsStopProfiling").toCPointer<CFunction<(Int) -> Int>>()!!(reason).toUInt()

fun JsEnumerateHeap(enumerator: CPointer<*>?): UInt = proc(procs, 83, "chakra.dll", "JsEnumerateHeap").toCPointer<CFunction<(Long) -> Int>>()!!(address(enumerator)).toUInt()

fun JsEnumerateHeap(enumerator: CValuesRef<*>?): UInt = memScoped { JsEnumerateHeap(enumerator?.getPointer(this)) }

fun JsIsEnumeratingHeap(isEnumeratingHeap: CPointer<*>?): UInt = proc(procs, 84, "chakra.dll", "JsIsEnumeratingHeap").toCPointer<CFunction<(Long) -> Int>>()!!(address(isEnumeratingHeap)).toUInt()

fun JsIsEnumeratingHeap(isEnumeratingHeap: CValuesRef<*>?): UInt = memScoped { JsIsEnumeratingHeap(isEnumeratingHeap?.getPointer(this)) }

typealias JsErrorCode = UInt

const val JsNoError: UInt = 0x0u

const val JsErrorCategoryUsage: UInt = 0x10000u

const val JsErrorInvalidArgument: UInt = 0x10001u

const val JsErrorNullArgument: UInt = 0x10002u

const val JsErrorNoCurrentContext: UInt = 0x10003u

const val JsErrorInExceptionState: UInt = 0x10004u

const val JsErrorNotImplemented: UInt = 0x10005u

const val JsErrorWrongThread: UInt = 0x10006u

const val JsErrorRuntimeInUse: UInt = 0x10007u

const val JsErrorBadSerializedScript: UInt = 0x10008u

const val JsErrorInDisabledState: UInt = 0x10009u

const val JsErrorCannotDisableExecution: UInt = 0x1000au

const val JsErrorHeapEnumInProgress: UInt = 0x1000bu

const val JsErrorArgumentNotObject: UInt = 0x1000cu

const val JsErrorInProfileCallback: UInt = 0x1000du

const val JsErrorInThreadServiceCallback: UInt = 0x1000eu

const val JsErrorCannotSerializeDebugScript: UInt = 0x1000fu

const val JsErrorAlreadyDebuggingContext: UInt = 0x10010u

const val JsErrorAlreadyProfilingContext: UInt = 0x10011u

const val JsErrorIdleNotEnabled: UInt = 0x10012u

const val JsErrorCategoryEngine: UInt = 0x20000u

const val JsErrorOutOfMemory: UInt = 0x20001u

const val JsErrorCategoryScript: UInt = 0x30000u

const val JsErrorScriptException: UInt = 0x30001u

const val JsErrorScriptCompile: UInt = 0x30002u

const val JsErrorScriptTerminated: UInt = 0x30003u

const val JsErrorScriptEvalDisabled: UInt = 0x30004u

const val JsErrorCategoryFatal: UInt = 0x40000u

const val JsErrorFatal: UInt = 0x40001u

typealias JsMemoryEventType = Int

const val JsMemoryAllocate: Int = 0

const val JsMemoryFree: Int = 1

const val JsMemoryFailure: Int = 2

typealias JsRuntimeAttributes = Int

const val JsRuntimeAttributeNone: Int = 0

const val JsRuntimeAttributeDisableBackgroundWork: Int = 1

const val JsRuntimeAttributeAllowScriptInterrupt: Int = 2

const val JsRuntimeAttributeEnableIdleProcessing: Int = 4

const val JsRuntimeAttributeDisableNativeCodeGeneration: Int = 8

const val JsRuntimeAttributeDisableEval: Int = 16

typealias JsRuntimeVersion = Int

const val JsRuntimeVersion10: Int = 0

const val JsRuntimeVersion11: Int = 1

const val JsRuntimeVersionEdge: Int = -1

typealias JsValueType = Int

const val JsUndefined: Int = 0

const val JsNull: Int = 1

const val JsNumber: Int = 2

const val JsString: Int = 3

const val JsBoolean: Int = 4

const val JsObject: Int = 5

const val JsFunction: Int = 6

const val JsError: Int = 7

const val JsArray: Int = 8

