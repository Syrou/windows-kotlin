@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.xaml.interop

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIBindableIterable_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IBindableIterable(ptr: COpaquePointer) : Inspectable(ptr) {
    fun first(): windows.ui.xaml.interop.IBindableIterator? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBindableIterable_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.interop.IBindableIterator(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x36d2c08u, 0xdf29u, 0x41afu, 0x8aa2d774be62ba6fuL)
    }
}

private fun abiIBindableIterator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBindableIterator_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBindableIterator_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IBindableIterator(ptr: COpaquePointer) : Inspectable(ptr) {
    val current: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBindableIterator_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBindableIterator_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBindableIterator_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a1d6c07u, 0x76du, 0x49f2u, 0x8314f52c9c9a8331uL)
    }
}

class IBindableObservableVector(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onVectorChanged(handler: (windows.ui.xaml.interop.IBindableObservableVector?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x624cd4e1u, 0xd007u, 0x43b1u, 0x9c03af4d3e6258c4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.interop.IBindableObservableVector(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe1eb536u, 0x7e7fu, 0x4f90u, 0xac9a474984aae512uL)
    }
}

private fun abiIBindableVector_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIBindableVector_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBindableVector_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBindableVector_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIBindableVector_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIBindableVector_12(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBindableVector_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBindableVector_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBindableVector_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IBindableVector(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getAt(index: UInt): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBindableVector_6(ptr, index, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBindableVector_7(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.interop.IBindableVectorView? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBindableVector_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.interop.IBindableVectorView(it) }
    }
    fun setAt(index: UInt, value0: Inspectable?): Unit = memScoped {
        checkHresult(abiIBindableVector_10(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: Inspectable?): Unit = memScoped {
        checkHresult(abiIBindableVector_11(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIBindableVector_12(ptr, index))
        Unit
    }
    fun append(value0: Inspectable?): Unit = memScoped {
        checkHresult(abiIBindableVector_13(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIBindableVector_14(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIBindableVector_15(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x393de7deu, 0x6fd0u, 0x4c0du, 0xbb7147244a113e93uL)
    }
}

private fun abiIBindableVectorView_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIBindableVectorView_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IBindableVectorView(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getAt(index: UInt): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBindableVectorView_6(ptr, index, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBindableVectorView_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x346dd6e7u, 0x976eu, 0x4bc3u, 0x815dece243bc0f33uL)
    }
}

class INotifyCollectionChanged(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onCollectionChanged(handler: (Inspectable?, windows.ui.xaml.interop.NotifyCollectionChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xca10b37cu, 0xf382u, 0x4591u, 0x85575e24965279b0uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.interop.NotifyCollectionChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28b167d5u, 0x1a31u, 0x465bu, 0x9b25d5c3ae686c40uL)
    }
}

object NotifyCollectionChangedAction {
    const val Add: Int = 0
    const val Remove: Int = 1
    const val Replace: Int = 2
    const val Move: Int = 3
    const val Reset: Int = 4
}

private fun abiINotifyCollectionChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINotifyCollectionChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINotifyCollectionChangedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINotifyCollectionChangedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINotifyCollectionChangedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class NotifyCollectionChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val action: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINotifyCollectionChangedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val newItems: windows.ui.xaml.interop.IBindableVector? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINotifyCollectionChangedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.interop.IBindableVector(it) }
    }
    val oldItems: windows.ui.xaml.interop.IBindableVector? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINotifyCollectionChangedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.interop.IBindableVector(it) }
    }
    val newStartingIndex: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINotifyCollectionChangedEventArgs_9(ptr, out.ptr))
        out.value
    }
    val oldStartingIndex: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINotifyCollectionChangedEventArgs_10(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4cf68d33u, 0xe3f2u, 0x4964u, 0xb85e945b4f7e2f21uL)
    }
}

object TypeKind {
    const val Primitive: Int = 0
    const val Metadata: Int = 1
    const val Custom: Int = 2
}

