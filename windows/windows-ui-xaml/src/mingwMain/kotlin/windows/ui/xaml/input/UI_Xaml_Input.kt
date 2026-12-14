@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.xaml.input

import kotlinx.cinterop.*
import windows.runtime.*

class AccessKeyDisplayDismissedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Input.AccessKeyDisplayDismissedEventArgs"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a610dc6u, 0xd72du, 0x4ca8u, 0x9f66556f35b513dauL)
    }
}

private fun abiIAccessKeyDisplayRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AccessKeyDisplayRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Input.AccessKeyDisplayRequestedEventArgs"))
    val pressedKeys: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAccessKeyDisplayRequestedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc079e55u, 0x13feu, 0x4d03u, 0xa61de12f06567286uL)
    }
}

private fun abiIAccessKeyInvokedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccessKeyInvokedEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class AccessKeyInvokedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Input.AccessKeyInvokedEventArgs"))
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAccessKeyInvokedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAccessKeyInvokedEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcfe9cd97u, 0xc718u, 0x4091u, 0xb7ddadf1c072b1e1uL)
    }
}

private fun abiIAccessKeyManagerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccessKeyManagerStatics2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAccessKeyManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccessKeyManagerStatics_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class AccessKeyManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xecc973b0u, 0x2ee9u, 0x4b1cu, 0x98d76e0e816d334buL)
        var areKeyTipsEnabled: Boolean
            get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIAccessKeyManagerStatics2_6(factory("Windows.UI.Xaml.Input.AccessKeyManager", guidOf(0x962bb594u, 0x2ab3u, 0x47c5u, 0x954b7092f355f797uL)), out.ptr))
            out.value.toInt() != 0
        }
            set(value) = memScoped {
                checkHresult(abiIAccessKeyManagerStatics2_7(factory("Windows.UI.Xaml.Input.AccessKeyManager", guidOf(0x962bb594u, 0x2ab3u, 0x47c5u, 0x954b7092f355f797uL)), (if (value) 1 else 0).toUByte()))
            }
    
        val isDisplayModeEnabled: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIAccessKeyManagerStatics_6(factory("Windows.UI.Xaml.Input.AccessKeyManager", guidOf(0x4ca0efe6u, 0xd9c8u, 0x4ebcu, 0xb4c730d1838a81f1uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun onIsDisplayModeEnabledChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.UI.Xaml.Input.AccessKeyManager", guidOf(0x4ca0efe6u, 0xd9c8u, 0x4ebcu, 0xb4c730d1838a81f1uL)), 7, 8, delegate2(guidOf(0xc7e65ce2u, 0xfad5u, 0x5e3bu, 0x9c58186ca8c1dd57uL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun exitDisplayMode(): Unit = memScoped {
            checkHresult(abiIAccessKeyManagerStatics_9(factory("Windows.UI.Xaml.Input.AccessKeyManager", guidOf(0x4ca0efe6u, 0xd9c8u, 0x4ebcu, 0xb4c730d1838a81f1uL))))
            Unit
        }
    
    }
}

private fun abiICanExecuteRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICanExecuteRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICanExecuteRequestedEventArgs_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class CanExecuteRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val parameter: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICanExecuteRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    var canExecute: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICanExecuteRequestedEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICanExecuteRequestedEventArgs_8(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8e75256u, 0x1950u, 0x505du, 0x993b75907ef96830uL)
    }
}

private fun abiICharacterReceivedRoutedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICharacterReceivedRoutedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICharacterReceivedRoutedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICharacterReceivedRoutedEventArgs_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class CharacterReceivedRoutedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val character: Char get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiICharacterReceivedRoutedEventArgs_6(ptr, out.ptr))
        out.value.toInt().toChar()
    }
    val keyStatus: windows.ui.core.CorePhysicalKeyStatus get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiICharacterReceivedRoutedEventArgs_7(ptr, out))
        windows.ui.core.CorePhysicalKeyStatus.read(out)
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICharacterReceivedRoutedEventArgs_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICharacterReceivedRoutedEventArgs_9(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7849fd82u, 0x48e4u, 0x444du, 0x941993ab8892c107uL)
    }
}

private fun abiIContextRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContextRequestedEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class ContextRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Input.ContextRequestedEventArgs"))
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIContextRequestedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIContextRequestedEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42618e0au, 0x1cb6u, 0x46fbu, 0x83740aec68aa5e51uL)
    }
}

private fun abiIDoubleTappedRoutedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDoubleTappedRoutedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDoubleTappedRoutedEventArgs_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDoubleTappedRoutedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class DoubleTappedRoutedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Input.DoubleTappedRoutedEventArgs"))
    val pointerDeviceType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDoubleTappedRoutedEventArgs_6(ptr, out.ptr))
        out.value
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDoubleTappedRoutedEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDoubleTappedRoutedEventArgs_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun getPosition(relativeTo: windows.ui.xaml.UIElement?): windows.foundation.Point = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDoubleTappedRoutedEventArgs_9(ptr, relativeTo?.ptr, out))
        windows.foundation.Point.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf404424u, 0x26dfu, 0x44f4u, 0x87149359249b62d3uL)
    }
}

private fun abiIExecuteRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ExecuteRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val parameter: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIExecuteRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe07fa734u, 0xa0b6u, 0x5755u, 0x9e8724f54cca9372uL)
    }
}

private fun abiIFindNextElementOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFindNextElementOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFindNextElementOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFindNextElementOptions_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIFindNextElementOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFindNextElementOptions_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIFindNextElementOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFindNextElementOptions_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class FindNextElementOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Input.FindNextElementOptions"))
    var searchRoot: windows.ui.xaml.DependencyObject?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFindNextElementOptions_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIFindNextElementOptions_7(ptr, value?.ptr))
        }
    var exclusionRect: windows.foundation.Rect
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIFindNextElementOptions_8(ptr, out))
        windows.foundation.Rect.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIFindNextElementOptions_9(ptr, byValue(s0, 16L)))
        }
    var hintRect: windows.foundation.Rect
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIFindNextElementOptions_10(ptr, out))
        windows.foundation.Rect.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIFindNextElementOptions_11(ptr, byValue(s0, 16L)))
        }
    var xYFocusNavigationStrategyOverride: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFindNextElementOptions_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFindNextElementOptions_13(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd88ae22bu, 0x46c2u, 0x41fcu, 0x897eb5961977b89duL)
    }
}

object FocusInputDeviceKind {
    const val None: Int = 0
    const val Mouse: Int = 1
    const val Touch: Int = 2
    const val Pen: Int = 3
    const val Keyboard: Int = 4
    const val GameController: Int = 5
}

private fun abiIFocusManagerStatics3_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFocusManagerStatics3_7(self: COpaquePointer?, a0: Int, a1: Long, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIFocusManagerStatics4_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIFocusManagerStatics4_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFocusManagerStatics4_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFocusManagerStatics4_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFocusManagerStatics4_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIFocusManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_FocusMovementResult: CValue<GUID> get() = guidOf(0xea4496bu, 0x37deu, 0x5e58u, 0x8b0d2c3990c4cbb2uL)

private fun abiIFocusManagerStatics5_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIFocusManagerStatics5_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFocusManagerStatics5_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIFocusManagerStatics7_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFocusManagerStatics2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class FocusManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc843f50bu, 0x3b83u, 0x4da1u, 0x9d6f557c1169f341uL)
        fun findNextFocusableElement(focusNavigationDirection: Int): windows.ui.xaml.UIElement? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFocusManagerStatics3_6(factory("Windows.UI.Xaml.Input.FocusManager", guidOf(0x60805ebfu, 0xb149u, 0x417du, 0x83f1baeb560e2a47uL)), focusNavigationDirection, out.ptr))
            out.value?.let { windows.ui.xaml.UIElement(it) }
        }
    
        fun findNextFocusableElement(focusNavigationDirection: Int, hintRect: windows.foundation.Rect): windows.ui.xaml.UIElement? = memScoped {
            val s1 = allocArray<LongVar>(2)
            hintRect.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFocusManagerStatics3_7(factory("Windows.UI.Xaml.Input.FocusManager", guidOf(0x60805ebfu, 0xb149u, 0x417du, 0x83f1baeb560e2a47uL)), focusNavigationDirection, byValue(s1, 16L), out.ptr))
            out.value?.let { windows.ui.xaml.UIElement(it) }
        }
    
        fun tryMoveFocus(focusNavigationDirection: Int, focusNavigationOptions: windows.ui.xaml.input.FindNextElementOptions?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIFocusManagerStatics4_6(factory("Windows.UI.Xaml.Input.FocusManager", guidOf(0x29276e9cu, 0x1c6cu, 0x414au, 0xba1c96efd5962bcduL)), focusNavigationDirection, focusNavigationOptions?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun findNextElement(focusNavigationDirection: Int): windows.ui.xaml.DependencyObject? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFocusManagerStatics4_7(factory("Windows.UI.Xaml.Input.FocusManager", guidOf(0x29276e9cu, 0x1c6cu, 0x414au, 0xba1c96efd5962bcduL)), focusNavigationDirection, out.ptr))
            out.value?.let { windows.ui.xaml.DependencyObject(it) }
        }
    
        fun findFirstFocusableElement(searchScope: windows.ui.xaml.DependencyObject?): windows.ui.xaml.DependencyObject? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFocusManagerStatics4_8(factory("Windows.UI.Xaml.Input.FocusManager", guidOf(0x29276e9cu, 0x1c6cu, 0x414au, 0xba1c96efd5962bcduL)), searchScope?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.DependencyObject(it) }
        }
    
        fun findLastFocusableElement(searchScope: windows.ui.xaml.DependencyObject?): windows.ui.xaml.DependencyObject? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFocusManagerStatics4_9(factory("Windows.UI.Xaml.Input.FocusManager", guidOf(0x29276e9cu, 0x1c6cu, 0x414au, 0xba1c96efd5962bcduL)), searchScope?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.DependencyObject(it) }
        }
    
        fun findNextElement(focusNavigationDirection: Int, focusNavigationOptions: windows.ui.xaml.input.FindNextElementOptions?): windows.ui.xaml.DependencyObject? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFocusManagerStatics4_10(factory("Windows.UI.Xaml.Input.FocusManager", guidOf(0x29276e9cu, 0x1c6cu, 0x414au, 0xba1c96efd5962bcduL)), focusNavigationDirection, focusNavigationOptions?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.DependencyObject(it) }
        }
    
        fun getFocusedElement(): Inspectable? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFocusManagerStatics_6(factory("Windows.UI.Xaml.Input.FocusManager", guidOf(0x1eccd326u, 0x8182u, 0x4482u, 0x826a0918e9ed9af7uL)), out.ptr))
            out.value?.let { Inspectable(it) }
        }
    
        suspend fun tryFocusAsync(element: windows.ui.xaml.DependencyObject?, value0: Int): windows.ui.xaml.input.FocusMovementResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFocusManagerStatics5_6(factory("Windows.UI.Xaml.Input.FocusManager", guidOf(0x280edc61u, 0x207au, 0x4d7bu, 0xb98fce165e1b2015uL)), element?.ptr, value0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x1ba9fb88u, 0xfc3du, 0x5a5du, 0xae84a745cfb4397buL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.ui.xaml.input.FocusMovementResult(it) }
                }
            }
        }
    
        suspend fun tryMoveFocusAsync(focusNavigationDirection: Int): windows.ui.xaml.input.FocusMovementResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFocusManagerStatics5_7(factory("Windows.UI.Xaml.Input.FocusManager", guidOf(0x280edc61u, 0x207au, 0x4d7bu, 0xb98fce165e1b2015uL)), focusNavigationDirection, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x1ba9fb88u, 0xfc3du, 0x5a5du, 0xae84a745cfb4397buL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.ui.xaml.input.FocusMovementResult(it) }
                }
            }
        }
    
        suspend fun tryMoveFocusAsync(focusNavigationDirection: Int, focusNavigationOptions: windows.ui.xaml.input.FindNextElementOptions?): windows.ui.xaml.input.FocusMovementResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFocusManagerStatics5_8(factory("Windows.UI.Xaml.Input.FocusManager", guidOf(0x280edc61u, 0x207au, 0x4d7bu, 0xb98fce165e1b2015uL)), focusNavigationDirection, focusNavigationOptions?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x1ba9fb88u, 0xfc3du, 0x5a5du, 0xae84a745cfb4397buL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.ui.xaml.input.FocusMovementResult(it) }
                }
            }
        }
    
        fun getFocusedElement(xamlRoot: windows.ui.xaml.XamlRoot?): Inspectable? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFocusManagerStatics7_6(factory("Windows.UI.Xaml.Input.FocusManager", guidOf(0x95d6fa97u, 0xf0fcu, 0x5c32u, 0xb29d07c04ec966b0uL)), xamlRoot?.ptr, out.ptr))
            out.value?.let { Inspectable(it) }
        }
    
        fun onGotFocus(handler: (Inspectable?, windows.ui.xaml.input.FocusManagerGotFocusEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.UI.Xaml.Input.FocusManager", guidOf(0x3546a1b6u, 0x20bfu, 0x5007u, 0x929de6d32e16afe4uL)), 6, 7, delegate2(guidOf(0x76001564u, 0x62e8u, 0x5a20u, 0xbd3d695cf5a8ad69uL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.ui.xaml.input.FocusManagerGotFocusEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onLostFocus(handler: (Inspectable?, windows.ui.xaml.input.FocusManagerLostFocusEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.UI.Xaml.Input.FocusManager", guidOf(0x3546a1b6u, 0x20bfu, 0x5007u, 0x929de6d32e16afe4uL)), 8, 9, delegate2(guidOf(0x27ab0a3bu, 0x68b4u, 0x5dd3u, 0x86c1cb0c8c2f3919uL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.ui.xaml.input.FocusManagerLostFocusEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onGettingFocus(handler: (Inspectable?, windows.ui.xaml.input.GettingFocusEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.UI.Xaml.Input.FocusManager", guidOf(0x3546a1b6u, 0x20bfu, 0x5007u, 0x929de6d32e16afe4uL)), 10, 11, delegate2(guidOf(0x2efa05aau, 0xbdc0u, 0x518du, 0x827649a629efa642uL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.ui.xaml.input.GettingFocusEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onLosingFocus(handler: (Inspectable?, windows.ui.xaml.input.LosingFocusEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.UI.Xaml.Input.FocusManager", guidOf(0x3546a1b6u, 0x20bfu, 0x5007u, 0x929de6d32e16afe4uL)), 12, 13, delegate2(guidOf(0xb17a4f5fu, 0x1e9fu, 0x5de1u, 0xab5d6f58df7d0e47uL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.ui.xaml.input.LosingFocusEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun tryMoveFocus(focusNavigationDirection: Int): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIFocusManagerStatics2_6(factory("Windows.UI.Xaml.Input.FocusManager", guidOf(0xa920d761u, 0xdd87u, 0x4f31u, 0xbedaef417fe7c04auL)), focusNavigationDirection, out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun abiIFocusManagerGotFocusEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FocusManagerGotFocusEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val newFocusedElement: windows.ui.xaml.DependencyObject? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFocusManagerGotFocusEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97aa5d83u, 0x535bu, 0x507au, 0x868e62b706f06b61uL)
    }
}

private fun abiIFocusManagerLostFocusEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FocusManagerLostFocusEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val oldFocusedElement: windows.ui.xaml.DependencyObject? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFocusManagerLostFocusEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e157e7au, 0x9578u, 0x5cd3u, 0xaaa8051b3d391978uL)
    }
}

private fun abiIFocusMovementResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FocusMovementResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val succeeded: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFocusMovementResult_6(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6dfead3u, 0xc2aeu, 0x44bbu, 0xbfab9c73de8407a4uL)
    }
}

object FocusNavigationDirection {
    const val Next: Int = 0
    const val Previous: Int = 1
    const val Up: Int = 2
    const val Down: Int = 3
    const val Left: Int = 4
    const val Right: Int = 5
    const val None: Int = 6
}

private fun abiIGettingFocusEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGettingFocusEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGettingFocusEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGettingFocusEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGettingFocusEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGettingFocusEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGettingFocusEventArgs_12(self: COpaquePointer?, a0: UByte): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGettingFocusEventArgs_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGettingFocusEventArgs_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGettingFocusEventArgs_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGettingFocusEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGettingFocusEventArgs2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class GettingFocusEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val oldFocusedElement: windows.ui.xaml.DependencyObject? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGettingFocusEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
    var newFocusedElement: windows.ui.xaml.DependencyObject?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGettingFocusEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIGettingFocusEventArgs_8(ptr, value?.ptr))
        }
    val focusState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGettingFocusEventArgs_9(ptr, out.ptr))
        out.value
    }
    val direction: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGettingFocusEventArgs_10(ptr, out.ptr))
        out.value
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGettingFocusEventArgs_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIGettingFocusEventArgs_12(ptr, (if (value) 1 else 0).toUByte()))
        }
    val inputDevice: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGettingFocusEventArgs_13(ptr, out.ptr))
        out.value
    }
    var cancel: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGettingFocusEventArgs_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIGettingFocusEventArgs_15(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun tryCancel(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGettingFocusEventArgs2_6(query(this@GettingFocusEventArgs.ptr, guidOf(0x88754d7bu, 0xb4b9u, 0x4959u, 0x8bce89bf212ed4ebuL)), out.ptr))
        out.value.toInt() != 0
    }
    fun trySetNewFocusedElement(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGettingFocusEventArgs2_7(query(this@GettingFocusEventArgs.ptr, guidOf(0x88754d7bu, 0xb4b9u, 0x4959u, 0x8bce89bf212ed4ebuL)), element?.ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa05b9ceu, 0xc67cu, 0x4be8u, 0x8fd4c44d67877e0duL)
    }
}

private fun abiIHoldingRoutedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHoldingRoutedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHoldingRoutedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHoldingRoutedEventArgs_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHoldingRoutedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class HoldingRoutedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Input.HoldingRoutedEventArgs"))
    val pointerDeviceType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHoldingRoutedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val holdingState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHoldingRoutedEventArgs_7(ptr, out.ptr))
        out.value
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHoldingRoutedEventArgs_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIHoldingRoutedEventArgs_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun getPosition(relativeTo: windows.ui.xaml.UIElement?): windows.foundation.Point = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHoldingRoutedEventArgs_10(ptr, relativeTo?.ptr, out))
        windows.foundation.Point.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc246ff23u, 0xd80du, 0x44deu, 0x8db90d815e269ac0uL)
    }
}

private fun abiICommand_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICommand_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ICommand(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onCanExecuteChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun canExecute(parameter: Inspectable?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommand_8(ptr, parameter?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun execute(parameter: Inspectable?): Unit = memScoped {
        checkHresult(abiICommand_9(ptr, parameter?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5af3542u, 0xca67u, 0x4081u, 0x995b709dd13792dfuL)
    }
}

private fun abiIInertiaExpansionBehavior_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaExpansionBehavior_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIInertiaExpansionBehavior_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaExpansionBehavior_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

class InertiaExpansionBehavior(ptr: COpaquePointer) : Inspectable(ptr) {
    var desiredDeceleration: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIInertiaExpansionBehavior_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInertiaExpansionBehavior_7(ptr, value))
        }
    var desiredExpansion: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIInertiaExpansionBehavior_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInertiaExpansionBehavior_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x751d87e5u, 0x8d42u, 0x44c5u, 0x965e3cd30cc9d6f7uL)
    }
}

private fun abiIInertiaRotationBehavior_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaRotationBehavior_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIInertiaRotationBehavior_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaRotationBehavior_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

class InertiaRotationBehavior(ptr: COpaquePointer) : Inspectable(ptr) {
    var desiredDeceleration: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIInertiaRotationBehavior_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInertiaRotationBehavior_7(ptr, value))
        }
    var desiredRotation: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIInertiaRotationBehavior_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInertiaRotationBehavior_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x424cfb2eu, 0xbbfdu, 0x4625u, 0xae7820c65bf1efafuL)
    }
}

private fun abiIInertiaTranslationBehavior_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaTranslationBehavior_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIInertiaTranslationBehavior_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaTranslationBehavior_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

class InertiaTranslationBehavior(ptr: COpaquePointer) : Inspectable(ptr) {
    var desiredDeceleration: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIInertiaTranslationBehavior_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInertiaTranslationBehavior_7(ptr, value))
        }
    var desiredDisplacement: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIInertiaTranslationBehavior_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInertiaTranslationBehavior_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45d3a512u, 0x3b32u, 0x4882u, 0xa4c2ecfa2d4b6df0uL)
    }
}

val IID_IVector_InputScopeName: CValue<GUID> get() = guidOf(0x703fe123u, 0xd766u, 0x562fu, 0xb2101980bb2a0d33uL)

private fun abiIVector_1_6_30578(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_30579(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_InputScopeName: CValue<GUID> get() = guidOf(0xfcd65a82u, 0x5328u, 0x53bcu, 0xa884c209aafabf78uL)

private fun abiIVectorView_1_6_30580(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_30581(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_InputScopeName(ptr: COpaquePointer) : ComVector<windows.ui.xaml.input.InputScopeName?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.input.InputScopeName? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_30580(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.input.InputScopeName(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_30581(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcd65a82u, 0x5328u, 0x53bcu, 0xa884c209aafabf78uL)
    }
}

private fun abiIVector_1_8_30582(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_30583(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_30584(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_30585(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_30586(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_30587(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_30588(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_InputScopeName(ptr: COpaquePointer) : ComVector<windows.ui.xaml.input.InputScopeName?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.input.InputScopeName? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_30578(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.input.InputScopeName(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_30579(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.input.IVectorView_InputScopeName? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_30582(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.input.IVectorView_InputScopeName(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.input.InputScopeName?): Unit = memScoped {
        checkHresult(abiIVector_1_10_30583(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.input.InputScopeName?): Unit = memScoped {
        checkHresult(abiIVector_1_11_30584(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_30585(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.input.InputScopeName?): Unit = memScoped {
        checkHresult(abiIVector_1_13_30586(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_30587(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_30588(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x703fe123u, 0xd766u, 0x562fu, 0xb2101980bb2a0d33uL)
    }
}

private fun abiIInputScope_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InputScope(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Input.InputScope"))
    val names: windows.ui.xaml.input.IVector_InputScopeName? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInputScope_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.input.IVector_InputScopeName(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c0f85f3u, 0xf9d8u, 0x4220u, 0xb666045d074d9bfauL)
    }
}

private fun abiIInputScopeName_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInputScopeName_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInputScopeNameFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class InputScopeName(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Input.InputScopeName"))
    constructor(nameValue: Int) : this(newInputScopeName0(nameValue))
    var nameValue: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInputScopeName_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInputScopeName_7(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd3e6997u, 0x8fbu, 0x4cbau, 0xa021792d7589fd5auL)
    }
}

private fun newInputScopeName0(nameValue: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIInputScopeNameFactory_6(factory("Windows.UI.Xaml.Input.InputScopeName", guidOf(0x4a40bb52u, 0x4bd7u, 0x4e54u, 0x86171cda8a1eda7fuL)), nameValue, out.ptr))
    out.value!!
}

object InputScopeNameValue {
    const val Default: Int = 0
    const val Url: Int = 1
    const val EmailSmtpAddress: Int = 5
    const val PersonalFullName: Int = 7
    const val CurrencyAmountAndSymbol: Int = 20
    const val CurrencyAmount: Int = 21
    const val DateMonthNumber: Int = 23
    const val DateDayNumber: Int = 24
    const val DateYear: Int = 25
    const val Digits: Int = 28
    const val Number: Int = 29
    const val Password: Int = 31
    const val TelephoneNumber: Int = 32
    const val TelephoneCountryCode: Int = 33
    const val TelephoneAreaCode: Int = 34
    const val TelephoneLocalNumber: Int = 35
    const val TimeHour: Int = 37
    const val TimeMinutesOrSeconds: Int = 38
    const val NumberFullWidth: Int = 39
    const val AlphanumericHalfWidth: Int = 40
    const val AlphanumericFullWidth: Int = 41
    const val Hiragana: Int = 44
    const val KatakanaHalfWidth: Int = 45
    const val KatakanaFullWidth: Int = 46
    const val Hanja: Int = 47
    const val HangulHalfWidth: Int = 48
    const val HangulFullWidth: Int = 49
    const val Search: Int = 50
    const val Formula: Int = 51
    const val SearchIncremental: Int = 52
    const val ChineseHalfWidth: Int = 53
    const val ChineseFullWidth: Int = 54
    const val NativeScript: Int = 55
    const val Text: Int = 57
    const val Chat: Int = 58
    const val NameOrPhoneNumber: Int = 59
    const val EmailNameOrAddress: Int = 60
    const val Private: Int = 61
    const val Maps: Int = 62
    const val NumericPassword: Int = 63
    const val NumericPin: Int = 64
    const val AlphanumericPin: Int = 65
    const val FormulaNumber: Int = 67
    const val ChatWithoutEmoji: Int = 68
}

private fun abiIKeyRoutedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyRoutedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyRoutedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyRoutedEventArgs_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIKeyRoutedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyRoutedEventArgs3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KeyRoutedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIKeyRoutedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val keyStatus: windows.ui.core.CorePhysicalKeyStatus get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIKeyRoutedEventArgs_7(ptr, out))
        windows.ui.core.CorePhysicalKeyStatus.read(out)
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIKeyRoutedEventArgs_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIKeyRoutedEventArgs_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    val originalKey: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIKeyRoutedEventArgs2_6(query(this@KeyRoutedEventArgs.ptr, guidOf(0x1b02d57au, 0x9634u, 0x4f14u, 0x91b2133e42fdb3cduL)), out.ptr))
        out.value
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyRoutedEventArgs3_6(query(this@KeyRoutedEventArgs.ptr, guidOf(0x2779f5b4u, 0xca41u, 0x411bu, 0xa8eff4fc78e78057uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4cd3dfeu, 0x4079u, 0x42e9u, 0xa39a3095d3f049c6uL)
    }
}

object KeyTipPlacementMode {
    const val Auto: Int = 0
    const val Bottom: Int = 1
    const val Top: Int = 2
    const val Left: Int = 3
    const val Right: Int = 4
    const val Center: Int = 5
    const val Hidden: Int = 6
}

private fun abiIKeyboardAccelerator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyboardAccelerator_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIKeyboardAccelerator_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyboardAccelerator_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIKeyboardAccelerator_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyboardAccelerator_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIKeyboardAccelerator_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyboardAccelerator_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyboardAcceleratorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyboardAcceleratorStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyboardAcceleratorStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyboardAcceleratorStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KeyboardAccelerator(ptr: COpaquePointer) : Inspectable(ptr) {
    var key: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIKeyboardAccelerator_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIKeyboardAccelerator_7(ptr, value))
        }
    var modifiers: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIKeyboardAccelerator_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIKeyboardAccelerator_9(ptr, value))
        }
    var isEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIKeyboardAccelerator_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIKeyboardAccelerator_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var scopeOwner: windows.ui.xaml.DependencyObject?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyboardAccelerator_12(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIKeyboardAccelerator_13(ptr, value?.ptr))
        }
    fun onInvoked(handler: (windows.ui.xaml.input.KeyboardAccelerator?, windows.ui.xaml.input.KeyboardAcceleratorInvokedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xf763f3aeu, 0xb1ebu, 0x5592u, 0xa091d508f32b0b2cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.input.KeyboardAccelerator(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.KeyboardAcceleratorInvokedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92e6181eu, 0x19aeu, 0x465au, 0x9b3ca71ee9ea7420uL)
        val keyProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyboardAcceleratorStatics_6(factory("Windows.UI.Xaml.Input.KeyboardAccelerator", guidOf(0x3bd43d51u, 0x9bb3u, 0x456du, 0xbf15804adfb86261uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val modifiersProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyboardAcceleratorStatics_7(factory("Windows.UI.Xaml.Input.KeyboardAccelerator", guidOf(0x3bd43d51u, 0x9bb3u, 0x456du, 0xbf15804adfb86261uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isEnabledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyboardAcceleratorStatics_8(factory("Windows.UI.Xaml.Input.KeyboardAccelerator", guidOf(0x3bd43d51u, 0x9bb3u, 0x456du, 0xbf15804adfb86261uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val scopeOwnerProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyboardAcceleratorStatics_9(factory("Windows.UI.Xaml.Input.KeyboardAccelerator", guidOf(0x3bd43d51u, 0x9bb3u, 0x456du, 0xbf15804adfb86261uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIKeyboardAcceleratorInvokedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyboardAcceleratorInvokedEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIKeyboardAcceleratorInvokedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyboardAcceleratorInvokedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KeyboardAcceleratorInvokedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIKeyboardAcceleratorInvokedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIKeyboardAcceleratorInvokedEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    val element: windows.ui.xaml.DependencyObject? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyboardAcceleratorInvokedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
    val keyboardAccelerator: windows.ui.xaml.input.KeyboardAccelerator? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyboardAcceleratorInvokedEventArgs2_6(query(this@KeyboardAcceleratorInvokedEventArgs.ptr, guidOf(0xbefca4b8u, 0x5907u, 0x48eeu, 0x8e219c969078fa11uL)), out.ptr))
        out.value?.let { windows.ui.xaml.input.KeyboardAccelerator(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc00b03f2u, 0x4e7u, 0x4415u, 0xb17dd76b9490de2buL)
    }
}

object KeyboardAcceleratorPlacementMode {
    const val Auto: Int = 0
    const val Hidden: Int = 1
}

object KeyboardNavigationMode {
    const val Local: Int = 0
    const val Cycle: Int = 1
    const val Once: Int = 2
}

private fun abiILosingFocusEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILosingFocusEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILosingFocusEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILosingFocusEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILosingFocusEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILosingFocusEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILosingFocusEventArgs_12(self: COpaquePointer?, a0: UByte): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILosingFocusEventArgs_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILosingFocusEventArgs_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILosingFocusEventArgs_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILosingFocusEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILosingFocusEventArgs2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class LosingFocusEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val oldFocusedElement: windows.ui.xaml.DependencyObject? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILosingFocusEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
    var newFocusedElement: windows.ui.xaml.DependencyObject?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILosingFocusEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
        set(value) = memScoped {
            checkHresult(abiILosingFocusEventArgs_8(ptr, value?.ptr))
        }
    val focusState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILosingFocusEventArgs_9(ptr, out.ptr))
        out.value
    }
    val direction: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILosingFocusEventArgs_10(ptr, out.ptr))
        out.value
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILosingFocusEventArgs_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiILosingFocusEventArgs_12(ptr, (if (value) 1 else 0).toUByte()))
        }
    val inputDevice: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILosingFocusEventArgs_13(ptr, out.ptr))
        out.value
    }
    var cancel: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILosingFocusEventArgs_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiILosingFocusEventArgs_15(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun tryCancel(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILosingFocusEventArgs2_6(query(this@LosingFocusEventArgs.ptr, guidOf(0x493fad9u, 0xc27fu, 0x469fu, 0x8e6252b3a4f7cd54uL)), out.ptr))
        out.value.toInt() != 0
    }
    fun trySetNewFocusedElement(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILosingFocusEventArgs2_7(query(this@LosingFocusEventArgs.ptr, guidOf(0x493fad9u, 0xc27fu, 0x469fu, 0x8e6252b3a4f7cd54uL)), element?.ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf9f683c7u, 0xd789u, 0x472bu, 0xaa936d4105e6dabeuL)
    }
}

private fun abiIManipulationCompletedRoutedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationCompletedRoutedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationCompletedRoutedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationCompletedRoutedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationCompletedRoutedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationCompletedRoutedEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationCompletedRoutedEventArgs_12(self: COpaquePointer?, a0: UByte): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIManipulationCompletedRoutedEventArgs_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ManipulationCompletedRoutedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Input.ManipulationCompletedRoutedEventArgs"))
    val container: windows.ui.xaml.UIElement? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIManipulationCompletedRoutedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.UIElement(it) }
    }
    val position: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIManipulationCompletedRoutedEventArgs_7(ptr, out))
        windows.foundation.Point.read(out)
    }
    val isInertial: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIManipulationCompletedRoutedEventArgs_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val cumulative: windows.ui.input.ManipulationDelta get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIManipulationCompletedRoutedEventArgs_9(ptr, out))
        windows.ui.input.ManipulationDelta.read(out)
    }
    val velocities: windows.ui.input.ManipulationVelocities get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIManipulationCompletedRoutedEventArgs_10(ptr, out))
        windows.ui.input.ManipulationVelocities.read(out)
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIManipulationCompletedRoutedEventArgs_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIManipulationCompletedRoutedEventArgs_12(ptr, (if (value) 1 else 0).toUByte()))
        }
    val pointerDeviceType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIManipulationCompletedRoutedEventArgs_13(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5ad9b23u, 0x2f41u, 0x498eu, 0x8319015ee8a75346uL)
    }
}

private fun abiIManipulationDeltaRoutedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationDeltaRoutedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationDeltaRoutedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationDeltaRoutedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationDeltaRoutedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationDeltaRoutedEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationDeltaRoutedEventArgs_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationDeltaRoutedEventArgs_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIManipulationDeltaRoutedEventArgs_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationDeltaRoutedEventArgs_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class ManipulationDeltaRoutedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Input.ManipulationDeltaRoutedEventArgs"))
    val container: windows.ui.xaml.UIElement? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIManipulationDeltaRoutedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.UIElement(it) }
    }
    val position: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIManipulationDeltaRoutedEventArgs_7(ptr, out))
        windows.foundation.Point.read(out)
    }
    val isInertial: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIManipulationDeltaRoutedEventArgs_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val delta: windows.ui.input.ManipulationDelta get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIManipulationDeltaRoutedEventArgs_9(ptr, out))
        windows.ui.input.ManipulationDelta.read(out)
    }
    val cumulative: windows.ui.input.ManipulationDelta get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIManipulationDeltaRoutedEventArgs_10(ptr, out))
        windows.ui.input.ManipulationDelta.read(out)
    }
    val velocities: windows.ui.input.ManipulationVelocities get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIManipulationDeltaRoutedEventArgs_11(ptr, out))
        windows.ui.input.ManipulationVelocities.read(out)
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIManipulationDeltaRoutedEventArgs_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIManipulationDeltaRoutedEventArgs_13(ptr, (if (value) 1 else 0).toUByte()))
        }
    val pointerDeviceType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIManipulationDeltaRoutedEventArgs_14(ptr, out.ptr))
        out.value
    }
    fun complete(): Unit = memScoped {
        checkHresult(abiIManipulationDeltaRoutedEventArgs_15(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x400d5794u, 0x4c6fu, 0x491du, 0x82d63517109399c6uL)
    }
}

private fun abiIManipulationInertiaStartingRoutedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationInertiaStartingRoutedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationInertiaStartingRoutedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationInertiaStartingRoutedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationInertiaStartingRoutedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationInertiaStartingRoutedEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationInertiaStartingRoutedEventArgs_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationInertiaStartingRoutedEventArgs_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationInertiaStartingRoutedEventArgs_14(self: COpaquePointer?, a0: UByte): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIManipulationInertiaStartingRoutedEventArgs_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationInertiaStartingRoutedEventArgs_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationInertiaStartingRoutedEventArgs_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationInertiaStartingRoutedEventArgs_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ManipulationInertiaStartingRoutedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Input.ManipulationInertiaStartingRoutedEventArgs"))
    val container: windows.ui.xaml.UIElement? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIManipulationInertiaStartingRoutedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.UIElement(it) }
    }
    var expansionBehavior: windows.ui.xaml.input.InertiaExpansionBehavior?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIManipulationInertiaStartingRoutedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.input.InertiaExpansionBehavior(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIManipulationInertiaStartingRoutedEventArgs_8(ptr, value?.ptr))
        }
    var rotationBehavior: windows.ui.xaml.input.InertiaRotationBehavior?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIManipulationInertiaStartingRoutedEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.input.InertiaRotationBehavior(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIManipulationInertiaStartingRoutedEventArgs_10(ptr, value?.ptr))
        }
    var translationBehavior: windows.ui.xaml.input.InertiaTranslationBehavior?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIManipulationInertiaStartingRoutedEventArgs_11(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.input.InertiaTranslationBehavior(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIManipulationInertiaStartingRoutedEventArgs_12(ptr, value?.ptr))
        }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIManipulationInertiaStartingRoutedEventArgs_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIManipulationInertiaStartingRoutedEventArgs_14(ptr, (if (value) 1 else 0).toUByte()))
        }
    val pointerDeviceType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIManipulationInertiaStartingRoutedEventArgs_15(ptr, out.ptr))
        out.value
    }
    val delta: windows.ui.input.ManipulationDelta get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIManipulationInertiaStartingRoutedEventArgs_16(ptr, out))
        windows.ui.input.ManipulationDelta.read(out)
    }
    val cumulative: windows.ui.input.ManipulationDelta get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIManipulationInertiaStartingRoutedEventArgs_17(ptr, out))
        windows.ui.input.ManipulationDelta.read(out)
    }
    val velocities: windows.ui.input.ManipulationVelocities get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIManipulationInertiaStartingRoutedEventArgs_18(ptr, out))
        windows.ui.input.ManipulationVelocities.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x246a91a9u, 0xca43u, 0x4c0bu, 0xacef81e8b8147520uL)
    }
}

object ManipulationModes {
    const val None: Int = 0
    const val TranslateX: Int = 1
    const val TranslateY: Int = 2
    const val TranslateRailsX: Int = 4
    const val TranslateRailsY: Int = 8
    const val Rotate: Int = 16
    const val Scale: Int = 32
    const val TranslateInertia: Int = 64
    const val RotateInertia: Int = 128
    const val ScaleInertia: Int = 256
    const val All: Int = 65535
    const val System: Int = 65536
}

private fun abiIManipulationPivot_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationPivot_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIManipulationPivot_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationPivot_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIManipulationPivotFactory_6(self: COpaquePointer?, a0: Long, a1: Double, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Double, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class ManipulationPivot(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Input.ManipulationPivot"))
    constructor(center: windows.foundation.Point, radius: Double) : this(newManipulationPivot0(center, radius))
    var center: windows.foundation.Point
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIManipulationPivot_6(ptr, out))
        windows.foundation.Point.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIManipulationPivot_7(ptr, byValue(s0, 8L)))
        }
    var radius: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIManipulationPivot_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIManipulationPivot_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e3838a5u, 0xe6c2u, 0x4998u, 0x82ac18748b141666uL)
    }
}

private fun newManipulationPivot0(center: windows.foundation.Point, radius: Double): COpaquePointer = memScoped {
    val s0 = allocArray<LongVar>(1)
    center.write(s0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIManipulationPivotFactory_6(factory("Windows.UI.Xaml.Input.ManipulationPivot", guidOf(0x6d05b039u, 0x3702u, 0x4396u, 0xad9ba825efa63a3buL)), byValue(s0, 8L), radius, out.ptr))
    out.value!!
}

private fun abiIManipulationStartedRoutedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationStartedRoutedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationStartedRoutedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationStartedRoutedEventArgs_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIManipulationStartedRoutedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationStartedRoutedEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationStartedRoutedEventArgs_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class ManipulationStartedRoutedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val container: windows.ui.xaml.UIElement? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIManipulationStartedRoutedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.UIElement(it) }
    }
    val position: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIManipulationStartedRoutedEventArgs_7(ptr, out))
        windows.foundation.Point.read(out)
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIManipulationStartedRoutedEventArgs_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIManipulationStartedRoutedEventArgs_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    val pointerDeviceType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIManipulationStartedRoutedEventArgs_10(ptr, out.ptr))
        out.value
    }
    val cumulative: windows.ui.input.ManipulationDelta get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIManipulationStartedRoutedEventArgs_11(ptr, out))
        windows.ui.input.ManipulationDelta.read(out)
    }
    fun complete(): Unit = memScoped {
        checkHresult(abiIManipulationStartedRoutedEventArgs_12(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5db1aa05u, 0x9f80u, 0x48b6u, 0xae6c4f119de8ff13uL)
    }
}

private fun abiIManipulationStartingRoutedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationStartingRoutedEventArgs_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIManipulationStartingRoutedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationStartingRoutedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationStartingRoutedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationStartingRoutedEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationStartingRoutedEventArgs_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationStartingRoutedEventArgs_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class ManipulationStartingRoutedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Input.ManipulationStartingRoutedEventArgs"))
    var mode: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIManipulationStartingRoutedEventArgs_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIManipulationStartingRoutedEventArgs_7(ptr, value))
        }
    var container: windows.ui.xaml.UIElement?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIManipulationStartingRoutedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.UIElement(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIManipulationStartingRoutedEventArgs_9(ptr, value?.ptr))
        }
    var pivot: windows.ui.xaml.input.ManipulationPivot?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIManipulationStartingRoutedEventArgs_10(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.input.ManipulationPivot(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIManipulationStartingRoutedEventArgs_11(ptr, value?.ptr))
        }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIManipulationStartingRoutedEventArgs_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIManipulationStartingRoutedEventArgs_13(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18d636b7u, 0x53a4u, 0x4c15u, 0xa498f3a9ca212a42uL)
    }
}

private fun abiINoFocusCandidateFoundEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINoFocusCandidateFoundEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINoFocusCandidateFoundEventArgs_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiINoFocusCandidateFoundEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class NoFocusCandidateFoundEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val direction: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINoFocusCandidateFoundEventArgs_6(ptr, out.ptr))
        out.value
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINoFocusCandidateFoundEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiINoFocusCandidateFoundEventArgs_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    val inputDevice: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINoFocusCandidateFoundEventArgs_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec3601a7u, 0x1007u, 0x48f9u, 0xb6b3ed0bea53937duL)
    }
}

private fun abiIPointer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Pointer(ptr: COpaquePointer) : Inspectable(ptr) {
    val pointerId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPointer_6(ptr, out.ptr))
        out.value
    }
    val pointerDeviceType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPointer_7(ptr, out.ptr))
        out.value
    }
    val isInContact: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPointer_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isInRange: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPointer_9(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ee8f39fu, 0x747du, 0x4171u, 0x90e6cd37a9dffb11uL)
    }
}

private fun abiIPointerRoutedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerRoutedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerRoutedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerRoutedEventArgs_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPointerRoutedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVector_PointerPoint: CValue<GUID> get() = guidOf(0xdfa655cfu, 0xfde7u, 0x5048u, 0xb4bfc909231b7edbuL)

val IID_IVectorView_PointerPoint: CValue<GUID> get() = guidOf(0xf0f57411u, 0x7786u, 0x5174u, 0x87524c5e834b6da2uL)

class IVectorView_PointerPoint(ptr: COpaquePointer) : ComVector<windows.ui.input.PointerPoint?>(ptr) {
    override operator fun get(index: UInt): windows.ui.input.PointerPoint? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_30580(ptr, index, out.ptr))
        out.value?.let { windows.ui.input.PointerPoint(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_30581(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0f57411u, 0x7786u, 0x5174u, 0x87524c5e834b6da2uL)
    }
}

class IVector_PointerPoint(ptr: COpaquePointer) : ComVector<windows.ui.input.PointerPoint?>(ptr) {
    override operator fun get(index: UInt): windows.ui.input.PointerPoint? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_30578(ptr, index, out.ptr))
        out.value?.let { windows.ui.input.PointerPoint(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_30579(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.input.IVectorView_PointerPoint? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_30582(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.input.IVectorView_PointerPoint(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.input.PointerPoint?): Unit = memScoped {
        checkHresult(abiIVector_1_10_30583(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.input.PointerPoint?): Unit = memScoped {
        checkHresult(abiIVector_1_11_30584(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_30585(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.input.PointerPoint?): Unit = memScoped {
        checkHresult(abiIVector_1_13_30586(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_30587(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_30588(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdfa655cfu, 0xfde7u, 0x5048u, 0xb4bfc909231b7edbuL)
    }
}

private fun abiIPointerRoutedEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPointerRoutedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PointerRoutedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val pointer: windows.ui.xaml.input.Pointer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPointerRoutedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.input.Pointer(it) }
    }
    val keyModifiers: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPointerRoutedEventArgs_7(ptr, out.ptr))
        out.value
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPointerRoutedEventArgs_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPointerRoutedEventArgs_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun getCurrentPoint(relativeTo: windows.ui.xaml.UIElement?): windows.ui.input.PointerPoint? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPointerRoutedEventArgs_10(ptr, relativeTo?.ptr, out.ptr))
        out.value?.let { windows.ui.input.PointerPoint(it) }
    }
    fun getIntermediatePoints(relativeTo: windows.ui.xaml.UIElement?): windows.ui.xaml.input.IVector_PointerPoint? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPointerRoutedEventArgs_11(ptr, relativeTo?.ptr, out.ptr))
        out.value?.let { windows.ui.xaml.input.IVector_PointerPoint(it) }
    }
    val isGenerated: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPointerRoutedEventArgs2_6(query(this@PointerRoutedEventArgs.ptr, guidOf(0x821f294u, 0x1de6u, 0x4711u, 0xba7c8d4b8b0911d0uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda628f0au, 0x9752u, 0x49e2u, 0xbde249eccab9194duL)
    }
}

private fun abiIProcessKeyboardAcceleratorEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessKeyboardAcceleratorEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessKeyboardAcceleratorEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessKeyboardAcceleratorEventArgs_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class ProcessKeyboardAcceleratorEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIProcessKeyboardAcceleratorEventArgs_6(ptr, out.ptr))
        out.value
    }
    val modifiers: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIProcessKeyboardAcceleratorEventArgs_7(ptr, out.ptr))
        out.value
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIProcessKeyboardAcceleratorEventArgs_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIProcessKeyboardAcceleratorEventArgs_9(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb79c216u, 0x972bu, 0x440cu, 0x9b832b4198dcf09duL)
    }
}

private fun abiIRightTappedRoutedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRightTappedRoutedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRightTappedRoutedEventArgs_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRightTappedRoutedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class RightTappedRoutedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Input.RightTappedRoutedEventArgs"))
    val pointerDeviceType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRightTappedRoutedEventArgs_6(ptr, out.ptr))
        out.value
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRightTappedRoutedEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIRightTappedRoutedEventArgs_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun getPosition(relativeTo: windows.ui.xaml.UIElement?): windows.foundation.Point = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIRightTappedRoutedEventArgs_9(ptr, relativeTo?.ptr, out))
        windows.foundation.Point.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6834869du, 0x7bd5u, 0x4033u, 0xb237172f79abe393uL)
    }
}

private fun abiIStandardUICommand_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStandardUICommandStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StandardUICommand(ptr: COpaquePointer) : Inspectable(ptr) {
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStandardUICommand_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2bf7f43u, 0x504u, 0x52d0u, 0x8aa60cb0f756eb27uL)
        val kindProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardUICommandStatics_6(factory("Windows.UI.Xaml.Input.StandardUICommand", guidOf(0x7ea87ed9u, 0x2978u, 0x5533u, 0x9b2e6759ce88569fuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

object StandardUICommandKind {
    const val None: Int = 0
    const val Cut: Int = 1
    const val Copy: Int = 2
    const val Paste: Int = 3
    const val SelectAll: Int = 4
    const val Delete: Int = 5
    const val Share: Int = 6
    const val Save: Int = 7
    const val Open: Int = 8
    const val Close: Int = 9
    const val Pause: Int = 10
    const val Play: Int = 11
    const val Stop: Int = 12
    const val Forward: Int = 13
    const val Backward: Int = 14
    const val Undo: Int = 15
    const val Redo: Int = 16
}

private fun abiITappedRoutedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITappedRoutedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITappedRoutedEventArgs_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITappedRoutedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class TappedRoutedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Input.TappedRoutedEventArgs"))
    val pointerDeviceType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITappedRoutedEventArgs_6(ptr, out.ptr))
        out.value
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITappedRoutedEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiITappedRoutedEventArgs_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun getPosition(relativeTo: windows.ui.xaml.UIElement?): windows.foundation.Point = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiITappedRoutedEventArgs_9(ptr, relativeTo?.ptr, out))
        windows.foundation.Point.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa099e6beu, 0xe624u, 0x459au, 0xbb1de05c73e2cc66uL)
    }
}

object XYFocusKeyboardNavigationMode {
    const val Auto: Int = 0
    const val Enabled: Int = 1
    const val Disabled: Int = 2
}

object XYFocusNavigationStrategy {
    const val Auto: Int = 0
    const val Projection: Int = 1
    const val NavigationDirectionDistance: Int = 2
    const val RectilinearDistance: Int = 3
}

object XYFocusNavigationStrategyOverride {
    const val None: Int = 0
    const val Auto: Int = 1
    const val Projection: Int = 2
    const val NavigationDirectionDistance: Int = 3
    const val RectilinearDistance: Int = 4
}

private fun abiIXamlUICommand_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlUICommand_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlUICommand_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlUICommand_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_KeyboardAccelerator: CValue<GUID> get() = guidOf(0xe4927febu, 0x1e4au, 0x5be3u, 0xbda362cf4e520258uL)

val IID_IVectorView_KeyboardAccelerator: CValue<GUID> get() = guidOf(0x4d5e3d08u, 0xe27cu, 0x5d05u, 0xa1dc9885a51c3721uL)

class IVectorView_KeyboardAccelerator(ptr: COpaquePointer) : ComVector<windows.ui.xaml.input.KeyboardAccelerator?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.input.KeyboardAccelerator? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_30580(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.input.KeyboardAccelerator(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_30581(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d5e3d08u, 0xe27cu, 0x5d05u, 0xa1dc9885a51c3721uL)
    }
}

class IVector_KeyboardAccelerator(ptr: COpaquePointer) : ComVector<windows.ui.xaml.input.KeyboardAccelerator?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.input.KeyboardAccelerator? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_30578(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.input.KeyboardAccelerator(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_30579(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.input.IVectorView_KeyboardAccelerator? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_30582(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.input.IVectorView_KeyboardAccelerator(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.input.KeyboardAccelerator?): Unit = memScoped {
        checkHresult(abiIVector_1_10_30583(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.input.KeyboardAccelerator?): Unit = memScoped {
        checkHresult(abiIVector_1_11_30584(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_30585(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.input.KeyboardAccelerator?): Unit = memScoped {
        checkHresult(abiIVector_1_13_30586(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_30587(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_30588(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4927febu, 0x1e4au, 0x5be3u, 0xbda362cf4e520258uL)
    }
}

private fun abiIXamlUICommand_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlUICommand_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlUICommand_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlUICommand_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlUICommand_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlUICommand_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlUICommand_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlUICommand_21(self: COpaquePointer?): Int = method(self, 21).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXamlUICommandStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlUICommandStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlUICommandStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlUICommandStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlUICommandStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlUICommandStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class XamlUICommand(ptr: COpaquePointer) : Inspectable(ptr) {
    var label: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlUICommand_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIXamlUICommand_7(ptr, h0))
        }
    var iconSource: windows.ui.xaml.controls.IconSource?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlUICommand_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.IconSource(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIXamlUICommand_9(ptr, value?.ptr))
        }
    val keyboardAccelerators: windows.ui.xaml.input.IVector_KeyboardAccelerator? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlUICommand_10(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.input.IVector_KeyboardAccelerator(it) }
    }
    var accessKey: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlUICommand_11(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIXamlUICommand_12(ptr, h0))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlUICommand_13(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIXamlUICommand_14(ptr, h0))
        }
    var command: windows.ui.xaml.input.ICommand?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlUICommand_15(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.input.ICommand(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xe5af3542u, 0xca67u, 0x4081u, 0x995b709dd13792dfuL)) }
            checkHresult(abiIXamlUICommand_16(ptr, q0))
        }
    fun onExecuteRequested(handler: (windows.ui.xaml.input.XamlUICommand?, windows.ui.xaml.input.ExecuteRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 17, 18, delegate2(guidOf(0x35fb4834u, 0x1b34u, 0x541cu, 0xbd97e6c60be9b4fbuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.input.XamlUICommand(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.ExecuteRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCanExecuteRequested(handler: (windows.ui.xaml.input.XamlUICommand?, windows.ui.xaml.input.CanExecuteRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 19, 20, delegate2(guidOf(0xbc9f083eu, 0xf27fu, 0x51e3u, 0x847e620e047b4a0cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.input.XamlUICommand(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.CanExecuteRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun notifyCanExecuteChanged(): Unit = memScoped {
        checkHresult(abiIXamlUICommand_21(ptr))
        Unit
    }
    fun onCanExecuteChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@XamlUICommand.ptr, guidOf(0xe5af3542u, 0xca67u, 0x4081u, 0x995b709dd13792dfuL)), 6, 7, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun canExecute(parameter: Inspectable?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommand_8(query(this@XamlUICommand.ptr, guidOf(0xe5af3542u, 0xca67u, 0x4081u, 0x995b709dd13792dfuL)), parameter?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun execute(parameter: Inspectable?): Unit = memScoped {
        checkHresult(abiICommand_9(query(this@XamlUICommand.ptr, guidOf(0xe5af3542u, 0xca67u, 0x4081u, 0x995b709dd13792dfuL)), parameter?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8494f8d4u, 0xead1u, 0x5f01u, 0xad2ea8cad4f9dc0euL)
        val labelProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIXamlUICommandStatics_6(factory("Windows.UI.Xaml.Input.XamlUICommand", guidOf(0x66bc457cu, 0x1a0cu, 0x58edu, 0x876e71533f966db6uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val iconSourceProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIXamlUICommandStatics_7(factory("Windows.UI.Xaml.Input.XamlUICommand", guidOf(0x66bc457cu, 0x1a0cu, 0x58edu, 0x876e71533f966db6uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val keyboardAcceleratorsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIXamlUICommandStatics_8(factory("Windows.UI.Xaml.Input.XamlUICommand", guidOf(0x66bc457cu, 0x1a0cu, 0x58edu, 0x876e71533f966db6uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val accessKeyProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIXamlUICommandStatics_9(factory("Windows.UI.Xaml.Input.XamlUICommand", guidOf(0x66bc457cu, 0x1a0cu, 0x58edu, 0x876e71533f966db6uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val descriptionProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIXamlUICommandStatics_10(factory("Windows.UI.Xaml.Input.XamlUICommand", guidOf(0x66bc457cu, 0x1a0cu, 0x58edu, 0x876e71533f966db6uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val commandProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIXamlUICommandStatics_11(factory("Windows.UI.Xaml.Input.XamlUICommand", guidOf(0x66bc457cu, 0x1a0cu, 0x58edu, 0x876e71533f966db6uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

