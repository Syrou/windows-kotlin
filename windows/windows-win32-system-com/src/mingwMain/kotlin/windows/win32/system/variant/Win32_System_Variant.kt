@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.variant

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(86)

fun VARIANT_UserSize(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 0, "OLEAUT32.dll", "VARIANT_UserSize").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun VARIANT_UserSize(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { VARIANT_UserSize(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun VARIANT_UserMarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 1, "OLEAUT32.dll", "VARIANT_UserMarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun VARIANT_UserMarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { VARIANT_UserMarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun VARIANT_UserUnmarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 2, "OLEAUT32.dll", "VARIANT_UserUnmarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun VARIANT_UserUnmarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { VARIANT_UserUnmarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun VARIANT_UserFree(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 3, "OLEAUT32.dll", "VARIANT_UserFree").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun VARIANT_UserFree(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { VARIANT_UserFree(param0?.getPointer(this), param1?.getPointer(this)) }

fun VARIANT_UserSize64(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 4, "OLEAUT32.dll", "VARIANT_UserSize64").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun VARIANT_UserSize64(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { VARIANT_UserSize64(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun VARIANT_UserMarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 5, "OLEAUT32.dll", "VARIANT_UserMarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun VARIANT_UserMarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { VARIANT_UserMarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun VARIANT_UserUnmarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 6, "OLEAUT32.dll", "VARIANT_UserUnmarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun VARIANT_UserUnmarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { VARIANT_UserUnmarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun VARIANT_UserFree64(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 7, "OLEAUT32.dll", "VARIANT_UserFree64").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun VARIANT_UserFree64(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { VARIANT_UserFree64(param0?.getPointer(this), param1?.getPointer(this)) }

fun DosDateTimeToVariantTime(wDosDate: UShort, wDosTime: UShort, pvtime: CPointer<*>?): Int = proc(procs, 8, "OLEAUT32.dll", "DosDateTimeToVariantTime").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(wDosDate.toInt(), wDosTime.toInt(), address(pvtime))

fun DosDateTimeToVariantTime(wDosDate: UShort, wDosTime: UShort, pvtime: CValuesRef<*>?): Int = memScoped { DosDateTimeToVariantTime(wDosDate, wDosTime, pvtime?.getPointer(this)) }

fun VariantTimeToDosDateTime(vtime: Double, pwDosDate: CPointer<*>?, pwDosTime: CPointer<*>?): Int = proc(procs, 9, "OLEAUT32.dll", "VariantTimeToDosDateTime").toCPointer<CFunction<(Double, Long, Long) -> Int>>()!!(vtime, address(pwDosDate), address(pwDosTime))

fun VariantTimeToDosDateTime(vtime: Double, pwDosDate: CValuesRef<*>?, pwDosTime: CValuesRef<*>?): Int = memScoped { VariantTimeToDosDateTime(vtime, pwDosDate?.getPointer(this), pwDosTime?.getPointer(this)) }

fun SystemTimeToVariantTime(lpSystemTime: CPointer<*>?, pvtime: CPointer<*>?): Int = proc(procs, 10, "OLEAUT32.dll", "SystemTimeToVariantTime").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpSystemTime), address(pvtime))

fun SystemTimeToVariantTime(lpSystemTime: CValuesRef<*>?, pvtime: CValuesRef<*>?): Int = memScoped { SystemTimeToVariantTime(lpSystemTime?.getPointer(this), pvtime?.getPointer(this)) }

fun VariantTimeToSystemTime(vtime: Double, lpSystemTime: CPointer<*>?): Int = proc(procs, 11, "OLEAUT32.dll", "VariantTimeToSystemTime").toCPointer<CFunction<(Double, Long) -> Int>>()!!(vtime, address(lpSystemTime))

fun VariantTimeToSystemTime(vtime: Double, lpSystemTime: CValuesRef<*>?): Int = memScoped { VariantTimeToSystemTime(vtime, lpSystemTime?.getPointer(this)) }

fun VariantInit(pvarg: CPointer<*>?): Unit = proc(procs, 12, "OLEAUT32.dll", "VariantInit").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pvarg))

fun VariantInit(pvarg: CValuesRef<*>?): Unit = memScoped { VariantInit(pvarg?.getPointer(this)) }

fun VariantClear(pvarg: CPointer<*>?): Int = proc(procs, 13, "OLEAUT32.dll", "VariantClear").toCPointer<CFunction<(Long) -> Int>>()!!(address(pvarg))

fun VariantClear(pvarg: CValuesRef<*>?): Int = memScoped { VariantClear(pvarg?.getPointer(this)) }

fun VariantCopy(pvargDest: CPointer<*>?, pvargSrc: CPointer<*>?): Int = proc(procs, 14, "OLEAUT32.dll", "VariantCopy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pvargDest), address(pvargSrc))

fun VariantCopy(pvargDest: CValuesRef<*>?, pvargSrc: CValuesRef<*>?): Int = memScoped { VariantCopy(pvargDest?.getPointer(this), pvargSrc?.getPointer(this)) }

fun VariantCopyInd(pvarDest: CPointer<*>?, pvargSrc: CPointer<*>?): Int = proc(procs, 15, "OLEAUT32.dll", "VariantCopyInd").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pvarDest), address(pvargSrc))

fun VariantCopyInd(pvarDest: CValuesRef<*>?, pvargSrc: CValuesRef<*>?): Int = memScoped { VariantCopyInd(pvarDest?.getPointer(this), pvargSrc?.getPointer(this)) }

fun VariantChangeType(pvargDest: CPointer<*>?, pvarSrc: CPointer<*>?, wFlags: UShort, vt: UShort): Int = proc(procs, 16, "OLEAUT32.dll", "VariantChangeType").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(pvargDest), address(pvarSrc), wFlags.toInt(), vt.toInt())

fun VariantChangeType(pvargDest: CValuesRef<*>?, pvarSrc: CValuesRef<*>?, wFlags: UShort, vt: UShort): Int = memScoped { VariantChangeType(pvargDest?.getPointer(this), pvarSrc?.getPointer(this), wFlags, vt) }

fun VariantChangeTypeEx(pvargDest: CPointer<*>?, pvarSrc: CPointer<*>?, lcid: UInt, wFlags: UShort, vt: UShort): Int = proc(procs, 17, "OLEAUT32.dll", "VariantChangeTypeEx").toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(pvargDest), address(pvarSrc), lcid.toInt(), wFlags.toInt(), vt.toInt())

fun VariantChangeTypeEx(pvargDest: CValuesRef<*>?, pvarSrc: CValuesRef<*>?, lcid: UInt, wFlags: UShort, vt: UShort): Int = memScoped { VariantChangeTypeEx(pvargDest?.getPointer(this), pvarSrc?.getPointer(this), lcid, wFlags, vt) }

fun InitVariantFromResource(hinst: CPointer<*>?, id: UInt, pvar: CPointer<*>?): Int = proc(procs, 18, "PROPSYS.dll", "InitVariantFromResource").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hinst), id.toInt(), address(pvar))

fun InitVariantFromResource(hinst: CValuesRef<*>?, id: UInt, pvar: CValuesRef<*>?): Int = memScoped { InitVariantFromResource(hinst?.getPointer(this), id, pvar?.getPointer(this)) }

fun InitVariantFromBuffer(pv: CPointer<*>?, cb: UInt, pvar: CPointer<*>?): Int = proc(procs, 19, "PROPSYS.dll", "InitVariantFromBuffer").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pv), cb.toInt(), address(pvar))

fun InitVariantFromBuffer(pv: CValuesRef<*>?, cb: UInt, pvar: CValuesRef<*>?): Int = memScoped { InitVariantFromBuffer(pv?.getPointer(this), cb, pvar?.getPointer(this)) }

fun InitVariantFromGUIDAsString(guid: CPointer<*>?, pvar: CPointer<*>?): Int = proc(procs, 20, "PROPSYS.dll", "InitVariantFromGUIDAsString").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(guid), address(pvar))

fun InitVariantFromGUIDAsString(guid: CValuesRef<*>?, pvar: CValuesRef<*>?): Int = memScoped { InitVariantFromGUIDAsString(guid?.getPointer(this), pvar?.getPointer(this)) }

fun InitVariantFromFileTime(pft: CPointer<*>?, pvar: CPointer<*>?): Int = proc(procs, 21, "PROPSYS.dll", "InitVariantFromFileTime").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pft), address(pvar))

fun InitVariantFromFileTime(pft: CValuesRef<*>?, pvar: CValuesRef<*>?): Int = memScoped { InitVariantFromFileTime(pft?.getPointer(this), pvar?.getPointer(this)) }

fun InitVariantFromFileTimeArray(prgft: CPointer<*>?, cElems: UInt, pvar: CPointer<*>?): Int = proc(procs, 22, "PROPSYS.dll", "InitVariantFromFileTimeArray").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(prgft), cElems.toInt(), address(pvar))

fun InitVariantFromFileTimeArray(prgft: CValuesRef<*>?, cElems: UInt, pvar: CValuesRef<*>?): Int = memScoped { InitVariantFromFileTimeArray(prgft?.getPointer(this), cElems, pvar?.getPointer(this)) }

fun InitVariantFromVariantArrayElem(varIn: CPointer<*>?, iElem: UInt, pvar: CPointer<*>?): Int = proc(procs, 23, "PROPSYS.dll", "InitVariantFromVariantArrayElem").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(varIn), iElem.toInt(), address(pvar))

fun InitVariantFromVariantArrayElem(varIn: CValuesRef<*>?, iElem: UInt, pvar: CValuesRef<*>?): Int = memScoped { InitVariantFromVariantArrayElem(varIn?.getPointer(this), iElem, pvar?.getPointer(this)) }

fun InitVariantFromBooleanArray(prgf: CPointer<*>?, cElems: UInt, pvar: CPointer<*>?): Int = proc(procs, 24, "PROPSYS.dll", "InitVariantFromBooleanArray").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(prgf), cElems.toInt(), address(pvar))

fun InitVariantFromBooleanArray(prgf: CValuesRef<*>?, cElems: UInt, pvar: CValuesRef<*>?): Int = memScoped { InitVariantFromBooleanArray(prgf?.getPointer(this), cElems, pvar?.getPointer(this)) }

fun InitVariantFromInt16Array(prgn: CPointer<*>?, cElems: UInt, pvar: CPointer<*>?): Int = proc(procs, 25, "PROPSYS.dll", "InitVariantFromInt16Array").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(prgn), cElems.toInt(), address(pvar))

fun InitVariantFromInt16Array(prgn: CValuesRef<*>?, cElems: UInt, pvar: CValuesRef<*>?): Int = memScoped { InitVariantFromInt16Array(prgn?.getPointer(this), cElems, pvar?.getPointer(this)) }

fun InitVariantFromUInt16Array(prgn: CPointer<*>?, cElems: UInt, pvar: CPointer<*>?): Int = proc(procs, 26, "PROPSYS.dll", "InitVariantFromUInt16Array").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(prgn), cElems.toInt(), address(pvar))

fun InitVariantFromUInt16Array(prgn: CValuesRef<*>?, cElems: UInt, pvar: CValuesRef<*>?): Int = memScoped { InitVariantFromUInt16Array(prgn?.getPointer(this), cElems, pvar?.getPointer(this)) }

fun InitVariantFromInt32Array(prgn: CPointer<*>?, cElems: UInt, pvar: CPointer<*>?): Int = proc(procs, 27, "PROPSYS.dll", "InitVariantFromInt32Array").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(prgn), cElems.toInt(), address(pvar))

fun InitVariantFromInt32Array(prgn: CValuesRef<*>?, cElems: UInt, pvar: CValuesRef<*>?): Int = memScoped { InitVariantFromInt32Array(prgn?.getPointer(this), cElems, pvar?.getPointer(this)) }

fun InitVariantFromUInt32Array(prgn: CPointer<*>?, cElems: UInt, pvar: CPointer<*>?): Int = proc(procs, 28, "PROPSYS.dll", "InitVariantFromUInt32Array").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(prgn), cElems.toInt(), address(pvar))

fun InitVariantFromUInt32Array(prgn: CValuesRef<*>?, cElems: UInt, pvar: CValuesRef<*>?): Int = memScoped { InitVariantFromUInt32Array(prgn?.getPointer(this), cElems, pvar?.getPointer(this)) }

fun InitVariantFromInt64Array(prgn: CPointer<*>?, cElems: UInt, pvar: CPointer<*>?): Int = proc(procs, 29, "PROPSYS.dll", "InitVariantFromInt64Array").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(prgn), cElems.toInt(), address(pvar))

fun InitVariantFromInt64Array(prgn: CValuesRef<*>?, cElems: UInt, pvar: CValuesRef<*>?): Int = memScoped { InitVariantFromInt64Array(prgn?.getPointer(this), cElems, pvar?.getPointer(this)) }

fun InitVariantFromUInt64Array(prgn: CPointer<*>?, cElems: UInt, pvar: CPointer<*>?): Int = proc(procs, 30, "PROPSYS.dll", "InitVariantFromUInt64Array").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(prgn), cElems.toInt(), address(pvar))

fun InitVariantFromUInt64Array(prgn: CValuesRef<*>?, cElems: UInt, pvar: CValuesRef<*>?): Int = memScoped { InitVariantFromUInt64Array(prgn?.getPointer(this), cElems, pvar?.getPointer(this)) }

fun InitVariantFromDoubleArray(prgn: CPointer<*>?, cElems: UInt, pvar: CPointer<*>?): Int = proc(procs, 31, "PROPSYS.dll", "InitVariantFromDoubleArray").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(prgn), cElems.toInt(), address(pvar))

fun InitVariantFromDoubleArray(prgn: CValuesRef<*>?, cElems: UInt, pvar: CValuesRef<*>?): Int = memScoped { InitVariantFromDoubleArray(prgn?.getPointer(this), cElems, pvar?.getPointer(this)) }

fun InitVariantFromStringArray(prgsz: CPointer<*>?, cElems: UInt, pvar: CPointer<*>?): Int = proc(procs, 32, "PROPSYS.dll", "InitVariantFromStringArray").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(prgsz), cElems.toInt(), address(pvar))

fun InitVariantFromStringArray(prgsz: CValuesRef<*>?, cElems: UInt, pvar: CValuesRef<*>?): Int = memScoped { InitVariantFromStringArray(prgsz?.getPointer(this), cElems, pvar?.getPointer(this)) }

fun VariantToBooleanWithDefault(varIn: CPointer<*>?, fDefault: Int): Int = proc(procs, 33, "PROPSYS.dll", "VariantToBooleanWithDefault").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(varIn), fDefault)

fun VariantToBooleanWithDefault(varIn: CValuesRef<*>?, fDefault: Int): Int = memScoped { VariantToBooleanWithDefault(varIn?.getPointer(this), fDefault) }

fun VariantToInt16WithDefault(varIn: CPointer<*>?, iDefault: Short): Short = proc(procs, 34, "PROPSYS.dll", "VariantToInt16WithDefault").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(varIn), iDefault.toInt()).toShort()

fun VariantToInt16WithDefault(varIn: CValuesRef<*>?, iDefault: Short): Short = memScoped { VariantToInt16WithDefault(varIn?.getPointer(this), iDefault) }

fun VariantToUInt16WithDefault(varIn: CPointer<*>?, uiDefault: UShort): UShort = proc(procs, 35, "PROPSYS.dll", "VariantToUInt16WithDefault").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(varIn), uiDefault.toInt()).toUShort()

fun VariantToUInt16WithDefault(varIn: CValuesRef<*>?, uiDefault: UShort): UShort = memScoped { VariantToUInt16WithDefault(varIn?.getPointer(this), uiDefault) }

fun VariantToInt32WithDefault(varIn: CPointer<*>?, lDefault: Int): Int = proc(procs, 36, "PROPSYS.dll", "VariantToInt32WithDefault").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(varIn), lDefault)

fun VariantToInt32WithDefault(varIn: CValuesRef<*>?, lDefault: Int): Int = memScoped { VariantToInt32WithDefault(varIn?.getPointer(this), lDefault) }

fun VariantToUInt32WithDefault(varIn: CPointer<*>?, ulDefault: UInt): UInt = proc(procs, 37, "PROPSYS.dll", "VariantToUInt32WithDefault").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(varIn), ulDefault.toInt()).toUInt()

fun VariantToUInt32WithDefault(varIn: CValuesRef<*>?, ulDefault: UInt): UInt = memScoped { VariantToUInt32WithDefault(varIn?.getPointer(this), ulDefault) }

fun VariantToInt64WithDefault(varIn: CPointer<*>?, llDefault: Long): Long = proc(procs, 38, "PROPSYS.dll", "VariantToInt64WithDefault").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(varIn), llDefault)

fun VariantToInt64WithDefault(varIn: CValuesRef<*>?, llDefault: Long): Long = memScoped { VariantToInt64WithDefault(varIn?.getPointer(this), llDefault) }

fun VariantToUInt64WithDefault(varIn: CPointer<*>?, ullDefault: ULong): ULong = proc(procs, 39, "PROPSYS.dll", "VariantToUInt64WithDefault").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(varIn), ullDefault.toLong()).toULong()

fun VariantToUInt64WithDefault(varIn: CValuesRef<*>?, ullDefault: ULong): ULong = memScoped { VariantToUInt64WithDefault(varIn?.getPointer(this), ullDefault) }

fun VariantToDoubleWithDefault(varIn: CPointer<*>?, dblDefault: Double): Double = proc(procs, 40, "PROPSYS.dll", "VariantToDoubleWithDefault").toCPointer<CFunction<(Long, Double) -> Double>>()!!(address(varIn), dblDefault)

fun VariantToDoubleWithDefault(varIn: CValuesRef<*>?, dblDefault: Double): Double = memScoped { VariantToDoubleWithDefault(varIn?.getPointer(this), dblDefault) }

fun VariantToStringWithDefault(varIn: CPointer<*>?, pszDefault: CPointer<*>?): COpaquePointer? = proc(procs, 41, "PROPSYS.dll", "VariantToStringWithDefault").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(varIn), address(pszDefault)).toCPointer<COpaque>()

fun VariantToStringWithDefault(varIn: CValuesRef<*>?, pszDefault: CValuesRef<*>?): COpaquePointer? = memScoped { VariantToStringWithDefault(varIn?.getPointer(this), pszDefault?.getPointer(this)) }

fun VariantToBoolean(varIn: CPointer<*>?, pfRet: CPointer<*>?): Int = proc(procs, 42, "PROPSYS.dll", "VariantToBoolean").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(varIn), address(pfRet))

fun VariantToBoolean(varIn: CValuesRef<*>?, pfRet: CValuesRef<*>?): Int = memScoped { VariantToBoolean(varIn?.getPointer(this), pfRet?.getPointer(this)) }

fun VariantToInt16(varIn: CPointer<*>?, piRet: CPointer<*>?): Int = proc(procs, 43, "PROPSYS.dll", "VariantToInt16").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(varIn), address(piRet))

fun VariantToInt16(varIn: CValuesRef<*>?, piRet: CValuesRef<*>?): Int = memScoped { VariantToInt16(varIn?.getPointer(this), piRet?.getPointer(this)) }

fun VariantToUInt16(varIn: CPointer<*>?, puiRet: CPointer<*>?): Int = proc(procs, 44, "PROPSYS.dll", "VariantToUInt16").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(varIn), address(puiRet))

fun VariantToUInt16(varIn: CValuesRef<*>?, puiRet: CValuesRef<*>?): Int = memScoped { VariantToUInt16(varIn?.getPointer(this), puiRet?.getPointer(this)) }

fun VariantToInt32(varIn: CPointer<*>?, plRet: CPointer<*>?): Int = proc(procs, 45, "PROPSYS.dll", "VariantToInt32").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(varIn), address(plRet))

fun VariantToInt32(varIn: CValuesRef<*>?, plRet: CValuesRef<*>?): Int = memScoped { VariantToInt32(varIn?.getPointer(this), plRet?.getPointer(this)) }

fun VariantToUInt32(varIn: CPointer<*>?, pulRet: CPointer<*>?): Int = proc(procs, 46, "PROPSYS.dll", "VariantToUInt32").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(varIn), address(pulRet))

fun VariantToUInt32(varIn: CValuesRef<*>?, pulRet: CValuesRef<*>?): Int = memScoped { VariantToUInt32(varIn?.getPointer(this), pulRet?.getPointer(this)) }

fun VariantToInt64(varIn: CPointer<*>?, pllRet: CPointer<*>?): Int = proc(procs, 47, "PROPSYS.dll", "VariantToInt64").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(varIn), address(pllRet))

fun VariantToInt64(varIn: CValuesRef<*>?, pllRet: CValuesRef<*>?): Int = memScoped { VariantToInt64(varIn?.getPointer(this), pllRet?.getPointer(this)) }

fun VariantToUInt64(varIn: CPointer<*>?, pullRet: CPointer<*>?): Int = proc(procs, 48, "PROPSYS.dll", "VariantToUInt64").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(varIn), address(pullRet))

fun VariantToUInt64(varIn: CValuesRef<*>?, pullRet: CValuesRef<*>?): Int = memScoped { VariantToUInt64(varIn?.getPointer(this), pullRet?.getPointer(this)) }

fun VariantToDouble(varIn: CPointer<*>?, pdblRet: CPointer<*>?): Int = proc(procs, 49, "PROPSYS.dll", "VariantToDouble").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(varIn), address(pdblRet))

fun VariantToDouble(varIn: CValuesRef<*>?, pdblRet: CValuesRef<*>?): Int = memScoped { VariantToDouble(varIn?.getPointer(this), pdblRet?.getPointer(this)) }

fun VariantToBuffer(varIn: CPointer<*>?, pv: CPointer<*>?, cb: UInt): Int = proc(procs, 50, "PROPSYS.dll", "VariantToBuffer").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(varIn), address(pv), cb.toInt())

fun VariantToBuffer(varIn: CValuesRef<*>?, pv: CValuesRef<*>?, cb: UInt): Int = memScoped { VariantToBuffer(varIn?.getPointer(this), pv?.getPointer(this), cb) }

fun VariantToGUID(varIn: CPointer<*>?, pguid: CPointer<*>?): Int = proc(procs, 51, "PROPSYS.dll", "VariantToGUID").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(varIn), address(pguid))

fun VariantToGUID(varIn: CValuesRef<*>?, pguid: CValuesRef<*>?): Int = memScoped { VariantToGUID(varIn?.getPointer(this), pguid?.getPointer(this)) }

fun VariantToString(varIn: CPointer<*>?, pszBuf: CPointer<*>?, cchBuf: UInt): Int = proc(procs, 52, "PROPSYS.dll", "VariantToString").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(varIn), address(pszBuf), cchBuf.toInt())

fun VariantToString(varIn: CValuesRef<*>?, pszBuf: CValuesRef<*>?, cchBuf: UInt): Int = memScoped { VariantToString(varIn?.getPointer(this), pszBuf?.getPointer(this), cchBuf) }

fun VariantToStringAlloc(varIn: CPointer<*>?, ppszBuf: CPointer<*>?): Int = proc(procs, 53, "PROPSYS.dll", "VariantToStringAlloc").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(varIn), address(ppszBuf))

fun VariantToStringAlloc(varIn: CValuesRef<*>?, ppszBuf: CValuesRef<*>?): Int = memScoped { VariantToStringAlloc(varIn?.getPointer(this), ppszBuf?.getPointer(this)) }

fun VariantToDosDateTime(varIn: CPointer<*>?, pwDate: CPointer<*>?, pwTime: CPointer<*>?): Int = proc(procs, 54, "PROPSYS.dll", "VariantToDosDateTime").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(varIn), address(pwDate), address(pwTime))

fun VariantToDosDateTime(varIn: CValuesRef<*>?, pwDate: CValuesRef<*>?, pwTime: CValuesRef<*>?): Int = memScoped { VariantToDosDateTime(varIn?.getPointer(this), pwDate?.getPointer(this), pwTime?.getPointer(this)) }

fun VariantToFileTime(varIn: CPointer<*>?, stfOut: Int, pftOut: CPointer<*>?): Int = proc(procs, 55, "PROPSYS.dll", "VariantToFileTime").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(varIn), stfOut, address(pftOut))

fun VariantToFileTime(varIn: CValuesRef<*>?, stfOut: Int, pftOut: CValuesRef<*>?): Int = memScoped { VariantToFileTime(varIn?.getPointer(this), stfOut, pftOut?.getPointer(this)) }

fun VariantGetElementCount(varIn: CPointer<*>?): UInt = proc(procs, 56, "PROPSYS.dll", "VariantGetElementCount").toCPointer<CFunction<(Long) -> Int>>()!!(address(varIn)).toUInt()

fun VariantGetElementCount(varIn: CValuesRef<*>?): UInt = memScoped { VariantGetElementCount(varIn?.getPointer(this)) }

fun VariantToBooleanArray(`var`: CPointer<*>?, prgf: CPointer<*>?, crgn: UInt, pcElem: CPointer<*>?): Int = proc(procs, 57, "PROPSYS.dll", "VariantToBooleanArray").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(`var`), address(prgf), crgn.toInt(), address(pcElem))

fun VariantToBooleanArray(`var`: CValuesRef<*>?, prgf: CValuesRef<*>?, crgn: UInt, pcElem: CValuesRef<*>?): Int = memScoped { VariantToBooleanArray(`var`?.getPointer(this), prgf?.getPointer(this), crgn, pcElem?.getPointer(this)) }

fun VariantToInt16Array(`var`: CPointer<*>?, prgn: CPointer<*>?, crgn: UInt, pcElem: CPointer<*>?): Int = proc(procs, 58, "PROPSYS.dll", "VariantToInt16Array").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(`var`), address(prgn), crgn.toInt(), address(pcElem))

fun VariantToInt16Array(`var`: CValuesRef<*>?, prgn: CValuesRef<*>?, crgn: UInt, pcElem: CValuesRef<*>?): Int = memScoped { VariantToInt16Array(`var`?.getPointer(this), prgn?.getPointer(this), crgn, pcElem?.getPointer(this)) }

fun VariantToUInt16Array(`var`: CPointer<*>?, prgn: CPointer<*>?, crgn: UInt, pcElem: CPointer<*>?): Int = proc(procs, 59, "PROPSYS.dll", "VariantToUInt16Array").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(`var`), address(prgn), crgn.toInt(), address(pcElem))

fun VariantToUInt16Array(`var`: CValuesRef<*>?, prgn: CValuesRef<*>?, crgn: UInt, pcElem: CValuesRef<*>?): Int = memScoped { VariantToUInt16Array(`var`?.getPointer(this), prgn?.getPointer(this), crgn, pcElem?.getPointer(this)) }

fun VariantToInt32Array(`var`: CPointer<*>?, prgn: CPointer<*>?, crgn: UInt, pcElem: CPointer<*>?): Int = proc(procs, 60, "PROPSYS.dll", "VariantToInt32Array").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(`var`), address(prgn), crgn.toInt(), address(pcElem))

fun VariantToInt32Array(`var`: CValuesRef<*>?, prgn: CValuesRef<*>?, crgn: UInt, pcElem: CValuesRef<*>?): Int = memScoped { VariantToInt32Array(`var`?.getPointer(this), prgn?.getPointer(this), crgn, pcElem?.getPointer(this)) }

fun VariantToUInt32Array(`var`: CPointer<*>?, prgn: CPointer<*>?, crgn: UInt, pcElem: CPointer<*>?): Int = proc(procs, 61, "PROPSYS.dll", "VariantToUInt32Array").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(`var`), address(prgn), crgn.toInt(), address(pcElem))

fun VariantToUInt32Array(`var`: CValuesRef<*>?, prgn: CValuesRef<*>?, crgn: UInt, pcElem: CValuesRef<*>?): Int = memScoped { VariantToUInt32Array(`var`?.getPointer(this), prgn?.getPointer(this), crgn, pcElem?.getPointer(this)) }

fun VariantToInt64Array(`var`: CPointer<*>?, prgn: CPointer<*>?, crgn: UInt, pcElem: CPointer<*>?): Int = proc(procs, 62, "PROPSYS.dll", "VariantToInt64Array").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(`var`), address(prgn), crgn.toInt(), address(pcElem))

fun VariantToInt64Array(`var`: CValuesRef<*>?, prgn: CValuesRef<*>?, crgn: UInt, pcElem: CValuesRef<*>?): Int = memScoped { VariantToInt64Array(`var`?.getPointer(this), prgn?.getPointer(this), crgn, pcElem?.getPointer(this)) }

fun VariantToUInt64Array(`var`: CPointer<*>?, prgn: CPointer<*>?, crgn: UInt, pcElem: CPointer<*>?): Int = proc(procs, 63, "PROPSYS.dll", "VariantToUInt64Array").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(`var`), address(prgn), crgn.toInt(), address(pcElem))

fun VariantToUInt64Array(`var`: CValuesRef<*>?, prgn: CValuesRef<*>?, crgn: UInt, pcElem: CValuesRef<*>?): Int = memScoped { VariantToUInt64Array(`var`?.getPointer(this), prgn?.getPointer(this), crgn, pcElem?.getPointer(this)) }

fun VariantToDoubleArray(`var`: CPointer<*>?, prgn: CPointer<*>?, crgn: UInt, pcElem: CPointer<*>?): Int = proc(procs, 64, "PROPSYS.dll", "VariantToDoubleArray").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(`var`), address(prgn), crgn.toInt(), address(pcElem))

fun VariantToDoubleArray(`var`: CValuesRef<*>?, prgn: CValuesRef<*>?, crgn: UInt, pcElem: CValuesRef<*>?): Int = memScoped { VariantToDoubleArray(`var`?.getPointer(this), prgn?.getPointer(this), crgn, pcElem?.getPointer(this)) }

fun VariantToStringArray(`var`: CPointer<*>?, prgsz: CPointer<*>?, crgsz: UInt, pcElem: CPointer<*>?): Int = proc(procs, 65, "PROPSYS.dll", "VariantToStringArray").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(`var`), address(prgsz), crgsz.toInt(), address(pcElem))

fun VariantToStringArray(`var`: CValuesRef<*>?, prgsz: CValuesRef<*>?, crgsz: UInt, pcElem: CValuesRef<*>?): Int = memScoped { VariantToStringArray(`var`?.getPointer(this), prgsz?.getPointer(this), crgsz, pcElem?.getPointer(this)) }

fun VariantToBooleanArrayAlloc(`var`: CPointer<*>?, pprgf: CPointer<*>?, pcElem: CPointer<*>?): Int = proc(procs, 66, "PROPSYS.dll", "VariantToBooleanArrayAlloc").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(`var`), address(pprgf), address(pcElem))

fun VariantToBooleanArrayAlloc(`var`: CValuesRef<*>?, pprgf: CValuesRef<*>?, pcElem: CValuesRef<*>?): Int = memScoped { VariantToBooleanArrayAlloc(`var`?.getPointer(this), pprgf?.getPointer(this), pcElem?.getPointer(this)) }

fun VariantToInt16ArrayAlloc(`var`: CPointer<*>?, pprgn: CPointer<*>?, pcElem: CPointer<*>?): Int = proc(procs, 67, "PROPSYS.dll", "VariantToInt16ArrayAlloc").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(`var`), address(pprgn), address(pcElem))

fun VariantToInt16ArrayAlloc(`var`: CValuesRef<*>?, pprgn: CValuesRef<*>?, pcElem: CValuesRef<*>?): Int = memScoped { VariantToInt16ArrayAlloc(`var`?.getPointer(this), pprgn?.getPointer(this), pcElem?.getPointer(this)) }

fun VariantToUInt16ArrayAlloc(`var`: CPointer<*>?, pprgn: CPointer<*>?, pcElem: CPointer<*>?): Int = proc(procs, 68, "PROPSYS.dll", "VariantToUInt16ArrayAlloc").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(`var`), address(pprgn), address(pcElem))

fun VariantToUInt16ArrayAlloc(`var`: CValuesRef<*>?, pprgn: CValuesRef<*>?, pcElem: CValuesRef<*>?): Int = memScoped { VariantToUInt16ArrayAlloc(`var`?.getPointer(this), pprgn?.getPointer(this), pcElem?.getPointer(this)) }

fun VariantToInt32ArrayAlloc(`var`: CPointer<*>?, pprgn: CPointer<*>?, pcElem: CPointer<*>?): Int = proc(procs, 69, "PROPSYS.dll", "VariantToInt32ArrayAlloc").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(`var`), address(pprgn), address(pcElem))

fun VariantToInt32ArrayAlloc(`var`: CValuesRef<*>?, pprgn: CValuesRef<*>?, pcElem: CValuesRef<*>?): Int = memScoped { VariantToInt32ArrayAlloc(`var`?.getPointer(this), pprgn?.getPointer(this), pcElem?.getPointer(this)) }

fun VariantToUInt32ArrayAlloc(`var`: CPointer<*>?, pprgn: CPointer<*>?, pcElem: CPointer<*>?): Int = proc(procs, 70, "PROPSYS.dll", "VariantToUInt32ArrayAlloc").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(`var`), address(pprgn), address(pcElem))

fun VariantToUInt32ArrayAlloc(`var`: CValuesRef<*>?, pprgn: CValuesRef<*>?, pcElem: CValuesRef<*>?): Int = memScoped { VariantToUInt32ArrayAlloc(`var`?.getPointer(this), pprgn?.getPointer(this), pcElem?.getPointer(this)) }

fun VariantToInt64ArrayAlloc(`var`: CPointer<*>?, pprgn: CPointer<*>?, pcElem: CPointer<*>?): Int = proc(procs, 71, "PROPSYS.dll", "VariantToInt64ArrayAlloc").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(`var`), address(pprgn), address(pcElem))

fun VariantToInt64ArrayAlloc(`var`: CValuesRef<*>?, pprgn: CValuesRef<*>?, pcElem: CValuesRef<*>?): Int = memScoped { VariantToInt64ArrayAlloc(`var`?.getPointer(this), pprgn?.getPointer(this), pcElem?.getPointer(this)) }

fun VariantToUInt64ArrayAlloc(`var`: CPointer<*>?, pprgn: CPointer<*>?, pcElem: CPointer<*>?): Int = proc(procs, 72, "PROPSYS.dll", "VariantToUInt64ArrayAlloc").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(`var`), address(pprgn), address(pcElem))

fun VariantToUInt64ArrayAlloc(`var`: CValuesRef<*>?, pprgn: CValuesRef<*>?, pcElem: CValuesRef<*>?): Int = memScoped { VariantToUInt64ArrayAlloc(`var`?.getPointer(this), pprgn?.getPointer(this), pcElem?.getPointer(this)) }

fun VariantToDoubleArrayAlloc(`var`: CPointer<*>?, pprgn: CPointer<*>?, pcElem: CPointer<*>?): Int = proc(procs, 73, "PROPSYS.dll", "VariantToDoubleArrayAlloc").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(`var`), address(pprgn), address(pcElem))

fun VariantToDoubleArrayAlloc(`var`: CValuesRef<*>?, pprgn: CValuesRef<*>?, pcElem: CValuesRef<*>?): Int = memScoped { VariantToDoubleArrayAlloc(`var`?.getPointer(this), pprgn?.getPointer(this), pcElem?.getPointer(this)) }

fun VariantToStringArrayAlloc(`var`: CPointer<*>?, pprgsz: CPointer<*>?, pcElem: CPointer<*>?): Int = proc(procs, 74, "PROPSYS.dll", "VariantToStringArrayAlloc").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(`var`), address(pprgsz), address(pcElem))

fun VariantToStringArrayAlloc(`var`: CValuesRef<*>?, pprgsz: CValuesRef<*>?, pcElem: CValuesRef<*>?): Int = memScoped { VariantToStringArrayAlloc(`var`?.getPointer(this), pprgsz?.getPointer(this), pcElem?.getPointer(this)) }

fun VariantGetBooleanElem(`var`: CPointer<*>?, iElem: UInt, pfVal: CPointer<*>?): Int = proc(procs, 75, "PROPSYS.dll", "VariantGetBooleanElem").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(`var`), iElem.toInt(), address(pfVal))

fun VariantGetBooleanElem(`var`: CValuesRef<*>?, iElem: UInt, pfVal: CValuesRef<*>?): Int = memScoped { VariantGetBooleanElem(`var`?.getPointer(this), iElem, pfVal?.getPointer(this)) }

fun VariantGetInt16Elem(`var`: CPointer<*>?, iElem: UInt, pnVal: CPointer<*>?): Int = proc(procs, 76, "PROPSYS.dll", "VariantGetInt16Elem").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(`var`), iElem.toInt(), address(pnVal))

fun VariantGetInt16Elem(`var`: CValuesRef<*>?, iElem: UInt, pnVal: CValuesRef<*>?): Int = memScoped { VariantGetInt16Elem(`var`?.getPointer(this), iElem, pnVal?.getPointer(this)) }

fun VariantGetUInt16Elem(`var`: CPointer<*>?, iElem: UInt, pnVal: CPointer<*>?): Int = proc(procs, 77, "PROPSYS.dll", "VariantGetUInt16Elem").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(`var`), iElem.toInt(), address(pnVal))

fun VariantGetUInt16Elem(`var`: CValuesRef<*>?, iElem: UInt, pnVal: CValuesRef<*>?): Int = memScoped { VariantGetUInt16Elem(`var`?.getPointer(this), iElem, pnVal?.getPointer(this)) }

fun VariantGetInt32Elem(`var`: CPointer<*>?, iElem: UInt, pnVal: CPointer<*>?): Int = proc(procs, 78, "PROPSYS.dll", "VariantGetInt32Elem").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(`var`), iElem.toInt(), address(pnVal))

fun VariantGetInt32Elem(`var`: CValuesRef<*>?, iElem: UInt, pnVal: CValuesRef<*>?): Int = memScoped { VariantGetInt32Elem(`var`?.getPointer(this), iElem, pnVal?.getPointer(this)) }

fun VariantGetUInt32Elem(`var`: CPointer<*>?, iElem: UInt, pnVal: CPointer<*>?): Int = proc(procs, 79, "PROPSYS.dll", "VariantGetUInt32Elem").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(`var`), iElem.toInt(), address(pnVal))

fun VariantGetUInt32Elem(`var`: CValuesRef<*>?, iElem: UInt, pnVal: CValuesRef<*>?): Int = memScoped { VariantGetUInt32Elem(`var`?.getPointer(this), iElem, pnVal?.getPointer(this)) }

fun VariantGetInt64Elem(`var`: CPointer<*>?, iElem: UInt, pnVal: CPointer<*>?): Int = proc(procs, 80, "PROPSYS.dll", "VariantGetInt64Elem").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(`var`), iElem.toInt(), address(pnVal))

fun VariantGetInt64Elem(`var`: CValuesRef<*>?, iElem: UInt, pnVal: CValuesRef<*>?): Int = memScoped { VariantGetInt64Elem(`var`?.getPointer(this), iElem, pnVal?.getPointer(this)) }

fun VariantGetUInt64Elem(`var`: CPointer<*>?, iElem: UInt, pnVal: CPointer<*>?): Int = proc(procs, 81, "PROPSYS.dll", "VariantGetUInt64Elem").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(`var`), iElem.toInt(), address(pnVal))

fun VariantGetUInt64Elem(`var`: CValuesRef<*>?, iElem: UInt, pnVal: CValuesRef<*>?): Int = memScoped { VariantGetUInt64Elem(`var`?.getPointer(this), iElem, pnVal?.getPointer(this)) }

fun VariantGetDoubleElem(`var`: CPointer<*>?, iElem: UInt, pnVal: CPointer<*>?): Int = proc(procs, 82, "PROPSYS.dll", "VariantGetDoubleElem").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(`var`), iElem.toInt(), address(pnVal))

fun VariantGetDoubleElem(`var`: CValuesRef<*>?, iElem: UInt, pnVal: CValuesRef<*>?): Int = memScoped { VariantGetDoubleElem(`var`?.getPointer(this), iElem, pnVal?.getPointer(this)) }

fun VariantGetStringElem(`var`: CPointer<*>?, iElem: UInt, ppszVal: CPointer<*>?): Int = proc(procs, 83, "PROPSYS.dll", "VariantGetStringElem").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(`var`), iElem.toInt(), address(ppszVal))

fun VariantGetStringElem(`var`: CValuesRef<*>?, iElem: UInt, ppszVal: CValuesRef<*>?): Int = memScoped { VariantGetStringElem(`var`?.getPointer(this), iElem, ppszVal?.getPointer(this)) }

fun ClearVariantArray(pvars: CPointer<*>?, cvars: UInt): Unit = proc(procs, 84, "PROPSYS.dll", "ClearVariantArray").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(pvars), cvars.toInt())

fun ClearVariantArray(pvars: CValuesRef<*>?, cvars: UInt): Unit = memScoped { ClearVariantArray(pvars?.getPointer(this), cvars) }

fun VariantCompare(var1: CPointer<*>?, var2: CPointer<*>?): Int = proc(procs, 85, "PROPSYS.dll", "VariantCompare").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(var1), address(var2))

fun VariantCompare(var1: CValuesRef<*>?, var2: CValuesRef<*>?): Int = memScoped { VariantCompare(var1?.getPointer(this), var2?.getPointer(this)) }

typealias DRAWPROGRESSFLAGS = Int

const val DPF_NONE: Int = 0

const val DPF_MARQUEE: Int = 1

const val DPF_MARQUEE_COMPLETE: Int = 2

const val DPF_ERROR: Int = 4

const val DPF_WARNING: Int = 8

const val DPF_STOPPED: Int = 16

typealias PSTIME_FLAGS = Int

const val PSTF_UTC: Int = 0

const val PSTF_LOCAL: Int = 1

typealias VARENUM = UShort

const val VT_EMPTY: UShort = 0u

const val VT_NULL: UShort = 1u

const val VT_I2: UShort = 2u

const val VT_I4: UShort = 3u

const val VT_R4: UShort = 4u

const val VT_R8: UShort = 5u

const val VT_CY: UShort = 6u

const val VT_DATE: UShort = 7u

const val VT_BSTR: UShort = 8u

const val VT_DISPATCH: UShort = 9u

const val VT_ERROR: UShort = 10u

const val VT_BOOL: UShort = 11u

const val VT_VARIANT: UShort = 12u

const val VT_UNKNOWN: UShort = 13u

const val VT_DECIMAL: UShort = 14u

const val VT_I1: UShort = 16u

const val VT_UI1: UShort = 17u

const val VT_UI2: UShort = 18u

const val VT_UI4: UShort = 19u

const val VT_I8: UShort = 20u

const val VT_UI8: UShort = 21u

const val VT_INT: UShort = 22u

const val VT_UINT: UShort = 23u

const val VT_VOID: UShort = 24u

const val VT_HRESULT: UShort = 25u

const val VT_PTR: UShort = 26u

const val VT_SAFEARRAY: UShort = 27u

const val VT_CARRAY: UShort = 28u

const val VT_USERDEFINED: UShort = 29u

const val VT_LPSTR: UShort = 30u

const val VT_LPWSTR: UShort = 31u

const val VT_RECORD: UShort = 36u

const val VT_INT_PTR: UShort = 37u

const val VT_UINT_PTR: UShort = 38u

const val VT_FILETIME: UShort = 64u

const val VT_BLOB: UShort = 65u

const val VT_STREAM: UShort = 66u

const val VT_STORAGE: UShort = 67u

const val VT_STREAMED_OBJECT: UShort = 68u

const val VT_STORED_OBJECT: UShort = 69u

const val VT_BLOB_OBJECT: UShort = 70u

const val VT_CF: UShort = 71u

const val VT_CLSID: UShort = 72u

const val VT_VERSIONED_STREAM: UShort = 73u

const val VT_BSTR_BLOB: UShort = 4095u

const val VT_VECTOR: UShort = 4096u

const val VT_ARRAY: UShort = 8192u

const val VT_BYREF: UShort = 16384u

const val VT_RESERVED: UShort = 32768u

const val VT_ILLEGAL: UShort = 65535u

const val VT_ILLEGALMASKED: UShort = 4095u

const val VT_TYPEMASK: UShort = 4095u

class VARIANT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(16, 8)

                class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
                    companion object : CStructVar.Type(16, 8)

                    var pvRecord: COpaquePointer?
                        get() = memberAt<COpaquePointerVar>(0L).value
                        set(value) {
                            memberAt<COpaquePointerVar>(0L).value = value
                        }
                    var pRecInfo: COpaquePointer?
                        get() = memberAt<COpaquePointerVar>(8L).value
                        set(value) {
                            memberAt<COpaquePointerVar>(8L).value = value
                        }
                }

                var llVal: Long
                    get() = memberAt<LongVar>(0L).value
                    set(value) {
                        memberAt<LongVar>(0L).value = value
                    }
                var lVal: Int
                    get() = memberAt<IntVar>(0L).value
                    set(value) {
                        memberAt<IntVar>(0L).value = value
                    }
                var bVal: UByte
                    get() = memberAt<UByteVar>(0L).value
                    set(value) {
                        memberAt<UByteVar>(0L).value = value
                    }
                var iVal: Short
                    get() = memberAt<ShortVar>(0L).value
                    set(value) {
                        memberAt<ShortVar>(0L).value = value
                    }
                var fltVal: Float
                    get() = memberAt<FloatVar>(0L).value
                    set(value) {
                        memberAt<FloatVar>(0L).value = value
                    }
                var dblVal: Double
                    get() = memberAt<DoubleVar>(0L).value
                    set(value) {
                        memberAt<DoubleVar>(0L).value = value
                    }
                var boolVal: Short
                    get() = memberAt<ShortVar>(0L).value
                    set(value) {
                        memberAt<ShortVar>(0L).value = value
                    }
                var __OBSOLETE__VARIANT_BOOL: Short
                    get() = memberAt<ShortVar>(0L).value
                    set(value) {
                        memberAt<ShortVar>(0L).value = value
                    }
                var scode: Int
                    get() = memberAt<IntVar>(0L).value
                    set(value) {
                        memberAt<IntVar>(0L).value = value
                    }
                val cyVal: windows.win32.system.com.CY get() = memberAt(0L)
                var date: Double
                    get() = memberAt<DoubleVar>(0L).value
                    set(value) {
                        memberAt<DoubleVar>(0L).value = value
                    }
                var bstrVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var punkVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pdispVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var parray: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pbVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var piVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var plVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pllVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pfltVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pdblVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pboolVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var __OBSOLETE__VARIANT_PBOOL: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pscode: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pcyVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pdate: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pbstrVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var ppunkVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var ppdispVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pparray: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pvarVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var byref: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var cVal: Byte
                    get() = memberAt<ByteVar>(0L).value
                    set(value) {
                        memberAt<ByteVar>(0L).value = value
                    }
                var uiVal: UShort
                    get() = memberAt<UShortVar>(0L).value
                    set(value) {
                        memberAt<UShortVar>(0L).value = value
                    }
                var ulVal: UInt
                    get() = memberAt<UIntVar>(0L).value
                    set(value) {
                        memberAt<UIntVar>(0L).value = value
                    }
                var ullVal: ULong
                    get() = memberAt<ULongVar>(0L).value
                    set(value) {
                        memberAt<ULongVar>(0L).value = value
                    }
                var intVal: Int
                    get() = memberAt<IntVar>(0L).value
                    set(value) {
                        memberAt<IntVar>(0L).value = value
                    }
                var uintVal: UInt
                    get() = memberAt<UIntVar>(0L).value
                    set(value) {
                        memberAt<UIntVar>(0L).value = value
                    }
                var pdecVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pcVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var puiVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pulVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pullVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var pintVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                var puintVal: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(0L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(0L).value = value
                    }
                val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
            }

            var vt: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            var wReserved1: UShort
                get() = memberAt<UShortVar>(2L).value
                set(value) {
                    memberAt<UShortVar>(2L).value = value
                }
            var wReserved2: UShort
                get() = memberAt<UShortVar>(4L).value
                set(value) {
                    memberAt<UShortVar>(4L).value = value
                }
            var wReserved3: UShort
                get() = memberAt<UShortVar>(6L).value
                set(value) {
                    memberAt<UShortVar>(6L).value = value
                }
            val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        val decVal: platform.windows.DECIMAL get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

typealias VAR_CHANGE_FLAGS = UShort

const val VARIANT_NOVALUEPROP: UShort = 1u

const val VARIANT_ALPHABOOL: UShort = 2u

const val VARIANT_NOUSEROVERRIDE: UShort = 4u

const val VARIANT_CALENDAR_HIJRI: UShort = 8u

const val VARIANT_LOCALBOOL: UShort = 16u

const val VARIANT_CALENDAR_THAI: UShort = 32u

const val VARIANT_CALENDAR_GREGORIAN: UShort = 64u

const val VARIANT_USE_NLS: UShort = 128u

