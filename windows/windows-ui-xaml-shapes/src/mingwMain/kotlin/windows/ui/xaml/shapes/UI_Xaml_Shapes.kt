@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.xaml.shapes

import kotlinx.cinterop.*
import windows.runtime.*

class Ellipse(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Shapes.Ellipse"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70e05ac4u, 0xd38du, 0x4babu, 0x831f4a22ef52ac86uL)
    }
}

private fun abiILine_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILine_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiILine_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILine_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiILine_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILine_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiILine_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILine_13(self: COpaquePointer?, a0: Double): Int = method(self, 13).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiILineStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Line(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Shapes.Line"))
    var x1: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiILine_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILine_7(ptr, value))
        }
    var y1: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiILine_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILine_9(ptr, value))
        }
    var x2: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiILine_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILine_11(ptr, value))
        }
    var y2: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiILine_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILine_13(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x46a5433du, 0x4ffbu, 0x48dfu, 0x87324e15c834816buL)
        val x1Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineStatics_6(factory("Windows.UI.Xaml.Shapes.Line", guidOf(0x267c123du, 0x6ea4u, 0x4c50u, 0x8b1d50207aff1e8auL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val y1Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineStatics_7(factory("Windows.UI.Xaml.Shapes.Line", guidOf(0x267c123du, 0x6ea4u, 0x4c50u, 0x8b1d50207aff1e8auL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val x2Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineStatics_8(factory("Windows.UI.Xaml.Shapes.Line", guidOf(0x267c123du, 0x6ea4u, 0x4c50u, 0x8b1d50207aff1e8auL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val y2Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineStatics_9(factory("Windows.UI.Xaml.Shapes.Line", guidOf(0x267c123du, 0x6ea4u, 0x4c50u, 0x8b1d50207aff1e8auL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIPath_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPath_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPathStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Path(ptr: COpaquePointer) : Inspectable(ptr) {
    var data: windows.ui.xaml.media.Geometry?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPath_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Geometry(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPath_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x78883609u, 0x3d57u, 0x4f3cu, 0xb8a56cabcac9711fuL)
        val dataProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPathStatics_6(factory("Windows.UI.Xaml.Shapes.Path", guidOf(0xf627e59du, 0x87dcu, 0x4142u, 0x81f197fc7ff8641cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIPolygon_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPolygon_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPolygon_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPolygon_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPolygonStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPolygonStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Polygon(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Shapes.Polygon"))
    var fillRule: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPolygon_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPolygon_7(ptr, value))
        }
    var points: windows.ui.xaml.media.PointCollection?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPolygon_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.PointCollection(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPolygon_9(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3755c19u, 0x2e4du, 0x4bccu, 0x8d3486871957fa01uL)
        val fillRuleProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPolygonStatics_6(factory("Windows.UI.Xaml.Shapes.Polygon", guidOf(0x362a8aabu, 0xd463u, 0x4366u, 0x9e1abeba72810fb7uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val pointsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPolygonStatics_7(factory("Windows.UI.Xaml.Shapes.Polygon", guidOf(0x362a8aabu, 0xd463u, 0x4366u, 0x9e1abeba72810fb7uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIPolyline_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPolyline_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPolyline_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPolyline_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPolylineStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPolylineStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Polyline(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Shapes.Polyline"))
    var fillRule: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPolyline_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPolyline_7(ptr, value))
        }
    var points: windows.ui.xaml.media.PointCollection?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPolyline_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.PointCollection(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPolyline_9(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x91dc62f8u, 0x42b3u, 0x47f3u, 0x8476c55124a7c4c6uL)
        val fillRuleProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPolylineStatics_6(factory("Windows.UI.Xaml.Shapes.Polyline", guidOf(0xc7aa2cd1u, 0xa26cu, 0x43b0u, 0xaaa5822fa64a11b9uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val pointsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPolylineStatics_7(factory("Windows.UI.Xaml.Shapes.Polyline", guidOf(0xc7aa2cd1u, 0xa26cu, 0x43b0u, 0xaaa5822fa64a11b9uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIRectangle_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRectangle_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIRectangle_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRectangle_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIRectangleStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRectangleStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Rectangle(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Shapes.Rectangle"))
    var radiusX: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIRectangle_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRectangle_7(ptr, value))
        }
    var radiusY: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIRectangle_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRectangle_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x855bc230u, 0x8a11u, 0x4e18u, 0xa1364bc21c7827b0uL)
        val radiusXProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRectangleStatics_6(factory("Windows.UI.Xaml.Shapes.Rectangle", guidOf(0x9f25aa53u, 0xbb3au, 0x4c3cu, 0x89db6fbc0d1fa0ccuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val radiusYProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRectangleStatics_7(factory("Windows.UI.Xaml.Shapes.Rectangle", guidOf(0x9f25aa53u, 0xbb3au, 0x4c3cu, 0x89db6fbc0d1fa0ccuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIShape_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShape_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShape_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShape_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShape_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShape_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIShape_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShape_13(self: COpaquePointer?, a0: Double): Int = method(self, 13).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIShape_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShape_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIShape_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShape_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIShape_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShape_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIShape_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShape_21(self: COpaquePointer?, a0: Double): Int = method(self, 21).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIShape_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShape_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIShape_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShape_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShape_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShape_27(self: COpaquePointer?, a0: Int): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIShape_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShape2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShapeStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShapeStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShapeStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShapeStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShapeStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShapeStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShapeStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShapeStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShapeStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShapeStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShapeStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Shape(ptr: COpaquePointer) : Inspectable(ptr) {
    var fill: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIShape_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIShape_7(ptr, value?.ptr))
        }
    var stroke: windows.ui.xaml.media.Brush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIShape_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIShape_9(ptr, value?.ptr))
        }
    var strokeMiterLimit: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIShape_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIShape_11(ptr, value))
        }
    var strokeThickness: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIShape_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIShape_13(ptr, value))
        }
    var strokeStartLineCap: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIShape_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIShape_15(ptr, value))
        }
    var strokeEndLineCap: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIShape_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIShape_17(ptr, value))
        }
    var strokeLineJoin: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIShape_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIShape_19(ptr, value))
        }
    var strokeDashOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIShape_20(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIShape_21(ptr, value))
        }
    var strokeDashCap: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIShape_22(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIShape_23(ptr, value))
        }
    var strokeDashArray: windows.ui.xaml.media.DoubleCollection?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIShape_24(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.DoubleCollection(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIShape_25(ptr, value?.ptr))
        }
    var stretch: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIShape_26(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIShape_27(ptr, value))
        }
    val geometryTransform: windows.ui.xaml.media.Transform? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIShape_28(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Transform(it) }
    }
    fun getAlphaMask(): windows.ui.composition.CompositionBrush? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIShape2_6(query(this@Shape.ptr, guidOf(0x97248dbau, 0x49f2u, 0x49a4u, 0xa5dd164df824db14uL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionBrush(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x786f2b75u, 0x9aa0u, 0x454du, 0xae06a2466e37c832uL)
        val fillProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIShapeStatics_6(factory("Windows.UI.Xaml.Shapes.Shape", guidOf(0x1d7b4c55u, 0x9df3u, 0x48dcu, 0x91949d306faa6089uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val strokeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIShapeStatics_7(factory("Windows.UI.Xaml.Shapes.Shape", guidOf(0x1d7b4c55u, 0x9df3u, 0x48dcu, 0x91949d306faa6089uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val strokeMiterLimitProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIShapeStatics_8(factory("Windows.UI.Xaml.Shapes.Shape", guidOf(0x1d7b4c55u, 0x9df3u, 0x48dcu, 0x91949d306faa6089uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val strokeThicknessProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIShapeStatics_9(factory("Windows.UI.Xaml.Shapes.Shape", guidOf(0x1d7b4c55u, 0x9df3u, 0x48dcu, 0x91949d306faa6089uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val strokeStartLineCapProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIShapeStatics_10(factory("Windows.UI.Xaml.Shapes.Shape", guidOf(0x1d7b4c55u, 0x9df3u, 0x48dcu, 0x91949d306faa6089uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val strokeEndLineCapProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIShapeStatics_11(factory("Windows.UI.Xaml.Shapes.Shape", guidOf(0x1d7b4c55u, 0x9df3u, 0x48dcu, 0x91949d306faa6089uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val strokeLineJoinProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIShapeStatics_12(factory("Windows.UI.Xaml.Shapes.Shape", guidOf(0x1d7b4c55u, 0x9df3u, 0x48dcu, 0x91949d306faa6089uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val strokeDashOffsetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIShapeStatics_13(factory("Windows.UI.Xaml.Shapes.Shape", guidOf(0x1d7b4c55u, 0x9df3u, 0x48dcu, 0x91949d306faa6089uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val strokeDashCapProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIShapeStatics_14(factory("Windows.UI.Xaml.Shapes.Shape", guidOf(0x1d7b4c55u, 0x9df3u, 0x48dcu, 0x91949d306faa6089uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val strokeDashArrayProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIShapeStatics_15(factory("Windows.UI.Xaml.Shapes.Shape", guidOf(0x1d7b4c55u, 0x9df3u, 0x48dcu, 0x91949d306faa6089uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val stretchProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIShapeStatics_16(factory("Windows.UI.Xaml.Shapes.Shape", guidOf(0x1d7b4c55u, 0x9df3u, 0x48dcu, 0x91949d306faa6089uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

