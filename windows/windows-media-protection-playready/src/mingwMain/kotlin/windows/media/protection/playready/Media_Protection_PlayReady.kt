@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.protection.playready

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiINDClosedCaptionDataReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINDClosedCaptionDataReceivedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class INDClosedCaptionDataReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val closedCaptionDataFormat: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINDClosedCaptionDataReceivedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val presentationTimestamp: Long get() = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiINDClosedCaptionDataReceivedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4738d29fu, 0xc345u, 0x4649u, 0x8468b8c5fc357190uL)
    }
}

class INDCustomData(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5cb0fdcu, 0x2d09u, 0x4f19u, 0xb5e176a0b3ee9267uL)
    }
}

private fun abiINDDownloadEngine_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINDDownloadEngine_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINDDownloadEngine_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINDDownloadEngine_10(self: COpaquePointer?, a0: Long): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiINDDownloadEngine_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINDDownloadEngine_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINDDownloadEngine_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINDDownloadEngine_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class INDDownloadEngine(ptr: COpaquePointer) : Inspectable(ptr) {
    fun pause(): Unit = memScoped {
        checkHresult(abiINDDownloadEngine_7(ptr))
        Unit
    }
    fun resume(): Unit = memScoped {
        checkHresult(abiINDDownloadEngine_8(ptr))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiINDDownloadEngine_9(ptr))
        Unit
    }
    fun seek(startPosition: windows.foundation.TimeSpan): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        startPosition.write(s0)
        checkHresult(abiINDDownloadEngine_10(ptr, byValue(s0, 8L)))
        Unit
    }
    val canSeek: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINDDownloadEngine_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val bufferFullMinThresholdInSamples: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiINDDownloadEngine_12(ptr, out.ptr))
        out.value
    }
    val bufferFullMaxThresholdInSamples: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiINDDownloadEngine_13(ptr, out.ptr))
        out.value
    }
    val notifier: windows.media.protection.playready.NDDownloadEngineNotifier? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINDDownloadEngine_14(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.NDDownloadEngineNotifier(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2d223d65u, 0xc4b6u, 0x4438u, 0x8d46b96e6d0fb21fuL)
    }
}

private fun abiINDDownloadEngineNotifier_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINDDownloadEngineNotifier_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINDDownloadEngineNotifier_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINDDownloadEngineNotifier_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class INDDownloadEngineNotifier(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onStreamOpened(): Unit = memScoped {
        checkHresult(abiINDDownloadEngineNotifier_6(ptr))
        Unit
    }
    fun onContentIDReceived(licenseFetchDescriptor: Inspectable?): Unit = memScoped {
        val q0 = licenseFetchDescriptor?.let { query(it.ptr, guidOf(0x5498d33au, 0xe686u, 0x4935u, 0xa5677ca77ad20fa4uL)) }
        checkHresult(abiINDDownloadEngineNotifier_8(ptr, q0))
        Unit
    }
    fun onEndOfStream(): Unit = memScoped {
        checkHresult(abiINDDownloadEngineNotifier_10(ptr))
        Unit
    }
    fun onNetworkError(): Unit = memScoped {
        checkHresult(abiINDDownloadEngineNotifier_11(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd720b4d4u, 0xf4b8u, 0x4530u, 0xa8099193a571e7fcuL)
    }
}

private fun abiINDLicenseFetchCompletedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class INDLicenseFetchCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val responseCustomData: windows.media.protection.playready.INDCustomData? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINDLicenseFetchCompletedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.INDCustomData(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ee30a1au, 0x11b2u, 0x4558u, 0x8865e3a516922517uL)
    }
}

private fun abiINDLicenseFetchDescriptor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINDLicenseFetchDescriptor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINDLicenseFetchDescriptor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class INDLicenseFetchDescriptor(ptr: COpaquePointer) : Inspectable(ptr) {
    val contentIDType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINDLicenseFetchDescriptor_6(ptr, out.ptr))
        out.value
    }
    var licenseFetchChallengeCustomData: windows.media.protection.playready.INDCustomData?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINDLicenseFetchDescriptor_8(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.INDCustomData(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xf5cb0fdcu, 0x2d09u, 0x4f19u, 0xb5e176a0b3ee9267uL)) }
            checkHresult(abiINDLicenseFetchDescriptor_9(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5498d33au, 0xe686u, 0x4935u, 0xa5677ca77ad20fa4uL)
    }
}

private fun abiINDLicenseFetchResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class INDLicenseFetchResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val responseCustomData: windows.media.protection.playready.INDCustomData? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINDLicenseFetchResult_6(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.INDCustomData(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x21d39698u, 0xaa62u, 0x45ffu, 0xa5ff8037e5433825uL)
    }
}

class INDMessenger(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd42df95du, 0xa75bu, 0x47bfu, 0x8249bc83820da38auL)
    }
}

private fun abiINDProximityDetectionCompletedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class INDProximityDetectionCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val proximityDetectionRetryCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiINDProximityDetectionCompletedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a706328u, 0xda25u, 0x4f8cu, 0x9eb75d0fc3658bcauL)
    }
}

private fun abiINDRegistrationCompletedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINDRegistrationCompletedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINDRegistrationCompletedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINDRegistrationCompletedEventArgs_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class INDRegistrationCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val responseCustomData: windows.media.protection.playready.INDCustomData? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINDRegistrationCompletedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.INDCustomData(it) }
    }
    val transmitterProperties: windows.media.protection.playready.INDTransmitterProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINDRegistrationCompletedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.INDTransmitterProperties(it) }
    }
    var transmitterCertificateAccepted: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINDRegistrationCompletedEventArgs_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiINDRegistrationCompletedEventArgs_9(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e39b64du, 0xab5bu, 0x4905u, 0xacdc787a77c6374duL)
    }
}

class INDSendResult(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3685517u, 0xa584u, 0x479du, 0x90b7d689c7bf7c80uL)
    }
}

private fun abiINDStartResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class INDStartResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val mediaStreamSource: windows.media.core.MediaStreamSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINDStartResult_6(ptr, out.ptr))
        out.value?.let { windows.media.core.MediaStreamSource(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79f6e96eu, 0xf50fu, 0x4015u, 0x8ba4c2bc344ebd4euL)
    }
}

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

private fun abiIVector_1_6_15093(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_15094(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_15095(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_15096(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15095(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15096(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIVector_1_8_15097(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_15098(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_15099(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_15100(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_15101(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_15102(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_15103(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_15093(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_15094(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.media.protection.playready.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_15097(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_15098(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_15099(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_15100(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_15101(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_15102(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_15103(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiINDStorageFileHelper_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class INDStorageFileHelper(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getFileURLs(file: Inspectable?): windows.media.protection.playready.IVector_String? = memScoped {
        val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINDStorageFileHelper_6(ptr, q0, out.ptr))
        out.value?.let { windows.media.protection.playready.IVector_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8f0bef8u, 0x91d2u, 0x4d47u, 0xa3f9eaff4edb729fuL)
    }
}

private fun abiINDStreamParser_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINDStreamParser_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINDStreamParser_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class INDStreamParser(ptr: COpaquePointer) : Inspectable(ptr) {
    fun beginOfStream(): Unit = memScoped {
        checkHresult(abiINDStreamParser_8(ptr))
        Unit
    }
    fun endOfStream(): Unit = memScoped {
        checkHresult(abiINDStreamParser_9(ptr))
        Unit
    }
    val notifier: windows.media.protection.playready.NDStreamParserNotifier? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINDStreamParser_10(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.NDStreamParserNotifier(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0baa198u, 0x9796u, 0x41c9u, 0x869559437e67e66auL)
    }
}

private fun abiINDStreamParserNotifier_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_AudioStreamDescriptor: CValue<GUID> get() = guidOf(0x45afc129u, 0x988cu, 0x5f1eu, 0x9c176e34b917cd1buL)

val IID_IVectorView_AudioStreamDescriptor: CValue<GUID> get() = guidOf(0x340f4fedu, 0x1288u, 0x5b89u, 0xbe7cc355fe1ce4d9uL)

class IVectorView_AudioStreamDescriptor(ptr: COpaquePointer) : ComVector<windows.media.core.AudioStreamDescriptor?>(ptr) {
    override operator fun get(index: UInt): windows.media.core.AudioStreamDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15095(ptr, index, out.ptr))
        out.value?.let { windows.media.core.AudioStreamDescriptor(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15096(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x340f4fedu, 0x1288u, 0x5b89u, 0xbe7cc355fe1ce4d9uL)
    }
}

class IVector_AudioStreamDescriptor(ptr: COpaquePointer) : ComVector<windows.media.core.AudioStreamDescriptor?>(ptr) {
    override operator fun get(index: UInt): windows.media.core.AudioStreamDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_15093(ptr, index, out.ptr))
        out.value?.let { windows.media.core.AudioStreamDescriptor(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_15094(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.media.protection.playready.IVectorView_AudioStreamDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_15097(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.IVectorView_AudioStreamDescriptor(it) }
    }
    operator fun set(index: UInt, value0: windows.media.core.AudioStreamDescriptor?): Unit = memScoped {
        checkHresult(abiIVector_1_10_15098(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.media.core.AudioStreamDescriptor?): Unit = memScoped {
        checkHresult(abiIVector_1_11_15099(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_15100(ptr, index))
        Unit
    }
    fun append(value0: windows.media.core.AudioStreamDescriptor?): Unit = memScoped {
        checkHresult(abiIVector_1_13_15101(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_15102(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_15103(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45afc129u, 0x988cu, 0x5f1eu, 0x9c176e34b917cd1buL)
    }
}

val IID_IVector_VideoStreamDescriptor: CValue<GUID> get() = guidOf(0x1fb064b3u, 0x636cu, 0x5988u, 0x9c9702a9b76150f6uL)

val IID_IVectorView_VideoStreamDescriptor: CValue<GUID> get() = guidOf(0xe965c8afu, 0xd211u, 0x52f0u, 0x838b4637469da7afuL)

class IVectorView_VideoStreamDescriptor(ptr: COpaquePointer) : ComVector<windows.media.core.VideoStreamDescriptor?>(ptr) {
    override operator fun get(index: UInt): windows.media.core.VideoStreamDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15095(ptr, index, out.ptr))
        out.value?.let { windows.media.core.VideoStreamDescriptor(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15096(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe965c8afu, 0xd211u, 0x52f0u, 0x838b4637469da7afuL)
    }
}

class IVector_VideoStreamDescriptor(ptr: COpaquePointer) : ComVector<windows.media.core.VideoStreamDescriptor?>(ptr) {
    override operator fun get(index: UInt): windows.media.core.VideoStreamDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_15093(ptr, index, out.ptr))
        out.value?.let { windows.media.core.VideoStreamDescriptor(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_15094(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.media.protection.playready.IVectorView_VideoStreamDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_15097(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.IVectorView_VideoStreamDescriptor(it) }
    }
    operator fun set(index: UInt, value0: windows.media.core.VideoStreamDescriptor?): Unit = memScoped {
        checkHresult(abiIVector_1_10_15098(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.media.core.VideoStreamDescriptor?): Unit = memScoped {
        checkHresult(abiIVector_1_11_15099(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_15100(ptr, index))
        Unit
    }
    fun append(value0: windows.media.core.VideoStreamDescriptor?): Unit = memScoped {
        checkHresult(abiIVector_1_13_15101(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_15102(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_15103(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1fb064b3u, 0x636cu, 0x5988u, 0x9c9702a9b76150f6uL)
    }
}

private fun abiINDStreamParserNotifier_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class INDStreamParserNotifier(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onContentIDReceived(licenseFetchDescriptor: Inspectable?): Unit = memScoped {
        val q0 = licenseFetchDescriptor?.let { query(it.ptr, guidOf(0x5498d33au, 0xe686u, 0x4935u, 0xa5677ca77ad20fa4uL)) }
        checkHresult(abiINDStreamParserNotifier_6(ptr, q0))
        Unit
    }
    fun onMediaStreamDescriptorCreated(audioStreamDescriptors: Inspectable?, videoStreamDescriptors: Inspectable?): Unit = memScoped {
        val q0 = audioStreamDescriptors?.let { query(it.ptr, guidOf(0x45afc129u, 0x988cu, 0x5f1eu, 0x9c176e34b917cd1buL)) }
        val q1 = videoStreamDescriptors?.let { query(it.ptr, guidOf(0x1fb064b3u, 0x636cu, 0x5988u, 0x9c9702a9b76150f6uL)) }
        checkHresult(abiINDStreamParserNotifier_7(ptr, q0, q1))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc167acd0u, 0x2ce6u, 0x426cu, 0xace55e9275fea715uL)
    }
}

private fun abiINDTransmitterProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINDTransmitterProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINDTransmitterProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINDTransmitterProperties_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINDTransmitterProperties_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINDTransmitterProperties_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINDTransmitterProperties_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINDTransmitterProperties_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class INDTransmitterProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    val certificateType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINDTransmitterProperties_6(ptr, out.ptr))
        out.value
    }
    val platformIdentifier: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINDTransmitterProperties_7(ptr, out.ptr))
        out.value
    }
    val securityLevel: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiINDTransmitterProperties_9(ptr, out.ptr))
        out.value
    }
    val securityVersion: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiINDTransmitterProperties_10(ptr, out.ptr))
        out.value
    }
    val expirationDate: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiINDTransmitterProperties_11(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val modelManufacturerName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINDTransmitterProperties_14(ptr, out.ptr))
        takeHstring(out.value)
    }
    val modelName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINDTransmitterProperties_15(ptr, out.ptr))
        takeHstring(out.value)
    }
    val modelNumber: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINDTransmitterProperties_16(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe536af23u, 0xac4fu, 0x4adcu, 0x8c664ff7c2702dd6uL)
    }
}

private fun abiIPlayReadyDomain_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadyDomain_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadyDomain_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IPlayReadyDomain(ptr: COpaquePointer) : Inspectable(ptr) {
    val revision: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPlayReadyDomain_8(ptr, out.ptr))
        out.value
    }
    val friendlyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyDomain_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val domainJoinUrl: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyDomain_10(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadcc93acu, 0x97e6u, 0x43efu, 0x95e4d7868f3b16a9uL)
    }
}

private fun abiIPlayReadyLicense_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadyLicense_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

private fun abiIReference_1_6_15123(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_15123(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIPlayReadyLicense_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadyLicense_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadyLicense_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IPlayReadyLicense(ptr: COpaquePointer) : Inspectable(ptr) {
    val fullyEvaluated: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPlayReadyLicense_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val usableForPlay: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPlayReadyLicense_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val expirationDate: windows.media.protection.playready.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyLicense_8(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.IReference_DateTime(it) }
    }
    val expireAfterFirstPlay: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPlayReadyLicense_9(ptr, out.ptr))
        out.value
    }
    val chainDepth: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPlayReadyLicense_11(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee474c4eu, 0xfa3cu, 0x414du, 0xa9f23ffc1ef832d4uL)
    }
}

private fun abiIPlayReadyLicenseAcquisitionServiceRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadyLicenseAcquisitionServiceRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IPlayReadyLicenseAcquisitionServiceRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    var contentHeader: windows.media.protection.playready.PlayReadyContentHeader?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyLicenseAcquisitionServiceRequest_6(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.PlayReadyContentHeader(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPlayReadyLicenseAcquisitionServiceRequest_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d85ff45u, 0x3e9fu, 0x4f48u, 0x93e19530c8d58c3euL)
    }
}

private fun abiIPlayReadyLicenseSession_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadyLicenseSession_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IPlayReadyLicenseSession(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createLAServiceRequest(): windows.media.protection.playready.IPlayReadyLicenseAcquisitionServiceRequest? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyLicenseSession_6(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.IPlayReadyLicenseAcquisitionServiceRequest(it) }
    }
    fun configureMediaProtectionManager(mpm: windows.media.protection.MediaProtectionManager?): Unit = memScoped {
        checkHresult(abiIPlayReadyLicenseSession_7(ptr, mpm?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1723a39u, 0x87fau, 0x4fddu, 0xabbba9720e845259uL)
    }
}

private fun abiIPlayReadyLicenseSession2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

class IPlayReadyLicenseSession2(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createLicenseIterable(contentHeader: windows.media.protection.playready.PlayReadyContentHeader?, fullyEvaluated: Boolean): windows.media.protection.playready.PlayReadyLicenseIterable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyLicenseSession2_6(ptr, contentHeader?.ptr, (if (fullyEvaluated) 1 else 0).toUByte(), out.ptr))
        out.value?.let { windows.media.protection.playready.PlayReadyLicenseIterable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4909be3au, 0x3aedu, 0x4656u, 0x8ad7ee0fd7799510uL)
    }
}

private fun abiIPlayReadySecureStopServiceRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadySecureStopServiceRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadySecureStopServiceRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IPlayReadySecureStopServiceRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val startTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPlayReadySecureStopServiceRequest_7(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val updateTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPlayReadySecureStopServiceRequest_8(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val stopped: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPlayReadySecureStopServiceRequest_9(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5501ee5u, 0x1bfu, 0x4401u, 0x967705630a6a4cc8uL)
    }
}

private fun abiIPlayReadyServiceRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadyServiceRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadyServiceRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadyServiceRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadyServiceRequest_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadyServiceRequest_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadyServiceRequest_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadyServiceRequest_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IPlayReadyServiceRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    var uri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPlayReadyServiceRequest_7(ptr, value?.ptr))
        }
    val responseCustomData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    var challengeCustomData: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPlayReadyServiceRequest_10(ptr, h0))
        }
    suspend fun beginServiceRequest(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlayReadyServiceRequest_11(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun nextServiceRequest(): windows.media.protection.playready.IPlayReadyServiceRequest? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_12(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.IPlayReadyServiceRequest(it) }
    }
    fun generateManualEnablingChallenge(): windows.media.protection.playready.PlayReadySoapMessage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_13(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.PlayReadySoapMessage(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)
    }
}

object NDCertificateFeature {
    const val Transmitter: Int = 1
    const val Receiver: Int = 2
    const val SharedCertificate: Int = 3
    const val SecureClock: Int = 4
    const val AntiRollBackClock: Int = 5
    const val CRLS: Int = 9
    const val PlayReady3Features: Int = 13
}

object NDCertificatePlatformID {
    const val Windows: Int = 0
    const val OSX: Int = 1
    const val WindowsOnARM: Int = 2
    const val WindowsMobile7: Int = 5
    const val iOSOnARM: Int = 6
    const val XBoxOnPPC: Int = 7
    const val WindowsPhone8OnARM: Int = 8
    const val WindowsPhone8OnX86: Int = 9
    const val XboxOne: Int = 10
    const val AndroidOnARM: Int = 11
    const val WindowsPhone81OnARM: Int = 12
    const val WindowsPhone81OnX86: Int = 13
}

object NDCertificateType {
    const val Unknown: Int = 0
    const val PC: Int = 1
    const val Device: Int = 2
    const val Domain: Int = 3
    const val Issuer: Int = 4
    const val CrlSigner: Int = 5
    const val Service: Int = 6
    const val Silverlight: Int = 7
    const val Application: Int = 8
    const val Metering: Int = 9
    const val KeyFileSigner: Int = 10
    const val Server: Int = 11
    const val LicenseSigner: Int = 12
}

val IID_IAsyncOperation_INDStartResult: CValue<GUID> get() = guidOf(0x1fab63eu, 0x6aabu, 0x54a2u, 0x80f7dbed22f58d56uL)

private fun abiINDClient_16(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4))

val IID_IAsyncOperation_INDLicenseFetchResult: CValue<GUID> get() = guidOf(0x9b9d0c68u, 0x3ad2u, 0x5b01u, 0x8dc76f7fc1eed6f6uL)

private fun abiINDClient_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINDClient_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINDClient_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINDClientFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class NDClient(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(downloadEngine: Inspectable?, streamParser: Inspectable?, pMessenger: Inspectable?) : this(newNDClient0(downloadEngine, streamParser, pMessenger))
    fun onRegistrationCompleted(handler: (windows.media.protection.playready.NDClient?, windows.media.protection.playready.INDRegistrationCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x46b3f056u, 0xc1a0u, 0x51c0u, 0x8521cde222157effuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.protection.playready.NDClient(it) }
            val p1 = lent(a1) { windows.media.protection.playready.INDRegistrationCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onProximityDetectionCompleted(handler: (windows.media.protection.playready.NDClient?, windows.media.protection.playready.INDProximityDetectionCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xb545268au, 0xc7ceu, 0x51f8u, 0xbddc029d2c66b66buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.protection.playready.NDClient(it) }
            val p1 = lent(a1) { windows.media.protection.playready.INDProximityDetectionCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onLicenseFetchCompleted(handler: (windows.media.protection.playready.NDClient?, windows.media.protection.playready.INDLicenseFetchCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xa5401278u, 0xe2c1u, 0x5354u, 0x858f6f32cbdfbea7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.protection.playready.NDClient(it) }
            val p1 = lent(a1) { windows.media.protection.playready.INDLicenseFetchCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onReRegistrationNeeded(handler: (windows.media.protection.playready.NDClient?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xd20f3387u, 0xb3f5u, 0x5010u, 0x9b0be851ae84940duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.protection.playready.NDClient(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onClosedCaptionDataReceived(handler: (windows.media.protection.playready.NDClient?, windows.media.protection.playready.INDClosedCaptionDataReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x36ec9e44u, 0x25f6u, 0x5d3du, 0x87ee8ad10a335c83uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.protection.playready.NDClient(it) }
            val p1 = lent(a1) { windows.media.protection.playready.INDClosedCaptionDataReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun startAsync(contentUrl: windows.foundation.Uri?, startAsyncOptions: UInt, registrationCustomData: Inspectable?, licenseFetchDescriptor: Inspectable?): windows.media.protection.playready.INDStartResult? {
        val operation = memScoped {
            val q2 = registrationCustomData?.let { query(it.ptr, guidOf(0xf5cb0fdcu, 0x2d09u, 0x4f19u, 0xb5e176a0b3ee9267uL)) }
            val q3 = licenseFetchDescriptor?.let { query(it.ptr, guidOf(0x5498d33au, 0xe686u, 0x4935u, 0xa5677ca77ad20fa4uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINDClient_16(ptr, contentUrl?.ptr, startAsyncOptions, q2, q3, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x1e4e3760u, 0xb22bu, 0x5f0au, 0x9058475aff310db5uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.protection.playready.INDStartResult(it) }
            }
        }
    }
    suspend fun licenseFetchAsync(licenseFetchDescriptor: Inspectable?): windows.media.protection.playready.INDLicenseFetchResult? {
        val operation = memScoped {
            val q0 = licenseFetchDescriptor?.let { query(it.ptr, guidOf(0x5498d33au, 0xe686u, 0x4935u, 0xa5677ca77ad20fa4uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINDClient_17(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf72fdf87u, 0x9055u, 0x58d8u, 0x96ab2cc04d06ccd7uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.protection.playready.INDLicenseFetchResult(it) }
            }
        }
    }
    suspend fun reRegistrationAsync(registrationCustomData: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = registrationCustomData?.let { query(it.ptr, guidOf(0xf5cb0fdcu, 0x2d09u, 0x4f19u, 0xb5e176a0b3ee9267uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINDClient_18(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiINDClient_19(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3bd6781bu, 0x61b8u, 0x46e2u, 0x99a58abcb6b9f7d6uL)
    }
}

private fun newNDClient0(downloadEngine: Inspectable?, streamParser: Inspectable?, pMessenger: Inspectable?): COpaquePointer = memScoped {
    val q0 = downloadEngine?.let { query(it.ptr, guidOf(0x2d223d65u, 0xc4b6u, 0x4438u, 0x8d46b96e6d0fb21fuL)) }
    val q1 = streamParser?.let { query(it.ptr, guidOf(0xe0baa198u, 0x9796u, 0x41c9u, 0x869559437e67e66auL)) }
    val q2 = pMessenger?.let { query(it.ptr, guidOf(0xd42df95du, 0xa75bu, 0x47bfu, 0x8249bc83820da38auL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiINDClientFactory_6(factory("Windows.Media.Protection.PlayReady.NDClient", guidOf(0x3e53dd62u, 0xfee8u, 0x451fu, 0xb0d4f706cca3e037uL)), q0, q1, q2, out.ptr))
    out.value!!
}

object NDClosedCaptionFormat {
    const val ATSC: Int = 0
    const val SCTE20: Int = 1
    const val Unknown: Int = 2
}

object NDContentIDType {
    const val KeyID: Int = 1
    const val PlayReadyObject: Int = 2
    const val Custom: Int = 3
}

class NDCustomData(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5cb0fdcu, 0x2d09u, 0x4f19u, 0xb5e176a0b3ee9267uL)
    }
}

class NDDownloadEngineNotifier(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Protection.PlayReady.NDDownloadEngineNotifier"))
    fun onStreamOpened(): Unit = memScoped {
        checkHresult(abiINDDownloadEngineNotifier_6(ptr))
        Unit
    }
    fun onContentIDReceived(licenseFetchDescriptor: Inspectable?): Unit = memScoped {
        val q0 = licenseFetchDescriptor?.let { query(it.ptr, guidOf(0x5498d33au, 0xe686u, 0x4935u, 0xa5677ca77ad20fa4uL)) }
        checkHresult(abiINDDownloadEngineNotifier_8(ptr, q0))
        Unit
    }
    fun onEndOfStream(): Unit = memScoped {
        checkHresult(abiINDDownloadEngineNotifier_10(ptr))
        Unit
    }
    fun onNetworkError(): Unit = memScoped {
        checkHresult(abiINDDownloadEngineNotifier_11(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd720b4d4u, 0xf4b8u, 0x4530u, 0xa8099193a571e7fcuL)
    }
}

class NDLicenseFetchDescriptor(ptr: COpaquePointer) : Inspectable(ptr) {
    val contentIDType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINDLicenseFetchDescriptor_6(ptr, out.ptr))
        out.value
    }
    var licenseFetchChallengeCustomData: windows.media.protection.playready.INDCustomData?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINDLicenseFetchDescriptor_8(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.INDCustomData(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xf5cb0fdcu, 0x2d09u, 0x4f19u, 0xb5e176a0b3ee9267uL)) }
            checkHresult(abiINDLicenseFetchDescriptor_9(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5498d33au, 0xe686u, 0x4935u, 0xa5677ca77ad20fa4uL)
    }
}

object NDMediaStreamType {
    const val Audio: Int = 1
    const val Video: Int = 2
}

object NDProximityDetectionType {
    const val UDP: Int = 1
    const val TCP: Int = 2
    const val TransportAgnostic: Int = 4
}

object NDStartAsyncOptions {
    const val MutualAuthentication: Int = 1
    const val WaitForLicenseDescriptor: Int = 2
}

class NDStorageFileHelper(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Protection.PlayReady.NDStorageFileHelper"))
    fun getFileURLs(file: Inspectable?): windows.media.protection.playready.IVector_String? = memScoped {
        val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINDStorageFileHelper_6(ptr, q0, out.ptr))
        out.value?.let { windows.media.protection.playready.IVector_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8f0bef8u, 0x91d2u, 0x4d47u, 0xa3f9eaff4edb729fuL)
    }
}

class NDStreamParserNotifier(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Protection.PlayReady.NDStreamParserNotifier"))
    fun onContentIDReceived(licenseFetchDescriptor: Inspectable?): Unit = memScoped {
        val q0 = licenseFetchDescriptor?.let { query(it.ptr, guidOf(0x5498d33au, 0xe686u, 0x4935u, 0xa5677ca77ad20fa4uL)) }
        checkHresult(abiINDStreamParserNotifier_6(ptr, q0))
        Unit
    }
    fun onMediaStreamDescriptorCreated(audioStreamDescriptors: Inspectable?, videoStreamDescriptors: Inspectable?): Unit = memScoped {
        val q0 = audioStreamDescriptors?.let { query(it.ptr, guidOf(0x45afc129u, 0x988cu, 0x5f1eu, 0x9c176e34b917cd1buL)) }
        val q1 = videoStreamDescriptors?.let { query(it.ptr, guidOf(0x1fb064b3u, 0x636cu, 0x5988u, 0x9c9702a9b76150f6uL)) }
        checkHresult(abiINDStreamParserNotifier_7(ptr, q0, q1))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc167acd0u, 0x2ce6u, 0x426cu, 0xace55e9275fea715uL)
    }
}

private fun abiINDTCPMessengerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

class NDTCPMessenger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(remoteHostName: String, remoteHostPort: UInt) : this(newNDTCPMessenger0(remoteHostName, remoteHostPort))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd42df95du, 0xa75bu, 0x47bfu, 0x8249bc83820da38auL)
    }
}

private fun newNDTCPMessenger0(remoteHostName: String, remoteHostPort: UInt): COpaquePointer = memScoped {
    val h0 = hstringOf(remoteHostName)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiINDTCPMessengerFactory_6(factory("Windows.Media.Protection.PlayReady.NDTCPMessenger", guidOf(0x7dd85cfeu, 0x1b99u, 0x4f68u, 0x8f828177f7cedf2buL)), h0, remoteHostPort, out.ptr))
    out.value!!
}

private fun abiIPlayReadyContentHeader_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadyContentHeader_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadyContentHeader_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadyContentHeader_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadyContentHeader_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadyContentHeader_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadyContentHeader_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PlayReadyContentHeader(ptr: COpaquePointer) : Inspectable(ptr) {
    val keyIdString: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyContentHeader_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val licenseAcquisitionUrl: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyContentHeader_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val licenseAcquisitionUserInterfaceUrl: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyContentHeader_9(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val encryptionType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPlayReadyContentHeader_11(ptr, out.ptr))
        out.value
    }
    val customAttributes: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyContentHeader_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val decryptorSetup: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPlayReadyContentHeader_13(ptr, out.ptr))
        out.value
    }
    val headerWithEmbeddedUpdates: windows.media.protection.playready.PlayReadyContentHeader? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyContentHeader_15(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.PlayReadyContentHeader(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a438a6au, 0x7f4cu, 0x452eu, 0x88bd0148c6387a2cuL)
    }
}

private fun abiIPlayReadyContentResolver_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PlayReadyContentResolver(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun serviceRequest(contentHeader: windows.media.protection.playready.PlayReadyContentHeader?): windows.media.protection.playready.IPlayReadyServiceRequest? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlayReadyContentResolver_6(factory("Windows.Media.Protection.PlayReady.PlayReadyContentResolver", guidOf(0xfbfd2523u, 0x906du, 0x4982u, 0xa6b86849565a7ce8uL)), contentHeader?.ptr, out.ptr))
            out.value?.let { windows.media.protection.playready.IPlayReadyServiceRequest(it) }
        }
    
    }
}

object PlayReadyDecryptorSetup {
    const val Uninitialized: Int = 0
    const val OnDemand: Int = 1
}

class PlayReadyDomain(ptr: COpaquePointer) : Inspectable(ptr) {
    val revision: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPlayReadyDomain_8(ptr, out.ptr))
        out.value
    }
    val friendlyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyDomain_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val domainJoinUrl: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyDomain_10(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadcc93acu, 0x97e6u, 0x43efu, 0x95e4d7868f3b16a9uL)
    }
}

val IID_IIterator_IPlayReadyDomain: CValue<GUID> get() = guidOf(0x5c35e8a5u, 0x4ad7u, 0x5e70u, 0xbedf91f5d5888d35uL)

private fun abiIIterator_1_6_15157(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_15158(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_15159(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_IPlayReadyDomain(ptr: COpaquePointer) : ComIterator<windows.media.protection.playready.IPlayReadyDomain?>(ptr) {
    override val current: windows.media.protection.playready.IPlayReadyDomain? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_15157(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.IPlayReadyDomain(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_15158(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_15159(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c35e8a5u, 0x4ad7u, 0x5e70u, 0xbedf91f5d5888d35uL)
    }
}

private fun abiIIterable_1_6_15160(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PlayReadyDomainIterable(ptr: COpaquePointer) : ComIterable<windows.media.protection.playready.IPlayReadyDomain?>(ptr) {
    override fun first(): windows.media.protection.playready.IIterator_IPlayReadyDomain? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_15160(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.IIterator_IPlayReadyDomain(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84e98f86u, 0x4beeu, 0x5f41u, 0x93a1255887122d9fuL)
    }
}

class PlayReadyDomainIterator(ptr: COpaquePointer) : ComIterator<windows.media.protection.playready.IPlayReadyDomain?>(ptr) {
    override val current: windows.media.protection.playready.IPlayReadyDomain? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_15157(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.IPlayReadyDomain(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_15158(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_15159(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c35e8a5u, 0x4ad7u, 0x5e70u, 0xbedf91f5d5888d35uL)
    }
}

private fun abiIPlayReadyDomainJoinServiceRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadyDomainJoinServiceRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PlayReadyDomainJoinServiceRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Protection.PlayReady.PlayReadyDomainJoinServiceRequest"))
    var domainFriendlyName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyDomainJoinServiceRequest_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPlayReadyDomainJoinServiceRequest_9(ptr, h0))
        }
    var uri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_6(query(this@PlayReadyDomainJoinServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPlayReadyServiceRequest_7(query(this@PlayReadyDomainJoinServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), value?.ptr))
        }
    val responseCustomData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_8(query(this@PlayReadyDomainJoinServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        takeHstring(out.value)
    }
    var challengeCustomData: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_9(query(this@PlayReadyDomainJoinServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPlayReadyServiceRequest_10(query(this@PlayReadyDomainJoinServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), h0))
        }
    suspend fun beginServiceRequest(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlayReadyServiceRequest_11(query(this@PlayReadyDomainJoinServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun nextServiceRequest(): windows.media.protection.playready.IPlayReadyServiceRequest? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_12(query(this@PlayReadyDomainJoinServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        out.value?.let { windows.media.protection.playready.IPlayReadyServiceRequest(it) }
    }
    fun generateManualEnablingChallenge(): windows.media.protection.playready.PlayReadySoapMessage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_13(query(this@PlayReadyDomainJoinServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        out.value?.let { windows.media.protection.playready.PlayReadySoapMessage(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x171b4a5au, 0x405fu, 0x4739u, 0xb04067b9f0c38758uL)
    }
}

class PlayReadyDomainLeaveServiceRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Protection.PlayReady.PlayReadyDomainLeaveServiceRequest"))
    var uri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_6(query(this@PlayReadyDomainLeaveServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPlayReadyServiceRequest_7(query(this@PlayReadyDomainLeaveServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), value?.ptr))
        }
    val responseCustomData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_8(query(this@PlayReadyDomainLeaveServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        takeHstring(out.value)
    }
    var challengeCustomData: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_9(query(this@PlayReadyDomainLeaveServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPlayReadyServiceRequest_10(query(this@PlayReadyDomainLeaveServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), h0))
        }
    suspend fun beginServiceRequest(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlayReadyServiceRequest_11(query(this@PlayReadyDomainLeaveServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun nextServiceRequest(): windows.media.protection.playready.IPlayReadyServiceRequest? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_12(query(this@PlayReadyDomainLeaveServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        out.value?.let { windows.media.protection.playready.IPlayReadyServiceRequest(it) }
    }
    fun generateManualEnablingChallenge(): windows.media.protection.playready.PlayReadySoapMessage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_13(query(this@PlayReadyDomainLeaveServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        out.value?.let { windows.media.protection.playready.PlayReadySoapMessage(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62d58beu, 0x97adu, 0x4917u, 0xaa0346d4c252d464uL)
    }
}

object PlayReadyEncryptionAlgorithm {
    const val Unprotected: Int = 0
    const val Aes128Ctr: Int = 1
    const val Cocktail: Int = 4
    const val Aes128Cbc: Int = 5
    const val Unspecified: Int = 65535
    const val Uninitialized: Int = 2147483647
}

object PlayReadyHardwareDRMFeatures {
    const val HardwareDRM: Int = 1
    const val HEVC: Int = 2
    const val Aes128Cbc: Int = 3
}

object PlayReadyITADataFormat {
    const val SerializedProperties: Int = 0
    const val SerializedProperties_WithContentProtectionWrapper: Int = 1
}

class PlayReadyITADataGenerator(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Protection.PlayReady.PlayReadyITADataGenerator"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24446b8eu, 0x10b9u, 0x4530u, 0xb25b901a8029a9b2uL)
    }
}

class PlayReadyIndividualizationServiceRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Protection.PlayReady.PlayReadyIndividualizationServiceRequest"))
    var uri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_6(query(this@PlayReadyIndividualizationServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPlayReadyServiceRequest_7(query(this@PlayReadyIndividualizationServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), value?.ptr))
        }
    val responseCustomData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_8(query(this@PlayReadyIndividualizationServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        takeHstring(out.value)
    }
    var challengeCustomData: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_9(query(this@PlayReadyIndividualizationServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPlayReadyServiceRequest_10(query(this@PlayReadyIndividualizationServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), h0))
        }
    suspend fun beginServiceRequest(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlayReadyServiceRequest_11(query(this@PlayReadyIndividualizationServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun nextServiceRequest(): windows.media.protection.playready.IPlayReadyServiceRequest? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_12(query(this@PlayReadyIndividualizationServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        out.value?.let { windows.media.protection.playready.IPlayReadyServiceRequest(it) }
    }
    fun generateManualEnablingChallenge(): windows.media.protection.playready.PlayReadySoapMessage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_13(query(this@PlayReadyIndividualizationServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        out.value?.let { windows.media.protection.playready.PlayReadySoapMessage(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x21f5a86bu, 0x8cu, 0x4611u, 0xab2faaa6c69f0e24uL)
    }
}

private fun abiIPlayReadyLicense2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadyLicense2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadyLicense2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PlayReadyLicense(ptr: COpaquePointer) : Inspectable(ptr) {
    val fullyEvaluated: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPlayReadyLicense_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val usableForPlay: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPlayReadyLicense_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val expirationDate: windows.media.protection.playready.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyLicense_8(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.IReference_DateTime(it) }
    }
    val expireAfterFirstPlay: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPlayReadyLicense_9(ptr, out.ptr))
        out.value
    }
    val chainDepth: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPlayReadyLicense_11(ptr, out.ptr))
        out.value
    }
    val securityLevel: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPlayReadyLicense2_7(query(this@PlayReadyLicense.ptr, guidOf(0x30f4e7a7u, 0xd8e3u, 0x48a0u, 0xbcdaff9f40530436uL)), out.ptr))
        out.value
    }
    val inMemoryOnly: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPlayReadyLicense2_8(query(this@PlayReadyLicense.ptr, guidOf(0x30f4e7a7u, 0xd8e3u, 0x48a0u, 0xbcdaff9f40530436uL)), out.ptr))
        out.value.toInt() != 0
    }
    val expiresInRealTime: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPlayReadyLicense2_9(query(this@PlayReadyLicense.ptr, guidOf(0x30f4e7a7u, 0xd8e3u, 0x48a0u, 0xbcdaff9f40530436uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee474c4eu, 0xfa3cu, 0x414du, 0xa9f23ffc1ef832d4uL)
    }
}

private fun abiIPlayReadyLicenseAcquisitionServiceRequest3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

class PlayReadyLicenseAcquisitionServiceRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Protection.PlayReady.PlayReadyLicenseAcquisitionServiceRequest"))
    var contentHeader: windows.media.protection.playready.PlayReadyContentHeader?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyLicenseAcquisitionServiceRequest_6(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.PlayReadyContentHeader(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPlayReadyLicenseAcquisitionServiceRequest_7(ptr, value?.ptr))
        }
    var uri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_6(query(this@PlayReadyLicenseAcquisitionServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPlayReadyServiceRequest_7(query(this@PlayReadyLicenseAcquisitionServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), value?.ptr))
        }
    val responseCustomData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_8(query(this@PlayReadyLicenseAcquisitionServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        takeHstring(out.value)
    }
    var challengeCustomData: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_9(query(this@PlayReadyLicenseAcquisitionServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPlayReadyServiceRequest_10(query(this@PlayReadyLicenseAcquisitionServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), h0))
        }
    suspend fun beginServiceRequest(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlayReadyServiceRequest_11(query(this@PlayReadyLicenseAcquisitionServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun nextServiceRequest(): windows.media.protection.playready.IPlayReadyServiceRequest? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_12(query(this@PlayReadyLicenseAcquisitionServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        out.value?.let { windows.media.protection.playready.IPlayReadyServiceRequest(it) }
    }
    fun generateManualEnablingChallenge(): windows.media.protection.playready.PlayReadySoapMessage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_13(query(this@PlayReadyLicenseAcquisitionServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        out.value?.let { windows.media.protection.playready.PlayReadySoapMessage(it) }
    }
    fun createLicenseIterable(contentHeader: windows.media.protection.playready.PlayReadyContentHeader?, fullyEvaluated: Boolean): windows.media.protection.playready.PlayReadyLicenseIterable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyLicenseAcquisitionServiceRequest3_6(query(this@PlayReadyLicenseAcquisitionServiceRequest.ptr, guidOf(0x394e5f4du, 0x7f75u, 0x430du, 0xb2e77f75f34b2d75uL)), contentHeader?.ptr, (if (fullyEvaluated) 1 else 0).toUByte(), out.ptr))
        out.value?.let { windows.media.protection.playready.PlayReadyLicenseIterable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d85ff45u, 0x3e9fu, 0x4f48u, 0x93e19530c8d58c3euL)
    }
}

val IID_IIterator_IPlayReadyLicense: CValue<GUID> get() = guidOf(0x6a6d000au, 0xce26u, 0x541bu, 0xa1588457409b2604uL)

class IIterator_IPlayReadyLicense(ptr: COpaquePointer) : ComIterator<windows.media.protection.playready.IPlayReadyLicense?>(ptr) {
    override val current: windows.media.protection.playready.IPlayReadyLicense? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_15157(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.IPlayReadyLicense(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_15158(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_15159(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a6d000au, 0xce26u, 0x541bu, 0xa1588457409b2604uL)
    }
}

private fun abiIPlayReadyLicenseIterableFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

class PlayReadyLicenseIterable(ptr: COpaquePointer) : ComIterable<windows.media.protection.playready.IPlayReadyLicense?>(ptr) {
    constructor(contentHeader: windows.media.protection.playready.PlayReadyContentHeader?, fullyEvaluated: Boolean) : this(newPlayReadyLicenseIterable0(contentHeader, fullyEvaluated))
    constructor() : this(activate("Windows.Media.Protection.PlayReady.PlayReadyLicenseIterable"))
    override fun first(): windows.media.protection.playready.IIterator_IPlayReadyLicense? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_15160(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.IIterator_IPlayReadyLicense(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f28f6b7u, 0xb5eau, 0x5073u, 0xba3d8cb2f07291a1uL)
    }
}

private fun newPlayReadyLicenseIterable0(contentHeader: windows.media.protection.playready.PlayReadyContentHeader?, fullyEvaluated: Boolean): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPlayReadyLicenseIterableFactory_6(factory("Windows.Media.Protection.PlayReady.PlayReadyLicenseIterable", guidOf(0xd4179f08u, 0x837u, 0x4978u, 0x8e68be4293c8d7a6uL)), contentHeader?.ptr, (if (fullyEvaluated) 1 else 0).toUByte(), out.ptr))
    out.value!!
}

class PlayReadyLicenseIterator(ptr: COpaquePointer) : ComIterator<windows.media.protection.playready.IPlayReadyLicense?>(ptr) {
    override val current: windows.media.protection.playready.IPlayReadyLicense? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_15157(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.IPlayReadyLicense(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_15158(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_15159(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a6d000au, 0xce26u, 0x541bu, 0xa1588457409b2604uL)
    }
}

private fun abiIPlayReadyLicenseManagement_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PlayReadyLicenseManagement(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun deleteLicenses(contentHeader: windows.media.protection.playready.PlayReadyContentHeader?): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPlayReadyLicenseManagement_6(factory("Windows.Media.Protection.PlayReady.PlayReadyLicenseManagement", guidOf(0xaaeb2141u, 0x957u, 0x4405u, 0xb8928bf3ec5dadd9uL)), contentHeader?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
    }
}

private fun abiIPlayReadyLicenseSessionFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PlayReadyLicenseSession(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(configuration: Inspectable?) : this(newPlayReadyLicenseSession0(configuration))
    fun createLAServiceRequest(): windows.media.protection.playready.IPlayReadyLicenseAcquisitionServiceRequest? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyLicenseSession_6(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.IPlayReadyLicenseAcquisitionServiceRequest(it) }
    }
    fun configureMediaProtectionManager(mpm: windows.media.protection.MediaProtectionManager?): Unit = memScoped {
        checkHresult(abiIPlayReadyLicenseSession_7(ptr, mpm?.ptr))
        Unit
    }
    fun createLicenseIterable(contentHeader: windows.media.protection.playready.PlayReadyContentHeader?, fullyEvaluated: Boolean): windows.media.protection.playready.PlayReadyLicenseIterable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyLicenseSession2_6(query(this@PlayReadyLicenseSession.ptr, guidOf(0x4909be3au, 0x3aedu, 0x4656u, 0x8ad7ee0fd7799510uL)), contentHeader?.ptr, (if (fullyEvaluated) 1 else 0).toUByte(), out.ptr))
        out.value?.let { windows.media.protection.playready.PlayReadyLicenseIterable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1723a39u, 0x87fau, 0x4fddu, 0xabbba9720e845259uL)
    }
}

private fun newPlayReadyLicenseSession0(configuration: Inspectable?): COpaquePointer = memScoped {
    val q0 = configuration?.let { query(it.ptr, guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPlayReadyLicenseSessionFactory_6(factory("Windows.Media.Protection.PlayReady.PlayReadyLicenseSession", guidOf(0x62492699u, 0x6527u, 0x429eu, 0x98be48d798ac2739uL)), q0, out.ptr))
    out.value!!
}

class PlayReadyMeteringReportServiceRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Protection.PlayReady.PlayReadyMeteringReportServiceRequest"))
    var uri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_6(query(this@PlayReadyMeteringReportServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPlayReadyServiceRequest_7(query(this@PlayReadyMeteringReportServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), value?.ptr))
        }
    val responseCustomData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_8(query(this@PlayReadyMeteringReportServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        takeHstring(out.value)
    }
    var challengeCustomData: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_9(query(this@PlayReadyMeteringReportServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPlayReadyServiceRequest_10(query(this@PlayReadyMeteringReportServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), h0))
        }
    suspend fun beginServiceRequest(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlayReadyServiceRequest_11(query(this@PlayReadyMeteringReportServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun nextServiceRequest(): windows.media.protection.playready.IPlayReadyServiceRequest? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_12(query(this@PlayReadyMeteringReportServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        out.value?.let { windows.media.protection.playready.IPlayReadyServiceRequest(it) }
    }
    fun generateManualEnablingChallenge(): windows.media.protection.playready.PlayReadySoapMessage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_13(query(this@PlayReadyMeteringReportServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        out.value?.let { windows.media.protection.playready.PlayReadySoapMessage(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc12b231cu, 0xecdu, 0x4f11u, 0xa1851e24a4a67fb7uL)
    }
}

class PlayReadyRevocationServiceRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Protection.PlayReady.PlayReadyRevocationServiceRequest"))
    var uri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_6(query(this@PlayReadyRevocationServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPlayReadyServiceRequest_7(query(this@PlayReadyRevocationServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), value?.ptr))
        }
    val responseCustomData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_8(query(this@PlayReadyRevocationServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        takeHstring(out.value)
    }
    var challengeCustomData: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_9(query(this@PlayReadyRevocationServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPlayReadyServiceRequest_10(query(this@PlayReadyRevocationServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), h0))
        }
    suspend fun beginServiceRequest(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlayReadyServiceRequest_11(query(this@PlayReadyRevocationServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun nextServiceRequest(): windows.media.protection.playready.IPlayReadyServiceRequest? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_12(query(this@PlayReadyRevocationServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        out.value?.let { windows.media.protection.playready.IPlayReadyServiceRequest(it) }
    }
    fun generateManualEnablingChallenge(): windows.media.protection.playready.PlayReadySoapMessage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_13(query(this@PlayReadyRevocationServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        out.value?.let { windows.media.protection.playready.PlayReadySoapMessage(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x543d66acu, 0xfaf0u, 0x4560u, 0x84a50e4acec939e4uL)
    }
}

val IID_IIterator_IPlayReadySecureStopServiceRequest: CValue<GUID> get() = guidOf(0x77b0419bu, 0x3f4bu, 0x5ef9u, 0xae0b881143b172c9uL)

class IIterator_IPlayReadySecureStopServiceRequest(ptr: COpaquePointer) : ComIterator<windows.media.protection.playready.IPlayReadySecureStopServiceRequest?>(ptr) {
    override val current: windows.media.protection.playready.IPlayReadySecureStopServiceRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_15157(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.IPlayReadySecureStopServiceRequest(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_15158(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_15159(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77b0419bu, 0x3f4bu, 0x5ef9u, 0xae0b881143b172c9uL)
    }
}

class PlayReadySecureStopIterable(ptr: COpaquePointer) : ComIterable<windows.media.protection.playready.IPlayReadySecureStopServiceRequest?>(ptr) {
    override fun first(): windows.media.protection.playready.IIterator_IPlayReadySecureStopServiceRequest? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_15160(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.IIterator_IPlayReadySecureStopServiceRequest(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d8ac279u, 0xb07du, 0x5308u, 0x9c781c5c996ca03cuL)
    }
}

class PlayReadySecureStopIterator(ptr: COpaquePointer) : ComIterator<windows.media.protection.playready.IPlayReadySecureStopServiceRequest?>(ptr) {
    override val current: windows.media.protection.playready.IPlayReadySecureStopServiceRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_15157(ptr, out.ptr))
        out.value?.let { windows.media.protection.playready.IPlayReadySecureStopServiceRequest(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_15158(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_15159(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77b0419bu, 0x3f4bu, 0x5ef9u, 0xae0b881143b172c9uL)
    }
}

class PlayReadySecureStopServiceRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val startTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPlayReadySecureStopServiceRequest_7(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val updateTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPlayReadySecureStopServiceRequest_8(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val stopped: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPlayReadySecureStopServiceRequest_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var uri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_6(query(this@PlayReadySecureStopServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPlayReadyServiceRequest_7(query(this@PlayReadySecureStopServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), value?.ptr))
        }
    val responseCustomData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_8(query(this@PlayReadySecureStopServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        takeHstring(out.value)
    }
    var challengeCustomData: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_9(query(this@PlayReadySecureStopServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPlayReadyServiceRequest_10(query(this@PlayReadySecureStopServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), h0))
        }
    suspend fun beginServiceRequest(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlayReadyServiceRequest_11(query(this@PlayReadySecureStopServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun nextServiceRequest(): windows.media.protection.playready.IPlayReadyServiceRequest? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_12(query(this@PlayReadySecureStopServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        out.value?.let { windows.media.protection.playready.IPlayReadyServiceRequest(it) }
    }
    fun generateManualEnablingChallenge(): windows.media.protection.playready.PlayReadySoapMessage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadyServiceRequest_13(query(this@PlayReadySecureStopServiceRequest.ptr, guidOf(0x8bad2836u, 0xa703u, 0x45a6u, 0xa18076f3565aa725uL)), out.ptr))
        out.value?.let { windows.media.protection.playready.PlayReadySoapMessage(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5501ee5u, 0x1bfu, 0x4401u, 0x967705630a6a4cc8uL)
    }
}

private fun abiIPlayReadySoapMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadySoapMessage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PlayReadySoapMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    val messageHeaders: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadySoapMessage_7(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }
    val uri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlayReadySoapMessage_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb659fcb5u, 0xce41u, 0x41bau, 0x8a0d61df5fffa139uL)
    }
}

private fun abiIPlayReadyStatics4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadyStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadyStatics3_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPlayReadyStatics5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadyStatics5_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlayReadyStatics5_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPlayReadyStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PlayReadyStatics(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val inputTrustAuthorityToCreate: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlayReadyStatics4_6(factory("Windows.Media.Protection.PlayReady.PlayReadyStatics", guidOf(0x50a91300u, 0xd824u, 0x4231u, 0x9d5e78ef8844c7d7uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val playReadyCertificateSecurityLevel: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIPlayReadyStatics2_6(factory("Windows.Media.Protection.PlayReady.PlayReadyStatics", guidOf(0x1f8d6a92u, 0x5f9au, 0x423eu, 0x9466b33969af7a3duL)), out.ptr))
            out.value
        }
    
        fun checkSupportedHardware(hwdrmFeature: Int): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIPlayReadyStatics3_7(factory("Windows.Media.Protection.PlayReady.PlayReadyStatics", guidOf(0x3fa33f71u, 0x2dd3u, 0x4bedu, 0xae49f7148e63e710uL)), hwdrmFeature, out.ptr))
            out.value.toInt() != 0
        }
    
        val hardwareDRMDisabledAtTime: windows.media.protection.playready.IReference_DateTime? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlayReadyStatics5_6(factory("Windows.Media.Protection.PlayReady.PlayReadyStatics", guidOf(0x230a7075u, 0xdfa0u, 0x4f8eu, 0xa779cefea9c6824buL)), out.ptr))
            out.value?.let { windows.media.protection.playready.IReference_DateTime(it) }
        }
    
        val hardwareDRMDisabledUntilTime: windows.media.protection.playready.IReference_DateTime? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlayReadyStatics5_7(factory("Windows.Media.Protection.PlayReady.PlayReadyStatics", guidOf(0x230a7075u, 0xdfa0u, 0x4f8eu, 0xa779cefea9c6824buL)), out.ptr))
            out.value?.let { windows.media.protection.playready.IReference_DateTime(it) }
        }
    
        fun resetHardwareDRMDisabled(): Unit = memScoped {
            checkHresult(abiIPlayReadyStatics5_8(factory("Windows.Media.Protection.PlayReady.PlayReadyStatics", guidOf(0x230a7075u, 0xdfa0u, 0x4f8eu, 0xa779cefea9c6824buL))))
            Unit
        }
    
        val playReadySecurityVersion: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIPlayReadyStatics_13(factory("Windows.Media.Protection.PlayReady.PlayReadyStatics", guidOf(0x5e69c00du, 0x247cu, 0x469au, 0x8f315c1a1571d9c6uL)), out.ptr))
            out.value
        }
    
    }
}

