@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.security.cryptography.sip

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(12)

const val MSSIP_FLAGS_PROHIBIT_RESIZE_ON_CREATE: UInt = 0x10000u

const val MSSIP_FLAGS_USE_CATALOG: UInt = 0x20000u

const val MSSIP_FLAGS_MULTI_HASH: UInt = 0x40000u

const val SPC_RELAXED_PE_MARKER_CHECK: UInt = 0x800u

const val SPC_MARKER_CHECK_SKIP_SIP_INDIRECT_DATA_FLAG: UInt = 0x1u

const val SPC_MARKER_CHECK_CURRENTLY_SUPPORTED_FLAGS: UInt = 0x1u

const val MSSIP_ADDINFO_NONE: UInt = 0x0u

const val MSSIP_ADDINFO_FLAT: UInt = 0x1u

const val MSSIP_ADDINFO_CATMEMBER: UInt = 0x2u

const val MSSIP_ADDINFO_BLOB: UInt = 0x3u

const val MSSIP_ADDINFO_DETACHEDSIG: UInt = 0x4u

const val MSSIP_ADDINFO_NONMSSIP: UInt = 0x1f4u

const val SIP_CAP_SET_VERSION_2: UInt = 0x2u

const val SIP_CAP_SET_VERSION_3: UInt = 0x3u

const val SIP_CAP_SET_CUR_VER: UInt = 0x3u

const val SIP_CAP_FLAG_SEALING: UInt = 0x1u

const val SIP_MAX_MAGIC_NUMBER: UInt = 0x4u

fun CryptSIPGetSignedDataMsg(pSubjectInfo: CPointer<*>?, pdwEncodingType: CPointer<*>?, dwIndex: UInt, pcbSignedDataMsg: CPointer<*>?, pbSignedDataMsg: CPointer<*>?): Int = proc(procs, 0, "WINTRUST.dll", "CryptSIPGetSignedDataMsg").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pSubjectInfo), address(pdwEncodingType), dwIndex.toInt(), address(pcbSignedDataMsg), address(pbSignedDataMsg))

fun CryptSIPGetSignedDataMsg(pSubjectInfo: CValuesRef<*>?, pdwEncodingType: CValuesRef<*>?, dwIndex: UInt, pcbSignedDataMsg: CValuesRef<*>?, pbSignedDataMsg: CValuesRef<*>?): Int = memScoped { CryptSIPGetSignedDataMsg(pSubjectInfo?.getPointer(this), pdwEncodingType?.getPointer(this), dwIndex, pcbSignedDataMsg?.getPointer(this), pbSignedDataMsg?.getPointer(this)) }

fun CryptSIPPutSignedDataMsg(pSubjectInfo: CPointer<*>?, dwEncodingType: UInt, pdwIndex: CPointer<*>?, cbSignedDataMsg: UInt, pbSignedDataMsg: CPointer<*>?): Int = proc(procs, 1, "WINTRUST.dll", "CryptSIPPutSignedDataMsg").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(pSubjectInfo), dwEncodingType.toInt(), address(pdwIndex), cbSignedDataMsg.toInt(), address(pbSignedDataMsg))

fun CryptSIPPutSignedDataMsg(pSubjectInfo: CValuesRef<*>?, dwEncodingType: UInt, pdwIndex: CValuesRef<*>?, cbSignedDataMsg: UInt, pbSignedDataMsg: CValuesRef<*>?): Int = memScoped { CryptSIPPutSignedDataMsg(pSubjectInfo?.getPointer(this), dwEncodingType, pdwIndex?.getPointer(this), cbSignedDataMsg, pbSignedDataMsg?.getPointer(this)) }

fun CryptSIPCreateIndirectData(pSubjectInfo: CPointer<*>?, pcbIndirectData: CPointer<*>?, pIndirectData: CPointer<*>?): Int = proc(procs, 2, "WINTRUST.dll", "CryptSIPCreateIndirectData").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pSubjectInfo), address(pcbIndirectData), address(pIndirectData))

fun CryptSIPCreateIndirectData(pSubjectInfo: CValuesRef<*>?, pcbIndirectData: CValuesRef<*>?, pIndirectData: CValuesRef<*>?): Int = memScoped { CryptSIPCreateIndirectData(pSubjectInfo?.getPointer(this), pcbIndirectData?.getPointer(this), pIndirectData?.getPointer(this)) }

fun CryptSIPVerifyIndirectData(pSubjectInfo: CPointer<*>?, pIndirectData: CPointer<*>?): Int = proc(procs, 3, "WINTRUST.dll", "CryptSIPVerifyIndirectData").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pSubjectInfo), address(pIndirectData))

fun CryptSIPVerifyIndirectData(pSubjectInfo: CValuesRef<*>?, pIndirectData: CValuesRef<*>?): Int = memScoped { CryptSIPVerifyIndirectData(pSubjectInfo?.getPointer(this), pIndirectData?.getPointer(this)) }

fun CryptSIPRemoveSignedDataMsg(pSubjectInfo: CPointer<*>?, dwIndex: UInt): Int = proc(procs, 4, "WINTRUST.dll", "CryptSIPRemoveSignedDataMsg").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pSubjectInfo), dwIndex.toInt())

fun CryptSIPRemoveSignedDataMsg(pSubjectInfo: CValuesRef<*>?, dwIndex: UInt): Int = memScoped { CryptSIPRemoveSignedDataMsg(pSubjectInfo?.getPointer(this), dwIndex) }

fun CryptSIPLoad(pgSubject: CPointer<*>?, dwFlags: UInt, pSipDispatch: CPointer<*>?): Int = proc(procs, 5, "CRYPT32.dll", "CryptSIPLoad").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pgSubject), dwFlags.toInt(), address(pSipDispatch))

fun CryptSIPLoad(pgSubject: CValuesRef<*>?, dwFlags: UInt, pSipDispatch: CValuesRef<*>?): Int = memScoped { CryptSIPLoad(pgSubject?.getPointer(this), dwFlags, pSipDispatch?.getPointer(this)) }

fun CryptSIPRetrieveSubjectGuid(FileName: CPointer<*>?, hFileIn: CPointer<*>?, pgSubject: CPointer<*>?): Int = proc(procs, 6, "CRYPT32.dll", "CryptSIPRetrieveSubjectGuid").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(FileName), address(hFileIn), address(pgSubject))

fun CryptSIPRetrieveSubjectGuid(FileName: CValuesRef<*>?, hFileIn: CValuesRef<*>?, pgSubject: CValuesRef<*>?): Int = memScoped { CryptSIPRetrieveSubjectGuid(FileName?.getPointer(this), hFileIn?.getPointer(this), pgSubject?.getPointer(this)) }

fun CryptSIPRetrieveSubjectGuidForCatalogFile(FileName: CPointer<*>?, hFileIn: CPointer<*>?, pgSubject: CPointer<*>?): Int = proc(procs, 7, "CRYPT32.dll", "CryptSIPRetrieveSubjectGuidForCatalogFile").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(FileName), address(hFileIn), address(pgSubject))

fun CryptSIPRetrieveSubjectGuidForCatalogFile(FileName: CValuesRef<*>?, hFileIn: CValuesRef<*>?, pgSubject: CValuesRef<*>?): Int = memScoped { CryptSIPRetrieveSubjectGuidForCatalogFile(FileName?.getPointer(this), hFileIn?.getPointer(this), pgSubject?.getPointer(this)) }

fun CryptSIPAddProvider(psNewProv: CPointer<*>?): Int = proc(procs, 8, "CRYPT32.dll", "CryptSIPAddProvider").toCPointer<CFunction<(Long) -> Int>>()!!(address(psNewProv))

fun CryptSIPAddProvider(psNewProv: CValuesRef<*>?): Int = memScoped { CryptSIPAddProvider(psNewProv?.getPointer(this)) }

fun CryptSIPRemoveProvider(pgProv: CPointer<*>?): Int = proc(procs, 9, "CRYPT32.dll", "CryptSIPRemoveProvider").toCPointer<CFunction<(Long) -> Int>>()!!(address(pgProv))

fun CryptSIPRemoveProvider(pgProv: CValuesRef<*>?): Int = memScoped { CryptSIPRemoveProvider(pgProv?.getPointer(this)) }

fun CryptSIPGetCaps(pSubjInfo: CPointer<*>?, pCaps: CPointer<*>?): Int = proc(procs, 10, "WINTRUST.dll", "CryptSIPGetCaps").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pSubjInfo), address(pCaps))

fun CryptSIPGetCaps(pSubjInfo: CValuesRef<*>?, pCaps: CValuesRef<*>?): Int = memScoped { CryptSIPGetCaps(pSubjInfo?.getPointer(this), pCaps?.getPointer(this)) }

fun CryptSIPGetSealedDigest(pSubjectInfo: CPointer<*>?, pSig: CPointer<*>?, dwSig: UInt, pbDigest: CPointer<*>?, pcbDigest: CPointer<*>?): Int = proc(procs, 11, "WINTRUST.dll", "CryptSIPGetSealedDigest").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pSubjectInfo), address(pSig), dwSig.toInt(), address(pbDigest), address(pcbDigest))

fun CryptSIPGetSealedDigest(pSubjectInfo: CValuesRef<*>?, pSig: CValuesRef<*>?, dwSig: UInt, pbDigest: CValuesRef<*>?, pcbDigest: CValuesRef<*>?): Int = memScoped { CryptSIPGetSealedDigest(pSubjectInfo?.getPointer(this), pSig?.getPointer(this), dwSig, pbDigest?.getPointer(this), pcbDigest?.getPointer(this)) }

class MS_ADDINFO_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbMemObject: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbMemObject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbMemSignedMsg: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbMemSignedMsg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class MS_ADDINFO_DETACHEDSIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hSignatureFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbSignatureObject: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbSignatureObject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class MS_ADDINFO_FLAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pIndirectData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SIP_ADD_NEWPROVIDER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pgSubject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszDLLFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszMagicNumber: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pwszIsFunctionName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pwszGetFuncName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pwszPutFuncName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pwszCreateFuncName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pwszVerifyFuncName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pwszRemoveFuncName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pwszIsFunctionNameFmt2: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var pwszGetCapFuncName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
}

class SIP_CAP_SET_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var isMultiSign: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class SIP_CAP_SET_V3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var dwFlags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var dwReserved: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var isMultiSign: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(12L)
}

class SIP_DISPATCH_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hSIP: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pfGet: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pfPut: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pfCreate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pfVerify: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pfRemove: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class SIP_INDIRECT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val Data: windows.win32.security.cryptography.CRYPT_ATTRIBUTE_TYPE_VALUE get() = memberAt(0L)
    val DigestAlgorithm: windows.win32.security.cryptography.CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(24L)
    val Digest: windows.win32.security.cryptography.CRYPT_INTEGER_BLOB get() = memberAt(48L)
}

class SIP_SUBJECTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var psFlat: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var psCatMember: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var psBlob: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var psDetachedSig: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pgSubjectType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwsFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pwsDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwReserved1: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwIntVersion: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var hProv: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    val DigestAlgorithm: windows.win32.security.cryptography.CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(56L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var dwEncodingType: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var dwReserved2: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var fdwCAPISettings: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var fdwSecuritySettings: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var dwIndex: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var dwUnionChoice: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(112L)
    var pClientData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
}

