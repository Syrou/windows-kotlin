@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.preview

import kotlinx.cinterop.*
import windows.runtime.*

object StartupAppImpactPreview {
    const val Unknown: Int = 0
    const val None: Int = 1
    const val Low: Int = 2
    const val Medium: Int = 3
    const val High: Int = 4
}

private fun abiIStartupAppInfoPreview_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStartupAppInfoPreview_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStartupAppInfoPreview_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStartupAppInfoPreview_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStartupAppInfoPreview_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StartupAppInfoPreview(ptr: COpaquePointer) : Inspectable(ptr) {
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStartupAppInfoPreview_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val publisher: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStartupAppInfoPreview_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStartupAppInfoPreview_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val impact: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStartupAppInfoPreview_9(ptr, out.ptr))
        out.value
    }
    val executablePath: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStartupAppInfoPreview_10(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3a147dbu, 0x9fau, 0x5aa5u, 0xb3bd119a09963d58uL)
    }
}

val IID_IVectorView_StartupAppInfoPreview: CValue<GUID> get() = guidOf(0xbae0507du, 0xeac4u, 0x5501u, 0xa77a583c2e45e735uL)

private fun abiIVectorView_1_6_3412(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_3413(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_StartupAppInfoPreview(ptr: COpaquePointer) : ComVector<windows.applicationmodel.preview.StartupAppInfoPreview?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.preview.StartupAppInfoPreview? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3412(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.preview.StartupAppInfoPreview(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3413(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbae0507du, 0xeac4u, 0x5501u, 0xa77a583c2e45e735uL)
    }
}

private fun abiIStartupAppsManagerPreview_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStartupAppsManagerPreviewStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StartupAppsManagerPreview(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getStartupAppInfos(): windows.applicationmodel.preview.IVectorView_StartupAppInfoPreview? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStartupAppsManagerPreview_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.preview.IVectorView_StartupAppInfoPreview(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7197b9c1u, 0x3bbu, 0x5693u, 0x87c36f983cc70fb3uL)
        fun getDefault(): windows.applicationmodel.preview.StartupAppsManagerPreview? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStartupAppsManagerPreviewStatics_6(factory("Windows.ApplicationModel.Preview.StartupAppsManagerPreview", guidOf(0x9d0331f5u, 0x343fu, 0x5cd7u, 0x9d66762cfa2c0380uL)), out.ptr))
            out.value?.let { windows.applicationmodel.preview.StartupAppsManagerPreview(it) }
        }
    
    }
}

