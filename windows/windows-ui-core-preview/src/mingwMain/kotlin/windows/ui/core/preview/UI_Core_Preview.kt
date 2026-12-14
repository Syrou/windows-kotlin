@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.core.preview

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiICoreAppWindowPreviewStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class CoreAppWindowPreview(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4f6e665u, 0x365eu, 0x5fdeu, 0x87a59543c3a15aa8uL)
        fun getIdFromWindow(window: windows.ui.windowmanagement.AppWindow?): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiICoreAppWindowPreviewStatics_6(factory("Windows.UI.Core.Preview.CoreAppWindowPreview", guidOf(0x33ac21beu, 0x423bu, 0x5db6u, 0x8a8e4dc87353b75buL)), window?.ptr, out.ptr))
            out.value
        }
    
    }
}

private fun abiISystemNavigationCloseRequestedPreviewEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemNavigationCloseRequestedPreviewEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemNavigationCloseRequestedPreviewEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SystemNavigationCloseRequestedPreviewEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISystemNavigationCloseRequestedPreviewEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISystemNavigationCloseRequestedPreviewEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemNavigationCloseRequestedPreviewEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x83d00de1u, 0xcbe5u, 0x4f31u, 0x8414361da046518fuL)
    }
}

private fun abiISystemNavigationManagerPreviewStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SystemNavigationManagerPreview(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onCloseRequested(handler: (Inspectable?, windows.ui.core.preview.SystemNavigationCloseRequestedPreviewEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x1bca043u, 0x4d09u, 0x59e4u, 0xb1b3a2ce24629e41uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.core.preview.SystemNavigationCloseRequestedPreviewEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec5f0488u, 0x6425u, 0x4777u, 0xa536cb5634427f0duL)
        fun getForCurrentView(): windows.ui.core.preview.SystemNavigationManagerPreview? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemNavigationManagerPreviewStatics_6(factory("Windows.UI.Core.Preview.SystemNavigationManagerPreview", guidOf(0xe971360u, 0xdf74u, 0x4bceu, 0x84cbbd1181ac0a71uL)), out.ptr))
            out.value?.let { windows.ui.core.preview.SystemNavigationManagerPreview(it) }
        }
    
    }
}

