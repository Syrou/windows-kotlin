@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.xaml.documents

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIBlock_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBlock_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIBlock_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBlock_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIBlock_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBlock_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIBlock_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBlock_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIBlock2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBlock2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIBlockStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBlockStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBlockStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBlockStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBlockStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Block(ptr: COpaquePointer) : Inspectable(ptr) {
    var textAlignment: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBlock_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBlock_7(ptr, value))
        }
    var lineHeight: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIBlock_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBlock_9(ptr, value))
        }
    var lineStackingStrategy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBlock_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBlock_11(ptr, value))
        }
    var margin: windows.ui.xaml.Thickness
        get() = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIBlock_12(ptr, out))
        windows.ui.xaml.Thickness.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(4)
            value.write(s0)
            checkHresult(abiIBlock_13(ptr, byValue(s0, 32L)))
        }
    var horizontalTextAlignment: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBlock2_6(query(this@Block.ptr, guidOf(0x5ec7bdf3u, 0x1333u, 0x4a92u, 0x83186caedc12ef89uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBlock2_7(query(this@Block.ptr, guidOf(0x5ec7bdf3u, 0x1333u, 0x4a92u, 0x83186caedc12ef89uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4bce0016u, 0xdd47u, 0x4350u, 0x8cb0e171600ac896uL)
        val horizontalTextAlignmentProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBlockStatics2_6(factory("Windows.UI.Xaml.Documents.Block", guidOf(0xaf01a4d6u, 0x3e3u, 0x4ceeu, 0x9b022bfc308b27a9uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val textAlignmentProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBlockStatics_6(factory("Windows.UI.Xaml.Documents.Block", guidOf(0xf86a8c34u, 0x8d18u, 0x4c53u, 0xaebd91e610a5e010uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val lineHeightProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBlockStatics_7(factory("Windows.UI.Xaml.Documents.Block", guidOf(0xf86a8c34u, 0x8d18u, 0x4c53u, 0xaebd91e610a5e010uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val lineStackingStrategyProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBlockStatics_8(factory("Windows.UI.Xaml.Documents.Block", guidOf(0xf86a8c34u, 0x8d18u, 0x4c53u, 0xaebd91e610a5e010uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val marginProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBlockStatics_9(factory("Windows.UI.Xaml.Documents.Block", guidOf(0xf86a8c34u, 0x8d18u, 0x4c53u, 0xaebd91e610a5e010uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIVector_1_6_30098(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_30099(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Block: CValue<GUID> get() = guidOf(0x995f73c4u, 0x7cf8u, 0x5b59u, 0xa0fb7e0c6477172euL)

private fun abiIVectorView_1_6_30100(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_30101(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_Block(ptr: COpaquePointer) : ComVector<windows.ui.xaml.documents.Block?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.documents.Block? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_30100(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.documents.Block(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_30101(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x995f73c4u, 0x7cf8u, 0x5b59u, 0xa0fb7e0c6477172euL)
    }
}

private fun abiIVector_1_8_30102(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_30103(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_30104(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_30105(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_30106(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_30107(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_30108(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterator_Block: CValue<GUID> get() = guidOf(0x798d518eu, 0xa9f8u, 0x5fc7u, 0x8ccc2a49069aba05uL)

private fun abiIIterator_1_6_30109(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_30110(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_30111(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_Block(ptr: COpaquePointer) : ComIterator<windows.ui.xaml.documents.Block?>(ptr) {
    override val current: windows.ui.xaml.documents.Block? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_30109(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.documents.Block(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_30110(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_30111(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x798d518eu, 0xa9f8u, 0x5fc7u, 0x8ccc2a49069aba05uL)
    }
}

private fun abiIIterable_1_6_30112(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BlockCollection(ptr: COpaquePointer) : ComVector<windows.ui.xaml.documents.Block?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.documents.Block? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_30098(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.documents.Block(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_30099(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.documents.IVectorView_Block? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_30102(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.documents.IVectorView_Block(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.documents.Block?): Unit = memScoped {
        checkHresult(abiIVector_1_10_30103(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.documents.Block?): Unit = memScoped {
        checkHresult(abiIVector_1_11_30104(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_30105(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.documents.Block?): Unit = memScoped {
        checkHresult(abiIVector_1_13_30106(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_30107(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_30108(ptr))
        Unit
    }
    fun first(): windows.ui.xaml.documents.IIterator_Block? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_30112(query(this@BlockCollection.ptr, guidOf(0xf7023b9au, 0xe6d1u, 0x5e2du, 0x8f41b28c33323e04uL)), out.ptr))
        out.value?.let { windows.ui.xaml.documents.IIterator_Block(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ee78a34u, 0x160eu, 0x50ffu, 0xb5aa09f263a669f8uL)
    }
}

class Bold(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Documents.Bold"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xade73784u, 0x1b59u, 0x4da4u, 0xbb230f20e885b4bfuL)
    }
}

class ContactContentLinkProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Documents.ContactContentLinkProvider"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf92fd29bu, 0x589bu, 0x4abdu, 0x9d3735a1468f021euL)
    }
}

private fun abiIContentLink_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLink_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLink_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLink_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLink_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLink_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIContentLink_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLink_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLink_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLink_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLink_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLink_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLink_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLink_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLink_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLink_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIContentLink_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLink_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLink_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIContentLink_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLink_26(self: COpaquePointer?, a0: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIContentLink_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLink_28(self: COpaquePointer?, a0: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIContentLink_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLink_30(self: COpaquePointer?, a0: Int): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIContentLink_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLink_32(self: COpaquePointer?, a0: UByte): Int = method(self, 32).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIContentLink_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLink_34(self: COpaquePointer?, a0: Int): Int = method(self, 34).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIContentLink_41(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIContentLinkStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLinkStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLinkStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLinkStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLinkStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLinkStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLinkStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLinkStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLinkStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLinkStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLinkStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLinkStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLinkStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLinkStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContentLink(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Documents.ContentLink"))
    var info: windows.ui.text.ContentLinkInfo?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContentLink_6(ptr, out.ptr))
        out.value?.let { windows.ui.text.ContentLinkInfo(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIContentLink_7(ptr, value?.ptr))
        }
    var background: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContentLink_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIContentLink_9(ptr, value?.ptr))
        }
    var cursor: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContentLink_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIContentLink_11(ptr, value))
        }
    var xYFocusLeft: windows.ui.xaml.DependencyObject?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContentLink_12(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIContentLink_13(ptr, value?.ptr))
        }
    var xYFocusRight: windows.ui.xaml.DependencyObject?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContentLink_14(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIContentLink_15(ptr, value?.ptr))
        }
    var xYFocusUp: windows.ui.xaml.DependencyObject?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContentLink_16(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIContentLink_17(ptr, value?.ptr))
        }
    var xYFocusDown: windows.ui.xaml.DependencyObject?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContentLink_18(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIContentLink_19(ptr, value?.ptr))
        }
    var elementSoundMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContentLink_20(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIContentLink_21(ptr, value))
        }
    val focusState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContentLink_22(ptr, out.ptr))
        out.value
    }
    var xYFocusUpNavigationStrategy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContentLink_23(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIContentLink_24(ptr, value))
        }
    var xYFocusDownNavigationStrategy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContentLink_25(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIContentLink_26(ptr, value))
        }
    var xYFocusLeftNavigationStrategy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContentLink_27(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIContentLink_28(ptr, value))
        }
    var xYFocusRightNavigationStrategy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContentLink_29(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIContentLink_30(ptr, value))
        }
    var isTabStop: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIContentLink_31(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIContentLink_32(ptr, (if (value) 1 else 0).toUByte()))
        }
    var tabIndex: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContentLink_33(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIContentLink_34(ptr, value))
        }
    fun onInvoked(handler: (windows.ui.xaml.documents.ContentLink?, windows.ui.xaml.documents.ContentLinkInvokedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 35, 36, delegate2(guidOf(0x51ba1af0u, 0x354eu, 0x5868u, 0xb10b8748e55a6370uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.documents.ContentLink(it) }
            val p1 = lent(a1) { windows.ui.xaml.documents.ContentLinkInvokedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onGotFocus(handler: (Inspectable?, windows.ui.xaml.RoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 37, 38, delegate2(guidOf(0xa856e674u, 0xb0b6u, 0x4bc3u, 0xbba81ba06e40d4b5uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.RoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onLostFocus(handler: (Inspectable?, windows.ui.xaml.RoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 39, 40, delegate2(guidOf(0xa856e674u, 0xb0b6u, 0x4bc3u, 0xbba81ba06e40d4b5uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.RoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun focus(value0: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIContentLink_41(ptr, value0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c60c3e1u, 0x528cu, 0x42f8u, 0x92be34b8c68be304uL)
        val backgroundProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentLinkStatics_6(factory("Windows.UI.Xaml.Documents.ContentLink", guidOf(0xa34e3063u, 0xeb16u, 0x484eu, 0xa3df522b9a832e6euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val cursorProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentLinkStatics_7(factory("Windows.UI.Xaml.Documents.ContentLink", guidOf(0xa34e3063u, 0xeb16u, 0x484eu, 0xa3df522b9a832e6euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val xYFocusLeftProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentLinkStatics_8(factory("Windows.UI.Xaml.Documents.ContentLink", guidOf(0xa34e3063u, 0xeb16u, 0x484eu, 0xa3df522b9a832e6euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val xYFocusRightProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentLinkStatics_9(factory("Windows.UI.Xaml.Documents.ContentLink", guidOf(0xa34e3063u, 0xeb16u, 0x484eu, 0xa3df522b9a832e6euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val xYFocusUpProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentLinkStatics_10(factory("Windows.UI.Xaml.Documents.ContentLink", guidOf(0xa34e3063u, 0xeb16u, 0x484eu, 0xa3df522b9a832e6euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val xYFocusDownProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentLinkStatics_11(factory("Windows.UI.Xaml.Documents.ContentLink", guidOf(0xa34e3063u, 0xeb16u, 0x484eu, 0xa3df522b9a832e6euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val elementSoundModeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentLinkStatics_12(factory("Windows.UI.Xaml.Documents.ContentLink", guidOf(0xa34e3063u, 0xeb16u, 0x484eu, 0xa3df522b9a832e6euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val focusStateProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentLinkStatics_13(factory("Windows.UI.Xaml.Documents.ContentLink", guidOf(0xa34e3063u, 0xeb16u, 0x484eu, 0xa3df522b9a832e6euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val xYFocusUpNavigationStrategyProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentLinkStatics_14(factory("Windows.UI.Xaml.Documents.ContentLink", guidOf(0xa34e3063u, 0xeb16u, 0x484eu, 0xa3df522b9a832e6euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val xYFocusDownNavigationStrategyProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentLinkStatics_15(factory("Windows.UI.Xaml.Documents.ContentLink", guidOf(0xa34e3063u, 0xeb16u, 0x484eu, 0xa3df522b9a832e6euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val xYFocusLeftNavigationStrategyProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentLinkStatics_16(factory("Windows.UI.Xaml.Documents.ContentLink", guidOf(0xa34e3063u, 0xeb16u, 0x484eu, 0xa3df522b9a832e6euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val xYFocusRightNavigationStrategyProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentLinkStatics_17(factory("Windows.UI.Xaml.Documents.ContentLink", guidOf(0xa34e3063u, 0xeb16u, 0x484eu, 0xa3df522b9a832e6euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isTabStopProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentLinkStatics_18(factory("Windows.UI.Xaml.Documents.ContentLink", guidOf(0xa34e3063u, 0xeb16u, 0x484eu, 0xa3df522b9a832e6euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val tabIndexProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentLinkStatics_19(factory("Windows.UI.Xaml.Documents.ContentLink", guidOf(0xa34e3063u, 0xeb16u, 0x484eu, 0xa3df522b9a832e6euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIContentLinkInvokedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLinkInvokedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLinkInvokedEventArgs_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class ContentLinkInvokedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val contentLinkInfo: windows.ui.text.ContentLinkInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContentLinkInvokedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.text.ContentLinkInfo(it) }
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIContentLinkInvokedEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIContentLinkInvokedEventArgs_8(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x546717c1u, 0xe8dfu, 0x4593u, 0x963997595fdf8310uL)
    }
}

class ContentLinkProvider(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x730587fdu, 0xbfdcu, 0x4cb3u, 0x904db65ab339bbf5uL)
    }
}

val IID_IVectorView_ContentLinkProvider: CValue<GUID> get() = guidOf(0x6548aa5fu, 0x3fd4u, 0x5beau, 0x9bd5138b5bd899feuL)

class IVectorView_ContentLinkProvider(ptr: COpaquePointer) : ComVector<windows.ui.xaml.documents.ContentLinkProvider?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.documents.ContentLinkProvider? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_30100(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.documents.ContentLinkProvider(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_30101(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6548aa5fu, 0x3fd4u, 0x5beau, 0x9bd5138b5bd899feuL)
    }
}

val IID_IIterator_ContentLinkProvider: CValue<GUID> get() = guidOf(0x63e9b404u, 0x2fc1u, 0x59b1u, 0xab76cdb9a4530c0duL)

class IIterator_ContentLinkProvider(ptr: COpaquePointer) : ComIterator<windows.ui.xaml.documents.ContentLinkProvider?>(ptr) {
    override val current: windows.ui.xaml.documents.ContentLinkProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_30109(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.documents.ContentLinkProvider(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_30110(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_30111(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63e9b404u, 0x2fc1u, 0x59b1u, 0xab76cdb9a4530c0duL)
    }
}

class ContentLinkProviderCollection(ptr: COpaquePointer) : ComVector<windows.ui.xaml.documents.ContentLinkProvider?>(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Documents.ContentLinkProviderCollection"))
    override operator fun get(index: UInt): windows.ui.xaml.documents.ContentLinkProvider? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_30098(query(this@ContentLinkProviderCollection.ptr, guidOf(0xe69ef1b6u, 0x2eb1u, 0x5e9cu, 0xbc41b94d396281e4uL)), index, out.ptr))
        out.value?.let { windows.ui.xaml.documents.ContentLinkProvider(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_30099(query(this@ContentLinkProviderCollection.ptr, guidOf(0xe69ef1b6u, 0x2eb1u, 0x5e9cu, 0xbc41b94d396281e4uL)), out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.documents.IVectorView_ContentLinkProvider? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_30102(query(this@ContentLinkProviderCollection.ptr, guidOf(0xe69ef1b6u, 0x2eb1u, 0x5e9cu, 0xbc41b94d396281e4uL)), out.ptr))
        out.value?.let { windows.ui.xaml.documents.IVectorView_ContentLinkProvider(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.documents.ContentLinkProvider?): Unit = memScoped {
        checkHresult(abiIVector_1_10_30103(query(this@ContentLinkProviderCollection.ptr, guidOf(0xe69ef1b6u, 0x2eb1u, 0x5e9cu, 0xbc41b94d396281e4uL)), index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.documents.ContentLinkProvider?): Unit = memScoped {
        checkHresult(abiIVector_1_11_30104(query(this@ContentLinkProviderCollection.ptr, guidOf(0xe69ef1b6u, 0x2eb1u, 0x5e9cu, 0xbc41b94d396281e4uL)), index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_30105(query(this@ContentLinkProviderCollection.ptr, guidOf(0xe69ef1b6u, 0x2eb1u, 0x5e9cu, 0xbc41b94d396281e4uL)), index))
        Unit
    }
    fun append(value0: windows.ui.xaml.documents.ContentLinkProvider?): Unit = memScoped {
        checkHresult(abiIVector_1_13_30106(query(this@ContentLinkProviderCollection.ptr, guidOf(0xe69ef1b6u, 0x2eb1u, 0x5e9cu, 0xbc41b94d396281e4uL)), value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_30107(query(this@ContentLinkProviderCollection.ptr, guidOf(0xe69ef1b6u, 0x2eb1u, 0x5e9cu, 0xbc41b94d396281e4uL))))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_30108(query(this@ContentLinkProviderCollection.ptr, guidOf(0xe69ef1b6u, 0x2eb1u, 0x5e9cu, 0xbc41b94d396281e4uL))))
        Unit
    }
    fun first(): windows.ui.xaml.documents.IIterator_ContentLinkProvider? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_30112(query(this@ContentLinkProviderCollection.ptr, guidOf(0x193a81bbu, 0xd85cu, 0x5cd3u, 0xa130a1d08eaaf4beuL)), out.ptr))
        out.value?.let { windows.ui.xaml.documents.IIterator_ContentLinkProvider(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5b84d0cu, 0xa9f4u, 0x4d1au, 0xa13c10def1843734uL)
    }
}

private fun abiIGlyphs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlyphs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlyphs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlyphs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlyphs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlyphs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlyphs_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlyphs_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGlyphs_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlyphs_15(self: COpaquePointer?, a0: Double): Int = method(self, 15).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIGlyphs_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlyphs_17(self: COpaquePointer?, a0: Double): Int = method(self, 17).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIGlyphs_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlyphs_19(self: COpaquePointer?, a0: Double): Int = method(self, 19).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIGlyphs_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlyphs_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlyphs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlyphs2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGlyphs2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlyphs2_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGlyphsStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlyphsStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlyphsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlyphsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlyphsStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlyphsStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlyphsStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlyphsStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlyphsStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlyphsStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Glyphs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Documents.Glyphs"))
    var unicodeString: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlyphs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIGlyphs_7(ptr, h0))
        }
    var indices: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlyphs_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIGlyphs_9(ptr, h0))
        }
    var fontUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlyphs_10(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIGlyphs_11(ptr, value?.ptr))
        }
    var styleSimulations: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGlyphs_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGlyphs_13(ptr, value))
        }
    var fontRenderingEmSize: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIGlyphs_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGlyphs_15(ptr, value))
        }
    var originX: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIGlyphs_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGlyphs_17(ptr, value))
        }
    var originY: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIGlyphs_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGlyphs_19(ptr, value))
        }
    var fill: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlyphs_20(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIGlyphs_21(ptr, value?.ptr))
        }
    var isColorFontEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGlyphs2_6(query(this@Glyphs.ptr, guidOf(0xaa8bfe5cu, 0x3754u, 0x4beeu, 0xbbe14403ee9b86f0uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIGlyphs2_7(query(this@Glyphs.ptr, guidOf(0xaa8bfe5cu, 0x3754u, 0x4beeu, 0xbbe14403ee9b86f0uL)), (if (value) 1 else 0).toUByte()))
        }
    var colorFontPaletteIndex: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGlyphs2_8(query(this@Glyphs.ptr, guidOf(0xaa8bfe5cu, 0x3754u, 0x4beeu, 0xbbe14403ee9b86f0uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGlyphs2_9(query(this@Glyphs.ptr, guidOf(0xaa8bfe5cu, 0x3754u, 0x4beeu, 0xbbe14403ee9b86f0uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd079498bu, 0xf2b1u, 0x4281u, 0x99a2e4d05932b2b5uL)
        val isColorFontEnabledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlyphsStatics2_6(factory("Windows.UI.Xaml.Documents.Glyphs", guidOf(0x10489aa7u, 0x1615u, 0x4a33u, 0xaa02d7ef2aefc739uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val colorFontPaletteIndexProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlyphsStatics2_7(factory("Windows.UI.Xaml.Documents.Glyphs", guidOf(0x10489aa7u, 0x1615u, 0x4a33u, 0xaa02d7ef2aefc739uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val unicodeStringProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlyphsStatics_6(factory("Windows.UI.Xaml.Documents.Glyphs", guidOf(0x225cf4c5u, 0xfdf1u, 0x43edu, 0x958f414e86f103f2uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val indicesProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlyphsStatics_7(factory("Windows.UI.Xaml.Documents.Glyphs", guidOf(0x225cf4c5u, 0xfdf1u, 0x43edu, 0x958f414e86f103f2uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val fontUriProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlyphsStatics_8(factory("Windows.UI.Xaml.Documents.Glyphs", guidOf(0x225cf4c5u, 0xfdf1u, 0x43edu, 0x958f414e86f103f2uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val styleSimulationsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlyphsStatics_9(factory("Windows.UI.Xaml.Documents.Glyphs", guidOf(0x225cf4c5u, 0xfdf1u, 0x43edu, 0x958f414e86f103f2uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val fontRenderingEmSizeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlyphsStatics_10(factory("Windows.UI.Xaml.Documents.Glyphs", guidOf(0x225cf4c5u, 0xfdf1u, 0x43edu, 0x958f414e86f103f2uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val originXProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlyphsStatics_11(factory("Windows.UI.Xaml.Documents.Glyphs", guidOf(0x225cf4c5u, 0xfdf1u, 0x43edu, 0x958f414e86f103f2uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val originYProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlyphsStatics_12(factory("Windows.UI.Xaml.Documents.Glyphs", guidOf(0x225cf4c5u, 0xfdf1u, 0x43edu, 0x958f414e86f103f2uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val fillProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlyphsStatics_13(factory("Windows.UI.Xaml.Documents.Glyphs", guidOf(0x225cf4c5u, 0xfdf1u, 0x43edu, 0x958f414e86f103f2uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIHyperlink_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlink_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlink2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlink2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIHyperlink3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlink3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlink3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlink3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlink3_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlink3_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlink3_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlink3_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlink3_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlink3_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIHyperlink4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlink4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlink4_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIHyperlink4_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlink4_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIHyperlink4_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlink4_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIHyperlink4_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlink4_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIHyperlink4_19(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIHyperlink5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlink5_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHyperlink5_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlink5_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIHyperlinkStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlinkStatics3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlinkStatics3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlinkStatics3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlinkStatics3_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlinkStatics4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlinkStatics4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlinkStatics4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlinkStatics4_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlinkStatics4_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlinkStatics5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlinkStatics5_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlinkStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHyperlinkStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Hyperlink(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Documents.Hyperlink"))
    var navigateUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHyperlink_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIHyperlink_7(ptr, value?.ptr))
        }
    fun onClick(handler: (windows.ui.xaml.documents.Hyperlink?, windows.ui.xaml.documents.HyperlinkClickEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x5fead0d2u, 0xe657u, 0x5aefu, 0xa91b7f52ead17fe3uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.documents.Hyperlink(it) }
            val p1 = lent(a1) { windows.ui.xaml.documents.HyperlinkClickEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var underlineStyle: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHyperlink2_6(query(this@Hyperlink.ptr, guidOf(0x4ce9da5fu, 0x7cffu, 0x4291u, 0xb78fdfec72490576uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHyperlink2_7(query(this@Hyperlink.ptr, guidOf(0x4ce9da5fu, 0x7cffu, 0x4291u, 0xb78fdfec72490576uL)), value))
        }
    var xYFocusLeft: windows.ui.xaml.DependencyObject?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHyperlink3_6(query(this@Hyperlink.ptr, guidOf(0xc3f157d9u, 0xe5d3u, 0x4fb7u, 0x87024f6d85dd9e0auL)), out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIHyperlink3_7(query(this@Hyperlink.ptr, guidOf(0xc3f157d9u, 0xe5d3u, 0x4fb7u, 0x87024f6d85dd9e0auL)), value?.ptr))
        }
    var xYFocusRight: windows.ui.xaml.DependencyObject?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHyperlink3_8(query(this@Hyperlink.ptr, guidOf(0xc3f157d9u, 0xe5d3u, 0x4fb7u, 0x87024f6d85dd9e0auL)), out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIHyperlink3_9(query(this@Hyperlink.ptr, guidOf(0xc3f157d9u, 0xe5d3u, 0x4fb7u, 0x87024f6d85dd9e0auL)), value?.ptr))
        }
    var xYFocusUp: windows.ui.xaml.DependencyObject?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHyperlink3_10(query(this@Hyperlink.ptr, guidOf(0xc3f157d9u, 0xe5d3u, 0x4fb7u, 0x87024f6d85dd9e0auL)), out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIHyperlink3_11(query(this@Hyperlink.ptr, guidOf(0xc3f157d9u, 0xe5d3u, 0x4fb7u, 0x87024f6d85dd9e0auL)), value?.ptr))
        }
    var xYFocusDown: windows.ui.xaml.DependencyObject?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHyperlink3_12(query(this@Hyperlink.ptr, guidOf(0xc3f157d9u, 0xe5d3u, 0x4fb7u, 0x87024f6d85dd9e0auL)), out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIHyperlink3_13(query(this@Hyperlink.ptr, guidOf(0xc3f157d9u, 0xe5d3u, 0x4fb7u, 0x87024f6d85dd9e0auL)), value?.ptr))
        }
    var elementSoundMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHyperlink3_14(query(this@Hyperlink.ptr, guidOf(0xc3f157d9u, 0xe5d3u, 0x4fb7u, 0x87024f6d85dd9e0auL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHyperlink3_15(query(this@Hyperlink.ptr, guidOf(0xc3f157d9u, 0xe5d3u, 0x4fb7u, 0x87024f6d85dd9e0auL)), value))
        }
    val focusState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHyperlink4_6(query(this@Hyperlink.ptr, guidOf(0xf7d02959u, 0x82fbu, 0x400au, 0xa4075a4ee677988auL)), out.ptr))
        out.value
    }
    var xYFocusUpNavigationStrategy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHyperlink4_7(query(this@Hyperlink.ptr, guidOf(0xf7d02959u, 0x82fbu, 0x400au, 0xa4075a4ee677988auL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHyperlink4_8(query(this@Hyperlink.ptr, guidOf(0xf7d02959u, 0x82fbu, 0x400au, 0xa4075a4ee677988auL)), value))
        }
    var xYFocusDownNavigationStrategy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHyperlink4_9(query(this@Hyperlink.ptr, guidOf(0xf7d02959u, 0x82fbu, 0x400au, 0xa4075a4ee677988auL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHyperlink4_10(query(this@Hyperlink.ptr, guidOf(0xf7d02959u, 0x82fbu, 0x400au, 0xa4075a4ee677988auL)), value))
        }
    var xYFocusLeftNavigationStrategy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHyperlink4_11(query(this@Hyperlink.ptr, guidOf(0xf7d02959u, 0x82fbu, 0x400au, 0xa4075a4ee677988auL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHyperlink4_12(query(this@Hyperlink.ptr, guidOf(0xf7d02959u, 0x82fbu, 0x400au, 0xa4075a4ee677988auL)), value))
        }
    var xYFocusRightNavigationStrategy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHyperlink4_13(query(this@Hyperlink.ptr, guidOf(0xf7d02959u, 0x82fbu, 0x400au, 0xa4075a4ee677988auL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHyperlink4_14(query(this@Hyperlink.ptr, guidOf(0xf7d02959u, 0x82fbu, 0x400au, 0xa4075a4ee677988auL)), value))
        }
    fun onGotFocus(handler: (Inspectable?, windows.ui.xaml.RoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@Hyperlink.ptr, guidOf(0xf7d02959u, 0x82fbu, 0x400au, 0xa4075a4ee677988auL)), 15, 16, delegate2(guidOf(0xa856e674u, 0xb0b6u, 0x4bc3u, 0xbba81ba06e40d4b5uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.RoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onLostFocus(handler: (Inspectable?, windows.ui.xaml.RoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@Hyperlink.ptr, guidOf(0xf7d02959u, 0x82fbu, 0x400au, 0xa4075a4ee677988auL)), 17, 18, delegate2(guidOf(0xa856e674u, 0xb0b6u, 0x4bc3u, 0xbba81ba06e40d4b5uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.RoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun focus(value0: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHyperlink4_19(query(this@Hyperlink.ptr, guidOf(0xf7d02959u, 0x82fbu, 0x400au, 0xa4075a4ee677988auL)), value0, out.ptr))
        out.value.toInt() != 0
    }
    var isTabStop: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHyperlink5_6(query(this@Hyperlink.ptr, guidOf(0x607dd7d2u, 0x945u, 0x4328u, 0x91ee94ccec2ea6c3uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIHyperlink5_7(query(this@Hyperlink.ptr, guidOf(0x607dd7d2u, 0x945u, 0x4328u, 0x91ee94ccec2ea6c3uL)), (if (value) 1 else 0).toUByte()))
        }
    var tabIndex: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHyperlink5_8(query(this@Hyperlink.ptr, guidOf(0x607dd7d2u, 0x945u, 0x4328u, 0x91ee94ccec2ea6c3uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHyperlink5_9(query(this@Hyperlink.ptr, guidOf(0x607dd7d2u, 0x945u, 0x4328u, 0x91ee94ccec2ea6c3uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe2363bu, 0x14e9u, 0x4152u, 0x9e585aea5b21f08duL)
        val xYFocusLeftProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHyperlinkStatics3_6(factory("Windows.UI.Xaml.Documents.Hyperlink", guidOf(0x3e15dea0u, 0x205eu, 0x4947u, 0x99a574e757e8e1b4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val xYFocusRightProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHyperlinkStatics3_7(factory("Windows.UI.Xaml.Documents.Hyperlink", guidOf(0x3e15dea0u, 0x205eu, 0x4947u, 0x99a574e757e8e1b4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val xYFocusUpProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHyperlinkStatics3_8(factory("Windows.UI.Xaml.Documents.Hyperlink", guidOf(0x3e15dea0u, 0x205eu, 0x4947u, 0x99a574e757e8e1b4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val xYFocusDownProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHyperlinkStatics3_9(factory("Windows.UI.Xaml.Documents.Hyperlink", guidOf(0x3e15dea0u, 0x205eu, 0x4947u, 0x99a574e757e8e1b4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val elementSoundModeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHyperlinkStatics3_10(factory("Windows.UI.Xaml.Documents.Hyperlink", guidOf(0x3e15dea0u, 0x205eu, 0x4947u, 0x99a574e757e8e1b4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val focusStateProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHyperlinkStatics4_6(factory("Windows.UI.Xaml.Documents.Hyperlink", guidOf(0x476b378u, 0x8faau, 0x4e24u, 0xb3b6e9de4d3c708cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val xYFocusUpNavigationStrategyProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHyperlinkStatics4_7(factory("Windows.UI.Xaml.Documents.Hyperlink", guidOf(0x476b378u, 0x8faau, 0x4e24u, 0xb3b6e9de4d3c708cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val xYFocusDownNavigationStrategyProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHyperlinkStatics4_8(factory("Windows.UI.Xaml.Documents.Hyperlink", guidOf(0x476b378u, 0x8faau, 0x4e24u, 0xb3b6e9de4d3c708cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val xYFocusLeftNavigationStrategyProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHyperlinkStatics4_9(factory("Windows.UI.Xaml.Documents.Hyperlink", guidOf(0x476b378u, 0x8faau, 0x4e24u, 0xb3b6e9de4d3c708cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val xYFocusRightNavigationStrategyProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHyperlinkStatics4_10(factory("Windows.UI.Xaml.Documents.Hyperlink", guidOf(0x476b378u, 0x8faau, 0x4e24u, 0xb3b6e9de4d3c708cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isTabStopProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHyperlinkStatics5_6(factory("Windows.UI.Xaml.Documents.Hyperlink", guidOf(0x59308ceau, 0x1e49u, 0x4921u, 0xbd88a2878d07e30euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val tabIndexProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHyperlinkStatics5_7(factory("Windows.UI.Xaml.Documents.Hyperlink", guidOf(0x59308ceau, 0x1e49u, 0x4921u, 0xbd88a2878d07e30euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val underlineStyleProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHyperlinkStatics2_6(factory("Windows.UI.Xaml.Documents.Hyperlink", guidOf(0x5028d8b7u, 0x7adfu, 0x43eeu, 0xa4ae9c925f755716uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val navigateUriProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHyperlinkStatics_6(factory("Windows.UI.Xaml.Documents.Hyperlink", guidOf(0x3a44d3d4u, 0xfd41u, 0x41dbu, 0x8c723b790acd9fd3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

class HyperlinkClickEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc755916bu, 0x7bdcu, 0x4be7u, 0xb3739240a503d870uL)
    }
}

class Inline(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc92712du, 0x1bc9u, 0x4931u, 0x8cb11aeadf1cc685uL)
    }
}

val IID_IVectorView_Inline: CValue<GUID> get() = guidOf(0xc2dd082fu, 0x8cb4u, 0x51d6u, 0xb91b7e2377780ceeuL)

class IVectorView_Inline(ptr: COpaquePointer) : ComVector<windows.ui.xaml.documents.Inline?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.documents.Inline? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_30100(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.documents.Inline(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_30101(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2dd082fu, 0x8cb4u, 0x51d6u, 0xb91b7e2377780ceeuL)
    }
}

val IID_IIterator_Inline: CValue<GUID> get() = guidOf(0xf80dc964u, 0x2542u, 0x5c6au, 0xba65b04824b5ed75uL)

class IIterator_Inline(ptr: COpaquePointer) : ComIterator<windows.ui.xaml.documents.Inline?>(ptr) {
    override val current: windows.ui.xaml.documents.Inline? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_30109(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.documents.Inline(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_30110(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_30111(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf80dc964u, 0x2542u, 0x5c6au, 0xba65b04824b5ed75uL)
    }
}

class InlineCollection(ptr: COpaquePointer) : ComVector<windows.ui.xaml.documents.Inline?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.documents.Inline? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_30098(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.documents.Inline(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_30099(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.documents.IVectorView_Inline? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_30102(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.documents.IVectorView_Inline(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.documents.Inline?): Unit = memScoped {
        checkHresult(abiIVector_1_10_30103(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.documents.Inline?): Unit = memScoped {
        checkHresult(abiIVector_1_11_30104(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_30105(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.documents.Inline?): Unit = memScoped {
        checkHresult(abiIVector_1_13_30106(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_30107(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_30108(ptr))
        Unit
    }
    fun first(): windows.ui.xaml.documents.IIterator_Inline? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_30112(query(this@InlineCollection.ptr, guidOf(0xe1d2b910u, 0x18c2u, 0x5906u, 0x8f8ad62a63f93f18uL)), out.ptr))
        out.value?.let { windows.ui.xaml.documents.IIterator_Inline(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92ec9252u, 0x8ee3u, 0x55d6u, 0x84b430b635077778uL)
    }
}

private fun abiIInlineUIContainer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInlineUIContainer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InlineUIContainer(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Documents.InlineUIContainer"))
    var child: windows.ui.xaml.UIElement?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInlineUIContainer_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.UIElement(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIInlineUIContainer_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1416ce81u, 0x28eeu, 0x452eu, 0xb1215fc4f60b86a6uL)
    }
}

class Italic(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Documents.Italic"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x91f4619cu, 0xfcbbu, 0x4157u, 0x802c76f63b5fb657uL)
    }
}

class LineBreak(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Documents.LineBreak"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x645589c4u, 0xf769u, 0x41edu, 0x895b8a1b2fb31562uL)
    }
}

object LogicalDirection {
    const val Backward: Int = 0
    const val Forward: Int = 1
}

private fun abiIParagraph_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIParagraph_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIParagraph_8(self: COpaquePointer?, a0: Double): Int = method(self, 8).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIParagraphStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Paragraph(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Documents.Paragraph"))
    val inlines: windows.ui.xaml.documents.InlineCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIParagraph_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.documents.InlineCollection(it) }
    }
    var textIndent: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIParagraph_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIParagraph_8(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf83ef59au, 0xfa61u, 0x4befu, 0xae330b0ad756a84duL)
        val textIndentProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIParagraphStatics_6(factory("Windows.UI.Xaml.Documents.Paragraph", guidOf(0xef08889au, 0x535bu, 0x4e4cu, 0x8d84283b33e98a37uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

class PlaceContentLinkProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Documents.PlaceContentLinkProvider"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10348a4cu, 0x2366u, 0x41beu, 0x90c83258b53b5483uL)
    }
}

private fun abiIRun_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRun_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRun_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRun_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRunStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Run(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Documents.Run"))
    var text: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRun_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIRun_7(ptr, h0))
        }
    var flowDirection: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRun_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRun_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59553c83u, 0xe14u, 0x49bdu, 0xb84bc526f3034349uL)
        val flowDirectionProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRunStatics_6(factory("Windows.UI.Xaml.Documents.Run", guidOf(0xe9303cefu, 0x65a0u, 0x4b8du, 0xa7f78fdb287b46f3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiISpan_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpan_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Span(ptr: COpaquePointer) : Inspectable(ptr) {
    var inlines: windows.ui.xaml.documents.InlineCollection?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpan_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.documents.InlineCollection(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISpan_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9839d4a9u, 0x2afu, 0x4811u, 0xaa156bef3acac97auL)
    }
}

private fun abiITextElement_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement_8(self: COpaquePointer?, a0: Double): Int = method(self, 8).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiITextElement_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement_12(self: COpaquePointer?, a0: Long): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiITextElement_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextElement_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextElement_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextElement_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextElement2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITextElement3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement3_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITextElement3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement3_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement3_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITextElement4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement4_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITextElement4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement4_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITextElement4_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement4_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement4_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement4_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextElement4_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement4_15(self: COpaquePointer?, a0: Double): Int = method(self, 15).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiITextElement4_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement4_17(self: COpaquePointer?, a0: Double): Int = method(self, 17).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiITextElement5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElement5_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElementOverrides_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextElementStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElementStatics4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElementStatics4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElementStatics4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElementStatics4_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElementStatics4_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElementStatics4_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElementStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElementStatics3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElementStatics3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElementStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElementStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElementStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElementStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElementStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElementStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElementStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextElementStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TextElement(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextElement_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    var fontSize: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiITextElement_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextElement_8(ptr, value))
        }
    var fontFamily: windows.ui.xaml.media.FontFamily?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextElement_9(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.FontFamily(it) }
    }
        set(value) = memScoped {
            checkHresult(abiITextElement_10(ptr, value?.ptr))
        }
    var fontWeight: windows.ui.text.FontWeight
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiITextElement_11(ptr, out))
        windows.ui.text.FontWeight.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiITextElement_12(ptr, byValue(s0, 2L)))
        }
    var fontStyle: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextElement_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextElement_14(ptr, value))
        }
    var fontStretch: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextElement_15(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextElement_16(ptr, value))
        }
    var characterSpacing: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextElement_17(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextElement_18(ptr, value))
        }
    var foreground: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextElement_19(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiITextElement_20(ptr, value?.ptr))
        }
    var language: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextElement_21(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiITextElement_22(ptr, h0))
        }
    val contentStart: windows.ui.xaml.documents.TextPointer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextElement_23(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.documents.TextPointer(it) }
    }
    val contentEnd: windows.ui.xaml.documents.TextPointer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextElement_24(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.documents.TextPointer(it) }
    }
    val elementStart: windows.ui.xaml.documents.TextPointer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextElement_25(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.documents.TextPointer(it) }
    }
    val elementEnd: windows.ui.xaml.documents.TextPointer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextElement_26(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.documents.TextPointer(it) }
    }
    fun findName(name: String): Inspectable? = memScoped {
        val h0 = hstringOf(name)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextElement_27(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    var isTextScaleFactorEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITextElement2_6(query(this@TextElement.ptr, guidOf(0xa8076aa8u, 0xf892u, 0x49f6u, 0x8cd289addaf06d2duL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiITextElement2_7(query(this@TextElement.ptr, guidOf(0xa8076aa8u, 0xf892u, 0x49f6u, 0x8cd289addaf06d2duL)), (if (value) 1 else 0).toUByte()))
        }
    var allowFocusOnInteraction: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITextElement3_6(query(this@TextElement.ptr, guidOf(0xd1db340fu, 0x1bc4u, 0x4ca8u, 0xbcf7770bff9b27abuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiITextElement3_7(query(this@TextElement.ptr, guidOf(0xd1db340fu, 0x1bc4u, 0x4ca8u, 0xbcf7770bff9b27abuL)), (if (value) 1 else 0).toUByte()))
        }
    var accessKey: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextElement3_8(query(this@TextElement.ptr, guidOf(0xd1db340fu, 0x1bc4u, 0x4ca8u, 0xbcf7770bff9b27abuL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiITextElement3_9(query(this@TextElement.ptr, guidOf(0xd1db340fu, 0x1bc4u, 0x4ca8u, 0xbcf7770bff9b27abuL)), h0))
        }
    var exitDisplayModeOnAccessKeyInvoked: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITextElement3_10(query(this@TextElement.ptr, guidOf(0xd1db340fu, 0x1bc4u, 0x4ca8u, 0xbcf7770bff9b27abuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiITextElement3_11(query(this@TextElement.ptr, guidOf(0xd1db340fu, 0x1bc4u, 0x4ca8u, 0xbcf7770bff9b27abuL)), (if (value) 1 else 0).toUByte()))
        }
    var textDecorations: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiITextElement4_6(query(this@TextElement.ptr, guidOf(0xb196e222u, 0xca0eu, 0x48a9u, 0x83bc36ce50566ac7uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextElement4_7(query(this@TextElement.ptr, guidOf(0xb196e222u, 0xca0eu, 0x48a9u, 0x83bc36ce50566ac7uL)), value))
        }
    var isAccessKeyScope: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITextElement4_8(query(this@TextElement.ptr, guidOf(0xb196e222u, 0xca0eu, 0x48a9u, 0x83bc36ce50566ac7uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiITextElement4_9(query(this@TextElement.ptr, guidOf(0xb196e222u, 0xca0eu, 0x48a9u, 0x83bc36ce50566ac7uL)), (if (value) 1 else 0).toUByte()))
        }
    var accessKeyScopeOwner: windows.ui.xaml.DependencyObject?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextElement4_10(query(this@TextElement.ptr, guidOf(0xb196e222u, 0xca0eu, 0x48a9u, 0x83bc36ce50566ac7uL)), out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
        set(value) = memScoped {
            checkHresult(abiITextElement4_11(query(this@TextElement.ptr, guidOf(0xb196e222u, 0xca0eu, 0x48a9u, 0x83bc36ce50566ac7uL)), value?.ptr))
        }
    var keyTipPlacementMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextElement4_12(query(this@TextElement.ptr, guidOf(0xb196e222u, 0xca0eu, 0x48a9u, 0x83bc36ce50566ac7uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextElement4_13(query(this@TextElement.ptr, guidOf(0xb196e222u, 0xca0eu, 0x48a9u, 0x83bc36ce50566ac7uL)), value))
        }
    var keyTipHorizontalOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiITextElement4_14(query(this@TextElement.ptr, guidOf(0xb196e222u, 0xca0eu, 0x48a9u, 0x83bc36ce50566ac7uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextElement4_15(query(this@TextElement.ptr, guidOf(0xb196e222u, 0xca0eu, 0x48a9u, 0x83bc36ce50566ac7uL)), value))
        }
    var keyTipVerticalOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiITextElement4_16(query(this@TextElement.ptr, guidOf(0xb196e222u, 0xca0eu, 0x48a9u, 0x83bc36ce50566ac7uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextElement4_17(query(this@TextElement.ptr, guidOf(0xb196e222u, 0xca0eu, 0x48a9u, 0x83bc36ce50566ac7uL)), value))
        }
    fun onAccessKeyDisplayRequested(handler: (windows.ui.xaml.documents.TextElement?, windows.ui.xaml.input.AccessKeyDisplayRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@TextElement.ptr, guidOf(0xb196e222u, 0xca0eu, 0x48a9u, 0x83bc36ce50566ac7uL)), 18, 19, delegate2(guidOf(0x39ad7708u, 0x254eu, 0x560au, 0x9e2e73b1db31f935uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.documents.TextElement(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.AccessKeyDisplayRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onAccessKeyDisplayDismissed(handler: (windows.ui.xaml.documents.TextElement?, windows.ui.xaml.input.AccessKeyDisplayDismissedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@TextElement.ptr, guidOf(0xb196e222u, 0xca0eu, 0x48a9u, 0x83bc36ce50566ac7uL)), 20, 21, delegate2(guidOf(0xa8c9544bu, 0x7078u, 0x5316u, 0xbeb6d9ec916ab88auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.documents.TextElement(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.AccessKeyDisplayDismissedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onAccessKeyInvoked(handler: (windows.ui.xaml.documents.TextElement?, windows.ui.xaml.input.AccessKeyInvokedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@TextElement.ptr, guidOf(0xb196e222u, 0xca0eu, 0x48a9u, 0x83bc36ce50566ac7uL)), 22, 23, delegate2(guidOf(0xa72c6b01u, 0x2e3cu, 0x57b5u, 0x9ec4948f6c6d930auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.documents.TextElement(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.AccessKeyInvokedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var xamlRoot: windows.ui.xaml.XamlRoot?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextElement5_6(query(this@TextElement.ptr, guidOf(0xbd9552f3u, 0x540du, 0x58bfu, 0xb6a807556aeda2eauL)), out.ptr))
        out.value?.let { windows.ui.xaml.XamlRoot(it) }
    }
        set(value) = memScoped {
            checkHresult(abiITextElement5_7(query(this@TextElement.ptr, guidOf(0xbd9552f3u, 0x540du, 0x58bfu, 0xb6a807556aeda2eauL)), value?.ptr))
        }
    fun onDisconnectVisualChildren(): Unit = memScoped {
        checkHresult(abiITextElementOverrides_6(query(this@TextElement.ptr, guidOf(0xce21ee7u, 0x4f76u, 0x4dd9u, 0xbf91163beccf84bcuL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe83b0062u, 0xd776u, 0x4f92u, 0xbaea40e77d4791d5uL)
        val isTextScaleFactorEnabledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextElementStatics2_6(factory("Windows.UI.Xaml.Documents.TextElement", guidOf(0x164297b2u, 0x982bu, 0x49e1u, 0x8c03ca43bc4d5b6duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val textDecorationsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextElementStatics4_6(factory("Windows.UI.Xaml.Documents.TextElement", guidOf(0xfd8f641eu, 0x6b12u, 0x40d5u, 0xb6efd1bd12ac9066uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isAccessKeyScopeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextElementStatics4_7(factory("Windows.UI.Xaml.Documents.TextElement", guidOf(0xfd8f641eu, 0x6b12u, 0x40d5u, 0xb6efd1bd12ac9066uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val accessKeyScopeOwnerProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextElementStatics4_8(factory("Windows.UI.Xaml.Documents.TextElement", guidOf(0xfd8f641eu, 0x6b12u, 0x40d5u, 0xb6efd1bd12ac9066uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val keyTipPlacementModeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextElementStatics4_9(factory("Windows.UI.Xaml.Documents.TextElement", guidOf(0xfd8f641eu, 0x6b12u, 0x40d5u, 0xb6efd1bd12ac9066uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val keyTipHorizontalOffsetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextElementStatics4_10(factory("Windows.UI.Xaml.Documents.TextElement", guidOf(0xfd8f641eu, 0x6b12u, 0x40d5u, 0xb6efd1bd12ac9066uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val keyTipVerticalOffsetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextElementStatics4_11(factory("Windows.UI.Xaml.Documents.TextElement", guidOf(0xfd8f641eu, 0x6b12u, 0x40d5u, 0xb6efd1bd12ac9066uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val allowFocusOnInteractionProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextElementStatics3_6(factory("Windows.UI.Xaml.Documents.TextElement", guidOf(0xcfefcfafu, 0xfa1u, 0x45ecu, 0x9a4e9b33664dc8b1uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val accessKeyProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextElementStatics3_7(factory("Windows.UI.Xaml.Documents.TextElement", guidOf(0xcfefcfafu, 0xfa1u, 0x45ecu, 0x9a4e9b33664dc8b1uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val exitDisplayModeOnAccessKeyInvokedProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextElementStatics3_8(factory("Windows.UI.Xaml.Documents.TextElement", guidOf(0xcfefcfafu, 0xfa1u, 0x45ecu, 0x9a4e9b33664dc8b1uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val fontSizeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextElementStatics_6(factory("Windows.UI.Xaml.Documents.TextElement", guidOf(0xa2f9b98u, 0x6c03u, 0x4470u, 0xa79b3298a10482ceuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val fontFamilyProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextElementStatics_7(factory("Windows.UI.Xaml.Documents.TextElement", guidOf(0xa2f9b98u, 0x6c03u, 0x4470u, 0xa79b3298a10482ceuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val fontWeightProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextElementStatics_8(factory("Windows.UI.Xaml.Documents.TextElement", guidOf(0xa2f9b98u, 0x6c03u, 0x4470u, 0xa79b3298a10482ceuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val fontStyleProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextElementStatics_9(factory("Windows.UI.Xaml.Documents.TextElement", guidOf(0xa2f9b98u, 0x6c03u, 0x4470u, 0xa79b3298a10482ceuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val fontStretchProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextElementStatics_10(factory("Windows.UI.Xaml.Documents.TextElement", guidOf(0xa2f9b98u, 0x6c03u, 0x4470u, 0xa79b3298a10482ceuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val characterSpacingProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextElementStatics_11(factory("Windows.UI.Xaml.Documents.TextElement", guidOf(0xa2f9b98u, 0x6c03u, 0x4470u, 0xa79b3298a10482ceuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val foregroundProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextElementStatics_12(factory("Windows.UI.Xaml.Documents.TextElement", guidOf(0xa2f9b98u, 0x6c03u, 0x4470u, 0xa79b3298a10482ceuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val languageProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextElementStatics_13(factory("Windows.UI.Xaml.Documents.TextElement", guidOf(0xa2f9b98u, 0x6c03u, 0x4470u, 0xa79b3298a10482ceuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

val IID_IVector_TextRange: CValue<GUID> get() = guidOf(0xee9d4cdau, 0x750u, 0x5c1fu, 0x93aa59add8c1421buL)

data class TextRange(val startIndex: Int, val length: Int) {
    fun write(memory: COpaquePointer) {
        fieldAt<IntVar>(memory, 0L).value = startIndex
        fieldAt<IntVar>(memory, 4L).value = length
    }

    companion object {
        fun read(memory: COpaquePointer): TextRange = TextRange(fieldAt<IntVar>(memory, 0L).value, fieldAt<IntVar>(memory, 4L).value)
    }
}

val IID_IVectorView_TextRange: CValue<GUID> get() = guidOf(0xc824d1d0u, 0x771au, 0x5123u, 0x90cc52281f0f287auL)

class IVectorView_TextRange(ptr: COpaquePointer) : ComVector<windows.ui.xaml.documents.TextRange>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.documents.TextRange = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVectorView_1_6_30100(ptr, index, out))
        windows.ui.xaml.documents.TextRange.read(out)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_30101(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc824d1d0u, 0x771au, 0x5123u, 0x90cc52281f0f287auL)
    }
}

private fun abiIVector_1_10_30308(self: COpaquePointer?, a0: UInt, a1: Long): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_11_30309(self: COpaquePointer?, a0: UInt, a1: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_13_30310(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class IVector_TextRange(ptr: COpaquePointer) : ComVector<windows.ui.xaml.documents.TextRange>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.documents.TextRange = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVector_1_6_30098(ptr, index, out))
        windows.ui.xaml.documents.TextRange.read(out)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_30099(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.documents.IVectorView_TextRange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_30102(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.documents.IVectorView_TextRange(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.documents.TextRange): Unit = memScoped {
        val s1 = allocArray<LongVar>(1)
        value0.write(s1)
        checkHresult(abiIVector_1_10_30308(ptr, index, byValue(s1, 8L)))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.documents.TextRange): Unit = memScoped {
        val s1 = allocArray<LongVar>(1)
        value0.write(s1)
        checkHresult(abiIVector_1_11_30309(ptr, index, byValue(s1, 8L)))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_30105(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.documents.TextRange): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        value0.write(s0)
        checkHresult(abiIVector_1_13_30310(ptr, byValue(s0, 8L)))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_30107(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_30108(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee9d4cdau, 0x750u, 0x5c1fu, 0x93aa59add8c1421buL)
    }
}

private fun abiITextHighlighter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextHighlighter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextHighlighter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextHighlighter_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextHighlighter_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextHighlighterStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextHighlighterStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TextHighlighter(ptr: COpaquePointer) : Inspectable(ptr) {
    val ranges: windows.ui.xaml.documents.IVector_TextRange? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextHighlighter_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.documents.IVector_TextRange(it) }
    }
    var foreground: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextHighlighter_7(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiITextHighlighter_8(ptr, value?.ptr))
        }
    var background: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextHighlighter_9(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiITextHighlighter_10(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xba6cb54bu, 0x7d75u, 0x4535u, 0xb30da81a00b637a4uL)
        val foregroundProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextHighlighterStatics_6(factory("Windows.UI.Xaml.Documents.TextHighlighter", guidOf(0xb3b009c4u, 0x3a7eu, 0x49ccu, 0xab8429c405488765uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val backgroundProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextHighlighterStatics_7(factory("Windows.UI.Xaml.Documents.TextHighlighter", guidOf(0xb3b009c4u, 0x3a7eu, 0x49ccu, 0xab8429c405488765uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

class TextHighlighterBase(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd957601au, 0x5f0du, 0x4cdfu, 0x975897e0eb95c8fauL)
    }
}

private fun abiITextPointer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPointer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPointer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPointer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPointer_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextPointer_11(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class TextPointer(ptr: COpaquePointer) : Inspectable(ptr) {
    val parent: windows.ui.xaml.DependencyObject? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextPointer_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
    val visualParent: windows.ui.xaml.FrameworkElement? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextPointer_7(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.FrameworkElement(it) }
    }
    val logicalDirection: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextPointer_8(ptr, out.ptr))
        out.value
    }
    val offset: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextPointer_9(ptr, out.ptr))
        out.value
    }
    fun getCharacterRect(direction: Int): windows.foundation.Rect = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiITextPointer_10(ptr, direction, out))
        windows.foundation.Rect.read(out)
    }
    fun getPositionAtOffset(offset: Int, direction: Int): windows.ui.xaml.documents.TextPointer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextPointer_11(ptr, offset, direction, out.ptr))
        out.value?.let { windows.ui.xaml.documents.TextPointer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac687aa1u, 0x6a41u, 0x43ffu, 0x851e45348aa2cf7buL)
    }
}

private fun abiITypographyStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiITypographyStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_14(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiITypographyStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_17(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiITypographyStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_20(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_23(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_26(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_29(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_32(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiITypographyStatics_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_34(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_35(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 35).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiITypographyStatics_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_37(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_38(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 38).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_40(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_41(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 41).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiITypographyStatics_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_43(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_44(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 44).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_46(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_47(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 47).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_49(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_50(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 50).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_52(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_53(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 53).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_54(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_55(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_56(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 56).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_58(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_59(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 59).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_60(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_61(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_62(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 62).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_63(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 63).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_64(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 64).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_65(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 65).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_66(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 66).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_67(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 67).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_68(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 68).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_69(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 69).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_70(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 70).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_71(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 71).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_72(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 72).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_73(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 73).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_74(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 74).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_75(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 75).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_76(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 76).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_77(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 77).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_78(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 78).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_79(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 79).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_80(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 80).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_81(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 81).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_82(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 82).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_83(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 83).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_84(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 84).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_85(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 85).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_86(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 86).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_87(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 87).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_88(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 88).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_89(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 89).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_90(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 90).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_91(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 91).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_92(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 92).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_93(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 93).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_94(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 94).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_95(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 95).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_96(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 96).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_97(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 97).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_98(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 98).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_99(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 99).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_100(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 100).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_101(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 101).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_102(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 102).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_103(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 103).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_104(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 104).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiITypographyStatics_105(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 105).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_106(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 106).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_107(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 107).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_108(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 108).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_109(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 109).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_110(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 110).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_111(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 111).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_112(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 112).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_113(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 113).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_114(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 114).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_115(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 115).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_116(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 116).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_117(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 117).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_118(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 118).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_119(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 119).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiITypographyStatics_120(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 120).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_121(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 121).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_122(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 122).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiITypographyStatics_123(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 123).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_124(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 124).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_125(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 125).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiITypographyStatics_126(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 126).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_127(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 127).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_128(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 128).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_129(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 129).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_130(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 130).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_131(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 131).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITypographyStatics_132(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 132).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITypographyStatics_133(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 133).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITypographyStatics_134(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 134).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

class Typography(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x866f65d5u, 0xea97u, 0x42abu, 0x92889c01aebc7a97uL)
        val annotationAlternatesProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_6(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getAnnotationAlternates(element: windows.ui.xaml.DependencyObject?): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiITypographyStatics_7(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value
        }
    
        fun setAnnotationAlternates(element: windows.ui.xaml.DependencyObject?, value0: Int): Unit = memScoped {
            checkHresult(abiITypographyStatics_8(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, value0))
            Unit
        }
    
        val eastAsianExpertFormsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_9(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getEastAsianExpertForms(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_10(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setEastAsianExpertForms(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_11(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val eastAsianLanguageProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_12(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getEastAsianLanguage(element: windows.ui.xaml.DependencyObject?): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiITypographyStatics_13(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value
        }
    
        fun setEastAsianLanguage(element: windows.ui.xaml.DependencyObject?, value0: Int): Unit = memScoped {
            checkHresult(abiITypographyStatics_14(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, value0))
            Unit
        }
    
        val eastAsianWidthsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_15(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getEastAsianWidths(element: windows.ui.xaml.DependencyObject?): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiITypographyStatics_16(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value
        }
    
        fun setEastAsianWidths(element: windows.ui.xaml.DependencyObject?, value0: Int): Unit = memScoped {
            checkHresult(abiITypographyStatics_17(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, value0))
            Unit
        }
    
        val standardLigaturesProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_18(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getStandardLigatures(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_19(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setStandardLigatures(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_20(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val contextualLigaturesProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_21(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getContextualLigatures(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_22(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setContextualLigatures(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_23(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val discretionaryLigaturesProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_24(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getDiscretionaryLigatures(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_25(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setDiscretionaryLigatures(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_26(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val historicalLigaturesProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_27(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getHistoricalLigatures(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_28(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setHistoricalLigatures(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_29(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val standardSwashesProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_30(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getStandardSwashes(element: windows.ui.xaml.DependencyObject?): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiITypographyStatics_31(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value
        }
    
        fun setStandardSwashes(element: windows.ui.xaml.DependencyObject?, value0: Int): Unit = memScoped {
            checkHresult(abiITypographyStatics_32(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, value0))
            Unit
        }
    
        val contextualSwashesProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_33(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getContextualSwashes(element: windows.ui.xaml.DependencyObject?): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiITypographyStatics_34(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value
        }
    
        fun setContextualSwashes(element: windows.ui.xaml.DependencyObject?, value0: Int): Unit = memScoped {
            checkHresult(abiITypographyStatics_35(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, value0))
            Unit
        }
    
        val contextualAlternatesProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_36(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getContextualAlternates(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_37(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setContextualAlternates(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_38(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val stylisticAlternatesProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_39(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getStylisticAlternates(element: windows.ui.xaml.DependencyObject?): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiITypographyStatics_40(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value
        }
    
        fun setStylisticAlternates(element: windows.ui.xaml.DependencyObject?, value0: Int): Unit = memScoped {
            checkHresult(abiITypographyStatics_41(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, value0))
            Unit
        }
    
        val stylisticSet1Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_42(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getStylisticSet1(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_43(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setStylisticSet1(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_44(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val stylisticSet2Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_45(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getStylisticSet2(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_46(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setStylisticSet2(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_47(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val stylisticSet3Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_48(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getStylisticSet3(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_49(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setStylisticSet3(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_50(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val stylisticSet4Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_51(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getStylisticSet4(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_52(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setStylisticSet4(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_53(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val stylisticSet5Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_54(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getStylisticSet5(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_55(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setStylisticSet5(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_56(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val stylisticSet6Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_57(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getStylisticSet6(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_58(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setStylisticSet6(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_59(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val stylisticSet7Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_60(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getStylisticSet7(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_61(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setStylisticSet7(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_62(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val stylisticSet8Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_63(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getStylisticSet8(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_64(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setStylisticSet8(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_65(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val stylisticSet9Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_66(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getStylisticSet9(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_67(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setStylisticSet9(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_68(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val stylisticSet10Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_69(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getStylisticSet10(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_70(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setStylisticSet10(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_71(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val stylisticSet11Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_72(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getStylisticSet11(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_73(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setStylisticSet11(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_74(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val stylisticSet12Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_75(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getStylisticSet12(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_76(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setStylisticSet12(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_77(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val stylisticSet13Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_78(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getStylisticSet13(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_79(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setStylisticSet13(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_80(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val stylisticSet14Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_81(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getStylisticSet14(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_82(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setStylisticSet14(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_83(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val stylisticSet15Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_84(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getStylisticSet15(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_85(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setStylisticSet15(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_86(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val stylisticSet16Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_87(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getStylisticSet16(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_88(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setStylisticSet16(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_89(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val stylisticSet17Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_90(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getStylisticSet17(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_91(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setStylisticSet17(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_92(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val stylisticSet18Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_93(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getStylisticSet18(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_94(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setStylisticSet18(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_95(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val stylisticSet19Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_96(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getStylisticSet19(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_97(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setStylisticSet19(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_98(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val stylisticSet20Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_99(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getStylisticSet20(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_100(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setStylisticSet20(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_101(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val capitalsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_102(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getCapitals(element: windows.ui.xaml.DependencyObject?): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiITypographyStatics_103(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value
        }
    
        fun setCapitals(element: windows.ui.xaml.DependencyObject?, value0: Int): Unit = memScoped {
            checkHresult(abiITypographyStatics_104(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, value0))
            Unit
        }
    
        val capitalSpacingProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_105(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getCapitalSpacing(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_106(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setCapitalSpacing(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_107(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val kerningProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_108(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getKerning(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_109(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setKerning(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_110(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val caseSensitiveFormsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_111(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getCaseSensitiveForms(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_112(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setCaseSensitiveForms(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_113(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val historicalFormsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_114(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getHistoricalForms(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_115(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setHistoricalForms(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_116(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val fractionProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_117(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getFraction(element: windows.ui.xaml.DependencyObject?): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiITypographyStatics_118(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value
        }
    
        fun setFraction(element: windows.ui.xaml.DependencyObject?, value0: Int): Unit = memScoped {
            checkHresult(abiITypographyStatics_119(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, value0))
            Unit
        }
    
        val numeralStyleProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_120(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getNumeralStyle(element: windows.ui.xaml.DependencyObject?): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiITypographyStatics_121(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value
        }
    
        fun setNumeralStyle(element: windows.ui.xaml.DependencyObject?, value0: Int): Unit = memScoped {
            checkHresult(abiITypographyStatics_122(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, value0))
            Unit
        }
    
        val numeralAlignmentProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_123(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getNumeralAlignment(element: windows.ui.xaml.DependencyObject?): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiITypographyStatics_124(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value
        }
    
        fun setNumeralAlignment(element: windows.ui.xaml.DependencyObject?, value0: Int): Unit = memScoped {
            checkHresult(abiITypographyStatics_125(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, value0))
            Unit
        }
    
        val slashedZeroProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_126(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getSlashedZero(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_127(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setSlashedZero(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_128(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val mathematicalGreekProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_129(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getMathematicalGreek(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITypographyStatics_130(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setMathematicalGreek(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiITypographyStatics_131(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val variantsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITypographyStatics_132(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getVariants(element: windows.ui.xaml.DependencyObject?): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiITypographyStatics_133(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, out.ptr))
            out.value
        }
    
        fun setVariants(element: windows.ui.xaml.DependencyObject?, value0: Int): Unit = memScoped {
            checkHresult(abiITypographyStatics_134(factory("Windows.UI.Xaml.Documents.Typography", guidOf(0x67b9ec88u, 0x6c57u, 0x4ce0u, 0x95f1d4b9ed632fb4uL)), element?.ptr, value0))
            Unit
        }
    
    }
}

class Underline(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Documents.Underline"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5fa8202u, 0x61c0u, 0x47d7u, 0x93efbc0b577c5f26uL)
    }
}

object UnderlineStyle {
    const val None: Int = 0
    const val Single: Int = 1
}

