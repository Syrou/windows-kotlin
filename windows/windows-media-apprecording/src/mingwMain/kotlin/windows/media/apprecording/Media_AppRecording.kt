@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.apprecording

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAppRecordingManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_AppRecordingResult: CValue<GUID> get() = guidOf(0x2c72c716u, 0x30eau, 0x552cu, 0xaaca51d123234ee3uL)

private fun abiIAppRecordingManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppRecordingManager_8(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_12007(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_12008(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_12007(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_12008(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIAppRecordingManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_12010(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_12011(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_12012(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_12010(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_12011(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_12012(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_12013(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.media.apprecording.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_12013(ptr, out.ptr))
        out.value?.let { windows.media.apprecording.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

val IID_IAsyncOperation_AppRecordingSaveScreenshotResult: CValue<GUID> get() = guidOf(0xa048c53eu, 0xe624u, 0x512bu, 0x8e07ac4e64391b2auL)

private fun abiIAppRecordingManager_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

private fun abiIAppRecordingManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppRecordingManager(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getStatus(): windows.media.apprecording.AppRecordingStatus? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppRecordingManager_6(ptr, out.ptr))
        out.value?.let { windows.media.apprecording.AppRecordingStatus(it) }
    }
    suspend fun startRecordingToFileAsync(file: windows.storage.StorageFile?): windows.media.apprecording.AppRecordingResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppRecordingManager_7(ptr, file?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x1f6f478fu, 0x6cabu, 0x58e5u, 0x819498083c72ddfcuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.apprecording.AppRecordingResult(it) }
            }
        }
    }
    suspend fun recordTimeSpanToFileAsync(startTime: windows.foundation.DateTime, duration: windows.foundation.TimeSpan, file: windows.storage.StorageFile?): windows.media.apprecording.AppRecordingResult? {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(1)
            startTime.write(s0)
            val s1 = allocArray<LongVar>(1)
            duration.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppRecordingManager_8(ptr, byValue(s0, 8L), byValue(s1, 8L), file?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x1f6f478fu, 0x6cabu, 0x58e5u, 0x819498083c72ddfcuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.apprecording.AppRecordingResult(it) }
            }
        }
    }
    val supportedScreenshotMediaEncodingSubtypes: windows.media.apprecording.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppRecordingManager_9(ptr, out.ptr))
        out.value?.let { windows.media.apprecording.IVectorView_String(it) }
    }
    suspend fun saveScreenshotToFilesAsync(folder: windows.storage.StorageFolder?, filenamePrefix: String, option: Int, requestedFormats: Inspectable?): windows.media.apprecording.AppRecordingSaveScreenshotResult? {
        val operation = memScoped {
            val h1 = hstringOf(filenamePrefix)
            val q3 = requestedFormats?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppRecordingManager_10(ptr, folder?.ptr, h1, option, q3, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x8e2047c3u, 0x4cddu, 0x5404u, 0x9f68529d0a35be65uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.apprecording.AppRecordingSaveScreenshotResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7e26076u, 0xa044u, 0x48e2u, 0xa5123094d574c7ccuL)
        fun getDefault(): windows.media.apprecording.AppRecordingManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppRecordingManagerStatics_6(factory("Windows.Media.AppRecording.AppRecordingManager", guidOf(0x50e709f7u, 0x38ceu, 0x4bd3u, 0x9db2e72bbe9de11duL)), out.ptr))
            out.value?.let { windows.media.apprecording.AppRecordingManager(it) }
        }
    
    }
}

private fun abiIAppRecordingResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppRecordingResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppRecordingResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppRecordingResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppRecordingResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val succeeded: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppRecordingResult_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppRecordingResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val duration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppRecordingResult_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val isFileTruncated: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppRecordingResult_9(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a900864u, 0xc66du, 0x46f9u, 0xb2d95bc2dad070d7uL)
    }
}

object AppRecordingSaveScreenshotOption {
    const val None: Int = 0
    const val HdrContentVisible: Int = 1
}

private fun abiIAppRecordingSaveScreenshotResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppRecordingSaveScreenshotResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_AppRecordingSavedScreenshotInfo: CValue<GUID> get() = guidOf(0x43c83783u, 0xb36du, 0x5a8eu, 0xb993e19c823e6c1auL)

class IVectorView_AppRecordingSavedScreenshotInfo(ptr: COpaquePointer) : ComVector<windows.media.apprecording.AppRecordingSavedScreenshotInfo?>(ptr) {
    override operator fun get(index: UInt): windows.media.apprecording.AppRecordingSavedScreenshotInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_12007(ptr, index, out.ptr))
        out.value?.let { windows.media.apprecording.AppRecordingSavedScreenshotInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_12008(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43c83783u, 0xb36du, 0x5a8eu, 0xb993e19c823e6c1auL)
    }
}

private fun abiIAppRecordingSaveScreenshotResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppRecordingSaveScreenshotResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val succeeded: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppRecordingSaveScreenshotResult_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppRecordingSaveScreenshotResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val savedScreenshotInfos: windows.media.apprecording.IVectorView_AppRecordingSavedScreenshotInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppRecordingSaveScreenshotResult_8(ptr, out.ptr))
        out.value?.let { windows.media.apprecording.IVectorView_AppRecordingSavedScreenshotInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c5b8d0au, 0xabbu, 0x4457u, 0xaaee24f9c12ec778uL)
    }
}

private fun abiIAppRecordingSavedScreenshotInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppRecordingSavedScreenshotInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppRecordingSavedScreenshotInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val file: windows.storage.StorageFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppRecordingSavedScreenshotInfo_6(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFile(it) }
    }
    val mediaEncodingSubtype: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppRecordingSavedScreenshotInfo_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b642d0au, 0x189au, 0x4d00u, 0xbf25e1bb1249d594uL)
    }
}

private fun abiIAppRecordingStatus_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppRecordingStatus_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppRecordingStatus_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppRecordingStatus_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppRecordingStatus(ptr: COpaquePointer) : Inspectable(ptr) {
    val canRecord: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppRecordingStatus_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canRecordTimeSpan: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppRecordingStatus_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val historicalBufferDuration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppRecordingStatus_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val details: windows.media.apprecording.AppRecordingStatusDetails? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppRecordingStatus_9(ptr, out.ptr))
        out.value?.let { windows.media.apprecording.AppRecordingStatusDetails(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d0cc82cu, 0xbc18u, 0x4b8au, 0xa6ef127efab3b5d9uL)
    }
}

private fun abiIAppRecordingStatusDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppRecordingStatusDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppRecordingStatusDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppRecordingStatusDetails_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppRecordingStatusDetails_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppRecordingStatusDetails_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppRecordingStatusDetails_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppRecordingStatusDetails_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppRecordingStatusDetails_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppRecordingStatusDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val isAnyAppBroadcasting: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppRecordingStatusDetails_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isCaptureResourceUnavailable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppRecordingStatusDetails_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isGameStreamInProgress: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppRecordingStatusDetails_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isTimeSpanRecordingDisabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppRecordingStatusDetails_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isGpuConstrained: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppRecordingStatusDetails_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isAppInactive: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppRecordingStatusDetails_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isBlockedForApp: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppRecordingStatusDetails_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isDisabledByUser: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppRecordingStatusDetails_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isDisabledBySystem: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppRecordingStatusDetails_14(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb538a9b0u, 0x14edu, 0x4412u, 0xac456d672c9c9949uL)
    }
}

