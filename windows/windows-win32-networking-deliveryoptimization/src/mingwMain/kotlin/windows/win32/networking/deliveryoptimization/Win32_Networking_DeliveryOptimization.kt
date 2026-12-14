@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networking.deliveryoptimization

import kotlinx.cinterop.*
import windows.runtime.*

const val DecryptionInfo_KeyData: String = "KeyData"

const val DecryptionInfo_EncryptionBufferSize: String = "EncryptionBufferSize"

const val DecryptionInfo_AlgorithmName: String = "AlgorithmName"

const val DecryptionInfo_ChainingMode: String = "ChainingMode"

const val IntegrityCheckInfo_PiecesHashFileUrl: String = "PiecesHashFileUrl"

const val IntegrityCheckInfo_PiecesHashFileDigest: String = "PiecesHashFileDigest"

const val IntegrityCheckInfo_PiecesHashFileDigestAlgorithm: String = "PiecesHashFileDigestAlgorithm"

const val IntegrityCheckInfo_HashOfHashes: String = "HashOfHashes"

val LIBID_DeliveryOptimization: CValue<GUID> get() = guidOf(0x5b99fa76u, 0x721cu, 0x423cu, 0xadac56d03c8a8007uL)

typealias DODownloadCostPolicy = Int

const val DODownloadCostPolicy_Always: Int = 0

const val DODownloadCostPolicy_Unrestricted: Int = 1

const val DODownloadCostPolicy_Standard: Int = 2

const val DODownloadCostPolicy_NoRoaming: Int = 3

const val DODownloadCostPolicy_NoSurcharge: Int = 4

const val DODownloadCostPolicy_NoCellular: Int = 5

typealias DODownloadProperty = Int

const val DODownloadProperty_Id: Int = 0

const val DODownloadProperty_Uri: Int = 1

const val DODownloadProperty_ContentId: Int = 2

const val DODownloadProperty_DisplayName: Int = 3

const val DODownloadProperty_LocalPath: Int = 4

const val DODownloadProperty_HttpCustomHeaders: Int = 5

const val DODownloadProperty_CostPolicy: Int = 6

const val DODownloadProperty_SecurityFlags: Int = 7

const val DODownloadProperty_CallbackFreqPercent: Int = 8

const val DODownloadProperty_CallbackFreqSeconds: Int = 9

const val DODownloadProperty_NoProgressTimeoutSeconds: Int = 10

const val DODownloadProperty_ForegroundPriority: Int = 11

const val DODownloadProperty_BlockingMode: Int = 12

const val DODownloadProperty_CallbackInterface: Int = 13

const val DODownloadProperty_StreamInterface: Int = 14

const val DODownloadProperty_SecurityContext: Int = 15

const val DODownloadProperty_NetworkToken: Int = 16

const val DODownloadProperty_CorrelationVector: Int = 17

const val DODownloadProperty_DecryptionInfo: Int = 18

const val DODownloadProperty_IntegrityCheckInfo: Int = 19

const val DODownloadProperty_IntegrityCheckMandatory: Int = 20

const val DODownloadProperty_TotalSizeBytes: Int = 21

const val DODownloadProperty_DisallowOnCellular: Int = 22

const val DODownloadProperty_HttpCustomAuthHeaders: Int = 23

const val DODownloadProperty_HttpAllowSecureToNonSecureRedirect: Int = 24

const val DODownloadProperty_NonVolatile: Int = 25

const val DODownloadProperty_HttpRedirectionTarget: Int = 26

const val DODownloadProperty_HttpResponseHeaders: Int = 27

const val DODownloadProperty_HttpServerIPAddress: Int = 28

const val DODownloadProperty_HttpStatusCode: Int = 29

typealias DODownloadState = Int

const val DODownloadState_Created: Int = 0

const val DODownloadState_Transferring: Int = 1

const val DODownloadState_Transferred: Int = 2

const val DODownloadState_Finalized: Int = 3

const val DODownloadState_Aborted: Int = 4

const val DODownloadState_Paused: Int = 5

class DO_DOWNLOAD_ENUM_CATEGORY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Property: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DO_DOWNLOAD_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Offset: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Length: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class DO_DOWNLOAD_RANGES_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var RangeCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Ranges: CPointer<DO_DOWNLOAD_RANGE> get() = arrayMemberAt(8L)
}

class DO_DOWNLOAD_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var BytesTotal: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var BytesTransferred: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var State: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var Error: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var ExtendedError: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

val DeliveryOptimization: CValue<GUID> get() = guidOf(0x5b99fa76u, 0x721cu, 0x423cu, 0xadac56d03c8a8007uL)

private fun abiIDODownload_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDODownload_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDODownload_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDODownload_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDODownload_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDODownload_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDODownload_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IDODownload(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Start(ranges: CPointer<*>?): Int = checkHresult(abiIDODownload_3(ptr, ranges))
    fun Start(ranges: CValuesRef<*>?): Int = memScoped { Start(ranges?.getPointer(this)) }
    fun Pause(): Int = checkHresult(abiIDODownload_4(ptr))
    fun Abort(): Int = checkHresult(abiIDODownload_5(ptr))
    fun Finalize(): Int = checkHresult(abiIDODownload_6(ptr))
    fun GetStatus(status: CPointer<*>?): Int = checkHresult(abiIDODownload_7(ptr, status))
    fun GetStatus(status: CValuesRef<*>?): Int = memScoped { GetStatus(status?.getPointer(this)) }
    fun GetProperty(propId: Int, propVal: CPointer<*>?): Int = checkHresult(abiIDODownload_8(ptr, propId, propVal))
    fun GetProperty(propId: Int, propVal: CValuesRef<*>?): Int = memScoped { GetProperty(propId, propVal?.getPointer(this)) }
    fun SetProperty(propId: Int, propVal: CPointer<*>?): Int = checkHresult(abiIDODownload_9(ptr, propId, propVal))
    fun SetProperty(propId: Int, propVal: CValuesRef<*>?): Int = memScoped { SetProperty(propId, propVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfbbd7fc0u, 0xc147u, 0x4727u, 0xa38d827ef071ee77uL)
    }
}

interface IDODownloadImpl {
    fun Start(ranges: COpaquePointer?): Int
    fun Pause(): Int
    fun Abort(): Int
    fun Finalize(): Int
    fun GetStatus(status: COpaquePointer?): Int
    fun GetProperty(propId: Int, propVal: COpaquePointer?): Int
    fun SetProperty(propId: Int, propVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfbbd7fc0u, 0xc147u, 0x4727u, 0xa38d827ef071ee77uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfbbd7fc0u, 0xc147u, 0x4727u, 0xa38d827ef071ee77uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDODownloadImpl).Start(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDODownloadImpl).Pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDODownloadImpl).Abort() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDODownloadImpl).Finalize() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDODownloadImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDODownloadImpl).GetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDODownloadImpl).SetProperty(a0, a1) } },
            ))
        }
    }
}

private fun abiIDODownloadStatusCallback_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDODownloadStatusCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnStatusChange(download: CPointer<*>?, status: CPointer<*>?): Int = checkHresult(abiIDODownloadStatusCallback_3(ptr, download, status))
    fun OnStatusChange(download: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { OnStatusChange(download?.getPointer(this), status?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd166e8e3u, 0xa90eu, 0x4392u, 0x8e8705e996d3747duL)
    }
}

interface IDODownloadStatusCallbackImpl {
    fun OnStatusChange(download: COpaquePointer?, status: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd166e8e3u, 0xa90eu, 0x4392u, 0x8e8705e996d3747duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd166e8e3u, 0xa90eu, 0x4392u, 0x8e8705e996d3747duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDODownloadStatusCallbackImpl).OnStatusChange(a0, a1) } },
            ))
        }
    }
}

private fun abiIDOManager_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDOManager_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDOManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateDownload(download: CPointer<*>?): Int = checkHresult(abiIDOManager_3(ptr, download))
    fun CreateDownload(download: CValuesRef<*>?): Int = memScoped { CreateDownload(download?.getPointer(this)) }
    fun EnumDownloads(category: CPointer<*>?, ppEnum: CPointer<*>?): Int = checkHresult(abiIDOManager_4(ptr, category, ppEnum))
    fun EnumDownloads(category: CValuesRef<*>?, ppEnum: CValuesRef<*>?): Int = memScoped { EnumDownloads(category?.getPointer(this), ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x400e2d4au, 0x1431u, 0x4c1au, 0xa74839ca472cfdb1uL)
    }
}

interface IDOManagerImpl {
    fun CreateDownload(download: COpaquePointer?): Int
    fun EnumDownloads(category: COpaquePointer?, ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x400e2d4au, 0x1431u, 0x4c1au, 0xa74839ca472cfdb1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x400e2d4au, 0x1431u, 0x4c1au, 0xa74839ca472cfdb1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDOManagerImpl).CreateDownload(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDOManagerImpl).EnumDownloads(a0, a1) } },
            ))
        }
    }
}

