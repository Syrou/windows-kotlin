@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.componentservices

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(9)

class APPDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 4)

    var m_idApp: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val m_szAppGuid: CPointer<UShortVar> get() = arrayMemberAt(4L)
    var m_dwAppProcessId: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    val m_AppStatistics: APPSTATISTICS get() = memberAt(88L)
}

class APPSTATISTICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var m_cTotalCalls: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var m_cTotalInstances: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var m_cTotalClasses: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var m_cCallsPerSecond: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

const val TRACKER_STARTSTOP_EVENT: String = "Global\\COM+ Tracker Push Event"

const val TRACKER_INIT_EVENT: String = "Global\\COM+ Tracker Init Event"

const val GUID_STRING_SIZE: UInt = 0x28u

const val DATA_NOT_AVAILABLE: UInt = 0xffffffffu

const val MTXDM_E_ENLISTRESOURCEFAILED: UInt = 0x8004e100u

const val CRR_NO_REASON_SUPPLIED: UInt = 0x0u

const val CRR_LIFETIME_LIMIT: UInt = 0xffffffffu

const val CRR_ACTIVATION_LIMIT: UInt = 0xfffffffeu

const val CRR_CALL_LIMIT: UInt = 0xfffffffdu

const val CRR_MEMORY_LIMIT: UInt = 0xfffffffcu

const val CRR_RECYCLED_FROM_UI: UInt = 0xfffffffbu

fun CoGetDefaultContext(aptType: Int, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 0, "OLE32.dll", "CoGetDefaultContext").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(aptType, address(riid), address(ppv))

fun CoGetDefaultContext(aptType: Int, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CoGetDefaultContext(aptType, riid?.getPointer(this), ppv?.getPointer(this)) }

fun CoCreateActivity(pIUnknown: CPointer<*>?, riid: CPointer<*>?, ppObj: CPointer<*>?): Int = proc(procs, 1, "comsvcs.dll", "CoCreateActivity").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pIUnknown), address(riid), address(ppObj))

fun CoCreateActivity(pIUnknown: CValuesRef<*>?, riid: CValuesRef<*>?, ppObj: CValuesRef<*>?): Int = memScoped { CoCreateActivity(pIUnknown?.getPointer(this), riid?.getPointer(this), ppObj?.getPointer(this)) }

fun CoEnterServiceDomain(pConfigObject: CPointer<*>?): Int = proc(procs, 2, "comsvcs.dll", "CoEnterServiceDomain").toCPointer<CFunction<(Long) -> Int>>()!!(address(pConfigObject))

fun CoEnterServiceDomain(pConfigObject: CValuesRef<*>?): Int = memScoped { CoEnterServiceDomain(pConfigObject?.getPointer(this)) }

fun CoLeaveServiceDomain(pUnkStatus: CPointer<*>?): Unit = proc(procs, 3, "comsvcs.dll", "CoLeaveServiceDomain").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pUnkStatus))

fun CoLeaveServiceDomain(pUnkStatus: CValuesRef<*>?): Unit = memScoped { CoLeaveServiceDomain(pUnkStatus?.getPointer(this)) }

fun GetManagedExtensions(dwExts: CPointer<*>?): Int = proc(procs, 4, "comsvcs.dll", "GetManagedExtensions").toCPointer<CFunction<(Long) -> Int>>()!!(address(dwExts))

fun GetManagedExtensions(dwExts: CValuesRef<*>?): Int = memScoped { GetManagedExtensions(dwExts?.getPointer(this)) }

fun SafeRef(rid: CPointer<*>?, pUnk: CPointer<*>?): COpaquePointer? = proc(procs, 5, "comsvcs.dll", "SafeRef").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(rid), address(pUnk)).toCPointer<COpaque>()

fun SafeRef(rid: CValuesRef<*>?, pUnk: CValuesRef<*>?): COpaquePointer? = memScoped { SafeRef(rid?.getPointer(this), pUnk?.getPointer(this)) }

fun RecycleSurrogate(lReasonCode: Int): Int = proc(procs, 6, "comsvcs.dll", "RecycleSurrogate").toCPointer<CFunction<(Int) -> Int>>()!!(lReasonCode)

fun MTSCreateActivity(riid: CPointer<*>?, ppobj: CPointer<*>?): Int = proc(procs, 7, "comsvcs.dll", "MTSCreateActivity").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(riid), address(ppobj))

fun MTSCreateActivity(riid: CValuesRef<*>?, ppobj: CValuesRef<*>?): Int = memScoped { MTSCreateActivity(riid?.getPointer(this), ppobj?.getPointer(this)) }

fun GetDispenserManager(param0: CPointer<*>?): Int = proc(procs, 8, "MTxDM.dll", "GetDispenserManager").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun GetDispenserManager(param0: CValuesRef<*>?): Int = memScoped { GetDispenserManager(param0?.getPointer(this)) }

val AppDomainHelper: CValue<GUID> get() = guidOf(0xef24f689u, 0x14f8u, 0x4d92u, 0xb4afd7b1f0e70fd4uL)

class ApplicationProcessRecycleInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(68, 4)

    var IsRecyclable: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var IsRecycled: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val TimeRecycled: platform.windows.FILETIME get() = memberAt(8L)
    val TimeToTerminate: platform.windows.FILETIME get() = memberAt(16L)
    var RecycleReasonCode: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var IsPendingRecycle: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var HasAutomaticLifetimeRecycling: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    val TimeForAutomaticRecycling: platform.windows.FILETIME get() = memberAt(36L)
    var MemoryLimitInKB: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var MemoryUsageInKBLastCheck: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var ActivationLimit: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var NumActivationsLastReported: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var CallLimit: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var NumCallsLastReported: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
}

class ApplicationProcessStatistics(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var NumCallsOutstanding: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NumTrackedComponents: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NumComponentInstances: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var AvgCallsPerSecond: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Reserved1: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Reserved2: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Reserved3: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Reserved4: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class ApplicationProcessSummary(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val PartitionIdPrimaryApplication: GUID get() = memberAt(0L)
    val ApplicationIdPrimaryApplication: GUID get() = memberAt(16L)
    val ApplicationInstanceId: GUID get() = memberAt(32L)
    var ProcessId: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var Type: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var ProcessExeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var IsService: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var IsPaused: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    var IsRecycled: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
}

class ApplicationSummary(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val ApplicationInstanceId: GUID get() = memberAt(0L)
    val PartitionId: GUID get() = memberAt(16L)
    val ApplicationId: GUID get() = memberAt(32L)
    var Type: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var ApplicationName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var NumTrackedComponents: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var NumComponentInstances: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
}

typealias AutoSvcs_Error_Constants = UInt

const val mtsErrCtxAborted: UInt = 0x8004e002u

const val mtsErrCtxAborting: UInt = 0x8004e003u

const val mtsErrCtxNoContext: UInt = 0x8004e004u

const val mtsErrCtxNotRegistered: UInt = 0x8004e005u

const val mtsErrCtxSynchTimeout: UInt = 0x8004e006u

const val mtsErrCtxOldReference: UInt = 0x8004e007u

const val mtsErrCtxRoleNotFound: UInt = 0x8004e00cu

const val mtsErrCtxNoSecurity: UInt = 0x8004e00du

const val mtsErrCtxWrongThread: UInt = 0x8004e00eu

const val mtsErrCtxTMNotAvailable: UInt = 0x8004e00fu

const val comQCErrApplicationNotQueued: UInt = 0x80110600u

const val comQCErrNoQueueableInterfaces: UInt = 0x80110601u

const val comQCErrQueuingServiceNotAvailable: UInt = 0x80110602u

const val comQCErrQueueTransactMismatch: UInt = 0x80110603u

const val comqcErrRecorderMarshalled: UInt = 0x80110604u

const val comqcErrOutParam: UInt = 0x80110605u

const val comqcErrRecorderNotTrusted: UInt = 0x80110606u

const val comqcErrPSLoad: UInt = 0x80110607u

const val comqcErrMarshaledObjSameTxn: UInt = 0x80110608u

const val comqcErrInvalidMessage: UInt = 0x80110650u

const val comqcErrMsmqSidUnavailable: UInt = 0x80110651u

const val comqcErrWrongMsgExtension: UInt = 0x80110652u

const val comqcErrMsmqServiceUnavailable: UInt = 0x80110653u

const val comqcErrMsgNotAuthenticated: UInt = 0x80110654u

const val comqcErrMsmqConnectorUsed: UInt = 0x80110655u

const val comqcErrBadMarshaledObject: UInt = 0x80110656u

val ByotServerEx: CValue<GUID> get() = guidOf(0xecabb0aau, 0x7f19u, 0x11d2u, 0x978e0000f8757e2auL)

class CLSIDDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    val m_clsid: GUID get() = memberAt(0L)
    var m_cReferences: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var m_cBound: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var m_cPooled: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var m_cInCall: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var m_dwRespTime: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var m_cCallsCompleted: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var m_cCallsFailed: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class CLSIDDATA2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val m_clsid: GUID get() = memberAt(0L)
    val m_appid: GUID get() = memberAt(16L)
    val m_partid: GUID get() = memberAt(32L)
    var m_pwszAppName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var m_pwszCtxName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var m_eAppType: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var m_cReferences: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var m_cBound: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var m_cPooled: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var m_cInCall: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var m_dwRespTime: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var m_cCallsCompleted: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var m_cCallsFailed: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
}

typealias COMAdminAccessChecksLevelOptions = Int

const val COMAdminAccessChecksApplicationLevel: Int = 0

const val COMAdminAccessChecksApplicationComponentLevel: Int = 1

typealias COMAdminActivationOptions = Int

const val COMAdminActivationInproc: Int = 0

const val COMAdminActivationLocal: Int = 1

typealias COMAdminApplicationExportOptions = Int

const val COMAdminExportNoUsers: Int = 0

const val COMAdminExportUsers: Int = 1

const val COMAdminExportApplicationProxy: Int = 2

const val COMAdminExportForceOverwriteOfFiles: Int = 4

const val COMAdminExportIn10Format: Int = 16

typealias COMAdminApplicationInstallOptions = Int

const val COMAdminInstallNoUsers: Int = 0

const val COMAdminInstallUsers: Int = 1

const val COMAdminInstallForceOverwriteOfFiles: Int = 2

typealias COMAdminAuthenticationCapabilitiesOptions = Int

const val COMAdminAuthenticationCapabilitiesNone: Int = 0

const val COMAdminAuthenticationCapabilitiesSecureReference: Int = 2

const val COMAdminAuthenticationCapabilitiesStaticCloaking: Int = 32

const val COMAdminAuthenticationCapabilitiesDynamicCloaking: Int = 64

typealias COMAdminAuthenticationLevelOptions = Int

const val COMAdminAuthenticationDefault: Int = 0

const val COMAdminAuthenticationNone: Int = 1

const val COMAdminAuthenticationConnect: Int = 2

const val COMAdminAuthenticationCall: Int = 3

const val COMAdminAuthenticationPacket: Int = 4

const val COMAdminAuthenticationIntegrity: Int = 5

const val COMAdminAuthenticationPrivacy: Int = 6

val COMAdminCatalog: CValue<GUID> get() = guidOf(0xf618c514u, 0xdfb8u, 0x11d1u, 0xa2cf00805fc79235uL)

val COMAdminCatalogCollection: CValue<GUID> get() = guidOf(0xf618c516u, 0xdfb8u, 0x11d1u, 0xa2cf00805fc79235uL)

val COMAdminCatalogObject: CValue<GUID> get() = guidOf(0xf618c515u, 0xdfb8u, 0x11d1u, 0xa2cf00805fc79235uL)

typealias COMAdminComponentFlags = Int

const val COMAdminCompFlagTypeInfoFound: Int = 1

const val COMAdminCompFlagCOMPlusPropertiesFound: Int = 2

const val COMAdminCompFlagProxyFound: Int = 4

const val COMAdminCompFlagInterfacesFound: Int = 8

const val COMAdminCompFlagAlreadyInstalled: Int = 16

const val COMAdminCompFlagNotInApplication: Int = 32

typealias COMAdminComponentType = Int

const val COMAdmin32BitComponent: Int = 1

const val COMAdmin64BitComponent: Int = 2

typealias COMAdminErrorCodes = Int

const val COMAdminErrObjectErrors: Int = -2146368511

const val COMAdminErrObjectInvalid: Int = -2146368510

const val COMAdminErrKeyMissing: Int = -2146368509

const val COMAdminErrAlreadyInstalled: Int = -2146368508

const val COMAdminErrAppFileWriteFail: Int = -2146368505

const val COMAdminErrAppFileReadFail: Int = -2146368504

const val COMAdminErrAppFileVersion: Int = -2146368503

const val COMAdminErrBadPath: Int = -2146368502

const val COMAdminErrApplicationExists: Int = -2146368501

const val COMAdminErrRoleExists: Int = -2146368500

const val COMAdminErrCantCopyFile: Int = -2146368499

const val COMAdminErrNoUser: Int = -2146368497

const val COMAdminErrInvalidUserids: Int = -2146368496

const val COMAdminErrNoRegistryCLSID: Int = -2146368495

const val COMAdminErrBadRegistryProgID: Int = -2146368494

const val COMAdminErrAuthenticationLevel: Int = -2146368493

const val COMAdminErrUserPasswdNotValid: Int = -2146368492

const val COMAdminErrCLSIDOrIIDMismatch: Int = -2146368488

const val COMAdminErrRemoteInterface: Int = -2146368487

const val COMAdminErrDllRegisterServer: Int = -2146368486

const val COMAdminErrNoServerShare: Int = -2146368485

const val COMAdminErrDllLoadFailed: Int = -2146368483

const val COMAdminErrBadRegistryLibID: Int = -2146368482

const val COMAdminErrAppDirNotFound: Int = -2146368481

const val COMAdminErrRegistrarFailed: Int = -2146368477

const val COMAdminErrCompFileDoesNotExist: Int = -2146368476

const val COMAdminErrCompFileLoadDLLFail: Int = -2146368475

const val COMAdminErrCompFileGetClassObj: Int = -2146368474

const val COMAdminErrCompFileClassNotAvail: Int = -2146368473

const val COMAdminErrCompFileBadTLB: Int = -2146368472

const val COMAdminErrCompFileNotInstallable: Int = -2146368471

const val COMAdminErrNotChangeable: Int = -2146368470

const val COMAdminErrNotDeletable: Int = -2146368469

const val COMAdminErrSession: Int = -2146368468

const val COMAdminErrCompMoveLocked: Int = -2146368467

const val COMAdminErrCompMoveBadDest: Int = -2146368466

const val COMAdminErrRegisterTLB: Int = -2146368464

const val COMAdminErrSystemApp: Int = -2146368461

const val COMAdminErrCompFileNoRegistrar: Int = -2146368460

const val COMAdminErrCoReqCompInstalled: Int = -2146368459

const val COMAdminErrServiceNotInstalled: Int = -2146368458

const val COMAdminErrPropertySaveFailed: Int = -2146368457

const val COMAdminErrObjectExists: Int = -2146368456

const val COMAdminErrComponentExists: Int = -2146368455

const val COMAdminErrRegFileCorrupt: Int = -2146368453

const val COMAdminErrPropertyOverflow: Int = -2146368452

const val COMAdminErrNotInRegistry: Int = -2146368450

const val COMAdminErrObjectNotPoolable: Int = -2146368449

const val COMAdminErrApplidMatchesClsid: Int = -2146368442

const val COMAdminErrRoleDoesNotExist: Int = -2146368441

const val COMAdminErrStartAppNeedsComponents: Int = -2146368440

const val COMAdminErrRequiresDifferentPlatform: Int = -2146368439

const val COMAdminErrQueuingServiceNotAvailable: Int = -2146367998

const val COMAdminErrObjectParentMissing: Int = -2146367480

const val COMAdminErrObjectDoesNotExist: Int = -2146367479

const val COMAdminErrCanNotExportAppProxy: Int = -2146368438

const val COMAdminErrCanNotStartApp: Int = -2146368437

const val COMAdminErrCanNotExportSystemApp: Int = -2146368436

const val COMAdminErrCanNotSubscribeToComponent: Int = -2146368435

const val COMAdminErrAppNotRunning: Int = -2146367478

const val COMAdminErrEventClassCannotBeSubscriber: Int = -2146368434

const val COMAdminErrLibAppProxyIncompatible: Int = -2146368433

const val COMAdminErrBasePartitionOnly: Int = -2146368432

const val COMAdminErrDuplicatePartitionName: Int = -2146368425

const val COMAdminErrPartitionInUse: Int = -2146368423

const val COMAdminErrImportedComponentsNotAllowed: Int = -2146368421

const val COMAdminErrRegdbNotInitialized: Int = -2146368398

const val COMAdminErrRegdbNotOpen: Int = -2146368397

const val COMAdminErrRegdbSystemErr: Int = -2146368396

const val COMAdminErrRegdbAlreadyRunning: Int = -2146368395

const val COMAdminErrMigVersionNotSupported: Int = -2146368384

const val COMAdminErrMigSchemaNotFound: Int = -2146368383

const val COMAdminErrCatBitnessMismatch: Int = -2146368382

const val COMAdminErrCatUnacceptableBitness: Int = -2146368381

const val COMAdminErrCatWrongAppBitnessBitness: Int = -2146368380

const val COMAdminErrCatPauseResumeNotSupported: Int = -2146368379

const val COMAdminErrCatServerFault: Int = -2146368378

const val COMAdminErrCantRecycleLibraryApps: Int = -2146367473

const val COMAdminErrCantRecycleServiceApps: Int = -2146367471

const val COMAdminErrProcessAlreadyRecycled: Int = -2146367470

const val COMAdminErrPausedProcessMayNotBeRecycled: Int = -2146367469

const val COMAdminErrInvalidPartition: Int = -2146367477

const val COMAdminErrPartitionMsiOnly: Int = -2146367463

const val COMAdminErrStartAppDisabled: Int = -2146368431

const val COMAdminErrCompMoveSource: Int = -2146367460

const val COMAdminErrCompMoveDest: Int = -2146367459

const val COMAdminErrCompMovePrivate: Int = -2146367458

const val COMAdminErrCannotCopyEventClass: Int = -2146367456

typealias COMAdminFileFlags = Int

const val COMAdminFileFlagLoadable: Int = 1

const val COMAdminFileFlagCOM: Int = 2

const val COMAdminFileFlagContainsPS: Int = 4

const val COMAdminFileFlagContainsComp: Int = 8

const val COMAdminFileFlagContainsTLB: Int = 16

const val COMAdminFileFlagSelfReg: Int = 32

const val COMAdminFileFlagSelfUnReg: Int = 64

const val COMAdminFileFlagUnloadableDLL: Int = 128

const val COMAdminFileFlagDoesNotExist: Int = 256

const val COMAdminFileFlagAlreadyInstalled: Int = 512

const val COMAdminFileFlagBadTLB: Int = 1024

const val COMAdminFileFlagGetClassObjFailed: Int = 2048

const val COMAdminFileFlagClassNotAvailable: Int = 4096

const val COMAdminFileFlagRegistrar: Int = 8192

const val COMAdminFileFlagNoRegistrar: Int = 16384

const val COMAdminFileFlagDLLRegsvrFailed: Int = 32768

const val COMAdminFileFlagRegTLBFailed: Int = 65536

const val COMAdminFileFlagRegistrarFailed: Int = 131072

const val COMAdminFileFlagError: Int = 262144

typealias COMAdminImpersonationLevelOptions = Int

const val COMAdminImpersonationAnonymous: Int = 1

const val COMAdminImpersonationIdentify: Int = 2

const val COMAdminImpersonationImpersonate: Int = 3

const val COMAdminImpersonationDelegate: Int = 4

typealias COMAdminInUse = Int

const val COMAdminNotInUse: Int = 0

const val COMAdminInUseByCatalog: Int = 1

const val COMAdminInUseByRegistryUnknown: Int = 2

const val COMAdminInUseByRegistryProxyStub: Int = 3

const val COMAdminInUseByRegistryTypeLib: Int = 4

const val COMAdminInUseByRegistryClsid: Int = 5

typealias COMAdminOS = Int

const val COMAdminOSNotInitialized: Int = 0

const val COMAdminOSWindows3_1: Int = 1

const val COMAdminOSWindows9x: Int = 2

const val COMAdminOSWindows2000: Int = 3

const val COMAdminOSWindows2000AdvancedServer: Int = 4

const val COMAdminOSWindows2000Unknown: Int = 5

const val COMAdminOSUnknown: Int = 6

const val COMAdminOSWindowsXPPersonal: Int = 11

const val COMAdminOSWindowsXPProfessional: Int = 12

const val COMAdminOSWindowsNETStandardServer: Int = 13

const val COMAdminOSWindowsNETEnterpriseServer: Int = 14

const val COMAdminOSWindowsNETDatacenterServer: Int = 15

const val COMAdminOSWindowsNETWebServer: Int = 16

const val COMAdminOSWindowsLonghornPersonal: Int = 17

const val COMAdminOSWindowsLonghornProfessional: Int = 18

const val COMAdminOSWindowsLonghornStandardServer: Int = 19

const val COMAdminOSWindowsLonghornEnterpriseServer: Int = 20

const val COMAdminOSWindowsLonghornDatacenterServer: Int = 21

const val COMAdminOSWindowsLonghornWebServer: Int = 22

const val COMAdminOSWindows7Personal: Int = 23

const val COMAdminOSWindows7Professional: Int = 24

const val COMAdminOSWindows7StandardServer: Int = 25

const val COMAdminOSWindows7EnterpriseServer: Int = 26

const val COMAdminOSWindows7DatacenterServer: Int = 27

const val COMAdminOSWindows7WebServer: Int = 28

const val COMAdminOSWindows8Personal: Int = 29

const val COMAdminOSWindows8Professional: Int = 30

const val COMAdminOSWindows8StandardServer: Int = 31

const val COMAdminOSWindows8EnterpriseServer: Int = 32

const val COMAdminOSWindows8DatacenterServer: Int = 33

const val COMAdminOSWindows8WebServer: Int = 34

const val COMAdminOSWindowsBluePersonal: Int = 35

const val COMAdminOSWindowsBlueProfessional: Int = 36

const val COMAdminOSWindowsBlueStandardServer: Int = 37

const val COMAdminOSWindowsBlueEnterpriseServer: Int = 38

const val COMAdminOSWindowsBlueDatacenterServer: Int = 39

const val COMAdminOSWindowsBlueWebServer: Int = 40

typealias COMAdminQCMessageAuthenticateOptions = Int

const val COMAdminQCMessageAuthenticateSecureApps: Int = 0

const val COMAdminQCMessageAuthenticateOff: Int = 1

const val COMAdminQCMessageAuthenticateOn: Int = 2

typealias COMAdminServiceOptions = Int

const val COMAdminServiceLoadBalanceRouter: Int = 1

typealias COMAdminServiceStatusOptions = Int

const val COMAdminServiceStopped: Int = 0

const val COMAdminServiceStartPending: Int = 1

const val COMAdminServiceStopPending: Int = 2

const val COMAdminServiceRunning: Int = 3

const val COMAdminServiceContinuePending: Int = 4

const val COMAdminServicePausePending: Int = 5

const val COMAdminServicePaused: Int = 6

const val COMAdminServiceUnknownState: Int = 7

typealias COMAdminSynchronizationOptions = Int

const val COMAdminSynchronizationIgnored: Int = 0

const val COMAdminSynchronizationNone: Int = 1

const val COMAdminSynchronizationSupported: Int = 2

const val COMAdminSynchronizationRequired: Int = 3

const val COMAdminSynchronizationRequiresNew: Int = 4

typealias COMAdminThreadingModels = Int

const val COMAdminThreadingModelApartment: Int = 0

const val COMAdminThreadingModelFree: Int = 1

const val COMAdminThreadingModelMain: Int = 2

const val COMAdminThreadingModelBoth: Int = 3

const val COMAdminThreadingModelNeutral: Int = 4

const val COMAdminThreadingModelNotSpecified: Int = 5

typealias COMAdminTransactionOptions = Int

const val COMAdminTransactionIgnored: Int = 0

const val COMAdminTransactionNone: Int = 1

const val COMAdminTransactionSupported: Int = 2

const val COMAdminTransactionRequired: Int = 3

const val COMAdminTransactionRequiresNew: Int = 4

typealias COMAdminTxIsolationLevelOptions = Int

const val COMAdminTxIsolationLevelAny: Int = 0

const val COMAdminTxIsolationLevelReadUnCommitted: Int = 1

const val COMAdminTxIsolationLevelReadCommitted: Int = 2

const val COMAdminTxIsolationLevelRepeatableRead: Int = 3

const val COMAdminTxIsolationLevelSerializable: Int = 4

val COMEvents: CValue<GUID> get() = guidOf(0xecabb0abu, 0x7f19u, 0x11d2u, 0x978e0000f8757e2auL)

typealias COMPLUS_APPTYPE = Int

const val APPTYPE_UNKNOWN: Int = -1

const val APPTYPE_SERVER: Int = 1

const val APPTYPE_LIBRARY: Int = 0

const val APPTYPE_SWC: Int = 2

class COMSVCSEVENTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwPid: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lTime: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var lMicroTime: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var perfCount: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    val guidApp: GUID get() = memberAt(32L)
    var sMachineName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

val CRMClerk: CValue<GUID> get() = guidOf(0xecabb0bdu, 0x7f19u, 0x11d2u, 0x978e0000f8757e2auL)

typealias CRMFLAGS = Int

const val CRMFLAG_FORGETTARGET: Int = 1

const val CRMFLAG_WRITTENDURINGPREPARE: Int = 2

const val CRMFLAG_WRITTENDURINGCOMMIT: Int = 4

const val CRMFLAG_WRITTENDURINGABORT: Int = 8

const val CRMFLAG_WRITTENDURINGRECOVERY: Int = 16

const val CRMFLAG_WRITTENDURINGREPLAY: Int = 32

const val CRMFLAG_REPLAYINPROGRESS: Int = 64

typealias CRMREGFLAGS = Int

const val CRMREGFLAG_PREPAREPHASE: Int = 1

const val CRMREGFLAG_COMMITPHASE: Int = 2

const val CRMREGFLAG_ABORTPHASE: Int = 4

const val CRMREGFLAG_ALLPHASES: Int = 7

const val CRMREGFLAG_FAILIFINDOUBTSREMAIN: Int = 16

val CRMRecoveryClerk: CValue<GUID> get() = guidOf(0xecabb0beu, 0x7f19u, 0x11d2u, 0x978e0000f8757e2auL)

typealias CSC_Binding = Int

const val CSC_NoBinding: Int = 0

const val CSC_BindToPoolThread: Int = 1

typealias CSC_COMTIIntrinsicsConfig = Int

const val CSC_NoCOMTIIntrinsics: Int = 0

const val CSC_InheritCOMTIIntrinsics: Int = 1

typealias CSC_IISIntrinsicsConfig = Int

const val CSC_NoIISIntrinsics: Int = 0

const val CSC_InheritIISIntrinsics: Int = 1

typealias CSC_InheritanceConfig = Int

const val CSC_Inherit: Int = 0

const val CSC_Ignore: Int = 1

typealias CSC_PartitionConfig = Int

const val CSC_NoPartition: Int = 0

const val CSC_InheritPartition: Int = 1

const val CSC_NewPartition: Int = 2

typealias CSC_SxsConfig = Int

const val CSC_NoSxs: Int = 0

const val CSC_InheritSxs: Int = 1

const val CSC_NewSxs: Int = 2

typealias CSC_SynchronizationConfig = Int

const val CSC_NoSynchronization: Int = 0

const val CSC_IfContainerIsSynchronized: Int = 1

const val CSC_NewSynchronizationIfNecessary: Int = 2

const val CSC_NewSynchronization: Int = 3

typealias CSC_ThreadPool = Int

const val CSC_ThreadPoolNone: Int = 0

const val CSC_ThreadPoolInherit: Int = 1

const val CSC_STAThreadPool: Int = 2

const val CSC_MTAThreadPool: Int = 3

typealias CSC_TrackerConfig = Int

const val CSC_DontUseTracker: Int = 0

const val CSC_UseTracker: Int = 1

typealias CSC_TransactionConfig = Int

const val CSC_NoTransaction: Int = 0

const val CSC_IfContainerIsTransactional: Int = 1

const val CSC_CreateTransactionIfNecessary: Int = 2

const val CSC_NewTransaction: Int = 3

val CServiceConfig: CValue<GUID> get() = guidOf(0xecabb0c8u, 0x7f19u, 0x11d2u, 0x978e0000f8757e2auL)

val ClrAssemblyLocator: CValue<GUID> get() = guidOf(0x458aa3b5u, 0x265au, 0x4b75u, 0xbc059bea4630cf18uL)

val CoMTSLocator: CValue<GUID> get() = guidOf(0xecabb0acu, 0x7f19u, 0x11d2u, 0x978e0000f8757e2auL)

val ComServiceEvents: CValue<GUID> get() = guidOf(0xecabb0c3u, 0x7f19u, 0x11d2u, 0x978e0000f8757e2auL)

val ComSystemAppEventData: CValue<GUID> get() = guidOf(0xecabb0c6u, 0x7f19u, 0x11d2u, 0x978e0000f8757e2auL)

class ComponentHangMonitorInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var IsMonitored: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var TerminateOnHang: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var AvgCallThresholdInMs: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class ComponentStatistics(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    var NumInstances: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NumBoundReferences: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NumPooledObjects: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var NumObjectsInCall: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var AvgResponseTimeInMs: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var NumCallsCompletedRecent: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var NumCallsFailedRecent: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var NumCallsCompletedTotal: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var NumCallsFailedTotal: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Reserved1: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var Reserved2: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var Reserved3: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var Reserved4: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class ComponentSummary(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val ApplicationInstanceId: GUID get() = memberAt(0L)
    val PartitionId: GUID get() = memberAt(16L)
    val ApplicationId: GUID get() = memberAt(32L)
    val Clsid: GUID get() = memberAt(48L)
    var ClassName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var ApplicationName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

private fun abiContextInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiContextInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiContextInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiContextInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiContextInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ContextInfo(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun IsInTransaction(pbIsInTx: CPointer<*>?): Int = checkHresult(abiContextInfo_7(ptr, pbIsInTx))
    fun IsInTransaction(pbIsInTx: CValuesRef<*>?): Int = memScoped { IsInTransaction(pbIsInTx?.getPointer(this)) }
    fun GetTransaction(ppTx: CPointer<*>?): Int = checkHresult(abiContextInfo_8(ptr, ppTx))
    fun GetTransaction(ppTx: CValuesRef<*>?): Int = memScoped { GetTransaction(ppTx?.getPointer(this)) }
    fun GetTransactionId(pbstrTxId: CPointer<*>?): Int = checkHresult(abiContextInfo_9(ptr, pbstrTxId))
    fun GetTransactionId(pbstrTxId: CValuesRef<*>?): Int = memScoped { GetTransactionId(pbstrTxId?.getPointer(this)) }
    fun GetActivityId(pbstrActivityId: CPointer<*>?): Int = checkHresult(abiContextInfo_10(ptr, pbstrActivityId))
    fun GetActivityId(pbstrActivityId: CValuesRef<*>?): Int = memScoped { GetActivityId(pbstrActivityId?.getPointer(this)) }
    fun GetContextId(pbstrCtxId: CPointer<*>?): Int = checkHresult(abiContextInfo_11(ptr, pbstrCtxId))
    fun GetContextId(pbstrCtxId: CValuesRef<*>?): Int = memScoped { GetContextId(pbstrCtxId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19a5a02cu, 0xac8u, 0x11d2u, 0xb28600c04f8ef934uL)
    }
}

interface ContextInfoImpl : windows.win32.system.com.IDispatchImpl {
    fun IsInTransaction(pbIsInTx: COpaquePointer?): Int
    fun GetTransaction(ppTx: COpaquePointer?): Int
    fun GetTransactionId(pbstrTxId: COpaquePointer?): Int
    fun GetActivityId(pbstrActivityId: COpaquePointer?): Int
    fun GetContextId(pbstrCtxId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19a5a02cu, 0xac8u, 0x11d2u, 0xb28600c04f8ef934uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x19a5a02cu, 0xac8u, 0x11d2u, 0xb28600c04f8ef934uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ContextInfoImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ContextInfoImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ContextInfoImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ContextInfoImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ContextInfoImpl).IsInTransaction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ContextInfoImpl).GetTransaction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ContextInfoImpl).GetTransactionId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ContextInfoImpl).GetActivityId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ContextInfoImpl).GetContextId(a0) } },
            ))
        }
    }
}

private fun abiContextInfo2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiContextInfo2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiContextInfo2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ContextInfo2(ptr: COpaquePointer) : ContextInfo(ptr) {
    fun GetPartitionId(__MIDL__ContextInfo20000: CPointer<*>?): Int = checkHresult(abiContextInfo2_12(ptr, __MIDL__ContextInfo20000))
    fun GetPartitionId(__MIDL__ContextInfo20000: CValuesRef<*>?): Int = memScoped { GetPartitionId(__MIDL__ContextInfo20000?.getPointer(this)) }
    fun GetApplicationId(__MIDL__ContextInfo20001: CPointer<*>?): Int = checkHresult(abiContextInfo2_13(ptr, __MIDL__ContextInfo20001))
    fun GetApplicationId(__MIDL__ContextInfo20001: CValuesRef<*>?): Int = memScoped { GetApplicationId(__MIDL__ContextInfo20001?.getPointer(this)) }
    fun GetApplicationInstanceId(__MIDL__ContextInfo20002: CPointer<*>?): Int = checkHresult(abiContextInfo2_14(ptr, __MIDL__ContextInfo20002))
    fun GetApplicationInstanceId(__MIDL__ContextInfo20002: CValuesRef<*>?): Int = memScoped { GetApplicationInstanceId(__MIDL__ContextInfo20002?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc99d6e75u, 0x2375u, 0x11d4u, 0x833100c04f605588uL)
    }
}

interface ContextInfo2Impl : ContextInfoImpl {
    fun GetPartitionId(__MIDL__ContextInfo20000: COpaquePointer?): Int
    fun GetApplicationId(__MIDL__ContextInfo20001: COpaquePointer?): Int
    fun GetApplicationInstanceId(__MIDL__ContextInfo20002: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc99d6e75u, 0x2375u, 0x11d4u, 0x833100c04f605588uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc99d6e75u, 0x2375u, 0x11d4u, 0x833100c04f605588uL), guidOf(0x19a5a02cu, 0xac8u, 0x11d2u, 0xb28600c04f8ef934uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ContextInfo2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ContextInfo2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ContextInfo2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ContextInfo2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ContextInfo2Impl).IsInTransaction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ContextInfo2Impl).GetTransaction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ContextInfo2Impl).GetTransactionId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ContextInfo2Impl).GetActivityId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ContextInfo2Impl).GetContextId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ContextInfo2Impl).GetPartitionId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ContextInfo2Impl).GetApplicationId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ContextInfo2Impl).GetApplicationInstanceId(a0) } },
            ))
        }
    }
}

class CrmLogRecordRead(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwCrmFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwSequenceNumber: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val blobUserData: windows.win32.system.com.BLOB get() = memberAt(8L)
}

typealias CrmTransactionState = Int

const val TxState_Active: Int = 0

const val TxState_Committed: Int = 1

const val TxState_Aborted: Int = 2

const val TxState_Indoubt: Int = 3

typealias DUMPTYPE = Int

const val DUMPTYPE_FULL: Int = 0

const val DUMPTYPE_MINI: Int = 1

const val DUMPTYPE_NONE: Int = 2

val DispenserManager: CValue<GUID> get() = guidOf(0xecabb0c0u, 0x7f19u, 0x11d2u, 0x978e0000f8757e2auL)

val Dummy30040732: CValue<GUID> get() = guidOf(0xecabb0a9u, 0x7f19u, 0x11d2u, 0x978e0000f8757e2auL)

val EventServer: CValue<GUID> get() = guidOf(0xecabafbcu, 0x7f19u, 0x11d2u, 0x978e0000f8757e2auL)

typealias GetAppTrackerDataFlags = Int

const val GATD_INCLUDE_PROCESS_EXE_NAME: Int = 1

const val GATD_INCLUDE_LIBRARY_APPS: Int = 2

const val GATD_INCLUDE_SWC: Int = 4

const val GATD_INCLUDE_CLASS_NAME: Int = 8

const val GATD_INCLUDE_APPLICATION_NAME: Int = 16

val GetSecurityCallContextAppObject: CValue<GUID> get() = guidOf(0xecabb0a8u, 0x7f19u, 0x11d2u, 0x978e0000f8757e2auL)

class HANG_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var fAppHangMonitorEnabled: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var fTerminateOnHang: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var DumpType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var dwHangTimeout: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwDumpCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwInfoMsgCount: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

private fun abiIAppDomainHelper_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIAppDomainHelper_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

open class IAppDomainHelper(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Initialize(pUnkAD: CPointer<*>?, __MIDL__IAppDomainHelper0000: Long, pPool: CPointer<*>?): Int = checkHresult(abiIAppDomainHelper_7(ptr, pUnkAD, __MIDL__IAppDomainHelper0000, pPool))
    fun Initialize(pUnkAD: CValuesRef<*>?, __MIDL__IAppDomainHelper0000: Long, pPool: CValuesRef<*>?): Int = memScoped { Initialize(pUnkAD?.getPointer(this), __MIDL__IAppDomainHelper0000, pPool?.getPointer(this)) }
    fun DoCallback(pUnkAD: CPointer<*>?, __MIDL__IAppDomainHelper0001: Long, pPool: CPointer<*>?): Int = checkHresult(abiIAppDomainHelper_8(ptr, pUnkAD, __MIDL__IAppDomainHelper0001, pPool))
    fun DoCallback(pUnkAD: CValuesRef<*>?, __MIDL__IAppDomainHelper0001: Long, pPool: CValuesRef<*>?): Int = memScoped { DoCallback(pUnkAD?.getPointer(this), __MIDL__IAppDomainHelper0001, pPool?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc7b67079u, 0x8255u, 0x42c6u, 0x9ec06994a3548780uL)
    }
}

interface IAppDomainHelperImpl : windows.win32.system.com.IDispatchImpl {
    fun Initialize(pUnkAD: COpaquePointer?, __MIDL__IAppDomainHelper0000: Long, pPool: COpaquePointer?): Int
    fun DoCallback(pUnkAD: COpaquePointer?, __MIDL__IAppDomainHelper0001: Long, pPool: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc7b67079u, 0x8255u, 0x42c6u, 0x9ec06994a3548780uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc7b67079u, 0x8255u, 0x42c6u, 0x9ec06994a3548780uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppDomainHelperImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAppDomainHelperImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAppDomainHelperImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAppDomainHelperImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long, a2: COpaquePointer? -> implemented(self) { (it as IAppDomainHelperImpl).Initialize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long, a2: COpaquePointer? -> implemented(self) { (it as IAppDomainHelperImpl).DoCallback(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAssemblyLocator_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IAssemblyLocator(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetModules(applicationDir: CPointer<*>?, applicationName: CPointer<*>?, assemblyName: CPointer<*>?, pModules: CPointer<*>?): Int = checkHresult(abiIAssemblyLocator_7(ptr, applicationDir, applicationName, assemblyName, pModules))
    fun GetModules(applicationDir: CValuesRef<*>?, applicationName: CValuesRef<*>?, assemblyName: CValuesRef<*>?, pModules: CValuesRef<*>?): Int = memScoped { GetModules(applicationDir?.getPointer(this), applicationName?.getPointer(this), assemblyName?.getPointer(this), pModules?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x391ffbb9u, 0xa8eeu, 0x432au, 0xabc8baa238dab90fuL)
    }
}

interface IAssemblyLocatorImpl : windows.win32.system.com.IDispatchImpl {
    fun GetModules(applicationDir: COpaquePointer?, applicationName: COpaquePointer?, assemblyName: COpaquePointer?, pModules: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x391ffbb9u, 0xa8eeu, 0x432au, 0xabc8baa238dab90fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x391ffbb9u, 0xa8eeu, 0x432au, 0xabc8baa238dab90fuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAssemblyLocatorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAssemblyLocatorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAssemblyLocatorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAssemblyLocatorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IAssemblyLocatorImpl).GetModules(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIAsyncErrorNotify_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IAsyncErrorNotify(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnError(hr: Int): Int = checkHresult(abiIAsyncErrorNotify_3(ptr, hr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe6777fbu, 0xa674u, 0x4177u, 0x8f326d707e113484uL)
    }
}

interface IAsyncErrorNotifyImpl {
    fun OnError(hr: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe6777fbu, 0xa674u, 0x4177u, 0x8f326d707e113484uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfe6777fbu, 0xa674u, 0x4177u, 0x8f326d707e113484uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAsyncErrorNotifyImpl).OnError(a0) } },
            ))
        }
    }
}

private fun abiICOMAdminCatalog_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICOMAdminCatalog_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICOMAdminCatalog_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICOMAdminCatalog_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICOMAdminCatalog_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICOMAdminCatalog_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICOMAdminCatalog_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiICOMAdminCatalog_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICOMAdminCatalog_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiICOMAdminCatalog_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4), address(a5))

private fun abiICOMAdminCatalog_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICOMAdminCatalog_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICOMAdminCatalog_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICOMAdminCatalog_20(self: COpaquePointer?): Int = method(self, 20).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICOMAdminCatalog_21(self: COpaquePointer?): Int = method(self, 21).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICOMAdminCatalog_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICOMAdminCatalog_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiICOMAdminCatalog_24(self: COpaquePointer?): Int = method(self, 24).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICOMAdminCatalog_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICOMAdminCatalog_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICOMAdminCatalog_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiICOMAdminCatalog_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICOMAdminCatalog_29(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICOMAdminCatalog_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICOMAdminCatalog_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiICOMAdminCatalog_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class ICOMAdminCatalog(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetCollection(bstrCollName: CPointer<*>?, ppCatalogCollection: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog_7(ptr, bstrCollName, ppCatalogCollection))
    fun GetCollection(bstrCollName: CValuesRef<*>?, ppCatalogCollection: CValuesRef<*>?): Int = memScoped { GetCollection(bstrCollName?.getPointer(this), ppCatalogCollection?.getPointer(this)) }
    fun Connect(bstrCatalogServerName: CPointer<*>?, ppCatalogCollection: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog_8(ptr, bstrCatalogServerName, ppCatalogCollection))
    fun Connect(bstrCatalogServerName: CValuesRef<*>?, ppCatalogCollection: CValuesRef<*>?): Int = memScoped { Connect(bstrCatalogServerName?.getPointer(this), ppCatalogCollection?.getPointer(this)) }
    fun get_MajorVersion(plMajorVersion: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog_9(ptr, plMajorVersion))
    fun get_MajorVersion(plMajorVersion: CValuesRef<*>?): Int = memScoped { get_MajorVersion(plMajorVersion?.getPointer(this)) }
    fun get_MinorVersion(plMinorVersion: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog_10(ptr, plMinorVersion))
    fun get_MinorVersion(plMinorVersion: CValuesRef<*>?): Int = memScoped { get_MinorVersion(plMinorVersion?.getPointer(this)) }
    fun GetCollectionByQuery(bstrCollName: CPointer<*>?, ppsaVarQuery: CPointer<*>?, ppCatalogCollection: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog_11(ptr, bstrCollName, ppsaVarQuery, ppCatalogCollection))
    fun GetCollectionByQuery(bstrCollName: CValuesRef<*>?, ppsaVarQuery: CValuesRef<*>?, ppCatalogCollection: CValuesRef<*>?): Int = memScoped { GetCollectionByQuery(bstrCollName?.getPointer(this), ppsaVarQuery?.getPointer(this), ppCatalogCollection?.getPointer(this)) }
    fun ImportComponent(bstrApplIDOrName: CPointer<*>?, bstrCLSIDOrProgID: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog_12(ptr, bstrApplIDOrName, bstrCLSIDOrProgID))
    fun ImportComponent(bstrApplIDOrName: CValuesRef<*>?, bstrCLSIDOrProgID: CValuesRef<*>?): Int = memScoped { ImportComponent(bstrApplIDOrName?.getPointer(this), bstrCLSIDOrProgID?.getPointer(this)) }
    fun InstallComponent(bstrApplIDOrName: CPointer<*>?, bstrDLL: CPointer<*>?, bstrTLB: CPointer<*>?, bstrPSDLL: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog_13(ptr, bstrApplIDOrName, bstrDLL, bstrTLB, bstrPSDLL))
    fun InstallComponent(bstrApplIDOrName: CValuesRef<*>?, bstrDLL: CValuesRef<*>?, bstrTLB: CValuesRef<*>?, bstrPSDLL: CValuesRef<*>?): Int = memScoped { InstallComponent(bstrApplIDOrName?.getPointer(this), bstrDLL?.getPointer(this), bstrTLB?.getPointer(this), bstrPSDLL?.getPointer(this)) }
    fun ShutdownApplication(bstrApplIDOrName: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog_14(ptr, bstrApplIDOrName))
    fun ShutdownApplication(bstrApplIDOrName: CValuesRef<*>?): Int = memScoped { ShutdownApplication(bstrApplIDOrName?.getPointer(this)) }
    fun ExportApplication(bstrApplIDOrName: CPointer<*>?, bstrApplicationFile: CPointer<*>?, lOptions: Int): Int = checkHresult(abiICOMAdminCatalog_15(ptr, bstrApplIDOrName, bstrApplicationFile, lOptions))
    fun ExportApplication(bstrApplIDOrName: CValuesRef<*>?, bstrApplicationFile: CValuesRef<*>?, lOptions: Int): Int = memScoped { ExportApplication(bstrApplIDOrName?.getPointer(this), bstrApplicationFile?.getPointer(this), lOptions) }
    fun InstallApplication(bstrApplicationFile: CPointer<*>?, bstrDestinationDirectory: CPointer<*>?, lOptions: Int, bstrUserId: CPointer<*>?, bstrPassword: CPointer<*>?, bstrRSN: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog_16(ptr, bstrApplicationFile, bstrDestinationDirectory, lOptions, bstrUserId, bstrPassword, bstrRSN))
    fun InstallApplication(bstrApplicationFile: CValuesRef<*>?, bstrDestinationDirectory: CValuesRef<*>?, lOptions: Int, bstrUserId: CValuesRef<*>?, bstrPassword: CValuesRef<*>?, bstrRSN: CValuesRef<*>?): Int = memScoped { InstallApplication(bstrApplicationFile?.getPointer(this), bstrDestinationDirectory?.getPointer(this), lOptions, bstrUserId?.getPointer(this), bstrPassword?.getPointer(this), bstrRSN?.getPointer(this)) }
    fun StopRouter(): Int = checkHresult(abiICOMAdminCatalog_17(ptr))
    fun RefreshRouter(): Int = checkHresult(abiICOMAdminCatalog_18(ptr))
    fun StartRouter(): Int = checkHresult(abiICOMAdminCatalog_19(ptr))
    fun Reserved1(): Int = checkHresult(abiICOMAdminCatalog_20(ptr))
    fun Reserved2(): Int = checkHresult(abiICOMAdminCatalog_21(ptr))
    fun InstallMultipleComponents(bstrApplIDOrName: CPointer<*>?, ppsaVarFileNames: CPointer<*>?, ppsaVarCLSIDs: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog_22(ptr, bstrApplIDOrName, ppsaVarFileNames, ppsaVarCLSIDs))
    fun InstallMultipleComponents(bstrApplIDOrName: CValuesRef<*>?, ppsaVarFileNames: CValuesRef<*>?, ppsaVarCLSIDs: CValuesRef<*>?): Int = memScoped { InstallMultipleComponents(bstrApplIDOrName?.getPointer(this), ppsaVarFileNames?.getPointer(this), ppsaVarCLSIDs?.getPointer(this)) }
    fun GetMultipleComponentsInfo(bstrApplIdOrName: CPointer<*>?, ppsaVarFileNames: CPointer<*>?, ppsaVarCLSIDs: CPointer<*>?, ppsaVarClassNames: CPointer<*>?, ppsaVarFileFlags: CPointer<*>?, ppsaVarComponentFlags: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog_23(ptr, bstrApplIdOrName, ppsaVarFileNames, ppsaVarCLSIDs, ppsaVarClassNames, ppsaVarFileFlags, ppsaVarComponentFlags))
    fun GetMultipleComponentsInfo(bstrApplIdOrName: CValuesRef<*>?, ppsaVarFileNames: CValuesRef<*>?, ppsaVarCLSIDs: CValuesRef<*>?, ppsaVarClassNames: CValuesRef<*>?, ppsaVarFileFlags: CValuesRef<*>?, ppsaVarComponentFlags: CValuesRef<*>?): Int = memScoped { GetMultipleComponentsInfo(bstrApplIdOrName?.getPointer(this), ppsaVarFileNames?.getPointer(this), ppsaVarCLSIDs?.getPointer(this), ppsaVarClassNames?.getPointer(this), ppsaVarFileFlags?.getPointer(this), ppsaVarComponentFlags?.getPointer(this)) }
    fun RefreshComponents(): Int = checkHresult(abiICOMAdminCatalog_24(ptr))
    fun BackupREGDB(bstrBackupFilePath: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog_25(ptr, bstrBackupFilePath))
    fun BackupREGDB(bstrBackupFilePath: CValuesRef<*>?): Int = memScoped { BackupREGDB(bstrBackupFilePath?.getPointer(this)) }
    fun RestoreREGDB(bstrBackupFilePath: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog_26(ptr, bstrBackupFilePath))
    fun RestoreREGDB(bstrBackupFilePath: CValuesRef<*>?): Int = memScoped { RestoreREGDB(bstrBackupFilePath?.getPointer(this)) }
    fun QueryApplicationFile(bstrApplicationFile: CPointer<*>?, pbstrApplicationName: CPointer<*>?, pbstrApplicationDescription: CPointer<*>?, pbHasUsers: CPointer<*>?, pbIsProxy: CPointer<*>?, ppsaVarFileNames: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog_27(ptr, bstrApplicationFile, pbstrApplicationName, pbstrApplicationDescription, pbHasUsers, pbIsProxy, ppsaVarFileNames))
    fun QueryApplicationFile(bstrApplicationFile: CValuesRef<*>?, pbstrApplicationName: CValuesRef<*>?, pbstrApplicationDescription: CValuesRef<*>?, pbHasUsers: CValuesRef<*>?, pbIsProxy: CValuesRef<*>?, ppsaVarFileNames: CValuesRef<*>?): Int = memScoped { QueryApplicationFile(bstrApplicationFile?.getPointer(this), pbstrApplicationName?.getPointer(this), pbstrApplicationDescription?.getPointer(this), pbHasUsers?.getPointer(this), pbIsProxy?.getPointer(this), ppsaVarFileNames?.getPointer(this)) }
    fun StartApplication(bstrApplIdOrName: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog_28(ptr, bstrApplIdOrName))
    fun StartApplication(bstrApplIdOrName: CValuesRef<*>?): Int = memScoped { StartApplication(bstrApplIdOrName?.getPointer(this)) }
    fun ServiceCheck(lService: Int, plStatus: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog_29(ptr, lService, plStatus))
    fun ServiceCheck(lService: Int, plStatus: CValuesRef<*>?): Int = memScoped { ServiceCheck(lService, plStatus?.getPointer(this)) }
    fun InstallMultipleEventClasses(bstrApplIdOrName: CPointer<*>?, ppsaVarFileNames: CPointer<*>?, ppsaVarCLSIDS: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog_30(ptr, bstrApplIdOrName, ppsaVarFileNames, ppsaVarCLSIDS))
    fun InstallMultipleEventClasses(bstrApplIdOrName: CValuesRef<*>?, ppsaVarFileNames: CValuesRef<*>?, ppsaVarCLSIDS: CValuesRef<*>?): Int = memScoped { InstallMultipleEventClasses(bstrApplIdOrName?.getPointer(this), ppsaVarFileNames?.getPointer(this), ppsaVarCLSIDS?.getPointer(this)) }
    fun InstallEventClass(bstrApplIdOrName: CPointer<*>?, bstrDLL: CPointer<*>?, bstrTLB: CPointer<*>?, bstrPSDLL: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog_31(ptr, bstrApplIdOrName, bstrDLL, bstrTLB, bstrPSDLL))
    fun InstallEventClass(bstrApplIdOrName: CValuesRef<*>?, bstrDLL: CValuesRef<*>?, bstrTLB: CValuesRef<*>?, bstrPSDLL: CValuesRef<*>?): Int = memScoped { InstallEventClass(bstrApplIdOrName?.getPointer(this), bstrDLL?.getPointer(this), bstrTLB?.getPointer(this), bstrPSDLL?.getPointer(this)) }
    fun GetEventClassesForIID(bstrIID: CPointer<*>?, ppsaVarCLSIDs: CPointer<*>?, ppsaVarProgIDs: CPointer<*>?, ppsaVarDescriptions: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog_32(ptr, bstrIID, ppsaVarCLSIDs, ppsaVarProgIDs, ppsaVarDescriptions))
    fun GetEventClassesForIID(bstrIID: CValuesRef<*>?, ppsaVarCLSIDs: CValuesRef<*>?, ppsaVarProgIDs: CValuesRef<*>?, ppsaVarDescriptions: CValuesRef<*>?): Int = memScoped { GetEventClassesForIID(bstrIID?.getPointer(this), ppsaVarCLSIDs?.getPointer(this), ppsaVarProgIDs?.getPointer(this), ppsaVarDescriptions?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd662187u, 0xdfc2u, 0x11d1u, 0xa2cf00805fc79235uL)
    }
}

interface ICOMAdminCatalogImpl : windows.win32.system.com.IDispatchImpl {
    fun GetCollection(bstrCollName: COpaquePointer?, ppCatalogCollection: COpaquePointer?): Int
    fun Connect(bstrCatalogServerName: COpaquePointer?, ppCatalogCollection: COpaquePointer?): Int
    fun get_MajorVersion(plMajorVersion: COpaquePointer?): Int
    fun get_MinorVersion(plMinorVersion: COpaquePointer?): Int
    fun GetCollectionByQuery(bstrCollName: COpaquePointer?, ppsaVarQuery: COpaquePointer?, ppCatalogCollection: COpaquePointer?): Int
    fun ImportComponent(bstrApplIDOrName: COpaquePointer?, bstrCLSIDOrProgID: COpaquePointer?): Int
    fun InstallComponent(bstrApplIDOrName: COpaquePointer?, bstrDLL: COpaquePointer?, bstrTLB: COpaquePointer?, bstrPSDLL: COpaquePointer?): Int
    fun ShutdownApplication(bstrApplIDOrName: COpaquePointer?): Int
    fun ExportApplication(bstrApplIDOrName: COpaquePointer?, bstrApplicationFile: COpaquePointer?, lOptions: Int): Int
    fun InstallApplication(bstrApplicationFile: COpaquePointer?, bstrDestinationDirectory: COpaquePointer?, lOptions: Int, bstrUserId: COpaquePointer?, bstrPassword: COpaquePointer?, bstrRSN: COpaquePointer?): Int
    fun StopRouter(): Int
    fun RefreshRouter(): Int
    fun StartRouter(): Int
    fun Reserved1(): Int
    fun Reserved2(): Int
    fun InstallMultipleComponents(bstrApplIDOrName: COpaquePointer?, ppsaVarFileNames: COpaquePointer?, ppsaVarCLSIDs: COpaquePointer?): Int
    fun GetMultipleComponentsInfo(bstrApplIdOrName: COpaquePointer?, ppsaVarFileNames: COpaquePointer?, ppsaVarCLSIDs: COpaquePointer?, ppsaVarClassNames: COpaquePointer?, ppsaVarFileFlags: COpaquePointer?, ppsaVarComponentFlags: COpaquePointer?): Int
    fun RefreshComponents(): Int
    fun BackupREGDB(bstrBackupFilePath: COpaquePointer?): Int
    fun RestoreREGDB(bstrBackupFilePath: COpaquePointer?): Int
    fun QueryApplicationFile(bstrApplicationFile: COpaquePointer?, pbstrApplicationName: COpaquePointer?, pbstrApplicationDescription: COpaquePointer?, pbHasUsers: COpaquePointer?, pbIsProxy: COpaquePointer?, ppsaVarFileNames: COpaquePointer?): Int
    fun StartApplication(bstrApplIdOrName: COpaquePointer?): Int
    fun ServiceCheck(lService: Int, plStatus: COpaquePointer?): Int
    fun InstallMultipleEventClasses(bstrApplIdOrName: COpaquePointer?, ppsaVarFileNames: COpaquePointer?, ppsaVarCLSIDS: COpaquePointer?): Int
    fun InstallEventClass(bstrApplIdOrName: COpaquePointer?, bstrDLL: COpaquePointer?, bstrTLB: COpaquePointer?, bstrPSDLL: COpaquePointer?): Int
    fun GetEventClassesForIID(bstrIID: COpaquePointer?, ppsaVarCLSIDs: COpaquePointer?, ppsaVarProgIDs: COpaquePointer?, ppsaVarDescriptions: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd662187u, 0xdfc2u, 0x11d1u, 0xa2cf00805fc79235uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdd662187u, 0xdfc2u, 0x11d1u, 0xa2cf00805fc79235uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).GetCollection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).Connect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).get_MajorVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).get_MinorVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).GetCollectionByQuery(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).ImportComponent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).InstallComponent(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).ShutdownApplication(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ICOMAdminCatalogImpl).ExportApplication(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).InstallApplication(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).StopRouter() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).RefreshRouter() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).StartRouter() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).Reserved1() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).Reserved2() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).InstallMultipleComponents(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).GetMultipleComponentsInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).RefreshComponents() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).BackupREGDB(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).RestoreREGDB(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).QueryApplicationFile(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).StartApplication(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).ServiceCheck(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).InstallMultipleEventClasses(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).InstallEventClass(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalogImpl).GetEventClassesForIID(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiICOMAdminCatalog2_33(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICOMAdminCatalog2_34(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICOMAdminCatalog2_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICOMAdminCatalog2_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICOMAdminCatalog2_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICOMAdminCatalog2_38(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 38).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiICOMAdminCatalog2_39(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICOMAdminCatalog2_40(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiICOMAdminCatalog2_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICOMAdminCatalog2_42(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: Short): Int = method(self, 42).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), a7.toInt())

private fun abiICOMAdminCatalog2_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICOMAdminCatalog2_44(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICOMAdminCatalog2_45(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICOMAdminCatalog2_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICOMAdminCatalog2_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICOMAdminCatalog2_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICOMAdminCatalog2_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICOMAdminCatalog2_50(self: COpaquePointer?): Int = method(self, 50).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICOMAdminCatalog2_51(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICOMAdminCatalog2_52(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICOMAdminCatalog2_53(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICOMAdminCatalog2_54(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiICOMAdminCatalog2_55(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICOMAdminCatalog2_56(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICOMAdminCatalog2_57(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICOMAdminCatalog2_58(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICOMAdminCatalog2_59(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICOMAdminCatalog2_60(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 60).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiICOMAdminCatalog2_61(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4), address(a5))

private fun abiICOMAdminCatalog2_62(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICOMAdminCatalog2_63(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 63).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ICOMAdminCatalog2(ptr: COpaquePointer) : ICOMAdminCatalog(ptr) {
    fun GetCollectionByQuery2(bstrCollectionName: CPointer<*>?, pVarQueryStrings: CPointer<*>?, ppCatalogCollection: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog2_33(ptr, bstrCollectionName, pVarQueryStrings, ppCatalogCollection))
    fun GetCollectionByQuery2(bstrCollectionName: CValuesRef<*>?, pVarQueryStrings: CValuesRef<*>?, ppCatalogCollection: CValuesRef<*>?): Int = memScoped { GetCollectionByQuery2(bstrCollectionName?.getPointer(this), pVarQueryStrings?.getPointer(this), ppCatalogCollection?.getPointer(this)) }
    fun GetApplicationInstanceIDFromProcessID(lProcessID: Int, pbstrApplicationInstanceID: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog2_34(ptr, lProcessID, pbstrApplicationInstanceID))
    fun GetApplicationInstanceIDFromProcessID(lProcessID: Int, pbstrApplicationInstanceID: CValuesRef<*>?): Int = memScoped { GetApplicationInstanceIDFromProcessID(lProcessID, pbstrApplicationInstanceID?.getPointer(this)) }
    fun ShutdownApplicationInstances(pVarApplicationInstanceID: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog2_35(ptr, pVarApplicationInstanceID))
    fun ShutdownApplicationInstances(pVarApplicationInstanceID: CValuesRef<*>?): Int = memScoped { ShutdownApplicationInstances(pVarApplicationInstanceID?.getPointer(this)) }
    fun PauseApplicationInstances(pVarApplicationInstanceID: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog2_36(ptr, pVarApplicationInstanceID))
    fun PauseApplicationInstances(pVarApplicationInstanceID: CValuesRef<*>?): Int = memScoped { PauseApplicationInstances(pVarApplicationInstanceID?.getPointer(this)) }
    fun ResumeApplicationInstances(pVarApplicationInstanceID: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog2_37(ptr, pVarApplicationInstanceID))
    fun ResumeApplicationInstances(pVarApplicationInstanceID: CValuesRef<*>?): Int = memScoped { ResumeApplicationInstances(pVarApplicationInstanceID?.getPointer(this)) }
    fun RecycleApplicationInstances(pVarApplicationInstanceID: CPointer<*>?, lReasonCode: Int): Int = checkHresult(abiICOMAdminCatalog2_38(ptr, pVarApplicationInstanceID, lReasonCode))
    fun RecycleApplicationInstances(pVarApplicationInstanceID: CValuesRef<*>?, lReasonCode: Int): Int = memScoped { RecycleApplicationInstances(pVarApplicationInstanceID?.getPointer(this), lReasonCode) }
    fun AreApplicationInstancesPaused(pVarApplicationInstanceID: CPointer<*>?, pVarBoolPaused: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog2_39(ptr, pVarApplicationInstanceID, pVarBoolPaused))
    fun AreApplicationInstancesPaused(pVarApplicationInstanceID: CValuesRef<*>?, pVarBoolPaused: CValuesRef<*>?): Int = memScoped { AreApplicationInstancesPaused(pVarApplicationInstanceID?.getPointer(this), pVarBoolPaused?.getPointer(this)) }
    fun DumpApplicationInstance(bstrApplicationInstanceID: CPointer<*>?, bstrDirectory: CPointer<*>?, lMaxImages: Int, pbstrDumpFile: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog2_40(ptr, bstrApplicationInstanceID, bstrDirectory, lMaxImages, pbstrDumpFile))
    fun DumpApplicationInstance(bstrApplicationInstanceID: CValuesRef<*>?, bstrDirectory: CValuesRef<*>?, lMaxImages: Int, pbstrDumpFile: CValuesRef<*>?): Int = memScoped { DumpApplicationInstance(bstrApplicationInstanceID?.getPointer(this), bstrDirectory?.getPointer(this), lMaxImages, pbstrDumpFile?.getPointer(this)) }
    fun get_IsApplicationInstanceDumpSupported(pVarBoolDumpSupported: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog2_41(ptr, pVarBoolDumpSupported))
    fun get_IsApplicationInstanceDumpSupported(pVarBoolDumpSupported: CValuesRef<*>?): Int = memScoped { get_IsApplicationInstanceDumpSupported(pVarBoolDumpSupported?.getPointer(this)) }
    fun CreateServiceForApplication(bstrApplicationIDOrName: CPointer<*>?, bstrServiceName: CPointer<*>?, bstrStartType: CPointer<*>?, bstrErrorControl: CPointer<*>?, bstrDependencies: CPointer<*>?, bstrRunAs: CPointer<*>?, bstrPassword: CPointer<*>?, bDesktopOk: Short): Int = checkHresult(abiICOMAdminCatalog2_42(ptr, bstrApplicationIDOrName, bstrServiceName, bstrStartType, bstrErrorControl, bstrDependencies, bstrRunAs, bstrPassword, bDesktopOk))
    fun CreateServiceForApplication(bstrApplicationIDOrName: CValuesRef<*>?, bstrServiceName: CValuesRef<*>?, bstrStartType: CValuesRef<*>?, bstrErrorControl: CValuesRef<*>?, bstrDependencies: CValuesRef<*>?, bstrRunAs: CValuesRef<*>?, bstrPassword: CValuesRef<*>?, bDesktopOk: Short): Int = memScoped { CreateServiceForApplication(bstrApplicationIDOrName?.getPointer(this), bstrServiceName?.getPointer(this), bstrStartType?.getPointer(this), bstrErrorControl?.getPointer(this), bstrDependencies?.getPointer(this), bstrRunAs?.getPointer(this), bstrPassword?.getPointer(this), bDesktopOk) }
    fun DeleteServiceForApplication(bstrApplicationIDOrName: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog2_43(ptr, bstrApplicationIDOrName))
    fun DeleteServiceForApplication(bstrApplicationIDOrName: CValuesRef<*>?): Int = memScoped { DeleteServiceForApplication(bstrApplicationIDOrName?.getPointer(this)) }
    fun GetPartitionID(bstrApplicationIDOrName: CPointer<*>?, pbstrPartitionID: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog2_44(ptr, bstrApplicationIDOrName, pbstrPartitionID))
    fun GetPartitionID(bstrApplicationIDOrName: CValuesRef<*>?, pbstrPartitionID: CValuesRef<*>?): Int = memScoped { GetPartitionID(bstrApplicationIDOrName?.getPointer(this), pbstrPartitionID?.getPointer(this)) }
    fun GetPartitionName(bstrApplicationIDOrName: CPointer<*>?, pbstrPartitionName: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog2_45(ptr, bstrApplicationIDOrName, pbstrPartitionName))
    fun GetPartitionName(bstrApplicationIDOrName: CValuesRef<*>?, pbstrPartitionName: CValuesRef<*>?): Int = memScoped { GetPartitionName(bstrApplicationIDOrName?.getPointer(this), pbstrPartitionName?.getPointer(this)) }
    fun put_CurrentPartition(bstrPartitionIDOrName: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog2_46(ptr, bstrPartitionIDOrName))
    fun put_CurrentPartition(bstrPartitionIDOrName: CValuesRef<*>?): Int = memScoped { put_CurrentPartition(bstrPartitionIDOrName?.getPointer(this)) }
    fun get_CurrentPartitionID(pbstrPartitionID: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog2_47(ptr, pbstrPartitionID))
    fun get_CurrentPartitionID(pbstrPartitionID: CValuesRef<*>?): Int = memScoped { get_CurrentPartitionID(pbstrPartitionID?.getPointer(this)) }
    fun get_CurrentPartitionName(pbstrPartitionName: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog2_48(ptr, pbstrPartitionName))
    fun get_CurrentPartitionName(pbstrPartitionName: CValuesRef<*>?): Int = memScoped { get_CurrentPartitionName(pbstrPartitionName?.getPointer(this)) }
    fun get_GlobalPartitionID(pbstrGlobalPartitionID: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog2_49(ptr, pbstrGlobalPartitionID))
    fun get_GlobalPartitionID(pbstrGlobalPartitionID: CValuesRef<*>?): Int = memScoped { get_GlobalPartitionID(pbstrGlobalPartitionID?.getPointer(this)) }
    fun FlushPartitionCache(): Int = checkHresult(abiICOMAdminCatalog2_50(ptr))
    fun CopyApplications(bstrSourcePartitionIDOrName: CPointer<*>?, pVarApplicationID: CPointer<*>?, bstrDestinationPartitionIDOrName: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog2_51(ptr, bstrSourcePartitionIDOrName, pVarApplicationID, bstrDestinationPartitionIDOrName))
    fun CopyApplications(bstrSourcePartitionIDOrName: CValuesRef<*>?, pVarApplicationID: CValuesRef<*>?, bstrDestinationPartitionIDOrName: CValuesRef<*>?): Int = memScoped { CopyApplications(bstrSourcePartitionIDOrName?.getPointer(this), pVarApplicationID?.getPointer(this), bstrDestinationPartitionIDOrName?.getPointer(this)) }
    fun CopyComponents(bstrSourceApplicationIDOrName: CPointer<*>?, pVarCLSIDOrProgID: CPointer<*>?, bstrDestinationApplicationIDOrName: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog2_52(ptr, bstrSourceApplicationIDOrName, pVarCLSIDOrProgID, bstrDestinationApplicationIDOrName))
    fun CopyComponents(bstrSourceApplicationIDOrName: CValuesRef<*>?, pVarCLSIDOrProgID: CValuesRef<*>?, bstrDestinationApplicationIDOrName: CValuesRef<*>?): Int = memScoped { CopyComponents(bstrSourceApplicationIDOrName?.getPointer(this), pVarCLSIDOrProgID?.getPointer(this), bstrDestinationApplicationIDOrName?.getPointer(this)) }
    fun MoveComponents(bstrSourceApplicationIDOrName: CPointer<*>?, pVarCLSIDOrProgID: CPointer<*>?, bstrDestinationApplicationIDOrName: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog2_53(ptr, bstrSourceApplicationIDOrName, pVarCLSIDOrProgID, bstrDestinationApplicationIDOrName))
    fun MoveComponents(bstrSourceApplicationIDOrName: CValuesRef<*>?, pVarCLSIDOrProgID: CValuesRef<*>?, bstrDestinationApplicationIDOrName: CValuesRef<*>?): Int = memScoped { MoveComponents(bstrSourceApplicationIDOrName?.getPointer(this), pVarCLSIDOrProgID?.getPointer(this), bstrDestinationApplicationIDOrName?.getPointer(this)) }
    fun AliasComponent(bstrSrcApplicationIDOrName: CPointer<*>?, bstrCLSIDOrProgID: CPointer<*>?, bstrDestApplicationIDOrName: CPointer<*>?, bstrNewProgId: CPointer<*>?, bstrNewClsid: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog2_54(ptr, bstrSrcApplicationIDOrName, bstrCLSIDOrProgID, bstrDestApplicationIDOrName, bstrNewProgId, bstrNewClsid))
    fun AliasComponent(bstrSrcApplicationIDOrName: CValuesRef<*>?, bstrCLSIDOrProgID: CValuesRef<*>?, bstrDestApplicationIDOrName: CValuesRef<*>?, bstrNewProgId: CValuesRef<*>?, bstrNewClsid: CValuesRef<*>?): Int = memScoped { AliasComponent(bstrSrcApplicationIDOrName?.getPointer(this), bstrCLSIDOrProgID?.getPointer(this), bstrDestApplicationIDOrName?.getPointer(this), bstrNewProgId?.getPointer(this), bstrNewClsid?.getPointer(this)) }
    fun IsSafeToDelete(bstrDllName: CPointer<*>?, pCOMAdminInUse: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog2_55(ptr, bstrDllName, pCOMAdminInUse))
    fun IsSafeToDelete(bstrDllName: CValuesRef<*>?, pCOMAdminInUse: CValuesRef<*>?): Int = memScoped { IsSafeToDelete(bstrDllName?.getPointer(this), pCOMAdminInUse?.getPointer(this)) }
    fun ImportUnconfiguredComponents(bstrApplicationIDOrName: CPointer<*>?, pVarCLSIDOrProgID: CPointer<*>?, pVarComponentType: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog2_56(ptr, bstrApplicationIDOrName, pVarCLSIDOrProgID, pVarComponentType))
    fun ImportUnconfiguredComponents(bstrApplicationIDOrName: CValuesRef<*>?, pVarCLSIDOrProgID: CValuesRef<*>?, pVarComponentType: CValuesRef<*>?): Int = memScoped { ImportUnconfiguredComponents(bstrApplicationIDOrName?.getPointer(this), pVarCLSIDOrProgID?.getPointer(this), pVarComponentType?.getPointer(this)) }
    fun PromoteUnconfiguredComponents(bstrApplicationIDOrName: CPointer<*>?, pVarCLSIDOrProgID: CPointer<*>?, pVarComponentType: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog2_57(ptr, bstrApplicationIDOrName, pVarCLSIDOrProgID, pVarComponentType))
    fun PromoteUnconfiguredComponents(bstrApplicationIDOrName: CValuesRef<*>?, pVarCLSIDOrProgID: CValuesRef<*>?, pVarComponentType: CValuesRef<*>?): Int = memScoped { PromoteUnconfiguredComponents(bstrApplicationIDOrName?.getPointer(this), pVarCLSIDOrProgID?.getPointer(this), pVarComponentType?.getPointer(this)) }
    fun ImportComponents(bstrApplicationIDOrName: CPointer<*>?, pVarCLSIDOrProgID: CPointer<*>?, pVarComponentType: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog2_58(ptr, bstrApplicationIDOrName, pVarCLSIDOrProgID, pVarComponentType))
    fun ImportComponents(bstrApplicationIDOrName: CValuesRef<*>?, pVarCLSIDOrProgID: CValuesRef<*>?, pVarComponentType: CValuesRef<*>?): Int = memScoped { ImportComponents(bstrApplicationIDOrName?.getPointer(this), pVarCLSIDOrProgID?.getPointer(this), pVarComponentType?.getPointer(this)) }
    fun get_Is64BitCatalogServer(pbIs64Bit: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog2_59(ptr, pbIs64Bit))
    fun get_Is64BitCatalogServer(pbIs64Bit: CValuesRef<*>?): Int = memScoped { get_Is64BitCatalogServer(pbIs64Bit?.getPointer(this)) }
    fun ExportPartition(bstrPartitionIDOrName: CPointer<*>?, bstrPartitionFileName: CPointer<*>?, lOptions: Int): Int = checkHresult(abiICOMAdminCatalog2_60(ptr, bstrPartitionIDOrName, bstrPartitionFileName, lOptions))
    fun ExportPartition(bstrPartitionIDOrName: CValuesRef<*>?, bstrPartitionFileName: CValuesRef<*>?, lOptions: Int): Int = memScoped { ExportPartition(bstrPartitionIDOrName?.getPointer(this), bstrPartitionFileName?.getPointer(this), lOptions) }
    fun InstallPartition(bstrFileName: CPointer<*>?, bstrDestDirectory: CPointer<*>?, lOptions: Int, bstrUserID: CPointer<*>?, bstrPassword: CPointer<*>?, bstrRSN: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog2_61(ptr, bstrFileName, bstrDestDirectory, lOptions, bstrUserID, bstrPassword, bstrRSN))
    fun InstallPartition(bstrFileName: CValuesRef<*>?, bstrDestDirectory: CValuesRef<*>?, lOptions: Int, bstrUserID: CValuesRef<*>?, bstrPassword: CValuesRef<*>?, bstrRSN: CValuesRef<*>?): Int = memScoped { InstallPartition(bstrFileName?.getPointer(this), bstrDestDirectory?.getPointer(this), lOptions, bstrUserID?.getPointer(this), bstrPassword?.getPointer(this), bstrRSN?.getPointer(this)) }
    fun QueryApplicationFile2(bstrApplicationFile: CPointer<*>?, ppFilesForImport: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog2_62(ptr, bstrApplicationFile, ppFilesForImport))
    fun QueryApplicationFile2(bstrApplicationFile: CValuesRef<*>?, ppFilesForImport: CValuesRef<*>?): Int = memScoped { QueryApplicationFile2(bstrApplicationFile?.getPointer(this), ppFilesForImport?.getPointer(this)) }
    fun GetComponentVersionCount(bstrCLSIDOrProgID: CPointer<*>?, plVersionCount: CPointer<*>?): Int = checkHresult(abiICOMAdminCatalog2_63(ptr, bstrCLSIDOrProgID, plVersionCount))
    fun GetComponentVersionCount(bstrCLSIDOrProgID: CValuesRef<*>?, plVersionCount: CValuesRef<*>?): Int = memScoped { GetComponentVersionCount(bstrCLSIDOrProgID?.getPointer(this), plVersionCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x790c6e0bu, 0x9194u, 0x4cc9u, 0x9426a48a63185696uL)
    }
}

interface ICOMAdminCatalog2Impl : ICOMAdminCatalogImpl {
    fun GetCollectionByQuery2(bstrCollectionName: COpaquePointer?, pVarQueryStrings: COpaquePointer?, ppCatalogCollection: COpaquePointer?): Int
    fun GetApplicationInstanceIDFromProcessID(lProcessID: Int, pbstrApplicationInstanceID: COpaquePointer?): Int
    fun ShutdownApplicationInstances(pVarApplicationInstanceID: COpaquePointer?): Int
    fun PauseApplicationInstances(pVarApplicationInstanceID: COpaquePointer?): Int
    fun ResumeApplicationInstances(pVarApplicationInstanceID: COpaquePointer?): Int
    fun RecycleApplicationInstances(pVarApplicationInstanceID: COpaquePointer?, lReasonCode: Int): Int
    fun AreApplicationInstancesPaused(pVarApplicationInstanceID: COpaquePointer?, pVarBoolPaused: COpaquePointer?): Int
    fun DumpApplicationInstance(bstrApplicationInstanceID: COpaquePointer?, bstrDirectory: COpaquePointer?, lMaxImages: Int, pbstrDumpFile: COpaquePointer?): Int
    fun get_IsApplicationInstanceDumpSupported(pVarBoolDumpSupported: COpaquePointer?): Int
    fun CreateServiceForApplication(bstrApplicationIDOrName: COpaquePointer?, bstrServiceName: COpaquePointer?, bstrStartType: COpaquePointer?, bstrErrorControl: COpaquePointer?, bstrDependencies: COpaquePointer?, bstrRunAs: COpaquePointer?, bstrPassword: COpaquePointer?, bDesktopOk: Short): Int
    fun DeleteServiceForApplication(bstrApplicationIDOrName: COpaquePointer?): Int
    fun GetPartitionID(bstrApplicationIDOrName: COpaquePointer?, pbstrPartitionID: COpaquePointer?): Int
    fun GetPartitionName(bstrApplicationIDOrName: COpaquePointer?, pbstrPartitionName: COpaquePointer?): Int
    fun put_CurrentPartition(bstrPartitionIDOrName: COpaquePointer?): Int
    fun get_CurrentPartitionID(pbstrPartitionID: COpaquePointer?): Int
    fun get_CurrentPartitionName(pbstrPartitionName: COpaquePointer?): Int
    fun get_GlobalPartitionID(pbstrGlobalPartitionID: COpaquePointer?): Int
    fun FlushPartitionCache(): Int
    fun CopyApplications(bstrSourcePartitionIDOrName: COpaquePointer?, pVarApplicationID: COpaquePointer?, bstrDestinationPartitionIDOrName: COpaquePointer?): Int
    fun CopyComponents(bstrSourceApplicationIDOrName: COpaquePointer?, pVarCLSIDOrProgID: COpaquePointer?, bstrDestinationApplicationIDOrName: COpaquePointer?): Int
    fun MoveComponents(bstrSourceApplicationIDOrName: COpaquePointer?, pVarCLSIDOrProgID: COpaquePointer?, bstrDestinationApplicationIDOrName: COpaquePointer?): Int
    fun AliasComponent(bstrSrcApplicationIDOrName: COpaquePointer?, bstrCLSIDOrProgID: COpaquePointer?, bstrDestApplicationIDOrName: COpaquePointer?, bstrNewProgId: COpaquePointer?, bstrNewClsid: COpaquePointer?): Int
    fun IsSafeToDelete(bstrDllName: COpaquePointer?, pCOMAdminInUse: COpaquePointer?): Int
    fun ImportUnconfiguredComponents(bstrApplicationIDOrName: COpaquePointer?, pVarCLSIDOrProgID: COpaquePointer?, pVarComponentType: COpaquePointer?): Int
    fun PromoteUnconfiguredComponents(bstrApplicationIDOrName: COpaquePointer?, pVarCLSIDOrProgID: COpaquePointer?, pVarComponentType: COpaquePointer?): Int
    fun ImportComponents(bstrApplicationIDOrName: COpaquePointer?, pVarCLSIDOrProgID: COpaquePointer?, pVarComponentType: COpaquePointer?): Int
    fun get_Is64BitCatalogServer(pbIs64Bit: COpaquePointer?): Int
    fun ExportPartition(bstrPartitionIDOrName: COpaquePointer?, bstrPartitionFileName: COpaquePointer?, lOptions: Int): Int
    fun InstallPartition(bstrFileName: COpaquePointer?, bstrDestDirectory: COpaquePointer?, lOptions: Int, bstrUserID: COpaquePointer?, bstrPassword: COpaquePointer?, bstrRSN: COpaquePointer?): Int
    fun QueryApplicationFile2(bstrApplicationFile: COpaquePointer?, ppFilesForImport: COpaquePointer?): Int
    fun GetComponentVersionCount(bstrCLSIDOrProgID: COpaquePointer?, plVersionCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x790c6e0bu, 0x9194u, 0x4cc9u, 0x9426a48a63185696uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x790c6e0bu, 0x9194u, 0x4cc9u, 0x9426a48a63185696uL), guidOf(0xdd662187u, 0xdfc2u, 0x11d1u, 0xa2cf00805fc79235uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).GetCollection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).Connect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).get_MajorVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).get_MinorVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).GetCollectionByQuery(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).ImportComponent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).InstallComponent(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).ShutdownApplication(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ICOMAdminCatalog2Impl).ExportApplication(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).InstallApplication(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).StopRouter() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).RefreshRouter() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).StartRouter() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).Reserved1() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).Reserved2() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).InstallMultipleComponents(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).GetMultipleComponentsInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).RefreshComponents() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).BackupREGDB(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).RestoreREGDB(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).QueryApplicationFile(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).StartApplication(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).ServiceCheck(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).InstallMultipleEventClasses(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).InstallEventClass(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).GetEventClassesForIID(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).GetCollectionByQuery2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).GetApplicationInstanceIDFromProcessID(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).ShutdownApplicationInstances(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).PauseApplicationInstances(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).ResumeApplicationInstances(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICOMAdminCatalog2Impl).RecycleApplicationInstances(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).AreApplicationInstancesPaused(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).DumpApplicationInstance(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).get_IsApplicationInstanceDumpSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: Short -> implemented(self) { (it as ICOMAdminCatalog2Impl).CreateServiceForApplication(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).DeleteServiceForApplication(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).GetPartitionID(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).GetPartitionName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).put_CurrentPartition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).get_CurrentPartitionID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).get_CurrentPartitionName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).get_GlobalPartitionID(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).FlushPartitionCache() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).CopyApplications(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).CopyComponents(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).MoveComponents(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).AliasComponent(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).IsSafeToDelete(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).ImportUnconfiguredComponents(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).PromoteUnconfiguredComponents(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).ImportComponents(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).get_Is64BitCatalogServer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ICOMAdminCatalog2Impl).ExportPartition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).InstallPartition(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).QueryApplicationFile2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICOMAdminCatalog2Impl).GetComponentVersionCount(a0, a1) } },
            ))
        }
    }
}

private fun abiICOMLBArguments_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICOMLBArguments_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICOMLBArguments_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICOMLBArguments_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ICOMLBArguments(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCLSID(pCLSID: CPointer<*>?): Int = checkHresult(abiICOMLBArguments_3(ptr, pCLSID))
    fun GetCLSID(pCLSID: CValuesRef<*>?): Int = memScoped { GetCLSID(pCLSID?.getPointer(this)) }
    fun SetCLSID(pCLSID: CPointer<*>?): Int = checkHresult(abiICOMLBArguments_4(ptr, pCLSID))
    fun SetCLSID(pCLSID: CValuesRef<*>?): Int = memScoped { SetCLSID(pCLSID?.getPointer(this)) }
    fun GetMachineName(cchSvr: UInt, szServerName: CPointer<*>?): Int = checkHresult(abiICOMLBArguments_5(ptr, cchSvr, szServerName))
    fun GetMachineName(cchSvr: UInt, szServerName: CValuesRef<*>?): Int = memScoped { GetMachineName(cchSvr, szServerName?.getPointer(this)) }
    fun SetMachineName(cchSvr: UInt, szServerName: CPointer<*>?): Int = checkHresult(abiICOMLBArguments_6(ptr, cchSvr, szServerName))
    fun SetMachineName(cchSvr: UInt, szServerName: CValuesRef<*>?): Int = memScoped { SetMachineName(cchSvr, szServerName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a0f150fu, 0x8ee5u, 0x4b94u, 0xb40eaef2f9e42ed2uL)
    }
}

interface ICOMLBArgumentsImpl {
    fun GetCLSID(pCLSID: COpaquePointer?): Int
    fun SetCLSID(pCLSID: COpaquePointer?): Int
    fun GetMachineName(cchSvr: UInt, szServerName: COpaquePointer?): Int
    fun SetMachineName(cchSvr: UInt, szServerName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a0f150fu, 0x8ee5u, 0x4b94u, 0xb40eaef2f9e42ed2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3a0f150fu, 0x8ee5u, 0x4b94u, 0xb40eaef2f9e42ed2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICOMLBArgumentsImpl).GetCLSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICOMLBArgumentsImpl).SetCLSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICOMLBArgumentsImpl).GetMachineName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICOMLBArgumentsImpl).SetMachineName(a0, a1) } },
            ))
        }
    }
}

private fun abiICatalogCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICatalogCollection_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICatalogCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICatalogCollection_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICatalogCollection_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICatalogCollection_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICatalogCollection_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICatalogCollection_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiICatalogCollection_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICatalogCollection_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICatalogCollection_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICatalogCollection_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICatalogCollection_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICatalogCollection_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICatalogCollection_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICatalogCollection_22(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class ICatalogCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(ppEnumVariant: CPointer<*>?): Int = checkHresult(abiICatalogCollection_7(ptr, ppEnumVariant))
    fun get__NewEnum(ppEnumVariant: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppEnumVariant?.getPointer(this)) }
    fun get_Item(lIndex: Int, ppCatalogObject: CPointer<*>?): Int = checkHresult(abiICatalogCollection_8(ptr, lIndex, ppCatalogObject))
    fun get_Item(lIndex: Int, ppCatalogObject: CValuesRef<*>?): Int = memScoped { get_Item(lIndex, ppCatalogObject?.getPointer(this)) }
    fun get_Count(plObjectCount: CPointer<*>?): Int = checkHresult(abiICatalogCollection_9(ptr, plObjectCount))
    fun get_Count(plObjectCount: CValuesRef<*>?): Int = memScoped { get_Count(plObjectCount?.getPointer(this)) }
    fun Remove(lIndex: Int): Int = checkHresult(abiICatalogCollection_10(ptr, lIndex))
    fun Add(ppCatalogObject: CPointer<*>?): Int = checkHresult(abiICatalogCollection_11(ptr, ppCatalogObject))
    fun Add(ppCatalogObject: CValuesRef<*>?): Int = memScoped { Add(ppCatalogObject?.getPointer(this)) }
    fun Populate(): Int = checkHresult(abiICatalogCollection_12(ptr))
    fun SaveChanges(pcChanges: CPointer<*>?): Int = checkHresult(abiICatalogCollection_13(ptr, pcChanges))
    fun SaveChanges(pcChanges: CValuesRef<*>?): Int = memScoped { SaveChanges(pcChanges?.getPointer(this)) }
    fun GetCollection(bstrCollName: CPointer<*>?, varObjectKey: CValue<windows.win32.system.variant.VARIANT>, ppCatalogCollection: CPointer<*>?): Int = checkHresult(abiICatalogCollection_14(ptr, bstrCollName, varObjectKey, ppCatalogCollection))
    fun GetCollection(bstrCollName: CValuesRef<*>?, varObjectKey: CValue<windows.win32.system.variant.VARIANT>, ppCatalogCollection: CValuesRef<*>?): Int = memScoped { GetCollection(bstrCollName?.getPointer(this), varObjectKey, ppCatalogCollection?.getPointer(this)) }
    fun get_Name(pVarNamel: CPointer<*>?): Int = checkHresult(abiICatalogCollection_15(ptr, pVarNamel))
    fun get_Name(pVarNamel: CValuesRef<*>?): Int = memScoped { get_Name(pVarNamel?.getPointer(this)) }
    fun get_AddEnabled(pVarBool: CPointer<*>?): Int = checkHresult(abiICatalogCollection_16(ptr, pVarBool))
    fun get_AddEnabled(pVarBool: CValuesRef<*>?): Int = memScoped { get_AddEnabled(pVarBool?.getPointer(this)) }
    fun get_RemoveEnabled(pVarBool: CPointer<*>?): Int = checkHresult(abiICatalogCollection_17(ptr, pVarBool))
    fun get_RemoveEnabled(pVarBool: CValuesRef<*>?): Int = memScoped { get_RemoveEnabled(pVarBool?.getPointer(this)) }
    fun GetUtilInterface(ppIDispatch: CPointer<*>?): Int = checkHresult(abiICatalogCollection_18(ptr, ppIDispatch))
    fun GetUtilInterface(ppIDispatch: CValuesRef<*>?): Int = memScoped { GetUtilInterface(ppIDispatch?.getPointer(this)) }
    fun get_DataStoreMajorVersion(plMajorVersion: CPointer<*>?): Int = checkHresult(abiICatalogCollection_19(ptr, plMajorVersion))
    fun get_DataStoreMajorVersion(plMajorVersion: CValuesRef<*>?): Int = memScoped { get_DataStoreMajorVersion(plMajorVersion?.getPointer(this)) }
    fun get_DataStoreMinorVersion(plMinorVersionl: CPointer<*>?): Int = checkHresult(abiICatalogCollection_20(ptr, plMinorVersionl))
    fun get_DataStoreMinorVersion(plMinorVersionl: CValuesRef<*>?): Int = memScoped { get_DataStoreMinorVersion(plMinorVersionl?.getPointer(this)) }
    fun PopulateByKey(psaKeys: CPointer<*>?): Int = checkHresult(abiICatalogCollection_21(ptr, psaKeys))
    fun PopulateByKey(psaKeys: CValuesRef<*>?): Int = memScoped { PopulateByKey(psaKeys?.getPointer(this)) }
    fun PopulateByQuery(bstrQueryString: CPointer<*>?, lQueryType: Int): Int = checkHresult(abiICatalogCollection_22(ptr, bstrQueryString, lQueryType))
    fun PopulateByQuery(bstrQueryString: CValuesRef<*>?, lQueryType: Int): Int = memScoped { PopulateByQuery(bstrQueryString?.getPointer(this), lQueryType) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6eb22872u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL)
    }
}

interface ICatalogCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(ppEnumVariant: COpaquePointer?): Int
    fun get_Item(lIndex: Int, ppCatalogObject: COpaquePointer?): Int
    fun get_Count(plObjectCount: COpaquePointer?): Int
    fun Remove(lIndex: Int): Int
    fun Add(ppCatalogObject: COpaquePointer?): Int
    fun Populate(): Int
    fun SaveChanges(pcChanges: COpaquePointer?): Int
    fun get_Name(pVarNamel: COpaquePointer?): Int
    fun get_AddEnabled(pVarBool: COpaquePointer?): Int
    fun get_RemoveEnabled(pVarBool: COpaquePointer?): Int
    fun GetUtilInterface(ppIDispatch: COpaquePointer?): Int
    fun get_DataStoreMajorVersion(plMajorVersion: COpaquePointer?): Int
    fun get_DataStoreMinorVersion(plMinorVersionl: COpaquePointer?): Int
    fun PopulateByKey(psaKeys: COpaquePointer?): Int
    fun PopulateByQuery(bstrQueryString: COpaquePointer?, lQueryType: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6eb22872u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6eb22872u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICatalogCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICatalogCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICatalogCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICatalogCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICatalogCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICatalogCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICatalogCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICatalogCollectionImpl).Remove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICatalogCollectionImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICatalogCollectionImpl).Populate() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICatalogCollectionImpl).SaveChanges(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICatalogCollectionImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICatalogCollectionImpl).get_AddEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICatalogCollectionImpl).get_RemoveEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICatalogCollectionImpl).GetUtilInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICatalogCollectionImpl).get_DataStoreMajorVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICatalogCollectionImpl).get_DataStoreMinorVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICatalogCollectionImpl).PopulateByKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICatalogCollectionImpl).PopulateByQuery(a0, a1) } },
            ))
        }
    }
}

private fun abiICatalogObject_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICatalogObject_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiICatalogObject_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICatalogObject_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICatalogObject_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICatalogObject_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICatalogObject_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ICatalogObject(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Value(bstrPropName: CPointer<*>?, pvarRetVal: CPointer<*>?): Int = checkHresult(abiICatalogObject_7(ptr, bstrPropName, pvarRetVal))
    fun get_Value(bstrPropName: CValuesRef<*>?, pvarRetVal: CValuesRef<*>?): Int = memScoped { get_Value(bstrPropName?.getPointer(this), pvarRetVal?.getPointer(this)) }
    fun put_Value(bstrPropName: CPointer<*>?, `val`: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiICatalogObject_8(ptr, bstrPropName, `val`))
    fun put_Value(bstrPropName: CValuesRef<*>?, `val`: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { put_Value(bstrPropName?.getPointer(this), `val`) }
    fun get_Key(pvarRetVal: CPointer<*>?): Int = checkHresult(abiICatalogObject_9(ptr, pvarRetVal))
    fun get_Key(pvarRetVal: CValuesRef<*>?): Int = memScoped { get_Key(pvarRetVal?.getPointer(this)) }
    fun get_Name(pvarRetVal: CPointer<*>?): Int = checkHresult(abiICatalogObject_10(ptr, pvarRetVal))
    fun get_Name(pvarRetVal: CValuesRef<*>?): Int = memScoped { get_Name(pvarRetVal?.getPointer(this)) }
    fun IsPropertyReadOnly(bstrPropName: CPointer<*>?, pbRetVal: CPointer<*>?): Int = checkHresult(abiICatalogObject_11(ptr, bstrPropName, pbRetVal))
    fun IsPropertyReadOnly(bstrPropName: CValuesRef<*>?, pbRetVal: CValuesRef<*>?): Int = memScoped { IsPropertyReadOnly(bstrPropName?.getPointer(this), pbRetVal?.getPointer(this)) }
    fun get_Valid(pbRetVal: CPointer<*>?): Int = checkHresult(abiICatalogObject_12(ptr, pbRetVal))
    fun get_Valid(pbRetVal: CValuesRef<*>?): Int = memScoped { get_Valid(pbRetVal?.getPointer(this)) }
    fun IsPropertyWriteOnly(bstrPropName: CPointer<*>?, pbRetVal: CPointer<*>?): Int = checkHresult(abiICatalogObject_13(ptr, bstrPropName, pbRetVal))
    fun IsPropertyWriteOnly(bstrPropName: CValuesRef<*>?, pbRetVal: CValuesRef<*>?): Int = memScoped { IsPropertyWriteOnly(bstrPropName?.getPointer(this), pbRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6eb22871u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL)
    }
}

interface ICatalogObjectImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Value(bstrPropName: COpaquePointer?, pvarRetVal: COpaquePointer?): Int
    fun get_Key(pvarRetVal: COpaquePointer?): Int
    fun get_Name(pvarRetVal: COpaquePointer?): Int
    fun IsPropertyReadOnly(bstrPropName: COpaquePointer?, pbRetVal: COpaquePointer?): Int
    fun get_Valid(pbRetVal: COpaquePointer?): Int
    fun IsPropertyWriteOnly(bstrPropName: COpaquePointer?, pbRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6eb22871u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6eb22871u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICatalogObjectImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICatalogObjectImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICatalogObjectImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICatalogObjectImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICatalogObjectImpl).get_Value(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICatalogObjectImpl).get_Key(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICatalogObjectImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICatalogObjectImpl).IsPropertyReadOnly(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICatalogObjectImpl).get_Valid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICatalogObjectImpl).IsPropertyWriteOnly(a0, a1) } },
            ))
        }
    }
}

private fun abiICheckSxsConfig_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ICheckSxsConfig(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsSameSxsConfig(wszSxsName: CPointer<*>?, wszSxsDirectory: CPointer<*>?, wszSxsAppName: CPointer<*>?): Int = checkHresult(abiICheckSxsConfig_3(ptr, wszSxsName, wszSxsDirectory, wszSxsAppName))
    fun IsSameSxsConfig(wszSxsName: CValuesRef<*>?, wszSxsDirectory: CValuesRef<*>?, wszSxsAppName: CValuesRef<*>?): Int = memScoped { IsSameSxsConfig(wszSxsName?.getPointer(this), wszSxsDirectory?.getPointer(this), wszSxsAppName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xff5a96fu, 0x11fcu, 0x47d1u, 0xbaa625dd347e7242uL)
    }
}

interface ICheckSxsConfigImpl {
    fun IsSameSxsConfig(wszSxsName: COpaquePointer?, wszSxsDirectory: COpaquePointer?, wszSxsAppName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xff5a96fu, 0x11fcu, 0x47d1u, 0xbaa625dd347e7242uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xff5a96fu, 0x11fcu, 0x47d1u, 0xbaa625dd347e7242uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICheckSxsConfigImpl).IsSameSxsConfig(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIComActivityEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIComActivityEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIComActivityEvents_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

private fun abiIComActivityEvents_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), a4.toInt())

private fun abiIComActivityEvents_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt())

private fun abiIComActivityEvents_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIComActivityEvents_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

open class IComActivityEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnActivityCreate(pInfo: CPointer<*>?, guidActivity: CPointer<*>?): Int = checkHresult(abiIComActivityEvents_3(ptr, pInfo, guidActivity))
    fun OnActivityCreate(pInfo: CValuesRef<*>?, guidActivity: CValuesRef<*>?): Int = memScoped { OnActivityCreate(pInfo?.getPointer(this), guidActivity?.getPointer(this)) }
    fun OnActivityDestroy(pInfo: CPointer<*>?, guidActivity: CPointer<*>?): Int = checkHresult(abiIComActivityEvents_4(ptr, pInfo, guidActivity))
    fun OnActivityDestroy(pInfo: CValuesRef<*>?, guidActivity: CValuesRef<*>?): Int = memScoped { OnActivityDestroy(pInfo?.getPointer(this), guidActivity?.getPointer(this)) }
    fun OnActivityEnter(pInfo: CPointer<*>?, guidCurrent: CPointer<*>?, guidEntered: CPointer<*>?, dwThread: UInt): Int = checkHresult(abiIComActivityEvents_5(ptr, pInfo, guidCurrent, guidEntered, dwThread))
    fun OnActivityEnter(pInfo: CValuesRef<*>?, guidCurrent: CValuesRef<*>?, guidEntered: CValuesRef<*>?, dwThread: UInt): Int = memScoped { OnActivityEnter(pInfo?.getPointer(this), guidCurrent?.getPointer(this), guidEntered?.getPointer(this), dwThread) }
    fun OnActivityTimeout(pInfo: CPointer<*>?, guidCurrent: CPointer<*>?, guidEntered: CPointer<*>?, dwThread: UInt, dwTimeout: UInt): Int = checkHresult(abiIComActivityEvents_6(ptr, pInfo, guidCurrent, guidEntered, dwThread, dwTimeout))
    fun OnActivityTimeout(pInfo: CValuesRef<*>?, guidCurrent: CValuesRef<*>?, guidEntered: CValuesRef<*>?, dwThread: UInt, dwTimeout: UInt): Int = memScoped { OnActivityTimeout(pInfo?.getPointer(this), guidCurrent?.getPointer(this), guidEntered?.getPointer(this), dwThread, dwTimeout) }
    fun OnActivityReenter(pInfo: CPointer<*>?, guidCurrent: CPointer<*>?, dwThread: UInt, dwCallDepth: UInt): Int = checkHresult(abiIComActivityEvents_7(ptr, pInfo, guidCurrent, dwThread, dwCallDepth))
    fun OnActivityReenter(pInfo: CValuesRef<*>?, guidCurrent: CValuesRef<*>?, dwThread: UInt, dwCallDepth: UInt): Int = memScoped { OnActivityReenter(pInfo?.getPointer(this), guidCurrent?.getPointer(this), dwThread, dwCallDepth) }
    fun OnActivityLeave(pInfo: CPointer<*>?, guidCurrent: CPointer<*>?, guidLeft: CPointer<*>?): Int = checkHresult(abiIComActivityEvents_8(ptr, pInfo, guidCurrent, guidLeft))
    fun OnActivityLeave(pInfo: CValuesRef<*>?, guidCurrent: CValuesRef<*>?, guidLeft: CValuesRef<*>?): Int = memScoped { OnActivityLeave(pInfo?.getPointer(this), guidCurrent?.getPointer(this), guidLeft?.getPointer(this)) }
    fun OnActivityLeaveSame(pInfo: CPointer<*>?, guidCurrent: CPointer<*>?, dwCallDepth: UInt): Int = checkHresult(abiIComActivityEvents_9(ptr, pInfo, guidCurrent, dwCallDepth))
    fun OnActivityLeaveSame(pInfo: CValuesRef<*>?, guidCurrent: CValuesRef<*>?, dwCallDepth: UInt): Int = memScoped { OnActivityLeaveSame(pInfo?.getPointer(this), guidCurrent?.getPointer(this), dwCallDepth) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130b0u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)
    }
}

interface IComActivityEventsImpl {
    fun OnActivityCreate(pInfo: COpaquePointer?, guidActivity: COpaquePointer?): Int
    fun OnActivityDestroy(pInfo: COpaquePointer?, guidActivity: COpaquePointer?): Int
    fun OnActivityEnter(pInfo: COpaquePointer?, guidCurrent: COpaquePointer?, guidEntered: COpaquePointer?, dwThread: UInt): Int
    fun OnActivityTimeout(pInfo: COpaquePointer?, guidCurrent: COpaquePointer?, guidEntered: COpaquePointer?, dwThread: UInt, dwTimeout: UInt): Int
    fun OnActivityReenter(pInfo: COpaquePointer?, guidCurrent: COpaquePointer?, dwThread: UInt, dwCallDepth: UInt): Int
    fun OnActivityLeave(pInfo: COpaquePointer?, guidCurrent: COpaquePointer?, guidLeft: COpaquePointer?): Int
    fun OnActivityLeaveSame(pInfo: COpaquePointer?, guidCurrent: COpaquePointer?, dwCallDepth: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130b0u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x683130b0u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IComActivityEventsImpl).OnActivityCreate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IComActivityEventsImpl).OnActivityDestroy(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IComActivityEventsImpl).OnActivityEnter(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: UInt -> implemented(self) { (it as IComActivityEventsImpl).OnActivityTimeout(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt -> implemented(self) { (it as IComActivityEventsImpl).OnActivityReenter(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IComActivityEventsImpl).OnActivityLeave(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IComActivityEventsImpl).OnActivityLeaveSame(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIComApp2Events_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>, a2: CValue<GUID>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>()), byValue(a2.getPointer(this), sizeOf<GUID>())) }

private fun abiIComApp2Events_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>())) }

private fun abiIComApp2Events_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>())) }

private fun abiIComApp2Events_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>, a2: Int): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>()), a2) }

private fun abiIComApp2Events_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>, a2: CValue<GUID>, a3: Int): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>()), byValue(a2.getPointer(this), sizeOf<GUID>()), a3) }

open class IComApp2Events(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnAppActivation2(pInfo: CPointer<*>?, guidApp: CValue<GUID>, guidProcess: CValue<GUID>): Int = checkHresult(abiIComApp2Events_3(ptr, pInfo, guidApp, guidProcess))
    fun OnAppActivation2(pInfo: CValuesRef<*>?, guidApp: CValue<GUID>, guidProcess: CValue<GUID>): Int = memScoped { OnAppActivation2(pInfo?.getPointer(this), guidApp, guidProcess) }
    fun OnAppShutdown2(pInfo: CPointer<*>?, guidApp: CValue<GUID>): Int = checkHresult(abiIComApp2Events_4(ptr, pInfo, guidApp))
    fun OnAppShutdown2(pInfo: CValuesRef<*>?, guidApp: CValue<GUID>): Int = memScoped { OnAppShutdown2(pInfo?.getPointer(this), guidApp) }
    fun OnAppForceShutdown2(pInfo: CPointer<*>?, guidApp: CValue<GUID>): Int = checkHresult(abiIComApp2Events_5(ptr, pInfo, guidApp))
    fun OnAppForceShutdown2(pInfo: CValuesRef<*>?, guidApp: CValue<GUID>): Int = memScoped { OnAppForceShutdown2(pInfo?.getPointer(this), guidApp) }
    fun OnAppPaused2(pInfo: CPointer<*>?, guidApp: CValue<GUID>, bPaused: Int): Int = checkHresult(abiIComApp2Events_6(ptr, pInfo, guidApp, bPaused))
    fun OnAppPaused2(pInfo: CValuesRef<*>?, guidApp: CValue<GUID>, bPaused: Int): Int = memScoped { OnAppPaused2(pInfo?.getPointer(this), guidApp, bPaused) }
    fun OnAppRecycle2(pInfo: CPointer<*>?, guidApp: CValue<GUID>, guidProcess: CValue<GUID>, lReason: Int): Int = checkHresult(abiIComApp2Events_7(ptr, pInfo, guidApp, guidProcess, lReason))
    fun OnAppRecycle2(pInfo: CValuesRef<*>?, guidApp: CValue<GUID>, guidProcess: CValue<GUID>, lReason: Int): Int = memScoped { OnAppRecycle2(pInfo?.getPointer(this), guidApp, guidProcess, lReason) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1290bc1au, 0xb219u, 0x418du, 0xb0785934ded08242uL)
    }
}

interface IComApp2EventsImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1290bc1au, 0xb219u, 0x418du, 0xb0785934ded08242uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1290bc1au, 0xb219u, 0x418du, 0xb0785934ded08242uL)), listOf(
                null,
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIComAppEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>())) }

private fun abiIComAppEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>())) }

private fun abiIComAppEvents_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>())) }

open class IComAppEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnAppActivation(pInfo: CPointer<*>?, guidApp: CValue<GUID>): Int = checkHresult(abiIComAppEvents_3(ptr, pInfo, guidApp))
    fun OnAppActivation(pInfo: CValuesRef<*>?, guidApp: CValue<GUID>): Int = memScoped { OnAppActivation(pInfo?.getPointer(this), guidApp) }
    fun OnAppShutdown(pInfo: CPointer<*>?, guidApp: CValue<GUID>): Int = checkHresult(abiIComAppEvents_4(ptr, pInfo, guidApp))
    fun OnAppShutdown(pInfo: CValuesRef<*>?, guidApp: CValue<GUID>): Int = memScoped { OnAppShutdown(pInfo?.getPointer(this), guidApp) }
    fun OnAppForceShutdown(pInfo: CPointer<*>?, guidApp: CValue<GUID>): Int = checkHresult(abiIComAppEvents_5(ptr, pInfo, guidApp))
    fun OnAppForceShutdown(pInfo: CValuesRef<*>?, guidApp: CValue<GUID>): Int = memScoped { OnAppForceShutdown(pInfo?.getPointer(this), guidApp) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130a6u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)
    }
}

interface IComAppEventsImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130a6u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x683130a6u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)), listOf(
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIComCRMEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>())) }

private fun abiIComCRMEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>())) }

private fun abiIComCRMEvents_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>())) }

private fun abiIComCRMEvents_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>, a2: CValue<GUID>, a3: CValue<GUID>, a4: CPointer<*>?, a5: CPointer<*>?): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>()), byValue(a2.getPointer(this), sizeOf<GUID>()), byValue(a3.getPointer(this), sizeOf<GUID>()), address(a4), address(a5)) }

private fun abiIComCRMEvents_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>())) }

private fun abiIComCRMEvents_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>())) }

private fun abiIComCRMEvents_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>())) }

private fun abiIComCRMEvents_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>())) }

private fun abiIComCRMEvents_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>())) }

private fun abiIComCRMEvents_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>())) }

private fun abiIComCRMEvents_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>, a2: UInt, a3: UInt): Int = memScoped { method(self, 13).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>()), a2.toInt(), a3.toInt()) }

private fun abiIComCRMEvents_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>, a2: Int, a3: UInt): Int = memScoped { method(self, 14).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>()), a2, a3.toInt()) }

private fun abiIComCRMEvents_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>): Int = memScoped { method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>())) }

private fun abiIComCRMEvents_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>): Int = memScoped { method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>())) }

private fun abiIComCRMEvents_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>, a2: Int, a3: UInt): Int = memScoped { method(self, 17).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>()), a2, a3.toInt()) }

open class IComCRMEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnCRMRecoveryStart(pInfo: CPointer<*>?, guidApp: CValue<GUID>): Int = checkHresult(abiIComCRMEvents_3(ptr, pInfo, guidApp))
    fun OnCRMRecoveryStart(pInfo: CValuesRef<*>?, guidApp: CValue<GUID>): Int = memScoped { OnCRMRecoveryStart(pInfo?.getPointer(this), guidApp) }
    fun OnCRMRecoveryDone(pInfo: CPointer<*>?, guidApp: CValue<GUID>): Int = checkHresult(abiIComCRMEvents_4(ptr, pInfo, guidApp))
    fun OnCRMRecoveryDone(pInfo: CValuesRef<*>?, guidApp: CValue<GUID>): Int = memScoped { OnCRMRecoveryDone(pInfo?.getPointer(this), guidApp) }
    fun OnCRMCheckpoint(pInfo: CPointer<*>?, guidApp: CValue<GUID>): Int = checkHresult(abiIComCRMEvents_5(ptr, pInfo, guidApp))
    fun OnCRMCheckpoint(pInfo: CValuesRef<*>?, guidApp: CValue<GUID>): Int = memScoped { OnCRMCheckpoint(pInfo?.getPointer(this), guidApp) }
    fun OnCRMBegin(pInfo: CPointer<*>?, guidClerkCLSID: CValue<GUID>, guidActivity: CValue<GUID>, guidTx: CValue<GUID>, szProgIdCompensator: CPointer<*>?, szDescription: CPointer<*>?): Int = checkHresult(abiIComCRMEvents_6(ptr, pInfo, guidClerkCLSID, guidActivity, guidTx, szProgIdCompensator, szDescription))
    fun OnCRMBegin(pInfo: CValuesRef<*>?, guidClerkCLSID: CValue<GUID>, guidActivity: CValue<GUID>, guidTx: CValue<GUID>, szProgIdCompensator: CValuesRef<*>?, szDescription: CValuesRef<*>?): Int = memScoped { OnCRMBegin(pInfo?.getPointer(this), guidClerkCLSID, guidActivity, guidTx, szProgIdCompensator?.getPointer(this), szDescription?.getPointer(this)) }
    fun OnCRMPrepare(pInfo: CPointer<*>?, guidClerkCLSID: CValue<GUID>): Int = checkHresult(abiIComCRMEvents_7(ptr, pInfo, guidClerkCLSID))
    fun OnCRMPrepare(pInfo: CValuesRef<*>?, guidClerkCLSID: CValue<GUID>): Int = memScoped { OnCRMPrepare(pInfo?.getPointer(this), guidClerkCLSID) }
    fun OnCRMCommit(pInfo: CPointer<*>?, guidClerkCLSID: CValue<GUID>): Int = checkHresult(abiIComCRMEvents_8(ptr, pInfo, guidClerkCLSID))
    fun OnCRMCommit(pInfo: CValuesRef<*>?, guidClerkCLSID: CValue<GUID>): Int = memScoped { OnCRMCommit(pInfo?.getPointer(this), guidClerkCLSID) }
    fun OnCRMAbort(pInfo: CPointer<*>?, guidClerkCLSID: CValue<GUID>): Int = checkHresult(abiIComCRMEvents_9(ptr, pInfo, guidClerkCLSID))
    fun OnCRMAbort(pInfo: CValuesRef<*>?, guidClerkCLSID: CValue<GUID>): Int = memScoped { OnCRMAbort(pInfo?.getPointer(this), guidClerkCLSID) }
    fun OnCRMIndoubt(pInfo: CPointer<*>?, guidClerkCLSID: CValue<GUID>): Int = checkHresult(abiIComCRMEvents_10(ptr, pInfo, guidClerkCLSID))
    fun OnCRMIndoubt(pInfo: CValuesRef<*>?, guidClerkCLSID: CValue<GUID>): Int = memScoped { OnCRMIndoubt(pInfo?.getPointer(this), guidClerkCLSID) }
    fun OnCRMDone(pInfo: CPointer<*>?, guidClerkCLSID: CValue<GUID>): Int = checkHresult(abiIComCRMEvents_11(ptr, pInfo, guidClerkCLSID))
    fun OnCRMDone(pInfo: CValuesRef<*>?, guidClerkCLSID: CValue<GUID>): Int = memScoped { OnCRMDone(pInfo?.getPointer(this), guidClerkCLSID) }
    fun OnCRMRelease(pInfo: CPointer<*>?, guidClerkCLSID: CValue<GUID>): Int = checkHresult(abiIComCRMEvents_12(ptr, pInfo, guidClerkCLSID))
    fun OnCRMRelease(pInfo: CValuesRef<*>?, guidClerkCLSID: CValue<GUID>): Int = memScoped { OnCRMRelease(pInfo?.getPointer(this), guidClerkCLSID) }
    fun OnCRMAnalyze(pInfo: CPointer<*>?, guidClerkCLSID: CValue<GUID>, dwCrmRecordType: UInt, dwRecordSize: UInt): Int = checkHresult(abiIComCRMEvents_13(ptr, pInfo, guidClerkCLSID, dwCrmRecordType, dwRecordSize))
    fun OnCRMAnalyze(pInfo: CValuesRef<*>?, guidClerkCLSID: CValue<GUID>, dwCrmRecordType: UInt, dwRecordSize: UInt): Int = memScoped { OnCRMAnalyze(pInfo?.getPointer(this), guidClerkCLSID, dwCrmRecordType, dwRecordSize) }
    fun OnCRMWrite(pInfo: CPointer<*>?, guidClerkCLSID: CValue<GUID>, fVariants: Int, dwRecordSize: UInt): Int = checkHresult(abiIComCRMEvents_14(ptr, pInfo, guidClerkCLSID, fVariants, dwRecordSize))
    fun OnCRMWrite(pInfo: CValuesRef<*>?, guidClerkCLSID: CValue<GUID>, fVariants: Int, dwRecordSize: UInt): Int = memScoped { OnCRMWrite(pInfo?.getPointer(this), guidClerkCLSID, fVariants, dwRecordSize) }
    fun OnCRMForget(pInfo: CPointer<*>?, guidClerkCLSID: CValue<GUID>): Int = checkHresult(abiIComCRMEvents_15(ptr, pInfo, guidClerkCLSID))
    fun OnCRMForget(pInfo: CValuesRef<*>?, guidClerkCLSID: CValue<GUID>): Int = memScoped { OnCRMForget(pInfo?.getPointer(this), guidClerkCLSID) }
    fun OnCRMForce(pInfo: CPointer<*>?, guidClerkCLSID: CValue<GUID>): Int = checkHresult(abiIComCRMEvents_16(ptr, pInfo, guidClerkCLSID))
    fun OnCRMForce(pInfo: CValuesRef<*>?, guidClerkCLSID: CValue<GUID>): Int = memScoped { OnCRMForce(pInfo?.getPointer(this), guidClerkCLSID) }
    fun OnCRMDeliver(pInfo: CPointer<*>?, guidClerkCLSID: CValue<GUID>, fVariants: Int, dwRecordSize: UInt): Int = checkHresult(abiIComCRMEvents_17(ptr, pInfo, guidClerkCLSID, fVariants, dwRecordSize))
    fun OnCRMDeliver(pInfo: CValuesRef<*>?, guidClerkCLSID: CValue<GUID>, fVariants: Int, dwRecordSize: UInt): Int = memScoped { OnCRMDeliver(pInfo?.getPointer(this), guidClerkCLSID, fVariants, dwRecordSize) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130b5u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)
    }
}

interface IComCRMEventsImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130b5u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x683130b5u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)), listOf(
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIComExceptionEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: ULong, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toLong(), address(a3))

open class IComExceptionEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnExceptionUser(pInfo: CPointer<*>?, code: UInt, address0: ULong, pszStackTrace: CPointer<*>?): Int = checkHresult(abiIComExceptionEvents_3(ptr, pInfo, code, address0, pszStackTrace))
    fun OnExceptionUser(pInfo: CValuesRef<*>?, code: UInt, address0: ULong, pszStackTrace: CValuesRef<*>?): Int = memScoped { OnExceptionUser(pInfo?.getPointer(this), code, address0, pszStackTrace?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130b3u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)
    }
}

interface IComExceptionEventsImpl {
    fun OnExceptionUser(pInfo: COpaquePointer?, code: UInt, address0: ULong, pszStackTrace: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130b3u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x683130b3u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as IComExceptionEventsImpl).OnExceptionUser(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIComIdentityEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2), address(a3), address(a4))

open class IComIdentityEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnIISRequestInfo(pInfo: CPointer<*>?, ObjId: ULong, pszClientIP: CPointer<*>?, pszServerIP: CPointer<*>?, pszURL: CPointer<*>?): Int = checkHresult(abiIComIdentityEvents_3(ptr, pInfo, ObjId, pszClientIP, pszServerIP, pszURL))
    fun OnIISRequestInfo(pInfo: CValuesRef<*>?, ObjId: ULong, pszClientIP: CValuesRef<*>?, pszServerIP: CValuesRef<*>?, pszURL: CValuesRef<*>?): Int = memScoped { OnIISRequestInfo(pInfo?.getPointer(this), ObjId, pszClientIP?.getPointer(this), pszServerIP?.getPointer(this), pszURL?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130b1u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)
    }
}

interface IComIdentityEventsImpl {
    fun OnIISRequestInfo(pInfo: COpaquePointer?, ObjId: ULong, pszClientIP: COpaquePointer?, pszServerIP: COpaquePointer?, pszURL: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130b1u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x683130b1u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IComIdentityEventsImpl).OnIISRequestInfo(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIComInstance2Events_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: ULong, a5: ULong, a6: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toLong(), a5.toLong(), address(a6))

private fun abiIComInstance2Events_4(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong())

open class IComInstance2Events(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnObjectCreate2(pInfo: CPointer<*>?, guidActivity: CPointer<*>?, clsid: CPointer<*>?, tsid: CPointer<*>?, CtxtID: ULong, ObjectID: ULong, guidPartition: CPointer<*>?): Int = checkHresult(abiIComInstance2Events_3(ptr, pInfo, guidActivity, clsid, tsid, CtxtID, ObjectID, guidPartition))
    fun OnObjectCreate2(pInfo: CValuesRef<*>?, guidActivity: CValuesRef<*>?, clsid: CValuesRef<*>?, tsid: CValuesRef<*>?, CtxtID: ULong, ObjectID: ULong, guidPartition: CValuesRef<*>?): Int = memScoped { OnObjectCreate2(pInfo?.getPointer(this), guidActivity?.getPointer(this), clsid?.getPointer(this), tsid?.getPointer(this), CtxtID, ObjectID, guidPartition?.getPointer(this)) }
    fun OnObjectDestroy2(pInfo: CPointer<*>?, CtxtID: ULong): Int = checkHresult(abiIComInstance2Events_4(ptr, pInfo, CtxtID))
    fun OnObjectDestroy2(pInfo: CValuesRef<*>?, CtxtID: ULong): Int = memScoped { OnObjectDestroy2(pInfo?.getPointer(this), CtxtID) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20e3bf07u, 0xb506u, 0x4ad5u, 0xa50cd2ca5b9c158euL)
    }
}

interface IComInstance2EventsImpl {
    fun OnObjectCreate2(pInfo: COpaquePointer?, guidActivity: COpaquePointer?, clsid: COpaquePointer?, tsid: COpaquePointer?, CtxtID: ULong, ObjectID: ULong, guidPartition: COpaquePointer?): Int
    fun OnObjectDestroy2(pInfo: COpaquePointer?, CtxtID: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20e3bf07u, 0xb506u, 0x4ad5u, 0xa50cd2ca5b9c158euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20e3bf07u, 0xb506u, 0x4ad5u, 0xa50cd2ca5b9c158euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: ULong, a5: ULong, a6: COpaquePointer? -> implemented(self) { (it as IComInstance2EventsImpl).OnObjectCreate2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong -> implemented(self) { (it as IComInstance2EventsImpl).OnObjectDestroy2(a0, a1) } },
            ))
        }
    }
}

private fun abiIComInstanceEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: ULong, a5: ULong): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toLong(), a5.toLong())

private fun abiIComInstanceEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong())

open class IComInstanceEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnObjectCreate(pInfo: CPointer<*>?, guidActivity: CPointer<*>?, clsid: CPointer<*>?, tsid: CPointer<*>?, CtxtID: ULong, ObjectID: ULong): Int = checkHresult(abiIComInstanceEvents_3(ptr, pInfo, guidActivity, clsid, tsid, CtxtID, ObjectID))
    fun OnObjectCreate(pInfo: CValuesRef<*>?, guidActivity: CValuesRef<*>?, clsid: CValuesRef<*>?, tsid: CValuesRef<*>?, CtxtID: ULong, ObjectID: ULong): Int = memScoped { OnObjectCreate(pInfo?.getPointer(this), guidActivity?.getPointer(this), clsid?.getPointer(this), tsid?.getPointer(this), CtxtID, ObjectID) }
    fun OnObjectDestroy(pInfo: CPointer<*>?, CtxtID: ULong): Int = checkHresult(abiIComInstanceEvents_4(ptr, pInfo, CtxtID))
    fun OnObjectDestroy(pInfo: CValuesRef<*>?, CtxtID: ULong): Int = memScoped { OnObjectDestroy(pInfo?.getPointer(this), CtxtID) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130a7u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)
    }
}

interface IComInstanceEventsImpl {
    fun OnObjectCreate(pInfo: COpaquePointer?, guidActivity: COpaquePointer?, clsid: COpaquePointer?, tsid: COpaquePointer?, CtxtID: ULong, ObjectID: ULong): Int
    fun OnObjectDestroy(pInfo: COpaquePointer?, CtxtID: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130a7u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x683130a7u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: ULong, a5: ULong -> implemented(self) { (it as IComInstanceEventsImpl).OnObjectCreate(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong -> implemented(self) { (it as IComInstanceEventsImpl).OnObjectDestroy(a0, a1) } },
            ))
        }
    }
}

private fun abiIComLTxEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>, a2: CValue<GUID>, a3: Int, a4: Int): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>()), byValue(a2.getPointer(this), sizeOf<GUID>()), a3, a4) }

private fun abiIComLTxEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>, a2: Int): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>()), a2) }

private fun abiIComLTxEvents_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>())) }

private fun abiIComLTxEvents_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>())) }

private fun abiIComLTxEvents_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>, a2: CValue<GUID>): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>()), byValue(a2.getPointer(this), sizeOf<GUID>())) }

open class IComLTxEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnLtxTransactionStart(pInfo: CPointer<*>?, guidLtx: CValue<GUID>, tsid: CValue<GUID>, fRoot: Int, nIsolationLevel: Int): Int = checkHresult(abiIComLTxEvents_3(ptr, pInfo, guidLtx, tsid, fRoot, nIsolationLevel))
    fun OnLtxTransactionStart(pInfo: CValuesRef<*>?, guidLtx: CValue<GUID>, tsid: CValue<GUID>, fRoot: Int, nIsolationLevel: Int): Int = memScoped { OnLtxTransactionStart(pInfo?.getPointer(this), guidLtx, tsid, fRoot, nIsolationLevel) }
    fun OnLtxTransactionPrepare(pInfo: CPointer<*>?, guidLtx: CValue<GUID>, fVote: Int): Int = checkHresult(abiIComLTxEvents_4(ptr, pInfo, guidLtx, fVote))
    fun OnLtxTransactionPrepare(pInfo: CValuesRef<*>?, guidLtx: CValue<GUID>, fVote: Int): Int = memScoped { OnLtxTransactionPrepare(pInfo?.getPointer(this), guidLtx, fVote) }
    fun OnLtxTransactionAbort(pInfo: CPointer<*>?, guidLtx: CValue<GUID>): Int = checkHresult(abiIComLTxEvents_5(ptr, pInfo, guidLtx))
    fun OnLtxTransactionAbort(pInfo: CValuesRef<*>?, guidLtx: CValue<GUID>): Int = memScoped { OnLtxTransactionAbort(pInfo?.getPointer(this), guidLtx) }
    fun OnLtxTransactionCommit(pInfo: CPointer<*>?, guidLtx: CValue<GUID>): Int = checkHresult(abiIComLTxEvents_6(ptr, pInfo, guidLtx))
    fun OnLtxTransactionCommit(pInfo: CValuesRef<*>?, guidLtx: CValue<GUID>): Int = memScoped { OnLtxTransactionCommit(pInfo?.getPointer(this), guidLtx) }
    fun OnLtxTransactionPromote(pInfo: CPointer<*>?, guidLtx: CValue<GUID>, txnId: CValue<GUID>): Int = checkHresult(abiIComLTxEvents_7(ptr, pInfo, guidLtx, txnId))
    fun OnLtxTransactionPromote(pInfo: CValuesRef<*>?, guidLtx: CValue<GUID>, txnId: CValue<GUID>): Int = memScoped { OnLtxTransactionPromote(pInfo?.getPointer(this), guidLtx, txnId) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x605cf82cu, 0x578eu, 0x4298u, 0x975d82babcd9e053uL)
    }
}

interface IComLTxEventsImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x605cf82cu, 0x578eu, 0x4298u, 0x975d82babcd9e053uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x605cf82cu, 0x578eu, 0x4298u, 0x975d82babcd9e053uL)), listOf(
                null,
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIComMethod2Events_3(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2), address(a3), a4.toInt(), a5.toInt())

private fun abiIComMethod2Events_4(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: UInt, a6: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2), address(a3), a4.toInt(), a5.toInt(), a6)

private fun abiIComMethod2Events_5(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2), address(a3), a4.toInt(), a5.toInt())

open class IComMethod2Events(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnMethodCall2(pInfo: CPointer<*>?, oid: ULong, guidCid: CPointer<*>?, guidRid: CPointer<*>?, dwThread: UInt, iMeth: UInt): Int = checkHresult(abiIComMethod2Events_3(ptr, pInfo, oid, guidCid, guidRid, dwThread, iMeth))
    fun OnMethodCall2(pInfo: CValuesRef<*>?, oid: ULong, guidCid: CValuesRef<*>?, guidRid: CValuesRef<*>?, dwThread: UInt, iMeth: UInt): Int = memScoped { OnMethodCall2(pInfo?.getPointer(this), oid, guidCid?.getPointer(this), guidRid?.getPointer(this), dwThread, iMeth) }
    fun OnMethodReturn2(pInfo: CPointer<*>?, oid: ULong, guidCid: CPointer<*>?, guidRid: CPointer<*>?, dwThread: UInt, iMeth: UInt, hresult: Int): Int = checkHresult(abiIComMethod2Events_4(ptr, pInfo, oid, guidCid, guidRid, dwThread, iMeth, hresult))
    fun OnMethodReturn2(pInfo: CValuesRef<*>?, oid: ULong, guidCid: CValuesRef<*>?, guidRid: CValuesRef<*>?, dwThread: UInt, iMeth: UInt, hresult: Int): Int = memScoped { OnMethodReturn2(pInfo?.getPointer(this), oid, guidCid?.getPointer(this), guidRid?.getPointer(this), dwThread, iMeth, hresult) }
    fun OnMethodException2(pInfo: CPointer<*>?, oid: ULong, guidCid: CPointer<*>?, guidRid: CPointer<*>?, dwThread: UInt, iMeth: UInt): Int = checkHresult(abiIComMethod2Events_5(ptr, pInfo, oid, guidCid, guidRid, dwThread, iMeth))
    fun OnMethodException2(pInfo: CValuesRef<*>?, oid: ULong, guidCid: CValuesRef<*>?, guidRid: CValuesRef<*>?, dwThread: UInt, iMeth: UInt): Int = memScoped { OnMethodException2(pInfo?.getPointer(this), oid, guidCid?.getPointer(this), guidRid?.getPointer(this), dwThread, iMeth) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb388aaau, 0x567du, 0x4024u, 0xaf8e6e93ee748573uL)
    }
}

interface IComMethod2EventsImpl {
    fun OnMethodCall2(pInfo: COpaquePointer?, oid: ULong, guidCid: COpaquePointer?, guidRid: COpaquePointer?, dwThread: UInt, iMeth: UInt): Int
    fun OnMethodReturn2(pInfo: COpaquePointer?, oid: ULong, guidCid: COpaquePointer?, guidRid: COpaquePointer?, dwThread: UInt, iMeth: UInt, hresult: Int): Int
    fun OnMethodException2(pInfo: COpaquePointer?, oid: ULong, guidCid: COpaquePointer?, guidRid: COpaquePointer?, dwThread: UInt, iMeth: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb388aaau, 0x567du, 0x4024u, 0xaf8e6e93ee748573uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfb388aaau, 0x567du, 0x4024u, 0xaf8e6e93ee748573uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: UInt -> implemented(self) { (it as IComMethod2EventsImpl).OnMethodCall2(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: Int -> implemented(self) { (it as IComMethod2EventsImpl).OnMethodReturn2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: UInt -> implemented(self) { (it as IComMethod2EventsImpl).OnMethodException2(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIComMethodEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2), address(a3), a4.toInt())

private fun abiIComMethodEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2), address(a3), a4.toInt(), a5)

private fun abiIComMethodEvents_5(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2), address(a3), a4.toInt())

open class IComMethodEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnMethodCall(pInfo: CPointer<*>?, oid: ULong, guidCid: CPointer<*>?, guidRid: CPointer<*>?, iMeth: UInt): Int = checkHresult(abiIComMethodEvents_3(ptr, pInfo, oid, guidCid, guidRid, iMeth))
    fun OnMethodCall(pInfo: CValuesRef<*>?, oid: ULong, guidCid: CValuesRef<*>?, guidRid: CValuesRef<*>?, iMeth: UInt): Int = memScoped { OnMethodCall(pInfo?.getPointer(this), oid, guidCid?.getPointer(this), guidRid?.getPointer(this), iMeth) }
    fun OnMethodReturn(pInfo: CPointer<*>?, oid: ULong, guidCid: CPointer<*>?, guidRid: CPointer<*>?, iMeth: UInt, hresult: Int): Int = checkHresult(abiIComMethodEvents_4(ptr, pInfo, oid, guidCid, guidRid, iMeth, hresult))
    fun OnMethodReturn(pInfo: CValuesRef<*>?, oid: ULong, guidCid: CValuesRef<*>?, guidRid: CValuesRef<*>?, iMeth: UInt, hresult: Int): Int = memScoped { OnMethodReturn(pInfo?.getPointer(this), oid, guidCid?.getPointer(this), guidRid?.getPointer(this), iMeth, hresult) }
    fun OnMethodException(pInfo: CPointer<*>?, oid: ULong, guidCid: CPointer<*>?, guidRid: CPointer<*>?, iMeth: UInt): Int = checkHresult(abiIComMethodEvents_5(ptr, pInfo, oid, guidCid, guidRid, iMeth))
    fun OnMethodException(pInfo: CValuesRef<*>?, oid: ULong, guidCid: CValuesRef<*>?, guidRid: CValuesRef<*>?, iMeth: UInt): Int = memScoped { OnMethodException(pInfo?.getPointer(this), oid, guidCid?.getPointer(this), guidRid?.getPointer(this), iMeth) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130a9u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)
    }
}

interface IComMethodEventsImpl {
    fun OnMethodCall(pInfo: COpaquePointer?, oid: ULong, guidCid: COpaquePointer?, guidRid: COpaquePointer?, iMeth: UInt): Int
    fun OnMethodReturn(pInfo: COpaquePointer?, oid: ULong, guidCid: COpaquePointer?, guidRid: COpaquePointer?, iMeth: UInt, hresult: Int): Int
    fun OnMethodException(pInfo: COpaquePointer?, oid: ULong, guidCid: COpaquePointer?, guidRid: COpaquePointer?, iMeth: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130a9u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x683130a9u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as IComMethodEventsImpl).OnMethodCall(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: Int -> implemented(self) { (it as IComMethodEventsImpl).OnMethodReturn(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as IComMethodEventsImpl).OnMethodException(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIComMtaThreadPoolKnobs_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIComMtaThreadPoolKnobs_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComMtaThreadPoolKnobs_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIComMtaThreadPoolKnobs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IComMtaThreadPoolKnobs(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun MTASetMaxThreadCount(dwMaxThreads: UInt): Int = checkHresult(abiIComMtaThreadPoolKnobs_3(ptr, dwMaxThreads))
    fun MTAGetMaxThreadCount(pdwMaxThreads: CPointer<*>?): Int = checkHresult(abiIComMtaThreadPoolKnobs_4(ptr, pdwMaxThreads))
    fun MTAGetMaxThreadCount(pdwMaxThreads: CValuesRef<*>?): Int = memScoped { MTAGetMaxThreadCount(pdwMaxThreads?.getPointer(this)) }
    fun MTASetThrottleValue(dwThrottle: UInt): Int = checkHresult(abiIComMtaThreadPoolKnobs_5(ptr, dwThrottle))
    fun MTAGetThrottleValue(pdwThrottle: CPointer<*>?): Int = checkHresult(abiIComMtaThreadPoolKnobs_6(ptr, pdwThrottle))
    fun MTAGetThrottleValue(pdwThrottle: CValuesRef<*>?): Int = memScoped { MTAGetThrottleValue(pdwThrottle?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf9a76d2eu, 0x76a5u, 0x43ebu, 0xa0c449bec8e48480uL)
    }
}

interface IComMtaThreadPoolKnobsImpl {
    fun MTASetMaxThreadCount(dwMaxThreads: UInt): Int
    fun MTAGetMaxThreadCount(pdwMaxThreads: COpaquePointer?): Int
    fun MTASetThrottleValue(dwThrottle: UInt): Int
    fun MTAGetThrottleValue(pdwThrottle: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf9a76d2eu, 0x76a5u, 0x43ebu, 0xa0c449bec8e48480uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf9a76d2eu, 0x76a5u, 0x43ebu, 0xa0c449bec8e48480uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IComMtaThreadPoolKnobsImpl).MTASetMaxThreadCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComMtaThreadPoolKnobsImpl).MTAGetMaxThreadCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IComMtaThreadPoolKnobsImpl).MTASetThrottleValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComMtaThreadPoolKnobsImpl).MTAGetThrottleValue(a0) } },
            ))
        }
    }
}

private fun abiIComObjectConstruction2Events_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: ULong, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toLong(), address(a4))

open class IComObjectConstruction2Events(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnObjectConstruct2(pInfo: CPointer<*>?, guidObject: CPointer<*>?, sConstructString: CPointer<*>?, oid: ULong, guidPartition: CPointer<*>?): Int = checkHresult(abiIComObjectConstruction2Events_3(ptr, pInfo, guidObject, sConstructString, oid, guidPartition))
    fun OnObjectConstruct2(pInfo: CValuesRef<*>?, guidObject: CValuesRef<*>?, sConstructString: CValuesRef<*>?, oid: ULong, guidPartition: CValuesRef<*>?): Int = memScoped { OnObjectConstruct2(pInfo?.getPointer(this), guidObject?.getPointer(this), sConstructString?.getPointer(this), oid, guidPartition?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b5a7827u, 0x8df2u, 0x45c0u, 0x8f6f57ea1f856a9fuL)
    }
}

interface IComObjectConstruction2EventsImpl {
    fun OnObjectConstruct2(pInfo: COpaquePointer?, guidObject: COpaquePointer?, sConstructString: COpaquePointer?, oid: ULong, guidPartition: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b5a7827u, 0x8df2u, 0x45c0u, 0x8f6f57ea1f856a9fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4b5a7827u, 0x8df2u, 0x45c0u, 0x8f6f57ea1f856a9fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: ULong, a4: COpaquePointer? -> implemented(self) { (it as IComObjectConstruction2EventsImpl).OnObjectConstruct2(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIComObjectConstructionEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: ULong): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toLong())

open class IComObjectConstructionEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnObjectConstruct(pInfo: CPointer<*>?, guidObject: CPointer<*>?, sConstructString: CPointer<*>?, oid: ULong): Int = checkHresult(abiIComObjectConstructionEvents_3(ptr, pInfo, guidObject, sConstructString, oid))
    fun OnObjectConstruct(pInfo: CValuesRef<*>?, guidObject: CValuesRef<*>?, sConstructString: CValuesRef<*>?, oid: ULong): Int = memScoped { OnObjectConstruct(pInfo?.getPointer(this), guidObject?.getPointer(this), sConstructString?.getPointer(this), oid) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130afu, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)
    }
}

interface IComObjectConstructionEventsImpl {
    fun OnObjectConstruct(pInfo: COpaquePointer?, guidObject: COpaquePointer?, sConstructString: COpaquePointer?, oid: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130afu, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x683130afu, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: ULong -> implemented(self) { (it as IComObjectConstructionEventsImpl).OnObjectConstruct(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIComObjectEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: ULong): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toLong())

private fun abiIComObjectEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: ULong): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toLong())

private fun abiIComObjectEvents_5(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong())

private fun abiIComObjectEvents_6(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong())

private fun abiIComObjectEvents_7(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong())

private fun abiIComObjectEvents_8(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong())

open class IComObjectEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnObjectActivate(pInfo: CPointer<*>?, CtxtID: ULong, ObjectID: ULong): Int = checkHresult(abiIComObjectEvents_3(ptr, pInfo, CtxtID, ObjectID))
    fun OnObjectActivate(pInfo: CValuesRef<*>?, CtxtID: ULong, ObjectID: ULong): Int = memScoped { OnObjectActivate(pInfo?.getPointer(this), CtxtID, ObjectID) }
    fun OnObjectDeactivate(pInfo: CPointer<*>?, CtxtID: ULong, ObjectID: ULong): Int = checkHresult(abiIComObjectEvents_4(ptr, pInfo, CtxtID, ObjectID))
    fun OnObjectDeactivate(pInfo: CValuesRef<*>?, CtxtID: ULong, ObjectID: ULong): Int = memScoped { OnObjectDeactivate(pInfo?.getPointer(this), CtxtID, ObjectID) }
    fun OnDisableCommit(pInfo: CPointer<*>?, CtxtID: ULong): Int = checkHresult(abiIComObjectEvents_5(ptr, pInfo, CtxtID))
    fun OnDisableCommit(pInfo: CValuesRef<*>?, CtxtID: ULong): Int = memScoped { OnDisableCommit(pInfo?.getPointer(this), CtxtID) }
    fun OnEnableCommit(pInfo: CPointer<*>?, CtxtID: ULong): Int = checkHresult(abiIComObjectEvents_6(ptr, pInfo, CtxtID))
    fun OnEnableCommit(pInfo: CValuesRef<*>?, CtxtID: ULong): Int = memScoped { OnEnableCommit(pInfo?.getPointer(this), CtxtID) }
    fun OnSetComplete(pInfo: CPointer<*>?, CtxtID: ULong): Int = checkHresult(abiIComObjectEvents_7(ptr, pInfo, CtxtID))
    fun OnSetComplete(pInfo: CValuesRef<*>?, CtxtID: ULong): Int = memScoped { OnSetComplete(pInfo?.getPointer(this), CtxtID) }
    fun OnSetAbort(pInfo: CPointer<*>?, CtxtID: ULong): Int = checkHresult(abiIComObjectEvents_8(ptr, pInfo, CtxtID))
    fun OnSetAbort(pInfo: CValuesRef<*>?, CtxtID: ULong): Int = memScoped { OnSetAbort(pInfo?.getPointer(this), CtxtID) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130aau, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)
    }
}

interface IComObjectEventsImpl {
    fun OnObjectActivate(pInfo: COpaquePointer?, CtxtID: ULong, ObjectID: ULong): Int
    fun OnObjectDeactivate(pInfo: COpaquePointer?, CtxtID: ULong, ObjectID: ULong): Int
    fun OnDisableCommit(pInfo: COpaquePointer?, CtxtID: ULong): Int
    fun OnEnableCommit(pInfo: COpaquePointer?, CtxtID: ULong): Int
    fun OnSetComplete(pInfo: COpaquePointer?, CtxtID: ULong): Int
    fun OnSetAbort(pInfo: COpaquePointer?, CtxtID: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130aau, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x683130aau, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: ULong -> implemented(self) { (it as IComObjectEventsImpl).OnObjectActivate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: ULong -> implemented(self) { (it as IComObjectEventsImpl).OnObjectDeactivate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong -> implemented(self) { (it as IComObjectEventsImpl).OnDisableCommit(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong -> implemented(self) { (it as IComObjectEventsImpl).OnEnableCommit(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong -> implemented(self) { (it as IComObjectEventsImpl).OnSetComplete(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong -> implemented(self) { (it as IComObjectEventsImpl).OnSetAbort(a0, a1) } },
            ))
        }
    }
}

private fun abiIComObjectPool2Events_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: UInt, a4: ULong): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3.toInt(), a4.toLong())

private fun abiIComObjectPool2Events_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: ULong, a5: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), a4.toLong(), address(a5))

private fun abiIComObjectPool2Events_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: ULong): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toLong())

private fun abiIComObjectPool2Events_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: ULong, a5: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toLong(), address(a5))

open class IComObjectPool2Events(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnObjPoolPutObject2(pInfo: CPointer<*>?, guidObject: CPointer<*>?, nReason: Int, dwAvailable: UInt, oid: ULong): Int = checkHresult(abiIComObjectPool2Events_3(ptr, pInfo, guidObject, nReason, dwAvailable, oid))
    fun OnObjPoolPutObject2(pInfo: CValuesRef<*>?, guidObject: CValuesRef<*>?, nReason: Int, dwAvailable: UInt, oid: ULong): Int = memScoped { OnObjPoolPutObject2(pInfo?.getPointer(this), guidObject?.getPointer(this), nReason, dwAvailable, oid) }
    fun OnObjPoolGetObject2(pInfo: CPointer<*>?, guidActivity: CPointer<*>?, guidObject: CPointer<*>?, dwAvailable: UInt, oid: ULong, guidPartition: CPointer<*>?): Int = checkHresult(abiIComObjectPool2Events_4(ptr, pInfo, guidActivity, guidObject, dwAvailable, oid, guidPartition))
    fun OnObjPoolGetObject2(pInfo: CValuesRef<*>?, guidActivity: CValuesRef<*>?, guidObject: CValuesRef<*>?, dwAvailable: UInt, oid: ULong, guidPartition: CValuesRef<*>?): Int = memScoped { OnObjPoolGetObject2(pInfo?.getPointer(this), guidActivity?.getPointer(this), guidObject?.getPointer(this), dwAvailable, oid, guidPartition?.getPointer(this)) }
    fun OnObjPoolRecycleToTx2(pInfo: CPointer<*>?, guidActivity: CPointer<*>?, guidObject: CPointer<*>?, guidTx: CPointer<*>?, objid: ULong): Int = checkHresult(abiIComObjectPool2Events_5(ptr, pInfo, guidActivity, guidObject, guidTx, objid))
    fun OnObjPoolRecycleToTx2(pInfo: CValuesRef<*>?, guidActivity: CValuesRef<*>?, guidObject: CValuesRef<*>?, guidTx: CValuesRef<*>?, objid: ULong): Int = memScoped { OnObjPoolRecycleToTx2(pInfo?.getPointer(this), guidActivity?.getPointer(this), guidObject?.getPointer(this), guidTx?.getPointer(this), objid) }
    fun OnObjPoolGetFromTx2(pInfo: CPointer<*>?, guidActivity: CPointer<*>?, guidObject: CPointer<*>?, guidTx: CPointer<*>?, objid: ULong, guidPartition: CPointer<*>?): Int = checkHresult(abiIComObjectPool2Events_6(ptr, pInfo, guidActivity, guidObject, guidTx, objid, guidPartition))
    fun OnObjPoolGetFromTx2(pInfo: CValuesRef<*>?, guidActivity: CValuesRef<*>?, guidObject: CValuesRef<*>?, guidTx: CValuesRef<*>?, objid: ULong, guidPartition: CValuesRef<*>?): Int = memScoped { OnObjPoolGetFromTx2(pInfo?.getPointer(this), guidActivity?.getPointer(this), guidObject?.getPointer(this), guidTx?.getPointer(this), objid, guidPartition?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x65bf6534u, 0x85eau, 0x4f64u, 0x8cf43d974b2ab1cfuL)
    }
}

interface IComObjectPool2EventsImpl {
    fun OnObjPoolPutObject2(pInfo: COpaquePointer?, guidObject: COpaquePointer?, nReason: Int, dwAvailable: UInt, oid: ULong): Int
    fun OnObjPoolGetObject2(pInfo: COpaquePointer?, guidActivity: COpaquePointer?, guidObject: COpaquePointer?, dwAvailable: UInt, oid: ULong, guidPartition: COpaquePointer?): Int
    fun OnObjPoolRecycleToTx2(pInfo: COpaquePointer?, guidActivity: COpaquePointer?, guidObject: COpaquePointer?, guidTx: COpaquePointer?, objid: ULong): Int
    fun OnObjPoolGetFromTx2(pInfo: COpaquePointer?, guidActivity: COpaquePointer?, guidObject: COpaquePointer?, guidTx: COpaquePointer?, objid: ULong, guidPartition: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x65bf6534u, 0x85eau, 0x4f64u, 0x8cf43d974b2ab1cfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x65bf6534u, 0x85eau, 0x4f64u, 0x8cf43d974b2ab1cfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: UInt, a4: ULong -> implemented(self) { (it as IComObjectPool2EventsImpl).OnObjPoolPutObject2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: ULong, a5: COpaquePointer? -> implemented(self) { (it as IComObjectPool2EventsImpl).OnObjPoolGetObject2(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: ULong -> implemented(self) { (it as IComObjectPool2EventsImpl).OnObjPoolRecycleToTx2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: ULong, a5: COpaquePointer? -> implemented(self) { (it as IComObjectPool2EventsImpl).OnObjPoolGetFromTx2(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIComObjectPoolEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: UInt, a4: ULong): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3.toInt(), a4.toLong())

private fun abiIComObjectPoolEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: ULong): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), a4.toLong())

private fun abiIComObjectPoolEvents_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: ULong): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toLong())

private fun abiIComObjectPoolEvents_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: ULong): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toLong())

open class IComObjectPoolEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnObjPoolPutObject(pInfo: CPointer<*>?, guidObject: CPointer<*>?, nReason: Int, dwAvailable: UInt, oid: ULong): Int = checkHresult(abiIComObjectPoolEvents_3(ptr, pInfo, guidObject, nReason, dwAvailable, oid))
    fun OnObjPoolPutObject(pInfo: CValuesRef<*>?, guidObject: CValuesRef<*>?, nReason: Int, dwAvailable: UInt, oid: ULong): Int = memScoped { OnObjPoolPutObject(pInfo?.getPointer(this), guidObject?.getPointer(this), nReason, dwAvailable, oid) }
    fun OnObjPoolGetObject(pInfo: CPointer<*>?, guidActivity: CPointer<*>?, guidObject: CPointer<*>?, dwAvailable: UInt, oid: ULong): Int = checkHresult(abiIComObjectPoolEvents_4(ptr, pInfo, guidActivity, guidObject, dwAvailable, oid))
    fun OnObjPoolGetObject(pInfo: CValuesRef<*>?, guidActivity: CValuesRef<*>?, guidObject: CValuesRef<*>?, dwAvailable: UInt, oid: ULong): Int = memScoped { OnObjPoolGetObject(pInfo?.getPointer(this), guidActivity?.getPointer(this), guidObject?.getPointer(this), dwAvailable, oid) }
    fun OnObjPoolRecycleToTx(pInfo: CPointer<*>?, guidActivity: CPointer<*>?, guidObject: CPointer<*>?, guidTx: CPointer<*>?, objid: ULong): Int = checkHresult(abiIComObjectPoolEvents_5(ptr, pInfo, guidActivity, guidObject, guidTx, objid))
    fun OnObjPoolRecycleToTx(pInfo: CValuesRef<*>?, guidActivity: CValuesRef<*>?, guidObject: CValuesRef<*>?, guidTx: CValuesRef<*>?, objid: ULong): Int = memScoped { OnObjPoolRecycleToTx(pInfo?.getPointer(this), guidActivity?.getPointer(this), guidObject?.getPointer(this), guidTx?.getPointer(this), objid) }
    fun OnObjPoolGetFromTx(pInfo: CPointer<*>?, guidActivity: CPointer<*>?, guidObject: CPointer<*>?, guidTx: CPointer<*>?, objid: ULong): Int = checkHresult(abiIComObjectPoolEvents_6(ptr, pInfo, guidActivity, guidObject, guidTx, objid))
    fun OnObjPoolGetFromTx(pInfo: CValuesRef<*>?, guidActivity: CValuesRef<*>?, guidObject: CValuesRef<*>?, guidTx: CValuesRef<*>?, objid: ULong): Int = memScoped { OnObjPoolGetFromTx(pInfo?.getPointer(this), guidActivity?.getPointer(this), guidObject?.getPointer(this), guidTx?.getPointer(this), objid) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130adu, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)
    }
}

interface IComObjectPoolEventsImpl {
    fun OnObjPoolPutObject(pInfo: COpaquePointer?, guidObject: COpaquePointer?, nReason: Int, dwAvailable: UInt, oid: ULong): Int
    fun OnObjPoolGetObject(pInfo: COpaquePointer?, guidActivity: COpaquePointer?, guidObject: COpaquePointer?, dwAvailable: UInt, oid: ULong): Int
    fun OnObjPoolRecycleToTx(pInfo: COpaquePointer?, guidActivity: COpaquePointer?, guidObject: COpaquePointer?, guidTx: COpaquePointer?, objid: ULong): Int
    fun OnObjPoolGetFromTx(pInfo: COpaquePointer?, guidActivity: COpaquePointer?, guidObject: COpaquePointer?, guidTx: COpaquePointer?, objid: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130adu, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x683130adu, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: UInt, a4: ULong -> implemented(self) { (it as IComObjectPoolEventsImpl).OnObjPoolPutObject(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: ULong -> implemented(self) { (it as IComObjectPoolEventsImpl).OnObjPoolGetObject(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: ULong -> implemented(self) { (it as IComObjectPoolEventsImpl).OnObjPoolRecycleToTx(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: ULong -> implemented(self) { (it as IComObjectPoolEventsImpl).OnObjPoolGetFromTx(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIComObjectPoolEvents2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: ULong): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toLong())

private fun abiIComObjectPoolEvents2_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: ULong): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toLong())

private fun abiIComObjectPoolEvents2_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UInt, a4: UInt, a5: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt(), a4.toInt(), a5.toInt())

private fun abiIComObjectPoolEvents2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

private fun abiIComObjectPoolEvents2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), a4.toInt())

open class IComObjectPoolEvents2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnObjPoolCreateObject(pInfo: CPointer<*>?, guidObject: CPointer<*>?, dwObjsCreated: UInt, oid: ULong): Int = checkHresult(abiIComObjectPoolEvents2_3(ptr, pInfo, guidObject, dwObjsCreated, oid))
    fun OnObjPoolCreateObject(pInfo: CValuesRef<*>?, guidObject: CValuesRef<*>?, dwObjsCreated: UInt, oid: ULong): Int = memScoped { OnObjPoolCreateObject(pInfo?.getPointer(this), guidObject?.getPointer(this), dwObjsCreated, oid) }
    fun OnObjPoolDestroyObject(pInfo: CPointer<*>?, guidObject: CPointer<*>?, dwObjsCreated: UInt, oid: ULong): Int = checkHresult(abiIComObjectPoolEvents2_4(ptr, pInfo, guidObject, dwObjsCreated, oid))
    fun OnObjPoolDestroyObject(pInfo: CValuesRef<*>?, guidObject: CValuesRef<*>?, dwObjsCreated: UInt, oid: ULong): Int = memScoped { OnObjPoolDestroyObject(pInfo?.getPointer(this), guidObject?.getPointer(this), dwObjsCreated, oid) }
    fun OnObjPoolCreateDecision(pInfo: CPointer<*>?, dwThreadsWaiting: UInt, dwAvail: UInt, dwCreated: UInt, dwMin: UInt, dwMax: UInt): Int = checkHresult(abiIComObjectPoolEvents2_5(ptr, pInfo, dwThreadsWaiting, dwAvail, dwCreated, dwMin, dwMax))
    fun OnObjPoolCreateDecision(pInfo: CValuesRef<*>?, dwThreadsWaiting: UInt, dwAvail: UInt, dwCreated: UInt, dwMin: UInt, dwMax: UInt): Int = memScoped { OnObjPoolCreateDecision(pInfo?.getPointer(this), dwThreadsWaiting, dwAvail, dwCreated, dwMin, dwMax) }
    fun OnObjPoolTimeout(pInfo: CPointer<*>?, guidObject: CPointer<*>?, guidActivity: CPointer<*>?, dwTimeout: UInt): Int = checkHresult(abiIComObjectPoolEvents2_6(ptr, pInfo, guidObject, guidActivity, dwTimeout))
    fun OnObjPoolTimeout(pInfo: CValuesRef<*>?, guidObject: CValuesRef<*>?, guidActivity: CValuesRef<*>?, dwTimeout: UInt): Int = memScoped { OnObjPoolTimeout(pInfo?.getPointer(this), guidObject?.getPointer(this), guidActivity?.getPointer(this), dwTimeout) }
    fun OnObjPoolCreatePool(pInfo: CPointer<*>?, guidObject: CPointer<*>?, dwMin: UInt, dwMax: UInt, dwTimeout: UInt): Int = checkHresult(abiIComObjectPoolEvents2_7(ptr, pInfo, guidObject, dwMin, dwMax, dwTimeout))
    fun OnObjPoolCreatePool(pInfo: CValuesRef<*>?, guidObject: CValuesRef<*>?, dwMin: UInt, dwMax: UInt, dwTimeout: UInt): Int = memScoped { OnObjPoolCreatePool(pInfo?.getPointer(this), guidObject?.getPointer(this), dwMin, dwMax, dwTimeout) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130aeu, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)
    }
}

interface IComObjectPoolEvents2Impl {
    fun OnObjPoolCreateObject(pInfo: COpaquePointer?, guidObject: COpaquePointer?, dwObjsCreated: UInt, oid: ULong): Int
    fun OnObjPoolDestroyObject(pInfo: COpaquePointer?, guidObject: COpaquePointer?, dwObjsCreated: UInt, oid: ULong): Int
    fun OnObjPoolCreateDecision(pInfo: COpaquePointer?, dwThreadsWaiting: UInt, dwAvail: UInt, dwCreated: UInt, dwMin: UInt, dwMax: UInt): Int
    fun OnObjPoolTimeout(pInfo: COpaquePointer?, guidObject: COpaquePointer?, guidActivity: COpaquePointer?, dwTimeout: UInt): Int
    fun OnObjPoolCreatePool(pInfo: COpaquePointer?, guidObject: COpaquePointer?, dwMin: UInt, dwMax: UInt, dwTimeout: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130aeu, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x683130aeu, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: ULong -> implemented(self) { (it as IComObjectPoolEvents2Impl).OnObjPoolCreateObject(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: ULong -> implemented(self) { (it as IComObjectPoolEvents2Impl).OnObjPoolDestroyObject(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt, a4: UInt, a5: UInt -> implemented(self) { (it as IComObjectPoolEvents2Impl).OnObjPoolCreateDecision(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IComObjectPoolEvents2Impl).OnObjPoolTimeout(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: UInt -> implemented(self) { (it as IComObjectPoolEvents2Impl).OnObjPoolCreatePool(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIComQCEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2), address(a3), address(a4), a5)

private fun abiIComQCEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: ULong, a3: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toLong(), a3)

private fun abiIComQCEvents_5(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2), address(a3), a4)

private fun abiIComQCEvents_6(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2)

private fun abiIComQCEvents_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

private fun abiIComQCEvents_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIComQCEvents_9(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2), address(a3), a4)

open class IComQCEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnQCRecord(pInfo: CPointer<*>?, objid: ULong, szQueue: CPointer<*>?, guidMsgId: CPointer<*>?, guidWorkFlowId: CPointer<*>?, msmqhr: Int): Int = checkHresult(abiIComQCEvents_3(ptr, pInfo, objid, szQueue, guidMsgId, guidWorkFlowId, msmqhr))
    fun OnQCRecord(pInfo: CValuesRef<*>?, objid: ULong, szQueue: CValuesRef<*>?, guidMsgId: CValuesRef<*>?, guidWorkFlowId: CValuesRef<*>?, msmqhr: Int): Int = memScoped { OnQCRecord(pInfo?.getPointer(this), objid, szQueue?.getPointer(this), guidMsgId?.getPointer(this), guidWorkFlowId?.getPointer(this), msmqhr) }
    fun OnQCQueueOpen(pInfo: CPointer<*>?, szQueue: CPointer<*>?, QueueID: ULong, hr: Int): Int = checkHresult(abiIComQCEvents_4(ptr, pInfo, szQueue, QueueID, hr))
    fun OnQCQueueOpen(pInfo: CValuesRef<*>?, szQueue: CValuesRef<*>?, QueueID: ULong, hr: Int): Int = memScoped { OnQCQueueOpen(pInfo?.getPointer(this), szQueue?.getPointer(this), QueueID, hr) }
    fun OnQCReceive(pInfo: CPointer<*>?, QueueID: ULong, guidMsgId: CPointer<*>?, guidWorkFlowId: CPointer<*>?, hr: Int): Int = checkHresult(abiIComQCEvents_5(ptr, pInfo, QueueID, guidMsgId, guidWorkFlowId, hr))
    fun OnQCReceive(pInfo: CValuesRef<*>?, QueueID: ULong, guidMsgId: CValuesRef<*>?, guidWorkFlowId: CValuesRef<*>?, hr: Int): Int = memScoped { OnQCReceive(pInfo?.getPointer(this), QueueID, guidMsgId?.getPointer(this), guidWorkFlowId?.getPointer(this), hr) }
    fun OnQCReceiveFail(pInfo: CPointer<*>?, QueueID: ULong, msmqhr: Int): Int = checkHresult(abiIComQCEvents_6(ptr, pInfo, QueueID, msmqhr))
    fun OnQCReceiveFail(pInfo: CValuesRef<*>?, QueueID: ULong, msmqhr: Int): Int = memScoped { OnQCReceiveFail(pInfo?.getPointer(this), QueueID, msmqhr) }
    fun OnQCMoveToReTryQueue(pInfo: CPointer<*>?, guidMsgId: CPointer<*>?, guidWorkFlowId: CPointer<*>?, RetryIndex: UInt): Int = checkHresult(abiIComQCEvents_7(ptr, pInfo, guidMsgId, guidWorkFlowId, RetryIndex))
    fun OnQCMoveToReTryQueue(pInfo: CValuesRef<*>?, guidMsgId: CValuesRef<*>?, guidWorkFlowId: CValuesRef<*>?, RetryIndex: UInt): Int = memScoped { OnQCMoveToReTryQueue(pInfo?.getPointer(this), guidMsgId?.getPointer(this), guidWorkFlowId?.getPointer(this), RetryIndex) }
    fun OnQCMoveToDeadQueue(pInfo: CPointer<*>?, guidMsgId: CPointer<*>?, guidWorkFlowId: CPointer<*>?): Int = checkHresult(abiIComQCEvents_8(ptr, pInfo, guidMsgId, guidWorkFlowId))
    fun OnQCMoveToDeadQueue(pInfo: CValuesRef<*>?, guidMsgId: CValuesRef<*>?, guidWorkFlowId: CValuesRef<*>?): Int = memScoped { OnQCMoveToDeadQueue(pInfo?.getPointer(this), guidMsgId?.getPointer(this), guidWorkFlowId?.getPointer(this)) }
    fun OnQCPlayback(pInfo: CPointer<*>?, objid: ULong, guidMsgId: CPointer<*>?, guidWorkFlowId: CPointer<*>?, hr: Int): Int = checkHresult(abiIComQCEvents_9(ptr, pInfo, objid, guidMsgId, guidWorkFlowId, hr))
    fun OnQCPlayback(pInfo: CValuesRef<*>?, objid: ULong, guidMsgId: CValuesRef<*>?, guidWorkFlowId: CValuesRef<*>?, hr: Int): Int = memScoped { OnQCPlayback(pInfo?.getPointer(this), objid, guidMsgId?.getPointer(this), guidWorkFlowId?.getPointer(this), hr) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130b2u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)
    }
}

interface IComQCEventsImpl {
    fun OnQCRecord(pInfo: COpaquePointer?, objid: ULong, szQueue: COpaquePointer?, guidMsgId: COpaquePointer?, guidWorkFlowId: COpaquePointer?, msmqhr: Int): Int
    fun OnQCQueueOpen(pInfo: COpaquePointer?, szQueue: COpaquePointer?, QueueID: ULong, hr: Int): Int
    fun OnQCReceive(pInfo: COpaquePointer?, QueueID: ULong, guidMsgId: COpaquePointer?, guidWorkFlowId: COpaquePointer?, hr: Int): Int
    fun OnQCReceiveFail(pInfo: COpaquePointer?, QueueID: ULong, msmqhr: Int): Int
    fun OnQCMoveToReTryQueue(pInfo: COpaquePointer?, guidMsgId: COpaquePointer?, guidWorkFlowId: COpaquePointer?, RetryIndex: UInt): Int
    fun OnQCMoveToDeadQueue(pInfo: COpaquePointer?, guidMsgId: COpaquePointer?, guidWorkFlowId: COpaquePointer?): Int
    fun OnQCPlayback(pInfo: COpaquePointer?, objid: ULong, guidMsgId: COpaquePointer?, guidWorkFlowId: COpaquePointer?, hr: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130b2u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x683130b2u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: Int -> implemented(self) { (it as IComQCEventsImpl).OnQCRecord(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: ULong, a3: Int -> implemented(self) { (it as IComQCEventsImpl).OnQCQueueOpen(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int -> implemented(self) { (it as IComQCEventsImpl).OnQCReceive(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: Int -> implemented(self) { (it as IComQCEventsImpl).OnQCReceiveFail(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IComQCEventsImpl).OnQCMoveToReTryQueue(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IComQCEventsImpl).OnQCMoveToDeadQueue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int -> implemented(self) { (it as IComQCEventsImpl).OnQCPlayback(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIComResourceEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?, a3: ULong, a4: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2), a3.toLong(), a4)

private fun abiIComResourceEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?, a3: ULong, a4: Int, a5: UInt, a6: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2), a3.toLong(), a4, a5.toInt(), a6.toInt())

private fun abiIComResourceEvents_5(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?, a3: ULong): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2), a3.toLong())

private fun abiIComResourceEvents_6(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: Int, a3: CPointer<*>?, a4: ULong): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2, address(a3), a4.toLong())

private fun abiIComResourceEvents_7(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?, a3: ULong, a4: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2), a3.toLong(), a4)

open class IComResourceEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnResourceCreate(pInfo: CPointer<*>?, ObjectID: ULong, pszType: CPointer<*>?, resId: ULong, enlisted: Int): Int = checkHresult(abiIComResourceEvents_3(ptr, pInfo, ObjectID, pszType, resId, enlisted))
    fun OnResourceCreate(pInfo: CValuesRef<*>?, ObjectID: ULong, pszType: CValuesRef<*>?, resId: ULong, enlisted: Int): Int = memScoped { OnResourceCreate(pInfo?.getPointer(this), ObjectID, pszType?.getPointer(this), resId, enlisted) }
    fun OnResourceAllocate(pInfo: CPointer<*>?, ObjectID: ULong, pszType: CPointer<*>?, resId: ULong, enlisted: Int, NumRated: UInt, Rating: UInt): Int = checkHresult(abiIComResourceEvents_4(ptr, pInfo, ObjectID, pszType, resId, enlisted, NumRated, Rating))
    fun OnResourceAllocate(pInfo: CValuesRef<*>?, ObjectID: ULong, pszType: CValuesRef<*>?, resId: ULong, enlisted: Int, NumRated: UInt, Rating: UInt): Int = memScoped { OnResourceAllocate(pInfo?.getPointer(this), ObjectID, pszType?.getPointer(this), resId, enlisted, NumRated, Rating) }
    fun OnResourceRecycle(pInfo: CPointer<*>?, ObjectID: ULong, pszType: CPointer<*>?, resId: ULong): Int = checkHresult(abiIComResourceEvents_5(ptr, pInfo, ObjectID, pszType, resId))
    fun OnResourceRecycle(pInfo: CValuesRef<*>?, ObjectID: ULong, pszType: CValuesRef<*>?, resId: ULong): Int = memScoped { OnResourceRecycle(pInfo?.getPointer(this), ObjectID, pszType?.getPointer(this), resId) }
    fun OnResourceDestroy(pInfo: CPointer<*>?, ObjectID: ULong, hr: Int, pszType: CPointer<*>?, resId: ULong): Int = checkHresult(abiIComResourceEvents_6(ptr, pInfo, ObjectID, hr, pszType, resId))
    fun OnResourceDestroy(pInfo: CValuesRef<*>?, ObjectID: ULong, hr: Int, pszType: CValuesRef<*>?, resId: ULong): Int = memScoped { OnResourceDestroy(pInfo?.getPointer(this), ObjectID, hr, pszType?.getPointer(this), resId) }
    fun OnResourceTrack(pInfo: CPointer<*>?, ObjectID: ULong, pszType: CPointer<*>?, resId: ULong, enlisted: Int): Int = checkHresult(abiIComResourceEvents_7(ptr, pInfo, ObjectID, pszType, resId, enlisted))
    fun OnResourceTrack(pInfo: CValuesRef<*>?, ObjectID: ULong, pszType: CValuesRef<*>?, resId: ULong, enlisted: Int): Int = memScoped { OnResourceTrack(pInfo?.getPointer(this), ObjectID, pszType?.getPointer(this), resId, enlisted) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130abu, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)
    }
}

interface IComResourceEventsImpl {
    fun OnResourceCreate(pInfo: COpaquePointer?, ObjectID: ULong, pszType: COpaquePointer?, resId: ULong, enlisted: Int): Int
    fun OnResourceAllocate(pInfo: COpaquePointer?, ObjectID: ULong, pszType: COpaquePointer?, resId: ULong, enlisted: Int, NumRated: UInt, Rating: UInt): Int
    fun OnResourceRecycle(pInfo: COpaquePointer?, ObjectID: ULong, pszType: COpaquePointer?, resId: ULong): Int
    fun OnResourceDestroy(pInfo: COpaquePointer?, ObjectID: ULong, hr: Int, pszType: COpaquePointer?, resId: ULong): Int
    fun OnResourceTrack(pInfo: COpaquePointer?, ObjectID: ULong, pszType: COpaquePointer?, resId: ULong, enlisted: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130abu, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x683130abu, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: ULong, a4: Int -> implemented(self) { (it as IComResourceEventsImpl).OnResourceCreate(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: ULong, a4: Int, a5: UInt, a6: UInt -> implemented(self) { (it as IComResourceEventsImpl).OnResourceAllocate(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: ULong -> implemented(self) { (it as IComResourceEventsImpl).OnResourceRecycle(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: Int, a3: COpaquePointer?, a4: ULong -> implemented(self) { (it as IComResourceEventsImpl).OnResourceDestroy(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: ULong, a4: Int -> implemented(self) { (it as IComResourceEventsImpl).OnResourceTrack(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIComSecurityEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: ULong, a3: CPointer<*>?, a4: UInt, a5: UInt, a6: CPointer<*>?, a7: UInt, a8: CPointer<*>?, a9: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toLong(), address(a3), a4.toInt(), a5.toInt(), address(a6), a7.toInt(), address(a8), a9)

private fun abiIComSecurityEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: ULong, a3: CPointer<*>?, a4: UInt, a5: UInt, a6: CPointer<*>?, a7: UInt, a8: CPointer<*>?, a9: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toLong(), address(a3), a4.toInt(), a5.toInt(), address(a6), a7.toInt(), address(a8), a9)

open class IComSecurityEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnAuthenticate(pInfo: CPointer<*>?, guidActivity: CPointer<*>?, ObjectID: ULong, guidIID: CPointer<*>?, iMeth: UInt, cbByteOrig: UInt, pSidOriginalUser: CPointer<*>?, cbByteCur: UInt, pSidCurrentUser: CPointer<*>?, bCurrentUserInpersonatingInProc: Int): Int = checkHresult(abiIComSecurityEvents_3(ptr, pInfo, guidActivity, ObjectID, guidIID, iMeth, cbByteOrig, pSidOriginalUser, cbByteCur, pSidCurrentUser, bCurrentUserInpersonatingInProc))
    fun OnAuthenticate(pInfo: CValuesRef<*>?, guidActivity: CValuesRef<*>?, ObjectID: ULong, guidIID: CValuesRef<*>?, iMeth: UInt, cbByteOrig: UInt, pSidOriginalUser: CValuesRef<*>?, cbByteCur: UInt, pSidCurrentUser: CValuesRef<*>?, bCurrentUserInpersonatingInProc: Int): Int = memScoped { OnAuthenticate(pInfo?.getPointer(this), guidActivity?.getPointer(this), ObjectID, guidIID?.getPointer(this), iMeth, cbByteOrig, pSidOriginalUser?.getPointer(this), cbByteCur, pSidCurrentUser?.getPointer(this), bCurrentUserInpersonatingInProc) }
    fun OnAuthenticateFail(pInfo: CPointer<*>?, guidActivity: CPointer<*>?, ObjectID: ULong, guidIID: CPointer<*>?, iMeth: UInt, cbByteOrig: UInt, pSidOriginalUser: CPointer<*>?, cbByteCur: UInt, pSidCurrentUser: CPointer<*>?, bCurrentUserInpersonatingInProc: Int): Int = checkHresult(abiIComSecurityEvents_4(ptr, pInfo, guidActivity, ObjectID, guidIID, iMeth, cbByteOrig, pSidOriginalUser, cbByteCur, pSidCurrentUser, bCurrentUserInpersonatingInProc))
    fun OnAuthenticateFail(pInfo: CValuesRef<*>?, guidActivity: CValuesRef<*>?, ObjectID: ULong, guidIID: CValuesRef<*>?, iMeth: UInt, cbByteOrig: UInt, pSidOriginalUser: CValuesRef<*>?, cbByteCur: UInt, pSidCurrentUser: CValuesRef<*>?, bCurrentUserInpersonatingInProc: Int): Int = memScoped { OnAuthenticateFail(pInfo?.getPointer(this), guidActivity?.getPointer(this), ObjectID, guidIID?.getPointer(this), iMeth, cbByteOrig, pSidOriginalUser?.getPointer(this), cbByteCur, pSidCurrentUser?.getPointer(this), bCurrentUserInpersonatingInProc) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130acu, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)
    }
}

interface IComSecurityEventsImpl {
    fun OnAuthenticate(pInfo: COpaquePointer?, guidActivity: COpaquePointer?, ObjectID: ULong, guidIID: COpaquePointer?, iMeth: UInt, cbByteOrig: UInt, pSidOriginalUser: COpaquePointer?, cbByteCur: UInt, pSidCurrentUser: COpaquePointer?, bCurrentUserInpersonatingInProc: Int): Int
    fun OnAuthenticateFail(pInfo: COpaquePointer?, guidActivity: COpaquePointer?, ObjectID: ULong, guidIID: COpaquePointer?, iMeth: UInt, cbByteOrig: UInt, pSidOriginalUser: COpaquePointer?, cbByteCur: UInt, pSidCurrentUser: COpaquePointer?, bCurrentUserInpersonatingInProc: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130acu, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x683130acu, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: ULong, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer?, a9: Int -> implemented(self) { (it as IComSecurityEventsImpl).OnAuthenticate(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: ULong, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer?, a9: Int -> implemented(self) { (it as IComSecurityEventsImpl).OnAuthenticateFail(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
            ))
        }
    }
}

private fun abiIComStaThreadPoolKnobs_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIComStaThreadPoolKnobs_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComStaThreadPoolKnobs_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIComStaThreadPoolKnobs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComStaThreadPoolKnobs_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIComStaThreadPoolKnobs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComStaThreadPoolKnobs_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIComStaThreadPoolKnobs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComStaThreadPoolKnobs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComStaThreadPoolKnobs_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComStaThreadPoolKnobs_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IComStaThreadPoolKnobs(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetMinThreadCount(minThreads: UInt): Int = checkHresult(abiIComStaThreadPoolKnobs_3(ptr, minThreads))
    fun GetMinThreadCount(minThreads: CPointer<*>?): Int = checkHresult(abiIComStaThreadPoolKnobs_4(ptr, minThreads))
    fun GetMinThreadCount(minThreads: CValuesRef<*>?): Int = memScoped { GetMinThreadCount(minThreads?.getPointer(this)) }
    fun SetMaxThreadCount(maxThreads: UInt): Int = checkHresult(abiIComStaThreadPoolKnobs_5(ptr, maxThreads))
    fun GetMaxThreadCount(maxThreads: CPointer<*>?): Int = checkHresult(abiIComStaThreadPoolKnobs_6(ptr, maxThreads))
    fun GetMaxThreadCount(maxThreads: CValuesRef<*>?): Int = memScoped { GetMaxThreadCount(maxThreads?.getPointer(this)) }
    fun SetActivityPerThread(activitiesPerThread: UInt): Int = checkHresult(abiIComStaThreadPoolKnobs_7(ptr, activitiesPerThread))
    fun GetActivityPerThread(activitiesPerThread: CPointer<*>?): Int = checkHresult(abiIComStaThreadPoolKnobs_8(ptr, activitiesPerThread))
    fun GetActivityPerThread(activitiesPerThread: CValuesRef<*>?): Int = memScoped { GetActivityPerThread(activitiesPerThread?.getPointer(this)) }
    fun SetActivityRatio(activityRatio: Double): Int = checkHresult(abiIComStaThreadPoolKnobs_9(ptr, activityRatio))
    fun GetActivityRatio(activityRatio: CPointer<*>?): Int = checkHresult(abiIComStaThreadPoolKnobs_10(ptr, activityRatio))
    fun GetActivityRatio(activityRatio: CValuesRef<*>?): Int = memScoped { GetActivityRatio(activityRatio?.getPointer(this)) }
    fun GetThreadCount(pdwThreads: CPointer<*>?): Int = checkHresult(abiIComStaThreadPoolKnobs_11(ptr, pdwThreads))
    fun GetThreadCount(pdwThreads: CValuesRef<*>?): Int = memScoped { GetThreadCount(pdwThreads?.getPointer(this)) }
    fun GetQueueDepth(pdwQDepth: CPointer<*>?): Int = checkHresult(abiIComStaThreadPoolKnobs_12(ptr, pdwQDepth))
    fun GetQueueDepth(pdwQDepth: CValuesRef<*>?): Int = memScoped { GetQueueDepth(pdwQDepth?.getPointer(this)) }
    fun SetQueueDepth(dwQDepth: Int): Int = checkHresult(abiIComStaThreadPoolKnobs_13(ptr, dwQDepth))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x324b64fau, 0x33b6u, 0x11d2u, 0x98b700c04f8ee1c4uL)
    }
}

interface IComStaThreadPoolKnobsImpl {
    fun SetMinThreadCount(minThreads: UInt): Int
    fun GetMinThreadCount(minThreads: COpaquePointer?): Int
    fun SetMaxThreadCount(maxThreads: UInt): Int
    fun GetMaxThreadCount(maxThreads: COpaquePointer?): Int
    fun SetActivityPerThread(activitiesPerThread: UInt): Int
    fun GetActivityPerThread(activitiesPerThread: COpaquePointer?): Int
    fun SetActivityRatio(activityRatio: Double): Int
    fun GetActivityRatio(activityRatio: COpaquePointer?): Int
    fun GetThreadCount(pdwThreads: COpaquePointer?): Int
    fun GetQueueDepth(pdwQDepth: COpaquePointer?): Int
    fun SetQueueDepth(dwQDepth: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x324b64fau, 0x33b6u, 0x11d2u, 0x98b700c04f8ee1c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x324b64fau, 0x33b6u, 0x11d2u, 0x98b700c04f8ee1c4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IComStaThreadPoolKnobsImpl).SetMinThreadCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComStaThreadPoolKnobsImpl).GetMinThreadCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IComStaThreadPoolKnobsImpl).SetMaxThreadCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComStaThreadPoolKnobsImpl).GetMaxThreadCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IComStaThreadPoolKnobsImpl).SetActivityPerThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComStaThreadPoolKnobsImpl).GetActivityPerThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IComStaThreadPoolKnobsImpl).SetActivityRatio(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComStaThreadPoolKnobsImpl).GetActivityRatio(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComStaThreadPoolKnobsImpl).GetThreadCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComStaThreadPoolKnobsImpl).GetQueueDepth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IComStaThreadPoolKnobsImpl).SetQueueDepth(a0) } },
            ))
        }
    }
}

private fun abiIComStaThreadPoolKnobs2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComStaThreadPoolKnobs2_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIComStaThreadPoolKnobs2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComStaThreadPoolKnobs2_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIComStaThreadPoolKnobs2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComStaThreadPoolKnobs2_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIComStaThreadPoolKnobs2_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComStaThreadPoolKnobs2_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIComStaThreadPoolKnobs2_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComStaThreadPoolKnobs2_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IComStaThreadPoolKnobs2(ptr: COpaquePointer) : IComStaThreadPoolKnobs(ptr) {
    fun GetMaxCPULoad(pdwLoad: CPointer<*>?): Int = checkHresult(abiIComStaThreadPoolKnobs2_14(ptr, pdwLoad))
    fun GetMaxCPULoad(pdwLoad: CValuesRef<*>?): Int = memScoped { GetMaxCPULoad(pdwLoad?.getPointer(this)) }
    fun SetMaxCPULoad(pdwLoad: Int): Int = checkHresult(abiIComStaThreadPoolKnobs2_15(ptr, pdwLoad))
    fun GetCPUMetricEnabled(pbMetricEnabled: CPointer<*>?): Int = checkHresult(abiIComStaThreadPoolKnobs2_16(ptr, pbMetricEnabled))
    fun GetCPUMetricEnabled(pbMetricEnabled: CValuesRef<*>?): Int = memScoped { GetCPUMetricEnabled(pbMetricEnabled?.getPointer(this)) }
    fun SetCPUMetricEnabled(bMetricEnabled: Int): Int = checkHresult(abiIComStaThreadPoolKnobs2_17(ptr, bMetricEnabled))
    fun GetCreateThreadsAggressively(pbMetricEnabled: CPointer<*>?): Int = checkHresult(abiIComStaThreadPoolKnobs2_18(ptr, pbMetricEnabled))
    fun GetCreateThreadsAggressively(pbMetricEnabled: CValuesRef<*>?): Int = memScoped { GetCreateThreadsAggressively(pbMetricEnabled?.getPointer(this)) }
    fun SetCreateThreadsAggressively(bMetricEnabled: Int): Int = checkHresult(abiIComStaThreadPoolKnobs2_19(ptr, bMetricEnabled))
    fun GetMaxCSR(pdwCSR: CPointer<*>?): Int = checkHresult(abiIComStaThreadPoolKnobs2_20(ptr, pdwCSR))
    fun GetMaxCSR(pdwCSR: CValuesRef<*>?): Int = memScoped { GetMaxCSR(pdwCSR?.getPointer(this)) }
    fun SetMaxCSR(dwCSR: Int): Int = checkHresult(abiIComStaThreadPoolKnobs2_21(ptr, dwCSR))
    fun GetWaitTimeForThreadCleanup(pdwThreadCleanupWaitTime: CPointer<*>?): Int = checkHresult(abiIComStaThreadPoolKnobs2_22(ptr, pdwThreadCleanupWaitTime))
    fun GetWaitTimeForThreadCleanup(pdwThreadCleanupWaitTime: CValuesRef<*>?): Int = memScoped { GetWaitTimeForThreadCleanup(pdwThreadCleanupWaitTime?.getPointer(this)) }
    fun SetWaitTimeForThreadCleanup(dwThreadCleanupWaitTime: Int): Int = checkHresult(abiIComStaThreadPoolKnobs2_23(ptr, dwThreadCleanupWaitTime))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73707523u, 0xff9au, 0x4974u, 0xbf842108dc213740uL)
    }
}

interface IComStaThreadPoolKnobs2Impl : IComStaThreadPoolKnobsImpl {
    fun GetMaxCPULoad(pdwLoad: COpaquePointer?): Int
    fun SetMaxCPULoad(pdwLoad: Int): Int
    fun GetCPUMetricEnabled(pbMetricEnabled: COpaquePointer?): Int
    fun SetCPUMetricEnabled(bMetricEnabled: Int): Int
    fun GetCreateThreadsAggressively(pbMetricEnabled: COpaquePointer?): Int
    fun SetCreateThreadsAggressively(bMetricEnabled: Int): Int
    fun GetMaxCSR(pdwCSR: COpaquePointer?): Int
    fun SetMaxCSR(dwCSR: Int): Int
    fun GetWaitTimeForThreadCleanup(pdwThreadCleanupWaitTime: COpaquePointer?): Int
    fun SetWaitTimeForThreadCleanup(dwThreadCleanupWaitTime: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73707523u, 0xff9au, 0x4974u, 0xbf842108dc213740uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x73707523u, 0xff9au, 0x4974u, 0xbf842108dc213740uL), guidOf(0x324b64fau, 0x33b6u, 0x11d2u, 0x98b700c04f8ee1c4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IComStaThreadPoolKnobs2Impl).SetMinThreadCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComStaThreadPoolKnobs2Impl).GetMinThreadCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IComStaThreadPoolKnobs2Impl).SetMaxThreadCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComStaThreadPoolKnobs2Impl).GetMaxThreadCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IComStaThreadPoolKnobs2Impl).SetActivityPerThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComStaThreadPoolKnobs2Impl).GetActivityPerThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IComStaThreadPoolKnobs2Impl).SetActivityRatio(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComStaThreadPoolKnobs2Impl).GetActivityRatio(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComStaThreadPoolKnobs2Impl).GetThreadCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComStaThreadPoolKnobs2Impl).GetQueueDepth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IComStaThreadPoolKnobs2Impl).SetQueueDepth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComStaThreadPoolKnobs2Impl).GetMaxCPULoad(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IComStaThreadPoolKnobs2Impl).SetMaxCPULoad(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComStaThreadPoolKnobs2Impl).GetCPUMetricEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IComStaThreadPoolKnobs2Impl).SetCPUMetricEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComStaThreadPoolKnobs2Impl).GetCreateThreadsAggressively(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IComStaThreadPoolKnobs2Impl).SetCreateThreadsAggressively(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComStaThreadPoolKnobs2Impl).GetMaxCSR(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IComStaThreadPoolKnobs2Impl).SetMaxCSR(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComStaThreadPoolKnobs2Impl).GetWaitTimeForThreadCleanup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IComStaThreadPoolKnobs2Impl).SetWaitTimeForThreadCleanup(a0) } },
            ))
        }
    }
}

private fun abiIComThreadEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: UInt, a3: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toInt(), a3.toInt())

private fun abiIComThreadEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: UInt, a3: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toInt(), a3.toInt())

private fun abiIComThreadEvents_5(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: ULong, a3: UInt, a4: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toLong(), a3.toInt(), a4.toInt())

private fun abiIComThreadEvents_6(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: ULong, a3: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toLong(), a3.toInt())

private fun abiIComThreadEvents_7(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: ULong, a3: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toLong(), a3.toInt())

private fun abiIComThreadEvents_8(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: ULong): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toLong())

private fun abiIComThreadEvents_9(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: ULong, a3: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toLong(), a3.toInt())

private fun abiIComThreadEvents_10(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: ULong, a3: UInt, a4: ULong): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toLong(), a3.toInt(), a4.toLong())

private fun abiIComThreadEvents_11(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: ULong, a3: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toLong(), a3.toInt())

private fun abiIComThreadEvents_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: ULong): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toLong())

private fun abiIComThreadEvents_13(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong())

open class IComThreadEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnThreadStart(pInfo: CPointer<*>?, ThreadID: ULong, dwThread: UInt, dwTheadCnt: UInt): Int = checkHresult(abiIComThreadEvents_3(ptr, pInfo, ThreadID, dwThread, dwTheadCnt))
    fun OnThreadStart(pInfo: CValuesRef<*>?, ThreadID: ULong, dwThread: UInt, dwTheadCnt: UInt): Int = memScoped { OnThreadStart(pInfo?.getPointer(this), ThreadID, dwThread, dwTheadCnt) }
    fun OnThreadTerminate(pInfo: CPointer<*>?, ThreadID: ULong, dwThread: UInt, dwTheadCnt: UInt): Int = checkHresult(abiIComThreadEvents_4(ptr, pInfo, ThreadID, dwThread, dwTheadCnt))
    fun OnThreadTerminate(pInfo: CValuesRef<*>?, ThreadID: ULong, dwThread: UInt, dwTheadCnt: UInt): Int = memScoped { OnThreadTerminate(pInfo?.getPointer(this), ThreadID, dwThread, dwTheadCnt) }
    fun OnThreadBindToApartment(pInfo: CPointer<*>?, ThreadID: ULong, AptID: ULong, dwActCnt: UInt, dwLowCnt: UInt): Int = checkHresult(abiIComThreadEvents_5(ptr, pInfo, ThreadID, AptID, dwActCnt, dwLowCnt))
    fun OnThreadBindToApartment(pInfo: CValuesRef<*>?, ThreadID: ULong, AptID: ULong, dwActCnt: UInt, dwLowCnt: UInt): Int = memScoped { OnThreadBindToApartment(pInfo?.getPointer(this), ThreadID, AptID, dwActCnt, dwLowCnt) }
    fun OnThreadUnBind(pInfo: CPointer<*>?, ThreadID: ULong, AptID: ULong, dwActCnt: UInt): Int = checkHresult(abiIComThreadEvents_6(ptr, pInfo, ThreadID, AptID, dwActCnt))
    fun OnThreadUnBind(pInfo: CValuesRef<*>?, ThreadID: ULong, AptID: ULong, dwActCnt: UInt): Int = memScoped { OnThreadUnBind(pInfo?.getPointer(this), ThreadID, AptID, dwActCnt) }
    fun OnThreadWorkEnque(pInfo: CPointer<*>?, ThreadID: ULong, MsgWorkID: ULong, QueueLen: UInt): Int = checkHresult(abiIComThreadEvents_7(ptr, pInfo, ThreadID, MsgWorkID, QueueLen))
    fun OnThreadWorkEnque(pInfo: CValuesRef<*>?, ThreadID: ULong, MsgWorkID: ULong, QueueLen: UInt): Int = memScoped { OnThreadWorkEnque(pInfo?.getPointer(this), ThreadID, MsgWorkID, QueueLen) }
    fun OnThreadWorkPrivate(pInfo: CPointer<*>?, ThreadID: ULong, MsgWorkID: ULong): Int = checkHresult(abiIComThreadEvents_8(ptr, pInfo, ThreadID, MsgWorkID))
    fun OnThreadWorkPrivate(pInfo: CValuesRef<*>?, ThreadID: ULong, MsgWorkID: ULong): Int = memScoped { OnThreadWorkPrivate(pInfo?.getPointer(this), ThreadID, MsgWorkID) }
    fun OnThreadWorkPublic(pInfo: CPointer<*>?, ThreadID: ULong, MsgWorkID: ULong, QueueLen: UInt): Int = checkHresult(abiIComThreadEvents_9(ptr, pInfo, ThreadID, MsgWorkID, QueueLen))
    fun OnThreadWorkPublic(pInfo: CValuesRef<*>?, ThreadID: ULong, MsgWorkID: ULong, QueueLen: UInt): Int = memScoped { OnThreadWorkPublic(pInfo?.getPointer(this), ThreadID, MsgWorkID, QueueLen) }
    fun OnThreadWorkRedirect(pInfo: CPointer<*>?, ThreadID: ULong, MsgWorkID: ULong, QueueLen: UInt, ThreadNum: ULong): Int = checkHresult(abiIComThreadEvents_10(ptr, pInfo, ThreadID, MsgWorkID, QueueLen, ThreadNum))
    fun OnThreadWorkRedirect(pInfo: CValuesRef<*>?, ThreadID: ULong, MsgWorkID: ULong, QueueLen: UInt, ThreadNum: ULong): Int = memScoped { OnThreadWorkRedirect(pInfo?.getPointer(this), ThreadID, MsgWorkID, QueueLen, ThreadNum) }
    fun OnThreadWorkReject(pInfo: CPointer<*>?, ThreadID: ULong, MsgWorkID: ULong, QueueLen: UInt): Int = checkHresult(abiIComThreadEvents_11(ptr, pInfo, ThreadID, MsgWorkID, QueueLen))
    fun OnThreadWorkReject(pInfo: CValuesRef<*>?, ThreadID: ULong, MsgWorkID: ULong, QueueLen: UInt): Int = memScoped { OnThreadWorkReject(pInfo?.getPointer(this), ThreadID, MsgWorkID, QueueLen) }
    fun OnThreadAssignApartment(pInfo: CPointer<*>?, guidActivity: CPointer<*>?, AptID: ULong): Int = checkHresult(abiIComThreadEvents_12(ptr, pInfo, guidActivity, AptID))
    fun OnThreadAssignApartment(pInfo: CValuesRef<*>?, guidActivity: CValuesRef<*>?, AptID: ULong): Int = memScoped { OnThreadAssignApartment(pInfo?.getPointer(this), guidActivity?.getPointer(this), AptID) }
    fun OnThreadUnassignApartment(pInfo: CPointer<*>?, AptID: ULong): Int = checkHresult(abiIComThreadEvents_13(ptr, pInfo, AptID))
    fun OnThreadUnassignApartment(pInfo: CValuesRef<*>?, AptID: ULong): Int = memScoped { OnThreadUnassignApartment(pInfo?.getPointer(this), AptID) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130a5u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)
    }
}

interface IComThreadEventsImpl {
    fun OnThreadStart(pInfo: COpaquePointer?, ThreadID: ULong, dwThread: UInt, dwTheadCnt: UInt): Int
    fun OnThreadTerminate(pInfo: COpaquePointer?, ThreadID: ULong, dwThread: UInt, dwTheadCnt: UInt): Int
    fun OnThreadBindToApartment(pInfo: COpaquePointer?, ThreadID: ULong, AptID: ULong, dwActCnt: UInt, dwLowCnt: UInt): Int
    fun OnThreadUnBind(pInfo: COpaquePointer?, ThreadID: ULong, AptID: ULong, dwActCnt: UInt): Int
    fun OnThreadWorkEnque(pInfo: COpaquePointer?, ThreadID: ULong, MsgWorkID: ULong, QueueLen: UInt): Int
    fun OnThreadWorkPrivate(pInfo: COpaquePointer?, ThreadID: ULong, MsgWorkID: ULong): Int
    fun OnThreadWorkPublic(pInfo: COpaquePointer?, ThreadID: ULong, MsgWorkID: ULong, QueueLen: UInt): Int
    fun OnThreadWorkRedirect(pInfo: COpaquePointer?, ThreadID: ULong, MsgWorkID: ULong, QueueLen: UInt, ThreadNum: ULong): Int
    fun OnThreadWorkReject(pInfo: COpaquePointer?, ThreadID: ULong, MsgWorkID: ULong, QueueLen: UInt): Int
    fun OnThreadAssignApartment(pInfo: COpaquePointer?, guidActivity: COpaquePointer?, AptID: ULong): Int
    fun OnThreadUnassignApartment(pInfo: COpaquePointer?, AptID: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130a5u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x683130a5u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: UInt, a3: UInt -> implemented(self) { (it as IComThreadEventsImpl).OnThreadStart(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: UInt, a3: UInt -> implemented(self) { (it as IComThreadEventsImpl).OnThreadTerminate(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: ULong, a3: UInt, a4: UInt -> implemented(self) { (it as IComThreadEventsImpl).OnThreadBindToApartment(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: ULong, a3: UInt -> implemented(self) { (it as IComThreadEventsImpl).OnThreadUnBind(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: ULong, a3: UInt -> implemented(self) { (it as IComThreadEventsImpl).OnThreadWorkEnque(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: ULong -> implemented(self) { (it as IComThreadEventsImpl).OnThreadWorkPrivate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: ULong, a3: UInt -> implemented(self) { (it as IComThreadEventsImpl).OnThreadWorkPublic(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: ULong, a3: UInt, a4: ULong -> implemented(self) { (it as IComThreadEventsImpl).OnThreadWorkRedirect(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: ULong, a3: UInt -> implemented(self) { (it as IComThreadEventsImpl).OnThreadWorkReject(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: ULong -> implemented(self) { (it as IComThreadEventsImpl).OnThreadAssignApartment(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong -> implemented(self) { (it as IComThreadEventsImpl).OnThreadUnassignApartment(a0, a1) } },
            ))
        }
    }
}

private fun abiIComTrackingInfoCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComTrackingInfoCollection_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComTrackingInfoCollection_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IComTrackingInfoCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Type(pType: CPointer<*>?): Int = checkHresult(abiIComTrackingInfoCollection_3(ptr, pType))
    fun Type(pType: CValuesRef<*>?): Int = memScoped { Type(pType?.getPointer(this)) }
    fun Count(pCount: CPointer<*>?): Int = checkHresult(abiIComTrackingInfoCollection_4(ptr, pCount))
    fun Count(pCount: CValuesRef<*>?): Int = memScoped { Count(pCount?.getPointer(this)) }
    fun Item(ulIndex: UInt, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIComTrackingInfoCollection_5(ptr, ulIndex, riid, ppv))
    fun Item(ulIndex: UInt, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { Item(ulIndex, riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc266c677u, 0xc9adu, 0x49abu, 0x9fd9d9661078588auL)
    }
}

interface IComTrackingInfoCollectionImpl {
    fun Type(pType: COpaquePointer?): Int
    fun Count(pCount: COpaquePointer?): Int
    fun Item(ulIndex: UInt, riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc266c677u, 0xc9adu, 0x49abu, 0x9fd9d9661078588auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc266c677u, 0xc9adu, 0x49abu, 0x9fd9d9661078588auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComTrackingInfoCollectionImpl).Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComTrackingInfoCollectionImpl).Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IComTrackingInfoCollectionImpl).Item(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIComTrackingInfoEvents_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IComTrackingInfoEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnNewTrackingInfo(pToplevelCollection: CPointer<*>?): Int = checkHresult(abiIComTrackingInfoEvents_3(ptr, pToplevelCollection))
    fun OnNewTrackingInfo(pToplevelCollection: CValuesRef<*>?): Int = memScoped { OnNewTrackingInfo(pToplevelCollection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e6cdcc9u, 0xfb25u, 0x4fd5u, 0x9cc5c9f4b6559cecuL)
    }
}

interface IComTrackingInfoEventsImpl {
    fun OnNewTrackingInfo(pToplevelCollection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e6cdcc9u, 0xfb25u, 0x4fd5u, 0x9cc5c9f4b6559cecuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4e6cdcc9u, 0xfb25u, 0x4fd5u, 0x9cc5c9f4b6559cecuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComTrackingInfoEventsImpl).OnNewTrackingInfo(a0) } },
            ))
        }
    }
}

private fun abiIComTrackingInfoObject_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IComTrackingInfoObject(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetValue(szPropertyName: CPointer<*>?, pvarOut: CPointer<*>?): Int = checkHresult(abiIComTrackingInfoObject_3(ptr, szPropertyName, pvarOut))
    fun GetValue(szPropertyName: CValuesRef<*>?, pvarOut: CValuesRef<*>?): Int = memScoped { GetValue(szPropertyName?.getPointer(this), pvarOut?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x116e42c5u, 0xd8b1u, 0x47bfu, 0xab1ec895ed3e2372uL)
    }
}

interface IComTrackingInfoObjectImpl {
    fun GetValue(szPropertyName: COpaquePointer?, pvarOut: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x116e42c5u, 0xd8b1u, 0x47bfu, 0xab1ec895ed3e2372uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x116e42c5u, 0xd8b1u, 0x47bfu, 0xab1ec895ed3e2372uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IComTrackingInfoObjectImpl).GetValue(a0, a1) } },
            ))
        }
    }
}

private fun abiIComTrackingInfoProperties_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComTrackingInfoProperties_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IComTrackingInfoProperties(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun PropCount(pCount: CPointer<*>?): Int = checkHresult(abiIComTrackingInfoProperties_3(ptr, pCount))
    fun PropCount(pCount: CValuesRef<*>?): Int = memScoped { PropCount(pCount?.getPointer(this)) }
    fun GetPropName(ulIndex: UInt, ppszPropName: CPointer<*>?): Int = checkHresult(abiIComTrackingInfoProperties_4(ptr, ulIndex, ppszPropName))
    fun GetPropName(ulIndex: UInt, ppszPropName: CValuesRef<*>?): Int = memScoped { GetPropName(ulIndex, ppszPropName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x789b42beu, 0x6f6bu, 0x443au, 0x898e67abf390aa14uL)
    }
}

interface IComTrackingInfoPropertiesImpl {
    fun PropCount(pCount: COpaquePointer?): Int
    fun GetPropName(ulIndex: UInt, ppszPropName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x789b42beu, 0x6f6bu, 0x443au, 0x898e67abf390aa14uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x789b42beu, 0x6f6bu, 0x443au, 0x898e67abf390aa14uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComTrackingInfoPropertiesImpl).PropCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IComTrackingInfoPropertiesImpl).GetPropName(a0, a1) } },
            ))
        }
    }
}

private fun abiIComTransaction2Events_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, a4)

private fun abiIComTransaction2Events_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIComTransaction2Events_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIComTransaction2Events_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IComTransaction2Events(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnTransactionStart2(pInfo: CPointer<*>?, guidTx: CPointer<*>?, tsid: CPointer<*>?, fRoot: Int, nIsolationLevel: Int): Int = checkHresult(abiIComTransaction2Events_3(ptr, pInfo, guidTx, tsid, fRoot, nIsolationLevel))
    fun OnTransactionStart2(pInfo: CValuesRef<*>?, guidTx: CValuesRef<*>?, tsid: CValuesRef<*>?, fRoot: Int, nIsolationLevel: Int): Int = memScoped { OnTransactionStart2(pInfo?.getPointer(this), guidTx?.getPointer(this), tsid?.getPointer(this), fRoot, nIsolationLevel) }
    fun OnTransactionPrepare2(pInfo: CPointer<*>?, guidTx: CPointer<*>?, fVoteYes: Int): Int = checkHresult(abiIComTransaction2Events_4(ptr, pInfo, guidTx, fVoteYes))
    fun OnTransactionPrepare2(pInfo: CValuesRef<*>?, guidTx: CValuesRef<*>?, fVoteYes: Int): Int = memScoped { OnTransactionPrepare2(pInfo?.getPointer(this), guidTx?.getPointer(this), fVoteYes) }
    fun OnTransactionAbort2(pInfo: CPointer<*>?, guidTx: CPointer<*>?): Int = checkHresult(abiIComTransaction2Events_5(ptr, pInfo, guidTx))
    fun OnTransactionAbort2(pInfo: CValuesRef<*>?, guidTx: CValuesRef<*>?): Int = memScoped { OnTransactionAbort2(pInfo?.getPointer(this), guidTx?.getPointer(this)) }
    fun OnTransactionCommit2(pInfo: CPointer<*>?, guidTx: CPointer<*>?): Int = checkHresult(abiIComTransaction2Events_6(ptr, pInfo, guidTx))
    fun OnTransactionCommit2(pInfo: CValuesRef<*>?, guidTx: CValuesRef<*>?): Int = memScoped { OnTransactionCommit2(pInfo?.getPointer(this), guidTx?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa136f62au, 0x2f94u, 0x4288u, 0x86e0d8a1fa4c0299uL)
    }
}

interface IComTransaction2EventsImpl {
    fun OnTransactionStart2(pInfo: COpaquePointer?, guidTx: COpaquePointer?, tsid: COpaquePointer?, fRoot: Int, nIsolationLevel: Int): Int
    fun OnTransactionPrepare2(pInfo: COpaquePointer?, guidTx: COpaquePointer?, fVoteYes: Int): Int
    fun OnTransactionAbort2(pInfo: COpaquePointer?, guidTx: COpaquePointer?): Int
    fun OnTransactionCommit2(pInfo: COpaquePointer?, guidTx: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa136f62au, 0x2f94u, 0x4288u, 0x86e0d8a1fa4c0299uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa136f62au, 0x2f94u, 0x4288u, 0x86e0d8a1fa4c0299uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: Int -> implemented(self) { (it as IComTransaction2EventsImpl).OnTransactionStart2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IComTransaction2EventsImpl).OnTransactionPrepare2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IComTransaction2EventsImpl).OnTransactionAbort2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IComTransaction2EventsImpl).OnTransactionCommit2(a0, a1) } },
            ))
        }
    }
}

private fun abiIComTransactionEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3)

private fun abiIComTransactionEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIComTransactionEvents_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIComTransactionEvents_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IComTransactionEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnTransactionStart(pInfo: CPointer<*>?, guidTx: CPointer<*>?, tsid: CPointer<*>?, fRoot: Int): Int = checkHresult(abiIComTransactionEvents_3(ptr, pInfo, guidTx, tsid, fRoot))
    fun OnTransactionStart(pInfo: CValuesRef<*>?, guidTx: CValuesRef<*>?, tsid: CValuesRef<*>?, fRoot: Int): Int = memScoped { OnTransactionStart(pInfo?.getPointer(this), guidTx?.getPointer(this), tsid?.getPointer(this), fRoot) }
    fun OnTransactionPrepare(pInfo: CPointer<*>?, guidTx: CPointer<*>?, fVoteYes: Int): Int = checkHresult(abiIComTransactionEvents_4(ptr, pInfo, guidTx, fVoteYes))
    fun OnTransactionPrepare(pInfo: CValuesRef<*>?, guidTx: CValuesRef<*>?, fVoteYes: Int): Int = memScoped { OnTransactionPrepare(pInfo?.getPointer(this), guidTx?.getPointer(this), fVoteYes) }
    fun OnTransactionAbort(pInfo: CPointer<*>?, guidTx: CPointer<*>?): Int = checkHresult(abiIComTransactionEvents_5(ptr, pInfo, guidTx))
    fun OnTransactionAbort(pInfo: CValuesRef<*>?, guidTx: CValuesRef<*>?): Int = memScoped { OnTransactionAbort(pInfo?.getPointer(this), guidTx?.getPointer(this)) }
    fun OnTransactionCommit(pInfo: CPointer<*>?, guidTx: CPointer<*>?): Int = checkHresult(abiIComTransactionEvents_6(ptr, pInfo, guidTx))
    fun OnTransactionCommit(pInfo: CValuesRef<*>?, guidTx: CValuesRef<*>?): Int = memScoped { OnTransactionCommit(pInfo?.getPointer(this), guidTx?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130a8u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)
    }
}

interface IComTransactionEventsImpl {
    fun OnTransactionStart(pInfo: COpaquePointer?, guidTx: COpaquePointer?, tsid: COpaquePointer?, fRoot: Int): Int
    fun OnTransactionPrepare(pInfo: COpaquePointer?, guidTx: COpaquePointer?, fVoteYes: Int): Int
    fun OnTransactionAbort(pInfo: COpaquePointer?, guidTx: COpaquePointer?): Int
    fun OnTransactionCommit(pInfo: COpaquePointer?, guidTx: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130a8u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x683130a8u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IComTransactionEventsImpl).OnTransactionStart(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IComTransactionEventsImpl).OnTransactionPrepare(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IComTransactionEventsImpl).OnTransactionAbort(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IComTransactionEventsImpl).OnTransactionCommit(a0, a1) } },
            ))
        }
    }
}

private fun abiIComUserEvent_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IComUserEvent(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnUserEvent(pInfo: CPointer<*>?, pvarEvent: CPointer<*>?): Int = checkHresult(abiIComUserEvent_3(ptr, pInfo, pvarEvent))
    fun OnUserEvent(pInfo: CValuesRef<*>?, pvarEvent: CValuesRef<*>?): Int = memScoped { OnUserEvent(pInfo?.getPointer(this), pvarEvent?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130a4u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)
    }
}

interface IComUserEventImpl {
    fun OnUserEvent(pInfo: COpaquePointer?, pvarEvent: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130a4u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x683130a4u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IComUserEventImpl).OnUserEvent(a0, a1) } },
            ))
        }
    }
}

private fun abiIContextProperties_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContextProperties_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContextProperties_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContextProperties_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIContextProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IContextProperties(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Count(plCount: CPointer<*>?): Int = checkHresult(abiIContextProperties_3(ptr, plCount))
    fun Count(plCount: CValuesRef<*>?): Int = memScoped { Count(plCount?.getPointer(this)) }
    fun GetProperty(name: CPointer<*>?, pProperty: CPointer<*>?): Int = checkHresult(abiIContextProperties_4(ptr, name, pProperty))
    fun GetProperty(name: CValuesRef<*>?, pProperty: CValuesRef<*>?): Int = memScoped { GetProperty(name?.getPointer(this), pProperty?.getPointer(this)) }
    fun EnumNames(ppenum: CPointer<*>?): Int = checkHresult(abiIContextProperties_5(ptr, ppenum))
    fun EnumNames(ppenum: CValuesRef<*>?): Int = memScoped { EnumNames(ppenum?.getPointer(this)) }
    fun SetProperty(name: CPointer<*>?, property: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIContextProperties_6(ptr, name, property))
    fun SetProperty(name: CValuesRef<*>?, property: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { SetProperty(name?.getPointer(this), property) }
    fun RemoveProperty(name: CPointer<*>?): Int = checkHresult(abiIContextProperties_7(ptr, name))
    fun RemoveProperty(name: CValuesRef<*>?): Int = memScoped { RemoveProperty(name?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd396da85u, 0xbf8fu, 0x11d1u, 0xbbae00c04fc2fa5fuL)
    }
}

interface IContextPropertiesImpl {
    fun Count(plCount: COpaquePointer?): Int
    fun GetProperty(name: COpaquePointer?, pProperty: COpaquePointer?): Int
    fun EnumNames(ppenum: COpaquePointer?): Int
    fun RemoveProperty(name: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd396da85u, 0xbf8fu, 0x11d1u, 0xbbae00c04fc2fa5fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd396da85u, 0xbf8fu, 0x11d1u, 0xbbae00c04fc2fa5fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContextPropertiesImpl).Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IContextPropertiesImpl).GetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContextPropertiesImpl).EnumNames(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContextPropertiesImpl).RemoveProperty(a0) } },
            ))
        }
    }
}

private fun abiIContextSecurityPerimeter_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContextSecurityPerimeter_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IContextSecurityPerimeter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPerimeterFlag(pFlag: CPointer<*>?): Int = checkHresult(abiIContextSecurityPerimeter_3(ptr, pFlag))
    fun GetPerimeterFlag(pFlag: CValuesRef<*>?): Int = memScoped { GetPerimeterFlag(pFlag?.getPointer(this)) }
    fun SetPerimeterFlag(fFlag: Int): Int = checkHresult(abiIContextSecurityPerimeter_4(ptr, fFlag))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7549a29u, 0xa7c4u, 0x42e1u, 0x8dc17e3d748dc24auL)
    }
}

interface IContextSecurityPerimeterImpl {
    fun GetPerimeterFlag(pFlag: COpaquePointer?): Int
    fun SetPerimeterFlag(fFlag: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7549a29u, 0xa7c4u, 0x42e1u, 0x8dc17e3d748dc24auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa7549a29u, 0xa7c4u, 0x42e1u, 0x8dc17e3d748dc24auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContextSecurityPerimeterImpl).GetPerimeterFlag(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IContextSecurityPerimeterImpl).SetPerimeterFlag(a0) } },
            ))
        }
    }
}

private fun abiIContextState_3(self: COpaquePointer?, a0: Short): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIContextState_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContextState_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIContextState_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IContextState(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetDeactivateOnReturn(bDeactivate: Short): Int = checkHresult(abiIContextState_3(ptr, bDeactivate))
    fun GetDeactivateOnReturn(pbDeactivate: CPointer<*>?): Int = checkHresult(abiIContextState_4(ptr, pbDeactivate))
    fun GetDeactivateOnReturn(pbDeactivate: CValuesRef<*>?): Int = memScoped { GetDeactivateOnReturn(pbDeactivate?.getPointer(this)) }
    fun SetMyTransactionVote(txVote: Int): Int = checkHresult(abiIContextState_5(ptr, txVote))
    fun GetMyTransactionVote(ptxVote: CPointer<*>?): Int = checkHresult(abiIContextState_6(ptr, ptxVote))
    fun GetMyTransactionVote(ptxVote: CValuesRef<*>?): Int = memScoped { GetMyTransactionVote(ptxVote?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c05e54bu, 0xa42au, 0x11d2u, 0xafc400c04f8ee1c4uL)
    }
}

interface IContextStateImpl {
    fun SetDeactivateOnReturn(bDeactivate: Short): Int
    fun GetDeactivateOnReturn(pbDeactivate: COpaquePointer?): Int
    fun SetMyTransactionVote(txVote: Int): Int
    fun GetMyTransactionVote(ptxVote: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c05e54bu, 0xa42au, 0x11d2u, 0xafc400c04f8ee1c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3c05e54bu, 0xa42au, 0x11d2u, 0xafc400c04f8ee1c4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IContextStateImpl).SetDeactivateOnReturn(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContextStateImpl).GetDeactivateOnReturn(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IContextStateImpl).SetMyTransactionVote(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContextStateImpl).GetMyTransactionVote(a0) } },
            ))
        }
    }
}

private fun abiICreateWithLocalTransaction_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class ICreateWithLocalTransaction(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateInstanceWithSysTx(pTransaction: CPointer<*>?, rclsid: CPointer<*>?, riid: CPointer<*>?, pObject: CPointer<*>?): Int = checkHresult(abiICreateWithLocalTransaction_3(ptr, pTransaction, rclsid, riid, pObject))
    fun CreateInstanceWithSysTx(pTransaction: CValuesRef<*>?, rclsid: CValuesRef<*>?, riid: CValuesRef<*>?, pObject: CValuesRef<*>?): Int = memScoped { CreateInstanceWithSysTx(pTransaction?.getPointer(this), rclsid?.getPointer(this), riid?.getPointer(this), pObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x227ac7a8u, 0x8423u, 0x42ceu, 0xb7cf03061ec9aaa3uL)
    }
}

interface ICreateWithLocalTransactionImpl {
    fun CreateInstanceWithSysTx(pTransaction: COpaquePointer?, rclsid: COpaquePointer?, riid: COpaquePointer?, pObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x227ac7a8u, 0x8423u, 0x42ceu, 0xb7cf03061ec9aaa3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x227ac7a8u, 0x8423u, 0x42ceu, 0xb7cf03061ec9aaa3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICreateWithLocalTransactionImpl).CreateInstanceWithSysTx(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiICreateWithTipTransactionEx_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class ICreateWithTipTransactionEx(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateInstance(bstrTipUrl: CPointer<*>?, rclsid: CPointer<*>?, riid: CPointer<*>?, pObject: CPointer<*>?): Int = checkHresult(abiICreateWithTipTransactionEx_3(ptr, bstrTipUrl, rclsid, riid, pObject))
    fun CreateInstance(bstrTipUrl: CValuesRef<*>?, rclsid: CValuesRef<*>?, riid: CValuesRef<*>?, pObject: CValuesRef<*>?): Int = memScoped { CreateInstance(bstrTipUrl?.getPointer(this), rclsid?.getPointer(this), riid?.getPointer(this), pObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x455acf59u, 0x5345u, 0x11d2u, 0x99cf00c04f797bc9uL)
    }
}

interface ICreateWithTipTransactionExImpl {
    fun CreateInstance(bstrTipUrl: COpaquePointer?, rclsid: COpaquePointer?, riid: COpaquePointer?, pObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x455acf59u, 0x5345u, 0x11d2u, 0x99cf00c04f797bc9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x455acf59u, 0x5345u, 0x11d2u, 0x99cf00c04f797bc9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICreateWithTipTransactionExImpl).CreateInstance(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiICreateWithTransactionEx_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class ICreateWithTransactionEx(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateInstance(pTransaction: CPointer<*>?, rclsid: CPointer<*>?, riid: CPointer<*>?, pObject: CPointer<*>?): Int = checkHresult(abiICreateWithTransactionEx_3(ptr, pTransaction, rclsid, riid, pObject))
    fun CreateInstance(pTransaction: CValuesRef<*>?, rclsid: CValuesRef<*>?, riid: CValuesRef<*>?, pObject: CValuesRef<*>?): Int = memScoped { CreateInstance(pTransaction?.getPointer(this), rclsid?.getPointer(this), riid?.getPointer(this), pObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x455acf57u, 0x5345u, 0x11d2u, 0x99cf00c04f797bc9uL)
    }
}

interface ICreateWithTransactionExImpl {
    fun CreateInstance(pTransaction: COpaquePointer?, rclsid: COpaquePointer?, riid: COpaquePointer?, pObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x455acf57u, 0x5345u, 0x11d2u, 0x99cf00c04f797bc9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x455acf57u, 0x5345u, 0x11d2u, 0x99cf00c04f797bc9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICreateWithTransactionExImpl).CreateInstance(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiICrmCompensator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICrmCompensator_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICrmCompensator_5(self: COpaquePointer?, a0: CValue<CrmLogRecordRead>, a1: CPointer<*>?): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<CrmLogRecordRead>()), address(a1)) }

private fun abiICrmCompensator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICrmCompensator_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICrmCompensator_8(self: COpaquePointer?, a0: CValue<CrmLogRecordRead>, a1: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<CrmLogRecordRead>()), address(a1)) }

private fun abiICrmCompensator_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICrmCompensator_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICrmCompensator_11(self: COpaquePointer?, a0: CValue<CrmLogRecordRead>, a1: CPointer<*>?): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<CrmLogRecordRead>()), address(a1)) }

private fun abiICrmCompensator_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ICrmCompensator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetLogControl(pLogControl: CPointer<*>?): Int = checkHresult(abiICrmCompensator_3(ptr, pLogControl))
    fun SetLogControl(pLogControl: CValuesRef<*>?): Int = memScoped { SetLogControl(pLogControl?.getPointer(this)) }
    fun BeginPrepare(): Int = checkHresult(abiICrmCompensator_4(ptr))
    fun PrepareRecord(crmLogRec: CValue<CrmLogRecordRead>, pfForget: CPointer<*>?): Int = checkHresult(abiICrmCompensator_5(ptr, crmLogRec, pfForget))
    fun PrepareRecord(crmLogRec: CValue<CrmLogRecordRead>, pfForget: CValuesRef<*>?): Int = memScoped { PrepareRecord(crmLogRec, pfForget?.getPointer(this)) }
    fun EndPrepare(pfOkToPrepare: CPointer<*>?): Int = checkHresult(abiICrmCompensator_6(ptr, pfOkToPrepare))
    fun EndPrepare(pfOkToPrepare: CValuesRef<*>?): Int = memScoped { EndPrepare(pfOkToPrepare?.getPointer(this)) }
    fun BeginCommit(fRecovery: Int): Int = checkHresult(abiICrmCompensator_7(ptr, fRecovery))
    fun CommitRecord(crmLogRec: CValue<CrmLogRecordRead>, pfForget: CPointer<*>?): Int = checkHresult(abiICrmCompensator_8(ptr, crmLogRec, pfForget))
    fun CommitRecord(crmLogRec: CValue<CrmLogRecordRead>, pfForget: CValuesRef<*>?): Int = memScoped { CommitRecord(crmLogRec, pfForget?.getPointer(this)) }
    fun EndCommit(): Int = checkHresult(abiICrmCompensator_9(ptr))
    fun BeginAbort(fRecovery: Int): Int = checkHresult(abiICrmCompensator_10(ptr, fRecovery))
    fun AbortRecord(crmLogRec: CValue<CrmLogRecordRead>, pfForget: CPointer<*>?): Int = checkHresult(abiICrmCompensator_11(ptr, crmLogRec, pfForget))
    fun AbortRecord(crmLogRec: CValue<CrmLogRecordRead>, pfForget: CValuesRef<*>?): Int = memScoped { AbortRecord(crmLogRec, pfForget?.getPointer(this)) }
    fun EndAbort(): Int = checkHresult(abiICrmCompensator_12(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbbc01830u, 0x8d3bu, 0x11d1u, 0x82ec00a0c91eede9uL)
    }
}

interface ICrmCompensatorImpl {
    fun SetLogControl(pLogControl: COpaquePointer?): Int
    fun BeginPrepare(): Int
    fun EndPrepare(pfOkToPrepare: COpaquePointer?): Int
    fun BeginCommit(fRecovery: Int): Int
    fun EndCommit(): Int
    fun BeginAbort(fRecovery: Int): Int
    fun EndAbort(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbbc01830u, 0x8d3bu, 0x11d1u, 0x82ec00a0c91eede9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbbc01830u, 0x8d3bu, 0x11d1u, 0x82ec00a0c91eede9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICrmCompensatorImpl).SetLogControl(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICrmCompensatorImpl).BeginPrepare() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICrmCompensatorImpl).EndPrepare(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICrmCompensatorImpl).BeginCommit(a0) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICrmCompensatorImpl).EndCommit() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICrmCompensatorImpl).BeginAbort(a0) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICrmCompensatorImpl).EndAbort() } },
            ))
        }
    }
}

private fun abiICrmCompensatorVariants_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICrmCompensatorVariants_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICrmCompensatorVariants_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICrmCompensatorVariants_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICrmCompensatorVariants_7(self: COpaquePointer?, a0: Short): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICrmCompensatorVariants_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICrmCompensatorVariants_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICrmCompensatorVariants_10(self: COpaquePointer?, a0: Short): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICrmCompensatorVariants_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICrmCompensatorVariants_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ICrmCompensatorVariants(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetLogControlVariants(pLogControl: CPointer<*>?): Int = checkHresult(abiICrmCompensatorVariants_3(ptr, pLogControl))
    fun SetLogControlVariants(pLogControl: CValuesRef<*>?): Int = memScoped { SetLogControlVariants(pLogControl?.getPointer(this)) }
    fun BeginPrepareVariants(): Int = checkHresult(abiICrmCompensatorVariants_4(ptr))
    fun PrepareRecordVariants(pLogRecord: CPointer<*>?, pbForget: CPointer<*>?): Int = checkHresult(abiICrmCompensatorVariants_5(ptr, pLogRecord, pbForget))
    fun PrepareRecordVariants(pLogRecord: CValuesRef<*>?, pbForget: CValuesRef<*>?): Int = memScoped { PrepareRecordVariants(pLogRecord?.getPointer(this), pbForget?.getPointer(this)) }
    fun EndPrepareVariants(pbOkToPrepare: CPointer<*>?): Int = checkHresult(abiICrmCompensatorVariants_6(ptr, pbOkToPrepare))
    fun EndPrepareVariants(pbOkToPrepare: CValuesRef<*>?): Int = memScoped { EndPrepareVariants(pbOkToPrepare?.getPointer(this)) }
    fun BeginCommitVariants(bRecovery: Short): Int = checkHresult(abiICrmCompensatorVariants_7(ptr, bRecovery))
    fun CommitRecordVariants(pLogRecord: CPointer<*>?, pbForget: CPointer<*>?): Int = checkHresult(abiICrmCompensatorVariants_8(ptr, pLogRecord, pbForget))
    fun CommitRecordVariants(pLogRecord: CValuesRef<*>?, pbForget: CValuesRef<*>?): Int = memScoped { CommitRecordVariants(pLogRecord?.getPointer(this), pbForget?.getPointer(this)) }
    fun EndCommitVariants(): Int = checkHresult(abiICrmCompensatorVariants_9(ptr))
    fun BeginAbortVariants(bRecovery: Short): Int = checkHresult(abiICrmCompensatorVariants_10(ptr, bRecovery))
    fun AbortRecordVariants(pLogRecord: CPointer<*>?, pbForget: CPointer<*>?): Int = checkHresult(abiICrmCompensatorVariants_11(ptr, pLogRecord, pbForget))
    fun AbortRecordVariants(pLogRecord: CValuesRef<*>?, pbForget: CValuesRef<*>?): Int = memScoped { AbortRecordVariants(pLogRecord?.getPointer(this), pbForget?.getPointer(this)) }
    fun EndAbortVariants(): Int = checkHresult(abiICrmCompensatorVariants_12(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0baf8e4u, 0x7804u, 0x11d1u, 0x82e900a0c91eede9uL)
    }
}

interface ICrmCompensatorVariantsImpl {
    fun SetLogControlVariants(pLogControl: COpaquePointer?): Int
    fun BeginPrepareVariants(): Int
    fun PrepareRecordVariants(pLogRecord: COpaquePointer?, pbForget: COpaquePointer?): Int
    fun EndPrepareVariants(pbOkToPrepare: COpaquePointer?): Int
    fun BeginCommitVariants(bRecovery: Short): Int
    fun CommitRecordVariants(pLogRecord: COpaquePointer?, pbForget: COpaquePointer?): Int
    fun EndCommitVariants(): Int
    fun BeginAbortVariants(bRecovery: Short): Int
    fun AbortRecordVariants(pLogRecord: COpaquePointer?, pbForget: COpaquePointer?): Int
    fun EndAbortVariants(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0baf8e4u, 0x7804u, 0x11d1u, 0x82e900a0c91eede9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf0baf8e4u, 0x7804u, 0x11d1u, 0x82e900a0c91eede9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICrmCompensatorVariantsImpl).SetLogControlVariants(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICrmCompensatorVariantsImpl).BeginPrepareVariants() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICrmCompensatorVariantsImpl).PrepareRecordVariants(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICrmCompensatorVariantsImpl).EndPrepareVariants(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ICrmCompensatorVariantsImpl).BeginCommitVariants(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICrmCompensatorVariantsImpl).CommitRecordVariants(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICrmCompensatorVariantsImpl).EndCommitVariants() } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ICrmCompensatorVariantsImpl).BeginAbortVariants(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICrmCompensatorVariantsImpl).AbortRecordVariants(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICrmCompensatorVariantsImpl).EndAbortVariants() } },
            ))
        }
    }
}

private fun abiICrmFormatLogRecords_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICrmFormatLogRecords_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICrmFormatLogRecords_5(self: COpaquePointer?, a0: CValue<CrmLogRecordRead>, a1: CPointer<*>?): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<CrmLogRecordRead>()), address(a1)) }

private fun abiICrmFormatLogRecords_6(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

open class ICrmFormatLogRecords(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetColumnCount(plColumnCount: CPointer<*>?): Int = checkHresult(abiICrmFormatLogRecords_3(ptr, plColumnCount))
    fun GetColumnCount(plColumnCount: CValuesRef<*>?): Int = memScoped { GetColumnCount(plColumnCount?.getPointer(this)) }
    fun GetColumnHeaders(pHeaders: CPointer<*>?): Int = checkHresult(abiICrmFormatLogRecords_4(ptr, pHeaders))
    fun GetColumnHeaders(pHeaders: CValuesRef<*>?): Int = memScoped { GetColumnHeaders(pHeaders?.getPointer(this)) }
    fun GetColumn(CrmLogRec: CValue<CrmLogRecordRead>, pFormattedLogRecord: CPointer<*>?): Int = checkHresult(abiICrmFormatLogRecords_5(ptr, CrmLogRec, pFormattedLogRecord))
    fun GetColumn(CrmLogRec: CValue<CrmLogRecordRead>, pFormattedLogRecord: CValuesRef<*>?): Int = memScoped { GetColumn(CrmLogRec, pFormattedLogRecord?.getPointer(this)) }
    fun GetColumnVariants(LogRecord: CValue<windows.win32.system.variant.VARIANT>, pFormattedLogRecord: CPointer<*>?): Int = checkHresult(abiICrmFormatLogRecords_6(ptr, LogRecord, pFormattedLogRecord))
    fun GetColumnVariants(LogRecord: CValue<windows.win32.system.variant.VARIANT>, pFormattedLogRecord: CValuesRef<*>?): Int = memScoped { GetColumnVariants(LogRecord, pFormattedLogRecord?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c51d821u, 0xc98bu, 0x11d1u, 0x82fb00a0c91eede9uL)
    }
}

interface ICrmFormatLogRecordsImpl {
    fun GetColumnCount(plColumnCount: COpaquePointer?): Int
    fun GetColumnHeaders(pHeaders: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c51d821u, 0xc98bu, 0x11d1u, 0x82fb00a0c91eede9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9c51d821u, 0xc98bu, 0x11d1u, 0x82fb00a0c91eede9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICrmFormatLogRecordsImpl).GetColumnCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICrmFormatLogRecordsImpl).GetColumnHeaders(a0) } },
                null,
                null,
            ))
        }
    }
}

private fun abiICrmLogControl_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICrmLogControl_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiICrmLogControl_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICrmLogControl_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICrmLogControl_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICrmLogControl_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICrmLogControl_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class ICrmLogControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_TransactionUOW(pVal: CPointer<*>?): Int = checkHresult(abiICrmLogControl_3(ptr, pVal))
    fun get_TransactionUOW(pVal: CValuesRef<*>?): Int = memScoped { get_TransactionUOW(pVal?.getPointer(this)) }
    fun RegisterCompensator(lpcwstrProgIdCompensator: CPointer<*>?, lpcwstrDescription: CPointer<*>?, lCrmRegFlags: Int): Int = checkHresult(abiICrmLogControl_4(ptr, lpcwstrProgIdCompensator, lpcwstrDescription, lCrmRegFlags))
    fun RegisterCompensator(lpcwstrProgIdCompensator: CValuesRef<*>?, lpcwstrDescription: CValuesRef<*>?, lCrmRegFlags: Int): Int = memScoped { RegisterCompensator(lpcwstrProgIdCompensator?.getPointer(this), lpcwstrDescription?.getPointer(this), lCrmRegFlags) }
    fun WriteLogRecordVariants(pLogRecord: CPointer<*>?): Int = checkHresult(abiICrmLogControl_5(ptr, pLogRecord))
    fun WriteLogRecordVariants(pLogRecord: CValuesRef<*>?): Int = memScoped { WriteLogRecordVariants(pLogRecord?.getPointer(this)) }
    fun ForceLog(): Int = checkHresult(abiICrmLogControl_6(ptr))
    fun ForgetLogRecord(): Int = checkHresult(abiICrmLogControl_7(ptr))
    fun ForceTransactionToAbort(): Int = checkHresult(abiICrmLogControl_8(ptr))
    fun WriteLogRecord(rgBlob: CPointer<*>?, cBlob: UInt): Int = checkHresult(abiICrmLogControl_9(ptr, rgBlob, cBlob))
    fun WriteLogRecord(rgBlob: CValuesRef<*>?, cBlob: UInt): Int = memScoped { WriteLogRecord(rgBlob?.getPointer(this), cBlob) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0e174b3u, 0xd26eu, 0x11d2u, 0x8f8400805fc7bcd9uL)
    }
}

interface ICrmLogControlImpl {
    fun get_TransactionUOW(pVal: COpaquePointer?): Int
    fun RegisterCompensator(lpcwstrProgIdCompensator: COpaquePointer?, lpcwstrDescription: COpaquePointer?, lCrmRegFlags: Int): Int
    fun WriteLogRecordVariants(pLogRecord: COpaquePointer?): Int
    fun ForceLog(): Int
    fun ForgetLogRecord(): Int
    fun ForceTransactionToAbort(): Int
    fun WriteLogRecord(rgBlob: COpaquePointer?, cBlob: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0e174b3u, 0xd26eu, 0x11d2u, 0x8f8400805fc7bcd9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa0e174b3u, 0xd26eu, 0x11d2u, 0x8f8400805fc7bcd9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICrmLogControlImpl).get_TransactionUOW(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ICrmLogControlImpl).RegisterCompensator(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICrmLogControlImpl).WriteLogRecordVariants(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICrmLogControlImpl).ForceLog() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICrmLogControlImpl).ForgetLogRecord() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICrmLogControlImpl).ForceTransactionToAbort() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ICrmLogControlImpl).WriteLogRecord(a0, a1) } },
            ))
        }
    }
}

private fun abiICrmMonitor_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICrmMonitor_4(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

open class ICrmMonitor(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetClerks(pClerks: CPointer<*>?): Int = checkHresult(abiICrmMonitor_3(ptr, pClerks))
    fun GetClerks(pClerks: CValuesRef<*>?): Int = memScoped { GetClerks(pClerks?.getPointer(this)) }
    fun HoldClerk(Index: CValue<windows.win32.system.variant.VARIANT>, pItem: CPointer<*>?): Int = checkHresult(abiICrmMonitor_4(ptr, Index, pItem))
    fun HoldClerk(Index: CValue<windows.win32.system.variant.VARIANT>, pItem: CValuesRef<*>?): Int = memScoped { HoldClerk(Index, pItem?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70c8e443u, 0xc7edu, 0x11d1u, 0x82fb00a0c91eede9uL)
    }
}

interface ICrmMonitorImpl {
    fun GetClerks(pClerks: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70c8e443u, 0xc7edu, 0x11d1u, 0x82fb00a0c91eede9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x70c8e443u, 0xc7edu, 0x11d1u, 0x82fb00a0c91eede9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICrmMonitorImpl).GetClerks(a0) } },
                null,
            ))
        }
    }
}

private fun abiICrmMonitorClerks_7(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiICrmMonitorClerks_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICrmMonitorClerks_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICrmMonitorClerks_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiICrmMonitorClerks_11(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiICrmMonitorClerks_12(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiICrmMonitorClerks_13(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

open class ICrmMonitorClerks(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Item(Index: CValue<windows.win32.system.variant.VARIANT>, pItem: CPointer<*>?): Int = checkHresult(abiICrmMonitorClerks_7(ptr, Index, pItem))
    fun Item(Index: CValue<windows.win32.system.variant.VARIANT>, pItem: CValuesRef<*>?): Int = memScoped { Item(Index, pItem?.getPointer(this)) }
    fun get__NewEnum(pVal: CPointer<*>?): Int = checkHresult(abiICrmMonitorClerks_8(ptr, pVal))
    fun get__NewEnum(pVal: CValuesRef<*>?): Int = memScoped { get__NewEnum(pVal?.getPointer(this)) }
    fun get_Count(pVal: CPointer<*>?): Int = checkHresult(abiICrmMonitorClerks_9(ptr, pVal))
    fun get_Count(pVal: CValuesRef<*>?): Int = memScoped { get_Count(pVal?.getPointer(this)) }
    fun ProgIdCompensator(Index: CValue<windows.win32.system.variant.VARIANT>, pItem: CPointer<*>?): Int = checkHresult(abiICrmMonitorClerks_10(ptr, Index, pItem))
    fun ProgIdCompensator(Index: CValue<windows.win32.system.variant.VARIANT>, pItem: CValuesRef<*>?): Int = memScoped { ProgIdCompensator(Index, pItem?.getPointer(this)) }
    fun Description(Index: CValue<windows.win32.system.variant.VARIANT>, pItem: CPointer<*>?): Int = checkHresult(abiICrmMonitorClerks_11(ptr, Index, pItem))
    fun Description(Index: CValue<windows.win32.system.variant.VARIANT>, pItem: CValuesRef<*>?): Int = memScoped { Description(Index, pItem?.getPointer(this)) }
    fun TransactionUOW(Index: CValue<windows.win32.system.variant.VARIANT>, pItem: CPointer<*>?): Int = checkHresult(abiICrmMonitorClerks_12(ptr, Index, pItem))
    fun TransactionUOW(Index: CValue<windows.win32.system.variant.VARIANT>, pItem: CValuesRef<*>?): Int = memScoped { TransactionUOW(Index, pItem?.getPointer(this)) }
    fun ActivityId(Index: CValue<windows.win32.system.variant.VARIANT>, pItem: CPointer<*>?): Int = checkHresult(abiICrmMonitorClerks_13(ptr, Index, pItem))
    fun ActivityId(Index: CValue<windows.win32.system.variant.VARIANT>, pItem: CValuesRef<*>?): Int = memScoped { ActivityId(Index, pItem?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70c8e442u, 0xc7edu, 0x11d1u, 0x82fb00a0c91eede9uL)
    }
}

interface ICrmMonitorClerksImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(pVal: COpaquePointer?): Int
    fun get_Count(pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70c8e442u, 0xc7edu, 0x11d1u, 0x82fb00a0c91eede9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x70c8e442u, 0xc7edu, 0x11d1u, 0x82fb00a0c91eede9uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICrmMonitorClerksImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICrmMonitorClerksImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICrmMonitorClerksImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICrmMonitorClerksImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICrmMonitorClerksImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICrmMonitorClerksImpl).get_Count(a0) } },
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiICrmMonitorLogRecords_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICrmMonitorLogRecords_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICrmMonitorLogRecords_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICrmMonitorLogRecords_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICrmMonitorLogRecords_7(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

open class ICrmMonitorLogRecords(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Count(pVal: CPointer<*>?): Int = checkHresult(abiICrmMonitorLogRecords_3(ptr, pVal))
    fun get_Count(pVal: CValuesRef<*>?): Int = memScoped { get_Count(pVal?.getPointer(this)) }
    fun get_TransactionState(pVal: CPointer<*>?): Int = checkHresult(abiICrmMonitorLogRecords_4(ptr, pVal))
    fun get_TransactionState(pVal: CValuesRef<*>?): Int = memScoped { get_TransactionState(pVal?.getPointer(this)) }
    fun get_StructuredRecords(pVal: CPointer<*>?): Int = checkHresult(abiICrmMonitorLogRecords_5(ptr, pVal))
    fun get_StructuredRecords(pVal: CValuesRef<*>?): Int = memScoped { get_StructuredRecords(pVal?.getPointer(this)) }
    fun GetLogRecord(dwIndex: UInt, pCrmLogRec: CPointer<*>?): Int = checkHresult(abiICrmMonitorLogRecords_6(ptr, dwIndex, pCrmLogRec))
    fun GetLogRecord(dwIndex: UInt, pCrmLogRec: CValuesRef<*>?): Int = memScoped { GetLogRecord(dwIndex, pCrmLogRec?.getPointer(this)) }
    fun GetLogRecordVariants(IndexNumber: CValue<windows.win32.system.variant.VARIANT>, pLogRecord: CPointer<*>?): Int = checkHresult(abiICrmMonitorLogRecords_7(ptr, IndexNumber, pLogRecord))
    fun GetLogRecordVariants(IndexNumber: CValue<windows.win32.system.variant.VARIANT>, pLogRecord: CValuesRef<*>?): Int = memScoped { GetLogRecordVariants(IndexNumber, pLogRecord?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70c8e441u, 0xc7edu, 0x11d1u, 0x82fb00a0c91eede9uL)
    }
}

interface ICrmMonitorLogRecordsImpl {
    fun get_Count(pVal: COpaquePointer?): Int
    fun get_TransactionState(pVal: COpaquePointer?): Int
    fun get_StructuredRecords(pVal: COpaquePointer?): Int
    fun GetLogRecord(dwIndex: UInt, pCrmLogRec: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70c8e441u, 0xc7edu, 0x11d1u, 0x82fb00a0c91eede9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x70c8e441u, 0xc7edu, 0x11d1u, 0x82fb00a0c91eede9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICrmMonitorLogRecordsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICrmMonitorLogRecordsImpl).get_TransactionState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICrmMonitorLogRecordsImpl).get_StructuredRecords(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICrmMonitorLogRecordsImpl).GetLogRecord(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiIDispenserDriver_3(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), address(a2))

private fun abiIDispenserDriver_4(self: COpaquePointer?, a0: ULong, a1: ULong, a2: Int, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), a2, address(a3))

private fun abiIDispenserDriver_5(self: COpaquePointer?, a0: ULong, a1: ULong): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong())

private fun abiIDispenserDriver_6(self: COpaquePointer?, a0: ULong): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIDispenserDriver_7(self: COpaquePointer?, a0: ULong): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIDispenserDriver_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDispenserDriver(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateResource(ResTypId: ULong, pResId: CPointer<*>?, pSecsFreeBeforeDestroy: CPointer<*>?): Int = checkHresult(abiIDispenserDriver_3(ptr, ResTypId, pResId, pSecsFreeBeforeDestroy))
    fun CreateResource(ResTypId: ULong, pResId: CValuesRef<*>?, pSecsFreeBeforeDestroy: CValuesRef<*>?): Int = memScoped { CreateResource(ResTypId, pResId?.getPointer(this), pSecsFreeBeforeDestroy?.getPointer(this)) }
    fun RateResource(ResTypId: ULong, ResId: ULong, fRequiresTransactionEnlistment: Int, pRating: CPointer<*>?): Int = checkHresult(abiIDispenserDriver_4(ptr, ResTypId, ResId, fRequiresTransactionEnlistment, pRating))
    fun RateResource(ResTypId: ULong, ResId: ULong, fRequiresTransactionEnlistment: Int, pRating: CValuesRef<*>?): Int = memScoped { RateResource(ResTypId, ResId, fRequiresTransactionEnlistment, pRating?.getPointer(this)) }
    fun EnlistResource(ResId: ULong, TransId: ULong): Int = checkHresult(abiIDispenserDriver_5(ptr, ResId, TransId))
    fun ResetResource(ResId: ULong): Int = checkHresult(abiIDispenserDriver_6(ptr, ResId))
    fun DestroyResource(ResId: ULong): Int = checkHresult(abiIDispenserDriver_7(ptr, ResId))
    fun DestroyResourceS(ResId: CPointer<*>?): Int = checkHresult(abiIDispenserDriver_8(ptr, ResId))
    fun DestroyResourceS(ResId: CValuesRef<*>?): Int = memScoped { DestroyResourceS(ResId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x208b3651u, 0x2b48u, 0x11cfu, 0xbe1000aa00a2fa25uL)
    }
}

interface IDispenserDriverImpl {
    fun CreateResource(ResTypId: ULong, pResId: COpaquePointer?, pSecsFreeBeforeDestroy: COpaquePointer?): Int
    fun RateResource(ResTypId: ULong, ResId: ULong, fRequiresTransactionEnlistment: Int, pRating: COpaquePointer?): Int
    fun EnlistResource(ResId: ULong, TransId: ULong): Int
    fun ResetResource(ResId: ULong): Int
    fun DestroyResource(ResId: ULong): Int
    fun DestroyResourceS(ResId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x208b3651u, 0x2b48u, 0x11cfu, 0xbe1000aa00a2fa25uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x208b3651u, 0x2b48u, 0x11cfu, 0xbe1000aa00a2fa25uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDispenserDriverImpl).CreateResource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDispenserDriverImpl).RateResource(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as IDispenserDriverImpl).EnlistResource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IDispenserDriverImpl).ResetResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IDispenserDriverImpl).DestroyResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDispenserDriverImpl).DestroyResourceS(a0) } },
            ))
        }
    }
}

private fun abiIDispenserManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDispenserManager_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDispenserManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RegisterDispenser(__MIDL__IDispenserManager0000: CPointer<*>?, szDispenserName: CPointer<*>?, __MIDL__IDispenserManager0001: CPointer<*>?): Int = checkHresult(abiIDispenserManager_3(ptr, __MIDL__IDispenserManager0000, szDispenserName, __MIDL__IDispenserManager0001))
    fun RegisterDispenser(__MIDL__IDispenserManager0000: CValuesRef<*>?, szDispenserName: CValuesRef<*>?, __MIDL__IDispenserManager0001: CValuesRef<*>?): Int = memScoped { RegisterDispenser(__MIDL__IDispenserManager0000?.getPointer(this), szDispenserName?.getPointer(this), __MIDL__IDispenserManager0001?.getPointer(this)) }
    fun GetContext(__MIDL__IDispenserManager0002: CPointer<*>?, __MIDL__IDispenserManager0003: CPointer<*>?): Int = checkHresult(abiIDispenserManager_4(ptr, __MIDL__IDispenserManager0002, __MIDL__IDispenserManager0003))
    fun GetContext(__MIDL__IDispenserManager0002: CValuesRef<*>?, __MIDL__IDispenserManager0003: CValuesRef<*>?): Int = memScoped { GetContext(__MIDL__IDispenserManager0002?.getPointer(this), __MIDL__IDispenserManager0003?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5cb31e10u, 0x2b5fu, 0x11cfu, 0xbe1000aa00a2fa25uL)
    }
}

interface IDispenserManagerImpl {
    fun RegisterDispenser(__MIDL__IDispenserManager0000: COpaquePointer?, szDispenserName: COpaquePointer?, __MIDL__IDispenserManager0001: COpaquePointer?): Int
    fun GetContext(__MIDL__IDispenserManager0002: COpaquePointer?, __MIDL__IDispenserManager0003: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5cb31e10u, 0x2b5fu, 0x11cfu, 0xbe1000aa00a2fa25uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5cb31e10u, 0x2b5fu, 0x11cfu, 0xbe1000aa00a2fa25uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDispenserManagerImpl).RegisterDispenser(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDispenserManagerImpl).GetContext(a0, a1) } },
            ))
        }
    }
}

private fun abiIEnumNames_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumNames_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumNames_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumNames_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumNames(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgname: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumNames_3(ptr, celt, rgname, pceltFetched))
    fun Next(celt: UInt, rgname: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgname?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumNames_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumNames_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumNames_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51372af2u, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)
    }
}

interface IEnumNamesImpl {
    fun Next(celt: UInt, rgname: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51372af2u, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51372af2u, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumNamesImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumNamesImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumNamesImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumNamesImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEventServerTrace_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIEventServerTrace_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIEventServerTrace_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IEventServerTrace(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun StartTraceGuid(bstrguidEvent: CPointer<*>?, bstrguidFilter: CPointer<*>?, lPidFilter: Int): Int = checkHresult(abiIEventServerTrace_7(ptr, bstrguidEvent, bstrguidFilter, lPidFilter))
    fun StartTraceGuid(bstrguidEvent: CValuesRef<*>?, bstrguidFilter: CValuesRef<*>?, lPidFilter: Int): Int = memScoped { StartTraceGuid(bstrguidEvent?.getPointer(this), bstrguidFilter?.getPointer(this), lPidFilter) }
    fun StopTraceGuid(bstrguidEvent: CPointer<*>?, bstrguidFilter: CPointer<*>?, lPidFilter: Int): Int = checkHresult(abiIEventServerTrace_8(ptr, bstrguidEvent, bstrguidFilter, lPidFilter))
    fun StopTraceGuid(bstrguidEvent: CValuesRef<*>?, bstrguidFilter: CValuesRef<*>?, lPidFilter: Int): Int = memScoped { StopTraceGuid(bstrguidEvent?.getPointer(this), bstrguidFilter?.getPointer(this), lPidFilter) }
    fun EnumTraceGuid(plCntGuids: CPointer<*>?, pbstrGuidList: CPointer<*>?): Int = checkHresult(abiIEventServerTrace_9(ptr, plCntGuids, pbstrGuidList))
    fun EnumTraceGuid(plCntGuids: CValuesRef<*>?, pbstrGuidList: CValuesRef<*>?): Int = memScoped { EnumTraceGuid(plCntGuids?.getPointer(this), pbstrGuidList?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a9f12b8u, 0x80afu, 0x47abu, 0xa57935ea57725370uL)
    }
}

interface IEventServerTraceImpl : windows.win32.system.com.IDispatchImpl {
    fun StartTraceGuid(bstrguidEvent: COpaquePointer?, bstrguidFilter: COpaquePointer?, lPidFilter: Int): Int
    fun StopTraceGuid(bstrguidEvent: COpaquePointer?, bstrguidFilter: COpaquePointer?, lPidFilter: Int): Int
    fun EnumTraceGuid(plCntGuids: COpaquePointer?, pbstrGuidList: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a9f12b8u, 0x80afu, 0x47abu, 0xa57935ea57725370uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9a9f12b8u, 0x80afu, 0x47abu, 0xa57935ea57725370uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventServerTraceImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IEventServerTraceImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IEventServerTraceImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IEventServerTraceImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IEventServerTraceImpl).StartTraceGuid(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IEventServerTraceImpl).StopTraceGuid(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IEventServerTraceImpl).EnumTraceGuid(a0, a1) } },
            ))
        }
    }
}

private fun abiIGetAppTrackerData_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIGetAppTrackerData_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4), address(a5), address(a6))

private fun abiIGetAppTrackerData_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), address(a5))

private fun abiIGetAppTrackerData_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), a4.toInt(), address(a5), address(a6))

private fun abiIGetAppTrackerData_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), address(a5), address(a6))

private fun abiIGetAppTrackerData_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGetAppTrackerData_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGetAppTrackerData(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetApplicationProcesses(PartitionId: CPointer<*>?, ApplicationId: CPointer<*>?, Flags: UInt, NumApplicationProcesses: CPointer<*>?, ApplicationProcesses: CPointer<*>?): Int = checkHresult(abiIGetAppTrackerData_3(ptr, PartitionId, ApplicationId, Flags, NumApplicationProcesses, ApplicationProcesses))
    fun GetApplicationProcesses(PartitionId: CValuesRef<*>?, ApplicationId: CValuesRef<*>?, Flags: UInt, NumApplicationProcesses: CValuesRef<*>?, ApplicationProcesses: CValuesRef<*>?): Int = memScoped { GetApplicationProcesses(PartitionId?.getPointer(this), ApplicationId?.getPointer(this), Flags, NumApplicationProcesses?.getPointer(this), ApplicationProcesses?.getPointer(this)) }
    fun GetApplicationProcessDetails(ApplicationInstanceId: CPointer<*>?, ProcessId: UInt, Flags: UInt, Summary: CPointer<*>?, Statistics: CPointer<*>?, RecycleInfo: CPointer<*>?, AnyComponentsHangMonitored: CPointer<*>?): Int = checkHresult(abiIGetAppTrackerData_4(ptr, ApplicationInstanceId, ProcessId, Flags, Summary, Statistics, RecycleInfo, AnyComponentsHangMonitored))
    fun GetApplicationProcessDetails(ApplicationInstanceId: CValuesRef<*>?, ProcessId: UInt, Flags: UInt, Summary: CValuesRef<*>?, Statistics: CValuesRef<*>?, RecycleInfo: CValuesRef<*>?, AnyComponentsHangMonitored: CValuesRef<*>?): Int = memScoped { GetApplicationProcessDetails(ApplicationInstanceId?.getPointer(this), ProcessId, Flags, Summary?.getPointer(this), Statistics?.getPointer(this), RecycleInfo?.getPointer(this), AnyComponentsHangMonitored?.getPointer(this)) }
    fun GetApplicationsInProcess(ApplicationInstanceId: CPointer<*>?, ProcessId: UInt, PartitionId: CPointer<*>?, Flags: UInt, NumApplicationsInProcess: CPointer<*>?, Applications: CPointer<*>?): Int = checkHresult(abiIGetAppTrackerData_5(ptr, ApplicationInstanceId, ProcessId, PartitionId, Flags, NumApplicationsInProcess, Applications))
    fun GetApplicationsInProcess(ApplicationInstanceId: CValuesRef<*>?, ProcessId: UInt, PartitionId: CValuesRef<*>?, Flags: UInt, NumApplicationsInProcess: CValuesRef<*>?, Applications: CValuesRef<*>?): Int = memScoped { GetApplicationsInProcess(ApplicationInstanceId?.getPointer(this), ProcessId, PartitionId?.getPointer(this), Flags, NumApplicationsInProcess?.getPointer(this), Applications?.getPointer(this)) }
    fun GetComponentsInProcess(ApplicationInstanceId: CPointer<*>?, ProcessId: UInt, PartitionId: CPointer<*>?, ApplicationId: CPointer<*>?, Flags: UInt, NumComponentsInProcess: CPointer<*>?, Components: CPointer<*>?): Int = checkHresult(abiIGetAppTrackerData_6(ptr, ApplicationInstanceId, ProcessId, PartitionId, ApplicationId, Flags, NumComponentsInProcess, Components))
    fun GetComponentsInProcess(ApplicationInstanceId: CValuesRef<*>?, ProcessId: UInt, PartitionId: CValuesRef<*>?, ApplicationId: CValuesRef<*>?, Flags: UInt, NumComponentsInProcess: CValuesRef<*>?, Components: CValuesRef<*>?): Int = memScoped { GetComponentsInProcess(ApplicationInstanceId?.getPointer(this), ProcessId, PartitionId?.getPointer(this), ApplicationId?.getPointer(this), Flags, NumComponentsInProcess?.getPointer(this), Components?.getPointer(this)) }
    fun GetComponentDetails(ApplicationInstanceId: CPointer<*>?, ProcessId: UInt, Clsid: CPointer<*>?, Flags: UInt, Summary: CPointer<*>?, Statistics: CPointer<*>?, HangMonitorInfo: CPointer<*>?): Int = checkHresult(abiIGetAppTrackerData_7(ptr, ApplicationInstanceId, ProcessId, Clsid, Flags, Summary, Statistics, HangMonitorInfo))
    fun GetComponentDetails(ApplicationInstanceId: CValuesRef<*>?, ProcessId: UInt, Clsid: CValuesRef<*>?, Flags: UInt, Summary: CValuesRef<*>?, Statistics: CValuesRef<*>?, HangMonitorInfo: CValuesRef<*>?): Int = memScoped { GetComponentDetails(ApplicationInstanceId?.getPointer(this), ProcessId, Clsid?.getPointer(this), Flags, Summary?.getPointer(this), Statistics?.getPointer(this), HangMonitorInfo?.getPointer(this)) }
    fun GetTrackerDataAsCollectionObject(TopLevelCollection: CPointer<*>?): Int = checkHresult(abiIGetAppTrackerData_8(ptr, TopLevelCollection))
    fun GetTrackerDataAsCollectionObject(TopLevelCollection: CValuesRef<*>?): Int = memScoped { GetTrackerDataAsCollectionObject(TopLevelCollection?.getPointer(this)) }
    fun GetSuggestedPollingInterval(PollingIntervalInSeconds: CPointer<*>?): Int = checkHresult(abiIGetAppTrackerData_9(ptr, PollingIntervalInSeconds))
    fun GetSuggestedPollingInterval(PollingIntervalInSeconds: CValuesRef<*>?): Int = memScoped { GetSuggestedPollingInterval(PollingIntervalInSeconds?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x507c3ac8u, 0x3e12u, 0x4cb0u, 0x9366653d3e050638uL)
    }
}

interface IGetAppTrackerDataImpl {
    fun GetApplicationProcesses(PartitionId: COpaquePointer?, ApplicationId: COpaquePointer?, Flags: UInt, NumApplicationProcesses: COpaquePointer?, ApplicationProcesses: COpaquePointer?): Int
    fun GetApplicationProcessDetails(ApplicationInstanceId: COpaquePointer?, ProcessId: UInt, Flags: UInt, Summary: COpaquePointer?, Statistics: COpaquePointer?, RecycleInfo: COpaquePointer?, AnyComponentsHangMonitored: COpaquePointer?): Int
    fun GetApplicationsInProcess(ApplicationInstanceId: COpaquePointer?, ProcessId: UInt, PartitionId: COpaquePointer?, Flags: UInt, NumApplicationsInProcess: COpaquePointer?, Applications: COpaquePointer?): Int
    fun GetComponentsInProcess(ApplicationInstanceId: COpaquePointer?, ProcessId: UInt, PartitionId: COpaquePointer?, ApplicationId: COpaquePointer?, Flags: UInt, NumComponentsInProcess: COpaquePointer?, Components: COpaquePointer?): Int
    fun GetComponentDetails(ApplicationInstanceId: COpaquePointer?, ProcessId: UInt, Clsid: COpaquePointer?, Flags: UInt, Summary: COpaquePointer?, Statistics: COpaquePointer?, HangMonitorInfo: COpaquePointer?): Int
    fun GetTrackerDataAsCollectionObject(TopLevelCollection: COpaquePointer?): Int
    fun GetSuggestedPollingInterval(PollingIntervalInSeconds: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x507c3ac8u, 0x3e12u, 0x4cb0u, 0x9366653d3e050638uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x507c3ac8u, 0x3e12u, 0x4cb0u, 0x9366653d3e050638uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IGetAppTrackerDataImpl).GetApplicationProcesses(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IGetAppTrackerDataImpl).GetApplicationProcessDetails(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IGetAppTrackerDataImpl).GetApplicationsInProcess(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IGetAppTrackerDataImpl).GetComponentsInProcess(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IGetAppTrackerDataImpl).GetComponentDetails(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGetAppTrackerDataImpl).GetTrackerDataAsCollectionObject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGetAppTrackerDataImpl).GetSuggestedPollingInterval(a0) } },
            ))
        }
    }
}

private fun abiIGetContextProperties_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGetContextProperties_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGetContextProperties_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGetContextProperties(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Count(plCount: CPointer<*>?): Int = checkHresult(abiIGetContextProperties_3(ptr, plCount))
    fun Count(plCount: CValuesRef<*>?): Int = memScoped { Count(plCount?.getPointer(this)) }
    fun GetProperty(name: CPointer<*>?, pProperty: CPointer<*>?): Int = checkHresult(abiIGetContextProperties_4(ptr, name, pProperty))
    fun GetProperty(name: CValuesRef<*>?, pProperty: CValuesRef<*>?): Int = memScoped { GetProperty(name?.getPointer(this), pProperty?.getPointer(this)) }
    fun EnumNames(ppenum: CPointer<*>?): Int = checkHresult(abiIGetContextProperties_5(ptr, ppenum))
    fun EnumNames(ppenum: CValuesRef<*>?): Int = memScoped { EnumNames(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51372af4u, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)
    }
}

interface IGetContextPropertiesImpl {
    fun Count(plCount: COpaquePointer?): Int
    fun GetProperty(name: COpaquePointer?, pProperty: COpaquePointer?): Int
    fun EnumNames(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51372af4u, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51372af4u, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGetContextPropertiesImpl).Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGetContextPropertiesImpl).GetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGetContextPropertiesImpl).EnumNames(a0) } },
            ))
        }
    }
}

private fun abiIGetSecurityCallContext_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGetSecurityCallContext(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetSecurityCallContext(ppObject: CPointer<*>?): Int = checkHresult(abiIGetSecurityCallContext_7(ptr, ppObject))
    fun GetSecurityCallContext(ppObject: CValuesRef<*>?): Int = memScoped { GetSecurityCallContext(ppObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcafc823fu, 0xb441u, 0x11d1u, 0xb82b0000f8757e2auL)
    }
}

interface IGetSecurityCallContextImpl : windows.win32.system.com.IDispatchImpl {
    fun GetSecurityCallContext(ppObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcafc823fu, 0xb441u, 0x11d1u, 0xb82b0000f8757e2auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcafc823fu, 0xb441u, 0x11d1u, 0xb82b0000f8757e2auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGetSecurityCallContextImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IGetSecurityCallContextImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IGetSecurityCallContextImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IGetSecurityCallContextImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGetSecurityCallContextImpl).GetSecurityCallContext(a0) } },
            ))
        }
    }
}

private fun abiIHolder_3(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIHolder_4(self: COpaquePointer?, a0: ULong): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIHolder_5(self: COpaquePointer?, a0: ULong): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIHolder_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolder_7(self: COpaquePointer?, a0: ULong, a1: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1)

private fun abiIHolder_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIHolder_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHolder_10(self: COpaquePointer?, a0: ULong): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

open class IHolder(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AllocResource(__MIDL__IHolder0000: ULong, __MIDL__IHolder0001: CPointer<*>?): Int = checkHresult(abiIHolder_3(ptr, __MIDL__IHolder0000, __MIDL__IHolder0001))
    fun AllocResource(__MIDL__IHolder0000: ULong, __MIDL__IHolder0001: CValuesRef<*>?): Int = memScoped { AllocResource(__MIDL__IHolder0000, __MIDL__IHolder0001?.getPointer(this)) }
    fun FreeResource(__MIDL__IHolder0002: ULong): Int = checkHresult(abiIHolder_4(ptr, __MIDL__IHolder0002))
    fun TrackResource(__MIDL__IHolder0003: ULong): Int = checkHresult(abiIHolder_5(ptr, __MIDL__IHolder0003))
    fun TrackResourceS(__MIDL__IHolder0004: CPointer<*>?): Int = checkHresult(abiIHolder_6(ptr, __MIDL__IHolder0004))
    fun TrackResourceS(__MIDL__IHolder0004: CValuesRef<*>?): Int = memScoped { TrackResourceS(__MIDL__IHolder0004?.getPointer(this)) }
    fun UntrackResource(__MIDL__IHolder0005: ULong, __MIDL__IHolder0006: Int): Int = checkHresult(abiIHolder_7(ptr, __MIDL__IHolder0005, __MIDL__IHolder0006))
    fun UntrackResourceS(__MIDL__IHolder0007: CPointer<*>?, __MIDL__IHolder0008: Int): Int = checkHresult(abiIHolder_8(ptr, __MIDL__IHolder0007, __MIDL__IHolder0008))
    fun UntrackResourceS(__MIDL__IHolder0007: CValuesRef<*>?, __MIDL__IHolder0008: Int): Int = memScoped { UntrackResourceS(__MIDL__IHolder0007?.getPointer(this), __MIDL__IHolder0008) }
    fun Close(): Int = checkHresult(abiIHolder_9(ptr))
    fun RequestDestroyResource(__MIDL__IHolder0009: ULong): Int = checkHresult(abiIHolder_10(ptr, __MIDL__IHolder0009))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf6a1850u, 0x2b45u, 0x11cfu, 0xbe1000aa00a2fa25uL)
    }
}

interface IHolderImpl {
    fun AllocResource(__MIDL__IHolder0000: ULong, __MIDL__IHolder0001: COpaquePointer?): Int
    fun FreeResource(__MIDL__IHolder0002: ULong): Int
    fun TrackResource(__MIDL__IHolder0003: ULong): Int
    fun TrackResourceS(__MIDL__IHolder0004: COpaquePointer?): Int
    fun UntrackResource(__MIDL__IHolder0005: ULong, __MIDL__IHolder0006: Int): Int
    fun UntrackResourceS(__MIDL__IHolder0007: COpaquePointer?, __MIDL__IHolder0008: Int): Int
    fun Close(): Int
    fun RequestDestroyResource(__MIDL__IHolder0009: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf6a1850u, 0x2b45u, 0x11cfu, 0xbe1000aa00a2fa25uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbf6a1850u, 0x2b45u, 0x11cfu, 0xbe1000aa00a2fa25uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IHolderImpl).AllocResource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IHolderImpl).FreeResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IHolderImpl).TrackResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHolderImpl).TrackResourceS(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as IHolderImpl).UntrackResource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IHolderImpl).UntrackResourceS(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IHolderImpl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IHolderImpl).RequestDestroyResource(a0) } },
            ))
        }
    }
}

private fun abiILBEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILBEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILBEvents_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ILBEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun TargetUp(bstrServerName: CPointer<*>?, bstrClsidEng: CPointer<*>?): Int = checkHresult(abiILBEvents_3(ptr, bstrServerName, bstrClsidEng))
    fun TargetUp(bstrServerName: CValuesRef<*>?, bstrClsidEng: CValuesRef<*>?): Int = memScoped { TargetUp(bstrServerName?.getPointer(this), bstrClsidEng?.getPointer(this)) }
    fun TargetDown(bstrServerName: CPointer<*>?, bstrClsidEng: CPointer<*>?): Int = checkHresult(abiILBEvents_4(ptr, bstrServerName, bstrClsidEng))
    fun TargetDown(bstrServerName: CValuesRef<*>?, bstrClsidEng: CValuesRef<*>?): Int = memScoped { TargetDown(bstrServerName?.getPointer(this), bstrClsidEng?.getPointer(this)) }
    fun EngineDefined(bstrPropName: CPointer<*>?, varPropValue: CPointer<*>?, bstrClsidEng: CPointer<*>?): Int = checkHresult(abiILBEvents_5(ptr, bstrPropName, varPropValue, bstrClsidEng))
    fun EngineDefined(bstrPropName: CValuesRef<*>?, varPropValue: CValuesRef<*>?, bstrClsidEng: CValuesRef<*>?): Int = memScoped { EngineDefined(bstrPropName?.getPointer(this), varPropValue?.getPointer(this), bstrClsidEng?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130b4u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)
    }
}

interface ILBEventsImpl {
    fun TargetUp(bstrServerName: COpaquePointer?, bstrClsidEng: COpaquePointer?): Int
    fun TargetDown(bstrServerName: COpaquePointer?, bstrClsidEng: COpaquePointer?): Int
    fun EngineDefined(bstrPropName: COpaquePointer?, varPropValue: COpaquePointer?, bstrClsidEng: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683130b4u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x683130b4u, 0x2e50u, 0x11d2u, 0x98a500c04f8ee1c4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ILBEventsImpl).TargetUp(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ILBEventsImpl).TargetDown(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ILBEventsImpl).EngineDefined(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIMTSActivity_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMTSActivity_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMTSActivity_5(self: COpaquePointer?): Unit = method(self, 5).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIMTSActivity_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMTSActivity_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IMTSActivity(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SynchronousCall(pCall: CPointer<*>?): Int = checkHresult(abiIMTSActivity_3(ptr, pCall))
    fun SynchronousCall(pCall: CValuesRef<*>?): Int = memScoped { SynchronousCall(pCall?.getPointer(this)) }
    fun AsyncCall(pCall: CPointer<*>?): Int = checkHresult(abiIMTSActivity_4(ptr, pCall))
    fun AsyncCall(pCall: CValuesRef<*>?): Int = memScoped { AsyncCall(pCall?.getPointer(this)) }
    fun Reserved1(): Unit = abiIMTSActivity_5(ptr)
    fun BindToCurrentThread(): Int = checkHresult(abiIMTSActivity_6(ptr))
    fun UnbindFromThread(): Int = checkHresult(abiIMTSActivity_7(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51372af0u, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)
    }
}

interface IMTSActivityImpl {
    fun SynchronousCall(pCall: COpaquePointer?): Int
    fun AsyncCall(pCall: COpaquePointer?): Int
    fun BindToCurrentThread(): Int
    fun UnbindFromThread(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51372af0u, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51372af0u, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMTSActivityImpl).SynchronousCall(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMTSActivityImpl).AsyncCall(a0) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMTSActivityImpl).BindToCurrentThread() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMTSActivityImpl).UnbindFromThread() } },
            ))
        }
    }
}

private fun abiIMTSCall_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IMTSCall(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnCall(): Int = checkHresult(abiIMTSCall_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51372aefu, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)
    }
}

interface IMTSCallImpl {
    fun OnCall(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51372aefu, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51372aefu, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMTSCallImpl).OnCall() } },
            ))
        }
    }
}

private fun abiIMTSLocator_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMTSLocator(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetEventDispatcher(pUnk: CPointer<*>?): Int = checkHresult(abiIMTSLocator_7(ptr, pUnk))
    fun GetEventDispatcher(pUnk: CValuesRef<*>?): Int = memScoped { GetEventDispatcher(pUnk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd19b8bfdu, 0x7f88u, 0x11d0u, 0xb16e00aa00ba3258uL)
    }
}

interface IMTSLocatorImpl : windows.win32.system.com.IDispatchImpl {
    fun GetEventDispatcher(pUnk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd19b8bfdu, 0x7f88u, 0x11d0u, 0xb16e00aa00ba3258uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd19b8bfdu, 0x7f88u, 0x11d0u, 0xb16e00aa00ba3258uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMTSLocatorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMTSLocatorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMTSLocatorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMTSLocatorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMTSLocatorImpl).GetEventDispatcher(a0) } },
            ))
        }
    }
}

private fun abiIManagedActivationEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIManagedActivationEvents_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IManagedActivationEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateManagedStub(pInfo: CPointer<*>?, fDist: Int): Int = checkHresult(abiIManagedActivationEvents_3(ptr, pInfo, fDist))
    fun CreateManagedStub(pInfo: CValuesRef<*>?, fDist: Int): Int = memScoped { CreateManagedStub(pInfo?.getPointer(this), fDist) }
    fun DestroyManagedStub(pInfo: CPointer<*>?): Int = checkHresult(abiIManagedActivationEvents_4(ptr, pInfo))
    fun DestroyManagedStub(pInfo: CValuesRef<*>?): Int = memScoped { DestroyManagedStub(pInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5f325afu, 0x572fu, 0x46dau, 0xb8ab827c3d95d99euL)
    }
}

interface IManagedActivationEventsImpl {
    fun CreateManagedStub(pInfo: COpaquePointer?, fDist: Int): Int
    fun DestroyManagedStub(pInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5f325afu, 0x572fu, 0x46dau, 0xb8ab827c3d95d99euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa5f325afu, 0x572fu, 0x46dau, 0xb8ab827c3d95d99euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IManagedActivationEventsImpl).CreateManagedStub(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IManagedActivationEventsImpl).DestroyManagedStub(a0) } },
            ))
        }
    }
}

private fun abiIManagedObjectInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManagedObjectInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManagedObjectInfo_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIManagedObjectInfo_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IManagedObjectInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetIUnknown(pUnk: CPointer<*>?): Int = checkHresult(abiIManagedObjectInfo_3(ptr, pUnk))
    fun GetIUnknown(pUnk: CValuesRef<*>?): Int = memScoped { GetIUnknown(pUnk?.getPointer(this)) }
    fun GetIObjectControl(pCtrl: CPointer<*>?): Int = checkHresult(abiIManagedObjectInfo_4(ptr, pCtrl))
    fun GetIObjectControl(pCtrl: CValuesRef<*>?): Int = memScoped { GetIObjectControl(pCtrl?.getPointer(this)) }
    fun SetInPool(bInPool: Int, pPooledObj: CPointer<*>?): Int = checkHresult(abiIManagedObjectInfo_5(ptr, bInPool, pPooledObj))
    fun SetInPool(bInPool: Int, pPooledObj: CValuesRef<*>?): Int = memScoped { SetInPool(bInPool, pPooledObj?.getPointer(this)) }
    fun SetWrapperStrength(bStrong: Int): Int = checkHresult(abiIManagedObjectInfo_6(ptr, bStrong))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1427c51au, 0x4584u, 0x49d8u, 0x90a0c50d8086cbe9uL)
    }
}

interface IManagedObjectInfoImpl {
    fun GetIUnknown(pUnk: COpaquePointer?): Int
    fun GetIObjectControl(pCtrl: COpaquePointer?): Int
    fun SetInPool(bInPool: Int, pPooledObj: COpaquePointer?): Int
    fun SetWrapperStrength(bStrong: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1427c51au, 0x4584u, 0x49d8u, 0x90a0c50d8086cbe9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1427c51au, 0x4584u, 0x49d8u, 0x90a0c50d8086cbe9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IManagedObjectInfoImpl).GetIUnknown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IManagedObjectInfoImpl).GetIObjectControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IManagedObjectInfoImpl).SetInPool(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IManagedObjectInfoImpl).SetWrapperStrength(a0) } },
            ))
        }
    }
}

private fun abiIManagedPoolAction_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IManagedPoolAction(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun LastRelease(): Int = checkHresult(abiIManagedPoolAction_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda91b74eu, 0x5388u, 0x4783u, 0x949dc1cd5fb00506uL)
    }
}

interface IManagedPoolActionImpl {
    fun LastRelease(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda91b74eu, 0x5388u, 0x4783u, 0x949dc1cd5fb00506uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xda91b74eu, 0x5388u, 0x4783u, 0x949dc1cd5fb00506uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IManagedPoolActionImpl).LastRelease() } },
            ))
        }
    }
}

private fun abiIManagedPooledObj_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IManagedPooledObj(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetHeld(m_bHeld: Int): Int = checkHresult(abiIManagedPooledObj_3(ptr, m_bHeld))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc5da4beau, 0x1b42u, 0x4437u, 0x8926b6a38860a770uL)
    }
}

interface IManagedPooledObjImpl {
    fun SetHeld(m_bHeld: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc5da4beau, 0x1b42u, 0x4437u, 0x8926b6a38860a770uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc5da4beau, 0x1b42u, 0x4437u, 0x8926b6a38860a770uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IManagedPooledObjImpl).SetHeld(a0) } },
            ))
        }
    }
}

private fun abiIMessageMover_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMessageMover_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMessageMover_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMessageMover_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMessageMover_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMessageMover_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMessageMover_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMessageMover(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_SourcePath(pVal: CPointer<*>?): Int = checkHresult(abiIMessageMover_7(ptr, pVal))
    fun get_SourcePath(pVal: CValuesRef<*>?): Int = memScoped { get_SourcePath(pVal?.getPointer(this)) }
    fun put_SourcePath(newVal: CPointer<*>?): Int = checkHresult(abiIMessageMover_8(ptr, newVal))
    fun put_SourcePath(newVal: CValuesRef<*>?): Int = memScoped { put_SourcePath(newVal?.getPointer(this)) }
    fun get_DestPath(pVal: CPointer<*>?): Int = checkHresult(abiIMessageMover_9(ptr, pVal))
    fun get_DestPath(pVal: CValuesRef<*>?): Int = memScoped { get_DestPath(pVal?.getPointer(this)) }
    fun put_DestPath(newVal: CPointer<*>?): Int = checkHresult(abiIMessageMover_10(ptr, newVal))
    fun put_DestPath(newVal: CValuesRef<*>?): Int = memScoped { put_DestPath(newVal?.getPointer(this)) }
    fun get_CommitBatchSize(pVal: CPointer<*>?): Int = checkHresult(abiIMessageMover_11(ptr, pVal))
    fun get_CommitBatchSize(pVal: CValuesRef<*>?): Int = memScoped { get_CommitBatchSize(pVal?.getPointer(this)) }
    fun put_CommitBatchSize(newVal: Int): Int = checkHresult(abiIMessageMover_12(ptr, newVal))
    fun MoveMessages(plMessagesMoved: CPointer<*>?): Int = checkHresult(abiIMessageMover_13(ptr, plMessagesMoved))
    fun MoveMessages(plMessagesMoved: CValuesRef<*>?): Int = memScoped { MoveMessages(plMessagesMoved?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x588a085au, 0xb795u, 0x11d1u, 0x805400c04fc340eeuL)
    }
}

interface IMessageMoverImpl : windows.win32.system.com.IDispatchImpl {
    fun get_SourcePath(pVal: COpaquePointer?): Int
    fun put_SourcePath(newVal: COpaquePointer?): Int
    fun get_DestPath(pVal: COpaquePointer?): Int
    fun put_DestPath(newVal: COpaquePointer?): Int
    fun get_CommitBatchSize(pVal: COpaquePointer?): Int
    fun put_CommitBatchSize(newVal: Int): Int
    fun MoveMessages(plMessagesMoved: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x588a085au, 0xb795u, 0x11d1u, 0x805400c04fc340eeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x588a085au, 0xb795u, 0x11d1u, 0x805400c04fc340eeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMessageMoverImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMessageMoverImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMessageMoverImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMessageMoverImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMessageMoverImpl).get_SourcePath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMessageMoverImpl).put_SourcePath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMessageMoverImpl).get_DestPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMessageMoverImpl).put_DestPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMessageMoverImpl).get_CommitBatchSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMessageMoverImpl).put_CommitBatchSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMessageMoverImpl).MoveMessages(a0) } },
            ))
        }
    }
}

private fun abiIMtsEventInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMtsEventInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMtsEventInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMtsEventInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMtsEventInfo_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IMtsEventInfo(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Names(pUnk: CPointer<*>?): Int = checkHresult(abiIMtsEventInfo_7(ptr, pUnk))
    fun get_Names(pUnk: CValuesRef<*>?): Int = memScoped { get_Names(pUnk?.getPointer(this)) }
    fun get_DisplayName(sDisplayName: CPointer<*>?): Int = checkHresult(abiIMtsEventInfo_8(ptr, sDisplayName))
    fun get_DisplayName(sDisplayName: CValuesRef<*>?): Int = memScoped { get_DisplayName(sDisplayName?.getPointer(this)) }
    fun get_EventID(sGuidEventID: CPointer<*>?): Int = checkHresult(abiIMtsEventInfo_9(ptr, sGuidEventID))
    fun get_EventID(sGuidEventID: CValuesRef<*>?): Int = memScoped { get_EventID(sGuidEventID?.getPointer(this)) }
    fun get_Count(lCount: CPointer<*>?): Int = checkHresult(abiIMtsEventInfo_10(ptr, lCount))
    fun get_Count(lCount: CValuesRef<*>?): Int = memScoped { get_Count(lCount?.getPointer(this)) }
    fun get_Value(sKey: CPointer<*>?, pVal: CPointer<*>?): Int = checkHresult(abiIMtsEventInfo_11(ptr, sKey, pVal))
    fun get_Value(sKey: CValuesRef<*>?, pVal: CValuesRef<*>?): Int = memScoped { get_Value(sKey?.getPointer(this), pVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd56c3dc1u, 0x8482u, 0x11d0u, 0xb17000aa00ba3258uL)
    }
}

interface IMtsEventInfoImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Names(pUnk: COpaquePointer?): Int
    fun get_DisplayName(sDisplayName: COpaquePointer?): Int
    fun get_EventID(sGuidEventID: COpaquePointer?): Int
    fun get_Count(lCount: COpaquePointer?): Int
    fun get_Value(sKey: COpaquePointer?, pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd56c3dc1u, 0x8482u, 0x11d0u, 0xb17000aa00ba3258uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd56c3dc1u, 0x8482u, 0x11d0u, 0xb17000aa00ba3258uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMtsEventInfoImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMtsEventInfoImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMtsEventInfoImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMtsEventInfoImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMtsEventInfoImpl).get_Names(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMtsEventInfoImpl).get_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMtsEventInfoImpl).get_EventID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMtsEventInfoImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMtsEventInfoImpl).get_Value(a0, a1) } },
            ))
        }
    }
}

private fun abiIMtsEvents_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMtsEvents_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMtsEvents_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMtsEvents_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMtsEvents_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMtsEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_PackageName(pVal: CPointer<*>?): Int = checkHresult(abiIMtsEvents_7(ptr, pVal))
    fun get_PackageName(pVal: CValuesRef<*>?): Int = memScoped { get_PackageName(pVal?.getPointer(this)) }
    fun get_PackageGuid(pVal: CPointer<*>?): Int = checkHresult(abiIMtsEvents_8(ptr, pVal))
    fun get_PackageGuid(pVal: CValuesRef<*>?): Int = memScoped { get_PackageGuid(pVal?.getPointer(this)) }
    fun PostEvent(vEvent: CPointer<*>?): Int = checkHresult(abiIMtsEvents_9(ptr, vEvent))
    fun PostEvent(vEvent: CValuesRef<*>?): Int = memScoped { PostEvent(vEvent?.getPointer(this)) }
    fun get_FireEvents(pVal: CPointer<*>?): Int = checkHresult(abiIMtsEvents_10(ptr, pVal))
    fun get_FireEvents(pVal: CValuesRef<*>?): Int = memScoped { get_FireEvents(pVal?.getPointer(this)) }
    fun GetProcessID(id: CPointer<*>?): Int = checkHresult(abiIMtsEvents_11(ptr, id))
    fun GetProcessID(id: CValuesRef<*>?): Int = memScoped { GetProcessID(id?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbacedf4du, 0x74abu, 0x11d0u, 0xb16200aa00ba3258uL)
    }
}

interface IMtsEventsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_PackageName(pVal: COpaquePointer?): Int
    fun get_PackageGuid(pVal: COpaquePointer?): Int
    fun PostEvent(vEvent: COpaquePointer?): Int
    fun get_FireEvents(pVal: COpaquePointer?): Int
    fun GetProcessID(id: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbacedf4du, 0x74abu, 0x11d0u, 0xb16200aa00ba3258uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbacedf4du, 0x74abu, 0x11d0u, 0xb16200aa00ba3258uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMtsEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMtsEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMtsEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMtsEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMtsEventsImpl).get_PackageName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMtsEventsImpl).get_PackageGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMtsEventsImpl).PostEvent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMtsEventsImpl).get_FireEvents(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMtsEventsImpl).GetProcessID(a0) } },
            ))
        }
    }
}

private fun abiIMtsGrp_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMtsGrp_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMtsGrp_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IMtsGrp(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(pVal: CPointer<*>?): Int = checkHresult(abiIMtsGrp_7(ptr, pVal))
    fun get_Count(pVal: CValuesRef<*>?): Int = memScoped { get_Count(pVal?.getPointer(this)) }
    fun Item(lIndex: Int, ppUnkDispatcher: CPointer<*>?): Int = checkHresult(abiIMtsGrp_8(ptr, lIndex, ppUnkDispatcher))
    fun Item(lIndex: Int, ppUnkDispatcher: CValuesRef<*>?): Int = memScoped { Item(lIndex, ppUnkDispatcher?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiIMtsGrp_9(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b2e958cu, 0x393u, 0x11d1u, 0xb1ab00aa00ba3258uL)
    }
}

interface IMtsGrpImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(pVal: COpaquePointer?): Int
    fun Item(lIndex: Int, ppUnkDispatcher: COpaquePointer?): Int
    fun Refresh(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b2e958cu, 0x393u, 0x11d1u, 0xb1ab00aa00ba3258uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4b2e958cu, 0x393u, 0x11d1u, 0xb1ab00aa00ba3258uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMtsGrpImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMtsGrpImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMtsGrpImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMtsGrpImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMtsGrpImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IMtsGrpImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMtsGrpImpl).Refresh() } },
            ))
        }
    }
}

private fun abiIObjPool_3(self: COpaquePointer?): Unit = method(self, 3).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIObjPool_4(self: COpaquePointer?): Unit = method(self, 4).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIObjPool_5(self: COpaquePointer?): Unit = method(self, 5).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIObjPool_6(self: COpaquePointer?): Unit = method(self, 6).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIObjPool_7(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 7).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIObjPool_8(self: COpaquePointer?): Unit = method(self, 8).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIObjPool_9(self: COpaquePointer?): Unit = method(self, 9).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

open class IObjPool(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Reserved1(): Unit = abiIObjPool_3(ptr)
    fun Reserved2(): Unit = abiIObjPool_4(ptr)
    fun Reserved3(): Unit = abiIObjPool_5(ptr)
    fun Reserved4(): Unit = abiIObjPool_6(ptr)
    fun PutEndTx(pObj: CPointer<*>?): Unit = abiIObjPool_7(ptr, pObj)
    fun PutEndTx(pObj: CValuesRef<*>?): Unit = memScoped { PutEndTx(pObj?.getPointer(this)) }
    fun Reserved5(): Unit = abiIObjPool_8(ptr)
    fun Reserved6(): Unit = abiIObjPool_9(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d8805a0u, 0x2ea7u, 0x11d1u, 0xb1cc00aa00ba3258uL)
    }
}

interface IObjPoolImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d8805a0u, 0x2ea7u, 0x11d1u, 0xb1cc00aa00ba3258uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7d8805a0u, 0x2ea7u, 0x11d1u, 0xb1cc00aa00ba3258uL)), listOf(
                null,
                null,
                null,
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIObjectConstruct_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IObjectConstruct(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Construct(pCtorObj: CPointer<*>?): Int = checkHresult(abiIObjectConstruct_3(ptr, pCtorObj))
    fun Construct(pCtorObj: CValuesRef<*>?): Int = memScoped { Construct(pCtorObj?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41c4f8b3u, 0x7439u, 0x11d2u, 0x98cb00c04f8ee1c4uL)
    }
}

interface IObjectConstructImpl {
    fun Construct(pCtorObj: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41c4f8b3u, 0x7439u, 0x11d2u, 0x98cb00c04f8ee1c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x41c4f8b3u, 0x7439u, 0x11d2u, 0x98cb00c04f8ee1c4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IObjectConstructImpl).Construct(a0) } },
            ))
        }
    }
}

private fun abiIObjectConstructString_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IObjectConstructString(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ConstructString(pVal: CPointer<*>?): Int = checkHresult(abiIObjectConstructString_7(ptr, pVal))
    fun get_ConstructString(pVal: CValuesRef<*>?): Int = memScoped { get_ConstructString(pVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41c4f8b2u, 0x7439u, 0x11d2u, 0x98cb00c04f8ee1c4uL)
    }
}

interface IObjectConstructStringImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ConstructString(pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41c4f8b2u, 0x7439u, 0x11d2u, 0x98cb00c04f8ee1c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x41c4f8b2u, 0x7439u, 0x11d2u, 0x98cb00c04f8ee1c4uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IObjectConstructStringImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IObjectConstructStringImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IObjectConstructStringImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IObjectConstructStringImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IObjectConstructStringImpl).get_ConstructString(a0) } },
            ))
        }
    }
}

private fun abiIObjectContext_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIObjectContext_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIObjectContext_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIObjectContext_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIObjectContext_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIObjectContext_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIObjectContext_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIObjectContext_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IObjectContext(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateInstance(rclsid: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIObjectContext_3(ptr, rclsid, riid, ppv))
    fun CreateInstance(rclsid: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateInstance(rclsid?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }
    fun SetComplete(): Int = checkHresult(abiIObjectContext_4(ptr))
    fun SetAbort(): Int = checkHresult(abiIObjectContext_5(ptr))
    fun EnableCommit(): Int = checkHresult(abiIObjectContext_6(ptr))
    fun DisableCommit(): Int = checkHresult(abiIObjectContext_7(ptr))
    fun IsInTransaction(): Int = abiIObjectContext_8(ptr)
    fun IsSecurityEnabled(): Int = abiIObjectContext_9(ptr)
    fun IsCallerInRole(bstrRole: CPointer<*>?, pfIsInRole: CPointer<*>?): Int = checkHresult(abiIObjectContext_10(ptr, bstrRole, pfIsInRole))
    fun IsCallerInRole(bstrRole: CValuesRef<*>?, pfIsInRole: CValuesRef<*>?): Int = memScoped { IsCallerInRole(bstrRole?.getPointer(this), pfIsInRole?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51372ae0u, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)
    }
}

interface IObjectContextImpl {
    fun CreateInstance(rclsid: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun SetComplete(): Int
    fun SetAbort(): Int
    fun EnableCommit(): Int
    fun DisableCommit(): Int
    fun IsInTransaction(): Int
    fun IsSecurityEnabled(): Int
    fun IsCallerInRole(bstrRole: COpaquePointer?, pfIsInRole: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51372ae0u, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51372ae0u, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IObjectContextImpl).CreateInstance(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IObjectContextImpl).SetComplete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IObjectContextImpl).SetAbort() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IObjectContextImpl).EnableCommit() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IObjectContextImpl).DisableCommit() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IObjectContextImpl).IsInTransaction() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IObjectContextImpl).IsSecurityEnabled() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IObjectContextImpl).IsCallerInRole(a0, a1) } },
            ))
        }
    }
}

private fun abiIObjectContextActivity_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IObjectContextActivity(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetActivityId(pGUID: CPointer<*>?): Int = checkHresult(abiIObjectContextActivity_3(ptr, pGUID))
    fun GetActivityId(pGUID: CValuesRef<*>?): Int = memScoped { GetActivityId(pGUID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51372afcu, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)
    }
}

interface IObjectContextActivityImpl {
    fun GetActivityId(pGUID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51372afcu, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51372afcu, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IObjectContextActivityImpl).GetActivityId(a0) } },
            ))
        }
    }
}

private fun abiIObjectContextInfo_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIObjectContextInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIObjectContextInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIObjectContextInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIObjectContextInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IObjectContextInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsInTransaction(): Int = abiIObjectContextInfo_3(ptr)
    fun GetTransaction(pptrans: CPointer<*>?): Int = checkHresult(abiIObjectContextInfo_4(ptr, pptrans))
    fun GetTransaction(pptrans: CValuesRef<*>?): Int = memScoped { GetTransaction(pptrans?.getPointer(this)) }
    fun GetTransactionId(pGuid: CPointer<*>?): Int = checkHresult(abiIObjectContextInfo_5(ptr, pGuid))
    fun GetTransactionId(pGuid: CValuesRef<*>?): Int = memScoped { GetTransactionId(pGuid?.getPointer(this)) }
    fun GetActivityId(pGUID: CPointer<*>?): Int = checkHresult(abiIObjectContextInfo_6(ptr, pGUID))
    fun GetActivityId(pGUID: CValuesRef<*>?): Int = memScoped { GetActivityId(pGUID?.getPointer(this)) }
    fun GetContextId(pGuid: CPointer<*>?): Int = checkHresult(abiIObjectContextInfo_7(ptr, pGuid))
    fun GetContextId(pGuid: CValuesRef<*>?): Int = memScoped { GetContextId(pGuid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75b52ddbu, 0xe8edu, 0x11d1u, 0x93ad00aa00ba3258uL)
    }
}

interface IObjectContextInfoImpl {
    fun IsInTransaction(): Int
    fun GetTransaction(pptrans: COpaquePointer?): Int
    fun GetTransactionId(pGuid: COpaquePointer?): Int
    fun GetActivityId(pGUID: COpaquePointer?): Int
    fun GetContextId(pGuid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75b52ddbu, 0xe8edu, 0x11d1u, 0x93ad00aa00ba3258uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x75b52ddbu, 0xe8edu, 0x11d1u, 0x93ad00aa00ba3258uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IObjectContextInfoImpl).IsInTransaction() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IObjectContextInfoImpl).GetTransaction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IObjectContextInfoImpl).GetTransactionId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IObjectContextInfoImpl).GetActivityId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IObjectContextInfoImpl).GetContextId(a0) } },
            ))
        }
    }
}

private fun abiIObjectContextInfo2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIObjectContextInfo2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIObjectContextInfo2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IObjectContextInfo2(ptr: COpaquePointer) : IObjectContextInfo(ptr) {
    fun GetPartitionId(pGuid: CPointer<*>?): Int = checkHresult(abiIObjectContextInfo2_8(ptr, pGuid))
    fun GetPartitionId(pGuid: CValuesRef<*>?): Int = memScoped { GetPartitionId(pGuid?.getPointer(this)) }
    fun GetApplicationId(pGuid: CPointer<*>?): Int = checkHresult(abiIObjectContextInfo2_9(ptr, pGuid))
    fun GetApplicationId(pGuid: CValuesRef<*>?): Int = memScoped { GetApplicationId(pGuid?.getPointer(this)) }
    fun GetApplicationInstanceId(pGuid: CPointer<*>?): Int = checkHresult(abiIObjectContextInfo2_10(ptr, pGuid))
    fun GetApplicationInstanceId(pGuid: CValuesRef<*>?): Int = memScoped { GetApplicationInstanceId(pGuid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x594be71au, 0x4bc4u, 0x438bu, 0x9197cfd176248b09uL)
    }
}

interface IObjectContextInfo2Impl : IObjectContextInfoImpl {
    fun GetPartitionId(pGuid: COpaquePointer?): Int
    fun GetApplicationId(pGuid: COpaquePointer?): Int
    fun GetApplicationInstanceId(pGuid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x594be71au, 0x4bc4u, 0x438bu, 0x9197cfd176248b09uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x594be71au, 0x4bc4u, 0x438bu, 0x9197cfd176248b09uL), guidOf(0x75b52ddbu, 0xe8edu, 0x11d1u, 0x93ad00aa00ba3258uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IObjectContextInfo2Impl).IsInTransaction() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IObjectContextInfo2Impl).GetTransaction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IObjectContextInfo2Impl).GetTransactionId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IObjectContextInfo2Impl).GetActivityId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IObjectContextInfo2Impl).GetContextId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IObjectContextInfo2Impl).GetPartitionId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IObjectContextInfo2Impl).GetApplicationId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IObjectContextInfo2Impl).GetApplicationInstanceId(a0) } },
            ))
        }
    }
}

private fun abiIObjectContextTip_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IObjectContextTip(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetTipUrl(pTipUrl: CPointer<*>?): Int = checkHresult(abiIObjectContextTip_3(ptr, pTipUrl))
    fun GetTipUrl(pTipUrl: CValuesRef<*>?): Int = memScoped { GetTipUrl(pTipUrl?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92fd41cau, 0xbad9u, 0x11d2u, 0x9a2d00c04f797bc9uL)
    }
}

interface IObjectContextTipImpl {
    fun GetTipUrl(pTipUrl: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92fd41cau, 0xbad9u, 0x11d2u, 0x9a2d00c04f797bc9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x92fd41cau, 0xbad9u, 0x11d2u, 0x9a2d00c04f797bc9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IObjectContextTipImpl).GetTipUrl(a0) } },
            ))
        }
    }
}

private fun abiIObjectControl_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIObjectControl_4(self: COpaquePointer?): Unit = method(self, 4).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIObjectControl_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IObjectControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Activate(): Int = checkHresult(abiIObjectControl_3(ptr))
    fun Deactivate(): Unit = abiIObjectControl_4(ptr)
    fun CanBePooled(): Int = abiIObjectControl_5(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51372aecu, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)
    }
}

interface IObjectControlImpl {
    fun Activate(): Int
    fun CanBePooled(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51372aecu, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51372aecu, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IObjectControlImpl).Activate() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IObjectControlImpl).CanBePooled() } },
            ))
        }
    }
}

private fun abiIPlaybackControl_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPlaybackControl_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPlaybackControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun FinalClientRetry(): Int = checkHresult(abiIPlaybackControl_3(ptr))
    fun FinalServerRetry(): Int = checkHresult(abiIPlaybackControl_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51372afdu, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)
    }
}

interface IPlaybackControlImpl {
    fun FinalClientRetry(): Int
    fun FinalServerRetry(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51372afdu, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51372afdu, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPlaybackControlImpl).FinalClientRetry() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPlaybackControlImpl).FinalServerRetry() } },
            ))
        }
    }
}

private fun abiIPoolManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPoolManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun ShutdownPool(CLSIDOrProgID: CPointer<*>?): Int = checkHresult(abiIPoolManager_7(ptr, CLSIDOrProgID))
    fun ShutdownPool(CLSIDOrProgID: CValuesRef<*>?): Int = memScoped { ShutdownPool(CLSIDOrProgID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa469861u, 0x5a91u, 0x43a0u, 0x99b6d5e179bb0631uL)
    }
}

interface IPoolManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun ShutdownPool(CLSIDOrProgID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa469861u, 0x5a91u, 0x43a0u, 0x99b6d5e179bb0631uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa469861u, 0x5a91u, 0x43a0u, 0x99b6d5e179bb0631uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPoolManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPoolManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPoolManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPoolManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPoolManagerImpl).ShutdownPool(a0) } },
            ))
        }
    }
}

private fun abiIProcessInitializer_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessInitializer_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IProcessInitializer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Startup(punkProcessControl: CPointer<*>?): Int = checkHresult(abiIProcessInitializer_3(ptr, punkProcessControl))
    fun Startup(punkProcessControl: CValuesRef<*>?): Int = memScoped { Startup(punkProcessControl?.getPointer(this)) }
    fun Shutdown(): Int = checkHresult(abiIProcessInitializer_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1113f52du, 0xdc7fu, 0x4943u, 0xaed688d04027e32auL)
    }
}

interface IProcessInitializerImpl {
    fun Startup(punkProcessControl: COpaquePointer?): Int
    fun Shutdown(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1113f52du, 0xdc7fu, 0x4943u, 0xaed688d04027e32auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1113f52du, 0xdc7fu, 0x4943u, 0xaed688d04027e32auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProcessInitializerImpl).Startup(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IProcessInitializerImpl).Shutdown() } },
            ))
        }
    }
}

private fun abiISecurityCallContext_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecurityCallContext_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISecurityCallContext_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecurityCallContext_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISecurityCallContext_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecurityCallContext_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ISecurityCallContext(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiISecurityCallContext_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get_Item(name: CPointer<*>?, pItem: CPointer<*>?): Int = checkHresult(abiISecurityCallContext_8(ptr, name, pItem))
    fun get_Item(name: CValuesRef<*>?, pItem: CValuesRef<*>?): Int = memScoped { get_Item(name?.getPointer(this), pItem?.getPointer(this)) }
    fun get__NewEnum(ppEnum: CPointer<*>?): Int = checkHresult(abiISecurityCallContext_9(ptr, ppEnum))
    fun get__NewEnum(ppEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppEnum?.getPointer(this)) }
    fun IsCallerInRole(bstrRole: CPointer<*>?, pfInRole: CPointer<*>?): Int = checkHresult(abiISecurityCallContext_10(ptr, bstrRole, pfInRole))
    fun IsCallerInRole(bstrRole: CValuesRef<*>?, pfInRole: CValuesRef<*>?): Int = memScoped { IsCallerInRole(bstrRole?.getPointer(this), pfInRole?.getPointer(this)) }
    fun IsSecurityEnabled(pfIsEnabled: CPointer<*>?): Int = checkHresult(abiISecurityCallContext_11(ptr, pfIsEnabled))
    fun IsSecurityEnabled(pfIsEnabled: CValuesRef<*>?): Int = memScoped { IsSecurityEnabled(pfIsEnabled?.getPointer(this)) }
    fun IsUserInRole(pUser: CPointer<*>?, bstrRole: CPointer<*>?, pfInRole: CPointer<*>?): Int = checkHresult(abiISecurityCallContext_12(ptr, pUser, bstrRole, pfInRole))
    fun IsUserInRole(pUser: CValuesRef<*>?, bstrRole: CValuesRef<*>?, pfInRole: CValuesRef<*>?): Int = memScoped { IsUserInRole(pUser?.getPointer(this), bstrRole?.getPointer(this), pfInRole?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcafc823eu, 0xb441u, 0x11d1u, 0xb82b0000f8757e2auL)
    }
}

interface ISecurityCallContextImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get_Item(name: COpaquePointer?, pItem: COpaquePointer?): Int
    fun get__NewEnum(ppEnum: COpaquePointer?): Int
    fun IsCallerInRole(bstrRole: COpaquePointer?, pfInRole: COpaquePointer?): Int
    fun IsSecurityEnabled(pfIsEnabled: COpaquePointer?): Int
    fun IsUserInRole(pUser: COpaquePointer?, bstrRole: COpaquePointer?, pfInRole: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcafc823eu, 0xb441u, 0x11d1u, 0xb82b0000f8757e2auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcafc823eu, 0xb441u, 0x11d1u, 0xb82b0000f8757e2auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISecurityCallContextImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISecurityCallContextImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISecurityCallContextImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISecurityCallContextImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISecurityCallContextImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISecurityCallContextImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISecurityCallContextImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISecurityCallContextImpl).IsCallerInRole(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISecurityCallContextImpl).IsSecurityEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISecurityCallContextImpl).IsUserInRole(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISecurityCallersColl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecurityCallersColl_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISecurityCallersColl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISecurityCallersColl(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiISecurityCallersColl_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get_Item(lIndex: Int, pObj: CPointer<*>?): Int = checkHresult(abiISecurityCallersColl_8(ptr, lIndex, pObj))
    fun get_Item(lIndex: Int, pObj: CValuesRef<*>?): Int = memScoped { get_Item(lIndex, pObj?.getPointer(this)) }
    fun get__NewEnum(ppEnum: CPointer<*>?): Int = checkHresult(abiISecurityCallersColl_9(ptr, ppEnum))
    fun get__NewEnum(ppEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcafc823du, 0xb441u, 0x11d1u, 0xb82b0000f8757e2auL)
    }
}

interface ISecurityCallersCollImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get_Item(lIndex: Int, pObj: COpaquePointer?): Int
    fun get__NewEnum(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcafc823du, 0xb441u, 0x11d1u, 0xb82b0000f8757e2auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcafc823du, 0xb441u, 0x11d1u, 0xb82b0000f8757e2auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISecurityCallersCollImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISecurityCallersCollImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISecurityCallersCollImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISecurityCallersCollImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISecurityCallersCollImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISecurityCallersCollImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISecurityCallersCollImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiISecurityIdentityColl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecurityIdentityColl_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISecurityIdentityColl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISecurityIdentityColl(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiISecurityIdentityColl_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get_Item(name: CPointer<*>?, pItem: CPointer<*>?): Int = checkHresult(abiISecurityIdentityColl_8(ptr, name, pItem))
    fun get_Item(name: CValuesRef<*>?, pItem: CValuesRef<*>?): Int = memScoped { get_Item(name?.getPointer(this), pItem?.getPointer(this)) }
    fun get__NewEnum(ppEnum: CPointer<*>?): Int = checkHresult(abiISecurityIdentityColl_9(ptr, ppEnum))
    fun get__NewEnum(ppEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcafc823cu, 0xb441u, 0x11d1u, 0xb82b0000f8757e2auL)
    }
}

interface ISecurityIdentityCollImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get_Item(name: COpaquePointer?, pItem: COpaquePointer?): Int
    fun get__NewEnum(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcafc823cu, 0xb441u, 0x11d1u, 0xb82b0000f8757e2auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcafc823cu, 0xb441u, 0x11d1u, 0xb82b0000f8757e2auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISecurityIdentityCollImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISecurityIdentityCollImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISecurityIdentityCollImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISecurityIdentityCollImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISecurityIdentityCollImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISecurityIdentityCollImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISecurityIdentityCollImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiISecurityProperty_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecurityProperty_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecurityProperty_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecurityProperty_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecurityProperty_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISecurityProperty(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDirectCreatorSID(pSID: CPointer<*>?): Int = checkHresult(abiISecurityProperty_3(ptr, pSID))
    fun GetDirectCreatorSID(pSID: CValuesRef<*>?): Int = memScoped { GetDirectCreatorSID(pSID?.getPointer(this)) }
    fun GetOriginalCreatorSID(pSID: CPointer<*>?): Int = checkHresult(abiISecurityProperty_4(ptr, pSID))
    fun GetOriginalCreatorSID(pSID: CValuesRef<*>?): Int = memScoped { GetOriginalCreatorSID(pSID?.getPointer(this)) }
    fun GetDirectCallerSID(pSID: CPointer<*>?): Int = checkHresult(abiISecurityProperty_5(ptr, pSID))
    fun GetDirectCallerSID(pSID: CValuesRef<*>?): Int = memScoped { GetDirectCallerSID(pSID?.getPointer(this)) }
    fun GetOriginalCallerSID(pSID: CPointer<*>?): Int = checkHresult(abiISecurityProperty_6(ptr, pSID))
    fun GetOriginalCallerSID(pSID: CValuesRef<*>?): Int = memScoped { GetOriginalCallerSID(pSID?.getPointer(this)) }
    fun ReleaseSID(pSID: CPointer<*>?): Int = checkHresult(abiISecurityProperty_7(ptr, pSID))
    fun ReleaseSID(pSID: CValuesRef<*>?): Int = memScoped { ReleaseSID(pSID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51372aeau, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)
    }
}

interface ISecurityPropertyImpl {
    fun GetDirectCreatorSID(pSID: COpaquePointer?): Int
    fun GetOriginalCreatorSID(pSID: COpaquePointer?): Int
    fun GetDirectCallerSID(pSID: COpaquePointer?): Int
    fun GetOriginalCallerSID(pSID: COpaquePointer?): Int
    fun ReleaseSID(pSID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51372aeau, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51372aeau, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISecurityPropertyImpl).GetDirectCreatorSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISecurityPropertyImpl).GetOriginalCreatorSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISecurityPropertyImpl).GetDirectCallerSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISecurityPropertyImpl).GetOriginalCallerSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISecurityPropertyImpl).ReleaseSID(a0) } },
            ))
        }
    }
}

private fun abiISelectCOMLBServer_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISelectCOMLBServer_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISelectCOMLBServer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Init(): Int = checkHresult(abiISelectCOMLBServer_3(ptr))
    fun GetLBServer(pUnk: CPointer<*>?): Int = checkHresult(abiISelectCOMLBServer_4(ptr, pUnk))
    fun GetLBServer(pUnk: CValuesRef<*>?): Int = memScoped { GetLBServer(pUnk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcf443f4u, 0x3f8au, 0x4872u, 0xb9f0369a796d12d6uL)
    }
}

interface ISelectCOMLBServerImpl {
    fun Init(): Int
    fun GetLBServer(pUnk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcf443f4u, 0x3f8au, 0x4872u, 0xb9f0369a796d12d6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcf443f4u, 0x3f8au, 0x4872u, 0xb9f0369a796d12d6uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISelectCOMLBServerImpl).Init() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISelectCOMLBServerImpl).GetLBServer(a0) } },
            ))
        }
    }
}

private fun abiISendMethodEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiISendMethodEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: Int, a4: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3, a4)

open class ISendMethodEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SendMethodCall(pIdentity: CPointer<*>?, riid: CPointer<*>?, dwMeth: UInt): Int = checkHresult(abiISendMethodEvents_3(ptr, pIdentity, riid, dwMeth))
    fun SendMethodCall(pIdentity: CValuesRef<*>?, riid: CValuesRef<*>?, dwMeth: UInt): Int = memScoped { SendMethodCall(pIdentity?.getPointer(this), riid?.getPointer(this), dwMeth) }
    fun SendMethodReturn(pIdentity: CPointer<*>?, riid: CPointer<*>?, dwMeth: UInt, hrCall: Int, hrServer: Int): Int = checkHresult(abiISendMethodEvents_4(ptr, pIdentity, riid, dwMeth, hrCall, hrServer))
    fun SendMethodReturn(pIdentity: CValuesRef<*>?, riid: CValuesRef<*>?, dwMeth: UInt, hrCall: Int, hrServer: Int): Int = memScoped { SendMethodReturn(pIdentity?.getPointer(this), riid?.getPointer(this), dwMeth, hrCall, hrServer) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2732fd59u, 0xb2b4u, 0x4d44u, 0x878c8b8f09626008uL)
    }
}

interface ISendMethodEventsImpl {
    fun SendMethodCall(pIdentity: COpaquePointer?, riid: COpaquePointer?, dwMeth: UInt): Int
    fun SendMethodReturn(pIdentity: COpaquePointer?, riid: COpaquePointer?, dwMeth: UInt, hrCall: Int, hrServer: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2732fd59u, 0xb2b4u, 0x4d44u, 0x878c8b8f09626008uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2732fd59u, 0xb2b4u, 0x4d44u, 0x878c8b8f09626008uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ISendMethodEventsImpl).SendMethodCall(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int, a4: Int -> implemented(self) { (it as ISendMethodEventsImpl).SendMethodReturn(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIServiceActivity_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIServiceActivity_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIServiceActivity_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIServiceActivity_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IServiceActivity(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SynchronousCall(pIServiceCall: CPointer<*>?): Int = checkHresult(abiIServiceActivity_3(ptr, pIServiceCall))
    fun SynchronousCall(pIServiceCall: CValuesRef<*>?): Int = memScoped { SynchronousCall(pIServiceCall?.getPointer(this)) }
    fun AsynchronousCall(pIServiceCall: CPointer<*>?): Int = checkHresult(abiIServiceActivity_4(ptr, pIServiceCall))
    fun AsynchronousCall(pIServiceCall: CValuesRef<*>?): Int = memScoped { AsynchronousCall(pIServiceCall?.getPointer(this)) }
    fun BindToCurrentThread(): Int = checkHresult(abiIServiceActivity_5(ptr))
    fun UnbindFromThread(): Int = checkHresult(abiIServiceActivity_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x67532e0cu, 0x9e2fu, 0x4450u, 0xa354035633944e17uL)
    }
}

interface IServiceActivityImpl {
    fun SynchronousCall(pIServiceCall: COpaquePointer?): Int
    fun AsynchronousCall(pIServiceCall: COpaquePointer?): Int
    fun BindToCurrentThread(): Int
    fun UnbindFromThread(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x67532e0cu, 0x9e2fu, 0x4450u, 0xa354035633944e17uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x67532e0cu, 0x9e2fu, 0x4450u, 0xa354035633944e17uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServiceActivityImpl).SynchronousCall(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServiceActivityImpl).AsynchronousCall(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IServiceActivityImpl).BindToCurrentThread() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IServiceActivityImpl).UnbindFromThread() } },
            ))
        }
    }
}

private fun abiIServiceCall_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IServiceCall(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnCall(): Int = checkHresult(abiIServiceCall_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd3e2e12u, 0x42ddu, 0x40f4u, 0xa09a95a50c58304buL)
    }
}

interface IServiceCallImpl {
    fun OnCall(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd3e2e12u, 0x42ddu, 0x40f4u, 0xa09a95a50c58304buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbd3e2e12u, 0x42ddu, 0x40f4u, 0xa09a95a50c58304buL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IServiceCallImpl).OnCall() } },
            ))
        }
    }
}

private fun abiIServiceComTIIntrinsicsConfig_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IServiceComTIIntrinsicsConfig(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ComTIIntrinsicsConfig(comtiIntrinsicsConfig: Int): Int = checkHresult(abiIServiceComTIIntrinsicsConfig_3(ptr, comtiIntrinsicsConfig))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e6831eu, 0x4e1u, 0x4ed4u, 0x9d0fe8b168bafeafuL)
    }
}

interface IServiceComTIIntrinsicsConfigImpl {
    fun ComTIIntrinsicsConfig(comtiIntrinsicsConfig: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e6831eu, 0x4e1u, 0x4ed4u, 0x9d0fe8b168bafeafuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9e6831eu, 0x4e1u, 0x4ed4u, 0x9d0fe8b168bafeafuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IServiceComTIIntrinsicsConfigImpl).ComTIIntrinsicsConfig(a0) } },
            ))
        }
    }
}

private fun abiIServiceIISIntrinsicsConfig_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IServiceIISIntrinsicsConfig(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IISIntrinsicsConfig(iisIntrinsicsConfig: Int): Int = checkHresult(abiIServiceIISIntrinsicsConfig_3(ptr, iisIntrinsicsConfig))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a0cf920u, 0xd452u, 0x46f4u, 0xbc3648118d54ea52uL)
    }
}

interface IServiceIISIntrinsicsConfigImpl {
    fun IISIntrinsicsConfig(iisIntrinsicsConfig: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a0cf920u, 0xd452u, 0x46f4u, 0xbc3648118d54ea52uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1a0cf920u, 0xd452u, 0x46f4u, 0xbc3648118d54ea52uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IServiceIISIntrinsicsConfigImpl).IISIntrinsicsConfig(a0) } },
            ))
        }
    }
}

private fun abiIServiceInheritanceConfig_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IServiceInheritanceConfig(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ContainingContextTreatment(inheritanceConfig: Int): Int = checkHresult(abiIServiceInheritanceConfig_3(ptr, inheritanceConfig))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92186771u, 0xd3b4u, 0x4d77u, 0xa8eaee842d586f35uL)
    }
}

interface IServiceInheritanceConfigImpl {
    fun ContainingContextTreatment(inheritanceConfig: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92186771u, 0xd3b4u, 0x4d77u, 0xa8eaee842d586f35uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x92186771u, 0xd3b4u, 0x4d77u, 0xa8eaee842d586f35uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IServiceInheritanceConfigImpl).ContainingContextTreatment(a0) } },
            ))
        }
    }
}

private fun abiIServicePartitionConfig_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIServicePartitionConfig_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IServicePartitionConfig(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun PartitionConfig(partitionConfig: Int): Int = checkHresult(abiIServicePartitionConfig_3(ptr, partitionConfig))
    fun PartitionID(guidPartitionID: CPointer<*>?): Int = checkHresult(abiIServicePartitionConfig_4(ptr, guidPartitionID))
    fun PartitionID(guidPartitionID: CValuesRef<*>?): Int = memScoped { PartitionID(guidPartitionID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80182d03u, 0x5ea4u, 0x4831u, 0xae9755beffc2e590uL)
    }
}

interface IServicePartitionConfigImpl {
    fun PartitionConfig(partitionConfig: Int): Int
    fun PartitionID(guidPartitionID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80182d03u, 0x5ea4u, 0x4831u, 0xae9755beffc2e590uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x80182d03u, 0x5ea4u, 0x4831u, 0xae9755beffc2e590uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IServicePartitionConfigImpl).PartitionConfig(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServicePartitionConfigImpl).PartitionID(a0) } },
            ))
        }
    }
}

private fun abiIServicePool_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIServicePool_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIServicePool_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IServicePool(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pPoolConfig: CPointer<*>?): Int = checkHresult(abiIServicePool_3(ptr, pPoolConfig))
    fun Initialize(pPoolConfig: CValuesRef<*>?): Int = memScoped { Initialize(pPoolConfig?.getPointer(this)) }
    fun GetObject(riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIServicePool_4(ptr, riid, ppv))
    fun GetObject(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetObject(riid?.getPointer(this), ppv?.getPointer(this)) }
    fun Shutdown(): Int = checkHresult(abiIServicePool_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb302df81u, 0xea45u, 0x451eu, 0x99a209f9fd1b1e13uL)
    }
}

interface IServicePoolImpl {
    fun Initialize(pPoolConfig: COpaquePointer?): Int
    fun GetObject(riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun Shutdown(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb302df81u, 0xea45u, 0x451eu, 0x99a209f9fd1b1e13uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb302df81u, 0xea45u, 0x451eu, 0x99a209f9fd1b1e13uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServicePoolImpl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IServicePoolImpl).GetObject(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IServicePoolImpl).Shutdown() } },
            ))
        }
    }
}

private fun abiIServicePoolConfig_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIServicePoolConfig_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIServicePoolConfig_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIServicePoolConfig_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIServicePoolConfig_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIServicePoolConfig_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIServicePoolConfig_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIServicePoolConfig_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIServicePoolConfig_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIServicePoolConfig_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IServicePoolConfig(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun put_MaxPoolSize(dwMaxPool: UInt): Int = checkHresult(abiIServicePoolConfig_3(ptr, dwMaxPool))
    fun get_MaxPoolSize(pdwMaxPool: CPointer<*>?): Int = checkHresult(abiIServicePoolConfig_4(ptr, pdwMaxPool))
    fun get_MaxPoolSize(pdwMaxPool: CValuesRef<*>?): Int = memScoped { get_MaxPoolSize(pdwMaxPool?.getPointer(this)) }
    fun put_MinPoolSize(dwMinPool: UInt): Int = checkHresult(abiIServicePoolConfig_5(ptr, dwMinPool))
    fun get_MinPoolSize(pdwMinPool: CPointer<*>?): Int = checkHresult(abiIServicePoolConfig_6(ptr, pdwMinPool))
    fun get_MinPoolSize(pdwMinPool: CValuesRef<*>?): Int = memScoped { get_MinPoolSize(pdwMinPool?.getPointer(this)) }
    fun put_CreationTimeout(dwCreationTimeout: UInt): Int = checkHresult(abiIServicePoolConfig_7(ptr, dwCreationTimeout))
    fun get_CreationTimeout(pdwCreationTimeout: CPointer<*>?): Int = checkHresult(abiIServicePoolConfig_8(ptr, pdwCreationTimeout))
    fun get_CreationTimeout(pdwCreationTimeout: CValuesRef<*>?): Int = memScoped { get_CreationTimeout(pdwCreationTimeout?.getPointer(this)) }
    fun put_TransactionAffinity(fTxAffinity: Int): Int = checkHresult(abiIServicePoolConfig_9(ptr, fTxAffinity))
    fun get_TransactionAffinity(pfTxAffinity: CPointer<*>?): Int = checkHresult(abiIServicePoolConfig_10(ptr, pfTxAffinity))
    fun get_TransactionAffinity(pfTxAffinity: CValuesRef<*>?): Int = memScoped { get_TransactionAffinity(pfTxAffinity?.getPointer(this)) }
    fun put_ClassFactory(pFactory: CPointer<*>?): Int = checkHresult(abiIServicePoolConfig_11(ptr, pFactory))
    fun put_ClassFactory(pFactory: CValuesRef<*>?): Int = memScoped { put_ClassFactory(pFactory?.getPointer(this)) }
    fun get_ClassFactory(pFactory: CPointer<*>?): Int = checkHresult(abiIServicePoolConfig_12(ptr, pFactory))
    fun get_ClassFactory(pFactory: CValuesRef<*>?): Int = memScoped { get_ClassFactory(pFactory?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9690656u, 0x5bcau, 0x470cu, 0x8451250c1f43a33euL)
    }
}

interface IServicePoolConfigImpl {
    fun put_MaxPoolSize(dwMaxPool: UInt): Int
    fun get_MaxPoolSize(pdwMaxPool: COpaquePointer?): Int
    fun put_MinPoolSize(dwMinPool: UInt): Int
    fun get_MinPoolSize(pdwMinPool: COpaquePointer?): Int
    fun put_CreationTimeout(dwCreationTimeout: UInt): Int
    fun get_CreationTimeout(pdwCreationTimeout: COpaquePointer?): Int
    fun put_TransactionAffinity(fTxAffinity: Int): Int
    fun get_TransactionAffinity(pfTxAffinity: COpaquePointer?): Int
    fun put_ClassFactory(pFactory: COpaquePointer?): Int
    fun get_ClassFactory(pFactory: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9690656u, 0x5bcau, 0x470cu, 0x8451250c1f43a33euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa9690656u, 0x5bcau, 0x470cu, 0x8451250c1f43a33euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IServicePoolConfigImpl).put_MaxPoolSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServicePoolConfigImpl).get_MaxPoolSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IServicePoolConfigImpl).put_MinPoolSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServicePoolConfigImpl).get_MinPoolSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IServicePoolConfigImpl).put_CreationTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServicePoolConfigImpl).get_CreationTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IServicePoolConfigImpl).put_TransactionAffinity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServicePoolConfigImpl).get_TransactionAffinity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServicePoolConfigImpl).put_ClassFactory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServicePoolConfigImpl).get_ClassFactory(a0) } },
            ))
        }
    }
}

private fun abiIServiceSxsConfig_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIServiceSxsConfig_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIServiceSxsConfig_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IServiceSxsConfig(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SxsConfig(scsConfig: Int): Int = checkHresult(abiIServiceSxsConfig_3(ptr, scsConfig))
    fun SxsName(szSxsName: CPointer<*>?): Int = checkHresult(abiIServiceSxsConfig_4(ptr, szSxsName))
    fun SxsName(szSxsName: CValuesRef<*>?): Int = memScoped { SxsName(szSxsName?.getPointer(this)) }
    fun SxsDirectory(szSxsDirectory: CPointer<*>?): Int = checkHresult(abiIServiceSxsConfig_5(ptr, szSxsDirectory))
    fun SxsDirectory(szSxsDirectory: CValuesRef<*>?): Int = memScoped { SxsDirectory(szSxsDirectory?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc7cd7379u, 0xf3f2u, 0x4634u, 0x811b703281d73e08uL)
    }
}

interface IServiceSxsConfigImpl {
    fun SxsConfig(scsConfig: Int): Int
    fun SxsName(szSxsName: COpaquePointer?): Int
    fun SxsDirectory(szSxsDirectory: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc7cd7379u, 0xf3f2u, 0x4634u, 0x811b703281d73e08uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc7cd7379u, 0xf3f2u, 0x4634u, 0x811b703281d73e08uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IServiceSxsConfigImpl).SxsConfig(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServiceSxsConfigImpl).SxsName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServiceSxsConfigImpl).SxsDirectory(a0) } },
            ))
        }
    }
}

private fun abiIServiceSynchronizationConfig_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IServiceSynchronizationConfig(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ConfigureSynchronization(synchConfig: Int): Int = checkHresult(abiIServiceSynchronizationConfig_3(ptr, synchConfig))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd880e81u, 0x6dceu, 0x4c58u, 0xaf83a208846c0030uL)
    }
}

interface IServiceSynchronizationConfigImpl {
    fun ConfigureSynchronization(synchConfig: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd880e81u, 0x6dceu, 0x4c58u, 0xaf83a208846c0030uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfd880e81u, 0x6dceu, 0x4c58u, 0xaf83a208846c0030uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IServiceSynchronizationConfigImpl).ConfigureSynchronization(a0) } },
            ))
        }
    }
}

private fun abiIServiceSysTxnConfig_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IServiceSysTxnConfig(ptr: COpaquePointer) : IServiceTransactionConfig(ptr) {
    fun ConfigureBYOTSysTxn(pTxProxy: CPointer<*>?): Int = checkHresult(abiIServiceSysTxnConfig_9(ptr, pTxProxy))
    fun ConfigureBYOTSysTxn(pTxProxy: CValuesRef<*>?): Int = memScoped { ConfigureBYOTSysTxn(pTxProxy?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33caf1a1u, 0xfcb8u, 0x472bu, 0xb45e967448ded6d8uL)
    }
}

interface IServiceSysTxnConfigImpl : IServiceTransactionConfigImpl {
    fun ConfigureBYOTSysTxn(pTxProxy: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33caf1a1u, 0xfcb8u, 0x472bu, 0xb45e967448ded6d8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x33caf1a1u, 0xfcb8u, 0x472bu, 0xb45e967448ded6d8uL), guidOf(0x59f4c2a3u, 0xd3d7u, 0x4a31u, 0xb6e46ab3177c50b9uL), guidOf(0x772b3fbeu, 0x6ffdu, 0x42fbu, 0xb5f88f9b260f3810uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IServiceSysTxnConfigImpl).ConfigureTransaction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IServiceSysTxnConfigImpl).IsolationLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IServiceSysTxnConfigImpl).TransactionTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServiceSysTxnConfigImpl).BringYourOwnTransaction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServiceSysTxnConfigImpl).NewTransactionDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServiceSysTxnConfigImpl).ConfigureBYOT(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServiceSysTxnConfigImpl).ConfigureBYOTSysTxn(a0) } },
            ))
        }
    }
}

private fun abiIServiceThreadPoolConfig_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIServiceThreadPoolConfig_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IServiceThreadPoolConfig(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SelectThreadPool(threadPool: Int): Int = checkHresult(abiIServiceThreadPoolConfig_3(ptr, threadPool))
    fun SetBindingInfo(binding: Int): Int = checkHresult(abiIServiceThreadPoolConfig_4(ptr, binding))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x186d89bcu, 0xf277u, 0x4bccu, 0x80d54df7b836ef4auL)
    }
}

interface IServiceThreadPoolConfigImpl {
    fun SelectThreadPool(threadPool: Int): Int
    fun SetBindingInfo(binding: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x186d89bcu, 0xf277u, 0x4bccu, 0x80d54df7b836ef4auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x186d89bcu, 0xf277u, 0x4bccu, 0x80d54df7b836ef4auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IServiceThreadPoolConfigImpl).SelectThreadPool(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IServiceThreadPoolConfigImpl).SetBindingInfo(a0) } },
            ))
        }
    }
}

private fun abiIServiceTrackerConfig_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

open class IServiceTrackerConfig(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun TrackerConfig(trackerConfig: Int, szTrackerAppName: CPointer<*>?, szTrackerCtxName: CPointer<*>?): Int = checkHresult(abiIServiceTrackerConfig_3(ptr, trackerConfig, szTrackerAppName, szTrackerCtxName))
    fun TrackerConfig(trackerConfig: Int, szTrackerAppName: CValuesRef<*>?, szTrackerCtxName: CValuesRef<*>?): Int = memScoped { TrackerConfig(trackerConfig, szTrackerAppName?.getPointer(this), szTrackerCtxName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c3a3e1du, 0xba6u, 0x4036u, 0xb76fd0404db816c9uL)
    }
}

interface IServiceTrackerConfigImpl {
    fun TrackerConfig(trackerConfig: Int, szTrackerAppName: COpaquePointer?, szTrackerCtxName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c3a3e1du, 0xba6u, 0x4036u, 0xb76fd0404db816c9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6c3a3e1du, 0xba6u, 0x4036u, 0xb76fd0404db816c9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IServiceTrackerConfigImpl).TrackerConfig(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIServiceTransactionConfig_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IServiceTransactionConfig(ptr: COpaquePointer) : IServiceTransactionConfigBase(ptr) {
    fun ConfigureBYOT(pITxByot: CPointer<*>?): Int = checkHresult(abiIServiceTransactionConfig_8(ptr, pITxByot))
    fun ConfigureBYOT(pITxByot: CValuesRef<*>?): Int = memScoped { ConfigureBYOT(pITxByot?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59f4c2a3u, 0xd3d7u, 0x4a31u, 0xb6e46ab3177c50b9uL)
    }
}

interface IServiceTransactionConfigImpl : IServiceTransactionConfigBaseImpl {
    fun ConfigureBYOT(pITxByot: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59f4c2a3u, 0xd3d7u, 0x4a31u, 0xb6e46ab3177c50b9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x59f4c2a3u, 0xd3d7u, 0x4a31u, 0xb6e46ab3177c50b9uL), guidOf(0x772b3fbeu, 0x6ffdu, 0x42fbu, 0xb5f88f9b260f3810uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IServiceTransactionConfigImpl).ConfigureTransaction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IServiceTransactionConfigImpl).IsolationLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IServiceTransactionConfigImpl).TransactionTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServiceTransactionConfigImpl).BringYourOwnTransaction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServiceTransactionConfigImpl).NewTransactionDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServiceTransactionConfigImpl).ConfigureBYOT(a0) } },
            ))
        }
    }
}

private fun abiIServiceTransactionConfigBase_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIServiceTransactionConfigBase_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIServiceTransactionConfigBase_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIServiceTransactionConfigBase_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIServiceTransactionConfigBase_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IServiceTransactionConfigBase(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ConfigureTransaction(transactionConfig: Int): Int = checkHresult(abiIServiceTransactionConfigBase_3(ptr, transactionConfig))
    fun IsolationLevel(option: Int): Int = checkHresult(abiIServiceTransactionConfigBase_4(ptr, option))
    fun TransactionTimeout(ulTimeoutSec: UInt): Int = checkHresult(abiIServiceTransactionConfigBase_5(ptr, ulTimeoutSec))
    fun BringYourOwnTransaction(szTipURL: CPointer<*>?): Int = checkHresult(abiIServiceTransactionConfigBase_6(ptr, szTipURL))
    fun BringYourOwnTransaction(szTipURL: CValuesRef<*>?): Int = memScoped { BringYourOwnTransaction(szTipURL?.getPointer(this)) }
    fun NewTransactionDescription(szTxDesc: CPointer<*>?): Int = checkHresult(abiIServiceTransactionConfigBase_7(ptr, szTxDesc))
    fun NewTransactionDescription(szTxDesc: CValuesRef<*>?): Int = memScoped { NewTransactionDescription(szTxDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x772b3fbeu, 0x6ffdu, 0x42fbu, 0xb5f88f9b260f3810uL)
    }
}

interface IServiceTransactionConfigBaseImpl {
    fun ConfigureTransaction(transactionConfig: Int): Int
    fun IsolationLevel(option: Int): Int
    fun TransactionTimeout(ulTimeoutSec: UInt): Int
    fun BringYourOwnTransaction(szTipURL: COpaquePointer?): Int
    fun NewTransactionDescription(szTxDesc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x772b3fbeu, 0x6ffdu, 0x42fbu, 0xb5f88f9b260f3810uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x772b3fbeu, 0x6ffdu, 0x42fbu, 0xb5f88f9b260f3810uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IServiceTransactionConfigBaseImpl).ConfigureTransaction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IServiceTransactionConfigBaseImpl).IsolationLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IServiceTransactionConfigBaseImpl).TransactionTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServiceTransactionConfigBaseImpl).BringYourOwnTransaction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServiceTransactionConfigBaseImpl).NewTransactionDescription(a0) } },
            ))
        }
    }
}

private fun abiISharedProperty_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISharedProperty_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class ISharedProperty(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Value(pVal: CPointer<*>?): Int = checkHresult(abiISharedProperty_7(ptr, pVal))
    fun get_Value(pVal: CValuesRef<*>?): Int = memScoped { get_Value(pVal?.getPointer(this)) }
    fun put_Value(`val`: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISharedProperty_8(ptr, `val`))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a005c01u, 0xa5deu, 0x11cfu, 0x9e6600aa00a3f464uL)
    }
}

interface ISharedPropertyImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Value(pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a005c01u, 0xa5deu, 0x11cfu, 0x9e6600aa00a3f464uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2a005c01u, 0xa5deu, 0x11cfu, 0x9e6600aa00a3f464uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISharedPropertyImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISharedPropertyImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISharedPropertyImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISharedPropertyImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISharedPropertyImpl).get_Value(a0) } },
                null,
            ))
        }
    }
}

private fun abiISharedPropertyGroup_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiISharedPropertyGroup_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISharedPropertyGroup_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISharedPropertyGroup_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISharedPropertyGroup(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun CreatePropertyByPosition(Index: Int, fExists: CPointer<*>?, ppProp: CPointer<*>?): Int = checkHresult(abiISharedPropertyGroup_7(ptr, Index, fExists, ppProp))
    fun CreatePropertyByPosition(Index: Int, fExists: CValuesRef<*>?, ppProp: CValuesRef<*>?): Int = memScoped { CreatePropertyByPosition(Index, fExists?.getPointer(this), ppProp?.getPointer(this)) }
    fun get_PropertyByPosition(Index: Int, ppProperty: CPointer<*>?): Int = checkHresult(abiISharedPropertyGroup_8(ptr, Index, ppProperty))
    fun get_PropertyByPosition(Index: Int, ppProperty: CValuesRef<*>?): Int = memScoped { get_PropertyByPosition(Index, ppProperty?.getPointer(this)) }
    fun CreateProperty(Name: CPointer<*>?, fExists: CPointer<*>?, ppProp: CPointer<*>?): Int = checkHresult(abiISharedPropertyGroup_9(ptr, Name, fExists, ppProp))
    fun CreateProperty(Name: CValuesRef<*>?, fExists: CValuesRef<*>?, ppProp: CValuesRef<*>?): Int = memScoped { CreateProperty(Name?.getPointer(this), fExists?.getPointer(this), ppProp?.getPointer(this)) }
    fun get_Property(Name: CPointer<*>?, ppProperty: CPointer<*>?): Int = checkHresult(abiISharedPropertyGroup_10(ptr, Name, ppProperty))
    fun get_Property(Name: CValuesRef<*>?, ppProperty: CValuesRef<*>?): Int = memScoped { get_Property(Name?.getPointer(this), ppProperty?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a005c07u, 0xa5deu, 0x11cfu, 0x9e6600aa00a3f464uL)
    }
}

interface ISharedPropertyGroupImpl : windows.win32.system.com.IDispatchImpl {
    fun CreatePropertyByPosition(Index: Int, fExists: COpaquePointer?, ppProp: COpaquePointer?): Int
    fun get_PropertyByPosition(Index: Int, ppProperty: COpaquePointer?): Int
    fun CreateProperty(Name: COpaquePointer?, fExists: COpaquePointer?, ppProp: COpaquePointer?): Int
    fun get_Property(Name: COpaquePointer?, ppProperty: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a005c07u, 0xa5deu, 0x11cfu, 0x9e6600aa00a3f464uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2a005c07u, 0xa5deu, 0x11cfu, 0x9e6600aa00a3f464uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISharedPropertyGroupImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISharedPropertyGroupImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISharedPropertyGroupImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISharedPropertyGroupImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISharedPropertyGroupImpl).CreatePropertyByPosition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISharedPropertyGroupImpl).get_PropertyByPosition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISharedPropertyGroupImpl).CreateProperty(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISharedPropertyGroupImpl).get_Property(a0, a1) } },
            ))
        }
    }
}

private fun abiISharedPropertyGroupManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiISharedPropertyGroupManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISharedPropertyGroupManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISharedPropertyGroupManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun CreatePropertyGroup(Name: CPointer<*>?, dwIsoMode: CPointer<*>?, dwRelMode: CPointer<*>?, fExists: CPointer<*>?, ppGroup: CPointer<*>?): Int = checkHresult(abiISharedPropertyGroupManager_7(ptr, Name, dwIsoMode, dwRelMode, fExists, ppGroup))
    fun CreatePropertyGroup(Name: CValuesRef<*>?, dwIsoMode: CValuesRef<*>?, dwRelMode: CValuesRef<*>?, fExists: CValuesRef<*>?, ppGroup: CValuesRef<*>?): Int = memScoped { CreatePropertyGroup(Name?.getPointer(this), dwIsoMode?.getPointer(this), dwRelMode?.getPointer(this), fExists?.getPointer(this), ppGroup?.getPointer(this)) }
    fun get_Group(Name: CPointer<*>?, ppGroup: CPointer<*>?): Int = checkHresult(abiISharedPropertyGroupManager_8(ptr, Name, ppGroup))
    fun get_Group(Name: CValuesRef<*>?, ppGroup: CValuesRef<*>?): Int = memScoped { get_Group(Name?.getPointer(this), ppGroup?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiISharedPropertyGroupManager_9(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a005c0du, 0xa5deu, 0x11cfu, 0x9e6600aa00a3f464uL)
    }
}

interface ISharedPropertyGroupManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun CreatePropertyGroup(Name: COpaquePointer?, dwIsoMode: COpaquePointer?, dwRelMode: COpaquePointer?, fExists: COpaquePointer?, ppGroup: COpaquePointer?): Int
    fun get_Group(Name: COpaquePointer?, ppGroup: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a005c0du, 0xa5deu, 0x11cfu, 0x9e6600aa00a3f464uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2a005c0du, 0xa5deu, 0x11cfu, 0x9e6600aa00a3f464uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISharedPropertyGroupManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISharedPropertyGroupManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISharedPropertyGroupManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISharedPropertyGroupManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISharedPropertyGroupManagerImpl).CreatePropertyGroup(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISharedPropertyGroupManagerImpl).get_Group(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISharedPropertyGroupManagerImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiISystemAppEventData_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISystemAppEventData_4(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: ULong): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3), a4.toInt(), a5.toLong())

open class ISystemAppEventData(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Startup(): Int = checkHresult(abiISystemAppEventData_3(ptr))
    fun OnDataChanged(dwPID: UInt, dwMask: UInt, dwNumberSinks: UInt, bstrDwMethodMask: CPointer<*>?, dwReason: UInt, u64TraceHandle: ULong): Int = checkHresult(abiISystemAppEventData_4(ptr, dwPID, dwMask, dwNumberSinks, bstrDwMethodMask, dwReason, u64TraceHandle))
    fun OnDataChanged(dwPID: UInt, dwMask: UInt, dwNumberSinks: UInt, bstrDwMethodMask: CValuesRef<*>?, dwReason: UInt, u64TraceHandle: ULong): Int = memScoped { OnDataChanged(dwPID, dwMask, dwNumberSinks, bstrDwMethodMask?.getPointer(this), dwReason, u64TraceHandle) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd6d48a3cu, 0xd5c5u, 0x49e7u, 0x8c7499e4889ed52fuL)
    }
}

interface ISystemAppEventDataImpl {
    fun Startup(): Int
    fun OnDataChanged(dwPID: UInt, dwMask: UInt, dwNumberSinks: UInt, bstrDwMethodMask: COpaquePointer?, dwReason: UInt, u64TraceHandle: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd6d48a3cu, 0xd5c5u, 0x49e7u, 0x8c7499e4889ed52fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd6d48a3cu, 0xd5c5u, 0x49e7u, 0x8c7499e4889ed52fuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISystemAppEventDataImpl).Startup() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: ULong -> implemented(self) { (it as ISystemAppEventDataImpl).OnDataChanged(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIThreadPoolKnobs_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIThreadPoolKnobs_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIThreadPoolKnobs_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIThreadPoolKnobs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIThreadPoolKnobs_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIThreadPoolKnobs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIThreadPoolKnobs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIThreadPoolKnobs_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIThreadPoolKnobs_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIThreadPoolKnobs_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IThreadPoolKnobs(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetMaxThreads(plcMaxThreads: CPointer<*>?): Int = checkHresult(abiIThreadPoolKnobs_3(ptr, plcMaxThreads))
    fun GetMaxThreads(plcMaxThreads: CValuesRef<*>?): Int = memScoped { GetMaxThreads(plcMaxThreads?.getPointer(this)) }
    fun GetCurrentThreads(plcCurrentThreads: CPointer<*>?): Int = checkHresult(abiIThreadPoolKnobs_4(ptr, plcCurrentThreads))
    fun GetCurrentThreads(plcCurrentThreads: CValuesRef<*>?): Int = memScoped { GetCurrentThreads(plcCurrentThreads?.getPointer(this)) }
    fun SetMaxThreads(lcMaxThreads: Int): Int = checkHresult(abiIThreadPoolKnobs_5(ptr, lcMaxThreads))
    fun GetDeleteDelay(pmsecDeleteDelay: CPointer<*>?): Int = checkHresult(abiIThreadPoolKnobs_6(ptr, pmsecDeleteDelay))
    fun GetDeleteDelay(pmsecDeleteDelay: CValuesRef<*>?): Int = memScoped { GetDeleteDelay(pmsecDeleteDelay?.getPointer(this)) }
    fun SetDeleteDelay(msecDeleteDelay: Int): Int = checkHresult(abiIThreadPoolKnobs_7(ptr, msecDeleteDelay))
    fun GetMaxQueuedRequests(plcMaxQueuedRequests: CPointer<*>?): Int = checkHresult(abiIThreadPoolKnobs_8(ptr, plcMaxQueuedRequests))
    fun GetMaxQueuedRequests(plcMaxQueuedRequests: CValuesRef<*>?): Int = memScoped { GetMaxQueuedRequests(plcMaxQueuedRequests?.getPointer(this)) }
    fun GetCurrentQueuedRequests(plcCurrentQueuedRequests: CPointer<*>?): Int = checkHresult(abiIThreadPoolKnobs_9(ptr, plcCurrentQueuedRequests))
    fun GetCurrentQueuedRequests(plcCurrentQueuedRequests: CValuesRef<*>?): Int = memScoped { GetCurrentQueuedRequests(plcCurrentQueuedRequests?.getPointer(this)) }
    fun SetMaxQueuedRequests(lcMaxQueuedRequests: Int): Int = checkHresult(abiIThreadPoolKnobs_10(ptr, lcMaxQueuedRequests))
    fun SetMinThreads(lcMinThreads: Int): Int = checkHresult(abiIThreadPoolKnobs_11(ptr, lcMinThreads))
    fun SetQueueDepth(lcQueueDepth: Int): Int = checkHresult(abiIThreadPoolKnobs_12(ptr, lcQueueDepth))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51372af7u, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)
    }
}

interface IThreadPoolKnobsImpl {
    fun GetMaxThreads(plcMaxThreads: COpaquePointer?): Int
    fun GetCurrentThreads(plcCurrentThreads: COpaquePointer?): Int
    fun SetMaxThreads(lcMaxThreads: Int): Int
    fun GetDeleteDelay(pmsecDeleteDelay: COpaquePointer?): Int
    fun SetDeleteDelay(msecDeleteDelay: Int): Int
    fun GetMaxQueuedRequests(plcMaxQueuedRequests: COpaquePointer?): Int
    fun GetCurrentQueuedRequests(plcCurrentQueuedRequests: COpaquePointer?): Int
    fun SetMaxQueuedRequests(lcMaxQueuedRequests: Int): Int
    fun SetMinThreads(lcMinThreads: Int): Int
    fun SetQueueDepth(lcQueueDepth: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51372af7u, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51372af7u, 0xcae7u, 0x11cfu, 0xbe8100aa00a2fa25uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IThreadPoolKnobsImpl).GetMaxThreads(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IThreadPoolKnobsImpl).GetCurrentThreads(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IThreadPoolKnobsImpl).SetMaxThreads(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IThreadPoolKnobsImpl).GetDeleteDelay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IThreadPoolKnobsImpl).SetDeleteDelay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IThreadPoolKnobsImpl).GetMaxQueuedRequests(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IThreadPoolKnobsImpl).GetCurrentQueuedRequests(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IThreadPoolKnobsImpl).SetMaxQueuedRequests(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IThreadPoolKnobsImpl).SetMinThreads(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IThreadPoolKnobsImpl).SetQueueDepth(a0) } },
            ))
        }
    }
}

private fun abiITransactionContext_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITransactionContext_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITransactionContext_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITransactionContext(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun CreateInstance(pszProgId: CPointer<*>?, pObject: CPointer<*>?): Int = checkHresult(abiITransactionContext_7(ptr, pszProgId, pObject))
    fun CreateInstance(pszProgId: CValuesRef<*>?, pObject: CValuesRef<*>?): Int = memScoped { CreateInstance(pszProgId?.getPointer(this), pObject?.getPointer(this)) }
    fun Commit(): Int = checkHresult(abiITransactionContext_8(ptr))
    fun Abort(): Int = checkHresult(abiITransactionContext_9(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7999fc21u, 0xd3c6u, 0x11cfu, 0xacab00a024a55aefuL)
    }
}

interface ITransactionContextImpl : windows.win32.system.com.IDispatchImpl {
    fun CreateInstance(pszProgId: COpaquePointer?, pObject: COpaquePointer?): Int
    fun Commit(): Int
    fun Abort(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7999fc21u, 0xd3c6u, 0x11cfu, 0xacab00a024a55aefuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7999fc21u, 0xd3c6u, 0x11cfu, 0xacab00a024a55aefuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransactionContextImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITransactionContextImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITransactionContextImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITransactionContextImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITransactionContextImpl).CreateInstance(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITransactionContextImpl).Commit() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITransactionContextImpl).Abort() } },
            ))
        }
    }
}

private fun abiITransactionContextEx_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITransactionContextEx_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITransactionContextEx_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITransactionContextEx(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateInstance(rclsid: CPointer<*>?, riid: CPointer<*>?, pObject: CPointer<*>?): Int = checkHresult(abiITransactionContextEx_3(ptr, rclsid, riid, pObject))
    fun CreateInstance(rclsid: CValuesRef<*>?, riid: CValuesRef<*>?, pObject: CValuesRef<*>?): Int = memScoped { CreateInstance(rclsid?.getPointer(this), riid?.getPointer(this), pObject?.getPointer(this)) }
    fun Commit(): Int = checkHresult(abiITransactionContextEx_4(ptr))
    fun Abort(): Int = checkHresult(abiITransactionContextEx_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7999fc22u, 0xd3c6u, 0x11cfu, 0xacab00a024a55aefuL)
    }
}

interface ITransactionContextExImpl {
    fun CreateInstance(rclsid: COpaquePointer?, riid: COpaquePointer?, pObject: COpaquePointer?): Int
    fun Commit(): Int
    fun Abort(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7999fc22u, 0xd3c6u, 0x11cfu, 0xacab00a024a55aefuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7999fc22u, 0xd3c6u, 0x11cfu, 0xacab00a024a55aefuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITransactionContextExImpl).CreateInstance(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITransactionContextExImpl).Commit() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITransactionContextExImpl).Abort() } },
            ))
        }
    }
}

private fun abiITransactionProperty_3(self: COpaquePointer?): Unit = method(self, 3).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiITransactionProperty_4(self: COpaquePointer?): Unit = method(self, 4).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiITransactionProperty_5(self: COpaquePointer?): Unit = method(self, 5).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiITransactionProperty_6(self: COpaquePointer?): Unit = method(self, 6).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiITransactionProperty_7(self: COpaquePointer?): Unit = method(self, 7).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiITransactionProperty_8(self: COpaquePointer?): Unit = method(self, 8).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiITransactionProperty_9(self: COpaquePointer?): Unit = method(self, 9).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiITransactionProperty_10(self: COpaquePointer?): Unit = method(self, 10).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiITransactionProperty_11(self: COpaquePointer?): Unit = method(self, 11).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiITransactionProperty_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransactionProperty_13(self: COpaquePointer?): Unit = method(self, 13).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiITransactionProperty_14(self: COpaquePointer?): Unit = method(self, 14).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiITransactionProperty_15(self: COpaquePointer?): Unit = method(self, 15).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiITransactionProperty_16(self: COpaquePointer?): Unit = method(self, 16).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiITransactionProperty_17(self: COpaquePointer?): Unit = method(self, 17).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiITransactionProperty_18(self: COpaquePointer?): Unit = method(self, 18).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiITransactionProperty_19(self: COpaquePointer?): Unit = method(self, 19).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiITransactionProperty_20(self: COpaquePointer?): Unit = method(self, 20).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

open class ITransactionProperty(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Reserved1(): Unit = abiITransactionProperty_3(ptr)
    fun Reserved2(): Unit = abiITransactionProperty_4(ptr)
    fun Reserved3(): Unit = abiITransactionProperty_5(ptr)
    fun Reserved4(): Unit = abiITransactionProperty_6(ptr)
    fun Reserved5(): Unit = abiITransactionProperty_7(ptr)
    fun Reserved6(): Unit = abiITransactionProperty_8(ptr)
    fun Reserved7(): Unit = abiITransactionProperty_9(ptr)
    fun Reserved8(): Unit = abiITransactionProperty_10(ptr)
    fun Reserved9(): Unit = abiITransactionProperty_11(ptr)
    fun GetTransactionResourcePool(ppTxPool: CPointer<*>?): Int = checkHresult(abiITransactionProperty_12(ptr, ppTxPool))
    fun GetTransactionResourcePool(ppTxPool: CValuesRef<*>?): Int = memScoped { GetTransactionResourcePool(ppTxPool?.getPointer(this)) }
    fun Reserved10(): Unit = abiITransactionProperty_13(ptr)
    fun Reserved11(): Unit = abiITransactionProperty_14(ptr)
    fun Reserved12(): Unit = abiITransactionProperty_15(ptr)
    fun Reserved13(): Unit = abiITransactionProperty_16(ptr)
    fun Reserved14(): Unit = abiITransactionProperty_17(ptr)
    fun Reserved15(): Unit = abiITransactionProperty_18(ptr)
    fun Reserved16(): Unit = abiITransactionProperty_19(ptr)
    fun Reserved17(): Unit = abiITransactionProperty_20(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x788ea814u, 0x87b1u, 0x11d1u, 0xbba600c04fc2fa5fuL)
    }
}

interface ITransactionPropertyImpl {
    fun GetTransactionResourcePool(ppTxPool: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x788ea814u, 0x87b1u, 0x11d1u, 0xbba600c04fc2fa5fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x788ea814u, 0x87b1u, 0x11d1u, 0xbba600c04fc2fa5fuL)), listOf(
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransactionPropertyImpl).GetTransactionResourcePool(a0) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiITransactionProxy_3(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiITransactionProxy_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITransactionProxy_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransactionProxy_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITransactionProxy_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransactionProxy_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransactionProxy_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITransactionProxy(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Commit(guid: CValue<GUID>): Int = checkHresult(abiITransactionProxy_3(ptr, guid))
    fun Abort(): Int = checkHresult(abiITransactionProxy_4(ptr))
    fun Promote(pTransaction: CPointer<*>?): Int = checkHresult(abiITransactionProxy_5(ptr, pTransaction))
    fun Promote(pTransaction: CValuesRef<*>?): Int = memScoped { Promote(pTransaction?.getPointer(this)) }
    fun CreateVoter(pTxAsync: CPointer<*>?, ppBallot: CPointer<*>?): Int = checkHresult(abiITransactionProxy_6(ptr, pTxAsync, ppBallot))
    fun CreateVoter(pTxAsync: CValuesRef<*>?, ppBallot: CValuesRef<*>?): Int = memScoped { CreateVoter(pTxAsync?.getPointer(this), ppBallot?.getPointer(this)) }
    fun GetIsolationLevel(__MIDL__ITransactionProxy0000: CPointer<*>?): Int = checkHresult(abiITransactionProxy_7(ptr, __MIDL__ITransactionProxy0000))
    fun GetIsolationLevel(__MIDL__ITransactionProxy0000: CValuesRef<*>?): Int = memScoped { GetIsolationLevel(__MIDL__ITransactionProxy0000?.getPointer(this)) }
    fun GetIdentifier(pbstrIdentifier: CPointer<*>?): Int = checkHresult(abiITransactionProxy_8(ptr, pbstrIdentifier))
    fun GetIdentifier(pbstrIdentifier: CValuesRef<*>?): Int = memScoped { GetIdentifier(pbstrIdentifier?.getPointer(this)) }
    fun IsReusable(pfIsReusable: CPointer<*>?): Int = checkHresult(abiITransactionProxy_9(ptr, pfIsReusable))
    fun IsReusable(pfIsReusable: CValuesRef<*>?): Int = memScoped { IsReusable(pfIsReusable?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2558374u, 0xdf2eu, 0x4daeu, 0xbd6b1d5c994f9bdcuL)
    }
}

interface ITransactionProxyImpl {
    fun Abort(): Int
    fun Promote(pTransaction: COpaquePointer?): Int
    fun CreateVoter(pTxAsync: COpaquePointer?, ppBallot: COpaquePointer?): Int
    fun GetIsolationLevel(__MIDL__ITransactionProxy0000: COpaquePointer?): Int
    fun GetIdentifier(pbstrIdentifier: COpaquePointer?): Int
    fun IsReusable(pfIsReusable: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2558374u, 0xdf2eu, 0x4daeu, 0xbd6b1d5c994f9bdcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2558374u, 0xdf2eu, 0x4daeu, 0xbd6b1d5c994f9bdcuL)), listOf(
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITransactionProxyImpl).Abort() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransactionProxyImpl).Promote(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITransactionProxyImpl).CreateVoter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransactionProxyImpl).GetIsolationLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransactionProxyImpl).GetIdentifier(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransactionProxyImpl).IsReusable(a0) } },
            ))
        }
    }
}

private fun abiITransactionResourcePool_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITransactionResourcePool_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ITransactionResourcePool(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun PutResource(pPool: CPointer<*>?, pUnk: CPointer<*>?): Int = checkHresult(abiITransactionResourcePool_3(ptr, pPool, pUnk))
    fun PutResource(pPool: CValuesRef<*>?, pUnk: CValuesRef<*>?): Int = memScoped { PutResource(pPool?.getPointer(this), pUnk?.getPointer(this)) }
    fun GetResource(pPool: CPointer<*>?, ppUnk: CPointer<*>?): Int = checkHresult(abiITransactionResourcePool_4(ptr, pPool, ppUnk))
    fun GetResource(pPool: CValuesRef<*>?, ppUnk: CValuesRef<*>?): Int = memScoped { GetResource(pPool?.getPointer(this), ppUnk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc5feb7c1u, 0x346au, 0x11d1u, 0xb1cc00aa00ba3258uL)
    }
}

interface ITransactionResourcePoolImpl {
    fun PutResource(pPool: COpaquePointer?, pUnk: COpaquePointer?): Int
    fun GetResource(pPool: COpaquePointer?, ppUnk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc5feb7c1u, 0x346au, 0x11d1u, 0xb1cc00aa00ba3258uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc5feb7c1u, 0x346au, 0x11d1u, 0xb1cc00aa00ba3258uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITransactionResourcePoolImpl).PutResource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITransactionResourcePoolImpl).GetResource(a0, a1) } },
            ))
        }
    }
}

private fun abiITransactionStatus_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITransactionStatus_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITransactionStatus(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetTransactionStatus(hrStatus: Int): Int = checkHresult(abiITransactionStatus_3(ptr, hrStatus))
    fun GetTransactionStatus(pHrStatus: CPointer<*>?): Int = checkHresult(abiITransactionStatus_4(ptr, pHrStatus))
    fun GetTransactionStatus(pHrStatus: CValuesRef<*>?): Int = memScoped { GetTransactionStatus(pHrStatus?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61f589e8u, 0x3724u, 0x4898u, 0xa0a4664ae9e1d1b4uL)
    }
}

interface ITransactionStatusImpl {
    fun SetTransactionStatus(hrStatus: Int): Int
    fun GetTransactionStatus(pHrStatus: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61f589e8u, 0x3724u, 0x4898u, 0xa0a4664ae9e1d1b4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x61f589e8u, 0x3724u, 0x4898u, 0xa0a4664ae9e1d1b4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITransactionStatusImpl).SetTransactionStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransactionStatusImpl).GetTransactionStatus(a0) } },
            ))
        }
    }
}

private fun abiITxProxyHolder_3(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 3).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ITxProxyHolder(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetIdentifier(pGuidLtx: CPointer<*>?): Unit = abiITxProxyHolder_3(ptr, pGuidLtx)
    fun GetIdentifier(pGuidLtx: CValuesRef<*>?): Unit = memScoped { GetIdentifier(pGuidLtx?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13d86f31u, 0x139u, 0x41afu, 0xbcadc7d50435fe9fuL)
    }
}

interface ITxProxyHolderImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13d86f31u, 0x139u, 0x41afu, 0xbcadc7d50435fe9fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x13d86f31u, 0x139u, 0x41afu, 0xbcadc7d50435fe9fuL)), listOf(
                null,
            ))
        }
    }
}

val LBEvents: CValue<GUID> get() = guidOf(0xecabb0c1u, 0x7f19u, 0x11d2u, 0x978e0000f8757e2auL)

typealias LockModes = Int

const val LockSetGet: Int = 0

const val LockMethod: Int = 1

val MessageMover: CValue<GUID> get() = guidOf(0xecabb0bfu, 0x7f19u, 0x11d2u, 0x978e0000f8757e2auL)

val MtsGrp: CValue<GUID> get() = guidOf(0x4b2e958du, 0x393u, 0x11d1u, 0xb1ab00aa00ba3258uL)

private fun abiObjectContext_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiObjectContext_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiObjectContext_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiObjectContext_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiObjectContext_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiObjectContext_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiObjectContext_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiObjectContext_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiObjectContext_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiObjectContext_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiObjectContext_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiObjectContext_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiObjectContext_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ObjectContext(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun CreateInstance(bstrProgID: CPointer<*>?, pObject: CPointer<*>?): Int = checkHresult(abiObjectContext_7(ptr, bstrProgID, pObject))
    fun CreateInstance(bstrProgID: CValuesRef<*>?, pObject: CValuesRef<*>?): Int = memScoped { CreateInstance(bstrProgID?.getPointer(this), pObject?.getPointer(this)) }
    fun SetComplete(): Int = checkHresult(abiObjectContext_8(ptr))
    fun SetAbort(): Int = checkHresult(abiObjectContext_9(ptr))
    fun EnableCommit(): Int = checkHresult(abiObjectContext_10(ptr))
    fun DisableCommit(): Int = checkHresult(abiObjectContext_11(ptr))
    fun IsInTransaction(pbIsInTx: CPointer<*>?): Int = checkHresult(abiObjectContext_12(ptr, pbIsInTx))
    fun IsInTransaction(pbIsInTx: CValuesRef<*>?): Int = memScoped { IsInTransaction(pbIsInTx?.getPointer(this)) }
    fun IsSecurityEnabled(pbIsEnabled: CPointer<*>?): Int = checkHresult(abiObjectContext_13(ptr, pbIsEnabled))
    fun IsSecurityEnabled(pbIsEnabled: CValuesRef<*>?): Int = memScoped { IsSecurityEnabled(pbIsEnabled?.getPointer(this)) }
    fun IsCallerInRole(bstrRole: CPointer<*>?, pbInRole: CPointer<*>?): Int = checkHresult(abiObjectContext_14(ptr, bstrRole, pbInRole))
    fun IsCallerInRole(bstrRole: CValuesRef<*>?, pbInRole: CValuesRef<*>?): Int = memScoped { IsCallerInRole(bstrRole?.getPointer(this), pbInRole?.getPointer(this)) }
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiObjectContext_15(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get_Item(name: CPointer<*>?, pItem: CPointer<*>?): Int = checkHresult(abiObjectContext_16(ptr, name, pItem))
    fun get_Item(name: CValuesRef<*>?, pItem: CValuesRef<*>?): Int = memScoped { get_Item(name?.getPointer(this), pItem?.getPointer(this)) }
    fun get__NewEnum(ppEnum: CPointer<*>?): Int = checkHresult(abiObjectContext_17(ptr, ppEnum))
    fun get__NewEnum(ppEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppEnum?.getPointer(this)) }
    fun get_Security(ppSecurityProperty: CPointer<*>?): Int = checkHresult(abiObjectContext_18(ptr, ppSecurityProperty))
    fun get_Security(ppSecurityProperty: CValuesRef<*>?): Int = memScoped { get_Security(ppSecurityProperty?.getPointer(this)) }
    fun get_ContextInfo(ppContextInfo: CPointer<*>?): Int = checkHresult(abiObjectContext_19(ptr, ppContextInfo))
    fun get_ContextInfo(ppContextInfo: CValuesRef<*>?): Int = memScoped { get_ContextInfo(ppContextInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x74c08646u, 0xcedbu, 0x11cfu, 0x8b4900aa00b8a790uL)
    }
}

interface ObjectContextImpl : windows.win32.system.com.IDispatchImpl {
    fun CreateInstance(bstrProgID: COpaquePointer?, pObject: COpaquePointer?): Int
    fun SetComplete(): Int
    fun SetAbort(): Int
    fun EnableCommit(): Int
    fun DisableCommit(): Int
    fun IsInTransaction(pbIsInTx: COpaquePointer?): Int
    fun IsSecurityEnabled(pbIsEnabled: COpaquePointer?): Int
    fun IsCallerInRole(bstrRole: COpaquePointer?, pbInRole: COpaquePointer?): Int
    fun get_Count(plCount: COpaquePointer?): Int
    fun get_Item(name: COpaquePointer?, pItem: COpaquePointer?): Int
    fun get__NewEnum(ppEnum: COpaquePointer?): Int
    fun get_Security(ppSecurityProperty: COpaquePointer?): Int
    fun get_ContextInfo(ppContextInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x74c08646u, 0xcedbu, 0x11cfu, 0x8b4900aa00b8a790uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x74c08646u, 0xcedbu, 0x11cfu, 0x8b4900aa00b8a790uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ObjectContextImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ObjectContextImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ObjectContextImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ObjectContextImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ObjectContextImpl).CreateInstance(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ObjectContextImpl).SetComplete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ObjectContextImpl).SetAbort() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ObjectContextImpl).EnableCommit() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ObjectContextImpl).DisableCommit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ObjectContextImpl).IsInTransaction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ObjectContextImpl).IsSecurityEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ObjectContextImpl).IsCallerInRole(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ObjectContextImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ObjectContextImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ObjectContextImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ObjectContextImpl).get_Security(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ObjectContextImpl).get_ContextInfo(a0) } },
            ))
        }
    }
}

private fun abiObjectControl_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiObjectControl_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiObjectControl_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ObjectControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Activate(): Int = checkHresult(abiObjectControl_3(ptr))
    fun Deactivate(): Int = checkHresult(abiObjectControl_4(ptr))
    fun CanBePooled(pbPoolable: CPointer<*>?): Int = checkHresult(abiObjectControl_5(ptr, pbPoolable))
    fun CanBePooled(pbPoolable: CValuesRef<*>?): Int = memScoped { CanBePooled(pbPoolable?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7dc41850u, 0xc31u, 0x11d0u, 0x8b7900aa00b8a790uL)
    }
}

interface ObjectControlImpl {
    fun Activate(): Int
    fun Deactivate(): Int
    fun CanBePooled(pbPoolable: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7dc41850u, 0xc31u, 0x11d0u, 0x8b7900aa00b8a790uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7dc41850u, 0xc31u, 0x11d0u, 0x8b7900aa00b8a790uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ObjectControlImpl).Activate() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ObjectControlImpl).Deactivate() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ObjectControlImpl).CanBePooled(a0) } },
            ))
        }
    }
}

val PoolMgr: CValue<GUID> get() = guidOf(0xecabafb5u, 0x7f19u, 0x11d2u, 0x978e0000f8757e2auL)

class RECYCLE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val guidCombaseProcessIdentifier: GUID get() = memberAt(0L)
    var ProcessStartTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var dwRecycleLifetimeLimit: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwRecycleMemoryLimit: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwRecycleExpirationTimeout: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

typealias ReleaseModes = Int

const val Standard: Int = 0

const val Process: Int = 1

val SecurityCallContext: CValue<GUID> get() = guidOf(0xecabb0a7u, 0x7f19u, 0x11d2u, 0x978e0000f8757e2auL)

val SecurityCallers: CValue<GUID> get() = guidOf(0xecabb0a6u, 0x7f19u, 0x11d2u, 0x978e0000f8757e2auL)

val SecurityIdentity: CValue<GUID> get() = guidOf(0xecabb0a5u, 0x7f19u, 0x11d2u, 0x978e0000f8757e2auL)

private fun abiSecurityProperty_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiSecurityProperty_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiSecurityProperty_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiSecurityProperty_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class SecurityProperty(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetDirectCallerName(bstrUserName: CPointer<*>?): Int = checkHresult(abiSecurityProperty_7(ptr, bstrUserName))
    fun GetDirectCallerName(bstrUserName: CValuesRef<*>?): Int = memScoped { GetDirectCallerName(bstrUserName?.getPointer(this)) }
    fun GetDirectCreatorName(bstrUserName: CPointer<*>?): Int = checkHresult(abiSecurityProperty_8(ptr, bstrUserName))
    fun GetDirectCreatorName(bstrUserName: CValuesRef<*>?): Int = memScoped { GetDirectCreatorName(bstrUserName?.getPointer(this)) }
    fun GetOriginalCallerName(bstrUserName: CPointer<*>?): Int = checkHresult(abiSecurityProperty_9(ptr, bstrUserName))
    fun GetOriginalCallerName(bstrUserName: CValuesRef<*>?): Int = memScoped { GetOriginalCallerName(bstrUserName?.getPointer(this)) }
    fun GetOriginalCreatorName(bstrUserName: CPointer<*>?): Int = checkHresult(abiSecurityProperty_10(ptr, bstrUserName))
    fun GetOriginalCreatorName(bstrUserName: CValuesRef<*>?): Int = memScoped { GetOriginalCreatorName(bstrUserName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe74a7215u, 0x14du, 0x11d1u, 0xa63c00a0c911b4e0uL)
    }
}

interface SecurityPropertyImpl : windows.win32.system.com.IDispatchImpl {
    fun GetDirectCallerName(bstrUserName: COpaquePointer?): Int
    fun GetDirectCreatorName(bstrUserName: COpaquePointer?): Int
    fun GetOriginalCallerName(bstrUserName: COpaquePointer?): Int
    fun GetOriginalCreatorName(bstrUserName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe74a7215u, 0x14du, 0x11d1u, 0xa63c00a0c911b4e0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe74a7215u, 0x14du, 0x11d1u, 0xa63c00a0c911b4e0uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as SecurityPropertyImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as SecurityPropertyImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as SecurityPropertyImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as SecurityPropertyImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as SecurityPropertyImpl).GetDirectCallerName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as SecurityPropertyImpl).GetDirectCreatorName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as SecurityPropertyImpl).GetOriginalCallerName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as SecurityPropertyImpl).GetOriginalCreatorName(a0) } },
            ))
        }
    }
}

val ServicePool: CValue<GUID> get() = guidOf(0xecabb0c9u, 0x7f19u, 0x11d2u, 0x978e0000f8757e2auL)

val ServicePoolConfig: CValue<GUID> get() = guidOf(0xecabb0cau, 0x7f19u, 0x11d2u, 0x978e0000f8757e2auL)

val SharedProperty: CValue<GUID> get() = guidOf(0x2a005c05u, 0xa5deu, 0x11cfu, 0x9e6600aa00a3f464uL)

val SharedPropertyGroup: CValue<GUID> get() = guidOf(0x2a005c0bu, 0xa5deu, 0x11cfu, 0x9e6600aa00a3f464uL)

val SharedPropertyGroupManager: CValue<GUID> get() = guidOf(0x2a005c11u, 0xa5deu, 0x11cfu, 0x9e6600aa00a3f464uL)

typealias TRACKING_COLL_TYPE = Int

const val TRKCOLL_PROCESSES: Int = 0

const val TRKCOLL_APPLICATIONS: Int = 1

const val TRKCOLL_COMPONENTS: Int = 2

val TrackerServer: CValue<GUID> get() = guidOf(0xecabafb9u, 0x7f19u, 0x11d2u, 0x978e0000f8757e2auL)

val TransactionContext: CValue<GUID> get() = guidOf(0x7999fc25u, 0xd3c6u, 0x11cfu, 0xacab00a024a55aefuL)

val TransactionContextEx: CValue<GUID> get() = guidOf(0x5cb66670u, 0xd3d4u, 0x11cfu, 0xacab00a024a55aefuL)

typealias TransactionVote = Int

const val TxCommit: Int = 0

const val TxAbort: Int = 1

