@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.shell.propertiessystem

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(76)

const val PKEY_PIDSTR_MAX: UInt = 0xau

fun PSFormatForDisplay(propkey: CPointer<*>?, propvar: CPointer<*>?, pdfFlags: Int, pwszText: CPointer<*>?, cchText: UInt): Int = proc(procs, 0, "PROPSYS.dll", "PSFormatForDisplay").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(propkey), address(propvar), pdfFlags, address(pwszText), cchText.toInt())

fun PSFormatForDisplay(propkey: CValuesRef<*>?, propvar: CValuesRef<*>?, pdfFlags: Int, pwszText: CValuesRef<*>?, cchText: UInt): Int = memScoped { PSFormatForDisplay(propkey?.getPointer(this), propvar?.getPointer(this), pdfFlags, pwszText?.getPointer(this), cchText) }

fun PSFormatForDisplayAlloc(key: CPointer<*>?, propvar: CPointer<*>?, pdff: Int, ppszDisplay: CPointer<*>?): Int = proc(procs, 1, "PROPSYS.dll", "PSFormatForDisplayAlloc").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(key), address(propvar), pdff, address(ppszDisplay))

fun PSFormatForDisplayAlloc(key: CValuesRef<*>?, propvar: CValuesRef<*>?, pdff: Int, ppszDisplay: CValuesRef<*>?): Int = memScoped { PSFormatForDisplayAlloc(key?.getPointer(this), propvar?.getPointer(this), pdff, ppszDisplay?.getPointer(this)) }

fun PSFormatPropertyValue(pps: CPointer<*>?, ppd: CPointer<*>?, pdff: Int, ppszDisplay: CPointer<*>?): Int = proc(procs, 2, "PROPSYS.dll", "PSFormatPropertyValue").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pps), address(ppd), pdff, address(ppszDisplay))

fun PSFormatPropertyValue(pps: CValuesRef<*>?, ppd: CValuesRef<*>?, pdff: Int, ppszDisplay: CValuesRef<*>?): Int = memScoped { PSFormatPropertyValue(pps?.getPointer(this), ppd?.getPointer(this), pdff, ppszDisplay?.getPointer(this)) }

fun PSGetImageReferenceForValue(propkey: CPointer<*>?, propvar: CPointer<*>?, ppszImageRes: CPointer<*>?): Int = proc(procs, 3, "PROPSYS.dll", "PSGetImageReferenceForValue").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propkey), address(propvar), address(ppszImageRes))

fun PSGetImageReferenceForValue(propkey: CValuesRef<*>?, propvar: CValuesRef<*>?, ppszImageRes: CValuesRef<*>?): Int = memScoped { PSGetImageReferenceForValue(propkey?.getPointer(this), propvar?.getPointer(this), ppszImageRes?.getPointer(this)) }

fun PSStringFromPropertyKey(pkey: CPointer<*>?, psz: CPointer<*>?, cch: UInt): Int = proc(procs, 4, "PROPSYS.dll", "PSStringFromPropertyKey").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pkey), address(psz), cch.toInt())

fun PSStringFromPropertyKey(pkey: CValuesRef<*>?, psz: CValuesRef<*>?, cch: UInt): Int = memScoped { PSStringFromPropertyKey(pkey?.getPointer(this), psz?.getPointer(this), cch) }

fun PSPropertyKeyFromString(pszString: CPointer<*>?, pkey: CPointer<*>?): Int = proc(procs, 5, "PROPSYS.dll", "PSPropertyKeyFromString").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pszString), address(pkey))

fun PSPropertyKeyFromString(pszString: CValuesRef<*>?, pkey: CValuesRef<*>?): Int = memScoped { PSPropertyKeyFromString(pszString?.getPointer(this), pkey?.getPointer(this)) }

fun PSCreateMemoryPropertyStore(riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 6, "PROPSYS.dll", "PSCreateMemoryPropertyStore").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(riid), address(ppv))

fun PSCreateMemoryPropertyStore(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { PSCreateMemoryPropertyStore(riid?.getPointer(this), ppv?.getPointer(this)) }

fun PSCreateDelayedMultiplexPropertyStore(flags: Int, pdpsf: CPointer<*>?, rgStoreIds: CPointer<*>?, cStores: UInt, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 7, "PROPSYS.dll", "PSCreateDelayedMultiplexPropertyStore").toCPointer<CFunction<(Int, Long, Long, Int, Long, Long) -> Int>>()!!(flags, address(pdpsf), address(rgStoreIds), cStores.toInt(), address(riid), address(ppv))

fun PSCreateDelayedMultiplexPropertyStore(flags: Int, pdpsf: CValuesRef<*>?, rgStoreIds: CValuesRef<*>?, cStores: UInt, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { PSCreateDelayedMultiplexPropertyStore(flags, pdpsf?.getPointer(this), rgStoreIds?.getPointer(this), cStores, riid?.getPointer(this), ppv?.getPointer(this)) }

fun PSCreateMultiplexPropertyStore(prgpunkStores: CPointer<*>?, cStores: UInt, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 8, "PROPSYS.dll", "PSCreateMultiplexPropertyStore").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(prgpunkStores), cStores.toInt(), address(riid), address(ppv))

fun PSCreateMultiplexPropertyStore(prgpunkStores: CValuesRef<*>?, cStores: UInt, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { PSCreateMultiplexPropertyStore(prgpunkStores?.getPointer(this), cStores, riid?.getPointer(this), ppv?.getPointer(this)) }

fun PSCreatePropertyChangeArray(rgpropkey: CPointer<*>?, rgflags: CPointer<*>?, rgpropvar: CPointer<*>?, cChanges: UInt, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 9, "PROPSYS.dll", "PSCreatePropertyChangeArray").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(rgpropkey), address(rgflags), address(rgpropvar), cChanges.toInt(), address(riid), address(ppv))

fun PSCreatePropertyChangeArray(rgpropkey: CValuesRef<*>?, rgflags: CValuesRef<*>?, rgpropvar: CValuesRef<*>?, cChanges: UInt, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { PSCreatePropertyChangeArray(rgpropkey?.getPointer(this), rgflags?.getPointer(this), rgpropvar?.getPointer(this), cChanges, riid?.getPointer(this), ppv?.getPointer(this)) }

fun PSCreateSimplePropertyChange(flags: Int, key: CPointer<*>?, propvar: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 10, "PROPSYS.dll", "PSCreateSimplePropertyChange").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(flags, address(key), address(propvar), address(riid), address(ppv))

fun PSCreateSimplePropertyChange(flags: Int, key: CValuesRef<*>?, propvar: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { PSCreateSimplePropertyChange(flags, key?.getPointer(this), propvar?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

fun PSGetPropertyDescription(propkey: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 11, "PROPSYS.dll", "PSGetPropertyDescription").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propkey), address(riid), address(ppv))

fun PSGetPropertyDescription(propkey: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { PSGetPropertyDescription(propkey?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

fun PSGetPropertyDescriptionByName(pszCanonicalName: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 12, "PROPSYS.dll", "PSGetPropertyDescriptionByName").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pszCanonicalName), address(riid), address(ppv))

fun PSGetPropertyDescriptionByName(pszCanonicalName: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { PSGetPropertyDescriptionByName(pszCanonicalName?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

fun PSLookupPropertyHandlerCLSID(pszFilePath: CPointer<*>?, pclsid: CPointer<*>?): Int = proc(procs, 13, "PROPSYS.dll", "PSLookupPropertyHandlerCLSID").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pszFilePath), address(pclsid))

fun PSLookupPropertyHandlerCLSID(pszFilePath: CValuesRef<*>?, pclsid: CValuesRef<*>?): Int = memScoped { PSLookupPropertyHandlerCLSID(pszFilePath?.getPointer(this), pclsid?.getPointer(this)) }

fun PSGetItemPropertyHandler(punkItem: CPointer<*>?, fReadWrite: Int, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 14, "PROPSYS.dll", "PSGetItemPropertyHandler").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(punkItem), fReadWrite, address(riid), address(ppv))

fun PSGetItemPropertyHandler(punkItem: CValuesRef<*>?, fReadWrite: Int, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { PSGetItemPropertyHandler(punkItem?.getPointer(this), fReadWrite, riid?.getPointer(this), ppv?.getPointer(this)) }

fun PSGetItemPropertyHandlerWithCreateObject(punkItem: CPointer<*>?, fReadWrite: Int, punkCreateObject: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 15, "PROPSYS.dll", "PSGetItemPropertyHandlerWithCreateObject").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(punkItem), fReadWrite, address(punkCreateObject), address(riid), address(ppv))

fun PSGetItemPropertyHandlerWithCreateObject(punkItem: CValuesRef<*>?, fReadWrite: Int, punkCreateObject: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { PSGetItemPropertyHandlerWithCreateObject(punkItem?.getPointer(this), fReadWrite, punkCreateObject?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

fun PSGetPropertyValue(pps: CPointer<*>?, ppd: CPointer<*>?, ppropvar: CPointer<*>?): Int = proc(procs, 16, "PROPSYS.dll", "PSGetPropertyValue").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pps), address(ppd), address(ppropvar))

fun PSGetPropertyValue(pps: CValuesRef<*>?, ppd: CValuesRef<*>?, ppropvar: CValuesRef<*>?): Int = memScoped { PSGetPropertyValue(pps?.getPointer(this), ppd?.getPointer(this), ppropvar?.getPointer(this)) }

fun PSSetPropertyValue(pps: CPointer<*>?, ppd: CPointer<*>?, propvar: CPointer<*>?): Int = proc(procs, 17, "PROPSYS.dll", "PSSetPropertyValue").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pps), address(ppd), address(propvar))

fun PSSetPropertyValue(pps: CValuesRef<*>?, ppd: CValuesRef<*>?, propvar: CValuesRef<*>?): Int = memScoped { PSSetPropertyValue(pps?.getPointer(this), ppd?.getPointer(this), propvar?.getPointer(this)) }

fun PSRegisterPropertySchema(pszPath: CPointer<*>?): Int = proc(procs, 18, "PROPSYS.dll", "PSRegisterPropertySchema").toCPointer<CFunction<(Long) -> Int>>()!!(address(pszPath))

fun PSRegisterPropertySchema(pszPath: CValuesRef<*>?): Int = memScoped { PSRegisterPropertySchema(pszPath?.getPointer(this)) }

fun PSUnregisterPropertySchema(pszPath: CPointer<*>?): Int = proc(procs, 19, "PROPSYS.dll", "PSUnregisterPropertySchema").toCPointer<CFunction<(Long) -> Int>>()!!(address(pszPath))

fun PSUnregisterPropertySchema(pszPath: CValuesRef<*>?): Int = memScoped { PSUnregisterPropertySchema(pszPath?.getPointer(this)) }

fun PSRefreshPropertySchema(): Int = proc(procs, 20, "PROPSYS.dll", "PSRefreshPropertySchema").toCPointer<CFunction<() -> Int>>()!!()

fun PSEnumeratePropertyDescriptions(filterOn: Int, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 21, "PROPSYS.dll", "PSEnumeratePropertyDescriptions").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(filterOn, address(riid), address(ppv))

fun PSEnumeratePropertyDescriptions(filterOn: Int, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { PSEnumeratePropertyDescriptions(filterOn, riid?.getPointer(this), ppv?.getPointer(this)) }

fun PSGetPropertyKeyFromName(pszName: CPointer<*>?, ppropkey: CPointer<*>?): Int = proc(procs, 22, "PROPSYS.dll", "PSGetPropertyKeyFromName").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pszName), address(ppropkey))

fun PSGetPropertyKeyFromName(pszName: CValuesRef<*>?, ppropkey: CValuesRef<*>?): Int = memScoped { PSGetPropertyKeyFromName(pszName?.getPointer(this), ppropkey?.getPointer(this)) }

fun PSGetNameFromPropertyKey(propkey: CPointer<*>?, ppszCanonicalName: CPointer<*>?): Int = proc(procs, 23, "PROPSYS.dll", "PSGetNameFromPropertyKey").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(propkey), address(ppszCanonicalName))

fun PSGetNameFromPropertyKey(propkey: CValuesRef<*>?, ppszCanonicalName: CValuesRef<*>?): Int = memScoped { PSGetNameFromPropertyKey(propkey?.getPointer(this), ppszCanonicalName?.getPointer(this)) }

fun PSCoerceToCanonicalValue(key: CPointer<*>?, ppropvar: CPointer<*>?): Int = proc(procs, 24, "PROPSYS.dll", "PSCoerceToCanonicalValue").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(key), address(ppropvar))

fun PSCoerceToCanonicalValue(key: CValuesRef<*>?, ppropvar: CValuesRef<*>?): Int = memScoped { PSCoerceToCanonicalValue(key?.getPointer(this), ppropvar?.getPointer(this)) }

fun PSGetPropertyDescriptionListFromString(pszPropList: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 25, "PROPSYS.dll", "PSGetPropertyDescriptionListFromString").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pszPropList), address(riid), address(ppv))

fun PSGetPropertyDescriptionListFromString(pszPropList: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { PSGetPropertyDescriptionListFromString(pszPropList?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

fun PSCreatePropertyStoreFromPropertySetStorage(ppss: CPointer<*>?, grfMode: UInt, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 26, "PROPSYS.dll", "PSCreatePropertyStoreFromPropertySetStorage").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(ppss), grfMode.toInt(), address(riid), address(ppv))

fun PSCreatePropertyStoreFromPropertySetStorage(ppss: CValuesRef<*>?, grfMode: UInt, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { PSCreatePropertyStoreFromPropertySetStorage(ppss?.getPointer(this), grfMode, riid?.getPointer(this), ppv?.getPointer(this)) }

fun PSCreatePropertyStoreFromObject(punk: CPointer<*>?, grfMode: UInt, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 27, "PROPSYS.dll", "PSCreatePropertyStoreFromObject").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(punk), grfMode.toInt(), address(riid), address(ppv))

fun PSCreatePropertyStoreFromObject(punk: CValuesRef<*>?, grfMode: UInt, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { PSCreatePropertyStoreFromObject(punk?.getPointer(this), grfMode, riid?.getPointer(this), ppv?.getPointer(this)) }

fun PSCreateAdapterFromPropertyStore(pps: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 28, "PROPSYS.dll", "PSCreateAdapterFromPropertyStore").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pps), address(riid), address(ppv))

fun PSCreateAdapterFromPropertyStore(pps: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { PSCreateAdapterFromPropertyStore(pps?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

fun PSGetPropertySystem(riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 29, "PROPSYS.dll", "PSGetPropertySystem").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(riid), address(ppv))

fun PSGetPropertySystem(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { PSGetPropertySystem(riid?.getPointer(this), ppv?.getPointer(this)) }

fun PSGetPropertyFromPropertyStorage(psps: Long, cb: UInt, rpkey: CPointer<*>?, ppropvar: CPointer<*>?): Int = proc(procs, 30, "PROPSYS.dll", "PSGetPropertyFromPropertyStorage").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(psps, cb.toInt(), address(rpkey), address(ppropvar))

fun PSGetPropertyFromPropertyStorage(psps: Long, cb: UInt, rpkey: CValuesRef<*>?, ppropvar: CValuesRef<*>?): Int = memScoped { PSGetPropertyFromPropertyStorage(psps, cb, rpkey?.getPointer(this), ppropvar?.getPointer(this)) }

fun PSGetNamedPropertyFromPropertyStorage(psps: Long, cb: UInt, pszName: CPointer<*>?, ppropvar: CPointer<*>?): Int = proc(procs, 31, "PROPSYS.dll", "PSGetNamedPropertyFromPropertyStorage").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(psps, cb.toInt(), address(pszName), address(ppropvar))

fun PSGetNamedPropertyFromPropertyStorage(psps: Long, cb: UInt, pszName: CValuesRef<*>?, ppropvar: CValuesRef<*>?): Int = memScoped { PSGetNamedPropertyFromPropertyStorage(psps, cb, pszName?.getPointer(this), ppropvar?.getPointer(this)) }

fun PSPropertyBag_ReadType(propBag: CPointer<*>?, propName: CPointer<*>?, `var`: CPointer<*>?, type: UShort): Int = proc(procs, 32, "PROPSYS.dll", "PSPropertyBag_ReadType").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(propBag), address(propName), address(`var`), type.toInt())

fun PSPropertyBag_ReadType(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, `var`: CValuesRef<*>?, type: UShort): Int = memScoped { PSPropertyBag_ReadType(propBag?.getPointer(this), propName?.getPointer(this), `var`?.getPointer(this), type) }

fun PSPropertyBag_ReadStr(propBag: CPointer<*>?, propName: CPointer<*>?, value0: CPointer<*>?, characterCount: Int): Int = proc(procs, 33, "PROPSYS.dll", "PSPropertyBag_ReadStr").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(propBag), address(propName), address(value0), characterCount)

fun PSPropertyBag_ReadStr(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: CValuesRef<*>?, characterCount: Int): Int = memScoped { PSPropertyBag_ReadStr(propBag?.getPointer(this), propName?.getPointer(this), value0?.getPointer(this), characterCount) }

fun PSPropertyBag_ReadStrAlloc(propBag: CPointer<*>?, propName: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 34, "PROPSYS.dll", "PSPropertyBag_ReadStrAlloc").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propBag), address(propName), address(value0))

fun PSPropertyBag_ReadStrAlloc(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { PSPropertyBag_ReadStrAlloc(propBag?.getPointer(this), propName?.getPointer(this), value0?.getPointer(this)) }

fun PSPropertyBag_ReadBSTR(propBag: CPointer<*>?, propName: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 35, "PROPSYS.dll", "PSPropertyBag_ReadBSTR").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propBag), address(propName), address(value0))

fun PSPropertyBag_ReadBSTR(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { PSPropertyBag_ReadBSTR(propBag?.getPointer(this), propName?.getPointer(this), value0?.getPointer(this)) }

fun PSPropertyBag_WriteStr(propBag: CPointer<*>?, propName: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 36, "PROPSYS.dll", "PSPropertyBag_WriteStr").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propBag), address(propName), address(value0))

fun PSPropertyBag_WriteStr(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { PSPropertyBag_WriteStr(propBag?.getPointer(this), propName?.getPointer(this), value0?.getPointer(this)) }

fun PSPropertyBag_WriteBSTR(propBag: CPointer<*>?, propName: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 37, "PROPSYS.dll", "PSPropertyBag_WriteBSTR").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propBag), address(propName), address(value0))

fun PSPropertyBag_WriteBSTR(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { PSPropertyBag_WriteBSTR(propBag?.getPointer(this), propName?.getPointer(this), value0?.getPointer(this)) }

fun PSPropertyBag_ReadInt(propBag: CPointer<*>?, propName: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 38, "PROPSYS.dll", "PSPropertyBag_ReadInt").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propBag), address(propName), address(value0))

fun PSPropertyBag_ReadInt(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { PSPropertyBag_ReadInt(propBag?.getPointer(this), propName?.getPointer(this), value0?.getPointer(this)) }

fun PSPropertyBag_WriteInt(propBag: CPointer<*>?, propName: CPointer<*>?, value0: Int): Int = proc(procs, 39, "PROPSYS.dll", "PSPropertyBag_WriteInt").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(propBag), address(propName), value0)

fun PSPropertyBag_WriteInt(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: Int): Int = memScoped { PSPropertyBag_WriteInt(propBag?.getPointer(this), propName?.getPointer(this), value0) }

fun PSPropertyBag_ReadSHORT(propBag: CPointer<*>?, propName: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 40, "PROPSYS.dll", "PSPropertyBag_ReadSHORT").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propBag), address(propName), address(value0))

fun PSPropertyBag_ReadSHORT(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { PSPropertyBag_ReadSHORT(propBag?.getPointer(this), propName?.getPointer(this), value0?.getPointer(this)) }

fun PSPropertyBag_WriteSHORT(propBag: CPointer<*>?, propName: CPointer<*>?, value0: Short): Int = proc(procs, 41, "PROPSYS.dll", "PSPropertyBag_WriteSHORT").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(propBag), address(propName), value0.toInt())

fun PSPropertyBag_WriteSHORT(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: Short): Int = memScoped { PSPropertyBag_WriteSHORT(propBag?.getPointer(this), propName?.getPointer(this), value0) }

fun PSPropertyBag_ReadLONG(propBag: CPointer<*>?, propName: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 42, "PROPSYS.dll", "PSPropertyBag_ReadLONG").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propBag), address(propName), address(value0))

fun PSPropertyBag_ReadLONG(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { PSPropertyBag_ReadLONG(propBag?.getPointer(this), propName?.getPointer(this), value0?.getPointer(this)) }

fun PSPropertyBag_WriteLONG(propBag: CPointer<*>?, propName: CPointer<*>?, value0: Int): Int = proc(procs, 43, "PROPSYS.dll", "PSPropertyBag_WriteLONG").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(propBag), address(propName), value0)

fun PSPropertyBag_WriteLONG(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: Int): Int = memScoped { PSPropertyBag_WriteLONG(propBag?.getPointer(this), propName?.getPointer(this), value0) }

fun PSPropertyBag_ReadDWORD(propBag: CPointer<*>?, propName: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 44, "PROPSYS.dll", "PSPropertyBag_ReadDWORD").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propBag), address(propName), address(value0))

fun PSPropertyBag_ReadDWORD(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { PSPropertyBag_ReadDWORD(propBag?.getPointer(this), propName?.getPointer(this), value0?.getPointer(this)) }

fun PSPropertyBag_WriteDWORD(propBag: CPointer<*>?, propName: CPointer<*>?, value0: UInt): Int = proc(procs, 45, "PROPSYS.dll", "PSPropertyBag_WriteDWORD").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(propBag), address(propName), value0.toInt())

fun PSPropertyBag_WriteDWORD(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: UInt): Int = memScoped { PSPropertyBag_WriteDWORD(propBag?.getPointer(this), propName?.getPointer(this), value0) }

fun PSPropertyBag_ReadBOOL(propBag: CPointer<*>?, propName: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 46, "PROPSYS.dll", "PSPropertyBag_ReadBOOL").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propBag), address(propName), address(value0))

fun PSPropertyBag_ReadBOOL(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { PSPropertyBag_ReadBOOL(propBag?.getPointer(this), propName?.getPointer(this), value0?.getPointer(this)) }

fun PSPropertyBag_WriteBOOL(propBag: CPointer<*>?, propName: CPointer<*>?, value0: Int): Int = proc(procs, 47, "PROPSYS.dll", "PSPropertyBag_WriteBOOL").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(propBag), address(propName), value0)

fun PSPropertyBag_WriteBOOL(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: Int): Int = memScoped { PSPropertyBag_WriteBOOL(propBag?.getPointer(this), propName?.getPointer(this), value0) }

fun PSPropertyBag_ReadPOINTL(propBag: CPointer<*>?, propName: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 48, "PROPSYS.dll", "PSPropertyBag_ReadPOINTL").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propBag), address(propName), address(value0))

fun PSPropertyBag_ReadPOINTL(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { PSPropertyBag_ReadPOINTL(propBag?.getPointer(this), propName?.getPointer(this), value0?.getPointer(this)) }

fun PSPropertyBag_WritePOINTL(propBag: CPointer<*>?, propName: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 49, "PROPSYS.dll", "PSPropertyBag_WritePOINTL").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propBag), address(propName), address(value0))

fun PSPropertyBag_WritePOINTL(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { PSPropertyBag_WritePOINTL(propBag?.getPointer(this), propName?.getPointer(this), value0?.getPointer(this)) }

fun PSPropertyBag_ReadPOINTS(propBag: CPointer<*>?, propName: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 50, "PROPSYS.dll", "PSPropertyBag_ReadPOINTS").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propBag), address(propName), address(value0))

fun PSPropertyBag_ReadPOINTS(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { PSPropertyBag_ReadPOINTS(propBag?.getPointer(this), propName?.getPointer(this), value0?.getPointer(this)) }

fun PSPropertyBag_WritePOINTS(propBag: CPointer<*>?, propName: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 51, "PROPSYS.dll", "PSPropertyBag_WritePOINTS").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propBag), address(propName), address(value0))

fun PSPropertyBag_WritePOINTS(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { PSPropertyBag_WritePOINTS(propBag?.getPointer(this), propName?.getPointer(this), value0?.getPointer(this)) }

fun PSPropertyBag_ReadRECTL(propBag: CPointer<*>?, propName: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 52, "PROPSYS.dll", "PSPropertyBag_ReadRECTL").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propBag), address(propName), address(value0))

fun PSPropertyBag_ReadRECTL(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { PSPropertyBag_ReadRECTL(propBag?.getPointer(this), propName?.getPointer(this), value0?.getPointer(this)) }

fun PSPropertyBag_WriteRECTL(propBag: CPointer<*>?, propName: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 53, "PROPSYS.dll", "PSPropertyBag_WriteRECTL").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propBag), address(propName), address(value0))

fun PSPropertyBag_WriteRECTL(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { PSPropertyBag_WriteRECTL(propBag?.getPointer(this), propName?.getPointer(this), value0?.getPointer(this)) }

fun PSPropertyBag_ReadStream(propBag: CPointer<*>?, propName: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 54, "PROPSYS.dll", "PSPropertyBag_ReadStream").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propBag), address(propName), address(value0))

fun PSPropertyBag_ReadStream(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { PSPropertyBag_ReadStream(propBag?.getPointer(this), propName?.getPointer(this), value0?.getPointer(this)) }

fun PSPropertyBag_WriteStream(propBag: CPointer<*>?, propName: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 55, "PROPSYS.dll", "PSPropertyBag_WriteStream").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propBag), address(propName), address(value0))

fun PSPropertyBag_WriteStream(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { PSPropertyBag_WriteStream(propBag?.getPointer(this), propName?.getPointer(this), value0?.getPointer(this)) }

fun PSPropertyBag_Delete(propBag: CPointer<*>?, propName: CPointer<*>?): Int = proc(procs, 56, "PROPSYS.dll", "PSPropertyBag_Delete").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(propBag), address(propName))

fun PSPropertyBag_Delete(propBag: CValuesRef<*>?, propName: CValuesRef<*>?): Int = memScoped { PSPropertyBag_Delete(propBag?.getPointer(this), propName?.getPointer(this)) }

fun PSPropertyBag_ReadULONGLONG(propBag: CPointer<*>?, propName: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 57, "PROPSYS.dll", "PSPropertyBag_ReadULONGLONG").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propBag), address(propName), address(value0))

fun PSPropertyBag_ReadULONGLONG(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { PSPropertyBag_ReadULONGLONG(propBag?.getPointer(this), propName?.getPointer(this), value0?.getPointer(this)) }

fun PSPropertyBag_WriteULONGLONG(propBag: CPointer<*>?, propName: CPointer<*>?, value0: ULong): Int = proc(procs, 58, "PROPSYS.dll", "PSPropertyBag_WriteULONGLONG").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propBag), address(propName), value0.toLong())

fun PSPropertyBag_WriteULONGLONG(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: ULong): Int = memScoped { PSPropertyBag_WriteULONGLONG(propBag?.getPointer(this), propName?.getPointer(this), value0) }

fun PSPropertyBag_ReadUnknown(propBag: CPointer<*>?, propName: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 59, "PROPSYS.dll", "PSPropertyBag_ReadUnknown").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(propBag), address(propName), address(riid), address(ppv))

fun PSPropertyBag_ReadUnknown(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { PSPropertyBag_ReadUnknown(propBag?.getPointer(this), propName?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

fun PSPropertyBag_WriteUnknown(propBag: CPointer<*>?, propName: CPointer<*>?, punk: CPointer<*>?): Int = proc(procs, 60, "PROPSYS.dll", "PSPropertyBag_WriteUnknown").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propBag), address(propName), address(punk))

fun PSPropertyBag_WriteUnknown(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, punk: CValuesRef<*>?): Int = memScoped { PSPropertyBag_WriteUnknown(propBag?.getPointer(this), propName?.getPointer(this), punk?.getPointer(this)) }

fun PSPropertyBag_ReadGUID(propBag: CPointer<*>?, propName: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 61, "PROPSYS.dll", "PSPropertyBag_ReadGUID").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propBag), address(propName), address(value0))

fun PSPropertyBag_ReadGUID(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { PSPropertyBag_ReadGUID(propBag?.getPointer(this), propName?.getPointer(this), value0?.getPointer(this)) }

fun PSPropertyBag_WriteGUID(propBag: CPointer<*>?, propName: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 62, "PROPSYS.dll", "PSPropertyBag_WriteGUID").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propBag), address(propName), address(value0))

fun PSPropertyBag_WriteGUID(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { PSPropertyBag_WriteGUID(propBag?.getPointer(this), propName?.getPointer(this), value0?.getPointer(this)) }

fun PSPropertyBag_ReadPropertyKey(propBag: CPointer<*>?, propName: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 63, "PROPSYS.dll", "PSPropertyBag_ReadPropertyKey").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propBag), address(propName), address(value0))

fun PSPropertyBag_ReadPropertyKey(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { PSPropertyBag_ReadPropertyKey(propBag?.getPointer(this), propName?.getPointer(this), value0?.getPointer(this)) }

fun PSPropertyBag_WritePropertyKey(propBag: CPointer<*>?, propName: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 64, "PROPSYS.dll", "PSPropertyBag_WritePropertyKey").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(propBag), address(propName), address(value0))

fun PSPropertyBag_WritePropertyKey(propBag: CValuesRef<*>?, propName: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { PSPropertyBag_WritePropertyKey(propBag?.getPointer(this), propName?.getPointer(this), value0?.getPointer(this)) }

fun SHGetPropertyStoreFromIDList(pidl: CPointer<*>?, flags: Int, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 65, "SHELL32.dll", "SHGetPropertyStoreFromIDList").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pidl), flags, address(riid), address(ppv))

fun SHGetPropertyStoreFromIDList(pidl: CValuesRef<*>?, flags: Int, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { SHGetPropertyStoreFromIDList(pidl?.getPointer(this), flags, riid?.getPointer(this), ppv?.getPointer(this)) }

fun SHGetPropertyStoreFromParsingName(pszPath: CPointer<*>?, pbc: CPointer<*>?, flags: Int, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 66, "SHELL32.dll", "SHGetPropertyStoreFromParsingName").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pszPath), address(pbc), flags, address(riid), address(ppv))

fun SHGetPropertyStoreFromParsingName(pszPath: CValuesRef<*>?, pbc: CValuesRef<*>?, flags: Int, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { SHGetPropertyStoreFromParsingName(pszPath?.getPointer(this), pbc?.getPointer(this), flags, riid?.getPointer(this), ppv?.getPointer(this)) }

fun SHAddDefaultPropertiesByExt(pszExt: CPointer<*>?, pPropStore: CPointer<*>?): Int = proc(procs, 67, "SHELL32.dll", "SHAddDefaultPropertiesByExt").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pszExt), address(pPropStore))

fun SHAddDefaultPropertiesByExt(pszExt: CValuesRef<*>?, pPropStore: CValuesRef<*>?): Int = memScoped { SHAddDefaultPropertiesByExt(pszExt?.getPointer(this), pPropStore?.getPointer(this)) }

fun PifMgr_OpenProperties(pszApp: CPointer<*>?, pszPIF: CPointer<*>?, hInf: UInt, flOpt: UInt): COpaquePointer? = proc(procs, 68, "SHELL32.dll", "PifMgr_OpenProperties").toCPointer<CFunction<(Long, Long, Int, Int) -> Long>>()!!(address(pszApp), address(pszPIF), hInf.toInt(), flOpt.toInt()).toCPointer<COpaque>()

fun PifMgr_OpenProperties(pszApp: CValuesRef<*>?, pszPIF: CValuesRef<*>?, hInf: UInt, flOpt: UInt): COpaquePointer? = memScoped { PifMgr_OpenProperties(pszApp?.getPointer(this), pszPIF?.getPointer(this), hInf, flOpt) }

fun PifMgr_GetProperties(hProps: CPointer<*>?, pszGroup: CPointer<*>?, lpProps: CPointer<*>?, cbProps: Int, flOpt: UInt): Int = proc(procs, 69, "SHELL32.dll", "PifMgr_GetProperties").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(hProps), address(pszGroup), address(lpProps), cbProps, flOpt.toInt())

fun PifMgr_GetProperties(hProps: CValuesRef<*>?, pszGroup: CValuesRef<*>?, lpProps: CValuesRef<*>?, cbProps: Int, flOpt: UInt): Int = memScoped { PifMgr_GetProperties(hProps?.getPointer(this), pszGroup?.getPointer(this), lpProps?.getPointer(this), cbProps, flOpt) }

fun PifMgr_SetProperties(hProps: CPointer<*>?, pszGroup: CPointer<*>?, lpProps: CPointer<*>?, cbProps: Int, flOpt: UInt): Int = proc(procs, 70, "SHELL32.dll", "PifMgr_SetProperties").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(hProps), address(pszGroup), address(lpProps), cbProps, flOpt.toInt())

fun PifMgr_SetProperties(hProps: CValuesRef<*>?, pszGroup: CValuesRef<*>?, lpProps: CValuesRef<*>?, cbProps: Int, flOpt: UInt): Int = memScoped { PifMgr_SetProperties(hProps?.getPointer(this), pszGroup?.getPointer(this), lpProps?.getPointer(this), cbProps, flOpt) }

fun PifMgr_CloseProperties(hProps: CPointer<*>?, flOpt: UInt): COpaquePointer? = proc(procs, 71, "SHELL32.dll", "PifMgr_CloseProperties").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(hProps), flOpt.toInt()).toCPointer<COpaque>()

fun PifMgr_CloseProperties(hProps: CValuesRef<*>?, flOpt: UInt): COpaquePointer? = memScoped { PifMgr_CloseProperties(hProps?.getPointer(this), flOpt) }

fun SHPropStgCreate(psstg: CPointer<*>?, fmtid: CPointer<*>?, pclsid: CPointer<*>?, grfFlags: UInt, grfMode: UInt, dwDisposition: UInt, ppstg: CPointer<*>?, puCodePage: CPointer<*>?): Int = proc(procs, 72, "SHELL32.dll", "SHPropStgCreate").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(psstg), address(fmtid), address(pclsid), grfFlags.toInt(), grfMode.toInt(), dwDisposition.toInt(), address(ppstg), address(puCodePage))

fun SHPropStgCreate(psstg: CValuesRef<*>?, fmtid: CValuesRef<*>?, pclsid: CValuesRef<*>?, grfFlags: UInt, grfMode: UInt, dwDisposition: UInt, ppstg: CValuesRef<*>?, puCodePage: CValuesRef<*>?): Int = memScoped { SHPropStgCreate(psstg?.getPointer(this), fmtid?.getPointer(this), pclsid?.getPointer(this), grfFlags, grfMode, dwDisposition, ppstg?.getPointer(this), puCodePage?.getPointer(this)) }

fun SHPropStgReadMultiple(pps: CPointer<*>?, uCodePage: UInt, cpspec: UInt, rgpspec: CPointer<*>?, rgvar: CPointer<*>?): Int = proc(procs, 73, "SHELL32.dll", "SHPropStgReadMultiple").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(pps), uCodePage.toInt(), cpspec.toInt(), address(rgpspec), address(rgvar))

fun SHPropStgReadMultiple(pps: CValuesRef<*>?, uCodePage: UInt, cpspec: UInt, rgpspec: CValuesRef<*>?, rgvar: CValuesRef<*>?): Int = memScoped { SHPropStgReadMultiple(pps?.getPointer(this), uCodePage, cpspec, rgpspec?.getPointer(this), rgvar?.getPointer(this)) }

fun SHPropStgWriteMultiple(pps: CPointer<*>?, puCodePage: CPointer<*>?, cpspec: UInt, rgpspec: CPointer<*>?, rgvar: CPointer<*>?, propidNameFirst: UInt): Int = proc(procs, 74, "SHELL32.dll", "SHPropStgWriteMultiple").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(pps), address(puCodePage), cpspec.toInt(), address(rgpspec), address(rgvar), propidNameFirst.toInt())

fun SHPropStgWriteMultiple(pps: CValuesRef<*>?, puCodePage: CValuesRef<*>?, cpspec: UInt, rgpspec: CValuesRef<*>?, rgvar: CValuesRef<*>?, propidNameFirst: UInt): Int = memScoped { SHPropStgWriteMultiple(pps?.getPointer(this), puCodePage?.getPointer(this), cpspec, rgpspec?.getPointer(this), rgvar?.getPointer(this), propidNameFirst) }

fun SHGetPropertyStoreForWindow(hwnd: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 75, "SHELL32.dll", "SHGetPropertyStoreForWindow").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hwnd), address(riid), address(ppv))

fun SHGetPropertyStoreForWindow(hwnd: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { SHGetPropertyStoreForWindow(hwnd?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

typealias GETPROPERTYSTOREFLAGS = Int

const val GPS_DEFAULT: Int = 0

const val GPS_HANDLERPROPERTIESONLY: Int = 1

const val GPS_READWRITE: Int = 2

const val GPS_TEMPORARY: Int = 4

const val GPS_FASTPROPERTIESONLY: Int = 8

const val GPS_OPENSLOWITEM: Int = 16

const val GPS_DELAYCREATION: Int = 32

const val GPS_BESTEFFORT: Int = 64

const val GPS_NO_OPLOCK: Int = 128

const val GPS_PREFERQUERYPROPERTIES: Int = 256

const val GPS_EXTRINSICPROPERTIES: Int = 512

const val GPS_EXTRINSICPROPERTIESONLY: Int = 1024

const val GPS_VOLATILEPROPERTIES: Int = 2048

const val GPS_VOLATILEPROPERTIESONLY: Int = 4096

const val GPS_MASK_VALID: Int = 8191

private fun abiICreateObject_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class ICreateObject(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateObject(clsid: CPointer<*>?, pUnkOuter: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiICreateObject_3(ptr, clsid, pUnkOuter, riid, ppv))
    fun CreateObject(clsid: CValuesRef<*>?, pUnkOuter: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateObject(clsid?.getPointer(this), pUnkOuter?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75121952u, 0xe0d0u, 0x43e5u, 0x93801d80483acf72uL)
    }
}

interface ICreateObjectImpl {
    fun CreateObject(clsid: COpaquePointer?, pUnkOuter: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75121952u, 0xe0d0u, 0x43e5u, 0x93801d80483acf72uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x75121952u, 0xe0d0u, 0x43e5u, 0x93801d80483acf72uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICreateObjectImpl).CreateObject(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDelayedPropertyStoreFactory_5(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2), address(a3))

open class IDelayedPropertyStoreFactory(ptr: COpaquePointer) : IPropertyStoreFactory(ptr) {
    fun GetDelayedPropertyStore(flags: Int, dwStoreId: UInt, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIDelayedPropertyStoreFactory_5(ptr, flags, dwStoreId, riid, ppv))
    fun GetDelayedPropertyStore(flags: Int, dwStoreId: UInt, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetDelayedPropertyStore(flags, dwStoreId, riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40d4577fu, 0xe237u, 0x4bdbu, 0xbd6958f089431b6auL)
    }
}

interface IDelayedPropertyStoreFactoryImpl : IPropertyStoreFactoryImpl {
    fun GetDelayedPropertyStore(flags: Int, dwStoreId: UInt, riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40d4577fu, 0xe237u, 0x4bdbu, 0xbd6958f089431b6auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x40d4577fu, 0xe237u, 0x4bdbu, 0xbd6958f089431b6auL), guidOf(0xbc110b6du, 0x57e8u, 0x4148u, 0xa9c691015ab2f3a5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDelayedPropertyStoreFactoryImpl).GetPropertyStore(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDelayedPropertyStoreFactoryImpl).GetPropertyStoreForKeys(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDelayedPropertyStoreFactoryImpl).GetDelayedPropertyStore(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIInitializeWithFile_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IInitializeWithFile(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pszFilePath: CPointer<*>?, grfMode: UInt): Int = checkHresult(abiIInitializeWithFile_3(ptr, pszFilePath, grfMode))
    fun Initialize(pszFilePath: CValuesRef<*>?, grfMode: UInt): Int = memScoped { Initialize(pszFilePath?.getPointer(this), grfMode) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7d14566u, 0x509u, 0x4cceu, 0xa71f0a554233bd9buL)
    }
}

interface IInitializeWithFileImpl {
    fun Initialize(pszFilePath: COpaquePointer?, grfMode: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7d14566u, 0x509u, 0x4cceu, 0xa71f0a554233bd9buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb7d14566u, 0x509u, 0x4cceu, 0xa71f0a554233bd9buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IInitializeWithFileImpl).Initialize(a0, a1) } },
            ))
        }
    }
}

private fun abiIInitializeWithStream_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IInitializeWithStream(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pstream: CPointer<*>?, grfMode: UInt): Int = checkHresult(abiIInitializeWithStream_3(ptr, pstream, grfMode))
    fun Initialize(pstream: CValuesRef<*>?, grfMode: UInt): Int = memScoped { Initialize(pstream?.getPointer(this), grfMode) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb824b49du, 0x22acu, 0x4161u, 0xac8a9916e8fa3f7fuL)
    }
}

interface IInitializeWithStreamImpl {
    fun Initialize(pstream: COpaquePointer?, grfMode: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb824b49du, 0x22acu, 0x4161u, 0xac8a9916e8fa3f7fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb824b49du, 0x22acu, 0x4161u, 0xac8a9916e8fa3f7fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IInitializeWithStreamImpl).Initialize(a0, a1) } },
            ))
        }
    }
}

private fun abiINamedPropertyStore_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINamedPropertyStore_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINamedPropertyStore_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINamedPropertyStore_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class INamedPropertyStore(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetNamedValue(pszName: CPointer<*>?, ppropvar: CPointer<*>?): Int = checkHresult(abiINamedPropertyStore_3(ptr, pszName, ppropvar))
    fun GetNamedValue(pszName: CValuesRef<*>?, ppropvar: CValuesRef<*>?): Int = memScoped { GetNamedValue(pszName?.getPointer(this), ppropvar?.getPointer(this)) }
    fun SetNamedValue(pszName: CPointer<*>?, propvar: CPointer<*>?): Int = checkHresult(abiINamedPropertyStore_4(ptr, pszName, propvar))
    fun SetNamedValue(pszName: CValuesRef<*>?, propvar: CValuesRef<*>?): Int = memScoped { SetNamedValue(pszName?.getPointer(this), propvar?.getPointer(this)) }
    fun GetNameCount(pdwCount: CPointer<*>?): Int = checkHresult(abiINamedPropertyStore_5(ptr, pdwCount))
    fun GetNameCount(pdwCount: CValuesRef<*>?): Int = memScoped { GetNameCount(pdwCount?.getPointer(this)) }
    fun GetNameAt(iProp: UInt, pbstrName: CPointer<*>?): Int = checkHresult(abiINamedPropertyStore_6(ptr, iProp, pbstrName))
    fun GetNameAt(iProp: UInt, pbstrName: CValuesRef<*>?): Int = memScoped { GetNameAt(iProp, pbstrName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71604b0fu, 0x97b0u, 0x4764u, 0x85772f13e98a1422uL)
    }
}

interface INamedPropertyStoreImpl {
    fun GetNamedValue(pszName: COpaquePointer?, ppropvar: COpaquePointer?): Int
    fun SetNamedValue(pszName: COpaquePointer?, propvar: COpaquePointer?): Int
    fun GetNameCount(pdwCount: COpaquePointer?): Int
    fun GetNameAt(iProp: UInt, pbstrName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71604b0fu, 0x97b0u, 0x4764u, 0x85772f13e98a1422uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x71604b0fu, 0x97b0u, 0x4764u, 0x85772f13e98a1422uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INamedPropertyStoreImpl).GetNamedValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INamedPropertyStoreImpl).SetNamedValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INamedPropertyStoreImpl).GetNameCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as INamedPropertyStoreImpl).GetNameAt(a0, a1) } },
            ))
        }
    }
}

private fun abiIObjectWithPropertyKey_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIObjectWithPropertyKey_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IObjectWithPropertyKey(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetPropertyKey(key: CPointer<*>?): Int = checkHresult(abiIObjectWithPropertyKey_3(ptr, key))
    fun SetPropertyKey(key: CValuesRef<*>?): Int = memScoped { SetPropertyKey(key?.getPointer(this)) }
    fun GetPropertyKey(pkey: CPointer<*>?): Int = checkHresult(abiIObjectWithPropertyKey_4(ptr, pkey))
    fun GetPropertyKey(pkey: CValuesRef<*>?): Int = memScoped { GetPropertyKey(pkey?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc0ca0a7u, 0xc316u, 0x4fd2u, 0x90313e628e6d4f23uL)
    }
}

interface IObjectWithPropertyKeyImpl {
    fun SetPropertyKey(key: COpaquePointer?): Int
    fun GetPropertyKey(pkey: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc0ca0a7u, 0xc316u, 0x4fd2u, 0x90313e628e6d4f23uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfc0ca0a7u, 0xc316u, 0x4fd2u, 0x90313e628e6d4f23uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IObjectWithPropertyKeyImpl).SetPropertyKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IObjectWithPropertyKeyImpl).GetPropertyKey(a0) } },
            ))
        }
    }
}

private fun abiIPersistSerializedPropStorage_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPersistSerializedPropStorage_4(self: COpaquePointer?, a0: Long, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIPersistSerializedPropStorage_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPersistSerializedPropStorage(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetFlags(flags: Int): Int = checkHresult(abiIPersistSerializedPropStorage_3(ptr, flags))
    fun SetPropertyStorage(psps: Long, cb: UInt): Int = checkHresult(abiIPersistSerializedPropStorage_4(ptr, psps, cb))
    fun GetPropertyStorage(ppsps: CPointer<*>?, pcb: CPointer<*>?): Int = checkHresult(abiIPersistSerializedPropStorage_5(ptr, ppsps, pcb))
    fun GetPropertyStorage(ppsps: CValuesRef<*>?, pcb: CValuesRef<*>?): Int = memScoped { GetPropertyStorage(ppsps?.getPointer(this), pcb?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe318ad57u, 0xaa0u, 0x450fu, 0xaca56fab7103d917uL)
    }
}

interface IPersistSerializedPropStorageImpl {
    fun SetFlags(flags: Int): Int
    fun SetPropertyStorage(psps: Long, cb: UInt): Int
    fun GetPropertyStorage(ppsps: COpaquePointer?, pcb: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe318ad57u, 0xaa0u, 0x450fu, 0xaca56fab7103d917uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe318ad57u, 0xaa0u, 0x450fu, 0xaca56fab7103d917uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPersistSerializedPropStorageImpl).SetFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: UInt -> implemented(self) { (it as IPersistSerializedPropStorageImpl).SetPropertyStorage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPersistSerializedPropStorageImpl).GetPropertyStorage(a0, a1) } },
            ))
        }
    }
}

private fun abiIPersistSerializedPropStorage2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPersistSerializedPropStorage2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class IPersistSerializedPropStorage2(ptr: COpaquePointer) : IPersistSerializedPropStorage(ptr) {
    fun GetPropertyStorageSize(pcb: CPointer<*>?): Int = checkHresult(abiIPersistSerializedPropStorage2_6(ptr, pcb))
    fun GetPropertyStorageSize(pcb: CValuesRef<*>?): Int = memScoped { GetPropertyStorageSize(pcb?.getPointer(this)) }
    fun GetPropertyStorageBuffer(psps: CPointer<*>?, cb: UInt, pcbWritten: CPointer<*>?): Int = checkHresult(abiIPersistSerializedPropStorage2_7(ptr, psps, cb, pcbWritten))
    fun GetPropertyStorageBuffer(psps: CValuesRef<*>?, cb: UInt, pcbWritten: CValuesRef<*>?): Int = memScoped { GetPropertyStorageBuffer(psps?.getPointer(this), cb, pcbWritten?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77effa68u, 0x4f98u, 0x4366u, 0xba72573b3d880571uL)
    }
}

interface IPersistSerializedPropStorage2Impl : IPersistSerializedPropStorageImpl {
    fun GetPropertyStorageSize(pcb: COpaquePointer?): Int
    fun GetPropertyStorageBuffer(psps: COpaquePointer?, cb: UInt, pcbWritten: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77effa68u, 0x4f98u, 0x4366u, 0xba72573b3d880571uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x77effa68u, 0x4f98u, 0x4366u, 0xba72573b3d880571uL), guidOf(0xe318ad57u, 0xaa0u, 0x450fu, 0xaca56fab7103d917uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPersistSerializedPropStorage2Impl).SetFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: UInt -> implemented(self) { (it as IPersistSerializedPropStorage2Impl).SetPropertyStorage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPersistSerializedPropStorage2Impl).GetPropertyStorage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPersistSerializedPropStorage2Impl).GetPropertyStorageSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPersistSerializedPropStorage2Impl).GetPropertyStorageBuffer(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIPropertyChange_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPropertyChange(ptr: COpaquePointer) : IObjectWithPropertyKey(ptr) {
    fun ApplyToPropVariant(propvarIn: CPointer<*>?, ppropvarOut: CPointer<*>?): Int = checkHresult(abiIPropertyChange_5(ptr, propvarIn, ppropvarOut))
    fun ApplyToPropVariant(propvarIn: CValuesRef<*>?, ppropvarOut: CValuesRef<*>?): Int = memScoped { ApplyToPropVariant(propvarIn?.getPointer(this), ppropvarOut?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf917bc8au, 0x1bbau, 0x4478u, 0xa2451bde03eb9431uL)
    }
}

interface IPropertyChangeImpl : IObjectWithPropertyKeyImpl {
    fun ApplyToPropVariant(propvarIn: COpaquePointer?, ppropvarOut: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf917bc8au, 0x1bbau, 0x4478u, 0xa2451bde03eb9431uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf917bc8au, 0x1bbau, 0x4478u, 0xa2451bde03eb9431uL), guidOf(0xfc0ca0a7u, 0xc316u, 0x4fd2u, 0x90313e628e6d4f23uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyChangeImpl).SetPropertyKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyChangeImpl).GetPropertyKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPropertyChangeImpl).ApplyToPropVariant(a0, a1) } },
            ))
        }
    }
}

private fun abiIPropertyChangeArray_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyChangeArray_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIPropertyChangeArray_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPropertyChangeArray_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyChangeArray_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyChangeArray_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPropertyChangeArray_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPropertyChangeArray(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(pcOperations: CPointer<*>?): Int = checkHresult(abiIPropertyChangeArray_3(ptr, pcOperations))
    fun GetCount(pcOperations: CValuesRef<*>?): Int = memScoped { GetCount(pcOperations?.getPointer(this)) }
    fun GetAt(iIndex: UInt, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIPropertyChangeArray_4(ptr, iIndex, riid, ppv))
    fun GetAt(iIndex: UInt, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetAt(iIndex, riid?.getPointer(this), ppv?.getPointer(this)) }
    fun InsertAt(iIndex: UInt, ppropChange: CPointer<*>?): Int = checkHresult(abiIPropertyChangeArray_5(ptr, iIndex, ppropChange))
    fun InsertAt(iIndex: UInt, ppropChange: CValuesRef<*>?): Int = memScoped { InsertAt(iIndex, ppropChange?.getPointer(this)) }
    fun Append(ppropChange: CPointer<*>?): Int = checkHresult(abiIPropertyChangeArray_6(ptr, ppropChange))
    fun Append(ppropChange: CValuesRef<*>?): Int = memScoped { Append(ppropChange?.getPointer(this)) }
    fun AppendOrReplace(ppropChange: CPointer<*>?): Int = checkHresult(abiIPropertyChangeArray_7(ptr, ppropChange))
    fun AppendOrReplace(ppropChange: CValuesRef<*>?): Int = memScoped { AppendOrReplace(ppropChange?.getPointer(this)) }
    fun RemoveAt(iIndex: UInt): Int = checkHresult(abiIPropertyChangeArray_8(ptr, iIndex))
    fun IsKeyInArray(key: CPointer<*>?): Int = checkHresult(abiIPropertyChangeArray_9(ptr, key))
    fun IsKeyInArray(key: CValuesRef<*>?): Int = memScoped { IsKeyInArray(key?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x380f5cadu, 0x1b5eu, 0x42f2u, 0x805d637fd392d31euL)
    }
}

interface IPropertyChangeArrayImpl {
    fun GetCount(pcOperations: COpaquePointer?): Int
    fun GetAt(iIndex: UInt, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun InsertAt(iIndex: UInt, ppropChange: COpaquePointer?): Int
    fun Append(ppropChange: COpaquePointer?): Int
    fun AppendOrReplace(ppropChange: COpaquePointer?): Int
    fun RemoveAt(iIndex: UInt): Int
    fun IsKeyInArray(key: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x380f5cadu, 0x1b5eu, 0x42f2u, 0x805d637fd392d31euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x380f5cadu, 0x1b5eu, 0x42f2u, 0x805d637fd392d31euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyChangeArrayImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPropertyChangeArrayImpl).GetAt(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPropertyChangeArrayImpl).InsertAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyChangeArrayImpl).Append(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyChangeArrayImpl).AppendOrReplace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IPropertyChangeArrayImpl).RemoveAt(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyChangeArrayImpl).IsKeyInArray(a0) } },
            ))
        }
    }
}

private fun abiIPropertyDescription_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyDescription_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyDescription_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyDescription_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyDescription_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyDescription_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPropertyDescription_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyDescription_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyDescription_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyDescription_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyDescription_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyDescription_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyDescription_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIPropertyDescription_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyDescription_17(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPropertyDescription_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyDescription_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPropertyDescription_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPropertyDescription_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyDescription_22(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIPropertyDescription_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPropertyDescription(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPropertyKey(pkey: CPointer<*>?): Int = checkHresult(abiIPropertyDescription_3(ptr, pkey))
    fun GetPropertyKey(pkey: CValuesRef<*>?): Int = memScoped { GetPropertyKey(pkey?.getPointer(this)) }
    fun GetCanonicalName(ppszName: CPointer<*>?): Int = checkHresult(abiIPropertyDescription_4(ptr, ppszName))
    fun GetCanonicalName(ppszName: CValuesRef<*>?): Int = memScoped { GetCanonicalName(ppszName?.getPointer(this)) }
    fun GetPropertyType(pvartype: CPointer<*>?): Int = checkHresult(abiIPropertyDescription_5(ptr, pvartype))
    fun GetPropertyType(pvartype: CValuesRef<*>?): Int = memScoped { GetPropertyType(pvartype?.getPointer(this)) }
    fun GetDisplayName(ppszName: CPointer<*>?): Int = checkHresult(abiIPropertyDescription_6(ptr, ppszName))
    fun GetDisplayName(ppszName: CValuesRef<*>?): Int = memScoped { GetDisplayName(ppszName?.getPointer(this)) }
    fun GetEditInvitation(ppszInvite: CPointer<*>?): Int = checkHresult(abiIPropertyDescription_7(ptr, ppszInvite))
    fun GetEditInvitation(ppszInvite: CValuesRef<*>?): Int = memScoped { GetEditInvitation(ppszInvite?.getPointer(this)) }
    fun GetTypeFlags(mask: UInt, ppdtFlags: CPointer<*>?): Int = checkHresult(abiIPropertyDescription_8(ptr, mask, ppdtFlags))
    fun GetTypeFlags(mask: UInt, ppdtFlags: CValuesRef<*>?): Int = memScoped { GetTypeFlags(mask, ppdtFlags?.getPointer(this)) }
    fun GetViewFlags(ppdvFlags: CPointer<*>?): Int = checkHresult(abiIPropertyDescription_9(ptr, ppdvFlags))
    fun GetViewFlags(ppdvFlags: CValuesRef<*>?): Int = memScoped { GetViewFlags(ppdvFlags?.getPointer(this)) }
    fun GetDefaultColumnWidth(pcxChars: CPointer<*>?): Int = checkHresult(abiIPropertyDescription_10(ptr, pcxChars))
    fun GetDefaultColumnWidth(pcxChars: CValuesRef<*>?): Int = memScoped { GetDefaultColumnWidth(pcxChars?.getPointer(this)) }
    fun GetDisplayType(pdisplaytype: CPointer<*>?): Int = checkHresult(abiIPropertyDescription_11(ptr, pdisplaytype))
    fun GetDisplayType(pdisplaytype: CValuesRef<*>?): Int = memScoped { GetDisplayType(pdisplaytype?.getPointer(this)) }
    fun GetColumnState(pcsFlags: CPointer<*>?): Int = checkHresult(abiIPropertyDescription_12(ptr, pcsFlags))
    fun GetColumnState(pcsFlags: CValuesRef<*>?): Int = memScoped { GetColumnState(pcsFlags?.getPointer(this)) }
    fun GetGroupingRange(pgr: CPointer<*>?): Int = checkHresult(abiIPropertyDescription_13(ptr, pgr))
    fun GetGroupingRange(pgr: CValuesRef<*>?): Int = memScoped { GetGroupingRange(pgr?.getPointer(this)) }
    fun GetRelativeDescriptionType(prdt: CPointer<*>?): Int = checkHresult(abiIPropertyDescription_14(ptr, prdt))
    fun GetRelativeDescriptionType(prdt: CValuesRef<*>?): Int = memScoped { GetRelativeDescriptionType(prdt?.getPointer(this)) }
    fun GetRelativeDescription(propvar1: CPointer<*>?, propvar2: CPointer<*>?, ppszDesc1: CPointer<*>?, ppszDesc2: CPointer<*>?): Int = checkHresult(abiIPropertyDescription_15(ptr, propvar1, propvar2, ppszDesc1, ppszDesc2))
    fun GetRelativeDescription(propvar1: CValuesRef<*>?, propvar2: CValuesRef<*>?, ppszDesc1: CValuesRef<*>?, ppszDesc2: CValuesRef<*>?): Int = memScoped { GetRelativeDescription(propvar1?.getPointer(this), propvar2?.getPointer(this), ppszDesc1?.getPointer(this), ppszDesc2?.getPointer(this)) }
    fun GetSortDescription(psd: CPointer<*>?): Int = checkHresult(abiIPropertyDescription_16(ptr, psd))
    fun GetSortDescription(psd: CValuesRef<*>?): Int = memScoped { GetSortDescription(psd?.getPointer(this)) }
    fun GetSortDescriptionLabel(fDescending: Int, ppszDescription: CPointer<*>?): Int = checkHresult(abiIPropertyDescription_17(ptr, fDescending, ppszDescription))
    fun GetSortDescriptionLabel(fDescending: Int, ppszDescription: CValuesRef<*>?): Int = memScoped { GetSortDescriptionLabel(fDescending, ppszDescription?.getPointer(this)) }
    fun GetAggregationType(paggtype: CPointer<*>?): Int = checkHresult(abiIPropertyDescription_18(ptr, paggtype))
    fun GetAggregationType(paggtype: CValuesRef<*>?): Int = memScoped { GetAggregationType(paggtype?.getPointer(this)) }
    fun GetConditionType(pcontype: CPointer<*>?, popDefault: CPointer<*>?): Int = checkHresult(abiIPropertyDescription_19(ptr, pcontype, popDefault))
    fun GetConditionType(pcontype: CValuesRef<*>?, popDefault: CValuesRef<*>?): Int = memScoped { GetConditionType(pcontype?.getPointer(this), popDefault?.getPointer(this)) }
    fun GetEnumTypeList(riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIPropertyDescription_20(ptr, riid, ppv))
    fun GetEnumTypeList(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetEnumTypeList(riid?.getPointer(this), ppv?.getPointer(this)) }
    fun CoerceToCanonicalValue(ppropvar: CPointer<*>?): Int = checkHresult(abiIPropertyDescription_21(ptr, ppropvar))
    fun CoerceToCanonicalValue(ppropvar: CValuesRef<*>?): Int = memScoped { CoerceToCanonicalValue(ppropvar?.getPointer(this)) }
    fun FormatForDisplay(propvar: CPointer<*>?, pdfFlags: Int, ppszDisplay: CPointer<*>?): Int = checkHresult(abiIPropertyDescription_22(ptr, propvar, pdfFlags, ppszDisplay))
    fun FormatForDisplay(propvar: CValuesRef<*>?, pdfFlags: Int, ppszDisplay: CValuesRef<*>?): Int = memScoped { FormatForDisplay(propvar?.getPointer(this), pdfFlags, ppszDisplay?.getPointer(this)) }
    fun IsValueCanonical(propvar: CPointer<*>?): Int = checkHresult(abiIPropertyDescription_23(ptr, propvar))
    fun IsValueCanonical(propvar: CValuesRef<*>?): Int = memScoped { IsValueCanonical(propvar?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f79d558u, 0x3e96u, 0x4549u, 0xa1d17d75d2288814uL)
    }
}

interface IPropertyDescriptionImpl {
    fun GetPropertyKey(pkey: COpaquePointer?): Int
    fun GetCanonicalName(ppszName: COpaquePointer?): Int
    fun GetPropertyType(pvartype: COpaquePointer?): Int
    fun GetDisplayName(ppszName: COpaquePointer?): Int
    fun GetEditInvitation(ppszInvite: COpaquePointer?): Int
    fun GetTypeFlags(mask: UInt, ppdtFlags: COpaquePointer?): Int
    fun GetViewFlags(ppdvFlags: COpaquePointer?): Int
    fun GetDefaultColumnWidth(pcxChars: COpaquePointer?): Int
    fun GetDisplayType(pdisplaytype: COpaquePointer?): Int
    fun GetColumnState(pcsFlags: COpaquePointer?): Int
    fun GetGroupingRange(pgr: COpaquePointer?): Int
    fun GetRelativeDescriptionType(prdt: COpaquePointer?): Int
    fun GetRelativeDescription(propvar1: COpaquePointer?, propvar2: COpaquePointer?, ppszDesc1: COpaquePointer?, ppszDesc2: COpaquePointer?): Int
    fun GetSortDescription(psd: COpaquePointer?): Int
    fun GetSortDescriptionLabel(fDescending: Int, ppszDescription: COpaquePointer?): Int
    fun GetAggregationType(paggtype: COpaquePointer?): Int
    fun GetConditionType(pcontype: COpaquePointer?, popDefault: COpaquePointer?): Int
    fun GetEnumTypeList(riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun CoerceToCanonicalValue(ppropvar: COpaquePointer?): Int
    fun FormatForDisplay(propvar: COpaquePointer?, pdfFlags: Int, ppszDisplay: COpaquePointer?): Int
    fun IsValueCanonical(propvar: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f79d558u, 0x3e96u, 0x4549u, 0xa1d17d75d2288814uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6f79d558u, 0x3e96u, 0x4549u, 0xa1d17d75d2288814uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionImpl).GetPropertyKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionImpl).GetCanonicalName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionImpl).GetPropertyType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionImpl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionImpl).GetEditInvitation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionImpl).GetTypeFlags(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionImpl).GetViewFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionImpl).GetDefaultColumnWidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionImpl).GetDisplayType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionImpl).GetColumnState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionImpl).GetGroupingRange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionImpl).GetRelativeDescriptionType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionImpl).GetRelativeDescription(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionImpl).GetSortDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionImpl).GetSortDescriptionLabel(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionImpl).GetAggregationType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionImpl).GetConditionType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionImpl).GetEnumTypeList(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionImpl).CoerceToCanonicalValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionImpl).FormatForDisplay(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionImpl).IsValueCanonical(a0) } },
            ))
        }
    }
}

private fun abiIPropertyDescription2_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPropertyDescription2(ptr: COpaquePointer) : IPropertyDescription(ptr) {
    fun GetImageReferenceForValue(propvar: CPointer<*>?, ppszImageRes: CPointer<*>?): Int = checkHresult(abiIPropertyDescription2_24(ptr, propvar, ppszImageRes))
    fun GetImageReferenceForValue(propvar: CValuesRef<*>?, ppszImageRes: CValuesRef<*>?): Int = memScoped { GetImageReferenceForValue(propvar?.getPointer(this), ppszImageRes?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x57d2ededu, 0x5062u, 0x400eu, 0xb1075dae79fe57a6uL)
    }
}

interface IPropertyDescription2Impl : IPropertyDescriptionImpl {
    fun GetImageReferenceForValue(propvar: COpaquePointer?, ppszImageRes: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x57d2ededu, 0x5062u, 0x400eu, 0xb1075dae79fe57a6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x57d2ededu, 0x5062u, 0x400eu, 0xb1075dae79fe57a6uL), guidOf(0x6f79d558u, 0x3e96u, 0x4549u, 0xa1d17d75d2288814uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescription2Impl).GetPropertyKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescription2Impl).GetCanonicalName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescription2Impl).GetPropertyType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescription2Impl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescription2Impl).GetEditInvitation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPropertyDescription2Impl).GetTypeFlags(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescription2Impl).GetViewFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescription2Impl).GetDefaultColumnWidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescription2Impl).GetDisplayType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescription2Impl).GetColumnState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescription2Impl).GetGroupingRange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescription2Impl).GetRelativeDescriptionType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPropertyDescription2Impl).GetRelativeDescription(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescription2Impl).GetSortDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IPropertyDescription2Impl).GetSortDescriptionLabel(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescription2Impl).GetAggregationType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPropertyDescription2Impl).GetConditionType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPropertyDescription2Impl).GetEnumTypeList(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescription2Impl).CoerceToCanonicalValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IPropertyDescription2Impl).FormatForDisplay(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescription2Impl).IsValueCanonical(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPropertyDescription2Impl).GetImageReferenceForValue(a0, a1) } },
            ))
        }
    }
}

private fun abiIPropertyDescriptionAliasInfo_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPropertyDescriptionAliasInfo_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPropertyDescriptionAliasInfo(ptr: COpaquePointer) : IPropertyDescription(ptr) {
    fun GetSortByAlias(riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIPropertyDescriptionAliasInfo_24(ptr, riid, ppv))
    fun GetSortByAlias(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetSortByAlias(riid?.getPointer(this), ppv?.getPointer(this)) }
    fun GetAdditionalSortByAliases(riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIPropertyDescriptionAliasInfo_25(ptr, riid, ppv))
    fun GetAdditionalSortByAliases(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetAdditionalSortByAliases(riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf67104fcu, 0x2af9u, 0x46fdu, 0xb32d243c1404f3d1uL)
    }
}

interface IPropertyDescriptionAliasInfoImpl : IPropertyDescriptionImpl {
    fun GetSortByAlias(riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun GetAdditionalSortByAliases(riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf67104fcu, 0x2af9u, 0x46fdu, 0xb32d243c1404f3d1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf67104fcu, 0x2af9u, 0x46fdu, 0xb32d243c1404f3d1uL), guidOf(0x6f79d558u, 0x3e96u, 0x4549u, 0xa1d17d75d2288814uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionAliasInfoImpl).GetPropertyKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionAliasInfoImpl).GetCanonicalName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionAliasInfoImpl).GetPropertyType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionAliasInfoImpl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionAliasInfoImpl).GetEditInvitation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionAliasInfoImpl).GetTypeFlags(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionAliasInfoImpl).GetViewFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionAliasInfoImpl).GetDefaultColumnWidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionAliasInfoImpl).GetDisplayType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionAliasInfoImpl).GetColumnState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionAliasInfoImpl).GetGroupingRange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionAliasInfoImpl).GetRelativeDescriptionType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionAliasInfoImpl).GetRelativeDescription(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionAliasInfoImpl).GetSortDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionAliasInfoImpl).GetSortDescriptionLabel(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionAliasInfoImpl).GetAggregationType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionAliasInfoImpl).GetConditionType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionAliasInfoImpl).GetEnumTypeList(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionAliasInfoImpl).CoerceToCanonicalValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionAliasInfoImpl).FormatForDisplay(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionAliasInfoImpl).IsValueCanonical(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionAliasInfoImpl).GetSortByAlias(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionAliasInfoImpl).GetAdditionalSortByAliases(a0, a1) } },
            ))
        }
    }
}

private fun abiIPropertyDescriptionList_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyDescriptionList_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IPropertyDescriptionList(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(pcElem: CPointer<*>?): Int = checkHresult(abiIPropertyDescriptionList_3(ptr, pcElem))
    fun GetCount(pcElem: CValuesRef<*>?): Int = memScoped { GetCount(pcElem?.getPointer(this)) }
    fun GetAt(iElem: UInt, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIPropertyDescriptionList_4(ptr, iElem, riid, ppv))
    fun GetAt(iElem: UInt, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetAt(iElem, riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f9fc1d0u, 0xc39bu, 0x4b26u, 0x817f011967d3440euL)
    }
}

interface IPropertyDescriptionListImpl {
    fun GetCount(pcElem: COpaquePointer?): Int
    fun GetAt(iElem: UInt, riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f9fc1d0u, 0xc39bu, 0x4b26u, 0x817f011967d3440euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1f9fc1d0u, 0xc39bu, 0x4b26u, 0x817f011967d3440euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionListImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionListImpl).GetAt(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIPropertyDescriptionRelatedPropertyInfo_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IPropertyDescriptionRelatedPropertyInfo(ptr: COpaquePointer) : IPropertyDescription(ptr) {
    fun GetRelatedProperty(pszRelationshipName: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIPropertyDescriptionRelatedPropertyInfo_24(ptr, pszRelationshipName, riid, ppv))
    fun GetRelatedProperty(pszRelationshipName: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetRelatedProperty(pszRelationshipName?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x507393f4u, 0x2a3du, 0x4a60u, 0xb59ed9c75716c2dduL)
    }
}

interface IPropertyDescriptionRelatedPropertyInfoImpl : IPropertyDescriptionImpl {
    fun GetRelatedProperty(pszRelationshipName: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x507393f4u, 0x2a3du, 0x4a60u, 0xb59ed9c75716c2dduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x507393f4u, 0x2a3du, 0x4a60u, 0xb59ed9c75716c2dduL), guidOf(0x6f79d558u, 0x3e96u, 0x4549u, 0xa1d17d75d2288814uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionRelatedPropertyInfoImpl).GetPropertyKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionRelatedPropertyInfoImpl).GetCanonicalName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionRelatedPropertyInfoImpl).GetPropertyType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionRelatedPropertyInfoImpl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionRelatedPropertyInfoImpl).GetEditInvitation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionRelatedPropertyInfoImpl).GetTypeFlags(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionRelatedPropertyInfoImpl).GetViewFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionRelatedPropertyInfoImpl).GetDefaultColumnWidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionRelatedPropertyInfoImpl).GetDisplayType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionRelatedPropertyInfoImpl).GetColumnState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionRelatedPropertyInfoImpl).GetGroupingRange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionRelatedPropertyInfoImpl).GetRelativeDescriptionType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionRelatedPropertyInfoImpl).GetRelativeDescription(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionRelatedPropertyInfoImpl).GetSortDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionRelatedPropertyInfoImpl).GetSortDescriptionLabel(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionRelatedPropertyInfoImpl).GetAggregationType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionRelatedPropertyInfoImpl).GetConditionType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionRelatedPropertyInfoImpl).GetEnumTypeList(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionRelatedPropertyInfoImpl).CoerceToCanonicalValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionRelatedPropertyInfoImpl).FormatForDisplay(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionRelatedPropertyInfoImpl).IsValueCanonical(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionRelatedPropertyInfoImpl).GetRelatedProperty(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIPropertyDescriptionSearchInfo_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyDescriptionSearchInfo_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyDescriptionSearchInfo_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyDescriptionSearchInfo_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPropertyDescriptionSearchInfo(ptr: COpaquePointer) : IPropertyDescription(ptr) {
    fun GetSearchInfoFlags(ppdsiFlags: CPointer<*>?): Int = checkHresult(abiIPropertyDescriptionSearchInfo_24(ptr, ppdsiFlags))
    fun GetSearchInfoFlags(ppdsiFlags: CValuesRef<*>?): Int = memScoped { GetSearchInfoFlags(ppdsiFlags?.getPointer(this)) }
    fun GetColumnIndexType(ppdciType: CPointer<*>?): Int = checkHresult(abiIPropertyDescriptionSearchInfo_25(ptr, ppdciType))
    fun GetColumnIndexType(ppdciType: CValuesRef<*>?): Int = memScoped { GetColumnIndexType(ppdciType?.getPointer(this)) }
    fun GetProjectionString(ppszProjection: CPointer<*>?): Int = checkHresult(abiIPropertyDescriptionSearchInfo_26(ptr, ppszProjection))
    fun GetProjectionString(ppszProjection: CValuesRef<*>?): Int = memScoped { GetProjectionString(ppszProjection?.getPointer(this)) }
    fun GetMaxSize(pcbMaxSize: CPointer<*>?): Int = checkHresult(abiIPropertyDescriptionSearchInfo_27(ptr, pcbMaxSize))
    fun GetMaxSize(pcbMaxSize: CValuesRef<*>?): Int = memScoped { GetMaxSize(pcbMaxSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x78f91bdu, 0x29a2u, 0x440fu, 0x924e46a291524520uL)
    }
}

interface IPropertyDescriptionSearchInfoImpl : IPropertyDescriptionImpl {
    fun GetSearchInfoFlags(ppdsiFlags: COpaquePointer?): Int
    fun GetColumnIndexType(ppdciType: COpaquePointer?): Int
    fun GetProjectionString(ppszProjection: COpaquePointer?): Int
    fun GetMaxSize(pcbMaxSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x78f91bdu, 0x29a2u, 0x440fu, 0x924e46a291524520uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x78f91bdu, 0x29a2u, 0x440fu, 0x924e46a291524520uL), guidOf(0x6f79d558u, 0x3e96u, 0x4549u, 0xa1d17d75d2288814uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionSearchInfoImpl).GetPropertyKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionSearchInfoImpl).GetCanonicalName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionSearchInfoImpl).GetPropertyType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionSearchInfoImpl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionSearchInfoImpl).GetEditInvitation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionSearchInfoImpl).GetTypeFlags(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionSearchInfoImpl).GetViewFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionSearchInfoImpl).GetDefaultColumnWidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionSearchInfoImpl).GetDisplayType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionSearchInfoImpl).GetColumnState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionSearchInfoImpl).GetGroupingRange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionSearchInfoImpl).GetRelativeDescriptionType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionSearchInfoImpl).GetRelativeDescription(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionSearchInfoImpl).GetSortDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionSearchInfoImpl).GetSortDescriptionLabel(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionSearchInfoImpl).GetAggregationType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionSearchInfoImpl).GetConditionType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionSearchInfoImpl).GetEnumTypeList(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionSearchInfoImpl).CoerceToCanonicalValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionSearchInfoImpl).FormatForDisplay(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionSearchInfoImpl).IsValueCanonical(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionSearchInfoImpl).GetSearchInfoFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionSearchInfoImpl).GetColumnIndexType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionSearchInfoImpl).GetProjectionString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyDescriptionSearchInfoImpl).GetMaxSize(a0) } },
            ))
        }
    }
}

private fun abiIPropertyEnumType_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyEnumType_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyEnumType_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyEnumType_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyEnumType_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPropertyEnumType(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetEnumType(penumtype: CPointer<*>?): Int = checkHresult(abiIPropertyEnumType_3(ptr, penumtype))
    fun GetEnumType(penumtype: CValuesRef<*>?): Int = memScoped { GetEnumType(penumtype?.getPointer(this)) }
    fun GetValue(ppropvar: CPointer<*>?): Int = checkHresult(abiIPropertyEnumType_4(ptr, ppropvar))
    fun GetValue(ppropvar: CValuesRef<*>?): Int = memScoped { GetValue(ppropvar?.getPointer(this)) }
    fun GetRangeMinValue(ppropvarMin: CPointer<*>?): Int = checkHresult(abiIPropertyEnumType_5(ptr, ppropvarMin))
    fun GetRangeMinValue(ppropvarMin: CValuesRef<*>?): Int = memScoped { GetRangeMinValue(ppropvarMin?.getPointer(this)) }
    fun GetRangeSetValue(ppropvarSet: CPointer<*>?): Int = checkHresult(abiIPropertyEnumType_6(ptr, ppropvarSet))
    fun GetRangeSetValue(ppropvarSet: CValuesRef<*>?): Int = memScoped { GetRangeSetValue(ppropvarSet?.getPointer(this)) }
    fun GetDisplayText(ppszDisplay: CPointer<*>?): Int = checkHresult(abiIPropertyEnumType_7(ptr, ppszDisplay))
    fun GetDisplayText(ppszDisplay: CValuesRef<*>?): Int = memScoped { GetDisplayText(ppszDisplay?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11e1fbf9u, 0x2d56u, 0x4a6bu, 0x8db37cd193a471f2uL)
    }
}

interface IPropertyEnumTypeImpl {
    fun GetEnumType(penumtype: COpaquePointer?): Int
    fun GetValue(ppropvar: COpaquePointer?): Int
    fun GetRangeMinValue(ppropvarMin: COpaquePointer?): Int
    fun GetRangeSetValue(ppropvarSet: COpaquePointer?): Int
    fun GetDisplayText(ppszDisplay: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11e1fbf9u, 0x2d56u, 0x4a6bu, 0x8db37cd193a471f2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x11e1fbf9u, 0x2d56u, 0x4a6bu, 0x8db37cd193a471f2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyEnumTypeImpl).GetEnumType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyEnumTypeImpl).GetValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyEnumTypeImpl).GetRangeMinValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyEnumTypeImpl).GetRangeSetValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyEnumTypeImpl).GetDisplayText(a0) } },
            ))
        }
    }
}

private fun abiIPropertyEnumType2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPropertyEnumType2(ptr: COpaquePointer) : IPropertyEnumType(ptr) {
    fun GetImageReference(ppszImageRes: CPointer<*>?): Int = checkHresult(abiIPropertyEnumType2_8(ptr, ppszImageRes))
    fun GetImageReference(ppszImageRes: CValuesRef<*>?): Int = memScoped { GetImageReference(ppszImageRes?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b6e051cu, 0x5dddu, 0x4321u, 0x9070fe2acb55e794uL)
    }
}

interface IPropertyEnumType2Impl : IPropertyEnumTypeImpl {
    fun GetImageReference(ppszImageRes: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b6e051cu, 0x5dddu, 0x4321u, 0x9070fe2acb55e794uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b6e051cu, 0x5dddu, 0x4321u, 0x9070fe2acb55e794uL), guidOf(0x11e1fbf9u, 0x2d56u, 0x4a6bu, 0x8db37cd193a471f2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyEnumType2Impl).GetEnumType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyEnumType2Impl).GetValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyEnumType2Impl).GetRangeMinValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyEnumType2Impl).GetRangeSetValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyEnumType2Impl).GetDisplayText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyEnumType2Impl).GetImageReference(a0) } },
            ))
        }
    }
}

private fun abiIPropertyEnumTypeList_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyEnumTypeList_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIPropertyEnumTypeList_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIPropertyEnumTypeList_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPropertyEnumTypeList(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(pctypes: CPointer<*>?): Int = checkHresult(abiIPropertyEnumTypeList_3(ptr, pctypes))
    fun GetCount(pctypes: CValuesRef<*>?): Int = memScoped { GetCount(pctypes?.getPointer(this)) }
    fun GetAt(itype: UInt, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIPropertyEnumTypeList_4(ptr, itype, riid, ppv))
    fun GetAt(itype: UInt, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetAt(itype, riid?.getPointer(this), ppv?.getPointer(this)) }
    fun GetConditionAt(nIndex: UInt, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIPropertyEnumTypeList_5(ptr, nIndex, riid, ppv))
    fun GetConditionAt(nIndex: UInt, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetConditionAt(nIndex, riid?.getPointer(this), ppv?.getPointer(this)) }
    fun FindMatchingIndex(propvarCmp: CPointer<*>?, pnIndex: CPointer<*>?): Int = checkHresult(abiIPropertyEnumTypeList_6(ptr, propvarCmp, pnIndex))
    fun FindMatchingIndex(propvarCmp: CValuesRef<*>?, pnIndex: CValuesRef<*>?): Int = memScoped { FindMatchingIndex(propvarCmp?.getPointer(this), pnIndex?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa99400f4u, 0x3d84u, 0x4557u, 0x94ba1242fb2cc9a6uL)
    }
}

interface IPropertyEnumTypeListImpl {
    fun GetCount(pctypes: COpaquePointer?): Int
    fun GetAt(itype: UInt, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun GetConditionAt(nIndex: UInt, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun FindMatchingIndex(propvarCmp: COpaquePointer?, pnIndex: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa99400f4u, 0x3d84u, 0x4557u, 0x94ba1242fb2cc9a6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa99400f4u, 0x3d84u, 0x4557u, 0x94ba1242fb2cc9a6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyEnumTypeListImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPropertyEnumTypeListImpl).GetAt(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPropertyEnumTypeListImpl).GetConditionAt(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPropertyEnumTypeListImpl).FindMatchingIndex(a0, a1) } },
            ))
        }
    }
}

private fun abiIPropertyStore_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyStore_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPropertyStore_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPropertyStore_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPropertyStore_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPropertyStore(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(cProps: CPointer<*>?): Int = checkHresult(abiIPropertyStore_3(ptr, cProps))
    fun GetCount(cProps: CValuesRef<*>?): Int = memScoped { GetCount(cProps?.getPointer(this)) }
    fun GetAt(iProp: UInt, pkey: CPointer<*>?): Int = checkHresult(abiIPropertyStore_4(ptr, iProp, pkey))
    fun GetAt(iProp: UInt, pkey: CValuesRef<*>?): Int = memScoped { GetAt(iProp, pkey?.getPointer(this)) }
    fun GetValue(key: CPointer<*>?, pv: CPointer<*>?): Int = checkHresult(abiIPropertyStore_5(ptr, key, pv))
    fun GetValue(key: CValuesRef<*>?, pv: CValuesRef<*>?): Int = memScoped { GetValue(key?.getPointer(this), pv?.getPointer(this)) }
    fun SetValue(key: CPointer<*>?, propvar: CPointer<*>?): Int = checkHresult(abiIPropertyStore_6(ptr, key, propvar))
    fun SetValue(key: CValuesRef<*>?, propvar: CValuesRef<*>?): Int = memScoped { SetValue(key?.getPointer(this), propvar?.getPointer(this)) }
    fun Commit(): Int = checkHresult(abiIPropertyStore_7(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x886d8eebu, 0x8cf2u, 0x4446u, 0x8d02cdba1dbdcf99uL)
    }
}

interface IPropertyStoreImpl {
    fun GetCount(cProps: COpaquePointer?): Int
    fun GetAt(iProp: UInt, pkey: COpaquePointer?): Int
    fun GetValue(key: COpaquePointer?, pv: COpaquePointer?): Int
    fun SetValue(key: COpaquePointer?, propvar: COpaquePointer?): Int
    fun Commit(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x886d8eebu, 0x8cf2u, 0x4446u, 0x8d02cdba1dbdcf99uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x886d8eebu, 0x8cf2u, 0x4446u, 0x8d02cdba1dbdcf99uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyStoreImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPropertyStoreImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPropertyStoreImpl).GetValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPropertyStoreImpl).SetValue(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPropertyStoreImpl).Commit() } },
            ))
        }
    }
}

private fun abiIPropertyStoreCache_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPropertyStoreCache_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPropertyStoreCache_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIPropertyStoreCache_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

open class IPropertyStoreCache(ptr: COpaquePointer) : IPropertyStore(ptr) {
    fun GetState(key: CPointer<*>?, pstate: CPointer<*>?): Int = checkHresult(abiIPropertyStoreCache_8(ptr, key, pstate))
    fun GetState(key: CValuesRef<*>?, pstate: CValuesRef<*>?): Int = memScoped { GetState(key?.getPointer(this), pstate?.getPointer(this)) }
    fun GetValueAndState(key: CPointer<*>?, ppropvar: CPointer<*>?, pstate: CPointer<*>?): Int = checkHresult(abiIPropertyStoreCache_9(ptr, key, ppropvar, pstate))
    fun GetValueAndState(key: CValuesRef<*>?, ppropvar: CValuesRef<*>?, pstate: CValuesRef<*>?): Int = memScoped { GetValueAndState(key?.getPointer(this), ppropvar?.getPointer(this), pstate?.getPointer(this)) }
    fun SetState(key: CPointer<*>?, state: Int): Int = checkHresult(abiIPropertyStoreCache_10(ptr, key, state))
    fun SetState(key: CValuesRef<*>?, state: Int): Int = memScoped { SetState(key?.getPointer(this), state) }
    fun SetValueAndState(key: CPointer<*>?, ppropvar: CPointer<*>?, state: Int): Int = checkHresult(abiIPropertyStoreCache_11(ptr, key, ppropvar, state))
    fun SetValueAndState(key: CValuesRef<*>?, ppropvar: CValuesRef<*>?, state: Int): Int = memScoped { SetValueAndState(key?.getPointer(this), ppropvar?.getPointer(this), state) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3017056du, 0x9a91u, 0x4e90u, 0x937d746c72abbf4fuL)
    }
}

interface IPropertyStoreCacheImpl : IPropertyStoreImpl {
    fun GetState(key: COpaquePointer?, pstate: COpaquePointer?): Int
    fun GetValueAndState(key: COpaquePointer?, ppropvar: COpaquePointer?, pstate: COpaquePointer?): Int
    fun SetState(key: COpaquePointer?, state: Int): Int
    fun SetValueAndState(key: COpaquePointer?, ppropvar: COpaquePointer?, state: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3017056du, 0x9a91u, 0x4e90u, 0x937d746c72abbf4fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3017056du, 0x9a91u, 0x4e90u, 0x937d746c72abbf4fuL), guidOf(0x886d8eebu, 0x8cf2u, 0x4446u, 0x8d02cdba1dbdcf99uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyStoreCacheImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPropertyStoreCacheImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPropertyStoreCacheImpl).GetValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPropertyStoreCacheImpl).SetValue(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPropertyStoreCacheImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPropertyStoreCacheImpl).GetState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPropertyStoreCacheImpl).GetValueAndState(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IPropertyStoreCacheImpl).SetState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IPropertyStoreCacheImpl).SetValueAndState(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIPropertyStoreCapabilities_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPropertyStoreCapabilities(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsPropertyWritable(key: CPointer<*>?): Int = checkHresult(abiIPropertyStoreCapabilities_3(ptr, key))
    fun IsPropertyWritable(key: CValuesRef<*>?): Int = memScoped { IsPropertyWritable(key?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8e2d566u, 0x186eu, 0x4d49u, 0xbf416909ead56accuL)
    }
}

interface IPropertyStoreCapabilitiesImpl {
    fun IsPropertyWritable(key: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8e2d566u, 0x186eu, 0x4d49u, 0xbf416909ead56accuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc8e2d566u, 0x186eu, 0x4d49u, 0xbf416909ead56accuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyStoreCapabilitiesImpl).IsPropertyWritable(a0) } },
            ))
        }
    }
}

private fun abiIPropertyStoreFactory_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIPropertyStoreFactory_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, address(a3), address(a4))

open class IPropertyStoreFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPropertyStore(flags: Int, pUnkFactory: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIPropertyStoreFactory_3(ptr, flags, pUnkFactory, riid, ppv))
    fun GetPropertyStore(flags: Int, pUnkFactory: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetPropertyStore(flags, pUnkFactory?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }
    fun GetPropertyStoreForKeys(rgKeys: CPointer<*>?, cKeys: UInt, flags: Int, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIPropertyStoreFactory_4(ptr, rgKeys, cKeys, flags, riid, ppv))
    fun GetPropertyStoreForKeys(rgKeys: CValuesRef<*>?, cKeys: UInt, flags: Int, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetPropertyStoreForKeys(rgKeys?.getPointer(this), cKeys, flags, riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc110b6du, 0x57e8u, 0x4148u, 0xa9c691015ab2f3a5uL)
    }
}

interface IPropertyStoreFactoryImpl {
    fun GetPropertyStore(flags: Int, pUnkFactory: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun GetPropertyStoreForKeys(rgKeys: COpaquePointer?, cKeys: UInt, flags: Int, riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc110b6du, 0x57e8u, 0x4148u, 0xa9c691015ab2f3a5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbc110b6du, 0x57e8u, 0x4148u, 0xa9c691015ab2f3a5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPropertyStoreFactoryImpl).GetPropertyStore(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IPropertyStoreFactoryImpl).GetPropertyStoreForKeys(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIPropertySystem_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPropertySystem_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPropertySystem_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPropertySystem_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIPropertySystem_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), a4.toInt())

private fun abiIPropertySystem_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIPropertySystem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertySystem_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertySystem_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPropertySystem(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPropertyDescription(propkey: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIPropertySystem_3(ptr, propkey, riid, ppv))
    fun GetPropertyDescription(propkey: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetPropertyDescription(propkey?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }
    fun GetPropertyDescriptionByName(pszCanonicalName: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIPropertySystem_4(ptr, pszCanonicalName, riid, ppv))
    fun GetPropertyDescriptionByName(pszCanonicalName: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetPropertyDescriptionByName(pszCanonicalName?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }
    fun GetPropertyDescriptionListFromString(pszPropList: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIPropertySystem_5(ptr, pszPropList, riid, ppv))
    fun GetPropertyDescriptionListFromString(pszPropList: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetPropertyDescriptionListFromString(pszPropList?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }
    fun EnumeratePropertyDescriptions(filterOn: Int, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIPropertySystem_6(ptr, filterOn, riid, ppv))
    fun EnumeratePropertyDescriptions(filterOn: Int, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { EnumeratePropertyDescriptions(filterOn, riid?.getPointer(this), ppv?.getPointer(this)) }
    fun FormatForDisplay(key: CPointer<*>?, propvar: CPointer<*>?, pdff: Int, pszText: CPointer<*>?, cchText: UInt): Int = checkHresult(abiIPropertySystem_7(ptr, key, propvar, pdff, pszText, cchText))
    fun FormatForDisplay(key: CValuesRef<*>?, propvar: CValuesRef<*>?, pdff: Int, pszText: CValuesRef<*>?, cchText: UInt): Int = memScoped { FormatForDisplay(key?.getPointer(this), propvar?.getPointer(this), pdff, pszText?.getPointer(this), cchText) }
    fun FormatForDisplayAlloc(key: CPointer<*>?, propvar: CPointer<*>?, pdff: Int, ppszDisplay: CPointer<*>?): Int = checkHresult(abiIPropertySystem_8(ptr, key, propvar, pdff, ppszDisplay))
    fun FormatForDisplayAlloc(key: CValuesRef<*>?, propvar: CValuesRef<*>?, pdff: Int, ppszDisplay: CValuesRef<*>?): Int = memScoped { FormatForDisplayAlloc(key?.getPointer(this), propvar?.getPointer(this), pdff, ppszDisplay?.getPointer(this)) }
    fun RegisterPropertySchema(pszPath: CPointer<*>?): Int = checkHresult(abiIPropertySystem_9(ptr, pszPath))
    fun RegisterPropertySchema(pszPath: CValuesRef<*>?): Int = memScoped { RegisterPropertySchema(pszPath?.getPointer(this)) }
    fun UnregisterPropertySchema(pszPath: CPointer<*>?): Int = checkHresult(abiIPropertySystem_10(ptr, pszPath))
    fun UnregisterPropertySchema(pszPath: CValuesRef<*>?): Int = memScoped { UnregisterPropertySchema(pszPath?.getPointer(this)) }
    fun RefreshPropertySchema(): Int = checkHresult(abiIPropertySystem_11(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca724e8au, 0xc3e6u, 0x442bu, 0x88a46fb0db8035a3uL)
    }
}

interface IPropertySystemImpl {
    fun GetPropertyDescription(propkey: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun GetPropertyDescriptionByName(pszCanonicalName: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun GetPropertyDescriptionListFromString(pszPropList: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun EnumeratePropertyDescriptions(filterOn: Int, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun FormatForDisplay(key: COpaquePointer?, propvar: COpaquePointer?, pdff: Int, pszText: COpaquePointer?, cchText: UInt): Int
    fun FormatForDisplayAlloc(key: COpaquePointer?, propvar: COpaquePointer?, pdff: Int, ppszDisplay: COpaquePointer?): Int
    fun RegisterPropertySchema(pszPath: COpaquePointer?): Int
    fun UnregisterPropertySchema(pszPath: COpaquePointer?): Int
    fun RefreshPropertySchema(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca724e8au, 0xc3e6u, 0x442bu, 0x88a46fb0db8035a3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xca724e8au, 0xc3e6u, 0x442bu, 0x88a46fb0db8035a3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPropertySystemImpl).GetPropertyDescription(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPropertySystemImpl).GetPropertyDescriptionByName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPropertySystemImpl).GetPropertyDescriptionListFromString(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPropertySystemImpl).EnumeratePropertyDescriptions(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as IPropertySystemImpl).FormatForDisplay(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IPropertySystemImpl).FormatForDisplayAlloc(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertySystemImpl).RegisterPropertySchema(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertySystemImpl).UnregisterPropertySchema(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPropertySystemImpl).RefreshPropertySchema() } },
            ))
        }
    }
}

private fun abiIPropertySystemChangeNotify_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPropertySystemChangeNotify(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SchemaRefreshed(): Int = checkHresult(abiIPropertySystemChangeNotify_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa955fd9u, 0x38beu, 0x4879u, 0xa6ce824cf52d609fuL)
    }
}

interface IPropertySystemChangeNotifyImpl {
    fun SchemaRefreshed(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa955fd9u, 0x38beu, 0x4879u, 0xa6ce824cf52d609fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfa955fd9u, 0x38beu, 0x4879u, 0xa6ce824cf52d609fuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPropertySystemChangeNotifyImpl).SchemaRefreshed() } },
            ))
        }
    }
}

private fun abiIPropertyUI_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIPropertyUI_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt())

private fun abiIPropertyUI_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int, a3: CPointer<*>?, a4: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, address(a3), a4.toInt())

private fun abiIPropertyUI_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt())

private fun abiIPropertyUI_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIPropertyUI_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIPropertyUI_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3, address(a4), a5.toInt())

private fun abiIPropertyUI_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

open class IPropertyUI(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ParsePropertyName(pszName: CPointer<*>?, pfmtid: CPointer<*>?, ppid: CPointer<*>?, pchEaten: CPointer<*>?): Int = checkHresult(abiIPropertyUI_3(ptr, pszName, pfmtid, ppid, pchEaten))
    fun ParsePropertyName(pszName: CValuesRef<*>?, pfmtid: CValuesRef<*>?, ppid: CValuesRef<*>?, pchEaten: CValuesRef<*>?): Int = memScoped { ParsePropertyName(pszName?.getPointer(this), pfmtid?.getPointer(this), ppid?.getPointer(this), pchEaten?.getPointer(this)) }
    fun GetCannonicalName(fmtid: CPointer<*>?, pid: UInt, pwszText: CPointer<*>?, cchText: UInt): Int = checkHresult(abiIPropertyUI_4(ptr, fmtid, pid, pwszText, cchText))
    fun GetCannonicalName(fmtid: CValuesRef<*>?, pid: UInt, pwszText: CValuesRef<*>?, cchText: UInt): Int = memScoped { GetCannonicalName(fmtid?.getPointer(this), pid, pwszText?.getPointer(this), cchText) }
    fun GetDisplayName(fmtid: CPointer<*>?, pid: UInt, flags: Int, pwszText: CPointer<*>?, cchText: UInt): Int = checkHresult(abiIPropertyUI_5(ptr, fmtid, pid, flags, pwszText, cchText))
    fun GetDisplayName(fmtid: CValuesRef<*>?, pid: UInt, flags: Int, pwszText: CValuesRef<*>?, cchText: UInt): Int = memScoped { GetDisplayName(fmtid?.getPointer(this), pid, flags, pwszText?.getPointer(this), cchText) }
    fun GetPropertyDescription(fmtid: CPointer<*>?, pid: UInt, pwszText: CPointer<*>?, cchText: UInt): Int = checkHresult(abiIPropertyUI_6(ptr, fmtid, pid, pwszText, cchText))
    fun GetPropertyDescription(fmtid: CValuesRef<*>?, pid: UInt, pwszText: CValuesRef<*>?, cchText: UInt): Int = memScoped { GetPropertyDescription(fmtid?.getPointer(this), pid, pwszText?.getPointer(this), cchText) }
    fun GetDefaultWidth(fmtid: CPointer<*>?, pid: UInt, pcxChars: CPointer<*>?): Int = checkHresult(abiIPropertyUI_7(ptr, fmtid, pid, pcxChars))
    fun GetDefaultWidth(fmtid: CValuesRef<*>?, pid: UInt, pcxChars: CValuesRef<*>?): Int = memScoped { GetDefaultWidth(fmtid?.getPointer(this), pid, pcxChars?.getPointer(this)) }
    fun GetFlags(fmtid: CPointer<*>?, pid: UInt, pflags: CPointer<*>?): Int = checkHresult(abiIPropertyUI_8(ptr, fmtid, pid, pflags))
    fun GetFlags(fmtid: CValuesRef<*>?, pid: UInt, pflags: CValuesRef<*>?): Int = memScoped { GetFlags(fmtid?.getPointer(this), pid, pflags?.getPointer(this)) }
    fun FormatForDisplay(fmtid: CPointer<*>?, pid: UInt, ppropvar: CPointer<*>?, puiff: Int, pwszText: CPointer<*>?, cchText: UInt): Int = checkHresult(abiIPropertyUI_9(ptr, fmtid, pid, ppropvar, puiff, pwszText, cchText))
    fun FormatForDisplay(fmtid: CValuesRef<*>?, pid: UInt, ppropvar: CValuesRef<*>?, puiff: Int, pwszText: CValuesRef<*>?, cchText: UInt): Int = memScoped { FormatForDisplay(fmtid?.getPointer(this), pid, ppropvar?.getPointer(this), puiff, pwszText?.getPointer(this), cchText) }
    fun GetHelpInfo(fmtid: CPointer<*>?, pid: UInt, pwszHelpFile: CPointer<*>?, cch: UInt, puHelpID: CPointer<*>?): Int = checkHresult(abiIPropertyUI_10(ptr, fmtid, pid, pwszHelpFile, cch, puHelpID))
    fun GetHelpInfo(fmtid: CValuesRef<*>?, pid: UInt, pwszHelpFile: CValuesRef<*>?, cch: UInt, puHelpID: CValuesRef<*>?): Int = memScoped { GetHelpInfo(fmtid?.getPointer(this), pid, pwszHelpFile?.getPointer(this), cch, puHelpID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x757a7d9fu, 0x919au, 0x4118u, 0x99d7dbb208c8cc66uL)
    }
}

interface IPropertyUIImpl {
    fun ParsePropertyName(pszName: COpaquePointer?, pfmtid: COpaquePointer?, ppid: COpaquePointer?, pchEaten: COpaquePointer?): Int
    fun GetCannonicalName(fmtid: COpaquePointer?, pid: UInt, pwszText: COpaquePointer?, cchText: UInt): Int
    fun GetDisplayName(fmtid: COpaquePointer?, pid: UInt, flags: Int, pwszText: COpaquePointer?, cchText: UInt): Int
    fun GetPropertyDescription(fmtid: COpaquePointer?, pid: UInt, pwszText: COpaquePointer?, cchText: UInt): Int
    fun GetDefaultWidth(fmtid: COpaquePointer?, pid: UInt, pcxChars: COpaquePointer?): Int
    fun GetFlags(fmtid: COpaquePointer?, pid: UInt, pflags: COpaquePointer?): Int
    fun FormatForDisplay(fmtid: COpaquePointer?, pid: UInt, ppropvar: COpaquePointer?, puiff: Int, pwszText: COpaquePointer?, cchText: UInt): Int
    fun GetHelpInfo(fmtid: COpaquePointer?, pid: UInt, pwszHelpFile: COpaquePointer?, cch: UInt, puHelpID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x757a7d9fu, 0x919au, 0x4118u, 0x99d7dbb208c8cc66uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x757a7d9fu, 0x919au, 0x4118u, 0x99d7dbb208c8cc66uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPropertyUIImpl).ParsePropertyName(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IPropertyUIImpl).GetCannonicalName(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as IPropertyUIImpl).GetDisplayName(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IPropertyUIImpl).GetPropertyDescription(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPropertyUIImpl).GetDefaultWidth(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPropertyUIImpl).GetFlags(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as IPropertyUIImpl).FormatForDisplay(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPropertyUIImpl).GetHelpInfo(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

val InMemoryPropertyStore: CValue<GUID> get() = guidOf(0x9a02e012u, 0x6303u, 0x4e1eu, 0xb9a1630f802592c5uL)

val InMemoryPropertyStoreMarshalByValue: CValue<GUID> get() = guidOf(0xd4ca0e2du, 0x6da7u, 0x4b75u, 0xa97c5f306f0eaedcuL)

typealias PCUSERIALIZEDPROPSTORAGE = Long

typealias PDOPSTATUS = Int

const val PDOPS_RUNNING: Int = 1

const val PDOPS_PAUSED: Int = 2

const val PDOPS_CANCELLED: Int = 3

const val PDOPS_STOPPED: Int = 4

const val PDOPS_ERRORS: Int = 5

typealias PKA_FLAGS = Int

const val PKA_SET: Int = 0

const val PKA_APPEND: Int = 1

const val PKA_DELETE: Int = 2

typealias PLACEHOLDER_STATES = Int

const val PS_NONE: Int = 0

const val PS_MARKED_FOR_OFFLINE_AVAILABILITY: Int = 1

const val PS_FULL_PRIMARY_STREAM_AVAILABLE: Int = 2

const val PS_CREATE_FILE_ACCESSIBLE: Int = 4

const val PS_CLOUDFILE_PLACEHOLDER: Int = 8

const val PS_DEFAULT: Int = 7

const val PS_ALL: Int = 15

typealias PROPDESC_AGGREGATION_TYPE = Int

const val PDAT_DEFAULT: Int = 0

const val PDAT_FIRST: Int = 1

const val PDAT_SUM: Int = 2

const val PDAT_AVERAGE: Int = 3

const val PDAT_DATERANGE: Int = 4

const val PDAT_UNION: Int = 5

const val PDAT_MAX: Int = 6

const val PDAT_MIN: Int = 7

typealias PROPDESC_COLUMNINDEX_TYPE = Int

const val PDCIT_NONE: Int = 0

const val PDCIT_ONDISK: Int = 1

const val PDCIT_INMEMORY: Int = 2

const val PDCIT_ONDEMAND: Int = 3

const val PDCIT_ONDISKALL: Int = 4

const val PDCIT_ONDISKVECTOR: Int = 5

typealias PROPDESC_CONDITION_TYPE = Int

const val PDCOT_NONE: Int = 0

const val PDCOT_STRING: Int = 1

const val PDCOT_SIZE: Int = 2

const val PDCOT_DATETIME: Int = 3

const val PDCOT_BOOLEAN: Int = 4

const val PDCOT_NUMBER: Int = 5

typealias PROPDESC_DISPLAYTYPE = Int

const val PDDT_STRING: Int = 0

const val PDDT_NUMBER: Int = 1

const val PDDT_BOOLEAN: Int = 2

const val PDDT_DATETIME: Int = 3

const val PDDT_ENUMERATED: Int = 4

typealias PROPDESC_ENUMFILTER = Int

const val PDEF_ALL: Int = 0

const val PDEF_SYSTEM: Int = 1

const val PDEF_NONSYSTEM: Int = 2

const val PDEF_VIEWABLE: Int = 3

const val PDEF_QUERYABLE: Int = 4

const val PDEF_INFULLTEXTQUERY: Int = 5

const val PDEF_COLUMN: Int = 6

typealias PROPDESC_FORMAT_FLAGS = Int

const val PDFF_DEFAULT: Int = 0

const val PDFF_PREFIXNAME: Int = 1

const val PDFF_FILENAME: Int = 2

const val PDFF_ALWAYSKB: Int = 4

const val PDFF_RESERVED_RIGHTTOLEFT: Int = 8

const val PDFF_SHORTTIME: Int = 16

const val PDFF_LONGTIME: Int = 32

const val PDFF_HIDETIME: Int = 64

const val PDFF_SHORTDATE: Int = 128

const val PDFF_LONGDATE: Int = 256

const val PDFF_HIDEDATE: Int = 512

const val PDFF_RELATIVEDATE: Int = 1024

const val PDFF_USEEDITINVITATION: Int = 2048

const val PDFF_READONLY: Int = 4096

const val PDFF_NOAUTOREADINGORDER: Int = 8192

typealias PROPDESC_GROUPING_RANGE = Int

const val PDGR_DISCRETE: Int = 0

const val PDGR_ALPHANUMERIC: Int = 1

const val PDGR_SIZE: Int = 2

const val PDGR_DYNAMIC: Int = 3

const val PDGR_DATE: Int = 4

const val PDGR_PERCENT: Int = 5

const val PDGR_ENUMERATED: Int = 6

typealias PROPDESC_RELATIVEDESCRIPTION_TYPE = Int

const val PDRDT_GENERAL: Int = 0

const val PDRDT_DATE: Int = 1

const val PDRDT_SIZE: Int = 2

const val PDRDT_COUNT: Int = 3

const val PDRDT_REVISION: Int = 4

const val PDRDT_LENGTH: Int = 5

const val PDRDT_DURATION: Int = 6

const val PDRDT_SPEED: Int = 7

const val PDRDT_RATE: Int = 8

const val PDRDT_RATING: Int = 9

const val PDRDT_PRIORITY: Int = 10

typealias PROPDESC_SEARCHINFO_FLAGS = Int

const val PDSIF_DEFAULT: Int = 0

const val PDSIF_ININVERTEDINDEX: Int = 1

const val PDSIF_ISCOLUMN: Int = 2

const val PDSIF_ISCOLUMNSPARSE: Int = 4

const val PDSIF_ALWAYSINCLUDE: Int = 8

const val PDSIF_USEFORTYPEAHEAD: Int = 16

typealias PROPDESC_SORTDESCRIPTION = Int

const val PDSD_GENERAL: Int = 0

const val PDSD_A_Z: Int = 1

const val PDSD_LOWEST_HIGHEST: Int = 2

const val PDSD_SMALLEST_BIGGEST: Int = 3

const val PDSD_OLDEST_NEWEST: Int = 4

typealias PROPDESC_TYPE_FLAGS = UInt

const val PDTF_DEFAULT: UInt = 0x0u

const val PDTF_MULTIPLEVALUES: UInt = 0x1u

const val PDTF_ISINNATE: UInt = 0x2u

const val PDTF_ISGROUP: UInt = 0x4u

const val PDTF_CANGROUPBY: UInt = 0x8u

const val PDTF_CANSTACKBY: UInt = 0x10u

const val PDTF_ISTREEPROPERTY: UInt = 0x20u

const val PDTF_INCLUDEINFULLTEXTQUERY: UInt = 0x40u

const val PDTF_ISVIEWABLE: UInt = 0x80u

const val PDTF_ISQUERYABLE: UInt = 0x100u

const val PDTF_CANBEPURGED: UInt = 0x200u

const val PDTF_SEARCHRAWVALUE: UInt = 0x400u

const val PDTF_DONTCOERCEEMPTYSTRINGS: UInt = 0x800u

const val PDTF_ALWAYSINSUPPLEMENTALSTORE: UInt = 0x1000u

const val PDTF_ISSYSTEMPROPERTY: UInt = 0x80000000u

const val PDTF_MASK_ALL: UInt = 0x80001fffu

typealias PROPDESC_VIEW_FLAGS = Int

const val PDVF_DEFAULT: Int = 0

const val PDVF_CENTERALIGN: Int = 1

const val PDVF_RIGHTALIGN: Int = 2

const val PDVF_BEGINNEWGROUP: Int = 4

const val PDVF_FILLAREA: Int = 8

const val PDVF_SORTDESCENDING: Int = 16

const val PDVF_SHOWONLYIFPRESENT: Int = 32

const val PDVF_SHOWBYDEFAULT: Int = 64

const val PDVF_SHOWINPRIMARYLIST: Int = 128

const val PDVF_SHOWINSECONDARYLIST: Int = 256

const val PDVF_HIDELABEL: Int = 512

const val PDVF_HIDDEN: Int = 2048

const val PDVF_CANWRAP: Int = 4096

const val PDVF_MASK_ALL: Int = 7167

typealias PROPENUMTYPE = Int

const val PET_DISCRETEVALUE: Int = 0

const val PET_RANGEDVALUE: Int = 1

const val PET_DEFAULTVALUE: Int = 2

const val PET_ENDRANGE: Int = 3

typealias PROPERTYUI_FLAGS = Int

const val PUIF_DEFAULT: Int = 0

const val PUIF_RIGHTALIGN: Int = 1

const val PUIF_NOLABELININFOTIP: Int = 2

typealias PROPERTYUI_FORMAT_FLAGS = Int

const val PUIFFDF_DEFAULT: Int = 0

const val PUIFFDF_RIGHTTOLEFT: Int = 1

const val PUIFFDF_SHORTFORMAT: Int = 2

const val PUIFFDF_NOTIME: Int = 4

const val PUIFFDF_FRIENDLYDATE: Int = 8

typealias PROPERTYUI_NAME_FLAGS = Int

const val PUIFNF_DEFAULT: Int = 0

const val PUIFNF_MNEMONIC: Int = 1

class PROPPRG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(658, 1)

    var flPrg: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var flPrgInit: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val achTitle: CPointer<ByteVar> get() = arrayMemberAt(4L)
    val achCmdLine: CPointer<ByteVar> get() = arrayMemberAt(34L)
    val achWorkDir: CPointer<ByteVar> get() = arrayMemberAt(162L)
    var wHotKey: UShort
        get() = memberAt<UShortVar>(226L).value
        set(value) {
            memberAt<UShortVar>(226L).value = value
        }
    val achIconFile: CPointer<ByteVar> get() = arrayMemberAt(228L)
    var wIconIndex: UShort
        get() = memberAt<UShortVar>(308L).value
        set(value) {
            memberAt<UShortVar>(308L).value = value
        }
    var dwEnhModeFlags: UInt
        get() = memberAt<UIntVar>(310L).value
        set(value) {
            memberAt<UIntVar>(310L).value = value
        }
    var dwRealModeFlags: UInt
        get() = memberAt<UIntVar>(314L).value
        set(value) {
            memberAt<UIntVar>(314L).value = value
        }
    val achOtherFile: CPointer<ByteVar> get() = arrayMemberAt(318L)
    val achPIFFile: CPointer<ByteVar> get() = arrayMemberAt(398L)
}

typealias PSC_STATE = Int

const val PSC_NORMAL: Int = 0

const val PSC_NOTINSOURCE: Int = 1

const val PSC_DIRTY: Int = 2

const val PSC_READONLY: Int = 3

val PropertySystem: CValue<GUID> get() = guidOf(0xb8967f85u, 0x58aeu, 0x4f46u, 0x9fb25d7904798f4buL)

typealias SERIALIZEDPROPSTORAGE = Long

typealias SYNC_ENGINE_STATE_FLAGS = Int

const val SESF_NONE: Int = 0

const val SESF_SERVICE_QUOTA_NEARING_LIMIT: Int = 1

const val SESF_SERVICE_QUOTA_EXCEEDED_LIMIT: Int = 2

const val SESF_AUTHENTICATION_ERROR: Int = 4

const val SESF_PAUSED_DUE_TO_METERED_NETWORK: Int = 8

const val SESF_PAUSED_DUE_TO_DISK_SPACE_FULL: Int = 16

const val SESF_PAUSED_DUE_TO_CLIENT_POLICY: Int = 32

const val SESF_PAUSED_DUE_TO_SERVICE_POLICY: Int = 64

const val SESF_SERVICE_UNAVAILABLE: Int = 128

const val SESF_PAUSED_DUE_TO_USER_REQUEST: Int = 256

const val SESF_ALL_FLAGS: Int = 511

typealias SYNC_TRANSFER_STATUS = Int

const val STS_NONE: Int = 0

const val STS_NEEDSUPLOAD: Int = 1

const val STS_NEEDSDOWNLOAD: Int = 2

const val STS_TRANSFERRING: Int = 4

const val STS_PAUSED: Int = 8

const val STS_HASERROR: Int = 16

const val STS_FETCHING_METADATA: Int = 32

const val STS_USER_REQUESTED_REFRESH: Int = 64

const val STS_HASWARNING: Int = 128

const val STS_EXCLUDED: Int = 256

const val STS_INCOMPLETE: Int = 512

const val STS_PLACEHOLDER_IFEMPTY: Int = 1024

typealias _PERSIST_SPROPSTORE_FLAGS = Int

const val FPSPS_DEFAULT: Int = 0

const val FPSPS_READONLY: Int = 1

const val FPSPS_TREAT_NEW_VALUES_AS_DIRTY: Int = 2

