@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.globalization.phonenumberformatting

import kotlinx.cinterop.*
import windows.runtime.*

object PhoneNumberFormat {
    const val E164: Int = 0
    const val International: Int = 1
    const val National: Int = 2
    const val Rfc3966: Int = 3
}

private fun abiIPhoneNumberFormatter_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPhoneNumberFormatter_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIPhoneNumberFormatter_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPhoneNumberFormatter_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPhoneNumberFormatter_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPhoneNumberFormatterStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPhoneNumberFormatterStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIPhoneNumberFormatterStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PhoneNumberFormatter(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Globalization.PhoneNumberFormatting.PhoneNumberFormatter"))
    fun format(number: windows.globalization.phonenumberformatting.PhoneNumberInfo?): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneNumberFormatter_6(ptr, number?.ptr, out.ptr))
        takeHstring(out.value)
    }
    fun format(number: windows.globalization.phonenumberformatting.PhoneNumberInfo?, numberFormat: Int): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneNumberFormatter_7(ptr, number?.ptr, numberFormat, out.ptr))
        takeHstring(out.value)
    }
    fun formatPartialString(number: String): String = memScoped {
        val h0 = hstringOf(number)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneNumberFormatter_8(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    fun formatString(number: String): String = memScoped {
        val h0 = hstringOf(number)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneNumberFormatter_9(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    fun formatStringWithLeftToRightMarkers(number: String): String = memScoped {
        val h0 = hstringOf(number)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneNumberFormatter_10(ptr, h0, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1556b49eu, 0xbad4u, 0x4b4au, 0x900d4407adb7c981uL)
        fun getCountryCodeForRegion(regionCode: String): Int = memScoped {
            val h0 = hstringOf(regionCode)
            val out = alloc<IntVar>()
            checkHresult(abiIPhoneNumberFormatterStatics_7(factory("Windows.Globalization.PhoneNumberFormatting.PhoneNumberFormatter", guidOf(0x5ca6f931u, 0x84d9u, 0x414bu, 0xab4ea0552c878602uL)), h0, out.ptr))
            out.value
        }
    
        fun getNationalDirectDialingPrefixForRegion(regionCode: String, stripNonDigit: Boolean): String = memScoped {
            val h0 = hstringOf(regionCode)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneNumberFormatterStatics_8(factory("Windows.Globalization.PhoneNumberFormatting.PhoneNumberFormatter", guidOf(0x5ca6f931u, 0x84d9u, 0x414bu, 0xab4ea0552c878602uL)), h0, (if (stripNonDigit) 1 else 0).toUByte(), out.ptr))
            takeHstring(out.value)
        }
    
        fun wrapWithLeftToRightMarkers(number: String): String = memScoped {
            val h0 = hstringOf(number)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneNumberFormatterStatics_9(factory("Windows.Globalization.PhoneNumberFormatting.PhoneNumberFormatter", guidOf(0x5ca6f931u, 0x84d9u, 0x414bu, 0xab4ea0552c878602uL)), h0, out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIPhoneNumberInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneNumberInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneNumberInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneNumberInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneNumberInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneNumberInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneNumberInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneNumberInfo_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStringable_6_9985(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneNumberInfoFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PhoneNumberInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(number: String) : this(newPhoneNumberInfo0(number))
    val countryCode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneNumberInfo_6(ptr, out.ptr))
        out.value
    }
    val phoneNumber: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneNumberInfo_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getLengthOfGeographicalAreaCode(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneNumberInfo_8(ptr, out.ptr))
        out.value
    }
    fun getNationalSignificantNumber(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneNumberInfo_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getLengthOfNationalDestinationCode(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneNumberInfo_10(ptr, out.ptr))
        out.value
    }
    fun predictNumberKind(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneNumberInfo_11(ptr, out.ptr))
        out.value
    }
    fun getGeographicRegionCode(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneNumberInfo_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun checkNumberMatch(otherNumber: windows.globalization.phonenumberformatting.PhoneNumberInfo?): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneNumberInfo_13(ptr, otherNumber?.ptr, out.ptr))
        out.value
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_9985(query(this@PhoneNumberInfo.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c7ce4ddu, 0xc8b4u, 0x4ea3u, 0x9aefb342e2c5b417uL)
    }
}

private fun newPhoneNumberInfo0(number: String): COpaquePointer = memScoped {
    val h0 = hstringOf(number)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPhoneNumberInfoFactory_6(factory("Windows.Globalization.PhoneNumberFormatting.PhoneNumberInfo", guidOf(0x8202b964u, 0xadaau, 0x4cffu, 0x8fcf17e7516a28ffuL)), h0, out.ptr))
    out.value!!
}

object PhoneNumberMatchResult {
    const val NoMatch: Int = 0
    const val ShortNationalSignificantNumberMatch: Int = 1
    const val NationalSignificantNumberMatch: Int = 2
    const val ExactMatch: Int = 3
}

object PhoneNumberParseResult {
    const val Valid: Int = 0
    const val NotANumber: Int = 1
    const val InvalidCountryCode: Int = 2
    const val TooShort: Int = 3
    const val TooLong: Int = 4
}

object PredictedPhoneNumberKind {
    const val FixedLine: Int = 0
    const val Mobile: Int = 1
    const val FixedLineOrMobile: Int = 2
    const val TollFree: Int = 3
    const val PremiumRate: Int = 4
    const val SharedCost: Int = 5
    const val Voip: Int = 6
    const val PersonalNumber: Int = 7
    const val Pager: Int = 8
    const val UniversalAccountNumber: Int = 9
    const val Voicemail: Int = 10
    const val Unknown: Int = 11
}

