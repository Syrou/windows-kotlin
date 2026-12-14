@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.graphics.printing3d

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIPrint3DManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIPrint3DManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Print3DManager(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onTaskRequested(handler: (windows.graphics.printing3d.Print3DManager?, windows.graphics.printing3d.Print3DTaskRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x77c464a3u, 0xa7c6u, 0x5512u, 0x9859412db3f66ac4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.printing3d.Print3DManager(it) }
            val p1 = lent(a1) { windows.graphics.printing3d.Print3DTaskRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d2fcb0au, 0x7366u, 0x4971u, 0x8bd517c4e3e8c6c0uL)
        fun getForCurrentView(): windows.graphics.printing3d.Print3DManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrint3DManagerStatics_6(factory("Windows.Graphics.Printing3D.Print3DManager", guidOf(0xef1cafeu, 0xa9adu, 0x4c08u, 0xa9171d1f863eabcbuL)), out.ptr))
            out.value?.let { windows.graphics.printing3d.Print3DManager(it) }
        }
    
        suspend fun showPrintUIAsync(): Boolean {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPrint3DManagerStatics_7(factory("Windows.Graphics.Printing3D.Print3DManager", guidOf(0xef1cafeu, 0xa9adu, 0x4c08u, 0xa9171d1f863eabcbuL)), out.ptr))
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
    
    }
}

private fun abiIPrint3DTask_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Print3DTask(ptr: COpaquePointer) : Inspectable(ptr) {
    val source: windows.graphics.printing3d.Printing3D3MFPackage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrint3DTask_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3D3MFPackage(it) }
    }
    fun onSubmitting(handler: (windows.graphics.printing3d.Print3DTask?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0xc0081611u, 0x7485u, 0x58a8u, 0x88be82e712d8c1bauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.printing3d.Print3DTask(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCompleted(handler: (windows.graphics.printing3d.Print3DTask?, windows.graphics.printing3d.Print3DTaskCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xbccf7095u, 0xbc8eu, 0x5ff5u, 0x83c0d5691e0aa24duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.printing3d.Print3DTask(it) }
            val p1 = lent(a1) { windows.graphics.printing3d.Print3DTaskCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSourceChanged(handler: (windows.graphics.printing3d.Print3DTask?, windows.graphics.printing3d.Print3DTaskSourceChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0x58d36055u, 0x241u, 0x555du, 0xaf7b9f05e5daa412uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.printing3d.Print3DTask(it) }
            val p1 = lent(a1) { windows.graphics.printing3d.Print3DTaskSourceChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ce3d080u, 0x2118u, 0x4c28u, 0x80def426d70191aeuL)
    }
}

private fun abiIPrint3DTaskCompletedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrint3DTaskCompletedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Print3DTaskCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val completion: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrint3DTaskCompletedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val extendedStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrint3DTaskCompletedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcc1914afu, 0x2614u, 0x4f1du, 0xacccd6fc4fda5455uL)
    }
}

object Print3DTaskCompletion {
    const val Abandoned: Int = 0
    const val Canceled: Int = 1
    const val Failed: Int = 2
    const val Slicing: Int = 3
    const val Submitted: Int = 4
}

object Print3DTaskDetail {
    const val Unknown: Int = 0
    const val ModelExceedsPrintBed: Int = 1
    const val UploadFailed: Int = 2
    const val InvalidMaterialSelection: Int = 3
    const val InvalidModel: Int = 4
    const val ModelNotManifold: Int = 5
    const val InvalidPrintTicket: Int = 6
}

private fun abiIPrint3DTaskRequest_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class Print3DTaskRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createTask(title: String, printerId: String, handler0: (windows.graphics.printing3d.Print3DTaskSourceRequestedArgs?) -> Unit): windows.graphics.printing3d.Print3DTask? = memScoped {
        val h0 = hstringOf(title)
        val h1 = hstringOf(printerId)
        val d2 = delegate1(guidOf(0xe9175e70u, 0xc917u, 0x46deu, 0xbb51d9a94db3711fuL)) { a0 ->
            val p0 = lent(a0) { windows.graphics.printing3d.Print3DTaskSourceRequestedArgs(it) }
            handler0(p0)
            p0?.release()
        }
        defer { releaseRef(d2) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrint3DTaskRequest_6(ptr, h0, h1, d2, out.ptr))
        out.value?.let { windows.graphics.printing3d.Print3DTask(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2595c46fu, 0x2245u, 0x4c5au, 0x87310d604dc6bc3cuL)
    }
}

private fun abiIPrint3DTaskRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Print3DTaskRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.graphics.printing3d.Print3DTaskRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrint3DTaskRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.Print3DTaskRequest(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x150cb77fu, 0x18c5u, 0x40d7u, 0x9f40fab3096e05a9uL)
    }
}

private fun abiIPrint3DTaskSourceChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Print3DTaskSourceChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val source: windows.graphics.printing3d.Printing3D3MFPackage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrint3DTaskSourceChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3D3MFPackage(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5bcd34afu, 0x24e9u, 0x4c10u, 0x8d0714c346ba3fcfuL)
    }
}

private fun abiIPrint3DTaskSourceRequestedArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Print3DTaskSourceRequestedArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun setSource(source: windows.graphics.printing3d.Printing3D3MFPackage?): Unit = memScoped {
        checkHresult(abiIPrint3DTaskSourceRequestedArgs_6(ptr, source?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc77c9abau, 0x24afu, 0x424du, 0xa3bf92250c355602uL)
    }
}

val IID_IAsyncOperation_IRandomAccessStream: CValue<GUID> get() = guidOf(0x430ececeu, 0x1418u, 0x5d19u, 0x81b25ddb381603ccuL)

private fun abiIPrinting3D3MFPackage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3D3MFPackage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3D3MFPackage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3D3MFPackage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3D3MFPackage_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3D3MFPackage_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3D3MFPackage_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_Printing3DTextureResource: CValue<GUID> get() = guidOf(0x120948c9u, 0xaaa5u, 0x5ee5u, 0xa1333215d0561404uL)

private fun abiIVector_1_6_10900(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_10901(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Printing3DTextureResource: CValue<GUID> get() = guidOf(0xa4964cdu, 0xd387u, 0x5d71u, 0xa71d4f0a55b9b689uL)

private fun abiIVectorView_1_6_10902(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_10903(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_Printing3DTextureResource(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DTextureResource?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DTextureResource? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10902(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DTextureResource(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10903(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4964cdu, 0xd387u, 0x5d71u, 0xa71d4f0a55b9b689uL)
    }
}

private fun abiIVector_1_8_10904(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_10905(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_10906(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_10907(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_10908(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_10909(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_10910(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_Printing3DTextureResource(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DTextureResource?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DTextureResource? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_10900(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DTextureResource(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_10901(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.graphics.printing3d.IVectorView_Printing3DTextureResource? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_10904(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVectorView_Printing3DTextureResource(it) }
    }
    operator fun set(index: UInt, value0: windows.graphics.printing3d.Printing3DTextureResource?): Unit = memScoped {
        checkHresult(abiIVector_1_10_10905(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.graphics.printing3d.Printing3DTextureResource?): Unit = memScoped {
        checkHresult(abiIVector_1_11_10906(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_10907(ptr, index))
        Unit
    }
    fun append(value0: windows.graphics.printing3d.Printing3DTextureResource?): Unit = memScoped {
        checkHresult(abiIVector_1_13_10908(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_10909(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_10910(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x120948c9u, 0xaaa5u, 0x5ee5u, 0xa1333215d0561404uL)
    }
}

private fun abiIPrinting3D3MFPackage_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Printing3DModel: CValue<GUID> get() = guidOf(0x1b27900bu, 0x10d5u, 0x53ffu, 0x9a344b31f31582b0uL)

private fun abiIPrinting3D3MFPackage_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrinting3D3MFPackage_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrinting3D3MFPackage2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3D3MFPackage2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

val IID_IAsyncOperation_Printing3D3MFPackage: CValue<GUID> get() = guidOf(0x6cf2eb38u, 0xe068u, 0x5558u, 0x94b00161192c5f19uL)

private fun abiIPrinting3D3MFPackageStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class Printing3D3MFPackage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Graphics.Printing3D.Printing3D3MFPackage"))
    suspend fun saveAsync(): windows.storage.streams.IRandomAccessStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrinting3D3MFPackage_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x398c4183u, 0x793du, 0x5b00u, 0x819b4aef92485e94uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
            }
        }
    }
    var printTicket: windows.storage.streams.IRandomAccessStream?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3D3MFPackage_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiIPrinting3D3MFPackage_8(ptr, q0))
        }
    var modelPart: windows.storage.streams.IRandomAccessStream?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3D3MFPackage_9(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiIPrinting3D3MFPackage_10(ptr, q0))
        }
    var thumbnail: windows.graphics.printing3d.Printing3DTextureResource?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3D3MFPackage_11(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DTextureResource(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPrinting3D3MFPackage_12(ptr, value?.ptr))
        }
    val textures: windows.graphics.printing3d.IVector_Printing3DTextureResource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3D3MFPackage_13(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVector_Printing3DTextureResource(it) }
    }
    suspend fun loadModelFromPackageAsync(value0: Inspectable?): windows.graphics.printing3d.Printing3DModel? {
        val operation = memScoped {
            val q0 = value0?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrinting3D3MFPackage_14(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x26f4d34cu, 0xa11du, 0x5b09u, 0x9908ade8b1b13555uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.printing3d.Printing3DModel(it) }
            }
        }
    }
    suspend fun saveModelToPackageAsync(value0: windows.graphics.printing3d.Printing3DModel?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrinting3D3MFPackage_15(ptr, value0?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    var compression: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrinting3D3MFPackage2_6(query(this@Printing3D3MFPackage.ptr, guidOf(0x965c7ac4u, 0x93cbu, 0x4430u, 0x92b8789cd454f883uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrinting3D3MFPackage2_7(query(this@Printing3D3MFPackage.ptr, guidOf(0x965c7ac4u, 0x93cbu, 0x4430u, 0x92b8789cd454f883uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf64dd5c8u, 0x2ab7u, 0x45a9u, 0xa1b7267e948d5b18uL)
        suspend fun loadAsync(value0: Inspectable?): windows.graphics.printing3d.Printing3D3MFPackage? {
            val operation = memScoped {
                val q0 = value0?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPrinting3D3MFPackageStatics_6(factory("Windows.Graphics.Printing3D.Printing3D3MFPackage", guidOf(0x7058d9afu, 0x7a9au, 0x4787u, 0xb817f6f459214823uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x28b6b208u, 0x85a7u, 0x53f1u, 0x83ae577a7de66a9buL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.graphics.printing3d.Printing3D3MFPackage(it) }
                }
            }
        }
    
    }
}

private fun abiIPrinting3DBaseMaterial_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DBaseMaterial_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DBaseMaterial_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DBaseMaterial_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DBaseMaterialStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DBaseMaterialStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Printing3DBaseMaterial(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Graphics.Printing3D.Printing3DBaseMaterial"))
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DBaseMaterial_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrinting3DBaseMaterial_7(ptr, h0))
        }
    var color: windows.graphics.printing3d.Printing3DColorMaterial?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DBaseMaterial_8(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DColorMaterial(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPrinting3DBaseMaterial_9(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd0f0e743u, 0xc50cu, 0x4bcbu, 0x9d04fc16adcea2c9uL)
        val abs: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrinting3DBaseMaterialStatics_6(factory("Windows.Graphics.Printing3D.Printing3DBaseMaterial", guidOf(0x815a47bcu, 0x374au, 0x476du, 0xbe923ecfd1cb9776uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val pla: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrinting3DBaseMaterialStatics_7(factory("Windows.Graphics.Printing3D.Printing3DBaseMaterial", guidOf(0x815a47bcu, 0x374au, 0x476du, 0xbe923ecfd1cb9776uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

val IID_IVector_Printing3DBaseMaterial: CValue<GUID> get() = guidOf(0x6a5aa59fu, 0xfe10u, 0x517bu, 0xb1a9c685ecce1644uL)

val IID_IVectorView_Printing3DBaseMaterial: CValue<GUID> get() = guidOf(0xccc6f0a2u, 0x4dd9u, 0x550du, 0x8578330e138ada07uL)

class IVectorView_Printing3DBaseMaterial(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DBaseMaterial?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DBaseMaterial? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10902(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DBaseMaterial(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10903(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xccc6f0a2u, 0x4dd9u, 0x550du, 0x8578330e138ada07uL)
    }
}

class IVector_Printing3DBaseMaterial(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DBaseMaterial?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DBaseMaterial? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_10900(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DBaseMaterial(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_10901(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.graphics.printing3d.IVectorView_Printing3DBaseMaterial? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_10904(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVectorView_Printing3DBaseMaterial(it) }
    }
    operator fun set(index: UInt, value0: windows.graphics.printing3d.Printing3DBaseMaterial?): Unit = memScoped {
        checkHresult(abiIVector_1_10_10905(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.graphics.printing3d.Printing3DBaseMaterial?): Unit = memScoped {
        checkHresult(abiIVector_1_11_10906(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_10907(ptr, index))
        Unit
    }
    fun append(value0: windows.graphics.printing3d.Printing3DBaseMaterial?): Unit = memScoped {
        checkHresult(abiIVector_1_13_10908(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_10909(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_10910(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a5aa59fu, 0xfe10u, 0x517bu, 0xb1a9c685ecce1644uL)
    }
}

private fun abiIPrinting3DBaseMaterialGroup_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DBaseMaterialGroup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DBaseMaterialGroupFactory_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class Printing3DBaseMaterialGroup(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(MaterialGroupId: UInt) : this(newPrinting3DBaseMaterialGroup0(MaterialGroupId))
    val bases: windows.graphics.printing3d.IVector_Printing3DBaseMaterial? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DBaseMaterialGroup_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVector_Printing3DBaseMaterial(it) }
    }
    val materialGroupId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrinting3DBaseMaterialGroup_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94f070b8u, 0x2515u, 0x4a8du, 0xa1f0d0fc13d06021uL)
    }
}

private fun newPrinting3DBaseMaterialGroup0(MaterialGroupId: UInt): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPrinting3DBaseMaterialGroupFactory_6(factory("Windows.Graphics.Printing3D.Printing3DBaseMaterialGroup", guidOf(0x5c1546dcu, 0x8697u, 0x4193u, 0x976b84bb4116e5bfuL)), MaterialGroupId, out.ptr))
    out.value!!
}

data class Printing3DBufferDescription(val format: Int, val stride: UInt) {
    fun write(memory: COpaquePointer) {
        fieldAt<IntVar>(memory, 0L).value = format
        fieldAt<UIntVar>(memory, 4L).value = stride
    }

    companion object {
        fun read(memory: COpaquePointer): Printing3DBufferDescription = Printing3DBufferDescription(fieldAt<IntVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 4L).value)
    }
}

object Printing3DBufferFormat {
    const val Unknown: Int = 0
    const val R32G32B32A32Float: Int = 2
    const val R32G32B32A32UInt: Int = 3
    const val R32G32B32Float: Int = 6
    const val R32G32B32UInt: Int = 7
    const val Printing3DDouble: Int = 500
    const val Printing3DUInt: Int = 501
}

private fun abiIPrinting3DColorMaterial_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DColorMaterial_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPrinting3DColorMaterial2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DColorMaterial2_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class Printing3DColorMaterial(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Graphics.Printing3D.Printing3DColorMaterial"))
    var value: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrinting3DColorMaterial_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrinting3DColorMaterial_7(ptr, value))
        }
    var color: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPrinting3DColorMaterial2_6(query(this@Printing3DColorMaterial.ptr, guidOf(0xfab0e852u, 0xaefu, 0x44e9u, 0x9ddd36eeea5acd44uL)), out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIPrinting3DColorMaterial2_7(query(this@Printing3DColorMaterial.ptr, guidOf(0xfab0e852u, 0xaefu, 0x44e9u, 0x9ddd36eeea5acd44uL)), byValue(s0, 4L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe1899928u, 0x7ce7u, 0x4285u, 0xa35df145c9510c7buL)
    }
}

val IID_IVector_Printing3DColorMaterial: CValue<GUID> get() = guidOf(0x606166fdu, 0x6bf5u, 0x53a1u, 0xb1aec34892ef1663uL)

val IID_IVectorView_Printing3DColorMaterial: CValue<GUID> get() = guidOf(0x80da978eu, 0x7cc2u, 0x531fu, 0x816bfa68aa446e8cuL)

class IVectorView_Printing3DColorMaterial(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DColorMaterial?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DColorMaterial? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10902(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DColorMaterial(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10903(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80da978eu, 0x7cc2u, 0x531fu, 0x816bfa68aa446e8cuL)
    }
}

class IVector_Printing3DColorMaterial(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DColorMaterial?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DColorMaterial? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_10900(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DColorMaterial(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_10901(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.graphics.printing3d.IVectorView_Printing3DColorMaterial? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_10904(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVectorView_Printing3DColorMaterial(it) }
    }
    operator fun set(index: UInt, value0: windows.graphics.printing3d.Printing3DColorMaterial?): Unit = memScoped {
        checkHresult(abiIVector_1_10_10905(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.graphics.printing3d.Printing3DColorMaterial?): Unit = memScoped {
        checkHresult(abiIVector_1_11_10906(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_10907(ptr, index))
        Unit
    }
    fun append(value0: windows.graphics.printing3d.Printing3DColorMaterial?): Unit = memScoped {
        checkHresult(abiIVector_1_13_10908(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_10909(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_10910(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x606166fdu, 0x6bf5u, 0x53a1u, 0xb1aec34892ef1663uL)
    }
}

private fun abiIPrinting3DColorMaterialGroup_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DColorMaterialGroup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DColorMaterialGroupFactory_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class Printing3DColorMaterialGroup(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(MaterialGroupId: UInt) : this(newPrinting3DColorMaterialGroup0(MaterialGroupId))
    val colors: windows.graphics.printing3d.IVector_Printing3DColorMaterial? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DColorMaterialGroup_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVector_Printing3DColorMaterial(it) }
    }
    val materialGroupId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrinting3DColorMaterialGroup_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a6bd0u, 0xaadfu, 0x4226u, 0xafe9f369a0b45004uL)
    }
}

private fun newPrinting3DColorMaterialGroup0(MaterialGroupId: UInt): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPrinting3DColorMaterialGroupFactory_6(factory("Windows.Graphics.Printing3D.Printing3DColorMaterialGroup", guidOf(0x71d38d6du, 0xb1eau, 0x4a5bu, 0xbc5419c65f3df044uL)), MaterialGroupId, out.ptr))
    out.value!!
}

private fun abiIPrinting3DComponent_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DComponent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_Printing3DComponentWithMatrix: CValue<GUID> get() = guidOf(0xf09f3dd7u, 0x61e6u, 0x5a8du, 0x9ddf57001f705de7uL)

val IID_IVectorView_Printing3DComponentWithMatrix: CValue<GUID> get() = guidOf(0xed56a87u, 0x7746u, 0x5448u, 0x8d9ddff9fa9fd760uL)

class IVectorView_Printing3DComponentWithMatrix(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DComponentWithMatrix?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DComponentWithMatrix? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10902(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DComponentWithMatrix(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10903(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed56a87u, 0x7746u, 0x5448u, 0x8d9ddff9fa9fd760uL)
    }
}

class IVector_Printing3DComponentWithMatrix(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DComponentWithMatrix?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DComponentWithMatrix? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_10900(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DComponentWithMatrix(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_10901(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.graphics.printing3d.IVectorView_Printing3DComponentWithMatrix? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_10904(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVectorView_Printing3DComponentWithMatrix(it) }
    }
    operator fun set(index: UInt, value0: windows.graphics.printing3d.Printing3DComponentWithMatrix?): Unit = memScoped {
        checkHresult(abiIVector_1_10_10905(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.graphics.printing3d.Printing3DComponentWithMatrix?): Unit = memScoped {
        checkHresult(abiIVector_1_11_10906(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_10907(ptr, index))
        Unit
    }
    fun append(value0: windows.graphics.printing3d.Printing3DComponentWithMatrix?): Unit = memScoped {
        checkHresult(abiIVector_1_13_10908(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_10909(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_10910(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf09f3dd7u, 0x61e6u, 0x5a8du, 0x9ddf57001f705de7uL)
    }
}

private fun abiIPrinting3DComponent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DComponent_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DComponent_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DComponent_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DComponent_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrinting3DComponent_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DComponent_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DComponent_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DComponent_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Printing3DComponent(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Graphics.Printing3D.Printing3DComponent"))
    var mesh: windows.graphics.printing3d.Printing3DMesh?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DComponent_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DMesh(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPrinting3DComponent_7(ptr, value?.ptr))
        }
    val components: windows.graphics.printing3d.IVector_Printing3DComponentWithMatrix? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DComponent_8(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVector_Printing3DComponentWithMatrix(it) }
    }
    var thumbnail: windows.graphics.printing3d.Printing3DTextureResource?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DComponent_9(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DTextureResource(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPrinting3DComponent_10(ptr, value?.ptr))
        }
    var type: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrinting3DComponent_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrinting3DComponent_12(ptr, value))
        }
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DComponent_13(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrinting3DComponent_14(ptr, h0))
        }
    var partNumber: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DComponent_15(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrinting3DComponent_16(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e287845u, 0xbf7fu, 0x4cdbu, 0xa27f30a01437fedeuL)
    }
}

private fun abiIPrinting3DComponentWithMatrix_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DComponentWithMatrix_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DComponentWithMatrix_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DComponentWithMatrix_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class Printing3DComponentWithMatrix(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Graphics.Printing3D.Printing3DComponentWithMatrix"))
    var component: windows.graphics.printing3d.Printing3DComponent?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DComponentWithMatrix_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DComponent(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPrinting3DComponentWithMatrix_7(ptr, value?.ptr))
        }
    var matrix: windows.foundation.numerics.Matrix4x4
        get() = memScoped {
        val out = allocArray<LongVar>(8)
        checkHresult(abiIPrinting3DComponentWithMatrix_8(ptr, out))
        windows.foundation.numerics.Matrix4x4.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(8)
            value.write(s0)
            checkHresult(abiIPrinting3DComponentWithMatrix_9(ptr, byValue(s0, 64L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3279f335u, 0xef0u, 0x456bu, 0x9a2149bebe8b51c2uL)
    }
}

val IID_IVector_Double: CValue<GUID> get() = guidOf(0xf452d23cu, 0xbf05u, 0x5f3eu, 0x88e7d17a6716b911uL)

val IID_IVectorView_Double: CValue<GUID> get() = guidOf(0xaf7586a8u, 0x6b21u, 0x5f61u, 0xbff11b682293ad96uL)

class IVectorView_Double(ptr: COpaquePointer) : ComVector<Double>(ptr) {
    override operator fun get(index: UInt): Double = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIVectorView_1_6_10902(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10903(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf7586a8u, 0x6b21u, 0x5f61u, 0xbff11b682293ad96uL)
    }
}

private fun abiIVector_1_10_10948(self: COpaquePointer?, a0: UInt, a1: Double): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Double) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_11_10949(self: COpaquePointer?, a0: UInt, a1: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Double) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_13_10950(self: COpaquePointer?, a0: Double): Int = method(self, 13).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

class IVector_Double(ptr: COpaquePointer) : ComVector<Double>(ptr) {
    override operator fun get(index: UInt): Double = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIVector_1_6_10900(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_10901(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.graphics.printing3d.IVectorView_Double? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_10904(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVectorView_Double(it) }
    }
    operator fun set(index: UInt, value0: Double): Unit = memScoped {
        checkHresult(abiIVector_1_10_10948(ptr, index, value0))
        Unit
    }
    fun insertAt(index: UInt, value0: Double): Unit = memScoped {
        checkHresult(abiIVector_1_11_10949(ptr, index, value0))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_10907(ptr, index))
        Unit
    }
    fun append(value0: Double): Unit = memScoped {
        checkHresult(abiIVector_1_13_10950(ptr, value0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_10909(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_10910(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf452d23cu, 0xbf05u, 0x5f3eu, 0x88e7d17a6716b911uL)
    }
}

private fun abiIPrinting3DCompositeMaterial_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Printing3DCompositeMaterial(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Graphics.Printing3D.Printing3DCompositeMaterial"))
    val values: windows.graphics.printing3d.IVector_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DCompositeMaterial_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVector_Double(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x462238ddu, 0x562eu, 0x4f6cu, 0x882df4d841fd63c7uL)
    }
}

val IID_IVector_Printing3DCompositeMaterial: CValue<GUID> get() = guidOf(0xc3b27a95u, 0x5efcu, 0x52c7u, 0xb5dee82e059a722euL)

val IID_IVectorView_Printing3DCompositeMaterial: CValue<GUID> get() = guidOf(0xdc940322u, 0x2b4fu, 0x5c6au, 0xb7f6358ced33bc68uL)

class IVectorView_Printing3DCompositeMaterial(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DCompositeMaterial?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DCompositeMaterial? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10902(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DCompositeMaterial(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10903(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc940322u, 0x2b4fu, 0x5c6au, 0xb7f6358ced33bc68uL)
    }
}

class IVector_Printing3DCompositeMaterial(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DCompositeMaterial?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DCompositeMaterial? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_10900(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DCompositeMaterial(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_10901(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.graphics.printing3d.IVectorView_Printing3DCompositeMaterial? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_10904(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVectorView_Printing3DCompositeMaterial(it) }
    }
    operator fun set(index: UInt, value0: windows.graphics.printing3d.Printing3DCompositeMaterial?): Unit = memScoped {
        checkHresult(abiIVector_1_10_10905(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.graphics.printing3d.Printing3DCompositeMaterial?): Unit = memScoped {
        checkHresult(abiIVector_1_11_10906(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_10907(ptr, index))
        Unit
    }
    fun append(value0: windows.graphics.printing3d.Printing3DCompositeMaterial?): Unit = memScoped {
        checkHresult(abiIVector_1_13_10908(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_10909(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_10910(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3b27a95u, 0x5efcu, 0x52c7u, 0xb5dee82e059a722euL)
    }
}

private fun abiIPrinting3DCompositeMaterialGroup_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DCompositeMaterialGroup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_UInt32: CValue<GUID> get() = guidOf(0x534832edu, 0x2a03u, 0x5604u, 0x890d5a928cd427b9uL)

val IID_IVectorView_UInt32: CValue<GUID> get() = guidOf(0xe5ce1a07u, 0x8d33u, 0x5007u, 0xba647d2508ccf85cuL)

class IVectorView_UInt32(ptr: COpaquePointer) : ComVector<UInt>(ptr) {
    override operator fun get(index: UInt): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_6_10902(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10903(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5ce1a07u, 0x8d33u, 0x5007u, 0xba647d2508ccf85cuL)
    }
}

private fun abiIVector_1_10_10954(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIVector_1_11_10955(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIVector_1_13_10956(self: COpaquePointer?, a0: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class IVector_UInt32(ptr: COpaquePointer) : ComVector<UInt>(ptr) {
    override operator fun get(index: UInt): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_6_10900(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_10901(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.graphics.printing3d.IVectorView_UInt32? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_10904(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVectorView_UInt32(it) }
    }
    operator fun set(index: UInt, value0: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_10_10954(ptr, index, value0))
        Unit
    }
    fun insertAt(index: UInt, value0: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_11_10955(ptr, index, value0))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_10907(ptr, index))
        Unit
    }
    fun append(value0: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_13_10956(ptr, value0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_10909(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_10910(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x534832edu, 0x2a03u, 0x5604u, 0x890d5a928cd427b9uL)
    }
}

private fun abiIPrinting3DCompositeMaterialGroup_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DCompositeMaterialGroup2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DCompositeMaterialGroup2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DCompositeMaterialGroupFactory_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class Printing3DCompositeMaterialGroup(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(MaterialGroupId: UInt) : this(newPrinting3DCompositeMaterialGroup0(MaterialGroupId))
    val composites: windows.graphics.printing3d.IVector_Printing3DCompositeMaterial? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DCompositeMaterialGroup_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVector_Printing3DCompositeMaterial(it) }
    }
    val materialGroupId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrinting3DCompositeMaterialGroup_7(ptr, out.ptr))
        out.value
    }
    val materialIndices: windows.graphics.printing3d.IVector_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DCompositeMaterialGroup_8(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVector_UInt32(it) }
    }
    var baseMaterialGroup: windows.graphics.printing3d.Printing3DBaseMaterialGroup?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DCompositeMaterialGroup2_6(query(this@Printing3DCompositeMaterialGroup.ptr, guidOf(0x6e86d62u, 0x7d3bu, 0x41e1u, 0x944cbafde4555483uL)), out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DBaseMaterialGroup(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPrinting3DCompositeMaterialGroup2_7(query(this@Printing3DCompositeMaterialGroup.ptr, guidOf(0x6e86d62u, 0x7d3bu, 0x41e1u, 0x944cbafde4555483uL)), value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d946a5bu, 0x40f1u, 0x496du, 0xa5fb340a5a678e30uL)
    }
}

private fun newPrinting3DCompositeMaterialGroup0(MaterialGroupId: UInt): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPrinting3DCompositeMaterialGroupFactory_6(factory("Windows.Graphics.Printing3D.Printing3DCompositeMaterialGroup", guidOf(0xd08ecd13u, 0x92ffu, 0x43aau, 0xa6278d43c22c817euL)), MaterialGroupId, out.ptr))
    out.value!!
}

private fun abiIPrinting3DFaceReductionOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DFaceReductionOptions_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIPrinting3DFaceReductionOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DFaceReductionOptions_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPrinting3DFaceReductionOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DFaceReductionOptions_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

class Printing3DFaceReductionOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Graphics.Printing3D.Printing3DFaceReductionOptions"))
    var maxReductionArea: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPrinting3DFaceReductionOptions_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrinting3DFaceReductionOptions_7(ptr, value))
        }
    var targetTriangleCount: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrinting3DFaceReductionOptions_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrinting3DFaceReductionOptions_9(ptr, value))
        }
    var maxEdgeLength: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPrinting3DFaceReductionOptions_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrinting3DFaceReductionOptions_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbbfed397u, 0x2d74u, 0x46f7u, 0xbe8599a67bbb6629uL)
    }
}

val IID_IVector_Printing3DBaseMaterialGroup: CValue<GUID> get() = guidOf(0x2b80d2cfu, 0x5449u, 0x5c81u, 0x8226ebfc7d72f579uL)

val IID_IVectorView_Printing3DBaseMaterialGroup: CValue<GUID> get() = guidOf(0x5c686c2eu, 0xcd88u, 0x5255u, 0xa9615b4f2bf13c70uL)

class IVectorView_Printing3DBaseMaterialGroup(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DBaseMaterialGroup?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DBaseMaterialGroup? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10902(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DBaseMaterialGroup(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10903(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c686c2eu, 0xcd88u, 0x5255u, 0xa9615b4f2bf13c70uL)
    }
}

class IVector_Printing3DBaseMaterialGroup(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DBaseMaterialGroup?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DBaseMaterialGroup? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_10900(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DBaseMaterialGroup(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_10901(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.graphics.printing3d.IVectorView_Printing3DBaseMaterialGroup? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_10904(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVectorView_Printing3DBaseMaterialGroup(it) }
    }
    operator fun set(index: UInt, value0: windows.graphics.printing3d.Printing3DBaseMaterialGroup?): Unit = memScoped {
        checkHresult(abiIVector_1_10_10905(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.graphics.printing3d.Printing3DBaseMaterialGroup?): Unit = memScoped {
        checkHresult(abiIVector_1_11_10906(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_10907(ptr, index))
        Unit
    }
    fun append(value0: windows.graphics.printing3d.Printing3DBaseMaterialGroup?): Unit = memScoped {
        checkHresult(abiIVector_1_13_10908(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_10909(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_10910(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b80d2cfu, 0x5449u, 0x5c81u, 0x8226ebfc7d72f579uL)
    }
}

private fun abiIPrinting3DMaterial_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_Printing3DColorMaterialGroup: CValue<GUID> get() = guidOf(0x7c8017f3u, 0x8365u, 0x5aa8u, 0x9fd0a769f26e3fefuL)

val IID_IVectorView_Printing3DColorMaterialGroup: CValue<GUID> get() = guidOf(0xdcb0b640u, 0x8a0fu, 0x57c3u, 0x9e3ed5a9881cc211uL)

class IVectorView_Printing3DColorMaterialGroup(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DColorMaterialGroup?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DColorMaterialGroup? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10902(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DColorMaterialGroup(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10903(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcb0b640u, 0x8a0fu, 0x57c3u, 0x9e3ed5a9881cc211uL)
    }
}

class IVector_Printing3DColorMaterialGroup(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DColorMaterialGroup?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DColorMaterialGroup? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_10900(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DColorMaterialGroup(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_10901(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.graphics.printing3d.IVectorView_Printing3DColorMaterialGroup? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_10904(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVectorView_Printing3DColorMaterialGroup(it) }
    }
    operator fun set(index: UInt, value0: windows.graphics.printing3d.Printing3DColorMaterialGroup?): Unit = memScoped {
        checkHresult(abiIVector_1_10_10905(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.graphics.printing3d.Printing3DColorMaterialGroup?): Unit = memScoped {
        checkHresult(abiIVector_1_11_10906(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_10907(ptr, index))
        Unit
    }
    fun append(value0: windows.graphics.printing3d.Printing3DColorMaterialGroup?): Unit = memScoped {
        checkHresult(abiIVector_1_13_10908(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_10909(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_10910(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c8017f3u, 0x8365u, 0x5aa8u, 0x9fd0a769f26e3fefuL)
    }
}

private fun abiIPrinting3DMaterial_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_Printing3DTexture2CoordMaterialGroup: CValue<GUID> get() = guidOf(0x7dc68e96u, 0x2a62u, 0x5e7au, 0x85d54864d03591ebuL)

val IID_IVectorView_Printing3DTexture2CoordMaterialGroup: CValue<GUID> get() = guidOf(0x4d44ec40u, 0x4f39u, 0x5532u, 0xb9da6a6f9a61a842uL)

class IVectorView_Printing3DTexture2CoordMaterialGroup(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DTexture2CoordMaterialGroup?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DTexture2CoordMaterialGroup? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10902(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DTexture2CoordMaterialGroup(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10903(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d44ec40u, 0x4f39u, 0x5532u, 0xb9da6a6f9a61a842uL)
    }
}

class IVector_Printing3DTexture2CoordMaterialGroup(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DTexture2CoordMaterialGroup?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DTexture2CoordMaterialGroup? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_10900(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DTexture2CoordMaterialGroup(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_10901(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.graphics.printing3d.IVectorView_Printing3DTexture2CoordMaterialGroup? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_10904(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVectorView_Printing3DTexture2CoordMaterialGroup(it) }
    }
    operator fun set(index: UInt, value0: windows.graphics.printing3d.Printing3DTexture2CoordMaterialGroup?): Unit = memScoped {
        checkHresult(abiIVector_1_10_10905(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.graphics.printing3d.Printing3DTexture2CoordMaterialGroup?): Unit = memScoped {
        checkHresult(abiIVector_1_11_10906(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_10907(ptr, index))
        Unit
    }
    fun append(value0: windows.graphics.printing3d.Printing3DTexture2CoordMaterialGroup?): Unit = memScoped {
        checkHresult(abiIVector_1_13_10908(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_10909(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_10910(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7dc68e96u, 0x2a62u, 0x5e7au, 0x85d54864d03591ebuL)
    }
}

private fun abiIPrinting3DMaterial_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_Printing3DCompositeMaterialGroup: CValue<GUID> get() = guidOf(0x1e4ccd78u, 0xb6c0u, 0x51b1u, 0xab2bc3422f02c24euL)

val IID_IVectorView_Printing3DCompositeMaterialGroup: CValue<GUID> get() = guidOf(0x6715e0bu, 0x52f1u, 0x5d86u, 0x9eec1f0797363383uL)

class IVectorView_Printing3DCompositeMaterialGroup(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DCompositeMaterialGroup?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DCompositeMaterialGroup? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10902(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DCompositeMaterialGroup(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10903(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6715e0bu, 0x52f1u, 0x5d86u, 0x9eec1f0797363383uL)
    }
}

class IVector_Printing3DCompositeMaterialGroup(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DCompositeMaterialGroup?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DCompositeMaterialGroup? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_10900(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DCompositeMaterialGroup(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_10901(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.graphics.printing3d.IVectorView_Printing3DCompositeMaterialGroup? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_10904(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVectorView_Printing3DCompositeMaterialGroup(it) }
    }
    operator fun set(index: UInt, value0: windows.graphics.printing3d.Printing3DCompositeMaterialGroup?): Unit = memScoped {
        checkHresult(abiIVector_1_10_10905(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.graphics.printing3d.Printing3DCompositeMaterialGroup?): Unit = memScoped {
        checkHresult(abiIVector_1_11_10906(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_10907(ptr, index))
        Unit
    }
    fun append(value0: windows.graphics.printing3d.Printing3DCompositeMaterialGroup?): Unit = memScoped {
        checkHresult(abiIVector_1_13_10908(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_10909(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_10910(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e4ccd78u, 0xb6c0u, 0x51b1u, 0xab2bc3422f02c24euL)
    }
}

private fun abiIPrinting3DMaterial_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_Printing3DMultiplePropertyMaterialGroup: CValue<GUID> get() = guidOf(0x22585b94u, 0x34a1u, 0x5b6au, 0xbae3bf44659812f3uL)

val IID_IVectorView_Printing3DMultiplePropertyMaterialGroup: CValue<GUID> get() = guidOf(0x8513d339u, 0x12e9u, 0x5d0bu, 0x978dfe967d051315uL)

class IVectorView_Printing3DMultiplePropertyMaterialGroup(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DMultiplePropertyMaterialGroup?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DMultiplePropertyMaterialGroup? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10902(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DMultiplePropertyMaterialGroup(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10903(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8513d339u, 0x12e9u, 0x5d0bu, 0x978dfe967d051315uL)
    }
}

class IVector_Printing3DMultiplePropertyMaterialGroup(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DMultiplePropertyMaterialGroup?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DMultiplePropertyMaterialGroup? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_10900(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DMultiplePropertyMaterialGroup(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_10901(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.graphics.printing3d.IVectorView_Printing3DMultiplePropertyMaterialGroup? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_10904(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVectorView_Printing3DMultiplePropertyMaterialGroup(it) }
    }
    operator fun set(index: UInt, value0: windows.graphics.printing3d.Printing3DMultiplePropertyMaterialGroup?): Unit = memScoped {
        checkHresult(abiIVector_1_10_10905(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.graphics.printing3d.Printing3DMultiplePropertyMaterialGroup?): Unit = memScoped {
        checkHresult(abiIVector_1_11_10906(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_10907(ptr, index))
        Unit
    }
    fun append(value0: windows.graphics.printing3d.Printing3DMultiplePropertyMaterialGroup?): Unit = memScoped {
        checkHresult(abiIVector_1_13_10908(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_10909(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_10910(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22585b94u, 0x34a1u, 0x5b6au, 0xbae3bf44659812f3uL)
    }
}

private fun abiIPrinting3DMaterial_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Printing3DMaterial(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Graphics.Printing3D.Printing3DMaterial"))
    val baseGroups: windows.graphics.printing3d.IVector_Printing3DBaseMaterialGroup? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DMaterial_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVector_Printing3DBaseMaterialGroup(it) }
    }
    val colorGroups: windows.graphics.printing3d.IVector_Printing3DColorMaterialGroup? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DMaterial_7(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVector_Printing3DColorMaterialGroup(it) }
    }
    val texture2CoordGroups: windows.graphics.printing3d.IVector_Printing3DTexture2CoordMaterialGroup? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DMaterial_8(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVector_Printing3DTexture2CoordMaterialGroup(it) }
    }
    val compositeGroups: windows.graphics.printing3d.IVector_Printing3DCompositeMaterialGroup? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DMaterial_9(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVector_Printing3DCompositeMaterialGroup(it) }
    }
    val multiplePropertyGroups: windows.graphics.printing3d.IVector_Printing3DMultiplePropertyMaterialGroup? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DMaterial_10(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVector_Printing3DMultiplePropertyMaterialGroup(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x378db256u, 0xed62u, 0x4952u, 0xb85b03567d7c465euL)
    }
}

private fun abiIPrinting3DMesh_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DMesh_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPrinting3DMesh_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DMesh_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPrinting3DMesh_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DMesh_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIPrinting3DMesh_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DMesh_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIPrinting3DMesh_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DMesh_15(self: COpaquePointer?, a0: Long): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIPrinting3DMesh_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DMesh_17(self: COpaquePointer?, a0: Long): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIPrinting3DMesh_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DMesh_19(self: COpaquePointer?, a0: UInt): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPrinting3DMesh_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DMesh_21(self: COpaquePointer?, a0: UInt): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPrinting3DMesh_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DMesh_23(self: COpaquePointer?, a0: UInt): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPrinting3DMesh_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DMesh_25(self: COpaquePointer?, a0: UInt): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPrinting3DMesh_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DMesh_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Printing3DMeshVerificationResult: CValue<GUID> get() = guidOf(0xf9eb6c4u, 0x19f5u, 0x5be9u, 0x9adb64f24af115d8uL)

private fun abiIPrinting3DMesh_28(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class Printing3DMesh(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Graphics.Printing3D.Printing3DMesh"))
    var vertexCount: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrinting3DMesh_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrinting3DMesh_7(ptr, value))
        }
    var indexCount: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrinting3DMesh_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrinting3DMesh_9(ptr, value))
        }
    var vertexPositionsDescription: windows.graphics.printing3d.Printing3DBufferDescription
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPrinting3DMesh_10(ptr, out))
        windows.graphics.printing3d.Printing3DBufferDescription.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIPrinting3DMesh_11(ptr, byValue(s0, 8L)))
        }
    var vertexNormalsDescription: windows.graphics.printing3d.Printing3DBufferDescription
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPrinting3DMesh_12(ptr, out))
        windows.graphics.printing3d.Printing3DBufferDescription.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIPrinting3DMesh_13(ptr, byValue(s0, 8L)))
        }
    var triangleIndicesDescription: windows.graphics.printing3d.Printing3DBufferDescription
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPrinting3DMesh_14(ptr, out))
        windows.graphics.printing3d.Printing3DBufferDescription.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIPrinting3DMesh_15(ptr, byValue(s0, 8L)))
        }
    var triangleMaterialIndicesDescription: windows.graphics.printing3d.Printing3DBufferDescription
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPrinting3DMesh_16(ptr, out))
        windows.graphics.printing3d.Printing3DBufferDescription.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIPrinting3DMesh_17(ptr, byValue(s0, 8L)))
        }
    fun getVertexPositions(): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DMesh_18(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    fun createVertexPositions(value0: UInt): Unit = memScoped {
        checkHresult(abiIPrinting3DMesh_19(ptr, value0))
        Unit
    }
    fun getVertexNormals(): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DMesh_20(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    fun createVertexNormals(value0: UInt): Unit = memScoped {
        checkHresult(abiIPrinting3DMesh_21(ptr, value0))
        Unit
    }
    fun getTriangleIndices(): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DMesh_22(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    fun createTriangleIndices(value0: UInt): Unit = memScoped {
        checkHresult(abiIPrinting3DMesh_23(ptr, value0))
        Unit
    }
    fun getTriangleMaterialIndices(): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DMesh_24(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    fun createTriangleMaterialIndices(value0: UInt): Unit = memScoped {
        checkHresult(abiIPrinting3DMesh_25(ptr, value0))
        Unit
    }
    val bufferDescriptionSet: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DMesh_26(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }
    val bufferSet: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DMesh_27(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }
    suspend fun verifyAsync(value0: Int): windows.graphics.printing3d.Printing3DMeshVerificationResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrinting3DMesh_28(ptr, value0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x186bae17u, 0x5896u, 0x56deu, 0xbff44f176b3e6194uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.printing3d.Printing3DMeshVerificationResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x192e90dcu, 0x228u, 0x2e01u, 0xbc20c5290cbf32c4uL)
    }
}

object Printing3DMeshVerificationMode {
    const val FindFirstError: Int = 0
    const val FindAllErrors: Int = 1
}

private fun abiIPrinting3DMeshVerificationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DMeshVerificationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DMeshVerificationResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Printing3DMeshVerificationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val isValid: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrinting3DMeshVerificationResult_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val nonmanifoldTriangles: windows.graphics.printing3d.IVectorView_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DMeshVerificationResult_7(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVectorView_UInt32(it) }
    }
    val reversedNormalTriangles: windows.graphics.printing3d.IVectorView_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DMeshVerificationResult_8(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVectorView_UInt32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x195671bau, 0xe93au, 0x4e8au, 0xa46fdea8e852197euL)
    }
}

private fun abiIPrinting3DModel_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DModel_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

val IID_IVector_Printing3DModelTexture: CValue<GUID> get() = guidOf(0x4e72578fu, 0x9beau, 0x5663u, 0x8699e7fcad3547a7uL)

val IID_IVectorView_Printing3DModelTexture: CValue<GUID> get() = guidOf(0x338e034du, 0x8832u, 0x5c05u, 0x81bf27ab7f49264auL)

class IVectorView_Printing3DModelTexture(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DModelTexture?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DModelTexture? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10902(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DModelTexture(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10903(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x338e034du, 0x8832u, 0x5c05u, 0x81bf27ab7f49264auL)
    }
}

class IVector_Printing3DModelTexture(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DModelTexture?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DModelTexture? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_10900(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DModelTexture(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_10901(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.graphics.printing3d.IVectorView_Printing3DModelTexture? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_10904(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVectorView_Printing3DModelTexture(it) }
    }
    operator fun set(index: UInt, value0: windows.graphics.printing3d.Printing3DModelTexture?): Unit = memScoped {
        checkHresult(abiIVector_1_10_10905(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.graphics.printing3d.Printing3DModelTexture?): Unit = memScoped {
        checkHresult(abiIVector_1_11_10906(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_10907(ptr, index))
        Unit
    }
    fun append(value0: windows.graphics.printing3d.Printing3DModelTexture?): Unit = memScoped {
        checkHresult(abiIVector_1_13_10908(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_10909(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_10910(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e72578fu, 0x9beau, 0x5663u, 0x8699e7fcad3547a7uL)
    }
}

private fun abiIPrinting3DModel_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_Printing3DMesh: CValue<GUID> get() = guidOf(0xbb11be6eu, 0xb592u, 0x5bc2u, 0x9a530127a9b32172uL)

val IID_IVectorView_Printing3DMesh: CValue<GUID> get() = guidOf(0x4b836ce6u, 0x1d16u, 0x5e55u, 0xb1a061c70f29931buL)

class IVectorView_Printing3DMesh(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DMesh?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DMesh? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10902(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DMesh(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10903(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b836ce6u, 0x1d16u, 0x5e55u, 0xb1a061c70f29931buL)
    }
}

class IVector_Printing3DMesh(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DMesh?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DMesh? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_10900(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DMesh(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_10901(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.graphics.printing3d.IVectorView_Printing3DMesh? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_10904(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVectorView_Printing3DMesh(it) }
    }
    operator fun set(index: UInt, value0: windows.graphics.printing3d.Printing3DMesh?): Unit = memScoped {
        checkHresult(abiIVector_1_10_10905(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.graphics.printing3d.Printing3DMesh?): Unit = memScoped {
        checkHresult(abiIVector_1_11_10906(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_10907(ptr, index))
        Unit
    }
    fun append(value0: windows.graphics.printing3d.Printing3DMesh?): Unit = memScoped {
        checkHresult(abiIVector_1_13_10908(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_10909(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_10910(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb11be6eu, 0xb592u, 0x5bc2u, 0x9a530127a9b32172uL)
    }
}

private fun abiIPrinting3DModel_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_Printing3DComponent: CValue<GUID> get() = guidOf(0x49e654c2u, 0xf372u, 0x582eu, 0x97cccb6b0fa3ba62uL)

val IID_IVectorView_Printing3DComponent: CValue<GUID> get() = guidOf(0xc3cc9d7cu, 0xb25fu, 0x5e52u, 0x94749d2915f44eacuL)

class IVectorView_Printing3DComponent(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DComponent?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DComponent? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10902(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DComponent(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10903(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3cc9d7cu, 0xb25fu, 0x5e52u, 0x94749d2915f44eacuL)
    }
}

class IVector_Printing3DComponent(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DComponent?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DComponent? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_10900(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DComponent(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_10901(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.graphics.printing3d.IVectorView_Printing3DComponent? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_10904(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVectorView_Printing3DComponent(it) }
    }
    operator fun set(index: UInt, value0: windows.graphics.printing3d.Printing3DComponent?): Unit = memScoped {
        checkHresult(abiIVector_1_10_10905(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.graphics.printing3d.Printing3DComponent?): Unit = memScoped {
        checkHresult(abiIVector_1_11_10906(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_10907(ptr, index))
        Unit
    }
    fun append(value0: windows.graphics.printing3d.Printing3DComponent?): Unit = memScoped {
        checkHresult(abiIVector_1_13_10908(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_10909(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_10910(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49e654c2u, 0xf372u, 0x582eu, 0x97cccb6b0fa3ba62uL)
    }
}

private fun abiIPrinting3DModel_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DModel_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DModel_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DModel_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DModel_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DModel_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DModel_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10902(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10903(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_10900(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_10901(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.graphics.printing3d.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_10904(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_10905(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_10906(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_10907(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_10908(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_10909(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_10910(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIPrinting3DModel_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMap_String_String: CValue<GUID> get() = guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)

private fun abiIMap_2_6_11010(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_11011(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_11012(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_String: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)

private fun abiIMapView_2_6_11013(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_11014(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_11015(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_11013(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_11014(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_11015(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)
    }
}

private fun abiIMap_2_9_11016(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_11017(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_11018(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_11019(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IMap_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_11010(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_11011(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_11012(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.graphics.printing3d.IMapView_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_11016(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IMapView_String_String(it) }
    }
    fun insert(key: String, value0: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val h1 = hstringOf(value0)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_11017(ptr, h0, h1, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_11018(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_11019(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)
    }
}

private fun abiIPrinting3DModel_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DModel_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DModel_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DModel2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DModel2_7(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperationWithProgress_Boolean_Double: CValue<GUID> get() = guidOf(0xaf873c66u, 0x2df0u, 0x5a95u, 0xab5425634da3ffa9uL)

private fun abiIPrinting3DModel2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DModel2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrinting3DModel2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIPrinting3DModel2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Printing3DModel(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Graphics.Printing3D.Printing3DModel"))
    var unit: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrinting3DModel_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrinting3DModel_7(ptr, value))
        }
    val textures: windows.graphics.printing3d.IVector_Printing3DModelTexture? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DModel_8(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVector_Printing3DModelTexture(it) }
    }
    val meshes: windows.graphics.printing3d.IVector_Printing3DMesh? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DModel_9(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVector_Printing3DMesh(it) }
    }
    val components: windows.graphics.printing3d.IVector_Printing3DComponent? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DModel_10(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVector_Printing3DComponent(it) }
    }
    var material: windows.graphics.printing3d.Printing3DMaterial?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DModel_11(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DMaterial(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPrinting3DModel_12(ptr, value?.ptr))
        }
    var build: windows.graphics.printing3d.Printing3DComponent?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DModel_13(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DComponent(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPrinting3DModel_14(ptr, value?.ptr))
        }
    var version: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DModel_15(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrinting3DModel_16(ptr, h0))
        }
    val requiredExtensions: windows.graphics.printing3d.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DModel_17(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVector_String(it) }
    }
    val metadata: windows.graphics.printing3d.IMap_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DModel_18(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IMap_String_String(it) }
    }
    suspend fun repairAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrinting3DModel_19(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun clone(): windows.graphics.printing3d.Printing3DModel? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DModel_20(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DModel(it) }
    }
    suspend fun tryPartialRepairAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrinting3DModel2_6(query(this@Printing3DModel.ptr, guidOf(0xc92069c7u, 0xc841u, 0x47f3u, 0xa84ea149fd08b657uL)), out.ptr))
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
    suspend fun tryPartialRepairAsync(maxWaitTime: windows.foundation.TimeSpan): Boolean {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(1)
            maxWaitTime.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrinting3DModel2_7(query(this@Printing3DModel.ptr, guidOf(0xc92069c7u, 0xc841u, 0x47f3u, 0xa84ea149fd08b657uL)), byValue(s0, 8L), out.ptr))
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
    suspend fun tryReduceFacesAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrinting3DModel2_8(query(this@Printing3DModel.ptr, guidOf(0xc92069c7u, 0xc841u, 0x47f3u, 0xa84ea149fd08b657uL)), out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xec5345bu, 0xb37au, 0x5cd5u, 0x83d79590cdf445b5uL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryReduceFacesAsync(printing3DFaceReductionOptions: windows.graphics.printing3d.Printing3DFaceReductionOptions?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrinting3DModel2_9(query(this@Printing3DModel.ptr, guidOf(0xc92069c7u, 0xc841u, 0x47f3u, 0xa84ea149fd08b657uL)), printing3DFaceReductionOptions?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xec5345bu, 0xb37au, 0x5cd5u, 0x83d79590cdf445b5uL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryReduceFacesAsync(printing3DFaceReductionOptions: windows.graphics.printing3d.Printing3DFaceReductionOptions?, maxWait: windows.foundation.TimeSpan): Boolean {
        val operation = memScoped {
            val s1 = allocArray<LongVar>(1)
            maxWait.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrinting3DModel2_10(query(this@Printing3DModel.ptr, guidOf(0xc92069c7u, 0xc841u, 0x47f3u, 0xa84ea149fd08b657uL)), printing3DFaceReductionOptions?.ptr, byValue(s1, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xec5345bu, 0xb37au, 0x5cd5u, 0x83d79590cdf445b5uL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun repairWithProgressAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrinting3DModel2_11(query(this@Printing3DModel.ptr, guidOf(0xc92069c7u, 0xc841u, 0x47f3u, 0xa84ea149fd08b657uL)), out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xec5345bu, 0xb37au, 0x5cd5u, 0x83d79590cdf445b5uL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2d012ef0u, 0x52fbu, 0x919au, 0x77b04b1a3b80324fuL)
    }
}

private fun abiIPrinting3DModelTexture_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DModelTexture_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DModelTexture_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DModelTexture_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrinting3DModelTexture_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DModelTexture_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class Printing3DModelTexture(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Graphics.Printing3D.Printing3DModelTexture"))
    var textureResource: windows.graphics.printing3d.Printing3DTextureResource?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DModelTexture_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DTextureResource(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPrinting3DModelTexture_7(ptr, value?.ptr))
        }
    var tileStyleU: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrinting3DModelTexture_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrinting3DModelTexture_9(ptr, value))
        }
    var tileStyleV: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrinting3DModelTexture_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrinting3DModelTexture_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5dafcf01u, 0xb59du, 0x483cu, 0x97bba4d546d1c75cuL)
    }
}

object Printing3DModelUnit {
    const val Meter: Int = 0
    const val Micron: Int = 1
    const val Millimeter: Int = 2
    const val Centimeter: Int = 3
    const val Inch: Int = 4
    const val Foot: Int = 5
}

private fun abiIPrinting3DMultiplePropertyMaterial_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Printing3DMultiplePropertyMaterial(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Graphics.Printing3D.Printing3DMultiplePropertyMaterial"))
    val materialIndices: windows.graphics.printing3d.IVector_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DMultiplePropertyMaterial_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVector_UInt32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25a6254bu, 0xc6e9u, 0x484du, 0xa214a25e5776ba62uL)
    }
}

val IID_IVector_Printing3DMultiplePropertyMaterial: CValue<GUID> get() = guidOf(0xe2196da6u, 0x6a29u, 0x59a2u, 0x9dd693062f44baaduL)

val IID_IVectorView_Printing3DMultiplePropertyMaterial: CValue<GUID> get() = guidOf(0xac971e5eu, 0xac32u, 0x587bu, 0xa701fbbe6af1b112uL)

class IVectorView_Printing3DMultiplePropertyMaterial(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DMultiplePropertyMaterial?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DMultiplePropertyMaterial? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10902(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DMultiplePropertyMaterial(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10903(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac971e5eu, 0xac32u, 0x587bu, 0xa701fbbe6af1b112uL)
    }
}

class IVector_Printing3DMultiplePropertyMaterial(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DMultiplePropertyMaterial?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DMultiplePropertyMaterial? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_10900(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DMultiplePropertyMaterial(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_10901(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.graphics.printing3d.IVectorView_Printing3DMultiplePropertyMaterial? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_10904(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVectorView_Printing3DMultiplePropertyMaterial(it) }
    }
    operator fun set(index: UInt, value0: windows.graphics.printing3d.Printing3DMultiplePropertyMaterial?): Unit = memScoped {
        checkHresult(abiIVector_1_10_10905(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.graphics.printing3d.Printing3DMultiplePropertyMaterial?): Unit = memScoped {
        checkHresult(abiIVector_1_11_10906(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_10907(ptr, index))
        Unit
    }
    fun append(value0: windows.graphics.printing3d.Printing3DMultiplePropertyMaterial?): Unit = memScoped {
        checkHresult(abiIVector_1_13_10908(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_10909(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_10910(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2196da6u, 0x6a29u, 0x59a2u, 0x9dd693062f44baaduL)
    }
}

private fun abiIPrinting3DMultiplePropertyMaterialGroup_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DMultiplePropertyMaterialGroup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DMultiplePropertyMaterialGroup_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DMultiplePropertyMaterialGroupFactory_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class Printing3DMultiplePropertyMaterialGroup(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(MaterialGroupId: UInt) : this(newPrinting3DMultiplePropertyMaterialGroup0(MaterialGroupId))
    val multipleProperties: windows.graphics.printing3d.IVector_Printing3DMultiplePropertyMaterial? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DMultiplePropertyMaterialGroup_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVector_Printing3DMultiplePropertyMaterial(it) }
    }
    val materialGroupIndices: windows.graphics.printing3d.IVector_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DMultiplePropertyMaterialGroup_7(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVector_UInt32(it) }
    }
    val materialGroupId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrinting3DMultiplePropertyMaterialGroup_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0950519u, 0xaeb9u, 0x4515u, 0xa39ba088fbbb277cuL)
    }
}

private fun newPrinting3DMultiplePropertyMaterialGroup0(MaterialGroupId: UInt): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPrinting3DMultiplePropertyMaterialGroupFactory_6(factory("Windows.Graphics.Printing3D.Printing3DMultiplePropertyMaterialGroup", guidOf(0x323e196eu, 0xd4c6u, 0x451eu, 0xa8144d78a210fe53uL)), MaterialGroupId, out.ptr))
    out.value!!
}

object Printing3DObjectType {
    const val Model: Int = 0
    const val Support: Int = 1
    const val Others: Int = 2
}

object Printing3DPackageCompression {
    const val Low: Int = 0
    const val Medium: Int = 1
    const val High: Int = 2
}

private fun abiIPrinting3DTexture2CoordMaterial_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DTexture2CoordMaterial_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DTexture2CoordMaterial_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DTexture2CoordMaterial_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIPrinting3DTexture2CoordMaterial_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DTexture2CoordMaterial_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

class Printing3DTexture2CoordMaterial(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Graphics.Printing3D.Printing3DTexture2CoordMaterial"))
    var texture: windows.graphics.printing3d.Printing3DModelTexture?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DTexture2CoordMaterial_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DModelTexture(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPrinting3DTexture2CoordMaterial_7(ptr, value?.ptr))
        }
    var u: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPrinting3DTexture2CoordMaterial_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrinting3DTexture2CoordMaterial_9(ptr, value))
        }
    var v: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPrinting3DTexture2CoordMaterial_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrinting3DTexture2CoordMaterial_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d844bfbu, 0x7e9u, 0x4986u, 0x98338dd3d48c6859uL)
    }
}

val IID_IVector_Printing3DTexture2CoordMaterial: CValue<GUID> get() = guidOf(0xf16fbf2cu, 0xc783u, 0x5edfu, 0xad7b7fb7eacf1501uL)

val IID_IVectorView_Printing3DTexture2CoordMaterial: CValue<GUID> get() = guidOf(0x155500ddu, 0xf08au, 0x5b43u, 0x87148bc01794ce23uL)

class IVectorView_Printing3DTexture2CoordMaterial(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DTexture2CoordMaterial?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DTexture2CoordMaterial? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10902(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DTexture2CoordMaterial(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10903(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x155500ddu, 0xf08au, 0x5b43u, 0x87148bc01794ce23uL)
    }
}

class IVector_Printing3DTexture2CoordMaterial(ptr: COpaquePointer) : ComVector<windows.graphics.printing3d.Printing3DTexture2CoordMaterial?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing3d.Printing3DTexture2CoordMaterial? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_10900(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DTexture2CoordMaterial(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_10901(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.graphics.printing3d.IVectorView_Printing3DTexture2CoordMaterial? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_10904(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVectorView_Printing3DTexture2CoordMaterial(it) }
    }
    operator fun set(index: UInt, value0: windows.graphics.printing3d.Printing3DTexture2CoordMaterial?): Unit = memScoped {
        checkHresult(abiIVector_1_10_10905(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.graphics.printing3d.Printing3DTexture2CoordMaterial?): Unit = memScoped {
        checkHresult(abiIVector_1_11_10906(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_10907(ptr, index))
        Unit
    }
    fun append(value0: windows.graphics.printing3d.Printing3DTexture2CoordMaterial?): Unit = memScoped {
        checkHresult(abiIVector_1_13_10908(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_10909(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_10910(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf16fbf2cu, 0xc783u, 0x5edfu, 0xad7b7fb7eacf1501uL)
    }
}

private fun abiIPrinting3DTexture2CoordMaterialGroup_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DTexture2CoordMaterialGroup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DTexture2CoordMaterialGroup2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DTexture2CoordMaterialGroup2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DTexture2CoordMaterialGroupFactory_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class Printing3DTexture2CoordMaterialGroup(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(MaterialGroupId: UInt) : this(newPrinting3DTexture2CoordMaterialGroup0(MaterialGroupId))
    val texture2Coords: windows.graphics.printing3d.IVector_Printing3DTexture2CoordMaterial? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DTexture2CoordMaterialGroup_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing3d.IVector_Printing3DTexture2CoordMaterial(it) }
    }
    val materialGroupId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrinting3DTexture2CoordMaterialGroup_7(ptr, out.ptr))
        out.value
    }
    var texture: windows.graphics.printing3d.Printing3DModelTexture?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DTexture2CoordMaterialGroup2_6(query(this@Printing3DTexture2CoordMaterialGroup.ptr, guidOf(0x69fbdbbau, 0xb12eu, 0x429bu, 0x8386df5284f6e80fuL)), out.ptr))
        out.value?.let { windows.graphics.printing3d.Printing3DModelTexture(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPrinting3DTexture2CoordMaterialGroup2_7(query(this@Printing3DTexture2CoordMaterialGroup.ptr, guidOf(0x69fbdbbau, 0xb12eu, 0x429bu, 0x8386df5284f6e80fuL)), value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x627d7ca7u, 0x6d90u, 0x4fb9u, 0x9fc49feff3dfa892uL)
    }
}

private fun newPrinting3DTexture2CoordMaterialGroup0(MaterialGroupId: UInt): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPrinting3DTexture2CoordMaterialGroupFactory_6(factory("Windows.Graphics.Printing3D.Printing3DTexture2CoordMaterialGroup", guidOf(0xcbb049b0u, 0x468au, 0x4c6fu, 0xb2a28eb8ba8dea48uL)), MaterialGroupId, out.ptr))
    out.value!!
}

object Printing3DTextureEdgeBehavior {
    const val None: Int = 0
    const val Wrap: Int = 1
    const val Mirror: Int = 2
    const val Clamp: Int = 3
}

private fun abiIPrinting3DTextureResource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DTextureResource_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DTextureResource_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinting3DTextureResource_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Printing3DTextureResource(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Graphics.Printing3D.Printing3DTextureResource"))
    var textureData: windows.storage.streams.IRandomAccessStreamWithContentType?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DTextureResource_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamWithContentType(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xcc254827u, 0x4b3du, 0x438fu, 0x923210c76bc7e038uL)) }
            checkHresult(abiIPrinting3DTextureResource_7(ptr, q0))
        }
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrinting3DTextureResource_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrinting3DTextureResource_9(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa70df32du, 0x6ab1u, 0x44aeu, 0xbc45a27382c0d38cuL)
    }
}

