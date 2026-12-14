@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.datatransfer.dragdrop.core

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiICoreDragDropManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreDragDropManager_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICoreDragDropManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreDragDropManager(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onTargetRequested(handler: (windows.applicationmodel.datatransfer.dragdrop.core.CoreDragDropManager?, windows.applicationmodel.datatransfer.dragdrop.core.CoreDropOperationTargetRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xa4c3b1c1u, 0xb8adu, 0x58cbu, 0xacc08ef37eae4ed4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.datatransfer.dragdrop.core.CoreDragDropManager(it) }
            val p1 = lent(a1) { windows.applicationmodel.datatransfer.dragdrop.core.CoreDropOperationTargetRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var areConcurrentOperationsEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreDragDropManager_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreDragDropManager_9(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d56d344u, 0x8464u, 0x4fafu, 0xaa4937ea6e2d7bd1uL)
        fun getForCurrentView(): windows.applicationmodel.datatransfer.dragdrop.core.CoreDragDropManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreDragDropManagerStatics_6(factory("Windows.ApplicationModel.DataTransfer.DragDrop.Core.CoreDragDropManager", guidOf(0x9542fdcau, 0xda12u, 0x4c1cu, 0x8d06041db29733c3uL)), out.ptr))
            out.value?.let { windows.applicationmodel.datatransfer.dragdrop.core.CoreDragDropManager(it) }
        }
    
    }
}

private fun abiICoreDragInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreDragInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreDragInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreDragInfo2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreDragInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val data: windows.applicationmodel.datatransfer.DataPackageView? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreDragInfo_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.DataPackageView(it) }
    }
    val modifiers: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICoreDragInfo_7(ptr, out.ptr))
        out.value
    }
    val position: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICoreDragInfo_8(ptr, out))
        windows.foundation.Point.read(out)
    }
    val allowedOperations: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICoreDragInfo2_6(query(this@CoreDragInfo.ptr, guidOf(0xc54691e5u, 0xe6fbu, 0x4d74u, 0xb4b18a3c17f25e9euL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x48353a8bu, 0xcb50u, 0x464eu, 0x9575cd4e3a7ab028uL)
    }
}

private fun abiICoreDragOperation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreDragOperation_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICoreDragOperation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreDragOperation_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiICoreDragOperation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreDragOperation_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IAsyncOperation_DataPackageOperation: CValue<GUID> get() = guidOf(0x8b98aea9u, 0x64f0u, 0x5672u, 0xb30edfd9c2e4f6feuL)

private fun abiICoreDragOperation_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreDragOperation2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreDragOperation2_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class CoreDragOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.DataTransfer.DragDrop.Core.CoreDragOperation"))
    val data: windows.applicationmodel.datatransfer.DataPackage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreDragOperation_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.DataPackage(it) }
    }
    fun setPointerId(pointerId: UInt): Unit = memScoped {
        checkHresult(abiICoreDragOperation_7(ptr, pointerId))
        Unit
    }
    fun setDragUIContentFromSoftwareBitmap(softwareBitmap: windows.graphics.imaging.SoftwareBitmap?): Unit = memScoped {
        checkHresult(abiICoreDragOperation_8(ptr, softwareBitmap?.ptr))
        Unit
    }
    fun setDragUIContentFromSoftwareBitmap(softwareBitmap: windows.graphics.imaging.SoftwareBitmap?, anchorPoint: windows.foundation.Point): Unit = memScoped {
        val s1 = allocArray<LongVar>(1)
        anchorPoint.write(s1)
        checkHresult(abiICoreDragOperation_9(ptr, softwareBitmap?.ptr, byValue(s1, 8L)))
        Unit
    }
    var dragUIContentMode: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICoreDragOperation_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICoreDragOperation_11(ptr, value))
        }
    suspend fun startAsync(): UInt {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreDragOperation_12(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xadd21d46u, 0x17dfu, 0x5a43u, 0xa6853262fce84643uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    var allowedOperations: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICoreDragOperation2_6(query(this@CoreDragOperation.ptr, guidOf(0x824b1e2cu, 0xd99au, 0x4fc3u, 0x85076c182f33b46auL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICoreDragOperation2_7(query(this@CoreDragOperation.ptr, guidOf(0x824b1e2cu, 0xd99au, 0x4fc3u, 0x85076c182f33b46auL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcc06de4fu, 0x6db0u, 0x4e62u, 0xab1ba74a02dc6d85uL)
    }
}

object CoreDragUIContentMode {
    const val Auto: Int = 0
    const val Deferred: Int = 1
}

private fun abiICoreDragUIOverride_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreDragUIOverride_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiICoreDragUIOverride_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreDragUIOverride_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICoreDragUIOverride_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreDragUIOverride_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreDragUIOverride_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreDragUIOverride_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICoreDragUIOverride_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreDragUIOverride_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICoreDragUIOverride_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class CoreDragUIOverride(ptr: COpaquePointer) : Inspectable(ptr) {
    fun setContentFromSoftwareBitmap(softwareBitmap: windows.graphics.imaging.SoftwareBitmap?): Unit = memScoped {
        checkHresult(abiICoreDragUIOverride_6(ptr, softwareBitmap?.ptr))
        Unit
    }
    fun setContentFromSoftwareBitmap(softwareBitmap: windows.graphics.imaging.SoftwareBitmap?, anchorPoint: windows.foundation.Point): Unit = memScoped {
        val s1 = allocArray<LongVar>(1)
        anchorPoint.write(s1)
        checkHresult(abiICoreDragUIOverride_7(ptr, softwareBitmap?.ptr, byValue(s1, 8L)))
        Unit
    }
    var isContentVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreDragUIOverride_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreDragUIOverride_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var caption: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreDragUIOverride_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICoreDragUIOverride_11(ptr, h0))
        }
    var isCaptionVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreDragUIOverride_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreDragUIOverride_13(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isGlyphVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreDragUIOverride_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreDragUIOverride_15(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun clear(): Unit = memScoped {
        checkHresult(abiICoreDragUIOverride_16(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x89a85064u, 0x3389u, 0x4f4fu, 0x88977e8a3ffb3c93uL)
    }
}

private fun abiICoreDropOperationTargetRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreDropOperationTargetRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun setTarget(target: Inspectable?): Unit = memScoped {
        val q0 = target?.let { query(it.ptr, guidOf(0xd9126196u, 0x4c5bu, 0x417du, 0xbb3776381def8db4uL)) }
        checkHresult(abiICoreDropOperationTargetRequestedEventArgs_6(ptr, q0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2aca929au, 0x5e28u, 0x4ea6u, 0x829e29134e665d6duL)
    }
}

private fun abiICoreDropOperationTarget_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICoreDropOperationTarget_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICoreDropOperationTarget_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICoreDropOperationTarget_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ICoreDropOperationTarget(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun enterAsync(dragInfo: windows.applicationmodel.datatransfer.dragdrop.core.CoreDragInfo?, dragUIOverride: windows.applicationmodel.datatransfer.dragdrop.core.CoreDragUIOverride?): UInt {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreDropOperationTarget_6(ptr, dragInfo?.ptr, dragUIOverride?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xadd21d46u, 0x17dfu, 0x5a43u, 0xa6853262fce84643uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun overAsync(dragInfo: windows.applicationmodel.datatransfer.dragdrop.core.CoreDragInfo?, dragUIOverride: windows.applicationmodel.datatransfer.dragdrop.core.CoreDragUIOverride?): UInt {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreDropOperationTarget_7(ptr, dragInfo?.ptr, dragUIOverride?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xadd21d46u, 0x17dfu, 0x5a43u, 0xa6853262fce84643uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun leaveAsync(dragInfo: windows.applicationmodel.datatransfer.dragdrop.core.CoreDragInfo?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreDropOperationTarget_8(ptr, dragInfo?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun dropAsync(dragInfo: windows.applicationmodel.datatransfer.dragdrop.core.CoreDragInfo?): UInt {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreDropOperationTarget_9(ptr, dragInfo?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xadd21d46u, 0x17dfu, 0x5a43u, 0xa6853262fce84643uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd9126196u, 0x4c5bu, 0x417du, 0xbb3776381def8db4uL)
    }
}

