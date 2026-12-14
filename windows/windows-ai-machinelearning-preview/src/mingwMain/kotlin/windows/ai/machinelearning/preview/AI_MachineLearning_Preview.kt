@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ai.machinelearning.preview

import kotlinx.cinterop.*
import windows.runtime.*

object FeatureElementKindPreview {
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

private fun abiILearningModelVariableDescriptorPreview_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModelVariableDescriptorPreview_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModelVariableDescriptorPreview_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModelVariableDescriptorPreview_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ILearningModelVariableDescriptorPreview(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelVariableDescriptorPreview_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelVariableDescriptorPreview_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val modelFeatureKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILearningModelVariableDescriptorPreview_8(ptr, out.ptr))
        out.value
    }
    val isRequired: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILearningModelVariableDescriptorPreview_9(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb13df682u, 0xfc30u, 0x492bu, 0x8ea0ed1f53c0b038uL)
    }
}

private fun abiIImageVariableDescriptorPreview_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageVariableDescriptorPreview_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageVariableDescriptorPreview_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ImageVariableDescriptorPreview(ptr: COpaquePointer) : Inspectable(ptr) {
    val bitmapPixelFormat: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIImageVariableDescriptorPreview_6(ptr, out.ptr))
        out.value
    }
    val width: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIImageVariableDescriptorPreview_7(ptr, out.ptr))
        out.value
    }
    val height: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIImageVariableDescriptorPreview_8(ptr, out.ptr))
        out.value
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelVariableDescriptorPreview_6(query(this@ImageVariableDescriptorPreview.ptr, guidOf(0xb13df682u, 0xfc30u, 0x492bu, 0x8ea0ed1f53c0b038uL)), out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelVariableDescriptorPreview_7(query(this@ImageVariableDescriptorPreview.ptr, guidOf(0xb13df682u, 0xfc30u, 0x492bu, 0x8ea0ed1f53c0b038uL)), out.ptr))
        takeHstring(out.value)
    }
    val modelFeatureKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILearningModelVariableDescriptorPreview_8(query(this@ImageVariableDescriptorPreview.ptr, guidOf(0xb13df682u, 0xfc30u, 0x492bu, 0x8ea0ed1f53c0b038uL)), out.ptr))
        out.value
    }
    val isRequired: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILearningModelVariableDescriptorPreview_9(query(this@ImageVariableDescriptorPreview.ptr, guidOf(0xb13df682u, 0xfc30u, 0x492bu, 0x8ea0ed1f53c0b038uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ae1fa72u, 0x29eu, 0x4dc5u, 0xa2f85fb763154150uL)
    }
}

private fun abiIInferencingOptionsPreview_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInferencingOptionsPreview_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInferencingOptionsPreview_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInferencingOptionsPreview_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInferencingOptionsPreview_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInferencingOptionsPreview_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInferencingOptionsPreview_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInferencingOptionsPreview_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInferencingOptionsPreview_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInferencingOptionsPreview_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class InferencingOptionsPreview(ptr: COpaquePointer) : Inspectable(ptr) {
    var preferredDeviceKind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInferencingOptionsPreview_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInferencingOptionsPreview_7(ptr, value))
        }
    var isTracingEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInferencingOptionsPreview_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIInferencingOptionsPreview_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var maxBatchSize: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInferencingOptionsPreview_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInferencingOptionsPreview_11(ptr, value))
        }
    var minimizeMemoryAllocation: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInferencingOptionsPreview_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIInferencingOptionsPreview_13(ptr, (if (value) 1 else 0).toUByte()))
        }
    var reclaimMemoryAfterEvaluation: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInferencingOptionsPreview_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIInferencingOptionsPreview_15(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x47bc8205u, 0x4d36u, 0x47a9u, 0x8f68ffcb339dd0fcuL)
    }
}

private fun abiILearningModelBindingPreview_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILearningModelBindingPreview_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiILearningModelBindingPreview_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMapView_2_6_290(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_291(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_292(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterator_IKeyValuePair_String_Object: CValue<GUID> get() = guidOf(0x5db5fa32u, 0x707cu, 0x5849u, 0xa06b91c8eb9d10e8uL)

val IID_IKeyValuePair_String_Object: CValue<GUID> get() = guidOf(0x9335560u, 0x6c6bu, 0x5a26u, 0x934897b781132b20uL)

private fun abiIKeyValuePair_2_6_293(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyValuePair_2_7_294(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IKeyValuePair_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6_293(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_294(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9335560u, 0x6c6bu, 0x5a26u, 0x934897b781132b20uL)
    }
}

private fun abiIIterator_1_6_295(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_296(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_297(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_IKeyValuePair_String_Object(ptr: COpaquePointer) : ComIterator<windows.ai.machinelearning.preview.IKeyValuePair_String_Object?>(ptr) {
    override val current: windows.ai.machinelearning.preview.IKeyValuePair_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_295(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.preview.IKeyValuePair_String_Object(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_296(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_297(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5db5fa32u, 0x707cu, 0x5849u, 0xa06b91c8eb9d10e8uL)
    }
}

private fun abiIIterable_1_6_298(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModelBindingPreviewFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class LearningModelBindingPreview(ptr: COpaquePointer) : ComIterable<windows.ai.machinelearning.preview.IKeyValuePair_String_Object?>(ptr) {
    constructor(model: windows.ai.machinelearning.preview.LearningModelPreview?) : this(newLearningModelBindingPreview0(model))
    fun bind(name: String, value0: Inspectable?): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILearningModelBindingPreview_6(ptr, h0, value0?.ptr))
        Unit
    }
    fun bind(name: String, value0: Inspectable?, metadata: Inspectable?): Unit = memScoped {
        val h0 = hstringOf(name)
        val q2 = metadata?.let { query(it.ptr, guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)) }
        checkHresult(abiILearningModelBindingPreview_7(ptr, h0, value0?.ptr, q2))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiILearningModelBindingPreview_8(ptr))
        Unit
    }
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_290(query(this@LearningModelBindingPreview.ptr, guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)), h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_291(query(this@LearningModelBindingPreview.ptr, guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)), out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_292(query(this@LearningModelBindingPreview.ptr, guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)), h0, out.ptr))
        out.value.toInt() != 0
    }
    override fun first(): windows.ai.machinelearning.preview.IIterator_IKeyValuePair_String_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_298(query(this@LearningModelBindingPreview.ptr, guidOf(0xfe2f3d47u, 0x5d47u, 0x5499u, 0x8374430c7cda0204uL)), out.ptr))
        out.value?.let { windows.ai.machinelearning.preview.IIterator_IKeyValuePair_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x93c901e8u, 0x6c78u, 0x4b4fu, 0xaec1a6bb9e691624uL)
    }
}

private fun newLearningModelBindingPreview0(model: windows.ai.machinelearning.preview.LearningModelPreview?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiILearningModelBindingPreviewFactory_6(factory("Windows.AI.MachineLearning.Preview.LearningModelBindingPreview", guidOf(0x48b8219fu, 0x1e51u, 0x4d77u, 0xae503ec164ad3480uL)), model?.ptr, out.ptr))
    out.value!!
}

private fun abiILearningModelDescriptionPreview_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModelDescriptionPreview_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModelDescriptionPreview_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModelDescriptionPreview_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModelDescriptionPreview_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_String: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)

class IMapView_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_290(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_291(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_292(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)
    }
}

private fun abiILearningModelDescriptionPreview_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_ILearningModelVariableDescriptorPreview: CValue<GUID> get() = guidOf(0xdf23db35u, 0xf789u, 0x51a1u, 0x856d87cd7cd042f1uL)

val IID_IIterator_ILearningModelVariableDescriptorPreview: CValue<GUID> get() = guidOf(0xe9696f7bu, 0x99cfu, 0x57eau, 0x99ca63e1ff9f4919uL)

class IIterator_ILearningModelVariableDescriptorPreview(ptr: COpaquePointer) : ComIterator<windows.ai.machinelearning.preview.ILearningModelVariableDescriptorPreview?>(ptr) {
    override val current: windows.ai.machinelearning.preview.ILearningModelVariableDescriptorPreview? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_295(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.preview.ILearningModelVariableDescriptorPreview(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_296(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_297(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe9696f7bu, 0x99cfu, 0x57eau, 0x99ca63e1ff9f4919uL)
    }
}

class IIterable_ILearningModelVariableDescriptorPreview(ptr: COpaquePointer) : ComIterable<windows.ai.machinelearning.preview.ILearningModelVariableDescriptorPreview?>(ptr) {
    override fun first(): windows.ai.machinelearning.preview.IIterator_ILearningModelVariableDescriptorPreview? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_298(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.preview.IIterator_ILearningModelVariableDescriptorPreview(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf23db35u, 0xf789u, 0x51a1u, 0x856d87cd7cd042f1uL)
    }
}

private fun abiILearningModelDescriptionPreview_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModelDescriptionPreview_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LearningModelDescriptionPreview(ptr: COpaquePointer) : Inspectable(ptr) {
    val author: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelDescriptionPreview_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelDescriptionPreview_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val domain: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelDescriptionPreview_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelDescriptionPreview_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val version: Long get() = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiILearningModelDescriptionPreview_10(ptr, out.ptr))
        out.value
    }
    val metadata: windows.ai.machinelearning.preview.IMapView_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelDescriptionPreview_11(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.preview.IMapView_String_String(it) }
    }
    val inputFeatures: windows.ai.machinelearning.preview.IIterable_ILearningModelVariableDescriptorPreview? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelDescriptionPreview_12(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.preview.IIterable_ILearningModelVariableDescriptorPreview(it) }
    }
    val outputFeatures: windows.ai.machinelearning.preview.IIterable_ILearningModelVariableDescriptorPreview? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelDescriptionPreview_13(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.preview.IIterable_ILearningModelVariableDescriptorPreview(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf52c09c6u, 0x8611u, 0x40adu, 0x8e59de3fd7030a40uL)
    }
}

object LearningModelDeviceKindPreview {
    const val LearningDeviceAny: Int = 0
    const val LearningDeviceCpu: Int = 1
    const val LearningDeviceGpu: Int = 2
    const val LearningDeviceNpu: Int = 3
    const val LearningDeviceDsp: Int = 4
    const val LearningDeviceFpga: Int = 5
}

private fun abiILearningModelEvaluationResultPreview_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_Object: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)

class IMapView_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_290(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_291(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_292(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)
    }
}

private fun abiILearningModelEvaluationResultPreview_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LearningModelEvaluationResultPreview(ptr: COpaquePointer) : Inspectable(ptr) {
    val correlationId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelEvaluationResultPreview_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val outputs: windows.ai.machinelearning.preview.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelEvaluationResultPreview_7(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.preview.IMapView_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf25ea9fu, 0x9863u, 0x4088u, 0x849887a1f4686f92uL)
    }
}

object LearningModelFeatureKindPreview {
    const val Undefined: Int = 0
    const val Tensor: Int = 1
    const val Sequence: Int = 2
    const val Map: Int = 3
    const val Image: Int = 4
}

val IID_IAsyncOperation_LearningModelEvaluationResultPreview: CValue<GUID> get() = guidOf(0xc643f2b8u, 0xea38u, 0x5230u, 0x93481094c06d917duL)

private fun abiILearningModelPreview_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IMap_String_Object: CValue<GUID> get() = guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)

private fun abiIMap_2_6_311(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_312(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_313(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_9_314(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_315(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_316(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_317(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IMap_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_311(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_312(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_313(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.ai.machinelearning.preview.IMapView_String_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_314(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.preview.IMapView_String_Object(it) }
    }
    fun insert(key: String, value0: Inspectable?): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_315(ptr, h0, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_316(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_317(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)
    }
}

private fun abiILearningModelPreview_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiILearningModelPreview_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModelPreview_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILearningModelPreview_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_LearningModelPreview: CValue<GUID> get() = guidOf(0x86cdc6bdu, 0x809du, 0x5a2bu, 0x898b5c2a92be7744uL)

private fun abiILearningModelPreviewStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILearningModelPreviewStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class LearningModelPreview(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun evaluateAsync(binding: windows.ai.machinelearning.preview.LearningModelBindingPreview?, correlationId: String): windows.ai.machinelearning.preview.LearningModelEvaluationResultPreview? {
        val operation = memScoped {
            val h1 = hstringOf(correlationId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILearningModelPreview_6(ptr, binding?.ptr, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf21682d4u, 0x4fcbu, 0x5ad7u, 0x9b4e1fe9c5942bfbuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.ai.machinelearning.preview.LearningModelEvaluationResultPreview(it) }
            }
        }
    }
    suspend fun evaluateFeaturesAsync(features: Inspectable?, correlationId: String): windows.ai.machinelearning.preview.LearningModelEvaluationResultPreview? {
        val operation = memScoped {
            val q0 = features?.let { query(it.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)) }
            val h1 = hstringOf(correlationId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILearningModelPreview_7(ptr, q0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf21682d4u, 0x4fcbu, 0x5ad7u, 0x9b4e1fe9c5942bfbuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.ai.machinelearning.preview.LearningModelEvaluationResultPreview(it) }
            }
        }
    }
    val description: windows.ai.machinelearning.preview.LearningModelDescriptionPreview? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelPreview_8(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.preview.LearningModelDescriptionPreview(it) }
    }
    var inferencingOptions: windows.ai.machinelearning.preview.InferencingOptionsPreview?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelPreview_9(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.preview.InferencingOptionsPreview(it) }
    }
        set(value) = memScoped {
            checkHresult(abiILearningModelPreview_10(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49c266au, 0x93b4u, 0x478cu, 0xaeb870157bf0ff94uL)
        suspend fun loadModelFromStorageFileAsync(modelFile: Inspectable?): windows.ai.machinelearning.preview.LearningModelPreview? {
            val operation = memScoped {
                val q0 = modelFile?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILearningModelPreviewStatics_6(factory("Windows.AI.MachineLearning.Preview.LearningModelPreview", guidOf(0x164bbb60u, 0x8465u, 0x4786u, 0x8b932c16a89289d7uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa76c9ad9u, 0x6f09u, 0x5d01u, 0x8c1f516623cbfa85uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.ai.machinelearning.preview.LearningModelPreview(it) }
                }
            }
        }
    
        suspend fun loadModelFromStreamAsync(modelStream: Inspectable?): windows.ai.machinelearning.preview.LearningModelPreview? {
            val operation = memScoped {
                val q0 = modelStream?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILearningModelPreviewStatics_7(factory("Windows.AI.MachineLearning.Preview.LearningModelPreview", guidOf(0x164bbb60u, 0x8465u, 0x4786u, 0x8b932c16a89289d7uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa76c9ad9u, 0x6f09u, 0x5d01u, 0x8c1f516623cbfa85uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.ai.machinelearning.preview.LearningModelPreview(it) }
                }
            }
        }
    
    }
}

class LearningModelVariableDescriptorPreview(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelVariableDescriptorPreview_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelVariableDescriptorPreview_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val modelFeatureKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILearningModelVariableDescriptorPreview_8(ptr, out.ptr))
        out.value
    }
    val isRequired: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILearningModelVariableDescriptorPreview_9(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb13df682u, 0xfc30u, 0x492bu, 0x8ea0ed1f53c0b038uL)
    }
}

private fun abiIMapVariableDescriptorPreview_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_295(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_296(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_297(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.ai.machinelearning.preview.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_298(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.preview.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiIMapVariableDescriptorPreview_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_Int64: CValue<GUID> get() = guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)

val IID_IIterator_Int64: CValue<GUID> get() = guidOf(0xfb98034cu, 0x86b7u, 0x581fu, 0x8cd95ad0692201a9uL)

class IIterator_Int64(ptr: COpaquePointer) : ComIterator<Long>(ptr) {
    override val current: Long get() = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiIIterator_1_6_295(ptr, out.ptr))
        out.value
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_296(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_297(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb98034cu, 0x86b7u, 0x581fu, 0x8cd95ad0692201a9uL)
    }
}

class IIterable_Int64(ptr: COpaquePointer) : ComIterable<Long>(ptr) {
    override fun first(): windows.ai.machinelearning.preview.IIterator_Int64? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_298(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.preview.IIterator_Int64(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7784427eu, 0xf9ccu, 0x518du, 0x964be50d5ce727f1uL)
    }
}

private fun abiIMapVariableDescriptorPreview_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapVariableDescriptorPreview_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapVariableDescriptorPreview(ptr: COpaquePointer) : Inspectable(ptr) {
    val keyKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapVariableDescriptorPreview_6(ptr, out.ptr))
        out.value
    }
    val validStringKeys: windows.ai.machinelearning.preview.IIterable_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapVariableDescriptorPreview_7(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.preview.IIterable_String(it) }
    }
    val validIntegerKeys: windows.ai.machinelearning.preview.IIterable_Int64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapVariableDescriptorPreview_8(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.preview.IIterable_Int64(it) }
    }
    val fields: windows.ai.machinelearning.preview.ILearningModelVariableDescriptorPreview? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapVariableDescriptorPreview_9(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.preview.ILearningModelVariableDescriptorPreview(it) }
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelVariableDescriptorPreview_6(query(this@MapVariableDescriptorPreview.ptr, guidOf(0xb13df682u, 0xfc30u, 0x492bu, 0x8ea0ed1f53c0b038uL)), out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelVariableDescriptorPreview_7(query(this@MapVariableDescriptorPreview.ptr, guidOf(0xb13df682u, 0xfc30u, 0x492bu, 0x8ea0ed1f53c0b038uL)), out.ptr))
        takeHstring(out.value)
    }
    val modelFeatureKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILearningModelVariableDescriptorPreview_8(query(this@MapVariableDescriptorPreview.ptr, guidOf(0xb13df682u, 0xfc30u, 0x492bu, 0x8ea0ed1f53c0b038uL)), out.ptr))
        out.value
    }
    val isRequired: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILearningModelVariableDescriptorPreview_9(query(this@MapVariableDescriptorPreview.ptr, guidOf(0xb13df682u, 0xfc30u, 0x492bu, 0x8ea0ed1f53c0b038uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3cb38370u, 0xc02bu, 0x4236u, 0xb3e86bdca49c3129uL)
    }
}

private fun abiISequenceVariableDescriptorPreview_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SequenceVariableDescriptorPreview(ptr: COpaquePointer) : Inspectable(ptr) {
    val elementType: windows.ai.machinelearning.preview.ILearningModelVariableDescriptorPreview? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISequenceVariableDescriptorPreview_6(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.preview.ILearningModelVariableDescriptorPreview(it) }
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelVariableDescriptorPreview_6(query(this@SequenceVariableDescriptorPreview.ptr, guidOf(0xb13df682u, 0xfc30u, 0x492bu, 0x8ea0ed1f53c0b038uL)), out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelVariableDescriptorPreview_7(query(this@SequenceVariableDescriptorPreview.ptr, guidOf(0xb13df682u, 0xfc30u, 0x492bu, 0x8ea0ed1f53c0b038uL)), out.ptr))
        takeHstring(out.value)
    }
    val modelFeatureKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILearningModelVariableDescriptorPreview_8(query(this@SequenceVariableDescriptorPreview.ptr, guidOf(0xb13df682u, 0xfc30u, 0x492bu, 0x8ea0ed1f53c0b038uL)), out.ptr))
        out.value
    }
    val isRequired: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILearningModelVariableDescriptorPreview_9(query(this@SequenceVariableDescriptorPreview.ptr, guidOf(0xb13df682u, 0xfc30u, 0x492bu, 0x8ea0ed1f53c0b038uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9cd8f292u, 0x98b2u, 0x4530u, 0xa1b62ded5fecbc26uL)
    }
}

private fun abiITensorVariableDescriptorPreview_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITensorVariableDescriptorPreview_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TensorVariableDescriptorPreview(ptr: COpaquePointer) : Inspectable(ptr) {
    val dataType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITensorVariableDescriptorPreview_6(ptr, out.ptr))
        out.value
    }
    val shape: windows.ai.machinelearning.preview.IIterable_Int64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITensorVariableDescriptorPreview_7(ptr, out.ptr))
        out.value?.let { windows.ai.machinelearning.preview.IIterable_Int64(it) }
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelVariableDescriptorPreview_6(query(this@TensorVariableDescriptorPreview.ptr, guidOf(0xb13df682u, 0xfc30u, 0x492bu, 0x8ea0ed1f53c0b038uL)), out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILearningModelVariableDescriptorPreview_7(query(this@TensorVariableDescriptorPreview.ptr, guidOf(0xb13df682u, 0xfc30u, 0x492bu, 0x8ea0ed1f53c0b038uL)), out.ptr))
        takeHstring(out.value)
    }
    val modelFeatureKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILearningModelVariableDescriptorPreview_8(query(this@TensorVariableDescriptorPreview.ptr, guidOf(0xb13df682u, 0xfc30u, 0x492bu, 0x8ea0ed1f53c0b038uL)), out.ptr))
        out.value
    }
    val isRequired: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILearningModelVariableDescriptorPreview_9(query(this@TensorVariableDescriptorPreview.ptr, guidOf(0xb13df682u, 0xfc30u, 0x492bu, 0x8ea0ed1f53c0b038uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa80f501au, 0x9aacu, 0x4233u, 0x9784aceaf92510b5uL)
    }
}

