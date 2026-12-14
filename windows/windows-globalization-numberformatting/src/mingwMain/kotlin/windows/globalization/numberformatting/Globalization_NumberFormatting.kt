@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.globalization.numberformatting

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiICurrencyFormatter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyFormatter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Int64: CValue<GUID> get() = guidOf(0x4dda9e24u, 0xe69fu, 0x5c6au, 0xa0a693427365af2auL)

private fun abiIReference_1_6_9905(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Int64(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Long get() = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiIReference_1_6_9905(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4dda9e24u, 0xe69fu, 0x5c6au, 0xa0a693427365af2auL)
    }
}

private fun abiINumberParser_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IReference_UInt64: CValue<GUID> get() = guidOf(0x6755e376u, 0x53bbu, 0x568bu, 0xa11d17239868309euL)

class IReference_UInt64(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIReference_1_6_9905(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6755e376u, 0x53bbu, 0x568bu, 0xa11d17239868309euL)
    }
}

private fun abiINumberParser_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IReference_Double: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)

class IReference_Double(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIReference_1_6_9905(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)
    }
}

private fun abiINumberParser_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINumberFormatter2_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINumberFormatter2_7(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiINumberFormatter2_8(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINumberFormatter_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINumberFormatter_7(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiINumberFormatter_8(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_9915(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_9916(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_9915(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_9916(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiINumberFormatterOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumberFormatterOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumberFormatterOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumberFormatterOptions_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiINumberFormatterOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumberFormatterOptions_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiINumberFormatterOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumberFormatterOptions_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiINumberFormatterOptions_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumberFormatterOptions_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiINumberFormatterOptions_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumberFormatterOptions_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumberFormatterOptions_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumberFormatterOptions_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyFormatter2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyFormatter2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICurrencyFormatter2_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISignificantDigitsOption_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISignificantDigitsOption_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiINumberRounderOption_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumberRounderOption_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISignedZeroOption_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISignedZeroOption_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICurrencyFormatterFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_9941(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_9942(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_9943(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_9941(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_9942(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_9943(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_9944(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.globalization.numberformatting.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_9944(ptr, out.ptr))
        out.value?.let { windows.globalization.numberformatting.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiICurrencyFormatterFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class CurrencyFormatter(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(currencyCode: String) : this(newCurrencyFormatter0(currencyCode))
    constructor(currencyCode: String, languages: Inspectable?, geographicRegion: String) : this(newCurrencyFormatter1(currencyCode, languages, geographicRegion))
    var currency: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICurrencyFormatter_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICurrencyFormatter_7(ptr, h0))
        }
    fun parseInt(text: String): windows.globalization.numberformatting.IReference_Int64? = memScoped {
        val h0 = hstringOf(text)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberParser_6(query(this@CurrencyFormatter.ptr, guidOf(0xe6659412u, 0x4a13u, 0x4a53u, 0x83a1392fbe4cff9fuL)), h0, out.ptr))
        out.value?.let { windows.globalization.numberformatting.IReference_Int64(it) }
    }
    fun parseUInt(text: String): windows.globalization.numberformatting.IReference_UInt64? = memScoped {
        val h0 = hstringOf(text)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberParser_7(query(this@CurrencyFormatter.ptr, guidOf(0xe6659412u, 0x4a13u, 0x4a53u, 0x83a1392fbe4cff9fuL)), h0, out.ptr))
        out.value?.let { windows.globalization.numberformatting.IReference_UInt64(it) }
    }
    fun parseDouble(text: String): windows.globalization.numberformatting.IReference_Double? = memScoped {
        val h0 = hstringOf(text)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberParser_8(query(this@CurrencyFormatter.ptr, guidOf(0xe6659412u, 0x4a13u, 0x4a53u, 0x83a1392fbe4cff9fuL)), h0, out.ptr))
        out.value?.let { windows.globalization.numberformatting.IReference_Double(it) }
    }
    fun formatInt(value0: Long): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter2_6(query(this@CurrencyFormatter.ptr, guidOf(0xd4a8c1f0u, 0x80d0u, 0x4b0du, 0xa89e882c1e8f8310uL)), value0, out.ptr))
        takeHstring(out.value)
    }
    fun formatUInt(value0: ULong): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter2_7(query(this@CurrencyFormatter.ptr, guidOf(0xd4a8c1f0u, 0x80d0u, 0x4b0du, 0xa89e882c1e8f8310uL)), value0, out.ptr))
        takeHstring(out.value)
    }
    fun formatDouble(value0: Double): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter2_8(query(this@CurrencyFormatter.ptr, guidOf(0xd4a8c1f0u, 0x80d0u, 0x4b0du, 0xa89e882c1e8f8310uL)), value0, out.ptr))
        takeHstring(out.value)
    }
    fun format(value0: Long): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter_6(query(this@CurrencyFormatter.ptr, guidOf(0xa5007c49u, 0x7676u, 0x4db7u, 0x86311b6ff265caa9uL)), value0, out.ptr))
        takeHstring(out.value)
    }
    fun format(value0: ULong): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter_7(query(this@CurrencyFormatter.ptr, guidOf(0xa5007c49u, 0x7676u, 0x4db7u, 0x86311b6ff265caa9uL)), value0, out.ptr))
        takeHstring(out.value)
    }
    fun format(value0: Double): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter_8(query(this@CurrencyFormatter.ptr, guidOf(0xa5007c49u, 0x7676u, 0x4db7u, 0x86311b6ff265caa9uL)), value0, out.ptr))
        takeHstring(out.value)
    }
    val languages: windows.globalization.numberformatting.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatterOptions_6(query(this@CurrencyFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        out.value?.let { windows.globalization.numberformatting.IVectorView_String(it) }
    }
    val geographicRegion: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatterOptions_7(query(this@CurrencyFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        takeHstring(out.value)
    }
    var integerDigits: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINumberFormatterOptions_8(query(this@CurrencyFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiINumberFormatterOptions_9(query(this@CurrencyFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), value))
        }
    var fractionDigits: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINumberFormatterOptions_10(query(this@CurrencyFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiINumberFormatterOptions_11(query(this@CurrencyFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), value))
        }
    var isGrouped: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINumberFormatterOptions_12(query(this@CurrencyFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiINumberFormatterOptions_13(query(this@CurrencyFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), (if (value) 1 else 0).toUByte()))
        }
    var isDecimalPointAlwaysDisplayed: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINumberFormatterOptions_14(query(this@CurrencyFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiINumberFormatterOptions_15(query(this@CurrencyFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), (if (value) 1 else 0).toUByte()))
        }
    var numeralSystem: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatterOptions_16(query(this@CurrencyFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiINumberFormatterOptions_17(query(this@CurrencyFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), h0))
        }
    val resolvedLanguage: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatterOptions_18(query(this@CurrencyFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        takeHstring(out.value)
    }
    val resolvedGeographicRegion: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatterOptions_19(query(this@CurrencyFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        takeHstring(out.value)
    }
    var mode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICurrencyFormatter2_6(query(this@CurrencyFormatter.ptr, guidOf(0x72c2f1du, 0xe7bau, 0x4197u, 0x920e247c92f7dea6uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICurrencyFormatter2_7(query(this@CurrencyFormatter.ptr, guidOf(0x72c2f1du, 0xe7bau, 0x4197u, 0x920e247c92f7dea6uL)), value))
        }
    fun applyRoundingForCurrency(roundingAlgorithm: Int): Unit = memScoped {
        checkHresult(abiICurrencyFormatter2_8(query(this@CurrencyFormatter.ptr, guidOf(0x72c2f1du, 0xe7bau, 0x4197u, 0x920e247c92f7dea6uL)), roundingAlgorithm))
        Unit
    }
    var significantDigits: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISignificantDigitsOption_6(query(this@CurrencyFormatter.ptr, guidOf(0x1d4dfcddu, 0x2d43u, 0x4ee8u, 0xbbf1c1b26a711a58uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISignificantDigitsOption_7(query(this@CurrencyFormatter.ptr, guidOf(0x1d4dfcddu, 0x2d43u, 0x4ee8u, 0xbbf1c1b26a711a58uL)), value))
        }
    var numberRounder: windows.globalization.numberformatting.INumberRounder?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberRounderOption_6(query(this@CurrencyFormatter.ptr, guidOf(0x3b088433u, 0x646fu, 0x4efeu, 0x8d4866eb2e49e736uL)), out.ptr))
        out.value?.let { windows.globalization.numberformatting.INumberRounder(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5473c375u, 0x38edu, 0x4631u, 0xb80cef34fc48b7f5uL)) }
            checkHresult(abiINumberRounderOption_7(query(this@CurrencyFormatter.ptr, guidOf(0x3b088433u, 0x646fu, 0x4efeu, 0x8d4866eb2e49e736uL)), q0))
        }
    var isZeroSigned: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISignedZeroOption_6(query(this@CurrencyFormatter.ptr, guidOf(0xfd1cdd31u, 0xa3cu, 0x49c4u, 0xa64296a1564f4f30uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISignedZeroOption_7(query(this@CurrencyFormatter.ptr, guidOf(0xfd1cdd31u, 0xa3cu, 0x49c4u, 0xa64296a1564f4f30uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11730ca5u, 0x4b00u, 0x41b2u, 0xb33273b12a497d54uL)
    }
}

private fun newCurrencyFormatter0(currencyCode: String): COpaquePointer = memScoped {
    val h0 = hstringOf(currencyCode)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiICurrencyFormatterFactory_6(factory("Windows.Globalization.NumberFormatting.CurrencyFormatter", guidOf(0x86c7537eu, 0xb938u, 0x4aa2u, 0x84b02c33dc5b1450uL)), h0, out.ptr))
    out.value!!
}

private fun newCurrencyFormatter1(currencyCode: String, languages: Inspectable?, geographicRegion: String): COpaquePointer = memScoped {
    val h0 = hstringOf(currencyCode)
    val q1 = languages?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
    val h2 = hstringOf(geographicRegion)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiICurrencyFormatterFactory_7(factory("Windows.Globalization.NumberFormatting.CurrencyFormatter", guidOf(0x86c7537eu, 0xb938u, 0x4aa2u, 0x84b02c33dc5b1450uL)), h0, q1, h2, out.ptr))
    out.value!!
}

object CurrencyFormatterMode {
    const val UseSymbol: Int = 0
    const val UseCurrencyCode: Int = 1
}

private fun abiIDecimalFormatterFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class DecimalFormatter(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Globalization.NumberFormatting.DecimalFormatter"))
    constructor(languages: Inspectable?, geographicRegion: String) : this(newDecimalFormatter0(languages, geographicRegion))
    val languages: windows.globalization.numberformatting.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatterOptions_6(query(this@DecimalFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        out.value?.let { windows.globalization.numberformatting.IVectorView_String(it) }
    }
    val geographicRegion: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatterOptions_7(query(this@DecimalFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        takeHstring(out.value)
    }
    var integerDigits: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINumberFormatterOptions_8(query(this@DecimalFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiINumberFormatterOptions_9(query(this@DecimalFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), value))
        }
    var fractionDigits: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINumberFormatterOptions_10(query(this@DecimalFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiINumberFormatterOptions_11(query(this@DecimalFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), value))
        }
    var isGrouped: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINumberFormatterOptions_12(query(this@DecimalFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiINumberFormatterOptions_13(query(this@DecimalFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), (if (value) 1 else 0).toUByte()))
        }
    var isDecimalPointAlwaysDisplayed: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINumberFormatterOptions_14(query(this@DecimalFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiINumberFormatterOptions_15(query(this@DecimalFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), (if (value) 1 else 0).toUByte()))
        }
    var numeralSystem: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatterOptions_16(query(this@DecimalFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiINumberFormatterOptions_17(query(this@DecimalFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), h0))
        }
    val resolvedLanguage: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatterOptions_18(query(this@DecimalFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        takeHstring(out.value)
    }
    val resolvedGeographicRegion: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatterOptions_19(query(this@DecimalFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        takeHstring(out.value)
    }
    fun format(value0: Long): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter_6(ptr, value0, out.ptr))
        takeHstring(out.value)
    }
    fun format(value0: ULong): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter_7(ptr, value0, out.ptr))
        takeHstring(out.value)
    }
    fun format(value0: Double): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter_8(ptr, value0, out.ptr))
        takeHstring(out.value)
    }
    fun formatInt(value0: Long): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter2_6(query(this@DecimalFormatter.ptr, guidOf(0xd4a8c1f0u, 0x80d0u, 0x4b0du, 0xa89e882c1e8f8310uL)), value0, out.ptr))
        takeHstring(out.value)
    }
    fun formatUInt(value0: ULong): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter2_7(query(this@DecimalFormatter.ptr, guidOf(0xd4a8c1f0u, 0x80d0u, 0x4b0du, 0xa89e882c1e8f8310uL)), value0, out.ptr))
        takeHstring(out.value)
    }
    fun formatDouble(value0: Double): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter2_8(query(this@DecimalFormatter.ptr, guidOf(0xd4a8c1f0u, 0x80d0u, 0x4b0du, 0xa89e882c1e8f8310uL)), value0, out.ptr))
        takeHstring(out.value)
    }
    fun parseInt(text: String): windows.globalization.numberformatting.IReference_Int64? = memScoped {
        val h0 = hstringOf(text)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberParser_6(query(this@DecimalFormatter.ptr, guidOf(0xe6659412u, 0x4a13u, 0x4a53u, 0x83a1392fbe4cff9fuL)), h0, out.ptr))
        out.value?.let { windows.globalization.numberformatting.IReference_Int64(it) }
    }
    fun parseUInt(text: String): windows.globalization.numberformatting.IReference_UInt64? = memScoped {
        val h0 = hstringOf(text)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberParser_7(query(this@DecimalFormatter.ptr, guidOf(0xe6659412u, 0x4a13u, 0x4a53u, 0x83a1392fbe4cff9fuL)), h0, out.ptr))
        out.value?.let { windows.globalization.numberformatting.IReference_UInt64(it) }
    }
    fun parseDouble(text: String): windows.globalization.numberformatting.IReference_Double? = memScoped {
        val h0 = hstringOf(text)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberParser_8(query(this@DecimalFormatter.ptr, guidOf(0xe6659412u, 0x4a13u, 0x4a53u, 0x83a1392fbe4cff9fuL)), h0, out.ptr))
        out.value?.let { windows.globalization.numberformatting.IReference_Double(it) }
    }
    var significantDigits: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISignificantDigitsOption_6(query(this@DecimalFormatter.ptr, guidOf(0x1d4dfcddu, 0x2d43u, 0x4ee8u, 0xbbf1c1b26a711a58uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISignificantDigitsOption_7(query(this@DecimalFormatter.ptr, guidOf(0x1d4dfcddu, 0x2d43u, 0x4ee8u, 0xbbf1c1b26a711a58uL)), value))
        }
    var numberRounder: windows.globalization.numberformatting.INumberRounder?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberRounderOption_6(query(this@DecimalFormatter.ptr, guidOf(0x3b088433u, 0x646fu, 0x4efeu, 0x8d4866eb2e49e736uL)), out.ptr))
        out.value?.let { windows.globalization.numberformatting.INumberRounder(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5473c375u, 0x38edu, 0x4631u, 0xb80cef34fc48b7f5uL)) }
            checkHresult(abiINumberRounderOption_7(query(this@DecimalFormatter.ptr, guidOf(0x3b088433u, 0x646fu, 0x4efeu, 0x8d4866eb2e49e736uL)), q0))
        }
    var isZeroSigned: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISignedZeroOption_6(query(this@DecimalFormatter.ptr, guidOf(0xfd1cdd31u, 0xa3cu, 0x49c4u, 0xa64296a1564f4f30uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISignedZeroOption_7(query(this@DecimalFormatter.ptr, guidOf(0xfd1cdd31u, 0xa3cu, 0x49c4u, 0xa64296a1564f4f30uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5007c49u, 0x7676u, 0x4db7u, 0x86311b6ff265caa9uL)
    }
}

private fun newDecimalFormatter0(languages: Inspectable?, geographicRegion: String): COpaquePointer = memScoped {
    val q0 = languages?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
    val h1 = hstringOf(geographicRegion)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIDecimalFormatterFactory_6(factory("Windows.Globalization.NumberFormatting.DecimalFormatter", guidOf(0xd018c9au, 0xe393u, 0x46b8u, 0xb8307a69c8f89fbbuL)), q0, h1, out.ptr))
    out.value!!
}

class INumberFormatter(ptr: COpaquePointer) : Inspectable(ptr) {
    fun format(value0: Long): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter_6(ptr, value0, out.ptr))
        takeHstring(out.value)
    }
    fun format(value0: ULong): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter_7(ptr, value0, out.ptr))
        takeHstring(out.value)
    }
    fun format(value0: Double): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter_8(ptr, value0, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5007c49u, 0x7676u, 0x4db7u, 0x86311b6ff265caa9uL)
    }
}

class INumberFormatter2(ptr: COpaquePointer) : Inspectable(ptr) {
    fun formatInt(value0: Long): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter2_6(ptr, value0, out.ptr))
        takeHstring(out.value)
    }
    fun formatUInt(value0: ULong): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter2_7(ptr, value0, out.ptr))
        takeHstring(out.value)
    }
    fun formatDouble(value0: Double): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter2_8(ptr, value0, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4a8c1f0u, 0x80d0u, 0x4b0du, 0xa89e882c1e8f8310uL)
    }
}

class INumberFormatterOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    val languages: windows.globalization.numberformatting.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatterOptions_6(ptr, out.ptr))
        out.value?.let { windows.globalization.numberformatting.IVectorView_String(it) }
    }
    val geographicRegion: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatterOptions_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    var integerDigits: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINumberFormatterOptions_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiINumberFormatterOptions_9(ptr, value))
        }
    var fractionDigits: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINumberFormatterOptions_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiINumberFormatterOptions_11(ptr, value))
        }
    var isGrouped: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINumberFormatterOptions_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiINumberFormatterOptions_13(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isDecimalPointAlwaysDisplayed: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINumberFormatterOptions_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiINumberFormatterOptions_15(ptr, (if (value) 1 else 0).toUByte()))
        }
    var numeralSystem: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatterOptions_16(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiINumberFormatterOptions_17(ptr, h0))
        }
    val resolvedLanguage: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatterOptions_18(ptr, out.ptr))
        takeHstring(out.value)
    }
    val resolvedGeographicRegion: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatterOptions_19(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)
    }
}

class INumberParser(ptr: COpaquePointer) : Inspectable(ptr) {
    fun parseInt(text: String): windows.globalization.numberformatting.IReference_Int64? = memScoped {
        val h0 = hstringOf(text)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberParser_6(ptr, h0, out.ptr))
        out.value?.let { windows.globalization.numberformatting.IReference_Int64(it) }
    }
    fun parseUInt(text: String): windows.globalization.numberformatting.IReference_UInt64? = memScoped {
        val h0 = hstringOf(text)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberParser_7(ptr, h0, out.ptr))
        out.value?.let { windows.globalization.numberformatting.IReference_UInt64(it) }
    }
    fun parseDouble(text: String): windows.globalization.numberformatting.IReference_Double? = memScoped {
        val h0 = hstringOf(text)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberParser_8(ptr, h0, out.ptr))
        out.value?.let { windows.globalization.numberformatting.IReference_Double(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6659412u, 0x4a13u, 0x4a53u, 0x83a1392fbe4cff9fuL)
    }
}

private fun abiINumberRounder_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINumberRounder_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiINumberRounder_8(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINumberRounder_9(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiINumberRounder_10(self: COpaquePointer?, a0: Float, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Float, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINumberRounder_11(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

class INumberRounder(ptr: COpaquePointer) : Inspectable(ptr) {
    fun roundInt32(value0: Int): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINumberRounder_6(ptr, value0, out.ptr))
        out.value
    }
    fun roundUInt32(value0: UInt): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiINumberRounder_7(ptr, value0, out.ptr))
        out.value
    }
    fun roundInt64(value0: Long): Long = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiINumberRounder_8(ptr, value0, out.ptr))
        out.value
    }
    fun roundUInt64(value0: ULong): ULong = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiINumberRounder_9(ptr, value0, out.ptr))
        out.value
    }
    fun roundSingle(value0: Float): Float = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiINumberRounder_10(ptr, value0, out.ptr))
        out.value
    }
    fun roundDouble(value0: Double): Double = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiINumberRounder_11(ptr, value0, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5473c375u, 0x38edu, 0x4631u, 0xb80cef34fc48b7f5uL)
    }
}

class INumberRounderOption(ptr: COpaquePointer) : Inspectable(ptr) {
    var numberRounder: windows.globalization.numberformatting.INumberRounder?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberRounderOption_6(ptr, out.ptr))
        out.value?.let { windows.globalization.numberformatting.INumberRounder(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5473c375u, 0x38edu, 0x4631u, 0xb80cef34fc48b7f5uL)) }
            checkHresult(abiINumberRounderOption_7(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b088433u, 0x646fu, 0x4efeu, 0x8d4866eb2e49e736uL)
    }
}

class ISignedZeroOption(ptr: COpaquePointer) : Inspectable(ptr) {
    var isZeroSigned: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISignedZeroOption_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISignedZeroOption_7(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd1cdd31u, 0xa3cu, 0x49c4u, 0xa64296a1564f4f30uL)
    }
}

class ISignificantDigitsOption(ptr: COpaquePointer) : Inspectable(ptr) {
    var significantDigits: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISignificantDigitsOption_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISignificantDigitsOption_7(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d4dfcddu, 0x2d43u, 0x4ee8u, 0xbbf1c1b26a711a58uL)
    }
}

private fun abiIIncrementNumberRounder_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIncrementNumberRounder_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIIncrementNumberRounder_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIncrementNumberRounder_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

class IncrementNumberRounder(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Globalization.NumberFormatting.IncrementNumberRounder"))
    fun roundInt32(value0: Int): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINumberRounder_6(ptr, value0, out.ptr))
        out.value
    }
    fun roundUInt32(value0: UInt): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiINumberRounder_7(ptr, value0, out.ptr))
        out.value
    }
    fun roundInt64(value0: Long): Long = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiINumberRounder_8(ptr, value0, out.ptr))
        out.value
    }
    fun roundUInt64(value0: ULong): ULong = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiINumberRounder_9(ptr, value0, out.ptr))
        out.value
    }
    fun roundSingle(value0: Float): Float = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiINumberRounder_10(ptr, value0, out.ptr))
        out.value
    }
    fun roundDouble(value0: Double): Double = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiINumberRounder_11(ptr, value0, out.ptr))
        out.value
    }
    var roundingAlgorithm: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIncrementNumberRounder_6(query(this@IncrementNumberRounder.ptr, guidOf(0x70a64ff8u, 0x66abu, 0x4155u, 0x9da1739e46764543uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIIncrementNumberRounder_7(query(this@IncrementNumberRounder.ptr, guidOf(0x70a64ff8u, 0x66abu, 0x4155u, 0x9da1739e46764543uL)), value))
        }
    var increment: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIIncrementNumberRounder_8(query(this@IncrementNumberRounder.ptr, guidOf(0x70a64ff8u, 0x66abu, 0x4155u, 0x9da1739e46764543uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIIncrementNumberRounder_9(query(this@IncrementNumberRounder.ptr, guidOf(0x70a64ff8u, 0x66abu, 0x4155u, 0x9da1739e46764543uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5473c375u, 0x38edu, 0x4631u, 0xb80cef34fc48b7f5uL)
    }
}

private fun abiINumeralSystemTranslator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemTranslator_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemTranslator_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemTranslator_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemTranslator_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINumeralSystemTranslatorFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class NumeralSystemTranslator(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(languages: Inspectable?) : this(newNumeralSystemTranslator0(languages))
    constructor() : this(activate("Windows.Globalization.NumberFormatting.NumeralSystemTranslator"))
    val languages: windows.globalization.numberformatting.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumeralSystemTranslator_6(ptr, out.ptr))
        out.value?.let { windows.globalization.numberformatting.IVectorView_String(it) }
    }
    val resolvedLanguage: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumeralSystemTranslator_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    var numeralSystem: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumeralSystemTranslator_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiINumeralSystemTranslator_9(ptr, h0))
        }
    fun translateNumerals(value0: String): String = memScoped {
        val h0 = hstringOf(value0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumeralSystemTranslator_10(ptr, h0, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28f5bc2cu, 0x8c23u, 0x4234u, 0xad2efa5a3a426e9buL)
    }
}

private fun newNumeralSystemTranslator0(languages: Inspectable?): COpaquePointer = memScoped {
    val q0 = languages?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiINumeralSystemTranslatorFactory_6(factory("Windows.Globalization.NumberFormatting.NumeralSystemTranslator", guidOf(0x9630c8dau, 0x36efu, 0x4d88u, 0xa85c6f0d98d620a6uL)), q0, out.ptr))
    out.value!!
}

private fun abiIPercentFormatterFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class PercentFormatter(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Globalization.NumberFormatting.PercentFormatter"))
    constructor(languages: Inspectable?, geographicRegion: String) : this(newPercentFormatter0(languages, geographicRegion))
    val languages: windows.globalization.numberformatting.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatterOptions_6(query(this@PercentFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        out.value?.let { windows.globalization.numberformatting.IVectorView_String(it) }
    }
    val geographicRegion: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatterOptions_7(query(this@PercentFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        takeHstring(out.value)
    }
    var integerDigits: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINumberFormatterOptions_8(query(this@PercentFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiINumberFormatterOptions_9(query(this@PercentFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), value))
        }
    var fractionDigits: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINumberFormatterOptions_10(query(this@PercentFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiINumberFormatterOptions_11(query(this@PercentFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), value))
        }
    var isGrouped: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINumberFormatterOptions_12(query(this@PercentFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiINumberFormatterOptions_13(query(this@PercentFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), (if (value) 1 else 0).toUByte()))
        }
    var isDecimalPointAlwaysDisplayed: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINumberFormatterOptions_14(query(this@PercentFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiINumberFormatterOptions_15(query(this@PercentFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), (if (value) 1 else 0).toUByte()))
        }
    var numeralSystem: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatterOptions_16(query(this@PercentFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiINumberFormatterOptions_17(query(this@PercentFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), h0))
        }
    val resolvedLanguage: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatterOptions_18(query(this@PercentFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        takeHstring(out.value)
    }
    val resolvedGeographicRegion: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatterOptions_19(query(this@PercentFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        takeHstring(out.value)
    }
    fun format(value0: Long): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter_6(ptr, value0, out.ptr))
        takeHstring(out.value)
    }
    fun format(value0: ULong): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter_7(ptr, value0, out.ptr))
        takeHstring(out.value)
    }
    fun format(value0: Double): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter_8(ptr, value0, out.ptr))
        takeHstring(out.value)
    }
    fun formatInt(value0: Long): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter2_6(query(this@PercentFormatter.ptr, guidOf(0xd4a8c1f0u, 0x80d0u, 0x4b0du, 0xa89e882c1e8f8310uL)), value0, out.ptr))
        takeHstring(out.value)
    }
    fun formatUInt(value0: ULong): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter2_7(query(this@PercentFormatter.ptr, guidOf(0xd4a8c1f0u, 0x80d0u, 0x4b0du, 0xa89e882c1e8f8310uL)), value0, out.ptr))
        takeHstring(out.value)
    }
    fun formatDouble(value0: Double): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter2_8(query(this@PercentFormatter.ptr, guidOf(0xd4a8c1f0u, 0x80d0u, 0x4b0du, 0xa89e882c1e8f8310uL)), value0, out.ptr))
        takeHstring(out.value)
    }
    fun parseInt(text: String): windows.globalization.numberformatting.IReference_Int64? = memScoped {
        val h0 = hstringOf(text)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberParser_6(query(this@PercentFormatter.ptr, guidOf(0xe6659412u, 0x4a13u, 0x4a53u, 0x83a1392fbe4cff9fuL)), h0, out.ptr))
        out.value?.let { windows.globalization.numberformatting.IReference_Int64(it) }
    }
    fun parseUInt(text: String): windows.globalization.numberformatting.IReference_UInt64? = memScoped {
        val h0 = hstringOf(text)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberParser_7(query(this@PercentFormatter.ptr, guidOf(0xe6659412u, 0x4a13u, 0x4a53u, 0x83a1392fbe4cff9fuL)), h0, out.ptr))
        out.value?.let { windows.globalization.numberformatting.IReference_UInt64(it) }
    }
    fun parseDouble(text: String): windows.globalization.numberformatting.IReference_Double? = memScoped {
        val h0 = hstringOf(text)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberParser_8(query(this@PercentFormatter.ptr, guidOf(0xe6659412u, 0x4a13u, 0x4a53u, 0x83a1392fbe4cff9fuL)), h0, out.ptr))
        out.value?.let { windows.globalization.numberformatting.IReference_Double(it) }
    }
    var significantDigits: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISignificantDigitsOption_6(query(this@PercentFormatter.ptr, guidOf(0x1d4dfcddu, 0x2d43u, 0x4ee8u, 0xbbf1c1b26a711a58uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISignificantDigitsOption_7(query(this@PercentFormatter.ptr, guidOf(0x1d4dfcddu, 0x2d43u, 0x4ee8u, 0xbbf1c1b26a711a58uL)), value))
        }
    var numberRounder: windows.globalization.numberformatting.INumberRounder?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberRounderOption_6(query(this@PercentFormatter.ptr, guidOf(0x3b088433u, 0x646fu, 0x4efeu, 0x8d4866eb2e49e736uL)), out.ptr))
        out.value?.let { windows.globalization.numberformatting.INumberRounder(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5473c375u, 0x38edu, 0x4631u, 0xb80cef34fc48b7f5uL)) }
            checkHresult(abiINumberRounderOption_7(query(this@PercentFormatter.ptr, guidOf(0x3b088433u, 0x646fu, 0x4efeu, 0x8d4866eb2e49e736uL)), q0))
        }
    var isZeroSigned: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISignedZeroOption_6(query(this@PercentFormatter.ptr, guidOf(0xfd1cdd31u, 0xa3cu, 0x49c4u, 0xa64296a1564f4f30uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISignedZeroOption_7(query(this@PercentFormatter.ptr, guidOf(0xfd1cdd31u, 0xa3cu, 0x49c4u, 0xa64296a1564f4f30uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5007c49u, 0x7676u, 0x4db7u, 0x86311b6ff265caa9uL)
    }
}

private fun newPercentFormatter0(languages: Inspectable?, geographicRegion: String): COpaquePointer = memScoped {
    val q0 = languages?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
    val h1 = hstringOf(geographicRegion)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPercentFormatterFactory_6(factory("Windows.Globalization.NumberFormatting.PercentFormatter", guidOf(0xb7828aefu, 0xfed4u, 0x4018u, 0xa6e2e09961e03765uL)), q0, h1, out.ptr))
    out.value!!
}

private fun abiIPermilleFormatterFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class PermilleFormatter(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Globalization.NumberFormatting.PermilleFormatter"))
    constructor(languages: Inspectable?, geographicRegion: String) : this(newPermilleFormatter0(languages, geographicRegion))
    val languages: windows.globalization.numberformatting.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatterOptions_6(query(this@PermilleFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        out.value?.let { windows.globalization.numberformatting.IVectorView_String(it) }
    }
    val geographicRegion: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatterOptions_7(query(this@PermilleFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        takeHstring(out.value)
    }
    var integerDigits: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINumberFormatterOptions_8(query(this@PermilleFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiINumberFormatterOptions_9(query(this@PermilleFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), value))
        }
    var fractionDigits: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINumberFormatterOptions_10(query(this@PermilleFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiINumberFormatterOptions_11(query(this@PermilleFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), value))
        }
    var isGrouped: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINumberFormatterOptions_12(query(this@PermilleFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiINumberFormatterOptions_13(query(this@PermilleFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), (if (value) 1 else 0).toUByte()))
        }
    var isDecimalPointAlwaysDisplayed: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINumberFormatterOptions_14(query(this@PermilleFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiINumberFormatterOptions_15(query(this@PermilleFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), (if (value) 1 else 0).toUByte()))
        }
    var numeralSystem: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatterOptions_16(query(this@PermilleFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiINumberFormatterOptions_17(query(this@PermilleFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), h0))
        }
    val resolvedLanguage: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatterOptions_18(query(this@PermilleFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        takeHstring(out.value)
    }
    val resolvedGeographicRegion: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatterOptions_19(query(this@PermilleFormatter.ptr, guidOf(0x80332d21u, 0xaee1u, 0x4a39u, 0xbaa207ed8c96daf6uL)), out.ptr))
        takeHstring(out.value)
    }
    fun format(value0: Long): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter_6(ptr, value0, out.ptr))
        takeHstring(out.value)
    }
    fun format(value0: ULong): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter_7(ptr, value0, out.ptr))
        takeHstring(out.value)
    }
    fun format(value0: Double): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter_8(ptr, value0, out.ptr))
        takeHstring(out.value)
    }
    fun formatInt(value0: Long): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter2_6(query(this@PermilleFormatter.ptr, guidOf(0xd4a8c1f0u, 0x80d0u, 0x4b0du, 0xa89e882c1e8f8310uL)), value0, out.ptr))
        takeHstring(out.value)
    }
    fun formatUInt(value0: ULong): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter2_7(query(this@PermilleFormatter.ptr, guidOf(0xd4a8c1f0u, 0x80d0u, 0x4b0du, 0xa89e882c1e8f8310uL)), value0, out.ptr))
        takeHstring(out.value)
    }
    fun formatDouble(value0: Double): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberFormatter2_8(query(this@PermilleFormatter.ptr, guidOf(0xd4a8c1f0u, 0x80d0u, 0x4b0du, 0xa89e882c1e8f8310uL)), value0, out.ptr))
        takeHstring(out.value)
    }
    fun parseInt(text: String): windows.globalization.numberformatting.IReference_Int64? = memScoped {
        val h0 = hstringOf(text)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberParser_6(query(this@PermilleFormatter.ptr, guidOf(0xe6659412u, 0x4a13u, 0x4a53u, 0x83a1392fbe4cff9fuL)), h0, out.ptr))
        out.value?.let { windows.globalization.numberformatting.IReference_Int64(it) }
    }
    fun parseUInt(text: String): windows.globalization.numberformatting.IReference_UInt64? = memScoped {
        val h0 = hstringOf(text)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberParser_7(query(this@PermilleFormatter.ptr, guidOf(0xe6659412u, 0x4a13u, 0x4a53u, 0x83a1392fbe4cff9fuL)), h0, out.ptr))
        out.value?.let { windows.globalization.numberformatting.IReference_UInt64(it) }
    }
    fun parseDouble(text: String): windows.globalization.numberformatting.IReference_Double? = memScoped {
        val h0 = hstringOf(text)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberParser_8(query(this@PermilleFormatter.ptr, guidOf(0xe6659412u, 0x4a13u, 0x4a53u, 0x83a1392fbe4cff9fuL)), h0, out.ptr))
        out.value?.let { windows.globalization.numberformatting.IReference_Double(it) }
    }
    var significantDigits: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISignificantDigitsOption_6(query(this@PermilleFormatter.ptr, guidOf(0x1d4dfcddu, 0x2d43u, 0x4ee8u, 0xbbf1c1b26a711a58uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISignificantDigitsOption_7(query(this@PermilleFormatter.ptr, guidOf(0x1d4dfcddu, 0x2d43u, 0x4ee8u, 0xbbf1c1b26a711a58uL)), value))
        }
    var numberRounder: windows.globalization.numberformatting.INumberRounder?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINumberRounderOption_6(query(this@PermilleFormatter.ptr, guidOf(0x3b088433u, 0x646fu, 0x4efeu, 0x8d4866eb2e49e736uL)), out.ptr))
        out.value?.let { windows.globalization.numberformatting.INumberRounder(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5473c375u, 0x38edu, 0x4631u, 0xb80cef34fc48b7f5uL)) }
            checkHresult(abiINumberRounderOption_7(query(this@PermilleFormatter.ptr, guidOf(0x3b088433u, 0x646fu, 0x4efeu, 0x8d4866eb2e49e736uL)), q0))
        }
    var isZeroSigned: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISignedZeroOption_6(query(this@PermilleFormatter.ptr, guidOf(0xfd1cdd31u, 0xa3cu, 0x49c4u, 0xa64296a1564f4f30uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISignedZeroOption_7(query(this@PermilleFormatter.ptr, guidOf(0xfd1cdd31u, 0xa3cu, 0x49c4u, 0xa64296a1564f4f30uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5007c49u, 0x7676u, 0x4db7u, 0x86311b6ff265caa9uL)
    }
}

private fun newPermilleFormatter0(languages: Inspectable?, geographicRegion: String): COpaquePointer = memScoped {
    val q0 = languages?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
    val h1 = hstringOf(geographicRegion)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPermilleFormatterFactory_6(factory("Windows.Globalization.NumberFormatting.PermilleFormatter", guidOf(0x2b37b4acu, 0xe638u, 0x4ed5u, 0xa99862f6b06a49aeuL)), q0, h1, out.ptr))
    out.value!!
}

object RoundingAlgorithm {
    const val None: Int = 0
    const val RoundDown: Int = 1
    const val RoundUp: Int = 2
    const val RoundTowardsZero: Int = 3
    const val RoundAwayFromZero: Int = 4
    const val RoundHalfDown: Int = 5
    const val RoundHalfUp: Int = 6
    const val RoundHalfTowardsZero: Int = 7
    const val RoundHalfAwayFromZero: Int = 8
    const val RoundHalfToEven: Int = 9
    const val RoundHalfToOdd: Int = 10
}

private fun abiISignificantDigitsNumberRounder_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISignificantDigitsNumberRounder_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISignificantDigitsNumberRounder_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISignificantDigitsNumberRounder_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class SignificantDigitsNumberRounder(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Globalization.NumberFormatting.SignificantDigitsNumberRounder"))
    fun roundInt32(value0: Int): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINumberRounder_6(ptr, value0, out.ptr))
        out.value
    }
    fun roundUInt32(value0: UInt): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiINumberRounder_7(ptr, value0, out.ptr))
        out.value
    }
    fun roundInt64(value0: Long): Long = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiINumberRounder_8(ptr, value0, out.ptr))
        out.value
    }
    fun roundUInt64(value0: ULong): ULong = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiINumberRounder_9(ptr, value0, out.ptr))
        out.value
    }
    fun roundSingle(value0: Float): Float = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiINumberRounder_10(ptr, value0, out.ptr))
        out.value
    }
    fun roundDouble(value0: Double): Double = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiINumberRounder_11(ptr, value0, out.ptr))
        out.value
    }
    var roundingAlgorithm: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISignificantDigitsNumberRounder_6(query(this@SignificantDigitsNumberRounder.ptr, guidOf(0xf5941bcau, 0x6646u, 0x4913u, 0x8c761b191ff94dfduL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISignificantDigitsNumberRounder_7(query(this@SignificantDigitsNumberRounder.ptr, guidOf(0xf5941bcau, 0x6646u, 0x4913u, 0x8c761b191ff94dfduL)), value))
        }
    var significantDigits: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISignificantDigitsNumberRounder_8(query(this@SignificantDigitsNumberRounder.ptr, guidOf(0xf5941bcau, 0x6646u, 0x4913u, 0x8c761b191ff94dfduL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISignificantDigitsNumberRounder_9(query(this@SignificantDigitsNumberRounder.ptr, guidOf(0xf5941bcau, 0x6646u, 0x4913u, 0x8c761b191ff94dfduL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5473c375u, 0x38edu, 0x4631u, 0xb80cef34fc48b7f5uL)
    }
}

