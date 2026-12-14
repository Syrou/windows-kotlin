@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.viewmanagement

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAccessibilitySettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccessibilitySettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AccessibilitySettings(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.ViewManagement.AccessibilitySettings"))
    val highContrast: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAccessibilitySettings_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val highContrastScheme: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAccessibilitySettings_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun onHighContrastChanged(handler: (windows.ui.viewmanagement.AccessibilitySettings?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xf5917e6fu, 0x5abfu, 0x5e65u, 0xb5b41b9c8d94e788uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.viewmanagement.AccessibilitySettings(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe0e8147u, 0xc4c0u, 0x4562u, 0xb9621327b52ad5b9uL)
    }
}

private fun abiIActivationViewSwitcher_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIActivationViewSwitcher_7(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIActivationViewSwitcher_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class ActivationViewSwitcher(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun showAsStandaloneAsync(viewId: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIActivationViewSwitcher_6(ptr, viewId, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun showAsStandaloneAsync(viewId: Int, sizePreference: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIActivationViewSwitcher_7(ptr, viewId, sizePreference, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun isViewPresentedOnActivationVirtualDesktop(viewId: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIActivationViewSwitcher_8(ptr, viewId, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdca71bb6u, 0x7350u, 0x492bu, 0xaac7c8a13d7224aduL)
    }
}

private fun abiIApplicationView_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationView_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationView_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationView_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationView_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationView_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationView_12(self: COpaquePointer?, a0: UByte): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIApplicationView_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationView_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationView_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationView2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationView2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIApplicationView2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationView2_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIApplicationView2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationView3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationView3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationView3_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIApplicationView3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationView3_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationView3_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIApplicationView3_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIApplicationView3_13(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIApplicationView3_14(self: COpaquePointer?, a0: Long): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIApplicationView4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationView4_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIApplicationView4_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIApplicationView4_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIApplicationView4_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationView7_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationView7_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationView9_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_DisplayRegion: CValue<GUID> get() = guidOf(0x9460debbu, 0xa0d6u, 0x5ab8u, 0x84f59087f2a6bb67uL)

private fun abiIVectorView_1_6_23486(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_23487(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_DisplayRegion(ptr: COpaquePointer) : ComVector<windows.ui.windowmanagement.DisplayRegion?>(ptr) {
    override operator fun get(index: UInt): windows.ui.windowmanagement.DisplayRegion? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_23486(ptr, index, out.ptr))
        out.value?.let { windows.ui.windowmanagement.DisplayRegion(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_23487(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9460debbu, 0xa0d6u, 0x5ab8u, 0x84f59087f2a6bb67uL)
    }
}

private fun abiIApplicationView9_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewWithContext_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewInteropStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIApplicationViewStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewStatics2_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIApplicationViewStatics4_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIApplicationViewStatics4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewStatics3_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIApplicationViewStatics3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewStatics3_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIApplicationViewFullscreenStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ApplicationView(ptr: COpaquePointer) : Inspectable(ptr) {
    val orientation: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplicationView_6(ptr, out.ptr))
        out.value
    }
    val adjacentToLeftDisplayEdge: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIApplicationView_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val adjacentToRightDisplayEdge: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIApplicationView_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isFullScreen: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIApplicationView_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isOnLockScreen: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIApplicationView_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var isScreenCaptureEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIApplicationView_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIApplicationView_12(ptr, (if (value) 1 else 0).toUByte()))
        }
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationView_14(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIApplicationView_13(ptr, h0))
        }
    val id: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplicationView_15(ptr, out.ptr))
        out.value
    }
    fun onConsolidated(handler: (windows.ui.viewmanagement.ApplicationView?, windows.ui.viewmanagement.ApplicationViewConsolidatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0x463c606au, 0x8c82u, 0x5a29u, 0xa2bd040781f25348uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.viewmanagement.ApplicationView(it) }
            val p1 = lent(a1) { windows.ui.viewmanagement.ApplicationViewConsolidatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var suppressSystemOverlays: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIApplicationView2_6(query(this@ApplicationView.ptr, guidOf(0xe876b196u, 0xa545u, 0x40dcu, 0xb594450cba68cc00uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIApplicationView2_7(query(this@ApplicationView.ptr, guidOf(0xe876b196u, 0xa545u, 0x40dcu, 0xb594450cba68cc00uL)), (if (value) 1 else 0).toUByte()))
        }
    val visibleBounds: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIApplicationView2_8(query(this@ApplicationView.ptr, guidOf(0xe876b196u, 0xa545u, 0x40dcu, 0xb594450cba68cc00uL)), out))
        windows.foundation.Rect.read(out)
    }
    fun onVisibleBoundsChanged(handler: (windows.ui.viewmanagement.ApplicationView?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@ApplicationView.ptr, guidOf(0xe876b196u, 0xa545u, 0x40dcu, 0xb594450cba68cc00uL)), 9, 10, delegate2(guidOf(0xc1f983u, 0xc836u, 0x565cu, 0x8bbf7053055bdb4cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.viewmanagement.ApplicationView(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun setDesiredBoundsMode(boundsMode: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIApplicationView2_11(query(this@ApplicationView.ptr, guidOf(0xe876b196u, 0xa545u, 0x40dcu, 0xb594450cba68cc00uL)), boundsMode, out.ptr))
        out.value.toInt() != 0
    }
    val desiredBoundsMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplicationView2_12(query(this@ApplicationView.ptr, guidOf(0xe876b196u, 0xa545u, 0x40dcu, 0xb594450cba68cc00uL)), out.ptr))
        out.value
    }
    val titleBar: windows.ui.viewmanagement.ApplicationViewTitleBar? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationView3_6(query(this@ApplicationView.ptr, guidOf(0x903c9ce5u, 0x793au, 0x4fdfu, 0xa2b2af1ac21e3108uL)), out.ptr))
        out.value?.let { windows.ui.viewmanagement.ApplicationViewTitleBar(it) }
    }
    var fullScreenSystemOverlayMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplicationView3_7(query(this@ApplicationView.ptr, guidOf(0x903c9ce5u, 0x793au, 0x4fdfu, 0xa2b2af1ac21e3108uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIApplicationView3_8(query(this@ApplicationView.ptr, guidOf(0x903c9ce5u, 0x793au, 0x4fdfu, 0xa2b2af1ac21e3108uL)), value))
        }
    val isFullScreenMode: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIApplicationView3_9(query(this@ApplicationView.ptr, guidOf(0x903c9ce5u, 0x793au, 0x4fdfu, 0xa2b2af1ac21e3108uL)), out.ptr))
        out.value.toInt() != 0
    }
    fun tryEnterFullScreenMode(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIApplicationView3_10(query(this@ApplicationView.ptr, guidOf(0x903c9ce5u, 0x793au, 0x4fdfu, 0xa2b2af1ac21e3108uL)), out.ptr))
        out.value.toInt() != 0
    }
    fun exitFullScreenMode(): Unit = memScoped {
        checkHresult(abiIApplicationView3_11(query(this@ApplicationView.ptr, guidOf(0x903c9ce5u, 0x793au, 0x4fdfu, 0xa2b2af1ac21e3108uL))))
        Unit
    }
    fun showStandardSystemOverlays(): Unit = memScoped {
        checkHresult(abiIApplicationView3_12(query(this@ApplicationView.ptr, guidOf(0x903c9ce5u, 0x793au, 0x4fdfu, 0xa2b2af1ac21e3108uL))))
        Unit
    }
    fun tryResizeView(value0: windows.foundation.Size): Boolean = memScoped {
        val s0 = allocArray<LongVar>(1)
        value0.write(s0)
        val out = alloc<UByteVar>()
        checkHresult(abiIApplicationView3_13(query(this@ApplicationView.ptr, guidOf(0x903c9ce5u, 0x793au, 0x4fdfu, 0xa2b2af1ac21e3108uL)), byValue(s0, 8L), out.ptr))
        out.value.toInt() != 0
    }
    fun setPreferredMinSize(minSize: windows.foundation.Size): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        minSize.write(s0)
        checkHresult(abiIApplicationView3_14(query(this@ApplicationView.ptr, guidOf(0x903c9ce5u, 0x793au, 0x4fdfu, 0xa2b2af1ac21e3108uL)), byValue(s0, 8L)))
        Unit
    }
    val viewMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplicationView4_6(query(this@ApplicationView.ptr, guidOf(0x15e5cbecu, 0x9e0fu, 0x46b5u, 0xbc3f9bf653e74b5euL)), out.ptr))
        out.value
    }
    fun isViewModeSupported(viewMode: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIApplicationView4_7(query(this@ApplicationView.ptr, guidOf(0x15e5cbecu, 0x9e0fu, 0x46b5u, 0xbc3f9bf653e74b5euL)), viewMode, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun tryEnterViewModeAsync(viewMode: Int): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIApplicationView4_8(query(this@ApplicationView.ptr, guidOf(0x15e5cbecu, 0x9e0fu, 0x46b5u, 0xbc3f9bf653e74b5euL)), viewMode, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryEnterViewModeAsync(viewMode: Int, viewModePreferences: windows.ui.viewmanagement.ViewModePreferences?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIApplicationView4_9(query(this@ApplicationView.ptr, guidOf(0x15e5cbecu, 0x9e0fu, 0x46b5u, 0xbc3f9bf653e74b5euL)), viewMode, viewModePreferences?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryConsolidateAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIApplicationView4_10(query(this@ApplicationView.ptr, guidOf(0x15e5cbecu, 0x9e0fu, 0x46b5u, 0xbc3f9bf653e74b5euL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    var persistedStateId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationView7_6(query(this@ApplicationView.ptr, guidOf(0xa0369647u, 0x5fafu, 0x5aa6u, 0x9c38befbb12a071euL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIApplicationView7_7(query(this@ApplicationView.ptr, guidOf(0xa0369647u, 0x5fafu, 0x5aa6u, 0x9c38befbb12a071euL)), h0))
        }
    val windowingEnvironment: windows.ui.windowmanagement.WindowingEnvironment? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationView9_6(query(this@ApplicationView.ptr, guidOf(0x9c6516f9u, 0x21au, 0x5f01u, 0x93e59bdad2647574uL)), out.ptr))
        out.value?.let { windows.ui.windowmanagement.WindowingEnvironment(it) }
    }
    fun getDisplayRegions(): windows.ui.viewmanagement.IVectorView_DisplayRegion? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationView9_7(query(this@ApplicationView.ptr, guidOf(0x9c6516f9u, 0x21au, 0x5f01u, 0x93e59bdad2647574uL)), out.ptr))
        out.value?.let { windows.ui.viewmanagement.IVectorView_DisplayRegion(it) }
    }
    val uIContext: windows.ui.UIContext? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationViewWithContext_6(query(this@ApplicationView.ptr, guidOf(0xbd55d512u, 0x9dc1u, 0x44fcu, 0x8501666625df60dcuL)), out.ptr))
        out.value?.let { windows.ui.UIContext(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd222d519u, 0x4361u, 0x451eu, 0x96c460f4f9742db0uL)
        fun getApplicationViewIdForWindow(window: Inspectable?): Int = memScoped {
            val q0 = window?.let { query(it.ptr, guidOf(0x79b9d5f2u, 0x879eu, 0x4b89u, 0xb79879e47598030cuL)) }
            val out = alloc<IntVar>()
            checkHresult(abiIApplicationViewInteropStatics_6(factory("Windows.UI.ViewManagement.ApplicationView", guidOf(0xc446fb5du, 0x4793u, 0x4896u, 0xa8e2be57a8bb0f50uL)), q0, out.ptr))
            out.value
        }
    
        fun getForCurrentView(): windows.ui.viewmanagement.ApplicationView? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIApplicationViewStatics2_6(factory("Windows.UI.ViewManagement.ApplicationView", guidOf(0xaf338ae5u, 0xcf64u, 0x423cu, 0x85e5f3e72448fb23uL)), out.ptr))
            out.value?.let { windows.ui.viewmanagement.ApplicationView(it) }
        }
    
        var terminateAppOnFinalViewClose: Boolean
            get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIApplicationViewStatics2_7(factory("Windows.UI.ViewManagement.ApplicationView", guidOf(0xaf338ae5u, 0xcf64u, 0x423cu, 0x85e5f3e72448fb23uL)), out.ptr))
            out.value.toInt() != 0
        }
            set(value) = memScoped {
                checkHresult(abiIApplicationViewStatics2_8(factory("Windows.UI.ViewManagement.ApplicationView", guidOf(0xaf338ae5u, 0xcf64u, 0x423cu, 0x85e5f3e72448fb23uL)), (if (value) 1 else 0).toUByte()))
            }
    
        fun clearAllPersistedState(): Unit = memScoped {
            checkHresult(abiIApplicationViewStatics4_6(factory("Windows.UI.ViewManagement.ApplicationView", guidOf(0x8fd8d33u, 0x2611u, 0x5336u, 0xa315d98e6366c9dbuL))))
            Unit
        }
    
        fun clearPersistedState(key: String): Unit = memScoped {
            val h0 = hstringOf(key)
            checkHresult(abiIApplicationViewStatics4_7(factory("Windows.UI.ViewManagement.ApplicationView", guidOf(0x8fd8d33u, 0x2611u, 0x5336u, 0xa315d98e6366c9dbuL)), h0))
            Unit
        }
    
        var preferredLaunchWindowingMode: Int
            get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIApplicationViewStatics3_6(factory("Windows.UI.ViewManagement.ApplicationView", guidOf(0xa28d7594u, 0x8c41u, 0x4e13u, 0x97195164796fe4c7uL)), out.ptr))
            out.value
        }
            set(value) = memScoped {
                checkHresult(abiIApplicationViewStatics3_7(factory("Windows.UI.ViewManagement.ApplicationView", guidOf(0xa28d7594u, 0x8c41u, 0x4e13u, 0x97195164796fe4c7uL)), value))
            }
    
        var preferredLaunchViewSize: windows.foundation.Size
            get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIApplicationViewStatics3_8(factory("Windows.UI.ViewManagement.ApplicationView", guidOf(0xa28d7594u, 0x8c41u, 0x4e13u, 0x97195164796fe4c7uL)), out))
            windows.foundation.Size.read(out)
        }
            set(value) = memScoped {
                val s0 = allocArray<LongVar>(1)
                value.write(s0)
                checkHresult(abiIApplicationViewStatics3_9(factory("Windows.UI.ViewManagement.ApplicationView", guidOf(0xa28d7594u, 0x8c41u, 0x4e13u, 0x97195164796fe4c7uL)), byValue(s0, 8L)))
            }
    
        fun tryUnsnapToFullscreen(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIApplicationViewFullscreenStatics_6(factory("Windows.UI.ViewManagement.ApplicationView", guidOf(0xbc792ebdu, 0x64feu, 0x4b65u, 0xa0c0901ce2b68636uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        val value: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIApplicationViewStatics_6(factory("Windows.UI.ViewManagement.ApplicationView", guidOf(0x10a6306u, 0xc433u, 0x44e5u, 0xa9f2bd84d4030a95uL)), out.ptr))
            out.value
        }
    
        fun tryUnsnap(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIApplicationViewStatics_7(factory("Windows.UI.ViewManagement.ApplicationView", guidOf(0x10a6306u, 0xc433u, 0x44e5u, 0xa9f2bd84d4030a95uL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

object ApplicationViewBoundsMode {
    const val UseVisible: Int = 0
    const val UseCoreWindow: Int = 1
}

private fun abiIApplicationViewConsolidatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewConsolidatedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ApplicationViewConsolidatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val isUserInitiated: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIApplicationViewConsolidatedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isAppInitiated: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIApplicationViewConsolidatedEventArgs2_6(query(this@ApplicationViewConsolidatedEventArgs.ptr, guidOf(0x1c199eccu, 0x6dc1u, 0x40f4u, 0xafee07d9ea296430uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x514449ecu, 0x7ea2u, 0x4de7u, 0xa6a67dfbaaebb6fbuL)
    }
}

object ApplicationViewMode {
    const val Default: Int = 0
    const val CompactOverlay: Int = 1
}

object ApplicationViewOrientation {
    const val Landscape: Int = 0
    const val Portrait: Int = 1
}

private fun abiIApplicationViewScalingStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewScalingStatics_7(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class ApplicationViewScaling(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d0ddc23u, 0x23f3u, 0x4b2du, 0x84fe74bf37b48b66uL)
        val disableLayoutScaling: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIApplicationViewScalingStatics_6(factory("Windows.UI.ViewManagement.ApplicationViewScaling", guidOf(0xb08fecf0u, 0xb946u, 0x45c8u, 0xa5e371f5aa78f861uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun trySetDisableLayoutScaling(disableLayoutScaling: Boolean): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIApplicationViewScalingStatics_7(factory("Windows.UI.ViewManagement.ApplicationViewScaling", guidOf(0xb08fecf0u, 0xb946u, 0x45c8u, 0xa5e371f5aa78f861uL)), (if (disableLayoutScaling) 1 else 0).toUByte(), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

object ApplicationViewState {
    const val FullScreenLandscape: Int = 0
    const val Filled: Int = 1
    const val Snapped: Int = 2
    const val FullScreenPortrait: Int = 3
}

private fun abiIApplicationViewSwitcherStatics2_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIApplicationViewSwitcherStatics_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIApplicationViewSwitcherStatics_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIApplicationViewSwitcherStatics_8(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIApplicationViewSwitcherStatics_9(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, address(a4))

private fun abiIApplicationViewSwitcherStatics_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIApplicationViewSwitcherStatics_11(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIApplicationViewSwitcherStatics_12(self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3))

private fun abiIApplicationViewSwitcherStatics_13(self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3))

private fun abiIApplicationViewSwitcherStatics3_6(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIApplicationViewSwitcherStatics3_7(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

class ApplicationViewSwitcher(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun disableSystemViewActivationPolicy(): Unit = memScoped {
            checkHresult(abiIApplicationViewSwitcherStatics2_6(factory("Windows.UI.ViewManagement.ApplicationViewSwitcher", guidOf(0x60e995cdu, 0x4fc2u, 0x48c4u, 0xb8e3395f2b9f0fc1uL))))
            Unit
        }
    
        fun disableShowingMainViewOnActivation(): Unit = memScoped {
            checkHresult(abiIApplicationViewSwitcherStatics_6(factory("Windows.UI.ViewManagement.ApplicationViewSwitcher", guidOf(0x975f2f1eu, 0xe656u, 0x4c5eu, 0xa0a1717c6ffa7d64uL))))
            Unit
        }
    
        suspend fun tryShowAsStandaloneAsync(viewId: Int): Boolean {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIApplicationViewSwitcherStatics_7(factory("Windows.UI.ViewManagement.ApplicationViewSwitcher", guidOf(0x975f2f1eu, 0xe656u, 0x4c5eu, 0xa0a1717c6ffa7d64uL)), viewId, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
                memScoped {
                    val out = alloc<UByteVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value.toInt() != 0
                }
            }
        }
    
        suspend fun tryShowAsStandaloneAsync(viewId: Int, sizePreference: Int): Boolean {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIApplicationViewSwitcherStatics_8(factory("Windows.UI.ViewManagement.ApplicationViewSwitcher", guidOf(0x975f2f1eu, 0xe656u, 0x4c5eu, 0xa0a1717c6ffa7d64uL)), viewId, sizePreference, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
                memScoped {
                    val out = alloc<UByteVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value.toInt() != 0
                }
            }
        }
    
        suspend fun tryShowAsStandaloneAsync(viewId: Int, sizePreference: Int, anchorViewId: Int, anchorSizePreference: Int): Boolean {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIApplicationViewSwitcherStatics_9(factory("Windows.UI.ViewManagement.ApplicationViewSwitcher", guidOf(0x975f2f1eu, 0xe656u, 0x4c5eu, 0xa0a1717c6ffa7d64uL)), viewId, sizePreference, anchorViewId, anchorSizePreference, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
                memScoped {
                    val out = alloc<UByteVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value.toInt() != 0
                }
            }
        }
    
        suspend fun switchAsync(viewId: Int): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIApplicationViewSwitcherStatics_10(factory("Windows.UI.ViewManagement.ApplicationViewSwitcher", guidOf(0x975f2f1eu, 0xe656u, 0x4c5eu, 0xa0a1717c6ffa7d64uL)), viewId, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun switchAsync(toViewId: Int, fromViewId: Int): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIApplicationViewSwitcherStatics_11(factory("Windows.UI.ViewManagement.ApplicationViewSwitcher", guidOf(0x975f2f1eu, 0xe656u, 0x4c5eu, 0xa0a1717c6ffa7d64uL)), toViewId, fromViewId, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun switchAsync(toViewId: Int, fromViewId: Int, options: UInt): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIApplicationViewSwitcherStatics_12(factory("Windows.UI.ViewManagement.ApplicationViewSwitcher", guidOf(0x975f2f1eu, 0xe656u, 0x4c5eu, 0xa0a1717c6ffa7d64uL)), toViewId, fromViewId, options, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun prepareForCustomAnimatedSwitchAsync(toViewId: Int, fromViewId: Int, options: UInt): Boolean {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIApplicationViewSwitcherStatics_13(factory("Windows.UI.ViewManagement.ApplicationViewSwitcher", guidOf(0x975f2f1eu, 0xe656u, 0x4c5eu, 0xa0a1717c6ffa7d64uL)), toViewId, fromViewId, options, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
                memScoped {
                    val out = alloc<UByteVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value.toInt() != 0
                }
            }
        }
    
        suspend fun tryShowAsViewModeAsync(viewId: Int, viewMode: Int): Boolean {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIApplicationViewSwitcherStatics3_6(factory("Windows.UI.ViewManagement.ApplicationViewSwitcher", guidOf(0x92059420u, 0x80a7u, 0x486du, 0xb21fc7a4a242a383uL)), viewId, viewMode, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
                memScoped {
                    val out = alloc<UByteVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value.toInt() != 0
                }
            }
        }
    
        suspend fun tryShowAsViewModeAsync(viewId: Int, viewMode: Int, viewModePreferences: windows.ui.viewmanagement.ViewModePreferences?): Boolean {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIApplicationViewSwitcherStatics3_7(factory("Windows.UI.ViewManagement.ApplicationViewSwitcher", guidOf(0x92059420u, 0x80a7u, 0x486du, 0xb21fc7a4a242a383uL)), viewId, viewMode, viewModePreferences?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
                memScoped {
                    val out = alloc<UByteVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value.toInt() != 0
                }
            }
        }
    
    }
}

object ApplicationViewSwitchingOptions {
    const val Default: Int = 0
    const val SkipAnimation: Int = 1
    const val ConsolidateViews: Int = 2
}

val IID_IReference_Color: CValue<GUID> get() = guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)

private fun abiIReference_1_6_23518(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Color(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.ui.Color get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_23518(ptr, out))
        windows.ui.Color.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)
    }
}

private fun abiIApplicationViewTitleBar_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewTitleBar_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewTitleBar_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewTitleBar_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewTitleBar_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewTitleBar_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewTitleBar_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewTitleBar_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewTitleBar_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewTitleBar_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewTitleBar_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewTitleBar_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewTitleBar_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewTitleBar_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewTitleBar_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewTitleBar_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewTitleBar_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewTitleBar_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewTitleBar_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewTitleBar_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewTitleBar_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewTitleBar_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewTitleBar_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewTitleBar_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ApplicationViewTitleBar(ptr: COpaquePointer) : Inspectable(ptr) {
    var foregroundColor: windows.ui.viewmanagement.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationViewTitleBar_7(ptr, out.ptr))
        out.value?.let { windows.ui.viewmanagement.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIApplicationViewTitleBar_6(ptr, q0))
        }
    var backgroundColor: windows.ui.viewmanagement.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationViewTitleBar_9(ptr, out.ptr))
        out.value?.let { windows.ui.viewmanagement.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIApplicationViewTitleBar_8(ptr, q0))
        }
    var buttonForegroundColor: windows.ui.viewmanagement.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationViewTitleBar_11(ptr, out.ptr))
        out.value?.let { windows.ui.viewmanagement.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIApplicationViewTitleBar_10(ptr, q0))
        }
    var buttonBackgroundColor: windows.ui.viewmanagement.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationViewTitleBar_13(ptr, out.ptr))
        out.value?.let { windows.ui.viewmanagement.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIApplicationViewTitleBar_12(ptr, q0))
        }
    var buttonHoverForegroundColor: windows.ui.viewmanagement.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationViewTitleBar_15(ptr, out.ptr))
        out.value?.let { windows.ui.viewmanagement.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIApplicationViewTitleBar_14(ptr, q0))
        }
    var buttonHoverBackgroundColor: windows.ui.viewmanagement.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationViewTitleBar_17(ptr, out.ptr))
        out.value?.let { windows.ui.viewmanagement.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIApplicationViewTitleBar_16(ptr, q0))
        }
    var buttonPressedForegroundColor: windows.ui.viewmanagement.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationViewTitleBar_19(ptr, out.ptr))
        out.value?.let { windows.ui.viewmanagement.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIApplicationViewTitleBar_18(ptr, q0))
        }
    var buttonPressedBackgroundColor: windows.ui.viewmanagement.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationViewTitleBar_21(ptr, out.ptr))
        out.value?.let { windows.ui.viewmanagement.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIApplicationViewTitleBar_20(ptr, q0))
        }
    var inactiveForegroundColor: windows.ui.viewmanagement.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationViewTitleBar_23(ptr, out.ptr))
        out.value?.let { windows.ui.viewmanagement.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIApplicationViewTitleBar_22(ptr, q0))
        }
    var inactiveBackgroundColor: windows.ui.viewmanagement.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationViewTitleBar_25(ptr, out.ptr))
        out.value?.let { windows.ui.viewmanagement.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIApplicationViewTitleBar_24(ptr, q0))
        }
    var buttonInactiveForegroundColor: windows.ui.viewmanagement.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationViewTitleBar_27(ptr, out.ptr))
        out.value?.let { windows.ui.viewmanagement.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIApplicationViewTitleBar_26(ptr, q0))
        }
    var buttonInactiveBackgroundColor: windows.ui.viewmanagement.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationViewTitleBar_29(ptr, out.ptr))
        out.value?.let { windows.ui.viewmanagement.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIApplicationViewTitleBar_28(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x924ac0u, 0x932bu, 0x4a6bu, 0x9c4bdc38c82478ceuL)
    }
}

private fun abiIApplicationViewTransferContext_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewTransferContext_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIApplicationViewTransferContextStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ApplicationViewTransferContext(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.ViewManagement.ApplicationViewTransferContext"))
    var viewId: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplicationViewTransferContext_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIApplicationViewTransferContext_7(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8574bc63u, 0x3c17u, 0x408eu, 0x94088a1a9ea81bfauL)
        val dataPackageFormatId: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIApplicationViewTransferContextStatics_6(factory("Windows.UI.ViewManagement.ApplicationViewTransferContext", guidOf(0x15a89d92u, 0xdd79u, 0x4b0bu, 0xbc47d5f195f14661uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

object ApplicationViewWindowingMode {
    const val Auto: Int = 0
    const val PreferredLaunchViewSize: Int = 1
    const val FullScreen: Int = 2
    const val CompactOverlay: Int = 3
    const val Maximized: Int = 4
}

object FullScreenSystemOverlayMode {
    const val Standard: Int = 0
    const val Minimal: Int = 1
}

object HandPreference {
    const val LeftHanded: Int = 0
    const val RightHanded: Int = 1
}

private fun abiIInputPane_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInputPane2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInputPane2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInputPaneControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInputPaneControl_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInputPaneStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInputPaneStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class InputPane(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onShowing(handler: (windows.ui.viewmanagement.InputPane?, windows.ui.viewmanagement.InputPaneVisibilityEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xb813d684u, 0xd953u, 0x5a8au, 0x9b3078b79fb9147buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.viewmanagement.InputPane(it) }
            val p1 = lent(a1) { windows.ui.viewmanagement.InputPaneVisibilityEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onHiding(handler: (windows.ui.viewmanagement.InputPane?, windows.ui.viewmanagement.InputPaneVisibilityEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xb813d684u, 0xd953u, 0x5a8au, 0x9b3078b79fb9147buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.viewmanagement.InputPane(it) }
            val p1 = lent(a1) { windows.ui.viewmanagement.InputPaneVisibilityEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val occludedRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInputPane_10(ptr, out))
        windows.foundation.Rect.read(out)
    }
    fun tryShow(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInputPane2_6(query(this@InputPane.ptr, guidOf(0x8a6b3f26u, 0x7090u, 0x4793u, 0x944cc3f2cde26276uL)), out.ptr))
        out.value.toInt() != 0
    }
    fun tryHide(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInputPane2_7(query(this@InputPane.ptr, guidOf(0x8a6b3f26u, 0x7090u, 0x4793u, 0x944cc3f2cde26276uL)), out.ptr))
        out.value.toInt() != 0
    }
    var visible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInputPaneControl_6(query(this@InputPane.ptr, guidOf(0x88bb24fu, 0x962fu, 0x489du, 0xaa6ec6be1a0a6e52uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIInputPaneControl_7(query(this@InputPane.ptr, guidOf(0x88bb24fu, 0x962fu, 0x489du, 0xaa6ec6be1a0a6e52uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x640ada70u, 0x6f3u, 0x4c87u, 0xa6789829c9127c28uL)
        fun getForCurrentView(): windows.ui.viewmanagement.InputPane? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInputPaneStatics_6(factory("Windows.UI.ViewManagement.InputPane", guidOf(0x95f4af3au, 0xef47u, 0x424au, 0x9741fd2815eba2bduL)), out.ptr))
            out.value?.let { windows.ui.viewmanagement.InputPane(it) }
        }
    
        fun getForUIContext(context: windows.ui.UIContext?): windows.ui.viewmanagement.InputPane? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInputPaneStatics2_6(factory("Windows.UI.ViewManagement.InputPane", guidOf(0x1b63529bu, 0xd9ecu, 0x4531u, 0x844571bab9fb828euL)), context?.ptr, out.ptr))
            out.value?.let { windows.ui.viewmanagement.InputPane(it) }
        }
    
    }
}

private fun abiIInputPaneVisibilityEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInputPaneVisibilityEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInputPaneVisibilityEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class InputPaneVisibilityEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val occludedRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInputPaneVisibilityEventArgs_6(ptr, out))
        windows.foundation.Rect.read(out)
    }
    var ensuredFocusedElementInView: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInputPaneVisibilityEventArgs_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIInputPaneVisibilityEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd243e016u, 0xd907u, 0x4fccu, 0xbb8df77baa5028f1uL)
    }
}

private fun abiIProjectionManagerStatics_6(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIProjectionManagerStatics_7(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIProjectionManagerStatics_8(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIProjectionManagerStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProjectionManagerStatics2_6(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

private fun abiIProjectionManagerStatics2_7(self: COpaquePointer?, a0: Int, a1: Int, a2: Long, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiIProjectionManagerStatics2_8(self: COpaquePointer?, a0: Int, a1: Int, a2: Long, a3: Int, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, address(a4))

private fun abiIProjectionManagerStatics2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProjectionManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun startProjectingAsync(projectionViewId: Int, anchorViewId: Int): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIProjectionManagerStatics_6(factory("Windows.UI.ViewManagement.ProjectionManager", guidOf(0xb65f913du, 0xe2f0u, 0x4ffdu, 0xba9534241647e45cuL)), projectionViewId, anchorViewId, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun swapDisplaysForViewsAsync(projectionViewId: Int, anchorViewId: Int): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIProjectionManagerStatics_7(factory("Windows.UI.ViewManagement.ProjectionManager", guidOf(0xb65f913du, 0xe2f0u, 0x4ffdu, 0xba9534241647e45cuL)), projectionViewId, anchorViewId, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun stopProjectingAsync(projectionViewId: Int, anchorViewId: Int): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIProjectionManagerStatics_8(factory("Windows.UI.ViewManagement.ProjectionManager", guidOf(0xb65f913du, 0xe2f0u, 0x4ffdu, 0xba9534241647e45cuL)), projectionViewId, anchorViewId, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        val projectionDisplayAvailable: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIProjectionManagerStatics_9(factory("Windows.UI.ViewManagement.ProjectionManager", guidOf(0xb65f913du, 0xe2f0u, 0x4ffdu, 0xba9534241647e45cuL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun onProjectionDisplayAvailableChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.UI.ViewManagement.ProjectionManager", guidOf(0xb65f913du, 0xe2f0u, 0x4ffdu, 0xba9534241647e45cuL)), 10, 11, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        suspend fun startProjectingAsync(projectionViewId: Int, anchorViewId: Int, displayDeviceInfo: windows.devices.enumeration.DeviceInformation?): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIProjectionManagerStatics2_6(factory("Windows.UI.ViewManagement.ProjectionManager", guidOf(0xf33d2f43u, 0x2749u, 0x4cdeu, 0xb977c0c41e7415d1uL)), projectionViewId, anchorViewId, displayDeviceInfo?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun requestStartProjectingAsync(projectionViewId: Int, anchorViewId: Int, selection: windows.foundation.Rect): Boolean {
            val operation = memScoped {
                val s2 = allocArray<LongVar>(2)
                selection.write(s2)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIProjectionManagerStatics2_7(factory("Windows.UI.ViewManagement.ProjectionManager", guidOf(0xf33d2f43u, 0x2749u, 0x4cdeu, 0xb977c0c41e7415d1uL)), projectionViewId, anchorViewId, byValue(s2, 16L), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
                memScoped {
                    val out = alloc<UByteVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value.toInt() != 0
                }
            }
        }
    
        suspend fun requestStartProjectingAsync(projectionViewId: Int, anchorViewId: Int, selection: windows.foundation.Rect, prefferedPlacement: Int): Boolean {
            val operation = memScoped {
                val s2 = allocArray<LongVar>(2)
                selection.write(s2)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIProjectionManagerStatics2_8(factory("Windows.UI.ViewManagement.ProjectionManager", guidOf(0xf33d2f43u, 0x2749u, 0x4cdeu, 0xb977c0c41e7415d1uL)), projectionViewId, anchorViewId, byValue(s2, 16L), prefferedPlacement, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
                memScoped {
                    val out = alloc<UByteVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value.toInt() != 0
                }
            }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIProjectionManagerStatics2_9(factory("Windows.UI.ViewManagement.ProjectionManager", guidOf(0xf33d2f43u, 0x2749u, 0x4cdeu, 0xb977c0c41e7415d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

object ScreenCaptureDisabledBehavior {
    const val DrawAsBlack: Int = 0
    const val ExcludeFromCapture: Int = 1
}

object UIColorType {
    const val Background: Int = 0
    const val Foreground: Int = 1
    const val AccentDark3: Int = 2
    const val AccentDark2: Int = 3
    const val AccentDark1: Int = 4
    const val Accent: Int = 5
    const val AccentLight1: Int = 6
    const val AccentLight2: Int = 7
    const val AccentLight3: Int = 8
    const val Complement: Int = 9
}

object UIElementType {
    const val ActiveCaption: Int = 0
    const val Background: Int = 1
    const val ButtonFace: Int = 2
    const val ButtonText: Int = 3
    const val CaptionText: Int = 4
    const val GrayText: Int = 5
    const val Highlight: Int = 6
    const val HighlightText: Int = 7
    const val Hotlight: Int = 8
    const val InactiveCaption: Int = 9
    const val InactiveCaptionText: Int = 10
    const val Window: Int = 11
    const val WindowText: Int = 12
    const val AccentColor: Int = 1000
    const val TextHigh: Int = 1001
    const val TextMedium: Int = 1002
    const val TextLow: Int = 1003
    const val TextContrastWithHigh: Int = 1004
    const val NonTextHigh: Int = 1005
    const val NonTextMediumHigh: Int = 1006
    const val NonTextMedium: Int = 1007
    const val NonTextMediumLow: Int = 1008
    const val NonTextLow: Int = 1009
    const val PageBackground: Int = 1010
    const val PopupBackground: Int = 1011
    const val OverlayOutsidePopup: Int = 1012
}

private fun abiIUISettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUISettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUISettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUISettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUISettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUISettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUISettings_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUISettings_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUISettings_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUISettings_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUISettings_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUISettings_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUISettings_18(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUISettings2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUISettings3_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUISettings4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUISettings5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UISettings(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.ViewManagement.UISettings"))
    val handPreference: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUISettings_6(ptr, out.ptr))
        out.value
    }
    val cursorSize: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIUISettings_7(ptr, out))
        windows.foundation.Size.read(out)
    }
    val scrollBarSize: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIUISettings_8(ptr, out))
        windows.foundation.Size.read(out)
    }
    val scrollBarArrowSize: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIUISettings_9(ptr, out))
        windows.foundation.Size.read(out)
    }
    val scrollBarThumbBoxSize: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIUISettings_10(ptr, out))
        windows.foundation.Size.read(out)
    }
    val messageDuration: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUISettings_11(ptr, out.ptr))
        out.value
    }
    val animationsEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUISettings_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val caretBrowsingEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUISettings_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val caretBlinkRate: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUISettings_14(ptr, out.ptr))
        out.value
    }
    val caretWidth: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUISettings_15(ptr, out.ptr))
        out.value
    }
    val doubleClickTime: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUISettings_16(ptr, out.ptr))
        out.value
    }
    val mouseHoverTime: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUISettings_17(ptr, out.ptr))
        out.value
    }
    fun uIElementColor(desiredElement: Int): windows.ui.Color = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIUISettings_18(ptr, desiredElement, out))
        windows.ui.Color.read(out)
    }
    val textScaleFactor: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIUISettings2_6(query(this@UISettings.ptr, guidOf(0xbad82401u, 0x2721u, 0x44f9u, 0xbb912bb228be442fuL)), out.ptr))
        out.value
    }
    fun onTextScaleFactorChanged(handler: (windows.ui.viewmanagement.UISettings?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@UISettings.ptr, guidOf(0xbad82401u, 0x2721u, 0x44f9u, 0xbb912bb228be442fuL)), 7, 8, delegate2(guidOf(0x2dbdba9du, 0x20dau, 0x519du, 0x907809f835bc5bc7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.viewmanagement.UISettings(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun getColorValue(desiredColor: Int): windows.ui.Color = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIUISettings3_6(query(this@UISettings.ptr, guidOf(0x3021be4u, 0x5254u, 0x4781u, 0x81945168f7d06d7buL)), desiredColor, out))
        windows.ui.Color.read(out)
    }
    fun onColorValuesChanged(handler: (windows.ui.viewmanagement.UISettings?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@UISettings.ptr, guidOf(0x3021be4u, 0x5254u, 0x4781u, 0x81945168f7d06d7buL)), 7, 8, delegate2(guidOf(0x2dbdba9du, 0x20dau, 0x519du, 0x907809f835bc5bc7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.viewmanagement.UISettings(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val advancedEffectsEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUISettings4_6(query(this@UISettings.ptr, guidOf(0x52bb3002u, 0x919bu, 0x4d6bu, 0x9b788dd66ff4b93buL)), out.ptr))
        out.value.toInt() != 0
    }
    fun onAdvancedEffectsEnabledChanged(handler: (windows.ui.viewmanagement.UISettings?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@UISettings.ptr, guidOf(0x52bb3002u, 0x919bu, 0x4d6bu, 0x9b788dd66ff4b93buL)), 7, 8, delegate2(guidOf(0x2dbdba9du, 0x20dau, 0x519du, 0x907809f835bc5bc7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.viewmanagement.UISettings(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val autoHideScrollBars: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUISettings5_6(query(this@UISettings.ptr, guidOf(0x5349d588u, 0xcb5u, 0x5f05u, 0xbd34706b3231f0bduL)), out.ptr))
        out.value.toInt() != 0
    }
    fun onAutoHideScrollBarsChanged(handler: (windows.ui.viewmanagement.UISettings?, windows.ui.viewmanagement.UISettingsAutoHideScrollBarsChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@UISettings.ptr, guidOf(0x5349d588u, 0xcb5u, 0x5f05u, 0xbd34706b3231f0bduL)), 7, 8, delegate2(guidOf(0x808aef30u, 0x2660u, 0x51b0u, 0x9c11f75dd42006b4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.viewmanagement.UISettings(it) }
            val p1 = lent(a1) { windows.ui.viewmanagement.UISettingsAutoHideScrollBarsChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onAnimationsEnabledChanged(handler: (windows.ui.viewmanagement.UISettings?, windows.ui.viewmanagement.UISettingsAnimationsEnabledChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@UISettings.ptr, guidOf(0xaef19bd7u, 0xfe31u, 0x5a04u, 0xada4469aaec6dfa9uL)), 6, 7, delegate2(guidOf(0xdeff0f90u, 0x59e1u, 0x5859u, 0xa2453d275081c2aduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.viewmanagement.UISettings(it) }
            val p1 = lent(a1) { windows.ui.viewmanagement.UISettingsAnimationsEnabledChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onMessageDurationChanged(handler: (windows.ui.viewmanagement.UISettings?, windows.ui.viewmanagement.UISettingsMessageDurationChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@UISettings.ptr, guidOf(0xaef19bd7u, 0xfe31u, 0x5a04u, 0xada4469aaec6dfa9uL)), 8, 9, delegate2(guidOf(0xec807b08u, 0x1ac6u, 0x5b37u, 0x9af71aaf1c93577euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.viewmanagement.UISettings(it) }
            val p1 = lent(a1) { windows.ui.viewmanagement.UISettingsMessageDurationChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85361600u, 0x1c63u, 0x4627u, 0xbcb13a89e0bc9c55uL)
    }
}

class UISettingsAnimationsEnabledChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc7b4b3du, 0x2ea1u, 0x533eu, 0x894d415bc5243c29uL)
    }
}

class UISettingsAutoHideScrollBarsChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x87afd4b2u, 0x9146u, 0x5f02u, 0x8f6b06d454174c0fuL)
    }
}

class UISettingsMessageDurationChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x338aad52u, 0x4a5du, 0x5b59u, 0x8002d930f608fd6euL)
    }
}

private fun abiIUIViewSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIViewSettingsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UIViewSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val userInteractionMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUIViewSettings_6(ptr, out.ptr))
        out.value
    }
    fun onPreferredInteractionModeChanged(handler: (windows.ui.viewmanagement.UIViewSettings?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@UIViewSettings.ptr, guidOf(0x426de261u, 0x82ecu, 0x5f61u, 0xbad419b2d0d3cf35uL)), 7, 8, delegate2(guidOf(0xbf3e2a14u, 0x6fceu, 0x5bb3u, 0x838ede9a00e11aaduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.viewmanagement.UIViewSettings(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc63657f6u, 0x8850u, 0x470du, 0x88f8455e16ea2c26uL)
        fun getForCurrentView(): windows.ui.viewmanagement.UIViewSettings? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUIViewSettingsStatics_6(factory("Windows.UI.ViewManagement.UIViewSettings", guidOf(0x595c97a5u, 0xf8f6u, 0x41cfu, 0xb0fbaacdb81fd5f6uL)), out.ptr))
            out.value?.let { windows.ui.viewmanagement.UIViewSettings(it) }
        }
    
    }
}

object UserInteractionMode {
    const val Mouse: Int = 0
    const val Touch: Int = 1
}

private fun abiIViewModePreferences_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIViewModePreferences_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIViewModePreferences_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIViewModePreferences_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIViewModePreferencesStatics_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class ViewModePreferences(ptr: COpaquePointer) : Inspectable(ptr) {
    var viewSizePreference: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIViewModePreferences_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIViewModePreferences_7(ptr, value))
        }
    var customSize: windows.foundation.Size
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIViewModePreferences_8(ptr, out))
        windows.foundation.Size.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIViewModePreferences_9(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x878fcd3au, 0xb99u, 0x42c9u, 0x84d0d3f1d403554buL)
        fun createDefault(mode: Int): windows.ui.viewmanagement.ViewModePreferences? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIViewModePreferencesStatics_6(factory("Windows.UI.ViewManagement.ViewModePreferences", guidOf(0x69b60a65u, 0x5de5u, 0x40d8u, 0x83063833df7a2274uL)), mode, out.ptr))
            out.value?.let { windows.ui.viewmanagement.ViewModePreferences(it) }
        }
    
    }
}

object ViewSizePreference {
    const val Default: Int = 0
    const val UseLess: Int = 1
    const val UseHalf: Int = 2
    const val UseMore: Int = 3
    const val UseMinimum: Int = 4
    const val UseNone: Int = 5
    const val Custom: Int = 6
}

