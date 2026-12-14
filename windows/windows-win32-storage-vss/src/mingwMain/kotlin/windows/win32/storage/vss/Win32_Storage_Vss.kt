@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.storage.vss

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(7)

const val VSS_SW_BOOTABLE_STATE: UInt = 0x1u

const val VSS_ASSOC_NO_MAX_SPACE: Int = -1

const val VSS_ASSOC_REMOVE: UInt = 0x0u

const val VSS_E_BAD_STATE: Int = -2147212543

const val VSS_E_UNEXPECTED: Int = -2147212542

const val VSS_E_PROVIDER_ALREADY_REGISTERED: Int = -2147212541

const val VSS_E_PROVIDER_NOT_REGISTERED: Int = -2147212540

const val VSS_E_PROVIDER_VETO: Int = -2147212538

const val VSS_E_PROVIDER_IN_USE: Int = -2147212537

const val VSS_E_OBJECT_NOT_FOUND: Int = -2147212536

const val VSS_S_ASYNC_PENDING: Int = 271113

const val VSS_S_ASYNC_FINISHED: Int = 271114

const val VSS_S_ASYNC_CANCELLED: Int = 271115

const val VSS_E_VOLUME_NOT_SUPPORTED: Int = -2147212532

const val VSS_E_VOLUME_NOT_SUPPORTED_BY_PROVIDER: Int = -2147212530

const val VSS_E_OBJECT_ALREADY_EXISTS: Int = -2147212531

const val VSS_E_UNEXPECTED_PROVIDER_ERROR: Int = -2147212529

const val VSS_E_CORRUPT_XML_DOCUMENT: Int = -2147212528

const val VSS_E_INVALID_XML_DOCUMENT: Int = -2147212527

const val VSS_E_MAXIMUM_NUMBER_OF_VOLUMES_REACHED: Int = -2147212526

const val VSS_E_FLUSH_WRITES_TIMEOUT: Int = -2147212525

const val VSS_E_HOLD_WRITES_TIMEOUT: Int = -2147212524

const val VSS_E_UNEXPECTED_WRITER_ERROR: Int = -2147212523

const val VSS_E_SNAPSHOT_SET_IN_PROGRESS: Int = -2147212522

const val VSS_E_MAXIMUM_NUMBER_OF_SNAPSHOTS_REACHED: Int = -2147212521

const val VSS_E_WRITER_INFRASTRUCTURE: Int = -2147212520

const val VSS_E_WRITER_NOT_RESPONDING: Int = -2147212519

const val VSS_E_WRITER_ALREADY_SUBSCRIBED: Int = -2147212518

const val VSS_E_UNSUPPORTED_CONTEXT: Int = -2147212517

const val VSS_E_VOLUME_IN_USE: Int = -2147212515

const val VSS_E_MAXIMUM_DIFFAREA_ASSOCIATIONS_REACHED: Int = -2147212514

const val VSS_E_INSUFFICIENT_STORAGE: Int = -2147212513

const val VSS_E_NO_SNAPSHOTS_IMPORTED: Int = -2147212512

const val VSS_S_SOME_SNAPSHOTS_NOT_IMPORTED: Int = 271137

const val VSS_E_SOME_SNAPSHOTS_NOT_IMPORTED: Int = -2147212511

const val VSS_E_MAXIMUM_NUMBER_OF_REMOTE_MACHINES_REACHED: Int = -2147212510

const val VSS_E_REMOTE_SERVER_UNAVAILABLE: Int = -2147212509

const val VSS_E_REMOTE_SERVER_UNSUPPORTED: Int = -2147212508

const val VSS_E_REVERT_IN_PROGRESS: Int = -2147212507

const val VSS_E_REVERT_VOLUME_LOST: Int = -2147212506

const val VSS_E_REBOOT_REQUIRED: Int = -2147212505

const val VSS_E_TRANSACTION_FREEZE_TIMEOUT: Int = -2147212504

const val VSS_E_TRANSACTION_THAW_TIMEOUT: Int = -2147212503

const val VSS_E_VOLUME_NOT_LOCAL: Int = -2147212499

const val VSS_E_CLUSTER_TIMEOUT: Int = -2147212498

const val VSS_E_WRITERERROR_INCONSISTENTSNAPSHOT: Int = -2147212304

const val VSS_E_WRITERERROR_OUTOFRESOURCES: Int = -2147212303

const val VSS_E_WRITERERROR_TIMEOUT: Int = -2147212302

const val VSS_E_WRITERERROR_RETRYABLE: Int = -2147212301

const val VSS_E_WRITERERROR_NONRETRYABLE: Int = -2147212300

const val VSS_E_WRITERERROR_RECOVERY_FAILED: Int = -2147212299

const val VSS_E_BREAK_REVERT_ID_FAILED: Int = -2147212298

const val VSS_E_LEGACY_PROVIDER: Int = -2147212297

const val VSS_E_MISSING_DISK: Int = -2147212296

const val VSS_E_MISSING_HIDDEN_VOLUME: Int = -2147212295

const val VSS_E_MISSING_VOLUME: Int = -2147212294

const val VSS_E_AUTORECOVERY_FAILED: Int = -2147212293

const val VSS_E_DYNAMIC_DISK_ERROR: Int = -2147212292

const val VSS_E_NONTRANSPORTABLE_BCD: Int = -2147212291

const val VSS_E_CANNOT_REVERT_DISKID: Int = -2147212290

const val VSS_E_RESYNC_IN_PROGRESS: Int = -2147212289

const val VSS_E_CLUSTER_ERROR: Int = -2147212288

const val VSS_E_UNSELECTED_VOLUME: Int = -2147212502

const val VSS_E_SNAPSHOT_NOT_IN_SET: Int = -2147212501

const val VSS_E_NESTED_VOLUME_LIMIT: Int = -2147212500

const val VSS_E_NOT_SUPPORTED: Int = -2147212497

const val VSS_E_WRITERERROR_PARTIAL_FAILURE: Int = -2147212490

const val VSS_E_ASRERROR_DISK_ASSIGNMENT_FAILED: Int = -2147212287

const val VSS_E_ASRERROR_DISK_RECREATION_FAILED: Int = -2147212286

const val VSS_E_ASRERROR_NO_ARCPATH: Int = -2147212285

const val VSS_E_ASRERROR_MISSING_DYNDISK: Int = -2147212284

const val VSS_E_ASRERROR_SHARED_CRIDISK: Int = -2147212283

const val VSS_E_ASRERROR_DATADISK_RDISK0: Int = -2147212282

const val VSS_E_ASRERROR_RDISK0_TOOSMALL: Int = -2147212281

const val VSS_E_ASRERROR_CRITICAL_DISKS_TOO_SMALL: Int = -2147212280

const val VSS_E_WRITER_STATUS_NOT_AVAILABLE: Int = -2147212279

const val VSS_E_ASRERROR_DYNAMIC_VHD_NOT_SUPPORTED: Int = -2147212278

const val VSS_E_CRITICAL_VOLUME_ON_INVALID_DISK: Int = -2147212271

const val VSS_E_ASRERROR_RDISK_FOR_SYSTEM_DISK_NOT_FOUND: Int = -2147212270

const val VSS_E_ASRERROR_NO_PHYSICAL_DISK_AVAILABLE: Int = -2147212269

const val VSS_E_ASRERROR_FIXED_PHYSICAL_DISK_AVAILABLE_AFTER_DISK_EXCLUSION: Int = -2147212268

const val VSS_E_ASRERROR_CRITICAL_DISK_CANNOT_BE_EXCLUDED: Int = -2147212267

const val VSS_E_ASRERROR_SYSTEM_PARTITION_HIDDEN: Int = -2147212266

const val VSS_E_FSS_TIMEOUT: Int = -2147212265

fun CreateVssExpressWriterInternal(ppWriter: CPointer<*>?): Int = proc(procs, 0, "VSSAPI.dll", "CreateVssExpressWriterInternal").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppWriter))

fun CreateVssExpressWriterInternal(ppWriter: CValuesRef<*>?): Int = memScoped { CreateVssExpressWriterInternal(ppWriter?.getPointer(this)) }

fun CreateVssBackupComponentsInternal(ppBackup: CPointer<*>?): Int = proc(procs, 1, "VSSAPI.dll", "CreateVssBackupComponentsInternal").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppBackup))

fun CreateVssBackupComponentsInternal(ppBackup: CValuesRef<*>?): Int = memScoped { CreateVssBackupComponentsInternal(ppBackup?.getPointer(this)) }

fun CreateVssExamineWriterMetadataInternal(bstrXML: CPointer<*>?, ppMetadata: CPointer<*>?): Int = proc(procs, 2, "VSSAPI.dll", "CreateVssExamineWriterMetadataInternal").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(bstrXML), address(ppMetadata))

fun CreateVssExamineWriterMetadataInternal(bstrXML: CValuesRef<*>?, ppMetadata: CValuesRef<*>?): Int = memScoped { CreateVssExamineWriterMetadataInternal(bstrXML?.getPointer(this), ppMetadata?.getPointer(this)) }

fun IsVolumeSnapshottedInternal(pwszVolumeName: CPointer<*>?, pbSnapshotsPresent: CPointer<*>?, plSnapshotCapability: CPointer<*>?): Int = proc(procs, 3, "VSSAPI.dll", "IsVolumeSnapshottedInternal").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pwszVolumeName), address(pbSnapshotsPresent), address(plSnapshotCapability))

fun IsVolumeSnapshottedInternal(pwszVolumeName: CValuesRef<*>?, pbSnapshotsPresent: CValuesRef<*>?, plSnapshotCapability: CValuesRef<*>?): Int = memScoped { IsVolumeSnapshottedInternal(pwszVolumeName?.getPointer(this), pbSnapshotsPresent?.getPointer(this), plSnapshotCapability?.getPointer(this)) }

fun VssFreeSnapshotPropertiesInternal(pProp: CPointer<*>?): Unit = proc(procs, 4, "VSSAPI.dll", "VssFreeSnapshotPropertiesInternal").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pProp))

fun VssFreeSnapshotPropertiesInternal(pProp: CValuesRef<*>?): Unit = memScoped { VssFreeSnapshotPropertiesInternal(pProp?.getPointer(this)) }

fun GetProviderMgmtInterfaceInternal(ProviderId: CValue<GUID>, InterfaceId: CValue<GUID>, ppItf: CPointer<*>?): Int = memScoped { proc(procs, 5, "VSSAPI.dll", "GetProviderMgmtInterfaceInternal").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(byValue(ProviderId.getPointer(this), sizeOf<GUID>()), byValue(InterfaceId.getPointer(this), sizeOf<GUID>()), address(ppItf)) }

fun GetProviderMgmtInterfaceInternal(ProviderId: CValue<GUID>, InterfaceId: CValue<GUID>, ppItf: CValuesRef<*>?): Int = memScoped { GetProviderMgmtInterfaceInternal(ProviderId, InterfaceId, ppItf?.getPointer(this)) }

fun ShouldBlockRevertInternal(wszVolumeName: CPointer<*>?, pbBlock: CPointer<*>?): Int = proc(procs, 6, "VSSAPI.dll", "ShouldBlockRevertInternal").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(wszVolumeName), address(pbBlock))

fun ShouldBlockRevertInternal(wszVolumeName: CValuesRef<*>?, pbBlock: CValuesRef<*>?): Int = memScoped { ShouldBlockRevertInternal(wszVolumeName?.getPointer(this), pbBlock?.getPointer(this)) }

private fun abiIVssAdmin_3(self: COpaquePointer?, a0: CValue<GUID>, a1: CValue<GUID>, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: CValue<GUID>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), byValue(a1.getPointer(this), sizeOf<GUID>()), address(a2), a3, address(a4), byValue(a5.getPointer(this), sizeOf<GUID>())) }

private fun abiIVssAdmin_4(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIVssAdmin_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssAdmin_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IVssAdmin(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RegisterProvider(pProviderId: CValue<GUID>, ClassId: CValue<GUID>, pwszProviderName: CPointer<*>?, eProviderType: Int, pwszProviderVersion: CPointer<*>?, ProviderVersionId: CValue<GUID>): Int = checkHresult(abiIVssAdmin_3(ptr, pProviderId, ClassId, pwszProviderName, eProviderType, pwszProviderVersion, ProviderVersionId))
    fun RegisterProvider(pProviderId: CValue<GUID>, ClassId: CValue<GUID>, pwszProviderName: CValuesRef<*>?, eProviderType: Int, pwszProviderVersion: CValuesRef<*>?, ProviderVersionId: CValue<GUID>): Int = memScoped { RegisterProvider(pProviderId, ClassId, pwszProviderName?.getPointer(this), eProviderType, pwszProviderVersion?.getPointer(this), ProviderVersionId) }
    fun UnregisterProvider(ProviderId: CValue<GUID>): Int = checkHresult(abiIVssAdmin_4(ptr, ProviderId))
    fun QueryProviders(ppEnum: CPointer<*>?): Int = checkHresult(abiIVssAdmin_5(ptr, ppEnum))
    fun QueryProviders(ppEnum: CValuesRef<*>?): Int = memScoped { QueryProviders(ppEnum?.getPointer(this)) }
    fun AbortAllSnapshotsInProgress(): Int = checkHresult(abiIVssAdmin_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77ed5996u, 0x2f63u, 0x11d3u, 0x8a3900c04f72d8e3uL)
    }
}

interface IVssAdminImpl {
    fun QueryProviders(ppEnum: COpaquePointer?): Int
    fun AbortAllSnapshotsInProgress(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77ed5996u, 0x2f63u, 0x11d3u, 0x8a3900c04f72d8e3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x77ed5996u, 0x2f63u, 0x11d3u, 0x8a3900c04f72d8e3uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssAdminImpl).QueryProviders(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVssAdminImpl).AbortAllSnapshotsInProgress() } },
            ))
        }
    }
}

private fun abiIVssAdminEx_7(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIVssAdminEx_8(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIVssAdminEx_9(self: COpaquePointer?, a0: CValue<GUID>, a1: Int): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1) }

open class IVssAdminEx(ptr: COpaquePointer) : IVssAdmin(ptr) {
    fun GetProviderCapability(pProviderId: CValue<GUID>, pllOriginalCapabilityMask: CPointer<*>?): Int = checkHresult(abiIVssAdminEx_7(ptr, pProviderId, pllOriginalCapabilityMask))
    fun GetProviderCapability(pProviderId: CValue<GUID>, pllOriginalCapabilityMask: CValuesRef<*>?): Int = memScoped { GetProviderCapability(pProviderId, pllOriginalCapabilityMask?.getPointer(this)) }
    fun GetProviderContext(ProviderId: CValue<GUID>, plContext: CPointer<*>?): Int = checkHresult(abiIVssAdminEx_8(ptr, ProviderId, plContext))
    fun GetProviderContext(ProviderId: CValue<GUID>, plContext: CValuesRef<*>?): Int = memScoped { GetProviderContext(ProviderId, plContext?.getPointer(this)) }
    fun SetProviderContext(ProviderId: CValue<GUID>, lContext: Int): Int = checkHresult(abiIVssAdminEx_9(ptr, ProviderId, lContext))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7858a9f8u, 0xb1fau, 0x41a6u, 0x964fb9b36b8cd8d8uL)
    }
}

interface IVssAdminExImpl : IVssAdminImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7858a9f8u, 0xb1fau, 0x41a6u, 0x964fb9b36b8cd8d8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7858a9f8u, 0xb1fau, 0x41a6u, 0x964fb9b36b8cd8d8uL), guidOf(0x77ed5996u, 0x2f63u, 0x11d3u, 0x8a3900c04f72d8e3uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssAdminExImpl).QueryProviders(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVssAdminExImpl).AbortAllSnapshotsInProgress() } },
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIVssAsync_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVssAsync_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVssAsync_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IVssAsync(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Cancel(): Int = checkHresult(abiIVssAsync_3(ptr))
    fun Wait(dwMilliseconds: UInt): Int = checkHresult(abiIVssAsync_4(ptr, dwMilliseconds))
    fun QueryStatus(pHrResult: CPointer<*>?, pReserved: CPointer<*>?): Int = checkHresult(abiIVssAsync_5(ptr, pHrResult, pReserved))
    fun QueryStatus(pHrResult: CValuesRef<*>?, pReserved: CValuesRef<*>?): Int = memScoped { QueryStatus(pHrResult?.getPointer(this), pReserved?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x507c37b4u, 0xcf5bu, 0x4e95u, 0xb0af14eb9767467euL)
    }
}

interface IVssAsyncImpl {
    fun Cancel(): Int
    fun Wait(dwMilliseconds: UInt): Int
    fun QueryStatus(pHrResult: COpaquePointer?, pReserved: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x507c37b4u, 0xcf5bu, 0x4e95u, 0xb0af14eb9767467euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x507c37b4u, 0xcf5bu, 0x4e95u, 0xb0af14eb9767467euL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVssAsyncImpl).Cancel() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IVssAsyncImpl).Wait(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVssAsyncImpl).QueryStatus(a0, a1) } },
            ))
        }
    }
}

private fun abiIVssBackupComponents_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssBackupComponents_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVssBackupComponents_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssBackupComponents_6(self: COpaquePointer?, a0: UByte, a1: UByte, a2: Int, a3: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2, a3.toInt())

private fun abiIVssBackupComponents_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssBackupComponents_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVssBackupComponents_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssBackupComponents_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssBackupComponents_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIVssBackupComponents_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVssBackupComponents_13(self: COpaquePointer?, a0: CValue<GUID>, a1: CValue<GUID>, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = memScoped { method(self, 13).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), byValue(a1.getPointer(this), sizeOf<GUID>()), a2, address(a3), address(a4)) }

private fun abiIVssBackupComponents_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssBackupComponents_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVssBackupComponents_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssBackupComponents_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssBackupComponents_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVssBackupComponents_19(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIVssBackupComponents_20(self: COpaquePointer?, a0: CValue<GUID>, a1: CValue<GUID>, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?, a5: UByte): Int = memScoped { method(self, 20).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), byValue(a1.getPointer(this), sizeOf<GUID>()), a2, address(a3), address(a4), a5.toInt()) }

private fun abiIVssBackupComponents_21(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = memScoped { method(self, 21).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, address(a2), address(a3), address(a4)) }

private fun abiIVssBackupComponents_22(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: UByte): Int = memScoped { method(self, 22).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, address(a2), address(a3), a4.toInt()) }

private fun abiIVssBackupComponents_23(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = memScoped { method(self, 23).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, address(a2), address(a3), address(a4)) }

private fun abiIVssBackupComponents_24(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: UByte): Int = memScoped { method(self, 24).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, address(a2), address(a3), a4.toInt()) }

private fun abiIVssBackupComponents_25(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = memScoped { method(self, 25).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, address(a2), address(a3), address(a4)) }

private fun abiIVssBackupComponents_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssBackupComponents_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssBackupComponents_28(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: UByte, a7: CPointer<*>?): Int = memScoped { method(self, 28).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, address(a2), address(a3), address(a4), address(a5), a6.toInt(), address(a7)) }

private fun abiIVssBackupComponents_29(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: UByte): Int = memScoped { method(self, 29).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, address(a2), address(a3), address(a4), address(a5), a6.toInt()) }

private fun abiIVssBackupComponents_30(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int): Int = memScoped { method(self, 30).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, address(a2), address(a3), a4) }

private fun abiIVssBackupComponents_31(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: UByte, a7: CPointer<*>?): Int = memScoped { method(self, 31).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, address(a2), address(a3), address(a4), address(a5), a6.toInt(), address(a7)) }

private fun abiIVssBackupComponents_32(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = memScoped { method(self, 32).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, address(a2), address(a3), a4.toInt(), address(a5)) }

private fun abiIVssBackupComponents_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssBackupComponents_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssBackupComponents_35(self: COpaquePointer?, a0: Int): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVssBackupComponents_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssBackupComponents_37(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>, a2: CPointer<*>?): Int = memScoped { method(self, 37).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>()), address(a2)) }

private fun abiIVssBackupComponents_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssBackupComponents_39(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = memScoped { method(self, 39).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, a2, address(a3), address(a4)) }

private fun abiIVssBackupComponents_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssBackupComponents_41(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIVssBackupComponents_42(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 42).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIVssBackupComponents_43(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: Int, a3: CPointer<*>?): Int = memScoped { method(self, 43).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, a2, address(a3)) }

private fun abiIVssBackupComponents_44(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?, a2: CPointer<*>?): Int = memScoped { method(self, 44).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1), address(a2)) }

private fun abiIVssBackupComponents_45(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 45).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIVssBackupComponents_46(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 46).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIVssBackupComponents_47(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 47).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIVssBackupComponents_48(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = memScoped { method(self, 48).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1), a2, address(a3), address(a4)) }

private fun abiIVssBackupComponents_49(self: COpaquePointer?, a0: CValue<GUID>, a1: Int): Int = memScoped { method(self, 49).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1) }

private fun abiIVssBackupComponents_50(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IVssBackupComponents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetWriterComponentsCount(pcComponents: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_3(ptr, pcComponents))
    fun GetWriterComponentsCount(pcComponents: CValuesRef<*>?): Int = memScoped { GetWriterComponentsCount(pcComponents?.getPointer(this)) }
    fun GetWriterComponents(iWriter: UInt, ppWriter: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_4(ptr, iWriter, ppWriter))
    fun GetWriterComponents(iWriter: UInt, ppWriter: CValuesRef<*>?): Int = memScoped { GetWriterComponents(iWriter, ppWriter?.getPointer(this)) }
    fun InitializeForBackup(bstrXML: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_5(ptr, bstrXML))
    fun InitializeForBackup(bstrXML: CValuesRef<*>?): Int = memScoped { InitializeForBackup(bstrXML?.getPointer(this)) }
    fun SetBackupState(bSelectComponents: UByte, bBackupBootableSystemState: UByte, backupType: Int, bPartialFileSupport: UByte): Int = checkHresult(abiIVssBackupComponents_6(ptr, bSelectComponents, bBackupBootableSystemState, backupType, bPartialFileSupport))
    fun InitializeForRestore(bstrXML: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_7(ptr, bstrXML))
    fun InitializeForRestore(bstrXML: CValuesRef<*>?): Int = memScoped { InitializeForRestore(bstrXML?.getPointer(this)) }
    fun SetRestoreState(restoreType: Int): Int = checkHresult(abiIVssBackupComponents_8(ptr, restoreType))
    fun GatherWriterMetadata(pAsync: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_9(ptr, pAsync))
    fun GatherWriterMetadata(pAsync: CValuesRef<*>?): Int = memScoped { GatherWriterMetadata(pAsync?.getPointer(this)) }
    fun GetWriterMetadataCount(pcWriters: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_10(ptr, pcWriters))
    fun GetWriterMetadataCount(pcWriters: CValuesRef<*>?): Int = memScoped { GetWriterMetadataCount(pcWriters?.getPointer(this)) }
    fun GetWriterMetadata(iWriter: UInt, pidInstance: CPointer<*>?, ppMetadata: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_11(ptr, iWriter, pidInstance, ppMetadata))
    fun GetWriterMetadata(iWriter: UInt, pidInstance: CValuesRef<*>?, ppMetadata: CValuesRef<*>?): Int = memScoped { GetWriterMetadata(iWriter, pidInstance?.getPointer(this), ppMetadata?.getPointer(this)) }
    fun FreeWriterMetadata(): Int = checkHresult(abiIVssBackupComponents_12(ptr))
    fun AddComponent(instanceId: CValue<GUID>, writerId: CValue<GUID>, ct: Int, wszLogicalPath: CPointer<*>?, wszComponentName: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_13(ptr, instanceId, writerId, ct, wszLogicalPath, wszComponentName))
    fun AddComponent(instanceId: CValue<GUID>, writerId: CValue<GUID>, ct: Int, wszLogicalPath: CValuesRef<*>?, wszComponentName: CValuesRef<*>?): Int = memScoped { AddComponent(instanceId, writerId, ct, wszLogicalPath?.getPointer(this), wszComponentName?.getPointer(this)) }
    fun PrepareForBackup(ppAsync: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_14(ptr, ppAsync))
    fun PrepareForBackup(ppAsync: CValuesRef<*>?): Int = memScoped { PrepareForBackup(ppAsync?.getPointer(this)) }
    fun AbortBackup(): Int = checkHresult(abiIVssBackupComponents_15(ptr))
    fun GatherWriterStatus(pAsync: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_16(ptr, pAsync))
    fun GatherWriterStatus(pAsync: CValuesRef<*>?): Int = memScoped { GatherWriterStatus(pAsync?.getPointer(this)) }
    fun GetWriterStatusCount(pcWriters: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_17(ptr, pcWriters))
    fun GetWriterStatusCount(pcWriters: CValuesRef<*>?): Int = memScoped { GetWriterStatusCount(pcWriters?.getPointer(this)) }
    fun FreeWriterStatus(): Int = checkHresult(abiIVssBackupComponents_18(ptr))
    fun GetWriterStatus(iWriter: UInt, pidInstance: CPointer<*>?, pidWriter: CPointer<*>?, pbstrWriter: CPointer<*>?, pnStatus: CPointer<*>?, phResultFailure: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_19(ptr, iWriter, pidInstance, pidWriter, pbstrWriter, pnStatus, phResultFailure))
    fun GetWriterStatus(iWriter: UInt, pidInstance: CValuesRef<*>?, pidWriter: CValuesRef<*>?, pbstrWriter: CValuesRef<*>?, pnStatus: CValuesRef<*>?, phResultFailure: CValuesRef<*>?): Int = memScoped { GetWriterStatus(iWriter, pidInstance?.getPointer(this), pidWriter?.getPointer(this), pbstrWriter?.getPointer(this), pnStatus?.getPointer(this), phResultFailure?.getPointer(this)) }
    fun SetBackupSucceeded(instanceId: CValue<GUID>, writerId: CValue<GUID>, ct: Int, wszLogicalPath: CPointer<*>?, wszComponentName: CPointer<*>?, bSucceded: UByte): Int = checkHresult(abiIVssBackupComponents_20(ptr, instanceId, writerId, ct, wszLogicalPath, wszComponentName, bSucceded))
    fun SetBackupSucceeded(instanceId: CValue<GUID>, writerId: CValue<GUID>, ct: Int, wszLogicalPath: CValuesRef<*>?, wszComponentName: CValuesRef<*>?, bSucceded: UByte): Int = memScoped { SetBackupSucceeded(instanceId, writerId, ct, wszLogicalPath?.getPointer(this), wszComponentName?.getPointer(this), bSucceded) }
    fun SetBackupOptions(writerId: CValue<GUID>, ct: Int, wszLogicalPath: CPointer<*>?, wszComponentName: CPointer<*>?, wszBackupOptions: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_21(ptr, writerId, ct, wszLogicalPath, wszComponentName, wszBackupOptions))
    fun SetBackupOptions(writerId: CValue<GUID>, ct: Int, wszLogicalPath: CValuesRef<*>?, wszComponentName: CValuesRef<*>?, wszBackupOptions: CValuesRef<*>?): Int = memScoped { SetBackupOptions(writerId, ct, wszLogicalPath?.getPointer(this), wszComponentName?.getPointer(this), wszBackupOptions?.getPointer(this)) }
    fun SetSelectedForRestore(writerId: CValue<GUID>, ct: Int, wszLogicalPath: CPointer<*>?, wszComponentName: CPointer<*>?, bSelectedForRestore: UByte): Int = checkHresult(abiIVssBackupComponents_22(ptr, writerId, ct, wszLogicalPath, wszComponentName, bSelectedForRestore))
    fun SetSelectedForRestore(writerId: CValue<GUID>, ct: Int, wszLogicalPath: CValuesRef<*>?, wszComponentName: CValuesRef<*>?, bSelectedForRestore: UByte): Int = memScoped { SetSelectedForRestore(writerId, ct, wszLogicalPath?.getPointer(this), wszComponentName?.getPointer(this), bSelectedForRestore) }
    fun SetRestoreOptions(writerId: CValue<GUID>, ct: Int, wszLogicalPath: CPointer<*>?, wszComponentName: CPointer<*>?, wszRestoreOptions: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_23(ptr, writerId, ct, wszLogicalPath, wszComponentName, wszRestoreOptions))
    fun SetRestoreOptions(writerId: CValue<GUID>, ct: Int, wszLogicalPath: CValuesRef<*>?, wszComponentName: CValuesRef<*>?, wszRestoreOptions: CValuesRef<*>?): Int = memScoped { SetRestoreOptions(writerId, ct, wszLogicalPath?.getPointer(this), wszComponentName?.getPointer(this), wszRestoreOptions?.getPointer(this)) }
    fun SetAdditionalRestores(writerId: CValue<GUID>, ct: Int, wszLogicalPath: CPointer<*>?, wszComponentName: CPointer<*>?, bAdditionalRestores: UByte): Int = checkHresult(abiIVssBackupComponents_24(ptr, writerId, ct, wszLogicalPath, wszComponentName, bAdditionalRestores))
    fun SetAdditionalRestores(writerId: CValue<GUID>, ct: Int, wszLogicalPath: CValuesRef<*>?, wszComponentName: CValuesRef<*>?, bAdditionalRestores: UByte): Int = memScoped { SetAdditionalRestores(writerId, ct, wszLogicalPath?.getPointer(this), wszComponentName?.getPointer(this), bAdditionalRestores) }
    fun SetPreviousBackupStamp(writerId: CValue<GUID>, ct: Int, wszLogicalPath: CPointer<*>?, wszComponentName: CPointer<*>?, wszPreviousBackupStamp: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_25(ptr, writerId, ct, wszLogicalPath, wszComponentName, wszPreviousBackupStamp))
    fun SetPreviousBackupStamp(writerId: CValue<GUID>, ct: Int, wszLogicalPath: CValuesRef<*>?, wszComponentName: CValuesRef<*>?, wszPreviousBackupStamp: CValuesRef<*>?): Int = memScoped { SetPreviousBackupStamp(writerId, ct, wszLogicalPath?.getPointer(this), wszComponentName?.getPointer(this), wszPreviousBackupStamp?.getPointer(this)) }
    fun SaveAsXML(pbstrXML: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_26(ptr, pbstrXML))
    fun SaveAsXML(pbstrXML: CValuesRef<*>?): Int = memScoped { SaveAsXML(pbstrXML?.getPointer(this)) }
    fun BackupComplete(ppAsync: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_27(ptr, ppAsync))
    fun BackupComplete(ppAsync: CValuesRef<*>?): Int = memScoped { BackupComplete(ppAsync?.getPointer(this)) }
    fun AddAlternativeLocationMapping(writerId: CValue<GUID>, componentType: Int, wszLogicalPath: CPointer<*>?, wszComponentName: CPointer<*>?, wszPath: CPointer<*>?, wszFilespec: CPointer<*>?, bRecursive: UByte, wszDestination: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_28(ptr, writerId, componentType, wszLogicalPath, wszComponentName, wszPath, wszFilespec, bRecursive, wszDestination))
    fun AddAlternativeLocationMapping(writerId: CValue<GUID>, componentType: Int, wszLogicalPath: CValuesRef<*>?, wszComponentName: CValuesRef<*>?, wszPath: CValuesRef<*>?, wszFilespec: CValuesRef<*>?, bRecursive: UByte, wszDestination: CValuesRef<*>?): Int = memScoped { AddAlternativeLocationMapping(writerId, componentType, wszLogicalPath?.getPointer(this), wszComponentName?.getPointer(this), wszPath?.getPointer(this), wszFilespec?.getPointer(this), bRecursive, wszDestination?.getPointer(this)) }
    fun AddRestoreSubcomponent(writerId: CValue<GUID>, componentType: Int, wszLogicalPath: CPointer<*>?, wszComponentName: CPointer<*>?, wszSubComponentLogicalPath: CPointer<*>?, wszSubComponentName: CPointer<*>?, bRepair: UByte): Int = checkHresult(abiIVssBackupComponents_29(ptr, writerId, componentType, wszLogicalPath, wszComponentName, wszSubComponentLogicalPath, wszSubComponentName, bRepair))
    fun AddRestoreSubcomponent(writerId: CValue<GUID>, componentType: Int, wszLogicalPath: CValuesRef<*>?, wszComponentName: CValuesRef<*>?, wszSubComponentLogicalPath: CValuesRef<*>?, wszSubComponentName: CValuesRef<*>?, bRepair: UByte): Int = memScoped { AddRestoreSubcomponent(writerId, componentType, wszLogicalPath?.getPointer(this), wszComponentName?.getPointer(this), wszSubComponentLogicalPath?.getPointer(this), wszSubComponentName?.getPointer(this), bRepair) }
    fun SetFileRestoreStatus(writerId: CValue<GUID>, ct: Int, wszLogicalPath: CPointer<*>?, wszComponentName: CPointer<*>?, status: Int): Int = checkHresult(abiIVssBackupComponents_30(ptr, writerId, ct, wszLogicalPath, wszComponentName, status))
    fun SetFileRestoreStatus(writerId: CValue<GUID>, ct: Int, wszLogicalPath: CValuesRef<*>?, wszComponentName: CValuesRef<*>?, status: Int): Int = memScoped { SetFileRestoreStatus(writerId, ct, wszLogicalPath?.getPointer(this), wszComponentName?.getPointer(this), status) }
    fun AddNewTarget(writerId: CValue<GUID>, ct: Int, wszLogicalPath: CPointer<*>?, wszComponentName: CPointer<*>?, wszPath: CPointer<*>?, wszFileName: CPointer<*>?, bRecursive: UByte, wszAlternatePath: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_31(ptr, writerId, ct, wszLogicalPath, wszComponentName, wszPath, wszFileName, bRecursive, wszAlternatePath))
    fun AddNewTarget(writerId: CValue<GUID>, ct: Int, wszLogicalPath: CValuesRef<*>?, wszComponentName: CValuesRef<*>?, wszPath: CValuesRef<*>?, wszFileName: CValuesRef<*>?, bRecursive: UByte, wszAlternatePath: CValuesRef<*>?): Int = memScoped { AddNewTarget(writerId, ct, wszLogicalPath?.getPointer(this), wszComponentName?.getPointer(this), wszPath?.getPointer(this), wszFileName?.getPointer(this), bRecursive, wszAlternatePath?.getPointer(this)) }
    fun SetRangesFilePath(writerId: CValue<GUID>, ct: Int, wszLogicalPath: CPointer<*>?, wszComponentName: CPointer<*>?, iPartialFile: UInt, wszRangesFile: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_32(ptr, writerId, ct, wszLogicalPath, wszComponentName, iPartialFile, wszRangesFile))
    fun SetRangesFilePath(writerId: CValue<GUID>, ct: Int, wszLogicalPath: CValuesRef<*>?, wszComponentName: CValuesRef<*>?, iPartialFile: UInt, wszRangesFile: CValuesRef<*>?): Int = memScoped { SetRangesFilePath(writerId, ct, wszLogicalPath?.getPointer(this), wszComponentName?.getPointer(this), iPartialFile, wszRangesFile?.getPointer(this)) }
    fun PreRestore(ppAsync: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_33(ptr, ppAsync))
    fun PreRestore(ppAsync: CValuesRef<*>?): Int = memScoped { PreRestore(ppAsync?.getPointer(this)) }
    fun PostRestore(ppAsync: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_34(ptr, ppAsync))
    fun PostRestore(ppAsync: CValuesRef<*>?): Int = memScoped { PostRestore(ppAsync?.getPointer(this)) }
    fun SetContext(lContext: Int): Int = checkHresult(abiIVssBackupComponents_35(ptr, lContext))
    fun StartSnapshotSet(pSnapshotSetId: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_36(ptr, pSnapshotSetId))
    fun StartSnapshotSet(pSnapshotSetId: CValuesRef<*>?): Int = memScoped { StartSnapshotSet(pSnapshotSetId?.getPointer(this)) }
    fun AddToSnapshotSet(pwszVolumeName: CPointer<*>?, ProviderId: CValue<GUID>, pidSnapshot: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_37(ptr, pwszVolumeName, ProviderId, pidSnapshot))
    fun AddToSnapshotSet(pwszVolumeName: CValuesRef<*>?, ProviderId: CValue<GUID>, pidSnapshot: CValuesRef<*>?): Int = memScoped { AddToSnapshotSet(pwszVolumeName?.getPointer(this), ProviderId, pidSnapshot?.getPointer(this)) }
    fun DoSnapshotSet(ppAsync: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_38(ptr, ppAsync))
    fun DoSnapshotSet(ppAsync: CValuesRef<*>?): Int = memScoped { DoSnapshotSet(ppAsync?.getPointer(this)) }
    fun DeleteSnapshots(SourceObjectId: CValue<GUID>, eSourceObjectType: Int, bForceDelete: Int, plDeletedSnapshots: CPointer<*>?, pNondeletedSnapshotID: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_39(ptr, SourceObjectId, eSourceObjectType, bForceDelete, plDeletedSnapshots, pNondeletedSnapshotID))
    fun DeleteSnapshots(SourceObjectId: CValue<GUID>, eSourceObjectType: Int, bForceDelete: Int, plDeletedSnapshots: CValuesRef<*>?, pNondeletedSnapshotID: CValuesRef<*>?): Int = memScoped { DeleteSnapshots(SourceObjectId, eSourceObjectType, bForceDelete, plDeletedSnapshots?.getPointer(this), pNondeletedSnapshotID?.getPointer(this)) }
    fun ImportSnapshots(ppAsync: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_40(ptr, ppAsync))
    fun ImportSnapshots(ppAsync: CValuesRef<*>?): Int = memScoped { ImportSnapshots(ppAsync?.getPointer(this)) }
    fun BreakSnapshotSet(SnapshotSetId: CValue<GUID>): Int = checkHresult(abiIVssBackupComponents_41(ptr, SnapshotSetId))
    fun GetSnapshotProperties(SnapshotId: CValue<GUID>, pProp: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_42(ptr, SnapshotId, pProp))
    fun GetSnapshotProperties(SnapshotId: CValue<GUID>, pProp: CValuesRef<*>?): Int = memScoped { GetSnapshotProperties(SnapshotId, pProp?.getPointer(this)) }
    fun Query(QueriedObjectId: CValue<GUID>, eQueriedObjectType: Int, eReturnedObjectsType: Int, ppEnum: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_43(ptr, QueriedObjectId, eQueriedObjectType, eReturnedObjectsType, ppEnum))
    fun Query(QueriedObjectId: CValue<GUID>, eQueriedObjectType: Int, eReturnedObjectsType: Int, ppEnum: CValuesRef<*>?): Int = memScoped { Query(QueriedObjectId, eQueriedObjectType, eReturnedObjectsType, ppEnum?.getPointer(this)) }
    fun IsVolumeSupported(ProviderId: CValue<GUID>, pwszVolumeName: CPointer<*>?, pbSupportedByThisProvider: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_44(ptr, ProviderId, pwszVolumeName, pbSupportedByThisProvider))
    fun IsVolumeSupported(ProviderId: CValue<GUID>, pwszVolumeName: CValuesRef<*>?, pbSupportedByThisProvider: CValuesRef<*>?): Int = memScoped { IsVolumeSupported(ProviderId, pwszVolumeName?.getPointer(this), pbSupportedByThisProvider?.getPointer(this)) }
    fun DisableWriterClasses(rgWriterClassId: CPointer<*>?, cClassId: UInt): Int = checkHresult(abiIVssBackupComponents_45(ptr, rgWriterClassId, cClassId))
    fun DisableWriterClasses(rgWriterClassId: CValuesRef<*>?, cClassId: UInt): Int = memScoped { DisableWriterClasses(rgWriterClassId?.getPointer(this), cClassId) }
    fun EnableWriterClasses(rgWriterClassId: CPointer<*>?, cClassId: UInt): Int = checkHresult(abiIVssBackupComponents_46(ptr, rgWriterClassId, cClassId))
    fun EnableWriterClasses(rgWriterClassId: CValuesRef<*>?, cClassId: UInt): Int = memScoped { EnableWriterClasses(rgWriterClassId?.getPointer(this), cClassId) }
    fun DisableWriterInstances(rgWriterInstanceId: CPointer<*>?, cInstanceId: UInt): Int = checkHresult(abiIVssBackupComponents_47(ptr, rgWriterInstanceId, cInstanceId))
    fun DisableWriterInstances(rgWriterInstanceId: CValuesRef<*>?, cInstanceId: UInt): Int = memScoped { DisableWriterInstances(rgWriterInstanceId?.getPointer(this), cInstanceId) }
    fun ExposeSnapshot(SnapshotId: CValue<GUID>, wszPathFromRoot: CPointer<*>?, lAttributes: Int, wszExpose: CPointer<*>?, pwszExposed: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_48(ptr, SnapshotId, wszPathFromRoot, lAttributes, wszExpose, pwszExposed))
    fun ExposeSnapshot(SnapshotId: CValue<GUID>, wszPathFromRoot: CValuesRef<*>?, lAttributes: Int, wszExpose: CValuesRef<*>?, pwszExposed: CValuesRef<*>?): Int = memScoped { ExposeSnapshot(SnapshotId, wszPathFromRoot?.getPointer(this), lAttributes, wszExpose?.getPointer(this), pwszExposed?.getPointer(this)) }
    fun RevertToSnapshot(SnapshotId: CValue<GUID>, bForceDismount: Int): Int = checkHresult(abiIVssBackupComponents_49(ptr, SnapshotId, bForceDismount))
    fun QueryRevertStatus(pwszVolume: CPointer<*>?, ppAsync: CPointer<*>?): Int = checkHresult(abiIVssBackupComponents_50(ptr, pwszVolume, ppAsync))
    fun QueryRevertStatus(pwszVolume: CValuesRef<*>?, ppAsync: CValuesRef<*>?): Int = memScoped { QueryRevertStatus(pwszVolume?.getPointer(this), ppAsync?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x665c1d5fu, 0xc218u, 0x414du, 0xa05d7fef5f9d5c86uL)
    }
}

interface IVssBackupComponentsImpl {
    fun GetWriterComponentsCount(pcComponents: COpaquePointer?): Int
    fun GetWriterComponents(iWriter: UInt, ppWriter: COpaquePointer?): Int
    fun InitializeForBackup(bstrXML: COpaquePointer?): Int
    fun SetBackupState(bSelectComponents: UByte, bBackupBootableSystemState: UByte, backupType: Int, bPartialFileSupport: UByte): Int
    fun InitializeForRestore(bstrXML: COpaquePointer?): Int
    fun SetRestoreState(restoreType: Int): Int
    fun GatherWriterMetadata(pAsync: COpaquePointer?): Int
    fun GetWriterMetadataCount(pcWriters: COpaquePointer?): Int
    fun GetWriterMetadata(iWriter: UInt, pidInstance: COpaquePointer?, ppMetadata: COpaquePointer?): Int
    fun FreeWriterMetadata(): Int
    fun PrepareForBackup(ppAsync: COpaquePointer?): Int
    fun AbortBackup(): Int
    fun GatherWriterStatus(pAsync: COpaquePointer?): Int
    fun GetWriterStatusCount(pcWriters: COpaquePointer?): Int
    fun FreeWriterStatus(): Int
    fun GetWriterStatus(iWriter: UInt, pidInstance: COpaquePointer?, pidWriter: COpaquePointer?, pbstrWriter: COpaquePointer?, pnStatus: COpaquePointer?, phResultFailure: COpaquePointer?): Int
    fun SaveAsXML(pbstrXML: COpaquePointer?): Int
    fun BackupComplete(ppAsync: COpaquePointer?): Int
    fun PreRestore(ppAsync: COpaquePointer?): Int
    fun PostRestore(ppAsync: COpaquePointer?): Int
    fun SetContext(lContext: Int): Int
    fun StartSnapshotSet(pSnapshotSetId: COpaquePointer?): Int
    fun DoSnapshotSet(ppAsync: COpaquePointer?): Int
    fun ImportSnapshots(ppAsync: COpaquePointer?): Int
    fun DisableWriterClasses(rgWriterClassId: COpaquePointer?, cClassId: UInt): Int
    fun EnableWriterClasses(rgWriterClassId: COpaquePointer?, cClassId: UInt): Int
    fun DisableWriterInstances(rgWriterInstanceId: COpaquePointer?, cInstanceId: UInt): Int
    fun QueryRevertStatus(pwszVolume: COpaquePointer?, ppAsync: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x665c1d5fu, 0xc218u, 0x414du, 0xa05d7fef5f9d5c86uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x665c1d5fu, 0xc218u, 0x414du, 0xa05d7fef5f9d5c86uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsImpl).GetWriterComponentsCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsImpl).GetWriterComponents(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsImpl).InitializeForBackup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UByte, a1: UByte, a2: Int, a3: UByte -> implemented(self) { (it as IVssBackupComponentsImpl).SetBackupState(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsImpl).InitializeForRestore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVssBackupComponentsImpl).SetRestoreState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsImpl).GatherWriterMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsImpl).GetWriterMetadataCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsImpl).GetWriterMetadata(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsImpl).FreeWriterMetadata() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsImpl).PrepareForBackup(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsImpl).AbortBackup() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsImpl).GatherWriterStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsImpl).GetWriterStatusCount(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsImpl).FreeWriterStatus() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsImpl).GetWriterStatus(a0, a1, a2, a3, a4, a5) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsImpl).SaveAsXML(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsImpl).BackupComplete(a0) } },
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsImpl).PreRestore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsImpl).PostRestore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVssBackupComponentsImpl).SetContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsImpl).StartSnapshotSet(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsImpl).DoSnapshotSet(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsImpl).ImportSnapshots(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IVssBackupComponentsImpl).DisableWriterClasses(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IVssBackupComponentsImpl).EnableWriterClasses(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IVssBackupComponentsImpl).DisableWriterInstances(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsImpl).QueryRevertStatus(a0, a1) } },
            ))
        }
    }
}

private fun abiIVssBackupComponentsEx_51(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIVssBackupComponentsEx_52(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: UByte, a5: CValue<GUID>): Int = memScoped { method(self, 52).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, address(a2), address(a3), a4.toInt(), byValue(a5.getPointer(this), sizeOf<GUID>())) }

open class IVssBackupComponentsEx(ptr: COpaquePointer) : IVssBackupComponents(ptr) {
    fun GetWriterMetadataEx(iWriter: UInt, pidInstance: CPointer<*>?, ppMetadata: CPointer<*>?): Int = checkHresult(abiIVssBackupComponentsEx_51(ptr, iWriter, pidInstance, ppMetadata))
    fun GetWriterMetadataEx(iWriter: UInt, pidInstance: CValuesRef<*>?, ppMetadata: CValuesRef<*>?): Int = memScoped { GetWriterMetadataEx(iWriter, pidInstance?.getPointer(this), ppMetadata?.getPointer(this)) }
    fun SetSelectedForRestoreEx(writerId: CValue<GUID>, ct: Int, wszLogicalPath: CPointer<*>?, wszComponentName: CPointer<*>?, bSelectedForRestore: UByte, instanceId: CValue<GUID>): Int = checkHresult(abiIVssBackupComponentsEx_52(ptr, writerId, ct, wszLogicalPath, wszComponentName, bSelectedForRestore, instanceId))
    fun SetSelectedForRestoreEx(writerId: CValue<GUID>, ct: Int, wszLogicalPath: CValuesRef<*>?, wszComponentName: CValuesRef<*>?, bSelectedForRestore: UByte, instanceId: CValue<GUID>): Int = memScoped { SetSelectedForRestoreEx(writerId, ct, wszLogicalPath?.getPointer(this), wszComponentName?.getPointer(this), bSelectedForRestore, instanceId) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x963f03adu, 0x9e4cu, 0x4a34u, 0xac15e4b6174e5036uL)
    }
}

interface IVssBackupComponentsExImpl : IVssBackupComponentsImpl {
    fun GetWriterMetadataEx(iWriter: UInt, pidInstance: COpaquePointer?, ppMetadata: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x963f03adu, 0x9e4cu, 0x4a34u, 0xac15e4b6174e5036uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x963f03adu, 0x9e4cu, 0x4a34u, 0xac15e4b6174e5036uL), guidOf(0x665c1d5fu, 0xc218u, 0x414du, 0xa05d7fef5f9d5c86uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsExImpl).GetWriterComponentsCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsExImpl).GetWriterComponents(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsExImpl).InitializeForBackup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UByte, a1: UByte, a2: Int, a3: UByte -> implemented(self) { (it as IVssBackupComponentsExImpl).SetBackupState(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsExImpl).InitializeForRestore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVssBackupComponentsExImpl).SetRestoreState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsExImpl).GatherWriterMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsExImpl).GetWriterMetadataCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsExImpl).GetWriterMetadata(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsExImpl).FreeWriterMetadata() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsExImpl).PrepareForBackup(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsExImpl).AbortBackup() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsExImpl).GatherWriterStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsExImpl).GetWriterStatusCount(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsExImpl).FreeWriterStatus() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsExImpl).GetWriterStatus(a0, a1, a2, a3, a4, a5) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsExImpl).SaveAsXML(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsExImpl).BackupComplete(a0) } },
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsExImpl).PreRestore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsExImpl).PostRestore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVssBackupComponentsExImpl).SetContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsExImpl).StartSnapshotSet(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsExImpl).DoSnapshotSet(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsExImpl).ImportSnapshots(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IVssBackupComponentsExImpl).DisableWriterClasses(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IVssBackupComponentsExImpl).EnableWriterClasses(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IVssBackupComponentsExImpl).DisableWriterInstances(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsExImpl).QueryRevertStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsExImpl).GetWriterMetadataEx(a0, a1, a2) } },
                null,
            ))
        }
    }
}

private fun abiIVssBackupComponentsEx2_53(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIVssBackupComponentsEx2_54(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: UByte): Int = memScoped { method(self, 54).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, address(a2), address(a3), a4.toInt()) }

private fun abiIVssBackupComponentsEx2_55(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int, a5: CPointer<*>?): Int = memScoped { method(self, 55).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, address(a2), address(a3), a4, address(a5)) }

private fun abiIVssBackupComponentsEx2_56(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = memScoped { method(self, 56).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, address(a2), address(a3), address(a4)) }

private fun abiIVssBackupComponentsEx2_57(self: COpaquePointer?, a0: CValue<GUID>, a1: UInt, a2: CPointer<*>?): Int = memScoped { method(self, 57).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1.toInt(), address(a2)) }

private fun abiIVssBackupComponentsEx2_58(self: COpaquePointer?, a0: CValue<GUID>, a1: UInt, a2: CPointer<*>?): Int = memScoped { method(self, 58).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1.toInt(), address(a2)) }

private fun abiIVssBackupComponentsEx2_59(self: COpaquePointer?, a0: CValue<GUID>, a1: UInt, a2: CPointer<*>?): Int = memScoped { method(self, 59).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1.toInt(), address(a2)) }

open class IVssBackupComponentsEx2(ptr: COpaquePointer) : IVssBackupComponentsEx(ptr) {
    fun UnexposeSnapshot(snapshotId: CValue<GUID>): Int = checkHresult(abiIVssBackupComponentsEx2_53(ptr, snapshotId))
    fun SetAuthoritativeRestore(writerId: CValue<GUID>, ct: Int, wszLogicalPath: CPointer<*>?, wszComponentName: CPointer<*>?, bAuth: UByte): Int = checkHresult(abiIVssBackupComponentsEx2_54(ptr, writerId, ct, wszLogicalPath, wszComponentName, bAuth))
    fun SetAuthoritativeRestore(writerId: CValue<GUID>, ct: Int, wszLogicalPath: CValuesRef<*>?, wszComponentName: CValuesRef<*>?, bAuth: UByte): Int = memScoped { SetAuthoritativeRestore(writerId, ct, wszLogicalPath?.getPointer(this), wszComponentName?.getPointer(this), bAuth) }
    fun SetRollForward(writerId: CValue<GUID>, ct: Int, wszLogicalPath: CPointer<*>?, wszComponentName: CPointer<*>?, rollType: Int, wszRollForwardPoint: CPointer<*>?): Int = checkHresult(abiIVssBackupComponentsEx2_55(ptr, writerId, ct, wszLogicalPath, wszComponentName, rollType, wszRollForwardPoint))
    fun SetRollForward(writerId: CValue<GUID>, ct: Int, wszLogicalPath: CValuesRef<*>?, wszComponentName: CValuesRef<*>?, rollType: Int, wszRollForwardPoint: CValuesRef<*>?): Int = memScoped { SetRollForward(writerId, ct, wszLogicalPath?.getPointer(this), wszComponentName?.getPointer(this), rollType, wszRollForwardPoint?.getPointer(this)) }
    fun SetRestoreName(writerId: CValue<GUID>, ct: Int, wszLogicalPath: CPointer<*>?, wszComponentName: CPointer<*>?, wszRestoreName: CPointer<*>?): Int = checkHresult(abiIVssBackupComponentsEx2_56(ptr, writerId, ct, wszLogicalPath, wszComponentName, wszRestoreName))
    fun SetRestoreName(writerId: CValue<GUID>, ct: Int, wszLogicalPath: CValuesRef<*>?, wszComponentName: CValuesRef<*>?, wszRestoreName: CValuesRef<*>?): Int = memScoped { SetRestoreName(writerId, ct, wszLogicalPath?.getPointer(this), wszComponentName?.getPointer(this), wszRestoreName?.getPointer(this)) }
    fun BreakSnapshotSetEx(SnapshotSetID: CValue<GUID>, dwBreakFlags: UInt, ppAsync: CPointer<*>?): Int = checkHresult(abiIVssBackupComponentsEx2_57(ptr, SnapshotSetID, dwBreakFlags, ppAsync))
    fun BreakSnapshotSetEx(SnapshotSetID: CValue<GUID>, dwBreakFlags: UInt, ppAsync: CValuesRef<*>?): Int = memScoped { BreakSnapshotSetEx(SnapshotSetID, dwBreakFlags, ppAsync?.getPointer(this)) }
    fun PreFastRecovery(SnapshotSetID: CValue<GUID>, dwPreFastRecoveryFlags: UInt, ppAsync: CPointer<*>?): Int = checkHresult(abiIVssBackupComponentsEx2_58(ptr, SnapshotSetID, dwPreFastRecoveryFlags, ppAsync))
    fun PreFastRecovery(SnapshotSetID: CValue<GUID>, dwPreFastRecoveryFlags: UInt, ppAsync: CValuesRef<*>?): Int = memScoped { PreFastRecovery(SnapshotSetID, dwPreFastRecoveryFlags, ppAsync?.getPointer(this)) }
    fun FastRecovery(SnapshotSetID: CValue<GUID>, dwFastRecoveryFlags: UInt, ppAsync: CPointer<*>?): Int = checkHresult(abiIVssBackupComponentsEx2_59(ptr, SnapshotSetID, dwFastRecoveryFlags, ppAsync))
    fun FastRecovery(SnapshotSetID: CValue<GUID>, dwFastRecoveryFlags: UInt, ppAsync: CValuesRef<*>?): Int = memScoped { FastRecovery(SnapshotSetID, dwFastRecoveryFlags, ppAsync?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xacfe2b3au, 0x22c9u, 0x4ef8u, 0xbd032f9ca230084euL)
    }
}

interface IVssBackupComponentsEx2Impl : IVssBackupComponentsExImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xacfe2b3au, 0x22c9u, 0x4ef8u, 0xbd032f9ca230084euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xacfe2b3au, 0x22c9u, 0x4ef8u, 0xbd032f9ca230084euL), guidOf(0x963f03adu, 0x9e4cu, 0x4a34u, 0xac15e4b6174e5036uL), guidOf(0x665c1d5fu, 0xc218u, 0x414du, 0xa05d7fef5f9d5c86uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx2Impl).GetWriterComponentsCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx2Impl).GetWriterComponents(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx2Impl).InitializeForBackup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UByte, a1: UByte, a2: Int, a3: UByte -> implemented(self) { (it as IVssBackupComponentsEx2Impl).SetBackupState(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx2Impl).InitializeForRestore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVssBackupComponentsEx2Impl).SetRestoreState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx2Impl).GatherWriterMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx2Impl).GetWriterMetadataCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx2Impl).GetWriterMetadata(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx2Impl).FreeWriterMetadata() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx2Impl).PrepareForBackup(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx2Impl).AbortBackup() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx2Impl).GatherWriterStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx2Impl).GetWriterStatusCount(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx2Impl).FreeWriterStatus() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx2Impl).GetWriterStatus(a0, a1, a2, a3, a4, a5) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx2Impl).SaveAsXML(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx2Impl).BackupComplete(a0) } },
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx2Impl).PreRestore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx2Impl).PostRestore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVssBackupComponentsEx2Impl).SetContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx2Impl).StartSnapshotSet(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx2Impl).DoSnapshotSet(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx2Impl).ImportSnapshots(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IVssBackupComponentsEx2Impl).DisableWriterClasses(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IVssBackupComponentsEx2Impl).EnableWriterClasses(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IVssBackupComponentsEx2Impl).DisableWriterInstances(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx2Impl).QueryRevertStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx2Impl).GetWriterMetadataEx(a0, a1, a2) } },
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

private fun abiIVssBackupComponentsEx3_60(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7))

private fun abiIVssBackupComponentsEx3_61(self: COpaquePointer?, a0: CValue<GUID>, a1: UInt, a2: CPointer<*>?): Int = memScoped { method(self, 61).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1.toInt(), address(a2)) }

private fun abiIVssBackupComponentsEx3_62(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVssBackupComponentsEx3_63(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 63).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVssBackupComponentsEx3(ptr: COpaquePointer) : IVssBackupComponentsEx2(ptr) {
    fun GetWriterStatusEx(iWriter: UInt, pidInstance: CPointer<*>?, pidWriter: CPointer<*>?, pbstrWriter: CPointer<*>?, pnStatus: CPointer<*>?, phrFailureWriter: CPointer<*>?, phrApplication: CPointer<*>?, pbstrApplicationMessage: CPointer<*>?): Int = checkHresult(abiIVssBackupComponentsEx3_60(ptr, iWriter, pidInstance, pidWriter, pbstrWriter, pnStatus, phrFailureWriter, phrApplication, pbstrApplicationMessage))
    fun GetWriterStatusEx(iWriter: UInt, pidInstance: CValuesRef<*>?, pidWriter: CValuesRef<*>?, pbstrWriter: CValuesRef<*>?, pnStatus: CValuesRef<*>?, phrFailureWriter: CValuesRef<*>?, phrApplication: CValuesRef<*>?, pbstrApplicationMessage: CValuesRef<*>?): Int = memScoped { GetWriterStatusEx(iWriter, pidInstance?.getPointer(this), pidWriter?.getPointer(this), pbstrWriter?.getPointer(this), pnStatus?.getPointer(this), phrFailureWriter?.getPointer(this), phrApplication?.getPointer(this), pbstrApplicationMessage?.getPointer(this)) }
    fun AddSnapshotToRecoverySet(snapshotId: CValue<GUID>, dwFlags: UInt, pwszDestinationVolume: CPointer<*>?): Int = checkHresult(abiIVssBackupComponentsEx3_61(ptr, snapshotId, dwFlags, pwszDestinationVolume))
    fun AddSnapshotToRecoverySet(snapshotId: CValue<GUID>, dwFlags: UInt, pwszDestinationVolume: CValuesRef<*>?): Int = memScoped { AddSnapshotToRecoverySet(snapshotId, dwFlags, pwszDestinationVolume?.getPointer(this)) }
    fun RecoverSet(dwFlags: UInt, ppAsync: CPointer<*>?): Int = checkHresult(abiIVssBackupComponentsEx3_62(ptr, dwFlags, ppAsync))
    fun RecoverSet(dwFlags: UInt, ppAsync: CValuesRef<*>?): Int = memScoped { RecoverSet(dwFlags, ppAsync?.getPointer(this)) }
    fun GetSessionId(idSession: CPointer<*>?): Int = checkHresult(abiIVssBackupComponentsEx3_63(ptr, idSession))
    fun GetSessionId(idSession: CValuesRef<*>?): Int = memScoped { GetSessionId(idSession?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc191bfbcu, 0xb602u, 0x4675u, 0x8bd167d642f529d5uL)
    }
}

interface IVssBackupComponentsEx3Impl : IVssBackupComponentsEx2Impl {
    fun GetWriterStatusEx(iWriter: UInt, pidInstance: COpaquePointer?, pidWriter: COpaquePointer?, pbstrWriter: COpaquePointer?, pnStatus: COpaquePointer?, phrFailureWriter: COpaquePointer?, phrApplication: COpaquePointer?, pbstrApplicationMessage: COpaquePointer?): Int
    fun RecoverSet(dwFlags: UInt, ppAsync: COpaquePointer?): Int
    fun GetSessionId(idSession: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc191bfbcu, 0xb602u, 0x4675u, 0x8bd167d642f529d5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc191bfbcu, 0xb602u, 0x4675u, 0x8bd167d642f529d5uL), guidOf(0xacfe2b3au, 0x22c9u, 0x4ef8u, 0xbd032f9ca230084euL), guidOf(0x963f03adu, 0x9e4cu, 0x4a34u, 0xac15e4b6174e5036uL), guidOf(0x665c1d5fu, 0xc218u, 0x414du, 0xa05d7fef5f9d5c86uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx3Impl).GetWriterComponentsCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx3Impl).GetWriterComponents(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx3Impl).InitializeForBackup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UByte, a1: UByte, a2: Int, a3: UByte -> implemented(self) { (it as IVssBackupComponentsEx3Impl).SetBackupState(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx3Impl).InitializeForRestore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVssBackupComponentsEx3Impl).SetRestoreState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx3Impl).GatherWriterMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx3Impl).GetWriterMetadataCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx3Impl).GetWriterMetadata(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx3Impl).FreeWriterMetadata() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx3Impl).PrepareForBackup(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx3Impl).AbortBackup() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx3Impl).GatherWriterStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx3Impl).GetWriterStatusCount(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx3Impl).FreeWriterStatus() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx3Impl).GetWriterStatus(a0, a1, a2, a3, a4, a5) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx3Impl).SaveAsXML(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx3Impl).BackupComplete(a0) } },
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx3Impl).PreRestore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx3Impl).PostRestore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVssBackupComponentsEx3Impl).SetContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx3Impl).StartSnapshotSet(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx3Impl).DoSnapshotSet(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx3Impl).ImportSnapshots(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IVssBackupComponentsEx3Impl).DisableWriterClasses(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IVssBackupComponentsEx3Impl).EnableWriterClasses(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IVssBackupComponentsEx3Impl).DisableWriterInstances(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx3Impl).QueryRevertStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx3Impl).GetWriterMetadataEx(a0, a1, a2) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx3Impl).GetWriterStatusEx(a0, a1, a2, a3, a4, a5, a6, a7) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx3Impl).RecoverSet(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx3Impl).GetSessionId(a0) } },
            ))
        }
    }
}

private fun abiIVssBackupComponentsEx4_64(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int): Int = method(self, 64).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3)

open class IVssBackupComponentsEx4(ptr: COpaquePointer) : IVssBackupComponentsEx3(ptr) {
    fun GetRootAndLogicalPrefixPaths(pwszFilePath: CPointer<*>?, ppwszRootPath: CPointer<*>?, ppwszLogicalPrefix: CPointer<*>?, bNormalizeFQDNforRootPath: Int): Int = checkHresult(abiIVssBackupComponentsEx4_64(ptr, pwszFilePath, ppwszRootPath, ppwszLogicalPrefix, bNormalizeFQDNforRootPath))
    fun GetRootAndLogicalPrefixPaths(pwszFilePath: CValuesRef<*>?, ppwszRootPath: CValuesRef<*>?, ppwszLogicalPrefix: CValuesRef<*>?, bNormalizeFQDNforRootPath: Int): Int = memScoped { GetRootAndLogicalPrefixPaths(pwszFilePath?.getPointer(this), ppwszRootPath?.getPointer(this), ppwszLogicalPrefix?.getPointer(this), bNormalizeFQDNforRootPath) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf434c2fdu, 0xb553u, 0x4961u, 0xa9f9a8e90b673e53uL)
    }
}

interface IVssBackupComponentsEx4Impl : IVssBackupComponentsEx3Impl {
    fun GetRootAndLogicalPrefixPaths(pwszFilePath: COpaquePointer?, ppwszRootPath: COpaquePointer?, ppwszLogicalPrefix: COpaquePointer?, bNormalizeFQDNforRootPath: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf434c2fdu, 0xb553u, 0x4961u, 0xa9f9a8e90b673e53uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf434c2fdu, 0xb553u, 0x4961u, 0xa9f9a8e90b673e53uL), guidOf(0xc191bfbcu, 0xb602u, 0x4675u, 0x8bd167d642f529d5uL), guidOf(0xacfe2b3au, 0x22c9u, 0x4ef8u, 0xbd032f9ca230084euL), guidOf(0x963f03adu, 0x9e4cu, 0x4a34u, 0xac15e4b6174e5036uL), guidOf(0x665c1d5fu, 0xc218u, 0x414du, 0xa05d7fef5f9d5c86uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx4Impl).GetWriterComponentsCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx4Impl).GetWriterComponents(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx4Impl).InitializeForBackup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UByte, a1: UByte, a2: Int, a3: UByte -> implemented(self) { (it as IVssBackupComponentsEx4Impl).SetBackupState(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx4Impl).InitializeForRestore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVssBackupComponentsEx4Impl).SetRestoreState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx4Impl).GatherWriterMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx4Impl).GetWriterMetadataCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx4Impl).GetWriterMetadata(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx4Impl).FreeWriterMetadata() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx4Impl).PrepareForBackup(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx4Impl).AbortBackup() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx4Impl).GatherWriterStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx4Impl).GetWriterStatusCount(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx4Impl).FreeWriterStatus() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx4Impl).GetWriterStatus(a0, a1, a2, a3, a4, a5) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx4Impl).SaveAsXML(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx4Impl).BackupComplete(a0) } },
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx4Impl).PreRestore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx4Impl).PostRestore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVssBackupComponentsEx4Impl).SetContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx4Impl).StartSnapshotSet(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx4Impl).DoSnapshotSet(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx4Impl).ImportSnapshots(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IVssBackupComponentsEx4Impl).DisableWriterClasses(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IVssBackupComponentsEx4Impl).EnableWriterClasses(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IVssBackupComponentsEx4Impl).DisableWriterInstances(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx4Impl).QueryRevertStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx4Impl).GetWriterMetadataEx(a0, a1, a2) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx4Impl).GetWriterStatusEx(a0, a1, a2, a3, a4, a5, a6, a7) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx4Impl).RecoverSet(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssBackupComponentsEx4Impl).GetSessionId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IVssBackupComponentsEx4Impl).GetRootAndLogicalPrefixPaths(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIVssComponent_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponent_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponent_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponent_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponent_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVssComponent_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponent_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponent_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIVssComponent_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponent_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

private fun abiIVssComponent_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponent_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponent_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponent_17(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVssComponent_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIVssComponent_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponent_20(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6))

private fun abiIVssComponent_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponent_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponent_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVssComponent_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponent_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponent_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponent_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponent_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponent_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponent_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponent_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponent_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponent_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponent_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponent_35(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIVssComponent_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponent_37(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CValue<platform.windows.FILETIME>): Int = memScoped { method(self, 37).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, byValue(a3.getPointer(this), sizeOf<platform.windows.FILETIME>())) }

private fun abiIVssComponent_38(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIVssComponent_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponent_40(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), address(a5))

open class IVssComponent(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetLogicalPath(pbstrPath: CPointer<*>?): Int = checkHresult(abiIVssComponent_3(ptr, pbstrPath))
    fun GetLogicalPath(pbstrPath: CValuesRef<*>?): Int = memScoped { GetLogicalPath(pbstrPath?.getPointer(this)) }
    fun GetComponentType(pct: CPointer<*>?): Int = checkHresult(abiIVssComponent_4(ptr, pct))
    fun GetComponentType(pct: CValuesRef<*>?): Int = memScoped { GetComponentType(pct?.getPointer(this)) }
    fun GetComponentName(pbstrName: CPointer<*>?): Int = checkHresult(abiIVssComponent_5(ptr, pbstrName))
    fun GetComponentName(pbstrName: CValuesRef<*>?): Int = memScoped { GetComponentName(pbstrName?.getPointer(this)) }
    fun GetBackupSucceeded(pbSucceeded: CPointer<*>?): Int = checkHresult(abiIVssComponent_6(ptr, pbSucceeded))
    fun GetBackupSucceeded(pbSucceeded: CValuesRef<*>?): Int = memScoped { GetBackupSucceeded(pbSucceeded?.getPointer(this)) }
    fun GetAlternateLocationMappingCount(pcMappings: CPointer<*>?): Int = checkHresult(abiIVssComponent_7(ptr, pcMappings))
    fun GetAlternateLocationMappingCount(pcMappings: CValuesRef<*>?): Int = memScoped { GetAlternateLocationMappingCount(pcMappings?.getPointer(this)) }
    fun GetAlternateLocationMapping(iMapping: UInt, ppFiledesc: CPointer<*>?): Int = checkHresult(abiIVssComponent_8(ptr, iMapping, ppFiledesc))
    fun GetAlternateLocationMapping(iMapping: UInt, ppFiledesc: CValuesRef<*>?): Int = memScoped { GetAlternateLocationMapping(iMapping, ppFiledesc?.getPointer(this)) }
    fun SetBackupMetadata(wszData: CPointer<*>?): Int = checkHresult(abiIVssComponent_9(ptr, wszData))
    fun SetBackupMetadata(wszData: CValuesRef<*>?): Int = memScoped { SetBackupMetadata(wszData?.getPointer(this)) }
    fun GetBackupMetadata(pbstrData: CPointer<*>?): Int = checkHresult(abiIVssComponent_10(ptr, pbstrData))
    fun GetBackupMetadata(pbstrData: CValuesRef<*>?): Int = memScoped { GetBackupMetadata(pbstrData?.getPointer(this)) }
    fun AddPartialFile(wszPath: CPointer<*>?, wszFilename: CPointer<*>?, wszRanges: CPointer<*>?, wszMetadata: CPointer<*>?): Int = checkHresult(abiIVssComponent_11(ptr, wszPath, wszFilename, wszRanges, wszMetadata))
    fun AddPartialFile(wszPath: CValuesRef<*>?, wszFilename: CValuesRef<*>?, wszRanges: CValuesRef<*>?, wszMetadata: CValuesRef<*>?): Int = memScoped { AddPartialFile(wszPath?.getPointer(this), wszFilename?.getPointer(this), wszRanges?.getPointer(this), wszMetadata?.getPointer(this)) }
    fun GetPartialFileCount(pcPartialFiles: CPointer<*>?): Int = checkHresult(abiIVssComponent_12(ptr, pcPartialFiles))
    fun GetPartialFileCount(pcPartialFiles: CValuesRef<*>?): Int = memScoped { GetPartialFileCount(pcPartialFiles?.getPointer(this)) }
    fun GetPartialFile(iPartialFile: UInt, pbstrPath: CPointer<*>?, pbstrFilename: CPointer<*>?, pbstrRange: CPointer<*>?, pbstrMetadata: CPointer<*>?): Int = checkHresult(abiIVssComponent_13(ptr, iPartialFile, pbstrPath, pbstrFilename, pbstrRange, pbstrMetadata))
    fun GetPartialFile(iPartialFile: UInt, pbstrPath: CValuesRef<*>?, pbstrFilename: CValuesRef<*>?, pbstrRange: CValuesRef<*>?, pbstrMetadata: CValuesRef<*>?): Int = memScoped { GetPartialFile(iPartialFile, pbstrPath?.getPointer(this), pbstrFilename?.getPointer(this), pbstrRange?.getPointer(this), pbstrMetadata?.getPointer(this)) }
    fun IsSelectedForRestore(pbSelectedForRestore: CPointer<*>?): Int = checkHresult(abiIVssComponent_14(ptr, pbSelectedForRestore))
    fun IsSelectedForRestore(pbSelectedForRestore: CValuesRef<*>?): Int = memScoped { IsSelectedForRestore(pbSelectedForRestore?.getPointer(this)) }
    fun GetAdditionalRestores(pbAdditionalRestores: CPointer<*>?): Int = checkHresult(abiIVssComponent_15(ptr, pbAdditionalRestores))
    fun GetAdditionalRestores(pbAdditionalRestores: CValuesRef<*>?): Int = memScoped { GetAdditionalRestores(pbAdditionalRestores?.getPointer(this)) }
    fun GetNewTargetCount(pcNewTarget: CPointer<*>?): Int = checkHresult(abiIVssComponent_16(ptr, pcNewTarget))
    fun GetNewTargetCount(pcNewTarget: CValuesRef<*>?): Int = memScoped { GetNewTargetCount(pcNewTarget?.getPointer(this)) }
    fun GetNewTarget(iNewTarget: UInt, ppFiledesc: CPointer<*>?): Int = checkHresult(abiIVssComponent_17(ptr, iNewTarget, ppFiledesc))
    fun GetNewTarget(iNewTarget: UInt, ppFiledesc: CValuesRef<*>?): Int = memScoped { GetNewTarget(iNewTarget, ppFiledesc?.getPointer(this)) }
    fun AddDirectedTarget(wszSourcePath: CPointer<*>?, wszSourceFilename: CPointer<*>?, wszSourceRangeList: CPointer<*>?, wszDestinationPath: CPointer<*>?, wszDestinationFilename: CPointer<*>?, wszDestinationRangeList: CPointer<*>?): Int = checkHresult(abiIVssComponent_18(ptr, wszSourcePath, wszSourceFilename, wszSourceRangeList, wszDestinationPath, wszDestinationFilename, wszDestinationRangeList))
    fun AddDirectedTarget(wszSourcePath: CValuesRef<*>?, wszSourceFilename: CValuesRef<*>?, wszSourceRangeList: CValuesRef<*>?, wszDestinationPath: CValuesRef<*>?, wszDestinationFilename: CValuesRef<*>?, wszDestinationRangeList: CValuesRef<*>?): Int = memScoped { AddDirectedTarget(wszSourcePath?.getPointer(this), wszSourceFilename?.getPointer(this), wszSourceRangeList?.getPointer(this), wszDestinationPath?.getPointer(this), wszDestinationFilename?.getPointer(this), wszDestinationRangeList?.getPointer(this)) }
    fun GetDirectedTargetCount(pcDirectedTarget: CPointer<*>?): Int = checkHresult(abiIVssComponent_19(ptr, pcDirectedTarget))
    fun GetDirectedTargetCount(pcDirectedTarget: CValuesRef<*>?): Int = memScoped { GetDirectedTargetCount(pcDirectedTarget?.getPointer(this)) }
    fun GetDirectedTarget(iDirectedTarget: UInt, pbstrSourcePath: CPointer<*>?, pbstrSourceFileName: CPointer<*>?, pbstrSourceRangeList: CPointer<*>?, pbstrDestinationPath: CPointer<*>?, pbstrDestinationFilename: CPointer<*>?, pbstrDestinationRangeList: CPointer<*>?): Int = checkHresult(abiIVssComponent_20(ptr, iDirectedTarget, pbstrSourcePath, pbstrSourceFileName, pbstrSourceRangeList, pbstrDestinationPath, pbstrDestinationFilename, pbstrDestinationRangeList))
    fun GetDirectedTarget(iDirectedTarget: UInt, pbstrSourcePath: CValuesRef<*>?, pbstrSourceFileName: CValuesRef<*>?, pbstrSourceRangeList: CValuesRef<*>?, pbstrDestinationPath: CValuesRef<*>?, pbstrDestinationFilename: CValuesRef<*>?, pbstrDestinationRangeList: CValuesRef<*>?): Int = memScoped { GetDirectedTarget(iDirectedTarget, pbstrSourcePath?.getPointer(this), pbstrSourceFileName?.getPointer(this), pbstrSourceRangeList?.getPointer(this), pbstrDestinationPath?.getPointer(this), pbstrDestinationFilename?.getPointer(this), pbstrDestinationRangeList?.getPointer(this)) }
    fun SetRestoreMetadata(wszRestoreMetadata: CPointer<*>?): Int = checkHresult(abiIVssComponent_21(ptr, wszRestoreMetadata))
    fun SetRestoreMetadata(wszRestoreMetadata: CValuesRef<*>?): Int = memScoped { SetRestoreMetadata(wszRestoreMetadata?.getPointer(this)) }
    fun GetRestoreMetadata(pbstrRestoreMetadata: CPointer<*>?): Int = checkHresult(abiIVssComponent_22(ptr, pbstrRestoreMetadata))
    fun GetRestoreMetadata(pbstrRestoreMetadata: CValuesRef<*>?): Int = memScoped { GetRestoreMetadata(pbstrRestoreMetadata?.getPointer(this)) }
    fun SetRestoreTarget(target: Int): Int = checkHresult(abiIVssComponent_23(ptr, target))
    fun GetRestoreTarget(pTarget: CPointer<*>?): Int = checkHresult(abiIVssComponent_24(ptr, pTarget))
    fun GetRestoreTarget(pTarget: CValuesRef<*>?): Int = memScoped { GetRestoreTarget(pTarget?.getPointer(this)) }
    fun SetPreRestoreFailureMsg(wszPreRestoreFailureMsg: CPointer<*>?): Int = checkHresult(abiIVssComponent_25(ptr, wszPreRestoreFailureMsg))
    fun SetPreRestoreFailureMsg(wszPreRestoreFailureMsg: CValuesRef<*>?): Int = memScoped { SetPreRestoreFailureMsg(wszPreRestoreFailureMsg?.getPointer(this)) }
    fun GetPreRestoreFailureMsg(pbstrPreRestoreFailureMsg: CPointer<*>?): Int = checkHresult(abiIVssComponent_26(ptr, pbstrPreRestoreFailureMsg))
    fun GetPreRestoreFailureMsg(pbstrPreRestoreFailureMsg: CValuesRef<*>?): Int = memScoped { GetPreRestoreFailureMsg(pbstrPreRestoreFailureMsg?.getPointer(this)) }
    fun SetPostRestoreFailureMsg(wszPostRestoreFailureMsg: CPointer<*>?): Int = checkHresult(abiIVssComponent_27(ptr, wszPostRestoreFailureMsg))
    fun SetPostRestoreFailureMsg(wszPostRestoreFailureMsg: CValuesRef<*>?): Int = memScoped { SetPostRestoreFailureMsg(wszPostRestoreFailureMsg?.getPointer(this)) }
    fun GetPostRestoreFailureMsg(pbstrPostRestoreFailureMsg: CPointer<*>?): Int = checkHresult(abiIVssComponent_28(ptr, pbstrPostRestoreFailureMsg))
    fun GetPostRestoreFailureMsg(pbstrPostRestoreFailureMsg: CValuesRef<*>?): Int = memScoped { GetPostRestoreFailureMsg(pbstrPostRestoreFailureMsg?.getPointer(this)) }
    fun SetBackupStamp(wszBackupStamp: CPointer<*>?): Int = checkHresult(abiIVssComponent_29(ptr, wszBackupStamp))
    fun SetBackupStamp(wszBackupStamp: CValuesRef<*>?): Int = memScoped { SetBackupStamp(wszBackupStamp?.getPointer(this)) }
    fun GetBackupStamp(pbstrBackupStamp: CPointer<*>?): Int = checkHresult(abiIVssComponent_30(ptr, pbstrBackupStamp))
    fun GetBackupStamp(pbstrBackupStamp: CValuesRef<*>?): Int = memScoped { GetBackupStamp(pbstrBackupStamp?.getPointer(this)) }
    fun GetPreviousBackupStamp(pbstrBackupStamp: CPointer<*>?): Int = checkHresult(abiIVssComponent_31(ptr, pbstrBackupStamp))
    fun GetPreviousBackupStamp(pbstrBackupStamp: CValuesRef<*>?): Int = memScoped { GetPreviousBackupStamp(pbstrBackupStamp?.getPointer(this)) }
    fun GetBackupOptions(pbstrBackupOptions: CPointer<*>?): Int = checkHresult(abiIVssComponent_32(ptr, pbstrBackupOptions))
    fun GetBackupOptions(pbstrBackupOptions: CValuesRef<*>?): Int = memScoped { GetBackupOptions(pbstrBackupOptions?.getPointer(this)) }
    fun GetRestoreOptions(pbstrRestoreOptions: CPointer<*>?): Int = checkHresult(abiIVssComponent_33(ptr, pbstrRestoreOptions))
    fun GetRestoreOptions(pbstrRestoreOptions: CValuesRef<*>?): Int = memScoped { GetRestoreOptions(pbstrRestoreOptions?.getPointer(this)) }
    fun GetRestoreSubcomponentCount(pcRestoreSubcomponent: CPointer<*>?): Int = checkHresult(abiIVssComponent_34(ptr, pcRestoreSubcomponent))
    fun GetRestoreSubcomponentCount(pcRestoreSubcomponent: CValuesRef<*>?): Int = memScoped { GetRestoreSubcomponentCount(pcRestoreSubcomponent?.getPointer(this)) }
    fun GetRestoreSubcomponent(iComponent: UInt, pbstrLogicalPath: CPointer<*>?, pbstrComponentName: CPointer<*>?, pbRepair: CPointer<*>?): Int = checkHresult(abiIVssComponent_35(ptr, iComponent, pbstrLogicalPath, pbstrComponentName, pbRepair))
    fun GetRestoreSubcomponent(iComponent: UInt, pbstrLogicalPath: CValuesRef<*>?, pbstrComponentName: CValuesRef<*>?, pbRepair: CValuesRef<*>?): Int = memScoped { GetRestoreSubcomponent(iComponent, pbstrLogicalPath?.getPointer(this), pbstrComponentName?.getPointer(this), pbRepair?.getPointer(this)) }
    fun GetFileRestoreStatus(pStatus: CPointer<*>?): Int = checkHresult(abiIVssComponent_36(ptr, pStatus))
    fun GetFileRestoreStatus(pStatus: CValuesRef<*>?): Int = memScoped { GetFileRestoreStatus(pStatus?.getPointer(this)) }
    fun AddDifferencedFilesByLastModifyTime(wszPath: CPointer<*>?, wszFilespec: CPointer<*>?, bRecursive: Int, ftLastModifyTime: CValue<platform.windows.FILETIME>): Int = checkHresult(abiIVssComponent_37(ptr, wszPath, wszFilespec, bRecursive, ftLastModifyTime))
    fun AddDifferencedFilesByLastModifyTime(wszPath: CValuesRef<*>?, wszFilespec: CValuesRef<*>?, bRecursive: Int, ftLastModifyTime: CValue<platform.windows.FILETIME>): Int = memScoped { AddDifferencedFilesByLastModifyTime(wszPath?.getPointer(this), wszFilespec?.getPointer(this), bRecursive, ftLastModifyTime) }
    fun AddDifferencedFilesByLastModifyLSN(wszPath: CPointer<*>?, wszFilespec: CPointer<*>?, bRecursive: Int, bstrLsnString: CPointer<*>?): Int = checkHresult(abiIVssComponent_38(ptr, wszPath, wszFilespec, bRecursive, bstrLsnString))
    fun AddDifferencedFilesByLastModifyLSN(wszPath: CValuesRef<*>?, wszFilespec: CValuesRef<*>?, bRecursive: Int, bstrLsnString: CValuesRef<*>?): Int = memScoped { AddDifferencedFilesByLastModifyLSN(wszPath?.getPointer(this), wszFilespec?.getPointer(this), bRecursive, bstrLsnString?.getPointer(this)) }
    fun GetDifferencedFilesCount(pcDifferencedFiles: CPointer<*>?): Int = checkHresult(abiIVssComponent_39(ptr, pcDifferencedFiles))
    fun GetDifferencedFilesCount(pcDifferencedFiles: CValuesRef<*>?): Int = memScoped { GetDifferencedFilesCount(pcDifferencedFiles?.getPointer(this)) }
    fun GetDifferencedFile(iDifferencedFile: UInt, pbstrPath: CPointer<*>?, pbstrFilespec: CPointer<*>?, pbRecursive: CPointer<*>?, pbstrLsnString: CPointer<*>?, pftLastModifyTime: CPointer<*>?): Int = checkHresult(abiIVssComponent_40(ptr, iDifferencedFile, pbstrPath, pbstrFilespec, pbRecursive, pbstrLsnString, pftLastModifyTime))
    fun GetDifferencedFile(iDifferencedFile: UInt, pbstrPath: CValuesRef<*>?, pbstrFilespec: CValuesRef<*>?, pbRecursive: CValuesRef<*>?, pbstrLsnString: CValuesRef<*>?, pftLastModifyTime: CValuesRef<*>?): Int = memScoped { GetDifferencedFile(iDifferencedFile, pbstrPath?.getPointer(this), pbstrFilespec?.getPointer(this), pbRecursive?.getPointer(this), pbstrLsnString?.getPointer(this), pftLastModifyTime?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2c72c96u, 0xc121u, 0x4518u, 0xb627e5a93d010eaduL)
    }
}

interface IVssComponentImpl {
    fun GetLogicalPath(pbstrPath: COpaquePointer?): Int
    fun GetComponentType(pct: COpaquePointer?): Int
    fun GetComponentName(pbstrName: COpaquePointer?): Int
    fun GetBackupSucceeded(pbSucceeded: COpaquePointer?): Int
    fun GetAlternateLocationMappingCount(pcMappings: COpaquePointer?): Int
    fun GetAlternateLocationMapping(iMapping: UInt, ppFiledesc: COpaquePointer?): Int
    fun SetBackupMetadata(wszData: COpaquePointer?): Int
    fun GetBackupMetadata(pbstrData: COpaquePointer?): Int
    fun AddPartialFile(wszPath: COpaquePointer?, wszFilename: COpaquePointer?, wszRanges: COpaquePointer?, wszMetadata: COpaquePointer?): Int
    fun GetPartialFileCount(pcPartialFiles: COpaquePointer?): Int
    fun GetPartialFile(iPartialFile: UInt, pbstrPath: COpaquePointer?, pbstrFilename: COpaquePointer?, pbstrRange: COpaquePointer?, pbstrMetadata: COpaquePointer?): Int
    fun IsSelectedForRestore(pbSelectedForRestore: COpaquePointer?): Int
    fun GetAdditionalRestores(pbAdditionalRestores: COpaquePointer?): Int
    fun GetNewTargetCount(pcNewTarget: COpaquePointer?): Int
    fun GetNewTarget(iNewTarget: UInt, ppFiledesc: COpaquePointer?): Int
    fun AddDirectedTarget(wszSourcePath: COpaquePointer?, wszSourceFilename: COpaquePointer?, wszSourceRangeList: COpaquePointer?, wszDestinationPath: COpaquePointer?, wszDestinationFilename: COpaquePointer?, wszDestinationRangeList: COpaquePointer?): Int
    fun GetDirectedTargetCount(pcDirectedTarget: COpaquePointer?): Int
    fun GetDirectedTarget(iDirectedTarget: UInt, pbstrSourcePath: COpaquePointer?, pbstrSourceFileName: COpaquePointer?, pbstrSourceRangeList: COpaquePointer?, pbstrDestinationPath: COpaquePointer?, pbstrDestinationFilename: COpaquePointer?, pbstrDestinationRangeList: COpaquePointer?): Int
    fun SetRestoreMetadata(wszRestoreMetadata: COpaquePointer?): Int
    fun GetRestoreMetadata(pbstrRestoreMetadata: COpaquePointer?): Int
    fun SetRestoreTarget(target: Int): Int
    fun GetRestoreTarget(pTarget: COpaquePointer?): Int
    fun SetPreRestoreFailureMsg(wszPreRestoreFailureMsg: COpaquePointer?): Int
    fun GetPreRestoreFailureMsg(pbstrPreRestoreFailureMsg: COpaquePointer?): Int
    fun SetPostRestoreFailureMsg(wszPostRestoreFailureMsg: COpaquePointer?): Int
    fun GetPostRestoreFailureMsg(pbstrPostRestoreFailureMsg: COpaquePointer?): Int
    fun SetBackupStamp(wszBackupStamp: COpaquePointer?): Int
    fun GetBackupStamp(pbstrBackupStamp: COpaquePointer?): Int
    fun GetPreviousBackupStamp(pbstrBackupStamp: COpaquePointer?): Int
    fun GetBackupOptions(pbstrBackupOptions: COpaquePointer?): Int
    fun GetRestoreOptions(pbstrRestoreOptions: COpaquePointer?): Int
    fun GetRestoreSubcomponentCount(pcRestoreSubcomponent: COpaquePointer?): Int
    fun GetRestoreSubcomponent(iComponent: UInt, pbstrLogicalPath: COpaquePointer?, pbstrComponentName: COpaquePointer?, pbRepair: COpaquePointer?): Int
    fun GetFileRestoreStatus(pStatus: COpaquePointer?): Int
    fun AddDifferencedFilesByLastModifyLSN(wszPath: COpaquePointer?, wszFilespec: COpaquePointer?, bRecursive: Int, bstrLsnString: COpaquePointer?): Int
    fun GetDifferencedFilesCount(pcDifferencedFiles: COpaquePointer?): Int
    fun GetDifferencedFile(iDifferencedFile: UInt, pbstrPath: COpaquePointer?, pbstrFilespec: COpaquePointer?, pbRecursive: COpaquePointer?, pbstrLsnString: COpaquePointer?, pftLastModifyTime: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2c72c96u, 0xc121u, 0x4518u, 0xb627e5a93d010eaduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd2c72c96u, 0xc121u, 0x4518u, 0xb627e5a93d010eaduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).GetLogicalPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).GetComponentType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).GetComponentName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).GetBackupSucceeded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).GetAlternateLocationMappingCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).GetAlternateLocationMapping(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).SetBackupMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).GetBackupMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).AddPartialFile(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).GetPartialFileCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).GetPartialFile(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).IsSelectedForRestore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).GetAdditionalRestores(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).GetNewTargetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).GetNewTarget(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).AddDirectedTarget(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).GetDirectedTargetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).GetDirectedTarget(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).SetRestoreMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).GetRestoreMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVssComponentImpl).SetRestoreTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).GetRestoreTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).SetPreRestoreFailureMsg(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).GetPreRestoreFailureMsg(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).SetPostRestoreFailureMsg(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).GetPostRestoreFailureMsg(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).SetBackupStamp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).GetBackupStamp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).GetPreviousBackupStamp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).GetBackupOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).GetRestoreOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).GetRestoreSubcomponentCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).GetRestoreSubcomponent(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).GetFileRestoreStatus(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).AddDifferencedFilesByLastModifyLSN(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).GetDifferencedFilesCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IVssComponentImpl).GetDifferencedFile(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIVssComponentEx_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponentEx_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponentEx_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponentEx_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponentEx_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssComponentEx_46(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVssComponentEx_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVssComponentEx(ptr: COpaquePointer) : IVssComponent(ptr) {
    fun SetPrepareForBackupFailureMsg(wszFailureMsg: CPointer<*>?): Int = checkHresult(abiIVssComponentEx_41(ptr, wszFailureMsg))
    fun SetPrepareForBackupFailureMsg(wszFailureMsg: CValuesRef<*>?): Int = memScoped { SetPrepareForBackupFailureMsg(wszFailureMsg?.getPointer(this)) }
    fun SetPostSnapshotFailureMsg(wszFailureMsg: CPointer<*>?): Int = checkHresult(abiIVssComponentEx_42(ptr, wszFailureMsg))
    fun SetPostSnapshotFailureMsg(wszFailureMsg: CValuesRef<*>?): Int = memScoped { SetPostSnapshotFailureMsg(wszFailureMsg?.getPointer(this)) }
    fun GetPrepareForBackupFailureMsg(pbstrFailureMsg: CPointer<*>?): Int = checkHresult(abiIVssComponentEx_43(ptr, pbstrFailureMsg))
    fun GetPrepareForBackupFailureMsg(pbstrFailureMsg: CValuesRef<*>?): Int = memScoped { GetPrepareForBackupFailureMsg(pbstrFailureMsg?.getPointer(this)) }
    fun GetPostSnapshotFailureMsg(pbstrFailureMsg: CPointer<*>?): Int = checkHresult(abiIVssComponentEx_44(ptr, pbstrFailureMsg))
    fun GetPostSnapshotFailureMsg(pbstrFailureMsg: CValuesRef<*>?): Int = memScoped { GetPostSnapshotFailureMsg(pbstrFailureMsg?.getPointer(this)) }
    fun GetAuthoritativeRestore(pbAuth: CPointer<*>?): Int = checkHresult(abiIVssComponentEx_45(ptr, pbAuth))
    fun GetAuthoritativeRestore(pbAuth: CValuesRef<*>?): Int = memScoped { GetAuthoritativeRestore(pbAuth?.getPointer(this)) }
    fun GetRollForward(pRollType: CPointer<*>?, pbstrPoint: CPointer<*>?): Int = checkHresult(abiIVssComponentEx_46(ptr, pRollType, pbstrPoint))
    fun GetRollForward(pRollType: CValuesRef<*>?, pbstrPoint: CValuesRef<*>?): Int = memScoped { GetRollForward(pRollType?.getPointer(this), pbstrPoint?.getPointer(this)) }
    fun GetRestoreName(pbstrName: CPointer<*>?): Int = checkHresult(abiIVssComponentEx_47(ptr, pbstrName))
    fun GetRestoreName(pbstrName: CValuesRef<*>?): Int = memScoped { GetRestoreName(pbstrName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x156c8b5eu, 0xf131u, 0x4bd7u, 0x9c97d1923be7e1fauL)
    }
}

interface IVssComponentExImpl : IVssComponentImpl {
    fun SetPrepareForBackupFailureMsg(wszFailureMsg: COpaquePointer?): Int
    fun SetPostSnapshotFailureMsg(wszFailureMsg: COpaquePointer?): Int
    fun GetPrepareForBackupFailureMsg(pbstrFailureMsg: COpaquePointer?): Int
    fun GetPostSnapshotFailureMsg(pbstrFailureMsg: COpaquePointer?): Int
    fun GetAuthoritativeRestore(pbAuth: COpaquePointer?): Int
    fun GetRollForward(pRollType: COpaquePointer?, pbstrPoint: COpaquePointer?): Int
    fun GetRestoreName(pbstrName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x156c8b5eu, 0xf131u, 0x4bd7u, 0x9c97d1923be7e1fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x156c8b5eu, 0xf131u, 0x4bd7u, 0x9c97d1923be7e1fauL), guidOf(0xd2c72c96u, 0xc121u, 0x4518u, 0xb627e5a93d010eaduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetLogicalPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetComponentType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetComponentName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetBackupSucceeded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetAlternateLocationMappingCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetAlternateLocationMapping(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).SetBackupMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetBackupMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).AddPartialFile(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetPartialFileCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetPartialFile(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).IsSelectedForRestore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetAdditionalRestores(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetNewTargetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetNewTarget(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).AddDirectedTarget(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetDirectedTargetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetDirectedTarget(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).SetRestoreMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetRestoreMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVssComponentExImpl).SetRestoreTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetRestoreTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).SetPreRestoreFailureMsg(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetPreRestoreFailureMsg(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).SetPostRestoreFailureMsg(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetPostRestoreFailureMsg(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).SetBackupStamp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetBackupStamp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetPreviousBackupStamp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetBackupOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetRestoreOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetRestoreSubcomponentCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetRestoreSubcomponent(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetFileRestoreStatus(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).AddDifferencedFilesByLastModifyLSN(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetDifferencedFilesCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetDifferencedFile(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).SetPrepareForBackupFailureMsg(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).SetPostSnapshotFailureMsg(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetPrepareForBackupFailureMsg(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetPostSnapshotFailureMsg(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetAuthoritativeRestore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetRollForward(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentExImpl).GetRestoreName(a0) } },
            ))
        }
    }
}

private fun abiIVssComponentEx2_48(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: UInt): Int = method(self, 48).toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(self), a0, a1, address(a2), a3.toInt())

private fun abiIVssComponentEx2_49(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IVssComponentEx2(ptr: COpaquePointer) : IVssComponentEx(ptr) {
    fun SetFailure(hr: Int, hrApplication: Int, wszApplicationMessage: CPointer<*>?, dwReserved: UInt): Int = checkHresult(abiIVssComponentEx2_48(ptr, hr, hrApplication, wszApplicationMessage, dwReserved))
    fun SetFailure(hr: Int, hrApplication: Int, wszApplicationMessage: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { SetFailure(hr, hrApplication, wszApplicationMessage?.getPointer(this), dwReserved) }
    fun GetFailure(phr: CPointer<*>?, phrApplication: CPointer<*>?, pbstrApplicationMessage: CPointer<*>?, pdwReserved: CPointer<*>?): Int = checkHresult(abiIVssComponentEx2_49(ptr, phr, phrApplication, pbstrApplicationMessage, pdwReserved))
    fun GetFailure(phr: CValuesRef<*>?, phrApplication: CValuesRef<*>?, pbstrApplicationMessage: CValuesRef<*>?, pdwReserved: CValuesRef<*>?): Int = memScoped { GetFailure(phr?.getPointer(this), phrApplication?.getPointer(this), pbstrApplicationMessage?.getPointer(this), pdwReserved?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b5be0f2u, 0x7a9u, 0x4e4bu, 0xbdd3cfdc8e2c0d2duL)
    }
}

interface IVssComponentEx2Impl : IVssComponentExImpl {
    fun SetFailure(hr: Int, hrApplication: Int, wszApplicationMessage: COpaquePointer?, dwReserved: UInt): Int
    fun GetFailure(phr: COpaquePointer?, phrApplication: COpaquePointer?, pbstrApplicationMessage: COpaquePointer?, pdwReserved: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b5be0f2u, 0x7a9u, 0x4e4bu, 0xbdd3cfdc8e2c0d2duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3b5be0f2u, 0x7a9u, 0x4e4bu, 0xbdd3cfdc8e2c0d2duL), guidOf(0x156c8b5eu, 0xf131u, 0x4bd7u, 0x9c97d1923be7e1fauL), guidOf(0xd2c72c96u, 0xc121u, 0x4518u, 0xb627e5a93d010eaduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetLogicalPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetComponentType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetComponentName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetBackupSucceeded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetAlternateLocationMappingCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetAlternateLocationMapping(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).SetBackupMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetBackupMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).AddPartialFile(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetPartialFileCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetPartialFile(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).IsSelectedForRestore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetAdditionalRestores(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetNewTargetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetNewTarget(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).AddDirectedTarget(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetDirectedTargetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetDirectedTarget(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).SetRestoreMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetRestoreMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVssComponentEx2Impl).SetRestoreTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetRestoreTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).SetPreRestoreFailureMsg(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetPreRestoreFailureMsg(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).SetPostRestoreFailureMsg(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetPostRestoreFailureMsg(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).SetBackupStamp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetBackupStamp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetPreviousBackupStamp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetBackupOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetRestoreOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetRestoreSubcomponentCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetRestoreSubcomponent(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetFileRestoreStatus(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).AddDifferencedFilesByLastModifyLSN(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetDifferencedFilesCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetDifferencedFile(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).SetPrepareForBackupFailureMsg(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).SetPostSnapshotFailureMsg(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetPrepareForBackupFailureMsg(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetPostSnapshotFailureMsg(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetAuthoritativeRestore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetRollForward(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetRestoreName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IVssComponentEx2Impl).SetFailure(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IVssComponentEx2Impl).GetFailure(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIVssCreateExpressWriterMetadata_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UByte): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIVssCreateExpressWriterMetadata_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: UByte, a7: UByte, a8: UByte, a9: UByte, a10: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Int, Int, Int, Int, Int, Int) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4), a5.toInt(), a6.toInt(), a7.toInt(), a8.toInt(), a9.toInt(), a10.toInt())

private fun abiIVssCreateExpressWriterMetadata_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UByte, a5: CPointer<*>?, a6: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt(), address(a5), a6.toInt())

private fun abiIVssCreateExpressWriterMetadata_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long, Int, Int) -> Int>>()!!(address(self), a0, address(a1), address(a2), a3, a4.toInt())

private fun abiIVssCreateExpressWriterMetadata_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CValue<GUID>, a3: CPointer<*>?, a4: CPointer<*>?): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), byValue(a2.getPointer(this), sizeOf<GUID>()), address(a3), address(a4)) }

private fun abiIVssCreateExpressWriterMetadata_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVssCreateExpressWriterMetadata_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVssCreateExpressWriterMetadata(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddExcludeFiles(wszPath: CPointer<*>?, wszFilespec: CPointer<*>?, bRecursive: UByte): Int = checkHresult(abiIVssCreateExpressWriterMetadata_3(ptr, wszPath, wszFilespec, bRecursive))
    fun AddExcludeFiles(wszPath: CValuesRef<*>?, wszFilespec: CValuesRef<*>?, bRecursive: UByte): Int = memScoped { AddExcludeFiles(wszPath?.getPointer(this), wszFilespec?.getPointer(this), bRecursive) }
    fun AddComponent(ct: Int, wszLogicalPath: CPointer<*>?, wszComponentName: CPointer<*>?, wszCaption: CPointer<*>?, pbIcon: CPointer<*>?, cbIcon: UInt, bRestoreMetadata: UByte, bNotifyOnBackupComplete: UByte, bSelectable: UByte, bSelectableForRestore: UByte, dwComponentFlags: UInt): Int = checkHresult(abiIVssCreateExpressWriterMetadata_4(ptr, ct, wszLogicalPath, wszComponentName, wszCaption, pbIcon, cbIcon, bRestoreMetadata, bNotifyOnBackupComplete, bSelectable, bSelectableForRestore, dwComponentFlags))
    fun AddComponent(ct: Int, wszLogicalPath: CValuesRef<*>?, wszComponentName: CValuesRef<*>?, wszCaption: CValuesRef<*>?, pbIcon: CValuesRef<*>?, cbIcon: UInt, bRestoreMetadata: UByte, bNotifyOnBackupComplete: UByte, bSelectable: UByte, bSelectableForRestore: UByte, dwComponentFlags: UInt): Int = memScoped { AddComponent(ct, wszLogicalPath?.getPointer(this), wszComponentName?.getPointer(this), wszCaption?.getPointer(this), pbIcon?.getPointer(this), cbIcon, bRestoreMetadata, bNotifyOnBackupComplete, bSelectable, bSelectableForRestore, dwComponentFlags) }
    fun AddFilesToFileGroup(wszLogicalPath: CPointer<*>?, wszGroupName: CPointer<*>?, wszPath: CPointer<*>?, wszFilespec: CPointer<*>?, bRecursive: UByte, wszAlternateLocation: CPointer<*>?, dwBackupTypeMask: UInt): Int = checkHresult(abiIVssCreateExpressWriterMetadata_5(ptr, wszLogicalPath, wszGroupName, wszPath, wszFilespec, bRecursive, wszAlternateLocation, dwBackupTypeMask))
    fun AddFilesToFileGroup(wszLogicalPath: CValuesRef<*>?, wszGroupName: CValuesRef<*>?, wszPath: CValuesRef<*>?, wszFilespec: CValuesRef<*>?, bRecursive: UByte, wszAlternateLocation: CValuesRef<*>?, dwBackupTypeMask: UInt): Int = memScoped { AddFilesToFileGroup(wszLogicalPath?.getPointer(this), wszGroupName?.getPointer(this), wszPath?.getPointer(this), wszFilespec?.getPointer(this), bRecursive, wszAlternateLocation?.getPointer(this), dwBackupTypeMask) }
    fun SetRestoreMethod(method0: Int, wszService: CPointer<*>?, wszUserProcedure: CPointer<*>?, writerRestore: Int, bRebootRequired: UByte): Int = checkHresult(abiIVssCreateExpressWriterMetadata_6(ptr, method0, wszService, wszUserProcedure, writerRestore, bRebootRequired))
    fun SetRestoreMethod(method0: Int, wszService: CValuesRef<*>?, wszUserProcedure: CValuesRef<*>?, writerRestore: Int, bRebootRequired: UByte): Int = memScoped { SetRestoreMethod(method0, wszService?.getPointer(this), wszUserProcedure?.getPointer(this), writerRestore, bRebootRequired) }
    fun AddComponentDependency(wszForLogicalPath: CPointer<*>?, wszForComponentName: CPointer<*>?, onWriterId: CValue<GUID>, wszOnLogicalPath: CPointer<*>?, wszOnComponentName: CPointer<*>?): Int = checkHresult(abiIVssCreateExpressWriterMetadata_7(ptr, wszForLogicalPath, wszForComponentName, onWriterId, wszOnLogicalPath, wszOnComponentName))
    fun AddComponentDependency(wszForLogicalPath: CValuesRef<*>?, wszForComponentName: CValuesRef<*>?, onWriterId: CValue<GUID>, wszOnLogicalPath: CValuesRef<*>?, wszOnComponentName: CValuesRef<*>?): Int = memScoped { AddComponentDependency(wszForLogicalPath?.getPointer(this), wszForComponentName?.getPointer(this), onWriterId, wszOnLogicalPath?.getPointer(this), wszOnComponentName?.getPointer(this)) }
    fun SetBackupSchema(dwSchemaMask: UInt): Int = checkHresult(abiIVssCreateExpressWriterMetadata_8(ptr, dwSchemaMask))
    fun SaveAsXML(pbstrXML: CPointer<*>?): Int = checkHresult(abiIVssCreateExpressWriterMetadata_9(ptr, pbstrXML))
    fun SaveAsXML(pbstrXML: CValuesRef<*>?): Int = memScoped { SaveAsXML(pbstrXML?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c772e77u, 0xb26eu, 0x427fu, 0x92ddc996f41ea5e3uL)
    }
}

interface IVssCreateExpressWriterMetadataImpl {
    fun AddExcludeFiles(wszPath: COpaquePointer?, wszFilespec: COpaquePointer?, bRecursive: UByte): Int
    fun AddComponent(ct: Int, wszLogicalPath: COpaquePointer?, wszComponentName: COpaquePointer?, wszCaption: COpaquePointer?, pbIcon: COpaquePointer?, cbIcon: UInt, bRestoreMetadata: UByte, bNotifyOnBackupComplete: UByte, bSelectable: UByte, bSelectableForRestore: UByte, dwComponentFlags: UInt): Int
    fun AddFilesToFileGroup(wszLogicalPath: COpaquePointer?, wszGroupName: COpaquePointer?, wszPath: COpaquePointer?, wszFilespec: COpaquePointer?, bRecursive: UByte, wszAlternateLocation: COpaquePointer?, dwBackupTypeMask: UInt): Int
    fun SetRestoreMethod(method0: Int, wszService: COpaquePointer?, wszUserProcedure: COpaquePointer?, writerRestore: Int, bRebootRequired: UByte): Int
    fun SetBackupSchema(dwSchemaMask: UInt): Int
    fun SaveAsXML(pbstrXML: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c772e77u, 0xb26eu, 0x427fu, 0x92ddc996f41ea5e3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9c772e77u, 0xb26eu, 0x427fu, 0x92ddc996f41ea5e3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UByte -> implemented(self) { (it as IVssCreateExpressWriterMetadataImpl).AddExcludeFiles(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: UByte, a7: UByte, a8: UByte, a9: UByte, a10: UInt -> implemented(self) { (it as IVssCreateExpressWriterMetadataImpl).AddComponent(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UByte, a5: COpaquePointer?, a6: UInt -> implemented(self) { (it as IVssCreateExpressWriterMetadataImpl).AddFilesToFileGroup(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: UByte -> implemented(self) { (it as IVssCreateExpressWriterMetadataImpl).SetRestoreMethod(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IVssCreateExpressWriterMetadataImpl).SetBackupSchema(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssCreateExpressWriterMetadataImpl).SaveAsXML(a0) } },
            ))
        }
    }
}

private fun abiIVssCreateWriterMetadata_0(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UByte, a3: CPointer<*>?): Int = method(self, 0).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIVssCreateWriterMetadata_1(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UByte): Int = method(self, 1).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIVssCreateWriterMetadata_2(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: UByte, a7: UByte, a8: UByte, a9: UByte, a10: UInt): Int = method(self, 2).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Int, Int, Int, Int, Int, Int) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4), a5.toInt(), a6.toInt(), a7.toInt(), a8.toInt(), a9.toInt(), a10.toInt())

private fun abiIVssCreateWriterMetadata_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt())

private fun abiIVssCreateWriterMetadata_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt())

private fun abiIVssCreateWriterMetadata_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UByte, a5: CPointer<*>?, a6: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt(), address(a5), a6.toInt())

private fun abiIVssCreateWriterMetadata_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long, Int, Int) -> Int>>()!!(address(self), a0, address(a1), address(a2), a3, a4.toInt())

private fun abiIVssCreateWriterMetadata_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UByte, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIVssCreateWriterMetadata_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CValue<GUID>, a3: CPointer<*>?, a4: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), byValue(a2.getPointer(this), sizeOf<GUID>()), address(a3), address(a4)) }

private fun abiIVssCreateWriterMetadata_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVssCreateWriterMetadata_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssCreateWriterMetadata_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVssCreateWriterMetadata(ptr: COpaquePointer) : ComObject(ptr) {
    fun AddIncludeFiles(wszPath: CPointer<*>?, wszFilespec: CPointer<*>?, bRecursive: UByte, wszAlternateLocation: CPointer<*>?): Int = checkHresult(abiIVssCreateWriterMetadata_0(ptr, wszPath, wszFilespec, bRecursive, wszAlternateLocation))
    fun AddIncludeFiles(wszPath: CValuesRef<*>?, wszFilespec: CValuesRef<*>?, bRecursive: UByte, wszAlternateLocation: CValuesRef<*>?): Int = memScoped { AddIncludeFiles(wszPath?.getPointer(this), wszFilespec?.getPointer(this), bRecursive, wszAlternateLocation?.getPointer(this)) }
    fun AddExcludeFiles(wszPath: CPointer<*>?, wszFilespec: CPointer<*>?, bRecursive: UByte): Int = checkHresult(abiIVssCreateWriterMetadata_1(ptr, wszPath, wszFilespec, bRecursive))
    fun AddExcludeFiles(wszPath: CValuesRef<*>?, wszFilespec: CValuesRef<*>?, bRecursive: UByte): Int = memScoped { AddExcludeFiles(wszPath?.getPointer(this), wszFilespec?.getPointer(this), bRecursive) }
    fun AddComponent(ct: Int, wszLogicalPath: CPointer<*>?, wszComponentName: CPointer<*>?, wszCaption: CPointer<*>?, pbIcon: CPointer<*>?, cbIcon: UInt, bRestoreMetadata: UByte, bNotifyOnBackupComplete: UByte, bSelectable: UByte, bSelectableForRestore: UByte, dwComponentFlags: UInt): Int = checkHresult(abiIVssCreateWriterMetadata_2(ptr, ct, wszLogicalPath, wszComponentName, wszCaption, pbIcon, cbIcon, bRestoreMetadata, bNotifyOnBackupComplete, bSelectable, bSelectableForRestore, dwComponentFlags))
    fun AddComponent(ct: Int, wszLogicalPath: CValuesRef<*>?, wszComponentName: CValuesRef<*>?, wszCaption: CValuesRef<*>?, pbIcon: CValuesRef<*>?, cbIcon: UInt, bRestoreMetadata: UByte, bNotifyOnBackupComplete: UByte, bSelectable: UByte, bSelectableForRestore: UByte, dwComponentFlags: UInt): Int = memScoped { AddComponent(ct, wszLogicalPath?.getPointer(this), wszComponentName?.getPointer(this), wszCaption?.getPointer(this), pbIcon?.getPointer(this), cbIcon, bRestoreMetadata, bNotifyOnBackupComplete, bSelectable, bSelectableForRestore, dwComponentFlags) }
    fun AddDatabaseFiles(wszLogicalPath: CPointer<*>?, wszDatabaseName: CPointer<*>?, wszPath: CPointer<*>?, wszFilespec: CPointer<*>?, dwBackupTypeMask: UInt): Int = checkHresult(abiIVssCreateWriterMetadata_3(ptr, wszLogicalPath, wszDatabaseName, wszPath, wszFilespec, dwBackupTypeMask))
    fun AddDatabaseFiles(wszLogicalPath: CValuesRef<*>?, wszDatabaseName: CValuesRef<*>?, wszPath: CValuesRef<*>?, wszFilespec: CValuesRef<*>?, dwBackupTypeMask: UInt): Int = memScoped { AddDatabaseFiles(wszLogicalPath?.getPointer(this), wszDatabaseName?.getPointer(this), wszPath?.getPointer(this), wszFilespec?.getPointer(this), dwBackupTypeMask) }
    fun AddDatabaseLogFiles(wszLogicalPath: CPointer<*>?, wszDatabaseName: CPointer<*>?, wszPath: CPointer<*>?, wszFilespec: CPointer<*>?, dwBackupTypeMask: UInt): Int = checkHresult(abiIVssCreateWriterMetadata_4(ptr, wszLogicalPath, wszDatabaseName, wszPath, wszFilespec, dwBackupTypeMask))
    fun AddDatabaseLogFiles(wszLogicalPath: CValuesRef<*>?, wszDatabaseName: CValuesRef<*>?, wszPath: CValuesRef<*>?, wszFilespec: CValuesRef<*>?, dwBackupTypeMask: UInt): Int = memScoped { AddDatabaseLogFiles(wszLogicalPath?.getPointer(this), wszDatabaseName?.getPointer(this), wszPath?.getPointer(this), wszFilespec?.getPointer(this), dwBackupTypeMask) }
    fun AddFilesToFileGroup(wszLogicalPath: CPointer<*>?, wszGroupName: CPointer<*>?, wszPath: CPointer<*>?, wszFilespec: CPointer<*>?, bRecursive: UByte, wszAlternateLocation: CPointer<*>?, dwBackupTypeMask: UInt): Int = checkHresult(abiIVssCreateWriterMetadata_5(ptr, wszLogicalPath, wszGroupName, wszPath, wszFilespec, bRecursive, wszAlternateLocation, dwBackupTypeMask))
    fun AddFilesToFileGroup(wszLogicalPath: CValuesRef<*>?, wszGroupName: CValuesRef<*>?, wszPath: CValuesRef<*>?, wszFilespec: CValuesRef<*>?, bRecursive: UByte, wszAlternateLocation: CValuesRef<*>?, dwBackupTypeMask: UInt): Int = memScoped { AddFilesToFileGroup(wszLogicalPath?.getPointer(this), wszGroupName?.getPointer(this), wszPath?.getPointer(this), wszFilespec?.getPointer(this), bRecursive, wszAlternateLocation?.getPointer(this), dwBackupTypeMask) }
    fun SetRestoreMethod(method0: Int, wszService: CPointer<*>?, wszUserProcedure: CPointer<*>?, writerRestore: Int, bRebootRequired: UByte): Int = checkHresult(abiIVssCreateWriterMetadata_6(ptr, method0, wszService, wszUserProcedure, writerRestore, bRebootRequired))
    fun SetRestoreMethod(method0: Int, wszService: CValuesRef<*>?, wszUserProcedure: CValuesRef<*>?, writerRestore: Int, bRebootRequired: UByte): Int = memScoped { SetRestoreMethod(method0, wszService?.getPointer(this), wszUserProcedure?.getPointer(this), writerRestore, bRebootRequired) }
    fun AddAlternateLocationMapping(wszSourcePath: CPointer<*>?, wszSourceFilespec: CPointer<*>?, bRecursive: UByte, wszDestination: CPointer<*>?): Int = checkHresult(abiIVssCreateWriterMetadata_7(ptr, wszSourcePath, wszSourceFilespec, bRecursive, wszDestination))
    fun AddAlternateLocationMapping(wszSourcePath: CValuesRef<*>?, wszSourceFilespec: CValuesRef<*>?, bRecursive: UByte, wszDestination: CValuesRef<*>?): Int = memScoped { AddAlternateLocationMapping(wszSourcePath?.getPointer(this), wszSourceFilespec?.getPointer(this), bRecursive, wszDestination?.getPointer(this)) }
    fun AddComponentDependency(wszForLogicalPath: CPointer<*>?, wszForComponentName: CPointer<*>?, onWriterId: CValue<GUID>, wszOnLogicalPath: CPointer<*>?, wszOnComponentName: CPointer<*>?): Int = checkHresult(abiIVssCreateWriterMetadata_8(ptr, wszForLogicalPath, wszForComponentName, onWriterId, wszOnLogicalPath, wszOnComponentName))
    fun AddComponentDependency(wszForLogicalPath: CValuesRef<*>?, wszForComponentName: CValuesRef<*>?, onWriterId: CValue<GUID>, wszOnLogicalPath: CValuesRef<*>?, wszOnComponentName: CValuesRef<*>?): Int = memScoped { AddComponentDependency(wszForLogicalPath?.getPointer(this), wszForComponentName?.getPointer(this), onWriterId, wszOnLogicalPath?.getPointer(this), wszOnComponentName?.getPointer(this)) }
    fun SetBackupSchema(dwSchemaMask: UInt): Int = checkHresult(abiIVssCreateWriterMetadata_9(ptr, dwSchemaMask))
    fun GetDocument(pDoc: CPointer<*>?): Int = checkHresult(abiIVssCreateWriterMetadata_10(ptr, pDoc))
    fun GetDocument(pDoc: CValuesRef<*>?): Int = memScoped { GetDocument(pDoc?.getPointer(this)) }
    fun SaveAsXML(pbstrXML: CPointer<*>?): Int = checkHresult(abiIVssCreateWriterMetadata_11(ptr, pbstrXML))
    fun SaveAsXML(pbstrXML: CValuesRef<*>?): Int = memScoped { SaveAsXML(pbstrXML?.getPointer(this)) }
}

private fun abiIVssDifferentialSoftwareSnapshotMgmt_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIVssDifferentialSoftwareSnapshotMgmt_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIVssDifferentialSoftwareSnapshotMgmt_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVssDifferentialSoftwareSnapshotMgmt_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVssDifferentialSoftwareSnapshotMgmt_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVssDifferentialSoftwareSnapshotMgmt_8(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

open class IVssDifferentialSoftwareSnapshotMgmt(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddDiffArea(pwszVolumeName: CPointer<*>?, pwszDiffAreaVolumeName: CPointer<*>?, llMaximumDiffSpace: Long): Int = checkHresult(abiIVssDifferentialSoftwareSnapshotMgmt_3(ptr, pwszVolumeName, pwszDiffAreaVolumeName, llMaximumDiffSpace))
    fun AddDiffArea(pwszVolumeName: CValuesRef<*>?, pwszDiffAreaVolumeName: CValuesRef<*>?, llMaximumDiffSpace: Long): Int = memScoped { AddDiffArea(pwszVolumeName?.getPointer(this), pwszDiffAreaVolumeName?.getPointer(this), llMaximumDiffSpace) }
    fun ChangeDiffAreaMaximumSize(pwszVolumeName: CPointer<*>?, pwszDiffAreaVolumeName: CPointer<*>?, llMaximumDiffSpace: Long): Int = checkHresult(abiIVssDifferentialSoftwareSnapshotMgmt_4(ptr, pwszVolumeName, pwszDiffAreaVolumeName, llMaximumDiffSpace))
    fun ChangeDiffAreaMaximumSize(pwszVolumeName: CValuesRef<*>?, pwszDiffAreaVolumeName: CValuesRef<*>?, llMaximumDiffSpace: Long): Int = memScoped { ChangeDiffAreaMaximumSize(pwszVolumeName?.getPointer(this), pwszDiffAreaVolumeName?.getPointer(this), llMaximumDiffSpace) }
    fun QueryVolumesSupportedForDiffAreas(pwszOriginalVolumeName: CPointer<*>?, ppEnum: CPointer<*>?): Int = checkHresult(abiIVssDifferentialSoftwareSnapshotMgmt_5(ptr, pwszOriginalVolumeName, ppEnum))
    fun QueryVolumesSupportedForDiffAreas(pwszOriginalVolumeName: CValuesRef<*>?, ppEnum: CValuesRef<*>?): Int = memScoped { QueryVolumesSupportedForDiffAreas(pwszOriginalVolumeName?.getPointer(this), ppEnum?.getPointer(this)) }
    fun QueryDiffAreasForVolume(pwszVolumeName: CPointer<*>?, ppEnum: CPointer<*>?): Int = checkHresult(abiIVssDifferentialSoftwareSnapshotMgmt_6(ptr, pwszVolumeName, ppEnum))
    fun QueryDiffAreasForVolume(pwszVolumeName: CValuesRef<*>?, ppEnum: CValuesRef<*>?): Int = memScoped { QueryDiffAreasForVolume(pwszVolumeName?.getPointer(this), ppEnum?.getPointer(this)) }
    fun QueryDiffAreasOnVolume(pwszVolumeName: CPointer<*>?, ppEnum: CPointer<*>?): Int = checkHresult(abiIVssDifferentialSoftwareSnapshotMgmt_7(ptr, pwszVolumeName, ppEnum))
    fun QueryDiffAreasOnVolume(pwszVolumeName: CValuesRef<*>?, ppEnum: CValuesRef<*>?): Int = memScoped { QueryDiffAreasOnVolume(pwszVolumeName?.getPointer(this), ppEnum?.getPointer(this)) }
    fun QueryDiffAreasForSnapshot(SnapshotId: CValue<GUID>, ppEnum: CPointer<*>?): Int = checkHresult(abiIVssDifferentialSoftwareSnapshotMgmt_8(ptr, SnapshotId, ppEnum))
    fun QueryDiffAreasForSnapshot(SnapshotId: CValue<GUID>, ppEnum: CValuesRef<*>?): Int = memScoped { QueryDiffAreasForSnapshot(SnapshotId, ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x214a0f28u, 0xb737u, 0x4026u, 0xb8474f9e37d79529uL)
    }
}

interface IVssDifferentialSoftwareSnapshotMgmtImpl {
    fun AddDiffArea(pwszVolumeName: COpaquePointer?, pwszDiffAreaVolumeName: COpaquePointer?, llMaximumDiffSpace: Long): Int
    fun ChangeDiffAreaMaximumSize(pwszVolumeName: COpaquePointer?, pwszDiffAreaVolumeName: COpaquePointer?, llMaximumDiffSpace: Long): Int
    fun QueryVolumesSupportedForDiffAreas(pwszOriginalVolumeName: COpaquePointer?, ppEnum: COpaquePointer?): Int
    fun QueryDiffAreasForVolume(pwszVolumeName: COpaquePointer?, ppEnum: COpaquePointer?): Int
    fun QueryDiffAreasOnVolume(pwszVolumeName: COpaquePointer?, ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x214a0f28u, 0xb737u, 0x4026u, 0xb8474f9e37d79529uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x214a0f28u, 0xb737u, 0x4026u, 0xb8474f9e37d79529uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Long -> implemented(self) { (it as IVssDifferentialSoftwareSnapshotMgmtImpl).AddDiffArea(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Long -> implemented(self) { (it as IVssDifferentialSoftwareSnapshotMgmtImpl).ChangeDiffAreaMaximumSize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVssDifferentialSoftwareSnapshotMgmtImpl).QueryVolumesSupportedForDiffAreas(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVssDifferentialSoftwareSnapshotMgmtImpl).QueryDiffAreasForVolume(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVssDifferentialSoftwareSnapshotMgmtImpl).QueryDiffAreasOnVolume(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiIVssDifferentialSoftwareSnapshotMgmt2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long, a3: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3)

private fun abiIVssDifferentialSoftwareSnapshotMgmt2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIVssDifferentialSoftwareSnapshotMgmt2_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIVssDifferentialSoftwareSnapshotMgmt2_12(self: COpaquePointer?, a0: CValue<GUID>, a1: UByte): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1.toInt()) }

open class IVssDifferentialSoftwareSnapshotMgmt2(ptr: COpaquePointer) : IVssDifferentialSoftwareSnapshotMgmt(ptr) {
    fun ChangeDiffAreaMaximumSizeEx(pwszVolumeName: CPointer<*>?, pwszDiffAreaVolumeName: CPointer<*>?, llMaximumDiffSpace: Long, bVolatile: Int): Int = checkHresult(abiIVssDifferentialSoftwareSnapshotMgmt2_9(ptr, pwszVolumeName, pwszDiffAreaVolumeName, llMaximumDiffSpace, bVolatile))
    fun ChangeDiffAreaMaximumSizeEx(pwszVolumeName: CValuesRef<*>?, pwszDiffAreaVolumeName: CValuesRef<*>?, llMaximumDiffSpace: Long, bVolatile: Int): Int = memScoped { ChangeDiffAreaMaximumSizeEx(pwszVolumeName?.getPointer(this), pwszDiffAreaVolumeName?.getPointer(this), llMaximumDiffSpace, bVolatile) }
    fun MigrateDiffAreas(pwszVolumeName: CPointer<*>?, pwszDiffAreaVolumeName: CPointer<*>?, pwszNewDiffAreaVolumeName: CPointer<*>?): Int = checkHresult(abiIVssDifferentialSoftwareSnapshotMgmt2_10(ptr, pwszVolumeName, pwszDiffAreaVolumeName, pwszNewDiffAreaVolumeName))
    fun MigrateDiffAreas(pwszVolumeName: CValuesRef<*>?, pwszDiffAreaVolumeName: CValuesRef<*>?, pwszNewDiffAreaVolumeName: CValuesRef<*>?): Int = memScoped { MigrateDiffAreas(pwszVolumeName?.getPointer(this), pwszDiffAreaVolumeName?.getPointer(this), pwszNewDiffAreaVolumeName?.getPointer(this)) }
    fun QueryMigrationStatus(pwszVolumeName: CPointer<*>?, pwszDiffAreaVolumeName: CPointer<*>?, ppAsync: CPointer<*>?): Int = checkHresult(abiIVssDifferentialSoftwareSnapshotMgmt2_11(ptr, pwszVolumeName, pwszDiffAreaVolumeName, ppAsync))
    fun QueryMigrationStatus(pwszVolumeName: CValuesRef<*>?, pwszDiffAreaVolumeName: CValuesRef<*>?, ppAsync: CValuesRef<*>?): Int = memScoped { QueryMigrationStatus(pwszVolumeName?.getPointer(this), pwszDiffAreaVolumeName?.getPointer(this), ppAsync?.getPointer(this)) }
    fun SetSnapshotPriority(idSnapshot: CValue<GUID>, priority: UByte): Int = checkHresult(abiIVssDifferentialSoftwareSnapshotMgmt2_12(ptr, idSnapshot, priority))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x949d7353u, 0x675fu, 0x4275u, 0x8969f044c6277815uL)
    }
}

interface IVssDifferentialSoftwareSnapshotMgmt2Impl : IVssDifferentialSoftwareSnapshotMgmtImpl {
    fun ChangeDiffAreaMaximumSizeEx(pwszVolumeName: COpaquePointer?, pwszDiffAreaVolumeName: COpaquePointer?, llMaximumDiffSpace: Long, bVolatile: Int): Int
    fun MigrateDiffAreas(pwszVolumeName: COpaquePointer?, pwszDiffAreaVolumeName: COpaquePointer?, pwszNewDiffAreaVolumeName: COpaquePointer?): Int
    fun QueryMigrationStatus(pwszVolumeName: COpaquePointer?, pwszDiffAreaVolumeName: COpaquePointer?, ppAsync: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x949d7353u, 0x675fu, 0x4275u, 0x8969f044c6277815uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x949d7353u, 0x675fu, 0x4275u, 0x8969f044c6277815uL), guidOf(0x214a0f28u, 0xb737u, 0x4026u, 0xb8474f9e37d79529uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Long -> implemented(self) { (it as IVssDifferentialSoftwareSnapshotMgmt2Impl).AddDiffArea(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Long -> implemented(self) { (it as IVssDifferentialSoftwareSnapshotMgmt2Impl).ChangeDiffAreaMaximumSize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVssDifferentialSoftwareSnapshotMgmt2Impl).QueryVolumesSupportedForDiffAreas(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVssDifferentialSoftwareSnapshotMgmt2Impl).QueryDiffAreasForVolume(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVssDifferentialSoftwareSnapshotMgmt2Impl).QueryDiffAreasOnVolume(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Long, a3: Int -> implemented(self) { (it as IVssDifferentialSoftwareSnapshotMgmt2Impl).ChangeDiffAreaMaximumSizeEx(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVssDifferentialSoftwareSnapshotMgmt2Impl).MigrateDiffAreas(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVssDifferentialSoftwareSnapshotMgmt2Impl).QueryMigrationStatus(a0, a1, a2) } },
                null,
            ))
        }
    }
}

private fun abiIVssDifferentialSoftwareSnapshotMgmt3_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIVssDifferentialSoftwareSnapshotMgmt3_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVssDifferentialSoftwareSnapshotMgmt3_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssDifferentialSoftwareSnapshotMgmt3_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssDifferentialSoftwareSnapshotMgmt3_17(self: COpaquePointer?, a0: CValue<GUID>, a1: CValue<GUID>, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = memScoped { method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), byValue(a1.getPointer(this), sizeOf<GUID>()), address(a2), address(a3), address(a4)) }

open class IVssDifferentialSoftwareSnapshotMgmt3(ptr: COpaquePointer) : IVssDifferentialSoftwareSnapshotMgmt2(ptr) {
    fun SetVolumeProtectLevel(pwszVolumeName: CPointer<*>?, protectionLevel: Int): Int = checkHresult(abiIVssDifferentialSoftwareSnapshotMgmt3_13(ptr, pwszVolumeName, protectionLevel))
    fun SetVolumeProtectLevel(pwszVolumeName: CValuesRef<*>?, protectionLevel: Int): Int = memScoped { SetVolumeProtectLevel(pwszVolumeName?.getPointer(this), protectionLevel) }
    fun GetVolumeProtectLevel(pwszVolumeName: CPointer<*>?, protectionLevel: CPointer<*>?): Int = checkHresult(abiIVssDifferentialSoftwareSnapshotMgmt3_14(ptr, pwszVolumeName, protectionLevel))
    fun GetVolumeProtectLevel(pwszVolumeName: CValuesRef<*>?, protectionLevel: CValuesRef<*>?): Int = memScoped { GetVolumeProtectLevel(pwszVolumeName?.getPointer(this), protectionLevel?.getPointer(this)) }
    fun ClearVolumeProtectFault(pwszVolumeName: CPointer<*>?): Int = checkHresult(abiIVssDifferentialSoftwareSnapshotMgmt3_15(ptr, pwszVolumeName))
    fun ClearVolumeProtectFault(pwszVolumeName: CValuesRef<*>?): Int = memScoped { ClearVolumeProtectFault(pwszVolumeName?.getPointer(this)) }
    fun DeleteUnusedDiffAreas(pwszDiffAreaVolumeName: CPointer<*>?): Int = checkHresult(abiIVssDifferentialSoftwareSnapshotMgmt3_16(ptr, pwszDiffAreaVolumeName))
    fun DeleteUnusedDiffAreas(pwszDiffAreaVolumeName: CValuesRef<*>?): Int = memScoped { DeleteUnusedDiffAreas(pwszDiffAreaVolumeName?.getPointer(this)) }
    fun QuerySnapshotDeltaBitmap(idSnapshotOlder: CValue<GUID>, idSnapshotYounger: CValue<GUID>, pcBlockSizePerBit: CPointer<*>?, pcBitmapLength: CPointer<*>?, ppbBitmap: CPointer<*>?): Int = checkHresult(abiIVssDifferentialSoftwareSnapshotMgmt3_17(ptr, idSnapshotOlder, idSnapshotYounger, pcBlockSizePerBit, pcBitmapLength, ppbBitmap))
    fun QuerySnapshotDeltaBitmap(idSnapshotOlder: CValue<GUID>, idSnapshotYounger: CValue<GUID>, pcBlockSizePerBit: CValuesRef<*>?, pcBitmapLength: CValuesRef<*>?, ppbBitmap: CValuesRef<*>?): Int = memScoped { QuerySnapshotDeltaBitmap(idSnapshotOlder, idSnapshotYounger, pcBlockSizePerBit?.getPointer(this), pcBitmapLength?.getPointer(this), ppbBitmap?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x383f7e71u, 0xa4c5u, 0x401fu, 0xb27ff826289f8458uL)
    }
}

interface IVssDifferentialSoftwareSnapshotMgmt3Impl : IVssDifferentialSoftwareSnapshotMgmt2Impl {
    fun SetVolumeProtectLevel(pwszVolumeName: COpaquePointer?, protectionLevel: Int): Int
    fun GetVolumeProtectLevel(pwszVolumeName: COpaquePointer?, protectionLevel: COpaquePointer?): Int
    fun ClearVolumeProtectFault(pwszVolumeName: COpaquePointer?): Int
    fun DeleteUnusedDiffAreas(pwszDiffAreaVolumeName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x383f7e71u, 0xa4c5u, 0x401fu, 0xb27ff826289f8458uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x383f7e71u, 0xa4c5u, 0x401fu, 0xb27ff826289f8458uL), guidOf(0x949d7353u, 0x675fu, 0x4275u, 0x8969f044c6277815uL), guidOf(0x214a0f28u, 0xb737u, 0x4026u, 0xb8474f9e37d79529uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Long -> implemented(self) { (it as IVssDifferentialSoftwareSnapshotMgmt3Impl).AddDiffArea(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Long -> implemented(self) { (it as IVssDifferentialSoftwareSnapshotMgmt3Impl).ChangeDiffAreaMaximumSize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVssDifferentialSoftwareSnapshotMgmt3Impl).QueryVolumesSupportedForDiffAreas(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVssDifferentialSoftwareSnapshotMgmt3Impl).QueryDiffAreasForVolume(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVssDifferentialSoftwareSnapshotMgmt3Impl).QueryDiffAreasOnVolume(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Long, a3: Int -> implemented(self) { (it as IVssDifferentialSoftwareSnapshotMgmt3Impl).ChangeDiffAreaMaximumSizeEx(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVssDifferentialSoftwareSnapshotMgmt3Impl).MigrateDiffAreas(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVssDifferentialSoftwareSnapshotMgmt3Impl).QueryMigrationStatus(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IVssDifferentialSoftwareSnapshotMgmt3Impl).SetVolumeProtectLevel(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVssDifferentialSoftwareSnapshotMgmt3Impl).GetVolumeProtectLevel(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssDifferentialSoftwareSnapshotMgmt3Impl).ClearVolumeProtectFault(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssDifferentialSoftwareSnapshotMgmt3Impl).DeleteUnusedDiffAreas(a0) } },
                null,
            ))
        }
    }
}

private fun abiIVssEnumMgmtObject_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIVssEnumMgmtObject_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVssEnumMgmtObject_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVssEnumMgmtObject_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVssEnumMgmtObject(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIVssEnumMgmtObject_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIVssEnumMgmtObject_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIVssEnumMgmtObject_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIVssEnumMgmtObject_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1954e6bu, 0x9254u, 0x4e6eu, 0x808cc9e05d007696uL)
    }
}

interface IVssEnumMgmtObjectImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1954e6bu, 0x9254u, 0x4e6eu, 0x808cc9e05d007696uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1954e6bu, 0x9254u, 0x4e6eu, 0x808cc9e05d007696uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVssEnumMgmtObjectImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IVssEnumMgmtObjectImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVssEnumMgmtObjectImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssEnumMgmtObjectImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIVssEnumObject_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIVssEnumObject_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVssEnumObject_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVssEnumObject_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVssEnumObject(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIVssEnumObject_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIVssEnumObject_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIVssEnumObject_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIVssEnumObject_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae1c7110u, 0x2f60u, 0x11d3u, 0x8a3900c04f72d8e3uL)
    }
}

interface IVssEnumObjectImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae1c7110u, 0x2f60u, 0x11d3u, 0x8a3900c04f72d8e3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xae1c7110u, 0x2f60u, 0x11d3u, 0x8a3900c04f72d8e3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVssEnumObjectImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IVssEnumObjectImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVssEnumObjectImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssEnumObjectImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIVssExamineWriterMetadata_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIVssExamineWriterMetadata_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIVssExamineWriterMetadata_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVssExamineWriterMetadata_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVssExamineWriterMetadata_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVssExamineWriterMetadata_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIVssExamineWriterMetadata_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVssExamineWriterMetadata_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssExamineWriterMetadata_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssExamineWriterMetadata_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssExamineWriterMetadata_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVssExamineWriterMetadata(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetIdentity(pidInstance: CPointer<*>?, pidWriter: CPointer<*>?, pbstrWriterName: CPointer<*>?, pUsage: CPointer<*>?, pSource: CPointer<*>?): Int = checkHresult(abiIVssExamineWriterMetadata_3(ptr, pidInstance, pidWriter, pbstrWriterName, pUsage, pSource))
    fun GetIdentity(pidInstance: CValuesRef<*>?, pidWriter: CValuesRef<*>?, pbstrWriterName: CValuesRef<*>?, pUsage: CValuesRef<*>?, pSource: CValuesRef<*>?): Int = memScoped { GetIdentity(pidInstance?.getPointer(this), pidWriter?.getPointer(this), pbstrWriterName?.getPointer(this), pUsage?.getPointer(this), pSource?.getPointer(this)) }
    fun GetFileCounts(pcIncludeFiles: CPointer<*>?, pcExcludeFiles: CPointer<*>?, pcComponents: CPointer<*>?): Int = checkHresult(abiIVssExamineWriterMetadata_4(ptr, pcIncludeFiles, pcExcludeFiles, pcComponents))
    fun GetFileCounts(pcIncludeFiles: CValuesRef<*>?, pcExcludeFiles: CValuesRef<*>?, pcComponents: CValuesRef<*>?): Int = memScoped { GetFileCounts(pcIncludeFiles?.getPointer(this), pcExcludeFiles?.getPointer(this), pcComponents?.getPointer(this)) }
    fun GetIncludeFile(iFile: UInt, ppFiledesc: CPointer<*>?): Int = checkHresult(abiIVssExamineWriterMetadata_5(ptr, iFile, ppFiledesc))
    fun GetIncludeFile(iFile: UInt, ppFiledesc: CValuesRef<*>?): Int = memScoped { GetIncludeFile(iFile, ppFiledesc?.getPointer(this)) }
    fun GetExcludeFile(iFile: UInt, ppFiledesc: CPointer<*>?): Int = checkHresult(abiIVssExamineWriterMetadata_6(ptr, iFile, ppFiledesc))
    fun GetExcludeFile(iFile: UInt, ppFiledesc: CValuesRef<*>?): Int = memScoped { GetExcludeFile(iFile, ppFiledesc?.getPointer(this)) }
    fun GetComponent(iComponent: UInt, ppComponent: CPointer<*>?): Int = checkHresult(abiIVssExamineWriterMetadata_7(ptr, iComponent, ppComponent))
    fun GetComponent(iComponent: UInt, ppComponent: CValuesRef<*>?): Int = memScoped { GetComponent(iComponent, ppComponent?.getPointer(this)) }
    fun GetRestoreMethod(pMethod: CPointer<*>?, pbstrService: CPointer<*>?, pbstrUserProcedure: CPointer<*>?, pwriterRestore: CPointer<*>?, pbRebootRequired: CPointer<*>?, pcMappings: CPointer<*>?): Int = checkHresult(abiIVssExamineWriterMetadata_8(ptr, pMethod, pbstrService, pbstrUserProcedure, pwriterRestore, pbRebootRequired, pcMappings))
    fun GetRestoreMethod(pMethod: CValuesRef<*>?, pbstrService: CValuesRef<*>?, pbstrUserProcedure: CValuesRef<*>?, pwriterRestore: CValuesRef<*>?, pbRebootRequired: CValuesRef<*>?, pcMappings: CValuesRef<*>?): Int = memScoped { GetRestoreMethod(pMethod?.getPointer(this), pbstrService?.getPointer(this), pbstrUserProcedure?.getPointer(this), pwriterRestore?.getPointer(this), pbRebootRequired?.getPointer(this), pcMappings?.getPointer(this)) }
    fun GetAlternateLocationMapping(iMapping: UInt, ppFiledesc: CPointer<*>?): Int = checkHresult(abiIVssExamineWriterMetadata_9(ptr, iMapping, ppFiledesc))
    fun GetAlternateLocationMapping(iMapping: UInt, ppFiledesc: CValuesRef<*>?): Int = memScoped { GetAlternateLocationMapping(iMapping, ppFiledesc?.getPointer(this)) }
    fun GetBackupSchema(pdwSchemaMask: CPointer<*>?): Int = checkHresult(abiIVssExamineWriterMetadata_10(ptr, pdwSchemaMask))
    fun GetBackupSchema(pdwSchemaMask: CValuesRef<*>?): Int = memScoped { GetBackupSchema(pdwSchemaMask?.getPointer(this)) }
    fun GetDocument(pDoc: CPointer<*>?): Int = checkHresult(abiIVssExamineWriterMetadata_11(ptr, pDoc))
    fun GetDocument(pDoc: CValuesRef<*>?): Int = memScoped { GetDocument(pDoc?.getPointer(this)) }
    fun SaveAsXML(pbstrXML: CPointer<*>?): Int = checkHresult(abiIVssExamineWriterMetadata_12(ptr, pbstrXML))
    fun SaveAsXML(pbstrXML: CValuesRef<*>?): Int = memScoped { SaveAsXML(pbstrXML?.getPointer(this)) }
    fun LoadFromXML(bstrXML: CPointer<*>?): Int = checkHresult(abiIVssExamineWriterMetadata_13(ptr, bstrXML))
    fun LoadFromXML(bstrXML: CValuesRef<*>?): Int = memScoped { LoadFromXML(bstrXML?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x902fcf7fu, 0xb7fdu, 0x42f8u, 0x81f1b2e400b1e5bduL)
    }
}

interface IVssExamineWriterMetadataImpl {
    fun GetIdentity(pidInstance: COpaquePointer?, pidWriter: COpaquePointer?, pbstrWriterName: COpaquePointer?, pUsage: COpaquePointer?, pSource: COpaquePointer?): Int
    fun GetFileCounts(pcIncludeFiles: COpaquePointer?, pcExcludeFiles: COpaquePointer?, pcComponents: COpaquePointer?): Int
    fun GetIncludeFile(iFile: UInt, ppFiledesc: COpaquePointer?): Int
    fun GetExcludeFile(iFile: UInt, ppFiledesc: COpaquePointer?): Int
    fun GetComponent(iComponent: UInt, ppComponent: COpaquePointer?): Int
    fun GetRestoreMethod(pMethod: COpaquePointer?, pbstrService: COpaquePointer?, pbstrUserProcedure: COpaquePointer?, pwriterRestore: COpaquePointer?, pbRebootRequired: COpaquePointer?, pcMappings: COpaquePointer?): Int
    fun GetAlternateLocationMapping(iMapping: UInt, ppFiledesc: COpaquePointer?): Int
    fun GetBackupSchema(pdwSchemaMask: COpaquePointer?): Int
    fun GetDocument(pDoc: COpaquePointer?): Int
    fun SaveAsXML(pbstrXML: COpaquePointer?): Int
    fun LoadFromXML(bstrXML: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x902fcf7fu, 0xb7fdu, 0x42f8u, 0x81f1b2e400b1e5bduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x902fcf7fu, 0xb7fdu, 0x42f8u, 0x81f1b2e400b1e5bduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataImpl).GetIdentity(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataImpl).GetFileCounts(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataImpl).GetIncludeFile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataImpl).GetExcludeFile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataImpl).GetComponent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataImpl).GetRestoreMethod(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataImpl).GetAlternateLocationMapping(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataImpl).GetBackupSchema(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataImpl).GetDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataImpl).SaveAsXML(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataImpl).LoadFromXML(a0) } },
            ))
        }
    }
}

private fun abiIVssExamineWriterMetadataEx_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

open class IVssExamineWriterMetadataEx(ptr: COpaquePointer) : IVssExamineWriterMetadata(ptr) {
    fun GetIdentityEx(pidInstance: CPointer<*>?, pidWriter: CPointer<*>?, pbstrWriterName: CPointer<*>?, pbstrInstanceName: CPointer<*>?, pUsage: CPointer<*>?, pSource: CPointer<*>?): Int = checkHresult(abiIVssExamineWriterMetadataEx_14(ptr, pidInstance, pidWriter, pbstrWriterName, pbstrInstanceName, pUsage, pSource))
    fun GetIdentityEx(pidInstance: CValuesRef<*>?, pidWriter: CValuesRef<*>?, pbstrWriterName: CValuesRef<*>?, pbstrInstanceName: CValuesRef<*>?, pUsage: CValuesRef<*>?, pSource: CValuesRef<*>?): Int = memScoped { GetIdentityEx(pidInstance?.getPointer(this), pidWriter?.getPointer(this), pbstrWriterName?.getPointer(this), pbstrInstanceName?.getPointer(this), pUsage?.getPointer(this), pSource?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e5ec0u, 0xca44u, 0x472bu, 0xb702e652db1c0451uL)
    }
}

interface IVssExamineWriterMetadataExImpl : IVssExamineWriterMetadataImpl {
    fun GetIdentityEx(pidInstance: COpaquePointer?, pidWriter: COpaquePointer?, pbstrWriterName: COpaquePointer?, pbstrInstanceName: COpaquePointer?, pUsage: COpaquePointer?, pSource: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e5ec0u, 0xca44u, 0x472bu, 0xb702e652db1c0451uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc0e5ec0u, 0xca44u, 0x472bu, 0xb702e652db1c0451uL), guidOf(0x902fcf7fu, 0xb7fdu, 0x42f8u, 0x81f1b2e400b1e5bduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataExImpl).GetIdentity(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataExImpl).GetFileCounts(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataExImpl).GetIncludeFile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataExImpl).GetExcludeFile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataExImpl).GetComponent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataExImpl).GetRestoreMethod(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataExImpl).GetAlternateLocationMapping(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataExImpl).GetBackupSchema(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataExImpl).GetDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataExImpl).SaveAsXML(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataExImpl).LoadFromXML(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataExImpl).GetIdentityEx(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIVssExamineWriterMetadataEx2_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVssExamineWriterMetadataEx2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssExamineWriterMetadataEx2_17(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IVssExamineWriterMetadataEx2(ptr: COpaquePointer) : IVssExamineWriterMetadataEx(ptr) {
    fun GetVersion(pdwMajorVersion: CPointer<*>?, pdwMinorVersion: CPointer<*>?): Int = checkHresult(abiIVssExamineWriterMetadataEx2_15(ptr, pdwMajorVersion, pdwMinorVersion))
    fun GetVersion(pdwMajorVersion: CValuesRef<*>?, pdwMinorVersion: CValuesRef<*>?): Int = memScoped { GetVersion(pdwMajorVersion?.getPointer(this), pdwMinorVersion?.getPointer(this)) }
    fun GetExcludeFromSnapshotCount(pcExcludedFromSnapshot: CPointer<*>?): Int = checkHresult(abiIVssExamineWriterMetadataEx2_16(ptr, pcExcludedFromSnapshot))
    fun GetExcludeFromSnapshotCount(pcExcludedFromSnapshot: CValuesRef<*>?): Int = memScoped { GetExcludeFromSnapshotCount(pcExcludedFromSnapshot?.getPointer(this)) }
    fun GetExcludeFromSnapshotFile(iFile: UInt, ppFiledesc: CPointer<*>?): Int = checkHresult(abiIVssExamineWriterMetadataEx2_17(ptr, iFile, ppFiledesc))
    fun GetExcludeFromSnapshotFile(iFile: UInt, ppFiledesc: CValuesRef<*>?): Int = memScoped { GetExcludeFromSnapshotFile(iFile, ppFiledesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce115780u, 0xa611u, 0x431bu, 0xb57fc38303ab6aeeuL)
    }
}

interface IVssExamineWriterMetadataEx2Impl : IVssExamineWriterMetadataExImpl {
    fun GetVersion(pdwMajorVersion: COpaquePointer?, pdwMinorVersion: COpaquePointer?): Int
    fun GetExcludeFromSnapshotCount(pcExcludedFromSnapshot: COpaquePointer?): Int
    fun GetExcludeFromSnapshotFile(iFile: UInt, ppFiledesc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce115780u, 0xa611u, 0x431bu, 0xb57fc38303ab6aeeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xce115780u, 0xa611u, 0x431bu, 0xb57fc38303ab6aeeuL), guidOf(0xc0e5ec0u, 0xca44u, 0x472bu, 0xb702e652db1c0451uL), guidOf(0x902fcf7fu, 0xb7fdu, 0x42f8u, 0x81f1b2e400b1e5bduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataEx2Impl).GetIdentity(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataEx2Impl).GetFileCounts(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataEx2Impl).GetIncludeFile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataEx2Impl).GetExcludeFile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataEx2Impl).GetComponent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataEx2Impl).GetRestoreMethod(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataEx2Impl).GetAlternateLocationMapping(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataEx2Impl).GetBackupSchema(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataEx2Impl).GetDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataEx2Impl).SaveAsXML(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataEx2Impl).LoadFromXML(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataEx2Impl).GetIdentityEx(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataEx2Impl).GetVersion(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataEx2Impl).GetExcludeFromSnapshotCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVssExamineWriterMetadataEx2Impl).GetExcludeFromSnapshotFile(a0, a1) } },
            ))
        }
    }
}

private fun abiIVssExpressWriter_3(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?, a2: Int, a3: UInt, a4: UInt, a5: UInt, a6: CPointer<*>?): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1), a2, a3.toInt(), a4.toInt(), a5.toInt(), address(a6)) }

private fun abiIVssExpressWriter_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIVssExpressWriter_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVssExpressWriter_6(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

open class IVssExpressWriter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateMetadata(writerId: CValue<GUID>, writerName: CPointer<*>?, usageType: Int, versionMajor: UInt, versionMinor: UInt, reserved: UInt, ppMetadata: CPointer<*>?): Int = checkHresult(abiIVssExpressWriter_3(ptr, writerId, writerName, usageType, versionMajor, versionMinor, reserved, ppMetadata))
    fun CreateMetadata(writerId: CValue<GUID>, writerName: CValuesRef<*>?, usageType: Int, versionMajor: UInt, versionMinor: UInt, reserved: UInt, ppMetadata: CValuesRef<*>?): Int = memScoped { CreateMetadata(writerId, writerName?.getPointer(this), usageType, versionMajor, versionMinor, reserved, ppMetadata?.getPointer(this)) }
    fun LoadMetadata(metadata: CPointer<*>?, reserved: UInt): Int = checkHresult(abiIVssExpressWriter_4(ptr, metadata, reserved))
    fun LoadMetadata(metadata: CValuesRef<*>?, reserved: UInt): Int = memScoped { LoadMetadata(metadata?.getPointer(this), reserved) }
    fun Register(): Int = checkHresult(abiIVssExpressWriter_5(ptr))
    fun Unregister(writerId: CValue<GUID>): Int = checkHresult(abiIVssExpressWriter_6(ptr, writerId))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe33affdcu, 0x59c7u, 0x47b1u, 0x97d54266598f6235uL)
    }
}

interface IVssExpressWriterImpl {
    fun LoadMetadata(metadata: COpaquePointer?, reserved: UInt): Int
    fun Register(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe33affdcu, 0x59c7u, 0x47b1u, 0x97d54266598f6235uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe33affdcu, 0x59c7u, 0x47b1u, 0x97d54266598f6235uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IVssExpressWriterImpl).LoadMetadata(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVssExpressWriterImpl).Register() } },
                null,
            ))
        }
    }
}

private fun abiIVssFileShareSnapshotProvider_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVssFileShareSnapshotProvider_4(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIVssFileShareSnapshotProvider_5(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: Int, a3: CPointer<*>?): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, a2, address(a3)) }

private fun abiIVssFileShareSnapshotProvider_6(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, a2, address(a3), address(a4)) }

private fun abiIVssFileShareSnapshotProvider_7(self: COpaquePointer?, a0: CValue<GUID>, a1: CValue<GUID>, a2: CPointer<*>?, a3: Int, a4: CValue<GUID>): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), byValue(a1.getPointer(this), sizeOf<GUID>()), address(a2), a3, byValue(a4.getPointer(this), sizeOf<GUID>())) }

private fun abiIVssFileShareSnapshotProvider_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVssFileShareSnapshotProvider_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIVssFileShareSnapshotProvider_10(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IVssFileShareSnapshotProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetContext(lContext: Int): Int = checkHresult(abiIVssFileShareSnapshotProvider_3(ptr, lContext))
    fun GetSnapshotProperties(SnapshotId: CValue<GUID>, pProp: CPointer<*>?): Int = checkHresult(abiIVssFileShareSnapshotProvider_4(ptr, SnapshotId, pProp))
    fun GetSnapshotProperties(SnapshotId: CValue<GUID>, pProp: CValuesRef<*>?): Int = memScoped { GetSnapshotProperties(SnapshotId, pProp?.getPointer(this)) }
    fun Query(QueriedObjectId: CValue<GUID>, eQueriedObjectType: Int, eReturnedObjectsType: Int, ppEnum: CPointer<*>?): Int = checkHresult(abiIVssFileShareSnapshotProvider_5(ptr, QueriedObjectId, eQueriedObjectType, eReturnedObjectsType, ppEnum))
    fun Query(QueriedObjectId: CValue<GUID>, eQueriedObjectType: Int, eReturnedObjectsType: Int, ppEnum: CValuesRef<*>?): Int = memScoped { Query(QueriedObjectId, eQueriedObjectType, eReturnedObjectsType, ppEnum?.getPointer(this)) }
    fun DeleteSnapshots(SourceObjectId: CValue<GUID>, eSourceObjectType: Int, bForceDelete: Int, plDeletedSnapshots: CPointer<*>?, pNondeletedSnapshotID: CPointer<*>?): Int = checkHresult(abiIVssFileShareSnapshotProvider_6(ptr, SourceObjectId, eSourceObjectType, bForceDelete, plDeletedSnapshots, pNondeletedSnapshotID))
    fun DeleteSnapshots(SourceObjectId: CValue<GUID>, eSourceObjectType: Int, bForceDelete: Int, plDeletedSnapshots: CValuesRef<*>?, pNondeletedSnapshotID: CValuesRef<*>?): Int = memScoped { DeleteSnapshots(SourceObjectId, eSourceObjectType, bForceDelete, plDeletedSnapshots?.getPointer(this), pNondeletedSnapshotID?.getPointer(this)) }
    fun BeginPrepareSnapshot(SnapshotSetId: CValue<GUID>, SnapshotId: CValue<GUID>, pwszSharePath: CPointer<*>?, lNewContext: Int, ProviderId: CValue<GUID>): Int = checkHresult(abiIVssFileShareSnapshotProvider_7(ptr, SnapshotSetId, SnapshotId, pwszSharePath, lNewContext, ProviderId))
    fun BeginPrepareSnapshot(SnapshotSetId: CValue<GUID>, SnapshotId: CValue<GUID>, pwszSharePath: CValuesRef<*>?, lNewContext: Int, ProviderId: CValue<GUID>): Int = memScoped { BeginPrepareSnapshot(SnapshotSetId, SnapshotId, pwszSharePath?.getPointer(this), lNewContext, ProviderId) }
    fun IsPathSupported(pwszSharePath: CPointer<*>?, pbSupportedByThisProvider: CPointer<*>?): Int = checkHresult(abiIVssFileShareSnapshotProvider_8(ptr, pwszSharePath, pbSupportedByThisProvider))
    fun IsPathSupported(pwszSharePath: CValuesRef<*>?, pbSupportedByThisProvider: CValuesRef<*>?): Int = memScoped { IsPathSupported(pwszSharePath?.getPointer(this), pbSupportedByThisProvider?.getPointer(this)) }
    fun IsPathSnapshotted(pwszSharePath: CPointer<*>?, pbSnapshotsPresent: CPointer<*>?, plSnapshotCompatibility: CPointer<*>?): Int = checkHresult(abiIVssFileShareSnapshotProvider_9(ptr, pwszSharePath, pbSnapshotsPresent, plSnapshotCompatibility))
    fun IsPathSnapshotted(pwszSharePath: CValuesRef<*>?, pbSnapshotsPresent: CValuesRef<*>?, plSnapshotCompatibility: CValuesRef<*>?): Int = memScoped { IsPathSnapshotted(pwszSharePath?.getPointer(this), pbSnapshotsPresent?.getPointer(this), plSnapshotCompatibility?.getPointer(this)) }
    fun SetSnapshotProperty(SnapshotId: CValue<GUID>, eSnapshotPropertyId: Int, vProperty: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIVssFileShareSnapshotProvider_10(ptr, SnapshotId, eSnapshotPropertyId, vProperty))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8636060u, 0x7c2eu, 0x11dfu, 0x8c4a0800200c9a66uL)
    }
}

interface IVssFileShareSnapshotProviderImpl {
    fun SetContext(lContext: Int): Int
    fun IsPathSupported(pwszSharePath: COpaquePointer?, pbSupportedByThisProvider: COpaquePointer?): Int
    fun IsPathSnapshotted(pwszSharePath: COpaquePointer?, pbSnapshotsPresent: COpaquePointer?, plSnapshotCompatibility: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8636060u, 0x7c2eu, 0x11dfu, 0x8c4a0800200c9a66uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc8636060u, 0x7c2eu, 0x11dfu, 0x8c4a0800200c9a66uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVssFileShareSnapshotProviderImpl).SetContext(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVssFileShareSnapshotProviderImpl).IsPathSupported(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVssFileShareSnapshotProviderImpl).IsPathSnapshotted(a0, a1, a2) } },
                null,
            ))
        }
    }
}

private fun abiIVssHardwareSnapshotProvider_3(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3), address(a4))

private fun abiIVssHardwareSnapshotProvider_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIVssHardwareSnapshotProvider_5(self: COpaquePointer?, a0: CValue<GUID>, a1: CValue<GUID>, a2: Int, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), byValue(a1.getPointer(this), sizeOf<GUID>()), a2, a3, address(a4), address(a5)) }

private fun abiIVssHardwareSnapshotProvider_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIVssHardwareSnapshotProvider_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIVssHardwareSnapshotProvider_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IVssHardwareSnapshotProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AreLunsSupported(lLunCount: Int, lContext: Int, rgwszDevices: CPointer<*>?, pLunInformation: CPointer<*>?, pbIsSupported: CPointer<*>?): Int = checkHresult(abiIVssHardwareSnapshotProvider_3(ptr, lLunCount, lContext, rgwszDevices, pLunInformation, pbIsSupported))
    fun AreLunsSupported(lLunCount: Int, lContext: Int, rgwszDevices: CValuesRef<*>?, pLunInformation: CValuesRef<*>?, pbIsSupported: CValuesRef<*>?): Int = memScoped { AreLunsSupported(lLunCount, lContext, rgwszDevices?.getPointer(this), pLunInformation?.getPointer(this), pbIsSupported?.getPointer(this)) }
    fun FillInLunInfo(wszDeviceName: CPointer<*>?, pLunInfo: CPointer<*>?, pbIsSupported: CPointer<*>?): Int = checkHresult(abiIVssHardwareSnapshotProvider_4(ptr, wszDeviceName, pLunInfo, pbIsSupported))
    fun FillInLunInfo(wszDeviceName: CValuesRef<*>?, pLunInfo: CValuesRef<*>?, pbIsSupported: CValuesRef<*>?): Int = memScoped { FillInLunInfo(wszDeviceName?.getPointer(this), pLunInfo?.getPointer(this), pbIsSupported?.getPointer(this)) }
    fun BeginPrepareSnapshot(SnapshotSetId: CValue<GUID>, SnapshotId: CValue<GUID>, lContext: Int, lLunCount: Int, rgDeviceNames: CPointer<*>?, rgLunInformation: CPointer<*>?): Int = checkHresult(abiIVssHardwareSnapshotProvider_5(ptr, SnapshotSetId, SnapshotId, lContext, lLunCount, rgDeviceNames, rgLunInformation))
    fun BeginPrepareSnapshot(SnapshotSetId: CValue<GUID>, SnapshotId: CValue<GUID>, lContext: Int, lLunCount: Int, rgDeviceNames: CValuesRef<*>?, rgLunInformation: CValuesRef<*>?): Int = memScoped { BeginPrepareSnapshot(SnapshotSetId, SnapshotId, lContext, lLunCount, rgDeviceNames?.getPointer(this), rgLunInformation?.getPointer(this)) }
    fun GetTargetLuns(lLunCount: Int, rgDeviceNames: CPointer<*>?, rgSourceLuns: CPointer<*>?, rgDestinationLuns: CPointer<*>?): Int = checkHresult(abiIVssHardwareSnapshotProvider_6(ptr, lLunCount, rgDeviceNames, rgSourceLuns, rgDestinationLuns))
    fun GetTargetLuns(lLunCount: Int, rgDeviceNames: CValuesRef<*>?, rgSourceLuns: CValuesRef<*>?, rgDestinationLuns: CValuesRef<*>?): Int = memScoped { GetTargetLuns(lLunCount, rgDeviceNames?.getPointer(this), rgSourceLuns?.getPointer(this), rgDestinationLuns?.getPointer(this)) }
    fun LocateLuns(lLunCount: Int, rgSourceLuns: CPointer<*>?): Int = checkHresult(abiIVssHardwareSnapshotProvider_7(ptr, lLunCount, rgSourceLuns))
    fun LocateLuns(lLunCount: Int, rgSourceLuns: CValuesRef<*>?): Int = memScoped { LocateLuns(lLunCount, rgSourceLuns?.getPointer(this)) }
    fun OnLunEmpty(wszDeviceName: CPointer<*>?, pInformation: CPointer<*>?): Int = checkHresult(abiIVssHardwareSnapshotProvider_8(ptr, wszDeviceName, pInformation))
    fun OnLunEmpty(wszDeviceName: CValuesRef<*>?, pInformation: CValuesRef<*>?): Int = memScoped { OnLunEmpty(wszDeviceName?.getPointer(this), pInformation?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9593a157u, 0x44e9u, 0x4344u, 0xbbeb44fbf9b06b10uL)
    }
}

interface IVssHardwareSnapshotProviderImpl {
    fun AreLunsSupported(lLunCount: Int, lContext: Int, rgwszDevices: COpaquePointer?, pLunInformation: COpaquePointer?, pbIsSupported: COpaquePointer?): Int
    fun FillInLunInfo(wszDeviceName: COpaquePointer?, pLunInfo: COpaquePointer?, pbIsSupported: COpaquePointer?): Int
    fun GetTargetLuns(lLunCount: Int, rgDeviceNames: COpaquePointer?, rgSourceLuns: COpaquePointer?, rgDestinationLuns: COpaquePointer?): Int
    fun LocateLuns(lLunCount: Int, rgSourceLuns: COpaquePointer?): Int
    fun OnLunEmpty(wszDeviceName: COpaquePointer?, pInformation: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9593a157u, 0x44e9u, 0x4344u, 0xbbeb44fbf9b06b10uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9593a157u, 0x44e9u, 0x4344u, 0xbbeb44fbf9b06b10uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IVssHardwareSnapshotProviderImpl).AreLunsSupported(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVssHardwareSnapshotProviderImpl).FillInLunInfo(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IVssHardwareSnapshotProviderImpl).GetTargetLuns(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IVssHardwareSnapshotProviderImpl).LocateLuns(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVssHardwareSnapshotProviderImpl).OnLunEmpty(a0, a1) } },
            ))
        }
    }
}

private fun abiIVssHardwareSnapshotProviderEx_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssHardwareSnapshotProviderEx_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt())

private fun abiIVssHardwareSnapshotProviderEx_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIVssHardwareSnapshotProviderEx_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

open class IVssHardwareSnapshotProviderEx(ptr: COpaquePointer) : IVssHardwareSnapshotProvider(ptr) {
    fun GetProviderCapabilities(pllOriginalCapabilityMask: CPointer<*>?): Int = checkHresult(abiIVssHardwareSnapshotProviderEx_9(ptr, pllOriginalCapabilityMask))
    fun GetProviderCapabilities(pllOriginalCapabilityMask: CValuesRef<*>?): Int = memScoped { GetProviderCapabilities(pllOriginalCapabilityMask?.getPointer(this)) }
    fun OnLunStateChange(pSnapshotLuns: CPointer<*>?, pOriginalLuns: CPointer<*>?, dwCount: UInt, dwFlags: UInt): Int = checkHresult(abiIVssHardwareSnapshotProviderEx_10(ptr, pSnapshotLuns, pOriginalLuns, dwCount, dwFlags))
    fun OnLunStateChange(pSnapshotLuns: CValuesRef<*>?, pOriginalLuns: CValuesRef<*>?, dwCount: UInt, dwFlags: UInt): Int = memScoped { OnLunStateChange(pSnapshotLuns?.getPointer(this), pOriginalLuns?.getPointer(this), dwCount, dwFlags) }
    fun ResyncLuns(pSourceLuns: CPointer<*>?, pTargetLuns: CPointer<*>?, dwCount: UInt, ppAsync: CPointer<*>?): Int = checkHresult(abiIVssHardwareSnapshotProviderEx_11(ptr, pSourceLuns, pTargetLuns, dwCount, ppAsync))
    fun ResyncLuns(pSourceLuns: CValuesRef<*>?, pTargetLuns: CValuesRef<*>?, dwCount: UInt, ppAsync: CValuesRef<*>?): Int = memScoped { ResyncLuns(pSourceLuns?.getPointer(this), pTargetLuns?.getPointer(this), dwCount, ppAsync?.getPointer(this)) }
    fun OnReuseLuns(pSnapshotLuns: CPointer<*>?, pOriginalLuns: CPointer<*>?, dwCount: UInt): Int = checkHresult(abiIVssHardwareSnapshotProviderEx_12(ptr, pSnapshotLuns, pOriginalLuns, dwCount))
    fun OnReuseLuns(pSnapshotLuns: CValuesRef<*>?, pOriginalLuns: CValuesRef<*>?, dwCount: UInt): Int = memScoped { OnReuseLuns(pSnapshotLuns?.getPointer(this), pOriginalLuns?.getPointer(this), dwCount) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7f5ba925u, 0xcdb1u, 0x4d11u, 0xa71f339eb7e709fduL)
    }
}

interface IVssHardwareSnapshotProviderExImpl : IVssHardwareSnapshotProviderImpl {
    fun GetProviderCapabilities(pllOriginalCapabilityMask: COpaquePointer?): Int
    fun OnLunStateChange(pSnapshotLuns: COpaquePointer?, pOriginalLuns: COpaquePointer?, dwCount: UInt, dwFlags: UInt): Int
    fun ResyncLuns(pSourceLuns: COpaquePointer?, pTargetLuns: COpaquePointer?, dwCount: UInt, ppAsync: COpaquePointer?): Int
    fun OnReuseLuns(pSnapshotLuns: COpaquePointer?, pOriginalLuns: COpaquePointer?, dwCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7f5ba925u, 0xcdb1u, 0x4d11u, 0xa71f339eb7e709fduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7f5ba925u, 0xcdb1u, 0x4d11u, 0xa71f339eb7e709fduL), guidOf(0x9593a157u, 0x44e9u, 0x4344u, 0xbbeb44fbf9b06b10uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IVssHardwareSnapshotProviderExImpl).AreLunsSupported(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVssHardwareSnapshotProviderExImpl).FillInLunInfo(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IVssHardwareSnapshotProviderExImpl).GetTargetLuns(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IVssHardwareSnapshotProviderExImpl).LocateLuns(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVssHardwareSnapshotProviderExImpl).OnLunEmpty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssHardwareSnapshotProviderExImpl).GetProviderCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt -> implemented(self) { (it as IVssHardwareSnapshotProviderExImpl).OnLunStateChange(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IVssHardwareSnapshotProviderExImpl).ResyncLuns(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IVssHardwareSnapshotProviderExImpl).OnReuseLuns(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIVssProviderCreateSnapshotSet_3(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIVssProviderCreateSnapshotSet_4(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIVssProviderCreateSnapshotSet_5(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIVssProviderCreateSnapshotSet_6(self: COpaquePointer?, a0: CValue<GUID>, a1: Int): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1) }

private fun abiIVssProviderCreateSnapshotSet_7(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIVssProviderCreateSnapshotSet_8(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIVssProviderCreateSnapshotSet_9(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

open class IVssProviderCreateSnapshotSet(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EndPrepareSnapshots(SnapshotSetId: CValue<GUID>): Int = checkHresult(abiIVssProviderCreateSnapshotSet_3(ptr, SnapshotSetId))
    fun PreCommitSnapshots(SnapshotSetId: CValue<GUID>): Int = checkHresult(abiIVssProviderCreateSnapshotSet_4(ptr, SnapshotSetId))
    fun CommitSnapshots(SnapshotSetId: CValue<GUID>): Int = checkHresult(abiIVssProviderCreateSnapshotSet_5(ptr, SnapshotSetId))
    fun PostCommitSnapshots(SnapshotSetId: CValue<GUID>, lSnapshotsCount: Int): Int = checkHresult(abiIVssProviderCreateSnapshotSet_6(ptr, SnapshotSetId, lSnapshotsCount))
    fun PreFinalCommitSnapshots(SnapshotSetId: CValue<GUID>): Int = checkHresult(abiIVssProviderCreateSnapshotSet_7(ptr, SnapshotSetId))
    fun PostFinalCommitSnapshots(SnapshotSetId: CValue<GUID>): Int = checkHresult(abiIVssProviderCreateSnapshotSet_8(ptr, SnapshotSetId))
    fun AbortSnapshots(SnapshotSetId: CValue<GUID>): Int = checkHresult(abiIVssProviderCreateSnapshotSet_9(ptr, SnapshotSetId))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f894e5bu, 0x1e39u, 0x4778u, 0x8e239abad9f0e08cuL)
    }
}

interface IVssProviderCreateSnapshotSetImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f894e5bu, 0x1e39u, 0x4778u, 0x8e239abad9f0e08cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5f894e5bu, 0x1e39u, 0x4778u, 0x8e239abad9f0e08cuL)), listOf(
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

private fun abiIVssProviderNotifications_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssProviderNotifications_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IVssProviderNotifications(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnLoad(pCallback: CPointer<*>?): Int = checkHresult(abiIVssProviderNotifications_3(ptr, pCallback))
    fun OnLoad(pCallback: CValuesRef<*>?): Int = memScoped { OnLoad(pCallback?.getPointer(this)) }
    fun OnUnload(bForceUnload: Int): Int = checkHresult(abiIVssProviderNotifications_4(ptr, bForceUnload))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe561901fu, 0x3a5u, 0x4afeu, 0x86d072baeece7004uL)
    }
}

interface IVssProviderNotificationsImpl {
    fun OnLoad(pCallback: COpaquePointer?): Int
    fun OnUnload(bForceUnload: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe561901fu, 0x3a5u, 0x4afeu, 0x86d072baeece7004uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe561901fu, 0x3a5u, 0x4afeu, 0x86d072baeece7004uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssProviderNotificationsImpl).OnLoad(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVssProviderNotificationsImpl).OnUnload(a0) } },
            ))
        }
    }
}

private fun abiIVssSnapshotMgmt_3(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?, a2: CPointer<*>?): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1), address(a2)) }

private fun abiIVssSnapshotMgmt_4(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: CPointer<*>?): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, address(a2)) }

private fun abiIVssSnapshotMgmt_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>, a2: CPointer<*>?): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>()), address(a2)) }

open class IVssSnapshotMgmt(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProviderMgmtInterface(ProviderId: CValue<GUID>, InterfaceId: CPointer<*>?, ppItf: CPointer<*>?): Int = checkHresult(abiIVssSnapshotMgmt_3(ptr, ProviderId, InterfaceId, ppItf))
    fun GetProviderMgmtInterface(ProviderId: CValue<GUID>, InterfaceId: CValuesRef<*>?, ppItf: CValuesRef<*>?): Int = memScoped { GetProviderMgmtInterface(ProviderId, InterfaceId?.getPointer(this), ppItf?.getPointer(this)) }
    fun QueryVolumesSupportedForSnapshots(ProviderId: CValue<GUID>, lContext: Int, ppEnum: CPointer<*>?): Int = checkHresult(abiIVssSnapshotMgmt_4(ptr, ProviderId, lContext, ppEnum))
    fun QueryVolumesSupportedForSnapshots(ProviderId: CValue<GUID>, lContext: Int, ppEnum: CValuesRef<*>?): Int = memScoped { QueryVolumesSupportedForSnapshots(ProviderId, lContext, ppEnum?.getPointer(this)) }
    fun QuerySnapshotsByVolume(pwszVolumeName: CPointer<*>?, ProviderId: CValue<GUID>, ppEnum: CPointer<*>?): Int = checkHresult(abiIVssSnapshotMgmt_5(ptr, pwszVolumeName, ProviderId, ppEnum))
    fun QuerySnapshotsByVolume(pwszVolumeName: CValuesRef<*>?, ProviderId: CValue<GUID>, ppEnum: CValuesRef<*>?): Int = memScoped { QuerySnapshotsByVolume(pwszVolumeName?.getPointer(this), ProviderId, ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa7df749u, 0x66e7u, 0x4986u, 0xa27fe2f04ae53772uL)
    }
}

interface IVssSnapshotMgmtImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa7df749u, 0x66e7u, 0x4986u, 0xa27fe2f04ae53772uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfa7df749u, 0x66e7u, 0x4986u, 0xa27fe2f04ae53772uL)), listOf(
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIVssSnapshotMgmt2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVssSnapshotMgmt2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetMinDiffAreaSize(pllMinDiffAreaSize: CPointer<*>?): Int = checkHresult(abiIVssSnapshotMgmt2_3(ptr, pllMinDiffAreaSize))
    fun GetMinDiffAreaSize(pllMinDiffAreaSize: CValuesRef<*>?): Int = memScoped { GetMinDiffAreaSize(pllMinDiffAreaSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf61ec39u, 0xfe82u, 0x45f2u, 0xa3f0768b5d427102uL)
    }
}

interface IVssSnapshotMgmt2Impl {
    fun GetMinDiffAreaSize(pllMinDiffAreaSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf61ec39u, 0xfe82u, 0x45f2u, 0xa3f0768b5d427102uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf61ec39u, 0xfe82u, 0x45f2u, 0xa3f0768b5d427102uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVssSnapshotMgmt2Impl).GetMinDiffAreaSize(a0) } },
            ))
        }
    }
}

private fun abiIVssSoftwareSnapshotProvider_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVssSoftwareSnapshotProvider_4(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIVssSoftwareSnapshotProvider_5(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: Int, a3: CPointer<*>?): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, a2, address(a3)) }

private fun abiIVssSoftwareSnapshotProvider_6(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, a2, address(a3), address(a4)) }

private fun abiIVssSoftwareSnapshotProvider_7(self: COpaquePointer?, a0: CValue<GUID>, a1: CValue<GUID>, a2: CPointer<*>?, a3: Int): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), byValue(a1.getPointer(this), sizeOf<GUID>()), address(a2), a3) }

private fun abiIVssSoftwareSnapshotProvider_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVssSoftwareSnapshotProvider_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIVssSoftwareSnapshotProvider_10(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIVssSoftwareSnapshotProvider_11(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIVssSoftwareSnapshotProvider_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IVssSoftwareSnapshotProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetContext(lContext: Int): Int = checkHresult(abiIVssSoftwareSnapshotProvider_3(ptr, lContext))
    fun GetSnapshotProperties(SnapshotId: CValue<GUID>, pProp: CPointer<*>?): Int = checkHresult(abiIVssSoftwareSnapshotProvider_4(ptr, SnapshotId, pProp))
    fun GetSnapshotProperties(SnapshotId: CValue<GUID>, pProp: CValuesRef<*>?): Int = memScoped { GetSnapshotProperties(SnapshotId, pProp?.getPointer(this)) }
    fun Query(QueriedObjectId: CValue<GUID>, eQueriedObjectType: Int, eReturnedObjectsType: Int, ppEnum: CPointer<*>?): Int = checkHresult(abiIVssSoftwareSnapshotProvider_5(ptr, QueriedObjectId, eQueriedObjectType, eReturnedObjectsType, ppEnum))
    fun Query(QueriedObjectId: CValue<GUID>, eQueriedObjectType: Int, eReturnedObjectsType: Int, ppEnum: CValuesRef<*>?): Int = memScoped { Query(QueriedObjectId, eQueriedObjectType, eReturnedObjectsType, ppEnum?.getPointer(this)) }
    fun DeleteSnapshots(SourceObjectId: CValue<GUID>, eSourceObjectType: Int, bForceDelete: Int, plDeletedSnapshots: CPointer<*>?, pNondeletedSnapshotID: CPointer<*>?): Int = checkHresult(abiIVssSoftwareSnapshotProvider_6(ptr, SourceObjectId, eSourceObjectType, bForceDelete, plDeletedSnapshots, pNondeletedSnapshotID))
    fun DeleteSnapshots(SourceObjectId: CValue<GUID>, eSourceObjectType: Int, bForceDelete: Int, plDeletedSnapshots: CValuesRef<*>?, pNondeletedSnapshotID: CValuesRef<*>?): Int = memScoped { DeleteSnapshots(SourceObjectId, eSourceObjectType, bForceDelete, plDeletedSnapshots?.getPointer(this), pNondeletedSnapshotID?.getPointer(this)) }
    fun BeginPrepareSnapshot(SnapshotSetId: CValue<GUID>, SnapshotId: CValue<GUID>, pwszVolumeName: CPointer<*>?, lNewContext: Int): Int = checkHresult(abiIVssSoftwareSnapshotProvider_7(ptr, SnapshotSetId, SnapshotId, pwszVolumeName, lNewContext))
    fun BeginPrepareSnapshot(SnapshotSetId: CValue<GUID>, SnapshotId: CValue<GUID>, pwszVolumeName: CValuesRef<*>?, lNewContext: Int): Int = memScoped { BeginPrepareSnapshot(SnapshotSetId, SnapshotId, pwszVolumeName?.getPointer(this), lNewContext) }
    fun IsVolumeSupported(pwszVolumeName: CPointer<*>?, pbSupportedByThisProvider: CPointer<*>?): Int = checkHresult(abiIVssSoftwareSnapshotProvider_8(ptr, pwszVolumeName, pbSupportedByThisProvider))
    fun IsVolumeSupported(pwszVolumeName: CValuesRef<*>?, pbSupportedByThisProvider: CValuesRef<*>?): Int = memScoped { IsVolumeSupported(pwszVolumeName?.getPointer(this), pbSupportedByThisProvider?.getPointer(this)) }
    fun IsVolumeSnapshotted(pwszVolumeName: CPointer<*>?, pbSnapshotsPresent: CPointer<*>?, plSnapshotCompatibility: CPointer<*>?): Int = checkHresult(abiIVssSoftwareSnapshotProvider_9(ptr, pwszVolumeName, pbSnapshotsPresent, plSnapshotCompatibility))
    fun IsVolumeSnapshotted(pwszVolumeName: CValuesRef<*>?, pbSnapshotsPresent: CValuesRef<*>?, plSnapshotCompatibility: CValuesRef<*>?): Int = memScoped { IsVolumeSnapshotted(pwszVolumeName?.getPointer(this), pbSnapshotsPresent?.getPointer(this), plSnapshotCompatibility?.getPointer(this)) }
    fun SetSnapshotProperty(SnapshotId: CValue<GUID>, eSnapshotPropertyId: Int, vProperty: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIVssSoftwareSnapshotProvider_10(ptr, SnapshotId, eSnapshotPropertyId, vProperty))
    fun RevertToSnapshot(SnapshotId: CValue<GUID>): Int = checkHresult(abiIVssSoftwareSnapshotProvider_11(ptr, SnapshotId))
    fun QueryRevertStatus(pwszVolume: CPointer<*>?, ppAsync: CPointer<*>?): Int = checkHresult(abiIVssSoftwareSnapshotProvider_12(ptr, pwszVolume, ppAsync))
    fun QueryRevertStatus(pwszVolume: CValuesRef<*>?, ppAsync: CValuesRef<*>?): Int = memScoped { QueryRevertStatus(pwszVolume?.getPointer(this), ppAsync?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x609e123eu, 0x2c5au, 0x44d3u, 0x8f010b1d9a47d1ffuL)
    }
}

interface IVssSoftwareSnapshotProviderImpl {
    fun SetContext(lContext: Int): Int
    fun IsVolumeSupported(pwszVolumeName: COpaquePointer?, pbSupportedByThisProvider: COpaquePointer?): Int
    fun IsVolumeSnapshotted(pwszVolumeName: COpaquePointer?, pbSnapshotsPresent: COpaquePointer?, plSnapshotCompatibility: COpaquePointer?): Int
    fun QueryRevertStatus(pwszVolume: COpaquePointer?, ppAsync: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x609e123eu, 0x2c5au, 0x44d3u, 0x8f010b1d9a47d1ffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x609e123eu, 0x2c5au, 0x44d3u, 0x8f010b1d9a47d1ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVssSoftwareSnapshotProviderImpl).SetContext(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVssSoftwareSnapshotProviderImpl).IsVolumeSupported(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVssSoftwareSnapshotProviderImpl).IsVolumeSnapshotted(a0, a1, a2) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVssSoftwareSnapshotProviderImpl).QueryRevertStatus(a0, a1) } },
            ))
        }
    }
}

private fun abiIVssWMComponent_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssWMComponent_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssWMComponent_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVssWMComponent_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVssWMComponent_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVssWMComponent_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IVssWMComponent(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetComponentInfo(ppInfo: CPointer<*>?): Int = checkHresult(abiIVssWMComponent_3(ptr, ppInfo))
    fun GetComponentInfo(ppInfo: CValuesRef<*>?): Int = memScoped { GetComponentInfo(ppInfo?.getPointer(this)) }
    fun FreeComponentInfo(pInfo: CPointer<*>?): Int = checkHresult(abiIVssWMComponent_4(ptr, pInfo))
    fun FreeComponentInfo(pInfo: CValuesRef<*>?): Int = memScoped { FreeComponentInfo(pInfo?.getPointer(this)) }
    fun GetFile(iFile: UInt, ppFiledesc: CPointer<*>?): Int = checkHresult(abiIVssWMComponent_5(ptr, iFile, ppFiledesc))
    fun GetFile(iFile: UInt, ppFiledesc: CValuesRef<*>?): Int = memScoped { GetFile(iFile, ppFiledesc?.getPointer(this)) }
    fun GetDatabaseFile(iDBFile: UInt, ppFiledesc: CPointer<*>?): Int = checkHresult(abiIVssWMComponent_6(ptr, iDBFile, ppFiledesc))
    fun GetDatabaseFile(iDBFile: UInt, ppFiledesc: CValuesRef<*>?): Int = memScoped { GetDatabaseFile(iDBFile, ppFiledesc?.getPointer(this)) }
    fun GetDatabaseLogFile(iDbLogFile: UInt, ppFiledesc: CPointer<*>?): Int = checkHresult(abiIVssWMComponent_7(ptr, iDbLogFile, ppFiledesc))
    fun GetDatabaseLogFile(iDbLogFile: UInt, ppFiledesc: CValuesRef<*>?): Int = memScoped { GetDatabaseLogFile(iDbLogFile, ppFiledesc?.getPointer(this)) }
    fun GetDependency(iDependency: UInt, ppDependency: CPointer<*>?): Int = checkHresult(abiIVssWMComponent_8(ptr, iDependency, ppDependency))
    fun GetDependency(iDependency: UInt, ppDependency: CValuesRef<*>?): Int = memScoped { GetDependency(iDependency, ppDependency?.getPointer(this)) }
}

private fun abiIVssWMDependency_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssWMDependency_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssWMDependency_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVssWMDependency(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetWriterId(pWriterId: CPointer<*>?): Int = checkHresult(abiIVssWMDependency_3(ptr, pWriterId))
    fun GetWriterId(pWriterId: CValuesRef<*>?): Int = memScoped { GetWriterId(pWriterId?.getPointer(this)) }
    fun GetLogicalPath(pbstrLogicalPath: CPointer<*>?): Int = checkHresult(abiIVssWMDependency_4(ptr, pbstrLogicalPath))
    fun GetLogicalPath(pbstrLogicalPath: CValuesRef<*>?): Int = memScoped { GetLogicalPath(pbstrLogicalPath?.getPointer(this)) }
    fun GetComponentName(pbstrComponentName: CPointer<*>?): Int = checkHresult(abiIVssWMDependency_5(ptr, pbstrComponentName))
    fun GetComponentName(pbstrComponentName: CValuesRef<*>?): Int = memScoped { GetComponentName(pbstrComponentName?.getPointer(this)) }
}

private fun abiIVssWMFiledesc_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssWMFiledesc_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssWMFiledesc_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssWMFiledesc_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssWMFiledesc_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVssWMFiledesc(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPath(pbstrPath: CPointer<*>?): Int = checkHresult(abiIVssWMFiledesc_3(ptr, pbstrPath))
    fun GetPath(pbstrPath: CValuesRef<*>?): Int = memScoped { GetPath(pbstrPath?.getPointer(this)) }
    fun GetFilespec(pbstrFilespec: CPointer<*>?): Int = checkHresult(abiIVssWMFiledesc_4(ptr, pbstrFilespec))
    fun GetFilespec(pbstrFilespec: CValuesRef<*>?): Int = memScoped { GetFilespec(pbstrFilespec?.getPointer(this)) }
    fun GetRecursive(pbRecursive: CPointer<*>?): Int = checkHresult(abiIVssWMFiledesc_5(ptr, pbRecursive))
    fun GetRecursive(pbRecursive: CValuesRef<*>?): Int = memScoped { GetRecursive(pbRecursive?.getPointer(this)) }
    fun GetAlternateLocation(pbstrAlternateLocation: CPointer<*>?): Int = checkHresult(abiIVssWMFiledesc_6(ptr, pbstrAlternateLocation))
    fun GetAlternateLocation(pbstrAlternateLocation: CValuesRef<*>?): Int = memScoped { GetAlternateLocation(pbstrAlternateLocation?.getPointer(this)) }
    fun GetBackupTypeMask(pdwTypeMask: CPointer<*>?): Int = checkHresult(abiIVssWMFiledesc_7(ptr, pdwTypeMask))
    fun GetBackupTypeMask(pdwTypeMask: CValuesRef<*>?): Int = memScoped { GetBackupTypeMask(pdwTypeMask?.getPointer(this)) }
}

private fun abiIVssWriterComponents_0(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 0).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVssWriterComponents_1(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 1).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVssWriterComponents_2(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 2).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IVssWriterComponents(ptr: COpaquePointer) : ComObject(ptr) {
    fun GetComponentCount(pcComponents: CPointer<*>?): Int = checkHresult(abiIVssWriterComponents_0(ptr, pcComponents))
    fun GetComponentCount(pcComponents: CValuesRef<*>?): Int = memScoped { GetComponentCount(pcComponents?.getPointer(this)) }
    fun GetWriterInfo(pidInstance: CPointer<*>?, pidWriter: CPointer<*>?): Int = checkHresult(abiIVssWriterComponents_1(ptr, pidInstance, pidWriter))
    fun GetWriterInfo(pidInstance: CValuesRef<*>?, pidWriter: CValuesRef<*>?): Int = memScoped { GetWriterInfo(pidInstance?.getPointer(this), pidWriter?.getPointer(this)) }
    fun GetComponent(iComponent: UInt, ppComponent: CPointer<*>?): Int = checkHresult(abiIVssWriterComponents_2(ptr, iComponent, ppComponent))
    fun GetComponent(iComponent: UInt, ppComponent: CValuesRef<*>?): Int = memScoped { GetComponent(iComponent, ppComponent?.getPointer(this)) }
}

open class IVssWriterComponentsExt(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
}

val VSSCoordinator: CValue<GUID> get() = guidOf(0xe579ab5fu, 0x1cc4u, 0x44b4u, 0xbed9de0991ff0623uL)

typealias VSS_ALTERNATE_WRITER_STATE = Int

const val VSS_AWS_UNDEFINED: Int = 0

const val VSS_AWS_NO_ALTERNATE_WRITER: Int = 1

const val VSS_AWS_ALTERNATE_WRITER_EXISTS: Int = 2

const val VSS_AWS_THIS_IS_ALTERNATE_WRITER: Int = 3

typealias VSS_APPLICATION_LEVEL = Int

const val VSS_APP_UNKNOWN: Int = 0

const val VSS_APP_SYSTEM: Int = 1

const val VSS_APP_BACK_END: Int = 2

const val VSS_APP_FRONT_END: Int = 3

const val VSS_APP_SYSTEM_RM: Int = 4

const val VSS_APP_AUTO: Int = -1

typealias VSS_BACKUP_SCHEMA = Int

const val VSS_BS_UNDEFINED: Int = 0

const val VSS_BS_DIFFERENTIAL: Int = 1

const val VSS_BS_INCREMENTAL: Int = 2

const val VSS_BS_EXCLUSIVE_INCREMENTAL_DIFFERENTIAL: Int = 4

const val VSS_BS_LOG: Int = 8

const val VSS_BS_COPY: Int = 16

const val VSS_BS_TIMESTAMPED: Int = 32

const val VSS_BS_LAST_MODIFY: Int = 64

const val VSS_BS_LSN: Int = 128

const val VSS_BS_WRITER_SUPPORTS_NEW_TARGET: Int = 256

const val VSS_BS_WRITER_SUPPORTS_RESTORE_WITH_MOVE: Int = 512

const val VSS_BS_INDEPENDENT_SYSTEM_STATE: Int = 1024

const val VSS_BS_ROLLFORWARD_RESTORE: Int = 4096

const val VSS_BS_RESTORE_RENAME: Int = 8192

const val VSS_BS_AUTHORITATIVE_RESTORE: Int = 16384

const val VSS_BS_WRITER_SUPPORTS_PARALLEL_RESTORES: Int = 32768

typealias VSS_BACKUP_TYPE = Int

const val VSS_BT_UNDEFINED: Int = 0

const val VSS_BT_FULL: Int = 1

const val VSS_BT_INCREMENTAL: Int = 2

const val VSS_BT_DIFFERENTIAL: Int = 3

const val VSS_BT_LOG: Int = 4

const val VSS_BT_COPY: Int = 5

const val VSS_BT_OTHER: Int = 6

class VSS_COMPONENTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var bstrLogicalPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var bstrComponentName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var bstrCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pbIcon: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cbIcon: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var bRestoreMetadata: UByte
        get() = memberAt<UByteVar>(44L).value
        set(value) {
            memberAt<UByteVar>(44L).value = value
        }
    var bNotifyOnBackupComplete: UByte
        get() = memberAt<UByteVar>(45L).value
        set(value) {
            memberAt<UByteVar>(45L).value = value
        }
    var bSelectable: UByte
        get() = memberAt<UByteVar>(46L).value
        set(value) {
            memberAt<UByteVar>(46L).value = value
        }
    var bSelectableForRestore: UByte
        get() = memberAt<UByteVar>(47L).value
        set(value) {
            memberAt<UByteVar>(47L).value = value
        }
    var dwComponentFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var cFileCount: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var cDatabases: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var cLogFiles: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var cDependencies: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
}

typealias VSS_COMPONENT_FLAGS = Int

const val VSS_CF_BACKUP_RECOVERY: Int = 1

const val VSS_CF_APP_ROLLBACK_RECOVERY: Int = 2

const val VSS_CF_NOT_SYSTEM_STATE: Int = 4

typealias VSS_COMPONENT_TYPE = Int

const val VSS_CT_UNDEFINED: Int = 0

const val VSS_CT_DATABASE: Int = 1

const val VSS_CT_FILEGROUP: Int = 2

class VSS_DIFF_AREA_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var m_pwszVolumeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var m_pwszDiffAreaVolumeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var m_llMaximumDiffSpace: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var m_llAllocatedDiffSpace: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var m_llUsedDiffSpace: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
}

class VSS_DIFF_VOLUME_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var m_pwszVolumeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var m_pwszVolumeDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var m_llVolumeFreeSpace: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var m_llVolumeTotalSpace: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
}

typealias VSS_FILE_RESTORE_STATUS = Int

const val VSS_RS_UNDEFINED: Int = 0

const val VSS_RS_NONE: Int = 1

const val VSS_RS_ALL: Int = 2

const val VSS_RS_FAILED: Int = 3

typealias VSS_FILE_SPEC_BACKUP_TYPE = Int

const val VSS_FSBT_FULL_BACKUP_REQUIRED: Int = 1

const val VSS_FSBT_DIFFERENTIAL_BACKUP_REQUIRED: Int = 2

const val VSS_FSBT_INCREMENTAL_BACKUP_REQUIRED: Int = 4

const val VSS_FSBT_LOG_BACKUP_REQUIRED: Int = 8

const val VSS_FSBT_FULL_SNAPSHOT_REQUIRED: Int = 256

const val VSS_FSBT_DIFFERENTIAL_SNAPSHOT_REQUIRED: Int = 512

const val VSS_FSBT_INCREMENTAL_SNAPSHOT_REQUIRED: Int = 1024

const val VSS_FSBT_LOG_SNAPSHOT_REQUIRED: Int = 2048

const val VSS_FSBT_CREATED_DURING_BACKUP: Int = 65536

const val VSS_FSBT_ALL_BACKUP_REQUIRED: Int = 15

const val VSS_FSBT_ALL_SNAPSHOT_REQUIRED: Int = 3840

typealias VSS_HARDWARE_OPTIONS = Int

const val VSS_BREAKEX_FLAG_MASK_LUNS: Int = 1

const val VSS_BREAKEX_FLAG_MAKE_READ_WRITE: Int = 2

const val VSS_BREAKEX_FLAG_REVERT_IDENTITY_ALL: Int = 4

const val VSS_BREAKEX_FLAG_REVERT_IDENTITY_NONE: Int = 8

const val VSS_ONLUNSTATECHANGE_NOTIFY_READ_WRITE: Int = 256

const val VSS_ONLUNSTATECHANGE_NOTIFY_LUN_PRE_RECOVERY: Int = 512

const val VSS_ONLUNSTATECHANGE_NOTIFY_LUN_POST_RECOVERY: Int = 1024

const val VSS_ONLUNSTATECHANGE_DO_MASK_LUNS: Int = 2048

class VSS_MGMT_OBJECT_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Obj: VSS_MGMT_OBJECT_UNION get() = memberAt(8L)
}

typealias VSS_MGMT_OBJECT_TYPE = Int

const val VSS_MGMT_OBJECT_UNKNOWN: Int = 0

const val VSS_MGMT_OBJECT_VOLUME: Int = 1

const val VSS_MGMT_OBJECT_DIFF_VOLUME: Int = 2

const val VSS_MGMT_OBJECT_DIFF_AREA: Int = 3

class VSS_MGMT_OBJECT_UNION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val Vol: VSS_VOLUME_PROP get() = memberAt(0L)
    val DiffVol: VSS_DIFF_VOLUME_PROP get() = memberAt(0L)
    val DiffArea: VSS_DIFF_AREA_PROP get() = memberAt(0L)
}

class VSS_OBJECT_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Obj: VSS_OBJECT_UNION get() = memberAt(8L)
}

typealias VSS_OBJECT_TYPE = Int

const val VSS_OBJECT_UNKNOWN: Int = 0

const val VSS_OBJECT_NONE: Int = 1

const val VSS_OBJECT_SNAPSHOT_SET: Int = 2

const val VSS_OBJECT_SNAPSHOT: Int = 3

const val VSS_OBJECT_PROVIDER: Int = 4

const val VSS_OBJECT_TYPE_COUNT: Int = 5

class VSS_OBJECT_UNION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    val Snap: VSS_SNAPSHOT_PROP get() = memberAt(0L)
    val Prov: VSS_PROVIDER_PROP get() = memberAt(0L)
}

typealias VSS_PROTECTION_FAULT = Int

const val VSS_PROTECTION_FAULT_NONE: Int = 0

const val VSS_PROTECTION_FAULT_DIFF_AREA_MISSING: Int = 1

const val VSS_PROTECTION_FAULT_IO_FAILURE_DURING_ONLINE: Int = 2

const val VSS_PROTECTION_FAULT_META_DATA_CORRUPTION: Int = 3

const val VSS_PROTECTION_FAULT_MEMORY_ALLOCATION_FAILURE: Int = 4

const val VSS_PROTECTION_FAULT_MAPPED_MEMORY_FAILURE: Int = 5

const val VSS_PROTECTION_FAULT_COW_READ_FAILURE: Int = 6

const val VSS_PROTECTION_FAULT_COW_WRITE_FAILURE: Int = 7

const val VSS_PROTECTION_FAULT_DIFF_AREA_FULL: Int = 8

const val VSS_PROTECTION_FAULT_GROW_TOO_SLOW: Int = 9

const val VSS_PROTECTION_FAULT_GROW_FAILED: Int = 10

const val VSS_PROTECTION_FAULT_DESTROY_ALL_SNAPSHOTS: Int = 11

const val VSS_PROTECTION_FAULT_FILE_SYSTEM_FAILURE: Int = 12

const val VSS_PROTECTION_FAULT_IO_FAILURE: Int = 13

const val VSS_PROTECTION_FAULT_DIFF_AREA_REMOVED: Int = 14

const val VSS_PROTECTION_FAULT_EXTERNAL_WRITER_TO_DIFF_AREA: Int = 15

const val VSS_PROTECTION_FAULT_MOUNT_DURING_CLUSTER_OFFLINE: Int = 16

typealias VSS_PROTECTION_LEVEL = Int

const val VSS_PROTECTION_LEVEL_ORIGINAL_VOLUME: Int = 0

const val VSS_PROTECTION_LEVEL_SNAPSHOT: Int = 1

typealias VSS_PROVIDER_CAPABILITIES = Int

const val VSS_PRV_CAPABILITY_LEGACY: Int = 1

const val VSS_PRV_CAPABILITY_COMPLIANT: Int = 2

const val VSS_PRV_CAPABILITY_LUN_REPOINT: Int = 4

const val VSS_PRV_CAPABILITY_LUN_RESYNC: Int = 8

const val VSS_PRV_CAPABILITY_OFFLINE_CREATION: Int = 16

const val VSS_PRV_CAPABILITY_MULTIPLE_IMPORT: Int = 32

const val VSS_PRV_CAPABILITY_RECYCLING: Int = 64

const val VSS_PRV_CAPABILITY_PLEX: Int = 128

const val VSS_PRV_CAPABILITY_DIFFERENTIAL: Int = 256

const val VSS_PRV_CAPABILITY_CLUSTERED: Int = 512

class VSS_PROVIDER_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val m_ProviderId: GUID get() = memberAt(0L)
    var m_pwszProviderName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var m_eProviderType: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var m_pwszProviderVersion: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val m_ProviderVersionId: GUID get() = memberAt(40L)
    val m_ClassId: GUID get() = memberAt(56L)
}

typealias VSS_PROVIDER_TYPE = Int

const val VSS_PROV_UNKNOWN: Int = 0

const val VSS_PROV_SYSTEM: Int = 1

const val VSS_PROV_SOFTWARE: Int = 2

const val VSS_PROV_HARDWARE: Int = 3

const val VSS_PROV_FILESHARE: Int = 4

typealias VSS_RECOVERY_OPTIONS = Int

const val VSS_RECOVERY_REVERT_IDENTITY_ALL: Int = 256

const val VSS_RECOVERY_NO_VOLUME_CHECK: Int = 512

typealias VSS_RESTOREMETHOD_ENUM = Int

const val VSS_RME_UNDEFINED: Int = 0

const val VSS_RME_RESTORE_IF_NOT_THERE: Int = 1

const val VSS_RME_RESTORE_IF_CAN_REPLACE: Int = 2

const val VSS_RME_STOP_RESTORE_START: Int = 3

const val VSS_RME_RESTORE_TO_ALTERNATE_LOCATION: Int = 4

const val VSS_RME_RESTORE_AT_REBOOT: Int = 5

const val VSS_RME_RESTORE_AT_REBOOT_IF_CANNOT_REPLACE: Int = 6

const val VSS_RME_CUSTOM: Int = 7

const val VSS_RME_RESTORE_STOP_START: Int = 8

typealias VSS_RESTORE_TARGET = Int

const val VSS_RT_UNDEFINED: Int = 0

const val VSS_RT_ORIGINAL: Int = 1

const val VSS_RT_ALTERNATE: Int = 2

const val VSS_RT_DIRECTED: Int = 3

const val VSS_RT_ORIGINAL_LOCATION: Int = 4

typealias VSS_RESTORE_TYPE = Int

const val VSS_RTYPE_UNDEFINED: Int = 0

const val VSS_RTYPE_BY_COPY: Int = 1

const val VSS_RTYPE_IMPORT: Int = 2

const val VSS_RTYPE_OTHER: Int = 3

typealias VSS_ROLLFORWARD_TYPE = Int

const val VSS_RF_UNDEFINED: Int = 0

const val VSS_RF_NONE: Int = 1

const val VSS_RF_ALL: Int = 2

const val VSS_RF_PARTIAL: Int = 3

typealias VSS_SNAPSHOT_COMPATIBILITY = Int

const val VSS_SC_DISABLE_DEFRAG: Int = 1

const val VSS_SC_DISABLE_CONTENTINDEX: Int = 2

typealias VSS_SNAPSHOT_CONTEXT = Int

const val VSS_CTX_BACKUP: Int = 0

const val VSS_CTX_FILE_SHARE_BACKUP: Int = 16

const val VSS_CTX_NAS_ROLLBACK: Int = 25

const val VSS_CTX_APP_ROLLBACK: Int = 9

const val VSS_CTX_CLIENT_ACCESSIBLE: Int = 29

const val VSS_CTX_CLIENT_ACCESSIBLE_WRITERS: Int = 13

const val VSS_CTX_ALL: Int = -1

class VSS_SNAPSHOT_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    val m_SnapshotId: GUID get() = memberAt(0L)
    val m_SnapshotSetId: GUID get() = memberAt(16L)
    var m_lSnapshotsCount: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var m_pwszSnapshotDeviceObject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var m_pwszOriginalVolumeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var m_pwszOriginatingMachine: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var m_pwszServiceMachine: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var m_pwszExposedName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var m_pwszExposedPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    val m_ProviderId: GUID get() = memberAt(88L)
    var m_lSnapshotAttributes: Int
        get() = memberAt<IntVar>(104L).value
        set(value) {
            memberAt<IntVar>(104L).value = value
        }
    var m_tsCreationTimestamp: Long
        get() = memberAt<LongVar>(112L).value
        set(value) {
            memberAt<LongVar>(112L).value = value
        }
    var m_eStatus: Int
        get() = memberAt<IntVar>(120L).value
        set(value) {
            memberAt<IntVar>(120L).value = value
        }
}

typealias VSS_SNAPSHOT_PROPERTY_ID = Int

const val VSS_SPROPID_UNKNOWN: Int = 0

const val VSS_SPROPID_SNAPSHOT_ID: Int = 1

const val VSS_SPROPID_SNAPSHOT_SET_ID: Int = 2

const val VSS_SPROPID_SNAPSHOTS_COUNT: Int = 3

const val VSS_SPROPID_SNAPSHOT_DEVICE: Int = 4

const val VSS_SPROPID_ORIGINAL_VOLUME: Int = 5

const val VSS_SPROPID_ORIGINATING_MACHINE: Int = 6

const val VSS_SPROPID_SERVICE_MACHINE: Int = 7

const val VSS_SPROPID_EXPOSED_NAME: Int = 8

const val VSS_SPROPID_EXPOSED_PATH: Int = 9

const val VSS_SPROPID_PROVIDER_ID: Int = 10

const val VSS_SPROPID_SNAPSHOT_ATTRIBUTES: Int = 11

const val VSS_SPROPID_CREATION_TIMESTAMP: Int = 12

const val VSS_SPROPID_STATUS: Int = 13

typealias VSS_SNAPSHOT_STATE = Int

const val VSS_SS_UNKNOWN: Int = 0

const val VSS_SS_PREPARING: Int = 1

const val VSS_SS_PROCESSING_PREPARE: Int = 2

const val VSS_SS_PREPARED: Int = 3

const val VSS_SS_PROCESSING_PRECOMMIT: Int = 4

const val VSS_SS_PRECOMMITTED: Int = 5

const val VSS_SS_PROCESSING_COMMIT: Int = 6

const val VSS_SS_COMMITTED: Int = 7

const val VSS_SS_PROCESSING_POSTCOMMIT: Int = 8

const val VSS_SS_PROCESSING_PREFINALCOMMIT: Int = 9

const val VSS_SS_PREFINALCOMMITTED: Int = 10

const val VSS_SS_PROCESSING_POSTFINALCOMMIT: Int = 11

const val VSS_SS_CREATED: Int = 12

const val VSS_SS_ABORTED: Int = 13

const val VSS_SS_DELETED: Int = 14

const val VSS_SS_POSTCOMMITTED: Int = 15

const val VSS_SS_COUNT: Int = 16

typealias VSS_SOURCE_TYPE = Int

const val VSS_ST_UNDEFINED: Int = 0

const val VSS_ST_TRANSACTEDDB: Int = 1

const val VSS_ST_NONTRANSACTEDDB: Int = 2

const val VSS_ST_OTHER: Int = 3

typealias VSS_SUBSCRIBE_MASK = Int

const val VSS_SM_POST_SNAPSHOT_FLAG: Int = 1

const val VSS_SM_BACKUP_EVENTS_FLAG: Int = 2

const val VSS_SM_RESTORE_EVENTS_FLAG: Int = 4

const val VSS_SM_IO_THROTTLING_FLAG: Int = 8

const val VSS_SM_ALL_FLAGS: Int = -1

typealias VSS_USAGE_TYPE = Int

const val VSS_UT_UNDEFINED: Int = 0

const val VSS_UT_BOOTABLESYSTEMSTATE: Int = 1

const val VSS_UT_SYSTEMSERVICE: Int = 2

const val VSS_UT_USERDATA: Int = 3

const val VSS_UT_OTHER: Int = 4

class VSS_VOLUME_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var m_pwszVolumeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var m_pwszVolumeDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class VSS_VOLUME_PROTECTION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var m_protectionLevel: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var m_volumeIsOfflineForProtection: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var m_protectionFault: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var m_failureStatus: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var m_volumeHasUnusedDiffArea: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var m_reserved: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias VSS_VOLUME_SNAPSHOT_ATTRIBUTES = Int

const val VSS_VOLSNAP_ATTR_PERSISTENT: Int = 1

const val VSS_VOLSNAP_ATTR_NO_AUTORECOVERY: Int = 2

const val VSS_VOLSNAP_ATTR_CLIENT_ACCESSIBLE: Int = 4

const val VSS_VOLSNAP_ATTR_NO_AUTO_RELEASE: Int = 8

const val VSS_VOLSNAP_ATTR_NO_WRITERS: Int = 16

const val VSS_VOLSNAP_ATTR_TRANSPORTABLE: Int = 32

const val VSS_VOLSNAP_ATTR_NOT_SURFACED: Int = 64

const val VSS_VOLSNAP_ATTR_NOT_TRANSACTED: Int = 128

const val VSS_VOLSNAP_ATTR_HARDWARE_ASSISTED: Int = 65536

const val VSS_VOLSNAP_ATTR_DIFFERENTIAL: Int = 131072

const val VSS_VOLSNAP_ATTR_PLEX: Int = 262144

const val VSS_VOLSNAP_ATTR_IMPORTED: Int = 524288

const val VSS_VOLSNAP_ATTR_EXPOSED_LOCALLY: Int = 1048576

const val VSS_VOLSNAP_ATTR_EXPOSED_REMOTELY: Int = 2097152

const val VSS_VOLSNAP_ATTR_AUTORECOVER: Int = 4194304

const val VSS_VOLSNAP_ATTR_ROLLBACK_RECOVERY: Int = 8388608

const val VSS_VOLSNAP_ATTR_DELAYED_POSTSNAPSHOT: Int = 16777216

const val VSS_VOLSNAP_ATTR_TXF_RECOVERY: Int = 33554432

const val VSS_VOLSNAP_ATTR_FILE_SHARE: Int = 67108864

typealias VSS_WRITERRESTORE_ENUM = Int

const val VSS_WRE_UNDEFINED: Int = 0

const val VSS_WRE_NEVER: Int = 1

const val VSS_WRE_IF_REPLACE_FAILS: Int = 2

const val VSS_WRE_ALWAYS: Int = 3

typealias VSS_WRITER_STATE = Int

const val VSS_WS_UNKNOWN: Int = 0

const val VSS_WS_STABLE: Int = 1

const val VSS_WS_WAITING_FOR_FREEZE: Int = 2

const val VSS_WS_WAITING_FOR_THAW: Int = 3

const val VSS_WS_WAITING_FOR_POST_SNAPSHOT: Int = 4

const val VSS_WS_WAITING_FOR_BACKUP_COMPLETE: Int = 5

const val VSS_WS_FAILED_AT_IDENTIFY: Int = 6

const val VSS_WS_FAILED_AT_PREPARE_BACKUP: Int = 7

const val VSS_WS_FAILED_AT_PREPARE_SNAPSHOT: Int = 8

const val VSS_WS_FAILED_AT_FREEZE: Int = 9

const val VSS_WS_FAILED_AT_THAW: Int = 10

const val VSS_WS_FAILED_AT_POST_SNAPSHOT: Int = 11

const val VSS_WS_FAILED_AT_BACKUP_COMPLETE: Int = 12

const val VSS_WS_FAILED_AT_PRE_RESTORE: Int = 13

const val VSS_WS_FAILED_AT_POST_RESTORE: Int = 14

const val VSS_WS_FAILED_AT_BACKUPSHUTDOWN: Int = 15

const val VSS_WS_COUNT: Int = 16

val VssSnapshotMgmt: CValue<GUID> get() = guidOf(0xb5a2c52u, 0x3eb9u, 0x470au, 0x96e26c6d4570e40fuL)

