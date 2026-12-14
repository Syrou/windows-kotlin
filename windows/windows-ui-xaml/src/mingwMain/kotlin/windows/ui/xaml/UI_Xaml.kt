@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.xaml

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAdaptiveTrigger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveTrigger_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIAdaptiveTrigger_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveTrigger_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIAdaptiveTriggerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveTriggerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AdaptiveTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    var minWindowWidth: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAdaptiveTrigger_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAdaptiveTrigger_7(ptr, value))
        }
    var minWindowHeight: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAdaptiveTrigger_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAdaptiveTrigger_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5f04119u, 0xcd9u, 0x49f1u, 0xa23f44e547ab9f1auL)
        val minWindowWidthProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAdaptiveTriggerStatics_6(factory("Windows.UI.Xaml.AdaptiveTrigger", guidOf(0xb92e29eau, 0x1615u, 0x4350u, 0x9c3b92b2986bf444uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val minWindowHeightProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAdaptiveTriggerStatics_7(factory("Windows.UI.Xaml.AdaptiveTrigger", guidOf(0xb92e29eau, 0x1615u, 0x4350u, 0x9c3b92b2986bf444uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIApplication_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplication_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplication_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplication_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplication_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIApplication_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIApplication2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplication2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIApplication2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplication2_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIApplication3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplication3_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIApplicationOverrides_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationOverrides_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationOverrides_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationOverrides_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationOverrides_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationOverrides_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationOverrides_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationOverrides_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationOverrides_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationOverrides2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIApplicationStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

class Application(ptr: COpaquePointer) : Inspectable(ptr) {
    var resources: windows.ui.xaml.ResourceDictionary?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplication_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.ResourceDictionary(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIApplication_7(ptr, value?.ptr))
        }
    val debugSettings: windows.ui.xaml.DebugSettings? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplication_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DebugSettings(it) }
    }
    var requestedTheme: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplication_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIApplication_10(ptr, value))
        }
    fun onUnhandledException(handler: (Inspectable?, windows.ui.xaml.UnhandledExceptionEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0x9274e6bdu, 0x49a1u, 0x4958u, 0xbeeed0e19587b6e3uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.UnhandledExceptionEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSuspending(handler: (Inspectable?, windows.applicationmodel.SuspendingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0x23429465u, 0xe36au, 0x40e2u, 0xb139a4704602a6e1uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.applicationmodel.SuspendingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onResuming(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 15, 16, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun exit(): Unit = memScoped {
        checkHresult(abiIApplication_17(ptr))
        Unit
    }
    var focusVisualKind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplication2_6(query(this@Application.ptr, guidOf(0x19104beu, 0x522au, 0x5904u, 0xf52fde72010429e0uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIApplication2_7(query(this@Application.ptr, guidOf(0x19104beu, 0x522au, 0x5904u, 0xf52fde72010429e0uL)), value))
        }
    var requiresPointerMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplication2_8(query(this@Application.ptr, guidOf(0x19104beu, 0x522au, 0x5904u, 0xf52fde72010429e0uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIApplication2_9(query(this@Application.ptr, guidOf(0x19104beu, 0x522au, 0x5904u, 0xf52fde72010429e0uL)), value))
        }
    fun onLeavingBackground(handler: (Inspectable?, windows.applicationmodel.LeavingBackgroundEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@Application.ptr, guidOf(0x19104beu, 0x522au, 0x5904u, 0xf52fde72010429e0uL)), 10, 11, delegate2(guidOf(0xaaad5dadu, 0x4fc6u, 0x4aa4u, 0xb7cf877e36ada4f6uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.applicationmodel.LeavingBackgroundEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onEnteredBackground(handler: (Inspectable?, windows.applicationmodel.EnteredBackgroundEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@Application.ptr, guidOf(0x19104beu, 0x522au, 0x5904u, 0xf52fde72010429e0uL)), 12, 13, delegate2(guidOf(0x93a956aeu, 0x1d7fu, 0x438bu, 0xb7b8227d96b609c0uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.applicationmodel.EnteredBackgroundEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var highContrastAdjustment: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIApplication3_6(query(this@Application.ptr, guidOf(0xb775ad7cu, 0x18b8u, 0x45cau, 0xa1b0dc483e4b1028uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIApplication3_7(query(this@Application.ptr, guidOf(0xb775ad7cu, 0x18b8u, 0x45cau, 0xa1b0dc483e4b1028uL)), value))
        }
    fun onActivated(args: Inspectable?): Unit = memScoped {
        val q0 = args?.let { query(it.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)) }
        checkHresult(abiIApplicationOverrides_6(query(this@Application.ptr, guidOf(0x25f99ff7u, 0x9347u, 0x459au, 0x9facb2d0e11c1a0fuL)), q0))
        Unit
    }
    fun onLaunched(args: windows.applicationmodel.activation.LaunchActivatedEventArgs?): Unit = memScoped {
        checkHresult(abiIApplicationOverrides_7(query(this@Application.ptr, guidOf(0x25f99ff7u, 0x9347u, 0x459au, 0x9facb2d0e11c1a0fuL)), args?.ptr))
        Unit
    }
    fun onFileActivated(args: windows.applicationmodel.activation.FileActivatedEventArgs?): Unit = memScoped {
        checkHresult(abiIApplicationOverrides_8(query(this@Application.ptr, guidOf(0x25f99ff7u, 0x9347u, 0x459au, 0x9facb2d0e11c1a0fuL)), args?.ptr))
        Unit
    }
    fun onSearchActivated(args: windows.applicationmodel.activation.SearchActivatedEventArgs?): Unit = memScoped {
        checkHresult(abiIApplicationOverrides_9(query(this@Application.ptr, guidOf(0x25f99ff7u, 0x9347u, 0x459au, 0x9facb2d0e11c1a0fuL)), args?.ptr))
        Unit
    }
    fun onShareTargetActivated(args: windows.applicationmodel.activation.ShareTargetActivatedEventArgs?): Unit = memScoped {
        checkHresult(abiIApplicationOverrides_10(query(this@Application.ptr, guidOf(0x25f99ff7u, 0x9347u, 0x459au, 0x9facb2d0e11c1a0fuL)), args?.ptr))
        Unit
    }
    fun onFileOpenPickerActivated(args: windows.applicationmodel.activation.FileOpenPickerActivatedEventArgs?): Unit = memScoped {
        checkHresult(abiIApplicationOverrides_11(query(this@Application.ptr, guidOf(0x25f99ff7u, 0x9347u, 0x459au, 0x9facb2d0e11c1a0fuL)), args?.ptr))
        Unit
    }
    fun onFileSavePickerActivated(args: windows.applicationmodel.activation.FileSavePickerActivatedEventArgs?): Unit = memScoped {
        checkHresult(abiIApplicationOverrides_12(query(this@Application.ptr, guidOf(0x25f99ff7u, 0x9347u, 0x459au, 0x9facb2d0e11c1a0fuL)), args?.ptr))
        Unit
    }
    fun onCachedFileUpdaterActivated(args: windows.applicationmodel.activation.CachedFileUpdaterActivatedEventArgs?): Unit = memScoped {
        checkHresult(abiIApplicationOverrides_13(query(this@Application.ptr, guidOf(0x25f99ff7u, 0x9347u, 0x459au, 0x9facb2d0e11c1a0fuL)), args?.ptr))
        Unit
    }
    fun onWindowCreated(args: windows.ui.xaml.WindowCreatedEventArgs?): Unit = memScoped {
        checkHresult(abiIApplicationOverrides_14(query(this@Application.ptr, guidOf(0x25f99ff7u, 0x9347u, 0x459au, 0x9facb2d0e11c1a0fuL)), args?.ptr))
        Unit
    }
    fun onBackgroundActivated(args: windows.applicationmodel.activation.BackgroundActivatedEventArgs?): Unit = memScoped {
        checkHresult(abiIApplicationOverrides2_6(query(this@Application.ptr, guidOf(0xdb5cd2b9u, 0xd3b4u, 0x558cu, 0xc64e0434fd1bd889uL)), args?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x74b861a1u, 0x7487u, 0x46a9u, 0x9a6ec78b512726c5uL)
        val current: windows.ui.xaml.Application? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIApplicationStatics_6(factory("Windows.UI.Xaml.Application", guidOf(0x6499997u, 0xf7b4u, 0x45feu, 0xb7637577d1d3cb4auL)), out.ptr))
            out.value?.let { windows.ui.xaml.Application(it) }
        }
    
        fun start(callback: (windows.ui.xaml.ApplicationInitializationCallbackParams?) -> Unit): Unit = memScoped {
            val d0 = delegate1(guidOf(0xb6351c55u, 0xc284u, 0x46e4u, 0x8310fb0967fab76fuL)) { a0 ->
                val p0 = lent(a0) { windows.ui.xaml.ApplicationInitializationCallbackParams(it) }
                callback(p0)
                p0?.release()
            }
            defer { releaseRef(d0) }
            checkHresult(abiIApplicationStatics_7(factory("Windows.UI.Xaml.Application", guidOf(0x6499997u, 0xf7b4u, 0x45feu, 0xb7637577d1d3cb4auL)), d0))
            Unit
        }
    
        fun loadComponent(component: Inspectable?, resourceLocator: windows.foundation.Uri?): Unit = memScoped {
            checkHresult(abiIApplicationStatics_8(factory("Windows.UI.Xaml.Application", guidOf(0x6499997u, 0xf7b4u, 0x45feu, 0xb7637577d1d3cb4auL)), component?.ptr, resourceLocator?.ptr))
            Unit
        }
    
        fun loadComponent(component: Inspectable?, resourceLocator: windows.foundation.Uri?, componentResourceLocation: Int): Unit = memScoped {
            checkHresult(abiIApplicationStatics_9(factory("Windows.UI.Xaml.Application", guidOf(0x6499997u, 0xf7b4u, 0x45feu, 0xb7637577d1d3cb4auL)), component?.ptr, resourceLocator?.ptr, componentResourceLocation))
            Unit
        }
    
    }
}

object ApplicationHighContrastAdjustment {
    const val None: Int = 0
    const val Auto: Int = -1
}

class ApplicationInitializationCallbackParams(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x751b792eu, 0x5772u, 0x4488u, 0x8b87f547faa64474uL)
    }
}

object ApplicationRequiresPointerMode {
    const val Auto: Int = 0
    const val WhenRequested: Int = 1
}

object ApplicationTheme {
    const val Light: Int = 0
    const val Dark: Int = 1
}

object AutomationTextAttributesEnum {
    const val AnimationStyleAttribute: Int = 40000
    const val BackgroundColorAttribute: Int = 40001
    const val BulletStyleAttribute: Int = 40002
    const val CapStyleAttribute: Int = 40003
    const val CultureAttribute: Int = 40004
    const val FontNameAttribute: Int = 40005
    const val FontSizeAttribute: Int = 40006
    const val FontWeightAttribute: Int = 40007
    const val ForegroundColorAttribute: Int = 40008
    const val HorizontalTextAlignmentAttribute: Int = 40009
    const val IndentationFirstLineAttribute: Int = 40010
    const val IndentationLeadingAttribute: Int = 40011
    const val IndentationTrailingAttribute: Int = 40012
    const val IsHiddenAttribute: Int = 40013
    const val IsItalicAttribute: Int = 40014
    const val IsReadOnlyAttribute: Int = 40015
    const val IsSubscriptAttribute: Int = 40016
    const val IsSuperscriptAttribute: Int = 40017
    const val MarginBottomAttribute: Int = 40018
    const val MarginLeadingAttribute: Int = 40019
    const val MarginTopAttribute: Int = 40020
    const val MarginTrailingAttribute: Int = 40021
    const val OutlineStylesAttribute: Int = 40022
    const val OverlineColorAttribute: Int = 40023
    const val OverlineStyleAttribute: Int = 40024
    const val StrikethroughColorAttribute: Int = 40025
    const val StrikethroughStyleAttribute: Int = 40026
    const val TabsAttribute: Int = 40027
    const val TextFlowDirectionsAttribute: Int = 40028
    const val UnderlineColorAttribute: Int = 40029
    const val UnderlineStyleAttribute: Int = 40030
    const val AnnotationTypesAttribute: Int = 40031
    const val AnnotationObjectsAttribute: Int = 40032
    const val StyleNameAttribute: Int = 40033
    const val StyleIdAttribute: Int = 40034
    const val LinkAttribute: Int = 40035
    const val IsActiveAttribute: Int = 40036
    const val SelectionActiveEndAttribute: Int = 40037
    const val CaretPositionAttribute: Int = 40038
    const val CaretBidiModeAttribute: Int = 40039
}

private fun abiIBindingFailedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BindingFailedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val message: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBindingFailedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x32c1d013u, 0x4dbdu, 0x446du, 0xbbb80de35048a449uL)
    }
}

private fun abiIBringIntoViewOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBringIntoViewOptions_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IReference_Rect: CValue<GUID> get() = guidOf(0x80423f11u, 0x54fu, 0x5eacu, 0xafd363b6ce15e77buL)

private fun abiIReference_1_6_23936(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Rect(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIReference_1_6_23936(ptr, out))
        windows.foundation.Rect.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80423f11u, 0x54fu, 0x5eacu, 0xafd363b6ce15e77buL)
    }
}

private fun abiIBringIntoViewOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBringIntoViewOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBringIntoViewOptions2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBringIntoViewOptions2_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIBringIntoViewOptions2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBringIntoViewOptions2_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIBringIntoViewOptions2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBringIntoViewOptions2_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIBringIntoViewOptions2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBringIntoViewOptions2_13(self: COpaquePointer?, a0: Double): Int = method(self, 13).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

class BringIntoViewOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.BringIntoViewOptions"))
    var animationDesired: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBringIntoViewOptions_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIBringIntoViewOptions_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var targetRect: windows.ui.xaml.IReference_Rect?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBringIntoViewOptions_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Rect(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x80423f11u, 0x54fu, 0x5eacu, 0xafd363b6ce15e77buL)) }
            checkHresult(abiIBringIntoViewOptions_9(ptr, q0))
        }
    var horizontalAlignmentRatio: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIBringIntoViewOptions2_6(query(this@BringIntoViewOptions.ptr, guidOf(0xe855e08eu, 0x64b6u, 0x1211u, 0xbddb1fddbb6e8231uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBringIntoViewOptions2_7(query(this@BringIntoViewOptions.ptr, guidOf(0xe855e08eu, 0x64b6u, 0x1211u, 0xbddb1fddbb6e8231uL)), value))
        }
    var verticalAlignmentRatio: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIBringIntoViewOptions2_8(query(this@BringIntoViewOptions.ptr, guidOf(0xe855e08eu, 0x64b6u, 0x1211u, 0xbddb1fddbb6e8231uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBringIntoViewOptions2_9(query(this@BringIntoViewOptions.ptr, guidOf(0xe855e08eu, 0x64b6u, 0x1211u, 0xbddb1fddbb6e8231uL)), value))
        }
    var horizontalOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIBringIntoViewOptions2_10(query(this@BringIntoViewOptions.ptr, guidOf(0xe855e08eu, 0x64b6u, 0x1211u, 0xbddb1fddbb6e8231uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBringIntoViewOptions2_11(query(this@BringIntoViewOptions.ptr, guidOf(0xe855e08eu, 0x64b6u, 0x1211u, 0xbddb1fddbb6e8231uL)), value))
        }
    var verticalOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIBringIntoViewOptions2_12(query(this@BringIntoViewOptions.ptr, guidOf(0xe855e08eu, 0x64b6u, 0x1211u, 0xbddb1fddbb6e8231uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBringIntoViewOptions2_13(query(this@BringIntoViewOptions.ptr, guidOf(0xe855e08eu, 0x64b6u, 0x1211u, 0xbddb1fddbb6e8231uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19bdd1b5u, 0xc7cbu, 0x46d9u, 0xa4dda1bbe83ef2fbuL)
    }
}

private fun abiIBringIntoViewRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBringIntoViewRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBringIntoViewRequestedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBringIntoViewRequestedEventArgs_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBringIntoViewRequestedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBringIntoViewRequestedEventArgs_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIBringIntoViewRequestedEventArgs_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBringIntoViewRequestedEventArgs_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBringIntoViewRequestedEventArgs_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBringIntoViewRequestedEventArgs_15(self: COpaquePointer?, a0: Double): Int = method(self, 15).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIBringIntoViewRequestedEventArgs_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBringIntoViewRequestedEventArgs_17(self: COpaquePointer?, a0: Double): Int = method(self, 17).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIBringIntoViewRequestedEventArgs_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBringIntoViewRequestedEventArgs_19(self: COpaquePointer?, a0: UByte): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class BringIntoViewRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var targetElement: windows.ui.xaml.UIElement?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBringIntoViewRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.UIElement(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBringIntoViewRequestedEventArgs_7(ptr, value?.ptr))
        }
    var animationDesired: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBringIntoViewRequestedEventArgs_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIBringIntoViewRequestedEventArgs_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var targetRect: windows.foundation.Rect
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIBringIntoViewRequestedEventArgs_10(ptr, out))
        windows.foundation.Rect.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIBringIntoViewRequestedEventArgs_11(ptr, byValue(s0, 16L)))
        }
    val horizontalAlignmentRatio: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIBringIntoViewRequestedEventArgs_12(ptr, out.ptr))
        out.value
    }
    val verticalAlignmentRatio: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIBringIntoViewRequestedEventArgs_13(ptr, out.ptr))
        out.value
    }
    var horizontalOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIBringIntoViewRequestedEventArgs_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBringIntoViewRequestedEventArgs_15(ptr, value))
        }
    var verticalOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIBringIntoViewRequestedEventArgs_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBringIntoViewRequestedEventArgs_17(ptr, value))
        }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBringIntoViewRequestedEventArgs_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIBringIntoViewRequestedEventArgs_19(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe629ec4u, 0x2206u, 0x4c8bu, 0x94aebdb66a4ebfd1uL)
    }
}

private fun abiIBrushTransition_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBrushTransition_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class BrushTransition(ptr: COpaquePointer) : Inspectable(ptr) {
    var duration: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIBrushTransition_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIBrushTransition_7(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1116972cu, 0x9dadu, 0x5429u, 0xa7ddb2b7d061ab8euL)
    }
}

val IID_IReference_Color: CValue<GUID> get() = guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)

class IReference_Color(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.ui.Color get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_23936(ptr, out))
        windows.ui.Color.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)
    }
}

private fun abiIColorPaletteResources_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_54(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_56(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_58(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorPaletteResources_59(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ColorPaletteResources(ptr: COpaquePointer) : Inspectable(ptr) {
    var altHigh: windows.ui.xaml.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorPaletteResources_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorPaletteResources_7(ptr, q0))
        }
    var altLow: windows.ui.xaml.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorPaletteResources_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorPaletteResources_9(ptr, q0))
        }
    var altMedium: windows.ui.xaml.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorPaletteResources_10(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorPaletteResources_11(ptr, q0))
        }
    var altMediumHigh: windows.ui.xaml.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorPaletteResources_12(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorPaletteResources_13(ptr, q0))
        }
    var altMediumLow: windows.ui.xaml.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorPaletteResources_14(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorPaletteResources_15(ptr, q0))
        }
    var baseHigh: windows.ui.xaml.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorPaletteResources_16(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorPaletteResources_17(ptr, q0))
        }
    var baseLow: windows.ui.xaml.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorPaletteResources_18(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorPaletteResources_19(ptr, q0))
        }
    var baseMedium: windows.ui.xaml.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorPaletteResources_20(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorPaletteResources_21(ptr, q0))
        }
    var baseMediumHigh: windows.ui.xaml.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorPaletteResources_22(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorPaletteResources_23(ptr, q0))
        }
    var baseMediumLow: windows.ui.xaml.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorPaletteResources_24(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorPaletteResources_25(ptr, q0))
        }
    var chromeAltLow: windows.ui.xaml.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorPaletteResources_26(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorPaletteResources_27(ptr, q0))
        }
    var chromeBlackHigh: windows.ui.xaml.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorPaletteResources_28(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorPaletteResources_29(ptr, q0))
        }
    var chromeBlackLow: windows.ui.xaml.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorPaletteResources_30(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorPaletteResources_31(ptr, q0))
        }
    var chromeBlackMediumLow: windows.ui.xaml.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorPaletteResources_32(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorPaletteResources_33(ptr, q0))
        }
    var chromeBlackMedium: windows.ui.xaml.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorPaletteResources_34(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorPaletteResources_35(ptr, q0))
        }
    var chromeDisabledHigh: windows.ui.xaml.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorPaletteResources_36(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorPaletteResources_37(ptr, q0))
        }
    var chromeDisabledLow: windows.ui.xaml.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorPaletteResources_38(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorPaletteResources_39(ptr, q0))
        }
    var chromeHigh: windows.ui.xaml.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorPaletteResources_40(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorPaletteResources_41(ptr, q0))
        }
    var chromeLow: windows.ui.xaml.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorPaletteResources_42(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorPaletteResources_43(ptr, q0))
        }
    var chromeMedium: windows.ui.xaml.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorPaletteResources_44(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorPaletteResources_45(ptr, q0))
        }
    var chromeMediumLow: windows.ui.xaml.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorPaletteResources_46(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorPaletteResources_47(ptr, q0))
        }
    var chromeWhite: windows.ui.xaml.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorPaletteResources_48(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorPaletteResources_49(ptr, q0))
        }
    var chromeGray: windows.ui.xaml.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorPaletteResources_50(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorPaletteResources_51(ptr, q0))
        }
    var listLow: windows.ui.xaml.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorPaletteResources_52(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorPaletteResources_53(ptr, q0))
        }
    var listMedium: windows.ui.xaml.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorPaletteResources_54(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorPaletteResources_55(ptr, q0))
        }
    var errorText: windows.ui.xaml.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorPaletteResources_56(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorPaletteResources_57(ptr, q0))
        }
    var accent: windows.ui.xaml.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorPaletteResources_58(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorPaletteResources_59(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x258088c4u, 0xaef2u, 0x5d3fu, 0x833bc36db6278ed9uL)
    }
}

data class CornerRadius(val topLeft: Double, val topRight: Double, val bottomRight: Double, val bottomLeft: Double) {
    fun write(memory: COpaquePointer) {
        fieldAt<DoubleVar>(memory, 0L).value = topLeft
        fieldAt<DoubleVar>(memory, 8L).value = topRight
        fieldAt<DoubleVar>(memory, 16L).value = bottomRight
        fieldAt<DoubleVar>(memory, 24L).value = bottomLeft
    }

    companion object {
        fun read(memory: COpaquePointer): CornerRadius = CornerRadius(fieldAt<DoubleVar>(memory, 0L).value, fieldAt<DoubleVar>(memory, 8L).value, fieldAt<DoubleVar>(memory, 16L).value, fieldAt<DoubleVar>(memory, 24L).value)
    }
}

private fun abiICornerRadiusHelperStatics_6(self: COpaquePointer?, a0: Double, a1: Double, a2: Double, a3: Double, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Double, Double, Double, Double, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, address(a4))

private fun abiICornerRadiusHelperStatics_7(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

class CornerRadiusHelper(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd7be182u, 0x1cdbu, 0x4288u, 0xb8c885ee79297bfcuL)
        fun fromRadii(topLeft: Double, topRight: Double, bottomRight: Double, bottomLeft: Double): windows.ui.xaml.CornerRadius = memScoped {
            val out = allocArray<LongVar>(4)
            checkHresult(abiICornerRadiusHelperStatics_6(factory("Windows.UI.Xaml.CornerRadiusHelper", guidOf(0xf4a1f659u, 0xd4d4u, 0x451fu, 0xa387d6bf4b2451d4uL)), topLeft, topRight, bottomRight, bottomLeft, out))
            windows.ui.xaml.CornerRadius.read(out)
        }
    
        fun fromUniformRadius(uniformRadius: Double): windows.ui.xaml.CornerRadius = memScoped {
            val out = allocArray<LongVar>(4)
            checkHresult(abiICornerRadiusHelperStatics_7(factory("Windows.UI.Xaml.CornerRadiusHelper", guidOf(0xf4a1f659u, 0xd4d4u, 0x451fu, 0xa387d6bf4b2451d4uL)), uniformRadius, out))
            windows.ui.xaml.CornerRadius.read(out)
        }
    
    }
}

private fun abiIDataContextChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataContextChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataContextChangedEventArgs_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class DataContextChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val newValue: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataContextChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDataContextChangedEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDataContextChangedEventArgs_8(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7da68e21u, 0xb8fu, 0x4f9fu, 0xa143f8e7780136a2uL)
    }
}

private fun abiIDataTemplate_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIElementFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIElementFactory_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataTemplateStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataTemplateStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDataTemplateStatics2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class DataTemplate(ptr: COpaquePointer) : Inspectable(ptr) {
    fun loadContent(): windows.ui.xaml.DependencyObject? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataTemplate_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
    fun getElement(args: windows.ui.xaml.ElementFactoryGetArgs?): windows.ui.xaml.UIElement? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIElementFactory_6(query(this@DataTemplate.ptr, guidOf(0x17d2ad90u, 0x1370u, 0x55c8u, 0x80e178b49004a9e1uL)), args?.ptr, out.ptr))
        out.value?.let { windows.ui.xaml.UIElement(it) }
    }
    fun recycleElement(args: windows.ui.xaml.ElementFactoryRecycleArgs?): Unit = memScoped {
        checkHresult(abiIElementFactory_7(query(this@DataTemplate.ptr, guidOf(0x17d2ad90u, 0x1370u, 0x55c8u, 0x80e178b49004a9e1uL)), args?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9910aec7u, 0x8ab5u, 0x4118u, 0x9bc609f45a35073duL)
        val extensionInstanceProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDataTemplateStatics2_6(factory("Windows.UI.Xaml.DataTemplate", guidOf(0x8af77d73u, 0xaa01u, 0x471eu, 0xbedd8bad86219b77uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getExtensionInstance(element: windows.ui.xaml.FrameworkElement?): windows.ui.xaml.IDataTemplateExtension? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDataTemplateStatics2_7(factory("Windows.UI.Xaml.DataTemplate", guidOf(0x8af77d73u, 0xaa01u, 0x471eu, 0xbedd8bad86219b77uL)), element?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.IDataTemplateExtension(it) }
        }
    
        fun setExtensionInstance(element: windows.ui.xaml.FrameworkElement?, value0: Inspectable?): Unit = memScoped {
            val q1 = value0?.let { query(it.ptr, guidOf(0x595e9547u, 0xcdffu, 0x4b92u, 0xb773ab396878f353uL)) }
            checkHresult(abiIDataTemplateStatics2_8(factory("Windows.UI.Xaml.DataTemplate", guidOf(0x8af77d73u, 0xaa01u, 0x471eu, 0xbedd8bad86219b77uL)), element?.ptr, q1))
            Unit
        }
    
    }
}

private fun abiIDataTemplateKey_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataTemplateKey_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DataTemplateKey(ptr: COpaquePointer) : Inspectable(ptr) {
    var dataType: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataTemplateKey_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIDataTemplateKey_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x873b6c28u, 0xccebu, 0x4b61u, 0x86fab2cec39cc2fauL)
    }
}

private fun abiIDebugSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugSettings_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDebugSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugSettings_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDebugSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugSettings_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDebugSettings2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugSettings2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDebugSettings3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugSettings3_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDebugSettings4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugSettings4_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class DebugSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    var enableFrameRateCounter: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDebugSettings_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDebugSettings_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isBindingTracingEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDebugSettings_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDebugSettings_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isOverdrawHeatMapEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDebugSettings_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDebugSettings_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun onBindingFailed(handler: (Inspectable?, windows.ui.xaml.BindingFailedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x136b1782u, 0x54bau, 0x420du, 0xa1aa82828721cde6uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.BindingFailedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var enableRedrawRegions: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDebugSettings2_6(query(this@DebugSettings.ptr, guidOf(0x48d37585u, 0xe1a6u, 0x469bu, 0x83c830825037119euL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDebugSettings2_7(query(this@DebugSettings.ptr, guidOf(0x48d37585u, 0xe1a6u, 0x469bu, 0x83c830825037119euL)), (if (value) 1 else 0).toUByte()))
        }
    var isTextPerformanceVisualizationEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDebugSettings3_6(query(this@DebugSettings.ptr, guidOf(0xe6bb5022u, 0x625u, 0x479fu, 0x8e324b583d73b7acuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDebugSettings3_7(query(this@DebugSettings.ptr, guidOf(0xe6bb5022u, 0x625u, 0x479fu, 0x8e324b583d73b7acuL)), (if (value) 1 else 0).toUByte()))
        }
    var failFastOnErrors: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDebugSettings4_6(query(this@DebugSettings.ptr, guidOf(0xc9001e45u, 0xe824u, 0x5a5fu, 0x866ce20cec88a8fcuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDebugSettings4_7(query(this@DebugSettings.ptr, guidOf(0xc9001e45u, 0xe824u, 0x5a5fu, 0x866ce20cec88a8fcuL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d451f98u, 0xc6a7u, 0x4d17u, 0x8398d83a067183d8uL)
    }
}

private fun abiIDependencyObject_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDependencyObject_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDependencyObject_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDependencyObject_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDependencyObject_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDependencyObject_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDependencyObject2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDependencyObject2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

class DependencyObject(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getValue(dp: windows.ui.xaml.DependencyProperty?): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDependencyObject_6(ptr, dp?.ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun setValue(dp: windows.ui.xaml.DependencyProperty?, value0: Inspectable?): Unit = memScoped {
        checkHresult(abiIDependencyObject_7(ptr, dp?.ptr, value0?.ptr))
        Unit
    }
    fun clearValue(dp: windows.ui.xaml.DependencyProperty?): Unit = memScoped {
        checkHresult(abiIDependencyObject_8(ptr, dp?.ptr))
        Unit
    }
    fun readLocalValue(dp: windows.ui.xaml.DependencyProperty?): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDependencyObject_9(ptr, dp?.ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun getAnimationBaseValue(dp: windows.ui.xaml.DependencyProperty?): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDependencyObject_10(ptr, dp?.ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val dispatcher: windows.ui.core.CoreDispatcher? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDependencyObject_11(ptr, out.ptr))
        out.value?.let { windows.ui.core.CoreDispatcher(it) }
    }
    fun registerPropertyChangedCallback(dp: windows.ui.xaml.DependencyProperty?, callback: (windows.ui.xaml.DependencyObject?, windows.ui.xaml.DependencyProperty?) -> Unit): Long = memScoped {
        val d1 = delegate2(guidOf(0x45883d16u, 0x27bfu, 0x4bc1u, 0xac2694c1601f3a49uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.DependencyObject(it) }
            val p1 = lent(a1) { windows.ui.xaml.DependencyProperty(it) }
            callback(p0, p1)
            p0?.release()
            p1?.release()
        }
        defer { releaseRef(d1) }
        val out = alloc<LongVar>()
        checkHresult(abiIDependencyObject2_6(query(this@DependencyObject.ptr, guidOf(0x29fed85du, 0x3d22u, 0x43a1u, 0xadd017027c08b212uL)), dp?.ptr, d1, out.ptr))
        out.value
    }
    fun unregisterPropertyChangedCallback(dp: windows.ui.xaml.DependencyProperty?, token: Long): Unit = memScoped {
        checkHresult(abiIDependencyObject2_7(query(this@DependencyObject.ptr, guidOf(0x29fed85du, 0x3d22u, 0x43a1u, 0xadd017027c08b212uL)), dp?.ptr, token))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c526665u, 0xf60eu, 0x4912u, 0xaf595fe0680f089duL)
    }
}

class IObservableVector_DependencyObject(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onVectorChanged(handler: (windows.ui.xaml.IObservableVector_DependencyObject?, windows.foundation.collections.IVectorChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xb62dec93u, 0xa7a5u, 0x5ff5u, 0xb2d26bd20ca0bd4duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.IObservableVector_DependencyObject(it) }
            val p1 = lent(a1) { windows.foundation.collections.IVectorChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfac6f4d2u, 0x96fdu, 0x5cebu, 0x80bf46ac6529fc65uL)
    }
}

private fun abiIVector_1_6_24050(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_24051(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_DependencyObject: CValue<GUID> get() = guidOf(0xfe750d77u, 0x1307u, 0x5df2u, 0xa0211c7a8d6b80aduL)

private fun abiIVectorView_1_6_24052(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_24053(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_DependencyObject(ptr: COpaquePointer) : ComVector<windows.ui.xaml.DependencyObject?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.DependencyObject? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_24052(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_24053(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe750d77u, 0x1307u, 0x5df2u, 0xa0211c7a8d6b80aduL)
    }
}

private fun abiIVector_1_8_24054(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_24055(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_24056(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_24057(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_24058(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_24059(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_24060(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterator_DependencyObject: CValue<GUID> get() = guidOf(0x29f8d454u, 0x905du, 0x587eu, 0xb9d8bfd418805a65uL)

private fun abiIIterator_1_6_24061(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_24062(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_24063(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_DependencyObject(ptr: COpaquePointer) : ComIterator<windows.ui.xaml.DependencyObject?>(ptr) {
    override val current: windows.ui.xaml.DependencyObject? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_24061(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_24062(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_24063(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29f8d454u, 0x905du, 0x587eu, 0xb9d8bfd418805a65uL)
    }
}

private fun abiIIterable_1_6_24064(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DependencyObjectCollection(ptr: COpaquePointer) : ComVector<windows.ui.xaml.DependencyObject?>(ptr) {
    fun onVectorChanged(handler: (windows.ui.xaml.IObservableVector_DependencyObject?, windows.foundation.collections.IVectorChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xb62dec93u, 0xa7a5u, 0x5ff5u, 0xb2d26bd20ca0bd4duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.IObservableVector_DependencyObject(it) }
            val p1 = lent(a1) { windows.foundation.collections.IVectorChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    override operator fun get(index: UInt): windows.ui.xaml.DependencyObject? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_24050(query(this@DependencyObjectCollection.ptr, guidOf(0x771b857eu, 0xab5cu, 0x5db8u, 0xa021397c92cdc44cuL)), index, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_24051(query(this@DependencyObjectCollection.ptr, guidOf(0x771b857eu, 0xab5cu, 0x5db8u, 0xa021397c92cdc44cuL)), out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.IVectorView_DependencyObject? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_24054(query(this@DependencyObjectCollection.ptr, guidOf(0x771b857eu, 0xab5cu, 0x5db8u, 0xa021397c92cdc44cuL)), out.ptr))
        out.value?.let { windows.ui.xaml.IVectorView_DependencyObject(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.DependencyObject?): Unit = memScoped {
        checkHresult(abiIVector_1_10_24055(query(this@DependencyObjectCollection.ptr, guidOf(0x771b857eu, 0xab5cu, 0x5db8u, 0xa021397c92cdc44cuL)), index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.DependencyObject?): Unit = memScoped {
        checkHresult(abiIVector_1_11_24056(query(this@DependencyObjectCollection.ptr, guidOf(0x771b857eu, 0xab5cu, 0x5db8u, 0xa021397c92cdc44cuL)), index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_24057(query(this@DependencyObjectCollection.ptr, guidOf(0x771b857eu, 0xab5cu, 0x5db8u, 0xa021397c92cdc44cuL)), index))
        Unit
    }
    fun append(value0: windows.ui.xaml.DependencyObject?): Unit = memScoped {
        checkHresult(abiIVector_1_13_24058(query(this@DependencyObjectCollection.ptr, guidOf(0x771b857eu, 0xab5cu, 0x5db8u, 0xa021397c92cdc44cuL)), value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_24059(query(this@DependencyObjectCollection.ptr, guidOf(0x771b857eu, 0xab5cu, 0x5db8u, 0xa021397c92cdc44cuL))))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_24060(query(this@DependencyObjectCollection.ptr, guidOf(0x771b857eu, 0xab5cu, 0x5db8u, 0xa021397c92cdc44cuL))))
        Unit
    }
    fun first(): windows.ui.xaml.IIterator_DependencyObject? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_24064(query(this@DependencyObjectCollection.ptr, guidOf(0xf66c6bd3u, 0x55b4u, 0x5bbbu, 0xb82a6d9ce383091auL)), out.ptr))
        out.value?.let { windows.ui.xaml.IIterator_DependencyObject(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfac6f4d2u, 0x96fdu, 0x5cebu, 0x80bf46ac6529fc65uL)
    }
}

private fun abiIDependencyPropertyStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DependencyProperty(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85b13970u, 0x9bc4u, 0x4e96u, 0xacf130c8fd3d55c8uL)
        val unsetValue: Inspectable? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDependencyPropertyStatics_6(factory("Windows.UI.Xaml.DependencyProperty", guidOf(0x49e5f28fu, 0x8259u, 0x4d5cu, 0xaae083d56dbb68d9uL)), out.ptr))
            out.value?.let { Inspectable(it) }
        }
    
    }
}

private fun abiIDependencyPropertyChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDependencyPropertyChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDependencyPropertyChangedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DependencyPropertyChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val property: windows.ui.xaml.DependencyProperty? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDependencyPropertyChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyProperty(it) }
    }
    val oldValue: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDependencyPropertyChangedEventArgs_7(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val newValue: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDependencyPropertyChangedEventArgs_8(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81212c2bu, 0x24d0u, 0x4957u, 0xabc3224470a93a4euL)
    }
}

private fun abiIDispatcherTimer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDispatcherTimer_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDispatcherTimer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDispatcherTimer_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDispatcherTimer_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class DispatcherTimer(ptr: COpaquePointer) : Inspectable(ptr) {
    var interval: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDispatcherTimer_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIDispatcherTimer_7(ptr, byValue(s0, 8L)))
        }
    val isEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDispatcherTimer_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun onTick(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIDispatcherTimer_11(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIDispatcherTimer_12(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd160ce46u, 0xcd22u, 0x4f5fu, 0x8c9740e61da3e2dcuL)
    }
}

private fun abiIDragEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDragEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDragEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragEventArgs2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragEventArgs2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragEventArgs2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragEventArgs2_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDragEventArgs2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragEventArgs3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DragEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDragEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDragEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var data: windows.applicationmodel.datatransfer.DataPackage?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDragEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.DataPackage(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIDragEventArgs_9(ptr, value?.ptr))
        }
    fun getPosition(relativeTo: windows.ui.xaml.UIElement?): windows.foundation.Point = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDragEventArgs_10(ptr, relativeTo?.ptr, out))
        windows.foundation.Point.read(out)
    }
    val dataView: windows.applicationmodel.datatransfer.DataPackageView? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDragEventArgs2_6(query(this@DragEventArgs.ptr, guidOf(0x26336658u, 0x2917u, 0x411du, 0xbfc32f22471cbbe7uL)), out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.DataPackageView(it) }
    }
    val dragUIOverride: windows.ui.xaml.DragUIOverride? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDragEventArgs2_7(query(this@DragEventArgs.ptr, guidOf(0x26336658u, 0x2917u, 0x411du, 0xbfc32f22471cbbe7uL)), out.ptr))
        out.value?.let { windows.ui.xaml.DragUIOverride(it) }
    }
    val modifiers: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDragEventArgs2_8(query(this@DragEventArgs.ptr, guidOf(0x26336658u, 0x2917u, 0x411du, 0xbfc32f22471cbbe7uL)), out.ptr))
        out.value
    }
    var acceptedOperation: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDragEventArgs2_9(query(this@DragEventArgs.ptr, guidOf(0x26336658u, 0x2917u, 0x411du, 0xbfc32f22471cbbe7uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDragEventArgs2_10(query(this@DragEventArgs.ptr, guidOf(0x26336658u, 0x2917u, 0x411du, 0xbfc32f22471cbbe7uL)), value))
        }
    fun getDeferral(): windows.ui.xaml.DragOperationDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDragEventArgs2_11(query(this@DragEventArgs.ptr, guidOf(0x26336658u, 0x2917u, 0x411du, 0xbfc32f22471cbbe7uL)), out.ptr))
        out.value?.let { windows.ui.xaml.DragOperationDeferral(it) }
    }
    val allowedOperations: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDragEventArgs3_6(query(this@DragEventArgs.ptr, guidOf(0xd04fc3c6u, 0x8119u, 0x427au, 0x81525f9550cc0416uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb440c7c3u, 0x2b4u, 0x4980u, 0x934225dae1c0f188uL)
    }
}

private fun abiIDragOperationDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class DragOperationDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiIDragOperationDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xba73ecbau, 0x1b73u, 0x4086u, 0xb3d3c223beea1633uL)
    }
}

private fun abiIDragStartingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragStartingEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDragStartingEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragStartingEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragStartingEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragStartingEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDragStartingEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragStartingEventArgs2_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class DragStartingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var cancel: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDragStartingEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDragStartingEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    val data: windows.applicationmodel.datatransfer.DataPackage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDragStartingEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.DataPackage(it) }
    }
    val dragUI: windows.ui.xaml.DragUI? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDragStartingEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DragUI(it) }
    }
    fun getDeferral(): windows.ui.xaml.DragOperationDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDragStartingEventArgs_10(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DragOperationDeferral(it) }
    }
    fun getPosition(relativeTo: windows.ui.xaml.UIElement?): windows.foundation.Point = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDragStartingEventArgs_11(ptr, relativeTo?.ptr, out))
        windows.foundation.Point.read(out)
    }
    var allowedOperations: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDragStartingEventArgs2_6(query(this@DragStartingEventArgs.ptr, guidOf(0xd855e08eu, 0x44b6u, 0x4211u, 0xbd0b7fddbb6e8231uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDragStartingEventArgs2_7(query(this@DragStartingEventArgs.ptr, guidOf(0xd855e08eu, 0x44b6u, 0x4211u, 0xbd0b7fddbb6e8231uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6800d3fau, 0x90b8u, 0x46f9u, 0x8e305ac25f73f0f9uL)
    }
}

private fun abiIDragUI_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragUI_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIDragUI_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragUI_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIDragUI_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class DragUI(ptr: COpaquePointer) : Inspectable(ptr) {
    fun setContentFromBitmapImage(bitmapImage: windows.ui.xaml.media.imaging.BitmapImage?): Unit = memScoped {
        checkHresult(abiIDragUI_6(ptr, bitmapImage?.ptr))
        Unit
    }
    fun setContentFromBitmapImage(bitmapImage: windows.ui.xaml.media.imaging.BitmapImage?, anchorPoint: windows.foundation.Point): Unit = memScoped {
        val s1 = allocArray<LongVar>(1)
        anchorPoint.write(s1)
        checkHresult(abiIDragUI_7(ptr, bitmapImage?.ptr, byValue(s1, 8L)))
        Unit
    }
    fun setContentFromSoftwareBitmap(softwareBitmap: windows.graphics.imaging.SoftwareBitmap?): Unit = memScoped {
        checkHresult(abiIDragUI_8(ptr, softwareBitmap?.ptr))
        Unit
    }
    fun setContentFromSoftwareBitmap(softwareBitmap: windows.graphics.imaging.SoftwareBitmap?, anchorPoint: windows.foundation.Point): Unit = memScoped {
        val s1 = allocArray<LongVar>(1)
        anchorPoint.write(s1)
        checkHresult(abiIDragUI_9(ptr, softwareBitmap?.ptr, byValue(s1, 8L)))
        Unit
    }
    fun setContentFromDataPackage(): Unit = memScoped {
        checkHresult(abiIDragUI_10(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2d9bd838u, 0x7c60u, 0x4842u, 0x9170346fe10a226auL)
    }
}

private fun abiIDragUIOverride_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragUIOverride_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragUIOverride_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragUIOverride_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDragUIOverride_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragUIOverride_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDragUIOverride_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragUIOverride_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDragUIOverride_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDragUIOverride_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragUIOverride_16(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIDragUIOverride_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragUIOverride_18(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

class DragUIOverride(ptr: COpaquePointer) : Inspectable(ptr) {
    var caption: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDragUIOverride_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDragUIOverride_7(ptr, h0))
        }
    var isContentVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDragUIOverride_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDragUIOverride_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isCaptionVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDragUIOverride_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDragUIOverride_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isGlyphVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDragUIOverride_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDragUIOverride_13(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun clear(): Unit = memScoped {
        checkHresult(abiIDragUIOverride_14(ptr))
        Unit
    }
    fun setContentFromBitmapImage(bitmapImage: windows.ui.xaml.media.imaging.BitmapImage?): Unit = memScoped {
        checkHresult(abiIDragUIOverride_15(ptr, bitmapImage?.ptr))
        Unit
    }
    fun setContentFromBitmapImage(bitmapImage: windows.ui.xaml.media.imaging.BitmapImage?, anchorPoint: windows.foundation.Point): Unit = memScoped {
        val s1 = allocArray<LongVar>(1)
        anchorPoint.write(s1)
        checkHresult(abiIDragUIOverride_16(ptr, bitmapImage?.ptr, byValue(s1, 8L)))
        Unit
    }
    fun setContentFromSoftwareBitmap(softwareBitmap: windows.graphics.imaging.SoftwareBitmap?): Unit = memScoped {
        checkHresult(abiIDragUIOverride_17(ptr, softwareBitmap?.ptr))
        Unit
    }
    fun setContentFromSoftwareBitmap(softwareBitmap: windows.graphics.imaging.SoftwareBitmap?, anchorPoint: windows.foundation.Point): Unit = memScoped {
        val s1 = allocArray<LongVar>(1)
        anchorPoint.write(s1)
        checkHresult(abiIDragUIOverride_18(ptr, softwareBitmap?.ptr, byValue(s1, 8L)))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd6c9dfau, 0xc961u, 0x4861u, 0xb7a5bf4fe4a8a6efuL)
    }
}

private fun abiIDropCompletedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DropCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val dropResult: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDropCompletedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c4fc188u, 0x95bcu, 0x4261u, 0x9ec521cab677b734uL)
    }
}

data class Duration(val timeSpan: windows.foundation.TimeSpan, val type: Int) {
    fun write(memory: COpaquePointer) {
        timeSpan.write(shifted(memory, 0L))
        fieldAt<IntVar>(memory, 8L).value = type
    }

    companion object {
        fun read(memory: COpaquePointer): Duration = Duration(windows.foundation.TimeSpan.read(shifted(memory, 0L)), fieldAt<IntVar>(memory, 8L).value)
    }
}

private fun abiIDurationHelperStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDurationHelperStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDurationHelperStatics_8(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIDurationHelperStatics_9(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDurationHelperStatics_10(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDurationHelperStatics_11(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIDurationHelperStatics_12(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIDurationHelperStatics_13(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class DurationHelper(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25c1659fu, 0x4497u, 0x4135u, 0x940fee96f4d6e934uL)
        val automatic: windows.ui.xaml.Duration get() = memScoped {
            val out = allocArray<LongVar>(2)
            checkHresult(abiIDurationHelperStatics_6(factory("Windows.UI.Xaml.DurationHelper", guidOf(0xbc88093eu, 0x3547u, 0x4ec0u, 0xb519ffa8f9c4838cuL)), out))
            windows.ui.xaml.Duration.read(out)
        }
    
        val forever: windows.ui.xaml.Duration get() = memScoped {
            val out = allocArray<LongVar>(2)
            checkHresult(abiIDurationHelperStatics_7(factory("Windows.UI.Xaml.DurationHelper", guidOf(0xbc88093eu, 0x3547u, 0x4ec0u, 0xb519ffa8f9c4838cuL)), out))
            windows.ui.xaml.Duration.read(out)
        }
    
        fun compare(duration1: windows.ui.xaml.Duration, duration2: windows.ui.xaml.Duration): Int = memScoped {
            val s0 = allocArray<LongVar>(2)
            duration1.write(s0)
            val s1 = allocArray<LongVar>(2)
            duration2.write(s1)
            val out = alloc<IntVar>()
            checkHresult(abiIDurationHelperStatics_8(factory("Windows.UI.Xaml.DurationHelper", guidOf(0xbc88093eu, 0x3547u, 0x4ec0u, 0xb519ffa8f9c4838cuL)), byValue(s0, 16L), byValue(s1, 16L), out.ptr))
            out.value
        }
    
        fun fromTimeSpan(timeSpan: windows.foundation.TimeSpan): windows.ui.xaml.Duration = memScoped {
            val s0 = allocArray<LongVar>(1)
            timeSpan.write(s0)
            val out = allocArray<LongVar>(2)
            checkHresult(abiIDurationHelperStatics_9(factory("Windows.UI.Xaml.DurationHelper", guidOf(0xbc88093eu, 0x3547u, 0x4ec0u, 0xb519ffa8f9c4838cuL)), byValue(s0, 8L), out))
            windows.ui.xaml.Duration.read(out)
        }
    
        fun getHasTimeSpan(target: windows.ui.xaml.Duration): Boolean = memScoped {
            val s0 = allocArray<LongVar>(2)
            target.write(s0)
            val out = alloc<UByteVar>()
            checkHresult(abiIDurationHelperStatics_10(factory("Windows.UI.Xaml.DurationHelper", guidOf(0xbc88093eu, 0x3547u, 0x4ec0u, 0xb519ffa8f9c4838cuL)), byValue(s0, 16L), out.ptr))
            out.value.toInt() != 0
        }
    
        fun add(target: windows.ui.xaml.Duration, duration: windows.ui.xaml.Duration): windows.ui.xaml.Duration = memScoped {
            val s0 = allocArray<LongVar>(2)
            target.write(s0)
            val s1 = allocArray<LongVar>(2)
            duration.write(s1)
            val out = allocArray<LongVar>(2)
            checkHresult(abiIDurationHelperStatics_11(factory("Windows.UI.Xaml.DurationHelper", guidOf(0xbc88093eu, 0x3547u, 0x4ec0u, 0xb519ffa8f9c4838cuL)), byValue(s0, 16L), byValue(s1, 16L), out))
            windows.ui.xaml.Duration.read(out)
        }
    
        fun equals(target: windows.ui.xaml.Duration, value0: windows.ui.xaml.Duration): Boolean = memScoped {
            val s0 = allocArray<LongVar>(2)
            target.write(s0)
            val s1 = allocArray<LongVar>(2)
            value0.write(s1)
            val out = alloc<UByteVar>()
            checkHresult(abiIDurationHelperStatics_12(factory("Windows.UI.Xaml.DurationHelper", guidOf(0xbc88093eu, 0x3547u, 0x4ec0u, 0xb519ffa8f9c4838cuL)), byValue(s0, 16L), byValue(s1, 16L), out.ptr))
            out.value.toInt() != 0
        }
    
        fun subtract(target: windows.ui.xaml.Duration, duration: windows.ui.xaml.Duration): windows.ui.xaml.Duration = memScoped {
            val s0 = allocArray<LongVar>(2)
            target.write(s0)
            val s1 = allocArray<LongVar>(2)
            duration.write(s1)
            val out = allocArray<LongVar>(2)
            checkHresult(abiIDurationHelperStatics_13(factory("Windows.UI.Xaml.DurationHelper", guidOf(0xbc88093eu, 0x3547u, 0x4ec0u, 0xb519ffa8f9c4838cuL)), byValue(s0, 16L), byValue(s1, 16L), out))
            windows.ui.xaml.Duration.read(out)
        }
    
    }
}

object DurationType {
    const val Automatic: Int = 0
    const val TimeSpan: Int = 1
    const val Forever: Int = 2
}

private fun abiIEffectiveViewportChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEffectiveViewportChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEffectiveViewportChangedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEffectiveViewportChangedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EffectiveViewportChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val effectiveViewport: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIEffectiveViewportChangedEventArgs_6(ptr, out))
        windows.foundation.Rect.read(out)
    }
    val maxViewport: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIEffectiveViewportChangedEventArgs_7(ptr, out))
        windows.foundation.Rect.read(out)
    }
    val bringIntoViewDistanceX: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIEffectiveViewportChangedEventArgs_8(ptr, out.ptr))
        out.value
    }
    val bringIntoViewDistanceY: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIEffectiveViewportChangedEventArgs_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55ee2e81u, 0x1c18u, 0x59edu, 0xbd3dc4ca8fa7d190uL)
    }
}

private fun abiIElementFactoryGetArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIElementFactoryGetArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIElementFactoryGetArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIElementFactoryGetArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ElementFactoryGetArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var data: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIElementFactoryGetArgs_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIElementFactoryGetArgs_7(ptr, value?.ptr))
        }
    var parent: windows.ui.xaml.UIElement?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIElementFactoryGetArgs_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.UIElement(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIElementFactoryGetArgs_9(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb508774u, 0x41a3u, 0x5829u, 0x9255cf452d041df4uL)
    }
}

private fun abiIElementFactoryRecycleArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIElementFactoryRecycleArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIElementFactoryRecycleArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIElementFactoryRecycleArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ElementFactoryRecycleArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var element: windows.ui.xaml.UIElement?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIElementFactoryRecycleArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.UIElement(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIElementFactoryRecycleArgs_7(ptr, value?.ptr))
        }
    var parent: windows.ui.xaml.UIElement?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIElementFactoryRecycleArgs_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.UIElement(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIElementFactoryRecycleArgs_9(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86f16b14u, 0x37e8u, 0x5dd8u, 0xa90c25d3710318b0uL)
    }
}

object ElementHighContrastAdjustment {
    const val None: Int = 0
    const val Application: Int = -2147483648
    const val Auto: Int = -1
}

object ElementSoundKind {
    const val Focus: Int = 0
    const val Invoke: Int = 1
    const val Show: Int = 2
    const val Hide: Int = 3
    const val MovePrevious: Int = 4
    const val MoveNext: Int = 5
    const val GoBack: Int = 6
}

object ElementSoundMode {
    const val Default: Int = 0
    const val FocusOnly: Int = 1
    const val Off: Int = 2
}

private fun abiIElementSoundPlayerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIElementSoundPlayerStatics2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIElementSoundPlayerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIElementSoundPlayerStatics_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIElementSoundPlayerStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIElementSoundPlayerStatics_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIElementSoundPlayerStatics_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class ElementSoundPlayer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x387773a5u, 0xf036u, 0x460cu, 0x9b81f3d6ea43f6f2uL)
        var spatialAudioMode: Int
            get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIElementSoundPlayerStatics2_6(factory("Windows.UI.Xaml.ElementSoundPlayer", guidOf(0xf2505956u, 0xed41u, 0x48d7u, 0xaae8f2abcb444929uL)), out.ptr))
            out.value
        }
            set(value) = memScoped {
                checkHresult(abiIElementSoundPlayerStatics2_7(factory("Windows.UI.Xaml.ElementSoundPlayer", guidOf(0xf2505956u, 0xed41u, 0x48d7u, 0xaae8f2abcb444929uL)), value))
            }
    
        var volume: Double
            get() = memScoped {
            val out = alloc<DoubleVar>()
            checkHresult(abiIElementSoundPlayerStatics_6(factory("Windows.UI.Xaml.ElementSoundPlayer", guidOf(0x217a9004u, 0x981du, 0x41c9u, 0xb152ada911a4b13auL)), out.ptr))
            out.value
        }
            set(value) = memScoped {
                checkHresult(abiIElementSoundPlayerStatics_7(factory("Windows.UI.Xaml.ElementSoundPlayer", guidOf(0x217a9004u, 0x981du, 0x41c9u, 0xb152ada911a4b13auL)), value))
            }
    
        var state: Int
            get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIElementSoundPlayerStatics_8(factory("Windows.UI.Xaml.ElementSoundPlayer", guidOf(0x217a9004u, 0x981du, 0x41c9u, 0xb152ada911a4b13auL)), out.ptr))
            out.value
        }
            set(value) = memScoped {
                checkHresult(abiIElementSoundPlayerStatics_9(factory("Windows.UI.Xaml.ElementSoundPlayer", guidOf(0x217a9004u, 0x981du, 0x41c9u, 0xb152ada911a4b13auL)), value))
            }
    
        fun play(sound: Int): Unit = memScoped {
            checkHresult(abiIElementSoundPlayerStatics_10(factory("Windows.UI.Xaml.ElementSoundPlayer", guidOf(0x217a9004u, 0x981du, 0x41c9u, 0xb152ada911a4b13auL)), sound))
            Unit
        }
    
    }
}

object ElementSoundPlayerState {
    const val Auto: Int = 0
    const val Off: Int = 1
    const val On: Int = 2
}

object ElementSpatialAudioMode {
    const val Auto: Int = 0
    const val Off: Int = 1
    const val On: Int = 2
}

object ElementTheme {
    const val Default: Int = 0
    const val Light: Int = 1
    const val Dark: Int = 2
}

private fun abiIEventTrigger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventTrigger_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventTrigger_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EventTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.EventTrigger"))
    var routedEvent: windows.ui.xaml.RoutedEvent?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEventTrigger_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.RoutedEvent(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIEventTrigger_7(ptr, value?.ptr))
        }
    val actions: windows.ui.xaml.TriggerActionCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEventTrigger_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.TriggerActionCollection(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdef8f855u, 0xb49u, 0x4087u, 0xb1a9b8b38488f786uL)
    }
}

private fun abiIExceptionRoutedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ExceptionRoutedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val errorMessage: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIExceptionRoutedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd9ff16au, 0x4b62u, 0x4a6cu, 0xa49d0671ef6136beuL)
    }
}

object FlowDirection {
    const val LeftToRight: Int = 0
    const val RightToLeft: Int = 1
}

object FocusState {
    const val Unfocused: Int = 0
    const val Pointer: Int = 1
    const val Keyboard: Int = 2
    const val Programmatic: Int = 3
}

object FocusVisualKind {
    const val DottedLine: Int = 0
    const val HighVisibility: Int = 1
    const val Reveal: Int = 2
}

object FontCapitals {
    const val Normal: Int = 0
    const val AllSmallCaps: Int = 1
    const val SmallCaps: Int = 2
    const val AllPetiteCaps: Int = 3
    const val PetiteCaps: Int = 4
    const val Unicase: Int = 5
    const val Titling: Int = 6
}

object FontEastAsianLanguage {
    const val Normal: Int = 0
    const val HojoKanji: Int = 1
    const val Jis04: Int = 2
    const val Jis78: Int = 3
    const val Jis83: Int = 4
    const val Jis90: Int = 5
    const val NlcKanji: Int = 6
    const val Simplified: Int = 7
    const val Traditional: Int = 8
    const val TraditionalNames: Int = 9
}

object FontEastAsianWidths {
    const val Normal: Int = 0
    const val Full: Int = 1
    const val Half: Int = 2
    const val Proportional: Int = 3
    const val Quarter: Int = 4
    const val Third: Int = 5
}

object FontFraction {
    const val Normal: Int = 0
    const val Stacked: Int = 1
    const val Slashed: Int = 2
}

object FontNumeralAlignment {
    const val Normal: Int = 0
    const val Proportional: Int = 1
    const val Tabular: Int = 2
}

object FontNumeralStyle {
    const val Normal: Int = 0
    const val Lining: Int = 1
    const val OldStyle: Int = 2
}

object FontVariants {
    const val Normal: Int = 0
    const val Superscript: Int = 1
    const val Subscript: Int = 2
    const val Ordinal: Int = 3
    const val Inferior: Int = 4
    const val Ruby: Int = 5
}

private fun abiIFrameworkElement_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement_16(self: COpaquePointer?, a0: Double): Int = method(self, 16).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIFrameworkElement_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement_18(self: COpaquePointer?, a0: Double): Int = method(self, 18).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIFrameworkElement_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement_20(self: COpaquePointer?, a0: Double): Int = method(self, 20).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIFrameworkElement_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement_22(self: COpaquePointer?, a0: Double): Int = method(self, 22).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIFrameworkElement_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement_24(self: COpaquePointer?, a0: Double): Int = method(self, 24).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIFrameworkElement_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement_26(self: COpaquePointer?, a0: Double): Int = method(self, 26).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIFrameworkElement_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement_28(self: COpaquePointer?, a0: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFrameworkElement_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement_30(self: COpaquePointer?, a0: Int): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFrameworkElement_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class Thickness(val left: Double, val top: Double, val right: Double, val bottom: Double) {
    fun write(memory: COpaquePointer) {
        fieldAt<DoubleVar>(memory, 0L).value = left
        fieldAt<DoubleVar>(memory, 8L).value = top
        fieldAt<DoubleVar>(memory, 16L).value = right
        fieldAt<DoubleVar>(memory, 24L).value = bottom
    }

    companion object {
        fun read(memory: COpaquePointer): Thickness = Thickness(fieldAt<DoubleVar>(memory, 0L).value, fieldAt<DoubleVar>(memory, 8L).value, fieldAt<DoubleVar>(memory, 16L).value, fieldAt<DoubleVar>(memory, 24L).value)
    }
}

private fun abiIFrameworkElement_32(self: COpaquePointer?, a0: Long): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIFrameworkElement_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement_42(self: COpaquePointer?, a0: Int): Int = method(self, 42).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFrameworkElement_51(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFrameworkElement_52(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFrameworkElement2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFrameworkElement2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFrameworkElement4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement4_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFrameworkElement4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement4_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIFrameworkElement4_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement4_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIFrameworkElement4_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement4_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIFrameworkElement4_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement4_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement4_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement4_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement4_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement4_19(self: COpaquePointer?, a0: UByte): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFrameworkElement6_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElement7_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementProtected7_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFrameworkElementOverrides_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFrameworkElementOverrides_7(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFrameworkElementOverrides_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFrameworkElementOverrides2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIFrameworkElementStatics6_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementStatics_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementStatics_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementStatics_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementStatics4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementStatics4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementStatics4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementStatics4_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementStatics4_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementStatics4_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementStatics4_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkElementStatics5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FrameworkElement(ptr: COpaquePointer) : Inspectable(ptr) {
    val triggers: windows.ui.xaml.TriggerCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameworkElement_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.TriggerCollection(it) }
    }
    var resources: windows.ui.xaml.ResourceDictionary?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameworkElement_7(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.ResourceDictionary(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIFrameworkElement_8(ptr, value?.ptr))
        }
    var tag: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameworkElement_9(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIFrameworkElement_10(ptr, value?.ptr))
        }
    var language: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameworkElement_11(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIFrameworkElement_12(ptr, h0))
        }
    val actualWidth: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIFrameworkElement_13(ptr, out.ptr))
        out.value
    }
    val actualHeight: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIFrameworkElement_14(ptr, out.ptr))
        out.value
    }
    var width: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIFrameworkElement_15(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFrameworkElement_16(ptr, value))
        }
    var height: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIFrameworkElement_17(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFrameworkElement_18(ptr, value))
        }
    var minWidth: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIFrameworkElement_19(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFrameworkElement_20(ptr, value))
        }
    var maxWidth: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIFrameworkElement_21(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFrameworkElement_22(ptr, value))
        }
    var minHeight: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIFrameworkElement_23(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFrameworkElement_24(ptr, value))
        }
    var maxHeight: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIFrameworkElement_25(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFrameworkElement_26(ptr, value))
        }
    var horizontalAlignment: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFrameworkElement_27(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFrameworkElement_28(ptr, value))
        }
    var verticalAlignment: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFrameworkElement_29(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFrameworkElement_30(ptr, value))
        }
    var margin: windows.ui.xaml.Thickness
        get() = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIFrameworkElement_31(ptr, out))
        windows.ui.xaml.Thickness.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(4)
            value.write(s0)
            checkHresult(abiIFrameworkElement_32(ptr, byValue(s0, 32L)))
        }
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameworkElement_33(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIFrameworkElement_34(ptr, h0))
        }
    val baseUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameworkElement_35(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    var dataContext: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameworkElement_36(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIFrameworkElement_37(ptr, value?.ptr))
        }
    var style: windows.ui.xaml.Style?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameworkElement_38(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.Style(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIFrameworkElement_39(ptr, value?.ptr))
        }
    val parent: windows.ui.xaml.DependencyObject? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameworkElement_40(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
    var flowDirection: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFrameworkElement_41(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFrameworkElement_42(ptr, value))
        }
    fun onLoaded(handler: (Inspectable?, windows.ui.xaml.RoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 43, 44, delegate2(guidOf(0xa856e674u, 0xb0b6u, 0x4bc3u, 0xbba81ba06e40d4b5uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.RoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUnloaded(handler: (Inspectable?, windows.ui.xaml.RoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 45, 46, delegate2(guidOf(0xa856e674u, 0xb0b6u, 0x4bc3u, 0xbba81ba06e40d4b5uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.RoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSizeChanged(handler: (Inspectable?, windows.ui.xaml.SizeChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 47, 48, delegate2(guidOf(0x1115b13cu, 0x25d2u, 0x480bu, 0x89dceb3dcbd6b7fauL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.SizeChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onLayoutUpdated(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 49, 50, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun findName(name: String): Inspectable? = memScoped {
        val h0 = hstringOf(name)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameworkElement_51(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun setBinding(dp: windows.ui.xaml.DependencyProperty?, binding: windows.ui.xaml.data.BindingBase?): Unit = memScoped {
        checkHresult(abiIFrameworkElement_52(ptr, dp?.ptr, binding?.ptr))
        Unit
    }
    var requestedTheme: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFrameworkElement2_6(query(this@FrameworkElement.ptr, guidOf(0xf19104beu, 0x422au, 0x4904u, 0xa52fee72010429e5uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFrameworkElement2_7(query(this@FrameworkElement.ptr, guidOf(0xf19104beu, 0x422au, 0x4904u, 0xa52fee72010429e5uL)), value))
        }
    fun onDataContextChanged(handler: (windows.ui.xaml.FrameworkElement?, windows.ui.xaml.DataContextChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@FrameworkElement.ptr, guidOf(0xf19104beu, 0x422au, 0x4904u, 0xa52fee72010429e5uL)), 8, 9, delegate2(guidOf(0xb01c8a21u, 0xde6fu, 0x5eddu, 0x8796300e3fe66382uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.FrameworkElement(it) }
            val p1 = lent(a1) { windows.ui.xaml.DataContextChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun getBindingExpression(dp: windows.ui.xaml.DependencyProperty?): windows.ui.xaml.data.BindingExpression? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameworkElement2_10(query(this@FrameworkElement.ptr, guidOf(0xf19104beu, 0x422au, 0x4904u, 0xa52fee72010429e5uL)), dp?.ptr, out.ptr))
        out.value?.let { windows.ui.xaml.data.BindingExpression(it) }
    }
    fun onLoading(handler: (windows.ui.xaml.FrameworkElement?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@FrameworkElement.ptr, guidOf(0xc81c2720u, 0x5c52u, 0x4bbeu, 0xa1992b1e34f00f70uL)), 6, 7, delegate2(guidOf(0xc229f252u, 0xdedeu, 0x5d42u, 0xa01a8479d56a7d2fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.FrameworkElement(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var allowFocusOnInteraction: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFrameworkElement4_6(query(this@FrameworkElement.ptr, guidOf(0x6b765bb3u, 0xfba3u, 0x4404u, 0xbdee1a45d1ca5f21uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIFrameworkElement4_7(query(this@FrameworkElement.ptr, guidOf(0x6b765bb3u, 0xfba3u, 0x4404u, 0xbdee1a45d1ca5f21uL)), (if (value) 1 else 0).toUByte()))
        }
    var focusVisualMargin: windows.ui.xaml.Thickness
        get() = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIFrameworkElement4_8(query(this@FrameworkElement.ptr, guidOf(0x6b765bb3u, 0xfba3u, 0x4404u, 0xbdee1a45d1ca5f21uL)), out))
        windows.ui.xaml.Thickness.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(4)
            value.write(s0)
            checkHresult(abiIFrameworkElement4_9(query(this@FrameworkElement.ptr, guidOf(0x6b765bb3u, 0xfba3u, 0x4404u, 0xbdee1a45d1ca5f21uL)), byValue(s0, 32L)))
        }
    var focusVisualSecondaryThickness: windows.ui.xaml.Thickness
        get() = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIFrameworkElement4_10(query(this@FrameworkElement.ptr, guidOf(0x6b765bb3u, 0xfba3u, 0x4404u, 0xbdee1a45d1ca5f21uL)), out))
        windows.ui.xaml.Thickness.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(4)
            value.write(s0)
            checkHresult(abiIFrameworkElement4_11(query(this@FrameworkElement.ptr, guidOf(0x6b765bb3u, 0xfba3u, 0x4404u, 0xbdee1a45d1ca5f21uL)), byValue(s0, 32L)))
        }
    var focusVisualPrimaryThickness: windows.ui.xaml.Thickness
        get() = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIFrameworkElement4_12(query(this@FrameworkElement.ptr, guidOf(0x6b765bb3u, 0xfba3u, 0x4404u, 0xbdee1a45d1ca5f21uL)), out))
        windows.ui.xaml.Thickness.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(4)
            value.write(s0)
            checkHresult(abiIFrameworkElement4_13(query(this@FrameworkElement.ptr, guidOf(0x6b765bb3u, 0xfba3u, 0x4404u, 0xbdee1a45d1ca5f21uL)), byValue(s0, 32L)))
        }
    var focusVisualSecondaryBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameworkElement4_14(query(this@FrameworkElement.ptr, guidOf(0x6b765bb3u, 0xfba3u, 0x4404u, 0xbdee1a45d1ca5f21uL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIFrameworkElement4_15(query(this@FrameworkElement.ptr, guidOf(0x6b765bb3u, 0xfba3u, 0x4404u, 0xbdee1a45d1ca5f21uL)), value?.ptr))
        }
    var focusVisualPrimaryBrush: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameworkElement4_16(query(this@FrameworkElement.ptr, guidOf(0x6b765bb3u, 0xfba3u, 0x4404u, 0xbdee1a45d1ca5f21uL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIFrameworkElement4_17(query(this@FrameworkElement.ptr, guidOf(0x6b765bb3u, 0xfba3u, 0x4404u, 0xbdee1a45d1ca5f21uL)), value?.ptr))
        }
    var allowFocusWhenDisabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFrameworkElement4_18(query(this@FrameworkElement.ptr, guidOf(0x6b765bb3u, 0xfba3u, 0x4404u, 0xbdee1a45d1ca5f21uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIFrameworkElement4_19(query(this@FrameworkElement.ptr, guidOf(0x6b765bb3u, 0xfba3u, 0x4404u, 0xbdee1a45d1ca5f21uL)), (if (value) 1 else 0).toUByte()))
        }
    val actualTheme: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFrameworkElement6_6(query(this@FrameworkElement.ptr, guidOf(0x792a5d91u, 0x62a1u, 0x40bfu, 0xa0cef9c131fcb7a7uL)), out.ptr))
        out.value
    }
    fun onActualThemeChanged(handler: (windows.ui.xaml.FrameworkElement?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@FrameworkElement.ptr, guidOf(0x792a5d91u, 0x62a1u, 0x40bfu, 0xa0cef9c131fcb7a7uL)), 7, 8, delegate2(guidOf(0xc229f252u, 0xdedeu, 0x5d42u, 0xa01a8479d56a7d2fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.FrameworkElement(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val isLoaded: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFrameworkElement7_6(query(this@FrameworkElement.ptr, guidOf(0x2263886cu, 0xc069u, 0x570fu, 0xb9cc9e21dd028d8euL)), out.ptr))
        out.value.toInt() != 0
    }
    fun onEffectiveViewportChanged(handler: (windows.ui.xaml.FrameworkElement?, windows.ui.xaml.EffectiveViewportChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@FrameworkElement.ptr, guidOf(0x2263886cu, 0xc069u, 0x570fu, 0xb9cc9e21dd028d8euL)), 7, 8, delegate2(guidOf(0x515219d1u, 0xa1d0u, 0x5737u, 0x90199a755e93f6b2uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.FrameworkElement(it) }
            val p1 = lent(a1) { windows.ui.xaml.EffectiveViewportChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun invalidateViewport(): Unit = memScoped {
        checkHresult(abiIFrameworkElementProtected7_6(query(this@FrameworkElement.ptr, guidOf(0x65aa0480u, 0x22e3u, 0x5103u, 0xad2ab626f88ca5aeuL))))
        Unit
    }
    fun measureOverride(availableSize: windows.foundation.Size): windows.foundation.Size = memScoped {
        val s0 = allocArray<LongVar>(1)
        availableSize.write(s0)
        val out = allocArray<LongVar>(1)
        checkHresult(abiIFrameworkElementOverrides_6(query(this@FrameworkElement.ptr, guidOf(0xda007e54u, 0xb3c2u, 0x4b9au, 0xaa8ed3f071262b97uL)), byValue(s0, 8L), out))
        windows.foundation.Size.read(out)
    }
    fun arrangeOverride(finalSize: windows.foundation.Size): windows.foundation.Size = memScoped {
        val s0 = allocArray<LongVar>(1)
        finalSize.write(s0)
        val out = allocArray<LongVar>(1)
        checkHresult(abiIFrameworkElementOverrides_7(query(this@FrameworkElement.ptr, guidOf(0xda007e54u, 0xb3c2u, 0x4b9au, 0xaa8ed3f071262b97uL)), byValue(s0, 8L), out))
        windows.foundation.Size.read(out)
    }
    fun onApplyTemplate(): Unit = memScoped {
        checkHresult(abiIFrameworkElementOverrides_8(query(this@FrameworkElement.ptr, guidOf(0xda007e54u, 0xb3c2u, 0x4b9au, 0xaa8ed3f071262b97uL))))
        Unit
    }
    fun goToElementStateCore(stateName: String, useTransitions: Boolean): Boolean = memScoped {
        val h0 = hstringOf(stateName)
        val out = alloc<UByteVar>()
        checkHresult(abiIFrameworkElementOverrides2_6(query(this@FrameworkElement.ptr, guidOf(0xcb5cd2b9u, 0xe3b4u, 0x458cu, 0xb64e1434fd1bd88auL)), h0, (if (useTransitions) 1 else 0).toUByte(), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa391d09bu, 0x4a99u, 0x4b7cu, 0x9d8d6fa5d01f6fbfuL)
        val actualThemeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementStatics6_6(factory("Windows.UI.Xaml.FrameworkElement", guidOf(0xfcc1529au, 0x69dbu, 0x4582u, 0xa7becf6a1cfdacd0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val requestedThemeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementStatics2_6(factory("Windows.UI.Xaml.FrameworkElement", guidOf(0x9695db02u, 0xc0d8u, 0x4fa2u, 0xb1003fa2df8b9538uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val tagProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementStatics_6(factory("Windows.UI.Xaml.FrameworkElement", guidOf(0x48383032u, 0xfbebu, 0x4f8au, 0xaed2ee21fb27a57buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val languageProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementStatics_7(factory("Windows.UI.Xaml.FrameworkElement", guidOf(0x48383032u, 0xfbebu, 0x4f8au, 0xaed2ee21fb27a57buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val actualWidthProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementStatics_8(factory("Windows.UI.Xaml.FrameworkElement", guidOf(0x48383032u, 0xfbebu, 0x4f8au, 0xaed2ee21fb27a57buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val actualHeightProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementStatics_9(factory("Windows.UI.Xaml.FrameworkElement", guidOf(0x48383032u, 0xfbebu, 0x4f8au, 0xaed2ee21fb27a57buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val widthProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementStatics_10(factory("Windows.UI.Xaml.FrameworkElement", guidOf(0x48383032u, 0xfbebu, 0x4f8au, 0xaed2ee21fb27a57buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val heightProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementStatics_11(factory("Windows.UI.Xaml.FrameworkElement", guidOf(0x48383032u, 0xfbebu, 0x4f8au, 0xaed2ee21fb27a57buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val minWidthProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementStatics_12(factory("Windows.UI.Xaml.FrameworkElement", guidOf(0x48383032u, 0xfbebu, 0x4f8au, 0xaed2ee21fb27a57buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val maxWidthProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementStatics_13(factory("Windows.UI.Xaml.FrameworkElement", guidOf(0x48383032u, 0xfbebu, 0x4f8au, 0xaed2ee21fb27a57buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val minHeightProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementStatics_14(factory("Windows.UI.Xaml.FrameworkElement", guidOf(0x48383032u, 0xfbebu, 0x4f8au, 0xaed2ee21fb27a57buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val maxHeightProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementStatics_15(factory("Windows.UI.Xaml.FrameworkElement", guidOf(0x48383032u, 0xfbebu, 0x4f8au, 0xaed2ee21fb27a57buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val horizontalAlignmentProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementStatics_16(factory("Windows.UI.Xaml.FrameworkElement", guidOf(0x48383032u, 0xfbebu, 0x4f8au, 0xaed2ee21fb27a57buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val verticalAlignmentProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementStatics_17(factory("Windows.UI.Xaml.FrameworkElement", guidOf(0x48383032u, 0xfbebu, 0x4f8au, 0xaed2ee21fb27a57buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val marginProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementStatics_18(factory("Windows.UI.Xaml.FrameworkElement", guidOf(0x48383032u, 0xfbebu, 0x4f8au, 0xaed2ee21fb27a57buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val nameProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementStatics_19(factory("Windows.UI.Xaml.FrameworkElement", guidOf(0x48383032u, 0xfbebu, 0x4f8au, 0xaed2ee21fb27a57buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val dataContextProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementStatics_20(factory("Windows.UI.Xaml.FrameworkElement", guidOf(0x48383032u, 0xfbebu, 0x4f8au, 0xaed2ee21fb27a57buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val styleProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementStatics_21(factory("Windows.UI.Xaml.FrameworkElement", guidOf(0x48383032u, 0xfbebu, 0x4f8au, 0xaed2ee21fb27a57buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val flowDirectionProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementStatics_22(factory("Windows.UI.Xaml.FrameworkElement", guidOf(0x48383032u, 0xfbebu, 0x4f8au, 0xaed2ee21fb27a57buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val allowFocusOnInteractionProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementStatics4_6(factory("Windows.UI.Xaml.FrameworkElement", guidOf(0x9c41b155u, 0xc5d8u, 0x4663u, 0xbff2d8d54fb5dbb3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val focusVisualMarginProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementStatics4_7(factory("Windows.UI.Xaml.FrameworkElement", guidOf(0x9c41b155u, 0xc5d8u, 0x4663u, 0xbff2d8d54fb5dbb3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val focusVisualSecondaryThicknessProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementStatics4_8(factory("Windows.UI.Xaml.FrameworkElement", guidOf(0x9c41b155u, 0xc5d8u, 0x4663u, 0xbff2d8d54fb5dbb3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val focusVisualPrimaryThicknessProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementStatics4_9(factory("Windows.UI.Xaml.FrameworkElement", guidOf(0x9c41b155u, 0xc5d8u, 0x4663u, 0xbff2d8d54fb5dbb3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val focusVisualSecondaryBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementStatics4_10(factory("Windows.UI.Xaml.FrameworkElement", guidOf(0x9c41b155u, 0xc5d8u, 0x4663u, 0xbff2d8d54fb5dbb3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val focusVisualPrimaryBrushProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementStatics4_11(factory("Windows.UI.Xaml.FrameworkElement", guidOf(0x9c41b155u, 0xc5d8u, 0x4663u, 0xbff2d8d54fb5dbb3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val allowFocusWhenDisabledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFrameworkElementStatics4_12(factory("Windows.UI.Xaml.FrameworkElement", guidOf(0x9c41b155u, 0xc5d8u, 0x4663u, 0xbff2d8d54fb5dbb3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun deferTree(element: windows.ui.xaml.DependencyObject?): Unit = memScoped {
            checkHresult(abiIFrameworkElementStatics5_6(factory("Windows.UI.Xaml.FrameworkElement", guidOf(0x525d3941u, 0xb3cu, 0x4be6u, 0x997819a8025c09d8uL)), element?.ptr))
            Unit
        }
    
    }
}

class FrameworkTemplate(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1e254d8u, 0xa446u, 0x4a27u, 0x9a9da0f59e1258a5uL)
    }
}

private fun abiIFrameworkView_6_24235(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkView_7_24236(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkView_8_24237(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkView_9_24238(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFrameworkView_10_24239(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class FrameworkView(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.FrameworkView"))
    fun initialize(applicationView: windows.applicationmodel.core.CoreApplicationView?): Unit = memScoped {
        checkHresult(abiIFrameworkView_6_24235(query(this@FrameworkView.ptr, guidOf(0xfaab5cd0u, 0x8924u, 0x45acu, 0xad0fa08fae5d0324uL)), applicationView?.ptr))
        Unit
    }
    fun setWindow(window: windows.ui.core.CoreWindow?): Unit = memScoped {
        checkHresult(abiIFrameworkView_7_24236(query(this@FrameworkView.ptr, guidOf(0xfaab5cd0u, 0x8924u, 0x45acu, 0xad0fa08fae5d0324uL)), window?.ptr))
        Unit
    }
    fun load(entryPoint: String): Unit = memScoped {
        val h0 = hstringOf(entryPoint)
        checkHresult(abiIFrameworkView_8_24237(query(this@FrameworkView.ptr, guidOf(0xfaab5cd0u, 0x8924u, 0x45acu, 0xad0fa08fae5d0324uL)), h0))
        Unit
    }
    fun run(): Unit = memScoped {
        checkHresult(abiIFrameworkView_9_24238(query(this@FrameworkView.ptr, guidOf(0xfaab5cd0u, 0x8924u, 0x45acu, 0xad0fa08fae5d0324uL))))
        Unit
    }
    fun uninitialize(): Unit = memScoped {
        checkHresult(abiIFrameworkView_10_24239(query(this@FrameworkView.ptr, guidOf(0xfaab5cd0u, 0x8924u, 0x45acu, 0xad0fa08fae5d0324uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xddba664bu, 0xb603u, 0x47aau, 0x942d3833174f0d80uL)
    }
}

private fun abiIFrameworkViewSource_6_24240(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FrameworkViewSource(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.FrameworkViewSource"))
    fun createView(): windows.applicationmodel.core.IFrameworkView? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameworkViewSource_6_24240(query(this@FrameworkViewSource.ptr, guidOf(0xcd770614u, 0x65c4u, 0x426cu, 0x949434fc43554862uL)), out.ptr))
        out.value?.let { windows.applicationmodel.core.IFrameworkView(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3b077dau, 0x35adu, 0x4b09u, 0xb5b227420041ba9fuL)
    }
}

data class GridLength(val value: Double, val gridUnitType: Int) {
    fun write(memory: COpaquePointer) {
        fieldAt<DoubleVar>(memory, 0L).value = value
        fieldAt<IntVar>(memory, 8L).value = gridUnitType
    }

    companion object {
        fun read(memory: COpaquePointer): GridLength = GridLength(fieldAt<DoubleVar>(memory, 0L).value, fieldAt<IntVar>(memory, 8L).value)
    }
}

private fun abiIGridLengthHelperStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridLengthHelperStatics_7(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGridLengthHelperStatics_8(self: COpaquePointer?, a0: Double, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Double, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIGridLengthHelperStatics_9(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGridLengthHelperStatics_10(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGridLengthHelperStatics_11(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGridLengthHelperStatics_12(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class GridLengthHelper(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7a826ce1u, 0x7a0u, 0x4083u, 0xb6d1b1d917b976acuL)
        val auto: windows.ui.xaml.GridLength get() = memScoped {
            val out = allocArray<LongVar>(2)
            checkHresult(abiIGridLengthHelperStatics_6(factory("Windows.UI.Xaml.GridLengthHelper", guidOf(0x9d457b9bu, 0x19fu, 0x4266u, 0x8872215f198f6a9duL)), out))
            windows.ui.xaml.GridLength.read(out)
        }
    
        fun fromPixels(pixels: Double): windows.ui.xaml.GridLength = memScoped {
            val out = allocArray<LongVar>(2)
            checkHresult(abiIGridLengthHelperStatics_7(factory("Windows.UI.Xaml.GridLengthHelper", guidOf(0x9d457b9bu, 0x19fu, 0x4266u, 0x8872215f198f6a9duL)), pixels, out))
            windows.ui.xaml.GridLength.read(out)
        }
    
        fun fromValueAndType(value0: Double, type: Int): windows.ui.xaml.GridLength = memScoped {
            val out = allocArray<LongVar>(2)
            checkHresult(abiIGridLengthHelperStatics_8(factory("Windows.UI.Xaml.GridLengthHelper", guidOf(0x9d457b9bu, 0x19fu, 0x4266u, 0x8872215f198f6a9duL)), value0, type, out))
            windows.ui.xaml.GridLength.read(out)
        }
    
        fun getIsAbsolute(target: windows.ui.xaml.GridLength): Boolean = memScoped {
            val s0 = allocArray<LongVar>(2)
            target.write(s0)
            val out = alloc<UByteVar>()
            checkHresult(abiIGridLengthHelperStatics_9(factory("Windows.UI.Xaml.GridLengthHelper", guidOf(0x9d457b9bu, 0x19fu, 0x4266u, 0x8872215f198f6a9duL)), byValue(s0, 16L), out.ptr))
            out.value.toInt() != 0
        }
    
        fun getIsAuto(target: windows.ui.xaml.GridLength): Boolean = memScoped {
            val s0 = allocArray<LongVar>(2)
            target.write(s0)
            val out = alloc<UByteVar>()
            checkHresult(abiIGridLengthHelperStatics_10(factory("Windows.UI.Xaml.GridLengthHelper", guidOf(0x9d457b9bu, 0x19fu, 0x4266u, 0x8872215f198f6a9duL)), byValue(s0, 16L), out.ptr))
            out.value.toInt() != 0
        }
    
        fun getIsStar(target: windows.ui.xaml.GridLength): Boolean = memScoped {
            val s0 = allocArray<LongVar>(2)
            target.write(s0)
            val out = alloc<UByteVar>()
            checkHresult(abiIGridLengthHelperStatics_11(factory("Windows.UI.Xaml.GridLengthHelper", guidOf(0x9d457b9bu, 0x19fu, 0x4266u, 0x8872215f198f6a9duL)), byValue(s0, 16L), out.ptr))
            out.value.toInt() != 0
        }
    
        fun equals(target: windows.ui.xaml.GridLength, value0: windows.ui.xaml.GridLength): Boolean = memScoped {
            val s0 = allocArray<LongVar>(2)
            target.write(s0)
            val s1 = allocArray<LongVar>(2)
            value0.write(s1)
            val out = alloc<UByteVar>()
            checkHresult(abiIGridLengthHelperStatics_12(factory("Windows.UI.Xaml.GridLengthHelper", guidOf(0x9d457b9bu, 0x19fu, 0x4266u, 0x8872215f198f6a9duL)), byValue(s0, 16L), byValue(s1, 16L), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

object GridUnitType {
    const val Auto: Int = 0
    const val Pixel: Int = 1
    const val Star: Int = 2
}

object HorizontalAlignment {
    const val Left: Int = 0
    const val Center: Int = 1
    const val Right: Int = 2
    const val Stretch: Int = 3
}

private fun abiIDataTemplateExtension_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDataTemplateExtension_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDataTemplateExtension_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IDataTemplateExtension(ptr: COpaquePointer) : Inspectable(ptr) {
    fun resetTemplate(): Unit = memScoped {
        checkHresult(abiIDataTemplateExtension_6(ptr))
        Unit
    }
    fun processBinding(phase: UInt): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDataTemplateExtension_7(ptr, phase, out.ptr))
        out.value.toInt() != 0
    }
    fun processBindings(arg: windows.ui.xaml.controls.ContainerContentChangingEventArgs?): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDataTemplateExtension_8(ptr, arg?.ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x595e9547u, 0xcdffu, 0x4b92u, 0xb773ab396878f353uL)
    }
}

class IElementFactory(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getElement(args: windows.ui.xaml.ElementFactoryGetArgs?): windows.ui.xaml.UIElement? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIElementFactory_6(ptr, args?.ptr, out.ptr))
        out.value?.let { windows.ui.xaml.UIElement(it) }
    }
    fun recycleElement(args: windows.ui.xaml.ElementFactoryRecycleArgs?): Unit = memScoped {
        checkHresult(abiIElementFactory_7(ptr, args?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17d2ad90u, 0x1370u, 0x55c8u, 0x80e178b49004a9e1uL)
    }
}

object LineStackingStrategy {
    const val MaxHeight: Int = 0
    const val BlockLineHeight: Int = 1
    const val BaselineToBaseline: Int = 2
}

private fun abiIMediaFailedRoutedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaFailedRoutedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val errorTrace: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFailedRoutedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x46d1fa8du, 0x5149u, 0x4153u, 0xba3cb03e64ee531euL)
    }
}

object OpticalMarginAlignment {
    const val None: Int = 0
    const val TrimSideBearings: Int = 1
}

private fun abiIPointHelperStatics_6(self: COpaquePointer?, a0: Float, a1: Float, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Float, Float, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class PointHelper(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x727bdd92u, 0x64b0u, 0x49cfu, 0xa321a9793e73e2e7uL)
        fun fromCoordinates(x: Float, y: Float): windows.foundation.Point = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIPointHelperStatics_6(factory("Windows.UI.Xaml.PointHelper", guidOf(0x15aca75u, 0x76d8u, 0x4b7eu, 0x8a337d79204691eeuL)), x, y, out))
            windows.foundation.Point.read(out)
        }
    
    }
}

private fun abiIPropertyMetadata_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyMetadataStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPropertyMetadataStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class PropertyMetadata(ptr: COpaquePointer) : Inspectable(ptr) {
    val defaultValue: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPropertyMetadata_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x814ef30du, 0x8d18u, 0x448au, 0x8644f2cb51e70380uL)
        fun create(defaultValue: Inspectable?): windows.ui.xaml.PropertyMetadata? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPropertyMetadataStatics_6(factory("Windows.UI.Xaml.PropertyMetadata", guidOf(0x3b01077au, 0x6e06u, 0x45e9u, 0x8b5caf243458c062uL)), defaultValue?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.PropertyMetadata(it) }
        }
    
        fun create(defaultValue: Inspectable?, propertyChangedCallback: (windows.ui.xaml.DependencyObject?, windows.ui.xaml.DependencyPropertyChangedEventArgs?) -> Unit): windows.ui.xaml.PropertyMetadata? = memScoped {
            val d1 = delegate2(guidOf(0x5a9f8a25u, 0xd142u, 0x44a4u, 0x8231fd676724f29buL)) { a0, a1 ->
                val p0 = lent(a0) { windows.ui.xaml.DependencyObject(it) }
                val p1 = lent(a1) { windows.ui.xaml.DependencyPropertyChangedEventArgs(it) }
                propertyChangedCallback(p0, p1)
                p0?.release()
                p1?.release()
            }
            defer { releaseRef(d1) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPropertyMetadataStatics_7(factory("Windows.UI.Xaml.PropertyMetadata", guidOf(0x3b01077au, 0x6e06u, 0x45e9u, 0x8b5caf243458c062uL)), defaultValue?.ptr, d1, out.ptr))
            out.value?.let { windows.ui.xaml.PropertyMetadata(it) }
        }
    
    }
}

private fun abiIPropertyPath_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyPathFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PropertyPath(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(path: String) : this(newPropertyPath0(path))
    val path: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPropertyPath_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x300e5d8au, 0x1ff3u, 0x4d2cu, 0x95ec27f81debacb8uL)
    }
}

private fun newPropertyPath0(path: String): COpaquePointer = memScoped {
    val h0 = hstringOf(path)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPropertyPathFactory_6(factory("Windows.UI.Xaml.PropertyPath", guidOf(0x4e4cdf99u, 0x9826u, 0x4e56u, 0x847cca055f162905uL)), h0, out.ptr))
    out.value!!
}

private fun abiIRectHelperStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRectHelperStatics_7(self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Float, Float, Float, Float, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, address(a4))

private fun abiIRectHelperStatics_8(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIRectHelperStatics_9(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIRectHelperStatics_10(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRectHelperStatics_11(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRectHelperStatics_12(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRectHelperStatics_13(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRectHelperStatics_14(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRectHelperStatics_15(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIRectHelperStatics_16(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIRectHelperStatics_17(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIRectHelperStatics_18(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIRectHelperStatics_19(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class RectHelper(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa38781e2u, 0x4bfbu, 0x4ee2u, 0xafe589f31b37478duL)
        val empty: windows.foundation.Rect get() = memScoped {
            val out = allocArray<LongVar>(2)
            checkHresult(abiIRectHelperStatics_6(factory("Windows.UI.Xaml.RectHelper", guidOf(0x5ee163e4u, 0xc17eu, 0x494fu, 0xb5802f0574fc3a15uL)), out))
            windows.foundation.Rect.read(out)
        }
    
        fun fromCoordinatesAndDimensions(x: Float, y: Float, width: Float, height: Float): windows.foundation.Rect = memScoped {
            val out = allocArray<LongVar>(2)
            checkHresult(abiIRectHelperStatics_7(factory("Windows.UI.Xaml.RectHelper", guidOf(0x5ee163e4u, 0xc17eu, 0x494fu, 0xb5802f0574fc3a15uL)), x, y, width, height, out))
            windows.foundation.Rect.read(out)
        }
    
        fun fromPoints(point1: windows.foundation.Point, point2: windows.foundation.Point): windows.foundation.Rect = memScoped {
            val s0 = allocArray<LongVar>(1)
            point1.write(s0)
            val s1 = allocArray<LongVar>(1)
            point2.write(s1)
            val out = allocArray<LongVar>(2)
            checkHresult(abiIRectHelperStatics_8(factory("Windows.UI.Xaml.RectHelper", guidOf(0x5ee163e4u, 0xc17eu, 0x494fu, 0xb5802f0574fc3a15uL)), byValue(s0, 8L), byValue(s1, 8L), out))
            windows.foundation.Rect.read(out)
        }
    
        fun fromLocationAndSize(location: windows.foundation.Point, size: windows.foundation.Size): windows.foundation.Rect = memScoped {
            val s0 = allocArray<LongVar>(1)
            location.write(s0)
            val s1 = allocArray<LongVar>(1)
            size.write(s1)
            val out = allocArray<LongVar>(2)
            checkHresult(abiIRectHelperStatics_9(factory("Windows.UI.Xaml.RectHelper", guidOf(0x5ee163e4u, 0xc17eu, 0x494fu, 0xb5802f0574fc3a15uL)), byValue(s0, 8L), byValue(s1, 8L), out))
            windows.foundation.Rect.read(out)
        }
    
        fun getIsEmpty(target: windows.foundation.Rect): Boolean = memScoped {
            val s0 = allocArray<LongVar>(2)
            target.write(s0)
            val out = alloc<UByteVar>()
            checkHresult(abiIRectHelperStatics_10(factory("Windows.UI.Xaml.RectHelper", guidOf(0x5ee163e4u, 0xc17eu, 0x494fu, 0xb5802f0574fc3a15uL)), byValue(s0, 16L), out.ptr))
            out.value.toInt() != 0
        }
    
        fun getBottom(target: windows.foundation.Rect): Float = memScoped {
            val s0 = allocArray<LongVar>(2)
            target.write(s0)
            val out = alloc<FloatVar>()
            checkHresult(abiIRectHelperStatics_11(factory("Windows.UI.Xaml.RectHelper", guidOf(0x5ee163e4u, 0xc17eu, 0x494fu, 0xb5802f0574fc3a15uL)), byValue(s0, 16L), out.ptr))
            out.value
        }
    
        fun getLeft(target: windows.foundation.Rect): Float = memScoped {
            val s0 = allocArray<LongVar>(2)
            target.write(s0)
            val out = alloc<FloatVar>()
            checkHresult(abiIRectHelperStatics_12(factory("Windows.UI.Xaml.RectHelper", guidOf(0x5ee163e4u, 0xc17eu, 0x494fu, 0xb5802f0574fc3a15uL)), byValue(s0, 16L), out.ptr))
            out.value
        }
    
        fun getRight(target: windows.foundation.Rect): Float = memScoped {
            val s0 = allocArray<LongVar>(2)
            target.write(s0)
            val out = alloc<FloatVar>()
            checkHresult(abiIRectHelperStatics_13(factory("Windows.UI.Xaml.RectHelper", guidOf(0x5ee163e4u, 0xc17eu, 0x494fu, 0xb5802f0574fc3a15uL)), byValue(s0, 16L), out.ptr))
            out.value
        }
    
        fun getTop(target: windows.foundation.Rect): Float = memScoped {
            val s0 = allocArray<LongVar>(2)
            target.write(s0)
            val out = alloc<FloatVar>()
            checkHresult(abiIRectHelperStatics_14(factory("Windows.UI.Xaml.RectHelper", guidOf(0x5ee163e4u, 0xc17eu, 0x494fu, 0xb5802f0574fc3a15uL)), byValue(s0, 16L), out.ptr))
            out.value
        }
    
        fun contains(target: windows.foundation.Rect, point: windows.foundation.Point): Boolean = memScoped {
            val s0 = allocArray<LongVar>(2)
            target.write(s0)
            val s1 = allocArray<LongVar>(1)
            point.write(s1)
            val out = alloc<UByteVar>()
            checkHresult(abiIRectHelperStatics_15(factory("Windows.UI.Xaml.RectHelper", guidOf(0x5ee163e4u, 0xc17eu, 0x494fu, 0xb5802f0574fc3a15uL)), byValue(s0, 16L), byValue(s1, 8L), out.ptr))
            out.value.toInt() != 0
        }
    
        fun equals(target: windows.foundation.Rect, value0: windows.foundation.Rect): Boolean = memScoped {
            val s0 = allocArray<LongVar>(2)
            target.write(s0)
            val s1 = allocArray<LongVar>(2)
            value0.write(s1)
            val out = alloc<UByteVar>()
            checkHresult(abiIRectHelperStatics_16(factory("Windows.UI.Xaml.RectHelper", guidOf(0x5ee163e4u, 0xc17eu, 0x494fu, 0xb5802f0574fc3a15uL)), byValue(s0, 16L), byValue(s1, 16L), out.ptr))
            out.value.toInt() != 0
        }
    
        fun intersect(target: windows.foundation.Rect, rect: windows.foundation.Rect): windows.foundation.Rect = memScoped {
            val s0 = allocArray<LongVar>(2)
            target.write(s0)
            val s1 = allocArray<LongVar>(2)
            rect.write(s1)
            val out = allocArray<LongVar>(2)
            checkHresult(abiIRectHelperStatics_17(factory("Windows.UI.Xaml.RectHelper", guidOf(0x5ee163e4u, 0xc17eu, 0x494fu, 0xb5802f0574fc3a15uL)), byValue(s0, 16L), byValue(s1, 16L), out))
            windows.foundation.Rect.read(out)
        }
    
        fun union(target: windows.foundation.Rect, point: windows.foundation.Point): windows.foundation.Rect = memScoped {
            val s0 = allocArray<LongVar>(2)
            target.write(s0)
            val s1 = allocArray<LongVar>(1)
            point.write(s1)
            val out = allocArray<LongVar>(2)
            checkHresult(abiIRectHelperStatics_18(factory("Windows.UI.Xaml.RectHelper", guidOf(0x5ee163e4u, 0xc17eu, 0x494fu, 0xb5802f0574fc3a15uL)), byValue(s0, 16L), byValue(s1, 8L), out))
            windows.foundation.Rect.read(out)
        }
    
        fun union(target: windows.foundation.Rect, rect: windows.foundation.Rect): windows.foundation.Rect = memScoped {
            val s0 = allocArray<LongVar>(2)
            target.write(s0)
            val s1 = allocArray<LongVar>(2)
            rect.write(s1)
            val out = allocArray<LongVar>(2)
            checkHresult(abiIRectHelperStatics_19(factory("Windows.UI.Xaml.RectHelper", guidOf(0x5ee163e4u, 0xc17eu, 0x494fu, 0xb5802f0574fc3a15uL)), byValue(s0, 16L), byValue(s1, 16L), out))
            windows.foundation.Rect.read(out)
        }
    
    }
}

private fun abiIResourceDictionary_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResourceDictionary_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_ResourceDictionary: CValue<GUID> get() = guidOf(0xfe820a0cu, 0x694du, 0x518bu, 0x8ec5372993f6ceafuL)

val IID_IVectorView_ResourceDictionary: CValue<GUID> get() = guidOf(0x36ce8ed8u, 0xc1a9u, 0x55b7u, 0x86dcb41b8ed8edf4uL)

class IVectorView_ResourceDictionary(ptr: COpaquePointer) : ComVector<windows.ui.xaml.ResourceDictionary?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.ResourceDictionary? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_24052(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.ResourceDictionary(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_24053(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x36ce8ed8u, 0xc1a9u, 0x55b7u, 0x86dcb41b8ed8edf4uL)
    }
}

class IVector_ResourceDictionary(ptr: COpaquePointer) : ComVector<windows.ui.xaml.ResourceDictionary?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.ResourceDictionary? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_24050(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.ResourceDictionary(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_24051(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.IVectorView_ResourceDictionary? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_24054(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IVectorView_ResourceDictionary(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.ResourceDictionary?): Unit = memScoped {
        checkHresult(abiIVector_1_10_24055(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.ResourceDictionary?): Unit = memScoped {
        checkHresult(abiIVector_1_11_24056(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_24057(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.ResourceDictionary?): Unit = memScoped {
        checkHresult(abiIVector_1_13_24058(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_24059(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_24060(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe820a0cu, 0x694du, 0x518bu, 0x8ec5372993f6ceafuL)
    }
}

private fun abiIResourceDictionary_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMap_Object_Object: CValue<GUID> get() = guidOf(0xf5f69427u, 0x55edu, 0x5512u, 0x8429d4f6626dfcdduL)

private fun abiIMap_2_6_24275(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_24276(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_24277(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_Object_Object: CValue<GUID> get() = guidOf(0xefe76d10u, 0xcb60u, 0x50adu, 0x8a4f6885cd6212a1uL)

private fun abiIMapView_2_6_24278(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_24279(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_24280(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_Object_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: Inspectable?): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_24278(ptr, key?.ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_24279(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: Inspectable?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_24280(ptr, key?.ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xefe76d10u, 0xcb60u, 0x50adu, 0x8a4f6885cd6212a1uL)
    }
}

private fun abiIMap_2_9_24281(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_24282(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_24283(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_24284(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IMap_Object_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: Inspectable?): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_24275(ptr, key?.ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_24276(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: Inspectable?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_24277(ptr, key?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.ui.xaml.IMapView_Object_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_24281(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IMapView_Object_Object(it) }
    }
    fun insert(key: Inspectable?, value0: Inspectable?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_24282(ptr, key?.ptr, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: Inspectable?): Unit = memScoped {
        checkHresult(abiIMap_2_11_24283(ptr, key?.ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_24284(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5f69427u, 0x55edu, 0x5512u, 0x8429d4f6626dfcdduL)
    }
}

private fun abiIResourceDictionary_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterator_IKeyValuePair_Object_Object: CValue<GUID> get() = guidOf(0x31e55e8au, 0xf05u, 0x52fdu, 0x90d3b04aa331aaa4uL)

val IID_IKeyValuePair_Object_Object: CValue<GUID> get() = guidOf(0x59e7ae0cu, 0xc29du, 0x5ad6u, 0xbef5dedb52a198e1uL)

private fun abiIKeyValuePair_2_6_24286(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyValuePair_2_7_24287(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IKeyValuePair_Object_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6_24286(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_24287(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59e7ae0cu, 0xc29du, 0x5ad6u, 0xbef5dedb52a198e1uL)
    }
}

class IIterator_IKeyValuePair_Object_Object(ptr: COpaquePointer) : ComIterator<windows.ui.xaml.IKeyValuePair_Object_Object?>(ptr) {
    override val current: windows.ui.xaml.IKeyValuePair_Object_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_24061(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IKeyValuePair_Object_Object(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_24062(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_24063(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x31e55e8au, 0xf05u, 0x52fdu, 0x90d3b04aa331aaa4uL)
    }
}

class ResourceDictionary(ptr: COpaquePointer) : ComIterable<windows.ui.xaml.IKeyValuePair_Object_Object?>(ptr) {
    var source: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResourceDictionary_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIResourceDictionary_7(ptr, value?.ptr))
        }
    val mergedDictionaries: windows.ui.xaml.IVector_ResourceDictionary? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResourceDictionary_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IVector_ResourceDictionary(it) }
    }
    val themeDictionaries: windows.ui.xaml.IMap_Object_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResourceDictionary_9(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IMap_Object_Object(it) }
    }
    fun lookup(key: Inspectable?): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_24275(query(this@ResourceDictionary.ptr, guidOf(0xf5f69427u, 0x55edu, 0x5512u, 0x8429d4f6626dfcdduL)), key?.ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_24276(query(this@ResourceDictionary.ptr, guidOf(0xf5f69427u, 0x55edu, 0x5512u, 0x8429d4f6626dfcdduL)), out.ptr))
        out.value
    }
    operator fun contains(key: Inspectable?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_24277(query(this@ResourceDictionary.ptr, guidOf(0xf5f69427u, 0x55edu, 0x5512u, 0x8429d4f6626dfcdduL)), key?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.ui.xaml.IMapView_Object_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_24281(query(this@ResourceDictionary.ptr, guidOf(0xf5f69427u, 0x55edu, 0x5512u, 0x8429d4f6626dfcdduL)), out.ptr))
        out.value?.let { windows.ui.xaml.IMapView_Object_Object(it) }
    }
    fun insert(key: Inspectable?, value0: Inspectable?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_24282(query(this@ResourceDictionary.ptr, guidOf(0xf5f69427u, 0x55edu, 0x5512u, 0x8429d4f6626dfcdduL)), key?.ptr, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: Inspectable?): Unit = memScoped {
        checkHresult(abiIMap_2_11_24283(query(this@ResourceDictionary.ptr, guidOf(0xf5f69427u, 0x55edu, 0x5512u, 0x8429d4f6626dfcdduL)), key?.ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_24284(query(this@ResourceDictionary.ptr, guidOf(0xf5f69427u, 0x55edu, 0x5512u, 0x8429d4f6626dfcdduL))))
        Unit
    }
    override fun first(): windows.ui.xaml.IIterator_IKeyValuePair_Object_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_24064(query(this@ResourceDictionary.ptr, guidOf(0x33ac68f0u, 0x1084u, 0x529au, 0x8a174e7c8adb7a0cuL)), out.ptr))
        out.value?.let { windows.ui.xaml.IIterator_IKeyValuePair_Object_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc1ea4f24u, 0xd6deu, 0x4191u, 0x8e3af48601f7489cuL)
    }
}

class RoutedEvent(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6b25818u, 0x43c1u, 0x4c70u, 0x865c7bdd5a32e327uL)
    }
}

private fun abiIRoutedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RoutedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val originalSource: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRoutedEventArgs_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c985ac6u, 0xd802u, 0x4b38u, 0xa223bf070c43fedfuL)
    }
}

private fun abiIScalarTransition_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScalarTransition_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class ScalarTransition(ptr: COpaquePointer) : Inspectable(ptr) {
    var duration: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIScalarTransition_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIScalarTransition_7(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4cb68238u, 0xe15du, 0x524eu, 0xa73c9d4dcfbea226uL)
    }
}

private fun abiISetter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISetter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISetter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISetter_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISetter2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISetter2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISetterFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class Setter(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(targetProperty: windows.ui.xaml.DependencyProperty?, value0: Inspectable?) : this(newSetter0(targetProperty, value0))
    constructor() : this(activate("Windows.UI.Xaml.Setter"))
    var property: windows.ui.xaml.DependencyProperty?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISetter_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyProperty(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISetter_7(ptr, value?.ptr))
        }
    var value: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISetter_8(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISetter_9(ptr, value?.ptr))
        }
    var target: windows.ui.xaml.TargetPropertyPath?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISetter2_6(query(this@Setter.ptr, guidOf(0x70169561u, 0x5b1u, 0x4fa3u, 0x9d538e0c8c747afcuL)), out.ptr))
        out.value?.let { windows.ui.xaml.TargetPropertyPath(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISetter2_7(query(this@Setter.ptr, guidOf(0x70169561u, 0x5b1u, 0x4fa3u, 0x9d538e0c8c747afcuL)), value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa73ded29u, 0xb4aeu, 0x4a81u, 0xbe85e690ba0d3b6euL)
    }
}

private fun newSetter0(targetProperty: windows.ui.xaml.DependencyProperty?, value0: Inspectable?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISetterFactory_6(factory("Windows.UI.Xaml.Setter", guidOf(0xd3ca3d42u, 0x9b1u, 0x49d5u, 0x8891e7b5648e02a2uL)), targetProperty?.ptr, value0?.ptr, out.ptr))
    out.value!!
}

private fun abiISetterBase_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SetterBase(ptr: COpaquePointer) : Inspectable(ptr) {
    val isSealed: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISetterBase_6(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x418be27cu, 0x2ac4u, 0x4f22u, 0x8097dea3aeeb2fb3uL)
    }
}

private fun abiISetterBaseCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_SetterBase: CValue<GUID> get() = guidOf(0x88eef29au, 0x842bu, 0x55c2u, 0xa9362b9d75e923e5uL)

class IVectorView_SetterBase(ptr: COpaquePointer) : ComVector<windows.ui.xaml.SetterBase?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.SetterBase? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_24052(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.SetterBase(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_24053(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88eef29au, 0x842bu, 0x55c2u, 0xa9362b9d75e923e5uL)
    }
}

val IID_IIterator_SetterBase: CValue<GUID> get() = guidOf(0x3198322eu, 0x2527u, 0x58d1u, 0x8d929d22b977d255uL)

class IIterator_SetterBase(ptr: COpaquePointer) : ComIterator<windows.ui.xaml.SetterBase?>(ptr) {
    override val current: windows.ui.xaml.SetterBase? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_24061(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.SetterBase(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_24062(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_24063(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3198322eu, 0x2527u, 0x58d1u, 0x8d929d22b977d255uL)
    }
}

class SetterBaseCollection(ptr: COpaquePointer) : ComVector<windows.ui.xaml.SetterBase?>(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.SetterBaseCollection"))
    val isSealed: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISetterBaseCollection_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override operator fun get(index: UInt): windows.ui.xaml.SetterBase? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_24050(query(this@SetterBaseCollection.ptr, guidOf(0xbd55a7fdu, 0x7501u, 0x5519u, 0x9ffbd0074240db61uL)), index, out.ptr))
        out.value?.let { windows.ui.xaml.SetterBase(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_24051(query(this@SetterBaseCollection.ptr, guidOf(0xbd55a7fdu, 0x7501u, 0x5519u, 0x9ffbd0074240db61uL)), out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.IVectorView_SetterBase? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_24054(query(this@SetterBaseCollection.ptr, guidOf(0xbd55a7fdu, 0x7501u, 0x5519u, 0x9ffbd0074240db61uL)), out.ptr))
        out.value?.let { windows.ui.xaml.IVectorView_SetterBase(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.SetterBase?): Unit = memScoped {
        checkHresult(abiIVector_1_10_24055(query(this@SetterBaseCollection.ptr, guidOf(0xbd55a7fdu, 0x7501u, 0x5519u, 0x9ffbd0074240db61uL)), index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.SetterBase?): Unit = memScoped {
        checkHresult(abiIVector_1_11_24056(query(this@SetterBaseCollection.ptr, guidOf(0xbd55a7fdu, 0x7501u, 0x5519u, 0x9ffbd0074240db61uL)), index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_24057(query(this@SetterBaseCollection.ptr, guidOf(0xbd55a7fdu, 0x7501u, 0x5519u, 0x9ffbd0074240db61uL)), index))
        Unit
    }
    fun append(value0: windows.ui.xaml.SetterBase?): Unit = memScoped {
        checkHresult(abiIVector_1_13_24058(query(this@SetterBaseCollection.ptr, guidOf(0xbd55a7fdu, 0x7501u, 0x5519u, 0x9ffbd0074240db61uL)), value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_24059(query(this@SetterBaseCollection.ptr, guidOf(0xbd55a7fdu, 0x7501u, 0x5519u, 0x9ffbd0074240db61uL))))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_24060(query(this@SetterBaseCollection.ptr, guidOf(0xbd55a7fdu, 0x7501u, 0x5519u, 0x9ffbd0074240db61uL))))
        Unit
    }
    fun first(): windows.ui.xaml.IIterator_SetterBase? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_24064(query(this@SetterBaseCollection.ptr, guidOf(0xaafe70cbu, 0x90a8u, 0x5719u, 0xbd3ef0b066ed1626uL)), out.ptr))
        out.value?.let { windows.ui.xaml.IIterator_SetterBase(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c40ca8u, 0x909eu, 0x4117u, 0x811ca4529496bdf1uL)
    }
}

private fun abiISizeChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISizeChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SizeChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val previousSize: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISizeChangedEventArgs_6(ptr, out))
        windows.foundation.Size.read(out)
    }
    val newSize: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISizeChangedEventArgs_7(ptr, out))
        windows.foundation.Size.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5312e60u, 0x5cc1u, 0x42a1u, 0x920c1af46be2f986uL)
    }
}

private fun abiISizeHelperStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISizeHelperStatics_7(self: COpaquePointer?, a0: Float, a1: Float, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Float, Float, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiISizeHelperStatics_8(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISizeHelperStatics_9(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class SizeHelper(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7225a94u, 0x5d03u, 0x4a03u, 0xba94967fc68fcefeuL)
        val empty: windows.foundation.Size get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiISizeHelperStatics_6(factory("Windows.UI.Xaml.SizeHelper", guidOf(0x6286c5b2u, 0xcf78u, 0x4915u, 0xaa4076004a165f5euL)), out))
            windows.foundation.Size.read(out)
        }
    
        fun fromDimensions(width: Float, height: Float): windows.foundation.Size = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiISizeHelperStatics_7(factory("Windows.UI.Xaml.SizeHelper", guidOf(0x6286c5b2u, 0xcf78u, 0x4915u, 0xaa4076004a165f5euL)), width, height, out))
            windows.foundation.Size.read(out)
        }
    
        fun getIsEmpty(target: windows.foundation.Size): Boolean = memScoped {
            val s0 = allocArray<LongVar>(1)
            target.write(s0)
            val out = alloc<UByteVar>()
            checkHresult(abiISizeHelperStatics_8(factory("Windows.UI.Xaml.SizeHelper", guidOf(0x6286c5b2u, 0xcf78u, 0x4915u, 0xaa4076004a165f5euL)), byValue(s0, 8L), out.ptr))
            out.value.toInt() != 0
        }
    
        fun equals(target: windows.foundation.Size, value0: windows.foundation.Size): Boolean = memScoped {
            val s0 = allocArray<LongVar>(1)
            target.write(s0)
            val s1 = allocArray<LongVar>(1)
            value0.write(s1)
            val out = alloc<UByteVar>()
            checkHresult(abiISizeHelperStatics_9(factory("Windows.UI.Xaml.SizeHelper", guidOf(0x6286c5b2u, 0xcf78u, 0x4915u, 0xaa4076004a165f5euL)), byValue(s0, 8L), byValue(s1, 8L), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun abiIStateTrigger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStateTrigger_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStateTriggerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StateTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.StateTrigger"))
    var isActive: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStateTrigger_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIStateTrigger_7(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x67adef2eu, 0xd8d9u, 0x49f7u, 0xa1fd2e35eedd23cduL)
        val isActiveProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStateTriggerStatics_6(factory("Windows.UI.Xaml.StateTrigger", guidOf(0x71e95c90u, 0xb3feu, 0x4dd3u, 0xa8a844a2ce25e0b8uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIStateTriggerBaseProtected_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class StateTriggerBase(ptr: COpaquePointer) : Inspectable(ptr) {
    fun setActive(IsActive: Boolean): Unit = memScoped {
        checkHresult(abiIStateTriggerBaseProtected_6(query(this@StateTriggerBase.ptr, guidOf(0x3c41e253u, 0x8d14u, 0x4216u, 0x994cf9930429f6e5uL)), (if (IsActive) 1 else 0).toUByte()))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x48b20698u, 0xaf06u, 0x466cu, 0x805293666dde0e49uL)
    }
}

private fun abiIStyle_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStyle_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStyle_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStyle_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStyle_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class Style(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Style"))
    val isSealed: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStyle_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val setters: windows.ui.xaml.SetterBaseCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStyle_7(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.SetterBaseCollection(it) }
    }
    var basedOn: windows.ui.xaml.Style?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStyle_10(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.Style(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIStyle_11(ptr, value?.ptr))
        }
    fun seal(): Unit = memScoped {
        checkHresult(abiIStyle_12(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc4a9f225u, 0x9db7u, 0x4a7du, 0xb6d1f74edb9293c2uL)
    }
}

private fun abiITargetPropertyPath_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetPropertyPath_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetPropertyPath_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetPropertyPath_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetPropertyPathFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class TargetPropertyPath(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(targetProperty: windows.ui.xaml.DependencyProperty?) : this(newTargetPropertyPath0(targetProperty))
    constructor() : this(activate("Windows.UI.Xaml.TargetPropertyPath"))
    var path: windows.ui.xaml.PropertyPath?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetPropertyPath_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.PropertyPath(it) }
    }
        set(value) = memScoped {
            checkHresult(abiITargetPropertyPath_7(ptr, value?.ptr))
        }
    var target: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetPropertyPath_8(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiITargetPropertyPath_9(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40740f8eu, 0x85fu, 0x4cedu, 0xbe706f47acf15ad0uL)
    }
}

private fun newTargetPropertyPath0(targetProperty: windows.ui.xaml.DependencyProperty?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiITargetPropertyPathFactory_6(factory("Windows.UI.Xaml.TargetPropertyPath", guidOf(0x88eeccc8u, 0x99e2u, 0x4a44u, 0x9907b44bc86e2bbeuL)), targetProperty?.ptr, out.ptr))
    out.value!!
}

object TextAlignment {
    const val Center: Int = 0
    const val Left: Int = 1
    const val Start: Int = 1
    const val Right: Int = 2
    const val End: Int = 2
    const val Justify: Int = 3
    const val DetectFromContent: Int = 4
}

object TextLineBounds {
    const val Full: Int = 0
    const val TrimToCapHeight: Int = 1
    const val TrimToBaseline: Int = 2
    const val Tight: Int = 3
}

object TextReadingOrder {
    const val Default: Int = 0
    const val UseFlowDirection: Int = 0
    const val DetectFromContent: Int = 1
}

object TextTrimming {
    const val None: Int = 0
    const val CharacterEllipsis: Int = 1
    const val WordEllipsis: Int = 2
    const val Clip: Int = 3
}

object TextWrapping {
    const val NoWrap: Int = 1
    const val Wrap: Int = 2
    const val WrapWholeWords: Int = 3
}

private fun abiIThicknessHelperStatics_6(self: COpaquePointer?, a0: Double, a1: Double, a2: Double, a3: Double, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Double, Double, Double, Double, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, address(a4))

private fun abiIThicknessHelperStatics_7(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

class ThicknessHelper(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa86bae4bu, 0x1e8fu, 0x4eebu, 0x90130b2838a97b34uL)
        fun fromLengths(left: Double, top: Double, right: Double, bottom: Double): windows.ui.xaml.Thickness = memScoped {
            val out = allocArray<LongVar>(4)
            checkHresult(abiIThicknessHelperStatics_6(factory("Windows.UI.Xaml.ThicknessHelper", guidOf(0xc0991a7cu, 0x70cu, 0x4da6u, 0x878401ca800eb73auL)), left, top, right, bottom, out))
            windows.ui.xaml.Thickness.read(out)
        }
    
        fun fromUniformLength(uniformLength: Double): windows.ui.xaml.Thickness = memScoped {
            val out = allocArray<LongVar>(4)
            checkHresult(abiIThicknessHelperStatics_7(factory("Windows.UI.Xaml.ThicknessHelper", guidOf(0xc0991a7cu, 0x70cu, 0x4da6u, 0x878401ca800eb73auL)), uniformLength, out))
            windows.ui.xaml.Thickness.read(out)
        }
    
    }
}

class TriggerAction(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2c0df02u, 0x63d5u, 0x4b46u, 0x9b830868d3079621uL)
    }
}

val IID_IVectorView_TriggerAction: CValue<GUID> get() = guidOf(0xb6c7ce15u, 0x6a2fu, 0x5bbbu, 0x9efb49be20b928a1uL)

class IVectorView_TriggerAction(ptr: COpaquePointer) : ComVector<windows.ui.xaml.TriggerAction?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.TriggerAction? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_24052(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.TriggerAction(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_24053(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6c7ce15u, 0x6a2fu, 0x5bbbu, 0x9efb49be20b928a1uL)
    }
}

val IID_IIterator_TriggerAction: CValue<GUID> get() = guidOf(0xfa0c6c2eu, 0xf81au, 0x543cu, 0xb8b65c18d36711b0uL)

class IIterator_TriggerAction(ptr: COpaquePointer) : ComIterator<windows.ui.xaml.TriggerAction?>(ptr) {
    override val current: windows.ui.xaml.TriggerAction? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_24061(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.TriggerAction(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_24062(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_24063(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa0c6c2eu, 0xf81au, 0x543cu, 0xb8b65c18d36711b0uL)
    }
}

class TriggerActionCollection(ptr: COpaquePointer) : ComVector<windows.ui.xaml.TriggerAction?>(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.TriggerActionCollection"))
    override operator fun get(index: UInt): windows.ui.xaml.TriggerAction? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_24050(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.TriggerAction(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_24051(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.IVectorView_TriggerAction? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_24054(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IVectorView_TriggerAction(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.TriggerAction?): Unit = memScoped {
        checkHresult(abiIVector_1_10_24055(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.TriggerAction?): Unit = memScoped {
        checkHresult(abiIVector_1_11_24056(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_24057(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.TriggerAction?): Unit = memScoped {
        checkHresult(abiIVector_1_13_24058(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_24059(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_24060(ptr))
        Unit
    }
    fun first(): windows.ui.xaml.IIterator_TriggerAction? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_24064(query(this@TriggerActionCollection.ptr, guidOf(0xa9d34579u, 0x8a6au, 0x58bfu, 0x85fd0f37324e2397uL)), out.ptr))
        out.value?.let { windows.ui.xaml.IIterator_TriggerAction(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa488f35du, 0x9ffcu, 0x5250u, 0xac199416777b175auL)
    }
}

class TriggerBase(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7ea222fu, 0xdee6u, 0x4393u, 0xa8b28923d641f395uL)
    }
}

val IID_IVectorView_TriggerBase: CValue<GUID> get() = guidOf(0x6c97f246u, 0x4010u, 0x5c09u, 0x972239fcc3d0647duL)

class IVectorView_TriggerBase(ptr: COpaquePointer) : ComVector<windows.ui.xaml.TriggerBase?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.TriggerBase? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_24052(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.TriggerBase(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_24053(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c97f246u, 0x4010u, 0x5c09u, 0x972239fcc3d0647duL)
    }
}

val IID_IIterator_TriggerBase: CValue<GUID> get() = guidOf(0xd317c81au, 0x5ddau, 0x59f6u, 0x8ce944f2877bfae8uL)

class IIterator_TriggerBase(ptr: COpaquePointer) : ComIterator<windows.ui.xaml.TriggerBase?>(ptr) {
    override val current: windows.ui.xaml.TriggerBase? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_24061(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.TriggerBase(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_24062(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_24063(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd317c81au, 0x5ddau, 0x59f6u, 0x8ce944f2877bfae8uL)
    }
}

class TriggerCollection(ptr: COpaquePointer) : ComVector<windows.ui.xaml.TriggerBase?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.TriggerBase? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_24050(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.TriggerBase(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_24051(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.IVectorView_TriggerBase? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_24054(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IVectorView_TriggerBase(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.TriggerBase?): Unit = memScoped {
        checkHresult(abiIVector_1_10_24055(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.TriggerBase?): Unit = memScoped {
        checkHresult(abiIVector_1_11_24056(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_24057(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.TriggerBase?): Unit = memScoped {
        checkHresult(abiIVector_1_13_24058(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_24059(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_24060(ptr))
        Unit
    }
    fun first(): windows.ui.xaml.IIterator_TriggerBase? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_24064(query(this@TriggerCollection.ptr, guidOf(0xd697764fu, 0x4e15u, 0x5888u, 0xa2a57b4cf0eb07a5uL)), out.ptr))
        out.value?.let { windows.ui.xaml.IIterator_TriggerBase(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9149863bu, 0xb78bu, 0x5fb6u, 0xa0a19ebf6bbc3407uL)
    }
}

private fun abiIUIElement_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUIElement_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement_10(self: COpaquePointer?, a0: Double): Int = method(self, 10).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIUIElement_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement_18(self: COpaquePointer?, a0: Long): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIUIElement_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement_20(self: COpaquePointer?, a0: UByte): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUIElement_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIElement_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement_25(self: COpaquePointer?, a0: UByte): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUIElement_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement_31(self: COpaquePointer?, a0: UByte): Int = method(self, 31).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUIElement_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement_33(self: COpaquePointer?, a0: UByte): Int = method(self, 33).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUIElement_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement_35(self: COpaquePointer?, a0: UByte): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUIElement_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement_37(self: COpaquePointer?, a0: UByte): Int = method(self, 37).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUIElement_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement_39(self: COpaquePointer?, a0: UInt): Int = method(self, 39).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IVectorView_Pointer: CValue<GUID> get() = guidOf(0x6250f79fu, 0x7668u, 0x51e9u, 0x86a33821217a6631uL)

class IVectorView_Pointer(ptr: COpaquePointer) : ComVector<windows.ui.xaml.input.Pointer?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.input.Pointer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_24052(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.input.Pointer(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_24053(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6250f79fu, 0x7668u, 0x51e9u, 0x86a33821217a6631uL)
    }
}

private fun abiIUIElement_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement_91(self: COpaquePointer?, a0: Long): Int = method(self, 91).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIUIElement_92(self: COpaquePointer?, a0: Long): Int = method(self, 92).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIUIElement_93(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 93).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIElement_94(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 94).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement_95(self: COpaquePointer?): Int = method(self, 95).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIElement_96(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UByte): Int = method(self, 96).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIUIElement_97(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 97).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIElement_98(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 98).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIElement_99(self: COpaquePointer?): Int = method(self, 99).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIElement_100(self: COpaquePointer?): Int = method(self, 100).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIElement_101(self: COpaquePointer?): Int = method(self, 101).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIElement2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIElement2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement3_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IAsyncOperation_DataPackageOperation: CValue<GUID> get() = guidOf(0x8b98aea9u, 0x64f0u, 0x5672u, 0xb30edfd9c2e4f6feuL)

private fun abiIUIElement3_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIElement4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement4_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUIElement4_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement4_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUIElement4_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement4_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement4_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement4_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_XamlLight: CValue<GUID> get() = guidOf(0x883f90ffu, 0x8f3eu, 0x5dd2u, 0x947cd7b305daa504uL)

val IID_IVectorView_XamlLight: CValue<GUID> get() = guidOf(0x79432908u, 0xe055u, 0x5c13u, 0xbc00255796d59f5buL)

class IVectorView_XamlLight(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.XamlLight?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.media.XamlLight? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_24052(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.XamlLight(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_24053(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79432908u, 0xe055u, 0x5c13u, 0xbc00255796d59f5buL)
    }
}

class IVector_XamlLight(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.XamlLight?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.media.XamlLight? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_24050(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.XamlLight(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_24051(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.IVectorView_XamlLight? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_24054(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IVectorView_XamlLight(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.media.XamlLight?): Unit = memScoped {
        checkHresult(abiIVector_1_10_24055(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.media.XamlLight?): Unit = memScoped {
        checkHresult(abiIVector_1_11_24056(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_24057(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.media.XamlLight?): Unit = memScoped {
        checkHresult(abiIVector_1_13_24058(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_24059(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_24060(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x883f90ffu, 0x8f3eu, 0x5dd2u, 0x947cd7b305daa504uL)
    }
}

private fun abiIUIElement5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement5_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement5_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIElement5_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement5_10(self: COpaquePointer?, a0: Double): Int = method(self, 10).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIUIElement5_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement5_12(self: COpaquePointer?, a0: Double): Int = method(self, 12).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIUIElement5_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement5_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIElement5_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement5_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIElement5_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement5_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIElement5_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement5_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIElement5_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement5_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIElement5_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement5_24(self: COpaquePointer?, a0: UInt): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUIElement5_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement5_26(self: COpaquePointer?, a0: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIElement5_33(self: COpaquePointer?): Int = method(self, 33).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIElement5_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_KeyboardAccelerator: CValue<GUID> get() = guidOf(0xe4927febu, 0x1e4au, 0x5be3u, 0xbda362cf4e520258uL)

val IID_IVectorView_KeyboardAccelerator: CValue<GUID> get() = guidOf(0x4d5e3d08u, 0xe27cu, 0x5d05u, 0xa1dc9885a51c3721uL)

class IVectorView_KeyboardAccelerator(ptr: COpaquePointer) : ComVector<windows.ui.xaml.input.KeyboardAccelerator?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.input.KeyboardAccelerator? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_24052(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.input.KeyboardAccelerator(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_24053(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d5e3d08u, 0xe27cu, 0x5d05u, 0xa1dc9885a51c3721uL)
    }
}

class IVector_KeyboardAccelerator(ptr: COpaquePointer) : ComVector<windows.ui.xaml.input.KeyboardAccelerator?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.input.KeyboardAccelerator? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_24050(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.input.KeyboardAccelerator(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_24051(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.IVectorView_KeyboardAccelerator? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_24054(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IVectorView_KeyboardAccelerator(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.input.KeyboardAccelerator?): Unit = memScoped {
        checkHresult(abiIVector_1_10_24055(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.input.KeyboardAccelerator?): Unit = memScoped {
        checkHresult(abiIVector_1_11_24056(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_24057(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.input.KeyboardAccelerator?): Unit = memScoped {
        checkHresult(abiIVector_1_13_24058(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_24059(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_24060(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4927febu, 0x1e4au, 0x5be3u, 0xbda362cf4e520258uL)
    }
}

private fun abiIUIElement7_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement7_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement8_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement8_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement8_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement8_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement8_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement8_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIElement9_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement9_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUIElement9_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement9_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement9_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement9_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIUIElement9_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement9_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement9_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement9_15(self: COpaquePointer?, a0: Float): Int = method(self, 15).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIUIElement9_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement9_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement9_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement9_19(self: COpaquePointer?, a0: Long): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIUIElement9_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement9_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement9_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement9_23(self: COpaquePointer?, a0: Long): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIUIElement9_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement9_25(self: COpaquePointer?, a0: Long): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIUIElement9_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement9_27(self: COpaquePointer?, a0: Long): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIUIElement9_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement9_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement10_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement10_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement10_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement10_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement10_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement10_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElement10_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementOverrides_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementOverrides_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterable_IIterable_Point: CValue<GUID> get() = guidOf(0xae44597eu, 0xd411u, 0x5b7fu, 0xbbec6a96c94a107auL)

val IID_IIterator_IIterable_Point: CValue<GUID> get() = guidOf(0x377f6162u, 0x6e4du, 0x574eu, 0xbf0177f4fd021d0euL)

val IID_IIterable_Point: CValue<GUID> get() = guidOf(0xc192280du, 0x3a09u, 0x5423u, 0x9dc567b83ebde41duL)

val IID_IIterator_Point: CValue<GUID> get() = guidOf(0xc602b59eu, 0xa8eu, 0x5e99u, 0xb4782b564585278duL)

class IIterator_Point(ptr: COpaquePointer) : ComIterator<windows.foundation.Point>(ptr) {
    override val current: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIIterator_1_6_24061(ptr, out))
        windows.foundation.Point.read(out)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_24062(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_24063(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc602b59eu, 0xa8eu, 0x5e99u, 0xb4782b564585278duL)
    }
}

class IIterable_Point(ptr: COpaquePointer) : ComIterable<windows.foundation.Point>(ptr) {
    override fun first(): windows.ui.xaml.IIterator_Point? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_24064(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IIterator_Point(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc192280du, 0x3a09u, 0x5423u, 0x9dc567b83ebde41duL)
    }
}

class IIterator_IIterable_Point(ptr: COpaquePointer) : ComIterator<windows.ui.xaml.IIterable_Point?>(ptr) {
    override val current: windows.ui.xaml.IIterable_Point? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_24061(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IIterable_Point(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_24062(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_24063(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x377f6162u, 0x6e4du, 0x574eu, 0xbf0177f4fd021d0euL)
    }
}

class IIterable_IIterable_Point(ptr: COpaquePointer) : ComIterable<windows.ui.xaml.IIterable_Point?>(ptr) {
    override fun first(): windows.ui.xaml.IIterator_IIterable_Point? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_24064(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IIterator_IIterable_Point(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae44597eu, 0xd411u, 0x5b7fu, 0xbbec6a96c94a107auL)
    }
}

private fun abiIUIElementOverrides_8(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

val IID_IIterable_DependencyObject: CValue<GUID> get() = guidOf(0xf66c6bd3u, 0x55b4u, 0x5bbbu, 0xb82a6d9ce383091auL)

class IIterable_DependencyObject(ptr: COpaquePointer) : ComIterable<windows.ui.xaml.DependencyObject?>(ptr) {
    override fun first(): windows.ui.xaml.IIterator_DependencyObject? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_24064(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IIterator_DependencyObject(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf66c6bd3u, 0x55b4u, 0x5bbbu, 0xb82a6d9ce383091auL)
    }
}

private fun abiIUIElementOverrides7_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementOverrides7_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementOverrides8_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementOverrides8_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementOverrides9_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAnimationObject_6_24456(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIElementStatics9_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics4_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics4_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics5_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics5_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics5_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics5_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics5_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics5_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics5_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics5_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics5_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics5_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics3_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIElementStatics10_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics8_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics8_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics8_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics8_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics8_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics8_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics6_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics6_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics6_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics7_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics7_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIElementStatics7_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UIElement(ptr: COpaquePointer) : Inspectable(ptr) {
    val desiredSize: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIUIElement_6(ptr, out))
        windows.foundation.Size.read(out)
    }
    var allowDrop: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUIElement_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    var opacity: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIUIElement_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement_10(ptr, value))
        }
    var clip: windows.ui.xaml.media.RectangleGeometry?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUIElement_11(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.RectangleGeometry(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement_12(ptr, value?.ptr))
        }
    var renderTransform: windows.ui.xaml.media.Transform?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUIElement_13(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Transform(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement_14(ptr, value?.ptr))
        }
    var projection: windows.ui.xaml.media.Projection?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUIElement_15(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Projection(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement_16(ptr, value?.ptr))
        }
    var renderTransformOrigin: windows.foundation.Point
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIUIElement_17(ptr, out))
        windows.foundation.Point.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIUIElement_18(ptr, byValue(s0, 8L)))
        }
    var isHitTestVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUIElement_19(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement_20(ptr, (if (value) 1 else 0).toUByte()))
        }
    var visibility: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUIElement_21(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement_22(ptr, value))
        }
    val renderSize: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIUIElement_23(ptr, out))
        windows.foundation.Size.read(out)
    }
    var useLayoutRounding: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUIElement_24(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement_25(ptr, (if (value) 1 else 0).toUByte()))
        }
    var transitions: windows.ui.xaml.media.animation.TransitionCollection?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUIElement_26(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.TransitionCollection(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement_27(ptr, value?.ptr))
        }
    var cacheMode: windows.ui.xaml.media.CacheMode?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUIElement_28(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.CacheMode(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement_29(ptr, value?.ptr))
        }
    var isTapEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUIElement_30(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement_31(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isDoubleTapEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUIElement_32(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement_33(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isRightTapEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUIElement_34(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement_35(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isHoldingEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUIElement_36(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement_37(ptr, (if (value) 1 else 0).toUByte()))
        }
    var manipulationMode: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUIElement_38(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement_39(ptr, value))
        }
    val pointerCaptures: windows.ui.xaml.IVectorView_Pointer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUIElement_40(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IVectorView_Pointer(it) }
    }
    fun onKeyUp(handler: (Inspectable?, windows.ui.xaml.input.KeyRoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 41, 42, delegate2(guidOf(0x7c63d2e5u, 0x7a0eu, 0x4e12u, 0xb96a7715aa6ff1c8uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.KeyRoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onKeyDown(handler: (Inspectable?, windows.ui.xaml.input.KeyRoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 43, 44, delegate2(guidOf(0x7c63d2e5u, 0x7a0eu, 0x4e12u, 0xb96a7715aa6ff1c8uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.KeyRoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onGotFocus(handler: (Inspectable?, windows.ui.xaml.RoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 45, 46, delegate2(guidOf(0xa856e674u, 0xb0b6u, 0x4bc3u, 0xbba81ba06e40d4b5uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.RoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onLostFocus(handler: (Inspectable?, windows.ui.xaml.RoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 47, 48, delegate2(guidOf(0xa856e674u, 0xb0b6u, 0x4bc3u, 0xbba81ba06e40d4b5uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.RoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDragEnter(handler: (Inspectable?, windows.ui.xaml.DragEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 49, 50, delegate2(guidOf(0x2ab1a205u, 0x1e73u, 0x4bcfu, 0xaabc57b97e21961duL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.DragEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDragLeave(handler: (Inspectable?, windows.ui.xaml.DragEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 51, 52, delegate2(guidOf(0x2ab1a205u, 0x1e73u, 0x4bcfu, 0xaabc57b97e21961duL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.DragEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDragOver(handler: (Inspectable?, windows.ui.xaml.DragEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 53, 54, delegate2(guidOf(0x2ab1a205u, 0x1e73u, 0x4bcfu, 0xaabc57b97e21961duL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.DragEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDrop(handler: (Inspectable?, windows.ui.xaml.DragEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 55, 56, delegate2(guidOf(0x2ab1a205u, 0x1e73u, 0x4bcfu, 0xaabc57b97e21961duL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.DragEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerPressed(handler: (Inspectable?, windows.ui.xaml.input.PointerRoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 57, 58, delegate2(guidOf(0xe4385929u, 0xc004u, 0x4bcfu, 0x8970359486e39f88uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.PointerRoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerMoved(handler: (Inspectable?, windows.ui.xaml.input.PointerRoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 59, 60, delegate2(guidOf(0xe4385929u, 0xc004u, 0x4bcfu, 0x8970359486e39f88uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.PointerRoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerReleased(handler: (Inspectable?, windows.ui.xaml.input.PointerRoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 61, 62, delegate2(guidOf(0xe4385929u, 0xc004u, 0x4bcfu, 0x8970359486e39f88uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.PointerRoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerEntered(handler: (Inspectable?, windows.ui.xaml.input.PointerRoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 63, 64, delegate2(guidOf(0xe4385929u, 0xc004u, 0x4bcfu, 0x8970359486e39f88uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.PointerRoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerExited(handler: (Inspectable?, windows.ui.xaml.input.PointerRoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 65, 66, delegate2(guidOf(0xe4385929u, 0xc004u, 0x4bcfu, 0x8970359486e39f88uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.PointerRoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerCaptureLost(handler: (Inspectable?, windows.ui.xaml.input.PointerRoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 67, 68, delegate2(guidOf(0xe4385929u, 0xc004u, 0x4bcfu, 0x8970359486e39f88uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.PointerRoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerCanceled(handler: (Inspectable?, windows.ui.xaml.input.PointerRoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 69, 70, delegate2(guidOf(0xe4385929u, 0xc004u, 0x4bcfu, 0x8970359486e39f88uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.PointerRoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerWheelChanged(handler: (Inspectable?, windows.ui.xaml.input.PointerRoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 71, 72, delegate2(guidOf(0xe4385929u, 0xc004u, 0x4bcfu, 0x8970359486e39f88uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.PointerRoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTapped(handler: (Inspectable?, windows.ui.xaml.input.TappedRoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 73, 74, delegate2(guidOf(0x68d940ccu, 0x9ff0u, 0x49ceu, 0xb1413f07ec477b97uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.TappedRoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDoubleTapped(handler: (Inspectable?, windows.ui.xaml.input.DoubleTappedRoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 75, 76, delegate2(guidOf(0x3124d025u, 0x4a7u, 0x4d45u, 0x825e8204a624dbf4uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.DoubleTappedRoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onHolding(handler: (Inspectable?, windows.ui.xaml.input.HoldingRoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 77, 78, delegate2(guidOf(0xecae8ccdu, 0x8e5eu, 0x4fbeu, 0x984630a6370afcdfuL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.HoldingRoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRightTapped(handler: (Inspectable?, windows.ui.xaml.input.RightTappedRoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 79, 80, delegate2(guidOf(0x2532a062u, 0xf447u, 0x4950u, 0x9c46f1e34a2c2238uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.RightTappedRoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onManipulationStarting(handler: (Inspectable?, windows.ui.xaml.input.ManipulationStartingRoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 81, 82, delegate2(guidOf(0x10d0b04eu, 0xbfe4u, 0x42cbu, 0x823c3fecd8770ef8uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.ManipulationStartingRoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onManipulationInertiaStarting(handler: (Inspectable?, windows.ui.xaml.input.ManipulationInertiaStartingRoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 83, 84, delegate2(guidOf(0xd39d6322u, 0x7c9cu, 0x481bu, 0x827bc8b2d9bb6fc7uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.ManipulationInertiaStartingRoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onManipulationStarted(handler: (Inspectable?, windows.ui.xaml.input.ManipulationStartedRoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 85, 86, delegate2(guidOf(0xf88345f8u, 0xe0a3u, 0x4be2u, 0xb90cdc20e6d8beb0uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.ManipulationStartedRoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onManipulationDelta(handler: (Inspectable?, windows.ui.xaml.input.ManipulationDeltaRoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 87, 88, delegate2(guidOf(0xaa1160cbu, 0xdfb9u, 0x4c56u, 0xabdc711b63c8eb94uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.ManipulationDeltaRoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onManipulationCompleted(handler: (Inspectable?, windows.ui.xaml.input.ManipulationCompletedRoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 89, 90, delegate2(guidOf(0x38ef4b0fu, 0x14f8u, 0x42dfu, 0x9a1ea4bcc4af77f4uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.ManipulationCompletedRoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun measure(availableSize: windows.foundation.Size): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        availableSize.write(s0)
        checkHresult(abiIUIElement_91(ptr, byValue(s0, 8L)))
        Unit
    }
    fun arrange(finalRect: windows.foundation.Rect): Unit = memScoped {
        val s0 = allocArray<LongVar>(2)
        finalRect.write(s0)
        checkHresult(abiIUIElement_92(ptr, byValue(s0, 16L)))
        Unit
    }
    fun capturePointer(value0: windows.ui.xaml.input.Pointer?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUIElement_93(ptr, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun releasePointerCapture(value0: windows.ui.xaml.input.Pointer?): Unit = memScoped {
        checkHresult(abiIUIElement_94(ptr, value0?.ptr))
        Unit
    }
    fun releasePointerCaptures(): Unit = memScoped {
        checkHresult(abiIUIElement_95(ptr))
        Unit
    }
    fun addHandler(routedEvent: windows.ui.xaml.RoutedEvent?, handler0: Inspectable?, handledEventsToo: Boolean): Unit = memScoped {
        checkHresult(abiIUIElement_96(ptr, routedEvent?.ptr, handler0?.ptr, (if (handledEventsToo) 1 else 0).toUByte()))
        Unit
    }
    fun removeHandler(routedEvent: windows.ui.xaml.RoutedEvent?, handler0: Inspectable?): Unit = memScoped {
        checkHresult(abiIUIElement_97(ptr, routedEvent?.ptr, handler0?.ptr))
        Unit
    }
    fun transformToVisual(visual: windows.ui.xaml.UIElement?): windows.ui.xaml.media.GeneralTransform? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUIElement_98(ptr, visual?.ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.GeneralTransform(it) }
    }
    fun invalidateMeasure(): Unit = memScoped {
        checkHresult(abiIUIElement_99(ptr))
        Unit
    }
    fun invalidateArrange(): Unit = memScoped {
        checkHresult(abiIUIElement_100(ptr))
        Unit
    }
    fun updateLayout(): Unit = memScoped {
        checkHresult(abiIUIElement_101(ptr))
        Unit
    }
    var compositeMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUIElement2_6(query(this@UIElement.ptr, guidOf(0x676d0bf9u, 0xb66cu, 0x41d6u, 0xba5058cf87f201d1uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement2_7(query(this@UIElement.ptr, guidOf(0x676d0bf9u, 0xb66cu, 0x41d6u, 0xba5058cf87f201d1uL)), value))
        }
    fun cancelDirectManipulations(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUIElement2_8(query(this@UIElement.ptr, guidOf(0x676d0bf9u, 0xb66cu, 0x41d6u, 0xba5058cf87f201d1uL)), out.ptr))
        out.value.toInt() != 0
    }
    var transform3D: windows.ui.xaml.media.media3d.Transform3D?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUIElement3_6(query(this@UIElement.ptr, guidOf(0xbc2b28f1u, 0x26f2u, 0x4aabu, 0xb2563b5350881e37uL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.media3d.Transform3D(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement3_7(query(this@UIElement.ptr, guidOf(0xbc2b28f1u, 0x26f2u, 0x4aabu, 0xb2563b5350881e37uL)), value?.ptr))
        }
    var canDrag: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUIElement3_8(query(this@UIElement.ptr, guidOf(0xbc2b28f1u, 0x26f2u, 0x4aabu, 0xb2563b5350881e37uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement3_9(query(this@UIElement.ptr, guidOf(0xbc2b28f1u, 0x26f2u, 0x4aabu, 0xb2563b5350881e37uL)), (if (value) 1 else 0).toUByte()))
        }
    fun onDragStarting(handler: (windows.ui.xaml.UIElement?, windows.ui.xaml.DragStartingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@UIElement.ptr, guidOf(0xbc2b28f1u, 0x26f2u, 0x4aabu, 0xb2563b5350881e37uL)), 10, 11, delegate2(guidOf(0xecc4b13bu, 0x146cu, 0x5963u, 0xb8b3024c5b9b95e4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.UIElement(it) }
            val p1 = lent(a1) { windows.ui.xaml.DragStartingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDropCompleted(handler: (windows.ui.xaml.UIElement?, windows.ui.xaml.DropCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@UIElement.ptr, guidOf(0xbc2b28f1u, 0x26f2u, 0x4aabu, 0xb2563b5350881e37uL)), 12, 13, delegate2(guidOf(0xffd72e78u, 0xec1fu, 0x5bccu, 0x9d13ff5fbb040562uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.UIElement(it) }
            val p1 = lent(a1) { windows.ui.xaml.DropCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun startDragAsync(pointerPoint: windows.ui.input.PointerPoint?): UInt {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElement3_14(query(this@UIElement.ptr, guidOf(0xbc2b28f1u, 0x26f2u, 0x4aabu, 0xb2563b5350881e37uL)), pointerPoint?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xadd21d46u, 0x17dfu, 0x5a43u, 0xa6853262fce84643uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    var contextFlyout: windows.ui.xaml.controls.primitives.FlyoutBase?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUIElement4_6(query(this@UIElement.ptr, guidOf(0x69145cd4u, 0x199au, 0x4657u, 0x9e57e99e8f136712uL)), out.ptr))
        out.value?.let { windows.ui.xaml.controls.primitives.FlyoutBase(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement4_7(query(this@UIElement.ptr, guidOf(0x69145cd4u, 0x199au, 0x4657u, 0x9e57e99e8f136712uL)), value?.ptr))
        }
    var exitDisplayModeOnAccessKeyInvoked: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUIElement4_8(query(this@UIElement.ptr, guidOf(0x69145cd4u, 0x199au, 0x4657u, 0x9e57e99e8f136712uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement4_9(query(this@UIElement.ptr, guidOf(0x69145cd4u, 0x199au, 0x4657u, 0x9e57e99e8f136712uL)), (if (value) 1 else 0).toUByte()))
        }
    var isAccessKeyScope: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUIElement4_10(query(this@UIElement.ptr, guidOf(0x69145cd4u, 0x199au, 0x4657u, 0x9e57e99e8f136712uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement4_11(query(this@UIElement.ptr, guidOf(0x69145cd4u, 0x199au, 0x4657u, 0x9e57e99e8f136712uL)), (if (value) 1 else 0).toUByte()))
        }
    var accessKeyScopeOwner: windows.ui.xaml.DependencyObject?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUIElement4_12(query(this@UIElement.ptr, guidOf(0x69145cd4u, 0x199au, 0x4657u, 0x9e57e99e8f136712uL)), out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement4_13(query(this@UIElement.ptr, guidOf(0x69145cd4u, 0x199au, 0x4657u, 0x9e57e99e8f136712uL)), value?.ptr))
        }
    var accessKey: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUIElement4_14(query(this@UIElement.ptr, guidOf(0x69145cd4u, 0x199au, 0x4657u, 0x9e57e99e8f136712uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIUIElement4_15(query(this@UIElement.ptr, guidOf(0x69145cd4u, 0x199au, 0x4657u, 0x9e57e99e8f136712uL)), h0))
        }
    fun onContextRequested(handler: (windows.ui.xaml.UIElement?, windows.ui.xaml.input.ContextRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@UIElement.ptr, guidOf(0x69145cd4u, 0x199au, 0x4657u, 0x9e57e99e8f136712uL)), 16, 17, delegate2(guidOf(0x41d66b93u, 0xd17bu, 0x59b2u, 0xb9168e813fecb9bduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.UIElement(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.ContextRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onContextCanceled(handler: (windows.ui.xaml.UIElement?, windows.ui.xaml.RoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@UIElement.ptr, guidOf(0x69145cd4u, 0x199au, 0x4657u, 0x9e57e99e8f136712uL)), 18, 19, delegate2(guidOf(0x657f28aau, 0x8c76u, 0x501fu, 0xb032d8dc93595e76uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.UIElement(it) }
            val p1 = lent(a1) { windows.ui.xaml.RoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onAccessKeyDisplayRequested(handler: (windows.ui.xaml.UIElement?, windows.ui.xaml.input.AccessKeyDisplayRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@UIElement.ptr, guidOf(0x69145cd4u, 0x199au, 0x4657u, 0x9e57e99e8f136712uL)), 20, 21, delegate2(guidOf(0x5871821au, 0x2491u, 0x5cecu, 0xa45721996ca4efafuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.UIElement(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.AccessKeyDisplayRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onAccessKeyDisplayDismissed(handler: (windows.ui.xaml.UIElement?, windows.ui.xaml.input.AccessKeyDisplayDismissedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@UIElement.ptr, guidOf(0x69145cd4u, 0x199au, 0x4657u, 0x9e57e99e8f136712uL)), 22, 23, delegate2(guidOf(0x2831903fu, 0x655eu, 0x5464u, 0x828c56a8b4c65f1euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.UIElement(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.AccessKeyDisplayDismissedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onAccessKeyInvoked(handler: (windows.ui.xaml.UIElement?, windows.ui.xaml.input.AccessKeyInvokedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@UIElement.ptr, guidOf(0x69145cd4u, 0x199au, 0x4657u, 0x9e57e99e8f136712uL)), 24, 25, delegate2(guidOf(0xa5c9a137u, 0xf716u, 0x5d8du, 0x92c402f171936fa1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.UIElement(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.AccessKeyInvokedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val lights: windows.ui.xaml.IVector_XamlLight? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUIElement5_6(query(this@UIElement.ptr, guidOf(0x8eed9bc2u, 0xa58cu, 0x4453u, 0xaf0fa92ee06d0317uL)), out.ptr))
        out.value?.let { windows.ui.xaml.IVector_XamlLight(it) }
    }
    var keyTipPlacementMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUIElement5_7(query(this@UIElement.ptr, guidOf(0x8eed9bc2u, 0xa58cu, 0x4453u, 0xaf0fa92ee06d0317uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement5_8(query(this@UIElement.ptr, guidOf(0x8eed9bc2u, 0xa58cu, 0x4453u, 0xaf0fa92ee06d0317uL)), value))
        }
    var keyTipHorizontalOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIUIElement5_9(query(this@UIElement.ptr, guidOf(0x8eed9bc2u, 0xa58cu, 0x4453u, 0xaf0fa92ee06d0317uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement5_10(query(this@UIElement.ptr, guidOf(0x8eed9bc2u, 0xa58cu, 0x4453u, 0xaf0fa92ee06d0317uL)), value))
        }
    var keyTipVerticalOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIUIElement5_11(query(this@UIElement.ptr, guidOf(0x8eed9bc2u, 0xa58cu, 0x4453u, 0xaf0fa92ee06d0317uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement5_12(query(this@UIElement.ptr, guidOf(0x8eed9bc2u, 0xa58cu, 0x4453u, 0xaf0fa92ee06d0317uL)), value))
        }
    var xYFocusKeyboardNavigation: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUIElement5_13(query(this@UIElement.ptr, guidOf(0x8eed9bc2u, 0xa58cu, 0x4453u, 0xaf0fa92ee06d0317uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement5_14(query(this@UIElement.ptr, guidOf(0x8eed9bc2u, 0xa58cu, 0x4453u, 0xaf0fa92ee06d0317uL)), value))
        }
    var xYFocusUpNavigationStrategy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUIElement5_15(query(this@UIElement.ptr, guidOf(0x8eed9bc2u, 0xa58cu, 0x4453u, 0xaf0fa92ee06d0317uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement5_16(query(this@UIElement.ptr, guidOf(0x8eed9bc2u, 0xa58cu, 0x4453u, 0xaf0fa92ee06d0317uL)), value))
        }
    var xYFocusDownNavigationStrategy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUIElement5_17(query(this@UIElement.ptr, guidOf(0x8eed9bc2u, 0xa58cu, 0x4453u, 0xaf0fa92ee06d0317uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement5_18(query(this@UIElement.ptr, guidOf(0x8eed9bc2u, 0xa58cu, 0x4453u, 0xaf0fa92ee06d0317uL)), value))
        }
    var xYFocusLeftNavigationStrategy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUIElement5_19(query(this@UIElement.ptr, guidOf(0x8eed9bc2u, 0xa58cu, 0x4453u, 0xaf0fa92ee06d0317uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement5_20(query(this@UIElement.ptr, guidOf(0x8eed9bc2u, 0xa58cu, 0x4453u, 0xaf0fa92ee06d0317uL)), value))
        }
    var xYFocusRightNavigationStrategy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUIElement5_21(query(this@UIElement.ptr, guidOf(0x8eed9bc2u, 0xa58cu, 0x4453u, 0xaf0fa92ee06d0317uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement5_22(query(this@UIElement.ptr, guidOf(0x8eed9bc2u, 0xa58cu, 0x4453u, 0xaf0fa92ee06d0317uL)), value))
        }
    var highContrastAdjustment: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUIElement5_23(query(this@UIElement.ptr, guidOf(0x8eed9bc2u, 0xa58cu, 0x4453u, 0xaf0fa92ee06d0317uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement5_24(query(this@UIElement.ptr, guidOf(0x8eed9bc2u, 0xa58cu, 0x4453u, 0xaf0fa92ee06d0317uL)), value))
        }
    var tabFocusNavigation: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUIElement5_25(query(this@UIElement.ptr, guidOf(0x8eed9bc2u, 0xa58cu, 0x4453u, 0xaf0fa92ee06d0317uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement5_26(query(this@UIElement.ptr, guidOf(0x8eed9bc2u, 0xa58cu, 0x4453u, 0xaf0fa92ee06d0317uL)), value))
        }
    fun onGettingFocus(handler: (windows.ui.xaml.UIElement?, windows.ui.xaml.input.GettingFocusEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@UIElement.ptr, guidOf(0x8eed9bc2u, 0xa58cu, 0x4453u, 0xaf0fa92ee06d0317uL)), 27, 28, delegate2(guidOf(0x34f34b77u, 0xec52u, 0x5eb6u, 0xaffc220cb52ca093uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.UIElement(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.GettingFocusEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onLosingFocus(handler: (windows.ui.xaml.UIElement?, windows.ui.xaml.input.LosingFocusEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@UIElement.ptr, guidOf(0x8eed9bc2u, 0xa58cu, 0x4453u, 0xaf0fa92ee06d0317uL)), 29, 30, delegate2(guidOf(0xa0f49f5fu, 0xc366u, 0x569au, 0x895a3a82d8801fe4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.UIElement(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.LosingFocusEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onNoFocusCandidateFound(handler: (windows.ui.xaml.UIElement?, windows.ui.xaml.input.NoFocusCandidateFoundEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@UIElement.ptr, guidOf(0x8eed9bc2u, 0xa58cu, 0x4453u, 0xaf0fa92ee06d0317uL)), 31, 32, delegate2(guidOf(0xd5de4415u, 0xb53cu, 0x5312u, 0x9e1bac2a19f04e71uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.UIElement(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.NoFocusCandidateFoundEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun startBringIntoView(): Unit = memScoped {
        checkHresult(abiIUIElement5_33(query(this@UIElement.ptr, guidOf(0x8eed9bc2u, 0xa58cu, 0x4453u, 0xaf0fa92ee06d0317uL))))
        Unit
    }
    fun startBringIntoView(options: windows.ui.xaml.BringIntoViewOptions?): Unit = memScoped {
        checkHresult(abiIUIElement5_34(query(this@UIElement.ptr, guidOf(0x8eed9bc2u, 0xa58cu, 0x4453u, 0xaf0fa92ee06d0317uL)), options?.ptr))
        Unit
    }
    val keyboardAccelerators: windows.ui.xaml.IVector_KeyboardAccelerator? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUIElement7_6(query(this@UIElement.ptr, guidOf(0xcafc4968u, 0x6369u, 0x4249u, 0x80f93d656319e811uL)), out.ptr))
        out.value?.let { windows.ui.xaml.IVector_KeyboardAccelerator(it) }
    }
    fun onCharacterReceived(handler: (windows.ui.xaml.UIElement?, windows.ui.xaml.input.CharacterReceivedRoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@UIElement.ptr, guidOf(0xcafc4968u, 0x6369u, 0x4249u, 0x80f93d656319e811uL)), 7, 8, delegate2(guidOf(0x24330117u, 0x55d4u, 0x5789u, 0x8aa26cab1d0662a0uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.UIElement(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.CharacterReceivedRoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onProcessKeyboardAccelerators(handler: (windows.ui.xaml.UIElement?, windows.ui.xaml.input.ProcessKeyboardAcceleratorEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@UIElement.ptr, guidOf(0xcafc4968u, 0x6369u, 0x4249u, 0x80f93d656319e811uL)), 9, 10, delegate2(guidOf(0xc134d249u, 0x476au, 0x5146u, 0xb5d46c98f4e81461uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.UIElement(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.ProcessKeyboardAcceleratorEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPreviewKeyDown(handler: (Inspectable?, windows.ui.xaml.input.KeyRoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@UIElement.ptr, guidOf(0xcafc4968u, 0x6369u, 0x4249u, 0x80f93d656319e811uL)), 11, 12, delegate2(guidOf(0x7c63d2e5u, 0x7a0eu, 0x4e12u, 0xb96a7715aa6ff1c8uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.KeyRoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPreviewKeyUp(handler: (Inspectable?, windows.ui.xaml.input.KeyRoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@UIElement.ptr, guidOf(0xcafc4968u, 0x6369u, 0x4249u, 0x80f93d656319e811uL)), 13, 14, delegate2(guidOf(0x7c63d2e5u, 0x7a0eu, 0x4e12u, 0xb96a7715aa6ff1c8uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.input.KeyRoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun tryInvokeKeyboardAccelerator(args: windows.ui.xaml.input.ProcessKeyboardAcceleratorEventArgs?): Unit = memScoped {
        checkHresult(abiIUIElement7_15(query(this@UIElement.ptr, guidOf(0xcafc4968u, 0x6369u, 0x4249u, 0x80f93d656319e811uL)), args?.ptr))
        Unit
    }
    var keyTipTarget: windows.ui.xaml.DependencyObject?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUIElement8_6(query(this@UIElement.ptr, guidOf(0x3ab70e85u, 0xd508u, 0x4477u, 0xb6f80e435701c836uL)), out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement8_7(query(this@UIElement.ptr, guidOf(0x3ab70e85u, 0xd508u, 0x4477u, 0xb6f80e435701c836uL)), value?.ptr))
        }
    var keyboardAcceleratorPlacementTarget: windows.ui.xaml.DependencyObject?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUIElement8_8(query(this@UIElement.ptr, guidOf(0x3ab70e85u, 0xd508u, 0x4477u, 0xb6f80e435701c836uL)), out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement8_9(query(this@UIElement.ptr, guidOf(0x3ab70e85u, 0xd508u, 0x4477u, 0xb6f80e435701c836uL)), value?.ptr))
        }
    var keyboardAcceleratorPlacementMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUIElement8_10(query(this@UIElement.ptr, guidOf(0x3ab70e85u, 0xd508u, 0x4477u, 0xb6f80e435701c836uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement8_11(query(this@UIElement.ptr, guidOf(0x3ab70e85u, 0xd508u, 0x4477u, 0xb6f80e435701c836uL)), value))
        }
    fun onBringIntoViewRequested(handler: (windows.ui.xaml.UIElement?, windows.ui.xaml.BringIntoViewRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@UIElement.ptr, guidOf(0x3ab70e85u, 0xd508u, 0x4477u, 0xb6f80e435701c836uL)), 12, 13, delegate2(guidOf(0x2126cf26u, 0x9201u, 0x5d6bu, 0x845e97e1c44b9ffduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.UIElement(it) }
            val p1 = lent(a1) { windows.ui.xaml.BringIntoViewRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var canBeScrollAnchor: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUIElement9_6(query(this@UIElement.ptr, guidOf(0xb4a04776u, 0x4e88u, 0x50cau, 0x8f2b08940d6c5f94uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement9_7(query(this@UIElement.ptr, guidOf(0xb4a04776u, 0x4e88u, 0x50cau, 0x8f2b08940d6c5f94uL)), (if (value) 1 else 0).toUByte()))
        }
    var opacityTransition: windows.ui.xaml.ScalarTransition?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUIElement9_8(query(this@UIElement.ptr, guidOf(0xb4a04776u, 0x4e88u, 0x50cau, 0x8f2b08940d6c5f94uL)), out.ptr))
        out.value?.let { windows.ui.xaml.ScalarTransition(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement9_9(query(this@UIElement.ptr, guidOf(0xb4a04776u, 0x4e88u, 0x50cau, 0x8f2b08940d6c5f94uL)), value?.ptr))
        }
    var translation: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIUIElement9_10(query(this@UIElement.ptr, guidOf(0xb4a04776u, 0x4e88u, 0x50cau, 0x8f2b08940d6c5f94uL)), out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIUIElement9_11(query(this@UIElement.ptr, guidOf(0xb4a04776u, 0x4e88u, 0x50cau, 0x8f2b08940d6c5f94uL)), byValue(s0, 12L)))
        }
    var translationTransition: windows.ui.xaml.Vector3Transition?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUIElement9_12(query(this@UIElement.ptr, guidOf(0xb4a04776u, 0x4e88u, 0x50cau, 0x8f2b08940d6c5f94uL)), out.ptr))
        out.value?.let { windows.ui.xaml.Vector3Transition(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement9_13(query(this@UIElement.ptr, guidOf(0xb4a04776u, 0x4e88u, 0x50cau, 0x8f2b08940d6c5f94uL)), value?.ptr))
        }
    var rotation: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIUIElement9_14(query(this@UIElement.ptr, guidOf(0xb4a04776u, 0x4e88u, 0x50cau, 0x8f2b08940d6c5f94uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement9_15(query(this@UIElement.ptr, guidOf(0xb4a04776u, 0x4e88u, 0x50cau, 0x8f2b08940d6c5f94uL)), value))
        }
    var rotationTransition: windows.ui.xaml.ScalarTransition?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUIElement9_16(query(this@UIElement.ptr, guidOf(0xb4a04776u, 0x4e88u, 0x50cau, 0x8f2b08940d6c5f94uL)), out.ptr))
        out.value?.let { windows.ui.xaml.ScalarTransition(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement9_17(query(this@UIElement.ptr, guidOf(0xb4a04776u, 0x4e88u, 0x50cau, 0x8f2b08940d6c5f94uL)), value?.ptr))
        }
    var scale: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIUIElement9_18(query(this@UIElement.ptr, guidOf(0xb4a04776u, 0x4e88u, 0x50cau, 0x8f2b08940d6c5f94uL)), out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIUIElement9_19(query(this@UIElement.ptr, guidOf(0xb4a04776u, 0x4e88u, 0x50cau, 0x8f2b08940d6c5f94uL)), byValue(s0, 12L)))
        }
    var scaleTransition: windows.ui.xaml.Vector3Transition?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUIElement9_20(query(this@UIElement.ptr, guidOf(0xb4a04776u, 0x4e88u, 0x50cau, 0x8f2b08940d6c5f94uL)), out.ptr))
        out.value?.let { windows.ui.xaml.Vector3Transition(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement9_21(query(this@UIElement.ptr, guidOf(0xb4a04776u, 0x4e88u, 0x50cau, 0x8f2b08940d6c5f94uL)), value?.ptr))
        }
    var transformMatrix: windows.foundation.numerics.Matrix4x4
        get() = memScoped {
        val out = allocArray<LongVar>(8)
        checkHresult(abiIUIElement9_22(query(this@UIElement.ptr, guidOf(0xb4a04776u, 0x4e88u, 0x50cau, 0x8f2b08940d6c5f94uL)), out))
        windows.foundation.numerics.Matrix4x4.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(8)
            value.write(s0)
            checkHresult(abiIUIElement9_23(query(this@UIElement.ptr, guidOf(0xb4a04776u, 0x4e88u, 0x50cau, 0x8f2b08940d6c5f94uL)), byValue(s0, 64L)))
        }
    var centerPoint: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIUIElement9_24(query(this@UIElement.ptr, guidOf(0xb4a04776u, 0x4e88u, 0x50cau, 0x8f2b08940d6c5f94uL)), out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIUIElement9_25(query(this@UIElement.ptr, guidOf(0xb4a04776u, 0x4e88u, 0x50cau, 0x8f2b08940d6c5f94uL)), byValue(s0, 12L)))
        }
    var rotationAxis: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIUIElement9_26(query(this@UIElement.ptr, guidOf(0xb4a04776u, 0x4e88u, 0x50cau, 0x8f2b08940d6c5f94uL)), out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIUIElement9_27(query(this@UIElement.ptr, guidOf(0xb4a04776u, 0x4e88u, 0x50cau, 0x8f2b08940d6c5f94uL)), byValue(s0, 12L)))
        }
    fun startAnimation(animation: Inspectable?): Unit = memScoped {
        val q0 = animation?.let { query(it.ptr, guidOf(0x1c2c2999u, 0xe818u, 0x48d3u, 0xa6ddd78c82f8ace9uL)) }
        checkHresult(abiIUIElement9_28(query(this@UIElement.ptr, guidOf(0xb4a04776u, 0x4e88u, 0x50cau, 0x8f2b08940d6c5f94uL)), q0))
        Unit
    }
    fun stopAnimation(animation: Inspectable?): Unit = memScoped {
        val q0 = animation?.let { query(it.ptr, guidOf(0x1c2c2999u, 0xe818u, 0x48d3u, 0xa6ddd78c82f8ace9uL)) }
        checkHresult(abiIUIElement9_29(query(this@UIElement.ptr, guidOf(0xb4a04776u, 0x4e88u, 0x50cau, 0x8f2b08940d6c5f94uL)), q0))
        Unit
    }
    val actualOffset: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIUIElement10_6(query(this@UIElement.ptr, guidOf(0xd531c629u, 0xad2cu, 0x5f6bu, 0xadcffb87287d18d7uL)), out))
        windows.foundation.numerics.Vector3.read(out)
    }
    val actualSize: windows.foundation.numerics.Vector2 get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIUIElement10_7(query(this@UIElement.ptr, guidOf(0xd531c629u, 0xad2cu, 0x5f6bu, 0xadcffb87287d18d7uL)), out))
        windows.foundation.numerics.Vector2.read(out)
    }
    var xamlRoot: windows.ui.xaml.XamlRoot?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUIElement10_8(query(this@UIElement.ptr, guidOf(0xd531c629u, 0xad2cu, 0x5f6bu, 0xadcffb87287d18d7uL)), out.ptr))
        out.value?.let { windows.ui.xaml.XamlRoot(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement10_9(query(this@UIElement.ptr, guidOf(0xd531c629u, 0xad2cu, 0x5f6bu, 0xadcffb87287d18d7uL)), value?.ptr))
        }
    val uIContext: windows.ui.UIContext? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUIElement10_10(query(this@UIElement.ptr, guidOf(0xd531c629u, 0xad2cu, 0x5f6bu, 0xadcffb87287d18d7uL)), out.ptr))
        out.value?.let { windows.ui.UIContext(it) }
    }
    var shadow: windows.ui.xaml.media.Shadow?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUIElement10_11(query(this@UIElement.ptr, guidOf(0xd531c629u, 0xad2cu, 0x5f6bu, 0xadcffb87287d18d7uL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.Shadow(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUIElement10_12(query(this@UIElement.ptr, guidOf(0xd531c629u, 0xad2cu, 0x5f6bu, 0xadcffb87287d18d7uL)), value?.ptr))
        }
    fun onCreateAutomationPeer(): windows.ui.xaml.automation.peers.AutomationPeer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUIElementOverrides_6(query(this@UIElement.ptr, guidOf(0x608d2f1du, 0x7858u, 0x4aebu, 0x89e4b54e2c7ed3d3uL)), out.ptr))
        out.value?.let { windows.ui.xaml.automation.peers.AutomationPeer(it) }
    }
    fun onDisconnectVisualChildren(): Unit = memScoped {
        checkHresult(abiIUIElementOverrides_7(query(this@UIElement.ptr, guidOf(0x608d2f1du, 0x7858u, 0x4aebu, 0x89e4b54e2c7ed3d3uL))))
        Unit
    }
    fun findSubElementsForTouchTargeting(point: windows.foundation.Point, boundingRect: windows.foundation.Rect): windows.ui.xaml.IIterable_IIterable_Point? = memScoped {
        val s0 = allocArray<LongVar>(1)
        point.write(s0)
        val s1 = allocArray<LongVar>(2)
        boundingRect.write(s1)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUIElementOverrides_8(query(this@UIElement.ptr, guidOf(0x608d2f1du, 0x7858u, 0x4aebu, 0x89e4b54e2c7ed3d3uL)), byValue(s0, 8L), byValue(s1, 16L), out.ptr))
        out.value?.let { windows.ui.xaml.IIterable_IIterable_Point(it) }
    }
    fun getChildrenInTabFocusOrder(): windows.ui.xaml.IIterable_DependencyObject? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUIElementOverrides7_6(query(this@UIElement.ptr, guidOf(0xb97f7f68u, 0xc29bu, 0x4c99u, 0xa1c3952619d6e720uL)), out.ptr))
        out.value?.let { windows.ui.xaml.IIterable_DependencyObject(it) }
    }
    fun onProcessKeyboardAccelerators(args: windows.ui.xaml.input.ProcessKeyboardAcceleratorEventArgs?): Unit = memScoped {
        checkHresult(abiIUIElementOverrides7_7(query(this@UIElement.ptr, guidOf(0xb97f7f68u, 0xc29bu, 0x4c99u, 0xa1c3952619d6e720uL)), args?.ptr))
        Unit
    }
    fun onKeyboardAcceleratorInvoked(args: windows.ui.xaml.input.KeyboardAcceleratorInvokedEventArgs?): Unit = memScoped {
        checkHresult(abiIUIElementOverrides8_6(query(this@UIElement.ptr, guidOf(0x4a5a645cu, 0x548du, 0x48cfu, 0xb9987844d6e235a1uL)), args?.ptr))
        Unit
    }
    fun onBringIntoViewRequested(e: windows.ui.xaml.BringIntoViewRequestedEventArgs?): Unit = memScoped {
        checkHresult(abiIUIElementOverrides8_7(query(this@UIElement.ptr, guidOf(0x4a5a645cu, 0x548du, 0x48cfu, 0xb9987844d6e235a1uL)), e?.ptr))
        Unit
    }
    fun populatePropertyInfoOverride(propertyName: String, animationPropertyInfo: windows.ui.composition.AnimationPropertyInfo?): Unit = memScoped {
        val h0 = hstringOf(propertyName)
        checkHresult(abiIUIElementOverrides9_6(query(this@UIElement.ptr, guidOf(0x9a6e5973u, 0x6d63u, 0x54f2u, 0x90fa62813b20b7b9uL)), h0, animationPropertyInfo?.ptr))
        Unit
    }
    fun populatePropertyInfo(propertyName: String, propertyInfo: windows.ui.composition.AnimationPropertyInfo?): Unit = memScoped {
        val h0 = hstringOf(propertyName)
        checkHresult(abiIAnimationObject_6_24456(query(this@UIElement.ptr, guidOf(0xe7141e0au, 0x4b8u, 0x4fc5u, 0xa4dc195392e57807uL)), h0, propertyInfo?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x676d0be9u, 0xb65cu, 0x41c6u, 0xba4058cf87f201c1uL)
        val canBeScrollAnchorProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics9_6(factory("Windows.UI.Xaml.UIElement", guidOf(0x71467e77u, 0x8ca3u, 0x5ed7u, 0x95dbd51cdad77f81uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val compositeModeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics2_6(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3574bu, 0xf53cu, 0x45beu, 0x989ba5869564874cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val contextFlyoutProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics4_6(factory("Windows.UI.Xaml.UIElement", guidOf(0x1d157d61u, 0x16afu, 0x411fu, 0xb774272375a4ac2cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val exitDisplayModeOnAccessKeyInvokedProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics4_7(factory("Windows.UI.Xaml.UIElement", guidOf(0x1d157d61u, 0x16afu, 0x411fu, 0xb774272375a4ac2cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isAccessKeyScopeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics4_8(factory("Windows.UI.Xaml.UIElement", guidOf(0x1d157d61u, 0x16afu, 0x411fu, 0xb774272375a4ac2cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val accessKeyScopeOwnerProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics4_9(factory("Windows.UI.Xaml.UIElement", guidOf(0x1d157d61u, 0x16afu, 0x411fu, 0xb774272375a4ac2cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val accessKeyProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics4_10(factory("Windows.UI.Xaml.UIElement", guidOf(0x1d157d61u, 0x16afu, 0x411fu, 0xb774272375a4ac2cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val lightsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics5_6(factory("Windows.UI.Xaml.UIElement", guidOf(0x59bd7d91u, 0x8fa3u, 0x4c65u, 0xba1b40df38556cbbuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val keyTipPlacementModeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics5_7(factory("Windows.UI.Xaml.UIElement", guidOf(0x59bd7d91u, 0x8fa3u, 0x4c65u, 0xba1b40df38556cbbuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val keyTipHorizontalOffsetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics5_8(factory("Windows.UI.Xaml.UIElement", guidOf(0x59bd7d91u, 0x8fa3u, 0x4c65u, 0xba1b40df38556cbbuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val keyTipVerticalOffsetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics5_9(factory("Windows.UI.Xaml.UIElement", guidOf(0x59bd7d91u, 0x8fa3u, 0x4c65u, 0xba1b40df38556cbbuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val xYFocusKeyboardNavigationProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics5_10(factory("Windows.UI.Xaml.UIElement", guidOf(0x59bd7d91u, 0x8fa3u, 0x4c65u, 0xba1b40df38556cbbuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val xYFocusUpNavigationStrategyProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics5_11(factory("Windows.UI.Xaml.UIElement", guidOf(0x59bd7d91u, 0x8fa3u, 0x4c65u, 0xba1b40df38556cbbuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val xYFocusDownNavigationStrategyProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics5_12(factory("Windows.UI.Xaml.UIElement", guidOf(0x59bd7d91u, 0x8fa3u, 0x4c65u, 0xba1b40df38556cbbuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val xYFocusLeftNavigationStrategyProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics5_13(factory("Windows.UI.Xaml.UIElement", guidOf(0x59bd7d91u, 0x8fa3u, 0x4c65u, 0xba1b40df38556cbbuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val xYFocusRightNavigationStrategyProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics5_14(factory("Windows.UI.Xaml.UIElement", guidOf(0x59bd7d91u, 0x8fa3u, 0x4c65u, 0xba1b40df38556cbbuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val highContrastAdjustmentProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics5_15(factory("Windows.UI.Xaml.UIElement", guidOf(0x59bd7d91u, 0x8fa3u, 0x4c65u, 0xba1b40df38556cbbuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val tabFocusNavigationProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics5_16(factory("Windows.UI.Xaml.UIElement", guidOf(0x59bd7d91u, 0x8fa3u, 0x4c65u, 0xba1b40df38556cbbuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val transform3DProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics3_6(factory("Windows.UI.Xaml.UIElement", guidOf(0xd1f87adeu, 0xeca1u, 0x4561u, 0xa32b64601b4e0597uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val canDragProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics3_7(factory("Windows.UI.Xaml.UIElement", guidOf(0xd1f87adeu, 0xeca1u, 0x4561u, 0xa32b64601b4e0597uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun tryStartDirectManipulation(value0: windows.ui.xaml.input.Pointer?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIUIElementStatics3_8(factory("Windows.UI.Xaml.UIElement", guidOf(0xd1f87adeu, 0xeca1u, 0x4561u, 0xa32b64601b4e0597uL)), value0?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        val shadowProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics10_6(factory("Windows.UI.Xaml.UIElement", guidOf(0x60d25362u, 0x4b3eu, 0x53dau, 0x8b7838db94ae8f26uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val bringIntoViewRequestedEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics8_6(factory("Windows.UI.Xaml.UIElement", guidOf(0x17be3487u, 0x4875u, 0x4915u, 0xb0b1a4c0f851df3fuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val contextRequestedEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics8_7(factory("Windows.UI.Xaml.UIElement", guidOf(0x17be3487u, 0x4875u, 0x4915u, 0xb0b1a4c0f851df3fuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val keyTipTargetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics8_8(factory("Windows.UI.Xaml.UIElement", guidOf(0x17be3487u, 0x4875u, 0x4915u, 0xb0b1a4c0f851df3fuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val keyboardAcceleratorPlacementTargetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics8_9(factory("Windows.UI.Xaml.UIElement", guidOf(0x17be3487u, 0x4875u, 0x4915u, 0xb0b1a4c0f851df3fuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val keyboardAcceleratorPlacementModeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics8_10(factory("Windows.UI.Xaml.UIElement", guidOf(0x17be3487u, 0x4875u, 0x4915u, 0xb0b1a4c0f851df3fuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun registerAsScrollPort(element: windows.ui.xaml.UIElement?): Unit = memScoped {
            checkHresult(abiIUIElementStatics8_11(factory("Windows.UI.Xaml.UIElement", guidOf(0x17be3487u, 0x4875u, 0x4915u, 0xb0b1a4c0f851df3fuL)), element?.ptr))
            Unit
        }
    
        val gettingFocusEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics6_6(factory("Windows.UI.Xaml.UIElement", guidOf(0x647e03b7u, 0x36au, 0x4deau, 0x95401dd7fd1266f1uL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val losingFocusEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics6_7(factory("Windows.UI.Xaml.UIElement", guidOf(0x647e03b7u, 0x36au, 0x4deau, 0x95401dd7fd1266f1uL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val noFocusCandidateFoundEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics6_8(factory("Windows.UI.Xaml.UIElement", guidOf(0x647e03b7u, 0x36au, 0x4deau, 0x95401dd7fd1266f1uL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val keyDownEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_6(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val keyUpEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_7(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val pointerEnteredEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_8(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val pointerPressedEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_9(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val pointerMovedEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_10(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val pointerReleasedEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_11(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val pointerExitedEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_12(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val pointerCaptureLostEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_13(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val pointerCanceledEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_14(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val pointerWheelChangedEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_15(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val tappedEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_16(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val doubleTappedEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_17(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val holdingEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_18(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val rightTappedEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_19(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val manipulationStartingEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_20(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val manipulationInertiaStartingEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_21(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val manipulationStartedEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_22(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val manipulationDeltaEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_23(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val manipulationCompletedEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_24(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val dragEnterEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_25(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val dragLeaveEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_26(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val dragOverEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_27(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val dropEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_28(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val allowDropProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_29(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val opacityProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_30(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val clipProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_31(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val renderTransformProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_32(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val projectionProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_33(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val renderTransformOriginProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_34(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isHitTestVisibleProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_35(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val visibilityProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_36(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val useLayoutRoundingProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_37(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val transitionsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_38(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val cacheModeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_39(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isTapEnabledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_40(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isDoubleTapEnabledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_41(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isRightTapEnabledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_42(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isHoldingEnabledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_43(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val manipulationModeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_44(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val pointerCapturesProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics_45(factory("Windows.UI.Xaml.UIElement", guidOf(0x58d3573bu, 0xf52cu, 0x45beu, 0x988ba5869564873cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val previewKeyDownEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics7_6(factory("Windows.UI.Xaml.UIElement", guidOf(0xda9b4493u, 0xa695u, 0x4145u, 0xae93888024396a0fuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val characterReceivedEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics7_7(factory("Windows.UI.Xaml.UIElement", guidOf(0xda9b4493u, 0xa695u, 0x4145u, 0xae93888024396a0fuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
        val previewKeyUpEvent: windows.ui.xaml.RoutedEvent? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIElementStatics7_8(factory("Windows.UI.Xaml.UIElement", guidOf(0xda9b4493u, 0xa695u, 0x4145u, 0xae93888024396a0fuL)), out.ptr))
            out.value?.let { windows.ui.xaml.RoutedEvent(it) }
        }
    
    }
}

val IID_IVectorView_UIElement: CValue<GUID> get() = guidOf(0xf3864c10u, 0x14a4u, 0x5516u, 0xb1d963b6579429b1uL)

class IVectorView_UIElement(ptr: COpaquePointer) : ComVector<windows.ui.xaml.UIElement?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.UIElement? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_24052(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.UIElement(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_24053(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf3864c10u, 0x14a4u, 0x5516u, 0xb1d963b6579429b1uL)
    }
}

val IID_IIterator_UIElement: CValue<GUID> get() = guidOf(0x1d1f9d60u, 0xd53bu, 0x57f7u, 0xb1448f7c487846e8uL)

class IIterator_UIElement(ptr: COpaquePointer) : ComIterator<windows.ui.xaml.UIElement?>(ptr) {
    override val current: windows.ui.xaml.UIElement? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_24061(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.UIElement(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_24062(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_24063(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d1f9d60u, 0xd53bu, 0x57f7u, 0xb1448f7c487846e8uL)
    }
}

class UIElementWeakCollection(ptr: COpaquePointer) : ComVector<windows.ui.xaml.UIElement?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.UIElement? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_24050(query(this@UIElementWeakCollection.ptr, guidOf(0xb4c1e3acu, 0x8768u, 0x5b9du, 0xa661f63330b8507buL)), index, out.ptr))
        out.value?.let { windows.ui.xaml.UIElement(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_24051(query(this@UIElementWeakCollection.ptr, guidOf(0xb4c1e3acu, 0x8768u, 0x5b9du, 0xa661f63330b8507buL)), out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.IVectorView_UIElement? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_24054(query(this@UIElementWeakCollection.ptr, guidOf(0xb4c1e3acu, 0x8768u, 0x5b9du, 0xa661f63330b8507buL)), out.ptr))
        out.value?.let { windows.ui.xaml.IVectorView_UIElement(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.UIElement?): Unit = memScoped {
        checkHresult(abiIVector_1_10_24055(query(this@UIElementWeakCollection.ptr, guidOf(0xb4c1e3acu, 0x8768u, 0x5b9du, 0xa661f63330b8507buL)), index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.UIElement?): Unit = memScoped {
        checkHresult(abiIVector_1_11_24056(query(this@UIElementWeakCollection.ptr, guidOf(0xb4c1e3acu, 0x8768u, 0x5b9du, 0xa661f63330b8507buL)), index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_24057(query(this@UIElementWeakCollection.ptr, guidOf(0xb4c1e3acu, 0x8768u, 0x5b9du, 0xa661f63330b8507buL)), index))
        Unit
    }
    fun append(value0: windows.ui.xaml.UIElement?): Unit = memScoped {
        checkHresult(abiIVector_1_13_24058(query(this@UIElementWeakCollection.ptr, guidOf(0xb4c1e3acu, 0x8768u, 0x5b9du, 0xa661f63330b8507buL)), value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_24059(query(this@UIElementWeakCollection.ptr, guidOf(0xb4c1e3acu, 0x8768u, 0x5b9du, 0xa661f63330b8507buL))))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_24060(query(this@UIElementWeakCollection.ptr, guidOf(0xb4c1e3acu, 0x8768u, 0x5b9du, 0xa661f63330b8507buL))))
        Unit
    }
    fun first(): windows.ui.xaml.IIterator_UIElement? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_24064(query(this@UIElementWeakCollection.ptr, guidOf(0x42e26ae1u, 0xd357u, 0x57e8u, 0xbb48f75c9ff69d91uL)), out.ptr))
        out.value?.let { windows.ui.xaml.IIterator_UIElement(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10341223u, 0xe66du, 0x519eu, 0xacf8556bd244eac3uL)
    }
}

private fun abiIUnhandledExceptionEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUnhandledExceptionEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUnhandledExceptionEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUnhandledExceptionEventArgs_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class UnhandledExceptionEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val exception: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIUnhandledExceptionEventArgs_6(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val message: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUnhandledExceptionEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUnhandledExceptionEventArgs_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIUnhandledExceptionEventArgs_9(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7230269cu, 0x54eu, 0x4cf3u, 0x86c5be90eb6863d5uL)
    }
}

private fun abiIVector3Transition_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector3Transition_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIVector3Transition_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector3Transition_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class Vector3Transition(ptr: COpaquePointer) : Inspectable(ptr) {
    var duration: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVector3Transition_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIVector3Transition_7(ptr, byValue(s0, 8L)))
        }
    var components: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector3Transition_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVector3Transition_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2e209dcu, 0xc4a2u, 0x5101u, 0x9a68fa0150505589uL)
    }
}

object Vector3TransitionComponents {
    const val X: Int = 1
    const val Y: Int = 2
    const val Z: Int = 4
}

object VerticalAlignment {
    const val Top: Int = 0
    const val Center: Int = 1
    const val Bottom: Int = 2
    const val Stretch: Int = 3
}

object Visibility {
    const val Visible: Int = 0
    const val Collapsed: Int = 1
}

private fun abiIVisualState_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualState_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualState_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualState2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_StateTriggerBase: CValue<GUID> get() = guidOf(0x72dbaa30u, 0x9016u, 0x51d9u, 0x85004b215b5cb468uL)

val IID_IVectorView_StateTriggerBase: CValue<GUID> get() = guidOf(0x2bf3a979u, 0xa6dcu, 0x592bu, 0x98eecc7c3d9caab2uL)

class IVectorView_StateTriggerBase(ptr: COpaquePointer) : ComVector<windows.ui.xaml.StateTriggerBase?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.StateTriggerBase? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_24052(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.StateTriggerBase(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_24053(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2bf3a979u, 0xa6dcu, 0x592bu, 0x98eecc7c3d9caab2uL)
    }
}

class IVector_StateTriggerBase(ptr: COpaquePointer) : ComVector<windows.ui.xaml.StateTriggerBase?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.StateTriggerBase? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_24050(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.StateTriggerBase(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_24051(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.IVectorView_StateTriggerBase? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_24054(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IVectorView_StateTriggerBase(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.StateTriggerBase?): Unit = memScoped {
        checkHresult(abiIVector_1_10_24055(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.StateTriggerBase?): Unit = memScoped {
        checkHresult(abiIVector_1_11_24056(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_24057(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.StateTriggerBase?): Unit = memScoped {
        checkHresult(abiIVector_1_13_24058(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_24059(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_24060(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72dbaa30u, 0x9016u, 0x51d9u, 0x85004b215b5cb468uL)
    }
}

private fun abiIVisualState2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VisualState(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.VisualState"))
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVisualState_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    var storyboard: windows.ui.xaml.media.animation.Storyboard?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVisualState_7(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.Storyboard(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIVisualState_8(ptr, value?.ptr))
        }
    val setters: windows.ui.xaml.SetterBaseCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVisualState2_6(query(this@VisualState.ptr, guidOf(0xfa0f896u, 0x64c0u, 0x45fbu, 0x8d24fb83298c0d93uL)), out.ptr))
        out.value?.let { windows.ui.xaml.SetterBaseCollection(it) }
    }
    val stateTriggers: windows.ui.xaml.IVector_StateTriggerBase? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVisualState2_7(query(this@VisualState.ptr, guidOf(0xfa0f896u, 0x64c0u, 0x45fbu, 0x8d24fb83298c0d93uL)), out.ptr))
        out.value?.let { windows.ui.xaml.IVector_StateTriggerBase(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6320affcu, 0xc31au, 0x4450u, 0xafdef6ea7bd1f586uL)
    }
}

private fun abiIVisualStateChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualStateChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualStateChangedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualStateChangedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualStateChangedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualStateChangedEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VisualStateChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.VisualStateChangedEventArgs"))
    var oldState: windows.ui.xaml.VisualState?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVisualStateChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.VisualState(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIVisualStateChangedEventArgs_7(ptr, value?.ptr))
        }
    var newState: windows.ui.xaml.VisualState?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVisualStateChangedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.VisualState(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIVisualStateChangedEventArgs_9(ptr, value?.ptr))
        }
    var control: windows.ui.xaml.controls.Control?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVisualStateChangedEventArgs_10(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.Control(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIVisualStateChangedEventArgs_11(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe216ab1u, 0xf31fu, 0x4791u, 0x8989c70e1d9b59ffuL)
    }
}

private fun abiIVisualStateGroup_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_VisualTransition: CValue<GUID> get() = guidOf(0x5aebeb8cu, 0x7ef7u, 0x5975u, 0xba0a6c19a529bb72uL)

val IID_IVectorView_VisualTransition: CValue<GUID> get() = guidOf(0xbb3d4d2fu, 0x3406u, 0x5f29u, 0x812abb1e437863dauL)

class IVectorView_VisualTransition(ptr: COpaquePointer) : ComVector<windows.ui.xaml.VisualTransition?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.VisualTransition? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_24052(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.VisualTransition(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_24053(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb3d4d2fu, 0x3406u, 0x5f29u, 0x812abb1e437863dauL)
    }
}

class IVector_VisualTransition(ptr: COpaquePointer) : ComVector<windows.ui.xaml.VisualTransition?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.VisualTransition? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_24050(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.VisualTransition(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_24051(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.IVectorView_VisualTransition? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_24054(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IVectorView_VisualTransition(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.VisualTransition?): Unit = memScoped {
        checkHresult(abiIVector_1_10_24055(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.VisualTransition?): Unit = memScoped {
        checkHresult(abiIVector_1_11_24056(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_24057(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.VisualTransition?): Unit = memScoped {
        checkHresult(abiIVector_1_13_24058(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_24059(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_24060(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5aebeb8cu, 0x7ef7u, 0x5975u, 0xba0a6c19a529bb72uL)
    }
}

private fun abiIVisualStateGroup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_VisualState: CValue<GUID> get() = guidOf(0x5b6d19b8u, 0xbc0cu, 0x5a77u, 0xa406c01c12fd46c3uL)

val IID_IVectorView_VisualState: CValue<GUID> get() = guidOf(0xeb031bb8u, 0x8028u, 0x5164u, 0x96991eb288383fa8uL)

class IVectorView_VisualState(ptr: COpaquePointer) : ComVector<windows.ui.xaml.VisualState?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.VisualState? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_24052(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.VisualState(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_24053(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeb031bb8u, 0x8028u, 0x5164u, 0x96991eb288383fa8uL)
    }
}

class IVector_VisualState(ptr: COpaquePointer) : ComVector<windows.ui.xaml.VisualState?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.VisualState? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_24050(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.VisualState(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_24051(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.IVectorView_VisualState? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_24054(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IVectorView_VisualState(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.VisualState?): Unit = memScoped {
        checkHresult(abiIVector_1_10_24055(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.VisualState?): Unit = memScoped {
        checkHresult(abiIVector_1_11_24056(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_24057(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.VisualState?): Unit = memScoped {
        checkHresult(abiIVector_1_13_24058(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_24059(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_24060(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b6d19b8u, 0xbc0cu, 0x5a77u, 0xa406c01c12fd46c3uL)
    }
}

private fun abiIVisualStateGroup_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualStateGroup_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VisualStateGroup(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.VisualStateGroup"))
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVisualStateGroup_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val transitions: windows.ui.xaml.IVector_VisualTransition? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVisualStateGroup_7(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IVector_VisualTransition(it) }
    }
    val states: windows.ui.xaml.IVector_VisualState? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVisualStateGroup_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IVector_VisualState(it) }
    }
    val currentState: windows.ui.xaml.VisualState? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVisualStateGroup_9(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.VisualState(it) }
    }
    fun onCurrentStateChanged(handler: (Inspectable?, windows.ui.xaml.VisualStateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xe6d5bbd5u, 0xe029u, 0x43a6u, 0xb36d84a81042d774uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.VisualStateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCurrentStateChanging(handler: (Inspectable?, windows.ui.xaml.VisualStateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xe6d5bbd5u, 0xe029u, 0x43a6u, 0xb36d84a81042d774uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.VisualStateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4f9d9a4u, 0xe028u, 0x44deu, 0x9b154929ae0a26c2uL)
    }
}

private fun abiIVisualStateManagerProtected_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIVisualStateManagerProtected_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIVisualStateManagerOverrides_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UByte, a6: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toInt(), address(a6))

val IID_IVector_VisualStateGroup: CValue<GUID> get() = guidOf(0x729a0392u, 0x675eu, 0x58e4u, 0xb6a30457bb9ea968uL)

val IID_IVectorView_VisualStateGroup: CValue<GUID> get() = guidOf(0xadf1746eu, 0x8936u, 0x546au, 0x97338626880c4ce1uL)

class IVectorView_VisualStateGroup(ptr: COpaquePointer) : ComVector<windows.ui.xaml.VisualStateGroup?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.VisualStateGroup? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_24052(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.VisualStateGroup(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_24053(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadf1746eu, 0x8936u, 0x546au, 0x97338626880c4ce1uL)
    }
}

class IVector_VisualStateGroup(ptr: COpaquePointer) : ComVector<windows.ui.xaml.VisualStateGroup?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.VisualStateGroup? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_24050(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.VisualStateGroup(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_24051(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.IVectorView_VisualStateGroup? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_24054(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.IVectorView_VisualStateGroup(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.VisualStateGroup?): Unit = memScoped {
        checkHresult(abiIVector_1_10_24055(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.VisualStateGroup?): Unit = memScoped {
        checkHresult(abiIVector_1_11_24056(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_24057(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.VisualStateGroup?): Unit = memScoped {
        checkHresult(abiIVector_1_13_24058(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_24059(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_24060(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x729a0392u, 0x675eu, 0x58e4u, 0xb6a30457bb9ea968uL)
    }
}

private fun abiIVisualStateManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVisualStateManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualStateManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVisualStateManagerStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVisualStateManagerStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UByte, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

class VisualStateManager(ptr: COpaquePointer) : Inspectable(ptr) {
    fun raiseCurrentStateChanging(stateGroup: windows.ui.xaml.VisualStateGroup?, oldState: windows.ui.xaml.VisualState?, newState: windows.ui.xaml.VisualState?, control: windows.ui.xaml.controls.Control?): Unit = memScoped {
        checkHresult(abiIVisualStateManagerProtected_6(query(this@VisualStateManager.ptr, guidOf(0x4b3b8640u, 0xb0b7u, 0x404cu, 0x9ef4d949640e245duL)), stateGroup?.ptr, oldState?.ptr, newState?.ptr, control?.ptr))
        Unit
    }
    fun raiseCurrentStateChanged(stateGroup: windows.ui.xaml.VisualStateGroup?, oldState: windows.ui.xaml.VisualState?, newState: windows.ui.xaml.VisualState?, control: windows.ui.xaml.controls.Control?): Unit = memScoped {
        checkHresult(abiIVisualStateManagerProtected_7(query(this@VisualStateManager.ptr, guidOf(0x4b3b8640u, 0xb0b7u, 0x404cu, 0x9ef4d949640e245duL)), stateGroup?.ptr, oldState?.ptr, newState?.ptr, control?.ptr))
        Unit
    }
    fun goToStateCore(control: windows.ui.xaml.controls.Control?, templateRoot: windows.ui.xaml.FrameworkElement?, stateName: String, group: windows.ui.xaml.VisualStateGroup?, state: windows.ui.xaml.VisualState?, useTransitions: Boolean): Boolean = memScoped {
        val h2 = hstringOf(stateName)
        val out = alloc<UByteVar>()
        checkHresult(abiIVisualStateManagerOverrides_6(query(this@VisualStateManager.ptr, guidOf(0x4a66910eu, 0x7979u, 0x43c8u, 0x8ff4ec6122750006uL)), control?.ptr, templateRoot?.ptr, h2, group?.ptr, state?.ptr, (if (useTransitions) 1 else 0).toUByte(), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6fda9f9au, 0x6fabu, 0x4112u, 0x92581006a3c3476euL)
        fun getVisualStateGroups(obj: windows.ui.xaml.FrameworkElement?): windows.ui.xaml.IVector_VisualStateGroup? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVisualStateManagerStatics_6(factory("Windows.UI.Xaml.VisualStateManager", guidOf(0x1d0e9e0u, 0xd713u, 0x414eu, 0xa74ee63ec7ac8c3duL)), obj?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.IVector_VisualStateGroup(it) }
        }
    
        val customVisualStateManagerProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVisualStateManagerStatics_7(factory("Windows.UI.Xaml.VisualStateManager", guidOf(0x1d0e9e0u, 0xd713u, 0x414eu, 0xa74ee63ec7ac8c3duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getCustomVisualStateManager(obj: windows.ui.xaml.FrameworkElement?): windows.ui.xaml.VisualStateManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVisualStateManagerStatics_8(factory("Windows.UI.Xaml.VisualStateManager", guidOf(0x1d0e9e0u, 0xd713u, 0x414eu, 0xa74ee63ec7ac8c3duL)), obj?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.VisualStateManager(it) }
        }
    
        fun setCustomVisualStateManager(obj: windows.ui.xaml.FrameworkElement?, value0: windows.ui.xaml.VisualStateManager?): Unit = memScoped {
            checkHresult(abiIVisualStateManagerStatics_9(factory("Windows.UI.Xaml.VisualStateManager", guidOf(0x1d0e9e0u, 0xd713u, 0x414eu, 0xa74ee63ec7ac8c3duL)), obj?.ptr, value0?.ptr))
            Unit
        }
    
        fun goToState(control: windows.ui.xaml.controls.Control?, stateName: String, useTransitions: Boolean): Boolean = memScoped {
            val h1 = hstringOf(stateName)
            val out = alloc<UByteVar>()
            checkHresult(abiIVisualStateManagerStatics_10(factory("Windows.UI.Xaml.VisualStateManager", guidOf(0x1d0e9e0u, 0xd713u, 0x414eu, 0xa74ee63ec7ac8c3duL)), control?.ptr, h1, (if (useTransitions) 1 else 0).toUByte(), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun abiIVisualTransition_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualTransition_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIVisualTransition_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualTransition_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualTransition_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualTransition_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualTransition_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualTransition_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualTransition_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualTransition_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VisualTransition(ptr: COpaquePointer) : Inspectable(ptr) {
    var generatedDuration: windows.ui.xaml.Duration
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIVisualTransition_6(ptr, out))
        windows.ui.xaml.Duration.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIVisualTransition_7(ptr, byValue(s0, 16L)))
        }
    var generatedEasingFunction: windows.ui.xaml.media.animation.EasingFunctionBase?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVisualTransition_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.EasingFunctionBase(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIVisualTransition_9(ptr, value?.ptr))
        }
    var to: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVisualTransition_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVisualTransition_11(ptr, h0))
        }
    var from: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVisualTransition_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVisualTransition_13(ptr, h0))
        }
    var storyboard: windows.ui.xaml.media.animation.Storyboard?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVisualTransition_14(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.Storyboard(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIVisualTransition_15(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55c5905eu, 0x2bc7u, 0x400du, 0xaaa41a2981491ee0uL)
    }
}

private fun abiIWindow_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindow_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindow_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindow_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindow_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindow_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindow_20(self: COpaquePointer?): Int = method(self, 20).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWindow_21(self: COpaquePointer?): Int = method(self, 21).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWindow2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindow3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindow4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Window(ptr: COpaquePointer) : Inspectable(ptr) {
    val bounds: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIWindow_6(ptr, out))
        windows.foundation.Rect.read(out)
    }
    val visible: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindow_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var content: windows.ui.xaml.UIElement?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindow_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.UIElement(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIWindow_9(ptr, value?.ptr))
        }
    val coreWindow: windows.ui.core.CoreWindow? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindow_10(ptr, out.ptr))
        out.value?.let { windows.ui.core.CoreWindow(it) }
    }
    val dispatcher: windows.ui.core.CoreDispatcher? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindow_11(ptr, out.ptr))
        out.value?.let { windows.ui.core.CoreDispatcher(it) }
    }
    fun onActivated(handler: (Inspectable?, windows.ui.core.WindowActivatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x18026348u, 0x8619u, 0x4c7bu, 0xb534ced45d9de219uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.WindowActivatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onClosed(handler: (Inspectable?, windows.ui.core.CoreWindowEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xdb89161u, 0x20d7u, 0x45dfu, 0x9122ba89576703bauL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.CoreWindowEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSizeChanged(handler: (Inspectable?, windows.ui.core.WindowSizeChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0x5c21c742u, 0x2cedu, 0x4fd9u, 0xba387118d40e966buL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.WindowSizeChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onVisibilityChanged(handler: (Inspectable?, windows.ui.core.VisibilityChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 18, 19, delegate2(guidOf(0x10406ad6u, 0xb090u, 0x4a4au, 0xb2add682df27130fuL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.VisibilityChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun activate(): Unit = memScoped {
        checkHresult(abiIWindow_20(ptr))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIWindow_21(ptr))
        Unit
    }
    fun setTitleBar(value0: windows.ui.xaml.UIElement?): Unit = memScoped {
        checkHresult(abiIWindow2_6(query(this@Window.ptr, guidOf(0xd384759fu, 0x34f6u, 0x4482u, 0x8435f552f9b24cc8uL)), value0?.ptr))
        Unit
    }
    val compositor: windows.ui.composition.Compositor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindow3_6(query(this@Window.ptr, guidOf(0xb70bdc9du, 0x1c35u, 0x462au, 0x9b97808d5af9f28euL)), out.ptr))
        out.value?.let { windows.ui.composition.Compositor(it) }
    }
    val uIContext: windows.ui.UIContext? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindow4_6(query(this@Window.ptr, guidOf(0xbfe1b8ceu, 0x6c40u, 0x50f9u, 0x854c7021d2bc9de6uL)), out.ptr))
        out.value?.let { windows.ui.UIContext(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3276167du, 0xc9f6u, 0x462du, 0x9de2ae4c1fd8c2e5uL)
        val current: windows.ui.xaml.Window? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWindowStatics_6(factory("Windows.UI.Xaml.Window", guidOf(0x93328409u, 0x4ea1u, 0x4afau, 0x83dc0c4e73e88bb1uL)), out.ptr))
            out.value?.let { windows.ui.xaml.Window(it) }
        }
    
    }
}

private fun abiIWindowCreatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowCreatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val window: windows.ui.xaml.Window? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowCreatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.Window(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x31b71470u, 0xfeffu, 0x4654u, 0xaf489b398ab5772buL)
    }
}

private fun abiIXamlRoot_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlRoot_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlRoot_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlRoot_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlRoot_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class XamlRoot(ptr: COpaquePointer) : Inspectable(ptr) {
    val content: windows.ui.xaml.UIElement? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlRoot_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.UIElement(it) }
    }
    val size: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIXamlRoot_7(ptr, out))
        windows.foundation.Size.read(out)
    }
    val rasterizationScale: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIXamlRoot_8(ptr, out.ptr))
        out.value
    }
    val isHostVisible: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIXamlRoot_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val uIContext: windows.ui.UIContext? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlRoot_10(ptr, out.ptr))
        out.value?.let { windows.ui.UIContext(it) }
    }
    fun onChanged(handler: (windows.ui.xaml.XamlRoot?, windows.ui.xaml.XamlRootChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0xb86311bbu, 0x2eefu, 0x5b2cu, 0x8d0dc178f3979b6auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.XamlRoot(it) }
            val p1 = lent(a1) { windows.ui.xaml.XamlRootChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x34b50756u, 0x1696u, 0x5b6du, 0x8e9bc71464ccad5auL)
    }
}

class XamlRootChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92d71c21u, 0xd23cu, 0x5a17u, 0xbcb8001504b6bb19uL)
    }
}

