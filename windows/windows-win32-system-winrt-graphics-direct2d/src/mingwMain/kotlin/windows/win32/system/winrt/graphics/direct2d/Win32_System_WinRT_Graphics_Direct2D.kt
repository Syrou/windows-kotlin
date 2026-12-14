@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.winrt.graphics.direct2d

import kotlinx.cinterop.*
import windows.runtime.*

typealias GRAPHICS_EFFECT_PROPERTY_MAPPING = Int

const val GRAPHICS_EFFECT_PROPERTY_MAPPING_UNKNOWN: Int = 0

const val GRAPHICS_EFFECT_PROPERTY_MAPPING_DIRECT: Int = 1

const val GRAPHICS_EFFECT_PROPERTY_MAPPING_VECTORX: Int = 2

const val GRAPHICS_EFFECT_PROPERTY_MAPPING_VECTORY: Int = 3

const val GRAPHICS_EFFECT_PROPERTY_MAPPING_VECTORZ: Int = 4

const val GRAPHICS_EFFECT_PROPERTY_MAPPING_VECTORW: Int = 5

const val GRAPHICS_EFFECT_PROPERTY_MAPPING_RECT_TO_VECTOR4: Int = 6

const val GRAPHICS_EFFECT_PROPERTY_MAPPING_RADIANS_TO_DEGREES: Int = 7

const val GRAPHICS_EFFECT_PROPERTY_MAPPING_COLORMATRIX_ALPHA_MODE: Int = 8

const val GRAPHICS_EFFECT_PROPERTY_MAPPING_COLOR_TO_VECTOR3: Int = 9

const val GRAPHICS_EFFECT_PROPERTY_MAPPING_COLOR_TO_VECTOR4: Int = 10

private fun abiIGeometrySource2DInterop_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeometrySource2DInterop_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IGeometrySource2DInterop(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetGeometry(value0: CPointer<*>?): Int = checkHresult(abiIGeometrySource2DInterop_3(ptr, value0))
    fun GetGeometry(value0: CValuesRef<*>?): Int = memScoped { GetGeometry(value0?.getPointer(this)) }
    fun TryGetGeometryUsingFactory(factory: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiIGeometrySource2DInterop_4(ptr, factory, value0))
    fun TryGetGeometryUsingFactory(factory: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { TryGetGeometryUsingFactory(factory?.getPointer(this), value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x657af73u, 0x53fdu, 0x47cfu, 0x84ffc8492d2a80a3uL)
    }
}

interface IGeometrySource2DInteropImpl {
    fun GetGeometry(value0: COpaquePointer?): Int
    fun TryGetGeometryUsingFactory(factory: COpaquePointer?, value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x657af73u, 0x53fdu, 0x47cfu, 0x84ffc8492d2a80a3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x657af73u, 0x53fdu, 0x47cfu, 0x84ffc8492d2a80a3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGeometrySource2DInteropImpl).GetGeometry(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGeometrySource2DInteropImpl).TryGetGeometryUsingFactory(a0, a1) } },
            ))
        }
    }
}

private fun abiIGraphicsEffectD2D1Interop_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGraphicsEffectD2D1Interop_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIGraphicsEffectD2D1Interop_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGraphicsEffectD2D1Interop_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIGraphicsEffectD2D1Interop_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIGraphicsEffectD2D1Interop_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGraphicsEffectD2D1Interop(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetEffectId(id: CPointer<*>?): Int = checkHresult(abiIGraphicsEffectD2D1Interop_3(ptr, id))
    fun GetEffectId(id: CValuesRef<*>?): Int = memScoped { GetEffectId(id?.getPointer(this)) }
    fun GetNamedPropertyMapping(name: CPointer<*>?, index: CPointer<*>?, mapping: CPointer<*>?): Int = checkHresult(abiIGraphicsEffectD2D1Interop_4(ptr, name, index, mapping))
    fun GetNamedPropertyMapping(name: CValuesRef<*>?, index: CValuesRef<*>?, mapping: CValuesRef<*>?): Int = memScoped { GetNamedPropertyMapping(name?.getPointer(this), index?.getPointer(this), mapping?.getPointer(this)) }
    fun GetPropertyCount(count: CPointer<*>?): Int = checkHresult(abiIGraphicsEffectD2D1Interop_5(ptr, count))
    fun GetPropertyCount(count: CValuesRef<*>?): Int = memScoped { GetPropertyCount(count?.getPointer(this)) }
    fun GetProperty(index: UInt, value0: CPointer<*>?): Int = checkHresult(abiIGraphicsEffectD2D1Interop_6(ptr, index, value0))
    fun GetProperty(index: UInt, value0: CValuesRef<*>?): Int = memScoped { GetProperty(index, value0?.getPointer(this)) }
    fun GetSource(index: UInt, source: CPointer<*>?): Int = checkHresult(abiIGraphicsEffectD2D1Interop_7(ptr, index, source))
    fun GetSource(index: UInt, source: CValuesRef<*>?): Int = memScoped { GetSource(index, source?.getPointer(this)) }
    fun GetSourceCount(count: CPointer<*>?): Int = checkHresult(abiIGraphicsEffectD2D1Interop_8(ptr, count))
    fun GetSourceCount(count: CValuesRef<*>?): Int = memScoped { GetSourceCount(count?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2fc57384u, 0xa068u, 0x44d7u, 0xa33130982fcf7177uL)
    }
}

interface IGraphicsEffectD2D1InteropImpl {
    fun GetEffectId(id: COpaquePointer?): Int
    fun GetNamedPropertyMapping(name: COpaquePointer?, index: COpaquePointer?, mapping: COpaquePointer?): Int
    fun GetPropertyCount(count: COpaquePointer?): Int
    fun GetProperty(index: UInt, value0: COpaquePointer?): Int
    fun GetSource(index: UInt, source: COpaquePointer?): Int
    fun GetSourceCount(count: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2fc57384u, 0xa068u, 0x44d7u, 0xa33130982fcf7177uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2fc57384u, 0xa068u, 0x44d7u, 0xa33130982fcf7177uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGraphicsEffectD2D1InteropImpl).GetEffectId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IGraphicsEffectD2D1InteropImpl).GetNamedPropertyMapping(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGraphicsEffectD2D1InteropImpl).GetPropertyCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IGraphicsEffectD2D1InteropImpl).GetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IGraphicsEffectD2D1InteropImpl).GetSource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGraphicsEffectD2D1InteropImpl).GetSourceCount(a0) } },
            ))
        }
    }
}

