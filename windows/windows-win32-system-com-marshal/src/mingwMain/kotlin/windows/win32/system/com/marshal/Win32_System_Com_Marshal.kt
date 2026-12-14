@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.com.marshal

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(113)

fun BSTR_UserSize(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 0, "OLEAUT32.dll", "BSTR_UserSize").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun BSTR_UserSize(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { BSTR_UserSize(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun BSTR_UserMarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 1, "OLEAUT32.dll", "BSTR_UserMarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun BSTR_UserMarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { BSTR_UserMarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun BSTR_UserUnmarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 2, "OLEAUT32.dll", "BSTR_UserUnmarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun BSTR_UserUnmarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { BSTR_UserUnmarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun BSTR_UserFree(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 3, "OLEAUT32.dll", "BSTR_UserFree").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun BSTR_UserFree(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { BSTR_UserFree(param0?.getPointer(this), param1?.getPointer(this)) }

fun HWND_UserSize(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 4, "OLE32.dll", "HWND_UserSize").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun HWND_UserSize(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { HWND_UserSize(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun HWND_UserMarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 5, "OLE32.dll", "HWND_UserMarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HWND_UserMarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HWND_UserMarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HWND_UserUnmarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 6, "OLE32.dll", "HWND_UserUnmarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HWND_UserUnmarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HWND_UserUnmarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HWND_UserFree(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 7, "OLE32.dll", "HWND_UserFree").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun HWND_UserFree(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { HWND_UserFree(param0?.getPointer(this), param1?.getPointer(this)) }

fun BSTR_UserSize64(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 8, "OLEAUT32.dll", "BSTR_UserSize64").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun BSTR_UserSize64(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { BSTR_UserSize64(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun BSTR_UserMarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 9, "OLEAUT32.dll", "BSTR_UserMarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun BSTR_UserMarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { BSTR_UserMarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun BSTR_UserUnmarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 10, "OLEAUT32.dll", "BSTR_UserUnmarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun BSTR_UserUnmarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { BSTR_UserUnmarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun BSTR_UserFree64(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 11, "OLEAUT32.dll", "BSTR_UserFree64").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun BSTR_UserFree64(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { BSTR_UserFree64(param0?.getPointer(this), param1?.getPointer(this)) }

fun HWND_UserSize64(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 12, "OLE32.dll", "HWND_UserSize64").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun HWND_UserSize64(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { HWND_UserSize64(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun HWND_UserMarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 13, "OLE32.dll", "HWND_UserMarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HWND_UserMarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HWND_UserMarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HWND_UserUnmarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 14, "OLE32.dll", "HWND_UserUnmarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HWND_UserUnmarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HWND_UserUnmarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HWND_UserFree64(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 15, "OLE32.dll", "HWND_UserFree64").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun HWND_UserFree64(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { HWND_UserFree64(param0?.getPointer(this), param1?.getPointer(this)) }

fun CLIPFORMAT_UserSize(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 16, "OLE32.dll", "CLIPFORMAT_UserSize").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun CLIPFORMAT_UserSize(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { CLIPFORMAT_UserSize(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun CLIPFORMAT_UserMarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 17, "OLE32.dll", "CLIPFORMAT_UserMarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun CLIPFORMAT_UserMarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { CLIPFORMAT_UserMarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun CLIPFORMAT_UserUnmarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 18, "OLE32.dll", "CLIPFORMAT_UserUnmarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun CLIPFORMAT_UserUnmarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { CLIPFORMAT_UserUnmarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun CLIPFORMAT_UserFree(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 19, "OLE32.dll", "CLIPFORMAT_UserFree").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun CLIPFORMAT_UserFree(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { CLIPFORMAT_UserFree(param0?.getPointer(this), param1?.getPointer(this)) }

fun HBITMAP_UserSize(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 20, "OLE32.dll", "HBITMAP_UserSize").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun HBITMAP_UserSize(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { HBITMAP_UserSize(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun HBITMAP_UserMarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 21, "OLE32.dll", "HBITMAP_UserMarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HBITMAP_UserMarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HBITMAP_UserMarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HBITMAP_UserUnmarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 22, "OLE32.dll", "HBITMAP_UserUnmarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HBITMAP_UserUnmarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HBITMAP_UserUnmarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HBITMAP_UserFree(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 23, "OLE32.dll", "HBITMAP_UserFree").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun HBITMAP_UserFree(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { HBITMAP_UserFree(param0?.getPointer(this), param1?.getPointer(this)) }

fun HDC_UserSize(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 24, "OLE32.dll", "HDC_UserSize").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun HDC_UserSize(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { HDC_UserSize(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun HDC_UserMarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 25, "OLE32.dll", "HDC_UserMarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HDC_UserMarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HDC_UserMarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HDC_UserUnmarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 26, "OLE32.dll", "HDC_UserUnmarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HDC_UserUnmarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HDC_UserUnmarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HDC_UserFree(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 27, "OLE32.dll", "HDC_UserFree").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun HDC_UserFree(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { HDC_UserFree(param0?.getPointer(this), param1?.getPointer(this)) }

fun HICON_UserSize(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 28, "OLE32.dll", "HICON_UserSize").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun HICON_UserSize(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { HICON_UserSize(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun HICON_UserMarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 29, "OLE32.dll", "HICON_UserMarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HICON_UserMarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HICON_UserMarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HICON_UserUnmarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 30, "OLE32.dll", "HICON_UserUnmarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HICON_UserUnmarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HICON_UserUnmarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HICON_UserFree(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 31, "OLE32.dll", "HICON_UserFree").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun HICON_UserFree(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { HICON_UserFree(param0?.getPointer(this), param1?.getPointer(this)) }

fun SNB_UserSize(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 32, "ole32.dll", "SNB_UserSize").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun SNB_UserSize(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { SNB_UserSize(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun SNB_UserMarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 33, "ole32.dll", "SNB_UserMarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun SNB_UserMarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { SNB_UserMarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun SNB_UserUnmarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 34, "ole32.dll", "SNB_UserUnmarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun SNB_UserUnmarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { SNB_UserUnmarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun SNB_UserFree(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 35, "ole32.dll", "SNB_UserFree").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun SNB_UserFree(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { SNB_UserFree(param0?.getPointer(this), param1?.getPointer(this)) }

fun STGMEDIUM_UserSize(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 36, "OLE32.dll", "STGMEDIUM_UserSize").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun STGMEDIUM_UserSize(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { STGMEDIUM_UserSize(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun STGMEDIUM_UserMarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 37, "OLE32.dll", "STGMEDIUM_UserMarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun STGMEDIUM_UserMarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { STGMEDIUM_UserMarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun STGMEDIUM_UserUnmarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 38, "OLE32.dll", "STGMEDIUM_UserUnmarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun STGMEDIUM_UserUnmarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { STGMEDIUM_UserUnmarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun STGMEDIUM_UserFree(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 39, "OLE32.dll", "STGMEDIUM_UserFree").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun STGMEDIUM_UserFree(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { STGMEDIUM_UserFree(param0?.getPointer(this), param1?.getPointer(this)) }

fun CLIPFORMAT_UserSize64(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 40, "OLE32.dll", "CLIPFORMAT_UserSize64").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun CLIPFORMAT_UserSize64(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { CLIPFORMAT_UserSize64(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun CLIPFORMAT_UserMarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 41, "OLE32.dll", "CLIPFORMAT_UserMarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun CLIPFORMAT_UserMarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { CLIPFORMAT_UserMarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun CLIPFORMAT_UserUnmarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 42, "OLE32.dll", "CLIPFORMAT_UserUnmarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun CLIPFORMAT_UserUnmarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { CLIPFORMAT_UserUnmarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun CLIPFORMAT_UserFree64(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 43, "OLE32.dll", "CLIPFORMAT_UserFree64").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun CLIPFORMAT_UserFree64(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { CLIPFORMAT_UserFree64(param0?.getPointer(this), param1?.getPointer(this)) }

fun HBITMAP_UserSize64(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 44, "OLE32.dll", "HBITMAP_UserSize64").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun HBITMAP_UserSize64(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { HBITMAP_UserSize64(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun HBITMAP_UserMarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 45, "OLE32.dll", "HBITMAP_UserMarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HBITMAP_UserMarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HBITMAP_UserMarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HBITMAP_UserUnmarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 46, "OLE32.dll", "HBITMAP_UserUnmarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HBITMAP_UserUnmarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HBITMAP_UserUnmarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HBITMAP_UserFree64(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 47, "OLE32.dll", "HBITMAP_UserFree64").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun HBITMAP_UserFree64(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { HBITMAP_UserFree64(param0?.getPointer(this), param1?.getPointer(this)) }

fun HDC_UserSize64(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 48, "OLE32.dll", "HDC_UserSize64").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun HDC_UserSize64(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { HDC_UserSize64(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun HDC_UserMarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 49, "OLE32.dll", "HDC_UserMarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HDC_UserMarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HDC_UserMarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HDC_UserUnmarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 50, "OLE32.dll", "HDC_UserUnmarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HDC_UserUnmarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HDC_UserUnmarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HDC_UserFree64(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 51, "OLE32.dll", "HDC_UserFree64").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun HDC_UserFree64(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { HDC_UserFree64(param0?.getPointer(this), param1?.getPointer(this)) }

fun HICON_UserSize64(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 52, "OLE32.dll", "HICON_UserSize64").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun HICON_UserSize64(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { HICON_UserSize64(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun HICON_UserMarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 53, "OLE32.dll", "HICON_UserMarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HICON_UserMarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HICON_UserMarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HICON_UserUnmarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 54, "OLE32.dll", "HICON_UserUnmarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HICON_UserUnmarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HICON_UserUnmarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HICON_UserFree64(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 55, "OLE32.dll", "HICON_UserFree64").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun HICON_UserFree64(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { HICON_UserFree64(param0?.getPointer(this), param1?.getPointer(this)) }

fun SNB_UserSize64(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 56, "ole32.dll", "SNB_UserSize64").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun SNB_UserSize64(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { SNB_UserSize64(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun SNB_UserMarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 57, "ole32.dll", "SNB_UserMarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun SNB_UserMarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { SNB_UserMarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun SNB_UserUnmarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 58, "ole32.dll", "SNB_UserUnmarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun SNB_UserUnmarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { SNB_UserUnmarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun SNB_UserFree64(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 59, "ole32.dll", "SNB_UserFree64").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun SNB_UserFree64(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { SNB_UserFree64(param0?.getPointer(this), param1?.getPointer(this)) }

fun STGMEDIUM_UserSize64(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 60, "OLE32.dll", "STGMEDIUM_UserSize64").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun STGMEDIUM_UserSize64(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { STGMEDIUM_UserSize64(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun STGMEDIUM_UserMarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 61, "OLE32.dll", "STGMEDIUM_UserMarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun STGMEDIUM_UserMarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { STGMEDIUM_UserMarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun STGMEDIUM_UserUnmarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 62, "OLE32.dll", "STGMEDIUM_UserUnmarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun STGMEDIUM_UserUnmarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { STGMEDIUM_UserUnmarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun STGMEDIUM_UserFree64(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 63, "OLE32.dll", "STGMEDIUM_UserFree64").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun STGMEDIUM_UserFree64(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { STGMEDIUM_UserFree64(param0?.getPointer(this), param1?.getPointer(this)) }

fun CoGetMarshalSizeMax(pulSize: CPointer<*>?, riid: CPointer<*>?, pUnk: CPointer<*>?, dwDestContext: UInt, pvDestContext: CPointer<*>?, mshlflags: UInt): Int = proc(procs, 64, "OLE32.dll", "CoGetMarshalSizeMax").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(pulSize), address(riid), address(pUnk), dwDestContext.toInt(), address(pvDestContext), mshlflags.toInt())

fun CoGetMarshalSizeMax(pulSize: CValuesRef<*>?, riid: CValuesRef<*>?, pUnk: CValuesRef<*>?, dwDestContext: UInt, pvDestContext: CValuesRef<*>?, mshlflags: UInt): Int = memScoped { CoGetMarshalSizeMax(pulSize?.getPointer(this), riid?.getPointer(this), pUnk?.getPointer(this), dwDestContext, pvDestContext?.getPointer(this), mshlflags) }

fun CoMarshalInterface(pStm: CPointer<*>?, riid: CPointer<*>?, pUnk: CPointer<*>?, dwDestContext: UInt, pvDestContext: CPointer<*>?, mshlflags: UInt): Int = proc(procs, 65, "OLE32.dll", "CoMarshalInterface").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(pStm), address(riid), address(pUnk), dwDestContext.toInt(), address(pvDestContext), mshlflags.toInt())

fun CoMarshalInterface(pStm: CValuesRef<*>?, riid: CValuesRef<*>?, pUnk: CValuesRef<*>?, dwDestContext: UInt, pvDestContext: CValuesRef<*>?, mshlflags: UInt): Int = memScoped { CoMarshalInterface(pStm?.getPointer(this), riid?.getPointer(this), pUnk?.getPointer(this), dwDestContext, pvDestContext?.getPointer(this), mshlflags) }

fun CoUnmarshalInterface(pStm: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 66, "OLE32.dll", "CoUnmarshalInterface").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pStm), address(riid), address(ppv))

fun CoUnmarshalInterface(pStm: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CoUnmarshalInterface(pStm?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

fun CoMarshalHresult(pstm: CPointer<*>?, hresult: Int): Int = proc(procs, 67, "OLE32.dll", "CoMarshalHresult").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pstm), hresult)

fun CoMarshalHresult(pstm: CValuesRef<*>?, hresult: Int): Int = memScoped { CoMarshalHresult(pstm?.getPointer(this), hresult) }

fun CoUnmarshalHresult(pstm: CPointer<*>?, phresult: CPointer<*>?): Int = proc(procs, 68, "OLE32.dll", "CoUnmarshalHresult").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pstm), address(phresult))

fun CoUnmarshalHresult(pstm: CValuesRef<*>?, phresult: CValuesRef<*>?): Int = memScoped { CoUnmarshalHresult(pstm?.getPointer(this), phresult?.getPointer(this)) }

fun CoReleaseMarshalData(pStm: CPointer<*>?): Int = proc(procs, 69, "OLE32.dll", "CoReleaseMarshalData").toCPointer<CFunction<(Long) -> Int>>()!!(address(pStm))

fun CoReleaseMarshalData(pStm: CValuesRef<*>?): Int = memScoped { CoReleaseMarshalData(pStm?.getPointer(this)) }

fun CoGetStandardMarshal(riid: CPointer<*>?, pUnk: CPointer<*>?, dwDestContext: UInt, pvDestContext: CPointer<*>?, mshlflags: UInt, ppMarshal: CPointer<*>?): Int = proc(procs, 70, "OLE32.dll", "CoGetStandardMarshal").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(riid), address(pUnk), dwDestContext.toInt(), address(pvDestContext), mshlflags.toInt(), address(ppMarshal))

fun CoGetStandardMarshal(riid: CValuesRef<*>?, pUnk: CValuesRef<*>?, dwDestContext: UInt, pvDestContext: CValuesRef<*>?, mshlflags: UInt, ppMarshal: CValuesRef<*>?): Int = memScoped { CoGetStandardMarshal(riid?.getPointer(this), pUnk?.getPointer(this), dwDestContext, pvDestContext?.getPointer(this), mshlflags, ppMarshal?.getPointer(this)) }

fun CoGetStdMarshalEx(pUnkOuter: CPointer<*>?, smexflags: UInt, ppUnkInner: CPointer<*>?): Int = proc(procs, 71, "OLE32.dll", "CoGetStdMarshalEx").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pUnkOuter), smexflags.toInt(), address(ppUnkInner))

fun CoGetStdMarshalEx(pUnkOuter: CValuesRef<*>?, smexflags: UInt, ppUnkInner: CValuesRef<*>?): Int = memScoped { CoGetStdMarshalEx(pUnkOuter?.getPointer(this), smexflags, ppUnkInner?.getPointer(this)) }

fun CoMarshalInterThreadInterfaceInStream(riid: CPointer<*>?, pUnk: CPointer<*>?, ppStm: CPointer<*>?): Int = proc(procs, 72, "OLE32.dll", "CoMarshalInterThreadInterfaceInStream").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(riid), address(pUnk), address(ppStm))

fun CoMarshalInterThreadInterfaceInStream(riid: CValuesRef<*>?, pUnk: CValuesRef<*>?, ppStm: CValuesRef<*>?): Int = memScoped { CoMarshalInterThreadInterfaceInStream(riid?.getPointer(this), pUnk?.getPointer(this), ppStm?.getPointer(this)) }

fun LPSAFEARRAY_UserSize(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 73, "OLEAUT32.dll", "LPSAFEARRAY_UserSize").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun LPSAFEARRAY_UserSize(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { LPSAFEARRAY_UserSize(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun LPSAFEARRAY_UserMarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 74, "OLEAUT32.dll", "LPSAFEARRAY_UserMarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun LPSAFEARRAY_UserMarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { LPSAFEARRAY_UserMarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun LPSAFEARRAY_UserUnmarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 75, "OLEAUT32.dll", "LPSAFEARRAY_UserUnmarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun LPSAFEARRAY_UserUnmarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { LPSAFEARRAY_UserUnmarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun LPSAFEARRAY_UserFree(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 76, "OLEAUT32.dll", "LPSAFEARRAY_UserFree").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun LPSAFEARRAY_UserFree(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { LPSAFEARRAY_UserFree(param0?.getPointer(this), param1?.getPointer(this)) }

fun LPSAFEARRAY_UserSize64(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 77, "OLEAUT32.dll", "LPSAFEARRAY_UserSize64").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun LPSAFEARRAY_UserSize64(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { LPSAFEARRAY_UserSize64(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun LPSAFEARRAY_UserMarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 78, "OLEAUT32.dll", "LPSAFEARRAY_UserMarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun LPSAFEARRAY_UserMarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { LPSAFEARRAY_UserMarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun LPSAFEARRAY_UserUnmarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 79, "OLEAUT32.dll", "LPSAFEARRAY_UserUnmarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun LPSAFEARRAY_UserUnmarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { LPSAFEARRAY_UserUnmarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun LPSAFEARRAY_UserFree64(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 80, "OLEAUT32.dll", "LPSAFEARRAY_UserFree64").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun LPSAFEARRAY_UserFree64(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { LPSAFEARRAY_UserFree64(param0?.getPointer(this), param1?.getPointer(this)) }

fun HACCEL_UserSize(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 81, "OLE32.dll", "HACCEL_UserSize").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun HACCEL_UserSize(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { HACCEL_UserSize(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun HACCEL_UserMarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 82, "OLE32.dll", "HACCEL_UserMarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HACCEL_UserMarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HACCEL_UserMarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HACCEL_UserUnmarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 83, "OLE32.dll", "HACCEL_UserUnmarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HACCEL_UserUnmarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HACCEL_UserUnmarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HACCEL_UserFree(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 84, "OLE32.dll", "HACCEL_UserFree").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun HACCEL_UserFree(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { HACCEL_UserFree(param0?.getPointer(this), param1?.getPointer(this)) }

fun HGLOBAL_UserSize(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 85, "OLE32.dll", "HGLOBAL_UserSize").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun HGLOBAL_UserSize(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { HGLOBAL_UserSize(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun HGLOBAL_UserMarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 86, "OLE32.dll", "HGLOBAL_UserMarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HGLOBAL_UserMarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HGLOBAL_UserMarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HGLOBAL_UserUnmarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 87, "OLE32.dll", "HGLOBAL_UserUnmarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HGLOBAL_UserUnmarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HGLOBAL_UserUnmarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HGLOBAL_UserFree(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 88, "OLE32.dll", "HGLOBAL_UserFree").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun HGLOBAL_UserFree(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { HGLOBAL_UserFree(param0?.getPointer(this), param1?.getPointer(this)) }

fun HMENU_UserSize(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 89, "OLE32.dll", "HMENU_UserSize").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun HMENU_UserSize(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { HMENU_UserSize(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun HMENU_UserMarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 90, "OLE32.dll", "HMENU_UserMarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HMENU_UserMarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HMENU_UserMarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HMENU_UserUnmarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 91, "OLE32.dll", "HMENU_UserUnmarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HMENU_UserUnmarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HMENU_UserUnmarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HMENU_UserFree(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 92, "OLE32.dll", "HMENU_UserFree").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun HMENU_UserFree(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { HMENU_UserFree(param0?.getPointer(this), param1?.getPointer(this)) }

fun HACCEL_UserSize64(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 93, "OLE32.dll", "HACCEL_UserSize64").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun HACCEL_UserSize64(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { HACCEL_UserSize64(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun HACCEL_UserMarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 94, "OLE32.dll", "HACCEL_UserMarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HACCEL_UserMarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HACCEL_UserMarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HACCEL_UserUnmarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 95, "OLE32.dll", "HACCEL_UserUnmarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HACCEL_UserUnmarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HACCEL_UserUnmarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HACCEL_UserFree64(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 96, "OLE32.dll", "HACCEL_UserFree64").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun HACCEL_UserFree64(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { HACCEL_UserFree64(param0?.getPointer(this), param1?.getPointer(this)) }

fun HGLOBAL_UserSize64(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 97, "OLE32.dll", "HGLOBAL_UserSize64").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun HGLOBAL_UserSize64(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { HGLOBAL_UserSize64(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun HGLOBAL_UserMarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 98, "OLE32.dll", "HGLOBAL_UserMarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HGLOBAL_UserMarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HGLOBAL_UserMarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HGLOBAL_UserUnmarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 99, "OLE32.dll", "HGLOBAL_UserUnmarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HGLOBAL_UserUnmarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HGLOBAL_UserUnmarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HGLOBAL_UserFree64(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 100, "OLE32.dll", "HGLOBAL_UserFree64").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun HGLOBAL_UserFree64(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { HGLOBAL_UserFree64(param0?.getPointer(this), param1?.getPointer(this)) }

fun HMENU_UserSize64(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 101, "OLE32.dll", "HMENU_UserSize64").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun HMENU_UserSize64(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { HMENU_UserSize64(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun HMENU_UserMarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 102, "OLE32.dll", "HMENU_UserMarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HMENU_UserMarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HMENU_UserMarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HMENU_UserUnmarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 103, "OLE32.dll", "HMENU_UserUnmarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HMENU_UserUnmarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HMENU_UserUnmarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HMENU_UserFree64(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 104, "OLE32.dll", "HMENU_UserFree64").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun HMENU_UserFree64(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { HMENU_UserFree64(param0?.getPointer(this), param1?.getPointer(this)) }

fun HPALETTE_UserSize(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 105, "OLE32.dll", "HPALETTE_UserSize").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun HPALETTE_UserSize(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { HPALETTE_UserSize(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun HPALETTE_UserMarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 106, "OLE32.dll", "HPALETTE_UserMarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HPALETTE_UserMarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HPALETTE_UserMarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HPALETTE_UserUnmarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 107, "OLE32.dll", "HPALETTE_UserUnmarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HPALETTE_UserUnmarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HPALETTE_UserUnmarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HPALETTE_UserFree(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 108, "OLE32.dll", "HPALETTE_UserFree").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun HPALETTE_UserFree(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { HPALETTE_UserFree(param0?.getPointer(this), param1?.getPointer(this)) }

fun HPALETTE_UserSize64(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 109, "OLE32.dll", "HPALETTE_UserSize64").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun HPALETTE_UserSize64(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { HPALETTE_UserSize64(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun HPALETTE_UserMarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 110, "OLE32.dll", "HPALETTE_UserMarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HPALETTE_UserMarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HPALETTE_UserMarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HPALETTE_UserUnmarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 111, "OLE32.dll", "HPALETTE_UserUnmarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HPALETTE_UserUnmarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HPALETTE_UserUnmarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HPALETTE_UserFree64(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 112, "OLE32.dll", "HPALETTE_UserFree64").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun HPALETTE_UserFree64(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { HPALETTE_UserFree64(param0?.getPointer(this), param1?.getPointer(this)) }

private fun abiIMarshal_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), a4.toInt(), address(a5))

private fun abiIMarshal_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), a4.toInt(), address(a5))

private fun abiIMarshal_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4), a5.toInt())

private fun abiIMarshal_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMarshal_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMarshal_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IMarshal(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetUnmarshalClass(riid: CPointer<*>?, pv: CPointer<*>?, dwDestContext: UInt, pvDestContext: CPointer<*>?, mshlflags: UInt, pCid: CPointer<*>?): Int = checkHresult(abiIMarshal_3(ptr, riid, pv, dwDestContext, pvDestContext, mshlflags, pCid))
    fun GetUnmarshalClass(riid: CValuesRef<*>?, pv: CValuesRef<*>?, dwDestContext: UInt, pvDestContext: CValuesRef<*>?, mshlflags: UInt, pCid: CValuesRef<*>?): Int = memScoped { GetUnmarshalClass(riid?.getPointer(this), pv?.getPointer(this), dwDestContext, pvDestContext?.getPointer(this), mshlflags, pCid?.getPointer(this)) }
    fun GetMarshalSizeMax(riid: CPointer<*>?, pv: CPointer<*>?, dwDestContext: UInt, pvDestContext: CPointer<*>?, mshlflags: UInt, pSize: CPointer<*>?): Int = checkHresult(abiIMarshal_4(ptr, riid, pv, dwDestContext, pvDestContext, mshlflags, pSize))
    fun GetMarshalSizeMax(riid: CValuesRef<*>?, pv: CValuesRef<*>?, dwDestContext: UInt, pvDestContext: CValuesRef<*>?, mshlflags: UInt, pSize: CValuesRef<*>?): Int = memScoped { GetMarshalSizeMax(riid?.getPointer(this), pv?.getPointer(this), dwDestContext, pvDestContext?.getPointer(this), mshlflags, pSize?.getPointer(this)) }
    fun MarshalInterface(pStm: CPointer<*>?, riid: CPointer<*>?, pv: CPointer<*>?, dwDestContext: UInt, pvDestContext: CPointer<*>?, mshlflags: UInt): Int = checkHresult(abiIMarshal_5(ptr, pStm, riid, pv, dwDestContext, pvDestContext, mshlflags))
    fun MarshalInterface(pStm: CValuesRef<*>?, riid: CValuesRef<*>?, pv: CValuesRef<*>?, dwDestContext: UInt, pvDestContext: CValuesRef<*>?, mshlflags: UInt): Int = memScoped { MarshalInterface(pStm?.getPointer(this), riid?.getPointer(this), pv?.getPointer(this), dwDestContext, pvDestContext?.getPointer(this), mshlflags) }
    fun UnmarshalInterface(pStm: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIMarshal_6(ptr, pStm, riid, ppv))
    fun UnmarshalInterface(pStm: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { UnmarshalInterface(pStm?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }
    fun ReleaseMarshalData(pStm: CPointer<*>?): Int = checkHresult(abiIMarshal_7(ptr, pStm))
    fun ReleaseMarshalData(pStm: CValuesRef<*>?): Int = memScoped { ReleaseMarshalData(pStm?.getPointer(this)) }
    fun DisconnectObject(dwReserved: UInt): Int = checkHresult(abiIMarshal_8(ptr, dwReserved))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IMarshalImpl {
    fun GetUnmarshalClass(riid: COpaquePointer?, pv: COpaquePointer?, dwDestContext: UInt, pvDestContext: COpaquePointer?, mshlflags: UInt, pCid: COpaquePointer?): Int
    fun GetMarshalSizeMax(riid: COpaquePointer?, pv: COpaquePointer?, dwDestContext: UInt, pvDestContext: COpaquePointer?, mshlflags: UInt, pSize: COpaquePointer?): Int
    fun MarshalInterface(pStm: COpaquePointer?, riid: COpaquePointer?, pv: COpaquePointer?, dwDestContext: UInt, pvDestContext: COpaquePointer?, mshlflags: UInt): Int
    fun UnmarshalInterface(pStm: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun ReleaseMarshalData(pStm: COpaquePointer?): Int
    fun DisconnectObject(dwReserved: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IMarshalImpl).GetUnmarshalClass(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IMarshalImpl).GetMarshalSizeMax(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as IMarshalImpl).MarshalInterface(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMarshalImpl).UnmarshalInterface(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMarshalImpl).ReleaseMarshalData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IMarshalImpl).DisconnectObject(a0) } },
            ))
        }
    }
}

open class IMarshal2(ptr: COpaquePointer) : IMarshal(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1cfu, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IMarshal2Impl : IMarshalImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1cfu, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1cfu, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x3u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IMarshal2Impl).GetUnmarshalClass(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IMarshal2Impl).GetMarshalSizeMax(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as IMarshal2Impl).MarshalInterface(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMarshal2Impl).UnmarshalInterface(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMarshal2Impl).ReleaseMarshalData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IMarshal2Impl).DisconnectObject(a0) } },
            ))
        }
    }
}

private fun abiIMarshalingStream_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IMarshalingStream(ptr: COpaquePointer) : windows.win32.system.com.IStream(ptr) {
    fun GetMarshalingContextAttribute(attribute: Int, pAttributeValue: CPointer<*>?): Int = checkHresult(abiIMarshalingStream_14(ptr, attribute, pAttributeValue))
    fun GetMarshalingContextAttribute(attribute: Int, pAttributeValue: CValuesRef<*>?): Int = memScoped { GetMarshalingContextAttribute(attribute, pAttributeValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8f2f5e6u, 0x6102u, 0x4863u, 0x9f26389a4676efdeuL)
    }
}

interface IMarshalingStreamImpl : windows.win32.system.com.IStreamImpl {
    fun GetMarshalingContextAttribute(attribute: Int, pAttributeValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8f2f5e6u, 0x6102u, 0x4863u, 0x9f26389a4676efdeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd8f2f5e6u, 0x6102u, 0x4863u, 0x9f26389a4676efdeuL), guidOf(0xcu, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0xc733a30u, 0x2a1cu, 0x11ceu, 0xade500aa0044773duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMarshalingStreamImpl).Read(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMarshalingStreamImpl).Write(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMarshalingStreamImpl).Seek(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IMarshalingStreamImpl).SetSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMarshalingStreamImpl).CopyTo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IMarshalingStreamImpl).Commit(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMarshalingStreamImpl).Revert() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as IMarshalingStreamImpl).LockRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as IMarshalingStreamImpl).UnlockRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMarshalingStreamImpl).Stat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMarshalingStreamImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IMarshalingStreamImpl).GetMarshalingContextAttribute(a0, a1) } },
            ))
        }
    }
}

typealias STDMSHLFLAGS = Int

const val SMEXF_SERVER: Int = 1

const val SMEXF_HANDLER: Int = 2

