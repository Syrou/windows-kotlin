@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.xaml.automation.peers

import kotlinx.cinterop.*
import windows.runtime.*

object AccessibilityView {
    const val Raw: Int = 0
    const val Control: Int = 1
    const val Content: Int = 2
}

private fun abiIToggleProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToggleProvider_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIExpandCollapseProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExpandCollapseProvider_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIExpandCollapseProvider_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWindowProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowProvider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowProvider_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowProvider_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowProvider_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowProvider_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWindowProvider_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWindowProvider_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class AppBarAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    val toggleState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIToggleProvider_6(query(this@AppBarAutomationPeer.ptr, guidOf(0x93b88290u, 0x656fu, 0x44f7u, 0xaeaf78b8f944d062uL)), out.ptr))
        out.value
    }
    fun toggle(): Unit = memScoped {
        checkHresult(abiIToggleProvider_7(query(this@AppBarAutomationPeer.ptr, guidOf(0x93b88290u, 0x656fu, 0x44f7u, 0xaeaf78b8f944d062uL))))
        Unit
    }
    val expandCollapseState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIExpandCollapseProvider_6(query(this@AppBarAutomationPeer.ptr, guidOf(0x49ac8399u, 0xd626u, 0x4543u, 0x94b9a6d9a9593af6uL)), out.ptr))
        out.value
    }
    fun collapse(): Unit = memScoped {
        checkHresult(abiIExpandCollapseProvider_7(query(this@AppBarAutomationPeer.ptr, guidOf(0x49ac8399u, 0xd626u, 0x4543u, 0x94b9a6d9a9593af6uL))))
        Unit
    }
    fun expand(): Unit = memScoped {
        checkHresult(abiIExpandCollapseProvider_8(query(this@AppBarAutomationPeer.ptr, guidOf(0x49ac8399u, 0xd626u, 0x4543u, 0x94b9a6d9a9593af6uL))))
        Unit
    }
    val isModal: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowProvider_6(query(this@AppBarAutomationPeer.ptr, guidOf(0x1baa8b3du, 0x38cfu, 0x415au, 0x85d320e43a0ec1b1uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isTopmost: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowProvider_7(query(this@AppBarAutomationPeer.ptr, guidOf(0x1baa8b3du, 0x38cfu, 0x415au, 0x85d320e43a0ec1b1uL)), out.ptr))
        out.value.toInt() != 0
    }
    val maximizable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowProvider_8(query(this@AppBarAutomationPeer.ptr, guidOf(0x1baa8b3du, 0x38cfu, 0x415au, 0x85d320e43a0ec1b1uL)), out.ptr))
        out.value.toInt() != 0
    }
    val minimizable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowProvider_9(query(this@AppBarAutomationPeer.ptr, guidOf(0x1baa8b3du, 0x38cfu, 0x415au, 0x85d320e43a0ec1b1uL)), out.ptr))
        out.value.toInt() != 0
    }
    val interactionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWindowProvider_10(query(this@AppBarAutomationPeer.ptr, guidOf(0x1baa8b3du, 0x38cfu, 0x415au, 0x85d320e43a0ec1b1uL)), out.ptr))
        out.value
    }
    val visualState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWindowProvider_11(query(this@AppBarAutomationPeer.ptr, guidOf(0x1baa8b3du, 0x38cfu, 0x415au, 0x85d320e43a0ec1b1uL)), out.ptr))
        out.value
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIWindowProvider_12(query(this@AppBarAutomationPeer.ptr, guidOf(0x1baa8b3du, 0x38cfu, 0x415au, 0x85d320e43a0ec1b1uL))))
        Unit
    }
    fun setVisualState(state: Int): Unit = memScoped {
        checkHresult(abiIWindowProvider_13(query(this@AppBarAutomationPeer.ptr, guidOf(0x1baa8b3du, 0x38cfu, 0x415au, 0x85d320e43a0ec1b1uL)), state))
        Unit
    }
    fun waitForInputIdle(milliseconds: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowProvider_14(query(this@AppBarAutomationPeer.ptr, guidOf(0x1baa8b3du, 0x38cfu, 0x415au, 0x85d320e43a0ec1b1uL)), milliseconds, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8b4acfebu, 0x89fau, 0x4f13u, 0x84be35ca5b7c9590uL)
    }
}

class AppBarButtonAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    val expandCollapseState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIExpandCollapseProvider_6(query(this@AppBarButtonAutomationPeer.ptr, guidOf(0x49ac8399u, 0xd626u, 0x4543u, 0x94b9a6d9a9593af6uL)), out.ptr))
        out.value
    }
    fun collapse(): Unit = memScoped {
        checkHresult(abiIExpandCollapseProvider_7(query(this@AppBarButtonAutomationPeer.ptr, guidOf(0x49ac8399u, 0xd626u, 0x4543u, 0x94b9a6d9a9593af6uL))))
        Unit
    }
    fun expand(): Unit = memScoped {
        checkHresult(abiIExpandCollapseProvider_8(query(this@AppBarButtonAutomationPeer.ptr, guidOf(0x49ac8399u, 0xd626u, 0x4543u, 0x94b9a6d9a9593af6uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x443262b2u, 0x4f6du, 0x4b76u, 0x9d2e3eff777e8864uL)
    }
}

class AppBarToggleButtonAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8464efadu, 0x9655u, 0x4affu, 0x955063ae9ec8fe9cuL)
    }
}

private fun abiIInvokeProvider_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAutoSuggestBoxAutomationPeerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class AutoSuggestBoxAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(owner: windows.ui.xaml.controls.AutoSuggestBox?) : this(newAutoSuggestBoxAutomationPeer0(owner))
    fun invoke(): Unit = memScoped {
        checkHresult(abiIInvokeProvider_6(query(this@AutoSuggestBoxAutomationPeer.ptr, guidOf(0xf7d1a187u, 0xb13cu, 0x4540u, 0xb09e6778e2dc9ba5uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f32c302u, 0xf99bu, 0x491du, 0x9726a5e181643efauL)
    }
}

private fun newAutoSuggestBoxAutomationPeer0(owner: windows.ui.xaml.controls.AutoSuggestBox?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIAutoSuggestBoxAutomationPeerFactory_6(factory("Windows.UI.Xaml.Automation.Peers.AutoSuggestBoxAutomationPeer", guidOf(0x80046849u, 0x18e7u, 0x4475u, 0xb3624bbd53d24562uL)), owner?.ptr, out.ptr))
    out.value!!
}

object AutomationControlType {
    const val Button: Int = 0
    const val Calendar: Int = 1
    const val CheckBox: Int = 2
    const val ComboBox: Int = 3
    const val Edit: Int = 4
    const val Hyperlink: Int = 5
    const val Image: Int = 6
    const val ListItem: Int = 7
    const val List: Int = 8
    const val Menu: Int = 9
    const val MenuBar: Int = 10
    const val MenuItem: Int = 11
    const val ProgressBar: Int = 12
    const val RadioButton: Int = 13
    const val ScrollBar: Int = 14
    const val Slider: Int = 15
    const val Spinner: Int = 16
    const val StatusBar: Int = 17
    const val Tab: Int = 18
    const val TabItem: Int = 19
    const val Text: Int = 20
    const val ToolBar: Int = 21
    const val ToolTip: Int = 22
    const val Tree: Int = 23
    const val TreeItem: Int = 24
    const val Custom: Int = 25
    const val Group: Int = 26
    const val Thumb: Int = 27
    const val DataGrid: Int = 28
    const val DataItem: Int = 29
    const val Document: Int = 30
    const val SplitButton: Int = 31
    const val Window: Int = 32
    const val Pane: Int = 33
    const val Header: Int = 34
    const val HeaderItem: Int = 35
    const val Table: Int = 36
    const val TitleBar: Int = 37
    const val Separator: Int = 38
    const val SemanticZoom: Int = 39
    const val AppBar: Int = 40
}

object AutomationEvents {
    const val ToolTipOpened: Int = 0
    const val ToolTipClosed: Int = 1
    const val MenuOpened: Int = 2
    const val MenuClosed: Int = 3
    const val AutomationFocusChanged: Int = 4
    const val InvokePatternOnInvoked: Int = 5
    const val SelectionItemPatternOnElementAddedToSelection: Int = 6
    const val SelectionItemPatternOnElementRemovedFromSelection: Int = 7
    const val SelectionItemPatternOnElementSelected: Int = 8
    const val SelectionPatternOnInvalidated: Int = 9
    const val TextPatternOnTextSelectionChanged: Int = 10
    const val TextPatternOnTextChanged: Int = 11
    const val AsyncContentLoaded: Int = 12
    const val PropertyChanged: Int = 13
    const val StructureChanged: Int = 14
    const val DragStart: Int = 15
    const val DragCancel: Int = 16
    const val DragComplete: Int = 17
    const val DragEnter: Int = 18
    const val DragLeave: Int = 19
    const val Dropped: Int = 20
    const val LiveRegionChanged: Int = 21
    const val InputReachedTarget: Int = 22
    const val InputReachedOtherElement: Int = 23
    const val InputDiscarded: Int = 24
    const val WindowClosed: Int = 25
    const val WindowOpened: Int = 26
    const val ConversionTargetChanged: Int = 27
    const val TextEditTextChanged: Int = 28
    const val LayoutInvalidated: Int = 29
}

object AutomationHeadingLevel {
    const val None: Int = 0
    const val Level1: Int = 1
    const val Level2: Int = 2
    const val Level3: Int = 3
    const val Level4: Int = 4
    const val Level5: Int = 5
    const val Level6: Int = 6
    const val Level7: Int = 7
    const val Level8: Int = 8
    const val Level9: Int = 9
}

object AutomationLandmarkType {
    const val None: Int = 0
    const val Custom: Int = 1
    const val Form: Int = 2
    const val Main: Int = 3
    const val Navigation: Int = 4
    const val Search: Int = 5
}

object AutomationLiveSetting {
    const val Off: Int = 0
    const val Polite: Int = 1
    const val Assertive: Int = 2
}

object AutomationNavigationDirection {
    const val Parent: Int = 0
    const val NextSibling: Int = 1
    const val PreviousSibling: Int = 2
    const val FirstChild: Int = 3
    const val LastChild: Int = 4
}

object AutomationNotificationKind {
    const val ItemAdded: Int = 0
    const val ItemRemoved: Int = 1
    const val ActionCompleted: Int = 2
    const val ActionAborted: Int = 3
    const val Other: Int = 4
}

object AutomationNotificationProcessing {
    const val ImportantAll: Int = 0
    const val ImportantMostRecent: Int = 1
    const val All: Int = 2
    const val MostRecent: Int = 3
    const val CurrentThenMostRecent: Int = 4
}

object AutomationOrientation {
    const val None: Int = 0
    const val Horizontal: Int = 1
    const val Vertical: Int = 2
}

private fun abiIAutomationPeer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAutomationPeer_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAutomationPeer_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAutomationPeer_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_AutomationPeer: CValue<GUID> get() = guidOf(0xa8d8a409u, 0x9130u, 0x5e14u, 0x84260782aaf01608uL)

private fun abiIVector_1_6_24825(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_24826(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_AutomationPeer: CValue<GUID> get() = guidOf(0xb56a6076u, 0x19e2u, 0x50c1u, 0x930f825bfc39635cuL)

private fun abiIVectorView_1_6_24827(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_24828(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_AutomationPeer(ptr: COpaquePointer) : ComVector<windows.ui.xaml.automation.peers.AutomationPeer?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.automation.peers.AutomationPeer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_24827(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.AutomationPeer(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_24828(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb56a6076u, 0x19e2u, 0x50c1u, 0x930f825bfc39635cuL)
    }
}

private fun abiIVector_1_8_24829(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_24830(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_24831(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_24832(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_24833(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_24834(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_24835(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_AutomationPeer(ptr: COpaquePointer) : ComVector<windows.ui.xaml.automation.peers.AutomationPeer?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.automation.peers.AutomationPeer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_24825(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.AutomationPeer(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_24826(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.automation.peers.IVectorView_AutomationPeer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_24829(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.IVectorView_AutomationPeer(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.automation.peers.AutomationPeer?): Unit = memScoped {
        checkHresult(abiIVector_1_10_24830(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.automation.peers.AutomationPeer?): Unit = memScoped {
        checkHresult(abiIVector_1_11_24831(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_24832(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.automation.peers.AutomationPeer?): Unit = memScoped {
        checkHresult(abiIVector_1_13_24833(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_24834(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_24835(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8d8a409u, 0x9130u, 0x5e14u, 0x84260782aaf01608uL)
    }
}

private fun abiIAutomationPeer_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer_34(self: COpaquePointer?): Int = method(self, 34).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAutomationPeer_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer_36(self: COpaquePointer?): Int = method(self, 36).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAutomationPeer_37(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAutomationPeer_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer3_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAutomationPeer3_7(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAutomationPeer3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer3_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAutomationPeer3_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_AutomationPeerAnnotation: CValue<GUID> get() = guidOf(0xd353f885u, 0x4bf0u, 0x5dc2u, 0x878eec7a394ee880uL)

val IID_IVectorView_AutomationPeerAnnotation: CValue<GUID> get() = guidOf(0x775c79u, 0x589bu, 0x5c36u, 0xae722e7aab0270c6uL)

class IVectorView_AutomationPeerAnnotation(ptr: COpaquePointer) : ComVector<windows.ui.xaml.automation.peers.AutomationPeerAnnotation?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.automation.peers.AutomationPeerAnnotation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_24827(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.AutomationPeerAnnotation(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_24828(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x775c79u, 0x589bu, 0x5c36u, 0xae722e7aab0270c6uL)
    }
}

class IVector_AutomationPeerAnnotation(ptr: COpaquePointer) : ComVector<windows.ui.xaml.automation.peers.AutomationPeerAnnotation?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.automation.peers.AutomationPeerAnnotation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_24825(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.AutomationPeerAnnotation(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_24826(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.automation.peers.IVectorView_AutomationPeerAnnotation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_24829(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.IVectorView_AutomationPeerAnnotation(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.automation.peers.AutomationPeerAnnotation?): Unit = memScoped {
        checkHresult(abiIVector_1_10_24830(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.automation.peers.AutomationPeerAnnotation?): Unit = memScoped {
        checkHresult(abiIVector_1_11_24831(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_24832(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.automation.peers.AutomationPeerAnnotation?): Unit = memScoped {
        checkHresult(abiIVector_1_13_24833(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_24834(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_24835(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd353f885u, 0x4bf0u, 0x5dc2u, 0x878eec7a394ee880uL)
    }
}

private fun abiIAutomationPeer3_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer3_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_24827(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_24828(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIAutomationPeer3_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAutomationPeer3_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer3_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer3_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer3_17(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAutomationPeer4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer5_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer5_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer6_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer7_6(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

private fun abiIAutomationPeer8_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeer9_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerProtected_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPeerProtected_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPeerOverrides_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAutomationPeerOverrides_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides_30(self: COpaquePointer?): Int = method(self, 30).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAutomationPeerOverrides_31(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAutomationPeerOverrides_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides2_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAutomationPeerOverrides2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides3_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAutomationPeerOverrides3_7(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAutomationPeerOverrides3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides3_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides3_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides3_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides5_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides5_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_AutomationPeer: CValue<GUID> get() = guidOf(0x7f67a4e2u, 0x96e0u, 0x522bu, 0x871014c42d834f1euL)

val IID_IIterator_AutomationPeer: CValue<GUID> get() = guidOf(0x1f93cd7au, 0x8075u, 0x5ba9u, 0xbc3eb04a94e14bc0uL)

private fun abiIIterator_1_6_24923(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_24924(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_24925(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_AutomationPeer(ptr: COpaquePointer) : ComIterator<windows.ui.xaml.automation.peers.AutomationPeer?>(ptr) {
    override val current: windows.ui.xaml.automation.peers.AutomationPeer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_24923(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.AutomationPeer(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_24924(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_24925(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f93cd7au, 0x8075u, 0x5ba9u, 0xbc3eb04a94e14bc0uL)
    }
}

private fun abiIIterable_1_6_24926(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_AutomationPeer(ptr: COpaquePointer) : ComIterable<windows.ui.xaml.automation.peers.AutomationPeer?>(ptr) {
    override fun first(): windows.ui.xaml.automation.peers.IIterator_AutomationPeer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_24926(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.IIterator_AutomationPeer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7f67a4e2u, 0x96e0u, 0x522bu, 0x871014c42d834f1euL)
    }
}

private fun abiIAutomationPeerOverrides5_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides5_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides5_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides6_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides8_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerOverrides9_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class RawElementProviderRuntimeId(val part1: UInt, val part2: UInt) {
    fun write(memory: COpaquePointer) {
        fieldAt<UIntVar>(memory, 0L).value = part1
        fieldAt<UIntVar>(memory, 4L).value = part2
    }

    companion object {
        fun read(memory: COpaquePointer): RawElementProviderRuntimeId = RawElementProviderRuntimeId(fieldAt<UIntVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 4L).value)
    }
}

private fun abiIAutomationPeerStatics_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class AutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    var eventsSource: windows.ui.xaml.automation.peers.AutomationPeer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeer_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.AutomationPeer(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIAutomationPeer_7(ptr, value?.ptr))
        }
    fun getPattern(patternInterface: Int): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeer_8(ptr, patternInterface, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun raiseAutomationEvent(eventId: Int): Unit = memScoped {
        checkHresult(abiIAutomationPeer_9(ptr, eventId))
        Unit
    }
    fun raisePropertyChangedEvent(automationProperty: windows.ui.xaml.automation.AutomationProperty?, oldValue: Inspectable?, newValue: Inspectable?): Unit = memScoped {
        checkHresult(abiIAutomationPeer_10(ptr, automationProperty?.ptr, oldValue?.ptr, newValue?.ptr))
        Unit
    }
    fun getAcceleratorKey(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeer_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getAccessKey(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeer_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getAutomationControlType(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAutomationPeer_13(ptr, out.ptr))
        out.value
    }
    fun getAutomationId(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeer_14(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getBoundingRectangle(): windows.foundation.Rect = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIAutomationPeer_15(ptr, out))
        windows.foundation.Rect.read(out)
    }
    fun getChildren(): windows.ui.xaml.automation.peers.IVector_AutomationPeer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeer_16(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.IVector_AutomationPeer(it) }
    }
    fun getClassName(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeer_17(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getClickablePoint(): windows.foundation.Point = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAutomationPeer_18(ptr, out))
        windows.foundation.Point.read(out)
    }
    fun getHelpText(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeer_19(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getItemStatus(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeer_20(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getItemType(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeer_21(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getLabeledBy(): windows.ui.xaml.automation.peers.AutomationPeer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeer_22(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.AutomationPeer(it) }
    }
    fun getLocalizedControlType(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeer_23(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getName(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeer_24(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getOrientation(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAutomationPeer_25(ptr, out.ptr))
        out.value
    }
    fun hasKeyboardFocus(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutomationPeer_26(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun isContentElement(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutomationPeer_27(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun isControlElement(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutomationPeer_28(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun isEnabled(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutomationPeer_29(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun isKeyboardFocusable(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutomationPeer_30(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun isOffscreen(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutomationPeer_31(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun isPassword(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutomationPeer_32(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun isRequiredForForm(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutomationPeer_33(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun setFocus(): Unit = memScoped {
        checkHresult(abiIAutomationPeer_34(ptr))
        Unit
    }
    fun getParent(): windows.ui.xaml.automation.peers.AutomationPeer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeer_35(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.AutomationPeer(it) }
    }
    fun invalidatePeer(): Unit = memScoped {
        checkHresult(abiIAutomationPeer_36(ptr))
        Unit
    }
    fun getPeerFromPoint(point: windows.foundation.Point): windows.ui.xaml.automation.peers.AutomationPeer? = memScoped {
        val s0 = allocArray<LongVar>(1)
        point.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeer_37(ptr, byValue(s0, 8L), out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.AutomationPeer(it) }
    }
    fun getLiveSetting(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAutomationPeer_38(ptr, out.ptr))
        out.value
    }
    fun navigate(direction: Int): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeer3_6(query(this@AutomationPeer.ptr, guidOf(0xd3cfb977u, 0x84u, 0x41d7u, 0xa22128158d3bc32cuL)), direction, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun getElementFromPoint(pointInWindowCoordinates: windows.foundation.Point): Inspectable? = memScoped {
        val s0 = allocArray<LongVar>(1)
        pointInWindowCoordinates.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeer3_7(query(this@AutomationPeer.ptr, guidOf(0xd3cfb977u, 0x84u, 0x41d7u, 0xa22128158d3bc32cuL)), byValue(s0, 8L), out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun getFocusedElement(): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeer3_8(query(this@AutomationPeer.ptr, guidOf(0xd3cfb977u, 0x84u, 0x41d7u, 0xa22128158d3bc32cuL)), out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun showContextMenu(): Unit = memScoped {
        checkHresult(abiIAutomationPeer3_9(query(this@AutomationPeer.ptr, guidOf(0xd3cfb977u, 0x84u, 0x41d7u, 0xa22128158d3bc32cuL))))
        Unit
    }
    fun getControlledPeers(): windows.ui.xaml.automation.peers.IVectorView_AutomationPeer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeer3_10(query(this@AutomationPeer.ptr, guidOf(0xd3cfb977u, 0x84u, 0x41d7u, 0xa22128158d3bc32cuL)), out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.IVectorView_AutomationPeer(it) }
    }
    fun getAnnotations(): windows.ui.xaml.automation.peers.IVector_AutomationPeerAnnotation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeer3_11(query(this@AutomationPeer.ptr, guidOf(0xd3cfb977u, 0x84u, 0x41d7u, 0xa22128158d3bc32cuL)), out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.IVector_AutomationPeerAnnotation(it) }
    }
    fun setParent(peer: windows.ui.xaml.automation.peers.AutomationPeer?): Unit = memScoped {
        checkHresult(abiIAutomationPeer3_12(query(this@AutomationPeer.ptr, guidOf(0xd3cfb977u, 0x84u, 0x41d7u, 0xa22128158d3bc32cuL)), peer?.ptr))
        Unit
    }
    fun raiseTextEditTextChangedEvent(automationTextEditChangeType: Int, changedData: Inspectable?): Unit = memScoped {
        val q1 = changedData?.let { query(it.ptr, guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)) }
        checkHresult(abiIAutomationPeer3_13(query(this@AutomationPeer.ptr, guidOf(0xd3cfb977u, 0x84u, 0x41d7u, 0xa22128158d3bc32cuL)), automationTextEditChangeType, q1))
        Unit
    }
    fun getPositionInSet(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAutomationPeer3_14(query(this@AutomationPeer.ptr, guidOf(0xd3cfb977u, 0x84u, 0x41d7u, 0xa22128158d3bc32cuL)), out.ptr))
        out.value
    }
    fun getSizeOfSet(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAutomationPeer3_15(query(this@AutomationPeer.ptr, guidOf(0xd3cfb977u, 0x84u, 0x41d7u, 0xa22128158d3bc32cuL)), out.ptr))
        out.value
    }
    fun getLevel(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAutomationPeer3_16(query(this@AutomationPeer.ptr, guidOf(0xd3cfb977u, 0x84u, 0x41d7u, 0xa22128158d3bc32cuL)), out.ptr))
        out.value
    }
    fun raiseStructureChangedEvent(structureChangeType: Int, child: windows.ui.xaml.automation.peers.AutomationPeer?): Unit = memScoped {
        checkHresult(abiIAutomationPeer3_17(query(this@AutomationPeer.ptr, guidOf(0xd3cfb977u, 0x84u, 0x41d7u, 0xa22128158d3bc32cuL)), structureChangeType, child?.ptr))
        Unit
    }
    fun getLandmarkType(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAutomationPeer4_6(query(this@AutomationPeer.ptr, guidOf(0x761ce752u, 0x73c1u, 0x4f44u, 0xbe7543c49ec0d4d5uL)), out.ptr))
        out.value
    }
    fun getLocalizedLandmarkType(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeer4_7(query(this@AutomationPeer.ptr, guidOf(0x761ce752u, 0x73c1u, 0x4f44u, 0xbe7543c49ec0d4d5uL)), out.ptr))
        takeHstring(out.value)
    }
    fun isPeripheral(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutomationPeer5_6(query(this@AutomationPeer.ptr, guidOf(0xf632e1c6u, 0xa3fu, 0x4574u, 0x9fefcdc151765674uL)), out.ptr))
        out.value.toInt() != 0
    }
    fun isDataValidForForm(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutomationPeer5_7(query(this@AutomationPeer.ptr, guidOf(0xf632e1c6u, 0xa3fu, 0x4574u, 0x9fefcdc151765674uL)), out.ptr))
        out.value.toInt() != 0
    }
    fun getFullDescription(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeer5_8(query(this@AutomationPeer.ptr, guidOf(0xf632e1c6u, 0xa3fu, 0x4574u, 0x9fefcdc151765674uL)), out.ptr))
        takeHstring(out.value)
    }
    fun getCulture(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAutomationPeer6_6(query(this@AutomationPeer.ptr, guidOf(0xcaf8608fu, 0x13ffu, 0x42fbu, 0x866d22206434cc6buL)), out.ptr))
        out.value
    }
    fun raiseNotificationEvent(notificationKind: Int, notificationProcessing: Int, displayString: String, activityId: String): Unit = memScoped {
        val h2 = hstringOf(displayString)
        val h3 = hstringOf(activityId)
        checkHresult(abiIAutomationPeer7_6(query(this@AutomationPeer.ptr, guidOf(0x796b3287u, 0xe642u, 0x48abu, 0xb2235208b41da9d6uL)), notificationKind, notificationProcessing, h2, h3))
        Unit
    }
    fun getHeadingLevel(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAutomationPeer8_6(query(this@AutomationPeer.ptr, guidOf(0x5c6a1fe6u, 0x9a55u, 0x4d7fu, 0x9498cfe429e92da8uL)), out.ptr))
        out.value
    }
    fun isDialog(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutomationPeer9_6(query(this@AutomationPeer.ptr, guidOf(0xdf2e0265u, 0x1d74u, 0x57fau, 0x8094f81c2f626b8cuL)), out.ptr))
        out.value.toInt() != 0
    }
    fun peerFromProvider(provider: windows.ui.xaml.automation.provider.IRawElementProviderSimple?): windows.ui.xaml.automation.peers.AutomationPeer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeerProtected_6(query(this@AutomationPeer.ptr, guidOf(0xf4b40e52u, 0x642fu, 0x4629u, 0xa54aea5d2349c448uL)), provider?.ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.AutomationPeer(it) }
    }
    fun providerFromPeer(peer: windows.ui.xaml.automation.peers.AutomationPeer?): windows.ui.xaml.automation.provider.IRawElementProviderSimple? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeerProtected_7(query(this@AutomationPeer.ptr, guidOf(0xf4b40e52u, 0x642fu, 0x4629u, 0xa54aea5d2349c448uL)), peer?.ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.provider.IRawElementProviderSimple(it) }
    }
    fun getPatternCore(patternInterface: Int): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeerOverrides_6(query(this@AutomationPeer.ptr, guidOf(0xbea93e67u, 0xdbeeu, 0x4f7bu, 0xaf0da79aae5333bfuL)), patternInterface, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun getAcceleratorKeyCore(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeerOverrides_7(query(this@AutomationPeer.ptr, guidOf(0xbea93e67u, 0xdbeeu, 0x4f7bu, 0xaf0da79aae5333bfuL)), out.ptr))
        takeHstring(out.value)
    }
    fun getAccessKeyCore(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeerOverrides_8(query(this@AutomationPeer.ptr, guidOf(0xbea93e67u, 0xdbeeu, 0x4f7bu, 0xaf0da79aae5333bfuL)), out.ptr))
        takeHstring(out.value)
    }
    fun getAutomationControlTypeCore(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAutomationPeerOverrides_9(query(this@AutomationPeer.ptr, guidOf(0xbea93e67u, 0xdbeeu, 0x4f7bu, 0xaf0da79aae5333bfuL)), out.ptr))
        out.value
    }
    fun getAutomationIdCore(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeerOverrides_10(query(this@AutomationPeer.ptr, guidOf(0xbea93e67u, 0xdbeeu, 0x4f7bu, 0xaf0da79aae5333bfuL)), out.ptr))
        takeHstring(out.value)
    }
    fun getBoundingRectangleCore(): windows.foundation.Rect = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIAutomationPeerOverrides_11(query(this@AutomationPeer.ptr, guidOf(0xbea93e67u, 0xdbeeu, 0x4f7bu, 0xaf0da79aae5333bfuL)), out))
        windows.foundation.Rect.read(out)
    }
    fun getChildrenCore(): windows.ui.xaml.automation.peers.IVector_AutomationPeer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeerOverrides_12(query(this@AutomationPeer.ptr, guidOf(0xbea93e67u, 0xdbeeu, 0x4f7bu, 0xaf0da79aae5333bfuL)), out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.IVector_AutomationPeer(it) }
    }
    fun getClassNameCore(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeerOverrides_13(query(this@AutomationPeer.ptr, guidOf(0xbea93e67u, 0xdbeeu, 0x4f7bu, 0xaf0da79aae5333bfuL)), out.ptr))
        takeHstring(out.value)
    }
    fun getClickablePointCore(): windows.foundation.Point = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAutomationPeerOverrides_14(query(this@AutomationPeer.ptr, guidOf(0xbea93e67u, 0xdbeeu, 0x4f7bu, 0xaf0da79aae5333bfuL)), out))
        windows.foundation.Point.read(out)
    }
    fun getHelpTextCore(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeerOverrides_15(query(this@AutomationPeer.ptr, guidOf(0xbea93e67u, 0xdbeeu, 0x4f7bu, 0xaf0da79aae5333bfuL)), out.ptr))
        takeHstring(out.value)
    }
    fun getItemStatusCore(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeerOverrides_16(query(this@AutomationPeer.ptr, guidOf(0xbea93e67u, 0xdbeeu, 0x4f7bu, 0xaf0da79aae5333bfuL)), out.ptr))
        takeHstring(out.value)
    }
    fun getItemTypeCore(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeerOverrides_17(query(this@AutomationPeer.ptr, guidOf(0xbea93e67u, 0xdbeeu, 0x4f7bu, 0xaf0da79aae5333bfuL)), out.ptr))
        takeHstring(out.value)
    }
    fun getLabeledByCore(): windows.ui.xaml.automation.peers.AutomationPeer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeerOverrides_18(query(this@AutomationPeer.ptr, guidOf(0xbea93e67u, 0xdbeeu, 0x4f7bu, 0xaf0da79aae5333bfuL)), out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.AutomationPeer(it) }
    }
    fun getLocalizedControlTypeCore(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeerOverrides_19(query(this@AutomationPeer.ptr, guidOf(0xbea93e67u, 0xdbeeu, 0x4f7bu, 0xaf0da79aae5333bfuL)), out.ptr))
        takeHstring(out.value)
    }
    fun getNameCore(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeerOverrides_20(query(this@AutomationPeer.ptr, guidOf(0xbea93e67u, 0xdbeeu, 0x4f7bu, 0xaf0da79aae5333bfuL)), out.ptr))
        takeHstring(out.value)
    }
    fun getOrientationCore(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAutomationPeerOverrides_21(query(this@AutomationPeer.ptr, guidOf(0xbea93e67u, 0xdbeeu, 0x4f7bu, 0xaf0da79aae5333bfuL)), out.ptr))
        out.value
    }
    fun hasKeyboardFocusCore(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutomationPeerOverrides_22(query(this@AutomationPeer.ptr, guidOf(0xbea93e67u, 0xdbeeu, 0x4f7bu, 0xaf0da79aae5333bfuL)), out.ptr))
        out.value.toInt() != 0
    }
    fun isContentElementCore(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutomationPeerOverrides_23(query(this@AutomationPeer.ptr, guidOf(0xbea93e67u, 0xdbeeu, 0x4f7bu, 0xaf0da79aae5333bfuL)), out.ptr))
        out.value.toInt() != 0
    }
    fun isControlElementCore(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutomationPeerOverrides_24(query(this@AutomationPeer.ptr, guidOf(0xbea93e67u, 0xdbeeu, 0x4f7bu, 0xaf0da79aae5333bfuL)), out.ptr))
        out.value.toInt() != 0
    }
    fun isEnabledCore(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutomationPeerOverrides_25(query(this@AutomationPeer.ptr, guidOf(0xbea93e67u, 0xdbeeu, 0x4f7bu, 0xaf0da79aae5333bfuL)), out.ptr))
        out.value.toInt() != 0
    }
    fun isKeyboardFocusableCore(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutomationPeerOverrides_26(query(this@AutomationPeer.ptr, guidOf(0xbea93e67u, 0xdbeeu, 0x4f7bu, 0xaf0da79aae5333bfuL)), out.ptr))
        out.value.toInt() != 0
    }
    fun isOffscreenCore(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutomationPeerOverrides_27(query(this@AutomationPeer.ptr, guidOf(0xbea93e67u, 0xdbeeu, 0x4f7bu, 0xaf0da79aae5333bfuL)), out.ptr))
        out.value.toInt() != 0
    }
    fun isPasswordCore(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutomationPeerOverrides_28(query(this@AutomationPeer.ptr, guidOf(0xbea93e67u, 0xdbeeu, 0x4f7bu, 0xaf0da79aae5333bfuL)), out.ptr))
        out.value.toInt() != 0
    }
    fun isRequiredForFormCore(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutomationPeerOverrides_29(query(this@AutomationPeer.ptr, guidOf(0xbea93e67u, 0xdbeeu, 0x4f7bu, 0xaf0da79aae5333bfuL)), out.ptr))
        out.value.toInt() != 0
    }
    fun setFocusCore(): Unit = memScoped {
        checkHresult(abiIAutomationPeerOverrides_30(query(this@AutomationPeer.ptr, guidOf(0xbea93e67u, 0xdbeeu, 0x4f7bu, 0xaf0da79aae5333bfuL))))
        Unit
    }
    fun getPeerFromPointCore(point: windows.foundation.Point): windows.ui.xaml.automation.peers.AutomationPeer? = memScoped {
        val s0 = allocArray<LongVar>(1)
        point.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeerOverrides_31(query(this@AutomationPeer.ptr, guidOf(0xbea93e67u, 0xdbeeu, 0x4f7bu, 0xaf0da79aae5333bfuL)), byValue(s0, 8L), out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.AutomationPeer(it) }
    }
    fun getLiveSettingCore(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAutomationPeerOverrides_32(query(this@AutomationPeer.ptr, guidOf(0xbea93e67u, 0xdbeeu, 0x4f7bu, 0xaf0da79aae5333bfuL)), out.ptr))
        out.value
    }
    fun showContextMenuCore(): Unit = memScoped {
        checkHresult(abiIAutomationPeerOverrides2_6(query(this@AutomationPeer.ptr, guidOf(0x2603682au, 0x9da6u, 0x4023u, 0xb496496e5ef228d2uL))))
        Unit
    }
    fun getControlledPeersCore(): windows.ui.xaml.automation.peers.IVectorView_AutomationPeer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeerOverrides2_7(query(this@AutomationPeer.ptr, guidOf(0x2603682au, 0x9da6u, 0x4023u, 0xb496496e5ef228d2uL)), out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.IVectorView_AutomationPeer(it) }
    }
    fun navigateCore(direction: Int): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeerOverrides3_6(query(this@AutomationPeer.ptr, guidOf(0xb6f0c4adu, 0x4d39u, 0x49e6u, 0xbb91d924eefd8538uL)), direction, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun getElementFromPointCore(pointInWindowCoordinates: windows.foundation.Point): Inspectable? = memScoped {
        val s0 = allocArray<LongVar>(1)
        pointInWindowCoordinates.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeerOverrides3_7(query(this@AutomationPeer.ptr, guidOf(0xb6f0c4adu, 0x4d39u, 0x49e6u, 0xbb91d924eefd8538uL)), byValue(s0, 8L), out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun getFocusedElementCore(): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeerOverrides3_8(query(this@AutomationPeer.ptr, guidOf(0xb6f0c4adu, 0x4d39u, 0x49e6u, 0xbb91d924eefd8538uL)), out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun getAnnotationsCore(): windows.ui.xaml.automation.peers.IVector_AutomationPeerAnnotation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeerOverrides3_9(query(this@AutomationPeer.ptr, guidOf(0xb6f0c4adu, 0x4d39u, 0x49e6u, 0xbb91d924eefd8538uL)), out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.IVector_AutomationPeerAnnotation(it) }
    }
    fun getPositionInSetCore(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAutomationPeerOverrides3_10(query(this@AutomationPeer.ptr, guidOf(0xb6f0c4adu, 0x4d39u, 0x49e6u, 0xbb91d924eefd8538uL)), out.ptr))
        out.value
    }
    fun getSizeOfSetCore(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAutomationPeerOverrides3_11(query(this@AutomationPeer.ptr, guidOf(0xb6f0c4adu, 0x4d39u, 0x49e6u, 0xbb91d924eefd8538uL)), out.ptr))
        out.value
    }
    fun getLevelCore(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAutomationPeerOverrides3_12(query(this@AutomationPeer.ptr, guidOf(0xb6f0c4adu, 0x4d39u, 0x49e6u, 0xbb91d924eefd8538uL)), out.ptr))
        out.value
    }
    fun getLandmarkTypeCore(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAutomationPeerOverrides4_6(query(this@AutomationPeer.ptr, guidOf(0xb186cda2u, 0x5d46u, 0x4bcdu, 0xa811269ad15b3aeeuL)), out.ptr))
        out.value
    }
    fun getLocalizedLandmarkTypeCore(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeerOverrides4_7(query(this@AutomationPeer.ptr, guidOf(0xb186cda2u, 0x5d46u, 0x4bcdu, 0xa811269ad15b3aeeuL)), out.ptr))
        takeHstring(out.value)
    }
    fun isPeripheralCore(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutomationPeerOverrides5_6(query(this@AutomationPeer.ptr, guidOf(0x2c847c85u, 0x781eu, 0x49f7u, 0x9fefb9e14d014707uL)), out.ptr))
        out.value.toInt() != 0
    }
    fun isDataValidForFormCore(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutomationPeerOverrides5_7(query(this@AutomationPeer.ptr, guidOf(0x2c847c85u, 0x781eu, 0x49f7u, 0x9fefb9e14d014707uL)), out.ptr))
        out.value.toInt() != 0
    }
    fun getFullDescriptionCore(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeerOverrides5_8(query(this@AutomationPeer.ptr, guidOf(0x2c847c85u, 0x781eu, 0x49f7u, 0x9fefb9e14d014707uL)), out.ptr))
        takeHstring(out.value)
    }
    fun getDescribedByCore(): windows.ui.xaml.automation.peers.IIterable_AutomationPeer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeerOverrides5_9(query(this@AutomationPeer.ptr, guidOf(0x2c847c85u, 0x781eu, 0x49f7u, 0x9fefb9e14d014707uL)), out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.IIterable_AutomationPeer(it) }
    }
    fun getFlowsToCore(): windows.ui.xaml.automation.peers.IIterable_AutomationPeer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeerOverrides5_10(query(this@AutomationPeer.ptr, guidOf(0x2c847c85u, 0x781eu, 0x49f7u, 0x9fefb9e14d014707uL)), out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.IIterable_AutomationPeer(it) }
    }
    fun getFlowsFromCore(): windows.ui.xaml.automation.peers.IIterable_AutomationPeer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeerOverrides5_11(query(this@AutomationPeer.ptr, guidOf(0x2c847c85u, 0x781eu, 0x49f7u, 0x9fefb9e14d014707uL)), out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.IIterable_AutomationPeer(it) }
    }
    fun getCultureCore(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAutomationPeerOverrides6_6(query(this@AutomationPeer.ptr, guidOf(0xe98babe7u, 0xf6ffu, 0x444cu, 0x9c0d277eaf0ad9c0uL)), out.ptr))
        out.value
    }
    fun getHeadingLevelCore(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAutomationPeerOverrides8_6(query(this@AutomationPeer.ptr, guidOf(0xe1ebbd4u, 0xa003u, 0x4936u, 0x8175f5457c07f0c6uL)), out.ptr))
        out.value
    }
    fun isDialogCore(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutomationPeerOverrides9_6(query(this@AutomationPeer.ptr, guidOf(0xf3709e8bu, 0x91au, 0x5db5u, 0xb896ff78f01990c9uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x35aac87au, 0x62eeu, 0x4d3eu, 0xa24c2bc8432d68b7uL)
        fun generateRawElementProviderRuntimeId(): windows.ui.xaml.automation.peers.RawElementProviderRuntimeId = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIAutomationPeerStatics3_6(factory("Windows.UI.Xaml.Automation.Peers.AutomationPeer", guidOf(0x572c5714u, 0x7f87u, 0x4271u, 0x819f6cf4c4d022d0uL)), out))
            windows.ui.xaml.automation.peers.RawElementProviderRuntimeId.read(out)
        }
    
        fun listenerExists(eventId: Int): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIAutomationPeerStatics_6(factory("Windows.UI.Xaml.Automation.Peers.AutomationPeer", guidOf(0x562f7fb0u, 0xa331u, 0x4a9cu, 0x9decbfb7586fffffuL)), eventId, out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun abiIAutomationPeerAnnotation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerAnnotation_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAutomationPeerAnnotation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerAnnotation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerAnnotationFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAutomationPeerAnnotationFactory_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIAutomationPeerAnnotationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPeerAnnotationStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AutomationPeerAnnotation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(type: Int) : this(newAutomationPeerAnnotation0(type))
    constructor(type: Int, peer: windows.ui.xaml.automation.peers.AutomationPeer?) : this(newAutomationPeerAnnotation1(type, peer))
    constructor() : this(activate("Windows.UI.Xaml.Automation.Peers.AutomationPeerAnnotation"))
    var type: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAutomationPeerAnnotation_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAutomationPeerAnnotation_7(ptr, value))
        }
    var peer: windows.ui.xaml.automation.peers.AutomationPeer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationPeerAnnotation_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.AutomationPeer(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIAutomationPeerAnnotation_9(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc456061u, 0x52cfu, 0x43fau, 0x82f807f137351e5auL)
        val typeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPeerAnnotationStatics_6(factory("Windows.UI.Xaml.Automation.Peers.AutomationPeerAnnotation", guidOf(0x8809a87du, 0x9b2u, 0x4d45u, 0xb78b1d3b3b09f661uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val peerProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPeerAnnotationStatics_7(factory("Windows.UI.Xaml.Automation.Peers.AutomationPeerAnnotation", guidOf(0x8809a87du, 0x9b2u, 0x4d45u, 0xb78b1d3b3b09f661uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun newAutomationPeerAnnotation0(type: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIAutomationPeerAnnotationFactory_6(factory("Windows.UI.Xaml.Automation.Peers.AutomationPeerAnnotation", guidOf(0xf59c439eu, 0xc65bu, 0x43cdu, 0x900903fc023363a7uL)), type, out.ptr))
    out.value!!
}

private fun newAutomationPeerAnnotation1(type: Int, peer: windows.ui.xaml.automation.peers.AutomationPeer?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIAutomationPeerAnnotationFactory_7(factory("Windows.UI.Xaml.Automation.Peers.AutomationPeerAnnotation", guidOf(0xf59c439eu, 0xc65bu, 0x43cdu, 0x900903fc023363a7uL)), type, peer?.ptr, out.ptr))
    out.value!!
}

object AutomationStructureChangeType {
    const val ChildAdded: Int = 0
    const val ChildRemoved: Int = 1
    const val ChildrenInvalidated: Int = 2
    const val ChildrenBulkAdded: Int = 3
    const val ChildrenBulkRemoved: Int = 4
    const val ChildrenReordered: Int = 5
}

class ButtonAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun invoke(): Unit = memScoped {
        checkHresult(abiIInvokeProvider_6(query(this@ButtonAutomationPeer.ptr, guidOf(0xf7d1a187u, 0xb13cu, 0x4540u, 0xb09e6778e2dc9ba5uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb77efbeu, 0x39ecu, 0x4508u, 0x8ac351a1424027d7uL)
    }
}

class ButtonBaseAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4f3b5b6u, 0x7585u, 0x4e0bu, 0x96d208cf6f28befauL)
    }
}

private fun abiIValueProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValueProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValueProvider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CalendarDatePickerAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun invoke(): Unit = memScoped {
        checkHresult(abiIInvokeProvider_6(query(this@CalendarDatePickerAutomationPeer.ptr, guidOf(0xf7d1a187u, 0xb13cu, 0x4540u, 0xb09e6778e2dc9ba5uL))))
        Unit
    }
    val isReadOnly: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIValueProvider_6(query(this@CalendarDatePickerAutomationPeer.ptr, guidOf(0x2086b7a7u, 0xac0eu, 0x47d1u, 0xab9b2a64292afdf8uL)), out.ptr))
        out.value.toInt() != 0
    }
    val value: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIValueProvider_7(query(this@CalendarDatePickerAutomationPeer.ptr, guidOf(0x2086b7a7u, 0xac0eu, 0x47d1u, 0xab9b2a64292afdf8uL)), out.ptr))
        takeHstring(out.value)
    }
    fun setValue(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIValueProvider_8(query(this@CalendarDatePickerAutomationPeer.ptr, guidOf(0x2086b7a7u, 0xac0eu, 0x47d1u, 0xab9b2a64292afdf8uL)), h0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40d8938eu, 0xdb5eu, 0x4b03u, 0xbebad10f62419787uL)
    }
}

class CaptureElementAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcc44ee0u, 0xfa45u, 0x45c6u, 0x8bb7320d808f5958uL)
    }
}

class CheckBoxAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeb15bc42u, 0xc0a9u, 0x46c6u, 0xac24b83de429c733uL)
    }
}

class ColorPickerSliderAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa514215au, 0x7293u, 0x4577u, 0x924c47d4e0bf9b90uL)
    }
}

class ColorSpectrumAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15d5ba03u, 0x10du, 0x4ff7u, 0x9087f4dd09f831b7uL)
    }
}

class ComboBoxAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    val isReadOnly: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIValueProvider_6(query(this@ComboBoxAutomationPeer.ptr, guidOf(0x2086b7a7u, 0xac0eu, 0x47d1u, 0xab9b2a64292afdf8uL)), out.ptr))
        out.value.toInt() != 0
    }
    val value: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIValueProvider_7(query(this@ComboBoxAutomationPeer.ptr, guidOf(0x2086b7a7u, 0xac0eu, 0x47d1u, 0xab9b2a64292afdf8uL)), out.ptr))
        takeHstring(out.value)
    }
    fun setValue(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIValueProvider_8(query(this@ComboBoxAutomationPeer.ptr, guidOf(0x2086b7a7u, 0xac0eu, 0x47d1u, 0xab9b2a64292afdf8uL)), h0))
        Unit
    }
    val expandCollapseState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIExpandCollapseProvider_6(query(this@ComboBoxAutomationPeer.ptr, guidOf(0x49ac8399u, 0xd626u, 0x4543u, 0x94b9a6d9a9593af6uL)), out.ptr))
        out.value
    }
    fun collapse(): Unit = memScoped {
        checkHresult(abiIExpandCollapseProvider_7(query(this@ComboBoxAutomationPeer.ptr, guidOf(0x49ac8399u, 0xd626u, 0x4543u, 0x94b9a6d9a9593af6uL))))
        Unit
    }
    fun expand(): Unit = memScoped {
        checkHresult(abiIExpandCollapseProvider_8(query(this@ComboBoxAutomationPeer.ptr, guidOf(0x49ac8399u, 0xd626u, 0x4543u, 0x94b9a6d9a9593af6uL))))
        Unit
    }
    val isModal: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowProvider_6(query(this@ComboBoxAutomationPeer.ptr, guidOf(0x1baa8b3du, 0x38cfu, 0x415au, 0x85d320e43a0ec1b1uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isTopmost: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowProvider_7(query(this@ComboBoxAutomationPeer.ptr, guidOf(0x1baa8b3du, 0x38cfu, 0x415au, 0x85d320e43a0ec1b1uL)), out.ptr))
        out.value.toInt() != 0
    }
    val maximizable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowProvider_8(query(this@ComboBoxAutomationPeer.ptr, guidOf(0x1baa8b3du, 0x38cfu, 0x415au, 0x85d320e43a0ec1b1uL)), out.ptr))
        out.value.toInt() != 0
    }
    val minimizable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowProvider_9(query(this@ComboBoxAutomationPeer.ptr, guidOf(0x1baa8b3du, 0x38cfu, 0x415au, 0x85d320e43a0ec1b1uL)), out.ptr))
        out.value.toInt() != 0
    }
    val interactionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWindowProvider_10(query(this@ComboBoxAutomationPeer.ptr, guidOf(0x1baa8b3du, 0x38cfu, 0x415au, 0x85d320e43a0ec1b1uL)), out.ptr))
        out.value
    }
    val visualState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWindowProvider_11(query(this@ComboBoxAutomationPeer.ptr, guidOf(0x1baa8b3du, 0x38cfu, 0x415au, 0x85d320e43a0ec1b1uL)), out.ptr))
        out.value
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIWindowProvider_12(query(this@ComboBoxAutomationPeer.ptr, guidOf(0x1baa8b3du, 0x38cfu, 0x415au, 0x85d320e43a0ec1b1uL))))
        Unit
    }
    fun setVisualState(state: Int): Unit = memScoped {
        checkHresult(abiIWindowProvider_13(query(this@ComboBoxAutomationPeer.ptr, guidOf(0x1baa8b3du, 0x38cfu, 0x415au, 0x85d320e43a0ec1b1uL)), state))
        Unit
    }
    fun waitForInputIdle(milliseconds: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowProvider_14(query(this@ComboBoxAutomationPeer.ptr, guidOf(0x1baa8b3du, 0x38cfu, 0x415au, 0x85d320e43a0ec1b1uL)), milliseconds, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7eb40d0bu, 0x75c5u, 0x4263u, 0xba6ad4a54fb0f239uL)
    }
}

class ComboBoxItemAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12ddc76eu, 0x9552u, 0x446au, 0x82ee938cc371800fuL)
    }
}

private fun abiIScrollItemProvider_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class ComboBoxItemDataAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun scrollIntoView(): Unit = memScoped {
        checkHresult(abiIScrollItemProvider_6(query(this@ComboBoxItemDataAutomationPeer.ptr, guidOf(0x9a3ec090u, 0x5d2cu, 0x4e42u, 0x9ee69d58db100b55uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4fef6df2u, 0x289cu, 0x4c04u, 0x831b5a668c6d7104uL)
    }
}

class DatePickerAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd07d357fu, 0xa0b9u, 0x45dcu, 0x991a76c505e7d0f5uL)
    }
}

class DatePickerFlyoutPresenterAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x752aed38u, 0xc2bfu, 0x4880u, 0x82b2a6c05e90c135uL)
    }
}

class FlipViewAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ec0353au, 0x4284u, 0x4b00u, 0xaef8a2688ea5e3c4uL)
    }
}

class FlipViewItemAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc83034deu, 0xfa08u, 0x4bd3u, 0xaeb2d2e5bfa04df9uL)
    }
}

class FlipViewItemDataAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun scrollIntoView(): Unit = memScoped {
        checkHresult(abiIScrollItemProvider_6(query(this@FlipViewItemDataAutomationPeer.ptr, guidOf(0x9a3ec090u, 0x5d2cu, 0x4e42u, 0x9ee69d58db100b55uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0986175u, 0xbcu, 0x4118u, 0x8a6f16ee9c15d968uL)
    }
}

class FlyoutPresenterAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa01840b4u, 0x5fcau, 0x456fu, 0x98ea300eb40b585euL)
    }
}

private fun abiIFrameworkElementAutomationPeer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementAutomationPeerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFrameworkElementAutomationPeerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class FrameworkElementAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    val owner: windows.ui.xaml.UIElement? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameworkElementAutomationPeer_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.UIElement(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb90ad781u, 0xbfebu, 0x4451u, 0xbd479f3a63ebd24auL)
        fun fromElement(element: windows.ui.xaml.UIElement?): windows.ui.xaml.automation.peers.AutomationPeer? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementAutomationPeerStatics_6(factory("Windows.UI.Xaml.Automation.Peers.FrameworkElementAutomationPeer", guidOf(0xb9c0b997u, 0x2820u, 0x44a1u, 0xa5a89b801edc269euL)), element?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.automation.peers.AutomationPeer(it) }
        }
    
        fun createPeerForElement(element: windows.ui.xaml.UIElement?): windows.ui.xaml.automation.peers.AutomationPeer? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementAutomationPeerStatics_7(factory("Windows.UI.Xaml.Automation.Peers.FrameworkElementAutomationPeer", guidOf(0xb9c0b997u, 0x2820u, 0x44a1u, 0xa5a89b801edc269euL)), element?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.automation.peers.AutomationPeer(it) }
        }
    
    }
}

class GridViewAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c4401a4u, 0xd951u, 0x49cau, 0x8f82c7f3c60681b0uL)
    }
}

class GridViewHeaderItemAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3dcef3au, 0xe08au, 0x48e7u, 0xb23a2be5b66e474euL)
    }
}

class GridViewItemAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x93ef2d07u, 0x346cu, 0x4166u, 0xa4babc6a181e7f33uL)
    }
}

class GridViewItemDataAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun scrollIntoView(): Unit = memScoped {
        checkHresult(abiIScrollItemProvider_6(query(this@GridViewItemDataAutomationPeer.ptr, guidOf(0x9a3ec090u, 0x5d2cu, 0x4e42u, 0x9ee69d58db100b55uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf3f4868fu, 0x29d4u, 0x4094u, 0x8c54ea61a88294a4uL)
    }
}

class GroupItemAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1914fe6du, 0x740u, 0x4236u, 0x9ee138cf19c1c388uL)
    }
}

class HubAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ddee056u, 0x4ebcu, 0x4620u, 0xa05d903e3c9a4eaduL)
    }
}

class HubSectionAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun scrollIntoView(): Unit = memScoped {
        checkHresult(abiIScrollItemProvider_6(query(this@HubSectionAutomationPeer.ptr, guidOf(0x9a3ec090u, 0x5d2cu, 0x4e42u, 0x9ee69d58db100b55uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16d91ff7u, 0x7431u, 0x4d82u, 0x83cecfa3192b0f18uL)
    }
}

class HyperlinkButtonAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun invoke(): Unit = memScoped {
        checkHresult(abiIInvokeProvider_6(query(this@HyperlinkButtonAutomationPeer.ptr, guidOf(0xf7d1a187u, 0xb13cu, 0x4540u, 0xb09e6778e2dc9ba5uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa7afcb1u, 0xedfu, 0x46d9u, 0xaa9e0eb21d140097uL)
    }
}

class ImageAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b0bbf8cu, 0x60a2u, 0x48bfu, 0xab2c1a52a451d2d4uL)
    }
}

class InkToolbarAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x123baaa4u, 0xf2e8u, 0x4bcbu, 0x93825dfdd11fe45fuL)
    }
}

private fun abiIItemAutomationPeer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIItemAutomationPeer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVirtualizedItemProvider_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class ItemAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    val item: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIItemAutomationPeer_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val itemsControlAutomationPeer: windows.ui.xaml.automation.peers.ItemsControlAutomationPeer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIItemAutomationPeer_7(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.ItemsControlAutomationPeer(it) }
    }
    fun realize(): Unit = memScoped {
        checkHresult(abiIVirtualizedItemProvider_6(query(this@ItemAutomationPeer.ptr, guidOf(0x17d4a04bu, 0xd658u, 0x48e0u, 0xa5745a516c58dfa7uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x953c34f6u, 0x3b31u, 0x47a7u, 0xb3bf25d3ae99c317uL)
    }
}

private fun abiIItemsControlAutomationPeer2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIItemsControlAutomationPeerOverrides2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIItemContainerProvider_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class ItemsControlAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createItemAutomationPeer(item: Inspectable?): windows.ui.xaml.automation.peers.ItemAutomationPeer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIItemsControlAutomationPeer2_6(query(this@ItemsControlAutomationPeer.ptr, guidOf(0xc48d8917u, 0x95a8u, 0x47b8u, 0xa517bf891a6c039buL)), item?.ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.ItemAutomationPeer(it) }
    }
    fun onCreateItemAutomationPeer(item: Inspectable?): windows.ui.xaml.automation.peers.ItemAutomationPeer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIItemsControlAutomationPeerOverrides2_6(query(this@ItemsControlAutomationPeer.ptr, guidOf(0x361dc0e8u, 0xb56fu, 0x45e9u, 0x80fe10a0fb0fe177uL)), item?.ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.ItemAutomationPeer(it) }
    }
    fun findItemByProperty(startAfter: windows.ui.xaml.automation.provider.IRawElementProviderSimple?, automationProperty: windows.ui.xaml.automation.AutomationProperty?, value0: Inspectable?): windows.ui.xaml.automation.provider.IRawElementProviderSimple? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIItemContainerProvider_6(query(this@ItemsControlAutomationPeer.ptr, guidOf(0xef5cd845u, 0xe1d4u, 0x40f4u, 0xbad5c7fad44a703euL)), startAfter?.ptr, automationProperty?.ptr, value0?.ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.provider.IRawElementProviderSimple(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96e76bf1u, 0x37f7u, 0x4088u, 0x925d65268e83e34duL)
    }
}

class ListBoxAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cd0d608u, 0xb402u, 0x4a6eu, 0xbd9a343f8845eb32uL)
    }
}

class ListBoxItemAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1bc6e1c6u, 0x2997u, 0x42dfu, 0x99eb92bc1dd149fbuL)
    }
}

class ListBoxItemDataAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun scrollIntoView(): Unit = memScoped {
        checkHresult(abiIScrollItemProvider_6(query(this@ListBoxItemDataAutomationPeer.ptr, guidOf(0x9a3ec090u, 0x5d2cu, 0x4e42u, 0x9ee69d58db100b55uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd7d5feeu, 0xfde0u, 0x482au, 0x8084dcebba5b9806uL)
    }
}

class ListPickerFlyoutPresenterAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56dfdc58u, 0x2395u, 0x4060u, 0x80478ea463698a24uL)
    }
}

class ListViewAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73cecc87u, 0xc0dcu, 0x4260u, 0x914875e9864a7230uL)
    }
}

private fun abiIDropTargetProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ListViewBaseAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    val dropEffect: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDropTargetProvider_6(query(this@ListViewBaseAutomationPeer.ptr, guidOf(0x7a245bddu, 0xb458u, 0x4fe0u, 0x98c8aac89df56d61uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x87ec7649u, 0xb83du, 0x4e55u, 0x9afdbd835e748f5cuL)
    }
}

class ListViewBaseHeaderItemAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7cb8b732u, 0xc1f0u, 0x4a3cu, 0xbc1485dd48dedb85uL)
    }
}

class ListViewHeaderItemAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x67ab1e4bu, 0xad61u, 0x4c88u, 0xba450f3a8d061f8fuL)
    }
}

class ListViewItemAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca114e70u, 0xa16du, 0x4d09u, 0xa1cf1856ef98a9ecuL)
    }
}

class ListViewItemDataAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun scrollIntoView(): Unit = memScoped {
        checkHresult(abiIScrollItemProvider_6(query(this@ListViewItemDataAutomationPeer.ptr, guidOf(0x9a3ec090u, 0x5d2cu, 0x4e42u, 0x9ee69d58db100b55uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15a8d7fdu, 0xd7a5u, 0x4a6cu, 0x963c6f7ce464671auL)
    }
}

private fun abiISelectionProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelectionProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollProvider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollProvider_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollProvider_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollProvider_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollProvider_12(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIScrollProvider_13(self: COpaquePointer?, a0: Double, a1: Double): Int = method(self, 13).toCPointer<CFunction<(Long, Double, Double) -> Int>>()!!(address(self), a0, a1)

class LoopingSelectorAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    val canSelectMultiple: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISelectionProvider_6(query(this@LoopingSelectorAutomationPeer.ptr, guidOf(0x1f018fcau, 0xb944u, 0x4395u, 0x8de188f674af51d3uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isSelectionRequired: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISelectionProvider_7(query(this@LoopingSelectorAutomationPeer.ptr, guidOf(0x1f018fcau, 0xb944u, 0x4395u, 0x8de188f674af51d3uL)), out.ptr))
        out.value.toInt() != 0
    }
    fun findItemByProperty(startAfter: windows.ui.xaml.automation.provider.IRawElementProviderSimple?, automationProperty: windows.ui.xaml.automation.AutomationProperty?, value0: Inspectable?): windows.ui.xaml.automation.provider.IRawElementProviderSimple? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIItemContainerProvider_6(query(this@LoopingSelectorAutomationPeer.ptr, guidOf(0xef5cd845u, 0xe1d4u, 0x40f4u, 0xbad5c7fad44a703euL)), startAfter?.ptr, automationProperty?.ptr, value0?.ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.provider.IRawElementProviderSimple(it) }
    }
    val expandCollapseState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIExpandCollapseProvider_6(query(this@LoopingSelectorAutomationPeer.ptr, guidOf(0x49ac8399u, 0xd626u, 0x4543u, 0x94b9a6d9a9593af6uL)), out.ptr))
        out.value
    }
    fun collapse(): Unit = memScoped {
        checkHresult(abiIExpandCollapseProvider_7(query(this@LoopingSelectorAutomationPeer.ptr, guidOf(0x49ac8399u, 0xd626u, 0x4543u, 0x94b9a6d9a9593af6uL))))
        Unit
    }
    fun expand(): Unit = memScoped {
        checkHresult(abiIExpandCollapseProvider_8(query(this@LoopingSelectorAutomationPeer.ptr, guidOf(0x49ac8399u, 0xd626u, 0x4543u, 0x94b9a6d9a9593af6uL))))
        Unit
    }
    val horizontallyScrollable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIScrollProvider_6(query(this@LoopingSelectorAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), out.ptr))
        out.value.toInt() != 0
    }
    val horizontalScrollPercent: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIScrollProvider_7(query(this@LoopingSelectorAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), out.ptr))
        out.value
    }
    val horizontalViewSize: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIScrollProvider_8(query(this@LoopingSelectorAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), out.ptr))
        out.value
    }
    val verticallyScrollable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIScrollProvider_9(query(this@LoopingSelectorAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), out.ptr))
        out.value.toInt() != 0
    }
    val verticalScrollPercent: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIScrollProvider_10(query(this@LoopingSelectorAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), out.ptr))
        out.value
    }
    val verticalViewSize: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIScrollProvider_11(query(this@LoopingSelectorAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), out.ptr))
        out.value
    }
    fun scroll(horizontalAmount: Int, verticalAmount: Int): Unit = memScoped {
        checkHresult(abiIScrollProvider_12(query(this@LoopingSelectorAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), horizontalAmount, verticalAmount))
        Unit
    }
    fun setScrollPercent(horizontalPercent: Double, verticalPercent: Double): Unit = memScoped {
        checkHresult(abiIScrollProvider_13(query(this@LoopingSelectorAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), horizontalPercent, verticalPercent))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50b406cau, 0xbae9u, 0x4816u, 0x8a3a0cb4f96478a2uL)
    }
}

private fun abiISelectionItemProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelectionItemProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelectionItemProvider_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISelectionItemProvider_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISelectionItemProvider_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class LoopingSelectorItemAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun scrollIntoView(): Unit = memScoped {
        checkHresult(abiIScrollItemProvider_6(query(this@LoopingSelectorItemAutomationPeer.ptr, guidOf(0x9a3ec090u, 0x5d2cu, 0x4e42u, 0x9ee69d58db100b55uL))))
        Unit
    }
    val isSelected: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISelectionItemProvider_6(query(this@LoopingSelectorItemAutomationPeer.ptr, guidOf(0x6a4977c1u, 0x830du, 0x42d2u, 0xbf62042ebddecc19uL)), out.ptr))
        out.value.toInt() != 0
    }
    val selectionContainer: windows.ui.xaml.automation.provider.IRawElementProviderSimple? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISelectionItemProvider_7(query(this@LoopingSelectorItemAutomationPeer.ptr, guidOf(0x6a4977c1u, 0x830du, 0x42d2u, 0xbf62042ebddecc19uL)), out.ptr))
        out.value?.let { windows.ui.xaml.automation.provider.IRawElementProviderSimple(it) }
    }
    fun addToSelection(): Unit = memScoped {
        checkHresult(abiISelectionItemProvider_8(query(this@LoopingSelectorItemAutomationPeer.ptr, guidOf(0x6a4977c1u, 0x830du, 0x42d2u, 0xbf62042ebddecc19uL))))
        Unit
    }
    fun removeFromSelection(): Unit = memScoped {
        checkHresult(abiISelectionItemProvider_9(query(this@LoopingSelectorItemAutomationPeer.ptr, guidOf(0x6a4977c1u, 0x830du, 0x42d2u, 0xbf62042ebddecc19uL))))
        Unit
    }
    fun select(): Unit = memScoped {
        checkHresult(abiISelectionItemProvider_10(query(this@LoopingSelectorItemAutomationPeer.ptr, guidOf(0x6a4977c1u, 0x830du, 0x42d2u, 0xbf62042ebddecc19uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3fa68bfu, 0x4cfu, 0x4f4cu, 0x8d3e4780a19d4788uL)
    }
}

class LoopingSelectorItemDataAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun realize(): Unit = memScoped {
        checkHresult(abiIVirtualizedItemProvider_6(query(this@LoopingSelectorItemDataAutomationPeer.ptr, guidOf(0x17d4a04bu, 0xd658u, 0x48e0u, 0xa5745a516c58dfa7uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef567e32u, 0x7cd2u, 0x4d32u, 0x95901f588d5ef38duL)
    }
}

private fun abiITransformProvider2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformProvider2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformProvider2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformProvider2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformProvider2_10(self: COpaquePointer?, a0: Double): Int = method(self, 10).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiITransformProvider2_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITransformProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformProvider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformProvider_9(self: COpaquePointer?, a0: Double, a1: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double, Double) -> Int>>()!!(address(self), a0, a1)

private fun abiITransformProvider_10(self: COpaquePointer?, a0: Double, a1: Double): Int = method(self, 10).toCPointer<CFunction<(Long, Double, Double) -> Int>>()!!(address(self), a0, a1)

private fun abiITransformProvider_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

class MapControlAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    val horizontallyScrollable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIScrollProvider_6(query(this@MapControlAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), out.ptr))
        out.value.toInt() != 0
    }
    val horizontalScrollPercent: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIScrollProvider_7(query(this@MapControlAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), out.ptr))
        out.value
    }
    val horizontalViewSize: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIScrollProvider_8(query(this@MapControlAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), out.ptr))
        out.value
    }
    val verticallyScrollable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIScrollProvider_9(query(this@MapControlAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), out.ptr))
        out.value.toInt() != 0
    }
    val verticalScrollPercent: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIScrollProvider_10(query(this@MapControlAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), out.ptr))
        out.value
    }
    val verticalViewSize: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIScrollProvider_11(query(this@MapControlAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), out.ptr))
        out.value
    }
    fun scroll(horizontalAmount: Int, verticalAmount: Int): Unit = memScoped {
        checkHresult(abiIScrollProvider_12(query(this@MapControlAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), horizontalAmount, verticalAmount))
        Unit
    }
    fun setScrollPercent(horizontalPercent: Double, verticalPercent: Double): Unit = memScoped {
        checkHresult(abiIScrollProvider_13(query(this@MapControlAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), horizontalPercent, verticalPercent))
        Unit
    }
    val canZoom: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITransformProvider2_6(query(this@MapControlAutomationPeer.ptr, guidOf(0xa8b11756u, 0xa39fu, 0x4e97u, 0x8c7dc1ea8dd633c5uL)), out.ptr))
        out.value.toInt() != 0
    }
    val zoomLevel: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiITransformProvider2_7(query(this@MapControlAutomationPeer.ptr, guidOf(0xa8b11756u, 0xa39fu, 0x4e97u, 0x8c7dc1ea8dd633c5uL)), out.ptr))
        out.value
    }
    val maxZoom: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiITransformProvider2_8(query(this@MapControlAutomationPeer.ptr, guidOf(0xa8b11756u, 0xa39fu, 0x4e97u, 0x8c7dc1ea8dd633c5uL)), out.ptr))
        out.value
    }
    val minZoom: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiITransformProvider2_9(query(this@MapControlAutomationPeer.ptr, guidOf(0xa8b11756u, 0xa39fu, 0x4e97u, 0x8c7dc1ea8dd633c5uL)), out.ptr))
        out.value
    }
    fun zoom(zoom: Double): Unit = memScoped {
        checkHresult(abiITransformProvider2_10(query(this@MapControlAutomationPeer.ptr, guidOf(0xa8b11756u, 0xa39fu, 0x4e97u, 0x8c7dc1ea8dd633c5uL)), zoom))
        Unit
    }
    fun zoomByUnit(zoomUnit: Int): Unit = memScoped {
        checkHresult(abiITransformProvider2_11(query(this@MapControlAutomationPeer.ptr, guidOf(0xa8b11756u, 0xa39fu, 0x4e97u, 0x8c7dc1ea8dd633c5uL)), zoomUnit))
        Unit
    }
    val canMove: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITransformProvider_6(query(this@MapControlAutomationPeer.ptr, guidOf(0x79670fddu, 0xf6a9u, 0x4a65u, 0xaf17861db799a2dauL)), out.ptr))
        out.value.toInt() != 0
    }
    val canResize: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITransformProvider_7(query(this@MapControlAutomationPeer.ptr, guidOf(0x79670fddu, 0xf6a9u, 0x4a65u, 0xaf17861db799a2dauL)), out.ptr))
        out.value.toInt() != 0
    }
    val canRotate: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITransformProvider_8(query(this@MapControlAutomationPeer.ptr, guidOf(0x79670fddu, 0xf6a9u, 0x4a65u, 0xaf17861db799a2dauL)), out.ptr))
        out.value.toInt() != 0
    }
    fun move(x: Double, y: Double): Unit = memScoped {
        checkHresult(abiITransformProvider_9(query(this@MapControlAutomationPeer.ptr, guidOf(0x79670fddu, 0xf6a9u, 0x4a65u, 0xaf17861db799a2dauL)), x, y))
        Unit
    }
    fun resize(width: Double, height: Double): Unit = memScoped {
        checkHresult(abiITransformProvider_10(query(this@MapControlAutomationPeer.ptr, guidOf(0x79670fddu, 0xf6a9u, 0x4a65u, 0xaf17861db799a2dauL)), width, height))
        Unit
    }
    fun rotate(degrees: Double): Unit = memScoped {
        checkHresult(abiITransformProvider_11(query(this@MapControlAutomationPeer.ptr, guidOf(0x79670fddu, 0xf6a9u, 0x4a65u, 0xaf17861db799a2dauL)), degrees))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x425beee4u, 0xf2e8u, 0x4bcbu, 0x93825dfdd11fe45fuL)
    }
}

class MediaElementAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xba0b9fc2u, 0xa6e2u, 0x41a5u, 0xb17ad1594613efbauL)
    }
}

class MediaPlayerElementAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2bed209u, 0x3f65u, 0x4fddu, 0xb5cac4750d4e6ea4uL)
    }
}

class MediaTransportControlsAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3ad8d93u, 0x79f8u, 0x4958u, 0xa3c8980defb83d15uL)
    }
}

class MenuBarAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b6adcf1u, 0xf274u, 0x5592u, 0x85a87b099e99b320uL)
    }
}

class MenuBarItemAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    val expandCollapseState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIExpandCollapseProvider_6(query(this@MenuBarItemAutomationPeer.ptr, guidOf(0x49ac8399u, 0xd626u, 0x4543u, 0x94b9a6d9a9593af6uL)), out.ptr))
        out.value
    }
    fun collapse(): Unit = memScoped {
        checkHresult(abiIExpandCollapseProvider_7(query(this@MenuBarItemAutomationPeer.ptr, guidOf(0x49ac8399u, 0xd626u, 0x4543u, 0x94b9a6d9a9593af6uL))))
        Unit
    }
    fun expand(): Unit = memScoped {
        checkHresult(abiIExpandCollapseProvider_8(query(this@MenuBarItemAutomationPeer.ptr, guidOf(0x49ac8399u, 0xd626u, 0x4543u, 0x94b9a6d9a9593af6uL))))
        Unit
    }
    fun invoke(): Unit = memScoped {
        checkHresult(abiIInvokeProvider_6(query(this@MenuBarItemAutomationPeer.ptr, guidOf(0xf7d1a187u, 0xb13cu, 0x4540u, 0xb09e6778e2dc9ba5uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfce49b4u, 0xcff5u, 0x5c4bu, 0x98eee75fdddf799auL)
    }
}

class MenuFlyoutItemAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun invoke(): Unit = memScoped {
        checkHresult(abiIInvokeProvider_6(query(this@MenuFlyoutItemAutomationPeer.ptr, guidOf(0xf7d1a187u, 0xb13cu, 0x4540u, 0xb09e6778e2dc9ba5uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1fc19462u, 0x21dfu, 0x456eu, 0xaa118fac6b4b2af6uL)
    }
}

class MenuFlyoutPresenterAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe244a871u, 0xfcbbu, 0x48fcu, 0x8a9341ea134b53ceuL)
    }
}

class NavigationViewItemAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x309847a5u, 0x9971u, 0x4d8du, 0xa81c085c7086a1b9uL)
    }
}

class PasswordBoxAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x684f065eu, 0x3df3u, 0x4b9fu, 0x82ad8819db3b218auL)
    }
}

object PatternInterface {
    const val Invoke: Int = 0
    const val Selection: Int = 1
    const val Value: Int = 2
    const val RangeValue: Int = 3
    const val Scroll: Int = 4
    const val ScrollItem: Int = 5
    const val ExpandCollapse: Int = 6
    const val Grid: Int = 7
    const val GridItem: Int = 8
    const val MultipleView: Int = 9
    const val Window: Int = 10
    const val SelectionItem: Int = 11
    const val Dock: Int = 12
    const val Table: Int = 13
    const val TableItem: Int = 14
    const val Toggle: Int = 15
    const val Transform: Int = 16
    const val Text: Int = 17
    const val ItemContainer: Int = 18
    const val VirtualizedItem: Int = 19
    const val Text2: Int = 20
    const val TextChild: Int = 21
    const val TextRange: Int = 22
    const val Annotation: Int = 23
    const val Drag: Int = 24
    const val DropTarget: Int = 25
    const val ObjectModel: Int = 26
    const val Spreadsheet: Int = 27
    const val SpreadsheetItem: Int = 28
    const val Styles: Int = 29
    const val Transform2: Int = 30
    const val SynchronizedInput: Int = 31
    const val TextEdit: Int = 32
    const val CustomNavigation: Int = 33
}

class PersonPictureAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27156d4cu, 0xa66fu, 0x4aafu, 0x82864f796d30628cuL)
    }
}

class PickerFlyoutPresenterAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28414bf7u, 0x8382u, 0x4eaeu, 0x93c1d6f035aa8155uL)
    }
}

private fun abiIPivotAutomationPeerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PivotAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(owner: windows.ui.xaml.controls.Pivot?) : this(newPivotAutomationPeer0(owner))
    val canSelectMultiple: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISelectionProvider_6(query(this@PivotAutomationPeer.ptr, guidOf(0x1f018fcau, 0xb944u, 0x4395u, 0x8de188f674af51d3uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isSelectionRequired: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISelectionProvider_7(query(this@PivotAutomationPeer.ptr, guidOf(0x1f018fcau, 0xb944u, 0x4395u, 0x8de188f674af51d3uL)), out.ptr))
        out.value.toInt() != 0
    }
    val horizontallyScrollable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIScrollProvider_6(query(this@PivotAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), out.ptr))
        out.value.toInt() != 0
    }
    val horizontalScrollPercent: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIScrollProvider_7(query(this@PivotAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), out.ptr))
        out.value
    }
    val horizontalViewSize: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIScrollProvider_8(query(this@PivotAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), out.ptr))
        out.value
    }
    val verticallyScrollable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIScrollProvider_9(query(this@PivotAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), out.ptr))
        out.value.toInt() != 0
    }
    val verticalScrollPercent: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIScrollProvider_10(query(this@PivotAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), out.ptr))
        out.value
    }
    val verticalViewSize: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIScrollProvider_11(query(this@PivotAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), out.ptr))
        out.value
    }
    fun scroll(horizontalAmount: Int, verticalAmount: Int): Unit = memScoped {
        checkHresult(abiIScrollProvider_12(query(this@PivotAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), horizontalAmount, verticalAmount))
        Unit
    }
    fun setScrollPercent(horizontalPercent: Double, verticalPercent: Double): Unit = memScoped {
        checkHresult(abiIScrollProvider_13(query(this@PivotAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), horizontalPercent, verticalPercent))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe715a8f8u, 0x3b9du, 0x402cu, 0x81e26e912ef58981uL)
    }
}

private fun newPivotAutomationPeer0(owner: windows.ui.xaml.controls.Pivot?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPivotAutomationPeerFactory_6(factory("Windows.UI.Xaml.Automation.Peers.PivotAutomationPeer", guidOf(0x3efe0f94u, 0xc91u, 0x4341u, 0xb9ac1b56b4e6b84fuL)), owner?.ptr, out.ptr))
    out.value!!
}

private fun abiIPivotItemAutomationPeerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PivotItemAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(owner: windows.ui.xaml.controls.PivotItem?) : this(newPivotItemAutomationPeer0(owner))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a4241adu, 0x5d55u, 0x4d27u, 0xb40f2d37506fbe78uL)
    }
}

private fun newPivotItemAutomationPeer0(owner: windows.ui.xaml.controls.PivotItem?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPivotItemAutomationPeerFactory_6(factory("Windows.UI.Xaml.Automation.Peers.PivotItemAutomationPeer", guidOf(0xf2810471u, 0x183fu, 0x416bu, 0xb41a1e5a958a91f4uL)), owner?.ptr, out.ptr))
    out.value!!
}

private fun abiIPivotItemDataAutomationPeerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class PivotItemDataAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(item: Inspectable?, parent: windows.ui.xaml.automation.peers.PivotAutomationPeer?) : this(newPivotItemDataAutomationPeer0(item, parent))
    fun scrollIntoView(): Unit = memScoped {
        checkHresult(abiIScrollItemProvider_6(query(this@PivotItemDataAutomationPeer.ptr, guidOf(0x9a3ec090u, 0x5d2cu, 0x4e42u, 0x9ee69d58db100b55uL))))
        Unit
    }
    val isSelected: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISelectionItemProvider_6(query(this@PivotItemDataAutomationPeer.ptr, guidOf(0x6a4977c1u, 0x830du, 0x42d2u, 0xbf62042ebddecc19uL)), out.ptr))
        out.value.toInt() != 0
    }
    val selectionContainer: windows.ui.xaml.automation.provider.IRawElementProviderSimple? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISelectionItemProvider_7(query(this@PivotItemDataAutomationPeer.ptr, guidOf(0x6a4977c1u, 0x830du, 0x42d2u, 0xbf62042ebddecc19uL)), out.ptr))
        out.value?.let { windows.ui.xaml.automation.provider.IRawElementProviderSimple(it) }
    }
    fun addToSelection(): Unit = memScoped {
        checkHresult(abiISelectionItemProvider_8(query(this@PivotItemDataAutomationPeer.ptr, guidOf(0x6a4977c1u, 0x830du, 0x42d2u, 0xbf62042ebddecc19uL))))
        Unit
    }
    fun removeFromSelection(): Unit = memScoped {
        checkHresult(abiISelectionItemProvider_9(query(this@PivotItemDataAutomationPeer.ptr, guidOf(0x6a4977c1u, 0x830du, 0x42d2u, 0xbf62042ebddecc19uL))))
        Unit
    }
    fun select(): Unit = memScoped {
        checkHresult(abiISelectionItemProvider_10(query(this@PivotItemDataAutomationPeer.ptr, guidOf(0x6a4977c1u, 0x830du, 0x42d2u, 0xbf62042ebddecc19uL))))
        Unit
    }
    fun realize(): Unit = memScoped {
        checkHresult(abiIVirtualizedItemProvider_6(query(this@PivotItemDataAutomationPeer.ptr, guidOf(0x17d4a04bu, 0xd658u, 0x48e0u, 0xa5745a516c58dfa7uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2a3b788u, 0xea1du, 0x48b7u, 0x88eef08b6aa07feeuL)
    }
}

private fun newPivotItemDataAutomationPeer0(item: Inspectable?, parent: windows.ui.xaml.automation.peers.PivotAutomationPeer?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPivotItemDataAutomationPeerFactory_6(factory("Windows.UI.Xaml.Automation.Peers.PivotItemDataAutomationPeer", guidOf(0x517a2480u, 0xd3b6u, 0x412eu, 0x82b694a0a84c13b0uL)), item?.ptr, parent?.ptr, out.ptr))
    out.value!!
}

class ProgressBarAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x93f48f86u, 0xd840u, 0x4fb6u, 0xac2f5f779b854b0duL)
    }
}

class ProgressRingAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc305eeeu, 0x39d3u, 0x4eebu, 0xac332394de123e2euL)
    }
}

class RadioButtonAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    val isSelected: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISelectionItemProvider_6(query(this@RadioButtonAutomationPeer.ptr, guidOf(0x6a4977c1u, 0x830du, 0x42d2u, 0xbf62042ebddecc19uL)), out.ptr))
        out.value.toInt() != 0
    }
    val selectionContainer: windows.ui.xaml.automation.provider.IRawElementProviderSimple? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISelectionItemProvider_7(query(this@RadioButtonAutomationPeer.ptr, guidOf(0x6a4977c1u, 0x830du, 0x42d2u, 0xbf62042ebddecc19uL)), out.ptr))
        out.value?.let { windows.ui.xaml.automation.provider.IRawElementProviderSimple(it) }
    }
    fun addToSelection(): Unit = memScoped {
        checkHresult(abiISelectionItemProvider_8(query(this@RadioButtonAutomationPeer.ptr, guidOf(0x6a4977c1u, 0x830du, 0x42d2u, 0xbf62042ebddecc19uL))))
        Unit
    }
    fun removeFromSelection(): Unit = memScoped {
        checkHresult(abiISelectionItemProvider_9(query(this@RadioButtonAutomationPeer.ptr, guidOf(0x6a4977c1u, 0x830du, 0x42d2u, 0xbf62042ebddecc19uL))))
        Unit
    }
    fun select(): Unit = memScoped {
        checkHresult(abiISelectionItemProvider_10(query(this@RadioButtonAutomationPeer.ptr, guidOf(0x6a4977c1u, 0x830du, 0x42d2u, 0xbf62042ebddecc19uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e6a5ed8u, 0xb30u, 0x4743u, 0xb102dcdf548e3131uL)
    }
}

private fun abiIRangeValueProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeValueProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeValueProvider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeValueProvider_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeValueProvider_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeValueProvider_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeValueProvider_12(self: COpaquePointer?, a0: Double): Int = method(self, 12).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

class RangeBaseAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    val isReadOnly: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRangeValueProvider_6(query(this@RangeBaseAutomationPeer.ptr, guidOf(0x838a34a8u, 0x7d5fu, 0x4079u, 0xaf03c3d015e93413uL)), out.ptr))
        out.value.toInt() != 0
    }
    val largeChange: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIRangeValueProvider_7(query(this@RangeBaseAutomationPeer.ptr, guidOf(0x838a34a8u, 0x7d5fu, 0x4079u, 0xaf03c3d015e93413uL)), out.ptr))
        out.value
    }
    val maximum: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIRangeValueProvider_8(query(this@RangeBaseAutomationPeer.ptr, guidOf(0x838a34a8u, 0x7d5fu, 0x4079u, 0xaf03c3d015e93413uL)), out.ptr))
        out.value
    }
    val minimum: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIRangeValueProvider_9(query(this@RangeBaseAutomationPeer.ptr, guidOf(0x838a34a8u, 0x7d5fu, 0x4079u, 0xaf03c3d015e93413uL)), out.ptr))
        out.value
    }
    val smallChange: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIRangeValueProvider_10(query(this@RangeBaseAutomationPeer.ptr, guidOf(0x838a34a8u, 0x7d5fu, 0x4079u, 0xaf03c3d015e93413uL)), out.ptr))
        out.value
    }
    val value: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIRangeValueProvider_11(query(this@RangeBaseAutomationPeer.ptr, guidOf(0x838a34a8u, 0x7d5fu, 0x4079u, 0xaf03c3d015e93413uL)), out.ptr))
        out.value
    }
    fun setValue(value0: Double): Unit = memScoped {
        checkHresult(abiIRangeValueProvider_12(query(this@RangeBaseAutomationPeer.ptr, guidOf(0x838a34a8u, 0x7d5fu, 0x4079u, 0xaf03c3d015e93413uL)), value0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe454b549u, 0x4b2cu, 0x42adu, 0xb04bd35947d1ee50uL)
    }
}

class RatingControlAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d14349au, 0x9963u, 0x4a47u, 0x823cf457cb3209d5uL)
    }
}

class RepeatButtonAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun invoke(): Unit = memScoped {
        checkHresult(abiIInvokeProvider_6(query(this@RepeatButtonAutomationPeer.ptr, guidOf(0xf7d1a187u, 0xb13cu, 0x4540u, 0xb09e6778e2dc9ba5uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29e41ad5u, 0xa8acu, 0x4e8au, 0x83d809e37e054257uL)
    }
}

class RichEditBoxAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc69f5c04u, 0x16eeu, 0x467au, 0xa833c3da8458ad64uL)
    }
}

class RichTextBlockAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x93a01a9cu, 0x9609u, 0x41fau, 0x82f3909c09f49a72uL)
    }
}

class RichTextBlockOverflowAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c9a409au, 0x2736u, 0x437bu, 0xab36a16a202f105duL)
    }
}

class ScrollBarAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69e0c369u, 0xbbe7u, 0x41f2u, 0x87caaad813fe550euL)
    }
}

class ScrollViewerAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    val horizontallyScrollable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIScrollProvider_6(query(this@ScrollViewerAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), out.ptr))
        out.value.toInt() != 0
    }
    val horizontalScrollPercent: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIScrollProvider_7(query(this@ScrollViewerAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), out.ptr))
        out.value
    }
    val horizontalViewSize: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIScrollProvider_8(query(this@ScrollViewerAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), out.ptr))
        out.value
    }
    val verticallyScrollable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIScrollProvider_9(query(this@ScrollViewerAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), out.ptr))
        out.value.toInt() != 0
    }
    val verticalScrollPercent: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIScrollProvider_10(query(this@ScrollViewerAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), out.ptr))
        out.value
    }
    val verticalViewSize: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIScrollProvider_11(query(this@ScrollViewerAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), out.ptr))
        out.value
    }
    fun scroll(horizontalAmount: Int, verticalAmount: Int): Unit = memScoped {
        checkHresult(abiIScrollProvider_12(query(this@ScrollViewerAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), horizontalAmount, verticalAmount))
        Unit
    }
    fun setScrollPercent(horizontalPercent: Double, verticalPercent: Double): Unit = memScoped {
        checkHresult(abiIScrollProvider_13(query(this@ScrollViewerAutomationPeer.ptr, guidOf(0x374bf581u, 0x7716u, 0x4bbcu, 0x82ebd997006ea999uL)), horizontalPercent, verticalPercent))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd985f259u, 0x1b09u, 0x4e88u, 0x88fd421750dc6b45uL)
    }
}

class SearchBoxAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x854011a4u, 0x18a6u, 0x4f30u, 0x939b8871afa3f5e9uL)
    }
}

class SelectorAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    val canSelectMultiple: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISelectionProvider_6(query(this@SelectorAutomationPeer.ptr, guidOf(0x1f018fcau, 0xb944u, 0x4395u, 0x8de188f674af51d3uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isSelectionRequired: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISelectionProvider_7(query(this@SelectorAutomationPeer.ptr, guidOf(0x1f018fcau, 0xb944u, 0x4395u, 0x8de188f674af51d3uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x162ac829u, 0x7115u, 0x43ecu, 0xb383a7b71644069duL)
    }
}

class SelectorItemAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    val isSelected: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISelectionItemProvider_6(query(this@SelectorItemAutomationPeer.ptr, guidOf(0x6a4977c1u, 0x830du, 0x42d2u, 0xbf62042ebddecc19uL)), out.ptr))
        out.value.toInt() != 0
    }
    val selectionContainer: windows.ui.xaml.automation.provider.IRawElementProviderSimple? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISelectionItemProvider_7(query(this@SelectorItemAutomationPeer.ptr, guidOf(0x6a4977c1u, 0x830du, 0x42d2u, 0xbf62042ebddecc19uL)), out.ptr))
        out.value?.let { windows.ui.xaml.automation.provider.IRawElementProviderSimple(it) }
    }
    fun addToSelection(): Unit = memScoped {
        checkHresult(abiISelectionItemProvider_8(query(this@SelectorItemAutomationPeer.ptr, guidOf(0x6a4977c1u, 0x830du, 0x42d2u, 0xbf62042ebddecc19uL))))
        Unit
    }
    fun removeFromSelection(): Unit = memScoped {
        checkHresult(abiISelectionItemProvider_9(query(this@SelectorItemAutomationPeer.ptr, guidOf(0x6a4977c1u, 0x830du, 0x42d2u, 0xbf62042ebddecc19uL))))
        Unit
    }
    fun select(): Unit = memScoped {
        checkHresult(abiISelectionItemProvider_10(query(this@SelectorItemAutomationPeer.ptr, guidOf(0x6a4977c1u, 0x830du, 0x42d2u, 0xbf62042ebddecc19uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae8b3477u, 0x860au, 0x45bbu, 0xbf7ce1b27419d1dduL)
    }
}

class SemanticZoomAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    val toggleState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIToggleProvider_6(query(this@SemanticZoomAutomationPeer.ptr, guidOf(0x93b88290u, 0x656fu, 0x44f7u, 0xaeaf78b8f944d062uL)), out.ptr))
        out.value
    }
    fun toggle(): Unit = memScoped {
        checkHresult(abiIToggleProvider_7(query(this@SemanticZoomAutomationPeer.ptr, guidOf(0x93b88290u, 0x656fu, 0x44f7u, 0xaeaf78b8f944d062uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c2fac6cu, 0xa977u, 0x47fcu, 0xb44e2754c0b2bea9uL)
    }
}

class SettingsFlyoutAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd0de0cdbu, 0x30cfu, 0x47a6u, 0xa5eb9c77f0b0d6dduL)
    }
}

class SliderAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec30015au, 0xd611u, 0x46d0u, 0xae4f6ecf27dfbaa5uL)
    }
}

class TextBlockAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe2057f5u, 0x6715u, 0x4e69u, 0xa05092bd0ce232a9uL)
    }
}

class TextBoxAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a4f1ca0u, 0x5e5du, 0x4d26u, 0x9067e740bf657a9fuL)
    }
}

class ThumbAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc2949b5u, 0xb45eu, 0x4d6du, 0x892fd9422c950efbuL)
    }
}

class TimePickerAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa43d44efu, 0x3285u, 0x4df7u, 0xb4a4e4cdf36a3a17uL)
    }
}

class TimePickerFlyoutPresenterAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda93ee27u, 0x82f1u, 0x4701u, 0x8706be297bf06043uL)
    }
}

class ToggleButtonAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    val toggleState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIToggleProvider_6(query(this@ToggleButtonAutomationPeer.ptr, guidOf(0x93b88290u, 0x656fu, 0x44f7u, 0xaeaf78b8f944d062uL)), out.ptr))
        out.value
    }
    fun toggle(): Unit = memScoped {
        checkHresult(abiIToggleProvider_7(query(this@ToggleButtonAutomationPeer.ptr, guidOf(0x93b88290u, 0x656fu, 0x44f7u, 0xaeaf78b8f944d062uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62dbe6c5u, 0xbc0au, 0x45bbu, 0xbf77ea0f1502891fuL)
    }
}

class ToggleMenuFlyoutItemAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    val toggleState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIToggleProvider_6(query(this@ToggleMenuFlyoutItemAutomationPeer.ptr, guidOf(0x93b88290u, 0x656fu, 0x44f7u, 0xaeaf78b8f944d062uL)), out.ptr))
        out.value
    }
    fun toggle(): Unit = memScoped {
        checkHresult(abiIToggleProvider_7(query(this@ToggleMenuFlyoutItemAutomationPeer.ptr, guidOf(0x93b88290u, 0x656fu, 0x44f7u, 0xaeaf78b8f944d062uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b57eafeu, 0x6af1u, 0x4903u, 0x83733437bf352345uL)
    }
}

class ToggleSwitchAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    val toggleState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIToggleProvider_6(query(this@ToggleSwitchAutomationPeer.ptr, guidOf(0x93b88290u, 0x656fu, 0x44f7u, 0xaeaf78b8f944d062uL)), out.ptr))
        out.value
    }
    fun toggle(): Unit = memScoped {
        checkHresult(abiIToggleProvider_7(query(this@ToggleSwitchAutomationPeer.ptr, guidOf(0x93b88290u, 0x656fu, 0x44f7u, 0xaeaf78b8f944d062uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc011f174u, 0xe89eu, 0x4790u, 0xbf9a78ebb5f59e9fuL)
    }
}

class TreeViewItemAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {
    val expandCollapseState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIExpandCollapseProvider_6(query(this@TreeViewItemAutomationPeer.ptr, guidOf(0x49ac8399u, 0xd626u, 0x4543u, 0x94b9a6d9a9593af6uL)), out.ptr))
        out.value
    }
    fun collapse(): Unit = memScoped {
        checkHresult(abiIExpandCollapseProvider_7(query(this@TreeViewItemAutomationPeer.ptr, guidOf(0x49ac8399u, 0xd626u, 0x4543u, 0x94b9a6d9a9593af6uL))))
        Unit
    }
    fun expand(): Unit = memScoped {
        checkHresult(abiIExpandCollapseProvider_8(query(this@TreeViewItemAutomationPeer.ptr, guidOf(0x49ac8399u, 0xd626u, 0x4543u, 0x94b9a6d9a9593af6uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2331d648u, 0xb617u, 0x437fu, 0x920c71d450503e65uL)
    }
}

class TreeViewListAutomationPeer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71c1b5bcu, 0xbb29u, 0x4479u, 0xa8a8606be6b823aeuL)
    }
}

