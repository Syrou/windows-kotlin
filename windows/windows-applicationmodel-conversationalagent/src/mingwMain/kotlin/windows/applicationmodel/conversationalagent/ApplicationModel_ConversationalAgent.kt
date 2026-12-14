@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.conversationalagent

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIActivationSignalDetectionConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivationSignalDetectionConfiguration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivationSignalDetectionConfiguration_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivationSignalDetectionConfiguration_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivationSignalDetectionConfiguration_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIActivationSignalDetectionConfiguration_11(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIActivationSignalDetectionConfiguration_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivationSignalDetectionConfiguration_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActivationSignalDetectionConfiguration_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIActivationSignalDetectionConfiguration_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_String: CValue<GUID> get() = guidOf(0x3e1fe603u, 0xf897u, 0x5263u, 0xb3280806426b8a79uL)

private fun abiIActivationSignalDetectionConfiguration_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivationSignalDetectionConfiguration_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IInputStream: CValue<GUID> get() = guidOf(0xa8fe0732u, 0x556du, 0x5841u, 0xb7eeb3450fb52666uL)

private fun abiIActivationSignalDetectionConfiguration_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivationSignalDetectionConfiguration_21(self: COpaquePointer?): Int = method(self, 21).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIActivationSignalDetectionConfiguration_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivationSignalDetectionConfiguration_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivationSignalDetectionConfiguration_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivationSignalDetectionConfiguration_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivationSignalDetectionConfiguration_26(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

val IID_IAsyncOperation_DetectionConfigurationTrainingStatus: CValue<GUID> get() = guidOf(0x7631a007u, 0x93a6u, 0x554eu, 0xbcdd3baee7c8c2c6uL)

private fun abiIActivationSignalDetectionConfiguration_27(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIActivationSignalDetectionConfiguration_28(self: COpaquePointer?): Int = method(self, 28).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIActivationSignalDetectionConfiguration_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_2305(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIActivationSignalDetectionConfiguration2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_ActivationSignalDetectionConfigurationSetModelDataResult: CValue<GUID> get() = guidOf(0x3738e73cu, 0xe4cdu, 0x55adu, 0xb76007af8b4a29d3uL)

private fun abiIActivationSignalDetectionConfiguration2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_ActivationSignalDetectionConfigurationStateChangeResult: CValue<GUID> get() = guidOf(0xbe03cc1fu, 0xa8au, 0x5878u, 0xa84eaf4646df3cc5uL)

private fun abiIActivationSignalDetectionConfiguration2_8(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIActivationSignalDetectionConfiguration2_9(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIActivationSignalDetectionConfiguration2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ActivationSignalDetectionConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    val signalId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivationSignalDetectionConfiguration_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val modelId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivationSignalDetectionConfiguration_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivationSignalDetectionConfiguration_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isActive: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIActivationSignalDetectionConfiguration_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun setEnabled(value0: Boolean): Unit = memScoped {
        checkHresult(abiIActivationSignalDetectionConfiguration_10(ptr, (if (value0) 1 else 0).toUByte()))
        Unit
    }
    suspend fun setEnabledAsync(value0: Boolean): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIActivationSignalDetectionConfiguration_11(ptr, (if (value0) 1 else 0).toUByte(), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val availabilityInfo: windows.applicationmodel.conversationalagent.DetectionConfigurationAvailabilityInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivationSignalDetectionConfiguration_12(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.conversationalagent.DetectionConfigurationAvailabilityInfo(it) }
    }
    fun onAvailabilityChanged(handler: (windows.applicationmodel.conversationalagent.ActivationSignalDetectionConfiguration?, windows.applicationmodel.conversationalagent.DetectionConfigurationAvailabilityChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0x491146eau, 0x2bc6u, 0x5f03u, 0xa317097aae055198uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.conversationalagent.ActivationSignalDetectionConfiguration(it) }
            val p1 = lent(a1) { windows.applicationmodel.conversationalagent.DetectionConfigurationAvailabilityChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun setModelData(dataType: String, data: Inspectable?): Unit = memScoped {
        val h0 = hstringOf(dataType)
        val q1 = data?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIActivationSignalDetectionConfiguration_15(ptr, h0, q1))
        Unit
    }
    suspend fun setModelDataAsync(dataType: String, data: Inspectable?): Unit {
        val operation = memScoped {
            val h0 = hstringOf(dataType)
            val q1 = data?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIActivationSignalDetectionConfiguration_16(ptr, h0, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun getModelDataType(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivationSignalDetectionConfiguration_17(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun getModelDataTypeAsync(): String {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIActivationSignalDetectionConfiguration_18(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    fun getModelData(): windows.storage.streams.IInputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivationSignalDetectionConfiguration_19(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }
    suspend fun getModelDataAsync(): windows.storage.streams.IInputStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIActivationSignalDetectionConfiguration_20(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd0bd0125u, 0x9049u, 0x57a3u, 0xbd66e2525d98c814uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IInputStream(it) }
            }
        }
    }
    fun clearModelData(): Unit = memScoped {
        checkHresult(abiIActivationSignalDetectionConfiguration_21(ptr))
        Unit
    }
    suspend fun clearModelDataAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIActivationSignalDetectionConfiguration_22(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val trainingStepsCompleted: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIActivationSignalDetectionConfiguration_23(ptr, out.ptr))
        out.value
    }
    val trainingStepsRemaining: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIActivationSignalDetectionConfiguration_24(ptr, out.ptr))
        out.value
    }
    val trainingDataFormat: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivationSignalDetectionConfiguration_25(ptr, out.ptr))
        out.value
    }
    fun applyTrainingData(trainingDataFormat: Int, trainingData: Inspectable?): Int = memScoped {
        val q1 = trainingData?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        val out = alloc<IntVar>()
        checkHresult(abiIActivationSignalDetectionConfiguration_26(ptr, trainingDataFormat, q1, out.ptr))
        out.value
    }
    suspend fun applyTrainingDataAsync(trainingDataFormat: Int, trainingData: Inspectable?): Int {
        val operation = memScoped {
            val q1 = trainingData?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIActivationSignalDetectionConfiguration_27(ptr, trainingDataFormat, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6c131b87u, 0x97fu, 0x5965u, 0x84d5964c52b1787euL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun clearTrainingData(): Unit = memScoped {
        checkHresult(abiIActivationSignalDetectionConfiguration_28(ptr))
        Unit
    }
    suspend fun clearTrainingDataAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIActivationSignalDetectionConfiguration_29(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_2305(query(this@ActivationSignalDetectionConfiguration.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    fun setModelDataWithResult(dataType: String, data: Inspectable?): Int = memScoped {
        val h0 = hstringOf(dataType)
        val q1 = data?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        val out = alloc<IntVar>()
        checkHresult(abiIActivationSignalDetectionConfiguration2_6(query(this@ActivationSignalDetectionConfiguration.ptr, guidOf(0x71d9b022u, 0x562cu, 0x57ceu, 0xa78b8b4ff0145babuL)), h0, q1, out.ptr))
        out.value
    }
    suspend fun setModelDataWithResultAsync(dataType: String, data: Inspectable?): Int {
        val operation = memScoped {
            val h0 = hstringOf(dataType)
            val q1 = data?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIActivationSignalDetectionConfiguration2_7(query(this@ActivationSignalDetectionConfiguration.ptr, guidOf(0x71d9b022u, 0x562cu, 0x57ceu, 0xa78b8b4ff0145babuL)), h0, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc3982503u, 0x9ae9u, 0x582eu, 0x987433ea36649a3cuL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun setEnabledWithResultAsync(value0: Boolean): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIActivationSignalDetectionConfiguration2_8(query(this@ActivationSignalDetectionConfiguration.ptr, guidOf(0x71d9b022u, 0x562cu, 0x57ceu, 0xa78b8b4ff0145babuL)), (if (value0) 1 else 0).toUByte(), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x4aa91bfbu, 0x908eu, 0x52bau, 0xa23d06f464b5b54auL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun setEnabledWithResult(value0: Boolean): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivationSignalDetectionConfiguration2_9(query(this@ActivationSignalDetectionConfiguration.ptr, guidOf(0x71d9b022u, 0x562cu, 0x57ceu, 0xa78b8b4ff0145babuL)), (if (value0) 1 else 0).toUByte(), out.ptr))
        out.value
    }
    val trainingStepCompletionMaxAllowedTime: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIActivationSignalDetectionConfiguration2_10(query(this@ActivationSignalDetectionConfiguration.ptr, guidOf(0x71d9b022u, 0x562cu, 0x57ceu, 0xa78b8b4ff0145babuL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40d8be16u, 0x5217u, 0x581cu, 0x9ab2ce9b2f2e8e00uL)
    }
}

private fun abiIActivationSignalDetectionConfigurationCreationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivationSignalDetectionConfigurationCreationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ActivationSignalDetectionConfigurationCreationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivationSignalDetectionConfigurationCreationResult_6(ptr, out.ptr))
        out.value
    }
    val configuration: windows.applicationmodel.conversationalagent.ActivationSignalDetectionConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivationSignalDetectionConfigurationCreationResult_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.conversationalagent.ActivationSignalDetectionConfiguration(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c89bc1bu, 0x8d12u, 0x5e48u, 0xa71c7f6bc1cd66e0uL)
    }
}

object ActivationSignalDetectionConfigurationCreationStatus {
    const val Success: Int = 0
    const val SignalIdNotAvailable: Int = 1
    const val ModelIdNotSupported: Int = 2
    const val InvalidSignalId: Int = 3
    const val InvalidModelId: Int = 4
    const val InvalidDisplayName: Int = 5
    const val ConfigurationAlreadyExists: Int = 6
    const val CreationNotSupported: Int = 7
}

object ActivationSignalDetectionConfigurationRemovalResult {
    const val Success: Int = 0
    const val NotFound: Int = 1
    const val CurrentlyEnabled: Int = 2
    const val RemovalNotSupported: Int = 3
}

object ActivationSignalDetectionConfigurationSetModelDataResult {
    const val Success: Int = 0
    const val EmptyModelData: Int = 1
    const val UnsupportedFormat: Int = 2
    const val ConfigurationCurrentlyEnabled: Int = 3
    const val InvalidData: Int = 4
    const val SetModelDataNotSupported: Int = 5
    const val ConfigurationNotFound: Int = 6
    const val UnknownError: Int = 7
}

object ActivationSignalDetectionConfigurationStateChangeResult {
    const val Success: Int = 0
    const val NoModelData: Int = 1
    const val ConfigurationNotFound: Int = 2
}

object ActivationSignalDetectionTrainingDataFormat {
    const val Voice8kHz8BitMono: Int = 0
    const val Voice8kHz16BitMono: Int = 1
    const val Voice16kHz8BitMono: Int = 2
    const val Voice16kHz16BitMono: Int = 3
    const val VoiceOEMDefined: Int = 4
    const val Audio44kHz8BitMono: Int = 5
    const val Audio44kHz16BitMono: Int = 6
    const val Audio48kHz8BitMono: Int = 7
    const val Audio48kHz16BitMono: Int = 8
    const val AudioOEMDefined: Int = 9
    const val OtherOEMDefined: Int = 10
}

private fun abiIActivationSignalDetector_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivationSignalDetector_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivationSignalDetector_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_2316(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_2317(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_2316(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2317(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIActivationSignalDetector_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_ActivationSignalDetectionTrainingDataFormat: CValue<GUID> get() = guidOf(0x679189c6u, 0x73c4u, 0x5295u, 0x8b046ce05cab4d17uL)

class IVectorView_ActivationSignalDetectionTrainingDataFormat(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_2316(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2317(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x679189c6u, 0x73c4u, 0x5295u, 0x8b046ce05cab4d17uL)
    }
}

private fun abiIActivationSignalDetector_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_ActivationSignalDetectorPowerState: CValue<GUID> get() = guidOf(0xc303fd7fu, 0xd073u, 0x54c3u, 0x8411c118226323acuL)

class IVectorView_ActivationSignalDetectorPowerState(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_2316(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2317(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc303fd7fu, 0xd073u, 0x54c3u, 0x8411c118226323acuL)
    }
}

private fun abiIActivationSignalDetector_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivationSignalDetector_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_IVectorView_String: CValue<GUID> get() = guidOf(0x2f92b529u, 0x119bu, 0x575au, 0xa4193904b4e41af2uL)

private fun abiIActivationSignalDetector_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActivationSignalDetector_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIActivationSignalDetector_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

val IID_IVectorView_ActivationSignalDetectionConfiguration: CValue<GUID> get() = guidOf(0x2515803eu, 0x4d85u, 0x5df7u, 0xa88a88388730d659uL)

class IVectorView_ActivationSignalDetectionConfiguration(ptr: COpaquePointer) : ComVector<windows.applicationmodel.conversationalagent.ActivationSignalDetectionConfiguration?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.conversationalagent.ActivationSignalDetectionConfiguration? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_2316(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.conversationalagent.ActivationSignalDetectionConfiguration(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2317(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2515803eu, 0x4d85u, 0x5df7u, 0xa88a88388730d659uL)
    }
}

private fun abiIActivationSignalDetector_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_ActivationSignalDetectionConfiguration: CValue<GUID> get() = guidOf(0xec02c465u, 0x2697u, 0x5e66u, 0xb8671411dd7d57a7uL)

private fun abiIActivationSignalDetector_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivationSignalDetector_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_ActivationSignalDetectionConfiguration: CValue<GUID> get() = guidOf(0x754c4ad1u, 0x97e2u, 0x5443u, 0x85585d9d5305d01buL)

private fun abiIActivationSignalDetector_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIActivationSignalDetector_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActivationSignalDetector_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_IVector_String: CValue<GUID> get() = guidOf(0x92b02cd3u, 0xaa6eu, 0x573du, 0xbc038d2309cba3ebuL)

private fun abiIActivationSignalDetector2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVector_1_6_2332(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_2333(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_8_2334(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_2335(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_2336(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_2337(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_2338(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_2339(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_2340(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_2332(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_2333(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.conversationalagent.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_2334(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.conversationalagent.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_2335(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_2336(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_2337(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_2338(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_2339(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_2340(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

private fun abiIActivationSignalDetector2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_ActivationSignalDetectionConfigurationCreationResult: CValue<GUID> get() = guidOf(0xedd52757u, 0x74d4u, 0x5837u, 0x941fc37c5d4b4f53uL)

private fun abiIActivationSignalDetector2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIActivationSignalDetector2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

val IID_IAsyncOperation_ActivationSignalDetectionConfigurationRemovalResult: CValue<GUID> get() = guidOf(0x312794cbu, 0xe43u, 0x5cbfu, 0xa14858a9d7a65c14uL)

private fun abiIActivationSignalDetector2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIActivationSignalDetector2_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIActivationSignalDetector2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ActivationSignalDetector(ptr: COpaquePointer) : Inspectable(ptr) {
    val providerId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivationSignalDetector_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivationSignalDetector_7(ptr, out.ptr))
        out.value
    }
    val canCreateConfigurations: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIActivationSignalDetector_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val supportedModelDataTypes: windows.applicationmodel.conversationalagent.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivationSignalDetector_9(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.conversationalagent.IVectorView_String(it) }
    }
    val supportedTrainingDataFormats: windows.applicationmodel.conversationalagent.IVectorView_ActivationSignalDetectionTrainingDataFormat? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivationSignalDetector_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.conversationalagent.IVectorView_ActivationSignalDetectionTrainingDataFormat(it) }
    }
    val supportedPowerStates: windows.applicationmodel.conversationalagent.IVectorView_ActivationSignalDetectorPowerState? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivationSignalDetector_11(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.conversationalagent.IVectorView_ActivationSignalDetectorPowerState(it) }
    }
    fun getSupportedModelIdsForSignalId(signalId: String): windows.applicationmodel.conversationalagent.IVectorView_String? = memScoped {
        val h0 = hstringOf(signalId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivationSignalDetector_12(ptr, h0, out.ptr))
        out.value?.let { windows.applicationmodel.conversationalagent.IVectorView_String(it) }
    }
    suspend fun getSupportedModelIdsForSignalIdAsync(signalId: String): windows.applicationmodel.conversationalagent.IVectorView_String? {
        val operation = memScoped {
            val h0 = hstringOf(signalId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIActivationSignalDetector_13(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7c7899beu, 0x5f2eu, 0x5bf3u, 0xade5ad98b772c7cduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.conversationalagent.IVectorView_String(it) }
            }
        }
    }
    fun createConfiguration(signalId: String, modelId: String, displayName: String): Unit = memScoped {
        val h0 = hstringOf(signalId)
        val h1 = hstringOf(modelId)
        val h2 = hstringOf(displayName)
        checkHresult(abiIActivationSignalDetector_14(ptr, h0, h1, h2))
        Unit
    }
    suspend fun createConfigurationAsync(signalId: String, modelId: String, displayName: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(signalId)
            val h1 = hstringOf(modelId)
            val h2 = hstringOf(displayName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIActivationSignalDetector_15(ptr, h0, h1, h2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun getConfigurations(): windows.applicationmodel.conversationalagent.IVectorView_ActivationSignalDetectionConfiguration? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivationSignalDetector_16(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.conversationalagent.IVectorView_ActivationSignalDetectionConfiguration(it) }
    }
    suspend fun getConfigurationsAsync(): windows.applicationmodel.conversationalagent.IVectorView_ActivationSignalDetectionConfiguration? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIActivationSignalDetector_17(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3678f40bu, 0x3b3bu, 0x539bu, 0x8b7c6f3ab257fb75uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.conversationalagent.IVectorView_ActivationSignalDetectionConfiguration(it) }
            }
        }
    }
    fun getConfiguration(signalId: String, modelId: String): windows.applicationmodel.conversationalagent.ActivationSignalDetectionConfiguration? = memScoped {
        val h0 = hstringOf(signalId)
        val h1 = hstringOf(modelId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivationSignalDetector_18(ptr, h0, h1, out.ptr))
        out.value?.let { windows.applicationmodel.conversationalagent.ActivationSignalDetectionConfiguration(it) }
    }
    suspend fun getConfigurationAsync(signalId: String, modelId: String): windows.applicationmodel.conversationalagent.ActivationSignalDetectionConfiguration? {
        val operation = memScoped {
            val h0 = hstringOf(signalId)
            val h1 = hstringOf(modelId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIActivationSignalDetector_19(ptr, h0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf2c357e2u, 0xb348u, 0x5451u, 0x82a3f00048c3a217uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.conversationalagent.ActivationSignalDetectionConfiguration(it) }
            }
        }
    }
    fun removeConfiguration(signalId: String, modelId: String): Unit = memScoped {
        val h0 = hstringOf(signalId)
        val h1 = hstringOf(modelId)
        checkHresult(abiIActivationSignalDetector_20(ptr, h0, h1))
        Unit
    }
    suspend fun removeConfigurationAsync(signalId: String, modelId: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(signalId)
            val h1 = hstringOf(modelId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIActivationSignalDetector_21(ptr, h0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun getAvailableModelIdsForSignalIdAsync(signalId: String): windows.applicationmodel.conversationalagent.IVector_String? {
        val operation = memScoped {
            val h0 = hstringOf(signalId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIActivationSignalDetector2_6(query(this@ActivationSignalDetector.ptr, guidOf(0xc7e2490au, 0xbaa5u, 0x59d2u, 0x85d1ba42f7cf78c9uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xfae4b396u, 0x97c8u, 0x5cc3u, 0xbf88ea3098edf6b2uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.conversationalagent.IVector_String(it) }
            }
        }
    }
    fun getAvailableModelIdsForSignalId(signalId: String): windows.applicationmodel.conversationalagent.IVector_String? = memScoped {
        val h0 = hstringOf(signalId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivationSignalDetector2_7(query(this@ActivationSignalDetector.ptr, guidOf(0xc7e2490au, 0xbaa5u, 0x59d2u, 0x85d1ba42f7cf78c9uL)), h0, out.ptr))
        out.value?.let { windows.applicationmodel.conversationalagent.IVector_String(it) }
    }
    suspend fun createConfigurationWithResultAsync(signalId: String, modelId: String, displayName: String): windows.applicationmodel.conversationalagent.ActivationSignalDetectionConfigurationCreationResult? {
        val operation = memScoped {
            val h0 = hstringOf(signalId)
            val h1 = hstringOf(modelId)
            val h2 = hstringOf(displayName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIActivationSignalDetector2_8(query(this@ActivationSignalDetector.ptr, guidOf(0xc7e2490au, 0xbaa5u, 0x59d2u, 0x85d1ba42f7cf78c9uL)), h0, h1, h2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x67d722c6u, 0xe9e6u, 0x56efu, 0xbd6396fc1a6d0292uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.conversationalagent.ActivationSignalDetectionConfigurationCreationResult(it) }
            }
        }
    }
    fun createConfigurationWithResult(signalId: String, modelId: String, displayName: String): windows.applicationmodel.conversationalagent.ActivationSignalDetectionConfigurationCreationResult? = memScoped {
        val h0 = hstringOf(signalId)
        val h1 = hstringOf(modelId)
        val h2 = hstringOf(displayName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivationSignalDetector2_9(query(this@ActivationSignalDetector.ptr, guidOf(0xc7e2490au, 0xbaa5u, 0x59d2u, 0x85d1ba42f7cf78c9uL)), h0, h1, h2, out.ptr))
        out.value?.let { windows.applicationmodel.conversationalagent.ActivationSignalDetectionConfigurationCreationResult(it) }
    }
    suspend fun removeConfigurationWithResultAsync(signalId: String, modelId: String): Int {
        val operation = memScoped {
            val h0 = hstringOf(signalId)
            val h1 = hstringOf(modelId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIActivationSignalDetector2_10(query(this@ActivationSignalDetector.ptr, guidOf(0xc7e2490au, 0xbaa5u, 0x59d2u, 0x85d1ba42f7cf78c9uL)), h0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xdf53d38du, 0x347fu, 0x587du, 0xb115be893a8d7c49uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun removeConfigurationWithResult(signalId: String, modelId: String): Int = memScoped {
        val h0 = hstringOf(signalId)
        val h1 = hstringOf(modelId)
        val out = alloc<IntVar>()
        checkHresult(abiIActivationSignalDetector2_11(query(this@ActivationSignalDetector.ptr, guidOf(0xc7e2490au, 0xbaa5u, 0x59d2u, 0x85d1ba42f7cf78c9uL)), h0, h1, out.ptr))
        out.value
    }
    val detectorId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivationSignalDetector2_12(query(this@ActivationSignalDetector.ptr, guidOf(0xc7e2490au, 0xbaa5u, 0x59d2u, 0x85d1ba42f7cf78c9uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5bf345fu, 0xa4d0u, 0x5b2bu, 0x8e65b3c55ee756ffuL)
    }
}

object ActivationSignalDetectorKind {
    const val AudioPattern: Int = 0
    const val AudioImpulse: Int = 1
    const val HardwareEvent: Int = 2
}

object ActivationSignalDetectorPowerState {
    const val HighPower: Int = 0
    const val ConnectedLowPower: Int = 1
    const val DisconnectedLowPower: Int = 2
}

object ConversationalAgentActivationKind {
    const val VoiceActivationPreview: Int = 0
    const val Foreground: Int = 1
}

object ConversationalAgentActivationResult {
    const val Success: Int = 0
    const val AgentInactive: Int = 1
    const val ScreenNotAvailable: Int = 2
    const val AgentInterrupted: Int = 3
}

val IID_IVectorView_ActivationSignalDetector: CValue<GUID> get() = guidOf(0x6e514658u, 0xda3du, 0x5201u, 0x9eb2b2ef1c8dd1bauL)

class IVectorView_ActivationSignalDetector(ptr: COpaquePointer) : ComVector<windows.applicationmodel.conversationalagent.ActivationSignalDetector?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.conversationalagent.ActivationSignalDetector? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_2316(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.conversationalagent.ActivationSignalDetector(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2317(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e514658u, 0xda3du, 0x5201u, 0x9eb2b2ef1c8dd1bauL)
    }
}

private fun abiIConversationalAgentDetectorManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_ActivationSignalDetector: CValue<GUID> get() = guidOf(0xecc1a135u, 0xa8a5u, 0x51b9u, 0x8e1a6340d9f56caeuL)

private fun abiIConversationalAgentDetectorManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConversationalAgentDetectorManager_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIConversationalAgentDetectorManager_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIConversationalAgentDetectorManager2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_ActivationSignalDetector: CValue<GUID> get() = guidOf(0x3566eb2eu, 0x4f9cu, 0x5261u, 0x998d90296eff00c5uL)

private fun abiIConversationalAgentDetectorManager2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIConversationalAgentDetectorManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ConversationalAgentDetectorManager(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getAllActivationSignalDetectors(): windows.applicationmodel.conversationalagent.IVectorView_ActivationSignalDetector? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConversationalAgentDetectorManager_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.conversationalagent.IVectorView_ActivationSignalDetector(it) }
    }
    suspend fun getAllActivationSignalDetectorsAsync(): windows.applicationmodel.conversationalagent.IVectorView_ActivationSignalDetector? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIConversationalAgentDetectorManager_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xec801b3u, 0x4434u, 0x5d72u, 0x9a12926ed91738a9uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.conversationalagent.IVectorView_ActivationSignalDetector(it) }
            }
        }
    }
    fun getActivationSignalDetectors(kind: Int): windows.applicationmodel.conversationalagent.IVectorView_ActivationSignalDetector? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConversationalAgentDetectorManager_8(ptr, kind, out.ptr))
        out.value?.let { windows.applicationmodel.conversationalagent.IVectorView_ActivationSignalDetector(it) }
    }
    suspend fun getActivationSignalDetectorsAsync(kind: Int): windows.applicationmodel.conversationalagent.IVectorView_ActivationSignalDetector? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIConversationalAgentDetectorManager_9(ptr, kind, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xec801b3u, 0x4434u, 0x5d72u, 0x9a12926ed91738a9uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.conversationalagent.IVectorView_ActivationSignalDetector(it) }
            }
        }
    }
    fun getActivationSignalDetectorFromId(detectorId: String): windows.applicationmodel.conversationalagent.ActivationSignalDetector? = memScoped {
        val h0 = hstringOf(detectorId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConversationalAgentDetectorManager2_6(query(this@ConversationalAgentDetectorManager.ptr, guidOf(0x84610f31u, 0xd7f3u, 0x52feu, 0x9311c9eb4e3eb30auL)), h0, out.ptr))
        out.value?.let { windows.applicationmodel.conversationalagent.ActivationSignalDetector(it) }
    }
    suspend fun getActivationSignalDetectorFromIdAsync(detectorId: String): windows.applicationmodel.conversationalagent.ActivationSignalDetector? {
        val operation = memScoped {
            val h0 = hstringOf(detectorId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIConversationalAgentDetectorManager2_7(query(this@ConversationalAgentDetectorManager.ptr, guidOf(0x84610f31u, 0xd7f3u, 0x52feu, 0x9311c9eb4e3eb30auL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x550e15d0u, 0x52f2u, 0x5369u, 0xbed9646c9589140buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.conversationalagent.ActivationSignalDetector(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde94fbb0u, 0x597au, 0x5df8u, 0x8cfb9dbb583ba3ffuL)
        val default: windows.applicationmodel.conversationalagent.ConversationalAgentDetectorManager? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIConversationalAgentDetectorManagerStatics_6(factory("Windows.ApplicationModel.ConversationalAgent.ConversationalAgentDetectorManager", guidOf(0x36a8d283u, 0xfa0eu, 0x5693u, 0x84890fb2f0ab40d3uL)), out.ptr))
            out.value?.let { windows.applicationmodel.conversationalagent.ConversationalAgentDetectorManager(it) }
        }
    
    }
}

private fun abiIConversationalAgentSession_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConversationalAgentSession_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConversationalAgentSession_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConversationalAgentSession_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConversationalAgentSession_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConversationalAgentSession_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConversationalAgentSession_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConversationalAgentSession_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_ConversationalAgentSessionUpdateResponse: CValue<GUID> get() = guidOf(0x4b85887bu, 0x8070u, 0x5ef9u, 0xaac892515257061euL)

private fun abiIConversationalAgentSession_20(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIConversationalAgentSession_21(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIConversationalAgentSession_22(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIConversationalAgentSession_23(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIConversationalAgentSession_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConversationalAgentSession_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Object: CValue<GUID> get() = guidOf(0xabf53c57u, 0xee50u, 0x5342u, 0xb52a26e3b8cc024fuL)

private fun abiIConversationalAgentSession_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConversationalAgentSession_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_AudioDeviceInputNode: CValue<GUID> get() = guidOf(0xd009b9cbu, 0xe9c1u, 0x5d8du, 0x9575c33ac26ce44auL)

private fun abiIConversationalAgentSession_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIConversationalAgentSession_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIConversationalAgentSession_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConversationalAgentSession_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConversationalAgentSession_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConversationalAgentSession_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_UInt32: CValue<GUID> get() = guidOf(0xef60385fu, 0xbe78u, 0x584bu, 0xaaef7829ada2b0deuL)

private fun abiIConversationalAgentSession_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConversationalAgentSession_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIConversationalAgentSession_36(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIConversationalAgentSession_37(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

val IID_IAsyncOperation_IVectorView_UInt32: CValue<GUID> get() = guidOf(0x52c56f3cu, 0x713au, 0x5162u, 0x9e62362ce7ed53beuL)

private fun abiIConversationalAgentSession_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_UInt32(ptr: COpaquePointer) : ComVector<UInt>(ptr) {
    override operator fun get(index: UInt): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_6_2316(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2317(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5ce1a07u, 0x8d33u, 0x5007u, 0xba647d2508ccf85cuL)
    }
}

val IID_IVectorView_UInt32: CValue<GUID> get() = guidOf(0xe5ce1a07u, 0x8d33u, 0x5007u, 0xba647d2508ccf85cuL)

private fun abiIConversationalAgentSession_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_ConversationalAgentActivationResult: CValue<GUID> get() = guidOf(0xd177b8f3u, 0xd984u, 0x5c78u, 0xa57ff096e291b374uL)

private fun abiIConversationalAgentSession2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIConversationalAgentSession2_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIConversationalAgentSession2_8(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIConversationalAgentSession2_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IVectorView_ConversationalAgentVoiceActivationPrerequisiteKind: CValue<GUID> get() = guidOf(0x82216c11u, 0x1e7au, 0x592cu, 0x9a3d15d63e6fdd19uL)

class IVectorView_ConversationalAgentVoiceActivationPrerequisiteKind(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_2316(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2317(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82216c11u, 0x1e7au, 0x592cu, 0x9a3d15d63e6fdd19uL)
    }
}

private fun abiIConversationalAgentSession2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_ConversationalAgentVoiceActivationPrerequisiteKind: CValue<GUID> get() = guidOf(0xc192099du, 0xc28au, 0x550au, 0x8c2be31c8fabcb4buL)

private fun abiIConversationalAgentSession2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_ConversationalAgentSession: CValue<GUID> get() = guidOf(0x51831e09u, 0x6f91u, 0x59b0u, 0x820d60b97775c575uL)

private fun abiIConversationalAgentSessionStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConversationalAgentSessionStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ConversationalAgentSession(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onSessionInterrupted(handler: (windows.applicationmodel.conversationalagent.ConversationalAgentSession?, windows.applicationmodel.conversationalagent.ConversationalAgentSessionInterruptedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xe1c093f2u, 0xc2f4u, 0x58c6u, 0x9fd13beb13b18ec8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.conversationalagent.ConversationalAgentSession(it) }
            val p1 = lent(a1) { windows.applicationmodel.conversationalagent.ConversationalAgentSessionInterruptedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSignalDetected(handler: (windows.applicationmodel.conversationalagent.ConversationalAgentSession?, windows.applicationmodel.conversationalagent.ConversationalAgentSignalDetectedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xd4b78ffbu, 0x98b2u, 0x5004u, 0x9cb424dd755734fbuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.conversationalagent.ConversationalAgentSession(it) }
            val p1 = lent(a1) { windows.applicationmodel.conversationalagent.ConversationalAgentSignalDetectedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSystemStateChanged(handler: (windows.applicationmodel.conversationalagent.ConversationalAgentSession?, windows.applicationmodel.conversationalagent.ConversationalAgentSystemStateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xac7da0c7u, 0xd0d3u, 0x5bacu, 0xbbc952ad49131f1fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.conversationalagent.ConversationalAgentSession(it) }
            val p1 = lent(a1) { windows.applicationmodel.conversationalagent.ConversationalAgentSystemStateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val agentState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIConversationalAgentSession_12(ptr, out.ptr))
        out.value
    }
    val signal: windows.applicationmodel.conversationalagent.ConversationalAgentSignal? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConversationalAgentSession_13(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.conversationalagent.ConversationalAgentSignal(it) }
    }
    val isIndicatorLightAvailable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIConversationalAgentSession_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isScreenAvailable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIConversationalAgentSession_15(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isUserAuthenticated: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIConversationalAgentSession_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isVoiceActivationAvailable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIConversationalAgentSession_17(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isInterruptible: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIConversationalAgentSession_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isInterrupted: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIConversationalAgentSession_19(ptr, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun requestInterruptibleAsync(interruptible: Boolean): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIConversationalAgentSession_20(ptr, (if (interruptible) 1 else 0).toUByte(), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6f43477au, 0x1c5u, 0x59e2u, 0x96e21d9a00409159uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun requestInterruptible(interruptible: Boolean): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIConversationalAgentSession_21(ptr, (if (interruptible) 1 else 0).toUByte(), out.ptr))
        out.value
    }
    suspend fun requestAgentStateChangeAsync(state: Int): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIConversationalAgentSession_22(ptr, state, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6f43477au, 0x1c5u, 0x59e2u, 0x96e21d9a00409159uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun requestAgentStateChange(state: Int): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIConversationalAgentSession_23(ptr, state, out.ptr))
        out.value
    }
    suspend fun requestForegroundActivationAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIConversationalAgentSession_24(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6f43477au, 0x1c5u, 0x59e2u, 0x96e21d9a00409159uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun requestForegroundActivation(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIConversationalAgentSession_25(ptr, out.ptr))
        out.value
    }
    suspend fun getAudioClientAsync(): Inspectable? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIConversationalAgentSession_26(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3f08262eu, 0xa2e1u, 0x5134u, 0x9297e9211f481a2duL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { Inspectable(it) }
            }
        }
    }
    fun getAudioClient(): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConversationalAgentSession_27(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    suspend fun createAudioDeviceInputNodeAsync(graph: windows.media.audio.AudioGraph?): windows.media.audio.AudioDeviceInputNode? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIConversationalAgentSession_28(ptr, graph?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x19b1586du, 0xdb7du, 0x55e8u, 0x97292256bd9984d4uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.audio.AudioDeviceInputNode(it) }
            }
        }
    }
    fun createAudioDeviceInputNode(graph: windows.media.audio.AudioGraph?): windows.media.audio.AudioDeviceInputNode? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConversationalAgentSession_29(ptr, graph?.ptr, out.ptr))
        out.value?.let { windows.media.audio.AudioDeviceInputNode(it) }
    }
    suspend fun getAudioCaptureDeviceIdAsync(): String {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIConversationalAgentSession_30(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    fun getAudioCaptureDeviceId(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConversationalAgentSession_31(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun getAudioRenderDeviceIdAsync(): String {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIConversationalAgentSession_32(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    fun getAudioRenderDeviceId(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConversationalAgentSession_33(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun getSignalModelIdAsync(): UInt {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIConversationalAgentSession_34(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9343b6e7u, 0xe3d2u, 0x5e4au, 0xab2d2bce4919a6a4uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun getSignalModelId(): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIConversationalAgentSession_35(ptr, out.ptr))
        out.value
    }
    suspend fun setSignalModelIdAsync(signalModelId: UInt): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIConversationalAgentSession_36(ptr, signalModelId, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    fun setSignalModelId(signalModelId: UInt): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIConversationalAgentSession_37(ptr, signalModelId, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun getSupportedSignalModelIdsAsync(): windows.applicationmodel.conversationalagent.IVectorView_UInt32? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIConversationalAgentSession_38(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x55772f29u, 0xda64u, 0x5c87u, 0x871c074337a84573uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.conversationalagent.IVectorView_UInt32(it) }
            }
        }
    }
    fun getSupportedSignalModelIds(): windows.applicationmodel.conversationalagent.IVectorView_UInt32? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConversationalAgentSession_39(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.conversationalagent.IVectorView_UInt32(it) }
    }
    suspend fun requestActivationAsync(activationKind: Int): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIConversationalAgentSession2_6(query(this@ConversationalAgentSession.ptr, guidOf(0xa7a9fbf9u, 0xac78u, 0x57ffu, 0x9596acc7a1c9a607uL)), activationKind, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x41948ce0u, 0x5d83u, 0x5e12u, 0xa8ba114c4a3a62e3uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun requestActivation(activationKind: Int): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIConversationalAgentSession2_7(query(this@ConversationalAgentSession.ptr, guidOf(0xa7a9fbf9u, 0xac78u, 0x57ffu, 0x9596acc7a1c9a607uL)), activationKind, out.ptr))
        out.value
    }
    suspend fun setSupportLockScreenActivationAsync(lockScreenActivationSupported: Boolean): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIConversationalAgentSession2_8(query(this@ConversationalAgentSession.ptr, guidOf(0xa7a9fbf9u, 0xac78u, 0x57ffu, 0x9596acc7a1c9a607uL)), (if (lockScreenActivationSupported) 1 else 0).toUByte(), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun setSupportLockScreenActivation(lockScreenActivationSupported: Boolean): Unit = memScoped {
        checkHresult(abiIConversationalAgentSession2_9(query(this@ConversationalAgentSession.ptr, guidOf(0xa7a9fbf9u, 0xac78u, 0x57ffu, 0x9596acc7a1c9a607uL)), (if (lockScreenActivationSupported) 1 else 0).toUByte()))
        Unit
    }
    fun getMissingPrerequisites(): windows.applicationmodel.conversationalagent.IVectorView_ConversationalAgentVoiceActivationPrerequisiteKind? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConversationalAgentSession2_10(query(this@ConversationalAgentSession.ptr, guidOf(0xa7a9fbf9u, 0xac78u, 0x57ffu, 0x9596acc7a1c9a607uL)), out.ptr))
        out.value?.let { windows.applicationmodel.conversationalagent.IVectorView_ConversationalAgentVoiceActivationPrerequisiteKind(it) }
    }
    suspend fun getMissingPrerequisitesAsync(): windows.applicationmodel.conversationalagent.IVectorView_ConversationalAgentVoiceActivationPrerequisiteKind? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIConversationalAgentSession2_11(query(this@ConversationalAgentSession.ptr, guidOf(0xa7a9fbf9u, 0xac78u, 0x57ffu, 0x9596acc7a1c9a607uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x80bbbe11u, 0xf1c5u, 0x5a42u, 0xb20b005a57f88011uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.conversationalagent.IVectorView_ConversationalAgentVoiceActivationPrerequisiteKind(it) }
            }
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_2305(query(this@ConversationalAgentSession.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdaaae09au, 0xb7bau, 0x57e5u, 0xad13df520f9b6fa7uL)
        suspend fun getCurrentSessionAsync(): windows.applicationmodel.conversationalagent.ConversationalAgentSession? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIConversationalAgentSessionStatics_6(factory("Windows.ApplicationModel.ConversationalAgent.ConversationalAgentSession", guidOf(0xa005166eu, 0xe954u, 0x576eu, 0xbe0411b8ed10f37buL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x77a96a1u, 0x7932u, 0x5db3u, 0xa50334a30571f3f2uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.conversationalagent.ConversationalAgentSession(it) }
                }
            }
        }
    
        fun getCurrentSessionSync(): windows.applicationmodel.conversationalagent.ConversationalAgentSession? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIConversationalAgentSessionStatics_7(factory("Windows.ApplicationModel.ConversationalAgent.ConversationalAgentSession", guidOf(0xa005166eu, 0xe954u, 0x576eu, 0xbe0411b8ed10f37buL)), out.ptr))
            out.value?.let { windows.applicationmodel.conversationalagent.ConversationalAgentSession(it) }
        }
    
    }
}

class ConversationalAgentSessionInterruptedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9766591fu, 0xf63du, 0x5d3eu, 0x9bf2bd0760552686uL)
    }
}

object ConversationalAgentSessionUpdateResponse {
    const val Success: Int = 0
    const val Failed: Int = 1
}

private fun abiIConversationalAgentSignal_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConversationalAgentSignal_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIConversationalAgentSignal_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConversationalAgentSignal_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConversationalAgentSignal_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConversationalAgentSignal_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConversationalAgentSignal_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConversationalAgentSignal_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConversationalAgentSignal_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConversationalAgentSignal_15(self: COpaquePointer?, a0: Long): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIConversationalAgentSignal_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConversationalAgentSignal_17(self: COpaquePointer?, a0: Long): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIConversationalAgentSignal2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConversationalAgentSignal2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ConversationalAgentSignal(ptr: COpaquePointer) : Inspectable(ptr) {
    var isSignalVerificationRequired: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIConversationalAgentSignal_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIConversationalAgentSignal_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var signalId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConversationalAgentSignal_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIConversationalAgentSignal_9(ptr, h0))
        }
    var signalName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConversationalAgentSignal_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIConversationalAgentSignal_11(ptr, h0))
        }
    var signalContext: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConversationalAgentSignal_12(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIConversationalAgentSignal_13(ptr, value?.ptr))
        }
    var signalStart: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIConversationalAgentSignal_14(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIConversationalAgentSignal_15(ptr, byValue(s0, 8L)))
        }
    var signalEnd: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIConversationalAgentSignal_16(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIConversationalAgentSignal_17(ptr, byValue(s0, 8L)))
        }
    val detectorId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConversationalAgentSignal2_6(query(this@ConversationalAgentSignal.ptr, guidOf(0xd0cc7ba9u, 0x9a7bu, 0x5c34u, 0x880eb6146c904ecbuL)), out.ptr))
        takeHstring(out.value)
    }
    val detectorKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIConversationalAgentSignal2_7(query(this@ConversationalAgentSignal.ptr, guidOf(0xd0cc7ba9u, 0x9a7bu, 0x5c34u, 0x880eb6146c904ecbuL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20ed25f7u, 0xb120u, 0x51f2u, 0x8603265d6a47f232uL)
    }
}

class ConversationalAgentSignalDetectedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d57eb8fu, 0xf88au, 0x599bu, 0x91d3d604876708bcuL)
    }
}

object ConversationalAgentState {
    const val Inactive: Int = 0
    const val Detecting: Int = 1
    const val Listening: Int = 2
    const val Working: Int = 3
    const val Speaking: Int = 4
    const val ListeningAndSpeaking: Int = 5
}

object ConversationalAgentSystemStateChangeType {
    const val UserAuthentication: Int = 0
    const val ScreenAvailability: Int = 1
    const val IndicatorLightAvailability: Int = 2
    const val VoiceActivationAvailability: Int = 3
}

private fun abiIConversationalAgentSystemStateChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ConversationalAgentSystemStateChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val systemStateChangeType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIConversationalAgentSystemStateChangedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c2c6e3eu, 0x2785u, 0x59a7u, 0x8e7138adeef79928uL)
    }
}

object ConversationalAgentVoiceActivationPrerequisiteKind {
    const val MicrophonePermission: Int = 0
    const val KnownAgents: Int = 1
    const val AgentAllowed: Int = 2
    const val AppCapability: Int = 3
    const val BackgroundTaskRegistration: Int = 4
    const val PolicyPermission: Int = 5
}

object DetectionConfigurationAvailabilityChangeKind {
    const val SystemResourceAccess: Int = 0
    const val Permission: Int = 1
    const val LockScreenPermission: Int = 2
}

private fun abiIDetectionConfigurationAvailabilityChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DetectionConfigurationAvailabilityChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDetectionConfigurationAvailabilityChangedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5129c9fbu, 0x4be8u, 0x5f14u, 0xaf2b88d62b1b4462uL)
    }
}

private fun abiIDetectionConfigurationAvailabilityInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDetectionConfigurationAvailabilityInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDetectionConfigurationAvailabilityInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDetectionConfigurationAvailabilityInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_SignalDetectorResourceKind: CValue<GUID> get() = guidOf(0xa847ac9bu, 0xa9aeu, 0x55c5u, 0x811d920122e361d6uL)

class IVectorView_SignalDetectorResourceKind(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_2316(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2317(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa847ac9bu, 0xa9aeu, 0x55c5u, 0x811d920122e361d6uL)
    }
}

private fun abiIDetectionConfigurationAvailabilityInfo2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DetectionConfigurationAvailabilityInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val isEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDetectionConfigurationAvailabilityInfo_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val hasSystemResourceAccess: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDetectionConfigurationAvailabilityInfo_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val hasPermission: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDetectionConfigurationAvailabilityInfo_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val hasLockScreenPermission: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDetectionConfigurationAvailabilityInfo_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val unavailableSystemResources: windows.applicationmodel.conversationalagent.IVectorView_SignalDetectorResourceKind? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDetectionConfigurationAvailabilityInfo2_6(query(this@DetectionConfigurationAvailabilityInfo.ptr, guidOf(0x30e06433u, 0x38b3u, 0x5c4bu, 0x84c362b6e685b2ffuL)), out.ptr))
        out.value?.let { windows.applicationmodel.conversationalagent.IVectorView_SignalDetectorResourceKind(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5affeb0u, 0x40f0u, 0x5398u, 0xb83891979c2c6208uL)
    }
}

object DetectionConfigurationTrainingStatus {
    const val Success: Int = 0
    const val FormatNotSupported: Int = 1
    const val VoiceTooQuiet: Int = 2
    const val VoiceTooLoud: Int = 3
    const val VoiceTooFast: Int = 4
    const val VoiceTooSlow: Int = 5
    const val VoiceQualityProblem: Int = 6
    const val TrainingSystemInternalError: Int = 7
    const val TrainingTimedOut: Int = 8
    const val ConfigurationNotFound: Int = 9
}

object SignalDetectorResourceKind {
    const val ParallelModelSupport: Int = 0
    const val ParallelModelSupportForAgent: Int = 1
    const val ParallelSignalSupport: Int = 2
    const val ParallelSignalSupportForAgent: Int = 3
    const val DisplayOffSupport: Int = 4
    const val PluggedInPower: Int = 5
    const val Detector: Int = 6
    const val SupportedSleepState: Int = 7
    const val SupportedBatterySaverState: Int = 8
    const val ScreenAvailability: Int = 9
    const val InputHardware: Int = 10
    const val AcousticEchoCancellation: Int = 11
    const val ModelIdSupport: Int = 12
    const val DataChannel: Int = 13
}

