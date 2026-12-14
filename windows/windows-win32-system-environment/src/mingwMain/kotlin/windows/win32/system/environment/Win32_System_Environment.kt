@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.environment

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(42)

const val ENCLAVE_RUNTIME_POLICY_ALLOW_FULL_DEBUG: UInt = 0x1u

const val ENCLAVE_RUNTIME_POLICY_ALLOW_DYNAMIC_DEBUG: UInt = 0x2u

const val ENCLAVE_UNSEAL_FLAG_STALE_KEY: UInt = 0x1u

const val ENCLAVE_FLAG_FULL_DEBUG_ENABLED: UInt = 0x1u

const val ENCLAVE_FLAG_DYNAMIC_DEBUG_ENABLED: UInt = 0x2u

const val ENCLAVE_FLAG_DYNAMIC_DEBUG_ACTIVE: UInt = 0x4u

const val VBS_ENCLAVE_REPORT_PKG_HEADER_VERSION_CURRENT: UInt = 0x1u

const val VBS_ENCLAVE_REPORT_SIGNATURE_SCHEME_SHA256_RSA_PSS_SHA256: UInt = 0x1u

const val VBS_ENCLAVE_REPORT_VERSION_CURRENT: UInt = 0x1u

const val ENCLAVE_REPORT_DATA_LENGTH: UInt = 0x40u

const val VBS_ENCLAVE_VARDATA_INVALID: UInt = 0x0u

const val VBS_ENCLAVE_VARDATA_MODULE: UInt = 0x1u

const val VBS_ENCLAVE_VARDATA_PACKAGE: UInt = 0x2u

const val ENCLAVE_VBS_BASIC_KEY_FLAG_MEASUREMENT: UInt = 0x1u

const val ENCLAVE_VBS_BASIC_KEY_FLAG_FAMILY_ID: UInt = 0x2u

const val ENCLAVE_VBS_BASIC_KEY_FLAG_IMAGE_ID: UInt = 0x4u

const val ENCLAVE_VBS_BASIC_KEY_FLAG_DEBUG_KEY: UInt = 0x8u

fun SetEnvironmentStringsW(NewEnvironment: CPointer<*>?): Int = proc(procs, 0, "KERNEL32.dll", "SetEnvironmentStringsW").toCPointer<CFunction<(Long) -> Int>>()!!(address(NewEnvironment))

fun SetEnvironmentStringsW(NewEnvironment: CValuesRef<*>?): Int = memScoped { SetEnvironmentStringsW(NewEnvironment?.getPointer(this)) }

fun GetCommandLineA(): COpaquePointer? = proc(procs, 1, "KERNEL32.dll", "GetCommandLineA").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun GetCommandLineW(): COpaquePointer? = proc(procs, 2, "KERNEL32.dll", "GetCommandLineW").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun GetEnvironmentStrings(): COpaquePointer? = proc(procs, 3, "KERNEL32.dll", "GetEnvironmentStrings").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun GetEnvironmentStringsW(): COpaquePointer? = proc(procs, 4, "KERNEL32.dll", "GetEnvironmentStringsW").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun FreeEnvironmentStringsA(penv: CPointer<*>?): Int = proc(procs, 5, "KERNEL32.dll", "FreeEnvironmentStringsA").toCPointer<CFunction<(Long) -> Int>>()!!(address(penv))

fun FreeEnvironmentStringsA(penv: CValuesRef<*>?): Int = memScoped { FreeEnvironmentStringsA(penv?.getPointer(this)) }

fun FreeEnvironmentStringsW(penv: CPointer<*>?): Int = proc(procs, 6, "KERNEL32.dll", "FreeEnvironmentStringsW").toCPointer<CFunction<(Long) -> Int>>()!!(address(penv))

fun FreeEnvironmentStringsW(penv: CValuesRef<*>?): Int = memScoped { FreeEnvironmentStringsW(penv?.getPointer(this)) }

fun GetEnvironmentVariableA(lpName: CPointer<*>?, lpBuffer: CPointer<*>?, nSize: UInt): UInt = proc(procs, 7, "KERNEL32.dll", "GetEnvironmentVariableA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpName), address(lpBuffer), nSize.toInt()).toUInt()

fun GetEnvironmentVariableA(lpName: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nSize: UInt): UInt = memScoped { GetEnvironmentVariableA(lpName?.getPointer(this), lpBuffer?.getPointer(this), nSize) }

fun GetEnvironmentVariableW(lpName: CPointer<*>?, lpBuffer: CPointer<*>?, nSize: UInt): UInt = proc(procs, 8, "KERNEL32.dll", "GetEnvironmentVariableW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpName), address(lpBuffer), nSize.toInt()).toUInt()

fun GetEnvironmentVariableW(lpName: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nSize: UInt): UInt = memScoped { GetEnvironmentVariableW(lpName?.getPointer(this), lpBuffer?.getPointer(this), nSize) }

fun SetEnvironmentVariableA(lpName: CPointer<*>?, lpValue: CPointer<*>?): Int = proc(procs, 9, "KERNEL32.dll", "SetEnvironmentVariableA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpName), address(lpValue))

fun SetEnvironmentVariableA(lpName: CValuesRef<*>?, lpValue: CValuesRef<*>?): Int = memScoped { SetEnvironmentVariableA(lpName?.getPointer(this), lpValue?.getPointer(this)) }

fun SetEnvironmentVariableW(lpName: CPointer<*>?, lpValue: CPointer<*>?): Int = proc(procs, 10, "KERNEL32.dll", "SetEnvironmentVariableW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpName), address(lpValue))

fun SetEnvironmentVariableW(lpName: CValuesRef<*>?, lpValue: CValuesRef<*>?): Int = memScoped { SetEnvironmentVariableW(lpName?.getPointer(this), lpValue?.getPointer(this)) }

fun ExpandEnvironmentStringsA(lpSrc: CPointer<*>?, lpDst: CPointer<*>?, nSize: UInt): UInt = proc(procs, 11, "KERNEL32.dll", "ExpandEnvironmentStringsA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpSrc), address(lpDst), nSize.toInt()).toUInt()

fun ExpandEnvironmentStringsA(lpSrc: CValuesRef<*>?, lpDst: CValuesRef<*>?, nSize: UInt): UInt = memScoped { ExpandEnvironmentStringsA(lpSrc?.getPointer(this), lpDst?.getPointer(this), nSize) }

fun ExpandEnvironmentStringsW(lpSrc: CPointer<*>?, lpDst: CPointer<*>?, nSize: UInt): UInt = proc(procs, 12, "KERNEL32.dll", "ExpandEnvironmentStringsW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpSrc), address(lpDst), nSize.toInt()).toUInt()

fun ExpandEnvironmentStringsW(lpSrc: CValuesRef<*>?, lpDst: CValuesRef<*>?, nSize: UInt): UInt = memScoped { ExpandEnvironmentStringsW(lpSrc?.getPointer(this), lpDst?.getPointer(this), nSize) }

fun SetCurrentDirectoryA(lpPathName: CPointer<*>?): Int = proc(procs, 13, "KERNEL32.dll", "SetCurrentDirectoryA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpPathName))

fun SetCurrentDirectoryA(lpPathName: CValuesRef<*>?): Int = memScoped { SetCurrentDirectoryA(lpPathName?.getPointer(this)) }

fun SetCurrentDirectoryW(lpPathName: CPointer<*>?): Int = proc(procs, 14, "KERNEL32.dll", "SetCurrentDirectoryW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpPathName))

fun SetCurrentDirectoryW(lpPathName: CValuesRef<*>?): Int = memScoped { SetCurrentDirectoryW(lpPathName?.getPointer(this)) }

fun GetCurrentDirectoryA(nBufferLength: UInt, lpBuffer: CPointer<*>?): UInt = proc(procs, 15, "KERNEL32.dll", "GetCurrentDirectoryA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(nBufferLength.toInt(), address(lpBuffer)).toUInt()

fun GetCurrentDirectoryA(nBufferLength: UInt, lpBuffer: CValuesRef<*>?): UInt = memScoped { GetCurrentDirectoryA(nBufferLength, lpBuffer?.getPointer(this)) }

fun GetCurrentDirectoryW(nBufferLength: UInt, lpBuffer: CPointer<*>?): UInt = proc(procs, 16, "KERNEL32.dll", "GetCurrentDirectoryW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(nBufferLength.toInt(), address(lpBuffer)).toUInt()

fun GetCurrentDirectoryW(nBufferLength: UInt, lpBuffer: CValuesRef<*>?): UInt = memScoped { GetCurrentDirectoryW(nBufferLength, lpBuffer?.getPointer(this)) }

fun NeedCurrentDirectoryForExePathA(ExeName: CPointer<*>?): Int = proc(procs, 17, "KERNEL32.dll", "NeedCurrentDirectoryForExePathA").toCPointer<CFunction<(Long) -> Int>>()!!(address(ExeName))

fun NeedCurrentDirectoryForExePathA(ExeName: CValuesRef<*>?): Int = memScoped { NeedCurrentDirectoryForExePathA(ExeName?.getPointer(this)) }

fun NeedCurrentDirectoryForExePathW(ExeName: CPointer<*>?): Int = proc(procs, 18, "KERNEL32.dll", "NeedCurrentDirectoryForExePathW").toCPointer<CFunction<(Long) -> Int>>()!!(address(ExeName))

fun NeedCurrentDirectoryForExePathW(ExeName: CValuesRef<*>?): Int = memScoped { NeedCurrentDirectoryForExePathW(ExeName?.getPointer(this)) }

fun CreateEnvironmentBlock(lpEnvironment: CPointer<*>?, hToken: CPointer<*>?, bInherit: Int): Int = proc(procs, 19, "USERENV.dll", "CreateEnvironmentBlock").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpEnvironment), address(hToken), bInherit)

fun CreateEnvironmentBlock(lpEnvironment: CValuesRef<*>?, hToken: CValuesRef<*>?, bInherit: Int): Int = memScoped { CreateEnvironmentBlock(lpEnvironment?.getPointer(this), hToken?.getPointer(this), bInherit) }

fun DestroyEnvironmentBlock(lpEnvironment: CPointer<*>?): Int = proc(procs, 20, "USERENV.dll", "DestroyEnvironmentBlock").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpEnvironment))

fun DestroyEnvironmentBlock(lpEnvironment: CValuesRef<*>?): Int = memScoped { DestroyEnvironmentBlock(lpEnvironment?.getPointer(this)) }

fun ExpandEnvironmentStringsForUserA(hToken: CPointer<*>?, lpSrc: CPointer<*>?, lpDest: CPointer<*>?, dwSize: UInt): Int = proc(procs, 21, "USERENV.dll", "ExpandEnvironmentStringsForUserA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hToken), address(lpSrc), address(lpDest), dwSize.toInt())

fun ExpandEnvironmentStringsForUserA(hToken: CValuesRef<*>?, lpSrc: CValuesRef<*>?, lpDest: CValuesRef<*>?, dwSize: UInt): Int = memScoped { ExpandEnvironmentStringsForUserA(hToken?.getPointer(this), lpSrc?.getPointer(this), lpDest?.getPointer(this), dwSize) }

fun ExpandEnvironmentStringsForUserW(hToken: CPointer<*>?, lpSrc: CPointer<*>?, lpDest: CPointer<*>?, dwSize: UInt): Int = proc(procs, 22, "USERENV.dll", "ExpandEnvironmentStringsForUserW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hToken), address(lpSrc), address(lpDest), dwSize.toInt())

fun ExpandEnvironmentStringsForUserW(hToken: CValuesRef<*>?, lpSrc: CValuesRef<*>?, lpDest: CValuesRef<*>?, dwSize: UInt): Int = memScoped { ExpandEnvironmentStringsForUserW(hToken?.getPointer(this), lpSrc?.getPointer(this), lpDest?.getPointer(this), dwSize) }

fun IsEnclaveTypeSupported(flEnclaveType: UInt): Int = proc(procs, 23, "KERNEL32.dll", "IsEnclaveTypeSupported").toCPointer<CFunction<(Int) -> Int>>()!!(flEnclaveType.toInt())

fun CreateEnclave(hProcess: CPointer<*>?, lpAddress: CPointer<*>?, dwSize: ULong, dwInitialCommitment: ULong, flEnclaveType: UInt, lpEnclaveInformation: CPointer<*>?, dwInfoLength: UInt, lpEnclaveError: CPointer<*>?): COpaquePointer? = proc(procs, 24, "KERNEL32.dll", "CreateEnclave").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int, Long) -> Long>>()!!(address(hProcess), address(lpAddress), dwSize.toLong(), dwInitialCommitment.toLong(), flEnclaveType.toInt(), address(lpEnclaveInformation), dwInfoLength.toInt(), address(lpEnclaveError)).toCPointer<COpaque>()

fun CreateEnclave(hProcess: CValuesRef<*>?, lpAddress: CValuesRef<*>?, dwSize: ULong, dwInitialCommitment: ULong, flEnclaveType: UInt, lpEnclaveInformation: CValuesRef<*>?, dwInfoLength: UInt, lpEnclaveError: CValuesRef<*>?): COpaquePointer? = memScoped { CreateEnclave(hProcess?.getPointer(this), lpAddress?.getPointer(this), dwSize, dwInitialCommitment, flEnclaveType, lpEnclaveInformation?.getPointer(this), dwInfoLength, lpEnclaveError?.getPointer(this)) }

fun LoadEnclaveData(hProcess: CPointer<*>?, lpAddress: CPointer<*>?, lpBuffer: CPointer<*>?, nSize: ULong, flProtect: UInt, lpPageInformation: CPointer<*>?, dwInfoLength: UInt, lpNumberOfBytesWritten: CPointer<*>?, lpEnclaveError: CPointer<*>?): Int = proc(procs, 25, "KERNEL32.dll", "LoadEnclaveData").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(hProcess), address(lpAddress), address(lpBuffer), nSize.toLong(), flProtect.toInt(), address(lpPageInformation), dwInfoLength.toInt(), address(lpNumberOfBytesWritten), address(lpEnclaveError))

fun LoadEnclaveData(hProcess: CValuesRef<*>?, lpAddress: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nSize: ULong, flProtect: UInt, lpPageInformation: CValuesRef<*>?, dwInfoLength: UInt, lpNumberOfBytesWritten: CValuesRef<*>?, lpEnclaveError: CValuesRef<*>?): Int = memScoped { LoadEnclaveData(hProcess?.getPointer(this), lpAddress?.getPointer(this), lpBuffer?.getPointer(this), nSize, flProtect, lpPageInformation?.getPointer(this), dwInfoLength, lpNumberOfBytesWritten?.getPointer(this), lpEnclaveError?.getPointer(this)) }

fun InitializeEnclave(hProcess: CPointer<*>?, lpAddress: CPointer<*>?, lpEnclaveInformation: CPointer<*>?, dwInfoLength: UInt, lpEnclaveError: CPointer<*>?): Int = proc(procs, 26, "KERNEL32.dll", "InitializeEnclave").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(hProcess), address(lpAddress), address(lpEnclaveInformation), dwInfoLength.toInt(), address(lpEnclaveError))

fun InitializeEnclave(hProcess: CValuesRef<*>?, lpAddress: CValuesRef<*>?, lpEnclaveInformation: CValuesRef<*>?, dwInfoLength: UInt, lpEnclaveError: CValuesRef<*>?): Int = memScoped { InitializeEnclave(hProcess?.getPointer(this), lpAddress?.getPointer(this), lpEnclaveInformation?.getPointer(this), dwInfoLength, lpEnclaveError?.getPointer(this)) }

fun LoadEnclaveImageA(lpEnclaveAddress: CPointer<*>?, lpImageName: CPointer<*>?): Int = proc(procs, 27, "api-ms-win-core-enclave-l1-1-1.dll", "LoadEnclaveImageA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpEnclaveAddress), address(lpImageName))

fun LoadEnclaveImageA(lpEnclaveAddress: CValuesRef<*>?, lpImageName: CValuesRef<*>?): Int = memScoped { LoadEnclaveImageA(lpEnclaveAddress?.getPointer(this), lpImageName?.getPointer(this)) }

fun LoadEnclaveImageW(lpEnclaveAddress: CPointer<*>?, lpImageName: CPointer<*>?): Int = proc(procs, 28, "api-ms-win-core-enclave-l1-1-1.dll", "LoadEnclaveImageW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpEnclaveAddress), address(lpImageName))

fun LoadEnclaveImageW(lpEnclaveAddress: CValuesRef<*>?, lpImageName: CValuesRef<*>?): Int = memScoped { LoadEnclaveImageW(lpEnclaveAddress?.getPointer(this), lpImageName?.getPointer(this)) }

fun CallEnclave(lpRoutine: Long, lpParameter: CPointer<*>?, fWaitForThread: Int, lpReturnValue: CPointer<*>?): Int = proc(procs, 29, "vertdll.dll", "CallEnclave").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(lpRoutine, address(lpParameter), fWaitForThread, address(lpReturnValue))

fun CallEnclave(lpRoutine: Long, lpParameter: CValuesRef<*>?, fWaitForThread: Int, lpReturnValue: CValuesRef<*>?): Int = memScoped { CallEnclave(lpRoutine, lpParameter?.getPointer(this), fWaitForThread, lpReturnValue?.getPointer(this)) }

fun TerminateEnclave(lpAddress: CPointer<*>?, fWait: Int): Int = proc(procs, 30, "vertdll.dll", "TerminateEnclave").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpAddress), fWait)

fun TerminateEnclave(lpAddress: CValuesRef<*>?, fWait: Int): Int = memScoped { TerminateEnclave(lpAddress?.getPointer(this), fWait) }

fun DeleteEnclave(lpAddress: CPointer<*>?): Int = proc(procs, 31, "api-ms-win-core-enclave-l1-1-1.dll", "DeleteEnclave").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpAddress))

fun DeleteEnclave(lpAddress: CValuesRef<*>?): Int = memScoped { DeleteEnclave(lpAddress?.getPointer(this)) }

fun EnclaveGetAttestationReport(EnclaveData: CPointer<*>?, Report: CPointer<*>?, BufferSize: UInt, OutputSize: CPointer<*>?): Int = proc(procs, 32, "vertdll.dll", "EnclaveGetAttestationReport").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(EnclaveData), address(Report), BufferSize.toInt(), address(OutputSize))

fun EnclaveGetAttestationReport(EnclaveData: CValuesRef<*>?, Report: CValuesRef<*>?, BufferSize: UInt, OutputSize: CValuesRef<*>?): Int = memScoped { EnclaveGetAttestationReport(EnclaveData?.getPointer(this), Report?.getPointer(this), BufferSize, OutputSize?.getPointer(this)) }

fun EnclaveVerifyAttestationReport(EnclaveType: UInt, Report: CPointer<*>?, ReportSize: UInt): Int = proc(procs, 33, "vertdll.dll", "EnclaveVerifyAttestationReport").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(EnclaveType.toInt(), address(Report), ReportSize.toInt())

fun EnclaveVerifyAttestationReport(EnclaveType: UInt, Report: CValuesRef<*>?, ReportSize: UInt): Int = memScoped { EnclaveVerifyAttestationReport(EnclaveType, Report?.getPointer(this), ReportSize) }

fun EnclaveSealData(DataToEncrypt: CPointer<*>?, DataToEncryptSize: UInt, IdentityPolicy: Int, RuntimePolicy: UInt, ProtectedBlob: CPointer<*>?, BufferSize: UInt, ProtectedBlobSize: CPointer<*>?): Int = proc(procs, 34, "vertdll.dll", "EnclaveSealData").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Long) -> Int>>()!!(address(DataToEncrypt), DataToEncryptSize.toInt(), IdentityPolicy, RuntimePolicy.toInt(), address(ProtectedBlob), BufferSize.toInt(), address(ProtectedBlobSize))

fun EnclaveSealData(DataToEncrypt: CValuesRef<*>?, DataToEncryptSize: UInt, IdentityPolicy: Int, RuntimePolicy: UInt, ProtectedBlob: CValuesRef<*>?, BufferSize: UInt, ProtectedBlobSize: CValuesRef<*>?): Int = memScoped { EnclaveSealData(DataToEncrypt?.getPointer(this), DataToEncryptSize, IdentityPolicy, RuntimePolicy, ProtectedBlob?.getPointer(this), BufferSize, ProtectedBlobSize?.getPointer(this)) }

fun EnclaveUnsealData(ProtectedBlob: CPointer<*>?, ProtectedBlobSize: UInt, DecryptedData: CPointer<*>?, BufferSize: UInt, DecryptedDataSize: CPointer<*>?, SealingIdentity: CPointer<*>?, UnsealingFlags: CPointer<*>?): Int = proc(procs, 35, "vertdll.dll", "EnclaveUnsealData").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(ProtectedBlob), ProtectedBlobSize.toInt(), address(DecryptedData), BufferSize.toInt(), address(DecryptedDataSize), address(SealingIdentity), address(UnsealingFlags))

fun EnclaveUnsealData(ProtectedBlob: CValuesRef<*>?, ProtectedBlobSize: UInt, DecryptedData: CValuesRef<*>?, BufferSize: UInt, DecryptedDataSize: CValuesRef<*>?, SealingIdentity: CValuesRef<*>?, UnsealingFlags: CValuesRef<*>?): Int = memScoped { EnclaveUnsealData(ProtectedBlob?.getPointer(this), ProtectedBlobSize, DecryptedData?.getPointer(this), BufferSize, DecryptedDataSize?.getPointer(this), SealingIdentity?.getPointer(this), UnsealingFlags?.getPointer(this)) }

fun EnclaveEncryptDataForTrustlet(DataToEncrypt: CPointer<*>?, DataToEncryptSize: UInt, TrustletBindingData: CPointer<*>?, EncryptedData: CPointer<*>?, BufferSize: UInt, EncryptedDataSize: CPointer<*>?): Int = proc(procs, 36, "vertdll.dll", "EnclaveEncryptDataForTrustlet").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(DataToEncrypt), DataToEncryptSize.toInt(), address(TrustletBindingData), address(EncryptedData), BufferSize.toInt(), address(EncryptedDataSize))

fun EnclaveEncryptDataForTrustlet(DataToEncrypt: CValuesRef<*>?, DataToEncryptSize: UInt, TrustletBindingData: CValuesRef<*>?, EncryptedData: CValuesRef<*>?, BufferSize: UInt, EncryptedDataSize: CValuesRef<*>?): Int = memScoped { EnclaveEncryptDataForTrustlet(DataToEncrypt?.getPointer(this), DataToEncryptSize, TrustletBindingData?.getPointer(this), EncryptedData?.getPointer(this), BufferSize, EncryptedDataSize?.getPointer(this)) }

fun EnclaveGetEnclaveInformation(InformationSize: UInt, EnclaveInformation: CPointer<*>?): Int = proc(procs, 37, "vertdll.dll", "EnclaveGetEnclaveInformation").toCPointer<CFunction<(Int, Long) -> Int>>()!!(InformationSize.toInt(), address(EnclaveInformation))

fun EnclaveGetEnclaveInformation(InformationSize: UInt, EnclaveInformation: CValuesRef<*>?): Int = memScoped { EnclaveGetEnclaveInformation(InformationSize, EnclaveInformation?.getPointer(this)) }

fun EnclaveUsesAttestedKeys(): UByte = proc(procs, 38, "vertdll.dll", "EnclaveUsesAttestedKeys").toCPointer<CFunction<() -> Int>>()!!().toUByte()

fun EnclaveRestrictContainingProcessAccess(RestrictAccess: Int, PreviouslyRestricted: CPointer<*>?): Int = proc(procs, 39, "vertdll.dll", "EnclaveRestrictContainingProcessAccess").toCPointer<CFunction<(Int, Long) -> Int>>()!!(RestrictAccess, address(PreviouslyRestricted))

fun EnclaveRestrictContainingProcessAccess(RestrictAccess: Int, PreviouslyRestricted: CValuesRef<*>?): Int = memScoped { EnclaveRestrictContainingProcessAccess(RestrictAccess, PreviouslyRestricted?.getPointer(this)) }

fun EnclaveCopyIntoEnclave(EnclaveAddress: CPointer<*>?, UnsecureAddress: CPointer<*>?, NumberOfBytes: ULong): Int = proc(procs, 40, "vertdll.dll", "EnclaveCopyIntoEnclave").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(EnclaveAddress), address(UnsecureAddress), NumberOfBytes.toLong())

fun EnclaveCopyIntoEnclave(EnclaveAddress: CValuesRef<*>?, UnsecureAddress: CValuesRef<*>?, NumberOfBytes: ULong): Int = memScoped { EnclaveCopyIntoEnclave(EnclaveAddress?.getPointer(this), UnsecureAddress?.getPointer(this), NumberOfBytes) }

fun EnclaveCopyOutOfEnclave(UnsecureAddress: CPointer<*>?, EnclaveAddress: CPointer<*>?, NumberOfBytes: ULong): Int = proc(procs, 41, "vertdll.dll", "EnclaveCopyOutOfEnclave").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(UnsecureAddress), address(EnclaveAddress), NumberOfBytes.toLong())

fun EnclaveCopyOutOfEnclave(UnsecureAddress: CValuesRef<*>?, EnclaveAddress: CValuesRef<*>?, NumberOfBytes: ULong): Int = memScoped { EnclaveCopyOutOfEnclave(UnsecureAddress?.getPointer(this), EnclaveAddress?.getPointer(this), NumberOfBytes) }

class ENCLAVE_IDENTITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 1)

    val OwnerId: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val UniqueId: CPointer<UByteVar> get() = arrayMemberAt(32L)
    val AuthorId: CPointer<UByteVar> get() = arrayMemberAt(64L)
    val FamilyId: CPointer<UByteVar> get() = arrayMemberAt(96L)
    val ImageId: CPointer<UByteVar> get() = arrayMemberAt(112L)
    var EnclaveSvn: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var SecureKernelSvn: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var PlatformSvn: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var SigningLevel: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var EnclaveType: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
}

class ENCLAVE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(176, 8)

    var EnclaveType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var BaseAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Size: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val Identity: ENCLAVE_IDENTITY get() = memberAt(24L)
}

class ENCLAVE_PACKAGE_IDENTITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 1)

    val PackageId: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var PackageSvn: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
}

typealias ENCLAVE_SEALING_IDENTITY_POLICY = Int

const val ENCLAVE_IDENTITY_POLICY_SEAL_INVALID: Int = 0

const val ENCLAVE_IDENTITY_POLICY_SEAL_EXACT_CODE: Int = 1

const val ENCLAVE_IDENTITY_POLICY_SEAL_SAME_PRIMARY_CODE: Int = 2

const val ENCLAVE_IDENTITY_POLICY_SEAL_SAME_IMAGE: Int = 3

const val ENCLAVE_IDENTITY_POLICY_SEAL_SAME_FAMILY: Int = 4

const val ENCLAVE_IDENTITY_POLICY_SEAL_SAME_AUTHOR: Int = 5

class ENCLAVE_VBS_BASIC_KEY_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var RequestSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var EnclaveSVN: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var SystemKeyID: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var CurrentSystemKeyID: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class PS_TRUSTLET_TKSESSION_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val SessionId: CPointer<ULongVar> get() = arrayMemberAt(0L)
}

class TRUSTLET_BINDING_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 1)

    var TrustletIdentity: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val TrustletSessionId: PS_TRUSTLET_TKSESSION_ID get() = memberAt(8L)
    var TrustletSvn: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var Reserved1: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var Reserved2: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
}

class VBS_BASIC_ENCLAVE_EXCEPTION_AMD64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var ExceptionCode: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NumberParameters: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ExceptionInformation: CPointer<ULongVar> get() = arrayMemberAt(8L)
    var ExceptionRAX: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var ExceptionRCX: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var ExceptionRIP: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var ExceptionRFLAGS: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var ExceptionRSP: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
}

class VBS_BASIC_ENCLAVE_SYSCALL_PAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var ReturnFromEnclave: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ReturnFromException: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var TerminateThread: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var InterruptThread: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var CommitPages: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var DecommitPages: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ProtectPages: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var CreateThread: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var GetEnclaveInformation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var GenerateKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var GenerateReport: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var VerifyReport: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var GenerateRandomData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
}

class VBS_BASIC_ENCLAVE_THREAD_DESCRIPTOR32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val ThreadContext: CPointer<UIntVar> get() = arrayMemberAt(0L)
    var EntryPoint: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var StackPointer: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ExceptionEntryPoint: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ExceptionStack: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ExceptionActive: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class VBS_BASIC_ENCLAVE_THREAD_DESCRIPTOR64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val ThreadContext: CPointer<ULongVar> get() = arrayMemberAt(0L)
    var EntryPoint: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var StackPointer: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var ExceptionEntryPoint: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var ExceptionStack: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var ExceptionActive: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
}

class VBS_ENCLAVE_REPORT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(224, 1)

    var ReportSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ReportVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val EnclaveData: CPointer<UByteVar> get() = arrayMemberAt(8L)
    val EnclaveIdentity: ENCLAVE_IDENTITY get() = memberAt(72L)
}

class VBS_ENCLAVE_REPORT_MODULE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(110, 1)

    val Header: VBS_ENCLAVE_REPORT_VARDATA_HEADER get() = memberAt(0L)
    val UniqueId: CPointer<UByteVar> get() = arrayMemberAt(8L)
    val AuthorId: CPointer<UByteVar> get() = arrayMemberAt(40L)
    val FamilyId: CPointer<UByteVar> get() = arrayMemberAt(72L)
    val ImageId: CPointer<UByteVar> get() = arrayMemberAt(88L)
    var Svn: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    val ModuleName: CPointer<UShortVar> get() = arrayMemberAt(108L)
}

class VBS_ENCLAVE_REPORT_PACKAGE_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 1)

    val Header: VBS_ENCLAVE_REPORT_VARDATA_HEADER get() = memberAt(0L)
    val PackageIdentity: ENCLAVE_PACKAGE_IDENTITY get() = memberAt(8L)
}

class VBS_ENCLAVE_REPORT_PKG_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var PackageSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SignatureScheme: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var SignedStatementSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var SignatureSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class VBS_ENCLAVE_REPORT_VARDATA_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var DataType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

