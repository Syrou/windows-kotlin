@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.xaml.controls.primitives

import kotlinx.cinterop.*
import windows.runtime.*

object AnimationDirection {
    const val Left: Int = 0
    const val Top: Int = 1
    const val Right: Int = 2
    const val Bottom: Int = 3
}

private fun abiIAppBarButtonTemplateSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBarButtonTemplateSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val keyboardAcceleratorTextMinWidth: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAppBarButtonTemplateSettings_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcbc9b39du, 0xc95u, 0x4951u, 0xbff213963691c366uL)
    }
}

private fun abiIAppBarTemplateSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBarTemplateSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBarTemplateSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBarTemplateSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBarTemplateSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBarTemplateSettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBarTemplateSettings_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBarTemplateSettings2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBarTemplateSettings2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBarTemplateSettings2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBarTemplateSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val clipRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIAppBarTemplateSettings_6(ptr, out))
        windows.foundation.Rect.read(out)
    }
    val compactVerticalDelta: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAppBarTemplateSettings_7(ptr, out.ptr))
        out.value
    }
    val compactRootMargin: windows.ui.xaml.Thickness get() = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIAppBarTemplateSettings_8(ptr, out))
        windows.ui.xaml.Thickness.read(out)
    }
    val minimalVerticalDelta: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAppBarTemplateSettings_9(ptr, out.ptr))
        out.value
    }
    val minimalRootMargin: windows.ui.xaml.Thickness get() = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIAppBarTemplateSettings_10(ptr, out))
        windows.ui.xaml.Thickness.read(out)
    }
    val hiddenVerticalDelta: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAppBarTemplateSettings_11(ptr, out.ptr))
        out.value
    }
    val hiddenRootMargin: windows.ui.xaml.Thickness get() = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIAppBarTemplateSettings_12(ptr, out))
        windows.ui.xaml.Thickness.read(out)
    }
    val negativeCompactVerticalDelta: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAppBarTemplateSettings2_6(query(this@AppBarTemplateSettings.ptr, guidOf(0xcbe66259u, 0x399u, 0x5bccu, 0xb9254d5f5c9a4568uL)), out.ptr))
        out.value
    }
    val negativeMinimalVerticalDelta: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAppBarTemplateSettings2_7(query(this@AppBarTemplateSettings.ptr, guidOf(0xcbe66259u, 0x399u, 0x5bccu, 0xb9254d5f5c9a4568uL)), out.ptr))
        out.value
    }
    val negativeHiddenVerticalDelta: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAppBarTemplateSettings2_8(query(this@AppBarTemplateSettings.ptr, guidOf(0xcbe66259u, 0x399u, 0x5bccu, 0xb9254d5f5c9a4568uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbcc2a863u, 0xeb35u, 0x423cu, 0x8389d7827be3bf67uL)
    }
}

private fun abiIAppBarToggleButtonTemplateSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBarToggleButtonTemplateSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val keyboardAcceleratorTextMinWidth: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAppBarToggleButtonTemplateSettings_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaaf99c48u, 0xd8f4u, 0x40d9u, 0x9fa33a64f0fec5d8uL)
    }
}

private fun abiIButtonBase_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIButtonBase_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIButtonBase_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIButtonBase_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIButtonBase_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIButtonBase_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIButtonBase_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIButtonBase_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIButtonBaseStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIButtonBaseStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIButtonBaseStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIButtonBaseStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIButtonBaseStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ButtonBase(ptr: COpaquePointer) : Inspectable(ptr) {
    var clickMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIButtonBase_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIButtonBase_7(ptr, value))
        }
    val isPointerOver: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIButtonBase_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isPressed: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIButtonBase_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var command: windows.ui.xaml.input.ICommand?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIButtonBase_10(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.input.ICommand(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xe5af3542u, 0xca67u, 0x4081u, 0x995b709dd13792dfuL)) }
            checkHresult(abiIButtonBase_11(ptr, q0))
        }
    var commandParameter: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIButtonBase_12(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIButtonBase_13(ptr, value?.ptr))
        }
    fun onClick(handler: (Inspectable?, windows.ui.xaml.RoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xa856e674u, 0xb0b6u, 0x4bc3u, 0xbba81ba06e40d4b5uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.RoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa002c1au, 0x494eu, 0x46cfu, 0x91d4e14a8d798674uL)
        val clickModeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIButtonBaseStatics_6(factory("Windows.UI.Xaml.Controls.Primitives.ButtonBase", guidOf(0x67ef17e1u, 0xfe37u, 0x474fu, 0x9e973b5e0b30f2dfuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isPointerOverProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIButtonBaseStatics_7(factory("Windows.UI.Xaml.Controls.Primitives.ButtonBase", guidOf(0x67ef17e1u, 0xfe37u, 0x474fu, 0x9e973b5e0b30f2dfuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isPressedProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIButtonBaseStatics_8(factory("Windows.UI.Xaml.Controls.Primitives.ButtonBase", guidOf(0x67ef17e1u, 0xfe37u, 0x474fu, 0x9e973b5e0b30f2dfuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val commandProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIButtonBaseStatics_9(factory("Windows.UI.Xaml.Controls.Primitives.ButtonBase", guidOf(0x67ef17e1u, 0xfe37u, 0x474fu, 0x9e973b5e0b30f2dfuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val commandParameterProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIButtonBaseStatics_10(factory("Windows.UI.Xaml.Controls.Primitives.ButtonBase", guidOf(0x67ef17e1u, 0xfe37u, 0x474fu, 0x9e973b5e0b30f2dfuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

class CalendarPanel(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Primitives.CalendarPanel"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcd55a2du, 0x2d3u, 0x4ee6u, 0x9a909df3ead00994uL)
    }
}

private fun abiICalendarViewTemplateSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarViewTemplateSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarViewTemplateSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarViewTemplateSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarViewTemplateSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarViewTemplateSettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarViewTemplateSettings_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarViewTemplateSettings_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarViewTemplateSettings_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarViewTemplateSettings_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarViewTemplateSettings_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarViewTemplateSettings_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarViewTemplateSettings_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarViewTemplateSettings_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarViewTemplateSettings_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CalendarViewTemplateSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val minViewWidth: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICalendarViewTemplateSettings_6(ptr, out.ptr))
        out.value
    }
    val headerText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendarViewTemplateSettings_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val weekDay1: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendarViewTemplateSettings_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val weekDay2: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendarViewTemplateSettings_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val weekDay3: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendarViewTemplateSettings_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val weekDay4: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendarViewTemplateSettings_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val weekDay5: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendarViewTemplateSettings_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val weekDay6: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendarViewTemplateSettings_13(ptr, out.ptr))
        takeHstring(out.value)
    }
    val weekDay7: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendarViewTemplateSettings_14(ptr, out.ptr))
        takeHstring(out.value)
    }
    val hasMoreContentAfter: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICalendarViewTemplateSettings_15(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val hasMoreContentBefore: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICalendarViewTemplateSettings_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val hasMoreViews: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICalendarViewTemplateSettings_17(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val clipRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiICalendarViewTemplateSettings_18(ptr, out))
        windows.foundation.Rect.read(out)
    }
    val centerX: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICalendarViewTemplateSettings_19(ptr, out.ptr))
        out.value
    }
    val centerY: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICalendarViewTemplateSettings_20(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56c71483u, 0x64e1u, 0x477cu, 0x8a0bcb2f3334b9b0uL)
    }
}

private fun abiICarouselPanel_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICarouselPanel_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICarouselPanel_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICarouselPanel_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICarouselPanel_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICarouselPanel_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICarouselPanel_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICarouselPanel_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICarouselPanel_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICarouselPanel_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICarouselPanel_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICarouselPanel_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICarouselPanel_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICarouselPanel_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICarouselPanel_20(self: COpaquePointer?): Int = method(self, 20).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICarouselPanel_21(self: COpaquePointer?): Int = method(self, 21).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICarouselPanel_22(self: COpaquePointer?): Int = method(self, 22).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICarouselPanel_23(self: COpaquePointer?): Int = method(self, 23).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICarouselPanel_24(self: COpaquePointer?): Int = method(self, 24).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICarouselPanel_25(self: COpaquePointer?): Int = method(self, 25).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICarouselPanel_26(self: COpaquePointer?): Int = method(self, 26).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICarouselPanel_27(self: COpaquePointer?): Int = method(self, 27).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICarouselPanel_28(self: COpaquePointer?): Int = method(self, 28).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICarouselPanel_29(self: COpaquePointer?): Int = method(self, 29).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICarouselPanel_30(self: COpaquePointer?, a0: Double): Int = method(self, 30).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiICarouselPanel_31(self: COpaquePointer?, a0: Double): Int = method(self, 31).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiICarouselPanel_32(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIScrollSnapPointsInfo_6_29344(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollSnapPointsInfo_7_29345(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Single: CValue<GUID> get() = guidOf(0x7bca64fdu, 0x150cu, 0x5d50u, 0xb56b9f4f474c5930uL)

private fun abiIVectorView_1_6_29346(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_29347(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_Single(ptr: COpaquePointer) : ComVector<Float>(ptr) {
    override operator fun get(index: UInt): Float = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIVectorView_1_6_29346(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_29347(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7bca64fdu, 0x150cu, 0x5d50u, 0xb56b9f4f474c5930uL)
    }
}

private fun abiIScrollSnapPointsInfo_12_29348(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class CarouselPanel(ptr: COpaquePointer) : Inspectable(ptr) {
    var canVerticallyScroll: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICarouselPanel_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICarouselPanel_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var canHorizontallyScroll: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICarouselPanel_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICarouselPanel_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    val extentWidth: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICarouselPanel_10(ptr, out.ptr))
        out.value
    }
    val extentHeight: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICarouselPanel_11(ptr, out.ptr))
        out.value
    }
    val viewportWidth: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICarouselPanel_12(ptr, out.ptr))
        out.value
    }
    val viewportHeight: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICarouselPanel_13(ptr, out.ptr))
        out.value
    }
    val horizontalOffset: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICarouselPanel_14(ptr, out.ptr))
        out.value
    }
    val verticalOffset: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICarouselPanel_15(ptr, out.ptr))
        out.value
    }
    var scrollOwner: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICarouselPanel_16(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICarouselPanel_17(ptr, value?.ptr))
        }
    fun lineUp(): Unit = memScoped {
        checkHresult(abiICarouselPanel_18(ptr))
        Unit
    }
    fun lineDown(): Unit = memScoped {
        checkHresult(abiICarouselPanel_19(ptr))
        Unit
    }
    fun lineLeft(): Unit = memScoped {
        checkHresult(abiICarouselPanel_20(ptr))
        Unit
    }
    fun lineRight(): Unit = memScoped {
        checkHresult(abiICarouselPanel_21(ptr))
        Unit
    }
    fun pageUp(): Unit = memScoped {
        checkHresult(abiICarouselPanel_22(ptr))
        Unit
    }
    fun pageDown(): Unit = memScoped {
        checkHresult(abiICarouselPanel_23(ptr))
        Unit
    }
    fun pageLeft(): Unit = memScoped {
        checkHresult(abiICarouselPanel_24(ptr))
        Unit
    }
    fun pageRight(): Unit = memScoped {
        checkHresult(abiICarouselPanel_25(ptr))
        Unit
    }
    fun mouseWheelUp(): Unit = memScoped {
        checkHresult(abiICarouselPanel_26(ptr))
        Unit
    }
    fun mouseWheelDown(): Unit = memScoped {
        checkHresult(abiICarouselPanel_27(ptr))
        Unit
    }
    fun mouseWheelLeft(): Unit = memScoped {
        checkHresult(abiICarouselPanel_28(ptr))
        Unit
    }
    fun mouseWheelRight(): Unit = memScoped {
        checkHresult(abiICarouselPanel_29(ptr))
        Unit
    }
    fun setHorizontalOffset(offset: Double): Unit = memScoped {
        checkHresult(abiICarouselPanel_30(ptr, offset))
        Unit
    }
    fun setVerticalOffset(offset: Double): Unit = memScoped {
        checkHresult(abiICarouselPanel_31(ptr, offset))
        Unit
    }
    fun makeVisible(visual: windows.ui.xaml.UIElement?, rectangle: windows.foundation.Rect): windows.foundation.Rect = memScoped {
        val s1 = allocArray<LongVar>(2)
        rectangle.write(s1)
        val out = allocArray<LongVar>(2)
        checkHresult(abiICarouselPanel_32(ptr, visual?.ptr, byValue(s1, 16L), out))
        windows.foundation.Rect.read(out)
    }
    val areHorizontalSnapPointsRegular: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIScrollSnapPointsInfo_6_29344(query(this@CarouselPanel.ptr, guidOf(0x1b5d1336u, 0xe61bu, 0x4d51u, 0xbe41fd8ddc55c58cuL)), out.ptr))
        out.value.toInt() != 0
    }
    val areVerticalSnapPointsRegular: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIScrollSnapPointsInfo_7_29345(query(this@CarouselPanel.ptr, guidOf(0x1b5d1336u, 0xe61bu, 0x4d51u, 0xbe41fd8ddc55c58cuL)), out.ptr))
        out.value.toInt() != 0
    }
    fun onHorizontalSnapPointsChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CarouselPanel.ptr, guidOf(0x1b5d1336u, 0xe61bu, 0x4d51u, 0xbe41fd8ddc55c58cuL)), 8, 9, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onVerticalSnapPointsChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CarouselPanel.ptr, guidOf(0x1b5d1336u, 0xe61bu, 0x4d51u, 0xbe41fd8ddc55c58cuL)), 10, 11, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun getIrregularSnapPoints(orientation: Int, alignment: Int): windows.ui.xaml.controls.primitives.IVectorView_Single? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScrollSnapPointsInfo_12_29348(query(this@CarouselPanel.ptr, guidOf(0x1b5d1336u, 0xe61bu, 0x4d51u, 0xbe41fd8ddc55c58cuL)), orientation, alignment, out.ptr))
        out.value?.let { windows.ui.xaml.controls.primitives.IVectorView_Single(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdeab78b2u, 0x373bu, 0x4151u, 0x8785e544d0d9362buL)
    }
}

private fun abiIColorPickerSlider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPickerSlider_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIColorPickerSliderStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ColorPickerSlider(ptr: COpaquePointer) : Inspectable(ptr) {
    var colorChannel: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIColorPickerSlider_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIColorPickerSlider_7(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94394d83u, 0xe0dfu, 0x4c5fu, 0xbbcd8155f4020440uL)
        val colorChannelProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIColorPickerSliderStatics_6(factory("Windows.UI.Xaml.Controls.Primitives.ColorPickerSlider", guidOf(0x22eafc6au, 0x9fe3u, 0x4eeeu, 0x8734a1398ec4413auL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIColorSpectrum_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorSpectrum_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIColorSpectrum_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorSpectrum_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIColorSpectrum_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorSpectrum_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIColorSpectrum_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorSpectrum_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIColorSpectrum_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorSpectrum_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIColorSpectrum_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorSpectrum_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIColorSpectrum_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorSpectrum_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIColorSpectrum_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorSpectrum_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIColorSpectrum_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorSpectrum_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIColorSpectrum_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorSpectrum_25(self: COpaquePointer?, a0: Int): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIColorSpectrumStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorSpectrumStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorSpectrumStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorSpectrumStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorSpectrumStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorSpectrumStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorSpectrumStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorSpectrumStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorSpectrumStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorSpectrumStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ColorSpectrum(ptr: COpaquePointer) : Inspectable(ptr) {
    var color: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIColorSpectrum_6(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIColorSpectrum_7(ptr, byValue(s0, 4L)))
        }
    var hsvColor: windows.foundation.numerics.Vector4
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIColorSpectrum_8(ptr, out))
        windows.foundation.numerics.Vector4.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIColorSpectrum_9(ptr, byValue(s0, 16L)))
        }
    var minHue: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIColorSpectrum_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIColorSpectrum_11(ptr, value))
        }
    var maxHue: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIColorSpectrum_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIColorSpectrum_13(ptr, value))
        }
    var minSaturation: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIColorSpectrum_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIColorSpectrum_15(ptr, value))
        }
    var maxSaturation: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIColorSpectrum_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIColorSpectrum_17(ptr, value))
        }
    var minValue: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIColorSpectrum_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIColorSpectrum_19(ptr, value))
        }
    var maxValue: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIColorSpectrum_20(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIColorSpectrum_21(ptr, value))
        }
    var shape: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIColorSpectrum_22(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIColorSpectrum_23(ptr, value))
        }
    var components: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIColorSpectrum_24(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIColorSpectrum_25(ptr, value))
        }
    fun onColorChanged(handler: (windows.ui.xaml.controls.primitives.ColorSpectrum?, windows.ui.xaml.controls.ColorChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 26, 27, delegate2(guidOf(0x650cfa09u, 0x70c2u, 0x5151u, 0xa2cd27570fb9556buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.primitives.ColorSpectrum(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.ColorChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce46f271u, 0xf509u, 0x4f98u, 0x8288e4942fb385dfuL)
        val colorProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIColorSpectrumStatics_6(factory("Windows.UI.Xaml.Controls.Primitives.ColorSpectrum", guidOf(0x906bee7cu, 0x2ceeu, 0x4e90u, 0x968bf0a5bd691b4auL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val hsvColorProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIColorSpectrumStatics_7(factory("Windows.UI.Xaml.Controls.Primitives.ColorSpectrum", guidOf(0x906bee7cu, 0x2ceeu, 0x4e90u, 0x968bf0a5bd691b4auL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val minHueProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIColorSpectrumStatics_8(factory("Windows.UI.Xaml.Controls.Primitives.ColorSpectrum", guidOf(0x906bee7cu, 0x2ceeu, 0x4e90u, 0x968bf0a5bd691b4auL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val maxHueProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIColorSpectrumStatics_9(factory("Windows.UI.Xaml.Controls.Primitives.ColorSpectrum", guidOf(0x906bee7cu, 0x2ceeu, 0x4e90u, 0x968bf0a5bd691b4auL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val minSaturationProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIColorSpectrumStatics_10(factory("Windows.UI.Xaml.Controls.Primitives.ColorSpectrum", guidOf(0x906bee7cu, 0x2ceeu, 0x4e90u, 0x968bf0a5bd691b4auL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val maxSaturationProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIColorSpectrumStatics_11(factory("Windows.UI.Xaml.Controls.Primitives.ColorSpectrum", guidOf(0x906bee7cu, 0x2ceeu, 0x4e90u, 0x968bf0a5bd691b4auL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val minValueProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIColorSpectrumStatics_12(factory("Windows.UI.Xaml.Controls.Primitives.ColorSpectrum", guidOf(0x906bee7cu, 0x2ceeu, 0x4e90u, 0x968bf0a5bd691b4auL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val maxValueProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIColorSpectrumStatics_13(factory("Windows.UI.Xaml.Controls.Primitives.ColorSpectrum", guidOf(0x906bee7cu, 0x2ceeu, 0x4e90u, 0x968bf0a5bd691b4auL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val shapeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIColorSpectrumStatics_14(factory("Windows.UI.Xaml.Controls.Primitives.ColorSpectrum", guidOf(0x906bee7cu, 0x2ceeu, 0x4e90u, 0x968bf0a5bd691b4auL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val componentsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIColorSpectrumStatics_15(factory("Windows.UI.Xaml.Controls.Primitives.ColorSpectrum", guidOf(0x906bee7cu, 0x2ceeu, 0x4e90u, 0x968bf0a5bd691b4auL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIComboBoxTemplateSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComboBoxTemplateSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComboBoxTemplateSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComboBoxTemplateSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComboBoxTemplateSettings2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ComboBoxTemplateSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val dropDownOpenedHeight: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIComboBoxTemplateSettings_6(ptr, out.ptr))
        out.value
    }
    val dropDownClosedHeight: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIComboBoxTemplateSettings_7(ptr, out.ptr))
        out.value
    }
    val dropDownOffset: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIComboBoxTemplateSettings_8(ptr, out.ptr))
        out.value
    }
    val selectedItemDirection: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIComboBoxTemplateSettings_9(ptr, out.ptr))
        out.value
    }
    val dropDownContentMinWidth: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIComboBoxTemplateSettings2_6(query(this@ComboBoxTemplateSettings.ptr, guidOf(0xe90cd7u, 0x68beu, 0x449du, 0xb5a776e26f703e9buL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x83285c4eu, 0x17f6u, 0x4aa3u, 0xb61be87c718604eauL)
    }
}

private fun abiICommandBarFlyoutCommandBar_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CommandBarFlyoutCommandBar(ptr: COpaquePointer) : Inspectable(ptr) {
    val flyoutTemplateSettings: windows.ui.xaml.controls.primitives.CommandBarFlyoutCommandBarTemplateSettings? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICommandBarFlyoutCommandBar_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.primitives.CommandBarFlyoutCommandBarTemplateSettings(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14146e7cu, 0x38c4u, 0x55c4u, 0xb706ce18f6061e7euL)
    }
}

private fun abiICommandBarFlyoutCommandBarTemplateSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarFlyoutCommandBarTemplateSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarFlyoutCommandBarTemplateSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarFlyoutCommandBarTemplateSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarFlyoutCommandBarTemplateSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarFlyoutCommandBarTemplateSettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarFlyoutCommandBarTemplateSettings_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarFlyoutCommandBarTemplateSettings_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarFlyoutCommandBarTemplateSettings_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarFlyoutCommandBarTemplateSettings_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarFlyoutCommandBarTemplateSettings_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarFlyoutCommandBarTemplateSettings_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarFlyoutCommandBarTemplateSettings_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarFlyoutCommandBarTemplateSettings_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarFlyoutCommandBarTemplateSettings_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarFlyoutCommandBarTemplateSettings_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarFlyoutCommandBarTemplateSettings_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarFlyoutCommandBarTemplateSettings_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarFlyoutCommandBarTemplateSettings_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarFlyoutCommandBarTemplateSettings_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CommandBarFlyoutCommandBarTemplateSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val openAnimationStartPosition: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarFlyoutCommandBarTemplateSettings_6(ptr, out.ptr))
        out.value
    }
    val openAnimationEndPosition: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarFlyoutCommandBarTemplateSettings_7(ptr, out.ptr))
        out.value
    }
    val closeAnimationEndPosition: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarFlyoutCommandBarTemplateSettings_8(ptr, out.ptr))
        out.value
    }
    val currentWidth: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarFlyoutCommandBarTemplateSettings_9(ptr, out.ptr))
        out.value
    }
    val expandedWidth: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarFlyoutCommandBarTemplateSettings_10(ptr, out.ptr))
        out.value
    }
    val widthExpansionDelta: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarFlyoutCommandBarTemplateSettings_11(ptr, out.ptr))
        out.value
    }
    val widthExpansionAnimationStartPosition: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarFlyoutCommandBarTemplateSettings_12(ptr, out.ptr))
        out.value
    }
    val widthExpansionAnimationEndPosition: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarFlyoutCommandBarTemplateSettings_13(ptr, out.ptr))
        out.value
    }
    val widthExpansionMoreButtonAnimationStartPosition: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarFlyoutCommandBarTemplateSettings_14(ptr, out.ptr))
        out.value
    }
    val widthExpansionMoreButtonAnimationEndPosition: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarFlyoutCommandBarTemplateSettings_15(ptr, out.ptr))
        out.value
    }
    val expandUpOverflowVerticalPosition: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarFlyoutCommandBarTemplateSettings_16(ptr, out.ptr))
        out.value
    }
    val expandDownOverflowVerticalPosition: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarFlyoutCommandBarTemplateSettings_17(ptr, out.ptr))
        out.value
    }
    val expandUpAnimationStartPosition: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarFlyoutCommandBarTemplateSettings_18(ptr, out.ptr))
        out.value
    }
    val expandUpAnimationEndPosition: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarFlyoutCommandBarTemplateSettings_19(ptr, out.ptr))
        out.value
    }
    val expandUpAnimationHoldPosition: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarFlyoutCommandBarTemplateSettings_20(ptr, out.ptr))
        out.value
    }
    val expandDownAnimationStartPosition: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarFlyoutCommandBarTemplateSettings_21(ptr, out.ptr))
        out.value
    }
    val expandDownAnimationEndPosition: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarFlyoutCommandBarTemplateSettings_22(ptr, out.ptr))
        out.value
    }
    val expandDownAnimationHoldPosition: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarFlyoutCommandBarTemplateSettings_23(ptr, out.ptr))
        out.value
    }
    val contentClipRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiICommandBarFlyoutCommandBarTemplateSettings_24(ptr, out))
        windows.foundation.Rect.read(out)
    }
    val overflowContentClipRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiICommandBarFlyoutCommandBarTemplateSettings_25(ptr, out))
        windows.foundation.Rect.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x47642c44u, 0x26ffu, 0x5d14u, 0x9cfc77dc64f3a447uL)
    }
}

private fun abiICommandBarTemplateSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarTemplateSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarTemplateSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarTemplateSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarTemplateSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarTemplateSettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarTemplateSettings_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarTemplateSettings2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarTemplateSettings3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarTemplateSettings4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarTemplateSettings4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandBarTemplateSettings4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CommandBarTemplateSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val contentHeight: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarTemplateSettings_6(ptr, out.ptr))
        out.value
    }
    val overflowContentClipRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiICommandBarTemplateSettings_7(ptr, out))
        windows.foundation.Rect.read(out)
    }
    val overflowContentMinWidth: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarTemplateSettings_8(ptr, out.ptr))
        out.value
    }
    val overflowContentMaxHeight: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarTemplateSettings_9(ptr, out.ptr))
        out.value
    }
    val overflowContentHorizontalOffset: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarTemplateSettings_10(ptr, out.ptr))
        out.value
    }
    val overflowContentHeight: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarTemplateSettings_11(ptr, out.ptr))
        out.value
    }
    val negativeOverflowContentHeight: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarTemplateSettings_12(ptr, out.ptr))
        out.value
    }
    val overflowContentMaxWidth: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarTemplateSettings2_6(query(this@CommandBarTemplateSettings.ptr, guidOf(0xfbb24f93u, 0xc2e2u, 0x4177u, 0xa2b63cd705073cf6uL)), out.ptr))
        out.value
    }
    val effectiveOverflowButtonVisibility: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICommandBarTemplateSettings3_6(query(this@CommandBarTemplateSettings.ptr, guidOf(0x3bd71ebau, 0x3403u, 0x4bfeu, 0x842d2ce8c511d245uL)), out.ptr))
        out.value
    }
    val overflowContentCompactYTranslation: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarTemplateSettings4_6(query(this@CommandBarTemplateSettings.ptr, guidOf(0xf2562dd3u, 0xaa58u, 0x59c5u, 0x853b828a19d1214euL)), out.ptr))
        out.value
    }
    val overflowContentMinimalYTranslation: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarTemplateSettings4_7(query(this@CommandBarTemplateSettings.ptr, guidOf(0xf2562dd3u, 0xaa58u, 0x59c5u, 0x853b828a19d1214euL)), out.ptr))
        out.value
    }
    val overflowContentHiddenYTranslation: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICommandBarTemplateSettings4_8(query(this@CommandBarTemplateSettings.ptr, guidOf(0xf2562dd3u, 0xaa58u, 0x59c5u, 0x853b828a19d1214euL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61c8f92cu, 0x5aau, 0x414au, 0xa2ae482c5a46c08euL)
    }
}

object ComponentResourceLocation {
    const val Application: Int = 0
    const val Nested: Int = 1
}

private fun abiIDragCompletedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragCompletedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragCompletedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DragCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val horizontalChange: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIDragCompletedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val verticalChange: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIDragCompletedEventArgs_7(ptr, out.ptr))
        out.value
    }
    val canceled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDragCompletedEventArgs_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb04f29a1u, 0xbd16u, 0x48f6u, 0xa5119c2763641331uL)
    }
}

private fun abiIDragDeltaEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragDeltaEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DragDeltaEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val horizontalChange: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIDragDeltaEventArgs_6(ptr, out.ptr))
        out.value
    }
    val verticalChange: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIDragDeltaEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c2dd73cu, 0x2806u, 0x49fcu, 0xaae96d792b572b6auL)
    }
}

private fun abiIDragStartedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragStartedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DragStartedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val horizontalOffset: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIDragStartedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val verticalOffset: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIDragStartedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f915dd0u, 0xa124u, 0x4366u, 0xbd852408214aeed4uL)
    }
}

object EdgeTransitionLocation {
    const val Left: Int = 0
    const val Top: Int = 1
    const val Right: Int = 2
    const val Bottom: Int = 3
}

private fun abiIFlyoutBase_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBase_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFlyoutBase_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBase_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFlyoutBase2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBase2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBase2_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFlyoutBase2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBase2_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFlyoutBase2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBase2_12(self: COpaquePointer?, a0: UByte): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFlyoutBase2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBase2_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFlyoutBase3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBase3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBase4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBase5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBase5_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFlyoutBase5_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBase5_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBase5_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFlyoutBase5_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBase5_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFlyoutBase6_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBase6_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFlyoutBase6_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBase6_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBase6_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBaseOverrides_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBaseOverrides4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBaseStatics5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBaseStatics5_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBaseStatics5_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBaseStatics5_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBaseStatics5_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBaseStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBaseStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBaseStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBaseStatics2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBaseStatics2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBaseStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBaseStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBaseStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFlyoutBaseStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFlyoutBaseStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBaseStatics6_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FlyoutBase(ptr: COpaquePointer) : Inspectable(ptr) {
    var placement: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFlyoutBase_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFlyoutBase_7(ptr, value))
        }
    fun onOpened(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onClosed(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onOpening(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun showAt(placementTarget: windows.ui.xaml.FrameworkElement?): Unit = memScoped {
        checkHresult(abiIFlyoutBase_14(ptr, placementTarget?.ptr))
        Unit
    }
    fun hide(): Unit = memScoped {
        checkHresult(abiIFlyoutBase_15(ptr))
        Unit
    }
    val target: windows.ui.xaml.FrameworkElement? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFlyoutBase2_6(query(this@FlyoutBase.ptr, guidOf(0xf82b435eu, 0x65b3u, 0x41c6u, 0xa9e277b67bc4c00cuL)), out.ptr))
        out.value?.let { windows.ui.xaml.FrameworkElement(it) }
    }
    var allowFocusOnInteraction: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFlyoutBase2_7(query(this@FlyoutBase.ptr, guidOf(0xf82b435eu, 0x65b3u, 0x41c6u, 0xa9e277b67bc4c00cuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIFlyoutBase2_8(query(this@FlyoutBase.ptr, guidOf(0xf82b435eu, 0x65b3u, 0x41c6u, 0xa9e277b67bc4c00cuL)), (if (value) 1 else 0).toUByte()))
        }
    var lightDismissOverlayMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFlyoutBase2_9(query(this@FlyoutBase.ptr, guidOf(0xf82b435eu, 0x65b3u, 0x41c6u, 0xa9e277b67bc4c00cuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFlyoutBase2_10(query(this@FlyoutBase.ptr, guidOf(0xf82b435eu, 0x65b3u, 0x41c6u, 0xa9e277b67bc4c00cuL)), value))
        }
    var allowFocusWhenDisabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFlyoutBase2_11(query(this@FlyoutBase.ptr, guidOf(0xf82b435eu, 0x65b3u, 0x41c6u, 0xa9e277b67bc4c00cuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIFlyoutBase2_12(query(this@FlyoutBase.ptr, guidOf(0xf82b435eu, 0x65b3u, 0x41c6u, 0xa9e277b67bc4c00cuL)), (if (value) 1 else 0).toUByte()))
        }
    var elementSoundMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFlyoutBase2_13(query(this@FlyoutBase.ptr, guidOf(0xf82b435eu, 0x65b3u, 0x41c6u, 0xa9e277b67bc4c00cuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFlyoutBase2_14(query(this@FlyoutBase.ptr, guidOf(0xf82b435eu, 0x65b3u, 0x41c6u, 0xa9e277b67bc4c00cuL)), value))
        }
    fun onClosing(handler: (windows.ui.xaml.controls.primitives.FlyoutBase?, windows.ui.xaml.controls.primitives.FlyoutBaseClosingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@FlyoutBase.ptr, guidOf(0xf82b435eu, 0x65b3u, 0x41c6u, 0xa9e277b67bc4c00cuL)), 15, 16, delegate2(guidOf(0x96e17fbcu, 0x78c7u, 0x5560u, 0xac3a587f46db70d6uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.primitives.FlyoutBase(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.primitives.FlyoutBaseClosingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var overlayInputPassThroughElement: windows.ui.xaml.DependencyObject?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFlyoutBase3_6(query(this@FlyoutBase.ptr, guidOf(0xa89c9712u, 0x48e0u, 0x4240u, 0x95b90dfd0826a8d3uL)), out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIFlyoutBase3_7(query(this@FlyoutBase.ptr, guidOf(0xa89c9712u, 0x48e0u, 0x4240u, 0x95b90dfd0826a8d3uL)), value?.ptr))
        }
    fun tryInvokeKeyboardAccelerator(args: windows.ui.xaml.input.ProcessKeyboardAcceleratorEventArgs?): Unit = memScoped {
        checkHresult(abiIFlyoutBase4_6(query(this@FlyoutBase.ptr, guidOf(0xe3897d69u, 0xa37fu, 0x4828u, 0x9b700ef67c03b5f8uL)), args?.ptr))
        Unit
    }
    var showMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFlyoutBase5_6(query(this@FlyoutBase.ptr, guidOf(0xad3ec0c7u, 0x12bbu, 0x5a73u, 0xb78e105192ca73d6uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFlyoutBase5_7(query(this@FlyoutBase.ptr, guidOf(0xad3ec0c7u, 0x12bbu, 0x5a73u, 0xb78e105192ca73d6uL)), value))
        }
    val inputDevicePrefersPrimaryCommands: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFlyoutBase5_8(query(this@FlyoutBase.ptr, guidOf(0xad3ec0c7u, 0x12bbu, 0x5a73u, 0xb78e105192ca73d6uL)), out.ptr))
        out.value.toInt() != 0
    }
    var areOpenCloseAnimationsEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFlyoutBase5_9(query(this@FlyoutBase.ptr, guidOf(0xad3ec0c7u, 0x12bbu, 0x5a73u, 0xb78e105192ca73d6uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIFlyoutBase5_10(query(this@FlyoutBase.ptr, guidOf(0xad3ec0c7u, 0x12bbu, 0x5a73u, 0xb78e105192ca73d6uL)), (if (value) 1 else 0).toUByte()))
        }
    val isOpen: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFlyoutBase5_11(query(this@FlyoutBase.ptr, guidOf(0xad3ec0c7u, 0x12bbu, 0x5a73u, 0xb78e105192ca73d6uL)), out.ptr))
        out.value.toInt() != 0
    }
    fun showAt(placementTarget: windows.ui.xaml.DependencyObject?, showOptions: windows.ui.xaml.controls.primitives.FlyoutShowOptions?): Unit = memScoped {
        checkHresult(abiIFlyoutBase5_12(query(this@FlyoutBase.ptr, guidOf(0xad3ec0c7u, 0x12bbu, 0x5a73u, 0xb78e105192ca73d6uL)), placementTarget?.ptr, showOptions?.ptr))
        Unit
    }
    var shouldConstrainToRootBounds: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFlyoutBase6_6(query(this@FlyoutBase.ptr, guidOf(0x5399de8cu, 0x6ccu, 0x5b52u, 0xb65aff9322d1c940uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIFlyoutBase6_7(query(this@FlyoutBase.ptr, guidOf(0x5399de8cu, 0x6ccu, 0x5b52u, 0xb65aff9322d1c940uL)), (if (value) 1 else 0).toUByte()))
        }
    val isConstrainedToRootBounds: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFlyoutBase6_8(query(this@FlyoutBase.ptr, guidOf(0x5399de8cu, 0x6ccu, 0x5b52u, 0xb65aff9322d1c940uL)), out.ptr))
        out.value.toInt() != 0
    }
    var xamlRoot: windows.ui.xaml.XamlRoot?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFlyoutBase6_9(query(this@FlyoutBase.ptr, guidOf(0x5399de8cu, 0x6ccu, 0x5b52u, 0xb65aff9322d1c940uL)), out.ptr))
        out.value?.let { windows.ui.xaml.XamlRoot(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIFlyoutBase6_10(query(this@FlyoutBase.ptr, guidOf(0x5399de8cu, 0x6ccu, 0x5b52u, 0xb65aff9322d1c940uL)), value?.ptr))
        }
    fun createPresenter(): windows.ui.xaml.controls.Control? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFlyoutBaseOverrides_6(query(this@FlyoutBase.ptr, guidOf(0x101dec86u, 0x6f4du, 0x45a4u, 0x9d0e3ece6f16977euL)), out.ptr))
        out.value?.let { windows.ui.xaml.controls.Control(it) }
    }
    fun onProcessKeyboardAccelerators(args: windows.ui.xaml.input.ProcessKeyboardAcceleratorEventArgs?): Unit = memScoped {
        checkHresult(abiIFlyoutBaseOverrides4_6(query(this@FlyoutBase.ptr, guidOf(0xa6bfd04du, 0x5ff3u, 0x4418u, 0xadd84042a88d2da5uL)), args?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x723eea0bu, 0xd12eu, 0x430du, 0xa9f09bb32bbf9913uL)
        val targetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFlyoutBaseStatics5_6(factory("Windows.UI.Xaml.Controls.Primitives.FlyoutBase", guidOf(0x69edb25cu, 0x992au, 0x542bu, 0xbcff2f7f855523bduL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val showModeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFlyoutBaseStatics5_7(factory("Windows.UI.Xaml.Controls.Primitives.FlyoutBase", guidOf(0x69edb25cu, 0x992au, 0x542bu, 0xbcff2f7f855523bduL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val inputDevicePrefersPrimaryCommandsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFlyoutBaseStatics5_8(factory("Windows.UI.Xaml.Controls.Primitives.FlyoutBase", guidOf(0x69edb25cu, 0x992au, 0x542bu, 0xbcff2f7f855523bduL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val areOpenCloseAnimationsEnabledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFlyoutBaseStatics5_9(factory("Windows.UI.Xaml.Controls.Primitives.FlyoutBase", guidOf(0x69edb25cu, 0x992au, 0x542bu, 0xbcff2f7f855523bduL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isOpenProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFlyoutBaseStatics5_10(factory("Windows.UI.Xaml.Controls.Primitives.FlyoutBase", guidOf(0x69edb25cu, 0x992au, 0x542bu, 0xbcff2f7f855523bduL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val overlayInputPassThroughElementProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFlyoutBaseStatics3_6(factory("Windows.UI.Xaml.Controls.Primitives.FlyoutBase", guidOf(0x7ba92e4fu, 0xdd16u, 0x4be4u, 0x99dbbd9d4406c0f8uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val allowFocusOnInteractionProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFlyoutBaseStatics2_6(factory("Windows.UI.Xaml.Controls.Primitives.FlyoutBase", guidOf(0xa8e913feu, 0x2d60u, 0x4307u, 0xaad956b450121b58uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val lightDismissOverlayModeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFlyoutBaseStatics2_7(factory("Windows.UI.Xaml.Controls.Primitives.FlyoutBase", guidOf(0xa8e913feu, 0x2d60u, 0x4307u, 0xaad956b450121b58uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val allowFocusWhenDisabledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFlyoutBaseStatics2_8(factory("Windows.UI.Xaml.Controls.Primitives.FlyoutBase", guidOf(0xa8e913feu, 0x2d60u, 0x4307u, 0xaad956b450121b58uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val elementSoundModeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFlyoutBaseStatics2_9(factory("Windows.UI.Xaml.Controls.Primitives.FlyoutBase", guidOf(0xa8e913feu, 0x2d60u, 0x4307u, 0xaad956b450121b58uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val placementProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFlyoutBaseStatics_6(factory("Windows.UI.Xaml.Controls.Primitives.FlyoutBase", guidOf(0xe2d795e3u, 0x85c0u, 0x4de2u, 0xbac15294ca011a78uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val attachedFlyoutProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFlyoutBaseStatics_7(factory("Windows.UI.Xaml.Controls.Primitives.FlyoutBase", guidOf(0xe2d795e3u, 0x85c0u, 0x4de2u, 0xbac15294ca011a78uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getAttachedFlyout(element: windows.ui.xaml.FrameworkElement?): windows.ui.xaml.controls.primitives.FlyoutBase? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFlyoutBaseStatics_8(factory("Windows.UI.Xaml.Controls.Primitives.FlyoutBase", guidOf(0xe2d795e3u, 0x85c0u, 0x4de2u, 0xbac15294ca011a78uL)), element?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.controls.primitives.FlyoutBase(it) }
        }
    
        fun setAttachedFlyout(element: windows.ui.xaml.FrameworkElement?, value0: windows.ui.xaml.controls.primitives.FlyoutBase?): Unit = memScoped {
            checkHresult(abiIFlyoutBaseStatics_9(factory("Windows.UI.Xaml.Controls.Primitives.FlyoutBase", guidOf(0xe2d795e3u, 0x85c0u, 0x4de2u, 0xbac15294ca011a78uL)), element?.ptr, value0?.ptr))
            Unit
        }
    
        fun showAttachedFlyout(flyoutOwner: windows.ui.xaml.FrameworkElement?): Unit = memScoped {
            checkHresult(abiIFlyoutBaseStatics_10(factory("Windows.UI.Xaml.Controls.Primitives.FlyoutBase", guidOf(0xe2d795e3u, 0x85c0u, 0x4de2u, 0xbac15294ca011a78uL)), flyoutOwner?.ptr))
            Unit
        }
    
        val shouldConstrainToRootBoundsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFlyoutBaseStatics6_6(factory("Windows.UI.Xaml.Controls.Primitives.FlyoutBase", guidOf(0x96d49254u, 0xc91bu, 0x5246u, 0x8b39afc2a2c50cf8uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIFlyoutBaseClosingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutBaseClosingEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class FlyoutBaseClosingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var cancel: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFlyoutBaseClosingEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIFlyoutBaseClosingEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd075852du, 0xb09au, 0x4fd1u, 0xb005db2ba01206fbuL)
    }
}

object FlyoutPlacementMode {
    const val Top: Int = 0
    const val Bottom: Int = 1
    const val Left: Int = 2
    const val Right: Int = 3
    const val Full: Int = 4
    const val TopEdgeAlignedLeft: Int = 5
    const val TopEdgeAlignedRight: Int = 6
    const val BottomEdgeAlignedLeft: Int = 7
    const val BottomEdgeAlignedRight: Int = 8
    const val LeftEdgeAlignedTop: Int = 9
    const val LeftEdgeAlignedBottom: Int = 10
    const val RightEdgeAlignedTop: Int = 11
    const val RightEdgeAlignedBottom: Int = 12
    const val Auto: Int = 13
}

object FlyoutShowMode {
    const val Auto: Int = 0
    const val Standard: Int = 1
    const val Transient: Int = 2
    const val TransientWithDismissOnPointerMoveAway: Int = 3
}

val IID_IReference_Point: CValue<GUID> get() = guidOf(0x84f14c22u, 0xa00au, 0x5272u, 0x8d3d82112e66df00uL)

private fun abiIReference_1_6_29475(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Point(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_29475(ptr, out))
        windows.foundation.Point.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84f14c22u, 0xa00au, 0x5272u, 0x8d3d82112e66df00uL)
    }
}

private fun abiIFlyoutShowOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutShowOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Rect: CValue<GUID> get() = guidOf(0x80423f11u, 0x54fu, 0x5eacu, 0xafd363b6ce15e77buL)

class IReference_Rect(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIReference_1_6_29475(ptr, out))
        windows.foundation.Rect.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80423f11u, 0x54fu, 0x5eacu, 0xafd363b6ce15e77buL)
    }
}

private fun abiIFlyoutShowOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutShowOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutShowOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutShowOptions_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFlyoutShowOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlyoutShowOptions_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class FlyoutShowOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    var position: windows.ui.xaml.controls.primitives.IReference_Point?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFlyoutShowOptions_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.primitives.IReference_Point(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x84f14c22u, 0xa00au, 0x5272u, 0x8d3d82112e66df00uL)) }
            checkHresult(abiIFlyoutShowOptions_7(ptr, q0))
        }
    var exclusionRect: windows.ui.xaml.controls.primitives.IReference_Rect?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFlyoutShowOptions_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.primitives.IReference_Rect(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x80423f11u, 0x54fu, 0x5eacu, 0xafd363b6ce15e77buL)) }
            checkHresult(abiIFlyoutShowOptions_9(ptr, q0))
        }
    var showMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFlyoutShowOptions_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFlyoutShowOptions_11(ptr, value))
        }
    var placement: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFlyoutShowOptions_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFlyoutShowOptions_13(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x57d693adu, 0xc74u, 0x54ddu, 0xb1101ee43fabadd9uL)
    }
}

object GeneratorDirection {
    const val Forward: Int = 0
    const val Backward: Int = 1
}

data class GeneratorPosition(val index: Int, val offset: Int) {
    fun write(memory: COpaquePointer) {
        fieldAt<IntVar>(memory, 0L).value = index
        fieldAt<IntVar>(memory, 4L).value = offset
    }

    companion object {
        fun read(memory: COpaquePointer): GeneratorPosition = GeneratorPosition(fieldAt<IntVar>(memory, 0L).value, fieldAt<IntVar>(memory, 4L).value)
    }
}

private fun abiIGeneratorPositionHelperStatics_6(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class GeneratorPositionHelper(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd40318du, 0x7745u, 0x40d9u, 0xab9dabbda4a7ffeauL)
        fun fromIndexAndOffset(index: Int, offset: Int): windows.ui.xaml.controls.primitives.GeneratorPosition = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIGeneratorPositionHelperStatics_6(factory("Windows.UI.Xaml.Controls.Primitives.GeneratorPositionHelper", guidOf(0xad4095cdu, 0x60ecu, 0x4588u, 0x8d6039d29097a4dfuL)), index, offset, out))
            windows.ui.xaml.controls.primitives.GeneratorPosition.read(out)
        }
    
    }
}

private fun abiIGridViewItemPresenter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGridViewItemPresenter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_33(self: COpaquePointer?, a0: Long): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIGridViewItemPresenter_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_35(self: COpaquePointer?, a0: Double): Int = method(self, 35).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIGridViewItemPresenter_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_37(self: COpaquePointer?, a0: Double): Int = method(self, 37).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIGridViewItemPresenter_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_39(self: COpaquePointer?, a0: Double): Int = method(self, 39).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIGridViewItemPresenter_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_41(self: COpaquePointer?, a0: Int): Int = method(self, 41).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGridViewItemPresenter_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_43(self: COpaquePointer?, a0: Int): Int = method(self, 43).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGridViewItemPresenter_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_45(self: COpaquePointer?, a0: Long): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIGridViewItemPresenter_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_47(self: COpaquePointer?, a0: Long): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIGridViewItemPresenter_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenter_49(self: COpaquePointer?, a0: Long): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIGridViewItemPresenterStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenterStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenterStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenterStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenterStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenterStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenterStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenterStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenterStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenterStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenterStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenterStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenterStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenterStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenterStatics_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenterStatics_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenterStatics_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenterStatics_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenterStatics_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenterStatics_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenterStatics_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridViewItemPresenterStatics_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GridViewItemPresenter(ptr: COpaquePointer) : Inspectable(ptr) {
    var selectionCheckMarkVisualEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGridViewItemPresenter_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIGridViewItemPresenter_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var checkHintBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGridViewItemPresenter_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIGridViewItemPresenter_9(ptr, value?.ptr))
        }
    var checkSelectingBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGridViewItemPresenter_10(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIGridViewItemPresenter_11(ptr, value?.ptr))
        }
    var checkBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGridViewItemPresenter_12(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIGridViewItemPresenter_13(ptr, value?.ptr))
        }
    var dragBackground: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGridViewItemPresenter_14(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIGridViewItemPresenter_15(ptr, value?.ptr))
        }
    var dragForeground: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGridViewItemPresenter_16(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIGridViewItemPresenter_17(ptr, value?.ptr))
        }
    var focusBorderBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGridViewItemPresenter_18(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIGridViewItemPresenter_19(ptr, value?.ptr))
        }
    var placeholderBackground: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGridViewItemPresenter_20(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIGridViewItemPresenter_21(ptr, value?.ptr))
        }
    var pointerOverBackground: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGridViewItemPresenter_22(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIGridViewItemPresenter_23(ptr, value?.ptr))
        }
    var selectedBackground: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGridViewItemPresenter_24(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIGridViewItemPresenter_25(ptr, value?.ptr))
        }
    var selectedForeground: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGridViewItemPresenter_26(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIGridViewItemPresenter_27(ptr, value?.ptr))
        }
    var selectedPointerOverBackground: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGridViewItemPresenter_28(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIGridViewItemPresenter_29(ptr, value?.ptr))
        }
    var selectedPointerOverBorderBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGridViewItemPresenter_30(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIGridViewItemPresenter_31(ptr, value?.ptr))
        }
    var selectedBorderThickness: windows.ui.xaml.Thickness
        get() = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIGridViewItemPresenter_32(ptr, out))
        windows.ui.xaml.Thickness.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(4)
            value.write(s0)
            checkHresult(abiIGridViewItemPresenter_33(ptr, byValue(s0, 32L)))
        }
    var disabledOpacity: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIGridViewItemPresenter_34(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGridViewItemPresenter_35(ptr, value))
        }
    var dragOpacity: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIGridViewItemPresenter_36(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGridViewItemPresenter_37(ptr, value))
        }
    var reorderHintOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIGridViewItemPresenter_38(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGridViewItemPresenter_39(ptr, value))
        }
    var gridViewItemPresenterHorizontalContentAlignment: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGridViewItemPresenter_40(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGridViewItemPresenter_41(ptr, value))
        }
    var gridViewItemPresenterVerticalContentAlignment: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGridViewItemPresenter_42(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGridViewItemPresenter_43(ptr, value))
        }
    var gridViewItemPresenterPadding: windows.ui.xaml.Thickness
        get() = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIGridViewItemPresenter_44(ptr, out))
        windows.ui.xaml.Thickness.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(4)
            value.write(s0)
            checkHresult(abiIGridViewItemPresenter_45(ptr, byValue(s0, 32L)))
        }
    var pointerOverBackgroundMargin: windows.ui.xaml.Thickness
        get() = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIGridViewItemPresenter_46(ptr, out))
        windows.ui.xaml.Thickness.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(4)
            value.write(s0)
            checkHresult(abiIGridViewItemPresenter_47(ptr, byValue(s0, 32L)))
        }
    var contentMargin: windows.ui.xaml.Thickness
        get() = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIGridViewItemPresenter_48(ptr, out))
        windows.ui.xaml.Thickness.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(4)
            value.write(s0)
            checkHresult(abiIGridViewItemPresenter_49(ptr, byValue(s0, 32L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x214f9010u, 0x56e2u, 0x4821u, 0x8a1c2305709af94buL)
        val selectionCheckMarkVisualEnabledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridViewItemPresenterStatics_6(factory("Windows.UI.Xaml.Controls.Primitives.GridViewItemPresenter", guidOf(0xe958f8c4u, 0x277eu, 0x4a72u, 0xa01e9e1688980178uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val checkHintBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridViewItemPresenterStatics_7(factory("Windows.UI.Xaml.Controls.Primitives.GridViewItemPresenter", guidOf(0xe958f8c4u, 0x277eu, 0x4a72u, 0xa01e9e1688980178uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val checkSelectingBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridViewItemPresenterStatics_8(factory("Windows.UI.Xaml.Controls.Primitives.GridViewItemPresenter", guidOf(0xe958f8c4u, 0x277eu, 0x4a72u, 0xa01e9e1688980178uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val checkBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridViewItemPresenterStatics_9(factory("Windows.UI.Xaml.Controls.Primitives.GridViewItemPresenter", guidOf(0xe958f8c4u, 0x277eu, 0x4a72u, 0xa01e9e1688980178uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val dragBackgroundProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridViewItemPresenterStatics_10(factory("Windows.UI.Xaml.Controls.Primitives.GridViewItemPresenter", guidOf(0xe958f8c4u, 0x277eu, 0x4a72u, 0xa01e9e1688980178uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val dragForegroundProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridViewItemPresenterStatics_11(factory("Windows.UI.Xaml.Controls.Primitives.GridViewItemPresenter", guidOf(0xe958f8c4u, 0x277eu, 0x4a72u, 0xa01e9e1688980178uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val focusBorderBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridViewItemPresenterStatics_12(factory("Windows.UI.Xaml.Controls.Primitives.GridViewItemPresenter", guidOf(0xe958f8c4u, 0x277eu, 0x4a72u, 0xa01e9e1688980178uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val placeholderBackgroundProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridViewItemPresenterStatics_13(factory("Windows.UI.Xaml.Controls.Primitives.GridViewItemPresenter", guidOf(0xe958f8c4u, 0x277eu, 0x4a72u, 0xa01e9e1688980178uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val pointerOverBackgroundProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridViewItemPresenterStatics_14(factory("Windows.UI.Xaml.Controls.Primitives.GridViewItemPresenter", guidOf(0xe958f8c4u, 0x277eu, 0x4a72u, 0xa01e9e1688980178uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectedBackgroundProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridViewItemPresenterStatics_15(factory("Windows.UI.Xaml.Controls.Primitives.GridViewItemPresenter", guidOf(0xe958f8c4u, 0x277eu, 0x4a72u, 0xa01e9e1688980178uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectedForegroundProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridViewItemPresenterStatics_16(factory("Windows.UI.Xaml.Controls.Primitives.GridViewItemPresenter", guidOf(0xe958f8c4u, 0x277eu, 0x4a72u, 0xa01e9e1688980178uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectedPointerOverBackgroundProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridViewItemPresenterStatics_17(factory("Windows.UI.Xaml.Controls.Primitives.GridViewItemPresenter", guidOf(0xe958f8c4u, 0x277eu, 0x4a72u, 0xa01e9e1688980178uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectedPointerOverBorderBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridViewItemPresenterStatics_18(factory("Windows.UI.Xaml.Controls.Primitives.GridViewItemPresenter", guidOf(0xe958f8c4u, 0x277eu, 0x4a72u, 0xa01e9e1688980178uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectedBorderThicknessProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridViewItemPresenterStatics_19(factory("Windows.UI.Xaml.Controls.Primitives.GridViewItemPresenter", guidOf(0xe958f8c4u, 0x277eu, 0x4a72u, 0xa01e9e1688980178uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val disabledOpacityProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridViewItemPresenterStatics_20(factory("Windows.UI.Xaml.Controls.Primitives.GridViewItemPresenter", guidOf(0xe958f8c4u, 0x277eu, 0x4a72u, 0xa01e9e1688980178uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val dragOpacityProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridViewItemPresenterStatics_21(factory("Windows.UI.Xaml.Controls.Primitives.GridViewItemPresenter", guidOf(0xe958f8c4u, 0x277eu, 0x4a72u, 0xa01e9e1688980178uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val reorderHintOffsetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridViewItemPresenterStatics_22(factory("Windows.UI.Xaml.Controls.Primitives.GridViewItemPresenter", guidOf(0xe958f8c4u, 0x277eu, 0x4a72u, 0xa01e9e1688980178uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val gridViewItemPresenterHorizontalContentAlignmentProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridViewItemPresenterStatics_23(factory("Windows.UI.Xaml.Controls.Primitives.GridViewItemPresenter", guidOf(0xe958f8c4u, 0x277eu, 0x4a72u, 0xa01e9e1688980178uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val gridViewItemPresenterVerticalContentAlignmentProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridViewItemPresenterStatics_24(factory("Windows.UI.Xaml.Controls.Primitives.GridViewItemPresenter", guidOf(0xe958f8c4u, 0x277eu, 0x4a72u, 0xa01e9e1688980178uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val gridViewItemPresenterPaddingProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridViewItemPresenterStatics_25(factory("Windows.UI.Xaml.Controls.Primitives.GridViewItemPresenter", guidOf(0xe958f8c4u, 0x277eu, 0x4a72u, 0xa01e9e1688980178uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val pointerOverBackgroundMarginProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridViewItemPresenterStatics_26(factory("Windows.UI.Xaml.Controls.Primitives.GridViewItemPresenter", guidOf(0xe958f8c4u, 0x277eu, 0x4a72u, 0xa01e9e1688980178uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val contentMarginProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridViewItemPresenterStatics_27(factory("Windows.UI.Xaml.Controls.Primitives.GridViewItemPresenter", guidOf(0xe958f8c4u, 0x277eu, 0x4a72u, 0xa01e9e1688980178uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIGridViewItemTemplateSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GridViewItemTemplateSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val dragItemsCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGridViewItemTemplateSettings_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e30baafu, 0x165du, 0x4267u, 0xa45e1a43a75706acuL)
    }
}

object GroupHeaderPlacement {
    const val Top: Int = 0
    const val Left: Int = 1
}

class IScrollSnapPointsInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val areHorizontalSnapPointsRegular: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIScrollSnapPointsInfo_6_29344(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val areVerticalSnapPointsRegular: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIScrollSnapPointsInfo_7_29345(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun onHorizontalSnapPointsChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onVerticalSnapPointsChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun getIrregularSnapPoints(orientation: Int, alignment: Int): windows.ui.xaml.controls.primitives.IVectorView_Single? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScrollSnapPointsInfo_12_29348(ptr, orientation, alignment, out.ptr))
        out.value?.let { windows.ui.xaml.controls.primitives.IVectorView_Single(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b5d1336u, 0xe61bu, 0x4d51u, 0xbe41fd8ddc55c58cuL)
    }
}

private fun abiIItemsChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIItemsChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIItemsChangedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIItemsChangedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIItemsChangedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ItemsChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val action: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIItemsChangedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val position: windows.ui.xaml.controls.primitives.GeneratorPosition get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIItemsChangedEventArgs_7(ptr, out))
        windows.ui.xaml.controls.primitives.GeneratorPosition.read(out)
    }
    val oldPosition: windows.ui.xaml.controls.primitives.GeneratorPosition get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIItemsChangedEventArgs_8(ptr, out))
        windows.ui.xaml.controls.primitives.GeneratorPosition.read(out)
    }
    val itemCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIItemsChangedEventArgs_9(ptr, out.ptr))
        out.value
    }
    val itemUICount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIItemsChangedEventArgs_10(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8b45568u, 0x7d10u, 0x421eu, 0xbe2981839a91de20uL)
    }
}

private fun abiIJumpListItemBackgroundConverter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJumpListItemBackgroundConverter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJumpListItemBackgroundConverter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJumpListItemBackgroundConverter_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJumpListItemBackgroundConverterStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJumpListItemBackgroundConverterStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class JumpListItemBackgroundConverter(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Primitives.JumpListItemBackgroundConverter"))
    var enabled: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJumpListItemBackgroundConverter_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIJumpListItemBackgroundConverter_7(ptr, value?.ptr))
        }
    var disabled: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJumpListItemBackgroundConverter_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIJumpListItemBackgroundConverter_9(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81177858u, 0xd224u, 0x410cu, 0xb16cc5b6bb6188b2uL)
        val enabledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIJumpListItemBackgroundConverterStatics_6(factory("Windows.UI.Xaml.Controls.Primitives.JumpListItemBackgroundConverter", guidOf(0x20e7c3ddu, 0x6f27u, 0x4808u, 0xb0be83e0e9b5cc45uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val disabledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIJumpListItemBackgroundConverterStatics_7(factory("Windows.UI.Xaml.Controls.Primitives.JumpListItemBackgroundConverter", guidOf(0x20e7c3ddu, 0x6f27u, 0x4808u, 0xb0be83e0e9b5cc45uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIJumpListItemForegroundConverter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJumpListItemForegroundConverter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJumpListItemForegroundConverter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJumpListItemForegroundConverter_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJumpListItemForegroundConverterStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJumpListItemForegroundConverterStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class JumpListItemForegroundConverter(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Primitives.JumpListItemForegroundConverter"))
    var enabled: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJumpListItemForegroundConverter_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIJumpListItemForegroundConverter_7(ptr, value?.ptr))
        }
    var disabled: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJumpListItemForegroundConverter_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIJumpListItemForegroundConverter_9(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1590ed38u, 0xc504u, 0x4796u, 0xa63a5bfc9eefaae8uL)
        val enabledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIJumpListItemForegroundConverterStatics_6(factory("Windows.UI.Xaml.Controls.Primitives.JumpListItemForegroundConverter", guidOf(0x474e7352u, 0x210cu, 0x4673u, 0xac6a413f0e2c7750uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val disabledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIJumpListItemForegroundConverterStatics_7(factory("Windows.UI.Xaml.Controls.Primitives.JumpListItemForegroundConverter", guidOf(0x474e7352u, 0x210cu, 0x4673u, 0xac6a413f0e2c7750uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiILayoutInformationStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILayoutInformationStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILayoutInformationStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class LayoutInformation(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5384c9bu, 0xc8cfu, 0x41b3u, 0xbf1618c8420e72c9uL)
        fun getLayoutExceptionElement(dispatcher: Inspectable?): windows.ui.xaml.UIElement? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILayoutInformationStatics_6(factory("Windows.UI.Xaml.Controls.Primitives.LayoutInformation", guidOf(0xcf06cf99u, 0x58e9u, 0x4682u, 0x832650caab65ed7cuL)), dispatcher?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.UIElement(it) }
        }
    
        fun getLayoutSlot(element: windows.ui.xaml.FrameworkElement?): windows.foundation.Rect = memScoped {
            val out = allocArray<LongVar>(2)
            checkHresult(abiILayoutInformationStatics_7(factory("Windows.UI.Xaml.Controls.Primitives.LayoutInformation", guidOf(0xcf06cf99u, 0x58e9u, 0x4682u, 0x832650caab65ed7cuL)), element?.ptr, out))
            windows.foundation.Rect.read(out)
        }
    
        fun getAvailableSize(element: windows.ui.xaml.UIElement?): windows.foundation.Size = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiILayoutInformationStatics2_6(factory("Windows.UI.Xaml.Controls.Primitives.LayoutInformation", guidOf(0x760315b5u, 0x6d4eu, 0x4939u, 0xac61639863cea36buL)), element?.ptr, out))
            windows.foundation.Size.read(out)
        }
    
    }
}

private fun abiIListViewItemPresenter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIListViewItemPresenter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_33(self: COpaquePointer?, a0: Long): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIListViewItemPresenter_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_35(self: COpaquePointer?, a0: Double): Int = method(self, 35).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIListViewItemPresenter_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_37(self: COpaquePointer?, a0: Double): Int = method(self, 37).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIListViewItemPresenter_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_39(self: COpaquePointer?, a0: Double): Int = method(self, 39).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIListViewItemPresenter_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_41(self: COpaquePointer?, a0: Int): Int = method(self, 41).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIListViewItemPresenter_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_43(self: COpaquePointer?, a0: Int): Int = method(self, 43).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIListViewItemPresenter_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_45(self: COpaquePointer?, a0: Long): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIListViewItemPresenter_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_47(self: COpaquePointer?, a0: Long): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIListViewItemPresenter_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter_49(self: COpaquePointer?, a0: Long): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIListViewItemPresenter2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter2_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIListViewItemPresenter2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter2_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter3_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter3_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIListViewItemPresenter3_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter3_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIListViewItemPresenter4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_35(self: COpaquePointer?, a0: Long): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIListViewItemPresenter4_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_37(self: COpaquePointer?, a0: Long): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIListViewItemPresenter4_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_39(self: COpaquePointer?, a0: UByte): Int = method(self, 39).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIListViewItemPresenter4_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_41(self: COpaquePointer?, a0: Int): Int = method(self, 41).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIListViewItemPresenter4_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_54(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_56(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_58(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenter4_59(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics4_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics4_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics4_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics4_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics4_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics4_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics4_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics4_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics4_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics4_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics4_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics4_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics4_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics4_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics4_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics4_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics4_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics4_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics4_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics4_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics4_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics4_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics4_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics4_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListViewItemPresenterStatics_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ListViewItemPresenter(ptr: COpaquePointer) : Inspectable(ptr) {
    var selectionCheckMarkVisualEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIListViewItemPresenter_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var checkHintBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter_9(ptr, value?.ptr))
        }
    var checkSelectingBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter_10(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter_11(ptr, value?.ptr))
        }
    var checkBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter_12(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter_13(ptr, value?.ptr))
        }
    var dragBackground: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter_14(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter_15(ptr, value?.ptr))
        }
    var dragForeground: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter_16(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter_17(ptr, value?.ptr))
        }
    var focusBorderBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter_18(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter_19(ptr, value?.ptr))
        }
    var placeholderBackground: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter_20(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter_21(ptr, value?.ptr))
        }
    var pointerOverBackground: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter_22(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter_23(ptr, value?.ptr))
        }
    var selectedBackground: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter_24(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter_25(ptr, value?.ptr))
        }
    var selectedForeground: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter_26(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter_27(ptr, value?.ptr))
        }
    var selectedPointerOverBackground: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter_28(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter_29(ptr, value?.ptr))
        }
    var selectedPointerOverBorderBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter_30(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter_31(ptr, value?.ptr))
        }
    var selectedBorderThickness: windows.ui.xaml.Thickness
        get() = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIListViewItemPresenter_32(ptr, out))
        windows.ui.xaml.Thickness.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(4)
            value.write(s0)
            checkHresult(abiIListViewItemPresenter_33(ptr, byValue(s0, 32L)))
        }
    var disabledOpacity: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIListViewItemPresenter_34(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter_35(ptr, value))
        }
    var dragOpacity: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIListViewItemPresenter_36(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter_37(ptr, value))
        }
    var reorderHintOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIListViewItemPresenter_38(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter_39(ptr, value))
        }
    var listViewItemPresenterHorizontalContentAlignment: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIListViewItemPresenter_40(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter_41(ptr, value))
        }
    var listViewItemPresenterVerticalContentAlignment: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIListViewItemPresenter_42(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter_43(ptr, value))
        }
    var listViewItemPresenterPadding: windows.ui.xaml.Thickness
        get() = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIListViewItemPresenter_44(ptr, out))
        windows.ui.xaml.Thickness.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(4)
            value.write(s0)
            checkHresult(abiIListViewItemPresenter_45(ptr, byValue(s0, 32L)))
        }
    var pointerOverBackgroundMargin: windows.ui.xaml.Thickness
        get() = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIListViewItemPresenter_46(ptr, out))
        windows.ui.xaml.Thickness.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(4)
            value.write(s0)
            checkHresult(abiIListViewItemPresenter_47(ptr, byValue(s0, 32L)))
        }
    var contentMargin: windows.ui.xaml.Thickness
        get() = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIListViewItemPresenter_48(ptr, out))
        windows.ui.xaml.Thickness.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(4)
            value.write(s0)
            checkHresult(abiIListViewItemPresenter_49(ptr, byValue(s0, 32L)))
        }
    var selectedPressedBackground: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter2_6(query(this@ListViewItemPresenter.ptr, guidOf(0xf5dc5496u, 0xe122u, 0x4c57u, 0xa625ac4b08fb2d4cuL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter2_7(query(this@ListViewItemPresenter.ptr, guidOf(0xf5dc5496u, 0xe122u, 0x4c57u, 0xa625ac4b08fb2d4cuL)), value?.ptr))
        }
    var pressedBackground: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter2_8(query(this@ListViewItemPresenter.ptr, guidOf(0xf5dc5496u, 0xe122u, 0x4c57u, 0xa625ac4b08fb2d4cuL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter2_9(query(this@ListViewItemPresenter.ptr, guidOf(0xf5dc5496u, 0xe122u, 0x4c57u, 0xa625ac4b08fb2d4cuL)), value?.ptr))
        }
    var checkBoxBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter2_10(query(this@ListViewItemPresenter.ptr, guidOf(0xf5dc5496u, 0xe122u, 0x4c57u, 0xa625ac4b08fb2d4cuL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter2_11(query(this@ListViewItemPresenter.ptr, guidOf(0xf5dc5496u, 0xe122u, 0x4c57u, 0xa625ac4b08fb2d4cuL)), value?.ptr))
        }
    var focusSecondaryBorderBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter2_12(query(this@ListViewItemPresenter.ptr, guidOf(0xf5dc5496u, 0xe122u, 0x4c57u, 0xa625ac4b08fb2d4cuL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter2_13(query(this@ListViewItemPresenter.ptr, guidOf(0xf5dc5496u, 0xe122u, 0x4c57u, 0xa625ac4b08fb2d4cuL)), value?.ptr))
        }
    var checkMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIListViewItemPresenter2_14(query(this@ListViewItemPresenter.ptr, guidOf(0xf5dc5496u, 0xe122u, 0x4c57u, 0xa625ac4b08fb2d4cuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter2_15(query(this@ListViewItemPresenter.ptr, guidOf(0xf5dc5496u, 0xe122u, 0x4c57u, 0xa625ac4b08fb2d4cuL)), value))
        }
    var pointerOverForeground: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter2_16(query(this@ListViewItemPresenter.ptr, guidOf(0xf5dc5496u, 0xe122u, 0x4c57u, 0xa625ac4b08fb2d4cuL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter2_17(query(this@ListViewItemPresenter.ptr, guidOf(0xf5dc5496u, 0xe122u, 0x4c57u, 0xa625ac4b08fb2d4cuL)), value?.ptr))
        }
    var revealBackground: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter3_6(query(this@ListViewItemPresenter.ptr, guidOf(0x36620013u, 0x390u, 0x4e30u, 0xad978744404f7010uL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter3_7(query(this@ListViewItemPresenter.ptr, guidOf(0x36620013u, 0x390u, 0x4e30u, 0xad978744404f7010uL)), value?.ptr))
        }
    var revealBorderBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter3_8(query(this@ListViewItemPresenter.ptr, guidOf(0x36620013u, 0x390u, 0x4e30u, 0xad978744404f7010uL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter3_9(query(this@ListViewItemPresenter.ptr, guidOf(0x36620013u, 0x390u, 0x4e30u, 0xad978744404f7010uL)), value?.ptr))
        }
    var revealBorderThickness: windows.ui.xaml.Thickness
        get() = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIListViewItemPresenter3_10(query(this@ListViewItemPresenter.ptr, guidOf(0x36620013u, 0x390u, 0x4e30u, 0xad978744404f7010uL)), out))
        windows.ui.xaml.Thickness.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(4)
            value.write(s0)
            checkHresult(abiIListViewItemPresenter3_11(query(this@ListViewItemPresenter.ptr, guidOf(0x36620013u, 0x390u, 0x4e30u, 0xad978744404f7010uL)), byValue(s0, 32L)))
        }
    var revealBackgroundShowsAboveContent: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIListViewItemPresenter3_12(query(this@ListViewItemPresenter.ptr, guidOf(0x36620013u, 0x390u, 0x4e30u, 0xad978744404f7010uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter3_13(query(this@ListViewItemPresenter.ptr, guidOf(0x36620013u, 0x390u, 0x4e30u, 0xad978744404f7010uL)), (if (value) 1 else 0).toUByte()))
        }
    var selectedDisabledBackground: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter4_6(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter4_7(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), value?.ptr))
        }
    var checkPressedBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter4_8(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter4_9(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), value?.ptr))
        }
    var checkDisabledBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter4_10(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter4_11(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), value?.ptr))
        }
    var checkBoxPointerOverBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter4_12(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter4_13(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), value?.ptr))
        }
    var checkBoxPressedBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter4_14(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter4_15(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), value?.ptr))
        }
    var checkBoxDisabledBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter4_16(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter4_17(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), value?.ptr))
        }
    var checkBoxSelectedBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter4_18(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter4_19(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), value?.ptr))
        }
    var checkBoxSelectedPointerOverBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter4_20(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter4_21(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), value?.ptr))
        }
    var checkBoxSelectedPressedBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter4_22(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter4_23(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), value?.ptr))
        }
    var checkBoxSelectedDisabledBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter4_24(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter4_25(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), value?.ptr))
        }
    var checkBoxBorderBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter4_26(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter4_27(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), value?.ptr))
        }
    var checkBoxPointerOverBorderBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter4_28(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter4_29(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), value?.ptr))
        }
    var checkBoxPressedBorderBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter4_30(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter4_31(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), value?.ptr))
        }
    var checkBoxDisabledBorderBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter4_32(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter4_33(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), value?.ptr))
        }
    var checkBoxCornerRadius: windows.ui.xaml.CornerRadius
        get() = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIListViewItemPresenter4_34(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), out))
        windows.ui.xaml.CornerRadius.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(4)
            value.write(s0)
            checkHresult(abiIListViewItemPresenter4_35(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), byValue(s0, 32L)))
        }
    var selectionIndicatorCornerRadius: windows.ui.xaml.CornerRadius
        get() = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIListViewItemPresenter4_36(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), out))
        windows.ui.xaml.CornerRadius.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(4)
            value.write(s0)
            checkHresult(abiIListViewItemPresenter4_37(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), byValue(s0, 32L)))
        }
    var selectionIndicatorVisualEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIListViewItemPresenter4_38(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter4_39(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), (if (value) 1 else 0).toUByte()))
        }
    var selectionIndicatorMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIListViewItemPresenter4_40(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter4_41(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), value))
        }
    var selectionIndicatorBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter4_42(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter4_43(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), value?.ptr))
        }
    var selectionIndicatorPointerOverBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter4_44(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter4_45(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), value?.ptr))
        }
    var selectionIndicatorPressedBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter4_46(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter4_47(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), value?.ptr))
        }
    var selectionIndicatorDisabledBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter4_48(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter4_49(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), value?.ptr))
        }
    var selectedBorderBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter4_50(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter4_51(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), value?.ptr))
        }
    var selectedPressedBorderBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter4_52(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter4_53(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), value?.ptr))
        }
    var selectedDisabledBorderBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter4_54(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter4_55(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), value?.ptr))
        }
    var selectedInnerBorderBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter4_56(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter4_57(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), value?.ptr))
        }
    var pointerOverBorderBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListViewItemPresenter4_58(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIListViewItemPresenter4_59(query(this@ListViewItemPresenter.ptr, guidOf(0xda600ac1u, 0xadeau, 0x5940u, 0xa18f57582f96d99auL)), value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc8946bdu, 0xa3a2u, 0x4969u, 0x817425b5d3c28033uL)
        val revealBackgroundProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics3_6(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0xc3d3d11eu, 0xfa26u, 0x4ce7u, 0xa4edff948f01b7c0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val revealBorderBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics3_7(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0xc3d3d11eu, 0xfa26u, 0x4ce7u, 0xa4edff948f01b7c0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val revealBorderThicknessProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics3_8(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0xc3d3d11eu, 0xfa26u, 0x4ce7u, 0xa4edff948f01b7c0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val revealBackgroundShowsAboveContentProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics3_9(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0xc3d3d11eu, 0xfa26u, 0x4ce7u, 0xa4edff948f01b7c0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectedDisabledBackgroundProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics4_6(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x3917159eu, 0x74a1u, 0x5e7eu, 0xa743e45be9fb919buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val checkPressedBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics4_7(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x3917159eu, 0x74a1u, 0x5e7eu, 0xa743e45be9fb919buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val checkDisabledBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics4_8(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x3917159eu, 0x74a1u, 0x5e7eu, 0xa743e45be9fb919buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val checkBoxPointerOverBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics4_9(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x3917159eu, 0x74a1u, 0x5e7eu, 0xa743e45be9fb919buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val checkBoxPressedBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics4_10(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x3917159eu, 0x74a1u, 0x5e7eu, 0xa743e45be9fb919buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val checkBoxDisabledBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics4_11(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x3917159eu, 0x74a1u, 0x5e7eu, 0xa743e45be9fb919buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val checkBoxSelectedBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics4_12(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x3917159eu, 0x74a1u, 0x5e7eu, 0xa743e45be9fb919buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val checkBoxSelectedPointerOverBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics4_13(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x3917159eu, 0x74a1u, 0x5e7eu, 0xa743e45be9fb919buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val checkBoxSelectedPressedBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics4_14(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x3917159eu, 0x74a1u, 0x5e7eu, 0xa743e45be9fb919buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val checkBoxSelectedDisabledBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics4_15(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x3917159eu, 0x74a1u, 0x5e7eu, 0xa743e45be9fb919buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val checkBoxBorderBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics4_16(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x3917159eu, 0x74a1u, 0x5e7eu, 0xa743e45be9fb919buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val checkBoxPointerOverBorderBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics4_17(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x3917159eu, 0x74a1u, 0x5e7eu, 0xa743e45be9fb919buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val checkBoxPressedBorderBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics4_18(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x3917159eu, 0x74a1u, 0x5e7eu, 0xa743e45be9fb919buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val checkBoxDisabledBorderBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics4_19(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x3917159eu, 0x74a1u, 0x5e7eu, 0xa743e45be9fb919buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val checkBoxCornerRadiusProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics4_20(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x3917159eu, 0x74a1u, 0x5e7eu, 0xa743e45be9fb919buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectionIndicatorCornerRadiusProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics4_21(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x3917159eu, 0x74a1u, 0x5e7eu, 0xa743e45be9fb919buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectionIndicatorVisualEnabledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics4_22(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x3917159eu, 0x74a1u, 0x5e7eu, 0xa743e45be9fb919buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectionIndicatorModeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics4_23(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x3917159eu, 0x74a1u, 0x5e7eu, 0xa743e45be9fb919buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectionIndicatorBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics4_24(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x3917159eu, 0x74a1u, 0x5e7eu, 0xa743e45be9fb919buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectionIndicatorPointerOverBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics4_25(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x3917159eu, 0x74a1u, 0x5e7eu, 0xa743e45be9fb919buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectionIndicatorPressedBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics4_26(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x3917159eu, 0x74a1u, 0x5e7eu, 0xa743e45be9fb919buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectionIndicatorDisabledBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics4_27(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x3917159eu, 0x74a1u, 0x5e7eu, 0xa743e45be9fb919buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectedBorderBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics4_28(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x3917159eu, 0x74a1u, 0x5e7eu, 0xa743e45be9fb919buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectedPressedBorderBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics4_29(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x3917159eu, 0x74a1u, 0x5e7eu, 0xa743e45be9fb919buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectedDisabledBorderBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics4_30(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x3917159eu, 0x74a1u, 0x5e7eu, 0xa743e45be9fb919buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectedInnerBorderBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics4_31(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x3917159eu, 0x74a1u, 0x5e7eu, 0xa743e45be9fb919buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val pointerOverBorderBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics4_32(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x3917159eu, 0x74a1u, 0x5e7eu, 0xa743e45be9fb919buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectedPressedBackgroundProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics2_6(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x4cb3b945u, 0xd24du, 0x42a3u, 0x9e83a86d0618bf1buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val pressedBackgroundProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics2_7(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x4cb3b945u, 0xd24du, 0x42a3u, 0x9e83a86d0618bf1buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val checkBoxBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics2_8(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x4cb3b945u, 0xd24du, 0x42a3u, 0x9e83a86d0618bf1buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val focusSecondaryBorderBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics2_9(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x4cb3b945u, 0xd24du, 0x42a3u, 0x9e83a86d0618bf1buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val checkModeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics2_10(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x4cb3b945u, 0xd24du, 0x42a3u, 0x9e83a86d0618bf1buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val pointerOverForegroundProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics2_11(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x4cb3b945u, 0xd24du, 0x42a3u, 0x9e83a86d0618bf1buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectionCheckMarkVisualEnabledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics_6(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x6504a55au, 0x15ddu, 0x42fbu, 0xaa5d2d8ce2e9c294uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val checkHintBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics_7(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x6504a55au, 0x15ddu, 0x42fbu, 0xaa5d2d8ce2e9c294uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val checkSelectingBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics_8(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x6504a55au, 0x15ddu, 0x42fbu, 0xaa5d2d8ce2e9c294uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val checkBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics_9(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x6504a55au, 0x15ddu, 0x42fbu, 0xaa5d2d8ce2e9c294uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val dragBackgroundProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics_10(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x6504a55au, 0x15ddu, 0x42fbu, 0xaa5d2d8ce2e9c294uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val dragForegroundProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics_11(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x6504a55au, 0x15ddu, 0x42fbu, 0xaa5d2d8ce2e9c294uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val focusBorderBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics_12(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x6504a55au, 0x15ddu, 0x42fbu, 0xaa5d2d8ce2e9c294uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val placeholderBackgroundProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics_13(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x6504a55au, 0x15ddu, 0x42fbu, 0xaa5d2d8ce2e9c294uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val pointerOverBackgroundProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics_14(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x6504a55au, 0x15ddu, 0x42fbu, 0xaa5d2d8ce2e9c294uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectedBackgroundProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics_15(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x6504a55au, 0x15ddu, 0x42fbu, 0xaa5d2d8ce2e9c294uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectedForegroundProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics_16(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x6504a55au, 0x15ddu, 0x42fbu, 0xaa5d2d8ce2e9c294uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectedPointerOverBackgroundProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics_17(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x6504a55au, 0x15ddu, 0x42fbu, 0xaa5d2d8ce2e9c294uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectedPointerOverBorderBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics_18(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x6504a55au, 0x15ddu, 0x42fbu, 0xaa5d2d8ce2e9c294uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectedBorderThicknessProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics_19(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x6504a55au, 0x15ddu, 0x42fbu, 0xaa5d2d8ce2e9c294uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val disabledOpacityProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics_20(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x6504a55au, 0x15ddu, 0x42fbu, 0xaa5d2d8ce2e9c294uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val dragOpacityProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics_21(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x6504a55au, 0x15ddu, 0x42fbu, 0xaa5d2d8ce2e9c294uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val reorderHintOffsetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics_22(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x6504a55au, 0x15ddu, 0x42fbu, 0xaa5d2d8ce2e9c294uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val listViewItemPresenterHorizontalContentAlignmentProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics_23(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x6504a55au, 0x15ddu, 0x42fbu, 0xaa5d2d8ce2e9c294uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val listViewItemPresenterVerticalContentAlignmentProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics_24(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x6504a55au, 0x15ddu, 0x42fbu, 0xaa5d2d8ce2e9c294uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val listViewItemPresenterPaddingProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics_25(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x6504a55au, 0x15ddu, 0x42fbu, 0xaa5d2d8ce2e9c294uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val pointerOverBackgroundMarginProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics_26(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x6504a55au, 0x15ddu, 0x42fbu, 0xaa5d2d8ce2e9c294uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val contentMarginProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIListViewItemPresenterStatics_27(factory("Windows.UI.Xaml.Controls.Primitives.ListViewItemPresenter", guidOf(0x6504a55au, 0x15ddu, 0x42fbu, 0xaa5d2d8ce2e9c294uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

object ListViewItemPresenterCheckMode {
    const val Inline: Int = 0
    const val Overlay: Int = 1
}

object ListViewItemPresenterSelectionIndicatorMode {
    const val Inline: Int = 0
    const val Overlay: Int = 1
}

private fun abiIListViewItemTemplateSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ListViewItemTemplateSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val dragItemsCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIListViewItemTemplateSettings_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x67af84bfu, 0x8279u, 0x4686u, 0x9326cd189f27575duL)
    }
}

private fun abiILoopingSelector_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoopingSelector_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IVector_Object: CValue<GUID> get() = guidOf(0xb32bdca4u, 0x5e52u, 0x5b27u, 0xbc5dd66a1a268c2auL)

private fun abiIVector_1_6_29752(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_29753(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Object: CValue<GUID> get() = guidOf(0xa6487363u, 0xb074u, 0x5c60u, 0xab16866dce4ee54duL)

class IVectorView_Object(ptr: COpaquePointer) : ComVector<Inspectable?>(ptr) {
    override operator fun get(index: UInt): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_29346(ptr, index, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_29347(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6487363u, 0xb074u, 0x5c60u, 0xab16866dce4ee54duL)
    }
}

private fun abiIVector_1_8_29754(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_29755(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_29756(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_29757(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_29758(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_29759(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_29760(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_Object(ptr: COpaquePointer) : ComVector<Inspectable?>(ptr) {
    override operator fun get(index: UInt): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_29752(ptr, index, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_29753(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.controls.primitives.IVectorView_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_29754(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.primitives.IVectorView_Object(it) }
    }
    operator fun set(index: UInt, value0: Inspectable?): Unit = memScoped {
        checkHresult(abiIVector_1_10_29755(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: Inspectable?): Unit = memScoped {
        checkHresult(abiIVector_1_11_29756(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_29757(ptr, index))
        Unit
    }
    fun append(value0: Inspectable?): Unit = memScoped {
        checkHresult(abiIVector_1_13_29758(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_29759(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_29760(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb32bdca4u, 0x5e52u, 0x5b27u, 0xbc5dd66a1a268c2auL)
    }
}

private fun abiILoopingSelector_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoopingSelector_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoopingSelector_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoopingSelector_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiILoopingSelector_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoopingSelector_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoopingSelector_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoopingSelector_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiILoopingSelector_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoopingSelector_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiILoopingSelector_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoopingSelector_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoopingSelectorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoopingSelectorStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoopingSelectorStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoopingSelectorStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoopingSelectorStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoopingSelectorStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoopingSelectorStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LoopingSelector(ptr: COpaquePointer) : Inspectable(ptr) {
    var shouldLoop: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILoopingSelector_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiILoopingSelector_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var items: windows.ui.xaml.controls.primitives.IVector_Object?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILoopingSelector_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.primitives.IVector_Object(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xb32bdca4u, 0x5e52u, 0x5b27u, 0xbc5dd66a1a268c2auL)) }
            checkHresult(abiILoopingSelector_9(ptr, q0))
        }
    var selectedIndex: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILoopingSelector_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILoopingSelector_11(ptr, value))
        }
    var selectedItem: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILoopingSelector_12(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiILoopingSelector_13(ptr, value?.ptr))
        }
    var itemWidth: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILoopingSelector_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILoopingSelector_15(ptr, value))
        }
    var itemHeight: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILoopingSelector_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILoopingSelector_17(ptr, value))
        }
    var itemTemplate: windows.ui.xaml.DataTemplate?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILoopingSelector_18(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DataTemplate(it) }
    }
        set(value) = memScoped {
            checkHresult(abiILoopingSelector_19(ptr, value?.ptr))
        }
    fun onSelectionChanged(handler: (Inspectable?, windows.ui.xaml.controls.SelectionChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 20, 21, delegate2(guidOf(0xe1a05352u, 0x5aa0u, 0x42cau, 0x9cd9068a14db6e68uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.SelectionChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c9a3e04u, 0x4827u, 0x49d9u, 0x8806093957b0fd21uL)
        val shouldLoopProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILoopingSelectorStatics_6(factory("Windows.UI.Xaml.Controls.Primitives.LoopingSelector", guidOf(0x3e8bafau, 0x8c7du, 0x4fc5u, 0xb92af049fb933cc5uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val itemsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILoopingSelectorStatics_7(factory("Windows.UI.Xaml.Controls.Primitives.LoopingSelector", guidOf(0x3e8bafau, 0x8c7du, 0x4fc5u, 0xb92af049fb933cc5uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectedIndexProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILoopingSelectorStatics_8(factory("Windows.UI.Xaml.Controls.Primitives.LoopingSelector", guidOf(0x3e8bafau, 0x8c7du, 0x4fc5u, 0xb92af049fb933cc5uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectedItemProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILoopingSelectorStatics_9(factory("Windows.UI.Xaml.Controls.Primitives.LoopingSelector", guidOf(0x3e8bafau, 0x8c7du, 0x4fc5u, 0xb92af049fb933cc5uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val itemWidthProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILoopingSelectorStatics_10(factory("Windows.UI.Xaml.Controls.Primitives.LoopingSelector", guidOf(0x3e8bafau, 0x8c7du, 0x4fc5u, 0xb92af049fb933cc5uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val itemHeightProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILoopingSelectorStatics_11(factory("Windows.UI.Xaml.Controls.Primitives.LoopingSelector", guidOf(0x3e8bafau, 0x8c7du, 0x4fc5u, 0xb92af049fb933cc5uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val itemTemplateProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILoopingSelectorStatics_12(factory("Windows.UI.Xaml.Controls.Primitives.LoopingSelector", guidOf(0x3e8bafau, 0x8c7du, 0x4fc5u, 0xb92af049fb933cc5uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

class LoopingSelectorItem(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc69714b9u, 0x27c6u, 0x4433u, 0x9d7c0dbfb2f4344fuL)
    }
}

class LoopingSelectorPanel(ptr: COpaquePointer) : Inspectable(ptr) {
    val areHorizontalSnapPointsRegular: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIScrollSnapPointsInfo_6_29344(query(this@LoopingSelectorPanel.ptr, guidOf(0x1b5d1336u, 0xe61bu, 0x4d51u, 0xbe41fd8ddc55c58cuL)), out.ptr))
        out.value.toInt() != 0
    }
    val areVerticalSnapPointsRegular: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIScrollSnapPointsInfo_7_29345(query(this@LoopingSelectorPanel.ptr, guidOf(0x1b5d1336u, 0xe61bu, 0x4d51u, 0xbe41fd8ddc55c58cuL)), out.ptr))
        out.value.toInt() != 0
    }
    fun onHorizontalSnapPointsChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@LoopingSelectorPanel.ptr, guidOf(0x1b5d1336u, 0xe61bu, 0x4d51u, 0xbe41fd8ddc55c58cuL)), 8, 9, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onVerticalSnapPointsChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@LoopingSelectorPanel.ptr, guidOf(0x1b5d1336u, 0xe61bu, 0x4d51u, 0xbe41fd8ddc55c58cuL)), 10, 11, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun getIrregularSnapPoints(orientation: Int, alignment: Int): windows.ui.xaml.controls.primitives.IVectorView_Single? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScrollSnapPointsInfo_12_29348(query(this@LoopingSelectorPanel.ptr, guidOf(0x1b5d1336u, 0xe61bu, 0x4d51u, 0xbe41fd8ddc55c58cuL)), orientation, alignment, out.ptr))
        out.value?.let { windows.ui.xaml.controls.primitives.IVectorView_Single(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40a9ba70u, 0x1011u, 0x4778u, 0x87f76bfd20d6377duL)
    }
}

private fun abiIMenuFlyoutItemTemplateSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MenuFlyoutItemTemplateSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val keyboardAcceleratorTextMinWidth: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMenuFlyoutItemTemplateSettings_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56ad1809u, 0x3a16u, 0x4147u, 0x81cbd0b35c834e0fuL)
    }
}

private fun abiIMenuFlyoutPresenterTemplateSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MenuFlyoutPresenterTemplateSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val flyoutContentMinWidth: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMenuFlyoutPresenterTemplateSettings_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd68fd00du, 0x629du, 0x4349u, 0xac51b877c80983b8uL)
    }
}

private fun abiINavigationViewItemPresenter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINavigationViewItemPresenter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINavigationViewItemPresenterStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class NavigationViewItemPresenter(ptr: COpaquePointer) : Inspectable(ptr) {
    var icon: windows.ui.xaml.controls.IconElement?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINavigationViewItemPresenter_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.IconElement(it) }
    }
        set(value) = memScoped {
            checkHresult(abiINavigationViewItemPresenter_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9956d3fcu, 0x4693u, 0x59cbu, 0xb6bf37249058be96uL)
        val iconProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINavigationViewItemPresenterStatics_6(factory("Windows.UI.Xaml.Controls.Primitives.NavigationViewItemPresenter", guidOf(0x52814604u, 0xcfc1u, 0x5ad5u, 0xa3aafa355be6bd76uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIOrientedVirtualizingPanel_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOrientedVirtualizingPanel_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIOrientedVirtualizingPanel_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOrientedVirtualizingPanel_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIOrientedVirtualizingPanel_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOrientedVirtualizingPanel_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOrientedVirtualizingPanel_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOrientedVirtualizingPanel_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOrientedVirtualizingPanel_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOrientedVirtualizingPanel_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOrientedVirtualizingPanel_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOrientedVirtualizingPanel_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOrientedVirtualizingPanel_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOrientedVirtualizingPanel_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOrientedVirtualizingPanel_20(self: COpaquePointer?): Int = method(self, 20).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOrientedVirtualizingPanel_21(self: COpaquePointer?): Int = method(self, 21).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOrientedVirtualizingPanel_22(self: COpaquePointer?): Int = method(self, 22).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOrientedVirtualizingPanel_23(self: COpaquePointer?): Int = method(self, 23).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOrientedVirtualizingPanel_24(self: COpaquePointer?): Int = method(self, 24).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOrientedVirtualizingPanel_25(self: COpaquePointer?): Int = method(self, 25).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOrientedVirtualizingPanel_26(self: COpaquePointer?): Int = method(self, 26).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOrientedVirtualizingPanel_27(self: COpaquePointer?): Int = method(self, 27).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOrientedVirtualizingPanel_28(self: COpaquePointer?): Int = method(self, 28).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOrientedVirtualizingPanel_29(self: COpaquePointer?): Int = method(self, 29).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOrientedVirtualizingPanel_30(self: COpaquePointer?, a0: Double): Int = method(self, 30).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIOrientedVirtualizingPanel_31(self: COpaquePointer?, a0: Double): Int = method(self, 31).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIOrientedVirtualizingPanel_32(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class OrientedVirtualizingPanel(ptr: COpaquePointer) : Inspectable(ptr) {
    var canVerticallyScroll: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIOrientedVirtualizingPanel_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIOrientedVirtualizingPanel_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var canHorizontallyScroll: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIOrientedVirtualizingPanel_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIOrientedVirtualizingPanel_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    val extentWidth: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIOrientedVirtualizingPanel_10(ptr, out.ptr))
        out.value
    }
    val extentHeight: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIOrientedVirtualizingPanel_11(ptr, out.ptr))
        out.value
    }
    val viewportWidth: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIOrientedVirtualizingPanel_12(ptr, out.ptr))
        out.value
    }
    val viewportHeight: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIOrientedVirtualizingPanel_13(ptr, out.ptr))
        out.value
    }
    val horizontalOffset: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIOrientedVirtualizingPanel_14(ptr, out.ptr))
        out.value
    }
    val verticalOffset: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIOrientedVirtualizingPanel_15(ptr, out.ptr))
        out.value
    }
    var scrollOwner: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOrientedVirtualizingPanel_16(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIOrientedVirtualizingPanel_17(ptr, value?.ptr))
        }
    fun lineUp(): Unit = memScoped {
        checkHresult(abiIOrientedVirtualizingPanel_18(ptr))
        Unit
    }
    fun lineDown(): Unit = memScoped {
        checkHresult(abiIOrientedVirtualizingPanel_19(ptr))
        Unit
    }
    fun lineLeft(): Unit = memScoped {
        checkHresult(abiIOrientedVirtualizingPanel_20(ptr))
        Unit
    }
    fun lineRight(): Unit = memScoped {
        checkHresult(abiIOrientedVirtualizingPanel_21(ptr))
        Unit
    }
    fun pageUp(): Unit = memScoped {
        checkHresult(abiIOrientedVirtualizingPanel_22(ptr))
        Unit
    }
    fun pageDown(): Unit = memScoped {
        checkHresult(abiIOrientedVirtualizingPanel_23(ptr))
        Unit
    }
    fun pageLeft(): Unit = memScoped {
        checkHresult(abiIOrientedVirtualizingPanel_24(ptr))
        Unit
    }
    fun pageRight(): Unit = memScoped {
        checkHresult(abiIOrientedVirtualizingPanel_25(ptr))
        Unit
    }
    fun mouseWheelUp(): Unit = memScoped {
        checkHresult(abiIOrientedVirtualizingPanel_26(ptr))
        Unit
    }
    fun mouseWheelDown(): Unit = memScoped {
        checkHresult(abiIOrientedVirtualizingPanel_27(ptr))
        Unit
    }
    fun mouseWheelLeft(): Unit = memScoped {
        checkHresult(abiIOrientedVirtualizingPanel_28(ptr))
        Unit
    }
    fun mouseWheelRight(): Unit = memScoped {
        checkHresult(abiIOrientedVirtualizingPanel_29(ptr))
        Unit
    }
    fun setHorizontalOffset(offset: Double): Unit = memScoped {
        checkHresult(abiIOrientedVirtualizingPanel_30(ptr, offset))
        Unit
    }
    fun setVerticalOffset(offset: Double): Unit = memScoped {
        checkHresult(abiIOrientedVirtualizingPanel_31(ptr, offset))
        Unit
    }
    fun makeVisible(visual: windows.ui.xaml.UIElement?, rectangle: windows.foundation.Rect): windows.foundation.Rect = memScoped {
        val s1 = allocArray<LongVar>(2)
        rectangle.write(s1)
        val out = allocArray<LongVar>(2)
        checkHresult(abiIOrientedVirtualizingPanel_32(ptr, visual?.ptr, byValue(s1, 16L), out))
        windows.foundation.Rect.read(out)
    }
    val areHorizontalSnapPointsRegular: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIScrollSnapPointsInfo_6_29344(query(this@OrientedVirtualizingPanel.ptr, guidOf(0x1b5d1336u, 0xe61bu, 0x4d51u, 0xbe41fd8ddc55c58cuL)), out.ptr))
        out.value.toInt() != 0
    }
    val areVerticalSnapPointsRegular: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIScrollSnapPointsInfo_7_29345(query(this@OrientedVirtualizingPanel.ptr, guidOf(0x1b5d1336u, 0xe61bu, 0x4d51u, 0xbe41fd8ddc55c58cuL)), out.ptr))
        out.value.toInt() != 0
    }
    fun onHorizontalSnapPointsChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@OrientedVirtualizingPanel.ptr, guidOf(0x1b5d1336u, 0xe61bu, 0x4d51u, 0xbe41fd8ddc55c58cuL)), 8, 9, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onVerticalSnapPointsChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@OrientedVirtualizingPanel.ptr, guidOf(0x1b5d1336u, 0xe61bu, 0x4d51u, 0xbe41fd8ddc55c58cuL)), 10, 11, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun getIrregularSnapPoints(orientation: Int, alignment: Int): windows.ui.xaml.controls.primitives.IVectorView_Single? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScrollSnapPointsInfo_12_29348(query(this@OrientedVirtualizingPanel.ptr, guidOf(0x1b5d1336u, 0xe61bu, 0x4d51u, 0xbe41fd8ddc55c58cuL)), orientation, alignment, out.ptr))
        out.value?.let { windows.ui.xaml.controls.primitives.IVectorView_Single(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf077b577u, 0x39bdu, 0x46eeu, 0xbdd70826beed71b8uL)
    }
}

private fun abiIPickerFlyoutBaseOverrides_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPickerFlyoutBaseOverrides_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPickerFlyoutBaseStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPickerFlyoutBaseStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPickerFlyoutBaseStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PickerFlyoutBase(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onConfirmed(): Unit = memScoped {
        checkHresult(abiIPickerFlyoutBaseOverrides_6(query(this@PickerFlyoutBase.ptr, guidOf(0x5bfc4f4au, 0x4822u, 0x47b4u, 0xa95877c20ba120d3uL))))
        Unit
    }
    fun shouldShowConfirmationButtons(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPickerFlyoutBaseOverrides_7(query(this@PickerFlyoutBase.ptr, guidOf(0x5bfc4f4au, 0x4822u, 0x47b4u, 0xa95877c20ba120d3uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe33574eau, 0x1076u, 0x44d1u, 0x9383dc24ac5cff2auL)
        val titleProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPickerFlyoutBaseStatics_6(factory("Windows.UI.Xaml.Controls.Primitives.PickerFlyoutBase", guidOf(0x5a4d0ac5u, 0x89aeu, 0x40e5u, 0xa7f1bb702355adf3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getTitle(element: windows.ui.xaml.DependencyObject?): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPickerFlyoutBaseStatics_7(factory("Windows.UI.Xaml.Controls.Primitives.PickerFlyoutBase", guidOf(0x5a4d0ac5u, 0x89aeu, 0x40e5u, 0xa7f1bb702355adf3uL)), element?.ptr, out.ptr))
            takeHstring(out.value)
        }
    
        fun setTitle(element: windows.ui.xaml.DependencyObject?, value0: String): Unit = memScoped {
            val h1 = hstringOf(value0)
            checkHresult(abiIPickerFlyoutBaseStatics_8(factory("Windows.UI.Xaml.Controls.Primitives.PickerFlyoutBase", guidOf(0x5a4d0ac5u, 0x89aeu, 0x40e5u, 0xa7f1bb702355adf3uL)), element?.ptr, h1))
            Unit
        }
    
    }
}

class PivotHeaderItem(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x594572c2u, 0x82aau, 0x410bu, 0x9e55fd8e2c98862duL)
    }
}

class PivotHeaderPanel(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Primitives.PivotHeaderPanel"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x21484ebcu, 0x9241u, 0x4203u, 0xbd376c08fb096612uL)
    }
}

class PivotPanel(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Primitives.PivotPanel"))
    val areHorizontalSnapPointsRegular: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIScrollSnapPointsInfo_6_29344(query(this@PivotPanel.ptr, guidOf(0x1b5d1336u, 0xe61bu, 0x4d51u, 0xbe41fd8ddc55c58cuL)), out.ptr))
        out.value.toInt() != 0
    }
    val areVerticalSnapPointsRegular: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIScrollSnapPointsInfo_7_29345(query(this@PivotPanel.ptr, guidOf(0x1b5d1336u, 0xe61bu, 0x4d51u, 0xbe41fd8ddc55c58cuL)), out.ptr))
        out.value.toInt() != 0
    }
    fun onHorizontalSnapPointsChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@PivotPanel.ptr, guidOf(0x1b5d1336u, 0xe61bu, 0x4d51u, 0xbe41fd8ddc55c58cuL)), 8, 9, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onVerticalSnapPointsChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@PivotPanel.ptr, guidOf(0x1b5d1336u, 0xe61bu, 0x4d51u, 0xbe41fd8ddc55c58cuL)), 10, 11, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun getIrregularSnapPoints(orientation: Int, alignment: Int): windows.ui.xaml.controls.primitives.IVectorView_Single? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScrollSnapPointsInfo_12_29348(query(this@PivotPanel.ptr, guidOf(0x1b5d1336u, 0xe61bu, 0x4d51u, 0xbe41fd8ddc55c58cuL)), orientation, alignment, out.ptr))
        out.value?.let { windows.ui.xaml.controls.primitives.IVectorView_Single(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad4ebe80u, 0x22a9u, 0x4ca3u, 0x92122773b6359ff3uL)
    }
}

object PlacementMode {
    const val Bottom: Int = 2
    const val Left: Int = 9
    const val Mouse: Int = 7
    const val Right: Int = 4
    const val Top: Int = 10
}

private fun abiIPopup_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopup_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopup_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPopup_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopup_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIPopup_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopup_13(self: COpaquePointer?, a0: Double): Int = method(self, 13).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIPopup_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopup_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopup_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopup_17(self: COpaquePointer?, a0: UByte): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPopup2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopup2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPopup3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopup3_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPopup3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopup4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopup4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopup4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopup4_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPopup4_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopupStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopupStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopupStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopupStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopupStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopupStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopupStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopupStatics4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopupStatics4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopupStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Popup(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Primitives.Popup"))
    var child: windows.ui.xaml.UIElement?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPopup_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.UIElement(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPopup_7(ptr, value?.ptr))
        }
    var isOpen: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPopup_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPopup_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var horizontalOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPopup_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPopup_11(ptr, value))
        }
    var verticalOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPopup_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPopup_13(ptr, value))
        }
    var childTransitions: windows.ui.xaml.media.animation.TransitionCollection?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPopup_14(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.TransitionCollection(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPopup_15(ptr, value?.ptr))
        }
    var isLightDismissEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPopup_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPopup_17(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun onOpened(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 18, 19, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onClosed(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 20, 21, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var lightDismissOverlayMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPopup2_6(query(this@Popup.ptr, guidOf(0x376a8c4cu, 0xaac0u, 0x4b20u, 0x966a0b9364feb4b5uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPopup2_7(query(this@Popup.ptr, guidOf(0x376a8c4cu, 0xaac0u, 0x4b20u, 0x966a0b9364feb4b5uL)), value))
        }
    var shouldConstrainToRootBounds: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPopup3_6(query(this@Popup.ptr, guidOf(0xf9c46915u, 0xa65cu, 0x5f68u, 0x9f54310a1b51095fuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPopup3_7(query(this@Popup.ptr, guidOf(0xf9c46915u, 0xa65cu, 0x5f68u, 0x9f54310a1b51095fuL)), (if (value) 1 else 0).toUByte()))
        }
    val isConstrainedToRootBounds: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPopup3_8(query(this@Popup.ptr, guidOf(0xf9c46915u, 0xa65cu, 0x5f68u, 0x9f54310a1b51095fuL)), out.ptr))
        out.value.toInt() != 0
    }
    var placementTarget: windows.ui.xaml.FrameworkElement?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPopup4_6(query(this@Popup.ptr, guidOf(0x1870b836u, 0xdf2fu, 0x5fc6u, 0xa5f2748ed6ce7321uL)), out.ptr))
        out.value?.let { windows.ui.xaml.FrameworkElement(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPopup4_7(query(this@Popup.ptr, guidOf(0x1870b836u, 0xdf2fu, 0x5fc6u, 0xa5f2748ed6ce7321uL)), value?.ptr))
        }
    var desiredPlacement: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPopup4_8(query(this@Popup.ptr, guidOf(0x1870b836u, 0xdf2fu, 0x5fc6u, 0xa5f2748ed6ce7321uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPopup4_9(query(this@Popup.ptr, guidOf(0x1870b836u, 0xdf2fu, 0x5fc6u, 0xa5f2748ed6ce7321uL)), value))
        }
    val actualPlacement: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPopup4_10(query(this@Popup.ptr, guidOf(0x1870b836u, 0xdf2fu, 0x5fc6u, 0xa5f2748ed6ce7321uL)), out.ptr))
        out.value
    }
    fun onActualPlacementChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@Popup.ptr, guidOf(0x1870b836u, 0xdf2fu, 0x5fc6u, 0xa5f2748ed6ce7321uL)), 11, 12, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62418240u, 0xe6d3u, 0x4705u, 0xa1dc39156456ee29uL)
        val childProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPopupStatics_6(factory("Windows.UI.Xaml.Controls.Primitives.Popup", guidOf(0x5ae3bf1au, 0x6e34u, 0x40d6u, 0x8a7fca822aaf59e3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isOpenProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPopupStatics_7(factory("Windows.UI.Xaml.Controls.Primitives.Popup", guidOf(0x5ae3bf1au, 0x6e34u, 0x40d6u, 0x8a7fca822aaf59e3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val horizontalOffsetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPopupStatics_8(factory("Windows.UI.Xaml.Controls.Primitives.Popup", guidOf(0x5ae3bf1au, 0x6e34u, 0x40d6u, 0x8a7fca822aaf59e3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val verticalOffsetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPopupStatics_9(factory("Windows.UI.Xaml.Controls.Primitives.Popup", guidOf(0x5ae3bf1au, 0x6e34u, 0x40d6u, 0x8a7fca822aaf59e3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val childTransitionsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPopupStatics_10(factory("Windows.UI.Xaml.Controls.Primitives.Popup", guidOf(0x5ae3bf1au, 0x6e34u, 0x40d6u, 0x8a7fca822aaf59e3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isLightDismissEnabledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPopupStatics_11(factory("Windows.UI.Xaml.Controls.Primitives.Popup", guidOf(0x5ae3bf1au, 0x6e34u, 0x40d6u, 0x8a7fca822aaf59e3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val lightDismissOverlayModeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPopupStatics2_6(factory("Windows.UI.Xaml.Controls.Primitives.Popup", guidOf(0x2b9ae9ecu, 0x55efu, 0x43b6u, 0xb45912e40ffa4302uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val placementTargetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPopupStatics4_6(factory("Windows.UI.Xaml.Controls.Primitives.Popup", guidOf(0xd1a42c06u, 0x8bfau, 0x5164u, 0x855448bfe6bd4cc6uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val desiredPlacementProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPopupStatics4_7(factory("Windows.UI.Xaml.Controls.Primitives.Popup", guidOf(0xd1a42c06u, 0x8bfau, 0x5164u, 0x855448bfe6bd4cc6uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val shouldConstrainToRootBoundsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPopupStatics3_6(factory("Windows.UI.Xaml.Controls.Primitives.Popup", guidOf(0x789589u, 0xc580u, 0x558fu, 0x945a7d02ee004d3euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

object PopupPlacementMode {
    const val Auto: Int = 0
    const val Top: Int = 1
    const val Bottom: Int = 2
    const val Left: Int = 3
    const val Right: Int = 4
    const val TopEdgeAlignedLeft: Int = 5
    const val TopEdgeAlignedRight: Int = 6
    const val BottomEdgeAlignedLeft: Int = 7
    const val BottomEdgeAlignedRight: Int = 8
    const val LeftEdgeAlignedTop: Int = 9
    const val LeftEdgeAlignedBottom: Int = 10
    const val RightEdgeAlignedTop: Int = 11
    const val RightEdgeAlignedBottom: Int = 12
}

private fun abiIProgressBarTemplateSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProgressBarTemplateSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProgressBarTemplateSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProgressBarTemplateSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProgressBarTemplateSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProgressBarTemplateSettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProgressBarTemplateSettings_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProgressBarTemplateSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val ellipseDiameter: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIProgressBarTemplateSettings_6(ptr, out.ptr))
        out.value
    }
    val ellipseOffset: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIProgressBarTemplateSettings_7(ptr, out.ptr))
        out.value
    }
    val ellipseAnimationWellPosition: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIProgressBarTemplateSettings_8(ptr, out.ptr))
        out.value
    }
    val ellipseAnimationEndPosition: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIProgressBarTemplateSettings_9(ptr, out.ptr))
        out.value
    }
    val containerAnimationStartPosition: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIProgressBarTemplateSettings_10(ptr, out.ptr))
        out.value
    }
    val containerAnimationEndPosition: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIProgressBarTemplateSettings_11(ptr, out.ptr))
        out.value
    }
    val indicatorLengthDelta: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIProgressBarTemplateSettings_12(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3fe2ea2au, 0xe3f2u, 0x4c2bu, 0x9488918d77d2bbe4uL)
    }
}

private fun abiIProgressRingTemplateSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProgressRingTemplateSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProgressRingTemplateSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProgressRingTemplateSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val ellipseDiameter: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIProgressRingTemplateSettings_6(ptr, out.ptr))
        out.value
    }
    val ellipseOffset: windows.ui.xaml.Thickness get() = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIProgressRingTemplateSettings_7(ptr, out))
        windows.ui.xaml.Thickness.read(out)
    }
    val maxSideLength: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIProgressRingTemplateSettings_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9b675ecu, 0xc723u, 0x42e6u, 0x83e99826272bdc0euL)
    }
}

private fun abiIRangeBase_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeBase_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIRangeBase_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeBase_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIRangeBase_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeBase_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIRangeBase_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeBase_13(self: COpaquePointer?, a0: Double): Int = method(self, 13).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIRangeBase_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeBase_15(self: COpaquePointer?, a0: Double): Int = method(self, 15).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIRangeBaseOverrides_6(self: COpaquePointer?, a0: Double, a1: Double): Int = method(self, 6).toCPointer<CFunction<(Long, Double, Double) -> Int>>()!!(address(self), a0, a1)

private fun abiIRangeBaseOverrides_7(self: COpaquePointer?, a0: Double, a1: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double, Double) -> Int>>()!!(address(self), a0, a1)

private fun abiIRangeBaseOverrides_8(self: COpaquePointer?, a0: Double, a1: Double): Int = method(self, 8).toCPointer<CFunction<(Long, Double, Double) -> Int>>()!!(address(self), a0, a1)

private fun abiIRangeBaseStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeBaseStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeBaseStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeBaseStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeBaseStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RangeBase(ptr: COpaquePointer) : Inspectable(ptr) {
    var minimum: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIRangeBase_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRangeBase_7(ptr, value))
        }
    var maximum: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIRangeBase_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRangeBase_9(ptr, value))
        }
    var smallChange: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIRangeBase_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRangeBase_11(ptr, value))
        }
    var largeChange: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIRangeBase_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRangeBase_13(ptr, value))
        }
    var value: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIRangeBase_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRangeBase_15(ptr, value))
        }
    fun onValueChanged(handler: (Inspectable?, windows.ui.xaml.controls.primitives.RangeBaseValueChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0xe3906fd9u, 0x4d1bu, 0x4ac8u, 0xa43cc3b908742799uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.primitives.RangeBaseValueChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onMinimumChanged(oldMinimum: Double, newMinimum: Double): Unit = memScoped {
        checkHresult(abiIRangeBaseOverrides_6(query(this@RangeBase.ptr, guidOf(0x4291af39u, 0x7f0bu, 0x4bc2u, 0x99c406e7062682d8uL)), oldMinimum, newMinimum))
        Unit
    }
    fun onMaximumChanged(oldMaximum: Double, newMaximum: Double): Unit = memScoped {
        checkHresult(abiIRangeBaseOverrides_7(query(this@RangeBase.ptr, guidOf(0x4291af39u, 0x7f0bu, 0x4bc2u, 0x99c406e7062682d8uL)), oldMaximum, newMaximum))
        Unit
    }
    fun onValueChanged(oldValue: Double, newValue: Double): Unit = memScoped {
        checkHresult(abiIRangeBaseOverrides_8(query(this@RangeBase.ptr, guidOf(0x4291af39u, 0x7f0bu, 0x4bc2u, 0x99c406e7062682d8uL)), oldValue, newValue))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa002c1au, 0x494eu, 0x46cfu, 0x91d4e14a8d798675uL)
        val minimumProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRangeBaseStatics_6(factory("Windows.UI.Xaml.Controls.Primitives.RangeBase", guidOf(0x67ef17e1u, 0xfe37u, 0x474fu, 0x9e973b5e0b30f2e0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val maximumProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRangeBaseStatics_7(factory("Windows.UI.Xaml.Controls.Primitives.RangeBase", guidOf(0x67ef17e1u, 0xfe37u, 0x474fu, 0x9e973b5e0b30f2e0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val smallChangeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRangeBaseStatics_8(factory("Windows.UI.Xaml.Controls.Primitives.RangeBase", guidOf(0x67ef17e1u, 0xfe37u, 0x474fu, 0x9e973b5e0b30f2e0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val largeChangeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRangeBaseStatics_9(factory("Windows.UI.Xaml.Controls.Primitives.RangeBase", guidOf(0x67ef17e1u, 0xfe37u, 0x474fu, 0x9e973b5e0b30f2e0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val valueProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRangeBaseStatics_10(factory("Windows.UI.Xaml.Controls.Primitives.RangeBase", guidOf(0x67ef17e1u, 0xfe37u, 0x474fu, 0x9e973b5e0b30f2e0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIRangeBaseValueChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeBaseValueChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RangeBaseValueChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val oldValue: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIRangeBaseValueChangedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val newValue: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIRangeBaseValueChangedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1921777u, 0xd5c1u, 0x4f9cu, 0xa7b00401b7e6dc5cuL)
    }
}

private fun abiIRepeatButton_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRepeatButton_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRepeatButton_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRepeatButton_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRepeatButtonStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRepeatButtonStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RepeatButton(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Primitives.RepeatButton"))
    var delay: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRepeatButton_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRepeatButton_7(ptr, value))
        }
    var interval: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRepeatButton_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRepeatButton_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2200df9u, 0x21au, 0x484au, 0xa93b0f31020314e5uL)
        val delayProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRepeatButtonStatics_6(factory("Windows.UI.Xaml.Controls.Primitives.RepeatButton", guidOf(0x3914ac4eu, 0xf462u, 0x4f73u, 0x8197e8846639c682uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val intervalProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRepeatButtonStatics_7(factory("Windows.UI.Xaml.Controls.Primitives.RepeatButton", guidOf(0x3914ac4eu, 0xf462u, 0x4f73u, 0x8197e8846639c682uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIScrollBar_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollBar_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIScrollBar_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollBar_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIScrollBar_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollBar_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIScrollBarStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollBarStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollBarStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ScrollBar(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Primitives.ScrollBar"))
    var orientation: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIScrollBar_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIScrollBar_7(ptr, value))
        }
    var viewportSize: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIScrollBar_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIScrollBar_9(ptr, value))
        }
    var indicatorMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIScrollBar_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIScrollBar_11(ptr, value))
        }
    fun onScroll(handler: (Inspectable?, windows.ui.xaml.controls.primitives.ScrollEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x8860b0a4u, 0xa383u, 0x4c83u, 0xb306a1c39d7db87fuL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.primitives.ScrollEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf57ae6cau, 0xd1a6u, 0x4b90u, 0xa4e954df1ba8d2ecuL)
        val orientationProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIScrollBarStatics_6(factory("Windows.UI.Xaml.Controls.Primitives.ScrollBar", guidOf(0x45eaf38du, 0xb814u, 0x48cfu, 0x97f2539eb16dfd4duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val viewportSizeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIScrollBarStatics_7(factory("Windows.UI.Xaml.Controls.Primitives.ScrollBar", guidOf(0x45eaf38du, 0xb814u, 0x48cfu, 0x97f2539eb16dfd4duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val indicatorModeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIScrollBarStatics_8(factory("Windows.UI.Xaml.Controls.Primitives.ScrollBar", guidOf(0x45eaf38du, 0xb814u, 0x48cfu, 0x97f2539eb16dfd4duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIScrollEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ScrollEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Primitives.ScrollEventArgs"))
    val newValue: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIScrollEventArgs_6(ptr, out.ptr))
        out.value
    }
    val scrollEventType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIScrollEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc57e5168u, 0x3afeu, 0x448du, 0xb7522f364c75d743uL)
    }
}

object ScrollEventType {
    const val SmallDecrement: Int = 0
    const val SmallIncrement: Int = 1
    const val LargeDecrement: Int = 2
    const val LargeIncrement: Int = 3
    const val ThumbPosition: Int = 4
    const val ThumbTrack: Int = 5
    const val First: Int = 6
    const val Last: Int = 7
    const val EndScroll: Int = 8
}

object ScrollingIndicatorMode {
    const val None: Int = 0
    const val TouchIndicator: Int = 1
    const val MouseIndicator: Int = 2
}

private fun abiISelector_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelector_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISelector_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelector_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelector_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelector_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelector_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelector_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Boolean: CValue<GUID> get() = guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)

class IReference_Boolean(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReference_1_6_29475(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)
    }
}

private fun abiISelector_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelector_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelectorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelectorStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelectorStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelectorStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelectorStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelectorStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class Selector(ptr: COpaquePointer) : Inspectable(ptr) {
    var selectedIndex: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISelector_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISelector_7(ptr, value))
        }
    var selectedItem: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISelector_8(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISelector_9(ptr, value?.ptr))
        }
    var selectedValue: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISelector_10(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISelector_11(ptr, value?.ptr))
        }
    var selectedValuePath: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISelector_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISelector_13(ptr, h0))
        }
    var isSynchronizedWithCurrentItem: windows.ui.xaml.controls.primitives.IReference_Boolean?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISelector_14(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.primitives.IReference_Boolean(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)) }
            checkHresult(abiISelector_15(ptr, q0))
        }
    fun onSelectionChanged(handler: (Inspectable?, windows.ui.xaml.controls.SelectionChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0xe1a05352u, 0x5aa0u, 0x42cau, 0x9cd9068a14db6e68uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.SelectionChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe30eb3a5u, 0xb36bu, 0x42dcu, 0x8527cd25136c083cuL)
        val selectedIndexProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISelectorStatics_6(factory("Windows.UI.Xaml.Controls.Primitives.Selector", guidOf(0x13300b06u, 0xbd10u, 0x4e09u, 0xbff771efb8bbb42buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectedItemProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISelectorStatics_7(factory("Windows.UI.Xaml.Controls.Primitives.Selector", guidOf(0x13300b06u, 0xbd10u, 0x4e09u, 0xbff771efb8bbb42buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectedValueProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISelectorStatics_8(factory("Windows.UI.Xaml.Controls.Primitives.Selector", guidOf(0x13300b06u, 0xbd10u, 0x4e09u, 0xbff771efb8bbb42buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val selectedValuePathProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISelectorStatics_9(factory("Windows.UI.Xaml.Controls.Primitives.Selector", guidOf(0x13300b06u, 0xbd10u, 0x4e09u, 0xbff771efb8bbb42buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isSynchronizedWithCurrentItemProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISelectorStatics_10(factory("Windows.UI.Xaml.Controls.Primitives.Selector", guidOf(0x13300b06u, 0xbd10u, 0x4e09u, 0xbff771efb8bbb42buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getIsSelectionActive(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiISelectorStatics_11(factory("Windows.UI.Xaml.Controls.Primitives.Selector", guidOf(0x13300b06u, 0xbd10u, 0x4e09u, 0xbff771efb8bbb42buL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun abiISelectorItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelectorItem_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISelectorItemStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SelectorItem(ptr: COpaquePointer) : Inspectable(ptr) {
    var isSelected: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISelectorItem_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISelectorItem_7(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x541c8d6cu, 0x283u, 0x4581u, 0xb9452a64c28a0646uL)
        val isSelectedProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISelectorItemStatics_6(factory("Windows.UI.Xaml.Controls.Primitives.SelectorItem", guidOf(0x2a353ab8u, 0xcbe9u, 0x4303u, 0x92e7c8906e218392uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiISettingsFlyoutTemplateSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsFlyoutTemplateSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsFlyoutTemplateSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsFlyoutTemplateSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsFlyoutTemplateSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsFlyoutTemplateSettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SettingsFlyoutTemplateSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val headerBackground: windows.ui.xaml.media.Brush? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISettingsFlyoutTemplateSettings_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
    val headerForeground: windows.ui.xaml.media.Brush? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISettingsFlyoutTemplateSettings_7(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
    val borderBrush: windows.ui.xaml.media.Brush? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISettingsFlyoutTemplateSettings_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
    val borderThickness: windows.ui.xaml.Thickness get() = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiISettingsFlyoutTemplateSettings_9(ptr, out))
        windows.ui.xaml.Thickness.read(out)
    }
    val iconSource: windows.ui.xaml.media.ImageSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISettingsFlyoutTemplateSettings_10(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.ImageSource(it) }
    }
    val contentTransitions: windows.ui.xaml.media.animation.TransitionCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISettingsFlyoutTemplateSettings_11(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.TransitionCollection(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbcf14c10u, 0xcea7u, 0x43f1u, 0x9d6857605ded69d4uL)
    }
}

object SliderSnapsTo {
    const val StepValues: Int = 0
    const val Ticks: Int = 1
}

object SnapPointsAlignment {
    const val Near: Int = 0
    const val Center: Int = 1
    const val Far: Int = 2
}

private fun abiISplitViewTemplateSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitViewTemplateSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitViewTemplateSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitViewTemplateSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitViewTemplateSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitViewTemplateSettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SplitViewTemplateSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val openPaneLength: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISplitViewTemplateSettings_6(ptr, out.ptr))
        out.value
    }
    val negativeOpenPaneLength: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISplitViewTemplateSettings_7(ptr, out.ptr))
        out.value
    }
    val openPaneLengthMinusCompactLength: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISplitViewTemplateSettings_8(ptr, out.ptr))
        out.value
    }
    val negativeOpenPaneLengthMinusCompactLength: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISplitViewTemplateSettings_9(ptr, out.ptr))
        out.value
    }
    val openPaneGridLength: windows.ui.xaml.GridLength get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISplitViewTemplateSettings_10(ptr, out))
        windows.ui.xaml.GridLength.read(out)
    }
    val compactPaneGridLength: windows.ui.xaml.GridLength get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISplitViewTemplateSettings_11(ptr, out))
        windows.ui.xaml.GridLength.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc16ab5a7u, 0x4996u, 0x4443u, 0xb1996b6b89124eabuL)
    }
}

private fun abiIThumb_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIThumb_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIThumbStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Thumb(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Primitives.Thumb"))
    val isDragging: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIThumb_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun onDragStarted(handler: (Inspectable?, windows.ui.xaml.controls.primitives.DragStartedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0xd2eea48au, 0xc65au, 0x495du, 0xa2f172c66989142duL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.primitives.DragStartedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDragDelta(handler: (Inspectable?, windows.ui.xaml.controls.primitives.DragDeltaEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x4ac24f9fu, 0xac28u, 0x49e9u, 0x9189dccffeb66472uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.primitives.DragDeltaEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDragCompleted(handler: (Inspectable?, windows.ui.xaml.controls.primitives.DragCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0x36b28888u, 0x19acu, 0x4b4eu, 0x9137a6cf2b023883uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.primitives.DragCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun cancelDrag(): Unit = memScoped {
        checkHresult(abiIThumb_13(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8b2b281u, 0xd6au, 0x45cfu, 0xb3332402b037f099uL)
        val isDraggingProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIThumbStatics_6(factory("Windows.UI.Xaml.Controls.Primitives.Thumb", guidOf(0x955024ebu, 0x36f3u, 0x4672u, 0xa186baaf626ac4aduL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiITickBar_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITickBar_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITickBarStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TickBar(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Primitives.TickBar"))
    var fill: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITickBar_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiITickBar_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x994683fau, 0xf1f6u, 0x487du, 0xa5acc15921bfa995uL)
        val fillProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITickBarStatics_6(factory("Windows.UI.Xaml.Controls.Primitives.TickBar", guidOf(0x2c6d7e40u, 0x799du, 0x4a54u, 0xbe091fefc61d018euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

object TickPlacement {
    const val None: Int = 0
    const val TopLeft: Int = 1
    const val BottomRight: Int = 2
    const val Outside: Int = 3
    const val Inline: Int = 4
}

private fun abiIToggleButton_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToggleButton_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToggleButton_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToggleButton_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIToggleButtonOverrides_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIToggleButtonStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToggleButtonStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ToggleButton(ptr: COpaquePointer) : Inspectable(ptr) {
    var isChecked: windows.ui.xaml.controls.primitives.IReference_Boolean?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToggleButton_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.primitives.IReference_Boolean(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)) }
            checkHresult(abiIToggleButton_7(ptr, q0))
        }
    var isThreeState: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIToggleButton_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIToggleButton_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun onChecked(handler: (Inspectable?, windows.ui.xaml.RoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xa856e674u, 0xb0b6u, 0x4bc3u, 0xbba81ba06e40d4b5uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.RoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUnchecked(handler: (Inspectable?, windows.ui.xaml.RoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xa856e674u, 0xb0b6u, 0x4bc3u, 0xbba81ba06e40d4b5uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.RoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onIndeterminate(handler: (Inspectable?, windows.ui.xaml.RoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xa856e674u, 0xb0b6u, 0x4bc3u, 0xbba81ba06e40d4b5uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.RoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onToggle(): Unit = memScoped {
        checkHresult(abiIToggleButtonOverrides_6(query(this@ToggleButton.ptr, guidOf(0xd20e4c28u, 0xf18bu, 0x491au, 0x9a45f1a04a9369a4uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x589877fbu, 0xfc7u, 0x4036u, 0x9d8b127dfa75c16duL)
        val isCheckedProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIToggleButtonStatics_6(factory("Windows.UI.Xaml.Controls.Primitives.ToggleButton", guidOf(0xaf1eab12u, 0x128u, 0x4f67u, 0x9c5a82320c445d19uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isThreeStateProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIToggleButtonStatics_7(factory("Windows.UI.Xaml.Controls.Primitives.ToggleButton", guidOf(0xaf1eab12u, 0x128u, 0x4f67u, 0x9c5a82320c445d19uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIToggleSwitchTemplateSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToggleSwitchTemplateSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToggleSwitchTemplateSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToggleSwitchTemplateSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToggleSwitchTemplateSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToggleSwitchTemplateSettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToggleSwitchTemplateSettings_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToggleSwitchTemplateSettings_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ToggleSwitchTemplateSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val knobCurrentToOnOffset: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIToggleSwitchTemplateSettings_6(ptr, out.ptr))
        out.value
    }
    val knobCurrentToOffOffset: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIToggleSwitchTemplateSettings_7(ptr, out.ptr))
        out.value
    }
    val knobOnToOffOffset: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIToggleSwitchTemplateSettings_8(ptr, out.ptr))
        out.value
    }
    val knobOffToOnOffset: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIToggleSwitchTemplateSettings_9(ptr, out.ptr))
        out.value
    }
    val curtainCurrentToOnOffset: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIToggleSwitchTemplateSettings_10(ptr, out.ptr))
        out.value
    }
    val curtainCurrentToOffOffset: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIToggleSwitchTemplateSettings_11(ptr, out.ptr))
        out.value
    }
    val curtainOnToOffOffset: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIToggleSwitchTemplateSettings_12(ptr, out.ptr))
        out.value
    }
    val curtainOffToOnOffset: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIToggleSwitchTemplateSettings_13(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b7bdcdu, 0x628au, 0x4363u, 0x86e051d6e2e89e58uL)
    }
}

private fun abiIToolTipTemplateSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToolTipTemplateSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ToolTipTemplateSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val fromHorizontalOffset: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIToolTipTemplateSettings_6(ptr, out.ptr))
        out.value
    }
    val fromVerticalOffset: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIToolTipTemplateSettings_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4388247u, 0xec4u, 0x4506u, 0xaffdafac2225b48cuL)
    }
}

