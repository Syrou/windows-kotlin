@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.shell.common

import kotlinx.cinterop.*
import windows.runtime.*

const val PERCEIVEDFLAG_UNDEFINED: UInt = 0x0u

const val PERCEIVEDFLAG_SOFTCODED: UInt = 0x1u

const val PERCEIVEDFLAG_HARDCODED: UInt = 0x2u

const val PERCEIVEDFLAG_NATIVESUPPORT: UInt = 0x4u

const val PERCEIVEDFLAG_GDIPLUS: UInt = 0x10u

const val PERCEIVEDFLAG_WMSDK: UInt = 0x20u

const val PERCEIVEDFLAG_ZIPFOLDER: UInt = 0x40u

class COMDLG_FILTERSPEC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszSpec: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias DEVICE_SCALE_FACTOR = Int

const val DEVICE_SCALE_FACTOR_INVALID: Int = 0

const val SCALE_100_PERCENT: Int = 100

const val SCALE_120_PERCENT: Int = 120

const val SCALE_125_PERCENT: Int = 125

const val SCALE_140_PERCENT: Int = 140

const val SCALE_150_PERCENT: Int = 150

const val SCALE_160_PERCENT: Int = 160

const val SCALE_175_PERCENT: Int = 175

const val SCALE_180_PERCENT: Int = 180

const val SCALE_200_PERCENT: Int = 200

const val SCALE_225_PERCENT: Int = 225

const val SCALE_250_PERCENT: Int = 250

const val SCALE_300_PERCENT: Int = 300

const val SCALE_350_PERCENT: Int = 350

const val SCALE_400_PERCENT: Int = 400

const val SCALE_450_PERCENT: Int = 450

const val SCALE_500_PERCENT: Int = 500

private fun abiIObjectArray_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIObjectArray_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IObjectArray(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(pcObjects: CPointer<*>?): Int = checkHresult(abiIObjectArray_3(ptr, pcObjects))
    fun GetCount(pcObjects: CValuesRef<*>?): Int = memScoped { GetCount(pcObjects?.getPointer(this)) }
    fun GetAt(uiIndex: UInt, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIObjectArray_4(ptr, uiIndex, riid, ppv))
    fun GetAt(uiIndex: UInt, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetAt(uiIndex, riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92ca9dcdu, 0x5622u, 0x4bbau, 0xa8055e9f541bd8c9uL)
    }
}

interface IObjectArrayImpl {
    fun GetCount(pcObjects: COpaquePointer?): Int
    fun GetAt(uiIndex: UInt, riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92ca9dcdu, 0x5622u, 0x4bbau, 0xa8055e9f541bd8c9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x92ca9dcdu, 0x5622u, 0x4bbau, 0xa8055e9f541bd8c9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IObjectArrayImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IObjectArrayImpl).GetAt(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIObjectCollection_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIObjectCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIObjectCollection_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIObjectCollection_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IObjectCollection(ptr: COpaquePointer) : IObjectArray(ptr) {
    fun AddObject(punk: CPointer<*>?): Int = checkHresult(abiIObjectCollection_5(ptr, punk))
    fun AddObject(punk: CValuesRef<*>?): Int = memScoped { AddObject(punk?.getPointer(this)) }
    fun AddFromArray(poaSource: CPointer<*>?): Int = checkHresult(abiIObjectCollection_6(ptr, poaSource))
    fun AddFromArray(poaSource: CValuesRef<*>?): Int = memScoped { AddFromArray(poaSource?.getPointer(this)) }
    fun RemoveObjectAt(uiIndex: UInt): Int = checkHresult(abiIObjectCollection_7(ptr, uiIndex))
    fun Clear(): Int = checkHresult(abiIObjectCollection_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5632b1a4u, 0xe38au, 0x400au, 0x928ad4cd63230295uL)
    }
}

interface IObjectCollectionImpl : IObjectArrayImpl {
    fun AddObject(punk: COpaquePointer?): Int
    fun AddFromArray(poaSource: COpaquePointer?): Int
    fun RemoveObjectAt(uiIndex: UInt): Int
    fun Clear(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5632b1a4u, 0xe38au, 0x400au, 0x928ad4cd63230295uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5632b1a4u, 0xe38au, 0x400au, 0x928ad4cd63230295uL), guidOf(0x92ca9dcdu, 0x5622u, 0x4bbau, 0xa8055e9f541bd8c9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IObjectCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IObjectCollectionImpl).GetAt(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IObjectCollectionImpl).AddObject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IObjectCollectionImpl).AddFromArray(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IObjectCollectionImpl).RemoveObjectAt(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IObjectCollectionImpl).Clear() } },
            ))
        }
    }
}

class ITEMIDLIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3, 1)

    val mkid: SHITEMID get() = memberAt(0L)
}

typealias PERCEIVED = Int

const val PERCEIVED_TYPE_FIRST: Int = -3

const val PERCEIVED_TYPE_CUSTOM: Int = -3

const val PERCEIVED_TYPE_UNSPECIFIED: Int = -2

const val PERCEIVED_TYPE_FOLDER: Int = -1

const val PERCEIVED_TYPE_UNKNOWN: Int = 0

const val PERCEIVED_TYPE_TEXT: Int = 1

const val PERCEIVED_TYPE_IMAGE: Int = 2

const val PERCEIVED_TYPE_AUDIO: Int = 3

const val PERCEIVED_TYPE_VIDEO: Int = 4

const val PERCEIVED_TYPE_COMPRESSED: Int = 5

const val PERCEIVED_TYPE_DOCUMENT: Int = 6

const val PERCEIVED_TYPE_SYSTEM: Int = 7

const val PERCEIVED_TYPE_APPLICATION: Int = 8

const val PERCEIVED_TYPE_GAMEMEDIA: Int = 9

const val PERCEIVED_TYPE_CONTACTS: Int = 10

const val PERCEIVED_TYPE_LAST: Int = 10

typealias SHCOLSTATE = Int

const val SHCOLSTATE_DEFAULT: Int = 0

const val SHCOLSTATE_TYPE_STR: Int = 1

const val SHCOLSTATE_TYPE_INT: Int = 2

const val SHCOLSTATE_TYPE_DATE: Int = 3

const val SHCOLSTATE_TYPEMASK: Int = 15

const val SHCOLSTATE_ONBYDEFAULT: Int = 16

const val SHCOLSTATE_SLOW: Int = 32

const val SHCOLSTATE_EXTENDED: Int = 64

const val SHCOLSTATE_SECONDARYUI: Int = 128

const val SHCOLSTATE_HIDDEN: Int = 256

const val SHCOLSTATE_PREFER_VARCMP: Int = 512

const val SHCOLSTATE_PREFER_FMTCMP: Int = 1024

const val SHCOLSTATE_NOSORTBYFOLDERNESS: Int = 2048

const val SHCOLSTATE_VIEWONLY: Int = 65536

const val SHCOLSTATE_BATCHREAD: Int = 131072

const val SHCOLSTATE_NO_GROUPBY: Int = 262144

const val SHCOLSTATE_FIXED_WIDTH: Int = 4096

const val SHCOLSTATE_NODPISCALE: Int = 8192

const val SHCOLSTATE_FIXED_RATIO: Int = 16384

const val SHCOLSTATE_DISPLAYMASK: Int = 61440

class SHELLDETAILS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(280, 1)

    var fmt: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var cxChar: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val str: STRRET get() = memberAt(8L)
}

class SHITEMID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3, 1)

    var cb: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val abID: CPointer<UByteVar> get() = arrayMemberAt(2L)
}

class STRRET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(272, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(264, 8)

        var pOleStr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var uOffset: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val cStr: CPointer<UByteVar> get() = arrayMemberAt(0L)
    }

    var uType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias STRRET_TYPE = Int

const val STRRET_WSTR: Int = 0

const val STRRET_OFFSET: Int = 1

const val STRRET_CSTR: Int = 2

