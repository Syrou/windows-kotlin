@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.xaml.data

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIBinding_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBinding_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBinding_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBinding_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIBinding_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBinding_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBinding_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBinding_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBinding_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBinding_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBinding_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBinding_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBinding_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBinding_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBinding_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBinding_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBinding2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBinding2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBinding2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBinding2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBinding2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBinding2_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class Binding(ptr: COpaquePointer) : Inspectable(ptr) {
    var path: windows.ui.xaml.PropertyPath?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBinding_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.PropertyPath(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBinding_7(ptr, value?.ptr))
        }
    var mode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBinding_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBinding_9(ptr, value))
        }
    var source: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBinding_10(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBinding_11(ptr, value?.ptr))
        }
    var relativeSource: windows.ui.xaml.data.RelativeSource?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBinding_12(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.data.RelativeSource(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBinding_13(ptr, value?.ptr))
        }
    var elementName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBinding_14(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIBinding_15(ptr, h0))
        }
    var converter: windows.ui.xaml.data.IValueConverter?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBinding_16(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.data.IValueConverter(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xe6f2fef0u, 0x712u, 0x487fu, 0xb313f300b8d79aa1uL)) }
            checkHresult(abiIBinding_17(ptr, q0))
        }
    var converterParameter: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBinding_18(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBinding_19(ptr, value?.ptr))
        }
    var converterLanguage: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBinding_20(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIBinding_21(ptr, h0))
        }
    var fallbackValue: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBinding2_6(query(this@Binding.ptr, guidOf(0x34f96fcbu, 0x406u, 0x48b3u, 0x9e82f333ec4c6910uL)), out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBinding2_7(query(this@Binding.ptr, guidOf(0x34f96fcbu, 0x406u, 0x48b3u, 0x9e82f333ec4c6910uL)), value?.ptr))
        }
    var targetNullValue: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBinding2_8(query(this@Binding.ptr, guidOf(0x34f96fcbu, 0x406u, 0x48b3u, 0x9e82f333ec4c6910uL)), out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBinding2_9(query(this@Binding.ptr, guidOf(0x34f96fcbu, 0x406u, 0x48b3u, 0x9e82f333ec4c6910uL)), value?.ptr))
        }
    var updateSourceTrigger: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBinding2_10(query(this@Binding.ptr, guidOf(0x34f96fcbu, 0x406u, 0x48b3u, 0x9e82f333ec4c6910uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBinding2_11(query(this@Binding.ptr, guidOf(0x34f96fcbu, 0x406u, 0x48b3u, 0x9e82f333ec4c6910uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f7a0c6bu, 0xd00fu, 0x4730u, 0x8c1d48e16c46f9cauL)
    }
}

class BindingBase(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1589a2abu, 0x3d15u, 0x49bcu, 0xa4478a5448e58870uL)
    }
}

private fun abiIBindingExpression_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBindingExpression_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBindingExpression_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class BindingExpression(ptr: COpaquePointer) : Inspectable(ptr) {
    val dataItem: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBindingExpression_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val parentBinding: windows.ui.xaml.data.Binding? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBindingExpression_7(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.data.Binding(it) }
    }
    fun updateSource(): Unit = memScoped {
        checkHresult(abiIBindingExpression_8(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x516a19a5u, 0xc2fdu, 0x4a9eu, 0x9fd39aa42f995a3cuL)
    }
}

class BindingExpressionBase(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfded3154u, 0xe954u, 0x4f67u, 0x8fb66ed79b3a1cb3uL)
    }
}

object BindingMode {
    const val OneWay: Int = 1
    const val OneTime: Int = 2
    const val TwoWay: Int = 3
}

private fun abiIBindingOperationsStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class BindingOperations(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6fffd738u, 0x9839u, 0x419cu, 0xa17a4b3604e1524euL)
        fun setBinding(target: windows.ui.xaml.DependencyObject?, dp: windows.ui.xaml.DependencyProperty?, binding: windows.ui.xaml.data.BindingBase?): Unit = memScoped {
            checkHresult(abiIBindingOperationsStatics_6(factory("Windows.UI.Xaml.Data.BindingOperations", guidOf(0xe155ef73u, 0x95a0u, 0x4aabu, 0x8c7d2a47da073c79uL)), target?.ptr, dp?.ptr, binding?.ptr))
            Unit
        }
    
    }
}

private fun abiICollectionViewSource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICollectionViewSource_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICollectionViewSource_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICollectionViewSource_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICollectionViewSource_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICollectionViewSource_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICollectionViewSource_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICollectionViewSourceStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICollectionViewSourceStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICollectionViewSourceStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICollectionViewSourceStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CollectionViewSource(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Data.CollectionViewSource"))
    var source: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICollectionViewSource_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICollectionViewSource_7(ptr, value?.ptr))
        }
    val view: windows.ui.xaml.data.ICollectionView? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICollectionViewSource_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.data.ICollectionView(it) }
    }
    var isSourceGrouped: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICollectionViewSource_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICollectionViewSource_10(ptr, (if (value) 1 else 0).toUByte()))
        }
    var itemsPath: windows.ui.xaml.PropertyPath?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICollectionViewSource_11(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.PropertyPath(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICollectionViewSource_12(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa66a1146u, 0xd2fbu, 0x4eadu, 0xbe9f3578a466dcfeuL)
        val sourceProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICollectionViewSourceStatics_6(factory("Windows.UI.Xaml.Data.CollectionViewSource", guidOf(0x173a0710u, 0x46afu, 0x4c0cu, 0x818b21b6ef81bf65uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val viewProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICollectionViewSourceStatics_7(factory("Windows.UI.Xaml.Data.CollectionViewSource", guidOf(0x173a0710u, 0x46afu, 0x4c0cu, 0x818b21b6ef81bf65uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isSourceGroupedProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICollectionViewSourceStatics_8(factory("Windows.UI.Xaml.Data.CollectionViewSource", guidOf(0x173a0710u, 0x46afu, 0x4c0cu, 0x818b21b6ef81bf65uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val itemsPathProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICollectionViewSourceStatics_9(factory("Windows.UI.Xaml.Data.CollectionViewSource", guidOf(0x173a0710u, 0x46afu, 0x4c0cu, 0x818b21b6ef81bf65uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiICurrentChangingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrentChangingEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICurrentChangingEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CurrentChangingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var cancel: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICurrentChangingEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICurrentChangingEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    val isCancelable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICurrentChangingEventArgs_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf9891e29u, 0x51ccu, 0x47ddu, 0xa5b935dc4914af69uL)
    }
}

private fun abiICollectionView_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICollectionView_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICollectionView_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICollectionView_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IObservableVector_Object: CValue<GUID> get() = guidOf(0x7b81c56au, 0x985u, 0x518du, 0xbaa90da9ae009f65uL)

class IObservableVector_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onVectorChanged(handler: (windows.ui.xaml.data.IObservableVector_Object?, windows.foundation.collections.IVectorChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xb423a801u, 0xd35eu, 0x56b9u, 0x813b00889536cb98uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.data.IObservableVector_Object(it) }
            val p1 = lent(a1) { windows.foundation.collections.IVectorChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b81c56au, 0x985u, 0x518du, 0xbaa90da9ae009f65uL)
    }
}

private fun abiICollectionView_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICollectionView_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICollectionView_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICollectionView_17(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICollectionView_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICollectionView_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICollectionView_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICollectionView_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_LoadMoreItemsResult: CValue<GUID> get() = guidOf(0xc788089du, 0x37abu, 0x5ba2u, 0xb8655a309acdfc4duL)

private fun abiICollectionView_22(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

data class LoadMoreItemsResult(val count: UInt) {
    fun write(memory: COpaquePointer) {
        fieldAt<UIntVar>(memory, 0L).value = count
    }

    companion object {
        fun read(memory: COpaquePointer): LoadMoreItemsResult = LoadMoreItemsResult(fieldAt<UIntVar>(memory, 0L).value)
    }
}

class ICollectionView(ptr: COpaquePointer) : Inspectable(ptr) {
    val currentItem: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICollectionView_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val currentPosition: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICollectionView_7(ptr, out.ptr))
        out.value
    }
    val isCurrentAfterLast: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICollectionView_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isCurrentBeforeFirst: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICollectionView_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val collectionGroups: windows.ui.xaml.data.IObservableVector_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICollectionView_10(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.data.IObservableVector_Object(it) }
    }
    val hasMoreItems: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICollectionView_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun onCurrentChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCurrentChanging(handler: (Inspectable?, windows.ui.xaml.data.CurrentChangingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xf3888db8u, 0x139fu, 0x4dceu, 0x8dc9f7f1444d1185uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.data.CurrentChangingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun moveCurrentTo(item: Inspectable?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICollectionView_16(ptr, item?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun moveCurrentToPosition(index: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICollectionView_17(ptr, index, out.ptr))
        out.value.toInt() != 0
    }
    fun moveCurrentToFirst(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICollectionView_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun moveCurrentToLast(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICollectionView_19(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun moveCurrentToNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICollectionView_20(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun moveCurrentToPrevious(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICollectionView_21(ptr, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun loadMoreItemsAsync(count: UInt): windows.ui.xaml.data.LoadMoreItemsResult {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICollectionView_22(ptr, count, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x10fb738bu, 0xa63bu, 0x506eu, 0x9ed72eab37915221uL)) { op ->
            memScoped {
                val out = allocArray<LongVar>(1)
                checkHresult(call1(op, 8, address(out)))
                windows.ui.xaml.data.LoadMoreItemsResult.read(out)
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8be8bfe4u, 0xdbefu, 0x44dfu, 0x8126a31a89121ddcuL)
    }
}

private fun abiICollectionViewFactory_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ICollectionViewFactory(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createView(): windows.ui.xaml.data.ICollectionView? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICollectionViewFactory_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.data.ICollectionView(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x34d4aaf4u, 0x8e72u, 0x4950u, 0x9192ecd07d399d0auL)
    }
}

private fun abiICollectionViewGroup_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICollectionViewGroup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ICollectionViewGroup(ptr: COpaquePointer) : Inspectable(ptr) {
    val group: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICollectionViewGroup_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val groupItems: windows.ui.xaml.data.IObservableVector_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICollectionViewGroup_7(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.data.IObservableVector_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e01b9d8u, 0xd7b5u, 0x48b6u, 0xb31c5bb5bdf5f09buL)
    }
}

private fun abiICustomProperty_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICustomProperty_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICustomProperty_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICustomProperty_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICustomProperty_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICustomProperty_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICustomProperty_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ICustomProperty(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICustomProperty_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getValue(target: Inspectable?): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICustomProperty_8(ptr, target?.ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun setValue(target: Inspectable?, value0: Inspectable?): Unit = memScoped {
        checkHresult(abiICustomProperty_9(ptr, target?.ptr, value0?.ptr))
        Unit
    }
    fun getIndexedValue(target: Inspectable?, index: Inspectable?): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICustomProperty_10(ptr, target?.ptr, index?.ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun setIndexedValue(target: Inspectable?, value0: Inspectable?, index: Inspectable?): Unit = memScoped {
        checkHresult(abiICustomProperty_11(ptr, target?.ptr, value0?.ptr, index?.ptr))
        Unit
    }
    val canWrite: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICustomProperty_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canRead: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICustomProperty_13(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30da92c0u, 0x23e8u, 0x42a0u, 0xae7c734a0e5d2782uL)
    }
}

private fun abiICustomPropertyProvider_6_30066(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICustomPropertyProvider_8_30067(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ICustomPropertyProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getCustomProperty(name: String): windows.ui.xaml.data.ICustomProperty? = memScoped {
        val h0 = hstringOf(name)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICustomPropertyProvider_6_30066(ptr, h0, out.ptr))
        out.value?.let { windows.ui.xaml.data.ICustomProperty(it) }
    }
    fun getStringRepresentation(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICustomPropertyProvider_8_30067(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c925755u, 0x3e48u, 0x42b4u, 0x867776372267033fuL)
    }
}

val IID_IVectorView_ItemIndexRange: CValue<GUID> get() = guidOf(0xd0b26b06u, 0x16e8u, 0x5767u, 0xa60bee3e32e43dfbuL)

private fun abiIVectorView_1_6_30068(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_30069(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_ItemIndexRange(ptr: COpaquePointer) : ComVector<windows.ui.xaml.data.ItemIndexRange?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.data.ItemIndexRange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_30068(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.data.ItemIndexRange(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_30069(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd0b26b06u, 0x16e8u, 0x5767u, 0xa60bee3e32e43dfbuL)
    }
}

private fun abiIItemsRangeInfo_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IItemsRangeInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    fun rangesChanged(visibleRange: windows.ui.xaml.data.ItemIndexRange?, trackedItems: Inspectable?): Unit = memScoped {
        val q1 = trackedItems?.let { query(it.ptr, guidOf(0xd0b26b06u, 0x16e8u, 0x5767u, 0xa60bee3e32e43dfbuL)) }
        checkHresult(abiIItemsRangeInfo_6(ptr, visibleRange?.ptr, q1))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf05f5665u, 0x71fdu, 0x45a2u, 0xbe13a081d294a68duL)
    }
}

class INotifyPropertyChanged(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onPropertyChanged(handler: (Inspectable?, windows.ui.xaml.data.PropertyChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x50f19c16u, 0xa22u, 0x4d8eu, 0xa0891ea9951657d2uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.data.PropertyChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf75d69cu, 0xf2f4u, 0x486bu, 0xb302bb4c09baebfauL)
    }
}

private fun abiISelectionInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelectionInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelectionInfo_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISelectionInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ISelectionInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    fun selectRange(itemIndexRange: windows.ui.xaml.data.ItemIndexRange?): Unit = memScoped {
        checkHresult(abiISelectionInfo_6(ptr, itemIndexRange?.ptr))
        Unit
    }
    fun deselectRange(itemIndexRange: windows.ui.xaml.data.ItemIndexRange?): Unit = memScoped {
        checkHresult(abiISelectionInfo_7(ptr, itemIndexRange?.ptr))
        Unit
    }
    fun isSelected(index: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISelectionInfo_8(ptr, index, out.ptr))
        out.value.toInt() != 0
    }
    fun getSelectedRanges(): windows.ui.xaml.data.IVectorView_ItemIndexRange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISelectionInfo_9(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.data.IVectorView_ItemIndexRange(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e12ca86u, 0xe1edu, 0x4245u, 0xbe49207e42aec524uL)
    }
}

private fun abiISupportIncrementalLoading_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiISupportIncrementalLoading_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ISupportIncrementalLoading(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun loadMoreItemsAsync(count: UInt): windows.ui.xaml.data.LoadMoreItemsResult {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISupportIncrementalLoading_6(ptr, count, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x10fb738bu, 0xa63bu, 0x506eu, 0x9ed72eab37915221uL)) { op ->
            memScoped {
                val out = allocArray<LongVar>(1)
                checkHresult(call1(op, 8, address(out)))
                windows.ui.xaml.data.LoadMoreItemsResult.read(out)
            }
        }
    }
    val hasMoreItems: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISupportIncrementalLoading_7(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7f5ee992u, 0x7694u, 0x4e6cu, 0xa51be34bf43de743uL)
    }
}

class IValueConverter(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6f2fef0u, 0x712u, 0x487fu, 0xb313f300b8d79aa1uL)
    }
}

private fun abiIItemIndexRange_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIItemIndexRange_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIItemIndexRange_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ItemIndexRange(ptr: COpaquePointer) : Inspectable(ptr) {
    val firstIndex: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIItemIndexRange_6(ptr, out.ptr))
        out.value
    }
    val length: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIItemIndexRange_7(ptr, out.ptr))
        out.value
    }
    val lastIndex: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIItemIndexRange_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x83b834beu, 0x583u, 0x4a26u, 0x9b648bf4a2f65704uL)
    }
}

private fun abiIPropertyChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PropertyChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val propertyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPropertyChangedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f33a9a0u, 0x5cf4u, 0x47a4u, 0xb16fd7faaf17457euL)
    }
}

private fun abiIRelativeSource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRelativeSource_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class RelativeSource(ptr: COpaquePointer) : Inspectable(ptr) {
    var mode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRelativeSource_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRelativeSource_7(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2397ce84u, 0x2822u, 0x483au, 0xb499d0f031e06c6buL)
    }
}

object RelativeSourceMode {
    const val None: Int = 0
    const val TemplatedParent: Int = 1
    const val Self: Int = 2
}

object UpdateSourceTrigger {
    const val Default: Int = 0
    const val PropertyChanged: Int = 1
    const val Explicit: Int = 2
    const val LostFocus: Int = 3
}

