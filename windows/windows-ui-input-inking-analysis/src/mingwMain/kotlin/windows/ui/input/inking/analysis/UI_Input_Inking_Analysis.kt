@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.input.inking.analysis

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIInkAnalysisNode_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkAnalysisNode_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkAnalysisNode_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Point: CValue<GUID> get() = guidOf(0xb7b4c9du, 0x182fu, 0x582au, 0xbddb42b1aac30caduL)

private fun abiIVectorView_1_6_22254(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_22255(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_Point(ptr: COpaquePointer) : ComVector<windows.foundation.Point>(ptr) {
    override operator fun get(index: UInt): windows.foundation.Point = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVectorView_1_6_22254(ptr, index, out))
        windows.foundation.Point.read(out)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_22255(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7b4c9du, 0x182fu, 0x582au, 0xbddb42b1aac30caduL)
    }
}

private fun abiIInkAnalysisNode_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_IInkAnalysisNode: CValue<GUID> get() = guidOf(0x2b3fee11u, 0x53b5u, 0x55b0u, 0x8d71c40b427de029uL)

class IVectorView_IInkAnalysisNode(ptr: COpaquePointer) : ComVector<windows.ui.input.inking.analysis.IInkAnalysisNode?>(ptr) {
    override operator fun get(index: UInt): windows.ui.input.inking.analysis.IInkAnalysisNode? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_22254(ptr, index, out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IInkAnalysisNode(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_22255(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b3fee11u, 0x53b5u, 0x55b0u, 0x8d71c40b427de029uL)
    }
}

private fun abiIInkAnalysisNode_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkAnalysisNode_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_UInt32: CValue<GUID> get() = guidOf(0xe5ce1a07u, 0x8d33u, 0x5007u, 0xba647d2508ccf85cuL)

class IVectorView_UInt32(ptr: COpaquePointer) : ComVector<UInt>(ptr) {
    override operator fun get(index: UInt): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_6_22254(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_22255(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5ce1a07u, 0x8d33u, 0x5007u, 0xba647d2508ccf85cuL)
    }
}

private fun abiIInkAnalysisNode_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IInkAnalysisNode(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIInkAnalysisNode_6(ptr, out.ptr))
        out.value
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInkAnalysisNode_7(ptr, out.ptr))
        out.value
    }
    val boundingRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkAnalysisNode_8(ptr, out))
        windows.foundation.Rect.read(out)
    }
    val rotatedBoundingRect: windows.ui.input.inking.analysis.IVectorView_Point? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_9(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_Point(it) }
    }
    val children: windows.ui.input.inking.analysis.IVectorView_IInkAnalysisNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_10(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_IInkAnalysisNode(it) }
    }
    val parent: windows.ui.input.inking.analysis.IInkAnalysisNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_11(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IInkAnalysisNode(it) }
    }
    fun getStrokeIds(): windows.ui.input.inking.analysis.IVectorView_UInt32? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_12(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_UInt32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)
    }
}

private fun abiIInkAnalyzerFactory_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IInkAnalyzerFactory(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createAnalyzer(): windows.ui.input.inking.analysis.InkAnalyzer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalyzerFactory_6(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.InkAnalyzer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29138686u, 0x1963u, 0x49d8u, 0x9589e14384c769e3uL)
    }
}

object InkAnalysisDrawingKind {
    const val Drawing: Int = 0
    const val Circle: Int = 1
    const val Ellipse: Int = 2
    const val Triangle: Int = 3
    const val IsoscelesTriangle: Int = 4
    const val EquilateralTriangle: Int = 5
    const val RightTriangle: Int = 6
    const val Quadrilateral: Int = 7
    const val Rectangle: Int = 8
    const val Square: Int = 9
    const val Diamond: Int = 10
    const val Trapezoid: Int = 11
    const val Parallelogram: Int = 12
    const val Pentagon: Int = 13
    const val Hexagon: Int = 14
}

private fun abiIInkAnalysisInkBullet_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InkAnalysisInkBullet(ptr: COpaquePointer) : Inspectable(ptr) {
    val recognizedText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisInkBullet_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIInkAnalysisNode_6(query(this@InkAnalysisInkBullet.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInkAnalysisNode_7(query(this@InkAnalysisInkBullet.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value
    }
    val boundingRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkAnalysisNode_8(query(this@InkAnalysisInkBullet.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out))
        windows.foundation.Rect.read(out)
    }
    val rotatedBoundingRect: windows.ui.input.inking.analysis.IVectorView_Point? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_9(query(this@InkAnalysisInkBullet.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_Point(it) }
    }
    val children: windows.ui.input.inking.analysis.IVectorView_IInkAnalysisNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_10(query(this@InkAnalysisInkBullet.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_IInkAnalysisNode(it) }
    }
    val parent: windows.ui.input.inking.analysis.IInkAnalysisNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_11(query(this@InkAnalysisInkBullet.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IInkAnalysisNode(it) }
    }
    fun getStrokeIds(): windows.ui.input.inking.analysis.IVectorView_UInt32? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_12(query(this@InkAnalysisInkBullet.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_UInt32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee049368u, 0x6110u, 0x4136u, 0x95f9ee809fc20030uL)
    }
}

private fun abiIInkAnalysisInkDrawing_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkAnalysisInkDrawing_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkAnalysisInkDrawing_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InkAnalysisInkDrawing(ptr: COpaquePointer) : Inspectable(ptr) {
    val drawingKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInkAnalysisInkDrawing_6(ptr, out.ptr))
        out.value
    }
    val center: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIInkAnalysisInkDrawing_7(ptr, out))
        windows.foundation.Point.read(out)
    }
    val points: windows.ui.input.inking.analysis.IVectorView_Point? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisInkDrawing_8(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_Point(it) }
    }
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIInkAnalysisNode_6(query(this@InkAnalysisInkDrawing.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInkAnalysisNode_7(query(this@InkAnalysisInkDrawing.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value
    }
    val boundingRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkAnalysisNode_8(query(this@InkAnalysisInkDrawing.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out))
        windows.foundation.Rect.read(out)
    }
    val rotatedBoundingRect: windows.ui.input.inking.analysis.IVectorView_Point? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_9(query(this@InkAnalysisInkDrawing.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_Point(it) }
    }
    val children: windows.ui.input.inking.analysis.IVectorView_IInkAnalysisNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_10(query(this@InkAnalysisInkDrawing.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_IInkAnalysisNode(it) }
    }
    val parent: windows.ui.input.inking.analysis.IInkAnalysisNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_11(query(this@InkAnalysisInkDrawing.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IInkAnalysisNode(it) }
    }
    fun getStrokeIds(): windows.ui.input.inking.analysis.IVectorView_UInt32? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_12(query(this@InkAnalysisInkDrawing.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_UInt32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a85ed1fu, 0x1fe4u, 0x4e15u, 0x898c8e112377e021uL)
    }
}

private fun abiIInkAnalysisInkWord_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_22254(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_22255(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIInkAnalysisInkWord_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InkAnalysisInkWord(ptr: COpaquePointer) : Inspectable(ptr) {
    val recognizedText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisInkWord_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val textAlternates: windows.ui.input.inking.analysis.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisInkWord_7(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_String(it) }
    }
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIInkAnalysisNode_6(query(this@InkAnalysisInkWord.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInkAnalysisNode_7(query(this@InkAnalysisInkWord.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value
    }
    val boundingRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkAnalysisNode_8(query(this@InkAnalysisInkWord.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out))
        windows.foundation.Rect.read(out)
    }
    val rotatedBoundingRect: windows.ui.input.inking.analysis.IVectorView_Point? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_9(query(this@InkAnalysisInkWord.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_Point(it) }
    }
    val children: windows.ui.input.inking.analysis.IVectorView_IInkAnalysisNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_10(query(this@InkAnalysisInkWord.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_IInkAnalysisNode(it) }
    }
    val parent: windows.ui.input.inking.analysis.IInkAnalysisNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_11(query(this@InkAnalysisInkWord.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IInkAnalysisNode(it) }
    }
    fun getStrokeIds(): windows.ui.input.inking.analysis.IVectorView_UInt32? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_12(query(this@InkAnalysisInkWord.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_UInt32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4bd228adu, 0x83afu, 0x4034u, 0x8f3bf8687dfff436uL)
    }
}

private fun abiIInkAnalysisLine_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkAnalysisLine_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InkAnalysisLine(ptr: COpaquePointer) : Inspectable(ptr) {
    val recognizedText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisLine_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val indentLevel: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInkAnalysisLine_7(ptr, out.ptr))
        out.value
    }
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIInkAnalysisNode_6(query(this@InkAnalysisLine.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInkAnalysisNode_7(query(this@InkAnalysisLine.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value
    }
    val boundingRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkAnalysisNode_8(query(this@InkAnalysisLine.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out))
        windows.foundation.Rect.read(out)
    }
    val rotatedBoundingRect: windows.ui.input.inking.analysis.IVectorView_Point? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_9(query(this@InkAnalysisLine.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_Point(it) }
    }
    val children: windows.ui.input.inking.analysis.IVectorView_IInkAnalysisNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_10(query(this@InkAnalysisLine.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_IInkAnalysisNode(it) }
    }
    val parent: windows.ui.input.inking.analysis.IInkAnalysisNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_11(query(this@InkAnalysisLine.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IInkAnalysisNode(it) }
    }
    fun getStrokeIds(): windows.ui.input.inking.analysis.IVectorView_UInt32? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_12(query(this@InkAnalysisLine.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_UInt32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa06d048du, 0x2b8du, 0x4754u, 0xad5ad0871193a956uL)
    }
}

private fun abiIInkAnalysisListItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InkAnalysisListItem(ptr: COpaquePointer) : Inspectable(ptr) {
    val recognizedText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisListItem_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIInkAnalysisNode_6(query(this@InkAnalysisListItem.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInkAnalysisNode_7(query(this@InkAnalysisListItem.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value
    }
    val boundingRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkAnalysisNode_8(query(this@InkAnalysisListItem.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out))
        windows.foundation.Rect.read(out)
    }
    val rotatedBoundingRect: windows.ui.input.inking.analysis.IVectorView_Point? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_9(query(this@InkAnalysisListItem.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_Point(it) }
    }
    val children: windows.ui.input.inking.analysis.IVectorView_IInkAnalysisNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_10(query(this@InkAnalysisListItem.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_IInkAnalysisNode(it) }
    }
    val parent: windows.ui.input.inking.analysis.IInkAnalysisNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_11(query(this@InkAnalysisListItem.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IInkAnalysisNode(it) }
    }
    fun getStrokeIds(): windows.ui.input.inking.analysis.IVectorView_UInt32? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_12(query(this@InkAnalysisListItem.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_UInt32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb4e3c23fu, 0xc4c3u, 0x4c3au, 0xa1a69d85547ee586uL)
    }
}

class InkAnalysisNode(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIInkAnalysisNode_6(ptr, out.ptr))
        out.value
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInkAnalysisNode_7(ptr, out.ptr))
        out.value
    }
    val boundingRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkAnalysisNode_8(ptr, out))
        windows.foundation.Rect.read(out)
    }
    val rotatedBoundingRect: windows.ui.input.inking.analysis.IVectorView_Point? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_9(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_Point(it) }
    }
    val children: windows.ui.input.inking.analysis.IVectorView_IInkAnalysisNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_10(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_IInkAnalysisNode(it) }
    }
    val parent: windows.ui.input.inking.analysis.IInkAnalysisNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_11(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IInkAnalysisNode(it) }
    }
    fun getStrokeIds(): windows.ui.input.inking.analysis.IVectorView_UInt32? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_12(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_UInt32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)
    }
}

object InkAnalysisNodeKind {
    const val UnclassifiedInk: Int = 0
    const val Root: Int = 1
    const val WritingRegion: Int = 2
    const val Paragraph: Int = 3
    const val Line: Int = 4
    const val InkWord: Int = 5
    const val InkBullet: Int = 6
    const val InkDrawing: Int = 7
    const val ListItem: Int = 8
}

private fun abiIInkAnalysisParagraph_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InkAnalysisParagraph(ptr: COpaquePointer) : Inspectable(ptr) {
    val recognizedText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisParagraph_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIInkAnalysisNode_6(query(this@InkAnalysisParagraph.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInkAnalysisNode_7(query(this@InkAnalysisParagraph.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value
    }
    val boundingRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkAnalysisNode_8(query(this@InkAnalysisParagraph.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out))
        windows.foundation.Rect.read(out)
    }
    val rotatedBoundingRect: windows.ui.input.inking.analysis.IVectorView_Point? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_9(query(this@InkAnalysisParagraph.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_Point(it) }
    }
    val children: windows.ui.input.inking.analysis.IVectorView_IInkAnalysisNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_10(query(this@InkAnalysisParagraph.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_IInkAnalysisNode(it) }
    }
    val parent: windows.ui.input.inking.analysis.IInkAnalysisNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_11(query(this@InkAnalysisParagraph.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IInkAnalysisNode(it) }
    }
    fun getStrokeIds(): windows.ui.input.inking.analysis.IVectorView_UInt32? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_12(query(this@InkAnalysisParagraph.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_UInt32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd9ad045cu, 0xcd1u, 0x4dd4u, 0xa68beb1f12b3d727uL)
    }
}

private fun abiIInkAnalysisResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InkAnalysisResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInkAnalysisResult_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8948ba79u, 0xa243u, 0x4aa3u, 0xa2941f98bd0ff580uL)
    }
}

private fun abiIInkAnalysisRoot_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkAnalysisRoot_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class InkAnalysisRoot(ptr: COpaquePointer) : Inspectable(ptr) {
    val recognizedText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisRoot_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun findNodes(nodeKind: Int): windows.ui.input.inking.analysis.IVectorView_IInkAnalysisNode? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisRoot_7(ptr, nodeKind, out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_IInkAnalysisNode(it) }
    }
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIInkAnalysisNode_6(query(this@InkAnalysisRoot.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInkAnalysisNode_7(query(this@InkAnalysisRoot.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value
    }
    val boundingRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkAnalysisNode_8(query(this@InkAnalysisRoot.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out))
        windows.foundation.Rect.read(out)
    }
    val rotatedBoundingRect: windows.ui.input.inking.analysis.IVectorView_Point? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_9(query(this@InkAnalysisRoot.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_Point(it) }
    }
    val children: windows.ui.input.inking.analysis.IVectorView_IInkAnalysisNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_10(query(this@InkAnalysisRoot.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_IInkAnalysisNode(it) }
    }
    val parent: windows.ui.input.inking.analysis.IInkAnalysisNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_11(query(this@InkAnalysisRoot.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IInkAnalysisNode(it) }
    }
    fun getStrokeIds(): windows.ui.input.inking.analysis.IVectorView_UInt32? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_12(query(this@InkAnalysisRoot.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_UInt32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3fb6a3c4u, 0x2fdeu, 0x4061u, 0x8502a90f32545b84uL)
    }
}

object InkAnalysisStatus {
    const val Updated: Int = 0
    const val Unchanged: Int = 1
}

object InkAnalysisStrokeKind {
    const val Auto: Int = 0
    const val Writing: Int = 1
    const val Drawing: Int = 2
}

private fun abiIInkAnalysisWritingRegion_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InkAnalysisWritingRegion(ptr: COpaquePointer) : Inspectable(ptr) {
    val recognizedText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisWritingRegion_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIInkAnalysisNode_6(query(this@InkAnalysisWritingRegion.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInkAnalysisNode_7(query(this@InkAnalysisWritingRegion.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value
    }
    val boundingRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkAnalysisNode_8(query(this@InkAnalysisWritingRegion.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out))
        windows.foundation.Rect.read(out)
    }
    val rotatedBoundingRect: windows.ui.input.inking.analysis.IVectorView_Point? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_9(query(this@InkAnalysisWritingRegion.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_Point(it) }
    }
    val children: windows.ui.input.inking.analysis.IVectorView_IInkAnalysisNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_10(query(this@InkAnalysisWritingRegion.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_IInkAnalysisNode(it) }
    }
    val parent: windows.ui.input.inking.analysis.IInkAnalysisNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_11(query(this@InkAnalysisWritingRegion.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IInkAnalysisNode(it) }
    }
    fun getStrokeIds(): windows.ui.input.inking.analysis.IVectorView_UInt32? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalysisNode_12(query(this@InkAnalysisWritingRegion.ptr, guidOf(0x30831f05u, 0x5f64u, 0x4a2cu, 0xba374f4887879574uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IVectorView_UInt32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd6d6231u, 0xbd16u, 0x4663u, 0xb5ae941d3043ef5buL)
    }
}

private fun abiIInkAnalyzer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkAnalyzer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkAnalyzer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_InkStroke: CValue<GUID> get() = guidOf(0xbbc11401u, 0x89d0u, 0x5305u, 0xa3b336c887714b9buL)

val IID_IIterator_InkStroke: CValue<GUID> get() = guidOf(0x5608d5a9u, 0xe7e4u, 0x5a0bu, 0x941fb7fed76b35bfuL)

private fun abiIIterator_1_6_22278(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_22279(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_22280(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_InkStroke(ptr: COpaquePointer) : ComIterator<windows.ui.input.inking.InkStroke?>(ptr) {
    override val current: windows.ui.input.inking.InkStroke? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_22278(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.InkStroke(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_22279(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_22280(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5608d5a9u, 0xe7e4u, 0x5a0bu, 0x941fb7fed76b35bfuL)
    }
}

private fun abiIIterable_1_6_22281(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_InkStroke(ptr: COpaquePointer) : ComIterable<windows.ui.input.inking.InkStroke?>(ptr) {
    override fun first(): windows.ui.input.inking.analysis.IIterator_InkStroke? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_22281(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IIterator_InkStroke(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbbc11401u, 0x89d0u, 0x5305u, 0xa3b336c887714b9buL)
    }
}

private fun abiIInkAnalyzer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkAnalyzer_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIInkAnalyzer_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IIterable_UInt32: CValue<GUID> get() = guidOf(0x421d4b91u, 0xb13bu, 0x5f37u, 0xae54b5249bd80539uL)

val IID_IIterator_UInt32: CValue<GUID> get() = guidOf(0xf06a2739u, 0x9443u, 0x5ef0u, 0xb284dc5aff3e7d10uL)

class IIterator_UInt32(ptr: COpaquePointer) : ComIterator<UInt>(ptr) {
    override val current: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIIterator_1_6_22278(ptr, out.ptr))
        out.value
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_22279(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_22280(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf06a2739u, 0x9443u, 0x5ef0u, 0xb284dc5aff3e7d10uL)
    }
}

class IIterable_UInt32(ptr: COpaquePointer) : ComIterable<UInt>(ptr) {
    override fun first(): windows.ui.input.inking.analysis.IIterator_UInt32? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_22281(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.IIterator_UInt32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x421d4b91u, 0xb13bu, 0x5f37u, 0xae54b5249bd80539uL)
    }
}

private fun abiIInkAnalyzer_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkAnalyzer_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkAnalyzer_14(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

val IID_IAsyncOperation_InkAnalysisResult: CValue<GUID> get() = guidOf(0x2c46d1bdu, 0x6dbbu, 0x5007u, 0xba853d0106bddf50uL)

private fun abiIInkAnalyzer_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InkAnalyzer(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Input.Inking.Analysis.InkAnalyzer"))
    val analysisRoot: windows.ui.input.inking.analysis.InkAnalysisRoot? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkAnalyzer_6(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.analysis.InkAnalysisRoot(it) }
    }
    val isAnalyzing: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInkAnalyzer_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun addDataForStroke(stroke: windows.ui.input.inking.InkStroke?): Unit = memScoped {
        checkHresult(abiIInkAnalyzer_8(ptr, stroke?.ptr))
        Unit
    }
    fun addDataForStrokes(strokes: Inspectable?): Unit = memScoped {
        val q0 = strokes?.let { query(it.ptr, guidOf(0xbbc11401u, 0x89d0u, 0x5305u, 0xa3b336c887714b9buL)) }
        checkHresult(abiIInkAnalyzer_9(ptr, q0))
        Unit
    }
    fun clearDataForAllStrokes(): Unit = memScoped {
        checkHresult(abiIInkAnalyzer_10(ptr))
        Unit
    }
    fun removeDataForStroke(strokeId: UInt): Unit = memScoped {
        checkHresult(abiIInkAnalyzer_11(ptr, strokeId))
        Unit
    }
    fun removeDataForStrokes(strokeIds: Inspectable?): Unit = memScoped {
        val q0 = strokeIds?.let { query(it.ptr, guidOf(0x421d4b91u, 0xb13bu, 0x5f37u, 0xae54b5249bd80539uL)) }
        checkHresult(abiIInkAnalyzer_12(ptr, q0))
        Unit
    }
    fun replaceDataForStroke(stroke: windows.ui.input.inking.InkStroke?): Unit = memScoped {
        checkHresult(abiIInkAnalyzer_13(ptr, stroke?.ptr))
        Unit
    }
    fun setStrokeDataKind(strokeId: UInt, strokeKind: Int): Unit = memScoped {
        checkHresult(abiIInkAnalyzer_14(ptr, strokeId, strokeKind))
        Unit
    }
    suspend fun analyzeAsync(): windows.ui.input.inking.analysis.InkAnalysisResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInkAnalyzer_15(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa7ef2666u, 0x6fc4u, 0x568fu, 0xbbf319c1036a26bfuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.ui.input.inking.analysis.InkAnalysisResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf12b8f95u, 0x866u, 0x4dc5u, 0x8c77f88614dfe38cuL)
    }
}

