@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ai.machinelearning

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiILearningModelFeatureDescriptor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModelFeatureDescriptor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModelFeatureDescriptor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModelFeatureDescriptor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ILearningModelFeatureDescriptor(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelFeatureDescriptor_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelFeatureDescriptor_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILearningModelFeatureDescriptor_8(ptr, out.ptr))
        out.value
    }
    val isRequired: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILearningModelFeatureDescriptor_9(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc08cf7cu, 0x6ed0u, 0x4004u, 0x97bab9a2eecd2b4fuL)
    }
}

private fun abiILearningModelFeatureValue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ILearningModelFeatureValue(ptr: COpaquePointer) : Inspectable(ptr) {
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILearningModelFeatureValue_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf51005dbu, 0x4085u, 0x4dfeu, 0x9fed95eb0c0cf75cuL)
    }
}

class ILearningModelOperatorProvider(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a222e5du, 0xafb1u, 0x47edu, 0xbfadb5b3a459ec04uL)
    }
}

private fun abiITensor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Int64: CValue<GUID> get() = guidOf(0x8221aa0eu, 0xd1d2u, 0x5b22u, 0xa91805672812d12fuL)

private fun abiIVectorView_1_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_Int64(ptr: COpaquePointer) : ComVector<Long>(ptr) {
    override operator fun get(index: UInt): Long = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiIVectorView_1_6(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8221aa0eu, 0xd1d2u, 0x5b22u, 0xa91805672812d12fuL)
    }
}

private fun abiITensor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ITensor(ptr: COpaquePointer) : Inspectable(ptr) {
    val tensorKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITensor_6(ptr, out.ptr))
        out.value
    }
    val shape: windows.ai.machinelearning.IVectorView_Int64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensor_7(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_Int64(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5489593u, 0xa305u, 0x4a25u, 0xad09440119b4b7f6uL)
    }
}

private fun abiIImageFeatureDescriptor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageFeatureDescriptor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageFeatureDescriptor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageFeatureDescriptor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageFeatureDescriptor2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ImageFeatureDescriptor(ptr: COpaquePointer) : Inspectable(ptr) {
    val bitmapPixelFormat: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageFeatureDescriptor_6(ptr, out.ptr))
        out.value
    }
    val bitmapAlphaMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageFeatureDescriptor_7(ptr, out.ptr))
        out.value
    }
    val width: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIImageFeatureDescriptor_8(ptr, out.ptr))
        out.value
    }
    val height: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIImageFeatureDescriptor_9(ptr, out.ptr))
        out.value
    }
    val pixelRange: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageFeatureDescriptor2_6(query(this@ImageFeatureDescriptor.ptr, guidOf(0x2b27cca7u, 0xd533u, 0x5862u, 0xbb981611b155b0e1uL)), out.ptr))
        out.value
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelFeatureDescriptor_6(query(this@ImageFeatureDescriptor.ptr, guidOf(0xbc08cf7cu, 0x6ed0u, 0x4004u, 0x97bab9a2eecd2b4fuL)), out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelFeatureDescriptor_7(query(this@ImageFeatureDescriptor.ptr, guidOf(0xbc08cf7cu, 0x6ed0u, 0x4004u, 0x97bab9a2eecd2b4fuL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILearningModelFeatureDescriptor_8(query(this@ImageFeatureDescriptor.ptr, guidOf(0xbc08cf7cu, 0x6ed0u, 0x4004u, 0x97bab9a2eecd2b4fuL)), out.ptr))
        out.value
    }
    val isRequired: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILearningModelFeatureDescriptor_9(query(this@ImageFeatureDescriptor.ptr, guidOf(0xbc08cf7cu, 0x6ed0u, 0x4004u, 0x97bab9a2eecd2b4fuL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x365585a5u, 0x171au, 0x4a2au, 0x985f265159d3895auL)
    }
}

private fun abiIImageFeatureValue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageFeatureValueStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ImageFeatureValue(ptr: COpaquePointer) : Inspectable(ptr) {
    val videoFrame: windows.media.VideoFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIImageFeatureValue_6(ptr, out.ptr))
        out.value?.let { windows.media.VideoFrame(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILearningModelFeatureValue_6(query(this@ImageFeatureValue.ptr, guidOf(0xf51005dbu, 0x4085u, 0x4dfeu, 0x9fed95eb0c0cf75cuL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0414fd9u, 0xc9aau, 0x4405u, 0xb7fb94f87c8a3037uL)
        fun createFromVideoFrame(image: windows.media.VideoFrame?): windows.ai.machinelearning.ImageFeatureValue? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIImageFeatureValueStatics_6(factory("Windows.AI.MachineLearning.ImageFeatureValue", guidOf(0x1bc317fdu, 0x23cbu, 0x4610u, 0xb085c8e1c87ebaa0uL)), image?.ptr, out.ptr))
            out.value?.let { windows.ai.machinelearning.ImageFeatureValue(it) }
        }
    
    }
}

private fun abiILearningModel_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModel_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModel_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModel_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModel_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_String: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)

private fun abiIMapView_2_6_157(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_158(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_159(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_157(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_158(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_159(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)
    }
}

private fun abiILearningModel_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_ILearningModelFeatureDescriptor: CValue<GUID> get() = guidOf(0x53e53120u, 0xa6e1u, 0x527fu, 0xaf8ac812902e175euL)

class IVectorView_ILearningModelFeatureDescriptor(ptr: COpaquePointer) : ComVector<windows.ai.machinelearning.ILearningModelFeatureDescriptor?>(ptr) {
    override operator fun get(index: UInt): windows.ai.machinelearning.ILearningModelFeatureDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6(ptr, index, out.ptr))
        out.value?.let { windows.ai.machinelearning.ILearningModelFeatureDescriptor(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x53e53120u, 0xa6e1u, 0x527fu, 0xaf8ac812902e175euL)
    }
}

private fun abiILearningModel_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModel_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_163(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IAsyncOperation_LearningModel: CValue<GUID> get() = guidOf(0x634ab3cbu, 0x406cu, 0x5edeu, 0x8a89a7f9ca370326uL)

private fun abiILearningModelStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILearningModelStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILearningModelStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILearningModelStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILearningModelStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiILearningModelStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiILearningModelStatics_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiILearningModelStatics_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class LearningModel(ptr: COpaquePointer) : Inspectable(ptr) {
    val author: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModel_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModel_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val domain: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModel_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModel_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val version: Long get() = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiILearningModel_10(ptr, out.ptr))
        out.value
    }
    val metadata: windows.ai.machinelearning.IMapView_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModel_11(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IMapView_String_String(it) }
    }
    val inputFeatures: windows.ai.machinelearning.IVectorView_ILearningModelFeatureDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModel_12(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_ILearningModelFeatureDescriptor(it) }
    }
    val outputFeatures: windows.ai.machinelearning.IVectorView_ILearningModelFeatureDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModel_13(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_ILearningModelFeatureDescriptor(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_163(query(this@LearningModel.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b8e4920u, 0x489fu, 0x4e86u, 0x9128265a327b78fauL)
        suspend fun loadFromStorageFileAsync(modelFile: Inspectable?): windows.ai.machinelearning.LearningModel? {
            val operation = memScoped {
                val q0 = modelFile?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILearningModelStatics_6(factory("Windows.AI.MachineLearning.LearningModel", guidOf(0xe3b977e8u, 0x6952u, 0x4e47u, 0x8ef41f7f07897c6duL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x755da6dfu, 0xed55u, 0x5aaau, 0xb542c665f010f50cuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.ai.machinelearning.LearningModel(it) }
                }
            }
        }
    
        suspend fun loadFromStreamAsync(modelStream: Inspectable?): windows.ai.machinelearning.LearningModel? {
            val operation = memScoped {
                val q0 = modelStream?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILearningModelStatics_7(factory("Windows.AI.MachineLearning.LearningModel", guidOf(0xe3b977e8u, 0x6952u, 0x4e47u, 0x8ef41f7f07897c6duL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x755da6dfu, 0xed55u, 0x5aaau, 0xb542c665f010f50cuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.ai.machinelearning.LearningModel(it) }
                }
            }
        }
    
        fun loadFromFilePath(filePath: String): windows.ai.machinelearning.LearningModel? = memScoped {
            val h0 = hstringOf(filePath)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILearningModelStatics_8(factory("Windows.AI.MachineLearning.LearningModel", guidOf(0xe3b977e8u, 0x6952u, 0x4e47u, 0x8ef41f7f07897c6duL)), h0, out.ptr))
            out.value?.let { windows.ai.machinelearning.LearningModel(it) }
        }
    
        fun loadFromStream(modelStream: Inspectable?): windows.ai.machinelearning.LearningModel? = memScoped {
            val q0 = modelStream?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILearningModelStatics_9(factory("Windows.AI.MachineLearning.LearningModel", guidOf(0xe3b977e8u, 0x6952u, 0x4e47u, 0x8ef41f7f07897c6duL)), q0, out.ptr))
            out.value?.let { windows.ai.machinelearning.LearningModel(it) }
        }
    
        suspend fun loadFromStorageFileAsync(modelFile: Inspectable?, operatorProvider: Inspectable?): windows.ai.machinelearning.LearningModel? {
            val operation = memScoped {
                val q0 = modelFile?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val q1 = operatorProvider?.let { query(it.ptr, guidOf(0x2a222e5du, 0xafb1u, 0x47edu, 0xbfadb5b3a459ec04uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILearningModelStatics_10(factory("Windows.AI.MachineLearning.LearningModel", guidOf(0xe3b977e8u, 0x6952u, 0x4e47u, 0x8ef41f7f07897c6duL)), q0, q1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x755da6dfu, 0xed55u, 0x5aaau, 0xb542c665f010f50cuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.ai.machinelearning.LearningModel(it) }
                }
            }
        }
    
        suspend fun loadFromStreamAsync(modelStream: Inspectable?, operatorProvider: Inspectable?): windows.ai.machinelearning.LearningModel? {
            val operation = memScoped {
                val q0 = modelStream?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
                val q1 = operatorProvider?.let { query(it.ptr, guidOf(0x2a222e5du, 0xafb1u, 0x47edu, 0xbfadb5b3a459ec04uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILearningModelStatics_11(factory("Windows.AI.MachineLearning.LearningModel", guidOf(0xe3b977e8u, 0x6952u, 0x4e47u, 0x8ef41f7f07897c6duL)), q0, q1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x755da6dfu, 0xed55u, 0x5aaau, 0xb542c665f010f50cuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.ai.machinelearning.LearningModel(it) }
                }
            }
        }
    
        fun loadFromFilePath(filePath: String, operatorProvider: Inspectable?): windows.ai.machinelearning.LearningModel? = memScoped {
            val h0 = hstringOf(filePath)
            val q1 = operatorProvider?.let { query(it.ptr, guidOf(0x2a222e5du, 0xafb1u, 0x47edu, 0xbfadb5b3a459ec04uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILearningModelStatics_12(factory("Windows.AI.MachineLearning.LearningModel", guidOf(0xe3b977e8u, 0x6952u, 0x4e47u, 0x8ef41f7f07897c6duL)), h0, q1, out.ptr))
            out.value?.let { windows.ai.machinelearning.LearningModel(it) }
        }
    
        fun loadFromStream(modelStream: Inspectable?, operatorProvider: Inspectable?): windows.ai.machinelearning.LearningModel? = memScoped {
            val q0 = modelStream?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            val q1 = operatorProvider?.let { query(it.ptr, guidOf(0x2a222e5du, 0xafb1u, 0x47edu, 0xbfadb5b3a459ec04uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILearningModelStatics_13(factory("Windows.AI.MachineLearning.LearningModel", guidOf(0xe3b977e8u, 0x6952u, 0x4e47u, 0x8ef41f7f07897c6duL)), q0, q1, out.ptr))
            out.value?.let { windows.ai.machinelearning.LearningModel(it) }
        }
    
    }
}

private fun abiILearningModelBinding_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILearningModelBinding_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiILearningModelBinding_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterator_IKeyValuePair_String_Object: CValue<GUID> get() = guidOf(0x5db5fa32u, 0x707cu, 0x5849u, 0xa06b91c8eb9d10e8uL)

val IID_IKeyValuePair_String_Object: CValue<GUID> get() = guidOf(0x9335560u, 0x6c6bu, 0x5a26u, 0x934897b781132b20uL)

private fun abiIKeyValuePair_2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyValuePair_2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IKeyValuePair_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9335560u, 0x6c6bu, 0x5a26u, 0x934897b781132b20uL)
    }
}

private fun abiIIterator_1_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_IKeyValuePair_String_Object(ptr: COpaquePointer) : ComIterator<windows.ai.machinelearning.IKeyValuePair_String_Object?>(ptr) {
    override val current: windows.ai.machinelearning.IKeyValuePair_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IKeyValuePair_String_Object(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5db5fa32u, 0x707cu, 0x5849u, 0xa06b91c8eb9d10e8uL)
    }
}

private fun abiIIterable_1_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModelBindingFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class LearningModelBinding(ptr: COpaquePointer) : ComIterable<windows.ai.machinelearning.IKeyValuePair_String_Object?>(ptr) {
    constructor(session: windows.ai.machinelearning.LearningModelSession?) : this(newLearningModelBinding0(session))
    fun bind(name: String, value0: Inspectable?): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILearningModelBinding_6(ptr, h0, value0?.ptr))
        Unit
    }
    fun bind(name: String, value0: Inspectable?, props: Inspectable?): Unit = memScoped {
        val h0 = hstringOf(name)
        val q2 = props?.let { query(it.ptr, guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)) }
        checkHresult(abiILearningModelBinding_7(ptr, h0, value0?.ptr, q2))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiILearningModelBinding_8(ptr))
        Unit
    }
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_157(query(this@LearningModelBinding.ptr, guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)), h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_158(query(this@LearningModelBinding.ptr, guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)), out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_159(query(this@LearningModelBinding.ptr, guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)), h0, out.ptr))
        out.value.toInt() != 0
    }
    override fun first(): windows.ai.machinelearning.IIterator_IKeyValuePair_String_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6(query(this@LearningModelBinding.ptr, guidOf(0xfe2f3d47u, 0x5d47u, 0x5499u, 0x8374430c7cda0204uL)), out.ptr))
        out.value?.let { windows.ai.machinelearning.IIterator_IKeyValuePair_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea312f20u, 0x168fu, 0x4f8cu, 0x94fe2e7ac31b4aa8uL)
    }
}

private fun newLearningModelBinding0(session: windows.ai.machinelearning.LearningModelSession?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiILearningModelBindingFactory_6(factory("Windows.AI.MachineLearning.LearningModelBinding", guidOf(0xc95f7a7au, 0xe788u, 0x475eu, 0x891723aa381faf0buL)), session?.ptr, out.ptr))
    out.value!!
}

private fun abiILearningModelDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModelDevice_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModelDeviceStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILearningModelDeviceFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class LearningModelDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(deviceKind: Int) : this(newLearningModelDevice0(deviceKind))
    val adapterId: windows.graphics.DisplayAdapterId get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILearningModelDevice_6(ptr, out))
        windows.graphics.DisplayAdapterId.read(out)
    }
    val direct3D11Device: windows.graphics.directx.direct3d11.IDirect3DDevice? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelDevice_7(ptr, out.ptr))
        out.value?.let { windows.graphics.directx.direct3d11.IDirect3DDevice(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5c2c8feu, 0x3f56u, 0x4a8cu, 0xac5ffdb92d8b8252uL)
        fun createFromDirect3D11Device(device: Inspectable?): windows.ai.machinelearning.LearningModelDevice? = memScoped {
            val q0 = device?.let { query(it.ptr, guidOf(0xa37624abu, 0x8d5fu, 0x4650u, 0x9d3e9eae3d9bc670uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILearningModelDeviceStatics_6(factory("Windows.AI.MachineLearning.LearningModelDevice", guidOf(0x49f32107u, 0xa8bfu, 0x42bbu, 0x92c710b12dc5d21fuL)), q0, out.ptr))
            out.value?.let { windows.ai.machinelearning.LearningModelDevice(it) }
        }
    
    }
}

private fun newLearningModelDevice0(deviceKind: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiILearningModelDeviceFactory_6(factory("Windows.AI.MachineLearning.LearningModelDevice", guidOf(0x9cffd74du, 0xb1e5u, 0x4f20u, 0x80ad0a56690db06buL)), deviceKind, out.ptr))
    out.value!!
}

object LearningModelDeviceKind {
    const val Default: Int = 0
    const val Cpu: Int = 1
    const val DirectX: Int = 2
    const val DirectXHighPerformance: Int = 3
    const val DirectXMinPower: Int = 4
}

private fun abiILearningModelEvaluationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModelEvaluationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModelEvaluationResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_Object: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)

class IMapView_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_157(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_158(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_159(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)
    }
}

private fun abiILearningModelEvaluationResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LearningModelEvaluationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val correlationId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelEvaluationResult_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val errorStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILearningModelEvaluationResult_7(ptr, out.ptr))
        out.value
    }
    val succeeded: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILearningModelEvaluationResult_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val outputs: windows.ai.machinelearning.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelEvaluationResult_9(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IMapView_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb2f9bfcdu, 0x960eu, 0x49c0u, 0x8593eb190ae3eee2uL)
    }
}

object LearningModelFeatureKind {
    const val Tensor: Int = 0
    const val Sequence: Int = 1
    const val Map: Int = 2
    const val Image: Int = 3
}

object LearningModelPixelRange {
    const val ZeroTo255: Int = 0
    const val ZeroToOne: Int = 1
    const val MinusOneToOne: Int = 2
}

private fun abiILearningModelSession_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModelSession_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModelSession_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_LearningModelEvaluationResult: CValue<GUID> get() = guidOf(0x28050590u, 0x1422u, 0x5a18u, 0x8c8b847f2d2cf69auL)

private fun abiILearningModelSession_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IMap_String_Object: CValue<GUID> get() = guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)

private fun abiIMap_2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IMap_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.ai.machinelearning.IMapView_String_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IMapView_String_Object(it) }
    }
    fun insert(key: String, value0: Inspectable?): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10(ptr, h0, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)
    }
}

private fun abiILearningModelSession_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiILearningModelSession_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiILearningModelSession_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiILearningModelSessionFactory2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiILearningModelSessionFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILearningModelSessionFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class LearningModelSession(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(model: windows.ai.machinelearning.LearningModel?, deviceToRunOn: windows.ai.machinelearning.LearningModelDevice?, learningModelSessionOptions: windows.ai.machinelearning.LearningModelSessionOptions?) : this(newLearningModelSession0(model, deviceToRunOn, learningModelSessionOptions))
    constructor(model: windows.ai.machinelearning.LearningModel?) : this(newLearningModelSession0(model))
    constructor(model: windows.ai.machinelearning.LearningModel?, deviceToRunOn: windows.ai.machinelearning.LearningModelDevice?) : this(newLearningModelSession1(model, deviceToRunOn))
    val model: windows.ai.machinelearning.LearningModel? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelSession_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.LearningModel(it) }
    }
    val device: windows.ai.machinelearning.LearningModelDevice? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelSession_7(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.LearningModelDevice(it) }
    }
    val evaluationProperties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelSession_8(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }
    suspend fun evaluateAsync(bindings: windows.ai.machinelearning.LearningModelBinding?, correlationId: String): windows.ai.machinelearning.LearningModelEvaluationResult? {
        val operation = memScoped {
            val h1 = hstringOf(correlationId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILearningModelSession_9(ptr, bindings?.ptr, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb8776114u, 0x9adfu, 0x50e8u, 0xb67f22e0f1372f45uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.ai.machinelearning.LearningModelEvaluationResult(it) }
            }
        }
    }
    suspend fun evaluateFeaturesAsync(features: Inspectable?, correlationId: String): windows.ai.machinelearning.LearningModelEvaluationResult? {
        val operation = memScoped {
            val q0 = features?.let { query(it.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)) }
            val h1 = hstringOf(correlationId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILearningModelSession_10(ptr, q0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb8776114u, 0x9adfu, 0x50e8u, 0xb67f22e0f1372f45uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.ai.machinelearning.LearningModelEvaluationResult(it) }
            }
        }
    }
    fun evaluate(bindings: windows.ai.machinelearning.LearningModelBinding?, correlationId: String): windows.ai.machinelearning.LearningModelEvaluationResult? = memScoped {
        val h1 = hstringOf(correlationId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelSession_11(ptr, bindings?.ptr, h1, out.ptr))
        out.value?.let { windows.ai.machinelearning.LearningModelEvaluationResult(it) }
    }
    fun evaluateFeatures(features: Inspectable?, correlationId: String): windows.ai.machinelearning.LearningModelEvaluationResult? = memScoped {
        val q0 = features?.let { query(it.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)) }
        val h1 = hstringOf(correlationId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelSession_12(ptr, q0, h1, out.ptr))
        out.value?.let { windows.ai.machinelearning.LearningModelEvaluationResult(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_163(query(this@LearningModelSession.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8e58f8f6u, 0xb787u, 0x4c11u, 0x90f07129aeca74a9uL)
    }
}

private fun newLearningModelSession0(model: windows.ai.machinelearning.LearningModel?, deviceToRunOn: windows.ai.machinelearning.LearningModelDevice?, learningModelSessionOptions: windows.ai.machinelearning.LearningModelSessionOptions?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiILearningModelSessionFactory2_6(factory("Windows.AI.MachineLearning.LearningModelSession", guidOf(0x4e5c88bfu, 0xa1fu, 0x5fecu, 0xade02fd91e4ef29buL)), model?.ptr, deviceToRunOn?.ptr, learningModelSessionOptions?.ptr, out.ptr))
    out.value!!
}

private fun newLearningModelSession0(model: windows.ai.machinelearning.LearningModel?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiILearningModelSessionFactory_6(factory("Windows.AI.MachineLearning.LearningModelSession", guidOf(0xf6b881du, 0x1c9bu, 0x47b6u, 0xbfe0f1cf62a67579uL)), model?.ptr, out.ptr))
    out.value!!
}

private fun newLearningModelSession1(model: windows.ai.machinelearning.LearningModel?, deviceToRunOn: windows.ai.machinelearning.LearningModelDevice?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiILearningModelSessionFactory_7(factory("Windows.AI.MachineLearning.LearningModelSession", guidOf(0xf6b881du, 0x1c9bu, 0x47b6u, 0xbfe0f1cf62a67579uL)), model?.ptr, deviceToRunOn?.ptr, out.ptr))
    out.value!!
}

private fun abiILearningModelSessionOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModelSessionOptions_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILearningModelSessionOptions2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModelSessionOptions2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILearningModelSessionOptions3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

class LearningModelSessionOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.AI.MachineLearning.LearningModelSessionOptions"))
    var batchSizeOverride: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiILearningModelSessionOptions_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILearningModelSessionOptions_7(ptr, value))
        }
    var closeModelOnSessionCreation: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILearningModelSessionOptions2_6(query(this@LearningModelSessionOptions.ptr, guidOf(0x6fcd1dc4u, 0x175fu, 0x5bd2u, 0x8de52f2006a25adfuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiILearningModelSessionOptions2_7(query(this@LearningModelSessionOptions.ptr, guidOf(0x6fcd1dc4u, 0x175fu, 0x5bd2u, 0x8de52f2006a25adfuL)), (if (value) 1 else 0).toUByte()))
        }
    fun overrideNamedDimension(name: String, dimension: UInt): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILearningModelSessionOptions3_6(query(this@LearningModelSessionOptions.ptr, guidOf(0x58e15ceeu, 0xd8c2u, 0x56fcu, 0x92e876d751081086uL)), h0, dimension))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8f63fa1u, 0x134du, 0x5133u, 0x8cff3a5c3c263bebuL)
    }
}

private fun abiIMapFeatureDescriptor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapFeatureDescriptor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapFeatureDescriptor(ptr: COpaquePointer) : Inspectable(ptr) {
    val keyKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapFeatureDescriptor_6(ptr, out.ptr))
        out.value
    }
    val valueDescriptor: windows.ai.machinelearning.ILearningModelFeatureDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapFeatureDescriptor_7(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.ILearningModelFeatureDescriptor(it) }
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelFeatureDescriptor_6(query(this@MapFeatureDescriptor.ptr, guidOf(0xbc08cf7cu, 0x6ed0u, 0x4004u, 0x97bab9a2eecd2b4fuL)), out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelFeatureDescriptor_7(query(this@MapFeatureDescriptor.ptr, guidOf(0xbc08cf7cu, 0x6ed0u, 0x4004u, 0x97bab9a2eecd2b4fuL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILearningModelFeatureDescriptor_8(query(this@MapFeatureDescriptor.ptr, guidOf(0xbc08cf7cu, 0x6ed0u, 0x4004u, 0x97bab9a2eecd2b4fuL)), out.ptr))
        out.value
    }
    val isRequired: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILearningModelFeatureDescriptor_9(query(this@MapFeatureDescriptor.ptr, guidOf(0xbc08cf7cu, 0x6ed0u, 0x4004u, 0x97bab9a2eecd2b4fuL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x530424bdu, 0xa257u, 0x436du, 0x9e60c2981f7cc5c4uL)
    }
}

private fun abiISequenceFeatureDescriptor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SequenceFeatureDescriptor(ptr: COpaquePointer) : Inspectable(ptr) {
    val elementDescriptor: windows.ai.machinelearning.ILearningModelFeatureDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISequenceFeatureDescriptor_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.ILearningModelFeatureDescriptor(it) }
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelFeatureDescriptor_6(query(this@SequenceFeatureDescriptor.ptr, guidOf(0xbc08cf7cu, 0x6ed0u, 0x4004u, 0x97bab9a2eecd2b4fuL)), out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelFeatureDescriptor_7(query(this@SequenceFeatureDescriptor.ptr, guidOf(0xbc08cf7cu, 0x6ed0u, 0x4004u, 0x97bab9a2eecd2b4fuL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILearningModelFeatureDescriptor_8(query(this@SequenceFeatureDescriptor.ptr, guidOf(0xbc08cf7cu, 0x6ed0u, 0x4004u, 0x97bab9a2eecd2b4fuL)), out.ptr))
        out.value
    }
    val isRequired: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILearningModelFeatureDescriptor_9(query(this@SequenceFeatureDescriptor.ptr, guidOf(0xbc08cf7cu, 0x6ed0u, 0x4004u, 0x97bab9a2eecd2b4fuL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84f6945au, 0x562bu, 0x4d62u, 0xa851739aced96668uL)
    }
}

val IID_IVectorView_Boolean: CValue<GUID> get() = guidOf(0x243a09cbu, 0x6f40u, 0x56afu, 0xa442fe81431fbef5uL)

class IVectorView_Boolean(ptr: COpaquePointer) : ComVector<Boolean>(ptr) {
    override operator fun get(index: UInt): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVectorView_1_6(ptr, index, out.ptr))
        out.value.toInt() != 0
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x243a09cbu, 0x6f40u, 0x56afu, 0xa442fe81431fbef5uL)
    }
}

private fun abiITensorBoolean_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMemoryBuffer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITensorBooleanStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_Int64: CValue<GUID> get() = guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)

val IID_IIterator_Int64: CValue<GUID> get() = guidOf(0xfb98034cu, 0x86b7u, 0x581fu, 0x8cd95ad0692201a9uL)

class IIterator_Int64(ptr: COpaquePointer) : ComIterator<Long>(ptr) {
    override val current: Long get() = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiIIterator_1_6(ptr, out.ptr))
        out.value
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb98034cu, 0x86b7u, 0x581fu, 0x8cd95ad0692201a9uL)
    }
}

class IIterable_Int64(ptr: COpaquePointer) : ComIterable<Long>(ptr) {
    override fun first(): windows.ai.machinelearning.IIterator_Int64? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IIterator_Int64(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)
    }
}

private fun abiITensorBooleanStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_Boolean: CValue<GUID> get() = guidOf(0x30160817u, 0x1d7du, 0x54e9u, 0x99dbd7636266a476uL)

val IID_IIterator_Boolean: CValue<GUID> get() = guidOf(0x740a0296u, 0xa535u, 0x572au, 0xbf0b17c18ff71fe6uL)

class IIterator_Boolean(ptr: COpaquePointer) : ComIterator<Boolean>(ptr) {
    override val current: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x740a0296u, 0xa535u, 0x572au, 0xbf0b17c18ff71fe6uL)
    }
}

class IIterable_Boolean(ptr: COpaquePointer) : ComIterable<Boolean>(ptr) {
    override fun first(): windows.ai.machinelearning.IIterator_Boolean? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IIterator_Boolean(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30160817u, 0x1d7du, 0x54e9u, 0x99dbd7636266a476uL)
    }
}

private fun abiITensorBooleanStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class TensorBoolean(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getAsVectorView(): windows.ai.machinelearning.IVectorView_Boolean? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensorBoolean_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_Boolean(it) }
    }
    val tensorKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITensor_6(query(this@TensorBoolean.ptr, guidOf(0x5489593u, 0xa305u, 0x4a25u, 0xad09440119b4b7f6uL)), out.ptr))
        out.value
    }
    val shape: windows.ai.machinelearning.IVectorView_Int64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensor_7(query(this@TensorBoolean.ptr, guidOf(0x5489593u, 0xa305u, 0x4a25u, 0xad09440119b4b7f6uL)), out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_Int64(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILearningModelFeatureValue_6(query(this@TensorBoolean.ptr, guidOf(0xf51005dbu, 0x4085u, 0x4dfeu, 0x9fed95eb0c0cf75cuL)), out.ptr))
        out.value
    }
    fun createReference(): windows.foundation.IMemoryBufferReference? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMemoryBuffer_6(query(this@TensorBoolean.ptr, guidOf(0xfbc4dd2au, 0x245bu, 0x11e4u, 0xaf98689423260cf8uL)), out.ptr))
        out.value?.let { windows.foundation.IMemoryBufferReference(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_163(query(this@TensorBoolean.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50f311edu, 0x29e9u, 0x4a5cu, 0xa44d8fc512584eeduL)
        fun create(): windows.ai.machinelearning.TensorBoolean? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorBooleanStatics_6(factory("Windows.AI.MachineLearning.TensorBoolean", guidOf(0x2796862cu, 0x2357u, 0x49a7u, 0xb476d0aa3dfe6866uL)), out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorBoolean(it) }
        }
    
        fun create(shape: Inspectable?): windows.ai.machinelearning.TensorBoolean? = memScoped {
            val q0 = shape?.let { query(it.ptr, guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorBooleanStatics_7(factory("Windows.AI.MachineLearning.TensorBoolean", guidOf(0x2796862cu, 0x2357u, 0x49a7u, 0xb476d0aa3dfe6866uL)), q0, out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorBoolean(it) }
        }
    
        fun createFromIterable(shape: Inspectable?, data: Inspectable?): windows.ai.machinelearning.TensorBoolean? = memScoped {
            val q0 = shape?.let { query(it.ptr, guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)) }
            val q1 = data?.let { query(it.ptr, guidOf(0x30160817u, 0x1d7du, 0x54e9u, 0x99dbd7636266a476uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorBooleanStatics_9(factory("Windows.AI.MachineLearning.TensorBoolean", guidOf(0x2796862cu, 0x2357u, 0x49a7u, 0xb476d0aa3dfe6866uL)), q0, q1, out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorBoolean(it) }
        }
    
    }
}

val IID_IVectorView_Double: CValue<GUID> get() = guidOf(0xaf7586a8u, 0x6b21u, 0x5f61u, 0xbff11b682293ad96uL)

class IVectorView_Double(ptr: COpaquePointer) : ComVector<Double>(ptr) {
    override operator fun get(index: UInt): Double = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIVectorView_1_6(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf7586a8u, 0x6b21u, 0x5f61u, 0xbff11b682293ad96uL)
    }
}

private fun abiITensorDouble_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITensorDoubleStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITensorDoubleStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_Double: CValue<GUID> get() = guidOf(0xc738964eu, 0x9c64u, 0x5bceu, 0xb5ce61e9a282ec4auL)

val IID_IIterator_Double: CValue<GUID> get() = guidOf(0x638a2cf4u, 0xf474u, 0x5318u, 0x9055141cb909ac4buL)

class IIterator_Double(ptr: COpaquePointer) : ComIterator<Double>(ptr) {
    override val current: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIIterator_1_6(ptr, out.ptr))
        out.value
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x638a2cf4u, 0xf474u, 0x5318u, 0x9055141cb909ac4buL)
    }
}

class IIterable_Double(ptr: COpaquePointer) : ComIterable<Double>(ptr) {
    override fun first(): windows.ai.machinelearning.IIterator_Double? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IIterator_Double(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc738964eu, 0x9c64u, 0x5bceu, 0xb5ce61e9a282ec4auL)
    }
}

private fun abiITensorDoubleStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class TensorDouble(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getAsVectorView(): windows.ai.machinelearning.IVectorView_Double? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensorDouble_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_Double(it) }
    }
    val tensorKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITensor_6(query(this@TensorDouble.ptr, guidOf(0x5489593u, 0xa305u, 0x4a25u, 0xad09440119b4b7f6uL)), out.ptr))
        out.value
    }
    val shape: windows.ai.machinelearning.IVectorView_Int64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensor_7(query(this@TensorDouble.ptr, guidOf(0x5489593u, 0xa305u, 0x4a25u, 0xad09440119b4b7f6uL)), out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_Int64(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILearningModelFeatureValue_6(query(this@TensorDouble.ptr, guidOf(0xf51005dbu, 0x4085u, 0x4dfeu, 0x9fed95eb0c0cf75cuL)), out.ptr))
        out.value
    }
    fun createReference(): windows.foundation.IMemoryBufferReference? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMemoryBuffer_6(query(this@TensorDouble.ptr, guidOf(0xfbc4dd2au, 0x245bu, 0x11e4u, 0xaf98689423260cf8uL)), out.ptr))
        out.value?.let { windows.foundation.IMemoryBufferReference(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_163(query(this@TensorDouble.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x91e41252u, 0x7a8fu, 0x4f0eu, 0xa28f9637ffc8a3d0uL)
        fun create(): windows.ai.machinelearning.TensorDouble? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorDoubleStatics_6(factory("Windows.AI.MachineLearning.TensorDouble", guidOf(0xa86693c5u, 0x9538u, 0x44e7u, 0xa3ca5df374a5a70cuL)), out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorDouble(it) }
        }
    
        fun create(shape: Inspectable?): windows.ai.machinelearning.TensorDouble? = memScoped {
            val q0 = shape?.let { query(it.ptr, guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorDoubleStatics_7(factory("Windows.AI.MachineLearning.TensorDouble", guidOf(0xa86693c5u, 0x9538u, 0x44e7u, 0xa3ca5df374a5a70cuL)), q0, out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorDouble(it) }
        }
    
        fun createFromIterable(shape: Inspectable?, data: Inspectable?): windows.ai.machinelearning.TensorDouble? = memScoped {
            val q0 = shape?.let { query(it.ptr, guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)) }
            val q1 = data?.let { query(it.ptr, guidOf(0xc738964eu, 0x9c64u, 0x5bceu, 0xb5ce61e9a282ec4auL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorDoubleStatics_9(factory("Windows.AI.MachineLearning.TensorDouble", guidOf(0xa86693c5u, 0x9538u, 0x44e7u, 0xa3ca5df374a5a70cuL)), q0, q1, out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorDouble(it) }
        }
    
    }
}

private fun abiITensorFeatureDescriptor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITensorFeatureDescriptor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TensorFeatureDescriptor(ptr: COpaquePointer) : Inspectable(ptr) {
    val tensorKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITensorFeatureDescriptor_6(ptr, out.ptr))
        out.value
    }
    val shape: windows.ai.machinelearning.IVectorView_Int64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensorFeatureDescriptor_7(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_Int64(it) }
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelFeatureDescriptor_6(query(this@TensorFeatureDescriptor.ptr, guidOf(0xbc08cf7cu, 0x6ed0u, 0x4004u, 0x97bab9a2eecd2b4fuL)), out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelFeatureDescriptor_7(query(this@TensorFeatureDescriptor.ptr, guidOf(0xbc08cf7cu, 0x6ed0u, 0x4004u, 0x97bab9a2eecd2b4fuL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILearningModelFeatureDescriptor_8(query(this@TensorFeatureDescriptor.ptr, guidOf(0xbc08cf7cu, 0x6ed0u, 0x4004u, 0x97bab9a2eecd2b4fuL)), out.ptr))
        out.value
    }
    val isRequired: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILearningModelFeatureDescriptor_9(query(this@TensorFeatureDescriptor.ptr, guidOf(0xbc08cf7cu, 0x6ed0u, 0x4004u, 0x97bab9a2eecd2b4fuL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x74455c80u, 0x946au, 0x4310u, 0xa19cee0af028fce4uL)
    }
}

val IID_IVectorView_Single: CValue<GUID> get() = guidOf(0x7bca64fdu, 0x150cu, 0x5d50u, 0xb56b9f4f474c5930uL)

class IVectorView_Single(ptr: COpaquePointer) : ComVector<Float>(ptr) {
    override operator fun get(index: UInt): Float = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIVectorView_1_6(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7bca64fdu, 0x150cu, 0x5d50u, 0xb56b9f4f474c5930uL)
    }
}

private fun abiITensorFloat_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITensorFloatStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITensorFloatStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_Single: CValue<GUID> get() = guidOf(0xb01bee51u, 0x63au, 0x5fdau, 0xbd72d76637bb8cb8uL)

val IID_IIterator_Single: CValue<GUID> get() = guidOf(0x42614e61u, 0xb0aau, 0x5e72u, 0x93542771db20b7a8uL)

class IIterator_Single(ptr: COpaquePointer) : ComIterator<Float>(ptr) {
    override val current: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIIterator_1_6(ptr, out.ptr))
        out.value
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42614e61u, 0xb0aau, 0x5e72u, 0x93542771db20b7a8uL)
    }
}

class IIterable_Single(ptr: COpaquePointer) : ComIterable<Float>(ptr) {
    override fun first(): windows.ai.machinelearning.IIterator_Single? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IIterator_Single(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb01bee51u, 0x63au, 0x5fdau, 0xbd72d76637bb8cb8uL)
    }
}

private fun abiITensorFloatStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class TensorFloat(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getAsVectorView(): windows.ai.machinelearning.IVectorView_Single? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensorFloat_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_Single(it) }
    }
    val tensorKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITensor_6(query(this@TensorFloat.ptr, guidOf(0x5489593u, 0xa305u, 0x4a25u, 0xad09440119b4b7f6uL)), out.ptr))
        out.value
    }
    val shape: windows.ai.machinelearning.IVectorView_Int64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensor_7(query(this@TensorFloat.ptr, guidOf(0x5489593u, 0xa305u, 0x4a25u, 0xad09440119b4b7f6uL)), out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_Int64(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILearningModelFeatureValue_6(query(this@TensorFloat.ptr, guidOf(0xf51005dbu, 0x4085u, 0x4dfeu, 0x9fed95eb0c0cf75cuL)), out.ptr))
        out.value
    }
    fun createReference(): windows.foundation.IMemoryBufferReference? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMemoryBuffer_6(query(this@TensorFloat.ptr, guidOf(0xfbc4dd2au, 0x245bu, 0x11e4u, 0xaf98689423260cf8uL)), out.ptr))
        out.value?.let { windows.foundation.IMemoryBufferReference(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_163(query(this@TensorFloat.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2282d82u, 0xaa02u, 0x42c8u, 0xa0c8df1efc9676e1uL)
        fun create(): windows.ai.machinelearning.TensorFloat? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorFloatStatics_6(factory("Windows.AI.MachineLearning.TensorFloat", guidOf(0xdbcd395bu, 0x3ba3u, 0x452fu, 0xb10d3c135e573fa9uL)), out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorFloat(it) }
        }
    
        fun create(shape: Inspectable?): windows.ai.machinelearning.TensorFloat? = memScoped {
            val q0 = shape?.let { query(it.ptr, guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorFloatStatics_7(factory("Windows.AI.MachineLearning.TensorFloat", guidOf(0xdbcd395bu, 0x3ba3u, 0x452fu, 0xb10d3c135e573fa9uL)), q0, out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorFloat(it) }
        }
    
        fun createFromIterable(shape: Inspectable?, data: Inspectable?): windows.ai.machinelearning.TensorFloat? = memScoped {
            val q0 = shape?.let { query(it.ptr, guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)) }
            val q1 = data?.let { query(it.ptr, guidOf(0xb01bee51u, 0x63au, 0x5fdau, 0xbd72d76637bb8cb8uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorFloatStatics_9(factory("Windows.AI.MachineLearning.TensorFloat", guidOf(0xdbcd395bu, 0x3ba3u, 0x452fu, 0xb10d3c135e573fa9uL)), q0, q1, out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorFloat(it) }
        }
    
    }
}

private fun abiITensorFloat16Bit_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITensorFloat16BitStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITensorFloat16BitStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITensorFloat16BitStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class TensorFloat16Bit(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getAsVectorView(): windows.ai.machinelearning.IVectorView_Single? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensorFloat16Bit_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_Single(it) }
    }
    val tensorKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITensor_6(query(this@TensorFloat16Bit.ptr, guidOf(0x5489593u, 0xa305u, 0x4a25u, 0xad09440119b4b7f6uL)), out.ptr))
        out.value
    }
    val shape: windows.ai.machinelearning.IVectorView_Int64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensor_7(query(this@TensorFloat16Bit.ptr, guidOf(0x5489593u, 0xa305u, 0x4a25u, 0xad09440119b4b7f6uL)), out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_Int64(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILearningModelFeatureValue_6(query(this@TensorFloat16Bit.ptr, guidOf(0xf51005dbu, 0x4085u, 0x4dfeu, 0x9fed95eb0c0cf75cuL)), out.ptr))
        out.value
    }
    fun createReference(): windows.foundation.IMemoryBufferReference? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMemoryBuffer_6(query(this@TensorFloat16Bit.ptr, guidOf(0xfbc4dd2au, 0x245bu, 0x11e4u, 0xaf98689423260cf8uL)), out.ptr))
        out.value?.let { windows.foundation.IMemoryBufferReference(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_163(query(this@TensorFloat16Bit.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab994fcu, 0x5b89u, 0x4c3cu, 0xb5e45282a5316c0auL)
        fun create(): windows.ai.machinelearning.TensorFloat16Bit? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorFloat16BitStatics_6(factory("Windows.AI.MachineLearning.TensorFloat16Bit", guidOf(0xa52db6f5u, 0x318au, 0x44d4u, 0x820b0cdc7054a84auL)), out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorFloat16Bit(it) }
        }
    
        fun create(shape: Inspectable?): windows.ai.machinelearning.TensorFloat16Bit? = memScoped {
            val q0 = shape?.let { query(it.ptr, guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorFloat16BitStatics_7(factory("Windows.AI.MachineLearning.TensorFloat16Bit", guidOf(0xa52db6f5u, 0x318au, 0x44d4u, 0x820b0cdc7054a84auL)), q0, out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorFloat16Bit(it) }
        }
    
        fun createFromIterable(shape: Inspectable?, data: Inspectable?): windows.ai.machinelearning.TensorFloat16Bit? = memScoped {
            val q0 = shape?.let { query(it.ptr, guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)) }
            val q1 = data?.let { query(it.ptr, guidOf(0xb01bee51u, 0x63au, 0x5fdau, 0xbd72d76637bb8cb8uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorFloat16BitStatics_9(factory("Windows.AI.MachineLearning.TensorFloat16Bit", guidOf(0xa52db6f5u, 0x318au, 0x44d4u, 0x820b0cdc7054a84auL)), q0, q1, out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorFloat16Bit(it) }
        }
    
    }
}

val IID_IVectorView_Int16: CValue<GUID> get() = guidOf(0xe53056adu, 0x8a0eu, 0x5c41u, 0xa62dc92e3ac2de58uL)

class IVectorView_Int16(ptr: COpaquePointer) : ComVector<Short>(ptr) {
    override operator fun get(index: UInt): Short = memScoped {
        val out = alloc<ShortVar>()
        checkHresult(abiIVectorView_1_6(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe53056adu, 0x8a0eu, 0x5c41u, 0xa62dc92e3ac2de58uL)
    }
}

private fun abiITensorInt16Bit_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITensorInt16BitStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITensorInt16BitStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_Int16: CValue<GUID> get() = guidOf(0x72ff2923u, 0x4b4eu, 0x53bbu, 0x8feb41ec5f2bb734uL)

val IID_IIterator_Int16: CValue<GUID> get() = guidOf(0x5409069fu, 0xe7c1u, 0x5732u, 0xbb69e5736f03f9a9uL)

class IIterator_Int16(ptr: COpaquePointer) : ComIterator<Short>(ptr) {
    override val current: Short get() = memScoped {
        val out = alloc<ShortVar>()
        checkHresult(abiIIterator_1_6(ptr, out.ptr))
        out.value
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5409069fu, 0xe7c1u, 0x5732u, 0xbb69e5736f03f9a9uL)
    }
}

class IIterable_Int16(ptr: COpaquePointer) : ComIterable<Short>(ptr) {
    override fun first(): windows.ai.machinelearning.IIterator_Int16? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IIterator_Int16(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72ff2923u, 0x4b4eu, 0x53bbu, 0x8feb41ec5f2bb734uL)
    }
}

private fun abiITensorInt16BitStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class TensorInt16Bit(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getAsVectorView(): windows.ai.machinelearning.IVectorView_Int16? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensorInt16Bit_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_Int16(it) }
    }
    val tensorKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITensor_6(query(this@TensorInt16Bit.ptr, guidOf(0x5489593u, 0xa305u, 0x4a25u, 0xad09440119b4b7f6uL)), out.ptr))
        out.value
    }
    val shape: windows.ai.machinelearning.IVectorView_Int64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensor_7(query(this@TensorInt16Bit.ptr, guidOf(0x5489593u, 0xa305u, 0x4a25u, 0xad09440119b4b7f6uL)), out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_Int64(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILearningModelFeatureValue_6(query(this@TensorInt16Bit.ptr, guidOf(0xf51005dbu, 0x4085u, 0x4dfeu, 0x9fed95eb0c0cf75cuL)), out.ptr))
        out.value
    }
    fun createReference(): windows.foundation.IMemoryBufferReference? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMemoryBuffer_6(query(this@TensorInt16Bit.ptr, guidOf(0xfbc4dd2au, 0x245bu, 0x11e4u, 0xaf98689423260cf8uL)), out.ptr))
        out.value?.let { windows.foundation.IMemoryBufferReference(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_163(query(this@TensorInt16Bit.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98a32d39u, 0xe6d6u, 0x44afu, 0x8afabaebc44dc020uL)
        fun create(): windows.ai.machinelearning.TensorInt16Bit? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorInt16BitStatics_6(factory("Windows.AI.MachineLearning.TensorInt16Bit", guidOf(0x98646293u, 0x266eu, 0x4b1au, 0x821fe60d70898b91uL)), out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorInt16Bit(it) }
        }
    
        fun create(shape: Inspectable?): windows.ai.machinelearning.TensorInt16Bit? = memScoped {
            val q0 = shape?.let { query(it.ptr, guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorInt16BitStatics_7(factory("Windows.AI.MachineLearning.TensorInt16Bit", guidOf(0x98646293u, 0x266eu, 0x4b1au, 0x821fe60d70898b91uL)), q0, out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorInt16Bit(it) }
        }
    
        fun createFromIterable(shape: Inspectable?, data: Inspectable?): windows.ai.machinelearning.TensorInt16Bit? = memScoped {
            val q0 = shape?.let { query(it.ptr, guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)) }
            val q1 = data?.let { query(it.ptr, guidOf(0x72ff2923u, 0x4b4eu, 0x53bbu, 0x8feb41ec5f2bb734uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorInt16BitStatics_9(factory("Windows.AI.MachineLearning.TensorInt16Bit", guidOf(0x98646293u, 0x266eu, 0x4b1au, 0x821fe60d70898b91uL)), q0, q1, out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorInt16Bit(it) }
        }
    
    }
}

val IID_IVectorView_Int32: CValue<GUID> get() = guidOf(0x8d720cdfu, 0x3934u, 0x5d3fu, 0x9a5540e8063b086auL)

class IVectorView_Int32(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d720cdfu, 0x3934u, 0x5d3fu, 0x9a5540e8063b086auL)
    }
}

private fun abiITensorInt32Bit_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITensorInt32BitStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITensorInt32BitStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_Int32: CValue<GUID> get() = guidOf(0x81a643fbu, 0xf51cu, 0x5565u, 0x83c4f96425777b66uL)

val IID_IIterator_Int32: CValue<GUID> get() = guidOf(0xbfea7f78u, 0x50c2u, 0x5f1du, 0xa6ea9e978d2699ffuL)

class IIterator_Int32(ptr: COpaquePointer) : ComIterator<Int>(ptr) {
    override val current: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIterator_1_6(ptr, out.ptr))
        out.value
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbfea7f78u, 0x50c2u, 0x5f1du, 0xa6ea9e978d2699ffuL)
    }
}

class IIterable_Int32(ptr: COpaquePointer) : ComIterable<Int>(ptr) {
    override fun first(): windows.ai.machinelearning.IIterator_Int32? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IIterator_Int32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81a643fbu, 0xf51cu, 0x5565u, 0x83c4f96425777b66uL)
    }
}

private fun abiITensorInt32BitStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class TensorInt32Bit(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getAsVectorView(): windows.ai.machinelearning.IVectorView_Int32? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensorInt32Bit_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_Int32(it) }
    }
    val tensorKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITensor_6(query(this@TensorInt32Bit.ptr, guidOf(0x5489593u, 0xa305u, 0x4a25u, 0xad09440119b4b7f6uL)), out.ptr))
        out.value
    }
    val shape: windows.ai.machinelearning.IVectorView_Int64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensor_7(query(this@TensorInt32Bit.ptr, guidOf(0x5489593u, 0xa305u, 0x4a25u, 0xad09440119b4b7f6uL)), out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_Int64(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILearningModelFeatureValue_6(query(this@TensorInt32Bit.ptr, guidOf(0xf51005dbu, 0x4085u, 0x4dfeu, 0x9fed95eb0c0cf75cuL)), out.ptr))
        out.value
    }
    fun createReference(): windows.foundation.IMemoryBufferReference? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMemoryBuffer_6(query(this@TensorInt32Bit.ptr, guidOf(0xfbc4dd2au, 0x245bu, 0x11e4u, 0xaf98689423260cf8uL)), out.ptr))
        out.value?.let { windows.foundation.IMemoryBufferReference(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_163(query(this@TensorInt32Bit.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c0c28d3u, 0x207cu, 0x4486u, 0xa7d2884522c5e589uL)
        fun create(): windows.ai.machinelearning.TensorInt32Bit? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorInt32BitStatics_6(factory("Windows.AI.MachineLearning.TensorInt32Bit", guidOf(0x6539864bu, 0x52fau, 0x4e35u, 0x907c834cac417b50uL)), out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorInt32Bit(it) }
        }
    
        fun create(shape: Inspectable?): windows.ai.machinelearning.TensorInt32Bit? = memScoped {
            val q0 = shape?.let { query(it.ptr, guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorInt32BitStatics_7(factory("Windows.AI.MachineLearning.TensorInt32Bit", guidOf(0x6539864bu, 0x52fau, 0x4e35u, 0x907c834cac417b50uL)), q0, out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorInt32Bit(it) }
        }
    
        fun createFromIterable(shape: Inspectable?, data: Inspectable?): windows.ai.machinelearning.TensorInt32Bit? = memScoped {
            val q0 = shape?.let { query(it.ptr, guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)) }
            val q1 = data?.let { query(it.ptr, guidOf(0x81a643fbu, 0xf51cu, 0x5565u, 0x83c4f96425777b66uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorInt32BitStatics_9(factory("Windows.AI.MachineLearning.TensorInt32Bit", guidOf(0x6539864bu, 0x52fau, 0x4e35u, 0x907c834cac417b50uL)), q0, q1, out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorInt32Bit(it) }
        }
    
    }
}

private fun abiITensorInt64Bit_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITensorInt64BitStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITensorInt64BitStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITensorInt64BitStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class TensorInt64Bit(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getAsVectorView(): windows.ai.machinelearning.IVectorView_Int64? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensorInt64Bit_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_Int64(it) }
    }
    val tensorKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITensor_6(query(this@TensorInt64Bit.ptr, guidOf(0x5489593u, 0xa305u, 0x4a25u, 0xad09440119b4b7f6uL)), out.ptr))
        out.value
    }
    val shape: windows.ai.machinelearning.IVectorView_Int64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensor_7(query(this@TensorInt64Bit.ptr, guidOf(0x5489593u, 0xa305u, 0x4a25u, 0xad09440119b4b7f6uL)), out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_Int64(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILearningModelFeatureValue_6(query(this@TensorInt64Bit.ptr, guidOf(0xf51005dbu, 0x4085u, 0x4dfeu, 0x9fed95eb0c0cf75cuL)), out.ptr))
        out.value
    }
    fun createReference(): windows.foundation.IMemoryBufferReference? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMemoryBuffer_6(query(this@TensorInt64Bit.ptr, guidOf(0xfbc4dd2au, 0x245bu, 0x11e4u, 0xaf98689423260cf8uL)), out.ptr))
        out.value?.let { windows.foundation.IMemoryBufferReference(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_163(query(this@TensorInt64Bit.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x499665bau, 0x1fa2u, 0x45adu, 0xaf25a0bd9bda4c87uL)
        fun create(): windows.ai.machinelearning.TensorInt64Bit? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorInt64BitStatics_6(factory("Windows.AI.MachineLearning.TensorInt64Bit", guidOf(0x9648ad9du, 0x1198u, 0x4d74u, 0x9517783ab62b9cc2uL)), out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorInt64Bit(it) }
        }
    
        fun create(shape: Inspectable?): windows.ai.machinelearning.TensorInt64Bit? = memScoped {
            val q0 = shape?.let { query(it.ptr, guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorInt64BitStatics_7(factory("Windows.AI.MachineLearning.TensorInt64Bit", guidOf(0x9648ad9du, 0x1198u, 0x4d74u, 0x9517783ab62b9cc2uL)), q0, out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorInt64Bit(it) }
        }
    
        fun createFromIterable(shape: Inspectable?, data: Inspectable?): windows.ai.machinelearning.TensorInt64Bit? = memScoped {
            val q0 = shape?.let { query(it.ptr, guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)) }
            val q1 = data?.let { query(it.ptr, guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorInt64BitStatics_9(factory("Windows.AI.MachineLearning.TensorInt64Bit", guidOf(0x9648ad9du, 0x1198u, 0x4d74u, 0x9517783ab62b9cc2uL)), q0, q1, out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorInt64Bit(it) }
        }
    
    }
}

val IID_IVectorView_UInt8: CValue<GUID> get() = guidOf(0x6d05fb29u, 0x7885u, 0x544eu, 0x9382a1ad391a3fa4uL)

class IVectorView_UInt8(ptr: COpaquePointer) : ComVector<UByte>(ptr) {
    override operator fun get(index: UInt): UByte = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVectorView_1_6(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d05fb29u, 0x7885u, 0x544eu, 0x9382a1ad391a3fa4uL)
    }
}

private fun abiITensorInt8Bit_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITensorInt8BitStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITensorInt8BitStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_UInt8: CValue<GUID> get() = guidOf(0x88318266u, 0xf3fdu, 0x50fcu, 0x8f08b823a41b60c1uL)

val IID_IIterator_UInt8: CValue<GUID> get() = guidOf(0x40556131u, 0xa2a1u, 0x5fabu, 0xaaee5f35268ca26buL)

class IIterator_UInt8(ptr: COpaquePointer) : ComIterator<UByte>(ptr) {
    override val current: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_6(ptr, out.ptr))
        out.value
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40556131u, 0xa2a1u, 0x5fabu, 0xaaee5f35268ca26buL)
    }
}

class IIterable_UInt8(ptr: COpaquePointer) : ComIterable<UByte>(ptr) {
    override fun first(): windows.ai.machinelearning.IIterator_UInt8? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IIterator_UInt8(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88318266u, 0xf3fdu, 0x50fcu, 0x8f08b823a41b60c1uL)
    }
}

private fun abiITensorInt8BitStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class TensorInt8Bit(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getAsVectorView(): windows.ai.machinelearning.IVectorView_UInt8? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensorInt8Bit_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_UInt8(it) }
    }
    val tensorKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITensor_6(query(this@TensorInt8Bit.ptr, guidOf(0x5489593u, 0xa305u, 0x4a25u, 0xad09440119b4b7f6uL)), out.ptr))
        out.value
    }
    val shape: windows.ai.machinelearning.IVectorView_Int64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensor_7(query(this@TensorInt8Bit.ptr, guidOf(0x5489593u, 0xa305u, 0x4a25u, 0xad09440119b4b7f6uL)), out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_Int64(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILearningModelFeatureValue_6(query(this@TensorInt8Bit.ptr, guidOf(0xf51005dbu, 0x4085u, 0x4dfeu, 0x9fed95eb0c0cf75cuL)), out.ptr))
        out.value
    }
    fun createReference(): windows.foundation.IMemoryBufferReference? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMemoryBuffer_6(query(this@TensorInt8Bit.ptr, guidOf(0xfbc4dd2au, 0x245bu, 0x11e4u, 0xaf98689423260cf8uL)), out.ptr))
        out.value?.let { windows.foundation.IMemoryBufferReference(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_163(query(this@TensorInt8Bit.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcddd97c5u, 0xffd8u, 0x4fefu, 0xaefb30e1a485b2eeuL)
        fun create(): windows.ai.machinelearning.TensorInt8Bit? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorInt8BitStatics_6(factory("Windows.AI.MachineLearning.TensorInt8Bit", guidOf(0xb1a12284u, 0x95cu, 0x4c76u, 0xa661ac4cee1f3e8buL)), out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorInt8Bit(it) }
        }
    
        fun create(shape: Inspectable?): windows.ai.machinelearning.TensorInt8Bit? = memScoped {
            val q0 = shape?.let { query(it.ptr, guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorInt8BitStatics_7(factory("Windows.AI.MachineLearning.TensorInt8Bit", guidOf(0xb1a12284u, 0x95cu, 0x4c76u, 0xa661ac4cee1f3e8buL)), q0, out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorInt8Bit(it) }
        }
    
        fun createFromIterable(shape: Inspectable?, data: Inspectable?): windows.ai.machinelearning.TensorInt8Bit? = memScoped {
            val q0 = shape?.let { query(it.ptr, guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)) }
            val q1 = data?.let { query(it.ptr, guidOf(0x88318266u, 0xf3fdu, 0x50fcu, 0x8f08b823a41b60c1uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorInt8BitStatics_9(factory("Windows.AI.MachineLearning.TensorInt8Bit", guidOf(0xb1a12284u, 0x95cu, 0x4c76u, 0xa661ac4cee1f3e8buL)), q0, q1, out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorInt8Bit(it) }
        }
    
    }
}

object TensorKind {
    const val Undefined: Int = 0
    const val Float: Int = 1
    const val UInt8: Int = 2
    const val Int8: Int = 3
    const val UInt16: Int = 4
    const val Int16: Int = 5
    const val Int32: Int = 6
    const val Int64: Int = 7
    const val String: Int = 8
    const val Boolean: Int = 9
    const val Float16: Int = 10
    const val Double: Int = 11
    const val UInt32: Int = 12
    const val UInt64: Int = 13
    const val Complex64: Int = 14
    const val Complex128: Int = 15
}

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiITensorString_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITensorStringStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITensorStringStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.ai.machinelearning.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiITensorStringStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class TensorString(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getAsVectorView(): windows.ai.machinelearning.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensorString_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_String(it) }
    }
    val tensorKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITensor_6(query(this@TensorString.ptr, guidOf(0x5489593u, 0xa305u, 0x4a25u, 0xad09440119b4b7f6uL)), out.ptr))
        out.value
    }
    val shape: windows.ai.machinelearning.IVectorView_Int64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensor_7(query(this@TensorString.ptr, guidOf(0x5489593u, 0xa305u, 0x4a25u, 0xad09440119b4b7f6uL)), out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_Int64(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILearningModelFeatureValue_6(query(this@TensorString.ptr, guidOf(0xf51005dbu, 0x4085u, 0x4dfeu, 0x9fed95eb0c0cf75cuL)), out.ptr))
        out.value
    }
    fun createReference(): windows.foundation.IMemoryBufferReference? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMemoryBuffer_6(query(this@TensorString.ptr, guidOf(0xfbc4dd2au, 0x245bu, 0x11e4u, 0xaf98689423260cf8uL)), out.ptr))
        out.value?.let { windows.foundation.IMemoryBufferReference(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_163(query(this@TensorString.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x582335c8u, 0xbdb1u, 0x4610u, 0xbc7535e9cbf009b7uL)
        fun create(): windows.ai.machinelearning.TensorString? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorStringStatics_6(factory("Windows.AI.MachineLearning.TensorString", guidOf(0x83623324u, 0xcf26u, 0x4f17u, 0xa2d420ef8d097d53uL)), out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorString(it) }
        }
    
        fun create(shape: Inspectable?): windows.ai.machinelearning.TensorString? = memScoped {
            val q0 = shape?.let { query(it.ptr, guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorStringStatics_7(factory("Windows.AI.MachineLearning.TensorString", guidOf(0x83623324u, 0xcf26u, 0x4f17u, 0xa2d420ef8d097d53uL)), q0, out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorString(it) }
        }
    
        fun createFromIterable(shape: Inspectable?, data: Inspectable?): windows.ai.machinelearning.TensorString? = memScoped {
            val q0 = shape?.let { query(it.ptr, guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)) }
            val q1 = data?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorStringStatics_9(factory("Windows.AI.MachineLearning.TensorString", guidOf(0x83623324u, 0xcf26u, 0x4f17u, 0xa2d420ef8d097d53uL)), q0, q1, out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorString(it) }
        }
    
    }
}

val IID_IVectorView_UInt16: CValue<GUID> get() = guidOf(0x9d0d0d9fu, 0x6a82u, 0x55a3u, 0x98c5228499df38f9uL)

class IVectorView_UInt16(ptr: COpaquePointer) : ComVector<UShort>(ptr) {
    override operator fun get(index: UInt): UShort = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIVectorView_1_6(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9d0d0d9fu, 0x6a82u, 0x55a3u, 0x98c5228499df38f9uL)
    }
}

private fun abiITensorUInt16Bit_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITensorUInt16BitStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITensorUInt16BitStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_UInt16: CValue<GUID> get() = guidOf(0xecfa9a6fu, 0xfa2eu, 0x5345u, 0xb297efb4e8c6be87uL)

val IID_IIterator_UInt16: CValue<GUID> get() = guidOf(0x5738fc25u, 0x402bu, 0x5fc1u, 0xb1e40aa24ef652f1uL)

class IIterator_UInt16(ptr: COpaquePointer) : ComIterator<UShort>(ptr) {
    override val current: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIIterator_1_6(ptr, out.ptr))
        out.value
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5738fc25u, 0x402bu, 0x5fc1u, 0xb1e40aa24ef652f1uL)
    }
}

class IIterable_UInt16(ptr: COpaquePointer) : ComIterable<UShort>(ptr) {
    override fun first(): windows.ai.machinelearning.IIterator_UInt16? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IIterator_UInt16(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xecfa9a6fu, 0xfa2eu, 0x5345u, 0xb297efb4e8c6be87uL)
    }
}

private fun abiITensorUInt16BitStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class TensorUInt16Bit(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getAsVectorView(): windows.ai.machinelearning.IVectorView_UInt16? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensorUInt16Bit_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_UInt16(it) }
    }
    val tensorKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITensor_6(query(this@TensorUInt16Bit.ptr, guidOf(0x5489593u, 0xa305u, 0x4a25u, 0xad09440119b4b7f6uL)), out.ptr))
        out.value
    }
    val shape: windows.ai.machinelearning.IVectorView_Int64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensor_7(query(this@TensorUInt16Bit.ptr, guidOf(0x5489593u, 0xa305u, 0x4a25u, 0xad09440119b4b7f6uL)), out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_Int64(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILearningModelFeatureValue_6(query(this@TensorUInt16Bit.ptr, guidOf(0xf51005dbu, 0x4085u, 0x4dfeu, 0x9fed95eb0c0cf75cuL)), out.ptr))
        out.value
    }
    fun createReference(): windows.foundation.IMemoryBufferReference? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMemoryBuffer_6(query(this@TensorUInt16Bit.ptr, guidOf(0xfbc4dd2au, 0x245bu, 0x11e4u, 0xaf98689423260cf8uL)), out.ptr))
        out.value?.let { windows.foundation.IMemoryBufferReference(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_163(query(this@TensorUInt16Bit.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68140f4bu, 0x23c0u, 0x42f3u, 0x81f6a891c011bc3fuL)
        fun create(): windows.ai.machinelearning.TensorUInt16Bit? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorUInt16BitStatics_6(factory("Windows.AI.MachineLearning.TensorUInt16Bit", guidOf(0x5df745ddu, 0x28au, 0x481au, 0xa27cc7e6435e52dduL)), out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorUInt16Bit(it) }
        }
    
        fun create(shape: Inspectable?): windows.ai.machinelearning.TensorUInt16Bit? = memScoped {
            val q0 = shape?.let { query(it.ptr, guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorUInt16BitStatics_7(factory("Windows.AI.MachineLearning.TensorUInt16Bit", guidOf(0x5df745ddu, 0x28au, 0x481au, 0xa27cc7e6435e52dduL)), q0, out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorUInt16Bit(it) }
        }
    
        fun createFromIterable(shape: Inspectable?, data: Inspectable?): windows.ai.machinelearning.TensorUInt16Bit? = memScoped {
            val q0 = shape?.let { query(it.ptr, guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)) }
            val q1 = data?.let { query(it.ptr, guidOf(0xecfa9a6fu, 0xfa2eu, 0x5345u, 0xb297efb4e8c6be87uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorUInt16BitStatics_9(factory("Windows.AI.MachineLearning.TensorUInt16Bit", guidOf(0x5df745ddu, 0x28au, 0x481au, 0xa27cc7e6435e52dduL)), q0, q1, out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorUInt16Bit(it) }
        }
    
    }
}

val IID_IVectorView_UInt32: CValue<GUID> get() = guidOf(0xe5ce1a07u, 0x8d33u, 0x5007u, 0xba647d2508ccf85cuL)

class IVectorView_UInt32(ptr: COpaquePointer) : ComVector<UInt>(ptr) {
    override operator fun get(index: UInt): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_6(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5ce1a07u, 0x8d33u, 0x5007u, 0xba647d2508ccf85cuL)
    }
}

private fun abiITensorUInt32Bit_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITensorUInt32BitStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITensorUInt32BitStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_UInt32: CValue<GUID> get() = guidOf(0x421d4b91u, 0xb13bu, 0x5f37u, 0xae54b5249bd80539uL)

val IID_IIterator_UInt32: CValue<GUID> get() = guidOf(0xf06a2739u, 0x9443u, 0x5ef0u, 0xb284dc5aff3e7d10uL)

class IIterator_UInt32(ptr: COpaquePointer) : ComIterator<UInt>(ptr) {
    override val current: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIIterator_1_6(ptr, out.ptr))
        out.value
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf06a2739u, 0x9443u, 0x5ef0u, 0xb284dc5aff3e7d10uL)
    }
}

class IIterable_UInt32(ptr: COpaquePointer) : ComIterable<UInt>(ptr) {
    override fun first(): windows.ai.machinelearning.IIterator_UInt32? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IIterator_UInt32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x421d4b91u, 0xb13bu, 0x5f37u, 0xae54b5249bd80539uL)
    }
}

private fun abiITensorUInt32BitStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class TensorUInt32Bit(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getAsVectorView(): windows.ai.machinelearning.IVectorView_UInt32? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensorUInt32Bit_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_UInt32(it) }
    }
    val tensorKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITensor_6(query(this@TensorUInt32Bit.ptr, guidOf(0x5489593u, 0xa305u, 0x4a25u, 0xad09440119b4b7f6uL)), out.ptr))
        out.value
    }
    val shape: windows.ai.machinelearning.IVectorView_Int64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensor_7(query(this@TensorUInt32Bit.ptr, guidOf(0x5489593u, 0xa305u, 0x4a25u, 0xad09440119b4b7f6uL)), out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_Int64(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILearningModelFeatureValue_6(query(this@TensorUInt32Bit.ptr, guidOf(0xf51005dbu, 0x4085u, 0x4dfeu, 0x9fed95eb0c0cf75cuL)), out.ptr))
        out.value
    }
    fun createReference(): windows.foundation.IMemoryBufferReference? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMemoryBuffer_6(query(this@TensorUInt32Bit.ptr, guidOf(0xfbc4dd2au, 0x245bu, 0x11e4u, 0xaf98689423260cf8uL)), out.ptr))
        out.value?.let { windows.foundation.IMemoryBufferReference(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_163(query(this@TensorUInt32Bit.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8c9c2ffu, 0x7511u, 0x45a3u, 0xbfacc38f370d2237uL)
        fun create(): windows.ai.machinelearning.TensorUInt32Bit? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorUInt32BitStatics_6(factory("Windows.AI.MachineLearning.TensorUInt32Bit", guidOf(0x417c3837u, 0xe773u, 0x4378u, 0x8e7f0cc33dbea697uL)), out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorUInt32Bit(it) }
        }
    
        fun create(shape: Inspectable?): windows.ai.machinelearning.TensorUInt32Bit? = memScoped {
            val q0 = shape?.let { query(it.ptr, guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorUInt32BitStatics_7(factory("Windows.AI.MachineLearning.TensorUInt32Bit", guidOf(0x417c3837u, 0xe773u, 0x4378u, 0x8e7f0cc33dbea697uL)), q0, out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorUInt32Bit(it) }
        }
    
        fun createFromIterable(shape: Inspectable?, data: Inspectable?): windows.ai.machinelearning.TensorUInt32Bit? = memScoped {
            val q0 = shape?.let { query(it.ptr, guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)) }
            val q1 = data?.let { query(it.ptr, guidOf(0x421d4b91u, 0xb13bu, 0x5f37u, 0xae54b5249bd80539uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorUInt32BitStatics_9(factory("Windows.AI.MachineLearning.TensorUInt32Bit", guidOf(0x417c3837u, 0xe773u, 0x4378u, 0x8e7f0cc33dbea697uL)), q0, q1, out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorUInt32Bit(it) }
        }
    
    }
}

val IID_IVectorView_UInt64: CValue<GUID> get() = guidOf(0x23d156c7u, 0x7ef9u, 0x5096u, 0xaaba1e6c9ab5ceb4uL)

class IVectorView_UInt64(ptr: COpaquePointer) : ComVector<ULong>(ptr) {
    override operator fun get(index: UInt): ULong = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIVectorView_1_6(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23d156c7u, 0x7ef9u, 0x5096u, 0xaaba1e6c9ab5ceb4uL)
    }
}

private fun abiITensorUInt64Bit_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITensorUInt64BitStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITensorUInt64BitStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_UInt64: CValue<GUID> get() = guidOf(0x4b3a3229u, 0x7995u, 0x5f3cu, 0xb2486c1f7e664f01uL)

val IID_IIterator_UInt64: CValue<GUID> get() = guidOf(0xc473ed96u, 0x76e3u, 0x5ff2u, 0x943547feebfe9539uL)

class IIterator_UInt64(ptr: COpaquePointer) : ComIterator<ULong>(ptr) {
    override val current: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIIterator_1_6(ptr, out.ptr))
        out.value
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc473ed96u, 0x76e3u, 0x5ff2u, 0x943547feebfe9539uL)
    }
}

class IIterable_UInt64(ptr: COpaquePointer) : ComIterable<ULong>(ptr) {
    override fun first(): windows.ai.machinelearning.IIterator_UInt64? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IIterator_UInt64(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b3a3229u, 0x7995u, 0x5f3cu, 0xb2486c1f7e664f01uL)
    }
}

private fun abiITensorUInt64BitStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class TensorUInt64Bit(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getAsVectorView(): windows.ai.machinelearning.IVectorView_UInt64? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensorUInt64Bit_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_UInt64(it) }
    }
    val tensorKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITensor_6(query(this@TensorUInt64Bit.ptr, guidOf(0x5489593u, 0xa305u, 0x4a25u, 0xad09440119b4b7f6uL)), out.ptr))
        out.value
    }
    val shape: windows.ai.machinelearning.IVectorView_Int64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensor_7(query(this@TensorUInt64Bit.ptr, guidOf(0x5489593u, 0xa305u, 0x4a25u, 0xad09440119b4b7f6uL)), out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_Int64(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILearningModelFeatureValue_6(query(this@TensorUInt64Bit.ptr, guidOf(0xf51005dbu, 0x4085u, 0x4dfeu, 0x9fed95eb0c0cf75cuL)), out.ptr))
        out.value
    }
    fun createReference(): windows.foundation.IMemoryBufferReference? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMemoryBuffer_6(query(this@TensorUInt64Bit.ptr, guidOf(0xfbc4dd2au, 0x245bu, 0x11e4u, 0xaf98689423260cf8uL)), out.ptr))
        out.value?.let { windows.foundation.IMemoryBufferReference(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_163(query(this@TensorUInt64Bit.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e70ffadu, 0x4bfu, 0x4825u, 0x839a82baef8c7886uL)
        fun create(): windows.ai.machinelearning.TensorUInt64Bit? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorUInt64BitStatics_6(factory("Windows.AI.MachineLearning.TensorUInt64Bit", guidOf(0x7a7e20ebu, 0x242fu, 0x47cbu, 0xa9c6f602ecfbfee4uL)), out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorUInt64Bit(it) }
        }
    
        fun create(shape: Inspectable?): windows.ai.machinelearning.TensorUInt64Bit? = memScoped {
            val q0 = shape?.let { query(it.ptr, guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorUInt64BitStatics_7(factory("Windows.AI.MachineLearning.TensorUInt64Bit", guidOf(0x7a7e20ebu, 0x242fu, 0x47cbu, 0xa9c6f602ecfbfee4uL)), q0, out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorUInt64Bit(it) }
        }
    
        fun createFromIterable(shape: Inspectable?, data: Inspectable?): windows.ai.machinelearning.TensorUInt64Bit? = memScoped {
            val q0 = shape?.let { query(it.ptr, guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)) }
            val q1 = data?.let { query(it.ptr, guidOf(0x4b3a3229u, 0x7995u, 0x5f3cu, 0xb2486c1f7e664f01uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorUInt64BitStatics_9(factory("Windows.AI.MachineLearning.TensorUInt64Bit", guidOf(0x7a7e20ebu, 0x242fu, 0x47cbu, 0xa9c6f602ecfbfee4uL)), q0, q1, out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorUInt64Bit(it) }
        }
    
    }
}

private fun abiITensorUInt8Bit_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITensorUInt8BitStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITensorUInt8BitStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITensorUInt8BitStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class TensorUInt8Bit(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getAsVectorView(): windows.ai.machinelearning.IVectorView_UInt8? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensorUInt8Bit_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_UInt8(it) }
    }
    val tensorKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITensor_6(query(this@TensorUInt8Bit.ptr, guidOf(0x5489593u, 0xa305u, 0x4a25u, 0xad09440119b4b7f6uL)), out.ptr))
        out.value
    }
    val shape: windows.ai.machinelearning.IVectorView_Int64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensor_7(query(this@TensorUInt8Bit.ptr, guidOf(0x5489593u, 0xa305u, 0x4a25u, 0xad09440119b4b7f6uL)), out.ptr))
        out.value?.let { windows.ai.machinelearning.IVectorView_Int64(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILearningModelFeatureValue_6(query(this@TensorUInt8Bit.ptr, guidOf(0xf51005dbu, 0x4085u, 0x4dfeu, 0x9fed95eb0c0cf75cuL)), out.ptr))
        out.value
    }
    fun createReference(): windows.foundation.IMemoryBufferReference? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMemoryBuffer_6(query(this@TensorUInt8Bit.ptr, guidOf(0xfbc4dd2au, 0x245bu, 0x11e4u, 0xaf98689423260cf8uL)), out.ptr))
        out.value?.let { windows.foundation.IMemoryBufferReference(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_163(query(this@TensorUInt8Bit.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x58e1ae27u, 0x622bu, 0x48e3u, 0xbe22d867aed1daacuL)
        fun create(): windows.ai.machinelearning.TensorUInt8Bit? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorUInt8BitStatics_6(factory("Windows.AI.MachineLearning.TensorUInt8Bit", guidOf(0x5f67583u, 0xbc24u, 0x4220u, 0x8a412dcd8c5ed33cuL)), out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorUInt8Bit(it) }
        }
    
        fun create(shape: Inspectable?): windows.ai.machinelearning.TensorUInt8Bit? = memScoped {
            val q0 = shape?.let { query(it.ptr, guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorUInt8BitStatics_7(factory("Windows.AI.MachineLearning.TensorUInt8Bit", guidOf(0x5f67583u, 0xbc24u, 0x4220u, 0x8a412dcd8c5ed33cuL)), q0, out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorUInt8Bit(it) }
        }
    
        fun createFromIterable(shape: Inspectable?, data: Inspectable?): windows.ai.machinelearning.TensorUInt8Bit? = memScoped {
            val q0 = shape?.let { query(it.ptr, guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)) }
            val q1 = data?.let { query(it.ptr, guidOf(0x88318266u, 0xf3fdu, 0x50fcu, 0x8f08b823a41b60c1uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITensorUInt8BitStatics_9(factory("Windows.AI.MachineLearning.TensorUInt8Bit", guidOf(0x5f67583u, 0xbc24u, 0x4220u, 0x8a412dcd8c5ed33cuL)), q0, q1, out.ptr))
            out.value?.let { windows.ai.machinelearning.TensorUInt8Bit(it) }
        }
    
    }
}

