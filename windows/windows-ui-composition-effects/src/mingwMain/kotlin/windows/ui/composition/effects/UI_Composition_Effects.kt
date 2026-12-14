@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.composition.effects

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiISceneLightingEffect_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneLightingEffect_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiISceneLightingEffect_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneLightingEffect_9(self: COpaquePointer?, a0: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiISceneLightingEffect_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneLightingEffect_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneLightingEffect_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneLightingEffect_13(self: COpaquePointer?, a0: Float): Int = method(self, 13).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiISceneLightingEffect_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneLightingEffect_15(self: COpaquePointer?, a0: Float): Int = method(self, 15).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiISceneLightingEffect2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneLightingEffect2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGraphicsEffect_6_21377(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGraphicsEffect_7_21378(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SceneLightingEffect(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Composition.Effects.SceneLightingEffect"))
    var ambientAmount: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISceneLightingEffect_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISceneLightingEffect_7(ptr, value))
        }
    var diffuseAmount: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISceneLightingEffect_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISceneLightingEffect_9(ptr, value))
        }
    var normalMapSource: windows.graphics.effects.IGraphicsEffectSource?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISceneLightingEffect_10(ptr, out.ptr))
        out.value?.let { windows.graphics.effects.IGraphicsEffectSource(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x2d8f9ddcu, 0x4339u, 0x4eb9u, 0x9216f9deb75658a2uL)) }
            checkHresult(abiISceneLightingEffect_11(ptr, q0))
        }
    var specularAmount: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISceneLightingEffect_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISceneLightingEffect_13(ptr, value))
        }
    var specularShine: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISceneLightingEffect_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISceneLightingEffect_15(ptr, value))
        }
    var reflectanceModel: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISceneLightingEffect2_6(query(this@SceneLightingEffect.ptr, guidOf(0x9e270e81u, 0x72f0u, 0x4c5cu, 0x95f88a6e0024f409uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISceneLightingEffect2_7(query(this@SceneLightingEffect.ptr, guidOf(0x9e270e81u, 0x72f0u, 0x4c5cu, 0x95f88a6e0024f409uL)), value))
        }
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGraphicsEffect_6_21377(query(this@SceneLightingEffect.ptr, guidOf(0xcb51c0ceu, 0x8fe6u, 0x4636u, 0xb202861faa07d8f3uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIGraphicsEffect_7_21378(query(this@SceneLightingEffect.ptr, guidOf(0xcb51c0ceu, 0x8fe6u, 0x4636u, 0xb202861faa07d8f3uL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x91bb5e52u, 0x95d1u, 0x4f8bu, 0x9a5a6408b24b8c6auL)
    }
}

object SceneLightingEffectReflectanceModel {
    const val BlinnPhong: Int = 0
    const val PhysicallyBasedBlinnPhong: Int = 1
}

