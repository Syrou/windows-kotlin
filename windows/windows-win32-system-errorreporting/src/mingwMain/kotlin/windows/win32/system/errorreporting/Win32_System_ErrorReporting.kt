@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.errorreporting

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(41)

const val WER_FAULT_REPORTING_NO_UI: UInt = 0x20u

const val WER_FAULT_REPORTING_FLAG_NO_HEAP_ON_QUEUE: UInt = 0x40u

const val WER_FAULT_REPORTING_DISABLE_SNAPSHOT_CRASH: UInt = 0x80u

const val WER_FAULT_REPORTING_DISABLE_SNAPSHOT_HANG: UInt = 0x100u

const val WER_FAULT_REPORTING_CRITICAL: UInt = 0x200u

const val WER_FAULT_REPORTING_DURABLE: UInt = 0x400u

const val WER_MAX_TOTAL_PARAM_LENGTH: UInt = 0x6b8u

const val WER_MAX_PREFERRED_MODULES: UInt = 0x80u

const val WER_MAX_PREFERRED_MODULES_BUFFER: UInt = 0x100u

const val APPCRASH_EVENT: String = "APPCRASH"

const val PACKAGED_APPCRASH_EVENT: String = "MoAppCrash"

const val WER_P0: UInt = 0x0u

const val WER_P1: UInt = 0x1u

const val WER_P2: UInt = 0x2u

const val WER_P3: UInt = 0x3u

const val WER_P4: UInt = 0x4u

const val WER_P5: UInt = 0x5u

const val WER_P6: UInt = 0x6u

const val WER_P7: UInt = 0x7u

const val WER_P8: UInt = 0x8u

const val WER_P9: UInt = 0x9u

const val WER_FILE_COMPRESSED: UInt = 0x4u

const val WER_SUBMIT_BYPASS_POWER_THROTTLING: UInt = 0x4000u

const val WER_SUBMIT_BYPASS_NETWORK_COST_THROTTLING: UInt = 0x8000u

const val WER_DUMP_MASK_START: UInt = 0x1u

const val WER_DUMP_NOHEAP_ONQUEUE: UInt = 0x1u

const val WER_DUMP_AUXILIARY: UInt = 0x2u

const val WER_DUMP_AUX_PROMOTE: UInt = 0x4u

const val WER_MAX_REGISTERED_ENTRIES: UInt = 0x200u

const val WER_MAX_REGISTERED_METADATA: UInt = 0x8u

const val WER_MAX_REGISTERED_DUMPCOLLECTION: UInt = 0x4u

const val WER_METADATA_KEY_MAX_LENGTH: UInt = 0x40u

const val WER_METADATA_VALUE_MAX_LENGTH: UInt = 0x80u

const val WER_MAX_SIGNATURE_NAME_LENGTH: UInt = 0x80u

const val WER_MAX_EVENT_NAME_LENGTH: UInt = 0x40u

const val WER_MAX_PARAM_LENGTH: UInt = 0x104u

const val WER_MAX_PARAM_COUNT: UInt = 0xau

const val WER_MAX_FRIENDLY_EVENT_NAME_LENGTH: UInt = 0x80u

const val WER_MAX_APPLICATION_NAME_LENGTH: UInt = 0x80u

const val WER_MAX_DESCRIPTION_LENGTH: UInt = 0x200u

const val WER_MAX_BUCKET_ID_STRING_LENGTH: UInt = 0x104u

const val WER_MAX_LOCAL_DUMP_SUBPATH_LENGTH: UInt = 0x40u

const val WER_MAX_REGISTERED_RUNTIME_EXCEPTION_MODULES: UInt = 0x10u

const val WER_RUNTIME_EXCEPTION_EVENT_FUNCTION: String = "OutOfProcessExceptionEventCallback"

const val WER_RUNTIME_EXCEPTION_EVENT_SIGNATURE_FUNCTION: String = "OutOfProcessExceptionEventSignatureCallback"

const val WER_RUNTIME_EXCEPTION_DEBUGGER_LAUNCH: String = "OutOfProcessExceptionEventDebuggerLaunchCallback"

fun WerReportCreate(pwzEventType: CPointer<*>?, repType: Int, pReportInformation: CPointer<*>?, phReportHandle: CPointer<*>?): Int = proc(procs, 0, "wer.dll", "WerReportCreate").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pwzEventType), repType, address(pReportInformation), address(phReportHandle))

fun WerReportCreate(pwzEventType: CValuesRef<*>?, repType: Int, pReportInformation: CValuesRef<*>?, phReportHandle: CValuesRef<*>?): Int = memScoped { WerReportCreate(pwzEventType?.getPointer(this), repType, pReportInformation?.getPointer(this), phReportHandle?.getPointer(this)) }

fun WerReportSetParameter(hReportHandle: CPointer<*>?, dwparamID: UInt, pwzName: CPointer<*>?, pwzValue: CPointer<*>?): Int = proc(procs, 1, "wer.dll", "WerReportSetParameter").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hReportHandle), dwparamID.toInt(), address(pwzName), address(pwzValue))

fun WerReportSetParameter(hReportHandle: CValuesRef<*>?, dwparamID: UInt, pwzName: CValuesRef<*>?, pwzValue: CValuesRef<*>?): Int = memScoped { WerReportSetParameter(hReportHandle?.getPointer(this), dwparamID, pwzName?.getPointer(this), pwzValue?.getPointer(this)) }

fun WerReportAddFile(hReportHandle: CPointer<*>?, pwzPath: CPointer<*>?, repFileType: Int, dwFileFlags: UInt): Int = proc(procs, 2, "wer.dll", "WerReportAddFile").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(hReportHandle), address(pwzPath), repFileType, dwFileFlags.toInt())

fun WerReportAddFile(hReportHandle: CValuesRef<*>?, pwzPath: CValuesRef<*>?, repFileType: Int, dwFileFlags: UInt): Int = memScoped { WerReportAddFile(hReportHandle?.getPointer(this), pwzPath?.getPointer(this), repFileType, dwFileFlags) }

fun WerReportSetUIOption(hReportHandle: CPointer<*>?, repUITypeID: Int, pwzValue: CPointer<*>?): Int = proc(procs, 3, "wer.dll", "WerReportSetUIOption").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hReportHandle), repUITypeID, address(pwzValue))

fun WerReportSetUIOption(hReportHandle: CValuesRef<*>?, repUITypeID: Int, pwzValue: CValuesRef<*>?): Int = memScoped { WerReportSetUIOption(hReportHandle?.getPointer(this), repUITypeID, pwzValue?.getPointer(this)) }

fun WerReportSubmit(hReportHandle: CPointer<*>?, consent: Int, dwFlags: UInt, pSubmitResult: CPointer<*>?): Int = proc(procs, 4, "wer.dll", "WerReportSubmit").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hReportHandle), consent, dwFlags.toInt(), address(pSubmitResult))

fun WerReportSubmit(hReportHandle: CValuesRef<*>?, consent: Int, dwFlags: UInt, pSubmitResult: CValuesRef<*>?): Int = memScoped { WerReportSubmit(hReportHandle?.getPointer(this), consent, dwFlags, pSubmitResult?.getPointer(this)) }

fun WerReportAddDump(hReportHandle: CPointer<*>?, hProcess: CPointer<*>?, hThread: CPointer<*>?, dumpType: Int, pExceptionParam: CPointer<*>?, pDumpCustomOptions: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 5, "wer.dll", "WerReportAddDump").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(hReportHandle), address(hProcess), address(hThread), dumpType, address(pExceptionParam), address(pDumpCustomOptions), dwFlags.toInt())

fun WerReportAddDump(hReportHandle: CValuesRef<*>?, hProcess: CValuesRef<*>?, hThread: CValuesRef<*>?, dumpType: Int, pExceptionParam: CValuesRef<*>?, pDumpCustomOptions: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { WerReportAddDump(hReportHandle?.getPointer(this), hProcess?.getPointer(this), hThread?.getPointer(this), dumpType, pExceptionParam?.getPointer(this), pDumpCustomOptions?.getPointer(this), dwFlags) }

fun WerReportCloseHandle(hReportHandle: CPointer<*>?): Int = proc(procs, 6, "wer.dll", "WerReportCloseHandle").toCPointer<CFunction<(Long) -> Int>>()!!(address(hReportHandle))

fun WerReportCloseHandle(hReportHandle: CValuesRef<*>?): Int = memScoped { WerReportCloseHandle(hReportHandle?.getPointer(this)) }

fun WerRegisterFile(pwzFile: CPointer<*>?, regFileType: Int, dwFlags: UInt): Int = proc(procs, 7, "KERNEL32.dll", "WerRegisterFile").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(pwzFile), regFileType, dwFlags.toInt())

fun WerRegisterFile(pwzFile: CValuesRef<*>?, regFileType: Int, dwFlags: UInt): Int = memScoped { WerRegisterFile(pwzFile?.getPointer(this), regFileType, dwFlags) }

fun WerUnregisterFile(pwzFilePath: CPointer<*>?): Int = proc(procs, 8, "KERNEL32.dll", "WerUnregisterFile").toCPointer<CFunction<(Long) -> Int>>()!!(address(pwzFilePath))

fun WerUnregisterFile(pwzFilePath: CValuesRef<*>?): Int = memScoped { WerUnregisterFile(pwzFilePath?.getPointer(this)) }

fun WerRegisterMemoryBlock(pvAddress: CPointer<*>?, dwSize: UInt): Int = proc(procs, 9, "KERNEL32.dll", "WerRegisterMemoryBlock").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pvAddress), dwSize.toInt())

fun WerRegisterMemoryBlock(pvAddress: CValuesRef<*>?, dwSize: UInt): Int = memScoped { WerRegisterMemoryBlock(pvAddress?.getPointer(this), dwSize) }

fun WerUnregisterMemoryBlock(pvAddress: CPointer<*>?): Int = proc(procs, 10, "KERNEL32.dll", "WerUnregisterMemoryBlock").toCPointer<CFunction<(Long) -> Int>>()!!(address(pvAddress))

fun WerUnregisterMemoryBlock(pvAddress: CValuesRef<*>?): Int = memScoped { WerUnregisterMemoryBlock(pvAddress?.getPointer(this)) }

fun WerRegisterExcludedMemoryBlock(address0: CPointer<*>?, size: UInt): Int = proc(procs, 11, "KERNEL32.dll", "WerRegisterExcludedMemoryBlock").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(address0), size.toInt())

fun WerRegisterExcludedMemoryBlock(address0: CValuesRef<*>?, size: UInt): Int = memScoped { WerRegisterExcludedMemoryBlock(address0?.getPointer(this), size) }

fun WerUnregisterExcludedMemoryBlock(address0: CPointer<*>?): Int = proc(procs, 12, "KERNEL32.dll", "WerUnregisterExcludedMemoryBlock").toCPointer<CFunction<(Long) -> Int>>()!!(address(address0))

fun WerUnregisterExcludedMemoryBlock(address0: CValuesRef<*>?): Int = memScoped { WerUnregisterExcludedMemoryBlock(address0?.getPointer(this)) }

fun WerRegisterCustomMetadata(key: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 13, "KERNEL32.dll", "WerRegisterCustomMetadata").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(key), address(value0))

fun WerRegisterCustomMetadata(key: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { WerRegisterCustomMetadata(key?.getPointer(this), value0?.getPointer(this)) }

fun WerUnregisterCustomMetadata(key: CPointer<*>?): Int = proc(procs, 14, "KERNEL32.dll", "WerUnregisterCustomMetadata").toCPointer<CFunction<(Long) -> Int>>()!!(address(key))

fun WerUnregisterCustomMetadata(key: CValuesRef<*>?): Int = memScoped { WerUnregisterCustomMetadata(key?.getPointer(this)) }

fun WerRegisterAdditionalProcess(processId: UInt, captureExtraInfoForThreadId: UInt): Int = proc(procs, 15, "KERNEL32.dll", "WerRegisterAdditionalProcess").toCPointer<CFunction<(Int, Int) -> Int>>()!!(processId.toInt(), captureExtraInfoForThreadId.toInt())

fun WerUnregisterAdditionalProcess(processId: UInt): Int = proc(procs, 16, "KERNEL32.dll", "WerUnregisterAdditionalProcess").toCPointer<CFunction<(Int) -> Int>>()!!(processId.toInt())

fun WerRegisterAppLocalDump(localAppDataRelativePath: CPointer<*>?): Int = proc(procs, 17, "KERNEL32.dll", "WerRegisterAppLocalDump").toCPointer<CFunction<(Long) -> Int>>()!!(address(localAppDataRelativePath))

fun WerRegisterAppLocalDump(localAppDataRelativePath: CValuesRef<*>?): Int = memScoped { WerRegisterAppLocalDump(localAppDataRelativePath?.getPointer(this)) }

fun WerUnregisterAppLocalDump(): Int = proc(procs, 18, "KERNEL32.dll", "WerUnregisterAppLocalDump").toCPointer<CFunction<() -> Int>>()!!()

fun WerSetFlags(dwFlags: UInt): Int = proc(procs, 19, "KERNEL32.dll", "WerSetFlags").toCPointer<CFunction<(Int) -> Int>>()!!(dwFlags.toInt())

fun WerGetFlags(hProcess: CPointer<*>?, pdwFlags: CPointer<*>?): Int = proc(procs, 20, "KERNEL32.dll", "WerGetFlags").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProcess), address(pdwFlags))

fun WerGetFlags(hProcess: CValuesRef<*>?, pdwFlags: CValuesRef<*>?): Int = memScoped { WerGetFlags(hProcess?.getPointer(this), pdwFlags?.getPointer(this)) }

fun WerAddExcludedApplication(pwzExeName: CPointer<*>?, bAllUsers: Int): Int = proc(procs, 21, "wer.dll", "WerAddExcludedApplication").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pwzExeName), bAllUsers)

fun WerAddExcludedApplication(pwzExeName: CValuesRef<*>?, bAllUsers: Int): Int = memScoped { WerAddExcludedApplication(pwzExeName?.getPointer(this), bAllUsers) }

fun WerRemoveExcludedApplication(pwzExeName: CPointer<*>?, bAllUsers: Int): Int = proc(procs, 22, "wer.dll", "WerRemoveExcludedApplication").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pwzExeName), bAllUsers)

fun WerRemoveExcludedApplication(pwzExeName: CValuesRef<*>?, bAllUsers: Int): Int = memScoped { WerRemoveExcludedApplication(pwzExeName?.getPointer(this), bAllUsers) }

fun WerRegisterRuntimeExceptionModule(pwszOutOfProcessCallbackDll: CPointer<*>?, pContext: CPointer<*>?): Int = proc(procs, 23, "KERNEL32.dll", "WerRegisterRuntimeExceptionModule").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pwszOutOfProcessCallbackDll), address(pContext))

fun WerRegisterRuntimeExceptionModule(pwszOutOfProcessCallbackDll: CValuesRef<*>?, pContext: CValuesRef<*>?): Int = memScoped { WerRegisterRuntimeExceptionModule(pwszOutOfProcessCallbackDll?.getPointer(this), pContext?.getPointer(this)) }

fun WerUnregisterRuntimeExceptionModule(pwszOutOfProcessCallbackDll: CPointer<*>?, pContext: CPointer<*>?): Int = proc(procs, 24, "KERNEL32.dll", "WerUnregisterRuntimeExceptionModule").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pwszOutOfProcessCallbackDll), address(pContext))

fun WerUnregisterRuntimeExceptionModule(pwszOutOfProcessCallbackDll: CValuesRef<*>?, pContext: CValuesRef<*>?): Int = memScoped { WerUnregisterRuntimeExceptionModule(pwszOutOfProcessCallbackDll?.getPointer(this), pContext?.getPointer(this)) }

fun WerStoreOpen(repStoreType: Int, phReportStore: CPointer<*>?): Int = proc(procs, 25, "wer.dll", "WerStoreOpen").toCPointer<CFunction<(Int, Long) -> Int>>()!!(repStoreType, address(phReportStore))

fun WerStoreOpen(repStoreType: Int, phReportStore: CValuesRef<*>?): Int = memScoped { WerStoreOpen(repStoreType, phReportStore?.getPointer(this)) }

fun WerStoreClose(hReportStore: CPointer<*>?): Unit = proc(procs, 26, "wer.dll", "WerStoreClose").toCPointer<CFunction<(Long) -> Unit>>()!!(address(hReportStore))

fun WerStoreClose(hReportStore: CValuesRef<*>?): Unit = memScoped { WerStoreClose(hReportStore?.getPointer(this)) }

fun WerStoreGetFirstReportKey(hReportStore: CPointer<*>?, ppszReportKey: CPointer<*>?): Int = proc(procs, 27, "wer.dll", "WerStoreGetFirstReportKey").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hReportStore), address(ppszReportKey))

fun WerStoreGetFirstReportKey(hReportStore: CValuesRef<*>?, ppszReportKey: CValuesRef<*>?): Int = memScoped { WerStoreGetFirstReportKey(hReportStore?.getPointer(this), ppszReportKey?.getPointer(this)) }

fun WerStoreGetNextReportKey(hReportStore: CPointer<*>?, ppszReportKey: CPointer<*>?): Int = proc(procs, 28, "wer.dll", "WerStoreGetNextReportKey").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hReportStore), address(ppszReportKey))

fun WerStoreGetNextReportKey(hReportStore: CValuesRef<*>?, ppszReportKey: CValuesRef<*>?): Int = memScoped { WerStoreGetNextReportKey(hReportStore?.getPointer(this), ppszReportKey?.getPointer(this)) }

fun WerStoreQueryReportMetadataV2(hReportStore: CPointer<*>?, pszReportKey: CPointer<*>?, pReportMetadata: CPointer<*>?): Int = proc(procs, 29, "wer.dll", "WerStoreQueryReportMetadataV2").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hReportStore), address(pszReportKey), address(pReportMetadata))

fun WerStoreQueryReportMetadataV2(hReportStore: CValuesRef<*>?, pszReportKey: CValuesRef<*>?, pReportMetadata: CValuesRef<*>?): Int = memScoped { WerStoreQueryReportMetadataV2(hReportStore?.getPointer(this), pszReportKey?.getPointer(this), pReportMetadata?.getPointer(this)) }

fun WerStoreQueryReportMetadataV3(hReportStore: CPointer<*>?, pszReportKey: CPointer<*>?, pReportMetadata: CPointer<*>?): Int = proc(procs, 30, "wer.dll", "WerStoreQueryReportMetadataV3").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hReportStore), address(pszReportKey), address(pReportMetadata))

fun WerStoreQueryReportMetadataV3(hReportStore: CValuesRef<*>?, pszReportKey: CValuesRef<*>?, pReportMetadata: CValuesRef<*>?): Int = memScoped { WerStoreQueryReportMetadataV3(hReportStore?.getPointer(this), pszReportKey?.getPointer(this), pReportMetadata?.getPointer(this)) }

fun WerFreeString(pwszStr: CPointer<*>?): Unit = proc(procs, 31, "wer.dll", "WerFreeString").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pwszStr))

fun WerFreeString(pwszStr: CValuesRef<*>?): Unit = memScoped { WerFreeString(pwszStr?.getPointer(this)) }

fun WerStorePurge(): Int = proc(procs, 32, "wer.dll", "WerStorePurge").toCPointer<CFunction<() -> Int>>()!!()

fun WerStoreGetReportCount(hReportStore: CPointer<*>?, pdwReportCount: CPointer<*>?): Int = proc(procs, 33, "wer.dll", "WerStoreGetReportCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hReportStore), address(pdwReportCount))

fun WerStoreGetReportCount(hReportStore: CValuesRef<*>?, pdwReportCount: CValuesRef<*>?): Int = memScoped { WerStoreGetReportCount(hReportStore?.getPointer(this), pdwReportCount?.getPointer(this)) }

fun WerStoreGetSizeOnDisk(hReportStore: CPointer<*>?, pqwSizeInBytes: CPointer<*>?): Int = proc(procs, 34, "wer.dll", "WerStoreGetSizeOnDisk").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hReportStore), address(pqwSizeInBytes))

fun WerStoreGetSizeOnDisk(hReportStore: CValuesRef<*>?, pqwSizeInBytes: CValuesRef<*>?): Int = memScoped { WerStoreGetSizeOnDisk(hReportStore?.getPointer(this), pqwSizeInBytes?.getPointer(this)) }

fun WerStoreQueryReportMetadataV1(hReportStore: CPointer<*>?, pszReportKey: CPointer<*>?, pReportMetadata: CPointer<*>?): Int = proc(procs, 35, "wer.dll", "WerStoreQueryReportMetadataV1").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hReportStore), address(pszReportKey), address(pReportMetadata))

fun WerStoreQueryReportMetadataV1(hReportStore: CValuesRef<*>?, pszReportKey: CValuesRef<*>?, pReportMetadata: CValuesRef<*>?): Int = memScoped { WerStoreQueryReportMetadataV1(hReportStore?.getPointer(this), pszReportKey?.getPointer(this), pReportMetadata?.getPointer(this)) }

fun WerStoreUploadReport(hReportStore: CPointer<*>?, pszReportKey: CPointer<*>?, dwFlags: UInt, pSubmitResult: CPointer<*>?): Int = proc(procs, 36, "wer.dll", "WerStoreUploadReport").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hReportStore), address(pszReportKey), dwFlags.toInt(), address(pSubmitResult))

fun WerStoreUploadReport(hReportStore: CValuesRef<*>?, pszReportKey: CValuesRef<*>?, dwFlags: UInt, pSubmitResult: CValuesRef<*>?): Int = memScoped { WerStoreUploadReport(hReportStore?.getPointer(this), pszReportKey?.getPointer(this), dwFlags, pSubmitResult?.getPointer(this)) }

fun ReportFault(pep: CPointer<*>?, dwOpt: UInt): Int = proc(procs, 37, "faultrep.dll", "ReportFault").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pep), dwOpt.toInt())

fun ReportFault(pep: CValuesRef<*>?, dwOpt: UInt): Int = memScoped { ReportFault(pep?.getPointer(this), dwOpt) }

fun AddERExcludedApplicationA(szApplication: CPointer<*>?): Int = proc(procs, 38, "faultrep.dll", "AddERExcludedApplicationA").toCPointer<CFunction<(Long) -> Int>>()!!(address(szApplication))

fun AddERExcludedApplicationA(szApplication: CValuesRef<*>?): Int = memScoped { AddERExcludedApplicationA(szApplication?.getPointer(this)) }

fun AddERExcludedApplicationW(wszApplication: CPointer<*>?): Int = proc(procs, 39, "faultrep.dll", "AddERExcludedApplicationW").toCPointer<CFunction<(Long) -> Int>>()!!(address(wszApplication))

fun AddERExcludedApplicationW(wszApplication: CValuesRef<*>?): Int = memScoped { AddERExcludedApplicationW(wszApplication?.getPointer(this)) }

fun WerReportHang(hwndHungApp: CPointer<*>?, pwzHungApplicationName: CPointer<*>?): Int = proc(procs, 40, "faultrep.dll", "WerReportHang").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwndHungApp), address(pwzHungApplicationName))

fun WerReportHang(hwndHungApp: CValuesRef<*>?, pwzHungApplicationName: CValuesRef<*>?): Int = memScoped { WerReportHang(hwndHungApp?.getPointer(this), pwzHungApplicationName?.getPointer(this)) }

typealias EFaultRepRetVal = Int

const val frrvOk: Int = 0

const val frrvOkManifest: Int = 1

const val frrvOkQueued: Int = 2

const val frrvErr: Int = 3

const val frrvErrNoDW: Int = 4

const val frrvErrTimeout: Int = 5

const val frrvLaunchDebugger: Int = 6

const val frrvOkHeadless: Int = 7

const val frrvErrAnotherInstance: Int = 8

const val frrvErrNoMemory: Int = 9

const val frrvErrDoubleFault: Int = 10

typealias HREPORT = COpaquePointer?

typealias HREPORTSTORE = COpaquePointer?

typealias REPORT_STORE_TYPES = Int

const val E_STORE_USER_ARCHIVE: Int = 0

const val E_STORE_USER_QUEUE: Int = 1

const val E_STORE_MACHINE_ARCHIVE: Int = 2

const val E_STORE_MACHINE_QUEUE: Int = 3

const val E_STORE_INVALID: Int = 4

typealias WER_CONSENT = Int

const val WerConsentNotAsked: Int = 1

const val WerConsentApproved: Int = 2

const val WerConsentDenied: Int = 3

const val WerConsentAlwaysPrompt: Int = 4

const val WerConsentMax: Int = 5

class WER_DUMP_CUSTOM_OPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(552, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwDumpFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var bOnlyThisThread: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var dwExceptionThreadFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwOtherThreadFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwExceptionThreadExFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwOtherThreadExFlags: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwPreferredModuleFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwOtherModuleFlags: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val wzPreferredModuleList: CPointer<UShortVar> get() = arrayMemberAt(40L)
}

class WER_DUMP_CUSTOM_OPTIONS_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(560, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwDumpFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var bOnlyThisThread: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var dwExceptionThreadFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwOtherThreadFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwExceptionThreadExFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwOtherThreadExFlags: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwPreferredModuleFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwOtherModuleFlags: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val wzPreferredModuleList: CPointer<UShortVar> get() = arrayMemberAt(40L)
    var dwPreferredModuleResetFlags: UInt
        get() = memberAt<UIntVar>(552L).value
        set(value) {
            memberAt<UIntVar>(552L).value = value
        }
    var dwOtherModuleResetFlags: UInt
        get() = memberAt<UIntVar>(556L).value
        set(value) {
            memberAt<UIntVar>(556L).value = value
        }
}

class WER_DUMP_CUSTOM_OPTIONS_V3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(584, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwDumpFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var bOnlyThisThread: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var dwExceptionThreadFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwOtherThreadFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwExceptionThreadExFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwOtherThreadExFlags: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwPreferredModuleFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwOtherModuleFlags: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val wzPreferredModuleList: CPointer<UShortVar> get() = arrayMemberAt(40L)
    var dwPreferredModuleResetFlags: UInt
        get() = memberAt<UIntVar>(552L).value
        set(value) {
            memberAt<UIntVar>(552L).value = value
        }
    var dwOtherModuleResetFlags: UInt
        get() = memberAt<UIntVar>(556L).value
        set(value) {
            memberAt<UIntVar>(556L).value = value
        }
    var pvDumpKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(560L).value
        set(value) {
            memberAt<COpaquePointerVar>(560L).value = value
        }
    var hSnapshot: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(568L).value
        set(value) {
            memberAt<COpaquePointerVar>(568L).value = value
        }
    var dwThreadID: UInt
        get() = memberAt<UIntVar>(576L).value
        set(value) {
            memberAt<UIntVar>(576L).value = value
        }
}

typealias WER_DUMP_TYPE = Int

const val WerDumpTypeNone: Int = 0

const val WerDumpTypeMicroDump: Int = 1

const val WerDumpTypeMiniDump: Int = 2

const val WerDumpTypeHeapDump: Int = 3

const val WerDumpTypeTriageDump: Int = 4

const val WerDumpTypeMax: Int = 5

class WER_EXCEPTION_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pExceptionPointers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var bClientPointers: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

typealias WER_FAULT_REPORTING = UInt

const val WER_FAULT_REPORTING_FLAG_DISABLE_THREAD_SUSPENSION: UInt = 0x4u

const val WER_FAULT_REPORTING_FLAG_NOHEAP: UInt = 0x1u

const val WER_FAULT_REPORTING_FLAG_QUEUE: UInt = 0x2u

const val WER_FAULT_REPORTING_FLAG_QUEUE_UPLOAD: UInt = 0x8u

const val WER_FAULT_REPORTING_ALWAYS_SHOW_UI: UInt = 0x10u

typealias WER_FILE = UInt

const val WER_FILE_ANONYMOUS_DATA: UInt = 0x2u

const val WER_FILE_DELETE_WHEN_DONE: UInt = 0x1u

typealias WER_FILE_TYPE = Int

const val WerFileTypeMicrodump: Int = 1

const val WerFileTypeMinidump: Int = 2

const val WerFileTypeHeapdump: Int = 3

const val WerFileTypeUserDocument: Int = 4

const val WerFileTypeOther: Int = 5

const val WerFileTypeTriagedump: Int = 6

const val WerFileTypeCustomDump: Int = 7

const val WerFileTypeAuxiliaryDump: Int = 8

const val WerFileTypeEtlTrace: Int = 9

const val WerFileTypeAuxiliaryHeapDump: Int = 10

const val WerFileTypeMax: Int = 11

typealias WER_REGISTER_FILE_TYPE = Int

const val WerRegFileTypeUserDocument: Int = 1

const val WerRegFileTypeOther: Int = 2

const val WerRegFileTypeMax: Int = 3

class WER_REPORT_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2208, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hProcess: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val wzConsentKey: CPointer<UShortVar> get() = arrayMemberAt(16L)
    val wzFriendlyEventName: CPointer<UShortVar> get() = arrayMemberAt(144L)
    val wzApplicationName: CPointer<UShortVar> get() = arrayMemberAt(400L)
    val wzApplicationPath: CPointer<UShortVar> get() = arrayMemberAt(656L)
    val wzDescription: CPointer<UShortVar> get() = arrayMemberAt(1176L)
    var hwndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(2200L).value
        set(value) {
            memberAt<COpaquePointerVar>(2200L).value = value
        }
}

class WER_REPORT_INFORMATION_V3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2464, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hProcess: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val wzConsentKey: CPointer<UShortVar> get() = arrayMemberAt(16L)
    val wzFriendlyEventName: CPointer<UShortVar> get() = arrayMemberAt(144L)
    val wzApplicationName: CPointer<UShortVar> get() = arrayMemberAt(400L)
    val wzApplicationPath: CPointer<UShortVar> get() = arrayMemberAt(656L)
    val wzDescription: CPointer<UShortVar> get() = arrayMemberAt(1176L)
    var hwndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(2200L).value
        set(value) {
            memberAt<COpaquePointerVar>(2200L).value = value
        }
    val wzNamespacePartner: CPointer<UShortVar> get() = arrayMemberAt(2208L)
    val wzNamespaceGroup: CPointer<UShortVar> get() = arrayMemberAt(2336L)
}

class WER_REPORT_INFORMATION_V4(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2496, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hProcess: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val wzConsentKey: CPointer<UShortVar> get() = arrayMemberAt(16L)
    val wzFriendlyEventName: CPointer<UShortVar> get() = arrayMemberAt(144L)
    val wzApplicationName: CPointer<UShortVar> get() = arrayMemberAt(400L)
    val wzApplicationPath: CPointer<UShortVar> get() = arrayMemberAt(656L)
    val wzDescription: CPointer<UShortVar> get() = arrayMemberAt(1176L)
    var hwndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(2200L).value
        set(value) {
            memberAt<COpaquePointerVar>(2200L).value = value
        }
    val wzNamespacePartner: CPointer<UShortVar> get() = arrayMemberAt(2208L)
    val wzNamespaceGroup: CPointer<UShortVar> get() = arrayMemberAt(2336L)
    val rgbApplicationIdentity: CPointer<UByteVar> get() = arrayMemberAt(2464L)
    var hSnapshot: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(2480L).value
        set(value) {
            memberAt<COpaquePointerVar>(2480L).value = value
        }
    var hDeleteFilesImpersonationToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(2488L).value
        set(value) {
            memberAt<COpaquePointerVar>(2488L).value = value
        }
}

class WER_REPORT_INFORMATION_V5(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2504, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hProcess: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val wzConsentKey: CPointer<UShortVar> get() = arrayMemberAt(16L)
    val wzFriendlyEventName: CPointer<UShortVar> get() = arrayMemberAt(144L)
    val wzApplicationName: CPointer<UShortVar> get() = arrayMemberAt(400L)
    val wzApplicationPath: CPointer<UShortVar> get() = arrayMemberAt(656L)
    val wzDescription: CPointer<UShortVar> get() = arrayMemberAt(1176L)
    var hwndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(2200L).value
        set(value) {
            memberAt<COpaquePointerVar>(2200L).value = value
        }
    val wzNamespacePartner: CPointer<UShortVar> get() = arrayMemberAt(2208L)
    val wzNamespaceGroup: CPointer<UShortVar> get() = arrayMemberAt(2336L)
    val rgbApplicationIdentity: CPointer<UByteVar> get() = arrayMemberAt(2464L)
    var hSnapshot: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(2480L).value
        set(value) {
            memberAt<COpaquePointerVar>(2480L).value = value
        }
    var hDeleteFilesImpersonationToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(2488L).value
        set(value) {
            memberAt<COpaquePointerVar>(2488L).value = value
        }
    var submitResultMax: Int
        get() = memberAt<IntVar>(2496L).value
        set(value) {
            memberAt<IntVar>(2496L).value = value
        }
}

class WER_REPORT_METADATA_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(7960, 8)

    val Signature: WER_REPORT_SIGNATURE get() = memberAt(0L)
    val BucketId: GUID get() = memberAt(7912L)
    val ReportId: GUID get() = memberAt(7928L)
    val CreationTime: platform.windows.FILETIME get() = memberAt(7944L)
    var SizeInBytes: ULong
        get() = memberAt<ULongVar>(7952L).value
        set(value) {
            memberAt<ULongVar>(7952L).value = value
        }
}

class WER_REPORT_METADATA_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8520, 8)

    val Signature: WER_REPORT_SIGNATURE get() = memberAt(0L)
    val BucketId: GUID get() = memberAt(7912L)
    val ReportId: GUID get() = memberAt(7928L)
    val CreationTime: platform.windows.FILETIME get() = memberAt(7944L)
    var SizeInBytes: ULong
        get() = memberAt<ULongVar>(7952L).value
        set(value) {
            memberAt<ULongVar>(7952L).value = value
        }
    val CabId: CPointer<UShortVar> get() = arrayMemberAt(7960L)
    var ReportStatus: UInt
        get() = memberAt<UIntVar>(8480L).value
        set(value) {
            memberAt<UIntVar>(8480L).value = value
        }
    val ReportIntegratorId: GUID get() = memberAt(8484L)
    var NumberOfFiles: UInt
        get() = memberAt<UIntVar>(8500L).value
        set(value) {
            memberAt<UIntVar>(8500L).value = value
        }
    var SizeOfFileNames: UInt
        get() = memberAt<UIntVar>(8504L).value
        set(value) {
            memberAt<UIntVar>(8504L).value = value
        }
    var FileNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8512L).value
        set(value) {
            memberAt<COpaquePointerVar>(8512L).value = value
        }
}

class WER_REPORT_METADATA_V3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(11104, 8)

    val Signature: WER_REPORT_SIGNATURE get() = memberAt(0L)
    val BucketId: GUID get() = memberAt(7912L)
    val ReportId: GUID get() = memberAt(7928L)
    val CreationTime: platform.windows.FILETIME get() = memberAt(7944L)
    var SizeInBytes: ULong
        get() = memberAt<ULongVar>(7952L).value
        set(value) {
            memberAt<ULongVar>(7952L).value = value
        }
    val CabId: CPointer<UShortVar> get() = arrayMemberAt(7960L)
    var ReportStatus: UInt
        get() = memberAt<UIntVar>(8480L).value
        set(value) {
            memberAt<UIntVar>(8480L).value = value
        }
    val ReportIntegratorId: GUID get() = memberAt(8484L)
    var NumberOfFiles: UInt
        get() = memberAt<UIntVar>(8500L).value
        set(value) {
            memberAt<UIntVar>(8500L).value = value
        }
    var SizeOfFileNames: UInt
        get() = memberAt<UIntVar>(8504L).value
        set(value) {
            memberAt<UIntVar>(8504L).value = value
        }
    var FileNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8512L).value
        set(value) {
            memberAt<COpaquePointerVar>(8512L).value = value
        }
    val FriendlyEventName: CPointer<UShortVar> get() = arrayMemberAt(8520L)
    val ApplicationName: CPointer<UShortVar> get() = arrayMemberAt(8776L)
    val ApplicationPath: CPointer<UShortVar> get() = arrayMemberAt(9032L)
    val Description: CPointer<UShortVar> get() = arrayMemberAt(9552L)
    val BucketIdString: CPointer<UShortVar> get() = arrayMemberAt(10576L)
    var LegacyBucketId: ULong
        get() = memberAt<ULongVar>(11096L).value
        set(value) {
            memberAt<ULongVar>(11096L).value = value
        }
}

class WER_REPORT_PARAMETER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(778, 2)

    val Name: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val Value: CPointer<UShortVar> get() = arrayMemberAt(258L)
}

class WER_REPORT_SIGNATURE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(7910, 2)

    val EventName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val Parameters: CPointer<WER_REPORT_PARAMETER> get() = arrayMemberAt(130L)
}

typealias WER_REPORT_TYPE = Int

const val WerReportNonCritical: Int = 0

const val WerReportCritical: Int = 1

const val WerReportApplicationCrash: Int = 2

const val WerReportApplicationHang: Int = 3

const val WerReportKernel: Int = 4

const val WerReportInvalid: Int = 5

typealias WER_REPORT_UI = Int

const val WerUIAdditionalDataDlgHeader: Int = 1

const val WerUIIconFilePath: Int = 2

const val WerUIConsentDlgHeader: Int = 3

const val WerUIConsentDlgBody: Int = 4

const val WerUIOnlineSolutionCheckText: Int = 5

const val WerUIOfflineSolutionCheckText: Int = 6

const val WerUICloseText: Int = 7

const val WerUICloseDlgHeader: Int = 8

const val WerUICloseDlgBody: Int = 9

const val WerUICloseDlgButtonText: Int = 10

const val WerUIMax: Int = 11

class WER_RUNTIME_EXCEPTION_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1424, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hProcess: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hThread: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val exceptionRecord: windows.win32.system.diagnostics.debug.EXCEPTION_RECORD get() = memberAt(24L)
    val context: windows.win32.system.diagnostics.debug.CONTEXT get() = memberAt(176L)
    var pwszReportId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(1408L).value
        set(value) {
            memberAt<COpaquePointerVar>(1408L).value = value
        }
    var bIsFatal: Int
        get() = memberAt<IntVar>(1416L).value
        set(value) {
            memberAt<IntVar>(1416L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(1420L).value
        set(value) {
            memberAt<UIntVar>(1420L).value = value
        }
}

typealias WER_SUBMIT_FLAGS = UInt

const val WER_SUBMIT_ADD_REGISTERED_DATA: UInt = 0x10u

const val WER_SUBMIT_HONOR_RECOVERY: UInt = 0x1u

const val WER_SUBMIT_HONOR_RESTART: UInt = 0x2u

const val WER_SUBMIT_NO_ARCHIVE: UInt = 0x100u

const val WER_SUBMIT_NO_CLOSE_UI: UInt = 0x40u

const val WER_SUBMIT_NO_QUEUE: UInt = 0x80u

const val WER_SUBMIT_OUTOFPROCESS: UInt = 0x20u

const val WER_SUBMIT_OUTOFPROCESS_ASYNC: UInt = 0x400u

const val WER_SUBMIT_QUEUE: UInt = 0x4u

const val WER_SUBMIT_SHOW_DEBUG: UInt = 0x8u

const val WER_SUBMIT_START_MINIMIZED: UInt = 0x200u

const val WER_SUBMIT_BYPASS_DATA_THROTTLING: UInt = 0x800u

const val WER_SUBMIT_ARCHIVE_PARAMETERS_ONLY: UInt = 0x1000u

const val WER_SUBMIT_REPORT_MACHINE_ID: UInt = 0x2000u

typealias WER_SUBMIT_RESULT = Int

const val WerReportQueued: Int = 1

const val WerReportUploaded: Int = 2

const val WerReportDebug: Int = 3

const val WerReportFailed: Int = 4

const val WerDisabled: Int = 5

const val WerReportCancelled: Int = 6

const val WerDisabledQueue: Int = 7

const val WerReportAsync: Int = 8

const val WerCustomAction: Int = 9

const val WerThrottled: Int = 10

const val WerReportUploadedCab: Int = 11

const val WerStorageLocationNotFound: Int = 12

const val WerSubmitResultMax: Int = 13

