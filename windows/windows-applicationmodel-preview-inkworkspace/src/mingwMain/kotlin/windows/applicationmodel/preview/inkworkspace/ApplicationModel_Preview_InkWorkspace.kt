@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.preview.inkworkspace

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIInkWorkspaceHostedAppManager_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInkWorkspaceHostedAppManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InkWorkspaceHostedAppManager(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun setThumbnailAsync(bitmap: windows.graphics.imaging.SoftwareBitmap?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInkWorkspaceHostedAppManager_6(ptr, bitmap?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe0a7990u, 0x5e59u, 0x4bb7u, 0x8a637d218cd96300uL)
        fun getForCurrentApp(): windows.applicationmodel.preview.inkworkspace.InkWorkspaceHostedAppManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInkWorkspaceHostedAppManagerStatics_6(factory("Windows.ApplicationModel.Preview.InkWorkspace.InkWorkspaceHostedAppManager", guidOf(0xcbfd8cc5u, 0xa162u, 0x4bc4u, 0x84eee8716d5233c5uL)), out.ptr))
            out.value?.let { windows.applicationmodel.preview.inkworkspace.InkWorkspaceHostedAppManager(it) }
        }
    
    }
}

