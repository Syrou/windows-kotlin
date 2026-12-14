@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.composition.diagnostics

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiICompositionDebugHeatMaps_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionDebugHeatMaps_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionDebugHeatMaps_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiICompositionDebugHeatMaps_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CompositionDebugHeatMaps(ptr: COpaquePointer) : Inspectable(ptr) {
    fun hide(subtree: windows.ui.composition.Visual?): Unit = memScoped {
        checkHresult(abiICompositionDebugHeatMaps_6(ptr, subtree?.ptr))
        Unit
    }
    fun showMemoryUsage(subtree: windows.ui.composition.Visual?): Unit = memScoped {
        checkHresult(abiICompositionDebugHeatMaps_7(ptr, subtree?.ptr))
        Unit
    }
    fun showOverdraw(subtree: windows.ui.composition.Visual?, contentKinds: UInt): Unit = memScoped {
        checkHresult(abiICompositionDebugHeatMaps_8(ptr, subtree?.ptr, contentKinds))
        Unit
    }
    fun showRedraw(subtree: windows.ui.composition.Visual?): Unit = memScoped {
        checkHresult(abiICompositionDebugHeatMaps_9(ptr, subtree?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe49c90acu, 0x2ff3u, 0x5805u, 0x718cb725ee07650fuL)
    }
}

object CompositionDebugOverdrawContentKinds {
    const val None: Int = 0
    const val OffscreenRendered: Int = 1
    const val Colors: Int = 2
    const val Effects: Int = 4
    const val Shadows: Int = 8
    const val Lights: Int = 16
    const val Surfaces: Int = 32
    const val SwapChains: Int = 64
    const val All: Int = -1
}

private fun abiICompositionDebugSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionDebugSettingsStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class CompositionDebugSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val heatMaps: windows.ui.composition.diagnostics.CompositionDebugHeatMaps? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionDebugSettings_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.diagnostics.CompositionDebugHeatMaps(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2831987eu, 0x1d82u, 0x4d38u, 0xb7b7efd11c7bc3d1uL)
        fun tryGetSettings(compositor: windows.ui.composition.Compositor?): windows.ui.composition.diagnostics.CompositionDebugSettings? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompositionDebugSettingsStatics_6(factory("Windows.UI.Composition.Diagnostics.CompositionDebugSettings", guidOf(0x64ec1f1eu, 0x6af8u, 0x4af8u, 0xb814c870fd5a9505uL)), compositor?.ptr, out.ptr))
            out.value?.let { windows.ui.composition.diagnostics.CompositionDebugSettings(it) }
        }
    
    }
}

