@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.media.audio

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(158)

class ACMDRIVERDETAILSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(924, 1)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fccType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fccComp: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var wMid: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var vdwACM: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var vdwDriver: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var fdwSupport: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var cFormatTags: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var cFilterTags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var hicon: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(36L).value
        set(value) {
            memberAt<COpaquePointerVar>(36L).value = value
        }
    val szShortName: CPointer<ByteVar> get() = arrayMemberAt(44L)
    val szLongName: CPointer<ByteVar> get() = arrayMemberAt(76L)
    val szCopyright: CPointer<ByteVar> get() = arrayMemberAt(204L)
    val szLicensing: CPointer<ByteVar> get() = arrayMemberAt(284L)
    val szFeatures: CPointer<ByteVar> get() = arrayMemberAt(412L)
}

class ACMDRIVERDETAILSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1804, 1)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fccType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fccComp: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var wMid: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var vdwACM: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var vdwDriver: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var fdwSupport: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var cFormatTags: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var cFilterTags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var hicon: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(36L).value
        set(value) {
            memberAt<COpaquePointerVar>(36L).value = value
        }
    val szShortName: CPointer<UShortVar> get() = arrayMemberAt(44L)
    val szLongName: CPointer<UShortVar> get() = arrayMemberAt(108L)
    val szCopyright: CPointer<UShortVar> get() = arrayMemberAt(364L)
    val szLicensing: CPointer<UShortVar> get() = arrayMemberAt(524L)
    val szFeatures: CPointer<UShortVar> get() = arrayMemberAt(780L)
}

class ACMDRVFORMATSUGGEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fdwSuggest: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pwfxSrc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbwfxSrc: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pwfxDst: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(20L).value
        set(value) {
            memberAt<COpaquePointerVar>(20L).value = value
        }
    var cbwfxDst: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class ACMDRVOPENDESCA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 1)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fccType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fccComp: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var pszSectionName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszAliasName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dnDevNode: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class ACMDRVOPENDESCW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 1)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fccType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fccComp: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var pszSectionName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszAliasName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dnDevNode: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class ACMDRVSTREAMHEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(124, 1)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fdwStatus: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwUser: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var pbSrc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbSrcLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var cbSrcLengthUsed: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwSrcUser: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var pbDst: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cbDstLength: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var cbDstLengthUsed: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwDstUser: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var fdwConvert: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var padshNext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(68L).value
        set(value) {
            memberAt<COpaquePointerVar>(68L).value = value
        }
    var fdwDriver: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var dwDriver: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var fdwPrepared: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var dwPrepared: ULong
        get() = memberAt<ULongVar>(92L).value
        set(value) {
            memberAt<ULongVar>(92L).value = value
        }
    var pbPreparedSrc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(100L).value
        set(value) {
            memberAt<COpaquePointerVar>(100L).value = value
        }
    var cbPreparedSrcLength: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var pbPreparedDst: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var cbPreparedDstLength: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
}

class ACMDRVSTREAMINSTANCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(68, 1)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwfxSrc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
    var pwfxDst: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(12L).value
        set(value) {
            memberAt<COpaquePointerVar>(12L).value = value
        }
    var pwfltr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(20L).value
        set(value) {
            memberAt<COpaquePointerVar>(20L).value = value
        }
    var dwCallback: ULong
        get() = memberAt<ULongVar>(28L).value
        set(value) {
            memberAt<ULongVar>(28L).value = value
        }
    var dwInstance: ULong
        get() = memberAt<ULongVar>(36L).value
        set(value) {
            memberAt<ULongVar>(36L).value = value
        }
    var fdwOpen: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var fdwDriver: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwDriver: ULong
        get() = memberAt<ULongVar>(52L).value
        set(value) {
            memberAt<ULongVar>(52L).value = value
        }
    var has: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(60L).value
        set(value) {
            memberAt<COpaquePointerVar>(60L).value = value
        }
}

class ACMDRVSTREAMSIZE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fdwSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbSrcLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbDstLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class ACMFILTERCHOOSEA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(268, 1)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fdwStyle: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwfltr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbwfltr: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pszTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(28L).value
        set(value) {
            memberAt<COpaquePointerVar>(28L).value = value
        }
    val szFilterTag: CPointer<ByteVar> get() = arrayMemberAt(36L)
    val szFilter: CPointer<ByteVar> get() = arrayMemberAt(84L)
    var pszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(212L).value
        set(value) {
            memberAt<COpaquePointerVar>(212L).value = value
        }
    var cchName: UInt
        get() = memberAt<UIntVar>(220L).value
        set(value) {
            memberAt<UIntVar>(220L).value = value
        }
    var fdwEnum: UInt
        get() = memberAt<UIntVar>(224L).value
        set(value) {
            memberAt<UIntVar>(224L).value = value
        }
    var pwfltrEnum: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(228L).value
        set(value) {
            memberAt<COpaquePointerVar>(228L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(236L).value
        set(value) {
            memberAt<COpaquePointerVar>(236L).value = value
        }
    var pszTemplateName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(244L).value
        set(value) {
            memberAt<COpaquePointerVar>(244L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(252L).value
        set(value) {
            memberAt<LongVar>(252L).value = value
        }
    var pfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(260L).value
        set(value) {
            memberAt<COpaquePointerVar>(260L).value = value
        }
}

class ACMFILTERCHOOSEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(444, 1)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fdwStyle: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwfltr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbwfltr: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pszTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(28L).value
        set(value) {
            memberAt<COpaquePointerVar>(28L).value = value
        }
    val szFilterTag: CPointer<UShortVar> get() = arrayMemberAt(36L)
    val szFilter: CPointer<UShortVar> get() = arrayMemberAt(132L)
    var pszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(388L).value
        set(value) {
            memberAt<COpaquePointerVar>(388L).value = value
        }
    var cchName: UInt
        get() = memberAt<UIntVar>(396L).value
        set(value) {
            memberAt<UIntVar>(396L).value = value
        }
    var fdwEnum: UInt
        get() = memberAt<UIntVar>(400L).value
        set(value) {
            memberAt<UIntVar>(400L).value = value
        }
    var pwfltrEnum: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(404L).value
        set(value) {
            memberAt<COpaquePointerVar>(404L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(412L).value
        set(value) {
            memberAt<COpaquePointerVar>(412L).value = value
        }
    var pszTemplateName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(420L).value
        set(value) {
            memberAt<COpaquePointerVar>(420L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(428L).value
        set(value) {
            memberAt<LongVar>(428L).value = value
        }
    var pfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(436L).value
        set(value) {
            memberAt<COpaquePointerVar>(436L).value = value
        }
}

class ACMFILTERDETAILSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(156, 1)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFilterIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwFilterTag: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var fdwSupport: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var pwfltr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbwfltr: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val szFilter: CPointer<ByteVar> get() = arrayMemberAt(28L)
}

class ACMFILTERDETAILSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(284, 1)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFilterIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwFilterTag: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var fdwSupport: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var pwfltr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbwfltr: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val szFilter: CPointer<UShortVar> get() = arrayMemberAt(28L)
}

class ACMFILTERTAGDETAILSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 1)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFilterTagIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwFilterTag: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbFilterSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var fdwSupport: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cStandardFilters: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val szFilterTag: CPointer<ByteVar> get() = arrayMemberAt(24L)
}

class ACMFILTERTAGDETAILSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 1)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFilterTagIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwFilterTag: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbFilterSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var fdwSupport: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cStandardFilters: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val szFilterTag: CPointer<UShortVar> get() = arrayMemberAt(24L)
}

class ACMFORMATCHOOSEA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(268, 1)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fdwStyle: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwfx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbwfx: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pszTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(28L).value
        set(value) {
            memberAt<COpaquePointerVar>(28L).value = value
        }
    val szFormatTag: CPointer<ByteVar> get() = arrayMemberAt(36L)
    val szFormat: CPointer<ByteVar> get() = arrayMemberAt(84L)
    var pszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(212L).value
        set(value) {
            memberAt<COpaquePointerVar>(212L).value = value
        }
    var cchName: UInt
        get() = memberAt<UIntVar>(220L).value
        set(value) {
            memberAt<UIntVar>(220L).value = value
        }
    var fdwEnum: UInt
        get() = memberAt<UIntVar>(224L).value
        set(value) {
            memberAt<UIntVar>(224L).value = value
        }
    var pwfxEnum: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(228L).value
        set(value) {
            memberAt<COpaquePointerVar>(228L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(236L).value
        set(value) {
            memberAt<COpaquePointerVar>(236L).value = value
        }
    var pszTemplateName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(244L).value
        set(value) {
            memberAt<COpaquePointerVar>(244L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(252L).value
        set(value) {
            memberAt<LongVar>(252L).value = value
        }
    var pfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(260L).value
        set(value) {
            memberAt<COpaquePointerVar>(260L).value = value
        }
}

class ACMFORMATCHOOSEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(444, 1)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fdwStyle: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwfx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbwfx: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pszTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(28L).value
        set(value) {
            memberAt<COpaquePointerVar>(28L).value = value
        }
    val szFormatTag: CPointer<UShortVar> get() = arrayMemberAt(36L)
    val szFormat: CPointer<UShortVar> get() = arrayMemberAt(132L)
    var pszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(388L).value
        set(value) {
            memberAt<COpaquePointerVar>(388L).value = value
        }
    var cchName: UInt
        get() = memberAt<UIntVar>(396L).value
        set(value) {
            memberAt<UIntVar>(396L).value = value
        }
    var fdwEnum: UInt
        get() = memberAt<UIntVar>(400L).value
        set(value) {
            memberAt<UIntVar>(400L).value = value
        }
    var pwfxEnum: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(404L).value
        set(value) {
            memberAt<COpaquePointerVar>(404L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(412L).value
        set(value) {
            memberAt<COpaquePointerVar>(412L).value = value
        }
    var pszTemplateName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(420L).value
        set(value) {
            memberAt<COpaquePointerVar>(420L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(428L).value
        set(value) {
            memberAt<LongVar>(428L).value = value
        }
    var pfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(436L).value
        set(value) {
            memberAt<COpaquePointerVar>(436L).value = value
        }
}

class ACMFORMATDETAILSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(156, 1)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFormatIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwFormatTag: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var fdwSupport: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var pwfx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbwfx: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val szFormat: CPointer<ByteVar> get() = arrayMemberAt(28L)
}

class ACMFORMATTAGDETAILSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 1)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFormatTagIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwFormatTag: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbFormatSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var fdwSupport: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cStandardFormats: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val szFormatTag: CPointer<ByteVar> get() = arrayMemberAt(24L)
}

class ACMFORMATTAGDETAILSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 1)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFormatTagIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwFormatTag: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbFormatSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var fdwSupport: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cStandardFormats: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val szFormatTag: CPointer<UShortVar> get() = arrayMemberAt(24L)
}

class ACMSTREAMHEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(124, 1)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fdwStatus: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwUser: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var pbSrc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbSrcLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var cbSrcLengthUsed: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwSrcUser: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var pbDst: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cbDstLength: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var cbDstLengthUsed: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwDstUser: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    val dwReservedDriver: CPointer<UIntVar> get() = arrayMemberAt(64L)
}

typealias AMBISONICS_CHANNEL_ORDERING = Int

const val AMBISONICS_CHANNEL_ORDERING_ACN: Int = 0

typealias AMBISONICS_NORMALIZATION = Int

const val AMBISONICS_NORMALIZATION_SN3D: Int = 0

const val AMBISONICS_NORMALIZATION_N3D: Int = 1

class AMBISONICS_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var u32Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var u32Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var u32Type: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var u32ChannelOrdering: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var u32Normalization: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var u32Order: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var u32NumChannels: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pu32ChannelMap: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias AMBISONICS_TYPE = Int

const val AMBISONICS_TYPE_FULL3D: Int = 0

typealias AUDCLNT_SHAREMODE = Int

const val AUDCLNT_SHAREMODE_SHARED: Int = 0

const val AUDCLNT_SHAREMODE_EXCLUSIVE: Int = 1

typealias AUDCLNT_STREAMOPTIONS = Int

const val AUDCLNT_STREAMOPTIONS_NONE: Int = 0

const val AUDCLNT_STREAMOPTIONS_RAW: Int = 1

const val AUDCLNT_STREAMOPTIONS_MATCH_FORMAT: Int = 2

const val AUDCLNT_STREAMOPTIONS_AMBISONICS: Int = 4

const val AUDCLNT_STREAMOPTIONS_POST_VOLUME_LOOPBACK: Int = 8

class AUDIOCLIENT_ACTIVATION_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 4)

        val ProcessLoopbackParams: AUDIOCLIENT_PROCESS_LOOPBACK_PARAMS get() = memberAt(0L)
    }

    var ActivationType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
}

typealias AUDIOCLIENT_ACTIVATION_TYPE = Int

const val AUDIOCLIENT_ACTIVATION_TYPE_DEFAULT: Int = 0

const val AUDIOCLIENT_ACTIVATION_TYPE_PROCESS_LOOPBACK: Int = 1

class AUDIOCLIENT_PROCESS_LOOPBACK_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var TargetProcessId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ProcessLoopbackMode: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias AUDIO_DUCKING_OPTIONS = Int

const val AUDIO_DUCKING_OPTIONS_DEFAULT: Int = 0

const val AUDIO_DUCKING_OPTIONS_DO_NOT_DUCK_OTHER_STREAMS: Int = 1

class AUDIO_EFFECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val id: GUID get() = memberAt(0L)
    var canSetState: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var state: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

typealias AUDIO_EFFECT_STATE = Int

const val AUDIO_EFFECT_STATE_OFF: Int = 0

const val AUDIO_EFFECT_STATE_ON: Int = 1

typealias AUDIO_STREAM_CATEGORY = Int

const val AudioCategory_Other: Int = 0

const val AudioCategory_ForegroundOnlyMedia: Int = 1

const val AudioCategory_Communications: Int = 3

const val AudioCategory_Alerts: Int = 4

const val AudioCategory_SoundEffects: Int = 5

const val AudioCategory_GameEffects: Int = 6

const val AudioCategory_GameMedia: Int = 7

const val AudioCategory_GameChat: Int = 8

const val AudioCategory_Speech: Int = 9

const val AudioCategory_Movie: Int = 10

const val AudioCategory_Media: Int = 11

const val AudioCategory_FarFieldSpeech: Int = 12

const val AudioCategory_UniformSpeech: Int = 13

const val AudioCategory_VoiceTyping: Int = 14

typealias AUDIO_SYSTEMEFFECTS_PROPERTYSTORE_TYPE = Int

const val AUDIO_SYSTEMEFFECTS_PROPERTYSTORE_TYPE_DEFAULT: Int = 0

const val AUDIO_SYSTEMEFFECTS_PROPERTYSTORE_TYPE_USER: Int = 1

const val AUDIO_SYSTEMEFFECTS_PROPERTYSTORE_TYPE_VOLATILE: Int = 2

const val AUDIO_SYSTEMEFFECTS_PROPERTYSTORE_TYPE_ENUM_COUNT: Int = 3

class AUDIO_VOLUME_NOTIFICATION_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val guidEventContext: GUID get() = memberAt(0L)
    var bMuted: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var fMasterVolume: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
    var nChannels: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val afChannelVolumes: CPointer<FloatVar> get() = arrayMemberAt(28L)
}

class AUXCAPS2A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var vDriverVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szPname: CPointer<ByteVar> get() = arrayMemberAt(8L)
    var wTechnology: UShort
        get() = memberAt<UShortVar>(40L).value
        set(value) {
            memberAt<UShortVar>(40L).value = value
        }
    var wReserved1: UShort
        get() = memberAt<UShortVar>(42L).value
        set(value) {
            memberAt<UShortVar>(42L).value = value
        }
    var dwSupport: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    val ManufacturerGuid: GUID get() = memberAt(48L)
    val ProductGuid: GUID get() = memberAt(64L)
    val NameGuid: GUID get() = memberAt(80L)
}

class AUXCAPS2W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var vDriverVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szPname: CPointer<UShortVar> get() = arrayMemberAt(8L)
    var wTechnology: UShort
        get() = memberAt<UShortVar>(72L).value
        set(value) {
            memberAt<UShortVar>(72L).value = value
        }
    var wReserved1: UShort
        get() = memberAt<UShortVar>(74L).value
        set(value) {
            memberAt<UShortVar>(74L).value = value
        }
    var dwSupport: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    val ManufacturerGuid: GUID get() = memberAt(80L)
    val ProductGuid: GUID get() = memberAt(96L)
    val NameGuid: GUID get() = memberAt(112L)
}

class AUXCAPSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var vDriverVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szPname: CPointer<ByteVar> get() = arrayMemberAt(8L)
    var wTechnology: UShort
        get() = memberAt<UShortVar>(40L).value
        set(value) {
            memberAt<UShortVar>(40L).value = value
        }
    var wReserved1: UShort
        get() = memberAt<UShortVar>(42L).value
        set(value) {
            memberAt<UShortVar>(42L).value = value
        }
    var dwSupport: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class AUXCAPSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var vDriverVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szPname: CPointer<UShortVar> get() = arrayMemberAt(8L)
    var wTechnology: UShort
        get() = memberAt<UShortVar>(72L).value
        set(value) {
            memberAt<UShortVar>(72L).value = value
        }
    var wReserved1: UShort
        get() = memberAt<UShortVar>(74L).value
        set(value) {
            memberAt<UShortVar>(74L).value = value
        }
    var dwSupport: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
}

const val MIXERCONTROL_CONTROLTYPE_CUSTOM: UInt = 0x0u

const val MIXERCONTROL_CONTROLTYPE_BOOLEANMETER: UInt = 0x10010000u

const val MIXERCONTROL_CONTROLTYPE_SIGNEDMETER: UInt = 0x10020000u

const val MIXERCONTROL_CONTROLTYPE_PEAKMETER: UInt = 0x10020001u

const val MIXERCONTROL_CONTROLTYPE_UNSIGNEDMETER: UInt = 0x10030000u

const val MIXERCONTROL_CONTROLTYPE_BOOLEAN: UInt = 0x20010000u

const val MIXERCONTROL_CONTROLTYPE_ONOFF: UInt = 0x20010001u

const val MIXERCONTROL_CONTROLTYPE_MUTE: UInt = 0x20010002u

const val MIXERCONTROL_CONTROLTYPE_MONO: UInt = 0x20010003u

const val MIXERCONTROL_CONTROLTYPE_LOUDNESS: UInt = 0x20010004u

const val MIXERCONTROL_CONTROLTYPE_STEREOENH: UInt = 0x20010005u

const val MIXERCONTROL_CONTROLTYPE_BASS_BOOST: UInt = 0x20012277u

const val MIXERCONTROL_CONTROLTYPE_BUTTON: UInt = 0x21010000u

const val MIXERCONTROL_CONTROLTYPE_DECIBELS: UInt = 0x30040000u

const val MIXERCONTROL_CONTROLTYPE_SIGNED: UInt = 0x30020000u

const val MIXERCONTROL_CONTROLTYPE_UNSIGNED: UInt = 0x30030000u

const val MIXERCONTROL_CONTROLTYPE_PERCENT: UInt = 0x30050000u

const val MIXERCONTROL_CONTROLTYPE_SLIDER: UInt = 0x40020000u

const val MIXERCONTROL_CONTROLTYPE_PAN: UInt = 0x40020001u

const val MIXERCONTROL_CONTROLTYPE_QSOUNDPAN: UInt = 0x40020002u

const val MIXERCONTROL_CONTROLTYPE_FADER: UInt = 0x50030000u

const val MIXERCONTROL_CONTROLTYPE_VOLUME: UInt = 0x50030001u

const val MIXERCONTROL_CONTROLTYPE_BASS: UInt = 0x50030002u

const val MIXERCONTROL_CONTROLTYPE_TREBLE: UInt = 0x50030003u

const val MIXERCONTROL_CONTROLTYPE_EQUALIZER: UInt = 0x50030004u

const val MIXERCONTROL_CONTROLTYPE_SINGLESELECT: UInt = 0x70010000u

const val MIXERCONTROL_CONTROLTYPE_MUX: UInt = 0x70010001u

const val MIXERCONTROL_CONTROLTYPE_MULTIPLESELECT: UInt = 0x71010000u

const val MIXERCONTROL_CONTROLTYPE_MIXER: UInt = 0x71010001u

const val MIXERCONTROL_CONTROLTYPE_MICROTIME: UInt = 0x60030000u

const val MIXERCONTROL_CONTROLTYPE_MILLITIME: UInt = 0x61030000u

const val WAVE_MAPPER: UInt = 0xffffffffu

const val ENDPOINT_FORMAT_RESET_MIX_ONLY: UInt = 0x1u

const val ENDPOINT_HARDWARE_SUPPORT_VOLUME: UInt = 0x1u

const val ENDPOINT_HARDWARE_SUPPORT_MUTE: UInt = 0x2u

const val ENDPOINT_HARDWARE_SUPPORT_METER: UInt = 0x4u

const val AUDIOCLOCK_CHARACTERISTIC_FIXED_FREQ: UInt = 0x1u

const val AMBISONICS_PARAM_VERSION_1: UInt = 0x1u

const val AUDCLNT_E_NOT_INITIALIZED: Int = -2004287487

const val AUDCLNT_E_ALREADY_INITIALIZED: Int = -2004287486

const val AUDCLNT_E_WRONG_ENDPOINT_TYPE: Int = -2004287485

const val AUDCLNT_E_DEVICE_INVALIDATED: Int = -2004287484

const val AUDCLNT_E_NOT_STOPPED: Int = -2004287483

const val AUDCLNT_E_BUFFER_TOO_LARGE: Int = -2004287482

const val AUDCLNT_E_OUT_OF_ORDER: Int = -2004287481

const val AUDCLNT_E_UNSUPPORTED_FORMAT: Int = -2004287480

const val AUDCLNT_E_INVALID_SIZE: Int = -2004287479

const val AUDCLNT_E_DEVICE_IN_USE: Int = -2004287478

const val AUDCLNT_E_BUFFER_OPERATION_PENDING: Int = -2004287477

const val AUDCLNT_E_THREAD_NOT_REGISTERED: Int = -2004287476

const val AUDCLNT_E_EXCLUSIVE_MODE_NOT_ALLOWED: Int = -2004287474

const val AUDCLNT_E_ENDPOINT_CREATE_FAILED: Int = -2004287473

const val AUDCLNT_E_SERVICE_NOT_RUNNING: Int = -2004287472

const val AUDCLNT_E_EVENTHANDLE_NOT_EXPECTED: Int = -2004287471

const val AUDCLNT_E_EXCLUSIVE_MODE_ONLY: Int = -2004287470

const val AUDCLNT_E_BUFDURATION_PERIOD_NOT_EQUAL: Int = -2004287469

const val AUDCLNT_E_EVENTHANDLE_NOT_SET: Int = -2004287468

const val AUDCLNT_E_INCORRECT_BUFFER_SIZE: Int = -2004287467

const val AUDCLNT_E_BUFFER_SIZE_ERROR: Int = -2004287466

const val AUDCLNT_E_CPUUSAGE_EXCEEDED: Int = -2004287465

const val AUDCLNT_E_BUFFER_ERROR: Int = -2004287464

const val AUDCLNT_E_BUFFER_SIZE_NOT_ALIGNED: Int = -2004287463

const val AUDCLNT_E_INVALID_DEVICE_PERIOD: Int = -2004287456

const val AUDCLNT_E_INVALID_STREAM_FLAG: Int = -2004287455

const val AUDCLNT_E_ENDPOINT_OFFLOAD_NOT_CAPABLE: Int = -2004287454

const val AUDCLNT_E_OUT_OF_OFFLOAD_RESOURCES: Int = -2004287453

const val AUDCLNT_E_OFFLOAD_MODE_ONLY: Int = -2004287452

const val AUDCLNT_E_NONOFFLOAD_MODE_ONLY: Int = -2004287451

const val AUDCLNT_E_RESOURCES_INVALIDATED: Int = -2004287450

const val AUDCLNT_E_RAW_MODE_UNSUPPORTED: Int = -2004287449

const val AUDCLNT_E_ENGINE_PERIODICITY_LOCKED: Int = -2004287448

const val AUDCLNT_E_ENGINE_FORMAT_LOCKED: Int = -2004287447

const val AUDCLNT_E_HEADTRACKING_ENABLED: Int = -2004287440

const val AUDCLNT_E_HEADTRACKING_UNSUPPORTED: Int = -2004287424

const val AUDCLNT_E_EFFECT_NOT_AVAILABLE: Int = -2004287423

const val AUDCLNT_E_EFFECT_STATE_READ_ONLY: Int = -2004287422

const val AUDCLNT_E_POST_VOLUME_LOOPBACK_UNSUPPORTED: Int = -2004287421

const val AUDCLNT_S_BUFFER_EMPTY: Int = 143196161

const val AUDCLNT_S_THREAD_ALREADY_REGISTERED: Int = 143196162

const val AUDCLNT_S_POSITION_STALLED: Int = 143196163

const val AUDCLNT_STREAMFLAGS_CROSSPROCESS: UInt = 0x10000u

const val AUDCLNT_STREAMFLAGS_LOOPBACK: UInt = 0x20000u

const val AUDCLNT_STREAMFLAGS_EVENTCALLBACK: UInt = 0x40000u

const val AUDCLNT_STREAMFLAGS_NOPERSIST: UInt = 0x80000u

const val AUDCLNT_STREAMFLAGS_RATEADJUST: UInt = 0x100000u

const val AUDCLNT_STREAMFLAGS_SRC_DEFAULT_QUALITY: UInt = 0x8000000u

const val AUDCLNT_STREAMFLAGS_AUTOCONVERTPCM: UInt = 0x80000000u

const val AUDCLNT_SESSIONFLAGS_EXPIREWHENUNOWNED: UInt = 0x10000000u

const val AUDCLNT_SESSIONFLAGS_DISPLAY_HIDE: UInt = 0x20000000u

const val AUDCLNT_SESSIONFLAGS_DISPLAY_HIDEWHENEXPIRED: UInt = 0x40000000u

const val SPTLAUDCLNT_E_DESTROYED: Int = -2004287232

const val SPTLAUDCLNT_E_OUT_OF_ORDER: Int = -2004287231

const val SPTLAUDCLNT_E_RESOURCES_INVALIDATED: Int = -2004287230

const val SPTLAUDCLNT_E_NO_MORE_OBJECTS: Int = -2004287229

const val SPTLAUDCLNT_E_PROPERTY_NOT_SUPPORTED: Int = -2004287228

const val SPTLAUDCLNT_E_ERRORS_IN_OBJECT_CALLS: Int = -2004287227

const val SPTLAUDCLNT_E_METADATA_FORMAT_NOT_SUPPORTED: Int = -2004287226

const val SPTLAUDCLNT_E_STREAM_NOT_AVAILABLE: Int = -2004287225

const val SPTLAUDCLNT_E_INVALID_LICENSE: Int = -2004287224

const val SPTLAUDCLNT_E_STREAM_NOT_STOPPED: Int = -2004287222

const val SPTLAUDCLNT_E_STATIC_OBJECT_NOT_AVAILABLE: Int = -2004287221

const val SPTLAUDCLNT_E_OBJECT_ALREADY_ACTIVE: Int = -2004287220

const val SPTLAUDCLNT_E_INTERNAL: Int = -2004287219

const val DEVICE_STATEMASK_ALL: UInt = 0xfu

val PKEY_AudioEndpoint_FormFactor: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1da5d803u, 0xd492u, 0x4eddu, 0x8c23e0c0ffee7f0euL).place(fmtid.ptr.reinterpret())
    pid = 0x0u
}

val PKEY_AudioEndpoint_ControlPanelPageProvider: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1da5d803u, 0xd492u, 0x4eddu, 0x8c23e0c0ffee7f0euL).place(fmtid.ptr.reinterpret())
    pid = 0x1u
}

val PKEY_AudioEndpoint_Association: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1da5d803u, 0xd492u, 0x4eddu, 0x8c23e0c0ffee7f0euL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_AudioEndpoint_PhysicalSpeakers: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1da5d803u, 0xd492u, 0x4eddu, 0x8c23e0c0ffee7f0euL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_AudioEndpoint_GUID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1da5d803u, 0xd492u, 0x4eddu, 0x8c23e0c0ffee7f0euL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_AudioEndpoint_Disable_SysFx: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1da5d803u, 0xd492u, 0x4eddu, 0x8c23e0c0ffee7f0euL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

const val ENDPOINT_SYSFX_ENABLED: UInt = 0x0u

const val ENDPOINT_SYSFX_DISABLED: UInt = 0x1u

val PKEY_AudioEndpoint_FullRangeSpeakers: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1da5d803u, 0xd492u, 0x4eddu, 0x8c23e0c0ffee7f0euL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_AudioEndpoint_Supports_EventDriven_Mode: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1da5d803u, 0xd492u, 0x4eddu, 0x8c23e0c0ffee7f0euL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_AudioEndpoint_JackSubType: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1da5d803u, 0xd492u, 0x4eddu, 0x8c23e0c0ffee7f0euL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_AudioEndpoint_Default_VolumeInDb: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1da5d803u, 0xd492u, 0x4eddu, 0x8c23e0c0ffee7f0euL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_AudioEndpoint_Max_VolumeInDb: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1da5d803u, 0xd492u, 0x4eddu, 0x8c23e0c0ffee7f0euL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_AudioEndpoint_Min_VolumeInDb: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1da5d803u, 0xd492u, 0x4eddu, 0x8c23e0c0ffee7f0euL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_AudioEndpoint_StableId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1da5d803u, 0xd492u, 0x4eddu, 0x8c23e0c0ffee7f0euL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val PKEY_AudioEngine_DeviceFormat: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf19f064du, 0x82cu, 0x4e27u, 0xbc736882a1bb8e4cuL).place(fmtid.ptr.reinterpret())
    pid = 0x0u
}

val PKEY_AudioEngine_OEMFormat: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe4870e26u, 0x3cc5u, 0x4cd2u, 0xba46ca0a9a70ed04uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_AudioEndpointLogo_IconEffects: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf1ab780du, 0x2010u, 0x4ed3u, 0xa3a68b87f0f0c476uL).place(fmtid.ptr.reinterpret())
    pid = 0x0u
}

val PKEY_AudioEndpointLogo_IconPath: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf1ab780du, 0x2010u, 0x4ed3u, 0xa3a68b87f0f0c476uL).place(fmtid.ptr.reinterpret())
    pid = 0x1u
}

val PKEY_AudioEndpointSettings_MenuText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x14242002u, 0x320u, 0x4de4u, 0x9555a7d82b73c286uL).place(fmtid.ptr.reinterpret())
    pid = 0x0u
}

val PKEY_AudioEndpointSettings_LaunchContract: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x14242002u, 0x320u, 0x4de4u, 0x9555a7d82b73c286uL).place(fmtid.ptr.reinterpret())
    pid = 0x1u
}

val DEVINTERFACE_AUDIO_RENDER: CValue<GUID> get() = guidOf(0xe6327cadu, 0xdcecu, 0x4949u, 0xae8a991e976a79d2uL)

val DEVINTERFACE_AUDIO_CAPTURE: CValue<GUID> get() = guidOf(0x2eef81beu, 0x33fau, 0x4800u, 0x96701cd474972c3fuL)

val DEVINTERFACE_MIDI_OUTPUT: CValue<GUID> get() = guidOf(0x6dc23320u, 0xab33u, 0x4ce4u, 0x80d4bbb3ebbf2814uL)

val DEVINTERFACE_MIDI_INPUT: CValue<GUID> get() = guidOf(0x504be32cu, 0xccf6u, 0x4d2cu, 0xb73f6f8b3747e22buL)

val EVENTCONTEXT_VOLUMESLIDER: CValue<GUID> get() = guidOf(0xe2c2e9deu, 0x9b1u, 0x4b04u, 0x84e507931225ee04uL)

const val SPATIAL_AUDIO_STANDARD_COMMANDS_START: UInt = 0xc8u

const val SPATIAL_AUDIO_POSITION: UInt = 0xc8u

const val SPTLAUD_MD_CLNT_E_COMMAND_NOT_FOUND: Int = -2004286976

const val SPTLAUD_MD_CLNT_E_OBJECT_NOT_INITIALIZED: Int = -2004286975

const val SPTLAUD_MD_CLNT_E_INVALID_ARGS: Int = -2004286974

const val SPTLAUD_MD_CLNT_E_METADATA_FORMAT_NOT_FOUND: Int = -2004286973

const val SPTLAUD_MD_CLNT_E_VALUE_BUFFER_INCORRECT_SIZE: Int = -2004286972

const val SPTLAUD_MD_CLNT_E_MEMORY_BOUNDS: Int = -2004286971

const val SPTLAUD_MD_CLNT_E_NO_MORE_COMMANDS: Int = -2004286970

const val SPTLAUD_MD_CLNT_E_BUFFER_ALREADY_ATTACHED: Int = -2004286969

const val SPTLAUD_MD_CLNT_E_BUFFER_NOT_ATTACHED: Int = -2004286968

const val SPTLAUD_MD_CLNT_E_FRAMECOUNT_OUT_OF_RANGE: Int = -2004286967

const val SPTLAUD_MD_CLNT_E_NO_ITEMS_FOUND: Int = -2004286960

const val SPTLAUD_MD_CLNT_E_ITEM_COPY_OVERFLOW: Int = -2004286959

const val SPTLAUD_MD_CLNT_E_NO_ITEMS_OPEN: Int = -2004286958

const val SPTLAUD_MD_CLNT_E_ITEMS_ALREADY_OPEN: Int = -2004286957

const val SPTLAUD_MD_CLNT_E_ATTACH_FAILED_INTERNAL_BUFFER: Int = -2004286956

const val SPTLAUD_MD_CLNT_E_DETACH_FAILED_INTERNAL_BUFFER: Int = -2004286955

const val SPTLAUD_MD_CLNT_E_NO_BUFFER_ATTACHED: Int = -2004286954

const val SPTLAUD_MD_CLNT_E_NO_MORE_ITEMS: Int = -2004286953

const val SPTLAUD_MD_CLNT_E_FRAMEOFFSET_OUT_OF_RANGE: Int = -2004286952

const val SPTLAUD_MD_CLNT_E_ITEM_MUST_HAVE_COMMANDS: Int = -2004286951

const val SPTLAUD_MD_CLNT_E_NO_ITEMOFFSET_WRITTEN: Int = -2004286944

const val SPTLAUD_MD_CLNT_E_NO_ITEMS_WRITTEN: Int = -2004286943

const val SPTLAUD_MD_CLNT_E_COMMAND_ALREADY_WRITTEN: Int = -2004286942

const val SPTLAUD_MD_CLNT_E_FORMAT_MISMATCH: Int = -2004286941

const val SPTLAUD_MD_CLNT_E_BUFFER_STILL_ATTACHED: Int = -2004286940

const val SPTLAUD_MD_CLNT_E_ITEMS_LOCKED_FOR_WRITING: Int = -2004286939

const val VIRTUAL_AUDIO_DEVICE_PROCESS_LOOPBACK: String = "VAD\\Process_Loopback"

const val WAVERR_BADFORMAT: UInt = 0x20u

const val WAVERR_STILLPLAYING: UInt = 0x21u

const val WAVERR_UNPREPARED: UInt = 0x22u

const val WAVERR_SYNC: UInt = 0x23u

const val WAVERR_LASTERROR: UInt = 0x23u

const val WHDR_DONE: UInt = 0x1u

const val WHDR_PREPARED: UInt = 0x2u

const val WHDR_BEGINLOOP: UInt = 0x4u

const val WHDR_ENDLOOP: UInt = 0x8u

const val WHDR_INQUEUE: UInt = 0x10u

const val WAVECAPS_PITCH: UInt = 0x1u

const val WAVECAPS_PLAYBACKRATE: UInt = 0x2u

const val WAVECAPS_VOLUME: UInt = 0x4u

const val WAVECAPS_LRVOLUME: UInt = 0x8u

const val WAVECAPS_SYNC: UInt = 0x10u

const val WAVECAPS_SAMPLEACCURATE: UInt = 0x20u

const val WAVE_INVALIDFORMAT: UInt = 0x0u

const val WAVE_FORMAT_1M08: UInt = 0x1u

const val WAVE_FORMAT_1S08: UInt = 0x2u

const val WAVE_FORMAT_1M16: UInt = 0x4u

const val WAVE_FORMAT_1S16: UInt = 0x8u

const val WAVE_FORMAT_2M08: UInt = 0x10u

const val WAVE_FORMAT_2S08: UInt = 0x20u

const val WAVE_FORMAT_2M16: UInt = 0x40u

const val WAVE_FORMAT_2S16: UInt = 0x80u

const val WAVE_FORMAT_4M08: UInt = 0x100u

const val WAVE_FORMAT_4S08: UInt = 0x200u

const val WAVE_FORMAT_4M16: UInt = 0x400u

const val WAVE_FORMAT_4S16: UInt = 0x800u

const val WAVE_FORMAT_44M08: UInt = 0x100u

const val WAVE_FORMAT_44S08: UInt = 0x200u

const val WAVE_FORMAT_44M16: UInt = 0x400u

const val WAVE_FORMAT_44S16: UInt = 0x800u

const val WAVE_FORMAT_48M08: UInt = 0x1000u

const val WAVE_FORMAT_48S08: UInt = 0x2000u

const val WAVE_FORMAT_48M16: UInt = 0x4000u

const val WAVE_FORMAT_48S16: UInt = 0x8000u

const val WAVE_FORMAT_96M08: UInt = 0x10000u

const val WAVE_FORMAT_96S08: UInt = 0x20000u

const val WAVE_FORMAT_96M16: UInt = 0x40000u

const val WAVE_FORMAT_96S16: UInt = 0x80000u

const val WAVE_FORMAT_PCM: UInt = 0x1u

const val MIDIERR_UNPREPARED: UInt = 0x40u

const val MIDIERR_STILLPLAYING: UInt = 0x41u

const val MIDIERR_NOMAP: UInt = 0x42u

const val MIDIERR_NOTREADY: UInt = 0x43u

const val MIDIERR_NODEVICE: UInt = 0x44u

const val MIDIERR_INVALIDSETUP: UInt = 0x45u

const val MIDIERR_BADOPENMODE: UInt = 0x46u

const val MIDIERR_DONT_CONTINUE: UInt = 0x47u

const val MIDIERR_LASTERROR: UInt = 0x47u

const val MIDIPATCHSIZE: UInt = 0x80u

const val MIDI_CACHE_ALL: UInt = 0x1u

const val MIDI_CACHE_BESTFIT: UInt = 0x2u

const val MIDI_CACHE_QUERY: UInt = 0x3u

const val MIDI_UNCACHE: UInt = 0x4u

const val MOD_MIDIPORT: UInt = 0x1u

const val MOD_SYNTH: UInt = 0x2u

const val MOD_SQSYNTH: UInt = 0x3u

const val MOD_FMSYNTH: UInt = 0x4u

const val MOD_MAPPER: UInt = 0x5u

const val MOD_WAVETABLE: UInt = 0x6u

const val MOD_SWSYNTH: UInt = 0x7u

const val MIDICAPS_VOLUME: UInt = 0x1u

const val MIDICAPS_LRVOLUME: UInt = 0x2u

const val MIDICAPS_CACHE: UInt = 0x4u

const val MIDICAPS_STREAM: UInt = 0x8u

const val MHDR_DONE: UInt = 0x1u

const val MHDR_PREPARED: UInt = 0x2u

const val MHDR_INQUEUE: UInt = 0x4u

const val MHDR_ISSTRM: UInt = 0x8u

const val MEVT_F_SHORT: Int = 0

const val MEVT_F_LONG: Int = -2147483648

const val MEVT_F_CALLBACK: Int = 1073741824

const val MEVT_SHORTMSG: UByte = 0u

const val MEVT_TEMPO: UByte = 1u

const val MEVT_NOP: UByte = 2u

const val MEVT_LONGMSG: UByte = 128u

const val MEVT_COMMENT: UByte = 130u

const val MEVT_VERSION: UByte = 132u

const val MIDISTRM_ERROR: Int = -2

const val MIDIPROP_SET: Int = -2147483648

const val MIDIPROP_GET: Int = 1073741824

const val MIDIPROP_TIMEDIV: Int = 1

const val MIDIPROP_TEMPO: Int = 2

const val AUXCAPS_CDAUDIO: UInt = 0x1u

const val AUXCAPS_AUXIN: UInt = 0x2u

const val AUXCAPS_VOLUME: UInt = 0x1u

const val AUXCAPS_LRVOLUME: UInt = 0x2u

const val MIXER_SHORT_NAME_CHARS: UInt = 0x10u

const val MIXER_LONG_NAME_CHARS: UInt = 0x40u

const val MIXERR_INVALLINE: UInt = 0x400u

const val MIXERR_INVALCONTROL: UInt = 0x401u

const val MIXERR_INVALVALUE: UInt = 0x402u

const val MIXERR_LASTERROR: UInt = 0x402u

const val MIXER_OBJECTF_HANDLE: Int = -2147483648

const val MIXER_OBJECTF_MIXER: Int = 0

const val MIXER_OBJECTF_WAVEOUT: Int = 268435456

const val MIXER_OBJECTF_WAVEIN: Int = 536870912

const val MIXER_OBJECTF_MIDIOUT: Int = 805306368

const val MIXER_OBJECTF_MIDIIN: Int = 1073741824

const val MIXER_OBJECTF_AUX: Int = 1342177280

const val MIXERLINE_LINEF_ACTIVE: Int = 1

const val MIXERLINE_LINEF_DISCONNECTED: Int = 32768

const val MIXERLINE_LINEF_SOURCE: Int = -2147483648

const val MIXERLINE_COMPONENTTYPE_DST_FIRST: Int = 0

const val MIXERLINE_COMPONENTTYPE_DST_LAST: UInt = 0x8u

const val MIXERLINE_COMPONENTTYPE_SRC_FIRST: Int = 4096

const val MIXERLINE_COMPONENTTYPE_SRC_LAST: UInt = 0x100au

const val MIXERLINE_TARGETTYPE_UNDEFINED: UInt = 0x0u

const val MIXERLINE_TARGETTYPE_WAVEOUT: UInt = 0x1u

const val MIXERLINE_TARGETTYPE_WAVEIN: UInt = 0x2u

const val MIXERLINE_TARGETTYPE_MIDIOUT: UInt = 0x3u

const val MIXERLINE_TARGETTYPE_MIDIIN: UInt = 0x4u

const val MIXERLINE_TARGETTYPE_AUX: UInt = 0x5u

const val MIXER_GETLINEINFOF_DESTINATION: Int = 0

const val MIXER_GETLINEINFOF_SOURCE: Int = 1

const val MIXER_GETLINEINFOF_LINEID: Int = 2

const val MIXER_GETLINEINFOF_COMPONENTTYPE: Int = 3

const val MIXER_GETLINEINFOF_TARGETTYPE: Int = 4

const val MIXER_GETLINEINFOF_QUERYMASK: Int = 15

const val MIXERCONTROL_CONTROLF_UNIFORM: Int = 1

const val MIXERCONTROL_CONTROLF_MULTIPLE: Int = 2

const val MIXERCONTROL_CONTROLF_DISABLED: Int = -2147483648

const val MIXERCONTROL_CT_CLASS_MASK: Int = -268435456

const val MIXERCONTROL_CT_CLASS_CUSTOM: Int = 0

const val MIXERCONTROL_CT_CLASS_METER: Int = 268435456

const val MIXERCONTROL_CT_CLASS_SWITCH: Int = 536870912

const val MIXERCONTROL_CT_CLASS_NUMBER: Int = 805306368

const val MIXERCONTROL_CT_CLASS_SLIDER: Int = 1073741824

const val MIXERCONTROL_CT_CLASS_FADER: Int = 1342177280

const val MIXERCONTROL_CT_CLASS_TIME: Int = 1610612736

const val MIXERCONTROL_CT_CLASS_LIST: Int = 1879048192

const val MIXERCONTROL_CT_SUBCLASS_MASK: Int = 251658240

const val MIXERCONTROL_CT_SC_SWITCH_BOOLEAN: Int = 0

const val MIXERCONTROL_CT_SC_SWITCH_BUTTON: Int = 16777216

const val MIXERCONTROL_CT_SC_METER_POLLED: Int = 0

const val MIXERCONTROL_CT_SC_TIME_MICROSECS: Int = 0

const val MIXERCONTROL_CT_SC_TIME_MILLISECS: Int = 16777216

const val MIXERCONTROL_CT_SC_LIST_SINGLE: Int = 0

const val MIXERCONTROL_CT_SC_LIST_MULTIPLE: Int = 16777216

const val MIXERCONTROL_CT_UNITS_MASK: Int = 16711680

const val MIXERCONTROL_CT_UNITS_CUSTOM: Int = 0

const val MIXERCONTROL_CT_UNITS_BOOLEAN: Int = 65536

const val MIXERCONTROL_CT_UNITS_SIGNED: Int = 131072

const val MIXERCONTROL_CT_UNITS_UNSIGNED: Int = 196608

const val MIXERCONTROL_CT_UNITS_DECIBELS: Int = 262144

const val MIXERCONTROL_CT_UNITS_PERCENT: Int = 327680

const val MIXER_GETLINECONTROLSF_ALL: Int = 0

const val MIXER_GETLINECONTROLSF_ONEBYID: Int = 1

const val MIXER_GETLINECONTROLSF_ONEBYTYPE: Int = 2

const val MIXER_GETLINECONTROLSF_QUERYMASK: Int = 15

const val MIXER_GETCONTROLDETAILSF_VALUE: Int = 0

const val MIXER_GETCONTROLDETAILSF_LISTTEXT: Int = 1

const val MIXER_GETCONTROLDETAILSF_QUERYMASK: Int = 15

const val MIXER_SETCONTROLDETAILSF_VALUE: Int = 0

const val MIXER_SETCONTROLDETAILSF_CUSTOM: Int = 1

const val MIXER_SETCONTROLDETAILSF_QUERYMASK: Int = 15

const val DRV_MAPPER_PREFERRED_INPUT_GET: UInt = 0x4000u

const val DRV_MAPPER_PREFERRED_OUTPUT_GET: UInt = 0x4002u

const val DRVM_MAPPER: UInt = 0x2000u

const val DRVM_MAPPER_STATUS: UInt = 0x2000u

const val WIDM_MAPPER_STATUS: UInt = 0x2000u

const val WAVEIN_MAPPER_STATUS_DEVICE: UInt = 0x0u

const val WAVEIN_MAPPER_STATUS_MAPPED: UInt = 0x1u

const val WAVEIN_MAPPER_STATUS_FORMAT: UInt = 0x2u

const val WODM_MAPPER_STATUS: UInt = 0x2000u

const val WAVEOUT_MAPPER_STATUS_DEVICE: UInt = 0x0u

const val WAVEOUT_MAPPER_STATUS_MAPPED: UInt = 0x1u

const val WAVEOUT_MAPPER_STATUS_FORMAT: UInt = 0x2u

const val ACMERR_BASE: UInt = 0x200u

const val ACMERR_NOTPOSSIBLE: UInt = 0x200u

const val ACMERR_BUSY: UInt = 0x201u

const val ACMERR_UNPREPARED: UInt = 0x202u

const val ACMERR_CANCELED: UInt = 0x203u

const val ACM_METRIC_COUNT_DRIVERS: UInt = 0x1u

const val ACM_METRIC_COUNT_CODECS: UInt = 0x2u

const val ACM_METRIC_COUNT_CONVERTERS: UInt = 0x3u

const val ACM_METRIC_COUNT_FILTERS: UInt = 0x4u

const val ACM_METRIC_COUNT_DISABLED: UInt = 0x5u

const val ACM_METRIC_COUNT_HARDWARE: UInt = 0x6u

const val ACM_METRIC_COUNT_LOCAL_DRIVERS: UInt = 0x14u

const val ACM_METRIC_COUNT_LOCAL_CODECS: UInt = 0x15u

const val ACM_METRIC_COUNT_LOCAL_CONVERTERS: UInt = 0x16u

const val ACM_METRIC_COUNT_LOCAL_FILTERS: UInt = 0x17u

const val ACM_METRIC_COUNT_LOCAL_DISABLED: UInt = 0x18u

const val ACM_METRIC_HARDWARE_WAVE_INPUT: UInt = 0x1eu

const val ACM_METRIC_HARDWARE_WAVE_OUTPUT: UInt = 0x1fu

const val ACM_METRIC_MAX_SIZE_FORMAT: UInt = 0x32u

const val ACM_METRIC_MAX_SIZE_FILTER: UInt = 0x33u

const val ACM_METRIC_DRIVER_SUPPORT: UInt = 0x64u

const val ACM_METRIC_DRIVER_PRIORITY: UInt = 0x65u

const val ACM_DRIVERENUMF_NOLOCAL: Int = 1073741824

const val ACM_DRIVERENUMF_DISABLED: Int = -2147483648

const val ACM_DRIVERADDF_NAME: Int = 1

const val ACM_DRIVERADDF_FUNCTION: Int = 3

const val ACM_DRIVERADDF_NOTIFYHWND: Int = 4

const val ACM_DRIVERADDF_TYPEMASK: Int = 7

const val ACM_DRIVERADDF_LOCAL: Int = 0

const val ACM_DRIVERADDF_GLOBAL: Int = 8

const val ACMDM_USER: UInt = 0x4000u

const val ACMDM_RESERVED_LOW: UInt = 0x6000u

const val ACMDM_RESERVED_HIGH: UInt = 0x6fffu

const val ACMDM_DRIVER_ABOUT: UInt = 0x600bu

const val ACM_DRIVERPRIORITYF_ENABLE: Int = 1

const val ACM_DRIVERPRIORITYF_DISABLE: Int = 2

const val ACM_DRIVERPRIORITYF_ABLEMASK: Int = 3

const val ACM_DRIVERPRIORITYF_BEGIN: Int = 65536

const val ACM_DRIVERPRIORITYF_END: Int = 131072

const val ACM_DRIVERPRIORITYF_DEFERMASK: Int = 196608

const val ACMDRIVERDETAILS_SHORTNAME_CHARS: UInt = 0x20u

const val ACMDRIVERDETAILS_LONGNAME_CHARS: UInt = 0x80u

const val ACMDRIVERDETAILS_COPYRIGHT_CHARS: UInt = 0x50u

const val ACMDRIVERDETAILS_LICENSING_CHARS: UInt = 0x80u

const val ACMDRIVERDETAILS_FEATURES_CHARS: UInt = 0x200u

const val ACMDRIVERDETAILS_SUPPORTF_CODEC: Int = 1

const val ACMDRIVERDETAILS_SUPPORTF_CONVERTER: Int = 2

const val ACMDRIVERDETAILS_SUPPORTF_FILTER: Int = 4

const val ACMDRIVERDETAILS_SUPPORTF_HARDWARE: Int = 8

const val ACMDRIVERDETAILS_SUPPORTF_ASYNC: Int = 16

const val ACMDRIVERDETAILS_SUPPORTF_LOCAL: Int = 1073741824

const val ACMDRIVERDETAILS_SUPPORTF_DISABLED: Int = -2147483648

const val ACMFORMATTAGDETAILS_FORMATTAG_CHARS: UInt = 0x30u

const val ACM_FORMATTAGDETAILSF_INDEX: Int = 0

const val ACM_FORMATTAGDETAILSF_FORMATTAG: Int = 1

const val ACM_FORMATTAGDETAILSF_LARGESTSIZE: Int = 2

const val ACM_FORMATTAGDETAILSF_QUERYMASK: Int = 15

const val ACMFORMATDETAILS_FORMAT_CHARS: UInt = 0x80u

const val ACM_FORMATDETAILSF_INDEX: Int = 0

const val ACM_FORMATDETAILSF_FORMAT: Int = 1

const val ACM_FORMATDETAILSF_QUERYMASK: Int = 15

const val ACM_FORMATENUMF_WFORMATTAG: Int = 65536

const val ACM_FORMATENUMF_NCHANNELS: Int = 131072

const val ACM_FORMATENUMF_NSAMPLESPERSEC: Int = 262144

const val ACM_FORMATENUMF_WBITSPERSAMPLE: Int = 524288

const val ACM_FORMATENUMF_CONVERT: Int = 1048576

const val ACM_FORMATENUMF_SUGGEST: Int = 2097152

const val ACM_FORMATENUMF_HARDWARE: Int = 4194304

const val ACM_FORMATENUMF_INPUT: Int = 8388608

const val ACM_FORMATENUMF_OUTPUT: Int = 16777216

const val ACM_FORMATSUGGESTF_WFORMATTAG: Int = 65536

const val ACM_FORMATSUGGESTF_NCHANNELS: Int = 131072

const val ACM_FORMATSUGGESTF_NSAMPLESPERSEC: Int = 262144

const val ACM_FORMATSUGGESTF_WBITSPERSAMPLE: Int = 524288

const val ACM_FORMATSUGGESTF_TYPEMASK: Int = 16711680

const val ACMHELPMSGSTRINGA: String = "acmchoose_help"

const val ACMHELPMSGSTRINGW: String = "acmchoose_help"

const val ACMHELPMSGCONTEXTMENUA: String = "acmchoose_contextmenu"

const val ACMHELPMSGCONTEXTMENUW: String = "acmchoose_contextmenu"

const val ACMHELPMSGCONTEXTHELPA: String = "acmchoose_contexthelp"

const val ACMHELPMSGCONTEXTHELPW: String = "acmchoose_contexthelp"

const val ACMHELPMSGSTRING: String = "acmchoose_help"

const val ACMHELPMSGCONTEXTMENU: String = "acmchoose_contextmenu"

const val ACMHELPMSGCONTEXTHELP: String = "acmchoose_contexthelp"

const val MM_ACM_FORMATCHOOSE: UInt = 0x8000u

const val FORMATCHOOSE_MESSAGE: UInt = 0x0u

const val FORMATCHOOSE_FORMATTAG_VERIFY: UInt = 0x0u

const val FORMATCHOOSE_FORMAT_VERIFY: UInt = 0x1u

const val FORMATCHOOSE_CUSTOM_VERIFY: UInt = 0x2u

const val ACMFORMATCHOOSE_STYLEF_SHOWHELP: Int = 4

const val ACMFORMATCHOOSE_STYLEF_ENABLEHOOK: Int = 8

const val ACMFORMATCHOOSE_STYLEF_ENABLETEMPLATE: Int = 16

const val ACMFORMATCHOOSE_STYLEF_ENABLETEMPLATEHANDLE: Int = 32

const val ACMFORMATCHOOSE_STYLEF_INITTOWFXSTRUCT: Int = 64

const val ACMFORMATCHOOSE_STYLEF_CONTEXTHELP: Int = 128

const val ACMFILTERTAGDETAILS_FILTERTAG_CHARS: UInt = 0x30u

const val ACM_FILTERTAGDETAILSF_INDEX: Int = 0

const val ACM_FILTERTAGDETAILSF_FILTERTAG: Int = 1

const val ACM_FILTERTAGDETAILSF_LARGESTSIZE: Int = 2

const val ACM_FILTERTAGDETAILSF_QUERYMASK: Int = 15

const val ACMFILTERDETAILS_FILTER_CHARS: UInt = 0x80u

const val ACM_FILTERDETAILSF_INDEX: Int = 0

const val ACM_FILTERDETAILSF_FILTER: Int = 1

const val ACM_FILTERDETAILSF_QUERYMASK: Int = 15

const val ACM_FILTERENUMF_DWFILTERTAG: Int = 65536

const val MM_ACM_FILTERCHOOSE: UInt = 0x8000u

const val FILTERCHOOSE_MESSAGE: UInt = 0x0u

const val FILTERCHOOSE_FILTERTAG_VERIFY: UInt = 0x0u

const val FILTERCHOOSE_FILTER_VERIFY: UInt = 0x1u

const val FILTERCHOOSE_CUSTOM_VERIFY: UInt = 0x2u

const val ACMFILTERCHOOSE_STYLEF_SHOWHELP: Int = 4

const val ACMFILTERCHOOSE_STYLEF_ENABLEHOOK: Int = 8

const val ACMFILTERCHOOSE_STYLEF_ENABLETEMPLATE: Int = 16

const val ACMFILTERCHOOSE_STYLEF_ENABLETEMPLATEHANDLE: Int = 32

const val ACMFILTERCHOOSE_STYLEF_INITTOFILTERSTRUCT: Int = 64

const val ACMFILTERCHOOSE_STYLEF_CONTEXTHELP: Int = 128

const val ACMSTREAMHEADER_STATUSF_DONE: Int = 65536

const val ACMSTREAMHEADER_STATUSF_PREPARED: Int = 131072

const val ACMSTREAMHEADER_STATUSF_INQUEUE: Int = 1048576

const val ACM_STREAMOPENF_QUERY: UInt = 0x1u

const val ACM_STREAMOPENF_ASYNC: UInt = 0x2u

const val ACM_STREAMOPENF_NONREALTIME: UInt = 0x4u

const val ACM_STREAMSIZEF_SOURCE: Int = 0

const val ACM_STREAMSIZEF_DESTINATION: Int = 1

const val ACM_STREAMSIZEF_QUERYMASK: Int = 15

const val ACM_STREAMCONVERTF_BLOCKALIGN: UInt = 0x4u

const val ACM_STREAMCONVERTF_START: UInt = 0x10u

const val ACM_STREAMCONVERTF_END: UInt = 0x20u

const val SND_RING: Int = 1048576

const val SND_ALIAS_START: UInt = 0x0u

const val ACMDM_DRIVER_NOTIFY: UInt = 0x6001u

const val ACMDM_DRIVER_DETAILS: UInt = 0x600au

const val ACMDM_HARDWARE_WAVE_CAPS_INPUT: UInt = 0x6014u

const val ACMDM_HARDWARE_WAVE_CAPS_OUTPUT: UInt = 0x6015u

const val ACMDM_FORMATTAG_DETAILS: UInt = 0x6019u

const val ACMDM_FORMAT_DETAILS: UInt = 0x601au

const val ACMDM_FORMAT_SUGGEST: UInt = 0x601bu

const val ACMDM_FILTERTAG_DETAILS: UInt = 0x6032u

const val ACMDM_FILTER_DETAILS: UInt = 0x6033u

const val ACMDM_STREAM_OPEN: UInt = 0x604cu

const val ACMDM_STREAM_CLOSE: UInt = 0x604du

const val ACMDM_STREAM_SIZE: UInt = 0x604eu

const val ACMDM_STREAM_CONVERT: UInt = 0x604fu

const val ACMDM_STREAM_RESET: UInt = 0x6050u

const val ACMDM_STREAM_PREPARE: UInt = 0x6051u

const val ACMDM_STREAM_UNPREPARE: UInt = 0x6052u

const val ACMDM_STREAM_UPDATE: UInt = 0x6053u

fun CoRegisterMessageFilter(lpMessageFilter: CPointer<*>?, lplpMessageFilter: CPointer<*>?): Int = proc(procs, 0, "OLE32.dll", "CoRegisterMessageFilter").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpMessageFilter), address(lplpMessageFilter))

fun CoRegisterMessageFilter(lpMessageFilter: CValuesRef<*>?, lplpMessageFilter: CValuesRef<*>?): Int = memScoped { CoRegisterMessageFilter(lpMessageFilter?.getPointer(this), lplpMessageFilter?.getPointer(this)) }

fun sndPlaySoundA(pszSound: CPointer<*>?, fuSound: UInt): Int = proc(procs, 1, "WINMM.dll", "sndPlaySoundA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pszSound), fuSound.toInt())

fun sndPlaySoundA(pszSound: CValuesRef<*>?, fuSound: UInt): Int = memScoped { sndPlaySoundA(pszSound?.getPointer(this), fuSound) }

fun sndPlaySoundW(pszSound: CPointer<*>?, fuSound: UInt): Int = proc(procs, 2, "WINMM.dll", "sndPlaySoundW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pszSound), fuSound.toInt())

fun sndPlaySoundW(pszSound: CValuesRef<*>?, fuSound: UInt): Int = memScoped { sndPlaySoundW(pszSound?.getPointer(this), fuSound) }

fun PlaySoundA(pszSound: CPointer<*>?, hmod: CPointer<*>?, fdwSound: UInt): Int = proc(procs, 3, "WINMM.dll", "PlaySoundA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pszSound), address(hmod), fdwSound.toInt())

fun PlaySoundA(pszSound: CValuesRef<*>?, hmod: CValuesRef<*>?, fdwSound: UInt): Int = memScoped { PlaySoundA(pszSound?.getPointer(this), hmod?.getPointer(this), fdwSound) }

fun PlaySoundW(pszSound: CPointer<*>?, hmod: CPointer<*>?, fdwSound: UInt): Int = proc(procs, 4, "WINMM.dll", "PlaySoundW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pszSound), address(hmod), fdwSound.toInt())

fun PlaySoundW(pszSound: CValuesRef<*>?, hmod: CValuesRef<*>?, fdwSound: UInt): Int = memScoped { PlaySoundW(pszSound?.getPointer(this), hmod?.getPointer(this), fdwSound) }

fun waveOutGetNumDevs(): UInt = proc(procs, 5, "WINMM.dll", "waveOutGetNumDevs").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun waveOutGetDevCapsA(uDeviceID: ULong, pwoc: CPointer<*>?, cbwoc: UInt): UInt = proc(procs, 6, "WINMM.dll", "waveOutGetDevCapsA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(uDeviceID.toLong(), address(pwoc), cbwoc.toInt()).toUInt()

fun waveOutGetDevCapsA(uDeviceID: ULong, pwoc: CValuesRef<*>?, cbwoc: UInt): UInt = memScoped { waveOutGetDevCapsA(uDeviceID, pwoc?.getPointer(this), cbwoc) }

fun waveOutGetDevCapsW(uDeviceID: ULong, pwoc: CPointer<*>?, cbwoc: UInt): UInt = proc(procs, 7, "WINMM.dll", "waveOutGetDevCapsW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(uDeviceID.toLong(), address(pwoc), cbwoc.toInt()).toUInt()

fun waveOutGetDevCapsW(uDeviceID: ULong, pwoc: CValuesRef<*>?, cbwoc: UInt): UInt = memScoped { waveOutGetDevCapsW(uDeviceID, pwoc?.getPointer(this), cbwoc) }

fun waveOutGetVolume(hwo: CPointer<*>?, pdwVolume: CPointer<*>?): UInt = proc(procs, 8, "WINMM.dll", "waveOutGetVolume").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwo), address(pdwVolume)).toUInt()

fun waveOutGetVolume(hwo: CValuesRef<*>?, pdwVolume: CValuesRef<*>?): UInt = memScoped { waveOutGetVolume(hwo?.getPointer(this), pdwVolume?.getPointer(this)) }

fun waveOutSetVolume(hwo: CPointer<*>?, dwVolume: UInt): UInt = proc(procs, 9, "WINMM.dll", "waveOutSetVolume").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hwo), dwVolume.toInt()).toUInt()

fun waveOutSetVolume(hwo: CValuesRef<*>?, dwVolume: UInt): UInt = memScoped { waveOutSetVolume(hwo?.getPointer(this), dwVolume) }

fun waveOutGetErrorTextA(mmrError: UInt, pszText: CPointer<*>?, cchText: UInt): UInt = proc(procs, 10, "WINMM.dll", "waveOutGetErrorTextA").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(mmrError.toInt(), address(pszText), cchText.toInt()).toUInt()

fun waveOutGetErrorTextA(mmrError: UInt, pszText: CValuesRef<*>?, cchText: UInt): UInt = memScoped { waveOutGetErrorTextA(mmrError, pszText?.getPointer(this), cchText) }

fun waveOutGetErrorTextW(mmrError: UInt, pszText: CPointer<*>?, cchText: UInt): UInt = proc(procs, 11, "WINMM.dll", "waveOutGetErrorTextW").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(mmrError.toInt(), address(pszText), cchText.toInt()).toUInt()

fun waveOutGetErrorTextW(mmrError: UInt, pszText: CValuesRef<*>?, cchText: UInt): UInt = memScoped { waveOutGetErrorTextW(mmrError, pszText?.getPointer(this), cchText) }

fun waveOutOpen(phwo: CPointer<*>?, uDeviceID: UInt, pwfx: CPointer<*>?, dwCallback: ULong, dwInstance: ULong, fdwOpen: UInt): UInt = proc(procs, 12, "WINMM.dll", "waveOutOpen").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int) -> Int>>()!!(address(phwo), uDeviceID.toInt(), address(pwfx), dwCallback.toLong(), dwInstance.toLong(), fdwOpen.toInt()).toUInt()

fun waveOutOpen(phwo: CValuesRef<*>?, uDeviceID: UInt, pwfx: CValuesRef<*>?, dwCallback: ULong, dwInstance: ULong, fdwOpen: UInt): UInt = memScoped { waveOutOpen(phwo?.getPointer(this), uDeviceID, pwfx?.getPointer(this), dwCallback, dwInstance, fdwOpen) }

fun waveOutClose(hwo: CPointer<*>?): UInt = proc(procs, 13, "WINMM.dll", "waveOutClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwo)).toUInt()

fun waveOutClose(hwo: CValuesRef<*>?): UInt = memScoped { waveOutClose(hwo?.getPointer(this)) }

fun waveOutPrepareHeader(hwo: CPointer<*>?, pwh: CPointer<*>?, cbwh: UInt): UInt = proc(procs, 14, "WINMM.dll", "waveOutPrepareHeader").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hwo), address(pwh), cbwh.toInt()).toUInt()

fun waveOutPrepareHeader(hwo: CValuesRef<*>?, pwh: CValuesRef<*>?, cbwh: UInt): UInt = memScoped { waveOutPrepareHeader(hwo?.getPointer(this), pwh?.getPointer(this), cbwh) }

fun waveOutUnprepareHeader(hwo: CPointer<*>?, pwh: CPointer<*>?, cbwh: UInt): UInt = proc(procs, 15, "WINMM.dll", "waveOutUnprepareHeader").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hwo), address(pwh), cbwh.toInt()).toUInt()

fun waveOutUnprepareHeader(hwo: CValuesRef<*>?, pwh: CValuesRef<*>?, cbwh: UInt): UInt = memScoped { waveOutUnprepareHeader(hwo?.getPointer(this), pwh?.getPointer(this), cbwh) }

fun waveOutWrite(hwo: CPointer<*>?, pwh: CPointer<*>?, cbwh: UInt): UInt = proc(procs, 16, "WINMM.dll", "waveOutWrite").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hwo), address(pwh), cbwh.toInt()).toUInt()

fun waveOutWrite(hwo: CValuesRef<*>?, pwh: CValuesRef<*>?, cbwh: UInt): UInt = memScoped { waveOutWrite(hwo?.getPointer(this), pwh?.getPointer(this), cbwh) }

fun waveOutPause(hwo: CPointer<*>?): UInt = proc(procs, 17, "WINMM.dll", "waveOutPause").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwo)).toUInt()

fun waveOutPause(hwo: CValuesRef<*>?): UInt = memScoped { waveOutPause(hwo?.getPointer(this)) }

fun waveOutRestart(hwo: CPointer<*>?): UInt = proc(procs, 18, "WINMM.dll", "waveOutRestart").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwo)).toUInt()

fun waveOutRestart(hwo: CValuesRef<*>?): UInt = memScoped { waveOutRestart(hwo?.getPointer(this)) }

fun waveOutReset(hwo: CPointer<*>?): UInt = proc(procs, 19, "WINMM.dll", "waveOutReset").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwo)).toUInt()

fun waveOutReset(hwo: CValuesRef<*>?): UInt = memScoped { waveOutReset(hwo?.getPointer(this)) }

fun waveOutBreakLoop(hwo: CPointer<*>?): UInt = proc(procs, 20, "WINMM.dll", "waveOutBreakLoop").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwo)).toUInt()

fun waveOutBreakLoop(hwo: CValuesRef<*>?): UInt = memScoped { waveOutBreakLoop(hwo?.getPointer(this)) }

fun waveOutGetPosition(hwo: CPointer<*>?, pmmt: CPointer<*>?, cbmmt: UInt): UInt = proc(procs, 21, "WINMM.dll", "waveOutGetPosition").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hwo), address(pmmt), cbmmt.toInt()).toUInt()

fun waveOutGetPosition(hwo: CValuesRef<*>?, pmmt: CValuesRef<*>?, cbmmt: UInt): UInt = memScoped { waveOutGetPosition(hwo?.getPointer(this), pmmt?.getPointer(this), cbmmt) }

fun waveOutGetPitch(hwo: CPointer<*>?, pdwPitch: CPointer<*>?): UInt = proc(procs, 22, "WINMM.dll", "waveOutGetPitch").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwo), address(pdwPitch)).toUInt()

fun waveOutGetPitch(hwo: CValuesRef<*>?, pdwPitch: CValuesRef<*>?): UInt = memScoped { waveOutGetPitch(hwo?.getPointer(this), pdwPitch?.getPointer(this)) }

fun waveOutSetPitch(hwo: CPointer<*>?, dwPitch: UInt): UInt = proc(procs, 23, "WINMM.dll", "waveOutSetPitch").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hwo), dwPitch.toInt()).toUInt()

fun waveOutSetPitch(hwo: CValuesRef<*>?, dwPitch: UInt): UInt = memScoped { waveOutSetPitch(hwo?.getPointer(this), dwPitch) }

fun waveOutGetPlaybackRate(hwo: CPointer<*>?, pdwRate: CPointer<*>?): UInt = proc(procs, 24, "WINMM.dll", "waveOutGetPlaybackRate").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwo), address(pdwRate)).toUInt()

fun waveOutGetPlaybackRate(hwo: CValuesRef<*>?, pdwRate: CValuesRef<*>?): UInt = memScoped { waveOutGetPlaybackRate(hwo?.getPointer(this), pdwRate?.getPointer(this)) }

fun waveOutSetPlaybackRate(hwo: CPointer<*>?, dwRate: UInt): UInt = proc(procs, 25, "WINMM.dll", "waveOutSetPlaybackRate").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hwo), dwRate.toInt()).toUInt()

fun waveOutSetPlaybackRate(hwo: CValuesRef<*>?, dwRate: UInt): UInt = memScoped { waveOutSetPlaybackRate(hwo?.getPointer(this), dwRate) }

fun waveOutGetID(hwo: CPointer<*>?, puDeviceID: CPointer<*>?): UInt = proc(procs, 26, "WINMM.dll", "waveOutGetID").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwo), address(puDeviceID)).toUInt()

fun waveOutGetID(hwo: CValuesRef<*>?, puDeviceID: CValuesRef<*>?): UInt = memScoped { waveOutGetID(hwo?.getPointer(this), puDeviceID?.getPointer(this)) }

fun waveOutMessage(hwo: CPointer<*>?, uMsg: UInt, dw1: ULong, dw2: ULong): UInt = proc(procs, 27, "WINMM.dll", "waveOutMessage").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hwo), uMsg.toInt(), dw1.toLong(), dw2.toLong()).toUInt()

fun waveOutMessage(hwo: CValuesRef<*>?, uMsg: UInt, dw1: ULong, dw2: ULong): UInt = memScoped { waveOutMessage(hwo?.getPointer(this), uMsg, dw1, dw2) }

fun waveInGetNumDevs(): UInt = proc(procs, 28, "WINMM.dll", "waveInGetNumDevs").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun waveInGetDevCapsA(uDeviceID: ULong, pwic: CPointer<*>?, cbwic: UInt): UInt = proc(procs, 29, "WINMM.dll", "waveInGetDevCapsA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(uDeviceID.toLong(), address(pwic), cbwic.toInt()).toUInt()

fun waveInGetDevCapsA(uDeviceID: ULong, pwic: CValuesRef<*>?, cbwic: UInt): UInt = memScoped { waveInGetDevCapsA(uDeviceID, pwic?.getPointer(this), cbwic) }

fun waveInGetDevCapsW(uDeviceID: ULong, pwic: CPointer<*>?, cbwic: UInt): UInt = proc(procs, 30, "WINMM.dll", "waveInGetDevCapsW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(uDeviceID.toLong(), address(pwic), cbwic.toInt()).toUInt()

fun waveInGetDevCapsW(uDeviceID: ULong, pwic: CValuesRef<*>?, cbwic: UInt): UInt = memScoped { waveInGetDevCapsW(uDeviceID, pwic?.getPointer(this), cbwic) }

fun waveInGetErrorTextA(mmrError: UInt, pszText: CPointer<*>?, cchText: UInt): UInt = proc(procs, 31, "WINMM.dll", "waveInGetErrorTextA").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(mmrError.toInt(), address(pszText), cchText.toInt()).toUInt()

fun waveInGetErrorTextA(mmrError: UInt, pszText: CValuesRef<*>?, cchText: UInt): UInt = memScoped { waveInGetErrorTextA(mmrError, pszText?.getPointer(this), cchText) }

fun waveInGetErrorTextW(mmrError: UInt, pszText: CPointer<*>?, cchText: UInt): UInt = proc(procs, 32, "WINMM.dll", "waveInGetErrorTextW").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(mmrError.toInt(), address(pszText), cchText.toInt()).toUInt()

fun waveInGetErrorTextW(mmrError: UInt, pszText: CValuesRef<*>?, cchText: UInt): UInt = memScoped { waveInGetErrorTextW(mmrError, pszText?.getPointer(this), cchText) }

fun waveInOpen(phwi: CPointer<*>?, uDeviceID: UInt, pwfx: CPointer<*>?, dwCallback: ULong, dwInstance: ULong, fdwOpen: UInt): UInt = proc(procs, 33, "WINMM.dll", "waveInOpen").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int) -> Int>>()!!(address(phwi), uDeviceID.toInt(), address(pwfx), dwCallback.toLong(), dwInstance.toLong(), fdwOpen.toInt()).toUInt()

fun waveInOpen(phwi: CValuesRef<*>?, uDeviceID: UInt, pwfx: CValuesRef<*>?, dwCallback: ULong, dwInstance: ULong, fdwOpen: UInt): UInt = memScoped { waveInOpen(phwi?.getPointer(this), uDeviceID, pwfx?.getPointer(this), dwCallback, dwInstance, fdwOpen) }

fun waveInClose(hwi: CPointer<*>?): UInt = proc(procs, 34, "WINMM.dll", "waveInClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwi)).toUInt()

fun waveInClose(hwi: CValuesRef<*>?): UInt = memScoped { waveInClose(hwi?.getPointer(this)) }

fun waveInPrepareHeader(hwi: CPointer<*>?, pwh: CPointer<*>?, cbwh: UInt): UInt = proc(procs, 35, "WINMM.dll", "waveInPrepareHeader").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hwi), address(pwh), cbwh.toInt()).toUInt()

fun waveInPrepareHeader(hwi: CValuesRef<*>?, pwh: CValuesRef<*>?, cbwh: UInt): UInt = memScoped { waveInPrepareHeader(hwi?.getPointer(this), pwh?.getPointer(this), cbwh) }

fun waveInUnprepareHeader(hwi: CPointer<*>?, pwh: CPointer<*>?, cbwh: UInt): UInt = proc(procs, 36, "WINMM.dll", "waveInUnprepareHeader").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hwi), address(pwh), cbwh.toInt()).toUInt()

fun waveInUnprepareHeader(hwi: CValuesRef<*>?, pwh: CValuesRef<*>?, cbwh: UInt): UInt = memScoped { waveInUnprepareHeader(hwi?.getPointer(this), pwh?.getPointer(this), cbwh) }

fun waveInAddBuffer(hwi: CPointer<*>?, pwh: CPointer<*>?, cbwh: UInt): UInt = proc(procs, 37, "WINMM.dll", "waveInAddBuffer").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hwi), address(pwh), cbwh.toInt()).toUInt()

fun waveInAddBuffer(hwi: CValuesRef<*>?, pwh: CValuesRef<*>?, cbwh: UInt): UInt = memScoped { waveInAddBuffer(hwi?.getPointer(this), pwh?.getPointer(this), cbwh) }

fun waveInStart(hwi: CPointer<*>?): UInt = proc(procs, 38, "WINMM.dll", "waveInStart").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwi)).toUInt()

fun waveInStart(hwi: CValuesRef<*>?): UInt = memScoped { waveInStart(hwi?.getPointer(this)) }

fun waveInStop(hwi: CPointer<*>?): UInt = proc(procs, 39, "WINMM.dll", "waveInStop").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwi)).toUInt()

fun waveInStop(hwi: CValuesRef<*>?): UInt = memScoped { waveInStop(hwi?.getPointer(this)) }

fun waveInReset(hwi: CPointer<*>?): UInt = proc(procs, 40, "WINMM.dll", "waveInReset").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwi)).toUInt()

fun waveInReset(hwi: CValuesRef<*>?): UInt = memScoped { waveInReset(hwi?.getPointer(this)) }

fun waveInGetPosition(hwi: CPointer<*>?, pmmt: CPointer<*>?, cbmmt: UInt): UInt = proc(procs, 41, "WINMM.dll", "waveInGetPosition").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hwi), address(pmmt), cbmmt.toInt()).toUInt()

fun waveInGetPosition(hwi: CValuesRef<*>?, pmmt: CValuesRef<*>?, cbmmt: UInt): UInt = memScoped { waveInGetPosition(hwi?.getPointer(this), pmmt?.getPointer(this), cbmmt) }

fun waveInGetID(hwi: CPointer<*>?, puDeviceID: CPointer<*>?): UInt = proc(procs, 42, "WINMM.dll", "waveInGetID").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwi), address(puDeviceID)).toUInt()

fun waveInGetID(hwi: CValuesRef<*>?, puDeviceID: CValuesRef<*>?): UInt = memScoped { waveInGetID(hwi?.getPointer(this), puDeviceID?.getPointer(this)) }

fun waveInMessage(hwi: CPointer<*>?, uMsg: UInt, dw1: ULong, dw2: ULong): UInt = proc(procs, 43, "WINMM.dll", "waveInMessage").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hwi), uMsg.toInt(), dw1.toLong(), dw2.toLong()).toUInt()

fun waveInMessage(hwi: CValuesRef<*>?, uMsg: UInt, dw1: ULong, dw2: ULong): UInt = memScoped { waveInMessage(hwi?.getPointer(this), uMsg, dw1, dw2) }

fun midiOutGetNumDevs(): UInt = proc(procs, 44, "WINMM.dll", "midiOutGetNumDevs").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun midiStreamOpen(phms: CPointer<*>?, puDeviceID: CPointer<*>?, cMidi: UInt, dwCallback: ULong, dwInstance: ULong, fdwOpen: UInt): UInt = proc(procs, 45, "WINMM.dll", "midiStreamOpen").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(phms), address(puDeviceID), cMidi.toInt(), dwCallback.toLong(), dwInstance.toLong(), fdwOpen.toInt()).toUInt()

fun midiStreamOpen(phms: CValuesRef<*>?, puDeviceID: CValuesRef<*>?, cMidi: UInt, dwCallback: ULong, dwInstance: ULong, fdwOpen: UInt): UInt = memScoped { midiStreamOpen(phms?.getPointer(this), puDeviceID?.getPointer(this), cMidi, dwCallback, dwInstance, fdwOpen) }

fun midiStreamClose(hms: CPointer<*>?): UInt = proc(procs, 46, "WINMM.dll", "midiStreamClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(hms)).toUInt()

fun midiStreamClose(hms: CValuesRef<*>?): UInt = memScoped { midiStreamClose(hms?.getPointer(this)) }

fun midiStreamProperty(hms: CPointer<*>?, lppropdata: CPointer<*>?, dwProperty: UInt): UInt = proc(procs, 47, "WINMM.dll", "midiStreamProperty").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hms), address(lppropdata), dwProperty.toInt()).toUInt()

fun midiStreamProperty(hms: CValuesRef<*>?, lppropdata: CValuesRef<*>?, dwProperty: UInt): UInt = memScoped { midiStreamProperty(hms?.getPointer(this), lppropdata?.getPointer(this), dwProperty) }

fun midiStreamPosition(hms: CPointer<*>?, lpmmt: CPointer<*>?, cbmmt: UInt): UInt = proc(procs, 48, "WINMM.dll", "midiStreamPosition").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hms), address(lpmmt), cbmmt.toInt()).toUInt()

fun midiStreamPosition(hms: CValuesRef<*>?, lpmmt: CValuesRef<*>?, cbmmt: UInt): UInt = memScoped { midiStreamPosition(hms?.getPointer(this), lpmmt?.getPointer(this), cbmmt) }

fun midiStreamOut(hms: CPointer<*>?, pmh: CPointer<*>?, cbmh: UInt): UInt = proc(procs, 49, "WINMM.dll", "midiStreamOut").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hms), address(pmh), cbmh.toInt()).toUInt()

fun midiStreamOut(hms: CValuesRef<*>?, pmh: CValuesRef<*>?, cbmh: UInt): UInt = memScoped { midiStreamOut(hms?.getPointer(this), pmh?.getPointer(this), cbmh) }

fun midiStreamPause(hms: CPointer<*>?): UInt = proc(procs, 50, "WINMM.dll", "midiStreamPause").toCPointer<CFunction<(Long) -> Int>>()!!(address(hms)).toUInt()

fun midiStreamPause(hms: CValuesRef<*>?): UInt = memScoped { midiStreamPause(hms?.getPointer(this)) }

fun midiStreamRestart(hms: CPointer<*>?): UInt = proc(procs, 51, "WINMM.dll", "midiStreamRestart").toCPointer<CFunction<(Long) -> Int>>()!!(address(hms)).toUInt()

fun midiStreamRestart(hms: CValuesRef<*>?): UInt = memScoped { midiStreamRestart(hms?.getPointer(this)) }

fun midiStreamStop(hms: CPointer<*>?): UInt = proc(procs, 52, "WINMM.dll", "midiStreamStop").toCPointer<CFunction<(Long) -> Int>>()!!(address(hms)).toUInt()

fun midiStreamStop(hms: CValuesRef<*>?): UInt = memScoped { midiStreamStop(hms?.getPointer(this)) }

fun midiConnect(hmi: CPointer<*>?, hmo: CPointer<*>?, pReserved: CPointer<*>?): UInt = proc(procs, 53, "WINMM.dll", "midiConnect").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hmi), address(hmo), address(pReserved)).toUInt()

fun midiConnect(hmi: CValuesRef<*>?, hmo: CValuesRef<*>?, pReserved: CValuesRef<*>?): UInt = memScoped { midiConnect(hmi?.getPointer(this), hmo?.getPointer(this), pReserved?.getPointer(this)) }

fun midiDisconnect(hmi: CPointer<*>?, hmo: CPointer<*>?, pReserved: CPointer<*>?): UInt = proc(procs, 54, "WINMM.dll", "midiDisconnect").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hmi), address(hmo), address(pReserved)).toUInt()

fun midiDisconnect(hmi: CValuesRef<*>?, hmo: CValuesRef<*>?, pReserved: CValuesRef<*>?): UInt = memScoped { midiDisconnect(hmi?.getPointer(this), hmo?.getPointer(this), pReserved?.getPointer(this)) }

fun midiOutGetDevCapsA(uDeviceID: ULong, pmoc: CPointer<*>?, cbmoc: UInt): UInt = proc(procs, 55, "WINMM.dll", "midiOutGetDevCapsA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(uDeviceID.toLong(), address(pmoc), cbmoc.toInt()).toUInt()

fun midiOutGetDevCapsA(uDeviceID: ULong, pmoc: CValuesRef<*>?, cbmoc: UInt): UInt = memScoped { midiOutGetDevCapsA(uDeviceID, pmoc?.getPointer(this), cbmoc) }

fun midiOutGetDevCapsW(uDeviceID: ULong, pmoc: CPointer<*>?, cbmoc: UInt): UInt = proc(procs, 56, "WINMM.dll", "midiOutGetDevCapsW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(uDeviceID.toLong(), address(pmoc), cbmoc.toInt()).toUInt()

fun midiOutGetDevCapsW(uDeviceID: ULong, pmoc: CValuesRef<*>?, cbmoc: UInt): UInt = memScoped { midiOutGetDevCapsW(uDeviceID, pmoc?.getPointer(this), cbmoc) }

fun midiOutGetVolume(hmo: CPointer<*>?, pdwVolume: CPointer<*>?): UInt = proc(procs, 57, "WINMM.dll", "midiOutGetVolume").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hmo), address(pdwVolume)).toUInt()

fun midiOutGetVolume(hmo: CValuesRef<*>?, pdwVolume: CValuesRef<*>?): UInt = memScoped { midiOutGetVolume(hmo?.getPointer(this), pdwVolume?.getPointer(this)) }

fun midiOutSetVolume(hmo: CPointer<*>?, dwVolume: UInt): UInt = proc(procs, 58, "WINMM.dll", "midiOutSetVolume").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hmo), dwVolume.toInt()).toUInt()

fun midiOutSetVolume(hmo: CValuesRef<*>?, dwVolume: UInt): UInt = memScoped { midiOutSetVolume(hmo?.getPointer(this), dwVolume) }

fun midiOutGetErrorTextA(mmrError: UInt, pszText: CPointer<*>?, cchText: UInt): UInt = proc(procs, 59, "WINMM.dll", "midiOutGetErrorTextA").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(mmrError.toInt(), address(pszText), cchText.toInt()).toUInt()

fun midiOutGetErrorTextA(mmrError: UInt, pszText: CValuesRef<*>?, cchText: UInt): UInt = memScoped { midiOutGetErrorTextA(mmrError, pszText?.getPointer(this), cchText) }

fun midiOutGetErrorTextW(mmrError: UInt, pszText: CPointer<*>?, cchText: UInt): UInt = proc(procs, 60, "WINMM.dll", "midiOutGetErrorTextW").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(mmrError.toInt(), address(pszText), cchText.toInt()).toUInt()

fun midiOutGetErrorTextW(mmrError: UInt, pszText: CValuesRef<*>?, cchText: UInt): UInt = memScoped { midiOutGetErrorTextW(mmrError, pszText?.getPointer(this), cchText) }

fun midiOutOpen(phmo: CPointer<*>?, uDeviceID: UInt, dwCallback: ULong, dwInstance: ULong, fdwOpen: UInt): UInt = proc(procs, 61, "WINMM.dll", "midiOutOpen").toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(phmo), uDeviceID.toInt(), dwCallback.toLong(), dwInstance.toLong(), fdwOpen.toInt()).toUInt()

fun midiOutOpen(phmo: CValuesRef<*>?, uDeviceID: UInt, dwCallback: ULong, dwInstance: ULong, fdwOpen: UInt): UInt = memScoped { midiOutOpen(phmo?.getPointer(this), uDeviceID, dwCallback, dwInstance, fdwOpen) }

fun midiOutClose(hmo: CPointer<*>?): UInt = proc(procs, 62, "WINMM.dll", "midiOutClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(hmo)).toUInt()

fun midiOutClose(hmo: CValuesRef<*>?): UInt = memScoped { midiOutClose(hmo?.getPointer(this)) }

fun midiOutPrepareHeader(hmo: CPointer<*>?, pmh: CPointer<*>?, cbmh: UInt): UInt = proc(procs, 63, "WINMM.dll", "midiOutPrepareHeader").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hmo), address(pmh), cbmh.toInt()).toUInt()

fun midiOutPrepareHeader(hmo: CValuesRef<*>?, pmh: CValuesRef<*>?, cbmh: UInt): UInt = memScoped { midiOutPrepareHeader(hmo?.getPointer(this), pmh?.getPointer(this), cbmh) }

fun midiOutUnprepareHeader(hmo: CPointer<*>?, pmh: CPointer<*>?, cbmh: UInt): UInt = proc(procs, 64, "WINMM.dll", "midiOutUnprepareHeader").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hmo), address(pmh), cbmh.toInt()).toUInt()

fun midiOutUnprepareHeader(hmo: CValuesRef<*>?, pmh: CValuesRef<*>?, cbmh: UInt): UInt = memScoped { midiOutUnprepareHeader(hmo?.getPointer(this), pmh?.getPointer(this), cbmh) }

fun midiOutShortMsg(hmo: CPointer<*>?, dwMsg: UInt): UInt = proc(procs, 65, "WINMM.dll", "midiOutShortMsg").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hmo), dwMsg.toInt()).toUInt()

fun midiOutShortMsg(hmo: CValuesRef<*>?, dwMsg: UInt): UInt = memScoped { midiOutShortMsg(hmo?.getPointer(this), dwMsg) }

fun midiOutLongMsg(hmo: CPointer<*>?, pmh: CPointer<*>?, cbmh: UInt): UInt = proc(procs, 66, "WINMM.dll", "midiOutLongMsg").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hmo), address(pmh), cbmh.toInt()).toUInt()

fun midiOutLongMsg(hmo: CValuesRef<*>?, pmh: CValuesRef<*>?, cbmh: UInt): UInt = memScoped { midiOutLongMsg(hmo?.getPointer(this), pmh?.getPointer(this), cbmh) }

fun midiOutReset(hmo: CPointer<*>?): UInt = proc(procs, 67, "WINMM.dll", "midiOutReset").toCPointer<CFunction<(Long) -> Int>>()!!(address(hmo)).toUInt()

fun midiOutReset(hmo: CValuesRef<*>?): UInt = memScoped { midiOutReset(hmo?.getPointer(this)) }

fun midiOutCachePatches(hmo: CPointer<*>?, uBank: UInt, pwpa: CPointer<*>?, fuCache: UInt): UInt = proc(procs, 68, "WINMM.dll", "midiOutCachePatches").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hmo), uBank.toInt(), address(pwpa), fuCache.toInt()).toUInt()

fun midiOutCachePatches(hmo: CValuesRef<*>?, uBank: UInt, pwpa: CValuesRef<*>?, fuCache: UInt): UInt = memScoped { midiOutCachePatches(hmo?.getPointer(this), uBank, pwpa?.getPointer(this), fuCache) }

fun midiOutCacheDrumPatches(hmo: CPointer<*>?, uPatch: UInt, pwkya: CPointer<*>?, fuCache: UInt): UInt = proc(procs, 69, "WINMM.dll", "midiOutCacheDrumPatches").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hmo), uPatch.toInt(), address(pwkya), fuCache.toInt()).toUInt()

fun midiOutCacheDrumPatches(hmo: CValuesRef<*>?, uPatch: UInt, pwkya: CValuesRef<*>?, fuCache: UInt): UInt = memScoped { midiOutCacheDrumPatches(hmo?.getPointer(this), uPatch, pwkya?.getPointer(this), fuCache) }

fun midiOutGetID(hmo: CPointer<*>?, puDeviceID: CPointer<*>?): UInt = proc(procs, 70, "WINMM.dll", "midiOutGetID").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hmo), address(puDeviceID)).toUInt()

fun midiOutGetID(hmo: CValuesRef<*>?, puDeviceID: CValuesRef<*>?): UInt = memScoped { midiOutGetID(hmo?.getPointer(this), puDeviceID?.getPointer(this)) }

fun midiOutMessage(hmo: CPointer<*>?, uMsg: UInt, dw1: ULong, dw2: ULong): UInt = proc(procs, 71, "WINMM.dll", "midiOutMessage").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hmo), uMsg.toInt(), dw1.toLong(), dw2.toLong()).toUInt()

fun midiOutMessage(hmo: CValuesRef<*>?, uMsg: UInt, dw1: ULong, dw2: ULong): UInt = memScoped { midiOutMessage(hmo?.getPointer(this), uMsg, dw1, dw2) }

fun midiInGetNumDevs(): UInt = proc(procs, 72, "WINMM.dll", "midiInGetNumDevs").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun midiInGetDevCapsA(uDeviceID: ULong, pmic: CPointer<*>?, cbmic: UInt): UInt = proc(procs, 73, "WINMM.dll", "midiInGetDevCapsA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(uDeviceID.toLong(), address(pmic), cbmic.toInt()).toUInt()

fun midiInGetDevCapsA(uDeviceID: ULong, pmic: CValuesRef<*>?, cbmic: UInt): UInt = memScoped { midiInGetDevCapsA(uDeviceID, pmic?.getPointer(this), cbmic) }

fun midiInGetDevCapsW(uDeviceID: ULong, pmic: CPointer<*>?, cbmic: UInt): UInt = proc(procs, 74, "WINMM.dll", "midiInGetDevCapsW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(uDeviceID.toLong(), address(pmic), cbmic.toInt()).toUInt()

fun midiInGetDevCapsW(uDeviceID: ULong, pmic: CValuesRef<*>?, cbmic: UInt): UInt = memScoped { midiInGetDevCapsW(uDeviceID, pmic?.getPointer(this), cbmic) }

fun midiInGetErrorTextA(mmrError: UInt, pszText: CPointer<*>?, cchText: UInt): UInt = proc(procs, 75, "WINMM.dll", "midiInGetErrorTextA").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(mmrError.toInt(), address(pszText), cchText.toInt()).toUInt()

fun midiInGetErrorTextA(mmrError: UInt, pszText: CValuesRef<*>?, cchText: UInt): UInt = memScoped { midiInGetErrorTextA(mmrError, pszText?.getPointer(this), cchText) }

fun midiInGetErrorTextW(mmrError: UInt, pszText: CPointer<*>?, cchText: UInt): UInt = proc(procs, 76, "WINMM.dll", "midiInGetErrorTextW").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(mmrError.toInt(), address(pszText), cchText.toInt()).toUInt()

fun midiInGetErrorTextW(mmrError: UInt, pszText: CValuesRef<*>?, cchText: UInt): UInt = memScoped { midiInGetErrorTextW(mmrError, pszText?.getPointer(this), cchText) }

fun midiInOpen(phmi: CPointer<*>?, uDeviceID: UInt, dwCallback: ULong, dwInstance: ULong, fdwOpen: UInt): UInt = proc(procs, 77, "WINMM.dll", "midiInOpen").toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(phmi), uDeviceID.toInt(), dwCallback.toLong(), dwInstance.toLong(), fdwOpen.toInt()).toUInt()

fun midiInOpen(phmi: CValuesRef<*>?, uDeviceID: UInt, dwCallback: ULong, dwInstance: ULong, fdwOpen: UInt): UInt = memScoped { midiInOpen(phmi?.getPointer(this), uDeviceID, dwCallback, dwInstance, fdwOpen) }

fun midiInClose(hmi: CPointer<*>?): UInt = proc(procs, 78, "WINMM.dll", "midiInClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(hmi)).toUInt()

fun midiInClose(hmi: CValuesRef<*>?): UInt = memScoped { midiInClose(hmi?.getPointer(this)) }

fun midiInPrepareHeader(hmi: CPointer<*>?, pmh: CPointer<*>?, cbmh: UInt): UInt = proc(procs, 79, "WINMM.dll", "midiInPrepareHeader").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hmi), address(pmh), cbmh.toInt()).toUInt()

fun midiInPrepareHeader(hmi: CValuesRef<*>?, pmh: CValuesRef<*>?, cbmh: UInt): UInt = memScoped { midiInPrepareHeader(hmi?.getPointer(this), pmh?.getPointer(this), cbmh) }

fun midiInUnprepareHeader(hmi: CPointer<*>?, pmh: CPointer<*>?, cbmh: UInt): UInt = proc(procs, 80, "WINMM.dll", "midiInUnprepareHeader").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hmi), address(pmh), cbmh.toInt()).toUInt()

fun midiInUnprepareHeader(hmi: CValuesRef<*>?, pmh: CValuesRef<*>?, cbmh: UInt): UInt = memScoped { midiInUnprepareHeader(hmi?.getPointer(this), pmh?.getPointer(this), cbmh) }

fun midiInAddBuffer(hmi: CPointer<*>?, pmh: CPointer<*>?, cbmh: UInt): UInt = proc(procs, 81, "WINMM.dll", "midiInAddBuffer").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hmi), address(pmh), cbmh.toInt()).toUInt()

fun midiInAddBuffer(hmi: CValuesRef<*>?, pmh: CValuesRef<*>?, cbmh: UInt): UInt = memScoped { midiInAddBuffer(hmi?.getPointer(this), pmh?.getPointer(this), cbmh) }

fun midiInStart(hmi: CPointer<*>?): UInt = proc(procs, 82, "WINMM.dll", "midiInStart").toCPointer<CFunction<(Long) -> Int>>()!!(address(hmi)).toUInt()

fun midiInStart(hmi: CValuesRef<*>?): UInt = memScoped { midiInStart(hmi?.getPointer(this)) }

fun midiInStop(hmi: CPointer<*>?): UInt = proc(procs, 83, "WINMM.dll", "midiInStop").toCPointer<CFunction<(Long) -> Int>>()!!(address(hmi)).toUInt()

fun midiInStop(hmi: CValuesRef<*>?): UInt = memScoped { midiInStop(hmi?.getPointer(this)) }

fun midiInReset(hmi: CPointer<*>?): UInt = proc(procs, 84, "WINMM.dll", "midiInReset").toCPointer<CFunction<(Long) -> Int>>()!!(address(hmi)).toUInt()

fun midiInReset(hmi: CValuesRef<*>?): UInt = memScoped { midiInReset(hmi?.getPointer(this)) }

fun midiInGetID(hmi: CPointer<*>?, puDeviceID: CPointer<*>?): UInt = proc(procs, 85, "WINMM.dll", "midiInGetID").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hmi), address(puDeviceID)).toUInt()

fun midiInGetID(hmi: CValuesRef<*>?, puDeviceID: CValuesRef<*>?): UInt = memScoped { midiInGetID(hmi?.getPointer(this), puDeviceID?.getPointer(this)) }

fun midiInMessage(hmi: CPointer<*>?, uMsg: UInt, dw1: ULong, dw2: ULong): UInt = proc(procs, 86, "WINMM.dll", "midiInMessage").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hmi), uMsg.toInt(), dw1.toLong(), dw2.toLong()).toUInt()

fun midiInMessage(hmi: CValuesRef<*>?, uMsg: UInt, dw1: ULong, dw2: ULong): UInt = memScoped { midiInMessage(hmi?.getPointer(this), uMsg, dw1, dw2) }

fun auxGetNumDevs(): UInt = proc(procs, 87, "WINMM.dll", "auxGetNumDevs").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun auxGetDevCapsA(uDeviceID: ULong, pac: CPointer<*>?, cbac: UInt): UInt = proc(procs, 88, "WINMM.dll", "auxGetDevCapsA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(uDeviceID.toLong(), address(pac), cbac.toInt()).toUInt()

fun auxGetDevCapsA(uDeviceID: ULong, pac: CValuesRef<*>?, cbac: UInt): UInt = memScoped { auxGetDevCapsA(uDeviceID, pac?.getPointer(this), cbac) }

fun auxGetDevCapsW(uDeviceID: ULong, pac: CPointer<*>?, cbac: UInt): UInt = proc(procs, 89, "WINMM.dll", "auxGetDevCapsW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(uDeviceID.toLong(), address(pac), cbac.toInt()).toUInt()

fun auxGetDevCapsW(uDeviceID: ULong, pac: CValuesRef<*>?, cbac: UInt): UInt = memScoped { auxGetDevCapsW(uDeviceID, pac?.getPointer(this), cbac) }

fun auxSetVolume(uDeviceID: UInt, dwVolume: UInt): UInt = proc(procs, 90, "WINMM.dll", "auxSetVolume").toCPointer<CFunction<(Int, Int) -> Int>>()!!(uDeviceID.toInt(), dwVolume.toInt()).toUInt()

fun auxGetVolume(uDeviceID: UInt, pdwVolume: CPointer<*>?): UInt = proc(procs, 91, "WINMM.dll", "auxGetVolume").toCPointer<CFunction<(Int, Long) -> Int>>()!!(uDeviceID.toInt(), address(pdwVolume)).toUInt()

fun auxGetVolume(uDeviceID: UInt, pdwVolume: CValuesRef<*>?): UInt = memScoped { auxGetVolume(uDeviceID, pdwVolume?.getPointer(this)) }

fun auxOutMessage(uDeviceID: UInt, uMsg: UInt, dw1: ULong, dw2: ULong): UInt = proc(procs, 92, "WINMM.dll", "auxOutMessage").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(uDeviceID.toInt(), uMsg.toInt(), dw1.toLong(), dw2.toLong()).toUInt()

fun mixerGetNumDevs(): UInt = proc(procs, 93, "WINMM.dll", "mixerGetNumDevs").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun mixerGetDevCapsA(uMxId: ULong, pmxcaps: CPointer<*>?, cbmxcaps: UInt): UInt = proc(procs, 94, "WINMM.dll", "mixerGetDevCapsA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(uMxId.toLong(), address(pmxcaps), cbmxcaps.toInt()).toUInt()

fun mixerGetDevCapsA(uMxId: ULong, pmxcaps: CValuesRef<*>?, cbmxcaps: UInt): UInt = memScoped { mixerGetDevCapsA(uMxId, pmxcaps?.getPointer(this), cbmxcaps) }

fun mixerGetDevCapsW(uMxId: ULong, pmxcaps: CPointer<*>?, cbmxcaps: UInt): UInt = proc(procs, 95, "WINMM.dll", "mixerGetDevCapsW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(uMxId.toLong(), address(pmxcaps), cbmxcaps.toInt()).toUInt()

fun mixerGetDevCapsW(uMxId: ULong, pmxcaps: CValuesRef<*>?, cbmxcaps: UInt): UInt = memScoped { mixerGetDevCapsW(uMxId, pmxcaps?.getPointer(this), cbmxcaps) }

fun mixerOpen(phmx: CPointer<*>?, uMxId: UInt, dwCallback: ULong, dwInstance: ULong, fdwOpen: UInt): UInt = proc(procs, 96, "WINMM.dll", "mixerOpen").toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(phmx), uMxId.toInt(), dwCallback.toLong(), dwInstance.toLong(), fdwOpen.toInt()).toUInt()

fun mixerOpen(phmx: CValuesRef<*>?, uMxId: UInt, dwCallback: ULong, dwInstance: ULong, fdwOpen: UInt): UInt = memScoped { mixerOpen(phmx?.getPointer(this), uMxId, dwCallback, dwInstance, fdwOpen) }

fun mixerClose(hmx: CPointer<*>?): UInt = proc(procs, 97, "WINMM.dll", "mixerClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(hmx)).toUInt()

fun mixerClose(hmx: CValuesRef<*>?): UInt = memScoped { mixerClose(hmx?.getPointer(this)) }

fun mixerMessage(hmx: CPointer<*>?, uMsg: UInt, dwParam1: ULong, dwParam2: ULong): UInt = proc(procs, 98, "WINMM.dll", "mixerMessage").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hmx), uMsg.toInt(), dwParam1.toLong(), dwParam2.toLong()).toUInt()

fun mixerMessage(hmx: CValuesRef<*>?, uMsg: UInt, dwParam1: ULong, dwParam2: ULong): UInt = memScoped { mixerMessage(hmx?.getPointer(this), uMsg, dwParam1, dwParam2) }

fun mixerGetLineInfoA(hmxobj: CPointer<*>?, pmxl: CPointer<*>?, fdwInfo: UInt): UInt = proc(procs, 99, "WINMM.dll", "mixerGetLineInfoA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hmxobj), address(pmxl), fdwInfo.toInt()).toUInt()

fun mixerGetLineInfoA(hmxobj: CValuesRef<*>?, pmxl: CValuesRef<*>?, fdwInfo: UInt): UInt = memScoped { mixerGetLineInfoA(hmxobj?.getPointer(this), pmxl?.getPointer(this), fdwInfo) }

fun mixerGetLineInfoW(hmxobj: CPointer<*>?, pmxl: CPointer<*>?, fdwInfo: UInt): UInt = proc(procs, 100, "WINMM.dll", "mixerGetLineInfoW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hmxobj), address(pmxl), fdwInfo.toInt()).toUInt()

fun mixerGetLineInfoW(hmxobj: CValuesRef<*>?, pmxl: CValuesRef<*>?, fdwInfo: UInt): UInt = memScoped { mixerGetLineInfoW(hmxobj?.getPointer(this), pmxl?.getPointer(this), fdwInfo) }

fun mixerGetID(hmxobj: CPointer<*>?, puMxId: CPointer<*>?, fdwId: UInt): UInt = proc(procs, 101, "WINMM.dll", "mixerGetID").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hmxobj), address(puMxId), fdwId.toInt()).toUInt()

fun mixerGetID(hmxobj: CValuesRef<*>?, puMxId: CValuesRef<*>?, fdwId: UInt): UInt = memScoped { mixerGetID(hmxobj?.getPointer(this), puMxId?.getPointer(this), fdwId) }

fun mixerGetLineControlsA(hmxobj: CPointer<*>?, pmxlc: CPointer<*>?, fdwControls: UInt): UInt = proc(procs, 102, "WINMM.dll", "mixerGetLineControlsA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hmxobj), address(pmxlc), fdwControls.toInt()).toUInt()

fun mixerGetLineControlsA(hmxobj: CValuesRef<*>?, pmxlc: CValuesRef<*>?, fdwControls: UInt): UInt = memScoped { mixerGetLineControlsA(hmxobj?.getPointer(this), pmxlc?.getPointer(this), fdwControls) }

fun mixerGetLineControlsW(hmxobj: CPointer<*>?, pmxlc: CPointer<*>?, fdwControls: UInt): UInt = proc(procs, 103, "WINMM.dll", "mixerGetLineControlsW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hmxobj), address(pmxlc), fdwControls.toInt()).toUInt()

fun mixerGetLineControlsW(hmxobj: CValuesRef<*>?, pmxlc: CValuesRef<*>?, fdwControls: UInt): UInt = memScoped { mixerGetLineControlsW(hmxobj?.getPointer(this), pmxlc?.getPointer(this), fdwControls) }

fun mixerGetControlDetailsA(hmxobj: CPointer<*>?, pmxcd: CPointer<*>?, fdwDetails: UInt): UInt = proc(procs, 104, "WINMM.dll", "mixerGetControlDetailsA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hmxobj), address(pmxcd), fdwDetails.toInt()).toUInt()

fun mixerGetControlDetailsA(hmxobj: CValuesRef<*>?, pmxcd: CValuesRef<*>?, fdwDetails: UInt): UInt = memScoped { mixerGetControlDetailsA(hmxobj?.getPointer(this), pmxcd?.getPointer(this), fdwDetails) }

fun mixerGetControlDetailsW(hmxobj: CPointer<*>?, pmxcd: CPointer<*>?, fdwDetails: UInt): UInt = proc(procs, 105, "WINMM.dll", "mixerGetControlDetailsW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hmxobj), address(pmxcd), fdwDetails.toInt()).toUInt()

fun mixerGetControlDetailsW(hmxobj: CValuesRef<*>?, pmxcd: CValuesRef<*>?, fdwDetails: UInt): UInt = memScoped { mixerGetControlDetailsW(hmxobj?.getPointer(this), pmxcd?.getPointer(this), fdwDetails) }

fun mixerSetControlDetails(hmxobj: CPointer<*>?, pmxcd: CPointer<*>?, fdwDetails: UInt): UInt = proc(procs, 106, "WINMM.dll", "mixerSetControlDetails").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hmxobj), address(pmxcd), fdwDetails.toInt()).toUInt()

fun mixerSetControlDetails(hmxobj: CValuesRef<*>?, pmxcd: CValuesRef<*>?, fdwDetails: UInt): UInt = memScoped { mixerSetControlDetails(hmxobj?.getPointer(this), pmxcd?.getPointer(this), fdwDetails) }

fun ActivateAudioInterfaceAsync(deviceInterfacePath: CPointer<*>?, riid: CPointer<*>?, activationParams: CPointer<*>?, completionHandler: CPointer<*>?, activationOperation: CPointer<*>?): Int = proc(procs, 107, "MMDevAPI.dll", "ActivateAudioInterfaceAsync").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(deviceInterfacePath), address(riid), address(activationParams), address(completionHandler), address(activationOperation))

fun ActivateAudioInterfaceAsync(deviceInterfacePath: CValuesRef<*>?, riid: CValuesRef<*>?, activationParams: CValuesRef<*>?, completionHandler: CValuesRef<*>?, activationOperation: CValuesRef<*>?): Int = memScoped { ActivateAudioInterfaceAsync(deviceInterfacePath?.getPointer(this), riid?.getPointer(this), activationParams?.getPointer(this), completionHandler?.getPointer(this), activationOperation?.getPointer(this)) }

fun CreateRenderAudioStateMonitor(audioStateMonitor: CPointer<*>?): Int = proc(procs, 108, "Windows.Media.MediaControl.dll", "CreateRenderAudioStateMonitor").toCPointer<CFunction<(Long) -> Int>>()!!(address(audioStateMonitor))

fun CreateRenderAudioStateMonitor(audioStateMonitor: CValuesRef<*>?): Int = memScoped { CreateRenderAudioStateMonitor(audioStateMonitor?.getPointer(this)) }

fun CreateRenderAudioStateMonitorForCategory(category: Int, audioStateMonitor: CPointer<*>?): Int = proc(procs, 109, "Windows.Media.MediaControl.dll", "CreateRenderAudioStateMonitorForCategory").toCPointer<CFunction<(Int, Long) -> Int>>()!!(category, address(audioStateMonitor))

fun CreateRenderAudioStateMonitorForCategory(category: Int, audioStateMonitor: CValuesRef<*>?): Int = memScoped { CreateRenderAudioStateMonitorForCategory(category, audioStateMonitor?.getPointer(this)) }

fun CreateRenderAudioStateMonitorForCategoryAndDeviceRole(category: Int, role: Int, audioStateMonitor: CPointer<*>?): Int = proc(procs, 110, "Windows.Media.MediaControl.dll", "CreateRenderAudioStateMonitorForCategoryAndDeviceRole").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(category, role, address(audioStateMonitor))

fun CreateRenderAudioStateMonitorForCategoryAndDeviceRole(category: Int, role: Int, audioStateMonitor: CValuesRef<*>?): Int = memScoped { CreateRenderAudioStateMonitorForCategoryAndDeviceRole(category, role, audioStateMonitor?.getPointer(this)) }

fun CreateRenderAudioStateMonitorForCategoryAndDeviceId(category: Int, deviceId: CPointer<*>?, audioStateMonitor: CPointer<*>?): Int = proc(procs, 111, "Windows.Media.MediaControl.dll", "CreateRenderAudioStateMonitorForCategoryAndDeviceId").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(category, address(deviceId), address(audioStateMonitor))

fun CreateRenderAudioStateMonitorForCategoryAndDeviceId(category: Int, deviceId: CValuesRef<*>?, audioStateMonitor: CValuesRef<*>?): Int = memScoped { CreateRenderAudioStateMonitorForCategoryAndDeviceId(category, deviceId?.getPointer(this), audioStateMonitor?.getPointer(this)) }

fun CreateCaptureAudioStateMonitor(audioStateMonitor: CPointer<*>?): Int = proc(procs, 112, "Windows.Media.MediaControl.dll", "CreateCaptureAudioStateMonitor").toCPointer<CFunction<(Long) -> Int>>()!!(address(audioStateMonitor))

fun CreateCaptureAudioStateMonitor(audioStateMonitor: CValuesRef<*>?): Int = memScoped { CreateCaptureAudioStateMonitor(audioStateMonitor?.getPointer(this)) }

fun CreateCaptureAudioStateMonitorForCategory(category: Int, audioStateMonitor: CPointer<*>?): Int = proc(procs, 113, "Windows.Media.MediaControl.dll", "CreateCaptureAudioStateMonitorForCategory").toCPointer<CFunction<(Int, Long) -> Int>>()!!(category, address(audioStateMonitor))

fun CreateCaptureAudioStateMonitorForCategory(category: Int, audioStateMonitor: CValuesRef<*>?): Int = memScoped { CreateCaptureAudioStateMonitorForCategory(category, audioStateMonitor?.getPointer(this)) }

fun CreateCaptureAudioStateMonitorForCategoryAndDeviceRole(category: Int, role: Int, audioStateMonitor: CPointer<*>?): Int = proc(procs, 114, "Windows.Media.MediaControl.dll", "CreateCaptureAudioStateMonitorForCategoryAndDeviceRole").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(category, role, address(audioStateMonitor))

fun CreateCaptureAudioStateMonitorForCategoryAndDeviceRole(category: Int, role: Int, audioStateMonitor: CValuesRef<*>?): Int = memScoped { CreateCaptureAudioStateMonitorForCategoryAndDeviceRole(category, role, audioStateMonitor?.getPointer(this)) }

fun CreateCaptureAudioStateMonitorForCategoryAndDeviceId(category: Int, deviceId: CPointer<*>?, audioStateMonitor: CPointer<*>?): Int = proc(procs, 115, "Windows.Media.MediaControl.dll", "CreateCaptureAudioStateMonitorForCategoryAndDeviceId").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(category, address(deviceId), address(audioStateMonitor))

fun CreateCaptureAudioStateMonitorForCategoryAndDeviceId(category: Int, deviceId: CValuesRef<*>?, audioStateMonitor: CValuesRef<*>?): Int = memScoped { CreateCaptureAudioStateMonitorForCategoryAndDeviceId(category, deviceId?.getPointer(this), audioStateMonitor?.getPointer(this)) }

fun acmGetVersion(): UInt = proc(procs, 116, "MSACM32.dll", "acmGetVersion").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun acmMetrics(hao: CPointer<*>?, uMetric: UInt, pMetric: CPointer<*>?): UInt = proc(procs, 117, "MSACM32.dll", "acmMetrics").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hao), uMetric.toInt(), address(pMetric)).toUInt()

fun acmMetrics(hao: CValuesRef<*>?, uMetric: UInt, pMetric: CValuesRef<*>?): UInt = memScoped { acmMetrics(hao?.getPointer(this), uMetric, pMetric?.getPointer(this)) }

fun acmDriverEnum(fnCallback: CPointer<*>?, dwInstance: ULong, fdwEnum: UInt): UInt = proc(procs, 118, "MSACM32.dll", "acmDriverEnum").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(fnCallback), dwInstance.toLong(), fdwEnum.toInt()).toUInt()

fun acmDriverEnum(fnCallback: CValuesRef<*>?, dwInstance: ULong, fdwEnum: UInt): UInt = memScoped { acmDriverEnum(fnCallback?.getPointer(this), dwInstance, fdwEnum) }

fun acmDriverID(hao: CPointer<*>?, phadid: CPointer<*>?, fdwDriverID: UInt): UInt = proc(procs, 119, "MSACM32.dll", "acmDriverID").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hao), address(phadid), fdwDriverID.toInt()).toUInt()

fun acmDriverID(hao: CValuesRef<*>?, phadid: CValuesRef<*>?, fdwDriverID: UInt): UInt = memScoped { acmDriverID(hao?.getPointer(this), phadid?.getPointer(this), fdwDriverID) }

fun acmDriverAddA(phadid: CPointer<*>?, hinstModule: CPointer<*>?, lParam: Long, dwPriority: UInt, fdwAdd: UInt): UInt = proc(procs, 120, "MSACM32.dll", "acmDriverAddA").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(phadid), address(hinstModule), lParam, dwPriority.toInt(), fdwAdd.toInt()).toUInt()

fun acmDriverAddA(phadid: CValuesRef<*>?, hinstModule: CValuesRef<*>?, lParam: Long, dwPriority: UInt, fdwAdd: UInt): UInt = memScoped { acmDriverAddA(phadid?.getPointer(this), hinstModule?.getPointer(this), lParam, dwPriority, fdwAdd) }

fun acmDriverAddW(phadid: CPointer<*>?, hinstModule: CPointer<*>?, lParam: Long, dwPriority: UInt, fdwAdd: UInt): UInt = proc(procs, 121, "MSACM32.dll", "acmDriverAddW").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(phadid), address(hinstModule), lParam, dwPriority.toInt(), fdwAdd.toInt()).toUInt()

fun acmDriverAddW(phadid: CValuesRef<*>?, hinstModule: CValuesRef<*>?, lParam: Long, dwPriority: UInt, fdwAdd: UInt): UInt = memScoped { acmDriverAddW(phadid?.getPointer(this), hinstModule?.getPointer(this), lParam, dwPriority, fdwAdd) }

fun acmDriverRemove(hadid: CPointer<*>?, fdwRemove: UInt): UInt = proc(procs, 122, "MSACM32.dll", "acmDriverRemove").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hadid), fdwRemove.toInt()).toUInt()

fun acmDriverRemove(hadid: CValuesRef<*>?, fdwRemove: UInt): UInt = memScoped { acmDriverRemove(hadid?.getPointer(this), fdwRemove) }

fun acmDriverOpen(phad: CPointer<*>?, hadid: CPointer<*>?, fdwOpen: UInt): UInt = proc(procs, 123, "MSACM32.dll", "acmDriverOpen").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(phad), address(hadid), fdwOpen.toInt()).toUInt()

fun acmDriverOpen(phad: CValuesRef<*>?, hadid: CValuesRef<*>?, fdwOpen: UInt): UInt = memScoped { acmDriverOpen(phad?.getPointer(this), hadid?.getPointer(this), fdwOpen) }

fun acmDriverClose(had: CPointer<*>?, fdwClose: UInt): UInt = proc(procs, 124, "MSACM32.dll", "acmDriverClose").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(had), fdwClose.toInt()).toUInt()

fun acmDriverClose(had: CValuesRef<*>?, fdwClose: UInt): UInt = memScoped { acmDriverClose(had?.getPointer(this), fdwClose) }

fun acmDriverMessage(had: CPointer<*>?, uMsg: UInt, lParam1: Long, lParam2: Long): Long = proc(procs, 125, "MSACM32.dll", "acmDriverMessage").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(had), uMsg.toInt(), lParam1, lParam2)

fun acmDriverMessage(had: CValuesRef<*>?, uMsg: UInt, lParam1: Long, lParam2: Long): Long = memScoped { acmDriverMessage(had?.getPointer(this), uMsg, lParam1, lParam2) }

fun acmDriverPriority(hadid: CPointer<*>?, dwPriority: UInt, fdwPriority: UInt): UInt = proc(procs, 126, "MSACM32.dll", "acmDriverPriority").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hadid), dwPriority.toInt(), fdwPriority.toInt()).toUInt()

fun acmDriverPriority(hadid: CValuesRef<*>?, dwPriority: UInt, fdwPriority: UInt): UInt = memScoped { acmDriverPriority(hadid?.getPointer(this), dwPriority, fdwPriority) }

fun acmDriverDetailsA(hadid: CPointer<*>?, padd: CPointer<*>?, fdwDetails: UInt): UInt = proc(procs, 127, "MSACM32.dll", "acmDriverDetailsA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hadid), address(padd), fdwDetails.toInt()).toUInt()

fun acmDriverDetailsA(hadid: CValuesRef<*>?, padd: CValuesRef<*>?, fdwDetails: UInt): UInt = memScoped { acmDriverDetailsA(hadid?.getPointer(this), padd?.getPointer(this), fdwDetails) }

fun acmDriverDetailsW(hadid: CPointer<*>?, padd: CPointer<*>?, fdwDetails: UInt): UInt = proc(procs, 128, "MSACM32.dll", "acmDriverDetailsW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hadid), address(padd), fdwDetails.toInt()).toUInt()

fun acmDriverDetailsW(hadid: CValuesRef<*>?, padd: CValuesRef<*>?, fdwDetails: UInt): UInt = memScoped { acmDriverDetailsW(hadid?.getPointer(this), padd?.getPointer(this), fdwDetails) }

fun acmFormatTagDetailsA(had: CPointer<*>?, paftd: CPointer<*>?, fdwDetails: UInt): UInt = proc(procs, 129, "MSACM32.dll", "acmFormatTagDetailsA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(had), address(paftd), fdwDetails.toInt()).toUInt()

fun acmFormatTagDetailsA(had: CValuesRef<*>?, paftd: CValuesRef<*>?, fdwDetails: UInt): UInt = memScoped { acmFormatTagDetailsA(had?.getPointer(this), paftd?.getPointer(this), fdwDetails) }

fun acmFormatTagDetailsW(had: CPointer<*>?, paftd: CPointer<*>?, fdwDetails: UInt): UInt = proc(procs, 130, "MSACM32.dll", "acmFormatTagDetailsW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(had), address(paftd), fdwDetails.toInt()).toUInt()

fun acmFormatTagDetailsW(had: CValuesRef<*>?, paftd: CValuesRef<*>?, fdwDetails: UInt): UInt = memScoped { acmFormatTagDetailsW(had?.getPointer(this), paftd?.getPointer(this), fdwDetails) }

fun acmFormatTagEnumA(had: CPointer<*>?, paftd: CPointer<*>?, fnCallback: CPointer<*>?, dwInstance: ULong, fdwEnum: UInt): UInt = proc(procs, 131, "MSACM32.dll", "acmFormatTagEnumA").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(had), address(paftd), address(fnCallback), dwInstance.toLong(), fdwEnum.toInt()).toUInt()

fun acmFormatTagEnumA(had: CValuesRef<*>?, paftd: CValuesRef<*>?, fnCallback: CValuesRef<*>?, dwInstance: ULong, fdwEnum: UInt): UInt = memScoped { acmFormatTagEnumA(had?.getPointer(this), paftd?.getPointer(this), fnCallback?.getPointer(this), dwInstance, fdwEnum) }

fun acmFormatTagEnumW(had: CPointer<*>?, paftd: CPointer<*>?, fnCallback: CPointer<*>?, dwInstance: ULong, fdwEnum: UInt): UInt = proc(procs, 132, "MSACM32.dll", "acmFormatTagEnumW").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(had), address(paftd), address(fnCallback), dwInstance.toLong(), fdwEnum.toInt()).toUInt()

fun acmFormatTagEnumW(had: CValuesRef<*>?, paftd: CValuesRef<*>?, fnCallback: CValuesRef<*>?, dwInstance: ULong, fdwEnum: UInt): UInt = memScoped { acmFormatTagEnumW(had?.getPointer(this), paftd?.getPointer(this), fnCallback?.getPointer(this), dwInstance, fdwEnum) }

fun acmFormatDetailsA(had: CPointer<*>?, pafd: CPointer<*>?, fdwDetails: UInt): UInt = proc(procs, 133, "MSACM32.dll", "acmFormatDetailsA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(had), address(pafd), fdwDetails.toInt()).toUInt()

fun acmFormatDetailsA(had: CValuesRef<*>?, pafd: CValuesRef<*>?, fdwDetails: UInt): UInt = memScoped { acmFormatDetailsA(had?.getPointer(this), pafd?.getPointer(this), fdwDetails) }

fun acmFormatDetailsW(had: CPointer<*>?, pafd: CPointer<*>?, fdwDetails: UInt): UInt = proc(procs, 134, "MSACM32.dll", "acmFormatDetailsW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(had), address(pafd), fdwDetails.toInt()).toUInt()

fun acmFormatDetailsW(had: CValuesRef<*>?, pafd: CValuesRef<*>?, fdwDetails: UInt): UInt = memScoped { acmFormatDetailsW(had?.getPointer(this), pafd?.getPointer(this), fdwDetails) }

fun acmFormatEnumA(had: CPointer<*>?, pafd: CPointer<*>?, fnCallback: CPointer<*>?, dwInstance: ULong, fdwEnum: UInt): UInt = proc(procs, 135, "MSACM32.dll", "acmFormatEnumA").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(had), address(pafd), address(fnCallback), dwInstance.toLong(), fdwEnum.toInt()).toUInt()

fun acmFormatEnumA(had: CValuesRef<*>?, pafd: CValuesRef<*>?, fnCallback: CValuesRef<*>?, dwInstance: ULong, fdwEnum: UInt): UInt = memScoped { acmFormatEnumA(had?.getPointer(this), pafd?.getPointer(this), fnCallback?.getPointer(this), dwInstance, fdwEnum) }

fun acmFormatEnumW(had: CPointer<*>?, pafd: CPointer<*>?, fnCallback: CPointer<*>?, dwInstance: ULong, fdwEnum: UInt): UInt = proc(procs, 136, "MSACM32.dll", "acmFormatEnumW").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(had), address(pafd), address(fnCallback), dwInstance.toLong(), fdwEnum.toInt()).toUInt()

fun acmFormatEnumW(had: CValuesRef<*>?, pafd: CValuesRef<*>?, fnCallback: CValuesRef<*>?, dwInstance: ULong, fdwEnum: UInt): UInt = memScoped { acmFormatEnumW(had?.getPointer(this), pafd?.getPointer(this), fnCallback?.getPointer(this), dwInstance, fdwEnum) }

fun acmFormatSuggest(had: CPointer<*>?, pwfxSrc: CPointer<*>?, pwfxDst: CPointer<*>?, cbwfxDst: UInt, fdwSuggest: UInt): UInt = proc(procs, 137, "MSACM32.dll", "acmFormatSuggest").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(had), address(pwfxSrc), address(pwfxDst), cbwfxDst.toInt(), fdwSuggest.toInt()).toUInt()

fun acmFormatSuggest(had: CValuesRef<*>?, pwfxSrc: CValuesRef<*>?, pwfxDst: CValuesRef<*>?, cbwfxDst: UInt, fdwSuggest: UInt): UInt = memScoped { acmFormatSuggest(had?.getPointer(this), pwfxSrc?.getPointer(this), pwfxDst?.getPointer(this), cbwfxDst, fdwSuggest) }

fun acmFormatChooseA(pafmtc: CPointer<*>?): UInt = proc(procs, 138, "MSACM32.dll", "acmFormatChooseA").toCPointer<CFunction<(Long) -> Int>>()!!(address(pafmtc)).toUInt()

fun acmFormatChooseA(pafmtc: CValuesRef<*>?): UInt = memScoped { acmFormatChooseA(pafmtc?.getPointer(this)) }

fun acmFormatChooseW(pafmtc: CPointer<*>?): UInt = proc(procs, 139, "MSACM32.dll", "acmFormatChooseW").toCPointer<CFunction<(Long) -> Int>>()!!(address(pafmtc)).toUInt()

fun acmFormatChooseW(pafmtc: CValuesRef<*>?): UInt = memScoped { acmFormatChooseW(pafmtc?.getPointer(this)) }

fun acmFilterTagDetailsA(had: CPointer<*>?, paftd: CPointer<*>?, fdwDetails: UInt): UInt = proc(procs, 140, "MSACM32.dll", "acmFilterTagDetailsA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(had), address(paftd), fdwDetails.toInt()).toUInt()

fun acmFilterTagDetailsA(had: CValuesRef<*>?, paftd: CValuesRef<*>?, fdwDetails: UInt): UInt = memScoped { acmFilterTagDetailsA(had?.getPointer(this), paftd?.getPointer(this), fdwDetails) }

fun acmFilterTagDetailsW(had: CPointer<*>?, paftd: CPointer<*>?, fdwDetails: UInt): UInt = proc(procs, 141, "MSACM32.dll", "acmFilterTagDetailsW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(had), address(paftd), fdwDetails.toInt()).toUInt()

fun acmFilterTagDetailsW(had: CValuesRef<*>?, paftd: CValuesRef<*>?, fdwDetails: UInt): UInt = memScoped { acmFilterTagDetailsW(had?.getPointer(this), paftd?.getPointer(this), fdwDetails) }

fun acmFilterTagEnumA(had: CPointer<*>?, paftd: CPointer<*>?, fnCallback: CPointer<*>?, dwInstance: ULong, fdwEnum: UInt): UInt = proc(procs, 142, "MSACM32.dll", "acmFilterTagEnumA").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(had), address(paftd), address(fnCallback), dwInstance.toLong(), fdwEnum.toInt()).toUInt()

fun acmFilterTagEnumA(had: CValuesRef<*>?, paftd: CValuesRef<*>?, fnCallback: CValuesRef<*>?, dwInstance: ULong, fdwEnum: UInt): UInt = memScoped { acmFilterTagEnumA(had?.getPointer(this), paftd?.getPointer(this), fnCallback?.getPointer(this), dwInstance, fdwEnum) }

fun acmFilterTagEnumW(had: CPointer<*>?, paftd: CPointer<*>?, fnCallback: CPointer<*>?, dwInstance: ULong, fdwEnum: UInt): UInt = proc(procs, 143, "MSACM32.dll", "acmFilterTagEnumW").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(had), address(paftd), address(fnCallback), dwInstance.toLong(), fdwEnum.toInt()).toUInt()

fun acmFilterTagEnumW(had: CValuesRef<*>?, paftd: CValuesRef<*>?, fnCallback: CValuesRef<*>?, dwInstance: ULong, fdwEnum: UInt): UInt = memScoped { acmFilterTagEnumW(had?.getPointer(this), paftd?.getPointer(this), fnCallback?.getPointer(this), dwInstance, fdwEnum) }

fun acmFilterDetailsA(had: CPointer<*>?, pafd: CPointer<*>?, fdwDetails: UInt): UInt = proc(procs, 144, "MSACM32.dll", "acmFilterDetailsA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(had), address(pafd), fdwDetails.toInt()).toUInt()

fun acmFilterDetailsA(had: CValuesRef<*>?, pafd: CValuesRef<*>?, fdwDetails: UInt): UInt = memScoped { acmFilterDetailsA(had?.getPointer(this), pafd?.getPointer(this), fdwDetails) }

fun acmFilterDetailsW(had: CPointer<*>?, pafd: CPointer<*>?, fdwDetails: UInt): UInt = proc(procs, 145, "MSACM32.dll", "acmFilterDetailsW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(had), address(pafd), fdwDetails.toInt()).toUInt()

fun acmFilterDetailsW(had: CValuesRef<*>?, pafd: CValuesRef<*>?, fdwDetails: UInt): UInt = memScoped { acmFilterDetailsW(had?.getPointer(this), pafd?.getPointer(this), fdwDetails) }

fun acmFilterEnumA(had: CPointer<*>?, pafd: CPointer<*>?, fnCallback: CPointer<*>?, dwInstance: ULong, fdwEnum: UInt): UInt = proc(procs, 146, "MSACM32.dll", "acmFilterEnumA").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(had), address(pafd), address(fnCallback), dwInstance.toLong(), fdwEnum.toInt()).toUInt()

fun acmFilterEnumA(had: CValuesRef<*>?, pafd: CValuesRef<*>?, fnCallback: CValuesRef<*>?, dwInstance: ULong, fdwEnum: UInt): UInt = memScoped { acmFilterEnumA(had?.getPointer(this), pafd?.getPointer(this), fnCallback?.getPointer(this), dwInstance, fdwEnum) }

fun acmFilterEnumW(had: CPointer<*>?, pafd: CPointer<*>?, fnCallback: CPointer<*>?, dwInstance: ULong, fdwEnum: UInt): UInt = proc(procs, 147, "MSACM32.dll", "acmFilterEnumW").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(had), address(pafd), address(fnCallback), dwInstance.toLong(), fdwEnum.toInt()).toUInt()

fun acmFilterEnumW(had: CValuesRef<*>?, pafd: CValuesRef<*>?, fnCallback: CValuesRef<*>?, dwInstance: ULong, fdwEnum: UInt): UInt = memScoped { acmFilterEnumW(had?.getPointer(this), pafd?.getPointer(this), fnCallback?.getPointer(this), dwInstance, fdwEnum) }

fun acmFilterChooseA(pafltrc: CPointer<*>?): UInt = proc(procs, 148, "MSACM32.dll", "acmFilterChooseA").toCPointer<CFunction<(Long) -> Int>>()!!(address(pafltrc)).toUInt()

fun acmFilterChooseA(pafltrc: CValuesRef<*>?): UInt = memScoped { acmFilterChooseA(pafltrc?.getPointer(this)) }

fun acmFilterChooseW(pafltrc: CPointer<*>?): UInt = proc(procs, 149, "MSACM32.dll", "acmFilterChooseW").toCPointer<CFunction<(Long) -> Int>>()!!(address(pafltrc)).toUInt()

fun acmFilterChooseW(pafltrc: CValuesRef<*>?): UInt = memScoped { acmFilterChooseW(pafltrc?.getPointer(this)) }

fun acmStreamOpen(phas: CPointer<*>?, had: CPointer<*>?, pwfxSrc: CPointer<*>?, pwfxDst: CPointer<*>?, pwfltr: CPointer<*>?, dwCallback: ULong, dwInstance: ULong, fdwOpen: UInt): UInt = proc(procs, 150, "MSACM32.dll", "acmStreamOpen").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(phas), address(had), address(pwfxSrc), address(pwfxDst), address(pwfltr), dwCallback.toLong(), dwInstance.toLong(), fdwOpen.toInt()).toUInt()

fun acmStreamOpen(phas: CValuesRef<*>?, had: CValuesRef<*>?, pwfxSrc: CValuesRef<*>?, pwfxDst: CValuesRef<*>?, pwfltr: CValuesRef<*>?, dwCallback: ULong, dwInstance: ULong, fdwOpen: UInt): UInt = memScoped { acmStreamOpen(phas?.getPointer(this), had?.getPointer(this), pwfxSrc?.getPointer(this), pwfxDst?.getPointer(this), pwfltr?.getPointer(this), dwCallback, dwInstance, fdwOpen) }

fun acmStreamClose(has: CPointer<*>?, fdwClose: UInt): UInt = proc(procs, 151, "MSACM32.dll", "acmStreamClose").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(has), fdwClose.toInt()).toUInt()

fun acmStreamClose(has: CValuesRef<*>?, fdwClose: UInt): UInt = memScoped { acmStreamClose(has?.getPointer(this), fdwClose) }

fun acmStreamSize(has: CPointer<*>?, cbInput: UInt, pdwOutputBytes: CPointer<*>?, fdwSize: UInt): UInt = proc(procs, 152, "MSACM32.dll", "acmStreamSize").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(has), cbInput.toInt(), address(pdwOutputBytes), fdwSize.toInt()).toUInt()

fun acmStreamSize(has: CValuesRef<*>?, cbInput: UInt, pdwOutputBytes: CValuesRef<*>?, fdwSize: UInt): UInt = memScoped { acmStreamSize(has?.getPointer(this), cbInput, pdwOutputBytes?.getPointer(this), fdwSize) }

fun acmStreamReset(has: CPointer<*>?, fdwReset: UInt): UInt = proc(procs, 153, "MSACM32.dll", "acmStreamReset").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(has), fdwReset.toInt()).toUInt()

fun acmStreamReset(has: CValuesRef<*>?, fdwReset: UInt): UInt = memScoped { acmStreamReset(has?.getPointer(this), fdwReset) }

fun acmStreamMessage(has: CPointer<*>?, uMsg: UInt, lParam1: Long, lParam2: Long): UInt = proc(procs, 154, "MSACM32.dll", "acmStreamMessage").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(has), uMsg.toInt(), lParam1, lParam2).toUInt()

fun acmStreamMessage(has: CValuesRef<*>?, uMsg: UInt, lParam1: Long, lParam2: Long): UInt = memScoped { acmStreamMessage(has?.getPointer(this), uMsg, lParam1, lParam2) }

fun acmStreamConvert(has: CPointer<*>?, pash: CPointer<*>?, fdwConvert: UInt): UInt = proc(procs, 155, "MSACM32.dll", "acmStreamConvert").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(has), address(pash), fdwConvert.toInt()).toUInt()

fun acmStreamConvert(has: CValuesRef<*>?, pash: CValuesRef<*>?, fdwConvert: UInt): UInt = memScoped { acmStreamConvert(has?.getPointer(this), pash?.getPointer(this), fdwConvert) }

fun acmStreamPrepareHeader(has: CPointer<*>?, pash: CPointer<*>?, fdwPrepare: UInt): UInt = proc(procs, 156, "MSACM32.dll", "acmStreamPrepareHeader").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(has), address(pash), fdwPrepare.toInt()).toUInt()

fun acmStreamPrepareHeader(has: CValuesRef<*>?, pash: CValuesRef<*>?, fdwPrepare: UInt): UInt = memScoped { acmStreamPrepareHeader(has?.getPointer(this), pash?.getPointer(this), fdwPrepare) }

fun acmStreamUnprepareHeader(has: CPointer<*>?, pash: CPointer<*>?, fdwUnprepare: UInt): UInt = proc(procs, 157, "MSACM32.dll", "acmStreamUnprepareHeader").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(has), address(pash), fdwUnprepare.toInt()).toUInt()

fun acmStreamUnprepareHeader(has: CValuesRef<*>?, pash: CValuesRef<*>?, fdwUnprepare: UInt): UInt = memScoped { acmStreamUnprepareHeader(has?.getPointer(this), pash?.getPointer(this), fdwUnprepare) }

class AudioClient3ActivationParams(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val tracingContextId: GUID get() = memberAt(0L)
}

class AudioClientProperties(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bIsOffload: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var eCategory: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var Options: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

class AudioExtensionParams(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var AddPageParam: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var pEndpoint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pPnpInterface: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pPnpDevnode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias AudioObjectType = Int

const val AudioObjectType_None: Int = 0

const val AudioObjectType_Dynamic: Int = 1

const val AudioObjectType_FrontLeft: Int = 2

const val AudioObjectType_FrontRight: Int = 4

const val AudioObjectType_FrontCenter: Int = 8

const val AudioObjectType_LowFrequency: Int = 16

const val AudioObjectType_SideLeft: Int = 32

const val AudioObjectType_SideRight: Int = 64

const val AudioObjectType_BackLeft: Int = 128

const val AudioObjectType_BackRight: Int = 256

const val AudioObjectType_TopFrontLeft: Int = 512

const val AudioObjectType_TopFrontRight: Int = 1024

const val AudioObjectType_TopBackLeft: Int = 2048

const val AudioObjectType_TopBackRight: Int = 4096

const val AudioObjectType_BottomFrontLeft: Int = 8192

const val AudioObjectType_BottomFrontRight: Int = 16384

const val AudioObjectType_BottomBackLeft: Int = 32768

const val AudioObjectType_BottomBackRight: Int = 65536

const val AudioObjectType_BackCenter: Int = 131072

const val AudioObjectType_StereoLeft: Int = 262144

const val AudioObjectType_StereoRight: Int = 524288

typealias AudioSessionDisconnectReason = Int

const val DisconnectReasonDeviceRemoval: Int = 0

const val DisconnectReasonServerShutdown: Int = 1

const val DisconnectReasonFormatChanged: Int = 2

const val DisconnectReasonSessionLogoff: Int = 3

const val DisconnectReasonSessionDisconnected: Int = 4

const val DisconnectReasonExclusiveModeOverride: Int = 5

typealias AudioSessionState = Int

const val AudioSessionStateInactive: Int = 0

const val AudioSessionStateActive: Int = 1

const val AudioSessionStateExpired: Int = 2

typealias AudioStateMonitorSoundLevel = Int

const val Muted: Int = 0

const val Low: Int = 1

const val Full: Int = 2

typealias ConnectorType = Int

const val Unknown_Connector: Int = 0

const val Physical_Internal: Int = 1

const val Physical_External: Int = 2

const val Software_IO: Int = 3

const val Software_Fixed: Int = 4

const val Network: Int = 5

typealias DEVICE_STATE = UInt

const val DEVICE_STATE_ACTIVE: UInt = 0x1u

const val DEVICE_STATE_DISABLED: UInt = 0x2u

const val DEVICE_STATE_NOTPRESENT: UInt = 0x4u

const val DEVICE_STATE_UNPLUGGED: UInt = 0x8u

class DIRECTX_AUDIO_ACTIVATION_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var cbDirectXAudioActivationParams: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val guidAudioSession: GUID get() = memberAt(4L)
    var dwAudioStreamFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias DataFlow = Int

const val In: Int = 0

const val Out: Int = 1

val DeviceTopology: CValue<GUID> get() = guidOf(0x1df639d0u, 0x5ec1u, 0x47aau, 0x9379828dc1aa8c59uL)

class ECHOWAVEFILTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 1)

    val wfltr: WAVEFILTER get() = memberAt(0L)
    var dwVolume: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwDelay: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

typealias EDataFlow = Int

const val eRender: Int = 0

const val eCapture: Int = 1

const val eAll: Int = 2

const val EDataFlow_enum_count: Int = 3

typealias ERole = Int

const val eConsole: Int = 0

const val eMultimedia: Int = 1

const val eCommunications: Int = 2

const val ERole_enum_count: Int = 3

typealias EndpointFormFactor = Int

const val RemoteNetworkDevice: Int = 0

const val Speakers: Int = 1

const val LineLevel: Int = 2

const val Headphones: Int = 3

const val Microphone: Int = 4

const val Headset: Int = 5

const val Handset: Int = 6

const val UnknownDigitalPassthrough: Int = 7

const val SPDIF: Int = 8

const val DigitalAudioDisplayDevice: Int = 9

const val UnknownFormFactor: Int = 10

const val EndpointFormFactor_enum_count: Int = 11

typealias HACMDRIVER = COpaquePointer?

typealias HACMDRIVERID = COpaquePointer?

typealias HACMOBJ = COpaquePointer?

typealias HACMSTREAM = COpaquePointer?

typealias HMIDI = COpaquePointer?

typealias HMIDIIN = COpaquePointer?

typealias HMIDIOUT = COpaquePointer?

typealias HMIDISTRM = COpaquePointer?

typealias HMIXER = COpaquePointer?

typealias HMIXEROBJ = COpaquePointer?

typealias HWAVE = COpaquePointer?

typealias HWAVEIN = COpaquePointer?

typealias HWAVEOUT = COpaquePointer?

private fun abiIAcousticEchoCancellationControl_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAcousticEchoCancellationControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetEchoCancellationRenderEndpoint(endpointId: CPointer<*>?): Int = checkHresult(abiIAcousticEchoCancellationControl_3(ptr, endpointId))
    fun SetEchoCancellationRenderEndpoint(endpointId: CValuesRef<*>?): Int = memScoped { SetEchoCancellationRenderEndpoint(endpointId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4ae25b5u, 0xaaa3u, 0x437du, 0xb6b3dbbe2d0e9549uL)
    }
}

interface IAcousticEchoCancellationControlImpl {
    fun SetEchoCancellationRenderEndpoint(endpointId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4ae25b5u, 0xaaa3u, 0x437du, 0xb6b3dbbe2d0e9549uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf4ae25b5u, 0xaaa3u, 0x437du, 0xb6b3dbbe2d0e9549uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAcousticEchoCancellationControlImpl).SetEchoCancellationRenderEndpoint(a0) } },
            ))
        }
    }
}

private fun abiIActivateAudioInterfaceAsyncOperation_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IActivateAudioInterfaceAsyncOperation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetActivateResult(activateResult: CPointer<*>?, activatedInterface: CPointer<*>?): Int = checkHresult(abiIActivateAudioInterfaceAsyncOperation_3(ptr, activateResult, activatedInterface))
    fun GetActivateResult(activateResult: CValuesRef<*>?, activatedInterface: CValuesRef<*>?): Int = memScoped { GetActivateResult(activateResult?.getPointer(this), activatedInterface?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72a22d78u, 0xcde4u, 0x431du, 0xb8cc843a71199b6duL)
    }
}

interface IActivateAudioInterfaceAsyncOperationImpl {
    fun GetActivateResult(activateResult: COpaquePointer?, activatedInterface: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72a22d78u, 0xcde4u, 0x431du, 0xb8cc843a71199b6duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x72a22d78u, 0xcde4u, 0x431du, 0xb8cc843a71199b6duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActivateAudioInterfaceAsyncOperationImpl).GetActivateResult(a0, a1) } },
            ))
        }
    }
}

private fun abiIActivateAudioInterfaceCompletionHandler_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IActivateAudioInterfaceCompletionHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ActivateCompleted(activateOperation: CPointer<*>?): Int = checkHresult(abiIActivateAudioInterfaceCompletionHandler_3(ptr, activateOperation))
    fun ActivateCompleted(activateOperation: CValuesRef<*>?): Int = memScoped { ActivateCompleted(activateOperation?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41d949abu, 0x9862u, 0x444au, 0x80f6c261334da5ebuL)
    }
}

interface IActivateAudioInterfaceCompletionHandlerImpl {
    fun ActivateCompleted(activateOperation: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41d949abu, 0x9862u, 0x444au, 0x80f6c261334da5ebuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x41d949abu, 0x9862u, 0x444au, 0x80f6c261334da5ebuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActivateAudioInterfaceCompletionHandlerImpl).ActivateCompleted(a0) } },
            ))
        }
    }
}

private fun abiIAudioAmbisonicsControl_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIAudioAmbisonicsControl_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAudioAmbisonicsControl_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioAmbisonicsControl_6(self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float): Int = method(self, 6).toCPointer<CFunction<(Long, Float, Float, Float, Float) -> Int>>()!!(address(self), a0, a1, a2, a3)

open class IAudioAmbisonicsControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetData(pAmbisonicsParams: CPointer<*>?, cbAmbisonicsParams: UInt): Int = checkHresult(abiIAudioAmbisonicsControl_3(ptr, pAmbisonicsParams, cbAmbisonicsParams))
    fun SetData(pAmbisonicsParams: CValuesRef<*>?, cbAmbisonicsParams: UInt): Int = memScoped { SetData(pAmbisonicsParams?.getPointer(this), cbAmbisonicsParams) }
    fun SetHeadTracking(bEnableHeadTracking: Int): Int = checkHresult(abiIAudioAmbisonicsControl_4(ptr, bEnableHeadTracking))
    fun GetHeadTracking(pbEnableHeadTracking: CPointer<*>?): Int = checkHresult(abiIAudioAmbisonicsControl_5(ptr, pbEnableHeadTracking))
    fun GetHeadTracking(pbEnableHeadTracking: CValuesRef<*>?): Int = memScoped { GetHeadTracking(pbEnableHeadTracking?.getPointer(this)) }
    fun SetRotation(X: Float, Y: Float, Z: Float, W: Float): Int = checkHresult(abiIAudioAmbisonicsControl_6(ptr, X, Y, Z, W))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28724c91u, 0xdf35u, 0x4856u, 0x9f76d6a26413f3dfuL)
    }
}

interface IAudioAmbisonicsControlImpl {
    fun SetData(pAmbisonicsParams: COpaquePointer?, cbAmbisonicsParams: UInt): Int
    fun SetHeadTracking(bEnableHeadTracking: Int): Int
    fun GetHeadTracking(pbEnableHeadTracking: COpaquePointer?): Int
    fun SetRotation(X: Float, Y: Float, Z: Float, W: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28724c91u, 0xdf35u, 0x4856u, 0x9f76d6a26413f3dfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x28724c91u, 0xdf35u, 0x4856u, 0x9f76d6a26413f3dfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IAudioAmbisonicsControlImpl).SetData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAudioAmbisonicsControlImpl).SetHeadTracking(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioAmbisonicsControlImpl).GetHeadTracking(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float -> implemented(self) { (it as IAudioAmbisonicsControlImpl).SetRotation(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIAudioAutoGainControl_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioAutoGainControl_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IAudioAutoGainControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetEnabled(pbEnabled: CPointer<*>?): Int = checkHresult(abiIAudioAutoGainControl_3(ptr, pbEnabled))
    fun GetEnabled(pbEnabled: CValuesRef<*>?): Int = memScoped { GetEnabled(pbEnabled?.getPointer(this)) }
    fun SetEnabled(bEnable: Int, pguidEventContext: CPointer<*>?): Int = checkHresult(abiIAudioAutoGainControl_4(ptr, bEnable, pguidEventContext))
    fun SetEnabled(bEnable: Int, pguidEventContext: CValuesRef<*>?): Int = memScoped { SetEnabled(bEnable, pguidEventContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85401fd4u, 0x6de4u, 0x4b9du, 0x98692d6753a82f3cuL)
    }
}

interface IAudioAutoGainControlImpl {
    fun GetEnabled(pbEnabled: COpaquePointer?): Int
    fun SetEnabled(bEnable: Int, pguidEventContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85401fd4u, 0x6de4u, 0x4b9du, 0x98692d6753a82f3cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x85401fd4u, 0x6de4u, 0x4b9du, 0x98692d6753a82f3cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioAutoGainControlImpl).GetEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IAudioAutoGainControlImpl).SetEnabled(a0, a1) } },
            ))
        }
    }
}

open class IAudioBass(ptr: COpaquePointer) : IPerChannelDbLevel(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2b1a1d9u, 0x4db3u, 0x425du, 0xa2b2bd335cb3e2e5uL)
    }
}

interface IAudioBassImpl : IPerChannelDbLevelImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2b1a1d9u, 0x4db3u, 0x425du, 0xa2b2bd335cb3e2e5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa2b1a1d9u, 0x4db3u, 0x425du, 0xa2b2bd335cb3e2e5uL), guidOf(0xc2f8e001u, 0xf205u, 0x4bc9u, 0x99bcc13b1e048ccbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioBassImpl).GetChannelCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IAudioBassImpl).GetLevelRange(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioBassImpl).GetLevel(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as IAudioBassImpl).SetLevel(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer? -> implemented(self) { (it as IAudioBassImpl).SetLevelUniform(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAudioBassImpl).SetLevelAllChannels(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAudioCaptureClient_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIAudioCaptureClient_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAudioCaptureClient_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAudioCaptureClient(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetBuffer(ppData: CPointer<*>?, pNumFramesToRead: CPointer<*>?, pdwFlags: CPointer<*>?, pu64DevicePosition: CPointer<*>?, pu64QPCPosition: CPointer<*>?): Int = checkHresult(abiIAudioCaptureClient_3(ptr, ppData, pNumFramesToRead, pdwFlags, pu64DevicePosition, pu64QPCPosition))
    fun GetBuffer(ppData: CValuesRef<*>?, pNumFramesToRead: CValuesRef<*>?, pdwFlags: CValuesRef<*>?, pu64DevicePosition: CValuesRef<*>?, pu64QPCPosition: CValuesRef<*>?): Int = memScoped { GetBuffer(ppData?.getPointer(this), pNumFramesToRead?.getPointer(this), pdwFlags?.getPointer(this), pu64DevicePosition?.getPointer(this), pu64QPCPosition?.getPointer(this)) }
    fun ReleaseBuffer(NumFramesRead: UInt): Int = checkHresult(abiIAudioCaptureClient_4(ptr, NumFramesRead))
    fun GetNextPacketSize(pNumFramesInNextPacket: CPointer<*>?): Int = checkHresult(abiIAudioCaptureClient_5(ptr, pNumFramesInNextPacket))
    fun GetNextPacketSize(pNumFramesInNextPacket: CValuesRef<*>?): Int = memScoped { GetNextPacketSize(pNumFramesInNextPacket?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8adbd64u, 0xe71eu, 0x48a0u, 0xa4de185c395cd317uL)
    }
}

interface IAudioCaptureClientImpl {
    fun GetBuffer(ppData: COpaquePointer?, pNumFramesToRead: COpaquePointer?, pdwFlags: COpaquePointer?, pu64DevicePosition: COpaquePointer?, pu64QPCPosition: COpaquePointer?): Int
    fun ReleaseBuffer(NumFramesRead: UInt): Int
    fun GetNextPacketSize(pNumFramesInNextPacket: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8adbd64u, 0xe71eu, 0x48a0u, 0xa4de185c395cd317uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc8adbd64u, 0xe71eu, 0x48a0u, 0xa4de185c395cd317uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IAudioCaptureClientImpl).GetBuffer(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IAudioCaptureClientImpl).ReleaseBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioCaptureClientImpl).GetNextPacketSize(a0) } },
            ))
        }
    }
}

private fun abiIAudioChannelConfig_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIAudioChannelConfig_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAudioChannelConfig(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetChannelConfig(dwConfig: UInt, pguidEventContext: CPointer<*>?): Int = checkHresult(abiIAudioChannelConfig_3(ptr, dwConfig, pguidEventContext))
    fun SetChannelConfig(dwConfig: UInt, pguidEventContext: CValuesRef<*>?): Int = memScoped { SetChannelConfig(dwConfig, pguidEventContext?.getPointer(this)) }
    fun GetChannelConfig(pdwConfig: CPointer<*>?): Int = checkHresult(abiIAudioChannelConfig_4(ptr, pdwConfig))
    fun GetChannelConfig(pdwConfig: CValuesRef<*>?): Int = memScoped { GetChannelConfig(pdwConfig?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb11c46fu, 0xec28u, 0x493cu, 0xb88a5db88062ce98uL)
    }
}

interface IAudioChannelConfigImpl {
    fun SetChannelConfig(dwConfig: UInt, pguidEventContext: COpaquePointer?): Int
    fun GetChannelConfig(pdwConfig: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb11c46fu, 0xec28u, 0x493cu, 0xb88a5db88062ce98uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbb11c46fu, 0xec28u, 0x493cu, 0xb88a5db88062ce98uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioChannelConfigImpl).SetChannelConfig(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioChannelConfigImpl).GetChannelConfig(a0) } },
            ))
        }
    }
}

private fun abiIAudioClient_3(self: COpaquePointer?, a0: Int, a1: UInt, a2: Long, a3: Long, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1.toInt(), a2, a3, address(a4), address(a5))

private fun abiIAudioClient_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioClient_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioClient_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioClient_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIAudioClient_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioClient_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAudioClient_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAudioClient_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAudioClient_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAudioClient_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioClient_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IAudioClient(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(ShareMode: Int, StreamFlags: UInt, hnsBufferDuration: Long, hnsPeriodicity: Long, pFormat: CPointer<*>?, AudioSessionGuid: CPointer<*>?): Int = checkHresult(abiIAudioClient_3(ptr, ShareMode, StreamFlags, hnsBufferDuration, hnsPeriodicity, pFormat, AudioSessionGuid))
    fun Initialize(ShareMode: Int, StreamFlags: UInt, hnsBufferDuration: Long, hnsPeriodicity: Long, pFormat: CValuesRef<*>?, AudioSessionGuid: CValuesRef<*>?): Int = memScoped { Initialize(ShareMode, StreamFlags, hnsBufferDuration, hnsPeriodicity, pFormat?.getPointer(this), AudioSessionGuid?.getPointer(this)) }
    fun GetBufferSize(pNumBufferFrames: CPointer<*>?): Int = checkHresult(abiIAudioClient_4(ptr, pNumBufferFrames))
    fun GetBufferSize(pNumBufferFrames: CValuesRef<*>?): Int = memScoped { GetBufferSize(pNumBufferFrames?.getPointer(this)) }
    fun GetStreamLatency(phnsLatency: CPointer<*>?): Int = checkHresult(abiIAudioClient_5(ptr, phnsLatency))
    fun GetStreamLatency(phnsLatency: CValuesRef<*>?): Int = memScoped { GetStreamLatency(phnsLatency?.getPointer(this)) }
    fun GetCurrentPadding(pNumPaddingFrames: CPointer<*>?): Int = checkHresult(abiIAudioClient_6(ptr, pNumPaddingFrames))
    fun GetCurrentPadding(pNumPaddingFrames: CValuesRef<*>?): Int = memScoped { GetCurrentPadding(pNumPaddingFrames?.getPointer(this)) }
    fun IsFormatSupported(ShareMode: Int, pFormat: CPointer<*>?, ppClosestMatch: CPointer<*>?): Int = checkHresult(abiIAudioClient_7(ptr, ShareMode, pFormat, ppClosestMatch))
    fun IsFormatSupported(ShareMode: Int, pFormat: CValuesRef<*>?, ppClosestMatch: CValuesRef<*>?): Int = memScoped { IsFormatSupported(ShareMode, pFormat?.getPointer(this), ppClosestMatch?.getPointer(this)) }
    fun GetMixFormat(ppDeviceFormat: CPointer<*>?): Int = checkHresult(abiIAudioClient_8(ptr, ppDeviceFormat))
    fun GetMixFormat(ppDeviceFormat: CValuesRef<*>?): Int = memScoped { GetMixFormat(ppDeviceFormat?.getPointer(this)) }
    fun GetDevicePeriod(phnsDefaultDevicePeriod: CPointer<*>?, phnsMinimumDevicePeriod: CPointer<*>?): Int = checkHresult(abiIAudioClient_9(ptr, phnsDefaultDevicePeriod, phnsMinimumDevicePeriod))
    fun GetDevicePeriod(phnsDefaultDevicePeriod: CValuesRef<*>?, phnsMinimumDevicePeriod: CValuesRef<*>?): Int = memScoped { GetDevicePeriod(phnsDefaultDevicePeriod?.getPointer(this), phnsMinimumDevicePeriod?.getPointer(this)) }
    fun Start(): Int = checkHresult(abiIAudioClient_10(ptr))
    fun Stop(): Int = checkHresult(abiIAudioClient_11(ptr))
    fun Reset(): Int = checkHresult(abiIAudioClient_12(ptr))
    fun SetEventHandle(eventHandle: CPointer<*>?): Int = checkHresult(abiIAudioClient_13(ptr, eventHandle))
    fun SetEventHandle(eventHandle: CValuesRef<*>?): Int = memScoped { SetEventHandle(eventHandle?.getPointer(this)) }
    fun GetService(riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIAudioClient_14(ptr, riid, ppv))
    fun GetService(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetService(riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1cb9ad4cu, 0xdbfau, 0x4c32u, 0xb178c2f568a703b2uL)
    }
}

interface IAudioClientImpl {
    fun Initialize(ShareMode: Int, StreamFlags: UInt, hnsBufferDuration: Long, hnsPeriodicity: Long, pFormat: COpaquePointer?, AudioSessionGuid: COpaquePointer?): Int
    fun GetBufferSize(pNumBufferFrames: COpaquePointer?): Int
    fun GetStreamLatency(phnsLatency: COpaquePointer?): Int
    fun GetCurrentPadding(pNumPaddingFrames: COpaquePointer?): Int
    fun IsFormatSupported(ShareMode: Int, pFormat: COpaquePointer?, ppClosestMatch: COpaquePointer?): Int
    fun GetMixFormat(ppDeviceFormat: COpaquePointer?): Int
    fun GetDevicePeriod(phnsDefaultDevicePeriod: COpaquePointer?, phnsMinimumDevicePeriod: COpaquePointer?): Int
    fun Start(): Int
    fun Stop(): Int
    fun Reset(): Int
    fun SetEventHandle(eventHandle: COpaquePointer?): Int
    fun GetService(riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1cb9ad4cu, 0xdbfau, 0x4c32u, 0xb178c2f568a703b2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1cb9ad4cu, 0xdbfau, 0x4c32u, 0xb178c2f568a703b2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: Long, a3: Long, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IAudioClientImpl).Initialize(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioClientImpl).GetBufferSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioClientImpl).GetStreamLatency(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioClientImpl).GetCurrentPadding(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAudioClientImpl).IsFormatSupported(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioClientImpl).GetMixFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioClientImpl).GetDevicePeriod(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAudioClientImpl).Start() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAudioClientImpl).Stop() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAudioClientImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioClientImpl).SetEventHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioClientImpl).GetService(a0, a1) } },
            ))
        }
    }
}

private fun abiIAudioClient2_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAudioClient2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioClient2_17(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

open class IAudioClient2(ptr: COpaquePointer) : IAudioClient(ptr) {
    fun IsOffloadCapable(Category: Int, pbOffloadCapable: CPointer<*>?): Int = checkHresult(abiIAudioClient2_15(ptr, Category, pbOffloadCapable))
    fun IsOffloadCapable(Category: Int, pbOffloadCapable: CValuesRef<*>?): Int = memScoped { IsOffloadCapable(Category, pbOffloadCapable?.getPointer(this)) }
    fun SetClientProperties(pProperties: CPointer<*>?): Int = checkHresult(abiIAudioClient2_16(ptr, pProperties))
    fun SetClientProperties(pProperties: CValuesRef<*>?): Int = memScoped { SetClientProperties(pProperties?.getPointer(this)) }
    fun GetBufferSizeLimits(pFormat: CPointer<*>?, bEventDriven: Int, phnsMinBufferDuration: CPointer<*>?, phnsMaxBufferDuration: CPointer<*>?): Int = checkHresult(abiIAudioClient2_17(ptr, pFormat, bEventDriven, phnsMinBufferDuration, phnsMaxBufferDuration))
    fun GetBufferSizeLimits(pFormat: CValuesRef<*>?, bEventDriven: Int, phnsMinBufferDuration: CValuesRef<*>?, phnsMaxBufferDuration: CValuesRef<*>?): Int = memScoped { GetBufferSizeLimits(pFormat?.getPointer(this), bEventDriven, phnsMinBufferDuration?.getPointer(this), phnsMaxBufferDuration?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x726778cdu, 0xf60au, 0x4edau, 0x82dee47610cd78aauL)
    }
}

interface IAudioClient2Impl : IAudioClientImpl {
    fun IsOffloadCapable(Category: Int, pbOffloadCapable: COpaquePointer?): Int
    fun SetClientProperties(pProperties: COpaquePointer?): Int
    fun GetBufferSizeLimits(pFormat: COpaquePointer?, bEventDriven: Int, phnsMinBufferDuration: COpaquePointer?, phnsMaxBufferDuration: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x726778cdu, 0xf60au, 0x4edau, 0x82dee47610cd78aauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x726778cdu, 0xf60au, 0x4edau, 0x82dee47610cd78aauL), guidOf(0x1cb9ad4cu, 0xdbfau, 0x4c32u, 0xb178c2f568a703b2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: Long, a3: Long, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IAudioClient2Impl).Initialize(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioClient2Impl).GetBufferSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioClient2Impl).GetStreamLatency(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioClient2Impl).GetCurrentPadding(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAudioClient2Impl).IsFormatSupported(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioClient2Impl).GetMixFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioClient2Impl).GetDevicePeriod(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAudioClient2Impl).Start() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAudioClient2Impl).Stop() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAudioClient2Impl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioClient2Impl).SetEventHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioClient2Impl).GetService(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IAudioClient2Impl).IsOffloadCapable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioClient2Impl).SetClientProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IAudioClient2Impl).GetBufferSizeLimits(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIAudioClient3_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIAudioClient3_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAudioClient3_20(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

open class IAudioClient3(ptr: COpaquePointer) : IAudioClient2(ptr) {
    fun GetSharedModeEnginePeriod(pFormat: CPointer<*>?, pDefaultPeriodInFrames: CPointer<*>?, pFundamentalPeriodInFrames: CPointer<*>?, pMinPeriodInFrames: CPointer<*>?, pMaxPeriodInFrames: CPointer<*>?): Int = checkHresult(abiIAudioClient3_18(ptr, pFormat, pDefaultPeriodInFrames, pFundamentalPeriodInFrames, pMinPeriodInFrames, pMaxPeriodInFrames))
    fun GetSharedModeEnginePeriod(pFormat: CValuesRef<*>?, pDefaultPeriodInFrames: CValuesRef<*>?, pFundamentalPeriodInFrames: CValuesRef<*>?, pMinPeriodInFrames: CValuesRef<*>?, pMaxPeriodInFrames: CValuesRef<*>?): Int = memScoped { GetSharedModeEnginePeriod(pFormat?.getPointer(this), pDefaultPeriodInFrames?.getPointer(this), pFundamentalPeriodInFrames?.getPointer(this), pMinPeriodInFrames?.getPointer(this), pMaxPeriodInFrames?.getPointer(this)) }
    fun GetCurrentSharedModeEnginePeriod(ppFormat: CPointer<*>?, pCurrentPeriodInFrames: CPointer<*>?): Int = checkHresult(abiIAudioClient3_19(ptr, ppFormat, pCurrentPeriodInFrames))
    fun GetCurrentSharedModeEnginePeriod(ppFormat: CValuesRef<*>?, pCurrentPeriodInFrames: CValuesRef<*>?): Int = memScoped { GetCurrentSharedModeEnginePeriod(ppFormat?.getPointer(this), pCurrentPeriodInFrames?.getPointer(this)) }
    fun InitializeSharedAudioStream(StreamFlags: UInt, PeriodInFrames: UInt, pFormat: CPointer<*>?, AudioSessionGuid: CPointer<*>?): Int = checkHresult(abiIAudioClient3_20(ptr, StreamFlags, PeriodInFrames, pFormat, AudioSessionGuid))
    fun InitializeSharedAudioStream(StreamFlags: UInt, PeriodInFrames: UInt, pFormat: CValuesRef<*>?, AudioSessionGuid: CValuesRef<*>?): Int = memScoped { InitializeSharedAudioStream(StreamFlags, PeriodInFrames, pFormat?.getPointer(this), AudioSessionGuid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ed4ee07u, 0x8e67u, 0x4cd4u, 0x8c1a2b7a5987ad42uL)
    }
}

interface IAudioClient3Impl : IAudioClient2Impl {
    fun GetSharedModeEnginePeriod(pFormat: COpaquePointer?, pDefaultPeriodInFrames: COpaquePointer?, pFundamentalPeriodInFrames: COpaquePointer?, pMinPeriodInFrames: COpaquePointer?, pMaxPeriodInFrames: COpaquePointer?): Int
    fun GetCurrentSharedModeEnginePeriod(ppFormat: COpaquePointer?, pCurrentPeriodInFrames: COpaquePointer?): Int
    fun InitializeSharedAudioStream(StreamFlags: UInt, PeriodInFrames: UInt, pFormat: COpaquePointer?, AudioSessionGuid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ed4ee07u, 0x8e67u, 0x4cd4u, 0x8c1a2b7a5987ad42uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7ed4ee07u, 0x8e67u, 0x4cd4u, 0x8c1a2b7a5987ad42uL), guidOf(0x726778cdu, 0xf60au, 0x4edau, 0x82dee47610cd78aauL), guidOf(0x1cb9ad4cu, 0xdbfau, 0x4c32u, 0xb178c2f568a703b2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: Long, a3: Long, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IAudioClient3Impl).Initialize(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioClient3Impl).GetBufferSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioClient3Impl).GetStreamLatency(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioClient3Impl).GetCurrentPadding(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAudioClient3Impl).IsFormatSupported(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioClient3Impl).GetMixFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioClient3Impl).GetDevicePeriod(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAudioClient3Impl).Start() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAudioClient3Impl).Stop() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAudioClient3Impl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioClient3Impl).SetEventHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioClient3Impl).GetService(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IAudioClient3Impl).IsOffloadCapable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioClient3Impl).SetClientProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IAudioClient3Impl).GetBufferSizeLimits(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IAudioClient3Impl).GetSharedModeEnginePeriod(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioClient3Impl).GetCurrentSharedModeEnginePeriod(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IAudioClient3Impl).InitializeSharedAudioStream(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIAudioClientDuckingControl_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IAudioClientDuckingControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetDuckingOptionsForCurrentStream(options: Int): Int = checkHresult(abiIAudioClientDuckingControl_3(ptr, options))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc789d381u, 0xa28cu, 0x4168u, 0xb28fd3a837924dc3uL)
    }
}

interface IAudioClientDuckingControlImpl {
    fun SetDuckingOptionsForCurrentStream(options: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc789d381u, 0xa28cu, 0x4168u, 0xb28fd3a837924dc3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc789d381u, 0xa28cu, 0x4168u, 0xb28fd3a837924dc3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAudioClientDuckingControlImpl).SetDuckingOptionsForCurrentStream(a0) } },
            ))
        }
    }
}

private fun abiIAudioClock_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioClock_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAudioClock_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAudioClock(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetFrequency(pu64Frequency: CPointer<*>?): Int = checkHresult(abiIAudioClock_3(ptr, pu64Frequency))
    fun GetFrequency(pu64Frequency: CValuesRef<*>?): Int = memScoped { GetFrequency(pu64Frequency?.getPointer(this)) }
    fun GetPosition(pu64Position: CPointer<*>?, pu64QPCPosition: CPointer<*>?): Int = checkHresult(abiIAudioClock_4(ptr, pu64Position, pu64QPCPosition))
    fun GetPosition(pu64Position: CValuesRef<*>?, pu64QPCPosition: CValuesRef<*>?): Int = memScoped { GetPosition(pu64Position?.getPointer(this), pu64QPCPosition?.getPointer(this)) }
    fun GetCharacteristics(pdwCharacteristics: CPointer<*>?): Int = checkHresult(abiIAudioClock_5(ptr, pdwCharacteristics))
    fun GetCharacteristics(pdwCharacteristics: CValuesRef<*>?): Int = memScoped { GetCharacteristics(pdwCharacteristics?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd63314fu, 0x3fbau, 0x4a1bu, 0x812cef96358728e7uL)
    }
}

interface IAudioClockImpl {
    fun GetFrequency(pu64Frequency: COpaquePointer?): Int
    fun GetPosition(pu64Position: COpaquePointer?, pu64QPCPosition: COpaquePointer?): Int
    fun GetCharacteristics(pdwCharacteristics: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd63314fu, 0x3fbau, 0x4a1bu, 0x812cef96358728e7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcd63314fu, 0x3fbau, 0x4a1bu, 0x812cef96358728e7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioClockImpl).GetFrequency(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioClockImpl).GetPosition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioClockImpl).GetCharacteristics(a0) } },
            ))
        }
    }
}

private fun abiIAudioClock2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IAudioClock2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDevicePosition(DevicePosition: CPointer<*>?, QPCPosition: CPointer<*>?): Int = checkHresult(abiIAudioClock2_3(ptr, DevicePosition, QPCPosition))
    fun GetDevicePosition(DevicePosition: CValuesRef<*>?, QPCPosition: CValuesRef<*>?): Int = memScoped { GetDevicePosition(DevicePosition?.getPointer(this), QPCPosition?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f49ff73u, 0x6727u, 0x49acu, 0xa008d98cf5e70048uL)
    }
}

interface IAudioClock2Impl {
    fun GetDevicePosition(DevicePosition: COpaquePointer?, QPCPosition: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f49ff73u, 0x6727u, 0x49acu, 0xa008d98cf5e70048uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6f49ff73u, 0x6727u, 0x49acu, 0xa008d98cf5e70048uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioClock2Impl).GetDevicePosition(a0, a1) } },
            ))
        }
    }
}

private fun abiIAudioClockAdjustment_3(self: COpaquePointer?, a0: Float): Int = method(self, 3).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

open class IAudioClockAdjustment(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetSampleRate(flSampleRate: Float): Int = checkHresult(abiIAudioClockAdjustment_3(ptr, flSampleRate))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6e4c0a0u, 0x46d9u, 0x4fb8u, 0xbe2157a3ef2b626cuL)
    }
}

interface IAudioClockAdjustmentImpl {
    fun SetSampleRate(flSampleRate: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6e4c0a0u, 0x46d9u, 0x4fb8u, 0xbe2157a3ef2b626cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf6e4c0a0u, 0x46d9u, 0x4fb8u, 0xbe2157a3ef2b626cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IAudioClockAdjustmentImpl).SetSampleRate(a0) } },
            ))
        }
    }
}

private fun abiIAudioEffectsChangedNotificationClient_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IAudioEffectsChangedNotificationClient(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnAudioEffectsChanged(): Int = checkHresult(abiIAudioEffectsChangedNotificationClient_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5ded44fu, 0x3c5du, 0x4b2bu, 0xbd1e5dc1ee20bbf6uL)
    }
}

interface IAudioEffectsChangedNotificationClientImpl {
    fun OnAudioEffectsChanged(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5ded44fu, 0x3c5du, 0x4b2bu, 0xbd1e5dc1ee20bbf6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa5ded44fu, 0x3c5du, 0x4b2bu, 0xbd1e5dc1ee20bbf6uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAudioEffectsChangedNotificationClientImpl).OnAudioEffectsChanged() } },
            ))
        }
    }
}

private fun abiIAudioEffectsManager_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEffectsManager_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEffectsManager_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAudioEffectsManager_6(self: COpaquePointer?, a0: CValue<GUID>, a1: Int): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1) }

open class IAudioEffectsManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RegisterAudioEffectsChangedNotificationCallback(client: CPointer<*>?): Int = checkHresult(abiIAudioEffectsManager_3(ptr, client))
    fun RegisterAudioEffectsChangedNotificationCallback(client: CValuesRef<*>?): Int = memScoped { RegisterAudioEffectsChangedNotificationCallback(client?.getPointer(this)) }
    fun UnregisterAudioEffectsChangedNotificationCallback(client: CPointer<*>?): Int = checkHresult(abiIAudioEffectsManager_4(ptr, client))
    fun UnregisterAudioEffectsChangedNotificationCallback(client: CValuesRef<*>?): Int = memScoped { UnregisterAudioEffectsChangedNotificationCallback(client?.getPointer(this)) }
    fun GetAudioEffects(effects: CPointer<*>?, numEffects: CPointer<*>?): Int = checkHresult(abiIAudioEffectsManager_5(ptr, effects, numEffects))
    fun GetAudioEffects(effects: CValuesRef<*>?, numEffects: CValuesRef<*>?): Int = memScoped { GetAudioEffects(effects?.getPointer(this), numEffects?.getPointer(this)) }
    fun SetAudioEffectState(effectId: CValue<GUID>, state: Int): Int = checkHresult(abiIAudioEffectsManager_6(ptr, effectId, state))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4460b3aeu, 0x4b44u, 0x4527u, 0x86767548a8acd260uL)
    }
}

interface IAudioEffectsManagerImpl {
    fun RegisterAudioEffectsChangedNotificationCallback(client: COpaquePointer?): Int
    fun UnregisterAudioEffectsChangedNotificationCallback(client: COpaquePointer?): Int
    fun GetAudioEffects(effects: COpaquePointer?, numEffects: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4460b3aeu, 0x4b44u, 0x4527u, 0x86767548a8acd260uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4460b3aeu, 0x4b44u, 0x4527u, 0x86767548a8acd260uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEffectsManagerImpl).RegisterAudioEffectsChangedNotificationCallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEffectsManagerImpl).UnregisterAudioEffectsChangedNotificationCallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioEffectsManagerImpl).GetAudioEffects(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiIAudioFormatEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioFormatEnumerator_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IAudioFormatEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(count: CPointer<*>?): Int = checkHresult(abiIAudioFormatEnumerator_3(ptr, count))
    fun GetCount(count: CValuesRef<*>?): Int = memScoped { GetCount(count?.getPointer(this)) }
    fun GetFormat(index: UInt, format: CPointer<*>?): Int = checkHresult(abiIAudioFormatEnumerator_4(ptr, index, format))
    fun GetFormat(index: UInt, format: CValuesRef<*>?): Int = memScoped { GetFormat(index, format?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcdaa858u, 0x895au, 0x4a22u, 0xa5eb67bda506096duL)
    }
}

interface IAudioFormatEnumeratorImpl {
    fun GetCount(count: COpaquePointer?): Int
    fun GetFormat(index: UInt, format: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcdaa858u, 0x895au, 0x4a22u, 0xa5eb67bda506096duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcdaa858u, 0x895au, 0x4a22u, 0xa5eb67bda506096duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioFormatEnumeratorImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioFormatEnumeratorImpl).GetFormat(a0, a1) } },
            ))
        }
    }
}

private fun abiIAudioInputSelector_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioInputSelector_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IAudioInputSelector(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSelection(pnIdSelected: CPointer<*>?): Int = checkHresult(abiIAudioInputSelector_3(ptr, pnIdSelected))
    fun GetSelection(pnIdSelected: CValuesRef<*>?): Int = memScoped { GetSelection(pnIdSelected?.getPointer(this)) }
    fun SetSelection(nIdSelect: UInt, pguidEventContext: CPointer<*>?): Int = checkHresult(abiIAudioInputSelector_4(ptr, nIdSelect, pguidEventContext))
    fun SetSelection(nIdSelect: UInt, pguidEventContext: CValuesRef<*>?): Int = memScoped { SetSelection(nIdSelect, pguidEventContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f03dc02u, 0x5e6eu, 0x4653u, 0x8f72a030c123d598uL)
    }
}

interface IAudioInputSelectorImpl {
    fun GetSelection(pnIdSelected: COpaquePointer?): Int
    fun SetSelection(nIdSelect: UInt, pguidEventContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f03dc02u, 0x5e6eu, 0x4653u, 0x8f72a030c123d598uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4f03dc02u, 0x5e6eu, 0x4653u, 0x8f72a030c123d598uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioInputSelectorImpl).GetSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioInputSelectorImpl).SetSelection(a0, a1) } },
            ))
        }
    }
}

private fun abiIAudioLoudness_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioLoudness_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IAudioLoudness(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetEnabled(pbEnabled: CPointer<*>?): Int = checkHresult(abiIAudioLoudness_3(ptr, pbEnabled))
    fun GetEnabled(pbEnabled: CValuesRef<*>?): Int = memScoped { GetEnabled(pbEnabled?.getPointer(this)) }
    fun SetEnabled(bEnable: Int, pguidEventContext: CPointer<*>?): Int = checkHresult(abiIAudioLoudness_4(ptr, bEnable, pguidEventContext))
    fun SetEnabled(bEnable: Int, pguidEventContext: CValuesRef<*>?): Int = memScoped { SetEnabled(bEnable, pguidEventContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d8b1437u, 0xdd53u, 0x4350u, 0x9c1b1ee2890bd938uL)
    }
}

interface IAudioLoudnessImpl {
    fun GetEnabled(pbEnabled: COpaquePointer?): Int
    fun SetEnabled(bEnable: Int, pguidEventContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d8b1437u, 0xdd53u, 0x4350u, 0x9c1b1ee2890bd938uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7d8b1437u, 0xdd53u, 0x4350u, 0x9c1b1ee2890bd938uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioLoudnessImpl).GetEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IAudioLoudnessImpl).SetEnabled(a0, a1) } },
            ))
        }
    }
}

open class IAudioMidrange(ptr: COpaquePointer) : IPerChannelDbLevel(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e54b6d7u, 0xb44bu, 0x40d9u, 0x9a9ee691d9ce6edfuL)
    }
}

interface IAudioMidrangeImpl : IPerChannelDbLevelImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e54b6d7u, 0xb44bu, 0x40d9u, 0x9a9ee691d9ce6edfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5e54b6d7u, 0xb44bu, 0x40d9u, 0x9a9ee691d9ce6edfuL), guidOf(0xc2f8e001u, 0xf205u, 0x4bc9u, 0x99bcc13b1e048ccbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioMidrangeImpl).GetChannelCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IAudioMidrangeImpl).GetLevelRange(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioMidrangeImpl).GetLevel(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as IAudioMidrangeImpl).SetLevel(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer? -> implemented(self) { (it as IAudioMidrangeImpl).SetLevelUniform(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAudioMidrangeImpl).SetLevelAllChannels(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAudioMute_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAudioMute_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAudioMute(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetMute(bMuted: Int, pguidEventContext: CPointer<*>?): Int = checkHresult(abiIAudioMute_3(ptr, bMuted, pguidEventContext))
    fun SetMute(bMuted: Int, pguidEventContext: CValuesRef<*>?): Int = memScoped { SetMute(bMuted, pguidEventContext?.getPointer(this)) }
    fun GetMute(pbMuted: CPointer<*>?): Int = checkHresult(abiIAudioMute_4(ptr, pbMuted))
    fun GetMute(pbMuted: CValuesRef<*>?): Int = memScoped { GetMute(pbMuted?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf45aeeau, 0xb74au, 0x4b6bu, 0xafad2366b6aa012euL)
    }
}

interface IAudioMuteImpl {
    fun SetMute(bMuted: Int, pguidEventContext: COpaquePointer?): Int
    fun GetMute(pbMuted: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf45aeeau, 0xb74au, 0x4b6bu, 0xafad2366b6aa012euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdf45aeeau, 0xb74au, 0x4b6bu, 0xafad2366b6aa012euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IAudioMuteImpl).SetMute(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioMuteImpl).GetMute(a0) } },
            ))
        }
    }
}

private fun abiIAudioOutputSelector_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioOutputSelector_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IAudioOutputSelector(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSelection(pnIdSelected: CPointer<*>?): Int = checkHresult(abiIAudioOutputSelector_3(ptr, pnIdSelected))
    fun GetSelection(pnIdSelected: CValuesRef<*>?): Int = memScoped { GetSelection(pnIdSelected?.getPointer(this)) }
    fun SetSelection(nIdSelect: UInt, pguidEventContext: CPointer<*>?): Int = checkHresult(abiIAudioOutputSelector_4(ptr, nIdSelect, pguidEventContext))
    fun SetSelection(nIdSelect: UInt, pguidEventContext: CValuesRef<*>?): Int = memScoped { SetSelection(nIdSelect, pguidEventContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb515f69u, 0x94a7u, 0x429eu, 0x8b9c271b3f11a3abuL)
    }
}

interface IAudioOutputSelectorImpl {
    fun GetSelection(pnIdSelected: COpaquePointer?): Int
    fun SetSelection(nIdSelect: UInt, pguidEventContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb515f69u, 0x94a7u, 0x429eu, 0x8b9c271b3f11a3abuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbb515f69u, 0x94a7u, 0x429eu, 0x8b9c271b3f11a3abuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioOutputSelectorImpl).GetSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioOutputSelectorImpl).SetSelection(a0, a1) } },
            ))
        }
    }
}

private fun abiIAudioPeakMeter_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioPeakMeter_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IAudioPeakMeter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetChannelCount(pcChannels: CPointer<*>?): Int = checkHresult(abiIAudioPeakMeter_3(ptr, pcChannels))
    fun GetChannelCount(pcChannels: CValuesRef<*>?): Int = memScoped { GetChannelCount(pcChannels?.getPointer(this)) }
    fun GetLevel(nChannel: UInt, pfLevel: CPointer<*>?): Int = checkHresult(abiIAudioPeakMeter_4(ptr, nChannel, pfLevel))
    fun GetLevel(nChannel: UInt, pfLevel: CValuesRef<*>?): Int = memScoped { GetLevel(nChannel, pfLevel?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd79923cu, 0x599u, 0x45e0u, 0xb8b6c8df7db6e796uL)
    }
}

interface IAudioPeakMeterImpl {
    fun GetChannelCount(pcChannels: COpaquePointer?): Int
    fun GetLevel(nChannel: UInt, pfLevel: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd79923cu, 0x599u, 0x45e0u, 0xb8b6c8df7db6e796uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdd79923cu, 0x599u, 0x45e0u, 0xb8b6c8df7db6e796uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioPeakMeterImpl).GetChannelCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioPeakMeterImpl).GetLevel(a0, a1) } },
            ))
        }
    }
}

private fun abiIAudioRenderClient_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIAudioRenderClient_4(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

open class IAudioRenderClient(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetBuffer(NumFramesRequested: UInt, ppData: CPointer<*>?): Int = checkHresult(abiIAudioRenderClient_3(ptr, NumFramesRequested, ppData))
    fun GetBuffer(NumFramesRequested: UInt, ppData: CValuesRef<*>?): Int = memScoped { GetBuffer(NumFramesRequested, ppData?.getPointer(this)) }
    fun ReleaseBuffer(NumFramesWritten: UInt, dwFlags: UInt): Int = checkHresult(abiIAudioRenderClient_4(ptr, NumFramesWritten, dwFlags))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf294acfcu, 0x3146u, 0x4483u, 0xa7bfaddca7c260e2uL)
    }
}

interface IAudioRenderClientImpl {
    fun GetBuffer(NumFramesRequested: UInt, ppData: COpaquePointer?): Int
    fun ReleaseBuffer(NumFramesWritten: UInt, dwFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf294acfcu, 0x3146u, 0x4483u, 0xa7bfaddca7c260e2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf294acfcu, 0x3146u, 0x4483u, 0xa7bfaddca7c260e2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioRenderClientImpl).GetBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IAudioRenderClientImpl).ReleaseBuffer(a0, a1) } },
            ))
        }
    }
}

private fun abiIAudioSessionControl_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioSessionControl_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioSessionControl_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAudioSessionControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioSessionControl_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAudioSessionControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioSessionControl_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAudioSessionControl_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioSessionControl_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAudioSessionControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetState(pRetVal: CPointer<*>?): Int = checkHresult(abiIAudioSessionControl_3(ptr, pRetVal))
    fun GetState(pRetVal: CValuesRef<*>?): Int = memScoped { GetState(pRetVal?.getPointer(this)) }
    fun GetDisplayName(pRetVal: CPointer<*>?): Int = checkHresult(abiIAudioSessionControl_4(ptr, pRetVal))
    fun GetDisplayName(pRetVal: CValuesRef<*>?): Int = memScoped { GetDisplayName(pRetVal?.getPointer(this)) }
    fun SetDisplayName(Value: CPointer<*>?, EventContext: CPointer<*>?): Int = checkHresult(abiIAudioSessionControl_5(ptr, Value, EventContext))
    fun SetDisplayName(Value: CValuesRef<*>?, EventContext: CValuesRef<*>?): Int = memScoped { SetDisplayName(Value?.getPointer(this), EventContext?.getPointer(this)) }
    fun GetIconPath(pRetVal: CPointer<*>?): Int = checkHresult(abiIAudioSessionControl_6(ptr, pRetVal))
    fun GetIconPath(pRetVal: CValuesRef<*>?): Int = memScoped { GetIconPath(pRetVal?.getPointer(this)) }
    fun SetIconPath(Value: CPointer<*>?, EventContext: CPointer<*>?): Int = checkHresult(abiIAudioSessionControl_7(ptr, Value, EventContext))
    fun SetIconPath(Value: CValuesRef<*>?, EventContext: CValuesRef<*>?): Int = memScoped { SetIconPath(Value?.getPointer(this), EventContext?.getPointer(this)) }
    fun GetGroupingParam(pRetVal: CPointer<*>?): Int = checkHresult(abiIAudioSessionControl_8(ptr, pRetVal))
    fun GetGroupingParam(pRetVal: CValuesRef<*>?): Int = memScoped { GetGroupingParam(pRetVal?.getPointer(this)) }
    fun SetGroupingParam(Override: CPointer<*>?, EventContext: CPointer<*>?): Int = checkHresult(abiIAudioSessionControl_9(ptr, Override, EventContext))
    fun SetGroupingParam(Override: CValuesRef<*>?, EventContext: CValuesRef<*>?): Int = memScoped { SetGroupingParam(Override?.getPointer(this), EventContext?.getPointer(this)) }
    fun RegisterAudioSessionNotification(NewNotifications: CPointer<*>?): Int = checkHresult(abiIAudioSessionControl_10(ptr, NewNotifications))
    fun RegisterAudioSessionNotification(NewNotifications: CValuesRef<*>?): Int = memScoped { RegisterAudioSessionNotification(NewNotifications?.getPointer(this)) }
    fun UnregisterAudioSessionNotification(NewNotifications: CPointer<*>?): Int = checkHresult(abiIAudioSessionControl_11(ptr, NewNotifications))
    fun UnregisterAudioSessionNotification(NewNotifications: CValuesRef<*>?): Int = memScoped { UnregisterAudioSessionNotification(NewNotifications?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4b1a599u, 0x7266u, 0x4319u, 0xa8cae70acb11e8cduL)
    }
}

interface IAudioSessionControlImpl {
    fun GetState(pRetVal: COpaquePointer?): Int
    fun GetDisplayName(pRetVal: COpaquePointer?): Int
    fun SetDisplayName(Value: COpaquePointer?, EventContext: COpaquePointer?): Int
    fun GetIconPath(pRetVal: COpaquePointer?): Int
    fun SetIconPath(Value: COpaquePointer?, EventContext: COpaquePointer?): Int
    fun GetGroupingParam(pRetVal: COpaquePointer?): Int
    fun SetGroupingParam(Override: COpaquePointer?, EventContext: COpaquePointer?): Int
    fun RegisterAudioSessionNotification(NewNotifications: COpaquePointer?): Int
    fun UnregisterAudioSessionNotification(NewNotifications: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4b1a599u, 0x7266u, 0x4319u, 0xa8cae70acb11e8cduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf4b1a599u, 0x7266u, 0x4319u, 0xa8cae70acb11e8cduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioSessionControlImpl).GetState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioSessionControlImpl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioSessionControlImpl).SetDisplayName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioSessionControlImpl).GetIconPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioSessionControlImpl).SetIconPath(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioSessionControlImpl).GetGroupingParam(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioSessionControlImpl).SetGroupingParam(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioSessionControlImpl).RegisterAudioSessionNotification(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioSessionControlImpl).UnregisterAudioSessionNotification(a0) } },
            ))
        }
    }
}

private fun abiIAudioSessionControl2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioSessionControl2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioSessionControl2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioSessionControl2_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAudioSessionControl2_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IAudioSessionControl2(ptr: COpaquePointer) : IAudioSessionControl(ptr) {
    fun GetSessionIdentifier(pRetVal: CPointer<*>?): Int = checkHresult(abiIAudioSessionControl2_12(ptr, pRetVal))
    fun GetSessionIdentifier(pRetVal: CValuesRef<*>?): Int = memScoped { GetSessionIdentifier(pRetVal?.getPointer(this)) }
    fun GetSessionInstanceIdentifier(pRetVal: CPointer<*>?): Int = checkHresult(abiIAudioSessionControl2_13(ptr, pRetVal))
    fun GetSessionInstanceIdentifier(pRetVal: CValuesRef<*>?): Int = memScoped { GetSessionInstanceIdentifier(pRetVal?.getPointer(this)) }
    fun GetProcessId(pRetVal: CPointer<*>?): Int = checkHresult(abiIAudioSessionControl2_14(ptr, pRetVal))
    fun GetProcessId(pRetVal: CValuesRef<*>?): Int = memScoped { GetProcessId(pRetVal?.getPointer(this)) }
    fun IsSystemSoundsSession(): Int = checkHresult(abiIAudioSessionControl2_15(ptr))
    fun SetDuckingPreference(optOut: Int): Int = checkHresult(abiIAudioSessionControl2_16(ptr, optOut))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbfb7ff88u, 0x7239u, 0x4fc9u, 0x8fa207c950be9c6duL)
    }
}

interface IAudioSessionControl2Impl : IAudioSessionControlImpl {
    fun GetSessionIdentifier(pRetVal: COpaquePointer?): Int
    fun GetSessionInstanceIdentifier(pRetVal: COpaquePointer?): Int
    fun GetProcessId(pRetVal: COpaquePointer?): Int
    fun IsSystemSoundsSession(): Int
    fun SetDuckingPreference(optOut: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbfb7ff88u, 0x7239u, 0x4fc9u, 0x8fa207c950be9c6duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbfb7ff88u, 0x7239u, 0x4fc9u, 0x8fa207c950be9c6duL), guidOf(0xf4b1a599u, 0x7266u, 0x4319u, 0xa8cae70acb11e8cduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioSessionControl2Impl).GetState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioSessionControl2Impl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioSessionControl2Impl).SetDisplayName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioSessionControl2Impl).GetIconPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioSessionControl2Impl).SetIconPath(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioSessionControl2Impl).GetGroupingParam(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioSessionControl2Impl).SetGroupingParam(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioSessionControl2Impl).RegisterAudioSessionNotification(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioSessionControl2Impl).UnregisterAudioSessionNotification(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioSessionControl2Impl).GetSessionIdentifier(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioSessionControl2Impl).GetSessionInstanceIdentifier(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioSessionControl2Impl).GetProcessId(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAudioSessionControl2Impl).IsSystemSoundsSession() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAudioSessionControl2Impl).SetDuckingPreference(a0) } },
            ))
        }
    }
}

private fun abiIAudioSessionEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioSessionEnumerator_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IAudioSessionEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(SessionCount: CPointer<*>?): Int = checkHresult(abiIAudioSessionEnumerator_3(ptr, SessionCount))
    fun GetCount(SessionCount: CValuesRef<*>?): Int = memScoped { GetCount(SessionCount?.getPointer(this)) }
    fun GetSession(SessionCount: Int, Session: CPointer<*>?): Int = checkHresult(abiIAudioSessionEnumerator_4(ptr, SessionCount, Session))
    fun GetSession(SessionCount: Int, Session: CValuesRef<*>?): Int = memScoped { GetSession(SessionCount, Session?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2f5bb11u, 0x570u, 0x40cau, 0xacdd3aa01277dee8uL)
    }
}

interface IAudioSessionEnumeratorImpl {
    fun GetCount(SessionCount: COpaquePointer?): Int
    fun GetSession(SessionCount: Int, Session: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2f5bb11u, 0x570u, 0x40cau, 0xacdd3aa01277dee8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe2f5bb11u, 0x570u, 0x40cau, 0xacdd3aa01277dee8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioSessionEnumeratorImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IAudioSessionEnumeratorImpl).GetSession(a0, a1) } },
            ))
        }
    }
}

private fun abiIAudioSessionEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAudioSessionEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAudioSessionEvents_5(self: COpaquePointer?, a0: Float, a1: Int, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Float, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIAudioSessionEvents_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

private fun abiIAudioSessionEvents_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAudioSessionEvents_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAudioSessionEvents_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IAudioSessionEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnDisplayNameChanged(NewDisplayName: CPointer<*>?, EventContext: CPointer<*>?): Int = checkHresult(abiIAudioSessionEvents_3(ptr, NewDisplayName, EventContext))
    fun OnDisplayNameChanged(NewDisplayName: CValuesRef<*>?, EventContext: CValuesRef<*>?): Int = memScoped { OnDisplayNameChanged(NewDisplayName?.getPointer(this), EventContext?.getPointer(this)) }
    fun OnIconPathChanged(NewIconPath: CPointer<*>?, EventContext: CPointer<*>?): Int = checkHresult(abiIAudioSessionEvents_4(ptr, NewIconPath, EventContext))
    fun OnIconPathChanged(NewIconPath: CValuesRef<*>?, EventContext: CValuesRef<*>?): Int = memScoped { OnIconPathChanged(NewIconPath?.getPointer(this), EventContext?.getPointer(this)) }
    fun OnSimpleVolumeChanged(NewVolume: Float, NewMute: Int, EventContext: CPointer<*>?): Int = checkHresult(abiIAudioSessionEvents_5(ptr, NewVolume, NewMute, EventContext))
    fun OnSimpleVolumeChanged(NewVolume: Float, NewMute: Int, EventContext: CValuesRef<*>?): Int = memScoped { OnSimpleVolumeChanged(NewVolume, NewMute, EventContext?.getPointer(this)) }
    fun OnChannelVolumeChanged(ChannelCount: UInt, NewChannelVolumeArray: CPointer<*>?, ChangedChannel: UInt, EventContext: CPointer<*>?): Int = checkHresult(abiIAudioSessionEvents_6(ptr, ChannelCount, NewChannelVolumeArray, ChangedChannel, EventContext))
    fun OnChannelVolumeChanged(ChannelCount: UInt, NewChannelVolumeArray: CValuesRef<*>?, ChangedChannel: UInt, EventContext: CValuesRef<*>?): Int = memScoped { OnChannelVolumeChanged(ChannelCount, NewChannelVolumeArray?.getPointer(this), ChangedChannel, EventContext?.getPointer(this)) }
    fun OnGroupingParamChanged(NewGroupingParam: CPointer<*>?, EventContext: CPointer<*>?): Int = checkHresult(abiIAudioSessionEvents_7(ptr, NewGroupingParam, EventContext))
    fun OnGroupingParamChanged(NewGroupingParam: CValuesRef<*>?, EventContext: CValuesRef<*>?): Int = memScoped { OnGroupingParamChanged(NewGroupingParam?.getPointer(this), EventContext?.getPointer(this)) }
    fun OnStateChanged(NewState: Int): Int = checkHresult(abiIAudioSessionEvents_8(ptr, NewState))
    fun OnSessionDisconnected(DisconnectReason: Int): Int = checkHresult(abiIAudioSessionEvents_9(ptr, DisconnectReason))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24918accu, 0x64b3u, 0x37c1u, 0x8ca974a66e9957a8uL)
    }
}

interface IAudioSessionEventsImpl {
    fun OnDisplayNameChanged(NewDisplayName: COpaquePointer?, EventContext: COpaquePointer?): Int
    fun OnIconPathChanged(NewIconPath: COpaquePointer?, EventContext: COpaquePointer?): Int
    fun OnSimpleVolumeChanged(NewVolume: Float, NewMute: Int, EventContext: COpaquePointer?): Int
    fun OnChannelVolumeChanged(ChannelCount: UInt, NewChannelVolumeArray: COpaquePointer?, ChangedChannel: UInt, EventContext: COpaquePointer?): Int
    fun OnGroupingParamChanged(NewGroupingParam: COpaquePointer?, EventContext: COpaquePointer?): Int
    fun OnStateChanged(NewState: Int): Int
    fun OnSessionDisconnected(DisconnectReason: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24918accu, 0x64b3u, 0x37c1u, 0x8ca974a66e9957a8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x24918accu, 0x64b3u, 0x37c1u, 0x8ca974a66e9957a8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioSessionEventsImpl).OnDisplayNameChanged(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioSessionEventsImpl).OnIconPathChanged(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IAudioSessionEventsImpl).OnSimpleVolumeChanged(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IAudioSessionEventsImpl).OnChannelVolumeChanged(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioSessionEventsImpl).OnGroupingParamChanged(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAudioSessionEventsImpl).OnStateChanged(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAudioSessionEventsImpl).OnSessionDisconnected(a0) } },
            ))
        }
    }
}

private fun abiIAudioSessionManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIAudioSessionManager_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class IAudioSessionManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetAudioSessionControl(AudioSessionGuid: CPointer<*>?, StreamFlags: UInt, SessionControl: CPointer<*>?): Int = checkHresult(abiIAudioSessionManager_3(ptr, AudioSessionGuid, StreamFlags, SessionControl))
    fun GetAudioSessionControl(AudioSessionGuid: CValuesRef<*>?, StreamFlags: UInt, SessionControl: CValuesRef<*>?): Int = memScoped { GetAudioSessionControl(AudioSessionGuid?.getPointer(this), StreamFlags, SessionControl?.getPointer(this)) }
    fun GetSimpleAudioVolume(AudioSessionGuid: CPointer<*>?, StreamFlags: UInt, AudioVolume: CPointer<*>?): Int = checkHresult(abiIAudioSessionManager_4(ptr, AudioSessionGuid, StreamFlags, AudioVolume))
    fun GetSimpleAudioVolume(AudioSessionGuid: CValuesRef<*>?, StreamFlags: UInt, AudioVolume: CValuesRef<*>?): Int = memScoped { GetSimpleAudioVolume(AudioSessionGuid?.getPointer(this), StreamFlags, AudioVolume?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbfa971f1u, 0x4d5eu, 0x40bbu, 0x935e967039bfbee4uL)
    }
}

interface IAudioSessionManagerImpl {
    fun GetAudioSessionControl(AudioSessionGuid: COpaquePointer?, StreamFlags: UInt, SessionControl: COpaquePointer?): Int
    fun GetSimpleAudioVolume(AudioSessionGuid: COpaquePointer?, StreamFlags: UInt, AudioVolume: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbfa971f1u, 0x4d5eu, 0x40bbu, 0x935e967039bfbee4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbfa971f1u, 0x4d5eu, 0x40bbu, 0x935e967039bfbee4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAudioSessionManagerImpl).GetAudioSessionControl(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAudioSessionManagerImpl).GetSimpleAudioVolume(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAudioSessionManager2_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioSessionManager2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioSessionManager2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioSessionManager2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAudioSessionManager2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAudioSessionManager2(ptr: COpaquePointer) : IAudioSessionManager(ptr) {
    fun GetSessionEnumerator(SessionEnum: CPointer<*>?): Int = checkHresult(abiIAudioSessionManager2_5(ptr, SessionEnum))
    fun GetSessionEnumerator(SessionEnum: CValuesRef<*>?): Int = memScoped { GetSessionEnumerator(SessionEnum?.getPointer(this)) }
    fun RegisterSessionNotification(SessionNotification: CPointer<*>?): Int = checkHresult(abiIAudioSessionManager2_6(ptr, SessionNotification))
    fun RegisterSessionNotification(SessionNotification: CValuesRef<*>?): Int = memScoped { RegisterSessionNotification(SessionNotification?.getPointer(this)) }
    fun UnregisterSessionNotification(SessionNotification: CPointer<*>?): Int = checkHresult(abiIAudioSessionManager2_7(ptr, SessionNotification))
    fun UnregisterSessionNotification(SessionNotification: CValuesRef<*>?): Int = memScoped { UnregisterSessionNotification(SessionNotification?.getPointer(this)) }
    fun RegisterDuckNotification(sessionID: CPointer<*>?, duckNotification: CPointer<*>?): Int = checkHresult(abiIAudioSessionManager2_8(ptr, sessionID, duckNotification))
    fun RegisterDuckNotification(sessionID: CValuesRef<*>?, duckNotification: CValuesRef<*>?): Int = memScoped { RegisterDuckNotification(sessionID?.getPointer(this), duckNotification?.getPointer(this)) }
    fun UnregisterDuckNotification(duckNotification: CPointer<*>?): Int = checkHresult(abiIAudioSessionManager2_9(ptr, duckNotification))
    fun UnregisterDuckNotification(duckNotification: CValuesRef<*>?): Int = memScoped { UnregisterDuckNotification(duckNotification?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77aa99a0u, 0x1bd6u, 0x484fu, 0x8bc72c654c9a9b6fuL)
    }
}

interface IAudioSessionManager2Impl : IAudioSessionManagerImpl {
    fun GetSessionEnumerator(SessionEnum: COpaquePointer?): Int
    fun RegisterSessionNotification(SessionNotification: COpaquePointer?): Int
    fun UnregisterSessionNotification(SessionNotification: COpaquePointer?): Int
    fun RegisterDuckNotification(sessionID: COpaquePointer?, duckNotification: COpaquePointer?): Int
    fun UnregisterDuckNotification(duckNotification: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77aa99a0u, 0x1bd6u, 0x484fu, 0x8bc72c654c9a9b6fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x77aa99a0u, 0x1bd6u, 0x484fu, 0x8bc72c654c9a9b6fuL), guidOf(0xbfa971f1u, 0x4d5eu, 0x40bbu, 0x935e967039bfbee4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAudioSessionManager2Impl).GetAudioSessionControl(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAudioSessionManager2Impl).GetSimpleAudioVolume(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioSessionManager2Impl).GetSessionEnumerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioSessionManager2Impl).RegisterSessionNotification(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioSessionManager2Impl).UnregisterSessionNotification(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioSessionManager2Impl).RegisterDuckNotification(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioSessionManager2Impl).UnregisterDuckNotification(a0) } },
            ))
        }
    }
}

private fun abiIAudioSessionNotification_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAudioSessionNotification(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnSessionCreated(NewSession: CPointer<*>?): Int = checkHresult(abiIAudioSessionNotification_3(ptr, NewSession))
    fun OnSessionCreated(NewSession: CValuesRef<*>?): Int = memScoped { OnSessionCreated(NewSession?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x641dd20bu, 0x4d41u, 0x49ccu, 0xaba3174b9477bb08uL)
    }
}

interface IAudioSessionNotificationImpl {
    fun OnSessionCreated(NewSession: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x641dd20bu, 0x4d41u, 0x49ccu, 0xaba3174b9477bb08uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x641dd20bu, 0x4d41u, 0x49ccu, 0xaba3174b9477bb08uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioSessionNotificationImpl).OnSessionCreated(a0) } },
            ))
        }
    }
}

private fun abiIAudioStateMonitor_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAudioStateMonitor_4(self: COpaquePointer?, a0: Long): Unit = method(self, 4).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), a0)

private fun abiIAudioStateMonitor_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IAudioStateMonitor(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RegisterCallback(callback: CPointer<*>?, context: CPointer<*>?, registration: CPointer<*>?): Int = checkHresult(abiIAudioStateMonitor_3(ptr, callback, context, registration))
    fun RegisterCallback(callback: CValuesRef<*>?, context: CValuesRef<*>?, registration: CValuesRef<*>?): Int = memScoped { RegisterCallback(callback?.getPointer(this), context?.getPointer(this), registration?.getPointer(this)) }
    fun UnregisterCallback(registration: Long): Unit = abiIAudioStateMonitor_4(ptr, registration)
    fun GetSoundLevel(): Int = abiIAudioStateMonitor_5(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63bd8738u, 0xe30du, 0x4c77u, 0xbf5c834e87c657e2uL)
    }
}

interface IAudioStateMonitorImpl {
    fun RegisterCallback(callback: COpaquePointer?, context: COpaquePointer?, registration: COpaquePointer?): Int
    fun GetSoundLevel(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63bd8738u, 0xe30du, 0x4c77u, 0xbf5c834e87c657e2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x63bd8738u, 0xe30du, 0x4c77u, 0xbf5c834e87c657e2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAudioStateMonitorImpl).RegisterCallback(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAudioStateMonitorImpl).GetSoundLevel() } },
            ))
        }
    }
}

private fun abiIAudioStreamVolume_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioStreamVolume_4(self: COpaquePointer?, a0: UInt, a1: Float): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Float) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIAudioStreamVolume_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIAudioStreamVolume_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIAudioStreamVolume_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IAudioStreamVolume(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetChannelCount(pdwCount: CPointer<*>?): Int = checkHresult(abiIAudioStreamVolume_3(ptr, pdwCount))
    fun GetChannelCount(pdwCount: CValuesRef<*>?): Int = memScoped { GetChannelCount(pdwCount?.getPointer(this)) }
    fun SetChannelVolume(dwIndex: UInt, fLevel: Float): Int = checkHresult(abiIAudioStreamVolume_4(ptr, dwIndex, fLevel))
    fun GetChannelVolume(dwIndex: UInt, pfLevel: CPointer<*>?): Int = checkHresult(abiIAudioStreamVolume_5(ptr, dwIndex, pfLevel))
    fun GetChannelVolume(dwIndex: UInt, pfLevel: CValuesRef<*>?): Int = memScoped { GetChannelVolume(dwIndex, pfLevel?.getPointer(this)) }
    fun SetAllVolumes(dwCount: UInt, pfVolumes: CPointer<*>?): Int = checkHresult(abiIAudioStreamVolume_6(ptr, dwCount, pfVolumes))
    fun SetAllVolumes(dwCount: UInt, pfVolumes: CValuesRef<*>?): Int = memScoped { SetAllVolumes(dwCount, pfVolumes?.getPointer(this)) }
    fun GetAllVolumes(dwCount: UInt, pfVolumes: CPointer<*>?): Int = checkHresult(abiIAudioStreamVolume_7(ptr, dwCount, pfVolumes))
    fun GetAllVolumes(dwCount: UInt, pfVolumes: CValuesRef<*>?): Int = memScoped { GetAllVolumes(dwCount, pfVolumes?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x93014887u, 0x242du, 0x4068u, 0x8a15cf5e93b90fe3uL)
    }
}

interface IAudioStreamVolumeImpl {
    fun GetChannelCount(pdwCount: COpaquePointer?): Int
    fun SetChannelVolume(dwIndex: UInt, fLevel: Float): Int
    fun GetChannelVolume(dwIndex: UInt, pfLevel: COpaquePointer?): Int
    fun SetAllVolumes(dwCount: UInt, pfVolumes: COpaquePointer?): Int
    fun GetAllVolumes(dwCount: UInt, pfVolumes: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x93014887u, 0x242du, 0x4068u, 0x8a15cf5e93b90fe3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x93014887u, 0x242du, 0x4068u, 0x8a15cf5e93b90fe3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioStreamVolumeImpl).GetChannelCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Float -> implemented(self) { (it as IAudioStreamVolumeImpl).SetChannelVolume(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioStreamVolumeImpl).GetChannelVolume(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioStreamVolumeImpl).SetAllVolumes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioStreamVolumeImpl).GetAllVolumes(a0, a1) } },
            ))
        }
    }
}

private fun abiIAudioSystemEffectsPropertyChangeNotificationClient_3(self: COpaquePointer?, a0: Int, a1: CValue<platform.windows.PROPERTYKEY>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<platform.windows.PROPERTYKEY>())) }

open class IAudioSystemEffectsPropertyChangeNotificationClient(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnPropertyChanged(type: Int, key: CValue<platform.windows.PROPERTYKEY>): Int = checkHresult(abiIAudioSystemEffectsPropertyChangeNotificationClient_3(ptr, type, key))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20049d40u, 0x56d5u, 0x400eu, 0xa2ef385599feed49uL)
    }
}

interface IAudioSystemEffectsPropertyChangeNotificationClientImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20049d40u, 0x56d5u, 0x400eu, 0xa2ef385599feed49uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20049d40u, 0x56d5u, 0x400eu, 0xa2ef385599feed49uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiIAudioSystemEffectsPropertyStore_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIAudioSystemEffectsPropertyStore_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIAudioSystemEffectsPropertyStore_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIAudioSystemEffectsPropertyStore_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAudioSystemEffectsPropertyStore_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAudioSystemEffectsPropertyStore_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioSystemEffectsPropertyStore_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAudioSystemEffectsPropertyStore(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OpenDefaultPropertyStore(stgmAccess: UInt, propStore: CPointer<*>?): Int = checkHresult(abiIAudioSystemEffectsPropertyStore_3(ptr, stgmAccess, propStore))
    fun OpenDefaultPropertyStore(stgmAccess: UInt, propStore: CValuesRef<*>?): Int = memScoped { OpenDefaultPropertyStore(stgmAccess, propStore?.getPointer(this)) }
    fun OpenUserPropertyStore(stgmAccess: UInt, propStore: CPointer<*>?): Int = checkHresult(abiIAudioSystemEffectsPropertyStore_4(ptr, stgmAccess, propStore))
    fun OpenUserPropertyStore(stgmAccess: UInt, propStore: CValuesRef<*>?): Int = memScoped { OpenUserPropertyStore(stgmAccess, propStore?.getPointer(this)) }
    fun OpenVolatilePropertyStore(stgmAccess: UInt, propStore: CPointer<*>?): Int = checkHresult(abiIAudioSystemEffectsPropertyStore_5(ptr, stgmAccess, propStore))
    fun OpenVolatilePropertyStore(stgmAccess: UInt, propStore: CValuesRef<*>?): Int = memScoped { OpenVolatilePropertyStore(stgmAccess, propStore?.getPointer(this)) }
    fun ResetUserPropertyStore(): Int = checkHresult(abiIAudioSystemEffectsPropertyStore_6(ptr))
    fun ResetVolatilePropertyStore(): Int = checkHresult(abiIAudioSystemEffectsPropertyStore_7(ptr))
    fun RegisterPropertyChangeNotification(callback: CPointer<*>?): Int = checkHresult(abiIAudioSystemEffectsPropertyStore_8(ptr, callback))
    fun RegisterPropertyChangeNotification(callback: CValuesRef<*>?): Int = memScoped { RegisterPropertyChangeNotification(callback?.getPointer(this)) }
    fun UnregisterPropertyChangeNotification(callback: CPointer<*>?): Int = checkHresult(abiIAudioSystemEffectsPropertyStore_9(ptr, callback))
    fun UnregisterPropertyChangeNotification(callback: CValuesRef<*>?): Int = memScoped { UnregisterPropertyChangeNotification(callback?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x302ae7f9u, 0xd7e0u, 0x43e4u, 0x971b1f8293613d2auL)
    }
}

interface IAudioSystemEffectsPropertyStoreImpl {
    fun OpenDefaultPropertyStore(stgmAccess: UInt, propStore: COpaquePointer?): Int
    fun OpenUserPropertyStore(stgmAccess: UInt, propStore: COpaquePointer?): Int
    fun OpenVolatilePropertyStore(stgmAccess: UInt, propStore: COpaquePointer?): Int
    fun ResetUserPropertyStore(): Int
    fun ResetVolatilePropertyStore(): Int
    fun RegisterPropertyChangeNotification(callback: COpaquePointer?): Int
    fun UnregisterPropertyChangeNotification(callback: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x302ae7f9u, 0xd7e0u, 0x43e4u, 0x971b1f8293613d2auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x302ae7f9u, 0xd7e0u, 0x43e4u, 0x971b1f8293613d2auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioSystemEffectsPropertyStoreImpl).OpenDefaultPropertyStore(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioSystemEffectsPropertyStoreImpl).OpenUserPropertyStore(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioSystemEffectsPropertyStoreImpl).OpenVolatilePropertyStore(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAudioSystemEffectsPropertyStoreImpl).ResetUserPropertyStore() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAudioSystemEffectsPropertyStoreImpl).ResetVolatilePropertyStore() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioSystemEffectsPropertyStoreImpl).RegisterPropertyChangeNotification(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioSystemEffectsPropertyStoreImpl).UnregisterPropertyChangeNotification(a0) } },
            ))
        }
    }
}

open class IAudioTreble(ptr: COpaquePointer) : IPerChannelDbLevel(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa717812u, 0x694eu, 0x4907u, 0xb74bbafa5cfdca7buL)
    }
}

interface IAudioTrebleImpl : IPerChannelDbLevelImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa717812u, 0x694eu, 0x4907u, 0xb74bbafa5cfdca7buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa717812u, 0x694eu, 0x4907u, 0xb74bbafa5cfdca7buL), guidOf(0xc2f8e001u, 0xf205u, 0x4bc9u, 0x99bcc13b1e048ccbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioTrebleImpl).GetChannelCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IAudioTrebleImpl).GetLevelRange(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioTrebleImpl).GetLevel(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as IAudioTrebleImpl).SetLevel(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer? -> implemented(self) { (it as IAudioTrebleImpl).SetLevelUniform(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAudioTrebleImpl).SetLevelAllChannels(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAudioViewManagerService_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAudioViewManagerService(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetAudioStreamWindow(hwnd: CPointer<*>?): Int = checkHresult(abiIAudioViewManagerService_3(ptr, hwnd))
    fun SetAudioStreamWindow(hwnd: CValuesRef<*>?): Int = memScoped { SetAudioStreamWindow(hwnd?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7a7ef10u, 0x1f49u, 0x45e0u, 0xad35612057cc8f74uL)
    }
}

interface IAudioViewManagerServiceImpl {
    fun SetAudioStreamWindow(hwnd: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7a7ef10u, 0x1f49u, 0x45e0u, 0xad35612057cc8f74uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa7a7ef10u, 0x1f49u, 0x45e0u, 0xad35612057cc8f74uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioViewManagerServiceImpl).SetAudioStreamWindow(a0) } },
            ))
        }
    }
}

private fun abiIAudioVolumeDuckNotification_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIAudioVolumeDuckNotification_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAudioVolumeDuckNotification(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnVolumeDuckNotification(sessionID: CPointer<*>?, countCommunicationSessions: UInt): Int = checkHresult(abiIAudioVolumeDuckNotification_3(ptr, sessionID, countCommunicationSessions))
    fun OnVolumeDuckNotification(sessionID: CValuesRef<*>?, countCommunicationSessions: UInt): Int = memScoped { OnVolumeDuckNotification(sessionID?.getPointer(this), countCommunicationSessions) }
    fun OnVolumeUnduckNotification(sessionID: CPointer<*>?): Int = checkHresult(abiIAudioVolumeDuckNotification_4(ptr, sessionID))
    fun OnVolumeUnduckNotification(sessionID: CValuesRef<*>?): Int = memScoped { OnVolumeUnduckNotification(sessionID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3b284d4u, 0x6d39u, 0x4359u, 0xb3cfb56ddb3bb39cuL)
    }
}

interface IAudioVolumeDuckNotificationImpl {
    fun OnVolumeDuckNotification(sessionID: COpaquePointer?, countCommunicationSessions: UInt): Int
    fun OnVolumeUnduckNotification(sessionID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3b284d4u, 0x6d39u, 0x4359u, 0xb3cfb56ddb3bb39cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc3b284d4u, 0x6d39u, 0x4359u, 0xb3cfb56ddb3bb39cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IAudioVolumeDuckNotificationImpl).OnVolumeDuckNotification(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioVolumeDuckNotificationImpl).OnVolumeUnduckNotification(a0) } },
            ))
        }
    }
}

open class IAudioVolumeLevel(ptr: COpaquePointer) : IPerChannelDbLevel(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fb7b48fu, 0x531du, 0x44a2u, 0xbcb35ad5a134b3dcuL)
    }
}

interface IAudioVolumeLevelImpl : IPerChannelDbLevelImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fb7b48fu, 0x531du, 0x44a2u, 0xbcb35ad5a134b3dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7fb7b48fu, 0x531du, 0x44a2u, 0xbcb35ad5a134b3dcuL), guidOf(0xc2f8e001u, 0xf205u, 0x4bc9u, 0x99bcc13b1e048ccbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioVolumeLevelImpl).GetChannelCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IAudioVolumeLevelImpl).GetLevelRange(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioVolumeLevelImpl).GetLevel(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as IAudioVolumeLevelImpl).SetLevel(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer? -> implemented(self) { (it as IAudioVolumeLevelImpl).SetLevelUniform(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAudioVolumeLevelImpl).SetLevelAllChannels(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIChannelAudioVolume_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChannelAudioVolume_4(self: COpaquePointer?, a0: UInt, a1: Float, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Float, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2))

private fun abiIChannelAudioVolume_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIChannelAudioVolume_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIChannelAudioVolume_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IChannelAudioVolume(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetChannelCount(pdwCount: CPointer<*>?): Int = checkHresult(abiIChannelAudioVolume_3(ptr, pdwCount))
    fun GetChannelCount(pdwCount: CValuesRef<*>?): Int = memScoped { GetChannelCount(pdwCount?.getPointer(this)) }
    fun SetChannelVolume(dwIndex: UInt, fLevel: Float, EventContext: CPointer<*>?): Int = checkHresult(abiIChannelAudioVolume_4(ptr, dwIndex, fLevel, EventContext))
    fun SetChannelVolume(dwIndex: UInt, fLevel: Float, EventContext: CValuesRef<*>?): Int = memScoped { SetChannelVolume(dwIndex, fLevel, EventContext?.getPointer(this)) }
    fun GetChannelVolume(dwIndex: UInt, pfLevel: CPointer<*>?): Int = checkHresult(abiIChannelAudioVolume_5(ptr, dwIndex, pfLevel))
    fun GetChannelVolume(dwIndex: UInt, pfLevel: CValuesRef<*>?): Int = memScoped { GetChannelVolume(dwIndex, pfLevel?.getPointer(this)) }
    fun SetAllVolumes(dwCount: UInt, pfVolumes: CPointer<*>?, EventContext: CPointer<*>?): Int = checkHresult(abiIChannelAudioVolume_6(ptr, dwCount, pfVolumes, EventContext))
    fun SetAllVolumes(dwCount: UInt, pfVolumes: CValuesRef<*>?, EventContext: CValuesRef<*>?): Int = memScoped { SetAllVolumes(dwCount, pfVolumes?.getPointer(this), EventContext?.getPointer(this)) }
    fun GetAllVolumes(dwCount: UInt, pfVolumes: CPointer<*>?): Int = checkHresult(abiIChannelAudioVolume_7(ptr, dwCount, pfVolumes))
    fun GetAllVolumes(dwCount: UInt, pfVolumes: CValuesRef<*>?): Int = memScoped { GetAllVolumes(dwCount, pfVolumes?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c158861u, 0xb533u, 0x4b30u, 0xb1cfe853e51c59b8uL)
    }
}

interface IChannelAudioVolumeImpl {
    fun GetChannelCount(pdwCount: COpaquePointer?): Int
    fun SetChannelVolume(dwIndex: UInt, fLevel: Float, EventContext: COpaquePointer?): Int
    fun GetChannelVolume(dwIndex: UInt, pfLevel: COpaquePointer?): Int
    fun SetAllVolumes(dwCount: UInt, pfVolumes: COpaquePointer?, EventContext: COpaquePointer?): Int
    fun GetAllVolumes(dwCount: UInt, pfVolumes: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c158861u, 0xb533u, 0x4b30u, 0xb1cfe853e51c59b8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1c158861u, 0xb533u, 0x4b30u, 0xb1cfe853e51c59b8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IChannelAudioVolumeImpl).GetChannelCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as IChannelAudioVolumeImpl).SetChannelVolume(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IChannelAudioVolumeImpl).GetChannelVolume(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IChannelAudioVolumeImpl).SetAllVolumes(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IChannelAudioVolumeImpl).GetAllVolumes(a0, a1) } },
            ))
        }
    }
}

private fun abiIConnector_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnector_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnector_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnector_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIConnector_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnector_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnector_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnector_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IConnector(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetType(pType: CPointer<*>?): Int = checkHresult(abiIConnector_3(ptr, pType))
    fun GetType(pType: CValuesRef<*>?): Int = memScoped { GetType(pType?.getPointer(this)) }
    fun GetDataFlow(pFlow: CPointer<*>?): Int = checkHresult(abiIConnector_4(ptr, pFlow))
    fun GetDataFlow(pFlow: CValuesRef<*>?): Int = memScoped { GetDataFlow(pFlow?.getPointer(this)) }
    fun ConnectTo(pConnectTo: CPointer<*>?): Int = checkHresult(abiIConnector_5(ptr, pConnectTo))
    fun ConnectTo(pConnectTo: CValuesRef<*>?): Int = memScoped { ConnectTo(pConnectTo?.getPointer(this)) }
    fun Disconnect(): Int = checkHresult(abiIConnector_6(ptr))
    fun IsConnected(pbConnected: CPointer<*>?): Int = checkHresult(abiIConnector_7(ptr, pbConnected))
    fun IsConnected(pbConnected: CValuesRef<*>?): Int = memScoped { IsConnected(pbConnected?.getPointer(this)) }
    fun GetConnectedTo(ppConTo: CPointer<*>?): Int = checkHresult(abiIConnector_8(ptr, ppConTo))
    fun GetConnectedTo(ppConTo: CValuesRef<*>?): Int = memScoped { GetConnectedTo(ppConTo?.getPointer(this)) }
    fun GetConnectorIdConnectedTo(ppwstrConnectorId: CPointer<*>?): Int = checkHresult(abiIConnector_9(ptr, ppwstrConnectorId))
    fun GetConnectorIdConnectedTo(ppwstrConnectorId: CValuesRef<*>?): Int = memScoped { GetConnectorIdConnectedTo(ppwstrConnectorId?.getPointer(this)) }
    fun GetDeviceIdConnectedTo(ppwstrDeviceId: CPointer<*>?): Int = checkHresult(abiIConnector_10(ptr, ppwstrDeviceId))
    fun GetDeviceIdConnectedTo(ppwstrDeviceId: CValuesRef<*>?): Int = memScoped { GetDeviceIdConnectedTo(ppwstrDeviceId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c2c4058u, 0x23f5u, 0x41deu, 0x877adf3af236a09euL)
    }
}

interface IConnectorImpl {
    fun GetType(pType: COpaquePointer?): Int
    fun GetDataFlow(pFlow: COpaquePointer?): Int
    fun ConnectTo(pConnectTo: COpaquePointer?): Int
    fun Disconnect(): Int
    fun IsConnected(pbConnected: COpaquePointer?): Int
    fun GetConnectedTo(ppConTo: COpaquePointer?): Int
    fun GetConnectorIdConnectedTo(ppwstrConnectorId: COpaquePointer?): Int
    fun GetDeviceIdConnectedTo(ppwstrDeviceId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c2c4058u, 0x23f5u, 0x41deu, 0x877adf3af236a09euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9c2c4058u, 0x23f5u, 0x41deu, 0x877adf3af236a09euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConnectorImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConnectorImpl).GetDataFlow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConnectorImpl).ConnectTo(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IConnectorImpl).Disconnect() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConnectorImpl).IsConnected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConnectorImpl).GetConnectedTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConnectorImpl).GetConnectorIdConnectedTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConnectorImpl).GetDeviceIdConnectedTo(a0) } },
            ))
        }
    }
}

private fun abiIControlChangeNotify_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IControlChangeNotify(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnNotify(dwSenderProcessId: UInt, pguidEventContext: CPointer<*>?): Int = checkHresult(abiIControlChangeNotify_3(ptr, dwSenderProcessId, pguidEventContext))
    fun OnNotify(dwSenderProcessId: UInt, pguidEventContext: CValuesRef<*>?): Int = memScoped { OnNotify(dwSenderProcessId, pguidEventContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa09513edu, 0xc709u, 0x4d21u, 0xbd7b5f34c47f3947uL)
    }
}

interface IControlChangeNotifyImpl {
    fun OnNotify(dwSenderProcessId: UInt, pguidEventContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa09513edu, 0xc709u, 0x4d21u, 0xbd7b5f34c47f3947uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa09513edu, 0xc709u, 0x4d21u, 0xbd7b5f34c47f3947uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IControlChangeNotifyImpl).OnNotify(a0, a1) } },
            ))
        }
    }
}

private fun abiIControlInterface_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIControlInterface_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IControlInterface(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetName(ppwstrName: CPointer<*>?): Int = checkHresult(abiIControlInterface_3(ptr, ppwstrName))
    fun GetName(ppwstrName: CValuesRef<*>?): Int = memScoped { GetName(ppwstrName?.getPointer(this)) }
    fun GetIID(pIID: CPointer<*>?): Int = checkHresult(abiIControlInterface_4(ptr, pIID))
    fun GetIID(pIID: CValuesRef<*>?): Int = memScoped { GetIID(pIID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45d37c3fu, 0x5140u, 0x444au, 0xae24400789f3cbf3uL)
    }
}

interface IControlInterfaceImpl {
    fun GetName(ppwstrName: COpaquePointer?): Int
    fun GetIID(pIID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45d37c3fu, 0x5140u, 0x444au, 0xae24400789f3cbf3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x45d37c3fu, 0x5140u, 0x444au, 0xae24400789f3cbf3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IControlInterfaceImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IControlInterfaceImpl).GetIID(a0) } },
            ))
        }
    }
}

private fun abiIDeviceSpecificProperty_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceSpecificProperty_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDeviceSpecificProperty_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDeviceSpecificProperty_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IDeviceSpecificProperty(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetType(pVType: CPointer<*>?): Int = checkHresult(abiIDeviceSpecificProperty_3(ptr, pVType))
    fun GetType(pVType: CValuesRef<*>?): Int = memScoped { GetType(pVType?.getPointer(this)) }
    fun GetValue(pvValue: CPointer<*>?, pcbValue: CPointer<*>?): Int = checkHresult(abiIDeviceSpecificProperty_4(ptr, pvValue, pcbValue))
    fun GetValue(pvValue: CValuesRef<*>?, pcbValue: CValuesRef<*>?): Int = memScoped { GetValue(pvValue?.getPointer(this), pcbValue?.getPointer(this)) }
    fun SetValue(pvValue: CPointer<*>?, cbValue: UInt, pguidEventContext: CPointer<*>?): Int = checkHresult(abiIDeviceSpecificProperty_5(ptr, pvValue, cbValue, pguidEventContext))
    fun SetValue(pvValue: CValuesRef<*>?, cbValue: UInt, pguidEventContext: CValuesRef<*>?): Int = memScoped { SetValue(pvValue?.getPointer(this), cbValue, pguidEventContext?.getPointer(this)) }
    fun Get4BRange(plMin: CPointer<*>?, plMax: CPointer<*>?, plStepping: CPointer<*>?): Int = checkHresult(abiIDeviceSpecificProperty_6(ptr, plMin, plMax, plStepping))
    fun Get4BRange(plMin: CValuesRef<*>?, plMax: CValuesRef<*>?, plStepping: CValuesRef<*>?): Int = memScoped { Get4BRange(plMin?.getPointer(this), plMax?.getPointer(this), plStepping?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b22bcbfu, 0x2586u, 0x4af0u, 0x8583205d391b807cuL)
    }
}

interface IDeviceSpecificPropertyImpl {
    fun GetType(pVType: COpaquePointer?): Int
    fun GetValue(pvValue: COpaquePointer?, pcbValue: COpaquePointer?): Int
    fun SetValue(pvValue: COpaquePointer?, cbValue: UInt, pguidEventContext: COpaquePointer?): Int
    fun Get4BRange(plMin: COpaquePointer?, plMax: COpaquePointer?, plStepping: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b22bcbfu, 0x2586u, 0x4af0u, 0x8583205d391b807cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3b22bcbfu, 0x2586u, 0x4af0u, 0x8583205d391b807cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDeviceSpecificPropertyImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDeviceSpecificPropertyImpl).GetValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDeviceSpecificPropertyImpl).SetValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDeviceSpecificPropertyImpl).Get4BRange(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDeviceTopology_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceTopology_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDeviceTopology_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceTopology_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDeviceTopology_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDeviceTopology_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceTopology_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

open class IDeviceTopology(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetConnectorCount(pCount: CPointer<*>?): Int = checkHresult(abiIDeviceTopology_3(ptr, pCount))
    fun GetConnectorCount(pCount: CValuesRef<*>?): Int = memScoped { GetConnectorCount(pCount?.getPointer(this)) }
    fun GetConnector(nIndex: UInt, ppConnector: CPointer<*>?): Int = checkHresult(abiIDeviceTopology_4(ptr, nIndex, ppConnector))
    fun GetConnector(nIndex: UInt, ppConnector: CValuesRef<*>?): Int = memScoped { GetConnector(nIndex, ppConnector?.getPointer(this)) }
    fun GetSubunitCount(pCount: CPointer<*>?): Int = checkHresult(abiIDeviceTopology_5(ptr, pCount))
    fun GetSubunitCount(pCount: CValuesRef<*>?): Int = memScoped { GetSubunitCount(pCount?.getPointer(this)) }
    fun GetSubunit(nIndex: UInt, ppSubunit: CPointer<*>?): Int = checkHresult(abiIDeviceTopology_6(ptr, nIndex, ppSubunit))
    fun GetSubunit(nIndex: UInt, ppSubunit: CValuesRef<*>?): Int = memScoped { GetSubunit(nIndex, ppSubunit?.getPointer(this)) }
    fun GetPartById(nId: UInt, ppPart: CPointer<*>?): Int = checkHresult(abiIDeviceTopology_7(ptr, nId, ppPart))
    fun GetPartById(nId: UInt, ppPart: CValuesRef<*>?): Int = memScoped { GetPartById(nId, ppPart?.getPointer(this)) }
    fun GetDeviceId(ppwstrDeviceId: CPointer<*>?): Int = checkHresult(abiIDeviceTopology_8(ptr, ppwstrDeviceId))
    fun GetDeviceId(ppwstrDeviceId: CValuesRef<*>?): Int = memScoped { GetDeviceId(ppwstrDeviceId?.getPointer(this)) }
    fun GetSignalPath(pIPartFrom: CPointer<*>?, pIPartTo: CPointer<*>?, bRejectMixedPaths: Int, ppParts: CPointer<*>?): Int = checkHresult(abiIDeviceTopology_9(ptr, pIPartFrom, pIPartTo, bRejectMixedPaths, ppParts))
    fun GetSignalPath(pIPartFrom: CValuesRef<*>?, pIPartTo: CValuesRef<*>?, bRejectMixedPaths: Int, ppParts: CValuesRef<*>?): Int = memScoped { GetSignalPath(pIPartFrom?.getPointer(this), pIPartTo?.getPointer(this), bRejectMixedPaths, ppParts?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a07407eu, 0x6497u, 0x4a18u, 0x978732f79bd0d98fuL)
    }
}

interface IDeviceTopologyImpl {
    fun GetConnectorCount(pCount: COpaquePointer?): Int
    fun GetConnector(nIndex: UInt, ppConnector: COpaquePointer?): Int
    fun GetSubunitCount(pCount: COpaquePointer?): Int
    fun GetSubunit(nIndex: UInt, ppSubunit: COpaquePointer?): Int
    fun GetPartById(nId: UInt, ppPart: COpaquePointer?): Int
    fun GetDeviceId(ppwstrDeviceId: COpaquePointer?): Int
    fun GetSignalPath(pIPartFrom: COpaquePointer?, pIPartTo: COpaquePointer?, bRejectMixedPaths: Int, ppParts: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a07407eu, 0x6497u, 0x4a18u, 0x978732f79bd0d98fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2a07407eu, 0x6497u, 0x4a18u, 0x978732f79bd0d98fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDeviceTopologyImpl).GetConnectorCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDeviceTopologyImpl).GetConnector(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDeviceTopologyImpl).GetSubunitCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDeviceTopologyImpl).GetSubunit(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDeviceTopologyImpl).GetPartById(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDeviceTopologyImpl).GetDeviceId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDeviceTopologyImpl).GetSignalPath(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIMMDevice_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIMMDevice_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMMDevice_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMMDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMMDevice(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Activate(iid: CPointer<*>?, dwClsCtx: UInt, pActivationParams: CPointer<*>?, ppInterface: CPointer<*>?): Int = checkHresult(abiIMMDevice_3(ptr, iid, dwClsCtx, pActivationParams, ppInterface))
    fun Activate(iid: CValuesRef<*>?, dwClsCtx: UInt, pActivationParams: CValuesRef<*>?, ppInterface: CValuesRef<*>?): Int = memScoped { Activate(iid?.getPointer(this), dwClsCtx, pActivationParams?.getPointer(this), ppInterface?.getPointer(this)) }
    fun OpenPropertyStore(stgmAccess: UInt, ppProperties: CPointer<*>?): Int = checkHresult(abiIMMDevice_4(ptr, stgmAccess, ppProperties))
    fun OpenPropertyStore(stgmAccess: UInt, ppProperties: CValuesRef<*>?): Int = memScoped { OpenPropertyStore(stgmAccess, ppProperties?.getPointer(this)) }
    fun GetId(ppstrId: CPointer<*>?): Int = checkHresult(abiIMMDevice_5(ptr, ppstrId))
    fun GetId(ppstrId: CValuesRef<*>?): Int = memScoped { GetId(ppstrId?.getPointer(this)) }
    fun GetState(pdwState: CPointer<*>?): Int = checkHresult(abiIMMDevice_6(ptr, pdwState))
    fun GetState(pdwState: CValuesRef<*>?): Int = memScoped { GetState(pdwState?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd666063fu, 0x1587u, 0x4e43u, 0x81f1b948e807363fuL)
    }
}

interface IMMDeviceImpl {
    fun Activate(iid: COpaquePointer?, dwClsCtx: UInt, pActivationParams: COpaquePointer?, ppInterface: COpaquePointer?): Int
    fun OpenPropertyStore(stgmAccess: UInt, ppProperties: COpaquePointer?): Int
    fun GetId(ppstrId: COpaquePointer?): Int
    fun GetState(pdwState: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd666063fu, 0x1587u, 0x4e43u, 0x81f1b948e807363fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd666063fu, 0x1587u, 0x4e43u, 0x81f1b948e807363fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMMDeviceImpl).Activate(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMMDeviceImpl).OpenPropertyStore(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMMDeviceImpl).GetId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMMDeviceImpl).GetState(a0) } },
            ))
        }
    }
}

private fun abiIMMDeviceActivator_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IMMDeviceActivator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Activate(iid: CPointer<*>?, pDevice: CPointer<*>?, pActivationParams: CPointer<*>?, ppInterface: CPointer<*>?): Int = checkHresult(abiIMMDeviceActivator_3(ptr, iid, pDevice, pActivationParams, ppInterface))
    fun Activate(iid: CValuesRef<*>?, pDevice: CValuesRef<*>?, pActivationParams: CValuesRef<*>?, ppInterface: CValuesRef<*>?): Int = memScoped { Activate(iid?.getPointer(this), pDevice?.getPointer(this), pActivationParams?.getPointer(this), ppInterface?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b0d0ea4u, 0xd0a9u, 0x4b0eu, 0x935b09516746fac0uL)
    }
}

interface IMMDeviceActivatorImpl {
    fun Activate(iid: COpaquePointer?, pDevice: COpaquePointer?, pActivationParams: COpaquePointer?, ppInterface: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b0d0ea4u, 0xd0a9u, 0x4b0eu, 0x935b09516746fac0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3b0d0ea4u, 0xd0a9u, 0x4b0eu, 0x935b09516746fac0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMMDeviceActivatorImpl).Activate(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIMMDeviceCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMMDeviceCollection_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IMMDeviceCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(pcDevices: CPointer<*>?): Int = checkHresult(abiIMMDeviceCollection_3(ptr, pcDevices))
    fun GetCount(pcDevices: CValuesRef<*>?): Int = memScoped { GetCount(pcDevices?.getPointer(this)) }
    fun Item(nDevice: UInt, ppDevice: CPointer<*>?): Int = checkHresult(abiIMMDeviceCollection_4(ptr, nDevice, ppDevice))
    fun Item(nDevice: UInt, ppDevice: CValuesRef<*>?): Int = memScoped { Item(nDevice, ppDevice?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd7a1beu, 0x7a1au, 0x44dbu, 0x8397cc5392387b5euL)
    }
}

interface IMMDeviceCollectionImpl {
    fun GetCount(pcDevices: COpaquePointer?): Int
    fun Item(nDevice: UInt, ppDevice: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd7a1beu, 0x7a1au, 0x44dbu, 0x8397cc5392387b5euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbd7a1beu, 0x7a1au, 0x44dbu, 0x8397cc5392387b5euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMMDeviceCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMMDeviceCollectionImpl).Item(a0, a1) } },
            ))
        }
    }
}

private fun abiIMMDeviceEnumerator_3(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIMMDeviceEnumerator_4(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIMMDeviceEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMMDeviceEnumerator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMMDeviceEnumerator_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMMDeviceEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EnumAudioEndpoints(dataFlow: Int, dwStateMask: UInt, ppDevices: CPointer<*>?): Int = checkHresult(abiIMMDeviceEnumerator_3(ptr, dataFlow, dwStateMask, ppDevices))
    fun EnumAudioEndpoints(dataFlow: Int, dwStateMask: UInt, ppDevices: CValuesRef<*>?): Int = memScoped { EnumAudioEndpoints(dataFlow, dwStateMask, ppDevices?.getPointer(this)) }
    fun GetDefaultAudioEndpoint(dataFlow: Int, role: Int, ppEndpoint: CPointer<*>?): Int = checkHresult(abiIMMDeviceEnumerator_4(ptr, dataFlow, role, ppEndpoint))
    fun GetDefaultAudioEndpoint(dataFlow: Int, role: Int, ppEndpoint: CValuesRef<*>?): Int = memScoped { GetDefaultAudioEndpoint(dataFlow, role, ppEndpoint?.getPointer(this)) }
    fun GetDevice(pwstrId: CPointer<*>?, ppDevice: CPointer<*>?): Int = checkHresult(abiIMMDeviceEnumerator_5(ptr, pwstrId, ppDevice))
    fun GetDevice(pwstrId: CValuesRef<*>?, ppDevice: CValuesRef<*>?): Int = memScoped { GetDevice(pwstrId?.getPointer(this), ppDevice?.getPointer(this)) }
    fun RegisterEndpointNotificationCallback(pClient: CPointer<*>?): Int = checkHresult(abiIMMDeviceEnumerator_6(ptr, pClient))
    fun RegisterEndpointNotificationCallback(pClient: CValuesRef<*>?): Int = memScoped { RegisterEndpointNotificationCallback(pClient?.getPointer(this)) }
    fun UnregisterEndpointNotificationCallback(pClient: CPointer<*>?): Int = checkHresult(abiIMMDeviceEnumerator_7(ptr, pClient))
    fun UnregisterEndpointNotificationCallback(pClient: CValuesRef<*>?): Int = memScoped { UnregisterEndpointNotificationCallback(pClient?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa95664d2u, 0x9614u, 0x4f35u, 0xa746de8db63617e6uL)
    }
}

interface IMMDeviceEnumeratorImpl {
    fun EnumAudioEndpoints(dataFlow: Int, dwStateMask: UInt, ppDevices: COpaquePointer?): Int
    fun GetDefaultAudioEndpoint(dataFlow: Int, role: Int, ppEndpoint: COpaquePointer?): Int
    fun GetDevice(pwstrId: COpaquePointer?, ppDevice: COpaquePointer?): Int
    fun RegisterEndpointNotificationCallback(pClient: COpaquePointer?): Int
    fun UnregisterEndpointNotificationCallback(pClient: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa95664d2u, 0x9614u, 0x4f35u, 0xa746de8db63617e6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa95664d2u, 0x9614u, 0x4f35u, 0xa746de8db63617e6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMMDeviceEnumeratorImpl).EnumAudioEndpoints(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IMMDeviceEnumeratorImpl).GetDefaultAudioEndpoint(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMMDeviceEnumeratorImpl).GetDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMMDeviceEnumeratorImpl).RegisterEndpointNotificationCallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMMDeviceEnumeratorImpl).UnregisterEndpointNotificationCallback(a0) } },
            ))
        }
    }
}

private fun abiIMMEndpoint_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMMEndpoint(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDataFlow(pDataFlow: CPointer<*>?): Int = checkHresult(abiIMMEndpoint_3(ptr, pDataFlow))
    fun GetDataFlow(pDataFlow: CValuesRef<*>?): Int = memScoped { GetDataFlow(pDataFlow?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1be09788u, 0x6894u, 0x4089u, 0x85869a2a6c265ac5uL)
    }
}

interface IMMEndpointImpl {
    fun GetDataFlow(pDataFlow: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1be09788u, 0x6894u, 0x4089u, 0x85869a2a6c265ac5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1be09788u, 0x6894u, 0x4089u, 0x85869a2a6c265ac5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMMEndpointImpl).GetDataFlow(a0) } },
            ))
        }
    }
}

private fun abiIMMNotificationClient_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIMMNotificationClient_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMMNotificationClient_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMMNotificationClient_6(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIMMNotificationClient_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<platform.windows.PROPERTYKEY>): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<platform.windows.PROPERTYKEY>())) }

open class IMMNotificationClient(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnDeviceStateChanged(pwstrDeviceId: CPointer<*>?, dwNewState: UInt): Int = checkHresult(abiIMMNotificationClient_3(ptr, pwstrDeviceId, dwNewState))
    fun OnDeviceStateChanged(pwstrDeviceId: CValuesRef<*>?, dwNewState: UInt): Int = memScoped { OnDeviceStateChanged(pwstrDeviceId?.getPointer(this), dwNewState) }
    fun OnDeviceAdded(pwstrDeviceId: CPointer<*>?): Int = checkHresult(abiIMMNotificationClient_4(ptr, pwstrDeviceId))
    fun OnDeviceAdded(pwstrDeviceId: CValuesRef<*>?): Int = memScoped { OnDeviceAdded(pwstrDeviceId?.getPointer(this)) }
    fun OnDeviceRemoved(pwstrDeviceId: CPointer<*>?): Int = checkHresult(abiIMMNotificationClient_5(ptr, pwstrDeviceId))
    fun OnDeviceRemoved(pwstrDeviceId: CValuesRef<*>?): Int = memScoped { OnDeviceRemoved(pwstrDeviceId?.getPointer(this)) }
    fun OnDefaultDeviceChanged(flow: Int, role: Int, pwstrDefaultDeviceId: CPointer<*>?): Int = checkHresult(abiIMMNotificationClient_6(ptr, flow, role, pwstrDefaultDeviceId))
    fun OnDefaultDeviceChanged(flow: Int, role: Int, pwstrDefaultDeviceId: CValuesRef<*>?): Int = memScoped { OnDefaultDeviceChanged(flow, role, pwstrDefaultDeviceId?.getPointer(this)) }
    fun OnPropertyValueChanged(pwstrDeviceId: CPointer<*>?, key: CValue<platform.windows.PROPERTYKEY>): Int = checkHresult(abiIMMNotificationClient_7(ptr, pwstrDeviceId, key))
    fun OnPropertyValueChanged(pwstrDeviceId: CValuesRef<*>?, key: CValue<platform.windows.PROPERTYKEY>): Int = memScoped { OnPropertyValueChanged(pwstrDeviceId?.getPointer(this), key) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7991eec9u, 0x7e89u, 0x4d85u, 0x83906c703cec60c0uL)
    }
}

interface IMMNotificationClientImpl {
    fun OnDeviceStateChanged(pwstrDeviceId: COpaquePointer?, dwNewState: UInt): Int
    fun OnDeviceAdded(pwstrDeviceId: COpaquePointer?): Int
    fun OnDeviceRemoved(pwstrDeviceId: COpaquePointer?): Int
    fun OnDefaultDeviceChanged(flow: Int, role: Int, pwstrDefaultDeviceId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7991eec9u, 0x7e89u, 0x4d85u, 0x83906c703cec60c0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7991eec9u, 0x7e89u, 0x4d85u, 0x83906c703cec60c0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMMNotificationClientImpl).OnDeviceStateChanged(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMMNotificationClientImpl).OnDeviceAdded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMMNotificationClientImpl).OnDeviceRemoved(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IMMNotificationClientImpl).OnDefaultDeviceChanged(a0, a1, a2) } },
                null,
            ))
        }
    }
}

private fun abiIMessageFilter_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): UInt = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3)).toUInt()

private fun abiIMessageFilter_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): UInt = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt()).toUInt()

private fun abiIMessageFilter_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): UInt = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt()).toUInt()

open class IMessageFilter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun HandleInComingCall(dwCallType: UInt, htaskCaller: CPointer<*>?, dwTickCount: UInt, lpInterfaceInfo: CPointer<*>?): UInt = abiIMessageFilter_3(ptr, dwCallType, htaskCaller, dwTickCount, lpInterfaceInfo)
    fun HandleInComingCall(dwCallType: UInt, htaskCaller: CValuesRef<*>?, dwTickCount: UInt, lpInterfaceInfo: CValuesRef<*>?): UInt = memScoped { HandleInComingCall(dwCallType, htaskCaller?.getPointer(this), dwTickCount, lpInterfaceInfo?.getPointer(this)) }
    fun RetryRejectedCall(htaskCallee: CPointer<*>?, dwTickCount: UInt, dwRejectType: UInt): UInt = abiIMessageFilter_4(ptr, htaskCallee, dwTickCount, dwRejectType)
    fun RetryRejectedCall(htaskCallee: CValuesRef<*>?, dwTickCount: UInt, dwRejectType: UInt): UInt = memScoped { RetryRejectedCall(htaskCallee?.getPointer(this), dwTickCount, dwRejectType) }
    fun MessagePending(htaskCallee: CPointer<*>?, dwTickCount: UInt, dwPendingType: UInt): UInt = abiIMessageFilter_5(ptr, htaskCallee, dwTickCount, dwPendingType)
    fun MessagePending(htaskCallee: CValuesRef<*>?, dwTickCount: UInt, dwPendingType: UInt): UInt = memScoped { MessagePending(htaskCallee?.getPointer(this), dwTickCount, dwPendingType) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IMessageFilterImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x16u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIPart_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPart_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPart_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPart_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPart_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPart_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPart_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPart_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPart_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPart_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPart_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIPart_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPart_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPart(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetName(ppwstrName: CPointer<*>?): Int = checkHresult(abiIPart_3(ptr, ppwstrName))
    fun GetName(ppwstrName: CValuesRef<*>?): Int = memScoped { GetName(ppwstrName?.getPointer(this)) }
    fun GetLocalId(pnId: CPointer<*>?): Int = checkHresult(abiIPart_4(ptr, pnId))
    fun GetLocalId(pnId: CValuesRef<*>?): Int = memScoped { GetLocalId(pnId?.getPointer(this)) }
    fun GetGlobalId(ppwstrGlobalId: CPointer<*>?): Int = checkHresult(abiIPart_5(ptr, ppwstrGlobalId))
    fun GetGlobalId(ppwstrGlobalId: CValuesRef<*>?): Int = memScoped { GetGlobalId(ppwstrGlobalId?.getPointer(this)) }
    fun GetPartType(pPartType: CPointer<*>?): Int = checkHresult(abiIPart_6(ptr, pPartType))
    fun GetPartType(pPartType: CValuesRef<*>?): Int = memScoped { GetPartType(pPartType?.getPointer(this)) }
    fun GetSubType(pSubType: CPointer<*>?): Int = checkHresult(abiIPart_7(ptr, pSubType))
    fun GetSubType(pSubType: CValuesRef<*>?): Int = memScoped { GetSubType(pSubType?.getPointer(this)) }
    fun GetControlInterfaceCount(pCount: CPointer<*>?): Int = checkHresult(abiIPart_8(ptr, pCount))
    fun GetControlInterfaceCount(pCount: CValuesRef<*>?): Int = memScoped { GetControlInterfaceCount(pCount?.getPointer(this)) }
    fun GetControlInterface(nIndex: UInt, ppInterfaceDesc: CPointer<*>?): Int = checkHresult(abiIPart_9(ptr, nIndex, ppInterfaceDesc))
    fun GetControlInterface(nIndex: UInt, ppInterfaceDesc: CValuesRef<*>?): Int = memScoped { GetControlInterface(nIndex, ppInterfaceDesc?.getPointer(this)) }
    fun EnumPartsIncoming(ppParts: CPointer<*>?): Int = checkHresult(abiIPart_10(ptr, ppParts))
    fun EnumPartsIncoming(ppParts: CValuesRef<*>?): Int = memScoped { EnumPartsIncoming(ppParts?.getPointer(this)) }
    fun EnumPartsOutgoing(ppParts: CPointer<*>?): Int = checkHresult(abiIPart_11(ptr, ppParts))
    fun EnumPartsOutgoing(ppParts: CValuesRef<*>?): Int = memScoped { EnumPartsOutgoing(ppParts?.getPointer(this)) }
    fun GetTopologyObject(ppTopology: CPointer<*>?): Int = checkHresult(abiIPart_12(ptr, ppTopology))
    fun GetTopologyObject(ppTopology: CValuesRef<*>?): Int = memScoped { GetTopologyObject(ppTopology?.getPointer(this)) }
    fun Activate(dwClsContext: UInt, refiid: CPointer<*>?, ppvObject: CPointer<*>?): Int = checkHresult(abiIPart_13(ptr, dwClsContext, refiid, ppvObject))
    fun Activate(dwClsContext: UInt, refiid: CValuesRef<*>?, ppvObject: CValuesRef<*>?): Int = memScoped { Activate(dwClsContext, refiid?.getPointer(this), ppvObject?.getPointer(this)) }
    fun RegisterControlChangeCallback(riid: CPointer<*>?, pNotify: CPointer<*>?): Int = checkHresult(abiIPart_14(ptr, riid, pNotify))
    fun RegisterControlChangeCallback(riid: CValuesRef<*>?, pNotify: CValuesRef<*>?): Int = memScoped { RegisterControlChangeCallback(riid?.getPointer(this), pNotify?.getPointer(this)) }
    fun UnregisterControlChangeCallback(pNotify: CPointer<*>?): Int = checkHresult(abiIPart_15(ptr, pNotify))
    fun UnregisterControlChangeCallback(pNotify: CValuesRef<*>?): Int = memScoped { UnregisterControlChangeCallback(pNotify?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae2de0e4u, 0x5bcau, 0x4f2du, 0xaa465d13f8fdb3a9uL)
    }
}

interface IPartImpl {
    fun GetName(ppwstrName: COpaquePointer?): Int
    fun GetLocalId(pnId: COpaquePointer?): Int
    fun GetGlobalId(ppwstrGlobalId: COpaquePointer?): Int
    fun GetPartType(pPartType: COpaquePointer?): Int
    fun GetSubType(pSubType: COpaquePointer?): Int
    fun GetControlInterfaceCount(pCount: COpaquePointer?): Int
    fun GetControlInterface(nIndex: UInt, ppInterfaceDesc: COpaquePointer?): Int
    fun EnumPartsIncoming(ppParts: COpaquePointer?): Int
    fun EnumPartsOutgoing(ppParts: COpaquePointer?): Int
    fun GetTopologyObject(ppTopology: COpaquePointer?): Int
    fun Activate(dwClsContext: UInt, refiid: COpaquePointer?, ppvObject: COpaquePointer?): Int
    fun RegisterControlChangeCallback(riid: COpaquePointer?, pNotify: COpaquePointer?): Int
    fun UnregisterControlChangeCallback(pNotify: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae2de0e4u, 0x5bcau, 0x4f2du, 0xaa465d13f8fdb3a9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xae2de0e4u, 0x5bcau, 0x4f2du, 0xaa465d13f8fdb3a9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartImpl).GetLocalId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartImpl).GetGlobalId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartImpl).GetPartType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartImpl).GetSubType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartImpl).GetControlInterfaceCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPartImpl).GetControlInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartImpl).EnumPartsIncoming(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartImpl).EnumPartsOutgoing(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartImpl).GetTopologyObject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPartImpl).Activate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPartImpl).RegisterControlChangeCallback(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartImpl).UnregisterControlChangeCallback(a0) } },
            ))
        }
    }
}

private fun abiIPartsList_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPartsList_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IPartsList(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(pCount: CPointer<*>?): Int = checkHresult(abiIPartsList_3(ptr, pCount))
    fun GetCount(pCount: CValuesRef<*>?): Int = memScoped { GetCount(pCount?.getPointer(this)) }
    fun GetPart(nIndex: UInt, ppPart: CPointer<*>?): Int = checkHresult(abiIPartsList_4(ptr, nIndex, ppPart))
    fun GetPart(nIndex: UInt, ppPart: CValuesRef<*>?): Int = memScoped { GetPart(nIndex, ppPart?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6daa848cu, 0x5eb0u, 0x45ccu, 0xaea5998a2cda1ffbuL)
    }
}

interface IPartsListImpl {
    fun GetCount(pCount: COpaquePointer?): Int
    fun GetPart(nIndex: UInt, ppPart: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6daa848cu, 0x5eb0u, 0x45ccu, 0xaea5998a2cda1ffbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6daa848cu, 0x5eb0u, 0x45ccu, 0xaea5998a2cda1ffbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartsListImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPartsListImpl).GetPart(a0, a1) } },
            ))
        }
    }
}

private fun abiIPerChannelDbLevel_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerChannelDbLevel_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIPerChannelDbLevel_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPerChannelDbLevel_6(self: COpaquePointer?, a0: UInt, a1: Float, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Float, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2))

private fun abiIPerChannelDbLevel_7(self: COpaquePointer?, a0: Float, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Float, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPerChannelDbLevel_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class IPerChannelDbLevel(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetChannelCount(pcChannels: CPointer<*>?): Int = checkHresult(abiIPerChannelDbLevel_3(ptr, pcChannels))
    fun GetChannelCount(pcChannels: CValuesRef<*>?): Int = memScoped { GetChannelCount(pcChannels?.getPointer(this)) }
    fun GetLevelRange(nChannel: UInt, pfMinLevelDB: CPointer<*>?, pfMaxLevelDB: CPointer<*>?, pfStepping: CPointer<*>?): Int = checkHresult(abiIPerChannelDbLevel_4(ptr, nChannel, pfMinLevelDB, pfMaxLevelDB, pfStepping))
    fun GetLevelRange(nChannel: UInt, pfMinLevelDB: CValuesRef<*>?, pfMaxLevelDB: CValuesRef<*>?, pfStepping: CValuesRef<*>?): Int = memScoped { GetLevelRange(nChannel, pfMinLevelDB?.getPointer(this), pfMaxLevelDB?.getPointer(this), pfStepping?.getPointer(this)) }
    fun GetLevel(nChannel: UInt, pfLevelDB: CPointer<*>?): Int = checkHresult(abiIPerChannelDbLevel_5(ptr, nChannel, pfLevelDB))
    fun GetLevel(nChannel: UInt, pfLevelDB: CValuesRef<*>?): Int = memScoped { GetLevel(nChannel, pfLevelDB?.getPointer(this)) }
    fun SetLevel(nChannel: UInt, fLevelDB: Float, pguidEventContext: CPointer<*>?): Int = checkHresult(abiIPerChannelDbLevel_6(ptr, nChannel, fLevelDB, pguidEventContext))
    fun SetLevel(nChannel: UInt, fLevelDB: Float, pguidEventContext: CValuesRef<*>?): Int = memScoped { SetLevel(nChannel, fLevelDB, pguidEventContext?.getPointer(this)) }
    fun SetLevelUniform(fLevelDB: Float, pguidEventContext: CPointer<*>?): Int = checkHresult(abiIPerChannelDbLevel_7(ptr, fLevelDB, pguidEventContext))
    fun SetLevelUniform(fLevelDB: Float, pguidEventContext: CValuesRef<*>?): Int = memScoped { SetLevelUniform(fLevelDB, pguidEventContext?.getPointer(this)) }
    fun SetLevelAllChannels(aLevelsDB: CPointer<*>?, cChannels: UInt, pguidEventContext: CPointer<*>?): Int = checkHresult(abiIPerChannelDbLevel_8(ptr, aLevelsDB, cChannels, pguidEventContext))
    fun SetLevelAllChannels(aLevelsDB: CValuesRef<*>?, cChannels: UInt, pguidEventContext: CValuesRef<*>?): Int = memScoped { SetLevelAllChannels(aLevelsDB?.getPointer(this), cChannels, pguidEventContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2f8e001u, 0xf205u, 0x4bc9u, 0x99bcc13b1e048ccbuL)
    }
}

interface IPerChannelDbLevelImpl {
    fun GetChannelCount(pcChannels: COpaquePointer?): Int
    fun GetLevelRange(nChannel: UInt, pfMinLevelDB: COpaquePointer?, pfMaxLevelDB: COpaquePointer?, pfStepping: COpaquePointer?): Int
    fun GetLevel(nChannel: UInt, pfLevelDB: COpaquePointer?): Int
    fun SetLevel(nChannel: UInt, fLevelDB: Float, pguidEventContext: COpaquePointer?): Int
    fun SetLevelUniform(fLevelDB: Float, pguidEventContext: COpaquePointer?): Int
    fun SetLevelAllChannels(aLevelsDB: COpaquePointer?, cChannels: UInt, pguidEventContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2f8e001u, 0xf205u, 0x4bc9u, 0x99bcc13b1e048ccbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc2f8e001u, 0xf205u, 0x4bc9u, 0x99bcc13b1e048ccbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPerChannelDbLevelImpl).GetChannelCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPerChannelDbLevelImpl).GetLevelRange(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPerChannelDbLevelImpl).GetLevel(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as IPerChannelDbLevelImpl).SetLevel(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer? -> implemented(self) { (it as IPerChannelDbLevelImpl).SetLevelUniform(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPerChannelDbLevelImpl).SetLevelAllChannels(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISimpleAudioVolume_3(self: COpaquePointer?, a0: Float, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Float, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISimpleAudioVolume_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISimpleAudioVolume_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISimpleAudioVolume_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISimpleAudioVolume(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetMasterVolume(fLevel: Float, EventContext: CPointer<*>?): Int = checkHresult(abiISimpleAudioVolume_3(ptr, fLevel, EventContext))
    fun SetMasterVolume(fLevel: Float, EventContext: CValuesRef<*>?): Int = memScoped { SetMasterVolume(fLevel, EventContext?.getPointer(this)) }
    fun GetMasterVolume(pfLevel: CPointer<*>?): Int = checkHresult(abiISimpleAudioVolume_4(ptr, pfLevel))
    fun GetMasterVolume(pfLevel: CValuesRef<*>?): Int = memScoped { GetMasterVolume(pfLevel?.getPointer(this)) }
    fun SetMute(bMute: Int, EventContext: CPointer<*>?): Int = checkHresult(abiISimpleAudioVolume_5(ptr, bMute, EventContext))
    fun SetMute(bMute: Int, EventContext: CValuesRef<*>?): Int = memScoped { SetMute(bMute, EventContext?.getPointer(this)) }
    fun GetMute(pbMute: CPointer<*>?): Int = checkHresult(abiISimpleAudioVolume_6(ptr, pbMute))
    fun GetMute(pbMute: CValuesRef<*>?): Int = memScoped { GetMute(pbMute?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x87ce5498u, 0x68d6u, 0x44e5u, 0x92156da47ef883d8uL)
    }
}

interface ISimpleAudioVolumeImpl {
    fun SetMasterVolume(fLevel: Float, EventContext: COpaquePointer?): Int
    fun GetMasterVolume(pfLevel: COpaquePointer?): Int
    fun SetMute(bMute: Int, EventContext: COpaquePointer?): Int
    fun GetMute(pbMute: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x87ce5498u, 0x68d6u, 0x44e5u, 0x92156da47ef883d8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x87ce5498u, 0x68d6u, 0x44e5u, 0x92156da47ef883d8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer? -> implemented(self) { (it as ISimpleAudioVolumeImpl).SetMasterVolume(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISimpleAudioVolumeImpl).GetMasterVolume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISimpleAudioVolumeImpl).SetMute(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISimpleAudioVolumeImpl).GetMute(a0) } },
            ))
        }
    }
}

private fun abiISpatialAudioClient_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiISpatialAudioClient_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAudioClient_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAudioClient_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAudioClient_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpatialAudioClient_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAudioClient_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpatialAudioClient_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ISpatialAudioClient(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetStaticObjectPosition(type: Int, x: CPointer<*>?, y: CPointer<*>?, z: CPointer<*>?): Int = checkHresult(abiISpatialAudioClient_3(ptr, type, x, y, z))
    fun GetStaticObjectPosition(type: Int, x: CValuesRef<*>?, y: CValuesRef<*>?, z: CValuesRef<*>?): Int = memScoped { GetStaticObjectPosition(type, x?.getPointer(this), y?.getPointer(this), z?.getPointer(this)) }
    fun GetNativeStaticObjectTypeMask(mask: CPointer<*>?): Int = checkHresult(abiISpatialAudioClient_4(ptr, mask))
    fun GetNativeStaticObjectTypeMask(mask: CValuesRef<*>?): Int = memScoped { GetNativeStaticObjectTypeMask(mask?.getPointer(this)) }
    fun GetMaxDynamicObjectCount(value0: CPointer<*>?): Int = checkHresult(abiISpatialAudioClient_5(ptr, value0))
    fun GetMaxDynamicObjectCount(value0: CValuesRef<*>?): Int = memScoped { GetMaxDynamicObjectCount(value0?.getPointer(this)) }
    fun GetSupportedAudioObjectFormatEnumerator(enumerator: CPointer<*>?): Int = checkHresult(abiISpatialAudioClient_6(ptr, enumerator))
    fun GetSupportedAudioObjectFormatEnumerator(enumerator: CValuesRef<*>?): Int = memScoped { GetSupportedAudioObjectFormatEnumerator(enumerator?.getPointer(this)) }
    fun GetMaxFrameCount(objectFormat: CPointer<*>?, frameCountPerBuffer: CPointer<*>?): Int = checkHresult(abiISpatialAudioClient_7(ptr, objectFormat, frameCountPerBuffer))
    fun GetMaxFrameCount(objectFormat: CValuesRef<*>?, frameCountPerBuffer: CValuesRef<*>?): Int = memScoped { GetMaxFrameCount(objectFormat?.getPointer(this), frameCountPerBuffer?.getPointer(this)) }
    fun IsAudioObjectFormatSupported(objectFormat: CPointer<*>?): Int = checkHresult(abiISpatialAudioClient_8(ptr, objectFormat))
    fun IsAudioObjectFormatSupported(objectFormat: CValuesRef<*>?): Int = memScoped { IsAudioObjectFormatSupported(objectFormat?.getPointer(this)) }
    fun IsSpatialAudioStreamAvailable(streamUuid: CPointer<*>?, auxiliaryInfo: CPointer<*>?): Int = checkHresult(abiISpatialAudioClient_9(ptr, streamUuid, auxiliaryInfo))
    fun IsSpatialAudioStreamAvailable(streamUuid: CValuesRef<*>?, auxiliaryInfo: CValuesRef<*>?): Int = memScoped { IsSpatialAudioStreamAvailable(streamUuid?.getPointer(this), auxiliaryInfo?.getPointer(this)) }
    fun ActivateSpatialAudioStream(activationParams: CPointer<*>?, riid: CPointer<*>?, stream: CPointer<*>?): Int = checkHresult(abiISpatialAudioClient_10(ptr, activationParams, riid, stream))
    fun ActivateSpatialAudioStream(activationParams: CValuesRef<*>?, riid: CValuesRef<*>?, stream: CValuesRef<*>?): Int = memScoped { ActivateSpatialAudioStream(activationParams?.getPointer(this), riid?.getPointer(this), stream?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbbf8e066u, 0xaaaau, 0x49beu, 0x9a4dfd2a858ea27fuL)
    }
}

interface ISpatialAudioClientImpl {
    fun GetStaticObjectPosition(type: Int, x: COpaquePointer?, y: COpaquePointer?, z: COpaquePointer?): Int
    fun GetNativeStaticObjectTypeMask(mask: COpaquePointer?): Int
    fun GetMaxDynamicObjectCount(value0: COpaquePointer?): Int
    fun GetSupportedAudioObjectFormatEnumerator(enumerator: COpaquePointer?): Int
    fun GetMaxFrameCount(objectFormat: COpaquePointer?, frameCountPerBuffer: COpaquePointer?): Int
    fun IsAudioObjectFormatSupported(objectFormat: COpaquePointer?): Int
    fun IsSpatialAudioStreamAvailable(streamUuid: COpaquePointer?, auxiliaryInfo: COpaquePointer?): Int
    fun ActivateSpatialAudioStream(activationParams: COpaquePointer?, riid: COpaquePointer?, stream: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbbf8e066u, 0xaaaau, 0x49beu, 0x9a4dfd2a858ea27fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbbf8e066u, 0xaaaau, 0x49beu, 0x9a4dfd2a858ea27fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpatialAudioClientImpl).GetStaticObjectPosition(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioClientImpl).GetNativeStaticObjectTypeMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioClientImpl).GetMaxDynamicObjectCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioClientImpl).GetSupportedAudioObjectFormatEnumerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpatialAudioClientImpl).GetMaxFrameCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioClientImpl).IsAudioObjectFormatSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpatialAudioClientImpl).IsSpatialAudioStreamAvailable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpatialAudioClientImpl).ActivateSpatialAudioStream(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISpatialAudioClient2_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISpatialAudioClient2_12(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

open class ISpatialAudioClient2(ptr: COpaquePointer) : ISpatialAudioClient(ptr) {
    fun IsOffloadCapable(category: Int, isOffloadCapable: CPointer<*>?): Int = checkHresult(abiISpatialAudioClient2_11(ptr, category, isOffloadCapable))
    fun IsOffloadCapable(category: Int, isOffloadCapable: CValuesRef<*>?): Int = memScoped { IsOffloadCapable(category, isOffloadCapable?.getPointer(this)) }
    fun GetMaxFrameCountForCategory(category: Int, offloadEnabled: Int, objectFormat: CPointer<*>?, frameCountPerBuffer: CPointer<*>?): Int = checkHresult(abiISpatialAudioClient2_12(ptr, category, offloadEnabled, objectFormat, frameCountPerBuffer))
    fun GetMaxFrameCountForCategory(category: Int, offloadEnabled: Int, objectFormat: CValuesRef<*>?, frameCountPerBuffer: CValuesRef<*>?): Int = memScoped { GetMaxFrameCountForCategory(category, offloadEnabled, objectFormat?.getPointer(this), frameCountPerBuffer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcaabe452u, 0xa66au, 0x4beeu, 0xa93ee320463f6a53uL)
    }
}

interface ISpatialAudioClient2Impl : ISpatialAudioClientImpl {
    fun IsOffloadCapable(category: Int, isOffloadCapable: COpaquePointer?): Int
    fun GetMaxFrameCountForCategory(category: Int, offloadEnabled: Int, objectFormat: COpaquePointer?, frameCountPerBuffer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcaabe452u, 0xa66au, 0x4beeu, 0xa93ee320463f6a53uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcaabe452u, 0xa66au, 0x4beeu, 0xa93ee320463f6a53uL), guidOf(0xbbf8e066u, 0xaaaau, 0x49beu, 0x9a4dfd2a858ea27fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpatialAudioClient2Impl).GetStaticObjectPosition(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioClient2Impl).GetNativeStaticObjectTypeMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioClient2Impl).GetMaxDynamicObjectCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioClient2Impl).GetSupportedAudioObjectFormatEnumerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpatialAudioClient2Impl).GetMaxFrameCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioClient2Impl).IsAudioObjectFormatSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpatialAudioClient2Impl).IsSpatialAudioStreamAvailable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpatialAudioClient2Impl).ActivateSpatialAudioStream(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISpatialAudioClient2Impl).IsOffloadCapable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpatialAudioClient2Impl).GetMaxFrameCountForCategory(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiISpatialAudioMetadataClient_3(self: COpaquePointer?, a0: UShort, a1: UShort, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiISpatialAudioMetadataClient_4(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiISpatialAudioMetadataClient_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISpatialAudioMetadataClient_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAudioMetadataClient_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpatialAudioMetadataClient(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ActivateSpatialAudioMetadataItems(maxItemCount: UShort, frameCount: UShort, metadataItemsBuffer: CPointer<*>?, metadataItems: CPointer<*>?): Int = checkHresult(abiISpatialAudioMetadataClient_3(ptr, maxItemCount, frameCount, metadataItemsBuffer, metadataItems))
    fun ActivateSpatialAudioMetadataItems(maxItemCount: UShort, frameCount: UShort, metadataItemsBuffer: CValuesRef<*>?, metadataItems: CValuesRef<*>?): Int = memScoped { ActivateSpatialAudioMetadataItems(maxItemCount, frameCount, metadataItemsBuffer?.getPointer(this), metadataItems?.getPointer(this)) }
    fun GetSpatialAudioMetadataItemsBufferLength(maxItemCount: UShort, bufferLength: CPointer<*>?): Int = checkHresult(abiISpatialAudioMetadataClient_4(ptr, maxItemCount, bufferLength))
    fun GetSpatialAudioMetadataItemsBufferLength(maxItemCount: UShort, bufferLength: CValuesRef<*>?): Int = memScoped { GetSpatialAudioMetadataItemsBufferLength(maxItemCount, bufferLength?.getPointer(this)) }
    fun ActivateSpatialAudioMetadataWriter(overflowMode: Int, metadataWriter: CPointer<*>?): Int = checkHresult(abiISpatialAudioMetadataClient_5(ptr, overflowMode, metadataWriter))
    fun ActivateSpatialAudioMetadataWriter(overflowMode: Int, metadataWriter: CValuesRef<*>?): Int = memScoped { ActivateSpatialAudioMetadataWriter(overflowMode, metadataWriter?.getPointer(this)) }
    fun ActivateSpatialAudioMetadataCopier(metadataCopier: CPointer<*>?): Int = checkHresult(abiISpatialAudioMetadataClient_6(ptr, metadataCopier))
    fun ActivateSpatialAudioMetadataCopier(metadataCopier: CValuesRef<*>?): Int = memScoped { ActivateSpatialAudioMetadataCopier(metadataCopier?.getPointer(this)) }
    fun ActivateSpatialAudioMetadataReader(metadataReader: CPointer<*>?): Int = checkHresult(abiISpatialAudioMetadataClient_7(ptr, metadataReader))
    fun ActivateSpatialAudioMetadataReader(metadataReader: CValuesRef<*>?): Int = memScoped { ActivateSpatialAudioMetadataReader(metadataReader?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x777d4a3bu, 0xf6ffu, 0x4a26u, 0x85dc68d7cdeda1d4uL)
    }
}

interface ISpatialAudioMetadataClientImpl {
    fun ActivateSpatialAudioMetadataItems(maxItemCount: UShort, frameCount: UShort, metadataItemsBuffer: COpaquePointer?, metadataItems: COpaquePointer?): Int
    fun GetSpatialAudioMetadataItemsBufferLength(maxItemCount: UShort, bufferLength: COpaquePointer?): Int
    fun ActivateSpatialAudioMetadataWriter(overflowMode: Int, metadataWriter: COpaquePointer?): Int
    fun ActivateSpatialAudioMetadataCopier(metadataCopier: COpaquePointer?): Int
    fun ActivateSpatialAudioMetadataReader(metadataReader: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x777d4a3bu, 0xf6ffu, 0x4a26u, 0x85dc68d7cdeda1d4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x777d4a3bu, 0xf6ffu, 0x4a26u, 0x85dc68d7cdeda1d4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UShort, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpatialAudioMetadataClientImpl).ActivateSpatialAudioMetadataItems(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as ISpatialAudioMetadataClientImpl).GetSpatialAudioMetadataItemsBufferLength(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISpatialAudioMetadataClientImpl).ActivateSpatialAudioMetadataWriter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioMetadataClientImpl).ActivateSpatialAudioMetadataCopier(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioMetadataClientImpl).ActivateSpatialAudioMetadataReader(a0) } },
            ))
        }
    }
}

private fun abiISpatialAudioMetadataCopier_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAudioMetadataCopier_4(self: COpaquePointer?, a0: UShort, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2), address(a3))

private fun abiISpatialAudioMetadataCopier_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISpatialAudioMetadataCopier(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Open(metadataItems: CPointer<*>?): Int = checkHresult(abiISpatialAudioMetadataCopier_3(ptr, metadataItems))
    fun Open(metadataItems: CValuesRef<*>?): Int = memScoped { Open(metadataItems?.getPointer(this)) }
    fun CopyMetadataForFrames(copyFrameCount: UShort, copyMode: Int, dstMetadataItems: CPointer<*>?, itemsCopied: CPointer<*>?): Int = checkHresult(abiISpatialAudioMetadataCopier_4(ptr, copyFrameCount, copyMode, dstMetadataItems, itemsCopied))
    fun CopyMetadataForFrames(copyFrameCount: UShort, copyMode: Int, dstMetadataItems: CValuesRef<*>?, itemsCopied: CValuesRef<*>?): Int = memScoped { CopyMetadataForFrames(copyFrameCount, copyMode, dstMetadataItems?.getPointer(this), itemsCopied?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiISpatialAudioMetadataCopier_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd224b233u, 0xe251u, 0x4fd0u, 0x9ca2d5ecf9a68404uL)
    }
}

interface ISpatialAudioMetadataCopierImpl {
    fun Open(metadataItems: COpaquePointer?): Int
    fun CopyMetadataForFrames(copyFrameCount: UShort, copyMode: Int, dstMetadataItems: COpaquePointer?, itemsCopied: COpaquePointer?): Int
    fun Close(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd224b233u, 0xe251u, 0x4fd0u, 0x9ca2d5ecf9a68404uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd224b233u, 0xe251u, 0x4fd0u, 0x9ca2d5ecf9a68404uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioMetadataCopierImpl).Open(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpatialAudioMetadataCopierImpl).CopyMetadataForFrames(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpatialAudioMetadataCopierImpl).Close() } },
            ))
        }
    }
}

private fun abiISpatialAudioMetadataItems_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAudioMetadataItems_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAudioMetadataItems_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAudioMetadataItems_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAudioMetadataItems_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpatialAudioMetadataItems(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetFrameCount(frameCount: CPointer<*>?): Int = checkHresult(abiISpatialAudioMetadataItems_3(ptr, frameCount))
    fun GetFrameCount(frameCount: CValuesRef<*>?): Int = memScoped { GetFrameCount(frameCount?.getPointer(this)) }
    fun GetItemCount(itemCount: CPointer<*>?): Int = checkHresult(abiISpatialAudioMetadataItems_4(ptr, itemCount))
    fun GetItemCount(itemCount: CValuesRef<*>?): Int = memScoped { GetItemCount(itemCount?.getPointer(this)) }
    fun GetMaxItemCount(maxItemCount: CPointer<*>?): Int = checkHresult(abiISpatialAudioMetadataItems_5(ptr, maxItemCount))
    fun GetMaxItemCount(maxItemCount: CValuesRef<*>?): Int = memScoped { GetMaxItemCount(maxItemCount?.getPointer(this)) }
    fun GetMaxValueBufferLength(maxValueBufferLength: CPointer<*>?): Int = checkHresult(abiISpatialAudioMetadataItems_6(ptr, maxValueBufferLength))
    fun GetMaxValueBufferLength(maxValueBufferLength: CValuesRef<*>?): Int = memScoped { GetMaxValueBufferLength(maxValueBufferLength?.getPointer(this)) }
    fun GetInfo(info: CPointer<*>?): Int = checkHresult(abiISpatialAudioMetadataItems_7(ptr, info))
    fun GetInfo(info: CValuesRef<*>?): Int = memScoped { GetInfo(info?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbcd7c78fu, 0x3098u, 0x4f22u, 0xb547a2f25a381269uL)
    }
}

interface ISpatialAudioMetadataItemsImpl {
    fun GetFrameCount(frameCount: COpaquePointer?): Int
    fun GetItemCount(itemCount: COpaquePointer?): Int
    fun GetMaxItemCount(maxItemCount: COpaquePointer?): Int
    fun GetMaxValueBufferLength(maxValueBufferLength: COpaquePointer?): Int
    fun GetInfo(info: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbcd7c78fu, 0x3098u, 0x4f22u, 0xb547a2f25a381269uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbcd7c78fu, 0x3098u, 0x4f22u, 0xb547a2f25a381269uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioMetadataItemsImpl).GetFrameCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioMetadataItemsImpl).GetItemCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioMetadataItemsImpl).GetMaxItemCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioMetadataItemsImpl).GetMaxValueBufferLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioMetadataItemsImpl).GetInfo(a0) } },
            ))
        }
    }
}

private fun abiISpatialAudioMetadataItemsBuffer_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiISpatialAudioMetadataItemsBuffer_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiISpatialAudioMetadataItemsBuffer_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISpatialAudioMetadataItemsBuffer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AttachToBuffer(buffer: CPointer<*>?, bufferLength: UInt): Int = checkHresult(abiISpatialAudioMetadataItemsBuffer_3(ptr, buffer, bufferLength))
    fun AttachToBuffer(buffer: CValuesRef<*>?, bufferLength: UInt): Int = memScoped { AttachToBuffer(buffer?.getPointer(this), bufferLength) }
    fun AttachToPopulatedBuffer(buffer: CPointer<*>?, bufferLength: UInt): Int = checkHresult(abiISpatialAudioMetadataItemsBuffer_4(ptr, buffer, bufferLength))
    fun AttachToPopulatedBuffer(buffer: CValuesRef<*>?, bufferLength: UInt): Int = memScoped { AttachToPopulatedBuffer(buffer?.getPointer(this), bufferLength) }
    fun DetachBuffer(): Int = checkHresult(abiISpatialAudioMetadataItemsBuffer_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42640a16u, 0xe1bdu, 0x42d9u, 0x9ff6031ab71a2dbauL)
    }
}

interface ISpatialAudioMetadataItemsBufferImpl {
    fun AttachToBuffer(buffer: COpaquePointer?, bufferLength: UInt): Int
    fun AttachToPopulatedBuffer(buffer: COpaquePointer?, bufferLength: UInt): Int
    fun DetachBuffer(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42640a16u, 0xe1bdu, 0x42d9u, 0x9ff6031ab71a2dbauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x42640a16u, 0xe1bdu, 0x42d9u, 0x9ff6031ab71a2dbauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISpatialAudioMetadataItemsBufferImpl).AttachToBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISpatialAudioMetadataItemsBufferImpl).AttachToPopulatedBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpatialAudioMetadataItemsBufferImpl).DetachBuffer() } },
            ))
        }
    }
}

private fun abiISpatialAudioMetadataReader_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAudioMetadataReader_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpatialAudioMetadataReader_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiISpatialAudioMetadataReader_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISpatialAudioMetadataReader(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Open(metadataItems: CPointer<*>?): Int = checkHresult(abiISpatialAudioMetadataReader_3(ptr, metadataItems))
    fun Open(metadataItems: CValuesRef<*>?): Int = memScoped { Open(metadataItems?.getPointer(this)) }
    fun ReadNextItem(commandCount: CPointer<*>?, frameOffset: CPointer<*>?): Int = checkHresult(abiISpatialAudioMetadataReader_4(ptr, commandCount, frameOffset))
    fun ReadNextItem(commandCount: CValuesRef<*>?, frameOffset: CValuesRef<*>?): Int = memScoped { ReadNextItem(commandCount?.getPointer(this), frameOffset?.getPointer(this)) }
    fun ReadNextItemCommand(commandID: CPointer<*>?, valueBuffer: CPointer<*>?, maxValueBufferLength: UInt, valueBufferLength: CPointer<*>?): Int = checkHresult(abiISpatialAudioMetadataReader_5(ptr, commandID, valueBuffer, maxValueBufferLength, valueBufferLength))
    fun ReadNextItemCommand(commandID: CValuesRef<*>?, valueBuffer: CValuesRef<*>?, maxValueBufferLength: UInt, valueBufferLength: CValuesRef<*>?): Int = memScoped { ReadNextItemCommand(commandID?.getPointer(this), valueBuffer?.getPointer(this), maxValueBufferLength, valueBufferLength?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiISpatialAudioMetadataReader_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb78e86a2u, 0x31d9u, 0x4c32u, 0x94d27df40fc7ebecuL)
    }
}

interface ISpatialAudioMetadataReaderImpl {
    fun Open(metadataItems: COpaquePointer?): Int
    fun ReadNextItem(commandCount: COpaquePointer?, frameOffset: COpaquePointer?): Int
    fun ReadNextItemCommand(commandID: COpaquePointer?, valueBuffer: COpaquePointer?, maxValueBufferLength: UInt, valueBufferLength: COpaquePointer?): Int
    fun Close(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb78e86a2u, 0x31d9u, 0x4c32u, 0x94d27df40fc7ebecuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb78e86a2u, 0x31d9u, 0x4c32u, 0x94d27df40fc7ebecuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioMetadataReaderImpl).Open(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpatialAudioMetadataReaderImpl).ReadNextItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ISpatialAudioMetadataReaderImpl).ReadNextItemCommand(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpatialAudioMetadataReaderImpl).Close() } },
            ))
        }
    }
}

private fun abiISpatialAudioMetadataWriter_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAudioMetadataWriter_4(self: COpaquePointer?, a0: UShort): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpatialAudioMetadataWriter_5(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?, a2: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

private fun abiISpatialAudioMetadataWriter_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISpatialAudioMetadataWriter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Open(metadataItems: CPointer<*>?): Int = checkHresult(abiISpatialAudioMetadataWriter_3(ptr, metadataItems))
    fun Open(metadataItems: CValuesRef<*>?): Int = memScoped { Open(metadataItems?.getPointer(this)) }
    fun WriteNextItem(frameOffset: UShort): Int = checkHresult(abiISpatialAudioMetadataWriter_4(ptr, frameOffset))
    fun WriteNextItemCommand(commandID: UByte, valueBuffer: CPointer<*>?, valueBufferLength: UInt): Int = checkHresult(abiISpatialAudioMetadataWriter_5(ptr, commandID, valueBuffer, valueBufferLength))
    fun WriteNextItemCommand(commandID: UByte, valueBuffer: CValuesRef<*>?, valueBufferLength: UInt): Int = memScoped { WriteNextItemCommand(commandID, valueBuffer?.getPointer(this), valueBufferLength) }
    fun Close(): Int = checkHresult(abiISpatialAudioMetadataWriter_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b17ca01u, 0x2955u, 0x444du, 0xa430537dc589a844uL)
    }
}

interface ISpatialAudioMetadataWriterImpl {
    fun Open(metadataItems: COpaquePointer?): Int
    fun WriteNextItem(frameOffset: UShort): Int
    fun WriteNextItemCommand(commandID: UByte, valueBuffer: COpaquePointer?, valueBufferLength: UInt): Int
    fun Close(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b17ca01u, 0x2955u, 0x444du, 0xa430537dc589a844uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1b17ca01u, 0x2955u, 0x444du, 0xa430537dc589a844uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioMetadataWriterImpl).Open(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as ISpatialAudioMetadataWriterImpl).WriteNextItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UByte, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ISpatialAudioMetadataWriterImpl).WriteNextItemCommand(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpatialAudioMetadataWriterImpl).Close() } },
            ))
        }
    }
}

private fun abiISpatialAudioObject_7(self: COpaquePointer?, a0: Float, a1: Float, a2: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float, Float, Float) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiISpatialAudioObject_8(self: COpaquePointer?, a0: Float): Int = method(self, 8).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

open class ISpatialAudioObject(ptr: COpaquePointer) : ISpatialAudioObjectBase(ptr) {
    fun SetPosition(x: Float, y: Float, z: Float): Int = checkHresult(abiISpatialAudioObject_7(ptr, x, y, z))
    fun SetVolume(volume: Float): Int = checkHresult(abiISpatialAudioObject_8(ptr, volume))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdde28967u, 0x521bu, 0x46e5u, 0x8f00bd6f2bc8ab1duL)
    }
}

interface ISpatialAudioObjectImpl : ISpatialAudioObjectBaseImpl {
    fun SetPosition(x: Float, y: Float, z: Float): Int
    fun SetVolume(volume: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdde28967u, 0x521bu, 0x46e5u, 0x8f00bd6f2bc8ab1duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdde28967u, 0x521bu, 0x46e5u, 0x8f00bd6f2bc8ab1duL), guidOf(0xcce0b8f2u, 0x8d4du, 0x4efbu, 0xa8cf3d6ecf1c30e0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectImpl).GetBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpatialAudioObjectImpl).SetEndOfStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectImpl).IsActive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectImpl).GetAudioObjectType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float -> implemented(self) { (it as ISpatialAudioObjectImpl).SetPosition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ISpatialAudioObjectImpl).SetVolume(a0) } },
            ))
        }
    }
}

private fun abiISpatialAudioObjectBase_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpatialAudioObjectBase_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpatialAudioObjectBase_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAudioObjectBase_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpatialAudioObjectBase(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetBuffer(buffer: CPointer<*>?, bufferLength: CPointer<*>?): Int = checkHresult(abiISpatialAudioObjectBase_3(ptr, buffer, bufferLength))
    fun GetBuffer(buffer: CValuesRef<*>?, bufferLength: CValuesRef<*>?): Int = memScoped { GetBuffer(buffer?.getPointer(this), bufferLength?.getPointer(this)) }
    fun SetEndOfStream(frameCount: UInt): Int = checkHresult(abiISpatialAudioObjectBase_4(ptr, frameCount))
    fun IsActive(isActive: CPointer<*>?): Int = checkHresult(abiISpatialAudioObjectBase_5(ptr, isActive))
    fun IsActive(isActive: CValuesRef<*>?): Int = memScoped { IsActive(isActive?.getPointer(this)) }
    fun GetAudioObjectType(audioObjectType: CPointer<*>?): Int = checkHresult(abiISpatialAudioObjectBase_6(ptr, audioObjectType))
    fun GetAudioObjectType(audioObjectType: CValuesRef<*>?): Int = memScoped { GetAudioObjectType(audioObjectType?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcce0b8f2u, 0x8d4du, 0x4efbu, 0xa8cf3d6ecf1c30e0uL)
    }
}

interface ISpatialAudioObjectBaseImpl {
    fun GetBuffer(buffer: COpaquePointer?, bufferLength: COpaquePointer?): Int
    fun SetEndOfStream(frameCount: UInt): Int
    fun IsActive(isActive: COpaquePointer?): Int
    fun GetAudioObjectType(audioObjectType: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcce0b8f2u, 0x8d4du, 0x4efbu, 0xa8cf3d6ecf1c30e0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcce0b8f2u, 0x8d4du, 0x4efbu, 0xa8cf3d6ecf1c30e0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectBaseImpl).GetBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpatialAudioObjectBaseImpl).SetEndOfStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectBaseImpl).IsActive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectBaseImpl).GetAudioObjectType(a0) } },
            ))
        }
    }
}

private fun abiISpatialAudioObjectForHrtf_7(self: COpaquePointer?, a0: Float, a1: Float, a2: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float, Float, Float) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiISpatialAudioObjectForHrtf_8(self: COpaquePointer?, a0: Float): Int = method(self, 8).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiISpatialAudioObjectForHrtf_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAudioObjectForHrtf_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpatialAudioObjectForHrtf_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAudioObjectForHrtf_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpatialAudioObjectForHrtf(ptr: COpaquePointer) : ISpatialAudioObjectBase(ptr) {
    fun SetPosition(x: Float, y: Float, z: Float): Int = checkHresult(abiISpatialAudioObjectForHrtf_7(ptr, x, y, z))
    fun SetGain(gain: Float): Int = checkHresult(abiISpatialAudioObjectForHrtf_8(ptr, gain))
    fun SetOrientation(orientation: CPointer<*>?): Int = checkHresult(abiISpatialAudioObjectForHrtf_9(ptr, orientation))
    fun SetOrientation(orientation: CValuesRef<*>?): Int = memScoped { SetOrientation(orientation?.getPointer(this)) }
    fun SetEnvironment(environment: Int): Int = checkHresult(abiISpatialAudioObjectForHrtf_10(ptr, environment))
    fun SetDistanceDecay(distanceDecay: CPointer<*>?): Int = checkHresult(abiISpatialAudioObjectForHrtf_11(ptr, distanceDecay))
    fun SetDistanceDecay(distanceDecay: CValuesRef<*>?): Int = memScoped { SetDistanceDecay(distanceDecay?.getPointer(this)) }
    fun SetDirectivity(directivity: CPointer<*>?): Int = checkHresult(abiISpatialAudioObjectForHrtf_12(ptr, directivity))
    fun SetDirectivity(directivity: CValuesRef<*>?): Int = memScoped { SetDirectivity(directivity?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7436adeu, 0x1978u, 0x4e14u, 0xaba0555bd8eb83b4uL)
    }
}

interface ISpatialAudioObjectForHrtfImpl : ISpatialAudioObjectBaseImpl {
    fun SetPosition(x: Float, y: Float, z: Float): Int
    fun SetGain(gain: Float): Int
    fun SetOrientation(orientation: COpaquePointer?): Int
    fun SetEnvironment(environment: Int): Int
    fun SetDistanceDecay(distanceDecay: COpaquePointer?): Int
    fun SetDirectivity(directivity: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7436adeu, 0x1978u, 0x4e14u, 0xaba0555bd8eb83b4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd7436adeu, 0x1978u, 0x4e14u, 0xaba0555bd8eb83b4uL), guidOf(0xcce0b8f2u, 0x8d4du, 0x4efbu, 0xa8cf3d6ecf1c30e0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectForHrtfImpl).GetBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpatialAudioObjectForHrtfImpl).SetEndOfStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectForHrtfImpl).IsActive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectForHrtfImpl).GetAudioObjectType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float -> implemented(self) { (it as ISpatialAudioObjectForHrtfImpl).SetPosition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ISpatialAudioObjectForHrtfImpl).SetGain(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectForHrtfImpl).SetOrientation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpatialAudioObjectForHrtfImpl).SetEnvironment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectForHrtfImpl).SetDistanceDecay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectForHrtfImpl).SetDirectivity(a0) } },
            ))
        }
    }
}

private fun abiISpatialAudioObjectForMetadataCommands_7(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?, a2: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

open class ISpatialAudioObjectForMetadataCommands(ptr: COpaquePointer) : ISpatialAudioObjectBase(ptr) {
    fun WriteNextMetadataCommand(commandID: UByte, valueBuffer: CPointer<*>?, valueBufferLength: UInt): Int = checkHresult(abiISpatialAudioObjectForMetadataCommands_7(ptr, commandID, valueBuffer, valueBufferLength))
    fun WriteNextMetadataCommand(commandID: UByte, valueBuffer: CValuesRef<*>?, valueBufferLength: UInt): Int = memScoped { WriteNextMetadataCommand(commandID, valueBuffer?.getPointer(this), valueBufferLength) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf2c94bu, 0xf5f9u, 0x472du, 0xaf6bc46e0ac9cd05uL)
    }
}

interface ISpatialAudioObjectForMetadataCommandsImpl : ISpatialAudioObjectBaseImpl {
    fun WriteNextMetadataCommand(commandID: UByte, valueBuffer: COpaquePointer?, valueBufferLength: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf2c94bu, 0xf5f9u, 0x472du, 0xaf6bc46e0ac9cd05uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdf2c94bu, 0xf5f9u, 0x472du, 0xaf6bc46e0ac9cd05uL), guidOf(0xcce0b8f2u, 0x8d4du, 0x4efbu, 0xa8cf3d6ecf1c30e0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectForMetadataCommandsImpl).GetBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpatialAudioObjectForMetadataCommandsImpl).SetEndOfStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectForMetadataCommandsImpl).IsActive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectForMetadataCommandsImpl).GetAudioObjectType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UByte, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ISpatialAudioObjectForMetadataCommandsImpl).WriteNextMetadataCommand(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISpatialAudioObjectForMetadataItems_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpatialAudioObjectForMetadataItems(ptr: COpaquePointer) : ISpatialAudioObjectBase(ptr) {
    fun GetSpatialAudioMetadataItems(metadataItems: CPointer<*>?): Int = checkHresult(abiISpatialAudioObjectForMetadataItems_7(ptr, metadataItems))
    fun GetSpatialAudioMetadataItems(metadataItems: CValuesRef<*>?): Int = memScoped { GetSpatialAudioMetadataItems(metadataItems?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xddea49ffu, 0x3bc0u, 0x4377u, 0x8aad9fbcfd808566uL)
    }
}

interface ISpatialAudioObjectForMetadataItemsImpl : ISpatialAudioObjectBaseImpl {
    fun GetSpatialAudioMetadataItems(metadataItems: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xddea49ffu, 0x3bc0u, 0x4377u, 0x8aad9fbcfd808566uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xddea49ffu, 0x3bc0u, 0x4377u, 0x8aad9fbcfd808566uL), guidOf(0xcce0b8f2u, 0x8d4du, 0x4efbu, 0xa8cf3d6ecf1c30e0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectForMetadataItemsImpl).GetBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpatialAudioObjectForMetadataItemsImpl).SetEndOfStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectForMetadataItemsImpl).IsActive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectForMetadataItemsImpl).GetAudioObjectType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectForMetadataItemsImpl).GetSpatialAudioMetadataItems(a0) } },
            ))
        }
    }
}

private fun abiISpatialAudioObjectRenderStream_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class ISpatialAudioObjectRenderStream(ptr: COpaquePointer) : ISpatialAudioObjectRenderStreamBase(ptr) {
    fun ActivateSpatialAudioObject(type: Int, audioObject: CPointer<*>?): Int = checkHresult(abiISpatialAudioObjectRenderStream_10(ptr, type, audioObject))
    fun ActivateSpatialAudioObject(type: Int, audioObject: CValuesRef<*>?): Int = memScoped { ActivateSpatialAudioObject(type, audioObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbab5f473u, 0xb423u, 0x477bu, 0x85f5b5a332a04153uL)
    }
}

interface ISpatialAudioObjectRenderStreamImpl : ISpatialAudioObjectRenderStreamBaseImpl {
    fun ActivateSpatialAudioObject(type: Int, audioObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbab5f473u, 0xb423u, 0x477bu, 0x85f5b5a332a04153uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbab5f473u, 0xb423u, 0x477bu, 0x85f5b5a332a04153uL), guidOf(0xfeaaf403u, 0xc1d8u, 0x450du, 0xaa05e0ccee7502a8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamImpl).GetAvailableDynamicObjectCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamImpl).GetService(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamImpl).Start() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamImpl).Stop() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamImpl).BeginUpdatingAudioObjects(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamImpl).EndUpdatingAudioObjects() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamImpl).ActivateSpatialAudioObject(a0, a1) } },
            ))
        }
    }
}

private fun abiISpatialAudioObjectRenderStreamBase_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAudioObjectRenderStreamBase_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpatialAudioObjectRenderStreamBase_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISpatialAudioObjectRenderStreamBase_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISpatialAudioObjectRenderStreamBase_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISpatialAudioObjectRenderStreamBase_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpatialAudioObjectRenderStreamBase_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISpatialAudioObjectRenderStreamBase(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetAvailableDynamicObjectCount(value0: CPointer<*>?): Int = checkHresult(abiISpatialAudioObjectRenderStreamBase_3(ptr, value0))
    fun GetAvailableDynamicObjectCount(value0: CValuesRef<*>?): Int = memScoped { GetAvailableDynamicObjectCount(value0?.getPointer(this)) }
    fun GetService(riid: CPointer<*>?, service: CPointer<*>?): Int = checkHresult(abiISpatialAudioObjectRenderStreamBase_4(ptr, riid, service))
    fun GetService(riid: CValuesRef<*>?, service: CValuesRef<*>?): Int = memScoped { GetService(riid?.getPointer(this), service?.getPointer(this)) }
    fun Start(): Int = checkHresult(abiISpatialAudioObjectRenderStreamBase_5(ptr))
    fun Stop(): Int = checkHresult(abiISpatialAudioObjectRenderStreamBase_6(ptr))
    fun Reset(): Int = checkHresult(abiISpatialAudioObjectRenderStreamBase_7(ptr))
    fun BeginUpdatingAudioObjects(availableDynamicObjectCount: CPointer<*>?, frameCountPerBuffer: CPointer<*>?): Int = checkHresult(abiISpatialAudioObjectRenderStreamBase_8(ptr, availableDynamicObjectCount, frameCountPerBuffer))
    fun BeginUpdatingAudioObjects(availableDynamicObjectCount: CValuesRef<*>?, frameCountPerBuffer: CValuesRef<*>?): Int = memScoped { BeginUpdatingAudioObjects(availableDynamicObjectCount?.getPointer(this), frameCountPerBuffer?.getPointer(this)) }
    fun EndUpdatingAudioObjects(): Int = checkHresult(abiISpatialAudioObjectRenderStreamBase_9(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfeaaf403u, 0xc1d8u, 0x450du, 0xaa05e0ccee7502a8uL)
    }
}

interface ISpatialAudioObjectRenderStreamBaseImpl {
    fun GetAvailableDynamicObjectCount(value0: COpaquePointer?): Int
    fun GetService(riid: COpaquePointer?, service: COpaquePointer?): Int
    fun Start(): Int
    fun Stop(): Int
    fun Reset(): Int
    fun BeginUpdatingAudioObjects(availableDynamicObjectCount: COpaquePointer?, frameCountPerBuffer: COpaquePointer?): Int
    fun EndUpdatingAudioObjects(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfeaaf403u, 0xc1d8u, 0x450du, 0xaa05e0ccee7502a8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfeaaf403u, 0xc1d8u, 0x450du, 0xaa05e0ccee7502a8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamBaseImpl).GetAvailableDynamicObjectCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamBaseImpl).GetService(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamBaseImpl).Start() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamBaseImpl).Stop() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamBaseImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamBaseImpl).BeginUpdatingAudioObjects(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamBaseImpl).EndUpdatingAudioObjects() } },
            ))
        }
    }
}

private fun abiISpatialAudioObjectRenderStreamForHrtf_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class ISpatialAudioObjectRenderStreamForHrtf(ptr: COpaquePointer) : ISpatialAudioObjectRenderStreamBase(ptr) {
    fun ActivateSpatialAudioObjectForHrtf(type: Int, audioObject: CPointer<*>?): Int = checkHresult(abiISpatialAudioObjectRenderStreamForHrtf_10(ptr, type, audioObject))
    fun ActivateSpatialAudioObjectForHrtf(type: Int, audioObject: CValuesRef<*>?): Int = memScoped { ActivateSpatialAudioObjectForHrtf(type, audioObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe08deef9u, 0x5363u, 0x406eu, 0x9fdc080ee247bbe0uL)
    }
}

interface ISpatialAudioObjectRenderStreamForHrtfImpl : ISpatialAudioObjectRenderStreamBaseImpl {
    fun ActivateSpatialAudioObjectForHrtf(type: Int, audioObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe08deef9u, 0x5363u, 0x406eu, 0x9fdc080ee247bbe0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe08deef9u, 0x5363u, 0x406eu, 0x9fdc080ee247bbe0uL), guidOf(0xfeaaf403u, 0xc1d8u, 0x450du, 0xaa05e0ccee7502a8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamForHrtfImpl).GetAvailableDynamicObjectCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamForHrtfImpl).GetService(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamForHrtfImpl).Start() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamForHrtfImpl).Stop() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamForHrtfImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamForHrtfImpl).BeginUpdatingAudioObjects(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamForHrtfImpl).EndUpdatingAudioObjects() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamForHrtfImpl).ActivateSpatialAudioObjectForHrtf(a0, a1) } },
            ))
        }
    }
}

private fun abiISpatialAudioObjectRenderStreamForMetadata_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISpatialAudioObjectRenderStreamForMetadata_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class ISpatialAudioObjectRenderStreamForMetadata(ptr: COpaquePointer) : ISpatialAudioObjectRenderStreamBase(ptr) {
    fun ActivateSpatialAudioObjectForMetadataCommands(type: Int, audioObject: CPointer<*>?): Int = checkHresult(abiISpatialAudioObjectRenderStreamForMetadata_10(ptr, type, audioObject))
    fun ActivateSpatialAudioObjectForMetadataCommands(type: Int, audioObject: CValuesRef<*>?): Int = memScoped { ActivateSpatialAudioObjectForMetadataCommands(type, audioObject?.getPointer(this)) }
    fun ActivateSpatialAudioObjectForMetadataItems(type: Int, audioObject: CPointer<*>?): Int = checkHresult(abiISpatialAudioObjectRenderStreamForMetadata_11(ptr, type, audioObject))
    fun ActivateSpatialAudioObjectForMetadataItems(type: Int, audioObject: CValuesRef<*>?): Int = memScoped { ActivateSpatialAudioObjectForMetadataItems(type, audioObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbbc9c907u, 0x48d5u, 0x4a2eu, 0xa0c7f7f0d67c1fb1uL)
    }
}

interface ISpatialAudioObjectRenderStreamForMetadataImpl : ISpatialAudioObjectRenderStreamBaseImpl {
    fun ActivateSpatialAudioObjectForMetadataCommands(type: Int, audioObject: COpaquePointer?): Int
    fun ActivateSpatialAudioObjectForMetadataItems(type: Int, audioObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbbc9c907u, 0x48d5u, 0x4a2eu, 0xa0c7f7f0d67c1fb1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbbc9c907u, 0x48d5u, 0x4a2eu, 0xa0c7f7f0d67c1fb1uL), guidOf(0xfeaaf403u, 0xc1d8u, 0x450du, 0xaa05e0ccee7502a8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamForMetadataImpl).GetAvailableDynamicObjectCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamForMetadataImpl).GetService(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamForMetadataImpl).Start() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamForMetadataImpl).Stop() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamForMetadataImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamForMetadataImpl).BeginUpdatingAudioObjects(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamForMetadataImpl).EndUpdatingAudioObjects() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamForMetadataImpl).ActivateSpatialAudioObjectForMetadataCommands(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISpatialAudioObjectRenderStreamForMetadataImpl).ActivateSpatialAudioObjectForMetadataItems(a0, a1) } },
            ))
        }
    }
}

private fun abiISpatialAudioObjectRenderStreamNotify_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1, a2.toInt())

open class ISpatialAudioObjectRenderStreamNotify(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnAvailableDynamicObjectCountChange(sender: CPointer<*>?, hnsComplianceDeadlineTime: Long, availableDynamicObjectCountChange: UInt): Int = checkHresult(abiISpatialAudioObjectRenderStreamNotify_3(ptr, sender, hnsComplianceDeadlineTime, availableDynamicObjectCountChange))
    fun OnAvailableDynamicObjectCountChange(sender: CValuesRef<*>?, hnsComplianceDeadlineTime: Long, availableDynamicObjectCountChange: UInt): Int = memScoped { OnAvailableDynamicObjectCountChange(sender?.getPointer(this), hnsComplianceDeadlineTime, availableDynamicObjectCountChange) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdddf83e6u, 0x68d7u, 0x4c70u, 0x883fa1836afb4a50uL)
    }
}

interface ISpatialAudioObjectRenderStreamNotifyImpl {
    fun OnAvailableDynamicObjectCountChange(sender: COpaquePointer?, hnsComplianceDeadlineTime: Long, availableDynamicObjectCountChange: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdddf83e6u, 0x68d7u, 0x4c70u, 0x883fa1836afb4a50uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdddf83e6u, 0x68d7u, 0x4c70u, 0x883fa1836afb4a50uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long, a2: UInt -> implemented(self) { (it as ISpatialAudioObjectRenderStreamNotifyImpl).OnAvailableDynamicObjectCountChange(a0, a1, a2) } },
            ))
        }
    }
}

open class ISubunit(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82149a85u, 0xdba6u, 0x4487u, 0x86bbea8f7fefcc71uL)
    }
}

interface ISubunitImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82149a85u, 0xdba6u, 0x4487u, 0x86bbea8f7fefcc71uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x82149a85u, 0xdba6u, 0x4487u, 0x86bbea8f7fefcc71uL)), listOf(
            ))
        }
    }
}

class MIDIEVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var dwDeltaTime: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwStreamID: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwEvent: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val dwParms: CPointer<UIntVar> get() = arrayMemberAt(12L)
}

class MIDIHDR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 1)

    var lpData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwBufferLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwBytesRecorded: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwUser: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lpNext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(28L).value
        set(value) {
            memberAt<COpaquePointerVar>(28L).value = value
        }
    var reserved: ULong
        get() = memberAt<ULongVar>(36L).value
        set(value) {
            memberAt<ULongVar>(36L).value = value
        }
    var dwOffset: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    val dwReserved: CPointer<ULongVar> get() = arrayMemberAt(48L)
}

class MIDIINCAPS2A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(92, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var vDriverVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szPname: CPointer<ByteVar> get() = arrayMemberAt(8L)
    var dwSupport: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val ManufacturerGuid: GUID get() = memberAt(44L)
    val ProductGuid: GUID get() = memberAt(60L)
    val NameGuid: GUID get() = memberAt(76L)
}

class MIDIINCAPS2W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(124, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var vDriverVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szPname: CPointer<UShortVar> get() = arrayMemberAt(8L)
    var dwSupport: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    val ManufacturerGuid: GUID get() = memberAt(76L)
    val ProductGuid: GUID get() = memberAt(92L)
    val NameGuid: GUID get() = memberAt(108L)
}

class MIDIINCAPSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var vDriverVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szPname: CPointer<ByteVar> get() = arrayMemberAt(8L)
    var dwSupport: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class MIDIINCAPSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(76, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var vDriverVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szPname: CPointer<UShortVar> get() = arrayMemberAt(8L)
    var dwSupport: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

class MIDIOUTCAPS2A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(100, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var vDriverVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szPname: CPointer<ByteVar> get() = arrayMemberAt(8L)
    var wTechnology: UShort
        get() = memberAt<UShortVar>(40L).value
        set(value) {
            memberAt<UShortVar>(40L).value = value
        }
    var wVoices: UShort
        get() = memberAt<UShortVar>(42L).value
        set(value) {
            memberAt<UShortVar>(42L).value = value
        }
    var wNotes: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    var wChannelMask: UShort
        get() = memberAt<UShortVar>(46L).value
        set(value) {
            memberAt<UShortVar>(46L).value = value
        }
    var dwSupport: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val ManufacturerGuid: GUID get() = memberAt(52L)
    val ProductGuid: GUID get() = memberAt(68L)
    val NameGuid: GUID get() = memberAt(84L)
}

class MIDIOUTCAPS2W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(132, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var vDriverVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szPname: CPointer<UShortVar> get() = arrayMemberAt(8L)
    var wTechnology: UShort
        get() = memberAt<UShortVar>(72L).value
        set(value) {
            memberAt<UShortVar>(72L).value = value
        }
    var wVoices: UShort
        get() = memberAt<UShortVar>(74L).value
        set(value) {
            memberAt<UShortVar>(74L).value = value
        }
    var wNotes: UShort
        get() = memberAt<UShortVar>(76L).value
        set(value) {
            memberAt<UShortVar>(76L).value = value
        }
    var wChannelMask: UShort
        get() = memberAt<UShortVar>(78L).value
        set(value) {
            memberAt<UShortVar>(78L).value = value
        }
    var dwSupport: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    val ManufacturerGuid: GUID get() = memberAt(84L)
    val ProductGuid: GUID get() = memberAt(100L)
    val NameGuid: GUID get() = memberAt(116L)
}

class MIDIOUTCAPSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var vDriverVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szPname: CPointer<ByteVar> get() = arrayMemberAt(8L)
    var wTechnology: UShort
        get() = memberAt<UShortVar>(40L).value
        set(value) {
            memberAt<UShortVar>(40L).value = value
        }
    var wVoices: UShort
        get() = memberAt<UShortVar>(42L).value
        set(value) {
            memberAt<UShortVar>(42L).value = value
        }
    var wNotes: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    var wChannelMask: UShort
        get() = memberAt<UShortVar>(46L).value
        set(value) {
            memberAt<UShortVar>(46L).value = value
        }
    var dwSupport: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class MIDIOUTCAPSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(84, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var vDriverVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szPname: CPointer<UShortVar> get() = arrayMemberAt(8L)
    var wTechnology: UShort
        get() = memberAt<UShortVar>(72L).value
        set(value) {
            memberAt<UShortVar>(72L).value = value
        }
    var wVoices: UShort
        get() = memberAt<UShortVar>(74L).value
        set(value) {
            memberAt<UShortVar>(74L).value = value
        }
    var wNotes: UShort
        get() = memberAt<UShortVar>(76L).value
        set(value) {
            memberAt<UShortVar>(76L).value = value
        }
    var wChannelMask: UShort
        get() = memberAt<UShortVar>(78L).value
        set(value) {
            memberAt<UShortVar>(78L).value = value
        }
    var dwSupport: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
}

class MIDIPROPTEMPO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwTempo: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class MIDIPROPTIMEDIV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwTimeDiv: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class MIDISTRMBUFFVER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMid: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwOEMVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias MIDI_WAVE_OPEN_TYPE = UInt

const val CALLBACK_TYPEMASK: UInt = 0x70000u

const val CALLBACK_NULL: UInt = 0x0u

const val CALLBACK_WINDOW: UInt = 0x10000u

const val CALLBACK_TASK: UInt = 0x20000u

const val CALLBACK_FUNCTION: UInt = 0x30000u

const val CALLBACK_THREAD: UInt = 0x20000u

const val CALLBACK_EVENT: UInt = 0x50000u

const val WAVE_FORMAT_QUERY: UInt = 0x1u

const val WAVE_ALLOWSYNC: UInt = 0x2u

const val WAVE_MAPPED: UInt = 0x4u

const val WAVE_FORMAT_DIRECT: UInt = 0x8u

const val WAVE_FORMAT_DIRECT_QUERY: UInt = 0x9u

const val WAVE_MAPPED_DEFAULT_COMMUNICATION_DEVICE: UInt = 0x10u

const val MIDI_IO_STATUS: UInt = 0x20u

class MIXERCAPS2A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var vDriverVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szPname: CPointer<ByteVar> get() = arrayMemberAt(8L)
    var fdwSupport: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var cDestinations: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    val ManufacturerGuid: GUID get() = memberAt(48L)
    val ProductGuid: GUID get() = memberAt(64L)
    val NameGuid: GUID get() = memberAt(80L)
}

class MIXERCAPS2W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var vDriverVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szPname: CPointer<UShortVar> get() = arrayMemberAt(8L)
    var fdwSupport: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var cDestinations: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    val ManufacturerGuid: GUID get() = memberAt(80L)
    val ProductGuid: GUID get() = memberAt(96L)
    val NameGuid: GUID get() = memberAt(112L)
}

class MIXERCAPSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var vDriverVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szPname: CPointer<ByteVar> get() = arrayMemberAt(8L)
    var fdwSupport: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var cDestinations: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class MIXERCAPSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var vDriverVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szPname: CPointer<UShortVar> get() = arrayMemberAt(8L)
    var fdwSupport: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var cDestinations: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
}

class MIXERCONTROLA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(148, 1)

    class _Bounds_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 1)

        class _Anonymous1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 1)

            var lMinimum: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var lMaximum: Int
                get() = memberAt<IntVar>(4L).value
                set(value) {
                    memberAt<IntVar>(4L).value = value
                }
        }

        class _Anonymous2_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 1)

            var dwMinimum: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var dwMaximum: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        val Anonymous1: _Anonymous1_e__Struct get() = memberAt(0L)
        val Anonymous2: _Anonymous2_e__Struct get() = memberAt(0L)
        val dwReserved: CPointer<UIntVar> get() = arrayMemberAt(0L)
    }

    class _Metrics_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 1)

        var cSteps: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var cbCustomData: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val dwReserved: CPointer<UIntVar> get() = arrayMemberAt(0L)
    }

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwControlID: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwControlType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var fdwControl: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cMultipleItems: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val szShortName: CPointer<ByteVar> get() = arrayMemberAt(20L)
    val szName: CPointer<ByteVar> get() = arrayMemberAt(36L)
    val Bounds: _Bounds_e__Union get() = memberAt(100L)
    val Metrics: _Metrics_e__Union get() = memberAt(124L)
}

class MIXERCONTROLDETAILS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 1)

        var hwndOwner: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var cMultipleItems: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwControlID: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cChannels: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(12L)
    var cbDetails: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var paDetails: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class MIXERCONTROLDETAILS_BOOLEAN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var fValue: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class MIXERCONTROLDETAILS_LISTTEXTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 1)

    var dwParam1: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwParam2: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szName: CPointer<ByteVar> get() = arrayMemberAt(8L)
}

class MIXERCONTROLDETAILS_LISTTEXTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 1)

    var dwParam1: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwParam2: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szName: CPointer<UShortVar> get() = arrayMemberAt(8L)
}

class MIXERCONTROLDETAILS_SIGNED(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var lValue: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class MIXERCONTROLDETAILS_UNSIGNED(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var dwValue: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class MIXERCONTROLW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(228, 1)

    class _Bounds_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 1)

        class _Anonymous1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 1)

            var lMinimum: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var lMaximum: Int
                get() = memberAt<IntVar>(4L).value
                set(value) {
                    memberAt<IntVar>(4L).value = value
                }
        }

        class _Anonymous2_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 1)

            var dwMinimum: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var dwMaximum: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        val Anonymous1: _Anonymous1_e__Struct get() = memberAt(0L)
        val Anonymous2: _Anonymous2_e__Struct get() = memberAt(0L)
        val dwReserved: CPointer<UIntVar> get() = arrayMemberAt(0L)
    }

    class _Metrics_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 1)

        var cSteps: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var cbCustomData: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val dwReserved: CPointer<UIntVar> get() = arrayMemberAt(0L)
    }

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwControlID: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwControlType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var fdwControl: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cMultipleItems: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val szShortName: CPointer<UShortVar> get() = arrayMemberAt(20L)
    val szName: CPointer<UShortVar> get() = arrayMemberAt(52L)
    val Bounds: _Bounds_e__Union get() = memberAt(180L)
    val Metrics: _Metrics_e__Union get() = memberAt(204L)
}

class MIXERLINEA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(172, 1)

    class _Target_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(48, 1)

        var dwType: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var dwDeviceID: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
        var wMid: UShort
            get() = memberAt<UShortVar>(8L).value
            set(value) {
                memberAt<UShortVar>(8L).value = value
            }
        var wPid: UShort
            get() = memberAt<UShortVar>(10L).value
            set(value) {
                memberAt<UShortVar>(10L).value = value
            }
        var vDriverVersion: UInt
            get() = memberAt<UIntVar>(12L).value
            set(value) {
                memberAt<UIntVar>(12L).value = value
            }
        val szPname: CPointer<ByteVar> get() = arrayMemberAt(16L)
    }

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwDestination: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwSource: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwLineID: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var fdwLine: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwUser: ULong
        get() = memberAt<ULongVar>(20L).value
        set(value) {
            memberAt<ULongVar>(20L).value = value
        }
    var dwComponentType: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var cChannels: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var cConnections: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var cControls: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val szShortName: CPointer<ByteVar> get() = arrayMemberAt(44L)
    val szName: CPointer<ByteVar> get() = arrayMemberAt(60L)
    val Target: _Target_e__Struct get() = memberAt(124L)
}

class MIXERLINECONTROLSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 1)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 1)

        var dwControlID: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var dwControlType: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwLineID: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
    var cControls: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cbmxctrl: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pamxctrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(20L).value
        set(value) {
            memberAt<COpaquePointerVar>(20L).value = value
        }
}

class MIXERLINECONTROLSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 1)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 1)

        var dwControlID: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var dwControlType: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwLineID: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
    var cControls: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cbmxctrl: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pamxctrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(20L).value
        set(value) {
            memberAt<COpaquePointerVar>(20L).value = value
        }
}

class MIXERLINEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(284, 1)

    class _Target_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(80, 1)

        var dwType: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var dwDeviceID: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
        var wMid: UShort
            get() = memberAt<UShortVar>(8L).value
            set(value) {
                memberAt<UShortVar>(8L).value = value
            }
        var wPid: UShort
            get() = memberAt<UShortVar>(10L).value
            set(value) {
                memberAt<UShortVar>(10L).value = value
            }
        var vDriverVersion: UInt
            get() = memberAt<UIntVar>(12L).value
            set(value) {
                memberAt<UIntVar>(12L).value = value
            }
        val szPname: CPointer<UShortVar> get() = arrayMemberAt(16L)
    }

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwDestination: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwSource: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwLineID: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var fdwLine: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwUser: ULong
        get() = memberAt<ULongVar>(20L).value
        set(value) {
            memberAt<ULongVar>(20L).value = value
        }
    var dwComponentType: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var cChannels: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var cConnections: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var cControls: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val szShortName: CPointer<UShortVar> get() = arrayMemberAt(44L)
    val szName: CPointer<UShortVar> get() = arrayMemberAt(76L)
    val Target: _Target_e__Struct get() = memberAt(204L)
}

typealias MIXERLINE_COMPONENTTYPE = UInt

const val MIXERLINE_COMPONENTTYPE_DST_DIGITAL: UInt = 0x1u

const val MIXERLINE_COMPONENTTYPE_DST_HEADPHONES: UInt = 0x5u

const val MIXERLINE_COMPONENTTYPE_DST_LINE: UInt = 0x2u

const val MIXERLINE_COMPONENTTYPE_DST_MONITOR: UInt = 0x3u

const val MIXERLINE_COMPONENTTYPE_DST_SPEAKERS: UInt = 0x4u

const val MIXERLINE_COMPONENTTYPE_DST_TELEPHONE: UInt = 0x6u

const val MIXERLINE_COMPONENTTYPE_DST_UNDEFINED: UInt = 0x0u

const val MIXERLINE_COMPONENTTYPE_DST_VOICEIN: UInt = 0x8u

const val MIXERLINE_COMPONENTTYPE_DST_WAVEIN: UInt = 0x7u

const val MIXERLINE_COMPONENTTYPE_SRC_ANALOG: UInt = 0x100au

const val MIXERLINE_COMPONENTTYPE_SRC_AUXILIARY: UInt = 0x1009u

const val MIXERLINE_COMPONENTTYPE_SRC_COMPACTDISC: UInt = 0x1005u

const val MIXERLINE_COMPONENTTYPE_SRC_DIGITAL: UInt = 0x1001u

const val MIXERLINE_COMPONENTTYPE_SRC_LINE: UInt = 0x1002u

const val MIXERLINE_COMPONENTTYPE_SRC_MICROPHONE: UInt = 0x1003u

const val MIXERLINE_COMPONENTTYPE_SRC_PCSPEAKER: UInt = 0x1007u

const val MIXERLINE_COMPONENTTYPE_SRC_SYNTHESIZER: UInt = 0x1004u

const val MIXERLINE_COMPONENTTYPE_SRC_TELEPHONE: UInt = 0x1006u

const val MIXERLINE_COMPONENTTYPE_SRC_UNDEFINED: UInt = 0x1000u

const val MIXERLINE_COMPONENTTYPE_SRC_WAVEOUT: UInt = 0x1008u

val MMDeviceEnumerator: CValue<GUID> get() = guidOf(0xbcde0395u, 0xe52fu, 0x467cu, 0x8e3dc4579291692euL)

class PCMWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    val wf: WAVEFORMAT get() = memberAt(0L)
    var wBitsPerSample: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
}

typealias PROCESS_LOOPBACK_MODE = Int

const val PROCESS_LOOPBACK_MODE_INCLUDE_TARGET_PROCESS_TREE: Int = 0

const val PROCESS_LOOPBACK_MODE_EXCLUDE_TARGET_PROCESS_TREE: Int = 1

typealias PartType = Int

const val Connector: Int = 0

const val Subunit: Int = 1

typealias SND_FLAGS = UInt

const val SND_APPLICATION: UInt = 0x80u

const val SND_ALIAS: UInt = 0x10000u

const val SND_ALIAS_ID: UInt = 0x110000u

const val SND_FILENAME: UInt = 0x20000u

const val SND_RESOURCE: UInt = 0x40004u

const val SND_ASYNC: UInt = 0x1u

const val SND_NODEFAULT: UInt = 0x2u

const val SND_LOOP: UInt = 0x8u

const val SND_MEMORY: UInt = 0x4u

const val SND_NOSTOP: UInt = 0x10u

const val SND_NOWAIT: UInt = 0x2000u

const val SND_PURGE: UInt = 0x40u

const val SND_SENTRY: UInt = 0x80000u

const val SND_SYNC: UInt = 0x0u

const val SND_SYSTEM: UInt = 0x200000u

typealias SPATIAL_AUDIO_STREAM_OPTIONS = Int

const val SPATIAL_AUDIO_STREAM_OPTIONS_NONE: Int = 0

const val SPATIAL_AUDIO_STREAM_OPTIONS_OFFLOAD: Int = 1

class SpatialAudioClientActivationParams(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    val tracingContextId: GUID get() = memberAt(0L)
    val appId: GUID get() = memberAt(16L)
    var majorVersion: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var minorVersion1: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var minorVersion2: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var minorVersion3: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
}

class SpatialAudioHrtfActivationParams(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 1)

    var ObjectFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var StaticObjectTypeMask: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var MinDynamicObjectCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var MaxDynamicObjectCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Category: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var EventHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var NotifyObject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var DistanceDecay: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var Directivity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Environment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var Orientation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class SpatialAudioHrtfActivationParams2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(76, 1)

    var ObjectFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var StaticObjectTypeMask: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var MinDynamicObjectCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var MaxDynamicObjectCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Category: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var EventHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var NotifyObject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var DistanceDecay: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var Directivity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Environment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var Orientation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var Options: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
}

class SpatialAudioHrtfDirectivity(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Scaling: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
}

class SpatialAudioHrtfDirectivityCardioid(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    val directivity: SpatialAudioHrtfDirectivity get() = memberAt(0L)
    var Order: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
}

class SpatialAudioHrtfDirectivityCone(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    val directivity: SpatialAudioHrtfDirectivity get() = memberAt(0L)
    var InnerAngle: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var OuterAngle: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
}

typealias SpatialAudioHrtfDirectivityType = Int

const val SpatialAudioHrtfDirectivity_OmniDirectional: Int = 0

const val SpatialAudioHrtfDirectivity_Cardioid: Int = 1

const val SpatialAudioHrtfDirectivity_Cone: Int = 2

class SpatialAudioHrtfDirectivityUnion(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    val Cone: SpatialAudioHrtfDirectivityCone get() = memberAt(0L)
    val Cardiod: SpatialAudioHrtfDirectivityCardioid get() = memberAt(0L)
    val Omni: SpatialAudioHrtfDirectivity get() = memberAt(0L)
}

class SpatialAudioHrtfDistanceDecay(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var MaxGain: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var MinGain: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var UnityGainDistance: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var CutoffDistance: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
}

typealias SpatialAudioHrtfDistanceDecayType = Int

const val SpatialAudioHrtfDistanceDecay_NaturalDecay: Int = 0

const val SpatialAudioHrtfDistanceDecay_CustomDecay: Int = 1

typealias SpatialAudioHrtfEnvironmentType = Int

const val SpatialAudioHrtfEnvironment_Small: Int = 0

const val SpatialAudioHrtfEnvironment_Medium: Int = 1

const val SpatialAudioHrtfEnvironment_Large: Int = 2

const val SpatialAudioHrtfEnvironment_Outdoors: Int = 3

const val SpatialAudioHrtfEnvironment_Average: Int = 4

typealias SpatialAudioMetadataCopyMode = Int

const val SpatialAudioMetadataCopy_Overwrite: Int = 0

const val SpatialAudioMetadataCopy_Append: Int = 1

const val SpatialAudioMetadataCopy_AppendMergeWithLast: Int = 2

const val SpatialAudioMetadataCopy_AppendMergeWithFirst: Int = 3

class SpatialAudioMetadataItemsInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 1)

    var FrameCount: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var ItemCount: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var MaxItemCount: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var MaxValueBufferLength: UInt
        get() = memberAt<UIntVar>(6L).value
        set(value) {
            memberAt<UIntVar>(6L).value = value
        }
}

typealias SpatialAudioMetadataWriterOverflowMode = Int

const val SpatialAudioMetadataWriterOverflow_Fail: Int = 0

const val SpatialAudioMetadataWriterOverflow_MergeWithNew: Int = 1

const val SpatialAudioMetadataWriterOverflow_MergeWithLast: Int = 2

class SpatialAudioObjectRenderStreamActivationParams(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 1)

    var ObjectFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var StaticObjectTypeMask: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var MinDynamicObjectCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var MaxDynamicObjectCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Category: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var EventHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var NotifyObject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class SpatialAudioObjectRenderStreamActivationParams2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 1)

    var ObjectFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var StaticObjectTypeMask: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var MinDynamicObjectCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var MaxDynamicObjectCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Category: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var EventHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var NotifyObject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Options: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
}

class SpatialAudioObjectRenderStreamForMetadataActivationParams(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(66, 1)

    var ObjectFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var StaticObjectTypeMask: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var MinDynamicObjectCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var MaxDynamicObjectCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Category: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var EventHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val MetadataFormatId: GUID get() = memberAt(32L)
    var MaxMetadataItemCount: UShort
        get() = memberAt<UShortVar>(48L).value
        set(value) {
            memberAt<UShortVar>(48L).value = value
        }
    var MetadataActivationParams: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(50L).value
        set(value) {
            memberAt<COpaquePointerVar>(50L).value = value
        }
    var NotifyObject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(58L).value
        set(value) {
            memberAt<COpaquePointerVar>(58L).value = value
        }
}

class SpatialAudioObjectRenderStreamForMetadataActivationParams2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 1)

    var ObjectFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var StaticObjectTypeMask: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var MinDynamicObjectCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var MaxDynamicObjectCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Category: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var EventHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val MetadataFormatId: GUID get() = memberAt(32L)
    var MaxMetadataItemCount: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var MetadataActivationParams: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(52L).value
        set(value) {
            memberAt<COpaquePointerVar>(52L).value = value
        }
    var NotifyObject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(60L).value
        set(value) {
            memberAt<COpaquePointerVar>(60L).value = value
        }
    var Options: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
}

class VOLUMEWAVEFILTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 1)

    val wfltr: WAVEFILTER get() = memberAt(0L)
    var dwVolume: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class WAVEFILTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFilterTag: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fdwFilter: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val dwReserved: CPointer<UIntVar> get() = arrayMemberAt(12L)
}

class WAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(14, 1)

    var wFormatTag: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var nChannels: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var nSamplesPerSec: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var nAvgBytesPerSec: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var nBlockAlign: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
}

class WAVEFORMATEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 1)

    var wFormatTag: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var nChannels: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var nSamplesPerSec: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var nAvgBytesPerSec: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var nBlockAlign: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var wBitsPerSample: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var cbSize: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
}

class WAVEFORMATEXTENSIBLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 1)

    class _Samples_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        var wValidBitsPerSample: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var wSamplesPerBlock: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var wReserved: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    val Format: WAVEFORMATEX get() = memberAt(0L)
    val Samples: _Samples_e__Union get() = memberAt(18L)
    var dwChannelMask: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val SubFormat: GUID get() = memberAt(24L)
}

class WAVEHDR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 1)

    var lpData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwBufferLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwBytesRecorded: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwUser: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwLoops: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var lpNext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var reserved: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
}

class WAVEINCAPS2A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var vDriverVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szPname: CPointer<ByteVar> get() = arrayMemberAt(8L)
    var dwFormats: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var wChannels: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    var wReserved1: UShort
        get() = memberAt<UShortVar>(46L).value
        set(value) {
            memberAt<UShortVar>(46L).value = value
        }
    val ManufacturerGuid: GUID get() = memberAt(48L)
    val ProductGuid: GUID get() = memberAt(64L)
    val NameGuid: GUID get() = memberAt(80L)
}

class WAVEINCAPS2W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var vDriverVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szPname: CPointer<UShortVar> get() = arrayMemberAt(8L)
    var dwFormats: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var wChannels: UShort
        get() = memberAt<UShortVar>(76L).value
        set(value) {
            memberAt<UShortVar>(76L).value = value
        }
    var wReserved1: UShort
        get() = memberAt<UShortVar>(78L).value
        set(value) {
            memberAt<UShortVar>(78L).value = value
        }
    val ManufacturerGuid: GUID get() = memberAt(80L)
    val ProductGuid: GUID get() = memberAt(96L)
    val NameGuid: GUID get() = memberAt(112L)
}

class WAVEINCAPSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var vDriverVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szPname: CPointer<ByteVar> get() = arrayMemberAt(8L)
    var dwFormats: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var wChannels: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    var wReserved1: UShort
        get() = memberAt<UShortVar>(46L).value
        set(value) {
            memberAt<UShortVar>(46L).value = value
        }
}

class WAVEINCAPSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var vDriverVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szPname: CPointer<UShortVar> get() = arrayMemberAt(8L)
    var dwFormats: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var wChannels: UShort
        get() = memberAt<UShortVar>(76L).value
        set(value) {
            memberAt<UShortVar>(76L).value = value
        }
    var wReserved1: UShort
        get() = memberAt<UShortVar>(78L).value
        set(value) {
            memberAt<UShortVar>(78L).value = value
        }
}

class WAVEOUTCAPS2A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(100, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var vDriverVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szPname: CPointer<ByteVar> get() = arrayMemberAt(8L)
    var dwFormats: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var wChannels: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    var wReserved1: UShort
        get() = memberAt<UShortVar>(46L).value
        set(value) {
            memberAt<UShortVar>(46L).value = value
        }
    var dwSupport: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val ManufacturerGuid: GUID get() = memberAt(52L)
    val ProductGuid: GUID get() = memberAt(68L)
    val NameGuid: GUID get() = memberAt(84L)
}

class WAVEOUTCAPS2W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(132, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var vDriverVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szPname: CPointer<UShortVar> get() = arrayMemberAt(8L)
    var dwFormats: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var wChannels: UShort
        get() = memberAt<UShortVar>(76L).value
        set(value) {
            memberAt<UShortVar>(76L).value = value
        }
    var wReserved1: UShort
        get() = memberAt<UShortVar>(78L).value
        set(value) {
            memberAt<UShortVar>(78L).value = value
        }
    var dwSupport: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    val ManufacturerGuid: GUID get() = memberAt(84L)
    val ProductGuid: GUID get() = memberAt(100L)
    val NameGuid: GUID get() = memberAt(116L)
}

class WAVEOUTCAPSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var vDriverVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szPname: CPointer<ByteVar> get() = arrayMemberAt(8L)
    var dwFormats: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var wChannels: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    var wReserved1: UShort
        get() = memberAt<UShortVar>(46L).value
        set(value) {
            memberAt<UShortVar>(46L).value = value
        }
    var dwSupport: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class WAVEOUTCAPSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(84, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var vDriverVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szPname: CPointer<UShortVar> get() = arrayMemberAt(8L)
    var dwFormats: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var wChannels: UShort
        get() = memberAt<UShortVar>(76L).value
        set(value) {
            memberAt<UShortVar>(76L).value = value
        }
    var wReserved1: UShort
        get() = memberAt<UShortVar>(78L).value
        set(value) {
            memberAt<UShortVar>(78L).value = value
        }
    var dwSupport: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
}

typealias _AUDCLNT_BUFFERFLAGS = Int

const val AUDCLNT_BUFFERFLAGS_DATA_DISCONTINUITY: Int = 1

const val AUDCLNT_BUFFERFLAGS_SILENT: Int = 2

const val AUDCLNT_BUFFERFLAGS_TIMESTAMP_ERROR: Int = 4

class tACMFORMATDETAILSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(284, 1)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFormatIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwFormatTag: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var fdwSupport: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var pwfx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbwfx: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val szFormat: CPointer<UShortVar> get() = arrayMemberAt(28L)
}

