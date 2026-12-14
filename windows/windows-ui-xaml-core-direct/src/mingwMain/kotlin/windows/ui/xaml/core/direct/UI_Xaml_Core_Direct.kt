@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.xaml.core.direct

import kotlinx.cinterop.*
import windows.runtime.*

class IXamlDirectObject(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)
    }
}

private fun abiIXamlDirect_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXamlDirect_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXamlDirect_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIXamlDirect_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXamlDirect_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXamlDirect_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2.toInt())

private fun abiIXamlDirect_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Double): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Double) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIXamlDirect_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIXamlDirect_14(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXamlDirect_15(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Long): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIXamlDirect_16(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Long): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIXamlDirect_17(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Long): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIXamlDirect_18(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Long): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIXamlDirect_19(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Long): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIXamlDirect_20(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Long): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIXamlDirect_21(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Long): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIXamlDirect_22(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Long): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIXamlDirect_23(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Long): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIXamlDirect_24(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Long): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIXamlDirect_25(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Long): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIXamlDirect_26(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Long): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIXamlDirect_27(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2.toInt())

private fun abiIXamlDirect_28(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXamlDirect_29(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXamlDirect_30(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXamlDirect_31(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXamlDirect_32(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXamlDirect_33(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXamlDirect_34(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXamlDirect_35(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXamlDirect_36(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXamlDirect_37(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXamlDirect_38(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXamlDirect_39(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXamlDirect_40(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXamlDirect_41(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXamlDirect_42(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXamlDirect_43(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXamlDirect_44(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXamlDirect_45(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXamlDirect_46(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXamlDirect_47(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 47).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIXamlDirect_48(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXamlDirect_49(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIXamlDirect_50(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXamlDirect_51(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIXamlDirect_52(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXamlDirect_53(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 53).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIXamlDirect_54(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlDirect_55(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXamlDirect_56(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: UByte): Int = method(self, 56).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3.toInt())

private fun abiIXamlDirect_57(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXamlDirectStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class XamlDirect(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getObject(xamlDirectObject: Inspectable?): Inspectable? = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlDirect_6(ptr, q0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun getXamlDirectObject(`object`: Inspectable?): windows.ui.xaml.core.direct.IXamlDirectObject? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlDirect_7(ptr, `object`?.ptr, out.ptr))
        out.value?.let { windows.ui.xaml.core.direct.IXamlDirectObject(it) }
    }
    fun createInstance(typeIndex: Int): windows.ui.xaml.core.direct.IXamlDirectObject? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlDirect_8(ptr, typeIndex, out.ptr))
        out.value?.let { windows.ui.xaml.core.direct.IXamlDirectObject(it) }
    }
    fun setObjectProperty(xamlDirectObject: Inspectable?, propertyIndex: Int, value0: Inspectable?): Unit = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        checkHresult(abiIXamlDirect_9(ptr, q0, propertyIndex, value0?.ptr))
        Unit
    }
    fun setXamlDirectObjectProperty(xamlDirectObject: Inspectable?, propertyIndex: Int, value0: Inspectable?): Unit = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val q2 = value0?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        checkHresult(abiIXamlDirect_10(ptr, q0, propertyIndex, q2))
        Unit
    }
    fun setBooleanProperty(xamlDirectObject: Inspectable?, propertyIndex: Int, value0: Boolean): Unit = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        checkHresult(abiIXamlDirect_11(ptr, q0, propertyIndex, (if (value0) 1 else 0).toUByte()))
        Unit
    }
    fun setDoubleProperty(xamlDirectObject: Inspectable?, propertyIndex: Int, value0: Double): Unit = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        checkHresult(abiIXamlDirect_12(ptr, q0, propertyIndex, value0))
        Unit
    }
    fun setInt32Property(xamlDirectObject: Inspectable?, propertyIndex: Int, value0: Int): Unit = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        checkHresult(abiIXamlDirect_13(ptr, q0, propertyIndex, value0))
        Unit
    }
    fun setStringProperty(xamlDirectObject: Inspectable?, propertyIndex: Int, value0: String): Unit = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val h2 = hstringOf(value0)
        checkHresult(abiIXamlDirect_14(ptr, q0, propertyIndex, h2))
        Unit
    }
    fun setDateTimeProperty(xamlDirectObject: Inspectable?, propertyIndex: Int, value0: windows.foundation.DateTime): Unit = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val s2 = allocArray<LongVar>(1)
        value0.write(s2)
        checkHresult(abiIXamlDirect_15(ptr, q0, propertyIndex, byValue(s2, 8L)))
        Unit
    }
    fun setPointProperty(xamlDirectObject: Inspectable?, propertyIndex: Int, value0: windows.foundation.Point): Unit = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val s2 = allocArray<LongVar>(1)
        value0.write(s2)
        checkHresult(abiIXamlDirect_16(ptr, q0, propertyIndex, byValue(s2, 8L)))
        Unit
    }
    fun setRectProperty(xamlDirectObject: Inspectable?, propertyIndex: Int, value0: windows.foundation.Rect): Unit = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val s2 = allocArray<LongVar>(2)
        value0.write(s2)
        checkHresult(abiIXamlDirect_17(ptr, q0, propertyIndex, byValue(s2, 16L)))
        Unit
    }
    fun setSizeProperty(xamlDirectObject: Inspectable?, propertyIndex: Int, value0: windows.foundation.Size): Unit = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val s2 = allocArray<LongVar>(1)
        value0.write(s2)
        checkHresult(abiIXamlDirect_18(ptr, q0, propertyIndex, byValue(s2, 8L)))
        Unit
    }
    fun setTimeSpanProperty(xamlDirectObject: Inspectable?, propertyIndex: Int, value0: windows.foundation.TimeSpan): Unit = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val s2 = allocArray<LongVar>(1)
        value0.write(s2)
        checkHresult(abiIXamlDirect_19(ptr, q0, propertyIndex, byValue(s2, 8L)))
        Unit
    }
    fun setColorProperty(xamlDirectObject: Inspectable?, propertyIndex: Int, value0: windows.ui.Color): Unit = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val s2 = allocArray<LongVar>(1)
        value0.write(s2)
        checkHresult(abiIXamlDirect_20(ptr, q0, propertyIndex, byValue(s2, 4L)))
        Unit
    }
    fun setCornerRadiusProperty(xamlDirectObject: Inspectable?, propertyIndex: Int, value0: windows.ui.xaml.CornerRadius): Unit = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val s2 = allocArray<LongVar>(4)
        value0.write(s2)
        checkHresult(abiIXamlDirect_21(ptr, q0, propertyIndex, byValue(s2, 32L)))
        Unit
    }
    fun setDurationProperty(xamlDirectObject: Inspectable?, propertyIndex: Int, value0: windows.ui.xaml.Duration): Unit = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val s2 = allocArray<LongVar>(2)
        value0.write(s2)
        checkHresult(abiIXamlDirect_22(ptr, q0, propertyIndex, byValue(s2, 16L)))
        Unit
    }
    fun setGridLengthProperty(xamlDirectObject: Inspectable?, propertyIndex: Int, value0: windows.ui.xaml.GridLength): Unit = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val s2 = allocArray<LongVar>(2)
        value0.write(s2)
        checkHresult(abiIXamlDirect_23(ptr, q0, propertyIndex, byValue(s2, 16L)))
        Unit
    }
    fun setThicknessProperty(xamlDirectObject: Inspectable?, propertyIndex: Int, value0: windows.ui.xaml.Thickness): Unit = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val s2 = allocArray<LongVar>(4)
        value0.write(s2)
        checkHresult(abiIXamlDirect_24(ptr, q0, propertyIndex, byValue(s2, 32L)))
        Unit
    }
    fun setMatrixProperty(xamlDirectObject: Inspectable?, propertyIndex: Int, value0: windows.ui.xaml.media.Matrix): Unit = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val s2 = allocArray<LongVar>(6)
        value0.write(s2)
        checkHresult(abiIXamlDirect_25(ptr, q0, propertyIndex, byValue(s2, 48L)))
        Unit
    }
    fun setMatrix3DProperty(xamlDirectObject: Inspectable?, propertyIndex: Int, value0: windows.ui.xaml.media.media3d.Matrix3D): Unit = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val s2 = allocArray<LongVar>(16)
        value0.write(s2)
        checkHresult(abiIXamlDirect_26(ptr, q0, propertyIndex, byValue(s2, 128L)))
        Unit
    }
    fun setEnumProperty(xamlDirectObject: Inspectable?, propertyIndex: Int, value0: UInt): Unit = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        checkHresult(abiIXamlDirect_27(ptr, q0, propertyIndex, value0))
        Unit
    }
    fun getObjectProperty(xamlDirectObject: Inspectable?, propertyIndex: Int): Inspectable? = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlDirect_28(ptr, q0, propertyIndex, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun getXamlDirectObjectProperty(xamlDirectObject: Inspectable?, propertyIndex: Int): windows.ui.xaml.core.direct.IXamlDirectObject? = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlDirect_29(ptr, q0, propertyIndex, out.ptr))
        out.value?.let { windows.ui.xaml.core.direct.IXamlDirectObject(it) }
    }
    fun getBooleanProperty(xamlDirectObject: Inspectable?, propertyIndex: Int): Boolean = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val out = alloc<UByteVar>()
        checkHresult(abiIXamlDirect_30(ptr, q0, propertyIndex, out.ptr))
        out.value.toInt() != 0
    }
    fun getDoubleProperty(xamlDirectObject: Inspectable?, propertyIndex: Int): Double = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val out = alloc<DoubleVar>()
        checkHresult(abiIXamlDirect_31(ptr, q0, propertyIndex, out.ptr))
        out.value
    }
    fun getInt32Property(xamlDirectObject: Inspectable?, propertyIndex: Int): Int = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val out = alloc<IntVar>()
        checkHresult(abiIXamlDirect_32(ptr, q0, propertyIndex, out.ptr))
        out.value
    }
    fun getStringProperty(xamlDirectObject: Inspectable?, propertyIndex: Int): String = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlDirect_33(ptr, q0, propertyIndex, out.ptr))
        takeHstring(out.value)
    }
    fun getDateTimeProperty(xamlDirectObject: Inspectable?, propertyIndex: Int): windows.foundation.DateTime = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val out = allocArray<LongVar>(1)
        checkHresult(abiIXamlDirect_34(ptr, q0, propertyIndex, out))
        windows.foundation.DateTime.read(out)
    }
    fun getPointProperty(xamlDirectObject: Inspectable?, propertyIndex: Int): windows.foundation.Point = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val out = allocArray<LongVar>(1)
        checkHresult(abiIXamlDirect_35(ptr, q0, propertyIndex, out))
        windows.foundation.Point.read(out)
    }
    fun getRectProperty(xamlDirectObject: Inspectable?, propertyIndex: Int): windows.foundation.Rect = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val out = allocArray<LongVar>(2)
        checkHresult(abiIXamlDirect_36(ptr, q0, propertyIndex, out))
        windows.foundation.Rect.read(out)
    }
    fun getSizeProperty(xamlDirectObject: Inspectable?, propertyIndex: Int): windows.foundation.Size = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val out = allocArray<LongVar>(1)
        checkHresult(abiIXamlDirect_37(ptr, q0, propertyIndex, out))
        windows.foundation.Size.read(out)
    }
    fun getTimeSpanProperty(xamlDirectObject: Inspectable?, propertyIndex: Int): windows.foundation.TimeSpan = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val out = allocArray<LongVar>(1)
        checkHresult(abiIXamlDirect_38(ptr, q0, propertyIndex, out))
        windows.foundation.TimeSpan.read(out)
    }
    fun getColorProperty(xamlDirectObject: Inspectable?, propertyIndex: Int): windows.ui.Color = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val out = allocArray<LongVar>(1)
        checkHresult(abiIXamlDirect_39(ptr, q0, propertyIndex, out))
        windows.ui.Color.read(out)
    }
    fun getCornerRadiusProperty(xamlDirectObject: Inspectable?, propertyIndex: Int): windows.ui.xaml.CornerRadius = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val out = allocArray<LongVar>(4)
        checkHresult(abiIXamlDirect_40(ptr, q0, propertyIndex, out))
        windows.ui.xaml.CornerRadius.read(out)
    }
    fun getDurationProperty(xamlDirectObject: Inspectable?, propertyIndex: Int): windows.ui.xaml.Duration = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val out = allocArray<LongVar>(2)
        checkHresult(abiIXamlDirect_41(ptr, q0, propertyIndex, out))
        windows.ui.xaml.Duration.read(out)
    }
    fun getGridLengthProperty(xamlDirectObject: Inspectable?, propertyIndex: Int): windows.ui.xaml.GridLength = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val out = allocArray<LongVar>(2)
        checkHresult(abiIXamlDirect_42(ptr, q0, propertyIndex, out))
        windows.ui.xaml.GridLength.read(out)
    }
    fun getThicknessProperty(xamlDirectObject: Inspectable?, propertyIndex: Int): windows.ui.xaml.Thickness = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val out = allocArray<LongVar>(4)
        checkHresult(abiIXamlDirect_43(ptr, q0, propertyIndex, out))
        windows.ui.xaml.Thickness.read(out)
    }
    fun getMatrixProperty(xamlDirectObject: Inspectable?, propertyIndex: Int): windows.ui.xaml.media.Matrix = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val out = allocArray<LongVar>(6)
        checkHresult(abiIXamlDirect_44(ptr, q0, propertyIndex, out))
        windows.ui.xaml.media.Matrix.read(out)
    }
    fun getMatrix3DProperty(xamlDirectObject: Inspectable?, propertyIndex: Int): windows.ui.xaml.media.media3d.Matrix3D = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val out = allocArray<LongVar>(16)
        checkHresult(abiIXamlDirect_45(ptr, q0, propertyIndex, out))
        windows.ui.xaml.media.media3d.Matrix3D.read(out)
    }
    fun getEnumProperty(xamlDirectObject: Inspectable?, propertyIndex: Int): UInt = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val out = alloc<UIntVar>()
        checkHresult(abiIXamlDirect_46(ptr, q0, propertyIndex, out.ptr))
        out.value
    }
    fun clearProperty(xamlDirectObject: Inspectable?, propertyIndex: Int): Unit = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        checkHresult(abiIXamlDirect_47(ptr, q0, propertyIndex))
        Unit
    }
    fun getCollectionCount(xamlDirectObject: Inspectable?): UInt = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val out = alloc<UIntVar>()
        checkHresult(abiIXamlDirect_48(ptr, q0, out.ptr))
        out.value
    }
    fun getXamlDirectObjectFromCollectionAt(xamlDirectObject: Inspectable?, index: UInt): windows.ui.xaml.core.direct.IXamlDirectObject? = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlDirect_49(ptr, q0, index, out.ptr))
        out.value?.let { windows.ui.xaml.core.direct.IXamlDirectObject(it) }
    }
    fun addToCollection(xamlDirectObject: Inspectable?, value0: Inspectable?): Unit = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val q1 = value0?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        checkHresult(abiIXamlDirect_50(ptr, q0, q1))
        Unit
    }
    fun insertIntoCollectionAt(xamlDirectObject: Inspectable?, index: UInt, value0: Inspectable?): Unit = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val q2 = value0?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        checkHresult(abiIXamlDirect_51(ptr, q0, index, q2))
        Unit
    }
    fun removeFromCollection(xamlDirectObject: Inspectable?, value0: Inspectable?): Boolean = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val q1 = value0?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        val out = alloc<UByteVar>()
        checkHresult(abiIXamlDirect_52(ptr, q0, q1, out.ptr))
        out.value.toInt() != 0
    }
    fun removeFromCollectionAt(xamlDirectObject: Inspectable?, index: UInt): Unit = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        checkHresult(abiIXamlDirect_53(ptr, q0, index))
        Unit
    }
    fun clearCollection(xamlDirectObject: Inspectable?): Unit = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        checkHresult(abiIXamlDirect_54(ptr, q0))
        Unit
    }
    fun addEventHandler(xamlDirectObject: Inspectable?, eventIndex: Int, handler0: Inspectable?): Unit = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        checkHresult(abiIXamlDirect_55(ptr, q0, eventIndex, handler0?.ptr))
        Unit
    }
    fun addEventHandler(xamlDirectObject: Inspectable?, eventIndex: Int, handler0: Inspectable?, handledEventsToo: Boolean): Unit = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        checkHresult(abiIXamlDirect_56(ptr, q0, eventIndex, handler0?.ptr, (if (handledEventsToo) 1 else 0).toUByte()))
        Unit
    }
    fun removeEventHandler(xamlDirectObject: Inspectable?, eventIndex: Int, handler0: Inspectable?): Unit = memScoped {
        val q0 = xamlDirectObject?.let { query(it.ptr, guidOf(0x10614a82u, 0xcee4u, 0x4645u, 0xba25d071ce778355uL)) }
        checkHresult(abiIXamlDirect_57(ptr, q0, eventIndex, handler0?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ffa1295u, 0xadd2u, 0x590fu, 0xa05170989b866adeuL)
        fun getDefault(): windows.ui.xaml.core.direct.XamlDirect? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIXamlDirectStatics_6(factory("Windows.UI.Xaml.Core.Direct.XamlDirect", guidOf(0x321887ccu, 0x14e4u, 0x5c6fu, 0x878dfbb604ad7d17uL)), out.ptr))
            out.value?.let { windows.ui.xaml.core.direct.XamlDirect(it) }
        }
    
    }
}

object XamlEventIndex {
    const val FrameworkElement_DataContextChanged: Int = 16
    const val FrameworkElement_SizeChanged: Int = 17
    const val FrameworkElement_LayoutUpdated: Int = 18
    const val UIElement_KeyUp: Int = 22
    const val UIElement_KeyDown: Int = 23
    const val UIElement_GotFocus: Int = 24
    const val UIElement_LostFocus: Int = 25
    const val UIElement_DragStarting: Int = 26
    const val UIElement_DropCompleted: Int = 27
    const val UIElement_CharacterReceived: Int = 28
    const val UIElement_DragEnter: Int = 29
    const val UIElement_DragLeave: Int = 30
    const val UIElement_DragOver: Int = 31
    const val UIElement_Drop: Int = 32
    const val UIElement_PointerPressed: Int = 38
    const val UIElement_PointerMoved: Int = 39
    const val UIElement_PointerReleased: Int = 40
    const val UIElement_PointerEntered: Int = 41
    const val UIElement_PointerExited: Int = 42
    const val UIElement_PointerCaptureLost: Int = 43
    const val UIElement_PointerCanceled: Int = 44
    const val UIElement_PointerWheelChanged: Int = 45
    const val UIElement_Tapped: Int = 46
    const val UIElement_DoubleTapped: Int = 47
    const val UIElement_Holding: Int = 48
    const val UIElement_ContextRequested: Int = 49
    const val UIElement_ContextCanceled: Int = 50
    const val UIElement_RightTapped: Int = 51
    const val UIElement_ManipulationStarting: Int = 52
    const val UIElement_ManipulationInertiaStarting: Int = 53
    const val UIElement_ManipulationStarted: Int = 54
    const val UIElement_ManipulationDelta: Int = 55
    const val UIElement_ManipulationCompleted: Int = 56
    const val UIElement_ProcessKeyboardAccelerators: Int = 60
    const val UIElement_GettingFocus: Int = 61
    const val UIElement_LosingFocus: Int = 62
    const val UIElement_NoFocusCandidateFound: Int = 63
    const val UIElement_PreviewKeyDown: Int = 64
    const val UIElement_PreviewKeyUp: Int = 65
    const val UIElement_BringIntoViewRequested: Int = 66
    const val AppBar_Opening: Int = 109
    const val AppBar_Opened: Int = 110
    const val AppBar_Closing: Int = 111
    const val AppBar_Closed: Int = 112
    const val AutoSuggestBox_SuggestionChosen: Int = 113
    const val AutoSuggestBox_TextChanged: Int = 114
    const val AutoSuggestBox_QuerySubmitted: Int = 115
    const val CalendarDatePicker_CalendarViewDayItemChanging: Int = 116
    const val CalendarDatePicker_DateChanged: Int = 117
    const val CalendarDatePicker_Opened: Int = 118
    const val CalendarDatePicker_Closed: Int = 119
    const val CalendarView_CalendarViewDayItemChanging: Int = 120
    const val CalendarView_SelectedDatesChanged: Int = 121
    const val ComboBox_DropDownClosed: Int = 122
    const val ComboBox_DropDownOpened: Int = 123
    const val CommandBar_DynamicOverflowItemsChanging: Int = 124
    const val ContentDialog_Closing: Int = 126
    const val ContentDialog_Closed: Int = 127
    const val ContentDialog_Opened: Int = 128
    const val ContentDialog_PrimaryButtonClick: Int = 129
    const val ContentDialog_SecondaryButtonClick: Int = 130
    const val ContentDialog_CloseButtonClick: Int = 131
    const val Control_FocusEngaged: Int = 132
    const val Control_FocusDisengaged: Int = 133
    const val DatePicker_DateChanged: Int = 135
    const val Frame_Navigated: Int = 136
    const val Frame_Navigating: Int = 137
    const val Frame_NavigationFailed: Int = 138
    const val Frame_NavigationStopped: Int = 139
    const val Hub_SectionHeaderClick: Int = 143
    const val Hub_SectionsInViewChanged: Int = 144
    const val ItemsPresenter_HorizontalSnapPointsChanged: Int = 148
    const val ItemsPresenter_VerticalSnapPointsChanged: Int = 149
    const val ListViewBase_ItemClick: Int = 150
    const val ListViewBase_DragItemsStarting: Int = 151
    const val ListViewBase_DragItemsCompleted: Int = 152
    const val ListViewBase_ContainerContentChanging: Int = 153
    const val ListViewBase_ChoosingItemContainer: Int = 154
    const val ListViewBase_ChoosingGroupHeaderContainer: Int = 155
    const val MediaTransportControls_ThumbnailRequested: Int = 167
    const val MenuFlyoutItem_Click: Int = 168
    const val RichEditBox_TextChanging: Int = 177
    const val ScrollViewer_ViewChanging: Int = 192
    const val ScrollViewer_ViewChanged: Int = 193
    const val ScrollViewer_DirectManipulationStarted: Int = 194
    const val ScrollViewer_DirectManipulationCompleted: Int = 195
    const val SearchBox_QueryChanged: Int = 196
    const val SearchBox_SuggestionsRequested: Int = 197
    const val SearchBox_QuerySubmitted: Int = 198
    const val SearchBox_ResultSuggestionChosen: Int = 199
    const val SearchBox_PrepareForFocusOnKeyboardInput: Int = 200
    const val SemanticZoom_ViewChangeStarted: Int = 201
    const val SemanticZoom_ViewChangeCompleted: Int = 202
    const val SettingsFlyout_BackClick: Int = 203
    const val StackPanel_HorizontalSnapPointsChanged: Int = 208
    const val StackPanel_VerticalSnapPointsChanged: Int = 209
    const val TimePicker_TimeChanged: Int = 227
    const val ToggleSwitch_Toggled: Int = 228
    const val ToolTip_Closed: Int = 229
    const val ToolTip_Opened: Int = 230
    const val VirtualizingStackPanel_CleanUpVirtualizedItemEvent: Int = 231
    const val WebView_SeparateProcessLost: Int = 232
    const val WebView_LoadCompleted: Int = 233
    const val WebView_ScriptNotify: Int = 234
    const val WebView_NavigationFailed: Int = 235
    const val WebView_NavigationStarting: Int = 236
    const val WebView_ContentLoading: Int = 237
    const val WebView_DOMContentLoaded: Int = 238
    const val WebView_NavigationCompleted: Int = 239
    const val WebView_FrameNavigationStarting: Int = 240
    const val WebView_FrameContentLoading: Int = 241
    const val WebView_FrameDOMContentLoaded: Int = 242
    const val WebView_FrameNavigationCompleted: Int = 243
    const val WebView_LongRunningScriptDetected: Int = 244
    const val WebView_UnsafeContentWarningDisplaying: Int = 245
    const val WebView_UnviewableContentIdentified: Int = 246
    const val WebView_ContainsFullScreenElementChanged: Int = 247
    const val WebView_UnsupportedUriSchemeIdentified: Int = 248
    const val WebView_NewWindowRequested: Int = 249
    const val WebView_PermissionRequested: Int = 250
    const val ButtonBase_Click: Int = 256
    const val CarouselPanel_HorizontalSnapPointsChanged: Int = 257
    const val CarouselPanel_VerticalSnapPointsChanged: Int = 258
    const val OrientedVirtualizingPanel_HorizontalSnapPointsChanged: Int = 263
    const val OrientedVirtualizingPanel_VerticalSnapPointsChanged: Int = 264
    const val RangeBase_ValueChanged: Int = 267
    const val ScrollBar_Scroll: Int = 268
    const val Selector_SelectionChanged: Int = 269
    const val Thumb_DragStarted: Int = 270
    const val Thumb_DragDelta: Int = 271
    const val Thumb_DragCompleted: Int = 272
    const val ToggleButton_Checked: Int = 273
    const val ToggleButton_Unchecked: Int = 274
    const val ToggleButton_Indeterminate: Int = 275
    const val WebView_WebResourceRequested: Int = 283
    const val ScrollViewer_AnchorRequested: Int = 291
    const val DatePicker_SelectedDateChanged: Int = 322
    const val TimePicker_SelectedTimeChanged: Int = 323
}

object XamlPropertyIndex {
    const val AutomationProperties_AcceleratorKey: Int = 5
    const val AutomationProperties_AccessibilityView: Int = 6
    const val AutomationProperties_AccessKey: Int = 7
    const val AutomationProperties_AutomationId: Int = 8
    const val AutomationProperties_ControlledPeers: Int = 9
    const val AutomationProperties_HelpText: Int = 10
    const val AutomationProperties_IsRequiredForForm: Int = 11
    const val AutomationProperties_ItemStatus: Int = 12
    const val AutomationProperties_ItemType: Int = 13
    const val AutomationProperties_LabeledBy: Int = 14
    const val AutomationProperties_LiveSetting: Int = 15
    const val AutomationProperties_Name: Int = 16
    const val ToolTipService_Placement: Int = 24
    const val ToolTipService_PlacementTarget: Int = 25
    const val ToolTipService_ToolTip: Int = 26
    const val Typography_AnnotationAlternates: Int = 28
    const val Typography_Capitals: Int = 29
    const val Typography_CapitalSpacing: Int = 30
    const val Typography_CaseSensitiveForms: Int = 31
    const val Typography_ContextualAlternates: Int = 32
    const val Typography_ContextualLigatures: Int = 33
    const val Typography_ContextualSwashes: Int = 34
    const val Typography_DiscretionaryLigatures: Int = 35
    const val Typography_EastAsianExpertForms: Int = 36
    const val Typography_EastAsianLanguage: Int = 37
    const val Typography_EastAsianWidths: Int = 38
    const val Typography_Fraction: Int = 39
    const val Typography_HistoricalForms: Int = 40
    const val Typography_HistoricalLigatures: Int = 41
    const val Typography_Kerning: Int = 42
    const val Typography_MathematicalGreek: Int = 43
    const val Typography_NumeralAlignment: Int = 44
    const val Typography_NumeralStyle: Int = 45
    const val Typography_SlashedZero: Int = 46
    const val Typography_StandardLigatures: Int = 47
    const val Typography_StandardSwashes: Int = 48
    const val Typography_StylisticAlternates: Int = 49
    const val Typography_StylisticSet1: Int = 50
    const val Typography_StylisticSet10: Int = 51
    const val Typography_StylisticSet11: Int = 52
    const val Typography_StylisticSet12: Int = 53
    const val Typography_StylisticSet13: Int = 54
    const val Typography_StylisticSet14: Int = 55
    const val Typography_StylisticSet15: Int = 56
    const val Typography_StylisticSet16: Int = 57
    const val Typography_StylisticSet17: Int = 58
    const val Typography_StylisticSet18: Int = 59
    const val Typography_StylisticSet19: Int = 60
    const val Typography_StylisticSet2: Int = 61
    const val Typography_StylisticSet20: Int = 62
    const val Typography_StylisticSet3: Int = 63
    const val Typography_StylisticSet4: Int = 64
    const val Typography_StylisticSet5: Int = 65
    const val Typography_StylisticSet6: Int = 66
    const val Typography_StylisticSet7: Int = 67
    const val Typography_StylisticSet8: Int = 68
    const val Typography_StylisticSet9: Int = 69
    const val Typography_Variants: Int = 70
    const val AutomationPeer_EventsSource: Int = 75
    const val AutoSuggestBoxSuggestionChosenEventArgs_SelectedItem: Int = 76
    const val AutoSuggestBoxTextChangedEventArgs_Reason: Int = 77
    const val Brush_Opacity: Int = 78
    const val Brush_RelativeTransform: Int = 79
    const val Brush_Transform: Int = 80
    const val CollectionViewSource_IsSourceGrouped: Int = 81
    const val CollectionViewSource_ItemsPath: Int = 82
    const val CollectionViewSource_Source: Int = 83
    const val CollectionViewSource_View: Int = 84
    const val ColorKeyFrame_KeyTime: Int = 90
    const val ColorKeyFrame_Value: Int = 91
    const val ColumnDefinition_ActualWidth: Int = 92
    const val ColumnDefinition_MaxWidth: Int = 93
    const val ColumnDefinition_MinWidth: Int = 94
    const val ColumnDefinition_Width: Int = 95
    const val ComboBoxTemplateSettings_DropDownClosedHeight: Int = 96
    const val ComboBoxTemplateSettings_DropDownOffset: Int = 97
    const val ComboBoxTemplateSettings_DropDownOpenedHeight: Int = 98
    const val ComboBoxTemplateSettings_SelectedItemDirection: Int = 99
    const val DoubleKeyFrame_KeyTime: Int = 107
    const val DoubleKeyFrame_Value: Int = 108
    const val EasingFunctionBase_EasingMode: Int = 111
    const val FlyoutBase_AttachedFlyout: Int = 114
    const val FlyoutBase_Placement: Int = 115
    const val Geometry_Bounds: Int = 118
    const val Geometry_Transform: Int = 119
    const val GradientStop_Color: Int = 120
    const val GradientStop_Offset: Int = 121
    const val GroupStyle_ContainerStyle: Int = 124
    const val GroupStyle_ContainerStyleSelector: Int = 125
    const val GroupStyle_HeaderContainerStyle: Int = 126
    const val GroupStyle_HeaderTemplate: Int = 127
    const val GroupStyle_HeaderTemplateSelector: Int = 128
    const val GroupStyle_HidesIfEmpty: Int = 129
    const val GroupStyle_Panel: Int = 130
    const val InertiaExpansionBehavior_DesiredDeceleration: Int = 144
    const val InertiaExpansionBehavior_DesiredExpansion: Int = 145
    const val InertiaRotationBehavior_DesiredDeceleration: Int = 146
    const val InertiaRotationBehavior_DesiredRotation: Int = 147
    const val InertiaTranslationBehavior_DesiredDeceleration: Int = 148
    const val InertiaTranslationBehavior_DesiredDisplacement: Int = 149
    const val InputScope_Names: Int = 150
    const val InputScopeName_NameValue: Int = 151
    const val KeySpline_ControlPoint1: Int = 153
    const val KeySpline_ControlPoint2: Int = 154
    const val ManipulationPivot_Center: Int = 159
    const val ManipulationPivot_Radius: Int = 160
    const val ObjectKeyFrame_KeyTime: Int = 183
    const val ObjectKeyFrame_Value: Int = 184
    const val PageStackEntry_SourcePageType: Int = 185
    const val PathFigure_IsClosed: Int = 192
    const val PathFigure_IsFilled: Int = 193
    const val PathFigure_Segments: Int = 194
    const val PathFigure_StartPoint: Int = 195
    const val Pointer_IsInContact: Int = 199
    const val Pointer_IsInRange: Int = 200
    const val Pointer_PointerDeviceType: Int = 201
    const val Pointer_PointerId: Int = 202
    const val PointKeyFrame_KeyTime: Int = 205
    const val PointKeyFrame_Value: Int = 206
    const val PrintDocument_DocumentSource: Int = 209
    const val ProgressBarTemplateSettings_ContainerAnimationEndPosition: Int = 211
    const val ProgressBarTemplateSettings_ContainerAnimationStartPosition: Int = 212
    const val ProgressBarTemplateSettings_EllipseAnimationEndPosition: Int = 213
    const val ProgressBarTemplateSettings_EllipseAnimationWellPosition: Int = 214
    const val ProgressBarTemplateSettings_EllipseDiameter: Int = 215
    const val ProgressBarTemplateSettings_EllipseOffset: Int = 216
    const val ProgressBarTemplateSettings_IndicatorLengthDelta: Int = 217
    const val ProgressRingTemplateSettings_EllipseDiameter: Int = 218
    const val ProgressRingTemplateSettings_EllipseOffset: Int = 219
    const val ProgressRingTemplateSettings_MaxSideLength: Int = 220
    const val PropertyPath_Path: Int = 221
    const val RowDefinition_ActualHeight: Int = 226
    const val RowDefinition_Height: Int = 227
    const val RowDefinition_MaxHeight: Int = 228
    const val RowDefinition_MinHeight: Int = 229
    const val SetterBase_IsSealed: Int = 233
    const val SettingsFlyoutTemplateSettings_BorderBrush: Int = 234
    const val SettingsFlyoutTemplateSettings_BorderThickness: Int = 235
    const val SettingsFlyoutTemplateSettings_ContentTransitions: Int = 236
    const val SettingsFlyoutTemplateSettings_HeaderBackground: Int = 237
    const val SettingsFlyoutTemplateSettings_HeaderForeground: Int = 238
    const val SettingsFlyoutTemplateSettings_IconSource: Int = 239
    const val Style_BasedOn: Int = 244
    const val Style_IsSealed: Int = 245
    const val Style_Setters: Int = 246
    const val Style_TargetType: Int = 247
    const val TextElement_CharacterSpacing: Int = 249
    const val TextElement_FontFamily: Int = 250
    const val TextElement_FontSize: Int = 251
    const val TextElement_FontStretch: Int = 252
    const val TextElement_FontStyle: Int = 253
    const val TextElement_FontWeight: Int = 254
    const val TextElement_Foreground: Int = 255
    const val TextElement_IsTextScaleFactorEnabled: Int = 256
    const val TextElement_Language: Int = 257
    const val Timeline_AutoReverse: Int = 263
    const val Timeline_BeginTime: Int = 264
    const val Timeline_Duration: Int = 265
    const val Timeline_FillBehavior: Int = 266
    const val Timeline_RepeatBehavior: Int = 267
    const val Timeline_SpeedRatio: Int = 268
    const val TimelineMarker_Text: Int = 269
    const val TimelineMarker_Time: Int = 270
    const val TimelineMarker_Type: Int = 271
    const val ToggleSwitchTemplateSettings_CurtainCurrentToOffOffset: Int = 273
    const val ToggleSwitchTemplateSettings_CurtainCurrentToOnOffset: Int = 274
    const val ToggleSwitchTemplateSettings_CurtainOffToOnOffset: Int = 275
    const val ToggleSwitchTemplateSettings_CurtainOnToOffOffset: Int = 276
    const val ToggleSwitchTemplateSettings_KnobCurrentToOffOffset: Int = 277
    const val ToggleSwitchTemplateSettings_KnobCurrentToOnOffset: Int = 278
    const val ToggleSwitchTemplateSettings_KnobOffToOnOffset: Int = 279
    const val ToggleSwitchTemplateSettings_KnobOnToOffOffset: Int = 280
    const val ToolTipTemplateSettings_FromHorizontalOffset: Int = 281
    const val ToolTipTemplateSettings_FromVerticalOffset: Int = 282
    const val UIElement_AllowDrop: Int = 292
    const val UIElement_CacheMode: Int = 293
    const val UIElement_Clip: Int = 295
    const val UIElement_CompositeMode: Int = 296
    const val UIElement_IsDoubleTapEnabled: Int = 297
    const val UIElement_IsHitTestVisible: Int = 298
    const val UIElement_IsHoldingEnabled: Int = 299
    const val UIElement_IsRightTapEnabled: Int = 300
    const val UIElement_IsTapEnabled: Int = 301
    const val UIElement_ManipulationMode: Int = 302
    const val UIElement_Opacity: Int = 303
    const val UIElement_PointerCaptures: Int = 304
    const val UIElement_Projection: Int = 305
    const val UIElement_RenderSize: Int = 306
    const val UIElement_RenderTransform: Int = 307
    const val UIElement_RenderTransformOrigin: Int = 308
    const val UIElement_Transitions: Int = 309
    const val UIElement_UseLayoutRounding: Int = 311
    const val UIElement_Visibility: Int = 312
    const val VisualState_Storyboard: Int = 322
    const val VisualStateGroup_States: Int = 323
    const val VisualStateGroup_Transitions: Int = 324
    const val VisualStateManager_CustomVisualStateManager: Int = 325
    const val VisualStateManager_VisualStateGroups: Int = 326
    const val VisualTransition_From: Int = 327
    const val VisualTransition_GeneratedDuration: Int = 328
    const val VisualTransition_GeneratedEasingFunction: Int = 329
    const val VisualTransition_Storyboard: Int = 330
    const val VisualTransition_To: Int = 331
    const val ArcSegment_IsLargeArc: Int = 332
    const val ArcSegment_Point: Int = 333
    const val ArcSegment_RotationAngle: Int = 334
    const val ArcSegment_Size: Int = 335
    const val ArcSegment_SweepDirection: Int = 336
    const val BackEase_Amplitude: Int = 337
    const val BeginStoryboard_Storyboard: Int = 338
    const val BezierSegment_Point1: Int = 339
    const val BezierSegment_Point2: Int = 340
    const val BezierSegment_Point3: Int = 341
    const val BitmapSource_PixelHeight: Int = 342
    const val BitmapSource_PixelWidth: Int = 343
    const val Block_LineHeight: Int = 344
    const val Block_LineStackingStrategy: Int = 345
    const val Block_Margin: Int = 346
    const val Block_TextAlignment: Int = 347
    const val BounceEase_Bounces: Int = 348
    const val BounceEase_Bounciness: Int = 349
    const val ColorAnimation_By: Int = 350
    const val ColorAnimation_EasingFunction: Int = 351
    const val ColorAnimation_EnableDependentAnimation: Int = 352
    const val ColorAnimation_From: Int = 353
    const val ColorAnimation_To: Int = 354
    const val ColorAnimationUsingKeyFrames_EnableDependentAnimation: Int = 355
    const val ColorAnimationUsingKeyFrames_KeyFrames: Int = 356
    const val ContentThemeTransition_HorizontalOffset: Int = 357
    const val ContentThemeTransition_VerticalOffset: Int = 358
    const val ControlTemplate_TargetType: Int = 359
    const val DispatcherTimer_Interval: Int = 362
    const val DoubleAnimation_By: Int = 363
    const val DoubleAnimation_EasingFunction: Int = 364
    const val DoubleAnimation_EnableDependentAnimation: Int = 365
    const val DoubleAnimation_From: Int = 366
    const val DoubleAnimation_To: Int = 367
    const val DoubleAnimationUsingKeyFrames_EnableDependentAnimation: Int = 368
    const val DoubleAnimationUsingKeyFrames_KeyFrames: Int = 369
    const val EasingColorKeyFrame_EasingFunction: Int = 372
    const val EasingDoubleKeyFrame_EasingFunction: Int = 373
    const val EasingPointKeyFrame_EasingFunction: Int = 374
    const val EdgeUIThemeTransition_Edge: Int = 375
    const val ElasticEase_Oscillations: Int = 376
    const val ElasticEase_Springiness: Int = 377
    const val EllipseGeometry_Center: Int = 378
    const val EllipseGeometry_RadiusX: Int = 379
    const val EllipseGeometry_RadiusY: Int = 380
    const val EntranceThemeTransition_FromHorizontalOffset: Int = 381
    const val EntranceThemeTransition_FromVerticalOffset: Int = 382
    const val EntranceThemeTransition_IsStaggeringEnabled: Int = 383
    const val EventTrigger_Actions: Int = 384
    const val EventTrigger_RoutedEvent: Int = 385
    const val ExponentialEase_Exponent: Int = 386
    const val Flyout_Content: Int = 387
    const val Flyout_FlyoutPresenterStyle: Int = 388
    const val FrameworkElement_ActualHeight: Int = 389
    const val FrameworkElement_ActualWidth: Int = 390
    const val FrameworkElement_DataContext: Int = 391
    const val FrameworkElement_FlowDirection: Int = 392
    const val FrameworkElement_Height: Int = 393
    const val FrameworkElement_HorizontalAlignment: Int = 394
    const val FrameworkElement_Language: Int = 396
    const val FrameworkElement_Margin: Int = 397
    const val FrameworkElement_MaxHeight: Int = 398
    const val FrameworkElement_MaxWidth: Int = 399
    const val FrameworkElement_MinHeight: Int = 400
    const val FrameworkElement_MinWidth: Int = 401
    const val FrameworkElement_Parent: Int = 402
    const val FrameworkElement_RequestedTheme: Int = 403
    const val FrameworkElement_Resources: Int = 404
    const val FrameworkElement_Style: Int = 405
    const val FrameworkElement_Tag: Int = 406
    const val FrameworkElement_Triggers: Int = 407
    const val FrameworkElement_VerticalAlignment: Int = 408
    const val FrameworkElement_Width: Int = 409
    const val FrameworkElementAutomationPeer_Owner: Int = 410
    const val GeometryGroup_Children: Int = 411
    const val GeometryGroup_FillRule: Int = 412
    const val GradientBrush_ColorInterpolationMode: Int = 413
    const val GradientBrush_GradientStops: Int = 414
    const val GradientBrush_MappingMode: Int = 415
    const val GradientBrush_SpreadMethod: Int = 416
    const val GridViewItemTemplateSettings_DragItemsCount: Int = 417
    const val ItemAutomationPeer_Item: Int = 419
    const val ItemAutomationPeer_ItemsControlAutomationPeer: Int = 420
    const val LineGeometry_EndPoint: Int = 422
    const val LineGeometry_StartPoint: Int = 423
    const val LineSegment_Point: Int = 424
    const val ListViewItemTemplateSettings_DragItemsCount: Int = 425
    const val Matrix3DProjection_ProjectionMatrix: Int = 426
    const val MenuFlyout_Items: Int = 427
    const val MenuFlyout_MenuFlyoutPresenterStyle: Int = 428
    const val ObjectAnimationUsingKeyFrames_EnableDependentAnimation: Int = 429
    const val ObjectAnimationUsingKeyFrames_KeyFrames: Int = 430
    const val PaneThemeTransition_Edge: Int = 431
    const val PathGeometry_Figures: Int = 432
    const val PathGeometry_FillRule: Int = 433
    const val PlaneProjection_CenterOfRotationX: Int = 434
    const val PlaneProjection_CenterOfRotationY: Int = 435
    const val PlaneProjection_CenterOfRotationZ: Int = 436
    const val PlaneProjection_GlobalOffsetX: Int = 437
    const val PlaneProjection_GlobalOffsetY: Int = 438
    const val PlaneProjection_GlobalOffsetZ: Int = 439
    const val PlaneProjection_LocalOffsetX: Int = 440
    const val PlaneProjection_LocalOffsetY: Int = 441
    const val PlaneProjection_LocalOffsetZ: Int = 442
    const val PlaneProjection_ProjectionMatrix: Int = 443
    const val PlaneProjection_RotationX: Int = 444
    const val PlaneProjection_RotationY: Int = 445
    const val PlaneProjection_RotationZ: Int = 446
    const val PointAnimation_By: Int = 447
    const val PointAnimation_EasingFunction: Int = 448
    const val PointAnimation_EnableDependentAnimation: Int = 449
    const val PointAnimation_From: Int = 450
    const val PointAnimation_To: Int = 451
    const val PointAnimationUsingKeyFrames_EnableDependentAnimation: Int = 452
    const val PointAnimationUsingKeyFrames_KeyFrames: Int = 453
    const val PolyBezierSegment_Points: Int = 456
    const val PolyLineSegment_Points: Int = 457
    const val PolyQuadraticBezierSegment_Points: Int = 458
    const val PopupThemeTransition_FromHorizontalOffset: Int = 459
    const val PopupThemeTransition_FromVerticalOffset: Int = 460
    const val PowerEase_Power: Int = 461
    const val QuadraticBezierSegment_Point1: Int = 466
    const val QuadraticBezierSegment_Point2: Int = 467
    const val RectangleGeometry_Rect: Int = 470
    const val RelativeSource_Mode: Int = 471
    const val RenderTargetBitmap_PixelHeight: Int = 472
    const val RenderTargetBitmap_PixelWidth: Int = 473
    const val Setter_Property: Int = 474
    const val Setter_Value: Int = 475
    const val SolidColorBrush_Color: Int = 476
    const val SplineColorKeyFrame_KeySpline: Int = 477
    const val SplineDoubleKeyFrame_KeySpline: Int = 478
    const val SplinePointKeyFrame_KeySpline: Int = 479
    const val TileBrush_AlignmentX: Int = 483
    const val TileBrush_AlignmentY: Int = 484
    const val TileBrush_Stretch: Int = 485
    const val Binding_Converter: Int = 487
    const val Binding_ConverterLanguage: Int = 488
    const val Binding_ConverterParameter: Int = 489
    const val Binding_ElementName: Int = 490
    const val Binding_FallbackValue: Int = 491
    const val Binding_Mode: Int = 492
    const val Binding_Path: Int = 493
    const val Binding_RelativeSource: Int = 494
    const val Binding_Source: Int = 495
    const val Binding_TargetNullValue: Int = 496
    const val Binding_UpdateSourceTrigger: Int = 497
    const val BitmapImage_CreateOptions: Int = 498
    const val BitmapImage_DecodePixelHeight: Int = 499
    const val BitmapImage_DecodePixelType: Int = 500
    const val BitmapImage_DecodePixelWidth: Int = 501
    const val BitmapImage_UriSource: Int = 502
    const val Border_Background: Int = 503
    const val Border_BorderBrush: Int = 504
    const val Border_BorderThickness: Int = 505
    const val Border_Child: Int = 506
    const val Border_ChildTransitions: Int = 507
    const val Border_CornerRadius: Int = 508
    const val Border_Padding: Int = 509
    const val CaptureElement_Source: Int = 510
    const val CaptureElement_Stretch: Int = 511
    const val CompositeTransform_CenterX: Int = 514
    const val CompositeTransform_CenterY: Int = 515
    const val CompositeTransform_Rotation: Int = 516
    const val CompositeTransform_ScaleX: Int = 517
    const val CompositeTransform_ScaleY: Int = 518
    const val CompositeTransform_SkewX: Int = 519
    const val CompositeTransform_SkewY: Int = 520
    const val CompositeTransform_TranslateX: Int = 521
    const val CompositeTransform_TranslateY: Int = 522
    const val ContentPresenter_CharacterSpacing: Int = 523
    const val ContentPresenter_Content: Int = 524
    const val ContentPresenter_ContentTemplate: Int = 525
    const val ContentPresenter_ContentTemplateSelector: Int = 526
    const val ContentPresenter_ContentTransitions: Int = 527
    const val ContentPresenter_FontFamily: Int = 528
    const val ContentPresenter_FontSize: Int = 529
    const val ContentPresenter_FontStretch: Int = 530
    const val ContentPresenter_FontStyle: Int = 531
    const val ContentPresenter_FontWeight: Int = 532
    const val ContentPresenter_Foreground: Int = 533
    const val ContentPresenter_IsTextScaleFactorEnabled: Int = 534
    const val ContentPresenter_LineStackingStrategy: Int = 535
    const val ContentPresenter_MaxLines: Int = 536
    const val ContentPresenter_OpticalMarginAlignment: Int = 537
    const val ContentPresenter_TextLineBounds: Int = 539
    const val ContentPresenter_TextWrapping: Int = 540
    const val Control_Background: Int = 541
    const val Control_BorderBrush: Int = 542
    const val Control_BorderThickness: Int = 543
    const val Control_CharacterSpacing: Int = 544
    const val Control_FocusState: Int = 546
    const val Control_FontFamily: Int = 547
    const val Control_FontSize: Int = 548
    const val Control_FontStretch: Int = 549
    const val Control_FontStyle: Int = 550
    const val Control_FontWeight: Int = 551
    const val Control_Foreground: Int = 552
    const val Control_HorizontalContentAlignment: Int = 553
    const val Control_IsEnabled: Int = 554
    const val Control_IsTabStop: Int = 555
    const val Control_IsTextScaleFactorEnabled: Int = 556
    const val Control_Padding: Int = 557
    const val Control_TabIndex: Int = 558
    const val Control_TabNavigation: Int = 559
    const val Control_Template: Int = 560
    const val Control_VerticalContentAlignment: Int = 561
    const val DragItemThemeAnimation_TargetName: Int = 565
    const val DragOverThemeAnimation_Direction: Int = 566
    const val DragOverThemeAnimation_TargetName: Int = 567
    const val DragOverThemeAnimation_ToOffset: Int = 568
    const val DropTargetItemThemeAnimation_TargetName: Int = 569
    const val FadeInThemeAnimation_TargetName: Int = 570
    const val FadeOutThemeAnimation_TargetName: Int = 571
    const val Glyphs_Fill: Int = 574
    const val Glyphs_FontRenderingEmSize: Int = 575
    const val Glyphs_FontUri: Int = 576
    const val Glyphs_Indices: Int = 577
    const val Glyphs_OriginX: Int = 578
    const val Glyphs_OriginY: Int = 579
    const val Glyphs_StyleSimulations: Int = 580
    const val Glyphs_UnicodeString: Int = 581
    const val IconElement_Foreground: Int = 584
    const val Image_NineGrid: Int = 586
    const val Image_PlayToSource: Int = 587
    const val Image_Source: Int = 588
    const val Image_Stretch: Int = 589
    const val ImageBrush_ImageSource: Int = 591
    const val InlineUIContainer_Child: Int = 592
    const val ItemsPresenter_Footer: Int = 594
    const val ItemsPresenter_FooterTemplate: Int = 595
    const val ItemsPresenter_FooterTransitions: Int = 596
    const val ItemsPresenter_Header: Int = 597
    const val ItemsPresenter_HeaderTemplate: Int = 598
    const val ItemsPresenter_HeaderTransitions: Int = 599
    const val ItemsPresenter_Padding: Int = 601
    const val LinearGradientBrush_EndPoint: Int = 602
    const val LinearGradientBrush_StartPoint: Int = 603
    const val MatrixTransform_Matrix: Int = 604
    const val MediaElement_ActualStereo3DVideoPackingMode: Int = 605
    const val MediaElement_AreTransportControlsEnabled: Int = 606
    const val MediaElement_AspectRatioHeight: Int = 607
    const val MediaElement_AspectRatioWidth: Int = 608
    const val MediaElement_AudioCategory: Int = 609
    const val MediaElement_AudioDeviceType: Int = 610
    const val MediaElement_AudioStreamCount: Int = 611
    const val MediaElement_AudioStreamIndex: Int = 612
    const val MediaElement_AutoPlay: Int = 613
    const val MediaElement_Balance: Int = 614
    const val MediaElement_BufferingProgress: Int = 615
    const val MediaElement_CanPause: Int = 616
    const val MediaElement_CanSeek: Int = 617
    const val MediaElement_CurrentState: Int = 618
    const val MediaElement_DefaultPlaybackRate: Int = 619
    const val MediaElement_DownloadProgress: Int = 620
    const val MediaElement_DownloadProgressOffset: Int = 621
    const val MediaElement_IsAudioOnly: Int = 623
    const val MediaElement_IsFullWindow: Int = 624
    const val MediaElement_IsLooping: Int = 625
    const val MediaElement_IsMuted: Int = 626
    const val MediaElement_IsStereo3DVideo: Int = 627
    const val MediaElement_Markers: Int = 628
    const val MediaElement_NaturalDuration: Int = 629
    const val MediaElement_NaturalVideoHeight: Int = 630
    const val MediaElement_NaturalVideoWidth: Int = 631
    const val MediaElement_PlaybackRate: Int = 632
    const val MediaElement_PlayToPreferredSourceUri: Int = 633
    const val MediaElement_PlayToSource: Int = 634
    const val MediaElement_Position: Int = 635
    const val MediaElement_PosterSource: Int = 636
    const val MediaElement_ProtectionManager: Int = 637
    const val MediaElement_RealTimePlayback: Int = 638
    const val MediaElement_Source: Int = 639
    const val MediaElement_Stereo3DVideoPackingMode: Int = 640
    const val MediaElement_Stereo3DVideoRenderMode: Int = 641
    const val MediaElement_Stretch: Int = 642
    const val MediaElement_TransportControls: Int = 643
    const val MediaElement_Volume: Int = 644
    const val Panel_Background: Int = 647
    const val Panel_Children: Int = 648
    const val Panel_ChildrenTransitions: Int = 649
    const val Panel_IsItemsHost: Int = 651
    const val Paragraph_Inlines: Int = 652
    const val Paragraph_TextIndent: Int = 653
    const val PointerDownThemeAnimation_TargetName: Int = 660
    const val PointerUpThemeAnimation_TargetName: Int = 662
    const val PopInThemeAnimation_FromHorizontalOffset: Int = 664
    const val PopInThemeAnimation_FromVerticalOffset: Int = 665
    const val PopInThemeAnimation_TargetName: Int = 666
    const val PopOutThemeAnimation_TargetName: Int = 667
    const val Popup_Child: Int = 668
    const val Popup_ChildTransitions: Int = 669
    const val Popup_HorizontalOffset: Int = 670
    const val Popup_IsLightDismissEnabled: Int = 673
    const val Popup_IsOpen: Int = 674
    const val Popup_VerticalOffset: Int = 676
    const val RepositionThemeAnimation_FromHorizontalOffset: Int = 683
    const val RepositionThemeAnimation_FromVerticalOffset: Int = 684
    const val RepositionThemeAnimation_TargetName: Int = 685
    const val ResourceDictionary_MergedDictionaries: Int = 687
    const val ResourceDictionary_Source: Int = 688
    const val ResourceDictionary_ThemeDictionaries: Int = 689
    const val RichTextBlock_Blocks: Int = 691
    const val RichTextBlock_CharacterSpacing: Int = 692
    const val RichTextBlock_FontFamily: Int = 693
    const val RichTextBlock_FontSize: Int = 694
    const val RichTextBlock_FontStretch: Int = 695
    const val RichTextBlock_FontStyle: Int = 696
    const val RichTextBlock_FontWeight: Int = 697
    const val RichTextBlock_Foreground: Int = 698
    const val RichTextBlock_HasOverflowContent: Int = 699
    const val RichTextBlock_IsColorFontEnabled: Int = 700
    const val RichTextBlock_IsTextScaleFactorEnabled: Int = 701
    const val RichTextBlock_IsTextSelectionEnabled: Int = 702
    const val RichTextBlock_LineHeight: Int = 703
    const val RichTextBlock_LineStackingStrategy: Int = 704
    const val RichTextBlock_MaxLines: Int = 705
    const val RichTextBlock_OpticalMarginAlignment: Int = 706
    const val RichTextBlock_OverflowContentTarget: Int = 707
    const val RichTextBlock_Padding: Int = 708
    const val RichTextBlock_SelectedText: Int = 709
    const val RichTextBlock_SelectionHighlightColor: Int = 710
    const val RichTextBlock_TextAlignment: Int = 711
    const val RichTextBlock_TextIndent: Int = 712
    const val RichTextBlock_TextLineBounds: Int = 713
    const val RichTextBlock_TextReadingOrder: Int = 714
    const val RichTextBlock_TextTrimming: Int = 715
    const val RichTextBlock_TextWrapping: Int = 716
    const val RichTextBlockOverflow_HasOverflowContent: Int = 717
    const val RichTextBlockOverflow_MaxLines: Int = 718
    const val RichTextBlockOverflow_OverflowContentTarget: Int = 719
    const val RichTextBlockOverflow_Padding: Int = 720
    const val RotateTransform_Angle: Int = 721
    const val RotateTransform_CenterX: Int = 722
    const val RotateTransform_CenterY: Int = 723
    const val Run_FlowDirection: Int = 725
    const val Run_Text: Int = 726
    const val ScaleTransform_CenterX: Int = 727
    const val ScaleTransform_CenterY: Int = 728
    const val ScaleTransform_ScaleX: Int = 729
    const val ScaleTransform_ScaleY: Int = 730
    const val SetterBaseCollection_IsSealed: Int = 732
    const val Shape_Fill: Int = 733
    const val Shape_GeometryTransform: Int = 734
    const val Shape_Stretch: Int = 735
    const val Shape_Stroke: Int = 736
    const val Shape_StrokeDashArray: Int = 737
    const val Shape_StrokeDashCap: Int = 738
    const val Shape_StrokeDashOffset: Int = 739
    const val Shape_StrokeEndLineCap: Int = 740
    const val Shape_StrokeLineJoin: Int = 741
    const val Shape_StrokeMiterLimit: Int = 742
    const val Shape_StrokeStartLineCap: Int = 743
    const val Shape_StrokeThickness: Int = 744
    const val SkewTransform_AngleX: Int = 745
    const val SkewTransform_AngleY: Int = 746
    const val SkewTransform_CenterX: Int = 747
    const val SkewTransform_CenterY: Int = 748
    const val Span_Inlines: Int = 749
    const val SplitCloseThemeAnimation_ClosedLength: Int = 750
    const val SplitCloseThemeAnimation_ClosedTarget: Int = 751
    const val SplitCloseThemeAnimation_ClosedTargetName: Int = 752
    const val SplitCloseThemeAnimation_ContentTarget: Int = 753
    const val SplitCloseThemeAnimation_ContentTargetName: Int = 754
    const val SplitCloseThemeAnimation_ContentTranslationDirection: Int = 755
    const val SplitCloseThemeAnimation_ContentTranslationOffset: Int = 756
    const val SplitCloseThemeAnimation_OffsetFromCenter: Int = 757
    const val SplitCloseThemeAnimation_OpenedLength: Int = 758
    const val SplitCloseThemeAnimation_OpenedTarget: Int = 759
    const val SplitCloseThemeAnimation_OpenedTargetName: Int = 760
    const val SplitOpenThemeAnimation_ClosedLength: Int = 761
    const val SplitOpenThemeAnimation_ClosedTarget: Int = 762
    const val SplitOpenThemeAnimation_ClosedTargetName: Int = 763
    const val SplitOpenThemeAnimation_ContentTarget: Int = 764
    const val SplitOpenThemeAnimation_ContentTargetName: Int = 765
    const val SplitOpenThemeAnimation_ContentTranslationDirection: Int = 766
    const val SplitOpenThemeAnimation_ContentTranslationOffset: Int = 767
    const val SplitOpenThemeAnimation_OffsetFromCenter: Int = 768
    const val SplitOpenThemeAnimation_OpenedLength: Int = 769
    const val SplitOpenThemeAnimation_OpenedTarget: Int = 770
    const val SplitOpenThemeAnimation_OpenedTargetName: Int = 771
    const val Storyboard_Children: Int = 772
    const val Storyboard_TargetName: Int = 774
    const val Storyboard_TargetProperty: Int = 775
    const val SwipeBackThemeAnimation_FromHorizontalOffset: Int = 776
    const val SwipeBackThemeAnimation_FromVerticalOffset: Int = 777
    const val SwipeBackThemeAnimation_TargetName: Int = 778
    const val SwipeHintThemeAnimation_TargetName: Int = 779
    const val SwipeHintThemeAnimation_ToHorizontalOffset: Int = 780
    const val SwipeHintThemeAnimation_ToVerticalOffset: Int = 781
    const val TextBlock_CharacterSpacing: Int = 782
    const val TextBlock_FontFamily: Int = 783
    const val TextBlock_FontSize: Int = 784
    const val TextBlock_FontStretch: Int = 785
    const val TextBlock_FontStyle: Int = 786
    const val TextBlock_FontWeight: Int = 787
    const val TextBlock_Foreground: Int = 788
    const val TextBlock_Inlines: Int = 789
    const val TextBlock_IsColorFontEnabled: Int = 790
    const val TextBlock_IsTextScaleFactorEnabled: Int = 791
    const val TextBlock_IsTextSelectionEnabled: Int = 792
    const val TextBlock_LineHeight: Int = 793
    const val TextBlock_LineStackingStrategy: Int = 794
    const val TextBlock_MaxLines: Int = 795
    const val TextBlock_OpticalMarginAlignment: Int = 796
    const val TextBlock_Padding: Int = 797
    const val TextBlock_SelectedText: Int = 798
    const val TextBlock_SelectionHighlightColor: Int = 799
    const val TextBlock_Text: Int = 800
    const val TextBlock_TextAlignment: Int = 801
    const val TextBlock_TextDecorations: Int = 802
    const val TextBlock_TextLineBounds: Int = 803
    const val TextBlock_TextReadingOrder: Int = 804
    const val TextBlock_TextTrimming: Int = 805
    const val TextBlock_TextWrapping: Int = 806
    const val TransformGroup_Children: Int = 811
    const val TransformGroup_Value: Int = 812
    const val TranslateTransform_X: Int = 814
    const val TranslateTransform_Y: Int = 815
    const val Viewbox_Child: Int = 819
    const val Viewbox_Stretch: Int = 820
    const val Viewbox_StretchDirection: Int = 821
    const val WebViewBrush_SourceName: Int = 825
    const val AppBarSeparator_IsCompact: Int = 826
    const val BitmapIcon_UriSource: Int = 827
    const val Canvas_Left: Int = 828
    const val Canvas_Top: Int = 829
    const val Canvas_ZIndex: Int = 830
    const val ContentControl_Content: Int = 832
    const val ContentControl_ContentTemplate: Int = 833
    const val ContentControl_ContentTemplateSelector: Int = 834
    const val ContentControl_ContentTransitions: Int = 835
    const val DatePicker_CalendarIdentifier: Int = 837
    const val DatePicker_Date: Int = 838
    const val DatePicker_DayFormat: Int = 839
    const val DatePicker_DayVisible: Int = 840
    const val DatePicker_Header: Int = 841
    const val DatePicker_HeaderTemplate: Int = 842
    const val DatePicker_MaxYear: Int = 843
    const val DatePicker_MinYear: Int = 844
    const val DatePicker_MonthFormat: Int = 845
    const val DatePicker_MonthVisible: Int = 846
    const val DatePicker_Orientation: Int = 847
    const val DatePicker_YearFormat: Int = 848
    const val DatePicker_YearVisible: Int = 849
    const val FontIcon_FontFamily: Int = 851
    const val FontIcon_FontSize: Int = 852
    const val FontIcon_FontStyle: Int = 853
    const val FontIcon_FontWeight: Int = 854
    const val FontIcon_Glyph: Int = 855
    const val FontIcon_IsTextScaleFactorEnabled: Int = 856
    const val Grid_Column: Int = 857
    const val Grid_ColumnDefinitions: Int = 858
    const val Grid_ColumnSpan: Int = 859
    const val Grid_Row: Int = 860
    const val Grid_RowDefinitions: Int = 861
    const val Grid_RowSpan: Int = 862
    const val Hub_DefaultSectionIndex: Int = 863
    const val Hub_Header: Int = 864
    const val Hub_HeaderTemplate: Int = 865
    const val Hub_IsActiveView: Int = 866
    const val Hub_IsZoomedInView: Int = 867
    const val Hub_Orientation: Int = 868
    const val Hub_SectionHeaders: Int = 869
    const val Hub_Sections: Int = 870
    const val Hub_SectionsInView: Int = 871
    const val Hub_SemanticZoomOwner: Int = 872
    const val HubSection_ContentTemplate: Int = 873
    const val HubSection_Header: Int = 874
    const val HubSection_HeaderTemplate: Int = 875
    const val HubSection_IsHeaderInteractive: Int = 876
    const val Hyperlink_NavigateUri: Int = 877
    const val ItemsControl_DisplayMemberPath: Int = 879
    const val ItemsControl_GroupStyle: Int = 880
    const val ItemsControl_GroupStyleSelector: Int = 881
    const val ItemsControl_IsGrouping: Int = 882
    const val ItemsControl_ItemContainerStyle: Int = 884
    const val ItemsControl_ItemContainerStyleSelector: Int = 885
    const val ItemsControl_ItemContainerTransitions: Int = 886
    const val ItemsControl_Items: Int = 887
    const val ItemsControl_ItemsPanel: Int = 889
    const val ItemsControl_ItemsSource: Int = 890
    const val ItemsControl_ItemTemplate: Int = 891
    const val ItemsControl_ItemTemplateSelector: Int = 892
    const val Line_X1: Int = 893
    const val Line_X2: Int = 894
    const val Line_Y1: Int = 895
    const val Line_Y2: Int = 896
    const val MediaTransportControls_IsFastForwardButtonVisible: Int = 898
    const val MediaTransportControls_IsFastRewindButtonVisible: Int = 900
    const val MediaTransportControls_IsFullWindowButtonVisible: Int = 902
    const val MediaTransportControls_IsPlaybackRateButtonVisible: Int = 904
    const val MediaTransportControls_IsSeekBarVisible: Int = 905
    const val MediaTransportControls_IsStopButtonVisible: Int = 908
    const val MediaTransportControls_IsVolumeButtonVisible: Int = 910
    const val MediaTransportControls_IsZoomButtonVisible: Int = 912
    const val PasswordBox_Header: Int = 913
    const val PasswordBox_HeaderTemplate: Int = 914
    const val PasswordBox_IsPasswordRevealButtonEnabled: Int = 915
    const val PasswordBox_MaxLength: Int = 916
    const val PasswordBox_Password: Int = 917
    const val PasswordBox_PasswordChar: Int = 918
    const val PasswordBox_PlaceholderText: Int = 919
    const val PasswordBox_PreventKeyboardDisplayOnProgrammaticFocus: Int = 920
    const val PasswordBox_SelectionHighlightColor: Int = 921
    const val Path_Data: Int = 922
    const val PathIcon_Data: Int = 923
    const val Polygon_FillRule: Int = 924
    const val Polygon_Points: Int = 925
    const val Polyline_FillRule: Int = 926
    const val Polyline_Points: Int = 927
    const val ProgressRing_IsActive: Int = 928
    const val ProgressRing_TemplateSettings: Int = 929
    const val RangeBase_LargeChange: Int = 930
    const val RangeBase_Maximum: Int = 931
    const val RangeBase_Minimum: Int = 932
    const val RangeBase_SmallChange: Int = 933
    const val RangeBase_Value: Int = 934
    const val Rectangle_RadiusX: Int = 935
    const val Rectangle_RadiusY: Int = 936
    const val RichEditBox_AcceptsReturn: Int = 937
    const val RichEditBox_Header: Int = 938
    const val RichEditBox_HeaderTemplate: Int = 939
    const val RichEditBox_InputScope: Int = 940
    const val RichEditBox_IsColorFontEnabled: Int = 941
    const val RichEditBox_IsReadOnly: Int = 942
    const val RichEditBox_IsSpellCheckEnabled: Int = 943
    const val RichEditBox_IsTextPredictionEnabled: Int = 944
    const val RichEditBox_PlaceholderText: Int = 945
    const val RichEditBox_PreventKeyboardDisplayOnProgrammaticFocus: Int = 946
    const val RichEditBox_SelectionHighlightColor: Int = 947
    const val RichEditBox_TextAlignment: Int = 948
    const val RichEditBox_TextWrapping: Int = 949
    const val SearchBox_ChooseSuggestionOnEnter: Int = 950
    const val SearchBox_FocusOnKeyboardInput: Int = 951
    const val SearchBox_PlaceholderText: Int = 952
    const val SearchBox_QueryText: Int = 953
    const val SearchBox_SearchHistoryContext: Int = 954
    const val SearchBox_SearchHistoryEnabled: Int = 955
    const val SemanticZoom_CanChangeViews: Int = 956
    const val SemanticZoom_IsZoomedInViewActive: Int = 957
    const val SemanticZoom_IsZoomOutButtonEnabled: Int = 958
    const val SemanticZoom_ZoomedInView: Int = 959
    const val SemanticZoom_ZoomedOutView: Int = 960
    const val StackPanel_AreScrollSnapPointsRegular: Int = 961
    const val StackPanel_Orientation: Int = 962
    const val SymbolIcon_Symbol: Int = 963
    const val TextBox_AcceptsReturn: Int = 964
    const val TextBox_Header: Int = 965
    const val TextBox_HeaderTemplate: Int = 966
    const val TextBox_InputScope: Int = 967
    const val TextBox_IsColorFontEnabled: Int = 968
    const val TextBox_IsReadOnly: Int = 971
    const val TextBox_IsSpellCheckEnabled: Int = 972
    const val TextBox_IsTextPredictionEnabled: Int = 973
    const val TextBox_MaxLength: Int = 974
    const val TextBox_PlaceholderText: Int = 975
    const val TextBox_PreventKeyboardDisplayOnProgrammaticFocus: Int = 976
    const val TextBox_SelectedText: Int = 977
    const val TextBox_SelectionHighlightColor: Int = 978
    const val TextBox_SelectionLength: Int = 979
    const val TextBox_SelectionStart: Int = 980
    const val TextBox_Text: Int = 981
    const val TextBox_TextAlignment: Int = 982
    const val TextBox_TextWrapping: Int = 983
    const val Thumb_IsDragging: Int = 984
    const val TickBar_Fill: Int = 985
    const val TimePicker_ClockIdentifier: Int = 986
    const val TimePicker_Header: Int = 987
    const val TimePicker_HeaderTemplate: Int = 988
    const val TimePicker_MinuteIncrement: Int = 989
    const val TimePicker_Time: Int = 990
    const val ToggleSwitch_Header: Int = 991
    const val ToggleSwitch_HeaderTemplate: Int = 992
    const val ToggleSwitch_IsOn: Int = 993
    const val ToggleSwitch_OffContent: Int = 994
    const val ToggleSwitch_OffContentTemplate: Int = 995
    const val ToggleSwitch_OnContent: Int = 996
    const val ToggleSwitch_OnContentTemplate: Int = 997
    const val ToggleSwitch_TemplateSettings: Int = 998
    const val UserControl_Content: Int = 999
    const val VariableSizedWrapGrid_ColumnSpan: Int = 1000
    const val VariableSizedWrapGrid_HorizontalChildrenAlignment: Int = 1001
    const val VariableSizedWrapGrid_ItemHeight: Int = 1002
    const val VariableSizedWrapGrid_ItemWidth: Int = 1003
    const val VariableSizedWrapGrid_MaximumRowsOrColumns: Int = 1004
    const val VariableSizedWrapGrid_Orientation: Int = 1005
    const val VariableSizedWrapGrid_RowSpan: Int = 1006
    const val VariableSizedWrapGrid_VerticalChildrenAlignment: Int = 1007
    const val WebView_AllowedScriptNotifyUris: Int = 1008
    const val WebView_CanGoBack: Int = 1009
    const val WebView_CanGoForward: Int = 1010
    const val WebView_ContainsFullScreenElement: Int = 1011
    const val WebView_DataTransferPackage: Int = 1012
    const val WebView_DefaultBackgroundColor: Int = 1013
    const val WebView_DocumentTitle: Int = 1014
    const val WebView_Source: Int = 1015
    const val AppBar_ClosedDisplayMode: Int = 1016
    const val AppBar_IsOpen: Int = 1017
    const val AppBar_IsSticky: Int = 1018
    const val AutoSuggestBox_AutoMaximizeSuggestionArea: Int = 1019
    const val AutoSuggestBox_Header: Int = 1020
    const val AutoSuggestBox_IsSuggestionListOpen: Int = 1021
    const val AutoSuggestBox_MaxSuggestionListHeight: Int = 1022
    const val AutoSuggestBox_PlaceholderText: Int = 1023
    const val AutoSuggestBox_Text: Int = 1024
    const val AutoSuggestBox_TextBoxStyle: Int = 1025
    const val AutoSuggestBox_TextMemberPath: Int = 1026
    const val AutoSuggestBox_UpdateTextOnSelect: Int = 1027
    const val ButtonBase_ClickMode: Int = 1029
    const val ButtonBase_Command: Int = 1030
    const val ButtonBase_CommandParameter: Int = 1031
    const val ButtonBase_IsPointerOver: Int = 1032
    const val ButtonBase_IsPressed: Int = 1033
    const val ContentDialog_FullSizeDesired: Int = 1034
    const val ContentDialog_IsPrimaryButtonEnabled: Int = 1035
    const val ContentDialog_IsSecondaryButtonEnabled: Int = 1036
    const val ContentDialog_PrimaryButtonCommand: Int = 1037
    const val ContentDialog_PrimaryButtonCommandParameter: Int = 1038
    const val ContentDialog_PrimaryButtonText: Int = 1039
    const val ContentDialog_SecondaryButtonCommand: Int = 1040
    const val ContentDialog_SecondaryButtonCommandParameter: Int = 1041
    const val ContentDialog_SecondaryButtonText: Int = 1042
    const val ContentDialog_Title: Int = 1043
    const val ContentDialog_TitleTemplate: Int = 1044
    const val Frame_BackStack: Int = 1045
    const val Frame_BackStackDepth: Int = 1046
    const val Frame_CacheSize: Int = 1047
    const val Frame_CanGoBack: Int = 1048
    const val Frame_CanGoForward: Int = 1049
    const val Frame_CurrentSourcePageType: Int = 1050
    const val Frame_ForwardStack: Int = 1051
    const val Frame_SourcePageType: Int = 1052
    const val GridViewItemPresenter_CheckBrush: Int = 1053
    const val GridViewItemPresenter_CheckHintBrush: Int = 1054
    const val GridViewItemPresenter_CheckSelectingBrush: Int = 1055
    const val GridViewItemPresenter_ContentMargin: Int = 1056
    const val GridViewItemPresenter_DisabledOpacity: Int = 1057
    const val GridViewItemPresenter_DragBackground: Int = 1058
    const val GridViewItemPresenter_DragForeground: Int = 1059
    const val GridViewItemPresenter_DragOpacity: Int = 1060
    const val GridViewItemPresenter_FocusBorderBrush: Int = 1061
    const val GridViewItemPresenter_GridViewItemPresenterHorizontalContentAlignment: Int = 1062
    const val GridViewItemPresenter_GridViewItemPresenterPadding: Int = 1063
    const val GridViewItemPresenter_PlaceholderBackground: Int = 1064
    const val GridViewItemPresenter_PointerOverBackground: Int = 1065
    const val GridViewItemPresenter_PointerOverBackgroundMargin: Int = 1066
    const val GridViewItemPresenter_ReorderHintOffset: Int = 1067
    const val GridViewItemPresenter_SelectedBackground: Int = 1068
    const val GridViewItemPresenter_SelectedBorderThickness: Int = 1069
    const val GridViewItemPresenter_SelectedForeground: Int = 1070
    const val GridViewItemPresenter_SelectedPointerOverBackground: Int = 1071
    const val GridViewItemPresenter_SelectedPointerOverBorderBrush: Int = 1072
    const val GridViewItemPresenter_SelectionCheckMarkVisualEnabled: Int = 1073
    const val GridViewItemPresenter_GridViewItemPresenterVerticalContentAlignment: Int = 1074
    const val ItemsStackPanel_CacheLength: Int = 1076
    const val ItemsStackPanel_GroupHeaderPlacement: Int = 1077
    const val ItemsStackPanel_GroupPadding: Int = 1078
    const val ItemsStackPanel_ItemsUpdatingScrollMode: Int = 1079
    const val ItemsStackPanel_Orientation: Int = 1080
    const val ItemsWrapGrid_CacheLength: Int = 1081
    const val ItemsWrapGrid_GroupHeaderPlacement: Int = 1082
    const val ItemsWrapGrid_GroupPadding: Int = 1083
    const val ItemsWrapGrid_ItemHeight: Int = 1084
    const val ItemsWrapGrid_ItemWidth: Int = 1085
    const val ItemsWrapGrid_MaximumRowsOrColumns: Int = 1086
    const val ItemsWrapGrid_Orientation: Int = 1087
    const val ListViewItemPresenter_CheckBrush: Int = 1088
    const val ListViewItemPresenter_CheckHintBrush: Int = 1089
    const val ListViewItemPresenter_CheckSelectingBrush: Int = 1090
    const val ListViewItemPresenter_ContentMargin: Int = 1091
    const val ListViewItemPresenter_DisabledOpacity: Int = 1092
    const val ListViewItemPresenter_DragBackground: Int = 1093
    const val ListViewItemPresenter_DragForeground: Int = 1094
    const val ListViewItemPresenter_DragOpacity: Int = 1095
    const val ListViewItemPresenter_FocusBorderBrush: Int = 1096
    const val ListViewItemPresenter_ListViewItemPresenterHorizontalContentAlignment: Int = 1097
    const val ListViewItemPresenter_ListViewItemPresenterPadding: Int = 1098
    const val ListViewItemPresenter_PlaceholderBackground: Int = 1099
    const val ListViewItemPresenter_PointerOverBackground: Int = 1100
    const val ListViewItemPresenter_PointerOverBackgroundMargin: Int = 1101
    const val ListViewItemPresenter_ReorderHintOffset: Int = 1102
    const val ListViewItemPresenter_SelectedBackground: Int = 1103
    const val ListViewItemPresenter_SelectedBorderThickness: Int = 1104
    const val ListViewItemPresenter_SelectedForeground: Int = 1105
    const val ListViewItemPresenter_SelectedPointerOverBackground: Int = 1106
    const val ListViewItemPresenter_SelectedPointerOverBorderBrush: Int = 1107
    const val ListViewItemPresenter_SelectionCheckMarkVisualEnabled: Int = 1108
    const val ListViewItemPresenter_ListViewItemPresenterVerticalContentAlignment: Int = 1109
    const val MenuFlyoutItem_Command: Int = 1110
    const val MenuFlyoutItem_CommandParameter: Int = 1111
    const val MenuFlyoutItem_Text: Int = 1112
    const val Page_BottomAppBar: Int = 1114
    const val Page_Frame: Int = 1115
    const val Page_NavigationCacheMode: Int = 1116
    const val Page_TopAppBar: Int = 1117
    const val ProgressBar_IsIndeterminate: Int = 1118
    const val ProgressBar_ShowError: Int = 1119
    const val ProgressBar_ShowPaused: Int = 1120
    const val ProgressBar_TemplateSettings: Int = 1121
    const val ScrollBar_IndicatorMode: Int = 1122
    const val ScrollBar_Orientation: Int = 1123
    const val ScrollBar_ViewportSize: Int = 1124
    const val Selector_IsSynchronizedWithCurrentItem: Int = 1126
    const val Selector_SelectedIndex: Int = 1127
    const val Selector_SelectedItem: Int = 1128
    const val Selector_SelectedValue: Int = 1129
    const val Selector_SelectedValuePath: Int = 1130
    const val SelectorItem_IsSelected: Int = 1131
    const val SettingsFlyout_HeaderBackground: Int = 1132
    const val SettingsFlyout_HeaderForeground: Int = 1133
    const val SettingsFlyout_IconSource: Int = 1134
    const val SettingsFlyout_TemplateSettings: Int = 1135
    const val SettingsFlyout_Title: Int = 1136
    const val Slider_Header: Int = 1137
    const val Slider_HeaderTemplate: Int = 1138
    const val Slider_IntermediateValue: Int = 1139
    const val Slider_IsDirectionReversed: Int = 1140
    const val Slider_IsThumbToolTipEnabled: Int = 1141
    const val Slider_Orientation: Int = 1142
    const val Slider_SnapsTo: Int = 1143
    const val Slider_StepFrequency: Int = 1144
    const val Slider_ThumbToolTipValueConverter: Int = 1145
    const val Slider_TickFrequency: Int = 1146
    const val Slider_TickPlacement: Int = 1147
    const val SwapChainPanel_CompositionScaleX: Int = 1148
    const val SwapChainPanel_CompositionScaleY: Int = 1149
    const val ToolTip_HorizontalOffset: Int = 1150
    const val ToolTip_IsOpen: Int = 1151
    const val ToolTip_Placement: Int = 1152
    const val ToolTip_PlacementTarget: Int = 1153
    const val ToolTip_TemplateSettings: Int = 1154
    const val ToolTip_VerticalOffset: Int = 1155
    const val Button_Flyout: Int = 1156
    const val ComboBox_Header: Int = 1157
    const val ComboBox_HeaderTemplate: Int = 1158
    const val ComboBox_IsDropDownOpen: Int = 1159
    const val ComboBox_IsEditable: Int = 1160
    const val ComboBox_IsSelectionBoxHighlighted: Int = 1161
    const val ComboBox_MaxDropDownHeight: Int = 1162
    const val ComboBox_PlaceholderText: Int = 1163
    const val ComboBox_SelectionBoxItem: Int = 1164
    const val ComboBox_SelectionBoxItemTemplate: Int = 1165
    const val ComboBox_TemplateSettings: Int = 1166
    const val CommandBar_PrimaryCommands: Int = 1167
    const val CommandBar_SecondaryCommands: Int = 1168
    const val FlipView_UseTouchAnimationsForAllNavigation: Int = 1169
    const val HyperlinkButton_NavigateUri: Int = 1170
    const val ListBox_SelectedItems: Int = 1171
    const val ListBox_SelectionMode: Int = 1172
    const val ListViewBase_CanDragItems: Int = 1173
    const val ListViewBase_CanReorderItems: Int = 1174
    const val ListViewBase_DataFetchSize: Int = 1175
    const val ListViewBase_Footer: Int = 1176
    const val ListViewBase_FooterTemplate: Int = 1177
    const val ListViewBase_FooterTransitions: Int = 1178
    const val ListViewBase_Header: Int = 1179
    const val ListViewBase_HeaderTemplate: Int = 1180
    const val ListViewBase_HeaderTransitions: Int = 1181
    const val ListViewBase_IncrementalLoadingThreshold: Int = 1182
    const val ListViewBase_IncrementalLoadingTrigger: Int = 1183
    const val ListViewBase_IsActiveView: Int = 1184
    const val ListViewBase_IsItemClickEnabled: Int = 1185
    const val ListViewBase_IsSwipeEnabled: Int = 1186
    const val ListViewBase_IsZoomedInView: Int = 1187
    const val ListViewBase_ReorderMode: Int = 1188
    const val ListViewBase_SelectedItems: Int = 1189
    const val ListViewBase_SelectionMode: Int = 1190
    const val ListViewBase_SemanticZoomOwner: Int = 1191
    const val ListViewBase_ShowsScrollingPlaceholders: Int = 1192
    const val RepeatButton_Delay: Int = 1193
    const val RepeatButton_Interval: Int = 1194
    const val ScrollViewer_BringIntoViewOnFocusChange: Int = 1195
    const val ScrollViewer_ComputedHorizontalScrollBarVisibility: Int = 1196
    const val ScrollViewer_ComputedVerticalScrollBarVisibility: Int = 1197
    const val ScrollViewer_ExtentHeight: Int = 1198
    const val ScrollViewer_ExtentWidth: Int = 1199
    const val ScrollViewer_HorizontalOffset: Int = 1200
    const val ScrollViewer_HorizontalScrollBarVisibility: Int = 1201
    const val ScrollViewer_HorizontalScrollMode: Int = 1202
    const val ScrollViewer_HorizontalSnapPointsAlignment: Int = 1203
    const val ScrollViewer_HorizontalSnapPointsType: Int = 1204
    const val ScrollViewer_IsDeferredScrollingEnabled: Int = 1205
    const val ScrollViewer_IsHorizontalRailEnabled: Int = 1206
    const val ScrollViewer_IsHorizontalScrollChainingEnabled: Int = 1207
    const val ScrollViewer_IsScrollInertiaEnabled: Int = 1208
    const val ScrollViewer_IsVerticalRailEnabled: Int = 1209
    const val ScrollViewer_IsVerticalScrollChainingEnabled: Int = 1210
    const val ScrollViewer_IsZoomChainingEnabled: Int = 1211
    const val ScrollViewer_IsZoomInertiaEnabled: Int = 1212
    const val ScrollViewer_LeftHeader: Int = 1213
    const val ScrollViewer_MaxZoomFactor: Int = 1214
    const val ScrollViewer_MinZoomFactor: Int = 1215
    const val ScrollViewer_ScrollableHeight: Int = 1216
    const val ScrollViewer_ScrollableWidth: Int = 1217
    const val ScrollViewer_TopHeader: Int = 1218
    const val ScrollViewer_TopLeftHeader: Int = 1219
    const val ScrollViewer_VerticalOffset: Int = 1220
    const val ScrollViewer_VerticalScrollBarVisibility: Int = 1221
    const val ScrollViewer_VerticalScrollMode: Int = 1222
    const val ScrollViewer_VerticalSnapPointsAlignment: Int = 1223
    const val ScrollViewer_VerticalSnapPointsType: Int = 1224
    const val ScrollViewer_ViewportHeight: Int = 1225
    const val ScrollViewer_ViewportWidth: Int = 1226
    const val ScrollViewer_ZoomFactor: Int = 1227
    const val ScrollViewer_ZoomMode: Int = 1228
    const val ScrollViewer_ZoomSnapPoints: Int = 1229
    const val ScrollViewer_ZoomSnapPointsType: Int = 1230
    const val ToggleButton_IsChecked: Int = 1231
    const val ToggleButton_IsThreeState: Int = 1232
    const val ToggleMenuFlyoutItem_IsChecked: Int = 1233
    const val VirtualizingStackPanel_AreScrollSnapPointsRegular: Int = 1234
    const val VirtualizingStackPanel_IsVirtualizing: Int = 1236
    const val VirtualizingStackPanel_Orientation: Int = 1237
    const val VirtualizingStackPanel_VirtualizationMode: Int = 1238
    const val WrapGrid_HorizontalChildrenAlignment: Int = 1239
    const val WrapGrid_ItemHeight: Int = 1240
    const val WrapGrid_ItemWidth: Int = 1241
    const val WrapGrid_MaximumRowsOrColumns: Int = 1242
    const val WrapGrid_Orientation: Int = 1243
    const val WrapGrid_VerticalChildrenAlignment: Int = 1244
    const val AppBarButton_Icon: Int = 1245
    const val AppBarButton_IsCompact: Int = 1246
    const val AppBarButton_Label: Int = 1247
    const val AppBarToggleButton_Icon: Int = 1248
    const val AppBarToggleButton_IsCompact: Int = 1249
    const val AppBarToggleButton_Label: Int = 1250
    const val GridViewItem_TemplateSettings: Int = 1251
    const val ListViewItem_TemplateSettings: Int = 1252
    const val RadioButton_GroupName: Int = 1253
    const val Glyphs_ColorFontPaletteIndex: Int = 1267
    const val Glyphs_IsColorFontEnabled: Int = 1268
    const val CalendarViewTemplateSettings_HasMoreContentAfter: Int = 1274
    const val CalendarViewTemplateSettings_HasMoreContentBefore: Int = 1275
    const val CalendarViewTemplateSettings_HasMoreViews: Int = 1276
    const val CalendarViewTemplateSettings_HeaderText: Int = 1277
    const val CalendarViewTemplateSettings_WeekDay1: Int = 1280
    const val CalendarViewTemplateSettings_WeekDay2: Int = 1281
    const val CalendarViewTemplateSettings_WeekDay3: Int = 1282
    const val CalendarViewTemplateSettings_WeekDay4: Int = 1283
    const val CalendarViewTemplateSettings_WeekDay5: Int = 1284
    const val CalendarViewTemplateSettings_WeekDay6: Int = 1285
    const val CalendarViewTemplateSettings_WeekDay7: Int = 1286
    const val CalendarView_CalendarIdentifier: Int = 1291
    const val CalendarView_DayOfWeekFormat: Int = 1299
    const val CalendarView_DisplayMode: Int = 1302
    const val CalendarView_FirstDayOfWeek: Int = 1303
    const val CalendarView_IsOutOfScopeEnabled: Int = 1317
    const val CalendarView_IsTodayHighlighted: Int = 1318
    const val CalendarView_MaxDate: Int = 1320
    const val CalendarView_MinDate: Int = 1321
    const val CalendarView_NumberOfWeeksInView: Int = 1327
    const val CalendarView_SelectedDates: Int = 1333
    const val CalendarView_SelectionMode: Int = 1335
    const val CalendarView_TemplateSettings: Int = 1336
    const val CalendarViewDayItem_Date: Int = 1339
    const val CalendarViewDayItem_IsBlackout: Int = 1340
    const val MediaTransportControls_IsFastForwardEnabled: Int = 1382
    const val MediaTransportControls_IsFastRewindEnabled: Int = 1383
    const val MediaTransportControls_IsFullWindowEnabled: Int = 1384
    const val MediaTransportControls_IsPlaybackRateEnabled: Int = 1385
    const val MediaTransportControls_IsSeekEnabled: Int = 1386
    const val MediaTransportControls_IsStopEnabled: Int = 1387
    const val MediaTransportControls_IsVolumeEnabled: Int = 1388
    const val MediaTransportControls_IsZoomEnabled: Int = 1389
    const val ContentPresenter_LineHeight: Int = 1425
    const val CalendarViewTemplateSettings_MinViewWidth: Int = 1435
    const val ListViewBase_SelectedRanges: Int = 1459
    const val SplitViewTemplateSettings_CompactPaneGridLength: Int = 1462
    const val SplitViewTemplateSettings_NegativeOpenPaneLength: Int = 1463
    const val SplitViewTemplateSettings_NegativeOpenPaneLengthMinusCompactLength: Int = 1464
    const val SplitViewTemplateSettings_OpenPaneGridLength: Int = 1465
    const val SplitViewTemplateSettings_OpenPaneLengthMinusCompactLength: Int = 1466
    const val SplitView_CompactPaneLength: Int = 1467
    const val SplitView_Content: Int = 1468
    const val SplitView_DisplayMode: Int = 1469
    const val SplitView_IsPaneOpen: Int = 1470
    const val SplitView_OpenPaneLength: Int = 1471
    const val SplitView_Pane: Int = 1472
    const val SplitView_PanePlacement: Int = 1473
    const val SplitView_TemplateSettings: Int = 1474
    const val UIElement_Transform3D: Int = 1475
    const val CompositeTransform3D_CenterX: Int = 1476
    const val CompositeTransform3D_CenterY: Int = 1478
    const val CompositeTransform3D_CenterZ: Int = 1480
    const val CompositeTransform3D_RotationX: Int = 1482
    const val CompositeTransform3D_RotationY: Int = 1484
    const val CompositeTransform3D_RotationZ: Int = 1486
    const val CompositeTransform3D_ScaleX: Int = 1488
    const val CompositeTransform3D_ScaleY: Int = 1490
    const val CompositeTransform3D_ScaleZ: Int = 1492
    const val CompositeTransform3D_TranslateX: Int = 1494
    const val CompositeTransform3D_TranslateY: Int = 1496
    const val CompositeTransform3D_TranslateZ: Int = 1498
    const val PerspectiveTransform3D_Depth: Int = 1500
    const val PerspectiveTransform3D_OffsetX: Int = 1501
    const val PerspectiveTransform3D_OffsetY: Int = 1502
    const val RelativePanel_Above: Int = 1508
    const val RelativePanel_AlignBottomWith: Int = 1509
    const val RelativePanel_AlignLeftWith: Int = 1510
    const val RelativePanel_AlignRightWith: Int = 1515
    const val RelativePanel_AlignTopWith: Int = 1516
    const val RelativePanel_Below: Int = 1517
    const val RelativePanel_LeftOf: Int = 1520
    const val RelativePanel_RightOf: Int = 1521
    const val SplitViewTemplateSettings_OpenPaneLength: Int = 1524
    const val PasswordBox_PasswordRevealMode: Int = 1527
    const val SplitView_PaneBackground: Int = 1528
    const val ItemsStackPanel_AreStickyGroupHeadersEnabled: Int = 1529
    const val ItemsWrapGrid_AreStickyGroupHeadersEnabled: Int = 1530
    const val MenuFlyoutSubItem_Items: Int = 1531
    const val MenuFlyoutSubItem_Text: Int = 1532
    const val UIElement_CanDrag: Int = 1534
    const val DataTemplate_ExtensionInstance: Int = 1535
    const val RelativePanel_AlignHorizontalCenterWith: Int = 1552
    const val RelativePanel_AlignVerticalCenterWith: Int = 1553
    const val TargetPropertyPath_Path: Int = 1555
    const val TargetPropertyPath_Target: Int = 1556
    const val VisualState_Setters: Int = 1558
    const val VisualState_StateTriggers: Int = 1559
    const val AdaptiveTrigger_MinWindowHeight: Int = 1560
    const val AdaptiveTrigger_MinWindowWidth: Int = 1561
    const val Setter_Target: Int = 1562
    const val CalendarView_BlackoutForeground: Int = 1565
    const val CalendarView_CalendarItemBackground: Int = 1566
    const val CalendarView_CalendarItemBorderBrush: Int = 1567
    const val CalendarView_CalendarItemBorderThickness: Int = 1568
    const val CalendarView_CalendarItemForeground: Int = 1569
    const val CalendarView_CalendarViewDayItemStyle: Int = 1570
    const val CalendarView_DayItemFontFamily: Int = 1571
    const val CalendarView_DayItemFontSize: Int = 1572
    const val CalendarView_DayItemFontStyle: Int = 1573
    const val CalendarView_DayItemFontWeight: Int = 1574
    const val CalendarView_FirstOfMonthLabelFontFamily: Int = 1575
    const val CalendarView_FirstOfMonthLabelFontSize: Int = 1576
    const val CalendarView_FirstOfMonthLabelFontStyle: Int = 1577
    const val CalendarView_FirstOfMonthLabelFontWeight: Int = 1578
    const val CalendarView_FirstOfYearDecadeLabelFontFamily: Int = 1579
    const val CalendarView_FirstOfYearDecadeLabelFontSize: Int = 1580
    const val CalendarView_FirstOfYearDecadeLabelFontStyle: Int = 1581
    const val CalendarView_FirstOfYearDecadeLabelFontWeight: Int = 1582
    const val CalendarView_FocusBorderBrush: Int = 1583
    const val CalendarView_HorizontalDayItemAlignment: Int = 1584
    const val CalendarView_HorizontalFirstOfMonthLabelAlignment: Int = 1585
    const val CalendarView_HoverBorderBrush: Int = 1586
    const val CalendarView_MonthYearItemFontFamily: Int = 1588
    const val CalendarView_MonthYearItemFontSize: Int = 1589
    const val CalendarView_MonthYearItemFontStyle: Int = 1590
    const val CalendarView_MonthYearItemFontWeight: Int = 1591
    const val CalendarView_OutOfScopeBackground: Int = 1592
    const val CalendarView_OutOfScopeForeground: Int = 1593
    const val CalendarView_PressedBorderBrush: Int = 1594
    const val CalendarView_PressedForeground: Int = 1595
    const val CalendarView_SelectedBorderBrush: Int = 1596
    const val CalendarView_SelectedForeground: Int = 1597
    const val CalendarView_SelectedHoverBorderBrush: Int = 1598
    const val CalendarView_SelectedPressedBorderBrush: Int = 1599
    const val CalendarView_TodayFontWeight: Int = 1600
    const val CalendarView_TodayForeground: Int = 1601
    const val CalendarView_VerticalDayItemAlignment: Int = 1602
    const val CalendarView_VerticalFirstOfMonthLabelAlignment: Int = 1603
    const val MediaTransportControls_IsCompact: Int = 1605
    const val RelativePanel_AlignBottomWithPanel: Int = 1606
    const val RelativePanel_AlignHorizontalCenterWithPanel: Int = 1607
    const val RelativePanel_AlignLeftWithPanel: Int = 1608
    const val RelativePanel_AlignRightWithPanel: Int = 1609
    const val RelativePanel_AlignTopWithPanel: Int = 1610
    const val RelativePanel_AlignVerticalCenterWithPanel: Int = 1611
    const val ListViewBase_IsMultiSelectCheckBoxEnabled: Int = 1612
    const val AutomationProperties_Level: Int = 1614
    const val AutomationProperties_PositionInSet: Int = 1615
    const val AutomationProperties_SizeOfSet: Int = 1616
    const val ListViewItemPresenter_CheckBoxBrush: Int = 1617
    const val ListViewItemPresenter_CheckMode: Int = 1618
    const val ListViewItemPresenter_PressedBackground: Int = 1620
    const val ListViewItemPresenter_SelectedPressedBackground: Int = 1621
    const val Control_IsTemplateFocusTarget: Int = 1623
    const val Control_UseSystemFocusVisuals: Int = 1624
    const val ListViewItemPresenter_FocusSecondaryBorderBrush: Int = 1628
    const val ListViewItemPresenter_PointerOverForeground: Int = 1630
    const val FontIcon_MirroredWhenRightToLeft: Int = 1631
    const val CalendarViewTemplateSettings_CenterX: Int = 1632
    const val CalendarViewTemplateSettings_CenterY: Int = 1633
    const val CalendarViewTemplateSettings_ClipRect: Int = 1634
    const val PasswordBox_TextReadingOrder: Int = 1650
    const val RichEditBox_TextReadingOrder: Int = 1651
    const val TextBox_TextReadingOrder: Int = 1652
    const val WebView_ExecutionMode: Int = 1653
    const val WebView_DeferredPermissionRequests: Int = 1655
    const val WebView_Settings: Int = 1656
    const val RichEditBox_DesiredCandidateWindowAlignment: Int = 1660
    const val TextBox_DesiredCandidateWindowAlignment: Int = 1662
    const val CalendarDatePicker_CalendarIdentifier: Int = 1663
    const val CalendarDatePicker_CalendarViewStyle: Int = 1664
    const val CalendarDatePicker_Date: Int = 1665
    const val CalendarDatePicker_DateFormat: Int = 1666
    const val CalendarDatePicker_DayOfWeekFormat: Int = 1667
    const val CalendarDatePicker_DisplayMode: Int = 1668
    const val CalendarDatePicker_FirstDayOfWeek: Int = 1669
    const val CalendarDatePicker_Header: Int = 1670
    const val CalendarDatePicker_HeaderTemplate: Int = 1671
    const val CalendarDatePicker_IsCalendarOpen: Int = 1672
    const val CalendarDatePicker_IsGroupLabelVisible: Int = 1673
    const val CalendarDatePicker_IsOutOfScopeEnabled: Int = 1674
    const val CalendarDatePicker_IsTodayHighlighted: Int = 1675
    const val CalendarDatePicker_MaxDate: Int = 1676
    const val CalendarDatePicker_MinDate: Int = 1677
    const val CalendarDatePicker_PlaceholderText: Int = 1678
    const val CalendarView_IsGroupLabelVisible: Int = 1679
    const val ContentPresenter_Background: Int = 1680
    const val ContentPresenter_BorderBrush: Int = 1681
    const val ContentPresenter_BorderThickness: Int = 1682
    const val ContentPresenter_CornerRadius: Int = 1683
    const val ContentPresenter_Padding: Int = 1684
    const val Grid_BorderBrush: Int = 1685
    const val Grid_BorderThickness: Int = 1686
    const val Grid_CornerRadius: Int = 1687
    const val Grid_Padding: Int = 1688
    const val RelativePanel_BorderBrush: Int = 1689
    const val RelativePanel_BorderThickness: Int = 1690
    const val RelativePanel_CornerRadius: Int = 1691
    const val RelativePanel_Padding: Int = 1692
    const val StackPanel_BorderBrush: Int = 1693
    const val StackPanel_BorderThickness: Int = 1694
    const val StackPanel_CornerRadius: Int = 1695
    const val StackPanel_Padding: Int = 1696
    const val PasswordBox_InputScope: Int = 1697
    const val MediaTransportControlsHelper_DropoutOrder: Int = 1698
    const val AutoSuggestBoxQuerySubmittedEventArgs_ChosenSuggestion: Int = 1699
    const val AutoSuggestBoxQuerySubmittedEventArgs_QueryText: Int = 1700
    const val AutoSuggestBox_QueryIcon: Int = 1701
    const val StateTrigger_IsActive: Int = 1702
    const val ContentPresenter_HorizontalContentAlignment: Int = 1703
    const val ContentPresenter_VerticalContentAlignment: Int = 1704
    const val AppBarTemplateSettings_ClipRect: Int = 1705
    const val AppBarTemplateSettings_CompactRootMargin: Int = 1706
    const val AppBarTemplateSettings_CompactVerticalDelta: Int = 1707
    const val AppBarTemplateSettings_HiddenRootMargin: Int = 1708
    const val AppBarTemplateSettings_HiddenVerticalDelta: Int = 1709
    const val AppBarTemplateSettings_MinimalRootMargin: Int = 1710
    const val AppBarTemplateSettings_MinimalVerticalDelta: Int = 1711
    const val CommandBarTemplateSettings_ContentHeight: Int = 1712
    const val CommandBarTemplateSettings_NegativeOverflowContentHeight: Int = 1713
    const val CommandBarTemplateSettings_OverflowContentClipRect: Int = 1714
    const val CommandBarTemplateSettings_OverflowContentHeight: Int = 1715
    const val CommandBarTemplateSettings_OverflowContentHorizontalOffset: Int = 1716
    const val CommandBarTemplateSettings_OverflowContentMaxHeight: Int = 1717
    const val CommandBarTemplateSettings_OverflowContentMinWidth: Int = 1718
    const val AppBar_TemplateSettings: Int = 1719
    const val CommandBar_CommandBarOverflowPresenterStyle: Int = 1720
    const val CommandBar_CommandBarTemplateSettings: Int = 1721
    const val DrillInThemeAnimation_EntranceTarget: Int = 1722
    const val DrillInThemeAnimation_EntranceTargetName: Int = 1723
    const val DrillInThemeAnimation_ExitTarget: Int = 1724
    const val DrillInThemeAnimation_ExitTargetName: Int = 1725
    const val DrillOutThemeAnimation_EntranceTarget: Int = 1726
    const val DrillOutThemeAnimation_EntranceTargetName: Int = 1727
    const val DrillOutThemeAnimation_ExitTarget: Int = 1728
    const val DrillOutThemeAnimation_ExitTargetName: Int = 1729
    const val XamlBindingHelper_DataTemplateComponent: Int = 1730
    const val AutomationProperties_Annotations: Int = 1732
    const val AutomationAnnotation_Element: Int = 1733
    const val AutomationAnnotation_Type: Int = 1734
    const val AutomationPeerAnnotation_Peer: Int = 1735
    const val AutomationPeerAnnotation_Type: Int = 1736
    const val Hyperlink_UnderlineStyle: Int = 1741
    const val CalendarView_DisabledForeground: Int = 1742
    const val CalendarView_TodayBackground: Int = 1743
    const val CalendarView_TodayBlackoutBackground: Int = 1744
    const val CalendarView_TodaySelectedInnerBorderBrush: Int = 1747
    const val Control_IsFocusEngaged: Int = 1749
    const val Control_IsFocusEngagementEnabled: Int = 1752
    const val RichEditBox_ClipboardCopyFormat: Int = 1754
    const val CommandBarTemplateSettings_OverflowContentMaxWidth: Int = 1757
    const val ComboBoxTemplateSettings_DropDownContentMinWidth: Int = 1758
    const val MenuFlyoutPresenterTemplateSettings_FlyoutContentMinWidth: Int = 1762
    const val MenuFlyoutPresenter_TemplateSettings: Int = 1763
    const val AutomationProperties_LandmarkType: Int = 1766
    const val AutomationProperties_LocalizedLandmarkType: Int = 1767
    const val RepositionThemeTransition_IsStaggeringEnabled: Int = 1769
    const val ListBox_SingleSelectionFollowsFocus: Int = 1770
    const val ListViewBase_SingleSelectionFollowsFocus: Int = 1771
    const val BitmapImage_AutoPlay: Int = 1773
    const val BitmapImage_IsAnimatedBitmap: Int = 1774
    const val BitmapImage_IsPlaying: Int = 1775
    const val AutomationProperties_FullDescription: Int = 1776
    const val AutomationProperties_IsDataValidForForm: Int = 1777
    const val AutomationProperties_IsPeripheral: Int = 1778
    const val AutomationProperties_LocalizedControlType: Int = 1779
    const val FlyoutBase_AllowFocusOnInteraction: Int = 1780
    const val TextElement_AllowFocusOnInteraction: Int = 1781
    const val FrameworkElement_AllowFocusOnInteraction: Int = 1782
    const val Control_RequiresPointer: Int = 1783
    const val UIElement_ContextFlyout: Int = 1785
    const val TextElement_AccessKey: Int = 1786
    const val UIElement_AccessKeyScopeOwner: Int = 1787
    const val UIElement_IsAccessKeyScope: Int = 1788
    const val AutomationProperties_DescribedBy: Int = 1790
    const val UIElement_AccessKey: Int = 1803
    const val Control_XYFocusDown: Int = 1804
    const val Control_XYFocusLeft: Int = 1805
    const val Control_XYFocusRight: Int = 1806
    const val Control_XYFocusUp: Int = 1807
    const val Hyperlink_XYFocusDown: Int = 1808
    const val Hyperlink_XYFocusLeft: Int = 1809
    const val Hyperlink_XYFocusRight: Int = 1810
    const val Hyperlink_XYFocusUp: Int = 1811
    const val WebView_XYFocusDown: Int = 1812
    const val WebView_XYFocusLeft: Int = 1813
    const val WebView_XYFocusRight: Int = 1814
    const val WebView_XYFocusUp: Int = 1815
    const val CommandBarTemplateSettings_EffectiveOverflowButtonVisibility: Int = 1816
    const val AppBarSeparator_IsInOverflow: Int = 1817
    const val CommandBar_DefaultLabelPosition: Int = 1818
    const val CommandBar_IsDynamicOverflowEnabled: Int = 1819
    const val CommandBar_OverflowButtonVisibility: Int = 1820
    const val AppBarButton_IsInOverflow: Int = 1821
    const val AppBarButton_LabelPosition: Int = 1822
    const val AppBarToggleButton_IsInOverflow: Int = 1823
    const val AppBarToggleButton_LabelPosition: Int = 1824
    const val FlyoutBase_LightDismissOverlayMode: Int = 1825
    const val Popup_LightDismissOverlayMode: Int = 1827
    const val CalendarDatePicker_LightDismissOverlayMode: Int = 1829
    const val DatePicker_LightDismissOverlayMode: Int = 1830
    const val SplitView_LightDismissOverlayMode: Int = 1831
    const val TimePicker_LightDismissOverlayMode: Int = 1832
    const val AppBar_LightDismissOverlayMode: Int = 1833
    const val AutoSuggestBox_LightDismissOverlayMode: Int = 1834
    const val ComboBox_LightDismissOverlayMode: Int = 1835
    const val AppBarSeparator_DynamicOverflowOrder: Int = 1836
    const val AppBarButton_DynamicOverflowOrder: Int = 1837
    const val AppBarToggleButton_DynamicOverflowOrder: Int = 1838
    const val FrameworkElement_FocusVisualMargin: Int = 1839
    const val FrameworkElement_FocusVisualPrimaryBrush: Int = 1840
    const val FrameworkElement_FocusVisualPrimaryThickness: Int = 1841
    const val FrameworkElement_FocusVisualSecondaryBrush: Int = 1842
    const val FrameworkElement_FocusVisualSecondaryThickness: Int = 1843
    const val FlyoutBase_AllowFocusWhenDisabled: Int = 1846
    const val FrameworkElement_AllowFocusWhenDisabled: Int = 1847
    const val ComboBox_IsTextSearchEnabled: Int = 1848
    const val TextElement_ExitDisplayModeOnAccessKeyInvoked: Int = 1849
    const val UIElement_ExitDisplayModeOnAccessKeyInvoked: Int = 1850
    const val MediaPlayerPresenter_IsFullWindow: Int = 1851
    const val MediaPlayerPresenter_MediaPlayer: Int = 1852
    const val MediaPlayerPresenter_Stretch: Int = 1853
    const val MediaPlayerElement_AreTransportControlsEnabled: Int = 1854
    const val MediaPlayerElement_AutoPlay: Int = 1855
    const val MediaPlayerElement_IsFullWindow: Int = 1856
    const val MediaPlayerElement_MediaPlayer: Int = 1857
    const val MediaPlayerElement_PosterSource: Int = 1858
    const val MediaPlayerElement_Source: Int = 1859
    const val MediaPlayerElement_Stretch: Int = 1860
    const val MediaPlayerElement_TransportControls: Int = 1861
    const val MediaTransportControls_FastPlayFallbackBehaviour: Int = 1862
    const val MediaTransportControls_IsNextTrackButtonVisible: Int = 1863
    const val MediaTransportControls_IsPreviousTrackButtonVisible: Int = 1864
    const val MediaTransportControls_IsSkipBackwardButtonVisible: Int = 1865
    const val MediaTransportControls_IsSkipBackwardEnabled: Int = 1866
    const val MediaTransportControls_IsSkipForwardButtonVisible: Int = 1867
    const val MediaTransportControls_IsSkipForwardEnabled: Int = 1868
    const val FlyoutBase_ElementSoundMode: Int = 1869
    const val Control_ElementSoundMode: Int = 1870
    const val Hyperlink_ElementSoundMode: Int = 1871
    const val AutomationProperties_FlowsFrom: Int = 1876
    const val AutomationProperties_FlowsTo: Int = 1877
    const val TextElement_TextDecorations: Int = 1879
    const val RichTextBlock_TextDecorations: Int = 1881
    const val Control_DefaultStyleResourceUri: Int = 1882
    const val ContentDialog_PrimaryButtonStyle: Int = 1884
    const val ContentDialog_SecondaryButtonStyle: Int = 1885
    const val TextElement_KeyTipHorizontalOffset: Int = 1890
    const val TextElement_KeyTipPlacementMode: Int = 1891
    const val TextElement_KeyTipVerticalOffset: Int = 1892
    const val UIElement_KeyTipHorizontalOffset: Int = 1893
    const val UIElement_KeyTipPlacementMode: Int = 1894
    const val UIElement_KeyTipVerticalOffset: Int = 1895
    const val FlyoutBase_OverlayInputPassThroughElement: Int = 1896
    const val UIElement_XYFocusKeyboardNavigation: Int = 1897
    const val AutomationProperties_Culture: Int = 1898
    const val UIElement_XYFocusDownNavigationStrategy: Int = 1918
    const val UIElement_XYFocusLeftNavigationStrategy: Int = 1919
    const val UIElement_XYFocusRightNavigationStrategy: Int = 1920
    const val UIElement_XYFocusUpNavigationStrategy: Int = 1921
    const val Hyperlink_XYFocusDownNavigationStrategy: Int = 1922
    const val Hyperlink_XYFocusLeftNavigationStrategy: Int = 1923
    const val Hyperlink_XYFocusRightNavigationStrategy: Int = 1924
    const val Hyperlink_XYFocusUpNavigationStrategy: Int = 1925
    const val TextElement_AccessKeyScopeOwner: Int = 1926
    const val TextElement_IsAccessKeyScope: Int = 1927
    const val Hyperlink_FocusState: Int = 1934
    const val ContentDialog_CloseButtonCommand: Int = 1936
    const val ContentDialog_CloseButtonCommandParameter: Int = 1937
    const val ContentDialog_CloseButtonStyle: Int = 1938
    const val ContentDialog_CloseButtonText: Int = 1939
    const val ContentDialog_DefaultButton: Int = 1940
    const val RichEditBox_SelectionHighlightColorWhenNotFocused: Int = 1941
    const val TextBox_SelectionHighlightColorWhenNotFocused: Int = 1942
    const val SvgImageSource_RasterizePixelHeight: Int = 1948
    const val SvgImageSource_RasterizePixelWidth: Int = 1949
    const val SvgImageSource_UriSource: Int = 1950
    const val LoadedImageSurface_DecodedPhysicalSize: Int = 1955
    const val LoadedImageSurface_DecodedSize: Int = 1956
    const val LoadedImageSurface_NaturalSize: Int = 1957
    const val ComboBox_SelectionChangedTrigger: Int = 1958
    const val XamlCompositionBrushBase_FallbackColor: Int = 1960
    const val UIElement_Lights: Int = 1962
    const val MenuFlyoutItem_Icon: Int = 1963
    const val MenuFlyoutSubItem_Icon: Int = 1964
    const val BitmapIcon_ShowAsMonochrome: Int = 1965
    const val UIElement_HighContrastAdjustment: Int = 1967
    const val RichEditBox_MaxLength: Int = 1968
    const val UIElement_TabFocusNavigation: Int = 1969
    const val Control_IsTemplateKeyTipTarget: Int = 1970
    const val Hyperlink_IsTabStop: Int = 1972
    const val Hyperlink_TabIndex: Int = 1973
    const val MediaTransportControls_IsRepeatButtonVisible: Int = 1974
    const val MediaTransportControls_IsRepeatEnabled: Int = 1975
    const val MediaTransportControls_ShowAndHideAutomatically: Int = 1976
    const val RichEditBox_DisabledFormattingAccelerators: Int = 1977
    const val RichEditBox_CharacterCasing: Int = 1978
    const val TextBox_CharacterCasing: Int = 1979
    const val RichTextBlock_IsTextTrimmed: Int = 1980
    const val RichTextBlockOverflow_IsTextTrimmed: Int = 1981
    const val TextBlock_IsTextTrimmed: Int = 1982
    const val TextHighlighter_Background: Int = 1985
    const val TextHighlighter_Foreground: Int = 1986
    const val TextHighlighter_Ranges: Int = 1987
    const val RichTextBlock_TextHighlighters: Int = 1988
    const val TextBlock_TextHighlighters: Int = 1989
    const val FrameworkElement_ActualTheme: Int = 1992
    const val Grid_ColumnSpacing: Int = 1993
    const val Grid_RowSpacing: Int = 1994
    const val StackPanel_Spacing: Int = 1995
    const val Block_HorizontalTextAlignment: Int = 1996
    const val RichTextBlock_HorizontalTextAlignment: Int = 1997
    const val TextBlock_HorizontalTextAlignment: Int = 1998
    const val RichEditBox_HorizontalTextAlignment: Int = 1999
    const val TextBox_HorizontalTextAlignment: Int = 2000
    const val TextBox_PlaceholderForeground: Int = 2001
    const val ComboBox_PlaceholderForeground: Int = 2002
    const val KeyboardAccelerator_IsEnabled: Int = 2003
    const val KeyboardAccelerator_Key: Int = 2004
    const val KeyboardAccelerator_Modifiers: Int = 2005
    const val KeyboardAccelerator_ScopeOwner: Int = 2006
    const val UIElement_KeyboardAccelerators: Int = 2007
    const val ListViewItemPresenter_RevealBackground: Int = 2009
    const val ListViewItemPresenter_RevealBackgroundShowsAboveContent: Int = 2010
    const val ListViewItemPresenter_RevealBorderBrush: Int = 2011
    const val ListViewItemPresenter_RevealBorderThickness: Int = 2012
    const val UIElement_KeyTipTarget: Int = 2014
    const val AppBarButtonTemplateSettings_KeyboardAcceleratorTextMinWidth: Int = 2015
    const val AppBarToggleButtonTemplateSettings_KeyboardAcceleratorTextMinWidth: Int = 2016
    const val MenuFlyoutItemTemplateSettings_KeyboardAcceleratorTextMinWidth: Int = 2017
    const val MenuFlyoutItem_TemplateSettings: Int = 2019
    const val AppBarButton_TemplateSettings: Int = 2021
    const val AppBarToggleButton_TemplateSettings: Int = 2023
    const val UIElement_KeyboardAcceleratorPlacementMode: Int = 2028
    const val MediaTransportControls_IsCompactOverlayButtonVisible: Int = 2032
    const val MediaTransportControls_IsCompactOverlayEnabled: Int = 2033
    const val UIElement_KeyboardAcceleratorPlacementTarget: Int = 2061
    const val UIElement_CenterPoint: Int = 2062
    const val UIElement_Rotation: Int = 2063
    const val UIElement_RotationAxis: Int = 2064
    const val UIElement_Scale: Int = 2065
    const val UIElement_TransformMatrix: Int = 2066
    const val UIElement_Translation: Int = 2067
    const val TextBox_HandwritingView: Int = 2068
    const val AutomationProperties_HeadingLevel: Int = 2069
    const val TextBox_IsHandwritingViewEnabled: Int = 2076
    const val RichEditBox_ContentLinkProviders: Int = 2078
    const val RichEditBox_ContentLinkBackgroundColor: Int = 2079
    const val RichEditBox_ContentLinkForegroundColor: Int = 2080
    const val HandwritingView_AreCandidatesEnabled: Int = 2081
    const val HandwritingView_IsOpen: Int = 2082
    const val HandwritingView_PlacementTarget: Int = 2084
    const val HandwritingView_PlacementAlignment: Int = 2085
    const val RichEditBox_HandwritingView: Int = 2086
    const val RichEditBox_IsHandwritingViewEnabled: Int = 2087
    const val MenuFlyoutItem_KeyboardAcceleratorTextOverride: Int = 2090
    const val AppBarButton_KeyboardAcceleratorTextOverride: Int = 2091
    const val AppBarToggleButton_KeyboardAcceleratorTextOverride: Int = 2092
    const val ContentLink_Background: Int = 2093
    const val ContentLink_Cursor: Int = 2094
    const val ContentLink_ElementSoundMode: Int = 2095
    const val ContentLink_FocusState: Int = 2096
    const val ContentLink_IsTabStop: Int = 2097
    const val ContentLink_TabIndex: Int = 2098
    const val ContentLink_XYFocusDown: Int = 2099
    const val ContentLink_XYFocusDownNavigationStrategy: Int = 2100
    const val ContentLink_XYFocusLeft: Int = 2101
    const val ContentLink_XYFocusLeftNavigationStrategy: Int = 2102
    const val ContentLink_XYFocusRight: Int = 2103
    const val ContentLink_XYFocusRightNavigationStrategy: Int = 2104
    const val ContentLink_XYFocusUp: Int = 2105
    const val ContentLink_XYFocusUpNavigationStrategy: Int = 2106
    const val IconSource_Foreground: Int = 2112
    const val BitmapIconSource_ShowAsMonochrome: Int = 2113
    const val BitmapIconSource_UriSource: Int = 2114
    const val FontIconSource_FontFamily: Int = 2115
    const val FontIconSource_FontSize: Int = 2116
    const val FontIconSource_FontStyle: Int = 2117
    const val FontIconSource_FontWeight: Int = 2118
    const val FontIconSource_Glyph: Int = 2119
    const val FontIconSource_IsTextScaleFactorEnabled: Int = 2120
    const val FontIconSource_MirroredWhenRightToLeft: Int = 2121
    const val PathIconSource_Data: Int = 2122
    const val SymbolIconSource_Symbol: Int = 2123
    const val UIElement_Shadow: Int = 2130
    const val IconSourceElement_IconSource: Int = 2131
    const val PasswordBox_CanPasteClipboardContent: Int = 2137
    const val TextBox_CanPasteClipboardContent: Int = 2138
    const val TextBox_CanRedo: Int = 2139
    const val TextBox_CanUndo: Int = 2140
    const val FlyoutBase_ShowMode: Int = 2141
    const val FlyoutBase_Target: Int = 2142
    const val Control_CornerRadius: Int = 2143
    const val AutomationProperties_IsDialog: Int = 2149
    const val AppBarElementContainer_DynamicOverflowOrder: Int = 2150
    const val AppBarElementContainer_IsCompact: Int = 2151
    const val AppBarElementContainer_IsInOverflow: Int = 2152
    const val ScrollContentPresenter_CanContentRenderOutsideBounds: Int = 2157
    const val ScrollViewer_CanContentRenderOutsideBounds: Int = 2158
    const val RichEditBox_SelectionFlyout: Int = 2159
    const val TextBox_SelectionFlyout: Int = 2160
    const val Border_BackgroundSizing: Int = 2161
    const val ContentPresenter_BackgroundSizing: Int = 2162
    const val Control_BackgroundSizing: Int = 2163
    const val Grid_BackgroundSizing: Int = 2164
    const val RelativePanel_BackgroundSizing: Int = 2165
    const val StackPanel_BackgroundSizing: Int = 2166
    const val ScrollViewer_HorizontalAnchorRatio: Int = 2170
    const val ScrollViewer_VerticalAnchorRatio: Int = 2171
    const val ComboBox_Text: Int = 2208
    const val TextBox_Description: Int = 2217
    const val ToolTip_PlacementRect: Int = 2218
    const val RichTextBlock_SelectionFlyout: Int = 2219
    const val TextBlock_SelectionFlyout: Int = 2220
    const val PasswordBox_SelectionFlyout: Int = 2221
    const val Border_BackgroundTransition: Int = 2222
    const val ContentPresenter_BackgroundTransition: Int = 2223
    const val Panel_BackgroundTransition: Int = 2224
    const val ColorPaletteResources_Accent: Int = 2227
    const val ColorPaletteResources_AltHigh: Int = 2228
    const val ColorPaletteResources_AltLow: Int = 2229
    const val ColorPaletteResources_AltMedium: Int = 2230
    const val ColorPaletteResources_AltMediumHigh: Int = 2231
    const val ColorPaletteResources_AltMediumLow: Int = 2232
    const val ColorPaletteResources_BaseHigh: Int = 2233
    const val ColorPaletteResources_BaseLow: Int = 2234
    const val ColorPaletteResources_BaseMedium: Int = 2235
    const val ColorPaletteResources_BaseMediumHigh: Int = 2236
    const val ColorPaletteResources_BaseMediumLow: Int = 2237
    const val ColorPaletteResources_ChromeAltLow: Int = 2238
    const val ColorPaletteResources_ChromeBlackHigh: Int = 2239
    const val ColorPaletteResources_ChromeBlackLow: Int = 2240
    const val ColorPaletteResources_ChromeBlackMedium: Int = 2241
    const val ColorPaletteResources_ChromeBlackMediumLow: Int = 2242
    const val ColorPaletteResources_ChromeDisabledHigh: Int = 2243
    const val ColorPaletteResources_ChromeDisabledLow: Int = 2244
    const val ColorPaletteResources_ChromeGray: Int = 2245
    const val ColorPaletteResources_ChromeHigh: Int = 2246
    const val ColorPaletteResources_ChromeLow: Int = 2247
    const val ColorPaletteResources_ChromeMedium: Int = 2248
    const val ColorPaletteResources_ChromeMediumLow: Int = 2249
    const val ColorPaletteResources_ChromeWhite: Int = 2250
    const val ColorPaletteResources_ErrorText: Int = 2252
    const val ColorPaletteResources_ListLow: Int = 2253
    const val ColorPaletteResources_ListMedium: Int = 2254
    const val UIElement_TranslationTransition: Int = 2255
    const val UIElement_OpacityTransition: Int = 2256
    const val UIElement_RotationTransition: Int = 2257
    const val UIElement_ScaleTransition: Int = 2258
    const val BrushTransition_Duration: Int = 2261
    const val ScalarTransition_Duration: Int = 2262
    const val Vector3Transition_Duration: Int = 2263
    const val Vector3Transition_Components: Int = 2266
    const val FlyoutBase_IsOpen: Int = 2267
    const val StandardUICommand_Kind: Int = 2275
    const val UIElement_CanBeScrollAnchor: Int = 2276
    const val ThemeShadow_Receivers: Int = 2279
    const val ScrollContentPresenter_SizesContentToTemplatedParent: Int = 2280
    const val ComboBox_TextBoxStyle: Int = 2281
    const val Frame_IsNavigationStackEnabled: Int = 2282
    const val RichEditBox_ProofingMenuFlyout: Int = 2283
    const val TextBox_ProofingMenuFlyout: Int = 2284
    const val ScrollViewer_ReduceViewportForCoreInputViewOcclusions: Int = 2295
    const val FlyoutBase_AreOpenCloseAnimationsEnabled: Int = 2296
    const val FlyoutBase_InputDevicePrefersPrimaryCommands: Int = 2297
    const val CalendarDatePicker_Description: Int = 2300
    const val PasswordBox_Description: Int = 2308
    const val RichEditBox_Description: Int = 2316
    const val AutoSuggestBox_Description: Int = 2331
    const val ComboBox_Description: Int = 2339
    const val XamlUICommand_AccessKey: Int = 2347
    const val XamlUICommand_Command: Int = 2348
    const val XamlUICommand_Description: Int = 2349
    const val XamlUICommand_IconSource: Int = 2350
    const val XamlUICommand_KeyboardAccelerators: Int = 2351
    const val XamlUICommand_Label: Int = 2352
    const val DatePicker_SelectedDate: Int = 2355
    const val TimePicker_SelectedTime: Int = 2356
    const val AppBarTemplateSettings_NegativeCompactVerticalDelta: Int = 2367
    const val AppBarTemplateSettings_NegativeHiddenVerticalDelta: Int = 2368
    const val AppBarTemplateSettings_NegativeMinimalVerticalDelta: Int = 2369
    const val FlyoutBase_ShouldConstrainToRootBounds: Int = 2378
    const val Popup_ShouldConstrainToRootBounds: Int = 2379
    const val FlyoutPresenter_IsDefaultShadowEnabled: Int = 2380
    const val MenuFlyoutPresenter_IsDefaultShadowEnabled: Int = 2381
    const val UIElement_ActualOffset: Int = 2382
    const val UIElement_ActualSize: Int = 2383
    const val CommandBarTemplateSettings_OverflowContentCompactYTranslation: Int = 2384
    const val CommandBarTemplateSettings_OverflowContentHiddenYTranslation: Int = 2385
    const val CommandBarTemplateSettings_OverflowContentMinimalYTranslation: Int = 2386
    const val HandwritingView_IsCommandBarOpen: Int = 2395
    const val HandwritingView_IsSwitchToKeyboardEnabled: Int = 2396
    const val ListViewItemPresenter_SelectionIndicatorVisualEnabled: Int = 2399
    const val ListViewItemPresenter_SelectionIndicatorBrush: Int = 2400
    const val ListViewItemPresenter_SelectionIndicatorMode: Int = 2401
    const val ListViewItemPresenter_SelectionIndicatorPointerOverBrush: Int = 2402
    const val ListViewItemPresenter_SelectionIndicatorPressedBrush: Int = 2403
    const val ListViewItemPresenter_SelectedBorderBrush: Int = 2410
    const val ListViewItemPresenter_SelectedInnerBorderBrush: Int = 2411
    const val ListViewItemPresenter_CheckBoxCornerRadius: Int = 2412
    const val ListViewItemPresenter_SelectionIndicatorCornerRadius: Int = 2413
    const val ListViewItemPresenter_SelectedDisabledBorderBrush: Int = 2414
    const val ListViewItemPresenter_SelectedPressedBorderBrush: Int = 2415
    const val ListViewItemPresenter_SelectedDisabledBackground: Int = 2416
    const val ListViewItemPresenter_PointerOverBorderBrush: Int = 2417
    const val ListViewItemPresenter_CheckBoxPointerOverBrush: Int = 2418
    const val ListViewItemPresenter_CheckBoxPressedBrush: Int = 2419
    const val ListViewItemPresenter_CheckDisabledBrush: Int = 2420
    const val ListViewItemPresenter_CheckPressedBrush: Int = 2421
    const val ListViewItemPresenter_CheckBoxBorderBrush: Int = 2422
    const val ListViewItemPresenter_CheckBoxDisabledBorderBrush: Int = 2423
    const val ListViewItemPresenter_CheckBoxPressedBorderBrush: Int = 2424
    const val ListViewItemPresenter_CheckBoxDisabledBrush: Int = 2425
    const val ListViewItemPresenter_CheckBoxSelectedBrush: Int = 2426
    const val ListViewItemPresenter_CheckBoxSelectedDisabledBrush: Int = 2427
    const val ListViewItemPresenter_CheckBoxSelectedPointerOverBrush: Int = 2428
    const val ListViewItemPresenter_CheckBoxSelectedPressedBrush: Int = 2429
    const val ListViewItemPresenter_CheckBoxPointerOverBorderBrush: Int = 2430
    const val ListViewItemPresenter_SelectionIndicatorDisabledBrush: Int = 2431
    const val CalendarView_BlackoutBackground: Int = 2432
    const val CalendarView_BlackoutStrikethroughBrush: Int = 2433
    const val CalendarView_CalendarItemCornerRadius: Int = 2434
    const val CalendarView_CalendarItemDisabledBackground: Int = 2435
    const val CalendarView_CalendarItemHoverBackground: Int = 2436
    const val CalendarView_CalendarItemPressedBackground: Int = 2437
    const val CalendarView_DayItemMargin: Int = 2438
    const val CalendarView_FirstOfMonthLabelMargin: Int = 2439
    const val CalendarView_FirstOfYearDecadeLabelMargin: Int = 2440
    const val CalendarView_MonthYearItemMargin: Int = 2441
    const val CalendarView_OutOfScopeHoverForeground: Int = 2442
    const val CalendarView_OutOfScopePressedForeground: Int = 2443
    const val CalendarView_SelectedDisabledBorderBrush: Int = 2444
    const val CalendarView_SelectedDisabledForeground: Int = 2445
    const val CalendarView_SelectedHoverForeground: Int = 2446
    const val CalendarView_SelectedPressedForeground: Int = 2447
    const val CalendarView_TodayBlackoutForeground: Int = 2448
    const val CalendarView_TodayDisabledBackground: Int = 2449
    const val CalendarView_TodayHoverBackground: Int = 2450
    const val CalendarView_TodayPressedBackground: Int = 2451
    const val Popup_ActualPlacement: Int = 2452
    const val Popup_DesiredPlacement: Int = 2453
    const val Popup_PlacementTarget: Int = 2454
    const val AutomationProperties_AutomationControlType: Int = 2455
}

object XamlTypeIndex {
    const val AutoSuggestBoxSuggestionChosenEventArgs: Int = 34
    const val AutoSuggestBoxTextChangedEventArgs: Int = 35
    const val CollectionViewSource: Int = 41
    const val ColumnDefinition: Int = 44
    const val GradientStop: Int = 64
    const val InputScope: Int = 74
    const val InputScopeName: Int = 75
    const val KeySpline: Int = 78
    const val PathFigure: Int = 93
    const val PrintDocument: Int = 100
    const val RowDefinition: Int = 106
    const val Style: Int = 114
    const val TimelineMarker: Int = 126
    const val VisualState: Int = 137
    const val VisualStateGroup: Int = 138
    const val VisualStateManager: Int = 139
    const val VisualTransition: Int = 140
    const val AddDeleteThemeTransition: Int = 177
    const val ArcSegment: Int = 178
    const val BackEase: Int = 179
    const val BeginStoryboard: Int = 180
    const val BezierSegment: Int = 181
    const val BindingBase: Int = 182
    const val BitmapCache: Int = 183
    const val BounceEase: Int = 186
    const val CircleEase: Int = 187
    const val ColorAnimation: Int = 188
    const val ColorAnimationUsingKeyFrames: Int = 189
    const val ContentThemeTransition: Int = 190
    const val ControlTemplate: Int = 191
    const val CubicEase: Int = 192
    const val DataTemplate: Int = 194
    const val DiscreteColorKeyFrame: Int = 195
    const val DiscreteDoubleKeyFrame: Int = 196
    const val DiscreteObjectKeyFrame: Int = 197
    const val DiscretePointKeyFrame: Int = 198
    const val DoubleAnimation: Int = 200
    const val DoubleAnimationUsingKeyFrames: Int = 201
    const val EasingColorKeyFrame: Int = 204
    const val EasingDoubleKeyFrame: Int = 205
    const val EasingPointKeyFrame: Int = 206
    const val EdgeUIThemeTransition: Int = 207
    const val ElasticEase: Int = 208
    const val EllipseGeometry: Int = 209
    const val EntranceThemeTransition: Int = 210
    const val EventTrigger: Int = 211
    const val ExponentialEase: Int = 212
    const val Flyout: Int = 213
    const val GeometryGroup: Int = 216
    const val ItemsPanelTemplate: Int = 227
    const val LinearColorKeyFrame: Int = 230
    const val LinearDoubleKeyFrame: Int = 231
    const val LinearPointKeyFrame: Int = 232
    const val LineGeometry: Int = 233
    const val LineSegment: Int = 234
    const val Matrix3DProjection: Int = 236
    const val MenuFlyout: Int = 238
    const val ObjectAnimationUsingKeyFrames: Int = 240
    const val PaneThemeTransition: Int = 241
    const val PathGeometry: Int = 243
    const val PlaneProjection: Int = 244
    const val PointAnimation: Int = 245
    const val PointAnimationUsingKeyFrames: Int = 246
    const val PolyBezierSegment: Int = 248
    const val PolyLineSegment: Int = 249
    const val PolyQuadraticBezierSegment: Int = 250
    const val PopupThemeTransition: Int = 251
    const val PowerEase: Int = 252
    const val QuadraticBezierSegment: Int = 254
    const val QuadraticEase: Int = 255
    const val QuarticEase: Int = 256
    const val QuinticEase: Int = 257
    const val RectangleGeometry: Int = 258
    const val RelativeSource: Int = 259
    const val RenderTargetBitmap: Int = 260
    const val ReorderThemeTransition: Int = 261
    const val RepositionThemeTransition: Int = 262
    const val Setter: Int = 263
    const val SineEase: Int = 264
    const val SolidColorBrush: Int = 265
    const val SplineColorKeyFrame: Int = 266
    const val SplineDoubleKeyFrame: Int = 267
    const val SplinePointKeyFrame: Int = 268
    const val BitmapImage: Int = 285
    const val Border: Int = 286
    const val CaptureElement: Int = 288
    const val CompositeTransform: Int = 295
    const val ContentPresenter: Int = 296
    const val DragItemThemeAnimation: Int = 302
    const val DragOverThemeAnimation: Int = 303
    const val DropTargetItemThemeAnimation: Int = 304
    const val FadeInThemeAnimation: Int = 306
    const val FadeOutThemeAnimation: Int = 307
    const val Glyphs: Int = 312
    const val Image: Int = 326
    const val ImageBrush: Int = 328
    const val InlineUIContainer: Int = 329
    const val ItemsPresenter: Int = 332
    const val LinearGradientBrush: Int = 334
    const val LineBreak: Int = 335
    const val MatrixTransform: Int = 340
    const val MediaElement: Int = 342
    const val Paragraph: Int = 349
    const val PointerDownThemeAnimation: Int = 357
    const val PointerUpThemeAnimation: Int = 359
    const val PopInThemeAnimation: Int = 361
    const val PopOutThemeAnimation: Int = 362
    const val Popup: Int = 363
    const val RepositionThemeAnimation: Int = 370
    const val ResourceDictionary: Int = 371
    const val RichTextBlock: Int = 374
    const val RichTextBlockOverflow: Int = 376
    const val RotateTransform: Int = 378
    const val Run: Int = 380
    const val ScaleTransform: Int = 381
    const val SkewTransform: Int = 389
    const val Span: Int = 390
    const val SplitCloseThemeAnimation: Int = 391
    const val SplitOpenThemeAnimation: Int = 392
    const val Storyboard: Int = 393
    const val SwipeBackThemeAnimation: Int = 394
    const val SwipeHintThemeAnimation: Int = 395
    const val TextBlock: Int = 396
    const val TransformGroup: Int = 411
    const val TranslateTransform: Int = 413
    const val Viewbox: Int = 417
    const val WebViewBrush: Int = 423
    const val AppBarSeparator: Int = 427
    const val BitmapIcon: Int = 429
    const val Bold: Int = 430
    const val Canvas: Int = 432
    const val ContentControl: Int = 435
    const val DatePicker: Int = 436
    const val DependencyObjectCollection: Int = 437
    const val Ellipse: Int = 438
    const val FontIcon: Int = 440
    const val Grid: Int = 442
    const val Hub: Int = 445
    const val HubSection: Int = 446
    const val Hyperlink: Int = 447
    const val Italic: Int = 449
    const val ItemsControl: Int = 451
    const val Line: Int = 452
    const val MediaTransportControls: Int = 458
    const val PasswordBox: Int = 462
    const val Path: Int = 463
    const val PathIcon: Int = 464
    const val Polygon: Int = 465
    const val Polyline: Int = 466
    const val ProgressRing: Int = 468
    const val Rectangle: Int = 470
    const val RichEditBox: Int = 473
    const val ScrollContentPresenter: Int = 476
    const val SearchBox: Int = 477
    const val SemanticZoom: Int = 479
    const val StackPanel: Int = 481
    const val SymbolIcon: Int = 482
    const val TextBox: Int = 483
    const val Thumb: Int = 485
    const val TickBar: Int = 486
    const val TimePicker: Int = 487
    const val ToggleSwitch: Int = 489
    const val Underline: Int = 490
    const val UserControl: Int = 491
    const val VariableSizedWrapGrid: Int = 492
    const val WebView: Int = 494
    const val AppBar: Int = 495
    const val AutoSuggestBox: Int = 499
    const val CarouselPanel: Int = 502
    const val ContentDialog: Int = 506
    const val FlyoutPresenter: Int = 508
    const val Frame: Int = 509
    const val GridViewItemPresenter: Int = 511
    const val GroupItem: Int = 512
    const val ItemsStackPanel: Int = 514
    const val ItemsWrapGrid: Int = 515
    const val ListViewItemPresenter: Int = 520
    const val MenuFlyoutItem: Int = 521
    const val MenuFlyoutPresenter: Int = 522
    const val MenuFlyoutSeparator: Int = 523
    const val Page: Int = 525
    const val ProgressBar: Int = 528
    const val ScrollBar: Int = 530
    const val SettingsFlyout: Int = 533
    const val Slider: Int = 534
    const val SwapChainBackgroundPanel: Int = 535
    const val SwapChainPanel: Int = 536
    const val ToolTip: Int = 538
    const val Button: Int = 540
    const val ComboBoxItem: Int = 541
    const val CommandBar: Int = 542
    const val FlipViewItem: Int = 543
    const val GridViewHeaderItem: Int = 545
    const val HyperlinkButton: Int = 546
    const val ListBoxItem: Int = 547
    const val ListViewHeaderItem: Int = 550
    const val RepeatButton: Int = 551
    const val ScrollViewer: Int = 552
    const val ToggleButton: Int = 553
    const val ToggleMenuFlyoutItem: Int = 554
    const val VirtualizingStackPanel: Int = 555
    const val WrapGrid: Int = 556
    const val AppBarButton: Int = 557
    const val AppBarToggleButton: Int = 558
    const val CheckBox: Int = 559
    const val GridViewItem: Int = 560
    const val ListViewItem: Int = 561
    const val RadioButton: Int = 562
    const val Binding: Int = 564
    const val ComboBox: Int = 566
    const val FlipView: Int = 567
    const val ListBox: Int = 568
    const val GridView: Int = 570
    const val ListView: Int = 571
    const val CalendarView: Int = 707
    const val CalendarViewDayItem: Int = 709
    const val CalendarPanel: Int = 723
    const val SplitView: Int = 728
    const val CompositeTransform3D: Int = 732
    const val PerspectiveTransform3D: Int = 733
    const val RelativePanel: Int = 744
    const val InkCanvas: Int = 748
    const val MenuFlyoutSubItem: Int = 749
    const val AdaptiveTrigger: Int = 757
    const val SoftwareBitmapSource: Int = 761
    const val StateTrigger: Int = 767
    const val CalendarDatePicker: Int = 774
    const val AutoSuggestBoxQuerySubmittedEventArgs: Int = 778
    const val CommandBarOverflowPresenter: Int = 781
    const val DrillInThemeAnimation: Int = 782
    const val DrillOutThemeAnimation: Int = 783
    const val AutomationAnnotation: Int = 789
    const val AutomationPeerAnnotation: Int = 790
    const val MediaPlayerPresenter: Int = 828
    const val MediaPlayerElement: Int = 829
    const val XamlLight: Int = 855
    const val SvgImageSource: Int = 860
    const val KeyboardAccelerator: Int = 897
    const val HandwritingView: Int = 920
    const val ContentLink: Int = 925
    const val BitmapIconSource: Int = 929
    const val FontIconSource: Int = 930
    const val PathIconSource: Int = 931
    const val SymbolIconSource: Int = 933
    const val IconSourceElement: Int = 939
    const val AppBarElementContainer: Int = 945
    const val ColorPaletteResources: Int = 952
    const val StandardUICommand: Int = 961
    const val ThemeShadow: Int = 964
    const val XamlUICommand: Int = 969
}

