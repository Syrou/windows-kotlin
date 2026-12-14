@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.windowmanagement

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAppWindow_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindow_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindow_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindow_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindow_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindow_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindow_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindow_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindow_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindow_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindow_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindow_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindow_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindow_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_DisplayRegion: CValue<GUID> get() = guidOf(0x9460debbu, 0xa0d6u, 0x5ab8u, 0x84f59087f2a6bb67uL)

private fun abiIVectorView_1_6_23807(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_23808(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_DisplayRegion(ptr: COpaquePointer) : ComVector<windows.ui.windowmanagement.DisplayRegion?>(ptr) {
    override operator fun get(index: UInt): windows.ui.windowmanagement.DisplayRegion? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_23807(ptr, index, out.ptr))
        out.value?.let { windows.ui.windowmanagement.DisplayRegion(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_23808(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9460debbu, 0xa0d6u, 0x5ab8u, 0x84f59087f2a6bb67uL)
    }
}

private fun abiIAppWindow_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindow_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindow_22(self: COpaquePointer?): Int = method(self, 22).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAppWindow_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindow_24(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIAppWindow_25(self: COpaquePointer?, a0: Long): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIAppWindow_26(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIAppWindow_27(self: COpaquePointer?, a0: Long): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIAppWindow_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_AppWindow: CValue<GUID> get() = guidOf(0x4167727au, 0x5df0u, 0x5ed3u, 0xb624167c81beff6buL)

private fun abiIAppWindowStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowStatics_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAppWindowStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppWindow(ptr: COpaquePointer) : Inspectable(ptr) {
    val content: windows.ui.UIContentRoot? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindow_6(ptr, out.ptr))
        out.value?.let { windows.ui.UIContentRoot(it) }
    }
    val dispatcherQueue: windows.system.DispatcherQueue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindow_7(ptr, out.ptr))
        out.value?.let { windows.system.DispatcherQueue(it) }
    }
    val frame: windows.ui.windowmanagement.AppWindowFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindow_8(ptr, out.ptr))
        out.value?.let { windows.ui.windowmanagement.AppWindowFrame(it) }
    }
    val isVisible: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppWindow_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var persistedStateId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindow_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppWindow_11(ptr, h0))
        }
    val presenter: windows.ui.windowmanagement.AppWindowPresenter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindow_12(ptr, out.ptr))
        out.value?.let { windows.ui.windowmanagement.AppWindowPresenter(it) }
    }
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindow_13(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppWindow_14(ptr, h0))
        }
    val titleBar: windows.ui.windowmanagement.AppWindowTitleBar? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindow_15(ptr, out.ptr))
        out.value?.let { windows.ui.windowmanagement.AppWindowTitleBar(it) }
    }
    val uIContext: windows.ui.UIContext? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindow_16(ptr, out.ptr))
        out.value?.let { windows.ui.UIContext(it) }
    }
    val windowingEnvironment: windows.ui.windowmanagement.WindowingEnvironment? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindow_17(ptr, out.ptr))
        out.value?.let { windows.ui.windowmanagement.WindowingEnvironment(it) }
    }
    suspend fun closeAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppWindow_18(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun getPlacement(): windows.ui.windowmanagement.AppWindowPlacement? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindow_19(ptr, out.ptr))
        out.value?.let { windows.ui.windowmanagement.AppWindowPlacement(it) }
    }
    fun getDisplayRegions(): windows.ui.windowmanagement.IVectorView_DisplayRegion? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindow_20(ptr, out.ptr))
        out.value?.let { windows.ui.windowmanagement.IVectorView_DisplayRegion(it) }
    }
    fun requestMoveToDisplayRegion(displayRegion: windows.ui.windowmanagement.DisplayRegion?): Unit = memScoped {
        checkHresult(abiIAppWindow_21(ptr, displayRegion?.ptr))
        Unit
    }
    fun requestMoveAdjacentToCurrentView(): Unit = memScoped {
        checkHresult(abiIAppWindow_22(ptr))
        Unit
    }
    fun requestMoveAdjacentToWindow(anchorWindow: windows.ui.windowmanagement.AppWindow?): Unit = memScoped {
        checkHresult(abiIAppWindow_23(ptr, anchorWindow?.ptr))
        Unit
    }
    fun requestMoveRelativeToWindowContent(anchorWindow: windows.ui.windowmanagement.AppWindow?, contentOffset: windows.foundation.Point): Unit = memScoped {
        val s1 = allocArray<LongVar>(1)
        contentOffset.write(s1)
        checkHresult(abiIAppWindow_24(ptr, anchorWindow?.ptr, byValue(s1, 8L)))
        Unit
    }
    fun requestMoveRelativeToCurrentViewContent(contentOffset: windows.foundation.Point): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        contentOffset.write(s0)
        checkHresult(abiIAppWindow_25(ptr, byValue(s0, 8L)))
        Unit
    }
    fun requestMoveRelativeToDisplayRegion(displayRegion: windows.ui.windowmanagement.DisplayRegion?, displayRegionOffset: windows.foundation.Point): Unit = memScoped {
        val s1 = allocArray<LongVar>(1)
        displayRegionOffset.write(s1)
        checkHresult(abiIAppWindow_26(ptr, displayRegion?.ptr, byValue(s1, 8L)))
        Unit
    }
    fun requestSize(frameSize: windows.foundation.Size): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        frameSize.write(s0)
        checkHresult(abiIAppWindow_27(ptr, byValue(s0, 8L)))
        Unit
    }
    suspend fun tryShowAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppWindow_28(ptr, out.ptr))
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
    fun onChanged(handler: (windows.ui.windowmanagement.AppWindow?, windows.ui.windowmanagement.AppWindowChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 29, 30, delegate2(guidOf(0xc6a30887u, 0x6f60u, 0x597fu, 0xb918757cab5f3a76uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.windowmanagement.AppWindow(it) }
            val p1 = lent(a1) { windows.ui.windowmanagement.AppWindowChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onClosed(handler: (windows.ui.windowmanagement.AppWindow?, windows.ui.windowmanagement.AppWindowClosedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 31, 32, delegate2(guidOf(0x7f62c430u, 0x89b3u, 0x5873u, 0x93cabb4d71a390e4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.windowmanagement.AppWindow(it) }
            val p1 = lent(a1) { windows.ui.windowmanagement.AppWindowClosedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCloseRequested(handler: (windows.ui.windowmanagement.AppWindow?, windows.ui.windowmanagement.AppWindowCloseRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 33, 34, delegate2(guidOf(0xc0359718u, 0x173du, 0x5f19u, 0xb76a91929b2b0451uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.windowmanagement.AppWindow(it) }
            val p1 = lent(a1) { windows.ui.windowmanagement.AppWindowCloseRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x663014a6u, 0xb75eu, 0x5dbdu, 0x995cf0117fa3fb61uL)
        suspend fun tryCreateAsync(): windows.ui.windowmanagement.AppWindow? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAppWindowStatics_6(factory("Windows.UI.WindowManagement.AppWindow", guidOf(0xff1f3ea3u, 0xb769u, 0x50efu, 0x9873108cd0e89746uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x3bbea3e6u, 0x34b8u, 0x5ef0u, 0xa0939cc71fa40b6euL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.ui.windowmanagement.AppWindow(it) }
                }
            }
        }
    
        fun clearAllPersistedState(): Unit = memScoped {
            checkHresult(abiIAppWindowStatics_7(factory("Windows.UI.WindowManagement.AppWindow", guidOf(0xff1f3ea3u, 0xb769u, 0x50efu, 0x9873108cd0e89746uL))))
            Unit
        }
    
        fun clearPersistedState(key: String): Unit = memScoped {
            val h0 = hstringOf(key)
            checkHresult(abiIAppWindowStatics_8(factory("Windows.UI.WindowManagement.AppWindow", guidOf(0xff1f3ea3u, 0xb769u, 0x50efu, 0x9873108cd0e89746uL)), h0))
            Unit
        }
    
    }
}

private fun abiIAppWindowChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowChangedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowChangedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowChangedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowChangedEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowChangedEventArgs_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowChangedEventArgs_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppWindowChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val didAvailableWindowPresentationsChange: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppWindowChangedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val didDisplayRegionsChange: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppWindowChangedEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val didFrameChange: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppWindowChangedEventArgs_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val didSizeChange: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppWindowChangedEventArgs_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val didTitleBarChange: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppWindowChangedEventArgs_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val didVisibilityChange: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppWindowChangedEventArgs_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val didWindowingEnvironmentChange: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppWindowChangedEventArgs_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val didWindowPresentationChange: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppWindowChangedEventArgs_13(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1de1f3beu, 0xa655u, 0x55adu, 0xb2b6eb240f880356uL)
    }
}

private fun abiIAppWindowCloseRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowCloseRequestedEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppWindowCloseRequestedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppWindowCloseRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var cancel: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppWindowCloseRequestedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppWindowCloseRequestedEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindowCloseRequestedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe9ff01dau, 0xe7a2u, 0x57a8u, 0x8b5e39c4003afdbbuL)
    }
}

private fun abiIAppWindowClosedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppWindowClosedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val reason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppWindowClosedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcc7df816u, 0x9520u, 0x5a06u, 0x821e456ad8b358aauL)
    }
}

object AppWindowClosedReason {
    const val Other: Int = 0
    const val AppInitiated: Int = 1
    const val UserInitiated: Int = 2
}

private fun abiIAppWindowFrameStyle_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowFrameStyle_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

val IID_IVector_IVisualElement: CValue<GUID> get() = guidOf(0xcf59c70bu, 0x6d34u, 0x55fbu, 0x93139781433e778auL)

private fun abiIVector_1_6_23835(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_23836(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_IVisualElement: CValue<GUID> get() = guidOf(0x48e605a6u, 0x1fa6u, 0x5b4bu, 0xa80217f54c4bccccuL)

class IVectorView_IVisualElement(ptr: COpaquePointer) : ComVector<windows.ui.composition.IVisualElement?>(ptr) {
    override operator fun get(index: UInt): windows.ui.composition.IVisualElement? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_23807(ptr, index, out.ptr))
        out.value?.let { windows.ui.composition.IVisualElement(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_23808(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x48e605a6u, 0x1fa6u, 0x5b4bu, 0xa80217f54c4bccccuL)
    }
}

private fun abiIVector_1_8_23837(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_23838(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_23839(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_23840(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_23841(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_23842(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_23843(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_IVisualElement(ptr: COpaquePointer) : ComVector<windows.ui.composition.IVisualElement?>(ptr) {
    override operator fun get(index: UInt): windows.ui.composition.IVisualElement? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_23835(ptr, index, out.ptr))
        out.value?.let { windows.ui.composition.IVisualElement(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_23836(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.windowmanagement.IVectorView_IVisualElement? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_23837(ptr, out.ptr))
        out.value?.let { windows.ui.windowmanagement.IVectorView_IVisualElement(it) }
    }
    operator fun set(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x1e64612u, 0x1d82u, 0x42f4u, 0x8e3fa722ded33fc7uL)) }
        checkHresult(abiIVector_1_10_23838(ptr, index, q1))
        Unit
    }
    fun insertAt(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x1e64612u, 0x1d82u, 0x42f4u, 0x8e3fa722ded33fc7uL)) }
        checkHresult(abiIVector_1_11_23839(ptr, index, q1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_23840(ptr, index))
        Unit
    }
    fun append(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0x1e64612u, 0x1d82u, 0x42f4u, 0x8e3fa722ded33fc7uL)) }
        checkHresult(abiIVector_1_13_23841(ptr, q0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_23842(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_23843(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf59c70bu, 0x6d34u, 0x55fbu, 0x93139781433e778auL)
    }
}

private fun abiIAppWindowFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppWindowFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getFrameStyle(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppWindowFrameStyle_6(query(this@AppWindowFrame.ptr, guidOf(0xac412946u, 0xe1acu, 0x5230u, 0x944ac60873dcf4a9uL)), out.ptr))
        out.value
    }
    fun setFrameStyle(frameStyle: Int): Unit = memScoped {
        checkHresult(abiIAppWindowFrameStyle_7(query(this@AppWindowFrame.ptr, guidOf(0xac412946u, 0xe1acu, 0x5230u, 0x944ac60873dcf4a9uL)), frameStyle))
        Unit
    }
    val dragRegionVisuals: windows.ui.windowmanagement.IVector_IVisualElement? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindowFrame_6(ptr, out.ptr))
        out.value?.let { windows.ui.windowmanagement.IVector_IVisualElement(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ee22601u, 0x7e5du, 0x52afu, 0x846b01dc6c296567uL)
    }
}

object AppWindowFrameStyle {
    const val Default: Int = 0
    const val NoFrame: Int = 1
}

private fun abiIAppWindowPlacement_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowPlacement_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowPlacement_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppWindowPlacement(ptr: COpaquePointer) : Inspectable(ptr) {
    val displayRegion: windows.ui.windowmanagement.DisplayRegion? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindowPlacement_6(ptr, out.ptr))
        out.value?.let { windows.ui.windowmanagement.DisplayRegion(it) }
    }
    val offset: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppWindowPlacement_7(ptr, out))
        windows.foundation.Point.read(out)
    }
    val size: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppWindowPlacement_8(ptr, out))
        windows.foundation.Size.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3dc815eu, 0xe7a9u, 0x5857u, 0x9c037d670594410euL)
    }
}

private fun abiIAppWindowPresentationConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppWindowPresentationConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppWindowPresentationConfiguration_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5a43ee3u, 0xdf33u, 0x5e67u, 0xbd311072457300dfuL)
    }
}

object AppWindowPresentationKind {
    const val Default: Int = 0
    const val CompactOverlay: Int = 1
    const val FullScreen: Int = 2
}

private fun abiIAppWindowPresenter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowPresenter_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAppWindowPresenter_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppWindowPresenter_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class AppWindowPresenter(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getConfiguration(): windows.ui.windowmanagement.AppWindowPresentationConfiguration? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindowPresenter_6(ptr, out.ptr))
        out.value?.let { windows.ui.windowmanagement.AppWindowPresentationConfiguration(it) }
    }
    fun isPresentationSupported(presentationKind: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppWindowPresenter_7(ptr, presentationKind, out.ptr))
        out.value.toInt() != 0
    }
    fun requestPresentation(configuration: windows.ui.windowmanagement.AppWindowPresentationConfiguration?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppWindowPresenter_8(ptr, configuration?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun requestPresentation(presentationKind: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppWindowPresenter_9(ptr, presentationKind, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ae9ed73u, 0xe1fdu, 0x5317u, 0xad785a3ed271bbdeuL)
    }
}

private fun abiIAppWindowTitleBarVisibility_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowTitleBarVisibility_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

val IID_IReference_Color: CValue<GUID> get() = guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)

private fun abiIReference_1_6_23855(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Color(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.ui.Color get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_23855(ptr, out))
        windows.ui.Color.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)
    }
}

private fun abiIAppWindowTitleBar_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowTitleBar_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowTitleBar_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowTitleBar_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowTitleBar_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowTitleBar_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowTitleBar_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowTitleBar_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowTitleBar_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowTitleBar_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowTitleBar_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowTitleBar_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowTitleBar_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowTitleBar_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowTitleBar_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowTitleBar_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowTitleBar_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowTitleBar_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowTitleBar_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowTitleBar_25(self: COpaquePointer?, a0: UByte): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppWindowTitleBar_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowTitleBar_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowTitleBar_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowTitleBar_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowTitleBar_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowTitleBar_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppWindowTitleBar_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_AppWindowTitleBarOcclusion: CValue<GUID> get() = guidOf(0x586d5577u, 0x7d02u, 0x5c77u, 0xbb4339522f80972euL)

class IVectorView_AppWindowTitleBarOcclusion(ptr: COpaquePointer) : ComVector<windows.ui.windowmanagement.AppWindowTitleBarOcclusion?>(ptr) {
    override operator fun get(index: UInt): windows.ui.windowmanagement.AppWindowTitleBarOcclusion? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_23807(ptr, index, out.ptr))
        out.value?.let { windows.ui.windowmanagement.AppWindowTitleBarOcclusion(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_23808(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x586d5577u, 0x7d02u, 0x5c77u, 0xbb4339522f80972euL)
    }
}

private fun abiIAppWindowTitleBar_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppWindowTitleBar(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getPreferredVisibility(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppWindowTitleBarVisibility_6(query(this@AppWindowTitleBar.ptr, guidOf(0xa215a4e3u, 0x6e7eu, 0x5651u, 0x8c3b624819528154uL)), out.ptr))
        out.value
    }
    fun setPreferredVisibility(visibilityMode: Int): Unit = memScoped {
        checkHresult(abiIAppWindowTitleBarVisibility_7(query(this@AppWindowTitleBar.ptr, guidOf(0xa215a4e3u, 0x6e7eu, 0x5651u, 0x8c3b624819528154uL)), visibilityMode))
        Unit
    }
    var backgroundColor: windows.ui.windowmanagement.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindowTitleBar_6(ptr, out.ptr))
        out.value?.let { windows.ui.windowmanagement.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIAppWindowTitleBar_7(ptr, q0))
        }
    var buttonBackgroundColor: windows.ui.windowmanagement.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindowTitleBar_8(ptr, out.ptr))
        out.value?.let { windows.ui.windowmanagement.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIAppWindowTitleBar_9(ptr, q0))
        }
    var buttonForegroundColor: windows.ui.windowmanagement.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindowTitleBar_10(ptr, out.ptr))
        out.value?.let { windows.ui.windowmanagement.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIAppWindowTitleBar_11(ptr, q0))
        }
    var buttonHoverBackgroundColor: windows.ui.windowmanagement.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindowTitleBar_12(ptr, out.ptr))
        out.value?.let { windows.ui.windowmanagement.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIAppWindowTitleBar_13(ptr, q0))
        }
    var buttonHoverForegroundColor: windows.ui.windowmanagement.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindowTitleBar_14(ptr, out.ptr))
        out.value?.let { windows.ui.windowmanagement.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIAppWindowTitleBar_15(ptr, q0))
        }
    var buttonInactiveBackgroundColor: windows.ui.windowmanagement.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindowTitleBar_16(ptr, out.ptr))
        out.value?.let { windows.ui.windowmanagement.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIAppWindowTitleBar_17(ptr, q0))
        }
    var buttonInactiveForegroundColor: windows.ui.windowmanagement.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindowTitleBar_18(ptr, out.ptr))
        out.value?.let { windows.ui.windowmanagement.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIAppWindowTitleBar_19(ptr, q0))
        }
    var buttonPressedBackgroundColor: windows.ui.windowmanagement.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindowTitleBar_20(ptr, out.ptr))
        out.value?.let { windows.ui.windowmanagement.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIAppWindowTitleBar_21(ptr, q0))
        }
    var buttonPressedForegroundColor: windows.ui.windowmanagement.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindowTitleBar_22(ptr, out.ptr))
        out.value?.let { windows.ui.windowmanagement.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIAppWindowTitleBar_23(ptr, q0))
        }
    var extendsContentIntoTitleBar: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppWindowTitleBar_24(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppWindowTitleBar_25(ptr, (if (value) 1 else 0).toUByte()))
        }
    var foregroundColor: windows.ui.windowmanagement.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindowTitleBar_26(ptr, out.ptr))
        out.value?.let { windows.ui.windowmanagement.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIAppWindowTitleBar_27(ptr, q0))
        }
    var inactiveBackgroundColor: windows.ui.windowmanagement.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindowTitleBar_28(ptr, out.ptr))
        out.value?.let { windows.ui.windowmanagement.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIAppWindowTitleBar_29(ptr, q0))
        }
    var inactiveForegroundColor: windows.ui.windowmanagement.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindowTitleBar_30(ptr, out.ptr))
        out.value?.let { windows.ui.windowmanagement.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIAppWindowTitleBar_31(ptr, q0))
        }
    val isVisible: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppWindowTitleBar_32(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getTitleBarOcclusions(): windows.ui.windowmanagement.IVectorView_AppWindowTitleBarOcclusion? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppWindowTitleBar_33(ptr, out.ptr))
        out.value?.let { windows.ui.windowmanagement.IVectorView_AppWindowTitleBarOcclusion(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e932c84u, 0xf644u, 0x541du, 0xa2d70c262437842duL)
    }
}

private fun abiIAppWindowTitleBarOcclusion_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppWindowTitleBarOcclusion(ptr: COpaquePointer) : Inspectable(ptr) {
    val occludingRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIAppWindowTitleBarOcclusion_6(ptr, out))
        windows.foundation.Rect.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfea3cffdu, 0x2ccfu, 0x5fc3u, 0xaeaef843876bf37euL)
    }
}

object AppWindowTitleBarVisibility {
    const val Default: Int = 0
    const val AlwaysHidden: Int = 1
}

class CompactOverlayPresentationConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.WindowManagement.CompactOverlayPresentationConfiguration"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7e5750fu, 0x5730u, 0x56c6u, 0x8e1fd63ff4d7980duL)
    }
}

class DefaultPresentationConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.WindowManagement.DefaultPresentationConfiguration"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8c2b53bu, 0x2168u, 0x5703u, 0xa853d525589fe2b9uL)
    }
}

private fun abiIDisplayRegion_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayRegion_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayRegion_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayRegion_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayRegion_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DisplayRegion(ptr: COpaquePointer) : Inspectable(ptr) {
    val displayMonitorDeviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayRegion_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isVisible: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayRegion_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val workAreaOffset: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDisplayRegion_8(ptr, out))
        windows.foundation.Point.read(out)
    }
    val workAreaSize: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDisplayRegion_9(ptr, out))
        windows.foundation.Size.read(out)
    }
    val windowingEnvironment: windows.ui.windowmanagement.WindowingEnvironment? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayRegion_10(ptr, out.ptr))
        out.value?.let { windows.ui.windowmanagement.WindowingEnvironment(it) }
    }
    fun onChanged(handler: (windows.ui.windowmanagement.DisplayRegion?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0x2c40d18bu, 0x7438u, 0x5eb4u, 0x93597897fce7e3fcuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.windowmanagement.DisplayRegion(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb50c3a2u, 0x4094u, 0x5f47u, 0x8cb1ea01ddafaa94uL)
    }
}

private fun abiIFullScreenPresentationConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFullScreenPresentationConfiguration_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class FullScreenPresentationConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.WindowManagement.FullScreenPresentationConfiguration"))
    var isExclusive: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFullScreenPresentationConfiguration_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIFullScreenPresentationConfiguration_7(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43d3dcd8u, 0xd2a8u, 0x503du, 0xa62615533d6d5f62uL)
    }
}

val IID_IVectorView_WindowId: CValue<GUID> get() = guidOf(0xf49e7371u, 0xb31au, 0x5620u, 0xa42e7e969003f0ffuL)

class IVectorView_WindowId(ptr: COpaquePointer) : ComVector<windows.ui.WindowId>(ptr) {
    override operator fun get(index: UInt): windows.ui.WindowId = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVectorView_1_6_23807(ptr, index, out))
        windows.ui.WindowId.read(out)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_23808(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf49e7371u, 0xb31au, 0x5620u, 0xa42e7e969003f0ffuL)
    }
}

private fun abiIWindowServicesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowServices(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun findAllTopLevelWindowIds(): windows.ui.windowmanagement.IVectorView_WindowId? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWindowServicesStatics_6(factory("Windows.UI.WindowManagement.WindowServices", guidOf(0xcff4d519u, 0x50a6u, 0x5c64u, 0x97f6c2d96add7f42uL)), out.ptr))
            out.value?.let { windows.ui.windowmanagement.IVectorView_WindowId(it) }
        }
    
    }
}

private fun abiIWindowingEnvironment_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowingEnvironment_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowingEnvironment_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_WindowingEnvironment: CValue<GUID> get() = guidOf(0xc833c1c0u, 0x79c6u, 0x522eu, 0xb71bd845e0f6668euL)

class IVectorView_WindowingEnvironment(ptr: COpaquePointer) : ComVector<windows.ui.windowmanagement.WindowingEnvironment?>(ptr) {
    override operator fun get(index: UInt): windows.ui.windowmanagement.WindowingEnvironment? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_23807(ptr, index, out.ptr))
        out.value?.let { windows.ui.windowmanagement.WindowingEnvironment(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_23808(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc833c1c0u, 0x79c6u, 0x522eu, 0xb71bd845e0f6668euL)
    }
}

private fun abiIWindowingEnvironmentStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowingEnvironmentStatics_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class WindowingEnvironment(ptr: COpaquePointer) : Inspectable(ptr) {
    val isEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowingEnvironment_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWindowingEnvironment_7(ptr, out.ptr))
        out.value
    }
    fun getDisplayRegions(): windows.ui.windowmanagement.IVectorView_DisplayRegion? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowingEnvironment_8(ptr, out.ptr))
        out.value?.let { windows.ui.windowmanagement.IVectorView_DisplayRegion(it) }
    }
    fun onChanged(handler: (windows.ui.windowmanagement.WindowingEnvironment?, windows.ui.windowmanagement.WindowingEnvironmentChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x3af2bd46u, 0x4225u, 0x5a93u, 0x85ed73a01e91d0b5uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.windowmanagement.WindowingEnvironment(it) }
            val p1 = lent(a1) { windows.ui.windowmanagement.WindowingEnvironmentChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x264363c0u, 0x2a49u, 0x5417u, 0xb3ae48a71c63a3bduL)
        fun findAll(): windows.ui.windowmanagement.IVectorView_WindowingEnvironment? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWindowingEnvironmentStatics_6(factory("Windows.UI.WindowManagement.WindowingEnvironment", guidOf(0x874e9fb7u, 0xc642u, 0x55abu, 0x8aa2162f734a9a72uL)), out.ptr))
            out.value?.let { windows.ui.windowmanagement.IVectorView_WindowingEnvironment(it) }
        }
    
        fun findAll(kind: Int): windows.ui.windowmanagement.IVectorView_WindowingEnvironment? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWindowingEnvironmentStatics_7(factory("Windows.UI.WindowManagement.WindowingEnvironment", guidOf(0x874e9fb7u, 0xc642u, 0x55abu, 0x8aa2162f734a9a72uL)), kind, out.ptr))
            out.value?.let { windows.ui.windowmanagement.IVectorView_WindowingEnvironment(it) }
        }
    
    }
}

private fun abiIWindowingEnvironmentAddedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowingEnvironmentAddedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val windowingEnvironment: windows.ui.windowmanagement.WindowingEnvironment? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowingEnvironmentAddedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.windowmanagement.WindowingEnvironment(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xff2a5b7fu, 0xf183u, 0x5c66u, 0x99b2429082069299uL)
    }
}

class WindowingEnvironmentChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4160cfc6u, 0x23du, 0x5e9au, 0xb431350e67dc978auL)
    }
}

object WindowingEnvironmentKind {
    const val Unknown: Int = 0
    const val Overlapped: Int = 1
    const val Tiled: Int = 2
}

private fun abiIWindowingEnvironmentRemovedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowingEnvironmentRemovedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val windowingEnvironment: windows.ui.windowmanagement.WindowingEnvironment? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowingEnvironmentRemovedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.windowmanagement.WindowingEnvironment(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e5b5473u, 0xbeffu, 0x5e53u, 0x93167e775fe568b3uL)
    }
}

