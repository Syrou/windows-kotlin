@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.xaml.automation.provider

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAnnotationProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnnotationProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnnotationProvider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnnotationProvider_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnnotationProvider_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IAnnotationProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val annotationTypeId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAnnotationProvider_6(ptr, out.ptr))
        out.value
    }
    val annotationTypeName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAnnotationProvider_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val author: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAnnotationProvider_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val dateTime: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAnnotationProvider_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val target: windows.ui.xaml.automation.provider.IRawElementProviderSimple? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAnnotationProvider_10(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.provider.IRawElementProviderSimple(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95ba1417u, 0x4437u, 0x451bu, 0x9461050a49b59d06uL)
    }
}

private fun abiICustomNavigationProvider_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class ICustomNavigationProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    fun navigateCustom(direction: Int): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICustomNavigationProvider_6(ptr, direction, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2bd8a6d0u, 0x2fa3u, 0x4717u, 0xb28c4917ce54928duL)
    }
}

private fun abiIDockProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDockProvider_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class IDockProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val dockPosition: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDockProvider_6(ptr, out.ptr))
        out.value
    }
    fun setDockPosition(dockPosition: Int): Unit = memScoped {
        checkHresult(abiIDockProvider_7(ptr, dockPosition))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x48c243f8u, 0x78b1u, 0x44a0u, 0xac5f750757bcde3cuL)
    }
}

private fun abiIDragProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IDragProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val isGrabbed: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDragProvider_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val dropEffect: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDragProvider_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e7786a9u, 0x7ffcu, 0x4f57u, 0xb9651ef1f373f546uL)
    }
}

private fun abiIDropTargetProvider_6_25004(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IDropTargetProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val dropEffect: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDropTargetProvider_6_25004(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7a245bddu, 0xb458u, 0x4fe0u, 0x98c8aac89df56d61uL)
    }
}

private fun abiIExpandCollapseProvider_6_25005(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExpandCollapseProvider_7_25006(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIExpandCollapseProvider_8_25007(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IExpandCollapseProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val expandCollapseState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIExpandCollapseProvider_6_25005(ptr, out.ptr))
        out.value
    }
    fun collapse(): Unit = memScoped {
        checkHresult(abiIExpandCollapseProvider_7_25006(ptr))
        Unit
    }
    fun expand(): Unit = memScoped {
        checkHresult(abiIExpandCollapseProvider_8_25007(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49ac8399u, 0xd626u, 0x4543u, 0x94b9a6d9a9593af6uL)
    }
}

private fun abiIGridItemProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridItemProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridItemProvider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridItemProvider_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridItemProvider_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IGridItemProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val column: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGridItemProvider_6(ptr, out.ptr))
        out.value
    }
    val columnSpan: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGridItemProvider_7(ptr, out.ptr))
        out.value
    }
    val containingGrid: windows.ui.xaml.automation.provider.IRawElementProviderSimple? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGridItemProvider_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.provider.IRawElementProviderSimple(it) }
    }
    val row: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGridItemProvider_9(ptr, out.ptr))
        out.value
    }
    val rowSpan: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGridItemProvider_10(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfff3683cu, 0x7407u, 0x45bbu, 0xa936df3ed6d3837duL)
    }
}

private fun abiIGridProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridProvider_8(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class IGridProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val columnCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGridProvider_6(ptr, out.ptr))
        out.value
    }
    val rowCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGridProvider_7(ptr, out.ptr))
        out.value
    }
    fun getItem(row: Int, column: Int): windows.ui.xaml.automation.provider.IRawElementProviderSimple? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGridProvider_8(ptr, row, column, out.ptr))
        out.value?.let { windows.ui.xaml.automation.provider.IRawElementProviderSimple(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8b62b7a0u, 0x932cu, 0x4490u, 0x9a1302fdb39a8f5buL)
    }
}

private fun abiIInvokeProvider_6_25016(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IInvokeProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    fun invoke(): Unit = memScoped {
        checkHresult(abiIInvokeProvider_6_25016(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7d1a187u, 0xb13cu, 0x4540u, 0xb09e6778e2dc9ba5uL)
    }
}

private fun abiIItemContainerProvider_6_25017(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class IItemContainerProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    fun findItemByProperty(startAfter: windows.ui.xaml.automation.provider.IRawElementProviderSimple?, automationProperty: windows.ui.xaml.automation.AutomationProperty?, value0: Inspectable?): windows.ui.xaml.automation.provider.IRawElementProviderSimple? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIItemContainerProvider_6_25017(ptr, startAfter?.ptr, automationProperty?.ptr, value0?.ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.provider.IRawElementProviderSimple(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef5cd845u, 0xe1d4u, 0x40f4u, 0xbad5c7fad44a703euL)
    }
}

private fun abiIMultipleViewProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMultipleViewProvider_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMultipleViewProvider_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class IMultipleViewProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val currentView: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMultipleViewProvider_6(ptr, out.ptr))
        out.value
    }
    fun getViewName(viewId: Int): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMultipleViewProvider_8(ptr, viewId, out.ptr))
        takeHstring(out.value)
    }
    fun setCurrentView(viewId: Int): Unit = memScoped {
        checkHresult(abiIMultipleViewProvider_9(ptr, viewId))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd014e196u, 0xe50u, 0x4843u, 0xa5d2c22897c8845auL)
    }
}

private fun abiIObjectModelProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IObjectModelProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getUnderlyingObjectModel(): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIObjectModelProvider_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3ca36b9u, 0x793u, 0x4ed0u, 0xbbf49ff4e0f98f80uL)
    }
}

private fun abiIRangeValueProvider_6_25022(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeValueProvider_7_25023(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeValueProvider_8_25024(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeValueProvider_9_25025(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeValueProvider_10_25026(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeValueProvider_11_25027(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeValueProvider_12_25028(self: COpaquePointer?, a0: Double): Int = method(self, 12).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

class IRangeValueProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val isReadOnly: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRangeValueProvider_6_25022(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val largeChange: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIRangeValueProvider_7_25023(ptr, out.ptr))
        out.value
    }
    val maximum: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIRangeValueProvider_8_25024(ptr, out.ptr))
        out.value
    }
    val minimum: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIRangeValueProvider_9_25025(ptr, out.ptr))
        out.value
    }
    val smallChange: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIRangeValueProvider_10_25026(ptr, out.ptr))
        out.value
    }
    val value: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIRangeValueProvider_11_25027(ptr, out.ptr))
        out.value
    }
    fun setValue(value0: Double): Unit = memScoped {
        checkHresult(abiIRangeValueProvider_12_25028(ptr, value0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x838a34a8u, 0x7d5fu, 0x4079u, 0xaf03c3d015e93413uL)
    }
}

class IRawElementProviderSimple(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec752224u, 0x9b77u, 0x4720u, 0xbb214ac89fdb1afduL)
    }
}

private fun abiIScrollItemProvider_6_25029(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IScrollItemProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    fun scrollIntoView(): Unit = memScoped {
        checkHresult(abiIScrollItemProvider_6_25029(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a3ec090u, 0x5d2cu, 0x4e42u, 0x9ee69d58db100b55uL)
    }
}

private fun abiIScrollProvider_6_25030(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollProvider_7_25031(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollProvider_8_25032(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollProvider_9_25033(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollProvider_10_25034(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollProvider_11_25035(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollProvider_12_25036(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIScrollProvider_13_25037(self: COpaquePointer?, a0: Double, a1: Double): Int = method(self, 13).toCPointer<CFunction<(Long, Double, Double) -> Int>>()!!(address(self), a0, a1)

class IScrollProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val horizontallyScrollable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIScrollProvider_6_25030(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val horizontalScrollPercent: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIScrollProvider_7_25031(ptr, out.ptr))
        out.value
    }
    val horizontalViewSize: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIScrollProvider_8_25032(ptr, out.ptr))
        out.value
    }
    val verticallyScrollable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIScrollProvider_9_25033(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val verticalScrollPercent: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIScrollProvider_10_25034(ptr, out.ptr))
        out.value
    }
    val verticalViewSize: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIScrollProvider_11_25035(ptr, out.ptr))
        out.value
    }
    fun scroll(horizontalAmount: Int, verticalAmount: Int): Unit = memScoped {
        checkHresult(abiIScrollProvider_12_25036(ptr, horizontalAmount, verticalAmount))
        Unit
    }
    fun setScrollPercent(horizontalPercent: Double, verticalPercent: Double): Unit = memScoped {
        checkHresult(abiIScrollProvider_13_25037(ptr, horizontalPercent, verticalPercent))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)
    }
}

private fun abiISelectionItemProvider_6_25038(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelectionItemProvider_7_25039(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelectionItemProvider_8_25040(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISelectionItemProvider_9_25041(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISelectionItemProvider_10_25042(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class ISelectionItemProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val isSelected: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISelectionItemProvider_6_25038(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val selectionContainer: windows.ui.xaml.automation.provider.IRawElementProviderSimple? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISelectionItemProvider_7_25039(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.provider.IRawElementProviderSimple(it) }
    }
    fun addToSelection(): Unit = memScoped {
        checkHresult(abiISelectionItemProvider_8_25040(ptr))
        Unit
    }
    fun removeFromSelection(): Unit = memScoped {
        checkHresult(abiISelectionItemProvider_9_25041(ptr))
        Unit
    }
    fun select(): Unit = memScoped {
        checkHresult(abiISelectionItemProvider_10_25042(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a4977c1u, 0x830du, 0x42d2u, 0xbf62042ebddecc19uL)
    }
}

private fun abiISelectionProvider_6_25043(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelectionProvider_7_25044(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ISelectionProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val canSelectMultiple: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISelectionProvider_6_25043(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isSelectionRequired: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISelectionProvider_7_25044(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f018fcau, 0xb944u, 0x4395u, 0x8de188f674af51d3uL)
    }
}

private fun abiISpreadsheetItemProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ISpreadsheetItemProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val formula: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpreadsheetItemProvider_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xebde8f92u, 0x6015u, 0x4826u, 0xb71947521a81c67euL)
    }
}

private fun abiISpreadsheetProvider_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ISpreadsheetProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getItemByName(name: String): windows.ui.xaml.automation.provider.IRawElementProviderSimple? = memScoped {
        val h0 = hstringOf(name)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpreadsheetProvider_6(ptr, h0, out.ptr))
        out.value?.let { windows.ui.xaml.automation.provider.IRawElementProviderSimple(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15359093u, 0xbd99u, 0x4cfdu, 0x9f073b14b315e23duL)
    }
}

private fun abiIStylesProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStylesProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStylesProvider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStylesProvider_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStylesProvider_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStylesProvider_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStylesProvider_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IStylesProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val extendedProperties: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStylesProvider_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val fillColor: windows.ui.Color get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStylesProvider_7(ptr, out))
        windows.ui.Color.read(out)
    }
    val fillPatternColor: windows.ui.Color get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStylesProvider_8(ptr, out))
        windows.ui.Color.read(out)
    }
    val fillPatternStyle: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStylesProvider_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val shape: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStylesProvider_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val styleId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStylesProvider_11(ptr, out.ptr))
        out.value
    }
    val styleName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStylesProvider_12(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a5b7a17u, 0x7c01u, 0x4becu, 0x9cd42dfa7dc246cduL)
    }
}

private fun abiISynchronizedInputProvider_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISynchronizedInputProvider_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class ISynchronizedInputProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    fun cancel(): Unit = memScoped {
        checkHresult(abiISynchronizedInputProvider_6(ptr))
        Unit
    }
    fun startListening(inputType: Int): Unit = memScoped {
        checkHresult(abiISynchronizedInputProvider_7(ptr, inputType))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d60cecbu, 0xda54u, 0x4aa3u, 0xb915e3244427d4acuL)
    }
}

class ITableItemProvider(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b2c49cdu, 0x1de2u, 0x4ee2u, 0xa3e1fb553559d15duL)
    }
}

private fun abiITableProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ITableProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val rowOrColumnMajor: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITableProvider_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7a8ed399u, 0x6824u, 0x4595u, 0xbab3464bc9a04417uL)
    }
}

private fun abiITextChildProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextChildProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ITextChildProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val textContainer: windows.ui.xaml.automation.provider.IRawElementProviderSimple? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextChildProvider_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.provider.IRawElementProviderSimple(it) }
    }
    val textRange: windows.ui.xaml.automation.provider.ITextRangeProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextChildProvider_7(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.provider.ITextRangeProvider(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1133c336u, 0xa89bu, 0x4130u, 0x9be655e33334f557uL)
    }
}

private fun abiITextEditProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextEditProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ITextEditProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getActiveComposition(): windows.ui.xaml.automation.provider.ITextRangeProvider? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextEditProvider_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.provider.ITextRangeProvider(it) }
    }
    fun getConversionTarget(): windows.ui.xaml.automation.provider.ITextRangeProvider? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextEditProvider_7(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.provider.ITextRangeProvider(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea3605b4u, 0x3a05u, 0x400eu, 0xb5f94e91b40f6176uL)
    }
}

private fun abiITextProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextProvider_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextProvider_11(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

class ITextProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val documentRange: windows.ui.xaml.automation.provider.ITextRangeProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextProvider_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.provider.ITextRangeProvider(it) }
    }
    val supportedTextSelection: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextProvider_7(ptr, out.ptr))
        out.value
    }
    fun rangeFromChild(childElement: windows.ui.xaml.automation.provider.IRawElementProviderSimple?): windows.ui.xaml.automation.provider.ITextRangeProvider? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextProvider_10(ptr, childElement?.ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.provider.ITextRangeProvider(it) }
    }
    fun rangeFromPoint(screenLocation: windows.foundation.Point): windows.ui.xaml.automation.provider.ITextRangeProvider? = memScoped {
        val s0 = allocArray<LongVar>(1)
        screenLocation.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextProvider_11(ptr, byValue(s0, 8L), out.ptr))
        out.value?.let { windows.ui.xaml.automation.provider.ITextRangeProvider(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb5bbc9fu, 0x4807u, 0x4f2au, 0x86781b13f3c60e22uL)
    }
}

private fun abiITextProvider2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ITextProvider2(ptr: COpaquePointer) : Inspectable(ptr) {
    fun rangeFromAnnotation(annotationElement: windows.ui.xaml.automation.provider.IRawElementProviderSimple?): windows.ui.xaml.automation.provider.ITextRangeProvider? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextProvider2_6(ptr, annotationElement?.ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.provider.ITextRangeProvider(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf1d48bcu, 0x487u, 0x4e7fu, 0x9d5ef09e77e41246uL)
    }
}

private fun abiITextRangeProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRangeProvider_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextRangeProvider_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2, address(a3))

private fun abiITextRangeProvider_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRangeProvider_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UByte, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2.toInt(), address(a3))

private fun abiITextRangeProvider_11(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: UByte, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiITextRangeProvider_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextRangeProvider_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRangeProvider_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextRangeProvider_16(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiITextRangeProvider_17(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiITextRangeProvider_18(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2)

private fun abiITextRangeProvider_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextRangeProvider_20(self: COpaquePointer?): Int = method(self, 20).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextRangeProvider_21(self: COpaquePointer?): Int = method(self, 21).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextRangeProvider_22(self: COpaquePointer?, a0: UByte): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class ITextRangeProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    fun clone(): windows.ui.xaml.automation.provider.ITextRangeProvider? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextRangeProvider_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.provider.ITextRangeProvider(it) }
    }
    fun compare(textRangeProvider: Inspectable?): Boolean = memScoped {
        val q0 = textRangeProvider?.let { query(it.ptr, guidOf(0x274688du, 0x6e9u, 0x4f66u, 0x944628a5be98fbd0uL)) }
        val out = alloc<UByteVar>()
        checkHresult(abiITextRangeProvider_7(ptr, q0, out.ptr))
        out.value.toInt() != 0
    }
    fun compareEndpoints(endpoint: Int, textRangeProvider: Inspectable?, targetEndpoint: Int): Int = memScoped {
        val q1 = textRangeProvider?.let { query(it.ptr, guidOf(0x274688du, 0x6e9u, 0x4f66u, 0x944628a5be98fbd0uL)) }
        val out = alloc<IntVar>()
        checkHresult(abiITextRangeProvider_8(ptr, endpoint, q1, targetEndpoint, out.ptr))
        out.value
    }
    fun expandToEnclosingUnit(unit: Int): Unit = memScoped {
        checkHresult(abiITextRangeProvider_9(ptr, unit))
        Unit
    }
    fun findAttribute(attributeId: Int, value0: Inspectable?, backward: Boolean): windows.ui.xaml.automation.provider.ITextRangeProvider? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextRangeProvider_10(ptr, attributeId, value0?.ptr, (if (backward) 1 else 0).toUByte(), out.ptr))
        out.value?.let { windows.ui.xaml.automation.provider.ITextRangeProvider(it) }
    }
    fun findText(text: String, backward: Boolean, ignoreCase: Boolean): windows.ui.xaml.automation.provider.ITextRangeProvider? = memScoped {
        val h0 = hstringOf(text)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextRangeProvider_11(ptr, h0, (if (backward) 1 else 0).toUByte(), (if (ignoreCase) 1 else 0).toUByte(), out.ptr))
        out.value?.let { windows.ui.xaml.automation.provider.ITextRangeProvider(it) }
    }
    fun getAttributeValue(attributeId: Int): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextRangeProvider_12(ptr, attributeId, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun getEnclosingElement(): windows.ui.xaml.automation.provider.IRawElementProviderSimple? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextRangeProvider_14(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.provider.IRawElementProviderSimple(it) }
    }
    fun getText(maxLength: Int): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextRangeProvider_15(ptr, maxLength, out.ptr))
        takeHstring(out.value)
    }
    fun move(unit: Int, count: Int): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRangeProvider_16(ptr, unit, count, out.ptr))
        out.value
    }
    fun moveEndpointByUnit(endpoint: Int, unit: Int, count: Int): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRangeProvider_17(ptr, endpoint, unit, count, out.ptr))
        out.value
    }
    fun moveEndpointByRange(endpoint: Int, textRangeProvider: Inspectable?, targetEndpoint: Int): Unit = memScoped {
        val q1 = textRangeProvider?.let { query(it.ptr, guidOf(0x274688du, 0x6e9u, 0x4f66u, 0x944628a5be98fbd0uL)) }
        checkHresult(abiITextRangeProvider_18(ptr, endpoint, q1, targetEndpoint))
        Unit
    }
    fun select(): Unit = memScoped {
        checkHresult(abiITextRangeProvider_19(ptr))
        Unit
    }
    fun addToSelection(): Unit = memScoped {
        checkHresult(abiITextRangeProvider_20(ptr))
        Unit
    }
    fun removeFromSelection(): Unit = memScoped {
        checkHresult(abiITextRangeProvider_21(ptr))
        Unit
    }
    fun scrollIntoView(alignToTop: Boolean): Unit = memScoped {
        checkHresult(abiITextRangeProvider_22(ptr, (if (alignToTop) 1 else 0).toUByte()))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x274688du, 0x6e9u, 0x4f66u, 0x944628a5be98fbd0uL)
    }
}

private fun abiITextRangeProvider2_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class ITextRangeProvider2(ptr: COpaquePointer) : Inspectable(ptr) {
    fun showContextMenu(): Unit = memScoped {
        checkHresult(abiITextRangeProvider2_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3be3dfbu, 0x9f54u, 0x4642u, 0xa7a55c18d5ee2a3fuL)
    }
}

private fun abiIToggleProvider_6_25083(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToggleProvider_7_25084(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IToggleProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val toggleState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIToggleProvider_6_25083(ptr, out.ptr))
        out.value
    }
    fun toggle(): Unit = memScoped {
        checkHresult(abiIToggleProvider_7_25084(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x93b88290u, 0x656fu, 0x44f7u, 0xaeaf78b8f944d062uL)
    }
}

private fun abiITransformProvider_6_25085(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformProvider_7_25086(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformProvider_8_25087(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformProvider_9_25088(self: COpaquePointer?, a0: Double, a1: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double, Double) -> Int>>()!!(address(self), a0, a1)

private fun abiITransformProvider_10_25089(self: COpaquePointer?, a0: Double, a1: Double): Int = method(self, 10).toCPointer<CFunction<(Long, Double, Double) -> Int>>()!!(address(self), a0, a1)

private fun abiITransformProvider_11_25090(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

class ITransformProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val canMove: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITransformProvider_6_25085(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canResize: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITransformProvider_7_25086(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canRotate: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITransformProvider_8_25087(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun move(x: Double, y: Double): Unit = memScoped {
        checkHresult(abiITransformProvider_9_25088(ptr, x, y))
        Unit
    }
    fun resize(width: Double, height: Double): Unit = memScoped {
        checkHresult(abiITransformProvider_10_25089(ptr, width, height))
        Unit
    }
    fun rotate(degrees: Double): Unit = memScoped {
        checkHresult(abiITransformProvider_11_25090(ptr, degrees))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79670fddu, 0xf6a9u, 0x4a65u, 0xaf17861db799a2dauL)
    }
}

private fun abiITransformProvider2_6_25091(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformProvider2_7_25092(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformProvider2_8_25093(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformProvider2_9_25094(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformProvider2_10_25095(self: COpaquePointer?, a0: Double): Int = method(self, 10).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiITransformProvider2_11_25096(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class ITransformProvider2(ptr: COpaquePointer) : Inspectable(ptr) {
    val canZoom: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITransformProvider2_6_25091(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val zoomLevel: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiITransformProvider2_7_25092(ptr, out.ptr))
        out.value
    }
    val maxZoom: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiITransformProvider2_8_25093(ptr, out.ptr))
        out.value
    }
    val minZoom: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiITransformProvider2_9_25094(ptr, out.ptr))
        out.value
    }
    fun zoom(zoom: Double): Unit = memScoped {
        checkHresult(abiITransformProvider2_10_25095(ptr, zoom))
        Unit
    }
    fun zoomByUnit(zoomUnit: Int): Unit = memScoped {
        checkHresult(abiITransformProvider2_11_25096(ptr, zoomUnit))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8b11756u, 0xa39fu, 0x4e97u, 0x8c7dc1ea8dd633c5uL)
    }
}

private fun abiIValueProvider_6_25097(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValueProvider_7_25098(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValueProvider_8_25099(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IValueProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val isReadOnly: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIValueProvider_6_25097(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val value: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIValueProvider_7_25098(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun setValue(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIValueProvider_8_25099(ptr, h0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2086b7a7u, 0xac0eu, 0x47d1u, 0xab9b2a64292afdf8uL)
    }
}

private fun abiIVirtualizedItemProvider_6_25100(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVirtualizedItemProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    fun realize(): Unit = memScoped {
        checkHresult(abiIVirtualizedItemProvider_6_25100(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17d4a04bu, 0xd658u, 0x48e0u, 0xa5745a516c58dfa7uL)
    }
}

private fun abiIWindowProvider_6_25101(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowProvider_7_25102(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowProvider_8_25103(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowProvider_9_25104(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowProvider_10_25105(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowProvider_11_25106(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowProvider_12_25107(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWindowProvider_13_25108(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWindowProvider_14_25109(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class IWindowProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val isModal: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowProvider_6_25101(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isTopmost: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowProvider_7_25102(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val maximizable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowProvider_8_25103(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val minimizable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowProvider_9_25104(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val interactionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWindowProvider_10_25105(ptr, out.ptr))
        out.value
    }
    val visualState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWindowProvider_11_25106(ptr, out.ptr))
        out.value
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIWindowProvider_12_25107(ptr))
        Unit
    }
    fun setVisualState(state: Int): Unit = memScoped {
        checkHresult(abiIWindowProvider_13_25108(ptr, state))
        Unit
    }
    fun waitForInputIdle(milliseconds: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowProvider_14_25109(ptr, milliseconds, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1baa8b3du, 0x38cfu, 0x415au, 0x85d320e43a0ec1b1uL)
    }
}

