@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.storage.pickers

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIVector_1_6_19157(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_19158(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_19159(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_19160(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19159(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19160(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIVector_1_8_19161(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_19162(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_19163(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_19164(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_19165(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_19166(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_19167(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_19168(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_19169(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_19170(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_19168(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_19169(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_19170(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_19171(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FileExtensionVector(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_19157(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_19158(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.storage.pickers.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_19161(ptr, out.ptr))
        out.value?.let { windows.storage.pickers.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_19162(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_19163(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_19164(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_19165(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_19166(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_19167(ptr))
        Unit
    }
    fun first(): windows.storage.pickers.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_19171(query(this@FileExtensionVector.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)), out.ptr))
        out.value?.let { windows.storage.pickers.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIFileOpenPicker2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileOpenPicker2_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFileOpenPicker2_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IAsyncOperation_StorageFile: CValue<GUID> get() = guidOf(0x5e52f8ceu, 0xacedu, 0x5a42u, 0x95b4f674dd84885euL)

private fun abiIFileOpenPickerWithOperationId_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFileOpenPicker_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileOpenPicker_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFileOpenPicker_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileOpenPicker_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileOpenPicker_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileOpenPicker_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFileOpenPicker_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileOpenPicker_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_19157(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_19158(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.storage.pickers.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_19161(ptr, out.ptr))
        out.value?.let { windows.storage.pickers.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_19162(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_19163(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_19164(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_19165(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_19166(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_19167(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIFileOpenPicker_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileOpenPicker_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_StorageFile: CValue<GUID> get() = guidOf(0x3362e33u, 0xe413u, 0x5f29u, 0x97d048a4780935f9uL)

private fun abiIFileOpenPicker_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_StorageFile(ptr: COpaquePointer) : ComVector<windows.storage.StorageFile?>(ptr) {
    override operator fun get(index: UInt): windows.storage.StorageFile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19159(ptr, index, out.ptr))
        out.value?.let { windows.storage.StorageFile(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19160(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80646519u, 0x5e2au, 0x595du, 0xa8cd2a24b4067f1buL)
    }
}

private fun abiIFileOpenPicker3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileOpenPickerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileOpenPickerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class FileOpenPicker(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Storage.Pickers.FileOpenPicker"))
    val continuationData: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileOpenPicker2_6(query(this@FileOpenPicker.ptr, guidOf(0x8ceb6cd2u, 0xb446u, 0x46f7u, 0xb26590f8e55ad650uL)), out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    fun pickSingleFileAndContinue(): Unit = memScoped {
        checkHresult(abiIFileOpenPicker2_7(query(this@FileOpenPicker.ptr, guidOf(0x8ceb6cd2u, 0xb446u, 0x46f7u, 0xb26590f8e55ad650uL))))
        Unit
    }
    fun pickMultipleFilesAndContinue(): Unit = memScoped {
        checkHresult(abiIFileOpenPicker2_8(query(this@FileOpenPicker.ptr, guidOf(0x8ceb6cd2u, 0xb446u, 0x46f7u, 0xb26590f8e55ad650uL))))
        Unit
    }
    suspend fun pickSingleFileAsync(pickerOperationId: String): windows.storage.StorageFile? {
        val operation = memScoped {
            val h0 = hstringOf(pickerOperationId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFileOpenPickerWithOperationId_6(query(this@FileOpenPicker.ptr, guidOf(0x3f57b569u, 0x2522u, 0x4ca5u, 0xaa73a15509f1fcbfuL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe521c894u, 0x2c26u, 0x5946u, 0x9e612b5e188d01eduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.StorageFile(it) }
            }
        }
    }
    var viewMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFileOpenPicker_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFileOpenPicker_7(ptr, value))
        }
    var settingsIdentifier: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileOpenPicker_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIFileOpenPicker_9(ptr, h0))
        }
    var suggestedStartLocation: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFileOpenPicker_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFileOpenPicker_11(ptr, value))
        }
    var commitButtonText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileOpenPicker_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIFileOpenPicker_13(ptr, h0))
        }
    val fileTypeFilter: windows.storage.pickers.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileOpenPicker_14(ptr, out.ptr))
        out.value?.let { windows.storage.pickers.IVector_String(it) }
    }
    suspend fun pickSingleFileAsync(): windows.storage.StorageFile? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFileOpenPicker_15(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe521c894u, 0x2c26u, 0x5946u, 0x9e612b5e188d01eduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.StorageFile(it) }
            }
        }
    }
    suspend fun pickMultipleFilesAsync(): windows.storage.pickers.IVectorView_StorageFile? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFileOpenPicker_16(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xcb4206c5u, 0x988u, 0x5104u, 0xafa9253c298f86fduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.pickers.IVectorView_StorageFile(it) }
            }
        }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileOpenPicker3_6(query(this@FileOpenPicker.ptr, guidOf(0xd9a5c5b3u, 0xc5dcu, 0x5b98u, 0xbd80a8d0ca0584d8uL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ca8278au, 0x12c5u, 0x4c5fu, 0x897794547793c241uL)
        suspend fun resumePickSingleFileAsync(): windows.storage.StorageFile? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileOpenPickerStatics_6(factory("Windows.Storage.Pickers.FileOpenPicker", guidOf(0x6821573bu, 0x2f02u, 0x4833u, 0x96d4abbfad72b67buL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xe521c894u, 0x2c26u, 0x5946u, 0x9e612b5e188d01eduL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.storage.StorageFile(it) }
                }
            }
        }
    
        fun createForUser(user: windows.system.User?): windows.storage.pickers.FileOpenPicker? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFileOpenPickerStatics2_6(factory("Windows.Storage.Pickers.FileOpenPicker", guidOf(0xe8917415u, 0xedddu, 0x5c98u, 0xb6f3366fdfcad392uL)), user?.ptr, out.ptr))
            out.value?.let { windows.storage.pickers.FileOpenPicker(it) }
        }
    
    }
}

private fun abiIMap_2_6_19190(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_19191(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_19192(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_IVector_String: CValue<GUID> get() = guidOf(0x153f9c9cu, 0xd22au, 0x5c9eu, 0x9c748b85c908b000uL)

private fun abiIMapView_2_6_19193(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_19194(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_19195(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_IVector_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.storage.pickers.IVector_String? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_19193(ptr, h0, out.ptr))
        out.value?.let { windows.storage.pickers.IVector_String(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_19194(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_19195(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x153f9c9cu, 0xd22au, 0x5c9eu, 0x9c748b85c908b000uL)
    }
}

private fun abiIMap_2_9_19196(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_19197(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_19198(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_19199(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterator_IKeyValuePair_String_IVector_String: CValue<GUID> get() = guidOf(0xa11824c9u, 0xe458u, 0x502au, 0xafd8ce3ce0abd6feuL)

val IID_IKeyValuePair_String_IVector_String: CValue<GUID> get() = guidOf(0x174f26c7u, 0x79eau, 0x5f7cu, 0xbd70ac4457f2cac8uL)

private fun abiIKeyValuePair_2_6_19200(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyValuePair_2_7_19201(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IKeyValuePair_String_IVector_String(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6_19200(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: windows.storage.pickers.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_19201(ptr, out.ptr))
        out.value?.let { windows.storage.pickers.IVector_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x174f26c7u, 0x79eau, 0x5f7cu, 0xbd70ac4457f2cac8uL)
    }
}

class IIterator_IKeyValuePair_String_IVector_String(ptr: COpaquePointer) : ComIterator<windows.storage.pickers.IKeyValuePair_String_IVector_String?>(ptr) {
    override val current: windows.storage.pickers.IKeyValuePair_String_IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_19168(ptr, out.ptr))
        out.value?.let { windows.storage.pickers.IKeyValuePair_String_IVector_String(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_19169(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_19170(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa11824c9u, 0xe458u, 0x502au, 0xafd8ce3ce0abd6feuL)
    }
}

class FilePickerFileTypesOrderedMap(ptr: COpaquePointer) : ComIterable<windows.storage.pickers.IKeyValuePair_String_IVector_String?>(ptr) {
    fun lookup(key: String): windows.storage.pickers.IVector_String? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_19190(ptr, h0, out.ptr))
        out.value?.let { windows.storage.pickers.IVector_String(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_19191(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_19192(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.storage.pickers.IMapView_String_IVector_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_19196(ptr, out.ptr))
        out.value?.let { windows.storage.pickers.IMapView_String_IVector_String(it) }
    }
    fun insert(key: String, value0: Inspectable?): Boolean = memScoped {
        val h0 = hstringOf(key)
        val q1 = value0?.let { query(it.ptr, guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)) }
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_19197(ptr, h0, q1, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_19198(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_19199(ptr))
        Unit
    }
    override fun first(): windows.storage.pickers.IIterator_IKeyValuePair_String_IVector_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_19171(query(this@FilePickerFileTypesOrderedMap.ptr, guidOf(0x4fed2669u, 0xd0d3u, 0x59f6u, 0x91d995902d728d6auL)), out.ptr))
        out.value?.let { windows.storage.pickers.IIterator_IKeyValuePair_String_IVector_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe475ca9du, 0x6afbu, 0x5992u, 0x993e53e6ef7a9ecduL)
    }
}

val IID_IIterator_StorageFile: CValue<GUID> get() = guidOf(0x43e29f53u, 0x298u, 0x55aau, 0xa6c84edd323d9598uL)

class IIterator_StorageFile(ptr: COpaquePointer) : ComIterator<windows.storage.StorageFile?>(ptr) {
    override val current: windows.storage.StorageFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_19168(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFile(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_19169(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_19170(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43e29f53u, 0x298u, 0x55aau, 0xa6c84edd323d9598uL)
    }
}

class FilePickerSelectedFilesArray(ptr: COpaquePointer) : ComVector<windows.storage.StorageFile?>(ptr) {
    override operator fun get(index: UInt): windows.storage.StorageFile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19159(ptr, index, out.ptr))
        out.value?.let { windows.storage.StorageFile(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19160(ptr, out.ptr))
        out.value
    }
    fun first(): windows.storage.pickers.IIterator_StorageFile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_19171(query(this@FilePickerSelectedFilesArray.ptr, guidOf(0x9ac00304u, 0x83eau, 0x5688u, 0x87b6ae38aab65d0buL)), out.ptr))
        out.value?.let { windows.storage.pickers.IIterator_StorageFile(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80646519u, 0x5e2au, 0x595du, 0xa8cd2a24b4067f1buL)
    }
}

private fun abiIFileSavePicker2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSavePicker2_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFileSavePicker3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSavePicker3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSavePicker_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSavePicker_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSavePicker_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSavePicker_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFileSavePicker_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSavePicker_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMap_String_IVector_String: CValue<GUID> get() = guidOf(0xe475ca9du, 0x6afbu, 0x5992u, 0x993e53e6ef7a9ecduL)

class IMap_String_IVector_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.storage.pickers.IVector_String? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_19190(ptr, h0, out.ptr))
        out.value?.let { windows.storage.pickers.IVector_String(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_19191(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_19192(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.storage.pickers.IMapView_String_IVector_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_19196(ptr, out.ptr))
        out.value?.let { windows.storage.pickers.IMapView_String_IVector_String(it) }
    }
    fun insert(key: String, value0: Inspectable?): Boolean = memScoped {
        val h0 = hstringOf(key)
        val q1 = value0?.let { query(it.ptr, guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)) }
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_19197(ptr, h0, q1, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_19198(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_19199(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe475ca9du, 0x6afbu, 0x5992u, 0x993e53e6ef7a9ecduL)
    }
}

private fun abiIFileSavePicker_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSavePicker_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSavePicker_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSavePicker_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSavePicker_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSavePicker_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSavePicker_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSavePicker_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSavePicker4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSavePickerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class FileSavePicker(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Storage.Pickers.FileSavePicker"))
    val continuationData: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileSavePicker2_6(query(this@FileSavePicker.ptr, guidOf(0xec313a2u, 0xd24bu, 0x449au, 0x8197e89104fd42ccuL)), out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    fun pickSaveFileAndContinue(): Unit = memScoped {
        checkHresult(abiIFileSavePicker2_7(query(this@FileSavePicker.ptr, guidOf(0xec313a2u, 0xd24bu, 0x449au, 0x8197e89104fd42ccuL))))
        Unit
    }
    var enterpriseId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileSavePicker3_6(query(this@FileSavePicker.ptr, guidOf(0x698aec69u, 0xba3cu, 0x4e51u, 0xbd904abcbbf4cfafuL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIFileSavePicker3_7(query(this@FileSavePicker.ptr, guidOf(0x698aec69u, 0xba3cu, 0x4e51u, 0xbd904abcbbf4cfafuL)), h0))
        }
    var settingsIdentifier: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileSavePicker_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIFileSavePicker_7(ptr, h0))
        }
    var suggestedStartLocation: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFileSavePicker_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFileSavePicker_9(ptr, value))
        }
    var commitButtonText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileSavePicker_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIFileSavePicker_11(ptr, h0))
        }
    val fileTypeChoices: windows.storage.pickers.IMap_String_IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileSavePicker_12(ptr, out.ptr))
        out.value?.let { windows.storage.pickers.IMap_String_IVector_String(it) }
    }
    var defaultFileExtension: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileSavePicker_13(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIFileSavePicker_14(ptr, h0))
        }
    var suggestedSaveFile: windows.storage.StorageFile?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileSavePicker_15(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFile(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIFileSavePicker_16(ptr, value?.ptr))
        }
    var suggestedFileName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileSavePicker_17(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIFileSavePicker_18(ptr, h0))
        }
    suspend fun pickSaveFileAsync(): windows.storage.StorageFile? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFileSavePicker_19(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe521c894u, 0x2c26u, 0x5946u, 0x9e612b5e188d01eduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.StorageFile(it) }
            }
        }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileSavePicker4_6(query(this@FileSavePicker.ptr, guidOf(0xe7d83a5au, 0xddfau, 0x5de0u, 0x8b70c842c21988ecuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3286ffcbu, 0x617fu, 0x4cc5u, 0xaf6ab3fdf29ad145uL)
        fun createForUser(user: windows.system.User?): windows.storage.pickers.FileSavePicker? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFileSavePickerStatics_6(factory("Windows.Storage.Pickers.FileSavePicker", guidOf(0x28e3cf9eu, 0x961cu, 0x5e2cu, 0xaed7e64737f4ce37uL)), user?.ptr, out.ptr))
            out.value?.let { windows.storage.pickers.FileSavePicker(it) }
        }
    
    }
}

private fun abiIFolderPicker2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFolderPicker2_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFolderPicker_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFolderPicker_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFolderPicker_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFolderPicker_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFolderPicker_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFolderPicker_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFolderPicker_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFolderPicker_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFolderPicker_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_StorageFolder: CValue<GUID> get() = guidOf(0x6be9e7d7u, 0xe83au, 0x5cbcu, 0x802c1768960b52c3uL)

private fun abiIFolderPicker_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFolderPicker3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFolderPickerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class FolderPicker(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Storage.Pickers.FolderPicker"))
    val continuationData: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFolderPicker2_6(query(this@FolderPicker.ptr, guidOf(0x8eb3ba97u, 0xdc85u, 0x4616u, 0xbe949660881f2f5duL)), out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    fun pickFolderAndContinue(): Unit = memScoped {
        checkHresult(abiIFolderPicker2_7(query(this@FolderPicker.ptr, guidOf(0x8eb3ba97u, 0xdc85u, 0x4616u, 0xbe949660881f2f5duL))))
        Unit
    }
    var viewMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFolderPicker_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFolderPicker_7(ptr, value))
        }
    var settingsIdentifier: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFolderPicker_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIFolderPicker_9(ptr, h0))
        }
    var suggestedStartLocation: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFolderPicker_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFolderPicker_11(ptr, value))
        }
    var commitButtonText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFolderPicker_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIFolderPicker_13(ptr, h0))
        }
    val fileTypeFilter: windows.storage.pickers.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFolderPicker_14(ptr, out.ptr))
        out.value?.let { windows.storage.pickers.IVector_String(it) }
    }
    suspend fun pickSingleFolderAsync(): windows.storage.StorageFolder? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFolderPicker_15(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc211026eu, 0x9e63u, 0x5452u, 0xba543a07d6a96874uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.StorageFolder(it) }
            }
        }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFolderPicker3_6(query(this@FolderPicker.ptr, guidOf(0x673b1e29u, 0xd326u, 0x53c0u, 0xbd24a25c714cee36uL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84f7799u, 0xf3fbu, 0x400au, 0x99b17b4a772fd60duL)
        fun createForUser(user: windows.system.User?): windows.storage.pickers.FolderPicker? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFolderPickerStatics_6(factory("Windows.Storage.Pickers.FolderPicker", guidOf(0x9be34740u, 0x7ca1u, 0x5942u, 0xa3c846f2551ecff3uL)), user?.ptr, out.ptr))
            out.value?.let { windows.storage.pickers.FolderPicker(it) }
        }
    
    }
}

object PickerLocationId {
    const val DocumentsLibrary: Int = 0
    const val ComputerFolder: Int = 1
    const val Desktop: Int = 2
    const val Downloads: Int = 3
    const val HomeGroup: Int = 4
    const val MusicLibrary: Int = 5
    const val PicturesLibrary: Int = 6
    const val VideosLibrary: Int = 7
    const val Objects3D: Int = 8
    const val Unspecified: Int = 9
}

object PickerViewMode {
    const val List: Int = 0
    const val Thumbnail: Int = 1
}

