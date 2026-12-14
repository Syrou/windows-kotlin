@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.composition.scenes

import kotlinx.cinterop.*
import windows.runtime.*

object SceneAlphaMode {
    const val Opaque: Int = 0
    const val AlphaTest: Int = 1
    const val Blend: Int = 2
}

object SceneAttributeSemantic {
    const val Index: Int = 0
    const val Vertex: Int = 1
    const val Normal: Int = 2
    const val TexCoord0: Int = 3
    const val TexCoord1: Int = 4
    const val Color: Int = 5
    const val Tangent: Int = 6
}

private fun abiISceneBoundingBox_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneBoundingBox_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneBoundingBox_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneBoundingBox_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneBoundingBox_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SceneBoundingBox(ptr: COpaquePointer) : Inspectable(ptr) {
    val center: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISceneBoundingBox_6(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
    val extents: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISceneBoundingBox_7(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
    val max: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISceneBoundingBox_8(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
    val min: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISceneBoundingBox_9(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
    val size: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISceneBoundingBox_10(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d8ffc70u, 0xc618u, 0x4083u, 0x82519962593114aauL)
    }
}

private fun abiISceneComponent_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SceneComponent(ptr: COpaquePointer) : Inspectable(ptr) {
    val componentType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISceneComponent_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae20fc96u, 0x226cu, 0x44bdu, 0x95cbdd5ed9ebe9a5uL)
    }
}

private fun abiIVector_1_6_21528(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_21529(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_SceneComponent: CValue<GUID> get() = guidOf(0x17cceac1u, 0xfe0au, 0x535du, 0x91d3a53431e03ed2uL)

private fun abiIVectorView_1_6_21530(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_21531(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_SceneComponent(ptr: COpaquePointer) : ComVector<windows.ui.composition.scenes.SceneComponent?>(ptr) {
    override operator fun get(index: UInt): windows.ui.composition.scenes.SceneComponent? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_21530(ptr, index, out.ptr))
        out.value?.let { windows.ui.composition.scenes.SceneComponent(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_21531(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17cceac1u, 0xfe0au, 0x535du, 0x91d3a53431e03ed2uL)
    }
}

private fun abiIVector_1_8_21532(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_21533(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_21534(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_21535(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_21536(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_21537(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_21538(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterator_SceneComponent: CValue<GUID> get() = guidOf(0xc819527fu, 0x80b2u, 0x5b44u, 0xa3a2368c1d359f8fuL)

private fun abiIIterator_1_6_21539(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_21540(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_21541(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_SceneComponent(ptr: COpaquePointer) : ComIterator<windows.ui.composition.scenes.SceneComponent?>(ptr) {
    override val current: windows.ui.composition.scenes.SceneComponent? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_21539(ptr, out.ptr))
        out.value?.let { windows.ui.composition.scenes.SceneComponent(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_21540(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_21541(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc819527fu, 0x80b2u, 0x5b44u, 0xa3a2368c1d359f8fuL)
    }
}

private fun abiIIterable_1_6_21542(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SceneComponentCollection(ptr: COpaquePointer) : ComVector<windows.ui.composition.scenes.SceneComponent?>(ptr) {
    override operator fun get(index: UInt): windows.ui.composition.scenes.SceneComponent? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_21528(ptr, index, out.ptr))
        out.value?.let { windows.ui.composition.scenes.SceneComponent(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_21529(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.composition.scenes.IVectorView_SceneComponent? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_21532(ptr, out.ptr))
        out.value?.let { windows.ui.composition.scenes.IVectorView_SceneComponent(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.composition.scenes.SceneComponent?): Unit = memScoped {
        checkHresult(abiIVector_1_10_21533(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.composition.scenes.SceneComponent?): Unit = memScoped {
        checkHresult(abiIVector_1_11_21534(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_21535(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.composition.scenes.SceneComponent?): Unit = memScoped {
        checkHresult(abiIVector_1_13_21536(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_21537(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_21538(ptr))
        Unit
    }
    fun first(): windows.ui.composition.scenes.IIterator_SceneComponent? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_21542(query(this@SceneComponentCollection.ptr, guidOf(0x9c5148dbu, 0x5a5u, 0x505au, 0xbb14a0e5dfbb2cd4uL)), out.ptr))
        out.value?.let { windows.ui.composition.scenes.IIterator_SceneComponent(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdaad0f31u, 0xc450u, 0x5060u, 0x9732f02c885e9b3fuL)
    }
}

object SceneComponentType {
    const val MeshRendererComponent: Int = 0
}

class SceneMaterial(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ca74b7cu, 0x30dfu, 0x4e07u, 0x949037875af1a123uL)
    }
}

class SceneMaterialInput(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x422a1642u, 0x1ef1u, 0x485cu, 0x97e9ae6f95ad812fuL)
    }
}

private fun abiISceneMesh_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneMesh_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneMesh_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISceneMesh_9(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiISceneMeshStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SceneMesh(ptr: COpaquePointer) : Inspectable(ptr) {
    val bounds: windows.ui.composition.scenes.SceneBoundingBox? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISceneMesh_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.scenes.SceneBoundingBox(it) }
    }
    var primitiveTopology: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISceneMesh_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISceneMesh_8(ptr, value))
        }
    fun fillMeshAttribute(semantic: Int, format: Int, memory0: windows.foundation.MemoryBuffer?): Unit = memScoped {
        checkHresult(abiISceneMesh_9(ptr, semantic, format, memory0?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee9a1530u, 0x1155u, 0x4c0cu, 0x92bd40020cf78347uL)
        fun create(compositor: windows.ui.composition.Compositor?): windows.ui.composition.scenes.SceneMesh? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISceneMeshStatics_6(factory("Windows.UI.Composition.Scenes.SceneMesh", guidOf(0x8412316cu, 0x7b57u, 0x473fu, 0x966b81dc277b1751uL)), compositor?.ptr, out.ptr))
            out.value?.let { windows.ui.composition.scenes.SceneMesh(it) }
        }
    
    }
}

private fun abiIMap_2_6_21548(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_21549(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_21550(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_SceneAttributeSemantic: CValue<GUID> get() = guidOf(0x10693bb4u, 0xd94cu, 0x5b35u, 0x8aeaf43df6603800uL)

private fun abiIMapView_2_6_21551(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_21552(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_21553(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_SceneAttributeSemantic(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Int = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<IntVar>()
        checkHresult(abiIMapView_2_6_21551(ptr, h0, out.ptr))
        out.value
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_21552(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_21553(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10693bb4u, 0xd94cu, 0x5b35u, 0x8aeaf43df6603800uL)
    }
}

private fun abiIMap_2_9_21554(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_21555(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIMap_2_11_21556(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_21557(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterator_IKeyValuePair_String_SceneAttributeSemantic: CValue<GUID> get() = guidOf(0x6e8c9202u, 0x4878u, 0x50aeu, 0x878e48a303caf1f8uL)

val IID_IKeyValuePair_String_SceneAttributeSemantic: CValue<GUID> get() = guidOf(0x55ef41a2u, 0x86b4u, 0x5d95u, 0x9d2c747f340779a9uL)

private fun abiIKeyValuePair_2_6_21558(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyValuePair_2_7_21559(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IKeyValuePair_String_SceneAttributeSemantic(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6_21558(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIKeyValuePair_2_7_21559(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55ef41a2u, 0x86b4u, 0x5d95u, 0x9d2c747f340779a9uL)
    }
}

class IIterator_IKeyValuePair_String_SceneAttributeSemantic(ptr: COpaquePointer) : ComIterator<windows.ui.composition.scenes.IKeyValuePair_String_SceneAttributeSemantic?>(ptr) {
    override val current: windows.ui.composition.scenes.IKeyValuePair_String_SceneAttributeSemantic? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_21539(ptr, out.ptr))
        out.value?.let { windows.ui.composition.scenes.IKeyValuePair_String_SceneAttributeSemantic(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_21540(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_21541(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e8c9202u, 0x4878u, 0x50aeu, 0x878e48a303caf1f8uL)
    }
}

class SceneMeshMaterialAttributeMap(ptr: COpaquePointer) : ComIterable<windows.ui.composition.scenes.IKeyValuePair_String_SceneAttributeSemantic?>(ptr) {
    fun lookup(key: String): Int = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<IntVar>()
        checkHresult(abiIMap_2_6_21548(query(this@SceneMeshMaterialAttributeMap.ptr, guidOf(0x41f50f14u, 0x9a3cu, 0x5240u, 0xb0421bff02e57028uL)), h0, out.ptr))
        out.value
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_21549(query(this@SceneMeshMaterialAttributeMap.ptr, guidOf(0x41f50f14u, 0x9a3cu, 0x5240u, 0xb0421bff02e57028uL)), out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_21550(query(this@SceneMeshMaterialAttributeMap.ptr, guidOf(0x41f50f14u, 0x9a3cu, 0x5240u, 0xb0421bff02e57028uL)), h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.ui.composition.scenes.IMapView_String_SceneAttributeSemantic? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_21554(query(this@SceneMeshMaterialAttributeMap.ptr, guidOf(0x41f50f14u, 0x9a3cu, 0x5240u, 0xb0421bff02e57028uL)), out.ptr))
        out.value?.let { windows.ui.composition.scenes.IMapView_String_SceneAttributeSemantic(it) }
    }
    fun insert(key: String, value0: Int): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_21555(query(this@SceneMeshMaterialAttributeMap.ptr, guidOf(0x41f50f14u, 0x9a3cu, 0x5240u, 0xb0421bff02e57028uL)), h0, value0, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_21556(query(this@SceneMeshMaterialAttributeMap.ptr, guidOf(0x41f50f14u, 0x9a3cu, 0x5240u, 0xb0421bff02e57028uL)), h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_21557(query(this@SceneMeshMaterialAttributeMap.ptr, guidOf(0x41f50f14u, 0x9a3cu, 0x5240u, 0xb0421bff02e57028uL))))
        Unit
    }
    override fun first(): windows.ui.composition.scenes.IIterator_IKeyValuePair_String_SceneAttributeSemantic? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_21542(query(this@SceneMeshMaterialAttributeMap.ptr, guidOf(0xa3e30221u, 0x7ca2u, 0x5a3cu, 0xa54a378fee7369ccuL)), out.ptr))
        out.value?.let { windows.ui.composition.scenes.IIterator_IKeyValuePair_String_SceneAttributeSemantic(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce843171u, 0x3d43u, 0x4855u, 0xaa6931ff988d049duL)
    }
}

private fun abiISceneMeshRendererComponent_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneMeshRendererComponent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneMeshRendererComponent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneMeshRendererComponent_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneMeshRendererComponent_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneMeshRendererComponentStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SceneMeshRendererComponent(ptr: COpaquePointer) : Inspectable(ptr) {
    var material: windows.ui.composition.scenes.SceneMaterial?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISceneMeshRendererComponent_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.scenes.SceneMaterial(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISceneMeshRendererComponent_7(ptr, value?.ptr))
        }
    var mesh: windows.ui.composition.scenes.SceneMesh?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISceneMeshRendererComponent_8(ptr, out.ptr))
        out.value?.let { windows.ui.composition.scenes.SceneMesh(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISceneMeshRendererComponent_9(ptr, value?.ptr))
        }
    val uVMappings: windows.ui.composition.scenes.SceneMeshMaterialAttributeMap? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISceneMeshRendererComponent_10(ptr, out.ptr))
        out.value?.let { windows.ui.composition.scenes.SceneMeshMaterialAttributeMap(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9929f7e3u, 0x6364u, 0x477eu, 0x98fe74ed9fd4c2deuL)
        fun create(compositor: windows.ui.composition.Compositor?): windows.ui.composition.scenes.SceneMeshRendererComponent? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISceneMeshRendererComponentStatics_6(factory("Windows.UI.Composition.Scenes.SceneMeshRendererComponent", guidOf(0x4954f37au, 0x4459u, 0x4521u, 0xbd6e2b38b8d711eauL)), compositor?.ptr, out.ptr))
            out.value?.let { windows.ui.composition.scenes.SceneMeshRendererComponent(it) }
        }
    
    }
}

private fun abiISceneMetallicRoughnessMaterial_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneMetallicRoughnessMaterial_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneMetallicRoughnessMaterial_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneMetallicRoughnessMaterial_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISceneMetallicRoughnessMaterial_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneMetallicRoughnessMaterial_11(self: COpaquePointer?, a0: Float): Int = method(self, 11).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiISceneMetallicRoughnessMaterial_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneMetallicRoughnessMaterial_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneMetallicRoughnessMaterial_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneMetallicRoughnessMaterial_15(self: COpaquePointer?, a0: Float): Int = method(self, 15).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiISceneMetallicRoughnessMaterialStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SceneMetallicRoughnessMaterial(ptr: COpaquePointer) : Inspectable(ptr) {
    var baseColorInput: windows.ui.composition.scenes.SceneMaterialInput?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISceneMetallicRoughnessMaterial_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.scenes.SceneMaterialInput(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISceneMetallicRoughnessMaterial_7(ptr, value?.ptr))
        }
    var baseColorFactor: windows.foundation.numerics.Vector4
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISceneMetallicRoughnessMaterial_8(ptr, out))
        windows.foundation.numerics.Vector4.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiISceneMetallicRoughnessMaterial_9(ptr, byValue(s0, 16L)))
        }
    var metallicFactor: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISceneMetallicRoughnessMaterial_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISceneMetallicRoughnessMaterial_11(ptr, value))
        }
    var metallicRoughnessInput: windows.ui.composition.scenes.SceneMaterialInput?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISceneMetallicRoughnessMaterial_12(ptr, out.ptr))
        out.value?.let { windows.ui.composition.scenes.SceneMaterialInput(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISceneMetallicRoughnessMaterial_13(ptr, value?.ptr))
        }
    var roughnessFactor: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISceneMetallicRoughnessMaterial_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISceneMetallicRoughnessMaterial_15(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc1d91446u, 0x799cu, 0x429eu, 0xa4e45da645f18e61uL)
        fun create(compositor: windows.ui.composition.Compositor?): windows.ui.composition.scenes.SceneMetallicRoughnessMaterial? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISceneMetallicRoughnessMaterialStatics_6(factory("Windows.UI.Composition.Scenes.SceneMetallicRoughnessMaterial", guidOf(0x3bddca50u, 0x6d9du, 0x4531u, 0x8dc4b27e3e49b7abuL)), compositor?.ptr, out.ptr))
            out.value?.let { windows.ui.composition.scenes.SceneMetallicRoughnessMaterial(it) }
        }
    
    }
}

private fun abiISceneModelTransform_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneModelTransform_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISceneModelTransform_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneModelTransform_9(self: COpaquePointer?, a0: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiISceneModelTransform_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneModelTransform_11(self: COpaquePointer?, a0: Float): Int = method(self, 11).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiISceneModelTransform_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneModelTransform_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISceneModelTransform_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneModelTransform_15(self: COpaquePointer?, a0: Long): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISceneModelTransform_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneModelTransform_17(self: COpaquePointer?, a0: Long): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class SceneModelTransform(ptr: COpaquePointer) : Inspectable(ptr) {
    var orientation: windows.foundation.numerics.Quaternion
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISceneModelTransform_6(ptr, out))
        windows.foundation.numerics.Quaternion.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiISceneModelTransform_7(ptr, byValue(s0, 16L)))
        }
    var rotationAngle: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISceneModelTransform_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISceneModelTransform_9(ptr, value))
        }
    var rotationAngleInDegrees: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISceneModelTransform_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISceneModelTransform_11(ptr, value))
        }
    var rotationAxis: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISceneModelTransform_12(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiISceneModelTransform_13(ptr, byValue(s0, 12L)))
        }
    var scale: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISceneModelTransform_14(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiISceneModelTransform_15(ptr, byValue(s0, 12L)))
        }
    var translation: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISceneModelTransform_16(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiISceneModelTransform_17(ptr, byValue(s0, 12L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc05576c2u, 0x32b1u, 0x4269u, 0x980db98537100ae4uL)
    }
}

private fun abiISceneNode_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneNode_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneNode_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneNode_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneNode_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISceneNodeStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SceneNode(ptr: COpaquePointer) : Inspectable(ptr) {
    val children: windows.ui.composition.scenes.SceneNodeCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISceneNode_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.scenes.SceneNodeCollection(it) }
    }
    val components: windows.ui.composition.scenes.SceneComponentCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISceneNode_7(ptr, out.ptr))
        out.value?.let { windows.ui.composition.scenes.SceneComponentCollection(it) }
    }
    val parent: windows.ui.composition.scenes.SceneNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISceneNode_8(ptr, out.ptr))
        out.value?.let { windows.ui.composition.scenes.SceneNode(it) }
    }
    val transform: windows.ui.composition.scenes.SceneModelTransform? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISceneNode_9(ptr, out.ptr))
        out.value?.let { windows.ui.composition.scenes.SceneModelTransform(it) }
    }
    fun findFirstComponentOfType(value0: Int): windows.ui.composition.scenes.SceneComponent? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISceneNode_10(ptr, value0, out.ptr))
        out.value?.let { windows.ui.composition.scenes.SceneComponent(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xacf2c247u, 0xf307u, 0x4581u, 0x9c41af2e29c3b016uL)
        fun create(compositor: windows.ui.composition.Compositor?): windows.ui.composition.scenes.SceneNode? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISceneNodeStatics_6(factory("Windows.UI.Composition.Scenes.SceneNode", guidOf(0x579a0faau, 0xbe9du, 0x4210u, 0x908c93d15feed0b7uL)), compositor?.ptr, out.ptr))
            out.value?.let { windows.ui.composition.scenes.SceneNode(it) }
        }
    
    }
}

val IID_IVectorView_SceneNode: CValue<GUID> get() = guidOf(0xb5871458u, 0xc28cu, 0x50c9u, 0xacd876e7871937fbuL)

class IVectorView_SceneNode(ptr: COpaquePointer) : ComVector<windows.ui.composition.scenes.SceneNode?>(ptr) {
    override operator fun get(index: UInt): windows.ui.composition.scenes.SceneNode? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_21530(ptr, index, out.ptr))
        out.value?.let { windows.ui.composition.scenes.SceneNode(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_21531(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5871458u, 0xc28cu, 0x50c9u, 0xacd876e7871937fbuL)
    }
}

val IID_IIterator_SceneNode: CValue<GUID> get() = guidOf(0xb6d9261du, 0x6a3au, 0x5ca4u, 0xbf999b7efe4d0f88uL)

class IIterator_SceneNode(ptr: COpaquePointer) : ComIterator<windows.ui.composition.scenes.SceneNode?>(ptr) {
    override val current: windows.ui.composition.scenes.SceneNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_21539(ptr, out.ptr))
        out.value?.let { windows.ui.composition.scenes.SceneNode(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_21540(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_21541(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6d9261du, 0x6a3au, 0x5ca4u, 0xbf999b7efe4d0f88uL)
    }
}

class SceneNodeCollection(ptr: COpaquePointer) : ComVector<windows.ui.composition.scenes.SceneNode?>(ptr) {
    override operator fun get(index: UInt): windows.ui.composition.scenes.SceneNode? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_21528(ptr, index, out.ptr))
        out.value?.let { windows.ui.composition.scenes.SceneNode(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_21529(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.composition.scenes.IVectorView_SceneNode? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_21532(ptr, out.ptr))
        out.value?.let { windows.ui.composition.scenes.IVectorView_SceneNode(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.composition.scenes.SceneNode?): Unit = memScoped {
        checkHresult(abiIVector_1_10_21533(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.composition.scenes.SceneNode?): Unit = memScoped {
        checkHresult(abiIVector_1_11_21534(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_21535(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.composition.scenes.SceneNode?): Unit = memScoped {
        checkHresult(abiIVector_1_13_21536(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_21537(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_21538(ptr))
        Unit
    }
    fun first(): windows.ui.composition.scenes.IIterator_SceneNode? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_21542(query(this@SceneNodeCollection.ptr, guidOf(0xdb4730e4u, 0xf364u, 0x576bu, 0x878e59a7c459a752uL)), out.ptr))
        out.value?.let { windows.ui.composition.scenes.IIterator_SceneNode(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x732596a0u, 0x6d36u, 0x5a59u, 0x8a0b8ff16142b893uL)
    }
}

class SceneObject(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e94249bu, 0xf1bu, 0x49ebu, 0xa819877d8450005buL)
    }
}

private fun abiIScenePbrMaterial_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScenePbrMaterial_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIScenePbrMaterial_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScenePbrMaterial_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIScenePbrMaterial_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScenePbrMaterial_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScenePbrMaterial_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScenePbrMaterial_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIScenePbrMaterial_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScenePbrMaterial_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIScenePbrMaterial_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScenePbrMaterial_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScenePbrMaterial_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScenePbrMaterial_19(self: COpaquePointer?, a0: Float): Int = method(self, 19).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIScenePbrMaterial_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScenePbrMaterial_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScenePbrMaterial_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScenePbrMaterial_23(self: COpaquePointer?, a0: Float): Int = method(self, 23).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

class ScenePbrMaterial(ptr: COpaquePointer) : Inspectable(ptr) {
    var alphaCutoff: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIScenePbrMaterial_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIScenePbrMaterial_7(ptr, value))
        }
    var alphaMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIScenePbrMaterial_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIScenePbrMaterial_9(ptr, value))
        }
    var emissiveInput: windows.ui.composition.scenes.SceneMaterialInput?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScenePbrMaterial_10(ptr, out.ptr))
        out.value?.let { windows.ui.composition.scenes.SceneMaterialInput(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIScenePbrMaterial_11(ptr, value?.ptr))
        }
    var emissiveFactor: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIScenePbrMaterial_12(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIScenePbrMaterial_13(ptr, byValue(s0, 12L)))
        }
    var isDoubleSided: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIScenePbrMaterial_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIScenePbrMaterial_15(ptr, (if (value) 1 else 0).toUByte()))
        }
    var normalInput: windows.ui.composition.scenes.SceneMaterialInput?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScenePbrMaterial_16(ptr, out.ptr))
        out.value?.let { windows.ui.composition.scenes.SceneMaterialInput(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIScenePbrMaterial_17(ptr, value?.ptr))
        }
    var normalScale: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIScenePbrMaterial_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIScenePbrMaterial_19(ptr, value))
        }
    var occlusionInput: windows.ui.composition.scenes.SceneMaterialInput?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScenePbrMaterial_20(ptr, out.ptr))
        out.value?.let { windows.ui.composition.scenes.SceneMaterialInput(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIScenePbrMaterial_21(ptr, value?.ptr))
        }
    var occlusionStrength: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIScenePbrMaterial_22(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIScenePbrMaterial_23(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaab6ebbeu, 0xd680u, 0x46dfu, 0x8294b6800a9f95e7uL)
    }
}

class SceneRendererComponent(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1acb857u, 0xcf4fu, 0x4025u, 0x9b25a2d1944cf507uL)
    }
}

private fun abiISceneSurfaceMaterialInput_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneSurfaceMaterialInput_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISceneSurfaceMaterialInput_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneSurfaceMaterialInput_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneSurfaceMaterialInput_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneSurfaceMaterialInput_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISceneSurfaceMaterialInput_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneSurfaceMaterialInput_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISceneSurfaceMaterialInputStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SceneSurfaceMaterialInput(ptr: COpaquePointer) : Inspectable(ptr) {
    var bitmapInterpolationMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISceneSurfaceMaterialInput_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISceneSurfaceMaterialInput_7(ptr, value))
        }
    var surface: windows.ui.composition.ICompositionSurface?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISceneSurfaceMaterialInput_8(ptr, out.ptr))
        out.value?.let { windows.ui.composition.ICompositionSurface(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x1527540du, 0x42c7u, 0x47a6u, 0xa408668f79a90dfbuL)) }
            checkHresult(abiISceneSurfaceMaterialInput_9(ptr, q0))
        }
    var wrappingUMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISceneSurfaceMaterialInput_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISceneSurfaceMaterialInput_11(ptr, value))
        }
    var wrappingVMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISceneSurfaceMaterialInput_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISceneSurfaceMaterialInput_13(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9937da5cu, 0xa9cau, 0x4cfcu, 0xb3aa088356518742uL)
        fun create(compositor: windows.ui.composition.Compositor?): windows.ui.composition.scenes.SceneSurfaceMaterialInput? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISceneSurfaceMaterialInputStatics_6(factory("Windows.UI.Composition.Scenes.SceneSurfaceMaterialInput", guidOf(0x5a2394d3u, 0x6429u, 0x4589u, 0xbbcfb84f4f3cfbfeuL)), compositor?.ptr, out.ptr))
            out.value?.let { windows.ui.composition.scenes.SceneSurfaceMaterialInput(it) }
        }
    
    }
}

private fun abiISceneVisual_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneVisual_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneVisualStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SceneVisual(ptr: COpaquePointer) : Inspectable(ptr) {
    var root: windows.ui.composition.scenes.SceneNode?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISceneVisual_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.scenes.SceneNode(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISceneVisual_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8e672c1eu, 0xd734u, 0x47b1u, 0xbe143d694ffa4301uL)
        fun create(compositor: windows.ui.composition.Compositor?): windows.ui.composition.scenes.SceneVisual? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISceneVisualStatics_6(factory("Windows.UI.Composition.Scenes.SceneVisual", guidOf(0xb8347e9au, 0x50aau, 0x4527u, 0x8d34de4cb8ea88b4uL)), compositor?.ptr, out.ptr))
            out.value?.let { windows.ui.composition.scenes.SceneVisual(it) }
        }
    
    }
}

object SceneWrappingMode {
    const val ClampToEdge: Int = 0
    const val MirroredRepeat: Int = 1
    const val Repeat: Int = 2
}

