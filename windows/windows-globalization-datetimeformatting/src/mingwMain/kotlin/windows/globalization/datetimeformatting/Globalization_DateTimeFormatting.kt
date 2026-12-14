@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.globalization.datetimeformatting

import kotlinx.cinterop.*
import windows.runtime.*

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_9850(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_9851(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_9850(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_9851(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIDateTimeFormatter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDateTimeFormatter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDateTimeFormatter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDateTimeFormatter_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDateTimeFormatter_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDateTimeFormatter_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDateTimeFormatter_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDateTimeFormatter_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDateTimeFormatter_14(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDateTimeFormatter_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDateTimeFormatter_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDateTimeFormatter_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDateTimeFormatter_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDateTimeFormatter_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDateTimeFormatter_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDateTimeFormatter_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDateTimeFormatter_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDateTimeFormatter_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDateTimeFormatter2_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIDateTimeFormatterFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_9872(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_9873(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_9874(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_9872(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_9873(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_9874(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_9875(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.globalization.datetimeformatting.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_9875(ptr, out.ptr))
        out.value?.let { windows.globalization.datetimeformatting.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiIDateTimeFormatterFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDateTimeFormatterFactory_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIDateTimeFormatterFactory_9(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, address(a4))

private fun abiIDateTimeFormatterFactory_10(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiIDateTimeFormatterFactory_11(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: Int, a5: Int, a6: Int, a7: CPointer<*>?, a8: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, a4, a5, a6, address(a7), address(a8))

private fun abiIDateTimeFormatterFactory_12(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: Int, a5: Int, a6: Int, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?, a10: CPointer<*>?, a11: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, a4, a5, a6, address(a7), address(a8), address(a9), address(a10), address(a11))

private fun abiIDateTimeFormatterStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDateTimeFormatterStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDateTimeFormatterStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDateTimeFormatterStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DateTimeFormatter(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(formatTemplate: String) : this(newDateTimeFormatter0(formatTemplate))
    constructor(formatTemplate: String, languages: Inspectable?) : this(newDateTimeFormatter1(formatTemplate, languages))
    constructor(formatTemplate: String, languages: Inspectable?, geographicRegion: String, calendar: String, clock: String) : this(newDateTimeFormatter2(formatTemplate, languages, geographicRegion, calendar, clock))
    constructor(yearFormat: Int, monthFormat: Int, dayFormat: Int, dayOfWeekFormat: Int) : this(newDateTimeFormatter3(yearFormat, monthFormat, dayFormat, dayOfWeekFormat))
    constructor(hourFormat: Int, minuteFormat: Int, secondFormat: Int) : this(newDateTimeFormatter4(hourFormat, minuteFormat, secondFormat))
    constructor(yearFormat: Int, monthFormat: Int, dayFormat: Int, dayOfWeekFormat: Int, hourFormat: Int, minuteFormat: Int, secondFormat: Int, languages: Inspectable?) : this(newDateTimeFormatter5(yearFormat, monthFormat, dayFormat, dayOfWeekFormat, hourFormat, minuteFormat, secondFormat, languages))
    constructor(yearFormat: Int, monthFormat: Int, dayFormat: Int, dayOfWeekFormat: Int, hourFormat: Int, minuteFormat: Int, secondFormat: Int, languages: Inspectable?, geographicRegion: String, calendar: String, clock: String) : this(newDateTimeFormatter6(yearFormat, monthFormat, dayFormat, dayOfWeekFormat, hourFormat, minuteFormat, secondFormat, languages, geographicRegion, calendar, clock))
    val languages: windows.globalization.datetimeformatting.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDateTimeFormatter_6(ptr, out.ptr))
        out.value?.let { windows.globalization.datetimeformatting.IVectorView_String(it) }
    }
    val geographicRegion: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDateTimeFormatter_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val calendar: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDateTimeFormatter_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val clock: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDateTimeFormatter_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    var numeralSystem: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDateTimeFormatter_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDateTimeFormatter_11(ptr, h0))
        }
    val patterns: windows.globalization.datetimeformatting.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDateTimeFormatter_12(ptr, out.ptr))
        out.value?.let { windows.globalization.datetimeformatting.IVectorView_String(it) }
    }
    val template: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDateTimeFormatter_13(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun format(value0: windows.foundation.DateTime): String = memScoped {
        val s0 = allocArray<LongVar>(1)
        value0.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDateTimeFormatter_14(ptr, byValue(s0, 8L), out.ptr))
        takeHstring(out.value)
    }
    val includeYear: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDateTimeFormatter_15(ptr, out.ptr))
        out.value
    }
    val includeMonth: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDateTimeFormatter_16(ptr, out.ptr))
        out.value
    }
    val includeDayOfWeek: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDateTimeFormatter_17(ptr, out.ptr))
        out.value
    }
    val includeDay: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDateTimeFormatter_18(ptr, out.ptr))
        out.value
    }
    val includeHour: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDateTimeFormatter_19(ptr, out.ptr))
        out.value
    }
    val includeMinute: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDateTimeFormatter_20(ptr, out.ptr))
        out.value
    }
    val includeSecond: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDateTimeFormatter_21(ptr, out.ptr))
        out.value
    }
    val resolvedLanguage: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDateTimeFormatter_22(ptr, out.ptr))
        takeHstring(out.value)
    }
    val resolvedGeographicRegion: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDateTimeFormatter_23(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun format(datetime: windows.foundation.DateTime, timeZoneId: String): String = memScoped {
        val s0 = allocArray<LongVar>(1)
        datetime.write(s0)
        val h1 = hstringOf(timeZoneId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDateTimeFormatter2_6(query(this@DateTimeFormatter.ptr, guidOf(0x27c91a86u, 0xbdaau, 0x4fd0u, 0x9e36671d5aa5ee03uL)), byValue(s0, 8L), h1, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95eeca10u, 0x73e0u, 0x4e4bu, 0xa1833d6ad0ba35ecuL)
        val longDate: windows.globalization.datetimeformatting.DateTimeFormatter? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDateTimeFormatterStatics_6(factory("Windows.Globalization.DateTimeFormatting.DateTimeFormatter", guidOf(0xbfcde7c0u, 0xdf4cu, 0x4a2eu, 0x9012f47daf3f1212uL)), out.ptr))
            out.value?.let { windows.globalization.datetimeformatting.DateTimeFormatter(it) }
        }
    
        val longTime: windows.globalization.datetimeformatting.DateTimeFormatter? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDateTimeFormatterStatics_7(factory("Windows.Globalization.DateTimeFormatting.DateTimeFormatter", guidOf(0xbfcde7c0u, 0xdf4cu, 0x4a2eu, 0x9012f47daf3f1212uL)), out.ptr))
            out.value?.let { windows.globalization.datetimeformatting.DateTimeFormatter(it) }
        }
    
        val shortDate: windows.globalization.datetimeformatting.DateTimeFormatter? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDateTimeFormatterStatics_8(factory("Windows.Globalization.DateTimeFormatting.DateTimeFormatter", guidOf(0xbfcde7c0u, 0xdf4cu, 0x4a2eu, 0x9012f47daf3f1212uL)), out.ptr))
            out.value?.let { windows.globalization.datetimeformatting.DateTimeFormatter(it) }
        }
    
        val shortTime: windows.globalization.datetimeformatting.DateTimeFormatter? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDateTimeFormatterStatics_9(factory("Windows.Globalization.DateTimeFormatting.DateTimeFormatter", guidOf(0xbfcde7c0u, 0xdf4cu, 0x4a2eu, 0x9012f47daf3f1212uL)), out.ptr))
            out.value?.let { windows.globalization.datetimeformatting.DateTimeFormatter(it) }
        }
    
    }
}

private fun newDateTimeFormatter0(formatTemplate: String): COpaquePointer = memScoped {
    val h0 = hstringOf(formatTemplate)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIDateTimeFormatterFactory_6(factory("Windows.Globalization.DateTimeFormatting.DateTimeFormatter", guidOf(0xec8d8a53u, 0x1a2eu, 0x412du, 0x88153b745fb1a2a0uL)), h0, out.ptr))
    out.value!!
}

private fun newDateTimeFormatter1(formatTemplate: String, languages: Inspectable?): COpaquePointer = memScoped {
    val h0 = hstringOf(formatTemplate)
    val q1 = languages?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIDateTimeFormatterFactory_7(factory("Windows.Globalization.DateTimeFormatting.DateTimeFormatter", guidOf(0xec8d8a53u, 0x1a2eu, 0x412du, 0x88153b745fb1a2a0uL)), h0, q1, out.ptr))
    out.value!!
}

private fun newDateTimeFormatter2(formatTemplate: String, languages: Inspectable?, geographicRegion: String, calendar: String, clock: String): COpaquePointer = memScoped {
    val h0 = hstringOf(formatTemplate)
    val q1 = languages?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
    val h2 = hstringOf(geographicRegion)
    val h3 = hstringOf(calendar)
    val h4 = hstringOf(clock)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIDateTimeFormatterFactory_8(factory("Windows.Globalization.DateTimeFormatting.DateTimeFormatter", guidOf(0xec8d8a53u, 0x1a2eu, 0x412du, 0x88153b745fb1a2a0uL)), h0, q1, h2, h3, h4, out.ptr))
    out.value!!
}

private fun newDateTimeFormatter3(yearFormat: Int, monthFormat: Int, dayFormat: Int, dayOfWeekFormat: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIDateTimeFormatterFactory_9(factory("Windows.Globalization.DateTimeFormatting.DateTimeFormatter", guidOf(0xec8d8a53u, 0x1a2eu, 0x412du, 0x88153b745fb1a2a0uL)), yearFormat, monthFormat, dayFormat, dayOfWeekFormat, out.ptr))
    out.value!!
}

private fun newDateTimeFormatter4(hourFormat: Int, minuteFormat: Int, secondFormat: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIDateTimeFormatterFactory_10(factory("Windows.Globalization.DateTimeFormatting.DateTimeFormatter", guidOf(0xec8d8a53u, 0x1a2eu, 0x412du, 0x88153b745fb1a2a0uL)), hourFormat, minuteFormat, secondFormat, out.ptr))
    out.value!!
}

private fun newDateTimeFormatter5(yearFormat: Int, monthFormat: Int, dayFormat: Int, dayOfWeekFormat: Int, hourFormat: Int, minuteFormat: Int, secondFormat: Int, languages: Inspectable?): COpaquePointer = memScoped {
    val q7 = languages?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIDateTimeFormatterFactory_11(factory("Windows.Globalization.DateTimeFormatting.DateTimeFormatter", guidOf(0xec8d8a53u, 0x1a2eu, 0x412du, 0x88153b745fb1a2a0uL)), yearFormat, monthFormat, dayFormat, dayOfWeekFormat, hourFormat, minuteFormat, secondFormat, q7, out.ptr))
    out.value!!
}

private fun newDateTimeFormatter6(yearFormat: Int, monthFormat: Int, dayFormat: Int, dayOfWeekFormat: Int, hourFormat: Int, minuteFormat: Int, secondFormat: Int, languages: Inspectable?, geographicRegion: String, calendar: String, clock: String): COpaquePointer = memScoped {
    val q7 = languages?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
    val h8 = hstringOf(geographicRegion)
    val h9 = hstringOf(calendar)
    val h10 = hstringOf(clock)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIDateTimeFormatterFactory_12(factory("Windows.Globalization.DateTimeFormatting.DateTimeFormatter", guidOf(0xec8d8a53u, 0x1a2eu, 0x412du, 0x88153b745fb1a2a0uL)), yearFormat, monthFormat, dayFormat, dayOfWeekFormat, hourFormat, minuteFormat, secondFormat, q7, h8, h9, h10, out.ptr))
    out.value!!
}

object DayFormat {
    const val None: Int = 0
    const val Default: Int = 1
}

object DayOfWeekFormat {
    const val None: Int = 0
    const val Default: Int = 1
    const val Abbreviated: Int = 2
    const val Full: Int = 3
}

object HourFormat {
    const val None: Int = 0
    const val Default: Int = 1
}

object MinuteFormat {
    const val None: Int = 0
    const val Default: Int = 1
}

object MonthFormat {
    const val None: Int = 0
    const val Default: Int = 1
    const val Abbreviated: Int = 2
    const val Full: Int = 3
    const val Numeric: Int = 4
}

object SecondFormat {
    const val None: Int = 0
    const val Default: Int = 1
}

object YearFormat {
    const val None: Int = 0
    const val Default: Int = 1
    const val Abbreviated: Int = 2
    const val Full: Int = 3
}

