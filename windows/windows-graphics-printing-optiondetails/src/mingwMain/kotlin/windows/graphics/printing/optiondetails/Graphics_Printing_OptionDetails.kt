@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.graphics.printing.optiondetails

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIPrintCustomOptionDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintCustomOptionDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IPrintCustomOptionDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintCustomOptionDetails_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintCustomOptionDetails_6(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe32bde1cu, 0x28afu, 0x4b90u, 0x95daa3acf320b929uL)
    }
}

val IID_IVectorView_Object: CValue<GUID> get() = guidOf(0xa6487363u, 0xb074u, 0x5c60u, 0xab16866dce4ee54duL)

private fun abiIVectorView_1_6_10476(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_10477(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_Object(ptr: COpaquePointer) : ComVector<Inspectable?>(ptr) {
    override operator fun get(index: UInt): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10476(ptr, index, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10477(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6487363u, 0xb074u, 0x5c60u, 0xab16866dce4ee54duL)
    }
}

private fun abiIPrintItemListOptionDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IPrintItemListOptionDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val items: windows.graphics.printing.optiondetails.IVectorView_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintItemListOptionDetails_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.optiondetails.IVectorView_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a2257bfu, 0xfe61u, 0x43d8u, 0xa24fa3f6ab7320e7uL)
    }
}

private fun abiIPrintNumberOptionDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintNumberOptionDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IPrintNumberOptionDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val minValue: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintNumberOptionDetails_6(ptr, out.ptr))
        out.value
    }
    val maxValue: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintNumberOptionDetails_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d01bbafu, 0x645cu, 0x4de9u, 0x965f6fc6bbc47cabuL)
    }
}

private fun abiIPrintOptionDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintOptionDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintOptionDetails_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintOptionDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintOptionDetails_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintOptionDetails_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPrintOptionDetails_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintOptionDetails_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IPrintOptionDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val optionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val optionType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintOptionDetails_7(ptr, out.ptr))
        out.value
    }
    var errorText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintOptionDetails_8(ptr, h0))
        }
    var state: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintOptionDetails_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintOptionDetails_10(ptr, value))
        }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_12(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun trySetValue(value0: Inspectable?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintOptionDetails_13(ptr, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x390686cfu, 0xd682u, 0x495fu, 0xadfed7333f5c1808uL)
    }
}

private fun abiIPrintTextOptionDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IPrintTextOptionDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val maxCharacters: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintTextOptionDetails_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad75e563u, 0x5ce4u, 0x46bcu, 0x9918ab9fad144c5buL)
    }
}

private fun abiIPrintBindingOptionDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintBindingOptionDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintBindingOptionDetails_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintBindingOptionDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintBindingOptionDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val optionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val optionType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintOptionDetails_7(ptr, out.ptr))
        out.value
    }
    var errorText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintOptionDetails_8(ptr, h0))
        }
    var state: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintOptionDetails_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintOptionDetails_10(ptr, value))
        }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_12(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun trySetValue(value0: Inspectable?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintOptionDetails_13(ptr, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    val items: windows.graphics.printing.optiondetails.IVectorView_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintItemListOptionDetails_6(query(this@PrintBindingOptionDetails.ptr, guidOf(0x9a2257bfu, 0xfe61u, 0x43d8u, 0xa24fa3f6ab7320e7uL)), out.ptr))
        out.value?.let { windows.graphics.printing.optiondetails.IVectorView_Object(it) }
    }
    var warningText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintBindingOptionDetails_7(query(this@PrintBindingOptionDetails.ptr, guidOf(0xc3f4cc98u, 0x9564u, 0x4f16u, 0xa055a98b9a49e9d3uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintBindingOptionDetails_6(query(this@PrintBindingOptionDetails.ptr, guidOf(0xc3f4cc98u, 0x9564u, 0x4f16u, 0xa055a98b9a49e9d3uL)), h0))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintBindingOptionDetails_9(query(this@PrintBindingOptionDetails.ptr, guidOf(0xc3f4cc98u, 0x9564u, 0x4f16u, 0xa055a98b9a49e9d3uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintBindingOptionDetails_8(query(this@PrintBindingOptionDetails.ptr, guidOf(0xc3f4cc98u, 0x9564u, 0x4f16u, 0xa055a98b9a49e9d3uL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x390686cfu, 0xd682u, 0x495fu, 0xadfed7333f5c1808uL)
    }
}

private fun abiIPrintBorderingOptionDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintBorderingOptionDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintBorderingOptionDetails_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintBorderingOptionDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintBorderingOptionDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val optionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val optionType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintOptionDetails_7(ptr, out.ptr))
        out.value
    }
    var errorText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintOptionDetails_8(ptr, h0))
        }
    var state: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintOptionDetails_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintOptionDetails_10(ptr, value))
        }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_12(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun trySetValue(value0: Inspectable?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintOptionDetails_13(ptr, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    val items: windows.graphics.printing.optiondetails.IVectorView_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintItemListOptionDetails_6(query(this@PrintBorderingOptionDetails.ptr, guidOf(0x9a2257bfu, 0xfe61u, 0x43d8u, 0xa24fa3f6ab7320e7uL)), out.ptr))
        out.value?.let { windows.graphics.printing.optiondetails.IVectorView_Object(it) }
    }
    var warningText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintBorderingOptionDetails_7(query(this@PrintBorderingOptionDetails.ptr, guidOf(0x4d73bc8fu, 0xfb53u, 0x4eb2u, 0x985f1d91de0b7639uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintBorderingOptionDetails_6(query(this@PrintBorderingOptionDetails.ptr, guidOf(0x4d73bc8fu, 0xfb53u, 0x4eb2u, 0x985f1d91de0b7639uL)), h0))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintBorderingOptionDetails_9(query(this@PrintBorderingOptionDetails.ptr, guidOf(0x4d73bc8fu, 0xfb53u, 0x4eb2u, 0x985f1d91de0b7639uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintBorderingOptionDetails_8(query(this@PrintBorderingOptionDetails.ptr, guidOf(0x4d73bc8fu, 0xfb53u, 0x4eb2u, 0x985f1d91de0b7639uL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x390686cfu, 0xd682u, 0x495fu, 0xadfed7333f5c1808uL)
    }
}

private fun abiIPrintCollationOptionDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintCollationOptionDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintCollationOptionDetails_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintCollationOptionDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintCollationOptionDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val optionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val optionType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintOptionDetails_7(ptr, out.ptr))
        out.value
    }
    var errorText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintOptionDetails_8(ptr, h0))
        }
    var state: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintOptionDetails_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintOptionDetails_10(ptr, value))
        }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_12(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun trySetValue(value0: Inspectable?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintOptionDetails_13(ptr, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    val items: windows.graphics.printing.optiondetails.IVectorView_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintItemListOptionDetails_6(query(this@PrintCollationOptionDetails.ptr, guidOf(0x9a2257bfu, 0xfe61u, 0x43d8u, 0xa24fa3f6ab7320e7uL)), out.ptr))
        out.value?.let { windows.graphics.printing.optiondetails.IVectorView_Object(it) }
    }
    var warningText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintCollationOptionDetails_7(query(this@PrintCollationOptionDetails.ptr, guidOf(0xd6abb166u, 0xa5a6u, 0x40dcu, 0xacc3739f28f1e5d3uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintCollationOptionDetails_6(query(this@PrintCollationOptionDetails.ptr, guidOf(0xd6abb166u, 0xa5a6u, 0x40dcu, 0xacc3739f28f1e5d3uL)), h0))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintCollationOptionDetails_9(query(this@PrintCollationOptionDetails.ptr, guidOf(0xd6abb166u, 0xa5a6u, 0x40dcu, 0xacc3739f28f1e5d3uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintCollationOptionDetails_8(query(this@PrintCollationOptionDetails.ptr, guidOf(0xd6abb166u, 0xa5a6u, 0x40dcu, 0xacc3739f28f1e5d3uL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x390686cfu, 0xd682u, 0x495fu, 0xadfed7333f5c1808uL)
    }
}

private fun abiIPrintColorModeOptionDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintColorModeOptionDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintColorModeOptionDetails_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintColorModeOptionDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintColorModeOptionDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val optionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val optionType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintOptionDetails_7(ptr, out.ptr))
        out.value
    }
    var errorText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintOptionDetails_8(ptr, h0))
        }
    var state: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintOptionDetails_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintOptionDetails_10(ptr, value))
        }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_12(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun trySetValue(value0: Inspectable?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintOptionDetails_13(ptr, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    val items: windows.graphics.printing.optiondetails.IVectorView_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintItemListOptionDetails_6(query(this@PrintColorModeOptionDetails.ptr, guidOf(0x9a2257bfu, 0xfe61u, 0x43d8u, 0xa24fa3f6ab7320e7uL)), out.ptr))
        out.value?.let { windows.graphics.printing.optiondetails.IVectorView_Object(it) }
    }
    var warningText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintColorModeOptionDetails_7(query(this@PrintColorModeOptionDetails.ptr, guidOf(0xdba97704u, 0xf1d6u, 0x4843u, 0xa4849b447cdcf3b6uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintColorModeOptionDetails_6(query(this@PrintColorModeOptionDetails.ptr, guidOf(0xdba97704u, 0xf1d6u, 0x4843u, 0xa4849b447cdcf3b6uL)), h0))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintColorModeOptionDetails_9(query(this@PrintColorModeOptionDetails.ptr, guidOf(0xdba97704u, 0xf1d6u, 0x4843u, 0xa4849b447cdcf3b6uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintColorModeOptionDetails_8(query(this@PrintColorModeOptionDetails.ptr, guidOf(0xdba97704u, 0xf1d6u, 0x4843u, 0xa4849b447cdcf3b6uL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x390686cfu, 0xd682u, 0x495fu, 0xadfed7333f5c1808uL)
    }
}

private fun abiIPrintCopiesOptionDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintCopiesOptionDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintCopiesOptionDetails_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintCopiesOptionDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintCopiesOptionDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val optionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val optionType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintOptionDetails_7(ptr, out.ptr))
        out.value
    }
    var errorText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintOptionDetails_8(ptr, h0))
        }
    var state: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintOptionDetails_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintOptionDetails_10(ptr, value))
        }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_12(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun trySetValue(value0: Inspectable?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintOptionDetails_13(ptr, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    val minValue: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintNumberOptionDetails_6(query(this@PrintCopiesOptionDetails.ptr, guidOf(0x4d01bbafu, 0x645cu, 0x4de9u, 0x965f6fc6bbc47cabuL)), out.ptr))
        out.value
    }
    val maxValue: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintNumberOptionDetails_7(query(this@PrintCopiesOptionDetails.ptr, guidOf(0x4d01bbafu, 0x645cu, 0x4de9u, 0x965f6fc6bbc47cabuL)), out.ptr))
        out.value
    }
    var warningText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintCopiesOptionDetails_7(query(this@PrintCopiesOptionDetails.ptr, guidOf(0x42053099u, 0x4339u, 0x4343u, 0x898d2c47b5e0c341uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintCopiesOptionDetails_6(query(this@PrintCopiesOptionDetails.ptr, guidOf(0x42053099u, 0x4339u, 0x4343u, 0x898d2c47b5e0c341uL)), h0))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintCopiesOptionDetails_9(query(this@PrintCopiesOptionDetails.ptr, guidOf(0x42053099u, 0x4339u, 0x4343u, 0x898d2c47b5e0c341uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintCopiesOptionDetails_8(query(this@PrintCopiesOptionDetails.ptr, guidOf(0x42053099u, 0x4339u, 0x4343u, 0x898d2c47b5e0c341uL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x390686cfu, 0xd682u, 0x495fu, 0xadfed7333f5c1808uL)
    }
}

private fun abiIPrintCustomItemDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintCustomItemDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintCustomItemDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintCustomItemDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val itemId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintCustomItemDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    var itemDisplayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintCustomItemDetails_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintCustomItemDetails_7(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5704b637u, 0x5c3au, 0x449au, 0xaa36b3291b1192fduL)
    }
}

private fun abiIPrintCustomItemListOptionDetails_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrintCustomItemListOptionDetails2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIPrintCustomItemListOptionDetails3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintCustomItemListOptionDetails3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintCustomItemListOptionDetails3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintCustomItemListOptionDetails3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintCustomItemListOptionDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val optionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val optionType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintOptionDetails_7(ptr, out.ptr))
        out.value
    }
    var errorText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintOptionDetails_8(ptr, h0))
        }
    var state: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintOptionDetails_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintOptionDetails_10(ptr, value))
        }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_12(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun trySetValue(value0: Inspectable?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintOptionDetails_13(ptr, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintCustomOptionDetails_7(query(this@PrintCustomItemListOptionDetails.ptr, guidOf(0xe32bde1cu, 0x28afu, 0x4b90u, 0x95daa3acf320b929uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintCustomOptionDetails_6(query(this@PrintCustomItemListOptionDetails.ptr, guidOf(0xe32bde1cu, 0x28afu, 0x4b90u, 0x95daa3acf320b929uL)), h0))
        }
    val items: windows.graphics.printing.optiondetails.IVectorView_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintItemListOptionDetails_6(query(this@PrintCustomItemListOptionDetails.ptr, guidOf(0x9a2257bfu, 0xfe61u, 0x43d8u, 0xa24fa3f6ab7320e7uL)), out.ptr))
        out.value?.let { windows.graphics.printing.optiondetails.IVectorView_Object(it) }
    }
    fun addItem(itemId: String, displayName: String): Unit = memScoped {
        val h0 = hstringOf(itemId)
        val h1 = hstringOf(displayName)
        checkHresult(abiIPrintCustomItemListOptionDetails_6(query(this@PrintCustomItemListOptionDetails.ptr, guidOf(0xa5fafd88u, 0x58f2u, 0x4ebdu, 0xb90f51e4f2944c5duL)), h0, h1))
        Unit
    }
    fun addItem(itemId: String, displayName: String, description: String, icon: Inspectable?): Unit = memScoped {
        val h0 = hstringOf(itemId)
        val h1 = hstringOf(displayName)
        val h2 = hstringOf(description)
        val q3 = icon?.let { query(it.ptr, guidOf(0xcc254827u, 0x4b3du, 0x438fu, 0x923210c76bc7e038uL)) }
        checkHresult(abiIPrintCustomItemListOptionDetails2_6(query(this@PrintCustomItemListOptionDetails.ptr, guidOf(0xc9d6353du, 0x651cu, 0x4a39u, 0x906e1091a1801bf1uL)), h0, h1, h2, q3))
        Unit
    }
    var warningText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintCustomItemListOptionDetails3_7(query(this@PrintCustomItemListOptionDetails.ptr, guidOf(0x4fa1b53fu, 0x3c34u, 0x4868u, 0xa407fc5eab259b21uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintCustomItemListOptionDetails3_6(query(this@PrintCustomItemListOptionDetails.ptr, guidOf(0x4fa1b53fu, 0x3c34u, 0x4868u, 0xa407fc5eab259b21uL)), h0))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintCustomItemListOptionDetails3_9(query(this@PrintCustomItemListOptionDetails.ptr, guidOf(0x4fa1b53fu, 0x3c34u, 0x4868u, 0xa407fc5eab259b21uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintCustomItemListOptionDetails3_8(query(this@PrintCustomItemListOptionDetails.ptr, guidOf(0x4fa1b53fu, 0x3c34u, 0x4868u, 0xa407fc5eab259b21uL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x390686cfu, 0xd682u, 0x495fu, 0xadfed7333f5c1808uL)
    }
}

private fun abiIPrintCustomTextOptionDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintCustomTextOptionDetails_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPrintCustomTextOptionDetails2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintCustomTextOptionDetails2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintCustomTextOptionDetails2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintCustomTextOptionDetails2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintCustomTextOptionDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val optionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val optionType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintOptionDetails_7(ptr, out.ptr))
        out.value
    }
    var errorText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintOptionDetails_8(ptr, h0))
        }
    var state: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintOptionDetails_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintOptionDetails_10(ptr, value))
        }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_12(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun trySetValue(value0: Inspectable?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintOptionDetails_13(ptr, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintCustomOptionDetails_7(query(this@PrintCustomTextOptionDetails.ptr, guidOf(0xe32bde1cu, 0x28afu, 0x4b90u, 0x95daa3acf320b929uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintCustomOptionDetails_6(query(this@PrintCustomTextOptionDetails.ptr, guidOf(0xe32bde1cu, 0x28afu, 0x4b90u, 0x95daa3acf320b929uL)), h0))
        }
    var maxCharacters: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintCustomTextOptionDetails_7(query(this@PrintCustomTextOptionDetails.ptr, guidOf(0x2ad171f8u, 0xc8bdu, 0x4905u, 0x91920d75136e8b31uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintCustomTextOptionDetails_6(query(this@PrintCustomTextOptionDetails.ptr, guidOf(0x2ad171f8u, 0xc8bdu, 0x4905u, 0x91920d75136e8b31uL)), value))
        }
    var warningText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintCustomTextOptionDetails2_7(query(this@PrintCustomTextOptionDetails.ptr, guidOf(0xcea70b54u, 0xb977u, 0x4718u, 0x83387ed2b0d86fe3uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintCustomTextOptionDetails2_6(query(this@PrintCustomTextOptionDetails.ptr, guidOf(0xcea70b54u, 0xb977u, 0x4718u, 0x83387ed2b0d86fe3uL)), h0))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintCustomTextOptionDetails2_9(query(this@PrintCustomTextOptionDetails.ptr, guidOf(0xcea70b54u, 0xb977u, 0x4718u, 0x83387ed2b0d86fe3uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintCustomTextOptionDetails2_8(query(this@PrintCustomTextOptionDetails.ptr, guidOf(0xcea70b54u, 0xb977u, 0x4718u, 0x83387ed2b0d86fe3uL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x390686cfu, 0xd682u, 0x495fu, 0xadfed7333f5c1808uL)
    }
}

private fun abiIPrintCustomToggleOptionDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintCustomToggleOptionDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintCustomToggleOptionDetails_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintCustomToggleOptionDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintCustomToggleOptionDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val optionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val optionType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintOptionDetails_7(ptr, out.ptr))
        out.value
    }
    var errorText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintOptionDetails_8(ptr, h0))
        }
    var state: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintOptionDetails_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintOptionDetails_10(ptr, value))
        }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_12(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun trySetValue(value0: Inspectable?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintOptionDetails_13(ptr, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintCustomOptionDetails_7(query(this@PrintCustomToggleOptionDetails.ptr, guidOf(0xe32bde1cu, 0x28afu, 0x4b90u, 0x95daa3acf320b929uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintCustomOptionDetails_6(query(this@PrintCustomToggleOptionDetails.ptr, guidOf(0xe32bde1cu, 0x28afu, 0x4b90u, 0x95daa3acf320b929uL)), h0))
        }
    var warningText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintCustomToggleOptionDetails_7(query(this@PrintCustomToggleOptionDetails.ptr, guidOf(0x9db4d514u, 0xe461u, 0x4608u, 0x8ee9db6f5ed073c6uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintCustomToggleOptionDetails_6(query(this@PrintCustomToggleOptionDetails.ptr, guidOf(0x9db4d514u, 0xe461u, 0x4608u, 0x8ee9db6f5ed073c6uL)), h0))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintCustomToggleOptionDetails_9(query(this@PrintCustomToggleOptionDetails.ptr, guidOf(0x9db4d514u, 0xe461u, 0x4608u, 0x8ee9db6f5ed073c6uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintCustomToggleOptionDetails_8(query(this@PrintCustomToggleOptionDetails.ptr, guidOf(0x9db4d514u, 0xe461u, 0x4608u, 0x8ee9db6f5ed073c6uL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x390686cfu, 0xd682u, 0x495fu, 0xadfed7333f5c1808uL)
    }
}

private fun abiIPrintDuplexOptionDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintDuplexOptionDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintDuplexOptionDetails_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintDuplexOptionDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintDuplexOptionDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val optionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val optionType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintOptionDetails_7(ptr, out.ptr))
        out.value
    }
    var errorText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintOptionDetails_8(ptr, h0))
        }
    var state: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintOptionDetails_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintOptionDetails_10(ptr, value))
        }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_12(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun trySetValue(value0: Inspectable?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintOptionDetails_13(ptr, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    val items: windows.graphics.printing.optiondetails.IVectorView_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintItemListOptionDetails_6(query(this@PrintDuplexOptionDetails.ptr, guidOf(0x9a2257bfu, 0xfe61u, 0x43d8u, 0xa24fa3f6ab7320e7uL)), out.ptr))
        out.value?.let { windows.graphics.printing.optiondetails.IVectorView_Object(it) }
    }
    var warningText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintDuplexOptionDetails_7(query(this@PrintDuplexOptionDetails.ptr, guidOf(0xfcd94591u, 0xd4a4u, 0x44fau, 0xb3fe42e0ba28d5aduL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintDuplexOptionDetails_6(query(this@PrintDuplexOptionDetails.ptr, guidOf(0xfcd94591u, 0xd4a4u, 0x44fau, 0xb3fe42e0ba28d5aduL)), h0))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintDuplexOptionDetails_9(query(this@PrintDuplexOptionDetails.ptr, guidOf(0xfcd94591u, 0xd4a4u, 0x44fau, 0xb3fe42e0ba28d5aduL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintDuplexOptionDetails_8(query(this@PrintDuplexOptionDetails.ptr, guidOf(0xfcd94591u, 0xd4a4u, 0x44fau, 0xb3fe42e0ba28d5aduL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x390686cfu, 0xd682u, 0x495fu, 0xadfed7333f5c1808uL)
    }
}

private fun abiIPrintHolePunchOptionDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintHolePunchOptionDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintHolePunchOptionDetails_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintHolePunchOptionDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintHolePunchOptionDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val optionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val optionType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintOptionDetails_7(ptr, out.ptr))
        out.value
    }
    var errorText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintOptionDetails_8(ptr, h0))
        }
    var state: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintOptionDetails_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintOptionDetails_10(ptr, value))
        }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_12(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun trySetValue(value0: Inspectable?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintOptionDetails_13(ptr, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    val items: windows.graphics.printing.optiondetails.IVectorView_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintItemListOptionDetails_6(query(this@PrintHolePunchOptionDetails.ptr, guidOf(0x9a2257bfu, 0xfe61u, 0x43d8u, 0xa24fa3f6ab7320e7uL)), out.ptr))
        out.value?.let { windows.graphics.printing.optiondetails.IVectorView_Object(it) }
    }
    var warningText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintHolePunchOptionDetails_7(query(this@PrintHolePunchOptionDetails.ptr, guidOf(0xa6de1f18u, 0x482cu, 0x4657u, 0x9d718ddddbea1e1euL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintHolePunchOptionDetails_6(query(this@PrintHolePunchOptionDetails.ptr, guidOf(0xa6de1f18u, 0x482cu, 0x4657u, 0x9d718ddddbea1e1euL)), h0))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintHolePunchOptionDetails_9(query(this@PrintHolePunchOptionDetails.ptr, guidOf(0xa6de1f18u, 0x482cu, 0x4657u, 0x9d718ddddbea1e1euL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintHolePunchOptionDetails_8(query(this@PrintHolePunchOptionDetails.ptr, guidOf(0xa6de1f18u, 0x482cu, 0x4657u, 0x9d718ddddbea1e1euL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x390686cfu, 0xd682u, 0x495fu, 0xadfed7333f5c1808uL)
    }
}

private fun abiIPrintMediaSizeOptionDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintMediaSizeOptionDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintMediaSizeOptionDetails_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintMediaSizeOptionDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintMediaSizeOptionDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val optionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val optionType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintOptionDetails_7(ptr, out.ptr))
        out.value
    }
    var errorText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintOptionDetails_8(ptr, h0))
        }
    var state: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintOptionDetails_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintOptionDetails_10(ptr, value))
        }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_12(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun trySetValue(value0: Inspectable?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintOptionDetails_13(ptr, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    val items: windows.graphics.printing.optiondetails.IVectorView_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintItemListOptionDetails_6(query(this@PrintMediaSizeOptionDetails.ptr, guidOf(0x9a2257bfu, 0xfe61u, 0x43d8u, 0xa24fa3f6ab7320e7uL)), out.ptr))
        out.value?.let { windows.graphics.printing.optiondetails.IVectorView_Object(it) }
    }
    var warningText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintMediaSizeOptionDetails_7(query(this@PrintMediaSizeOptionDetails.ptr, guidOf(0x6c8d5bcfu, 0xc0bfu, 0x47c8u, 0xb84a628e7d0d1a1duL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintMediaSizeOptionDetails_6(query(this@PrintMediaSizeOptionDetails.ptr, guidOf(0x6c8d5bcfu, 0xc0bfu, 0x47c8u, 0xb84a628e7d0d1a1duL)), h0))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintMediaSizeOptionDetails_9(query(this@PrintMediaSizeOptionDetails.ptr, guidOf(0x6c8d5bcfu, 0xc0bfu, 0x47c8u, 0xb84a628e7d0d1a1duL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintMediaSizeOptionDetails_8(query(this@PrintMediaSizeOptionDetails.ptr, guidOf(0x6c8d5bcfu, 0xc0bfu, 0x47c8u, 0xb84a628e7d0d1a1duL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x390686cfu, 0xd682u, 0x495fu, 0xadfed7333f5c1808uL)
    }
}

private fun abiIPrintMediaTypeOptionDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintMediaTypeOptionDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintMediaTypeOptionDetails_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintMediaTypeOptionDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintMediaTypeOptionDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val optionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val optionType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintOptionDetails_7(ptr, out.ptr))
        out.value
    }
    var errorText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintOptionDetails_8(ptr, h0))
        }
    var state: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintOptionDetails_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintOptionDetails_10(ptr, value))
        }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_12(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun trySetValue(value0: Inspectable?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintOptionDetails_13(ptr, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    val items: windows.graphics.printing.optiondetails.IVectorView_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintItemListOptionDetails_6(query(this@PrintMediaTypeOptionDetails.ptr, guidOf(0x9a2257bfu, 0xfe61u, 0x43d8u, 0xa24fa3f6ab7320e7uL)), out.ptr))
        out.value?.let { windows.graphics.printing.optiondetails.IVectorView_Object(it) }
    }
    var warningText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintMediaTypeOptionDetails_7(query(this@PrintMediaTypeOptionDetails.ptr, guidOf(0xf8c7000bu, 0xabf3u, 0x4abcu, 0x8e8622abc5744a43uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintMediaTypeOptionDetails_6(query(this@PrintMediaTypeOptionDetails.ptr, guidOf(0xf8c7000bu, 0xabf3u, 0x4abcu, 0x8e8622abc5744a43uL)), h0))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintMediaTypeOptionDetails_9(query(this@PrintMediaTypeOptionDetails.ptr, guidOf(0xf8c7000bu, 0xabf3u, 0x4abcu, 0x8e8622abc5744a43uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintMediaTypeOptionDetails_8(query(this@PrintMediaTypeOptionDetails.ptr, guidOf(0xf8c7000bu, 0xabf3u, 0x4abcu, 0x8e8622abc5744a43uL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x390686cfu, 0xd682u, 0x495fu, 0xadfed7333f5c1808uL)
    }
}

object PrintOptionStates {
    const val None: Int = 0
    const val Enabled: Int = 1
    const val Constrained: Int = 2
}

object PrintOptionType {
    const val Unknown: Int = 0
    const val Number: Int = 1
    const val Text: Int = 2
    const val ItemList: Int = 3
    const val Toggle: Int = 4
}

private fun abiIPrintOrientationOptionDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintOrientationOptionDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintOrientationOptionDetails_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintOrientationOptionDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintOrientationOptionDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val optionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val optionType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintOptionDetails_7(ptr, out.ptr))
        out.value
    }
    var errorText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintOptionDetails_8(ptr, h0))
        }
    var state: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintOptionDetails_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintOptionDetails_10(ptr, value))
        }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_12(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun trySetValue(value0: Inspectable?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintOptionDetails_13(ptr, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    val items: windows.graphics.printing.optiondetails.IVectorView_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintItemListOptionDetails_6(query(this@PrintOrientationOptionDetails.ptr, guidOf(0x9a2257bfu, 0xfe61u, 0x43d8u, 0xa24fa3f6ab7320e7uL)), out.ptr))
        out.value?.let { windows.graphics.printing.optiondetails.IVectorView_Object(it) }
    }
    var warningText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOrientationOptionDetails_7(query(this@PrintOrientationOptionDetails.ptr, guidOf(0x46c38879u, 0x66e0u, 0x4da0u, 0x87b4d25457824eb7uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintOrientationOptionDetails_6(query(this@PrintOrientationOptionDetails.ptr, guidOf(0x46c38879u, 0x66e0u, 0x4da0u, 0x87b4d25457824eb7uL)), h0))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOrientationOptionDetails_9(query(this@PrintOrientationOptionDetails.ptr, guidOf(0x46c38879u, 0x66e0u, 0x4da0u, 0x87b4d25457824eb7uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintOrientationOptionDetails_8(query(this@PrintOrientationOptionDetails.ptr, guidOf(0x46c38879u, 0x66e0u, 0x4da0u, 0x87b4d25457824eb7uL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x390686cfu, 0xd682u, 0x495fu, 0xadfed7333f5c1808uL)
    }
}

private fun abiIPrintPageRangeOptionDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintPageRangeOptionDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintPageRangeOptionDetails_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintPageRangeOptionDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintPageRangeOptionDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val optionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val optionType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintOptionDetails_7(ptr, out.ptr))
        out.value
    }
    var errorText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintOptionDetails_8(ptr, h0))
        }
    var state: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintOptionDetails_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintOptionDetails_10(ptr, value))
        }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_12(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun trySetValue(value0: Inspectable?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintOptionDetails_13(ptr, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    var warningText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintPageRangeOptionDetails_7(query(this@PrintPageRangeOptionDetails.ptr, guidOf(0x5a19e4b7u, 0x2be8u, 0x4aa7u, 0x9ea5defbe8713b4euL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintPageRangeOptionDetails_6(query(this@PrintPageRangeOptionDetails.ptr, guidOf(0x5a19e4b7u, 0x2be8u, 0x4aa7u, 0x9ea5defbe8713b4euL)), h0))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintPageRangeOptionDetails_9(query(this@PrintPageRangeOptionDetails.ptr, guidOf(0x5a19e4b7u, 0x2be8u, 0x4aa7u, 0x9ea5defbe8713b4euL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintPageRangeOptionDetails_8(query(this@PrintPageRangeOptionDetails.ptr, guidOf(0x5a19e4b7u, 0x2be8u, 0x4aa7u, 0x9ea5defbe8713b4euL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x390686cfu, 0xd682u, 0x495fu, 0xadfed7333f5c1808uL)
    }
}

private fun abiIPrintQualityOptionDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintQualityOptionDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintQualityOptionDetails_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintQualityOptionDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintQualityOptionDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val optionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val optionType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintOptionDetails_7(ptr, out.ptr))
        out.value
    }
    var errorText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintOptionDetails_8(ptr, h0))
        }
    var state: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintOptionDetails_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintOptionDetails_10(ptr, value))
        }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_12(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun trySetValue(value0: Inspectable?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintOptionDetails_13(ptr, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    val items: windows.graphics.printing.optiondetails.IVectorView_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintItemListOptionDetails_6(query(this@PrintQualityOptionDetails.ptr, guidOf(0x9a2257bfu, 0xfe61u, 0x43d8u, 0xa24fa3f6ab7320e7uL)), out.ptr))
        out.value?.let { windows.graphics.printing.optiondetails.IVectorView_Object(it) }
    }
    var warningText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintQualityOptionDetails_7(query(this@PrintQualityOptionDetails.ptr, guidOf(0x2dd06ba1u, 0xce1au, 0x44e6u, 0x84f93a92ea1e3044uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintQualityOptionDetails_6(query(this@PrintQualityOptionDetails.ptr, guidOf(0x2dd06ba1u, 0xce1au, 0x44e6u, 0x84f93a92ea1e3044uL)), h0))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintQualityOptionDetails_9(query(this@PrintQualityOptionDetails.ptr, guidOf(0x2dd06ba1u, 0xce1au, 0x44e6u, 0x84f93a92ea1e3044uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintQualityOptionDetails_8(query(this@PrintQualityOptionDetails.ptr, guidOf(0x2dd06ba1u, 0xce1au, 0x44e6u, 0x84f93a92ea1e3044uL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x390686cfu, 0xd682u, 0x495fu, 0xadfed7333f5c1808uL)
    }
}

private fun abiIPrintStapleOptionDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintStapleOptionDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintStapleOptionDetails_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintStapleOptionDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintStapleOptionDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val optionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val optionType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintOptionDetails_7(ptr, out.ptr))
        out.value
    }
    var errorText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintOptionDetails_8(ptr, h0))
        }
    var state: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintOptionDetails_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintOptionDetails_10(ptr, value))
        }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintOptionDetails_12(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun trySetValue(value0: Inspectable?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintOptionDetails_13(ptr, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    val items: windows.graphics.printing.optiondetails.IVectorView_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintItemListOptionDetails_6(query(this@PrintStapleOptionDetails.ptr, guidOf(0x9a2257bfu, 0xfe61u, 0x43d8u, 0xa24fa3f6ab7320e7uL)), out.ptr))
        out.value?.let { windows.graphics.printing.optiondetails.IVectorView_Object(it) }
    }
    var warningText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintStapleOptionDetails_7(query(this@PrintStapleOptionDetails.ptr, guidOf(0xd43175bdu, 0x9c0bu, 0x44e0u, 0x84f6ceebce653800uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintStapleOptionDetails_6(query(this@PrintStapleOptionDetails.ptr, guidOf(0xd43175bdu, 0x9c0bu, 0x44e0u, 0x84f6ceebce653800uL)), h0))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintStapleOptionDetails_9(query(this@PrintStapleOptionDetails.ptr, guidOf(0xd43175bdu, 0x9c0bu, 0x44e0u, 0x84f6ceebce653800uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintStapleOptionDetails_8(query(this@PrintStapleOptionDetails.ptr, guidOf(0xd43175bdu, 0x9c0bu, 0x44e0u, 0x84f6ceebce653800uL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x390686cfu, 0xd682u, 0x495fu, 0xadfed7333f5c1808uL)
    }
}

private fun abiIPrintTaskOptionChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintTaskOptionChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val optionId: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTaskOptionChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x65197d05u, 0xa5eeu, 0x4307u, 0x94079acad147679cuL)
    }
}

val IID_IMapView_String_IPrintOptionDetails: CValue<GUID> get() = guidOf(0x79e5168fu, 0x702au, 0x5030u, 0xbd44ef23d8887aeduL)

private fun abiIMapView_2_6_10562(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_10563(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_10564(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_IPrintOptionDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.graphics.printing.optiondetails.IPrintOptionDetails? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_10562(ptr, h0, out.ptr))
        out.value?.let { windows.graphics.printing.optiondetails.IPrintOptionDetails(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_10563(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_10564(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79e5168fu, 0x702au, 0x5030u, 0xbd44ef23d8887aeduL)
    }
}

private fun abiIPrintTaskOptionDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTaskOptionDetails_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPrintTaskOptionDetails_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPrintTaskOptionsCore_6_10568(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

private fun abiIVector_1_6_10569(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_10570(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10476(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10477(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIVector_1_8_10571(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_10572(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_10573(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_10574(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_10575(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_10576(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_10577(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_10569(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_10570(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.graphics.printing.optiondetails.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_10571(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.optiondetails.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_10572(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_10573(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_10574(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_10575(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_10576(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_10577(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIPrintTaskOptionsCoreUIConfiguration_6_10578(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTaskOptionDetails2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPrintTaskOptionDetailsStatic_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PrintTaskOptionDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val options: windows.graphics.printing.optiondetails.IMapView_String_IPrintOptionDetails? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTaskOptionDetails_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.optiondetails.IMapView_String_IPrintOptionDetails(it) }
    }
    fun createItemListOption(optionId: String, displayName: String): windows.graphics.printing.optiondetails.PrintCustomItemListOptionDetails? = memScoped {
        val h0 = hstringOf(optionId)
        val h1 = hstringOf(displayName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTaskOptionDetails_7(ptr, h0, h1, out.ptr))
        out.value?.let { windows.graphics.printing.optiondetails.PrintCustomItemListOptionDetails(it) }
    }
    fun createTextOption(optionId: String, displayName: String): windows.graphics.printing.optiondetails.PrintCustomTextOptionDetails? = memScoped {
        val h0 = hstringOf(optionId)
        val h1 = hstringOf(displayName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTaskOptionDetails_8(ptr, h0, h1, out.ptr))
        out.value?.let { windows.graphics.printing.optiondetails.PrintCustomTextOptionDetails(it) }
    }
    fun onOptionChanged(handler: (windows.graphics.printing.optiondetails.PrintTaskOptionDetails?, windows.graphics.printing.optiondetails.PrintTaskOptionChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x1b1f456bu, 0x8821u, 0x592eu, 0xb4a79b4c3712518euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.printing.optiondetails.PrintTaskOptionDetails(it) }
            val p1 = lent(a1) { windows.graphics.printing.optiondetails.PrintTaskOptionChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onBeginValidation(handler: (windows.graphics.printing.optiondetails.PrintTaskOptionDetails?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0x5c88455cu, 0x5b59u, 0x557cu, 0x80645e4f3d59a8ecuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.printing.optiondetails.PrintTaskOptionDetails(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun getPageDescription(jobPageNumber: UInt): windows.graphics.printing.PrintPageDescription = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIPrintTaskOptionsCore_6_10568(query(this@PrintTaskOptionDetails.ptr, guidOf(0x1bdbb474u, 0x4ed1u, 0x41ebu, 0xbe3c72d18ed67337uL)), jobPageNumber, out))
        windows.graphics.printing.PrintPageDescription.read(out)
    }
    val displayedOptions: windows.graphics.printing.optiondetails.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTaskOptionsCoreUIConfiguration_6_10578(query(this@PrintTaskOptionDetails.ptr, guidOf(0x62e69e23u, 0x9a1eu, 0x4336u, 0xb74f3cc7f4cff709uL)), out.ptr))
        out.value?.let { windows.graphics.printing.optiondetails.IVector_String(it) }
    }
    fun createToggleOption(optionId: String, displayName: String): windows.graphics.printing.optiondetails.PrintCustomToggleOptionDetails? = memScoped {
        val h0 = hstringOf(optionId)
        val h1 = hstringOf(displayName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTaskOptionDetails2_6(query(this@PrintTaskOptionDetails.ptr, guidOf(0x53730a09u, 0xf968u, 0x4692u, 0xa177c074597186dbuL)), h0, h1, out.ptr))
        out.value?.let { windows.graphics.printing.optiondetails.PrintCustomToggleOptionDetails(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5720af1u, 0xa89eu, 0x42a6u, 0x81aff8e010b38a68uL)
        fun getFromPrintTaskOptions(printTaskOptions: windows.graphics.printing.PrintTaskOptions?): windows.graphics.printing.optiondetails.PrintTaskOptionDetails? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrintTaskOptionDetailsStatic_6(factory("Windows.Graphics.Printing.OptionDetails.PrintTaskOptionDetails", guidOf(0x135da193u, 0x961u, 0x4b6eu, 0x8766f13b7fbccd58uL)), printTaskOptions?.ptr, out.ptr))
            out.value?.let { windows.graphics.printing.optiondetails.PrintTaskOptionDetails(it) }
        }
    
    }
}

