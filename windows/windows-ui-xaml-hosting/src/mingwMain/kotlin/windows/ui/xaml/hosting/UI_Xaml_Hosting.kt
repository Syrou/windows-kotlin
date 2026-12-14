@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.xaml.hosting

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIDesignerAppExitedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DesignerAppExitedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val exitCode: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDesignerAppExitedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6aac86au, 0xcadu, 0x410cu, 0x8f62dc2936151c74uL)
    }
}

private fun abiIDesignerAppManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_DesignerAppView: CValue<GUID> get() = guidOf(0x49c6c658u, 0x1bd2u, 0x581eu, 0xa3856eb3fd9bfee3uL)

private fun abiIDesignerAppManager_9(self: COpaquePointer?, a0: Int, a1: Long, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIClosable_6_30456(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDesignerAppManagerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class DesignerAppManager(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(appUserModelId: String) : this(newDesignerAppManager0(appUserModelId))
    val appUserModelId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDesignerAppManager_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun onDesignerAppExited(handler: (windows.ui.xaml.hosting.DesignerAppManager?, windows.ui.xaml.hosting.DesignerAppExitedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0x3772ce98u, 0x9ba0u, 0x504bu, 0x8a0d36b7f816a1c2uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.hosting.DesignerAppManager(it) }
            val p1 = lent(a1) { windows.ui.xaml.hosting.DesignerAppExitedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun createNewViewAsync(initialViewState: Int, initialViewSize: windows.foundation.Size): windows.ui.xaml.hosting.DesignerAppView? {
        val operation = memScoped {
            val s1 = allocArray<LongVar>(1)
            initialViewSize.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDesignerAppManager_9(ptr, initialViewState, byValue(s1, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xaeeb272eu, 0xa814u, 0x5981u, 0xa2c3623e226e4a71uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.ui.xaml.hosting.DesignerAppView(it) }
            }
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_30456(query(this@DesignerAppManager.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6272caau, 0xd5c6u, 0x40cbu, 0xabd927ba43831bb7uL)
    }
}

private fun newDesignerAppManager0(appUserModelId: String): COpaquePointer = memScoped {
    val h0 = hstringOf(appUserModelId)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIDesignerAppManagerFactory_6(factory("Windows.UI.Xaml.Hosting.DesignerAppManager", guidOf(0x8f9d633bu, 0x1266u, 0x4c0eu, 0x84990db85bbd4c43uL)), h0, out.ptr))
    out.value!!
}

private fun abiIDesignerAppView_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDesignerAppView_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDesignerAppView_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDesignerAppView_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDesignerAppView_10(self: COpaquePointer?, a0: Int, a1: Long, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class DesignerAppView(ptr: COpaquePointer) : Inspectable(ptr) {
    val applicationViewId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDesignerAppView_6(ptr, out.ptr))
        out.value
    }
    val appUserModelId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDesignerAppView_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val viewState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDesignerAppView_8(ptr, out.ptr))
        out.value
    }
    val viewSize: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDesignerAppView_9(ptr, out))
        windows.foundation.Size.read(out)
    }
    suspend fun updateViewAsync(viewState: Int, viewSize: windows.foundation.Size): Unit {
        val operation = memScoped {
            val s1 = allocArray<LongVar>(1)
            viewSize.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDesignerAppView_10(ptr, viewState, byValue(s1, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_30456(query(this@DesignerAppView.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c777ceau, 0xdd71u, 0x4a84u, 0xa56fdacb4b14706fuL)
    }
}

object DesignerAppViewState {
    const val Visible: Int = 0
    const val Hidden: Int = 1
}

private fun abiIDesktopWindowXamlSource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDesktopWindowXamlSource_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDesktopWindowXamlSource_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDesktopWindowXamlSource_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class DesktopWindowXamlSource(ptr: COpaquePointer) : Inspectable(ptr) {
    var content: windows.ui.xaml.UIElement?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDesktopWindowXamlSource_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.UIElement(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIDesktopWindowXamlSource_7(ptr, value?.ptr))
        }
    val hasFocus: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDesktopWindowXamlSource_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun onTakeFocusRequested(handler: (windows.ui.xaml.hosting.DesktopWindowXamlSource?, windows.ui.xaml.hosting.DesktopWindowXamlSourceTakeFocusRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x9e79eafeu, 0xc7feu, 0x54a5u, 0x96ff7abe02e05418uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.hosting.DesktopWindowXamlSource(it) }
            val p1 = lent(a1) { windows.ui.xaml.hosting.DesktopWindowXamlSourceTakeFocusRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onGotFocus(handler: (windows.ui.xaml.hosting.DesktopWindowXamlSource?, windows.ui.xaml.hosting.DesktopWindowXamlSourceGotFocusEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0xa77f0e84u, 0xced7u, 0x5681u, 0xb1408c18a55ceb1duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.hosting.DesktopWindowXamlSource(it) }
            val p1 = lent(a1) { windows.ui.xaml.hosting.DesktopWindowXamlSourceGotFocusEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun navigateFocus(request: windows.ui.xaml.hosting.XamlSourceFocusNavigationRequest?): windows.ui.xaml.hosting.XamlSourceFocusNavigationResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDesktopWindowXamlSource_13(ptr, request?.ptr, out.ptr))
        out.value?.let { windows.ui.xaml.hosting.XamlSourceFocusNavigationResult(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_30456(query(this@DesktopWindowXamlSource.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd585bfe1u, 0xffu, 0x51beu, 0xba1da1329956ea0auL)
    }
}

private fun abiIDesktopWindowXamlSourceGotFocusEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DesktopWindowXamlSourceGotFocusEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.ui.xaml.hosting.XamlSourceFocusNavigationRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDesktopWindowXamlSourceGotFocusEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.hosting.XamlSourceFocusNavigationRequest(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39be4849u, 0xd9ccu, 0x5b70u, 0x8f051ad9a4aaa342uL)
    }
}

private fun abiIDesktopWindowXamlSourceTakeFocusRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DesktopWindowXamlSourceTakeFocusRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.ui.xaml.hosting.XamlSourceFocusNavigationRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDesktopWindowXamlSourceTakeFocusRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.hosting.XamlSourceFocusNavigationRequest(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe61e4b9u, 0xa7afu, 0x52b3u, 0xbdb9c3305c0b8df2uL)
    }
}

private fun abiIElementCompositionPreviewStatics3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIElementCompositionPreviewStatics3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIElementCompositionPreviewStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIElementCompositionPreviewStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIElementCompositionPreviewStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIElementCompositionPreviewStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIElementCompositionPreviewStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIElementCompositionPreviewStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIElementCompositionPreviewStatics2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIElementCompositionPreviewStatics2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ElementCompositionPreview(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6f1a676u, 0xcfe6u, 0x46acu, 0xacf6c4687bb65e60uL)
        fun setAppWindowContent(appWindow: windows.ui.windowmanagement.AppWindow?, xamlContent: windows.ui.xaml.UIElement?): Unit = memScoped {
            checkHresult(abiIElementCompositionPreviewStatics3_6(factory("Windows.UI.Xaml.Hosting.ElementCompositionPreview", guidOf(0x843bc4c3u, 0xc105u, 0x59feu, 0xa3d1373c1d3e6fbcuL)), appWindow?.ptr, xamlContent?.ptr))
            Unit
        }
    
        fun getAppWindowContent(appWindow: windows.ui.windowmanagement.AppWindow?): windows.ui.xaml.UIElement? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIElementCompositionPreviewStatics3_7(factory("Windows.UI.Xaml.Hosting.ElementCompositionPreview", guidOf(0x843bc4c3u, 0xc105u, 0x59feu, 0xa3d1373c1d3e6fbcuL)), appWindow?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.UIElement(it) }
        }
    
        fun getElementVisual(element: windows.ui.xaml.UIElement?): windows.ui.composition.Visual? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIElementCompositionPreviewStatics_6(factory("Windows.UI.Xaml.Hosting.ElementCompositionPreview", guidOf(0x8c92b38u, 0xec99u, 0x4c55u, 0xbc85a1c180b27646uL)), element?.ptr, out.ptr))
            out.value?.let { windows.ui.composition.Visual(it) }
        }
    
        fun getElementChildVisual(element: windows.ui.xaml.UIElement?): windows.ui.composition.Visual? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIElementCompositionPreviewStatics_7(factory("Windows.UI.Xaml.Hosting.ElementCompositionPreview", guidOf(0x8c92b38u, 0xec99u, 0x4c55u, 0xbc85a1c180b27646uL)), element?.ptr, out.ptr))
            out.value?.let { windows.ui.composition.Visual(it) }
        }
    
        fun setElementChildVisual(element: windows.ui.xaml.UIElement?, visual: windows.ui.composition.Visual?): Unit = memScoped {
            checkHresult(abiIElementCompositionPreviewStatics_8(factory("Windows.UI.Xaml.Hosting.ElementCompositionPreview", guidOf(0x8c92b38u, 0xec99u, 0x4c55u, 0xbc85a1c180b27646uL)), element?.ptr, visual?.ptr))
            Unit
        }
    
        fun getScrollViewerManipulationPropertySet(scrollViewer: windows.ui.xaml.controls.ScrollViewer?): windows.ui.composition.CompositionPropertySet? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIElementCompositionPreviewStatics_9(factory("Windows.UI.Xaml.Hosting.ElementCompositionPreview", guidOf(0x8c92b38u, 0xec99u, 0x4c55u, 0xbc85a1c180b27646uL)), scrollViewer?.ptr, out.ptr))
            out.value?.let { windows.ui.composition.CompositionPropertySet(it) }
        }
    
        fun setImplicitShowAnimation(element: windows.ui.xaml.UIElement?, animation: Inspectable?): Unit = memScoped {
            val q1 = animation?.let { query(it.ptr, guidOf(0x1c2c2999u, 0xe818u, 0x48d3u, 0xa6ddd78c82f8ace9uL)) }
            checkHresult(abiIElementCompositionPreviewStatics2_6(factory("Windows.UI.Xaml.Hosting.ElementCompositionPreview", guidOf(0x24148fbbu, 0x23d6u, 0x4f37u, 0xba0c0733e799722duL)), element?.ptr, q1))
            Unit
        }
    
        fun setImplicitHideAnimation(element: windows.ui.xaml.UIElement?, animation: Inspectable?): Unit = memScoped {
            val q1 = animation?.let { query(it.ptr, guidOf(0x1c2c2999u, 0xe818u, 0x48d3u, 0xa6ddd78c82f8ace9uL)) }
            checkHresult(abiIElementCompositionPreviewStatics2_7(factory("Windows.UI.Xaml.Hosting.ElementCompositionPreview", guidOf(0x24148fbbu, 0x23d6u, 0x4f37u, 0xba0c0733e799722duL)), element?.ptr, q1))
            Unit
        }
    
        fun setIsTranslationEnabled(element: windows.ui.xaml.UIElement?, value0: Boolean): Unit = memScoped {
            checkHresult(abiIElementCompositionPreviewStatics2_8(factory("Windows.UI.Xaml.Hosting.ElementCompositionPreview", guidOf(0x24148fbbu, 0x23d6u, 0x4f37u, 0xba0c0733e799722duL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        fun getPointerPositionPropertySet(targetElement: windows.ui.xaml.UIElement?): windows.ui.composition.CompositionPropertySet? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIElementCompositionPreviewStatics2_9(factory("Windows.UI.Xaml.Hosting.ElementCompositionPreview", guidOf(0x24148fbbu, 0x23d6u, 0x4f37u, 0xba0c0733e799722duL)), targetElement?.ptr, out.ptr))
            out.value?.let { windows.ui.composition.CompositionPropertySet(it) }
        }
    
    }
}

private fun abiIXamlUIPresenterHost_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IXamlUIPresenterHost(ptr: COpaquePointer) : Inspectable(ptr) {
    fun resolveFileResource(path: String): String = memScoped {
        val h0 = hstringOf(path)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlUIPresenterHost_6(ptr, h0, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaafb84cdu, 0x9f6du, 0x4f80u, 0xac2c0e6cb9f31659uL)
    }
}

private fun abiIXamlUIPresenterHost2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IXamlUIPresenterHost2(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getGenericXamlFilePath(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlUIPresenterHost2_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61595672u, 0x7ca4u, 0x4a21u, 0xb56a88f4812388cauL)
    }
}

private fun abiIXamlUIPresenterHost3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class IXamlUIPresenterHost3(ptr: COpaquePointer) : Inspectable(ptr) {
    fun resolveDictionaryResource(dictionary: windows.ui.xaml.ResourceDictionary?, dictionaryKey: Inspectable?, suggestedValue: Inspectable?): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlUIPresenterHost3_6(ptr, dictionary?.ptr, dictionaryKey?.ptr, suggestedValue?.ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb14292bfu, 0x7320u, 0x41bbu, 0x9f264d6fd34db45auL)
    }
}

private fun abiIWindowsXamlManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowsXamlManager(ptr: COpaquePointer) : Inspectable(ptr) {
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_30456(query(this@WindowsXamlManager.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56096c31u, 0x1aa0u, 0x5288u, 0x88186e74a2dcaff5uL)
        fun initializeForCurrentThread(): windows.ui.xaml.hosting.WindowsXamlManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWindowsXamlManagerStatics_6(factory("Windows.UI.Xaml.Hosting.WindowsXamlManager", guidOf(0x28258a12u, 0x7d82u, 0x505bu, 0xb210712b04a58882uL)), out.ptr))
            out.value?.let { windows.ui.xaml.hosting.WindowsXamlManager(it) }
        }
    
    }
}

object XamlSourceFocusNavigationReason {
    const val Programmatic: Int = 0
    const val Restore: Int = 1
    const val First: Int = 3
    const val Last: Int = 4
    const val Left: Int = 7
    const val Up: Int = 8
    const val Right: Int = 9
    const val Down: Int = 10
}

private fun abiIXamlSourceFocusNavigationRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlSourceFocusNavigationRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlSourceFocusNavigationRequestFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIXamlSourceFocusNavigationRequestFactory_7(self: COpaquePointer?, a0: Int, a1: Long, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class XamlSourceFocusNavigationRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(reason: Int) : this(newXamlSourceFocusNavigationRequest0(reason))
    constructor(reason: Int, hintRect: windows.foundation.Rect) : this(newXamlSourceFocusNavigationRequest1(reason, hintRect))
    val reason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIXamlSourceFocusNavigationRequest_6(ptr, out.ptr))
        out.value
    }
    val hintRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIXamlSourceFocusNavigationRequest_7(ptr, out))
        windows.foundation.Rect.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfbb93bb5u, 0x1496u, 0x5a80u, 0xac00e757359755e6uL)
    }
}

private fun newXamlSourceFocusNavigationRequest0(reason: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIXamlSourceFocusNavigationRequestFactory_6(factory("Windows.UI.Xaml.Hosting.XamlSourceFocusNavigationRequest", guidOf(0xe746ab8fu, 0xb4efu, 0x5390u, 0x97e5cc0a2779c574uL)), reason, out.ptr))
    out.value!!
}

private fun newXamlSourceFocusNavigationRequest1(reason: Int, hintRect: windows.foundation.Rect): COpaquePointer = memScoped {
    val s1 = allocArray<LongVar>(2)
    hintRect.write(s1)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIXamlSourceFocusNavigationRequestFactory_7(factory("Windows.UI.Xaml.Hosting.XamlSourceFocusNavigationRequest", guidOf(0xe746ab8fu, 0xb4efu, 0x5390u, 0x97e5cc0a2779c574uL)), reason, byValue(s1, 16L), out.ptr))
    out.value!!
}

private fun abiIXamlSourceFocusNavigationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlSourceFocusNavigationResultFactory_6(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class XamlSourceFocusNavigationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(focusMoved: Boolean) : this(newXamlSourceFocusNavigationResult0(focusMoved))
    val wasFocusMoved: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIXamlSourceFocusNavigationResult_6(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88d55a5fu, 0x9603u, 0x5d8fu, 0x9cc7d1c4070d9801uL)
    }
}

private fun newXamlSourceFocusNavigationResult0(focusMoved: Boolean): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIXamlSourceFocusNavigationResultFactory_6(factory("Windows.UI.Xaml.Hosting.XamlSourceFocusNavigationResult", guidOf(0x43bbadbfu, 0xf9e1u, 0x5527u, 0xb8c509339ff2ca76uL)), (if (focusMoved) 1 else 0).toUByte(), out.ptr))
    out.value!!
}

private fun abiIXamlUIPresenter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlUIPresenter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlUIPresenter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlUIPresenter_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlUIPresenter_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlUIPresenter_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlUIPresenter_12(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIXamlUIPresenter_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXamlUIPresenter_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXamlUIPresenterStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlUIPresenterStatics_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXamlUIPresenterStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlUIPresenterStatics_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class XamlUIPresenter(ptr: COpaquePointer) : Inspectable(ptr) {
    var rootElement: windows.ui.xaml.UIElement?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlUIPresenter_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.UIElement(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIXamlUIPresenter_7(ptr, value?.ptr))
        }
    var themeKey: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlUIPresenter_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIXamlUIPresenter_9(ptr, h0))
        }
    var themeResourcesXaml: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlUIPresenter_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIXamlUIPresenter_11(ptr, h0))
        }
    fun setSize(width: Int, height: Int): Unit = memScoped {
        checkHresult(abiIXamlUIPresenter_12(ptr, width, height))
        Unit
    }
    fun render(): Unit = memScoped {
        checkHresult(abiIXamlUIPresenter_13(ptr))
        Unit
    }
    fun present(): Unit = memScoped {
        checkHresult(abiIXamlUIPresenter_14(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa714944au, 0x1619u, 0x4fc6u, 0xb31b89512ef022a2uL)
        var completeTimelinesAutomatically: Boolean
            get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIXamlUIPresenterStatics_6(factory("Windows.UI.Xaml.Hosting.XamlUIPresenter", guidOf(0x71eaeac8u, 0x45e1u, 0x4192u, 0x85aa3a422edd23cfuL)), out.ptr))
            out.value.toInt() != 0
        }
            set(value) = memScoped {
                checkHresult(abiIXamlUIPresenterStatics_7(factory("Windows.UI.Xaml.Hosting.XamlUIPresenter", guidOf(0x71eaeac8u, 0x45e1u, 0x4192u, 0x85aa3a422edd23cfuL)), (if (value) 1 else 0).toUByte()))
            }
    
        fun setHost(host: Inspectable?): Unit = memScoped {
            val q0 = host?.let { query(it.ptr, guidOf(0xaafb84cdu, 0x9f6du, 0x4f80u, 0xac2c0e6cb9f31659uL)) }
            checkHresult(abiIXamlUIPresenterStatics_8(factory("Windows.UI.Xaml.Hosting.XamlUIPresenter", guidOf(0x71eaeac8u, 0x45e1u, 0x4192u, 0x85aa3a422edd23cfuL)), q0))
            Unit
        }
    
        fun notifyWindowSizeChanged(): Unit = memScoped {
            checkHresult(abiIXamlUIPresenterStatics_9(factory("Windows.UI.Xaml.Hosting.XamlUIPresenter", guidOf(0x71eaeac8u, 0x45e1u, 0x4192u, 0x85aa3a422edd23cfuL))))
            Unit
        }
    
    }
}

