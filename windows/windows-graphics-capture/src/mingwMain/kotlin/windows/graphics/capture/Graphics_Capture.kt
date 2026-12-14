@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.graphics.capture

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIDirect3D11CaptureFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirect3D11CaptureFrame_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirect3D11CaptureFrame_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_RectInt32: CValue<GUID> get() = guidOf(0x4f5e243fu, 0x3812u, 0x5200u, 0xb70c30dcfc61717buL)

private fun abiIVectorView_1_6_9990(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_9991(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_RectInt32(ptr: COpaquePointer) : ComVector<windows.graphics.RectInt32>(ptr) {
    override operator fun get(index: UInt): windows.graphics.RectInt32 = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIVectorView_1_6_9990(ptr, index, out))
        windows.graphics.RectInt32.read(out)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_9991(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f5e243fu, 0x3812u, 0x5200u, 0xb70c30dcfc61717buL)
    }
}

private fun abiIDirect3D11CaptureFrame2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirect3D11CaptureFrame2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirect3D11CaptureFrame3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_9995(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class Direct3D11CaptureFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    val surface: windows.graphics.directx.direct3d11.IDirect3DSurface? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDirect3D11CaptureFrame_6(ptr, out.ptr))
        out.value?.let { windows.graphics.directx.direct3d11.IDirect3DSurface(it) }
    }
    val systemRelativeTime: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDirect3D11CaptureFrame_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val contentSize: windows.graphics.SizeInt32 get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDirect3D11CaptureFrame_8(ptr, out))
        windows.graphics.SizeInt32.read(out)
    }
    val dirtyRegions: windows.graphics.capture.IVectorView_RectInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDirect3D11CaptureFrame2_6(query(this@Direct3D11CaptureFrame.ptr, guidOf(0x37869cfau, 0x2b48u, 0x5ebfu, 0x9afbdffd805defdbuL)), out.ptr))
        out.value?.let { windows.graphics.capture.IVectorView_RectInt32(it) }
    }
    val dirtyRegionMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDirect3D11CaptureFrame2_7(query(this@Direct3D11CaptureFrame.ptr, guidOf(0x37869cfau, 0x2b48u, 0x5ebfu, 0x9afbdffd805defdbuL)), out.ptr))
        out.value
    }
    val configurationIteration: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIDirect3D11CaptureFrame3_6(query(this@Direct3D11CaptureFrame.ptr, guidOf(0x71616dc8u, 0xfea5u, 0x5741u, 0xa3d8591acc39a9eeuL)), out.ptr))
        out.value
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_9995(query(this@Direct3D11CaptureFrame.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa50c623u, 0x38dau, 0x4b32u, 0xacf3fa9734ad800euL)
    }
}

private fun abiIDirect3D11CaptureFramePool_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3)

private fun abiIDirect3D11CaptureFramePool_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirect3D11CaptureFramePool_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDirect3D11CaptureFramePool_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirect3D11CaptureFramePoolStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: Long, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, address(a4))

private fun abiIDirect3D11CaptureFramePoolStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: Long, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, address(a4))

class Direct3D11CaptureFramePool(ptr: COpaquePointer) : Inspectable(ptr) {
    fun recreate(device: Inspectable?, pixelFormat: Int, numberOfBuffers: Int, size: windows.graphics.SizeInt32): Unit = memScoped {
        val q0 = device?.let { query(it.ptr, guidOf(0xa37624abu, 0x8d5fu, 0x4650u, 0x9d3e9eae3d9bc670uL)) }
        val s3 = allocArray<LongVar>(1)
        size.write(s3)
        checkHresult(abiIDirect3D11CaptureFramePool_6(ptr, q0, pixelFormat, numberOfBuffers, byValue(s3, 8L)))
        Unit
    }
    fun tryGetNextFrame(): windows.graphics.capture.Direct3D11CaptureFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDirect3D11CaptureFramePool_7(ptr, out.ptr))
        out.value?.let { windows.graphics.capture.Direct3D11CaptureFrame(it) }
    }
    fun onFrameArrived(handler: (windows.graphics.capture.Direct3D11CaptureFramePool?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x51a947f7u, 0x79cfu, 0x5a3eu, 0xa3a51289cfa6dfe8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.capture.Direct3D11CaptureFramePool(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun createCaptureSession(item: windows.graphics.capture.GraphicsCaptureItem?): windows.graphics.capture.GraphicsCaptureSession? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDirect3D11CaptureFramePool_10(ptr, item?.ptr, out.ptr))
        out.value?.let { windows.graphics.capture.GraphicsCaptureSession(it) }
    }
    val dispatcherQueue: windows.system.DispatcherQueue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDirect3D11CaptureFramePool_11(ptr, out.ptr))
        out.value?.let { windows.system.DispatcherQueue(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_9995(query(this@Direct3D11CaptureFramePool.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24eb6d22u, 0x1975u, 0x422eu, 0x82e7780dbd8ddf24uL)
        fun createFreeThreaded(device: Inspectable?, pixelFormat: Int, numberOfBuffers: Int, size: windows.graphics.SizeInt32): windows.graphics.capture.Direct3D11CaptureFramePool? = memScoped {
            val q0 = device?.let { query(it.ptr, guidOf(0xa37624abu, 0x8d5fu, 0x4650u, 0x9d3e9eae3d9bc670uL)) }
            val s3 = allocArray<LongVar>(1)
            size.write(s3)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDirect3D11CaptureFramePoolStatics2_6(factory("Windows.Graphics.Capture.Direct3D11CaptureFramePool", guidOf(0x589b103fu, 0x6bbcu, 0x5df5u, 0xa99102e28b3b66d5uL)), q0, pixelFormat, numberOfBuffers, byValue(s3, 8L), out.ptr))
            out.value?.let { windows.graphics.capture.Direct3D11CaptureFramePool(it) }
        }
    
        fun create(device: Inspectable?, pixelFormat: Int, numberOfBuffers: Int, size: windows.graphics.SizeInt32): windows.graphics.capture.Direct3D11CaptureFramePool? = memScoped {
            val q0 = device?.let { query(it.ptr, guidOf(0xa37624abu, 0x8d5fu, 0x4650u, 0x9d3e9eae3d9bc670uL)) }
            val s3 = allocArray<LongVar>(1)
            size.write(s3)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDirect3D11CaptureFramePoolStatics_6(factory("Windows.Graphics.Capture.Direct3D11CaptureFramePool", guidOf(0x7784056au, 0x67aau, 0x4d53u, 0xae541088d5a8ca21uL)), q0, pixelFormat, numberOfBuffers, byValue(s3, 8L), out.ptr))
            out.value?.let { windows.graphics.capture.Direct3D11CaptureFramePool(it) }
        }
    
    }
}

val IID_IAsyncOperation_AppCapabilityAccessStatus: CValue<GUID> get() = guidOf(0x827caf42u, 0x5fe6u, 0x5b5bu, 0x84cec44834134d3duL)

private fun abiIGraphicsCaptureAccessStatics_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class GraphicsCaptureAccess(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun requestAccessAsync(request: Int): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIGraphicsCaptureAccessStatics_6(factory("Windows.Graphics.Capture.GraphicsCaptureAccess", guidOf(0x743ed370u, 0x6ecu, 0x5040u, 0xa58a901f0f757095uL)), request, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x6ea0f2e9u, 0xbc97u, 0x58e8u, 0xa3a6c829b9e5f2aauL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
    }
}

object GraphicsCaptureAccessKind {
    const val Borderless: Int = 0
    const val Programmatic: Int = 1
}

object GraphicsCaptureDirtyRegionMode {
    const val ReportOnly: Int = 0
    const val ReportAndRender: Int = 1
}

private fun abiIGraphicsCaptureItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGraphicsCaptureItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGraphicsCaptureItemStatics2_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGraphicsCaptureItemStatics2_7(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGraphicsCaptureItemStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class GraphicsCaptureItem(ptr: COpaquePointer) : Inspectable(ptr) {
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGraphicsCaptureItem_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val size: windows.graphics.SizeInt32 get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGraphicsCaptureItem_7(ptr, out))
        windows.graphics.SizeInt32.read(out)
    }
    fun onClosed(handler: (windows.graphics.capture.GraphicsCaptureItem?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xe9c610c0u, 0xa68cu, 0x5bd9u, 0x80218589346eeee2uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.capture.GraphicsCaptureItem(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79c3f95bu, 0x31f7u, 0x4ec2u, 0xa464632ef5d30760uL)
        fun tryCreateFromWindowId(windowId: windows.ui.WindowId): windows.graphics.capture.GraphicsCaptureItem? = memScoped {
            val s0 = allocArray<LongVar>(1)
            windowId.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGraphicsCaptureItemStatics2_6(factory("Windows.Graphics.Capture.GraphicsCaptureItem", guidOf(0x3b92acc9u, 0xe584u, 0x5862u, 0xbf5c9c316c6d2dbbuL)), byValue(s0, 8L), out.ptr))
            out.value?.let { windows.graphics.capture.GraphicsCaptureItem(it) }
        }
    
        fun tryCreateFromDisplayId(displayId: windows.graphics.DisplayId): windows.graphics.capture.GraphicsCaptureItem? = memScoped {
            val s0 = allocArray<LongVar>(1)
            displayId.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGraphicsCaptureItemStatics2_7(factory("Windows.Graphics.Capture.GraphicsCaptureItem", guidOf(0x3b92acc9u, 0xe584u, 0x5862u, 0xbf5c9c316c6d2dbbuL)), byValue(s0, 8L), out.ptr))
            out.value?.let { windows.graphics.capture.GraphicsCaptureItem(it) }
        }
    
        fun createFromVisual(visual: windows.ui.composition.Visual?): windows.graphics.capture.GraphicsCaptureItem? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGraphicsCaptureItemStatics_6(factory("Windows.Graphics.Capture.GraphicsCaptureItem", guidOf(0xa87ebea5u, 0x457cu, 0x5788u, 0xab470cf1d3637e74uL)), visual?.ptr, out.ptr))
            out.value?.let { windows.graphics.capture.GraphicsCaptureItem(it) }
        }
    
    }
}

val IID_IAsyncOperation_GraphicsCaptureItem: CValue<GUID> get() = guidOf(0x1ccf2aeu, 0x1059u, 0x5d57u, 0xa8050a1dfc54cab9uL)

private fun abiIGraphicsCapturePicker_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GraphicsCapturePicker(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Graphics.Capture.GraphicsCapturePicker"))
    suspend fun pickSingleItemAsync(): windows.graphics.capture.GraphicsCaptureItem? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGraphicsCapturePicker_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x43004a3cu, 0xffe7u, 0x5352u, 0x85a67bc41b782fcauL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.capture.GraphicsCaptureItem(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5a1711b3u, 0xad79u, 0x4b4au, 0x93361318fdde3539uL)
    }
}

private fun abiIGraphicsCaptureSession_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGraphicsCaptureSession2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGraphicsCaptureSession2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGraphicsCaptureSession3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGraphicsCaptureSession3_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGraphicsCaptureSession4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGraphicsCaptureSession4_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGraphicsCaptureSession5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGraphicsCaptureSession5_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIGraphicsCaptureSession6_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGraphicsCaptureSession6_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGraphicsCaptureSession7_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGraphicsCaptureSessionStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GraphicsCaptureSession(ptr: COpaquePointer) : Inspectable(ptr) {
    fun startCapture(): Unit = memScoped {
        checkHresult(abiIGraphicsCaptureSession_6(ptr))
        Unit
    }
    var isCursorCaptureEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGraphicsCaptureSession2_6(query(this@GraphicsCaptureSession.ptr, guidOf(0x2c39ae40u, 0x7d2eu, 0x5044u, 0x804e8b6799d4cf9euL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIGraphicsCaptureSession2_7(query(this@GraphicsCaptureSession.ptr, guidOf(0x2c39ae40u, 0x7d2eu, 0x5044u, 0x804e8b6799d4cf9euL)), (if (value) 1 else 0).toUByte()))
        }
    var isBorderRequired: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGraphicsCaptureSession3_6(query(this@GraphicsCaptureSession.ptr, guidOf(0xf2cdd966u, 0x22aeu, 0x5ea1u, 0x95963a289344c3beuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIGraphicsCaptureSession3_7(query(this@GraphicsCaptureSession.ptr, guidOf(0xf2cdd966u, 0x22aeu, 0x5ea1u, 0x95963a289344c3beuL)), (if (value) 1 else 0).toUByte()))
        }
    var dirtyRegionMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGraphicsCaptureSession4_6(query(this@GraphicsCaptureSession.ptr, guidOf(0xae99813cu, 0xc257u, 0x5759u, 0x8ed0668c9b557ed4uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGraphicsCaptureSession4_7(query(this@GraphicsCaptureSession.ptr, guidOf(0xae99813cu, 0xc257u, 0x5759u, 0x8ed0668c9b557ed4uL)), value))
        }
    var minUpdateInterval: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGraphicsCaptureSession5_6(query(this@GraphicsCaptureSession.ptr, guidOf(0x67c0ea62u, 0x1f85u, 0x5061u, 0x925a239be0ac09cbuL)), out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIGraphicsCaptureSession5_7(query(this@GraphicsCaptureSession.ptr, guidOf(0x67c0ea62u, 0x1f85u, 0x5061u, 0x925a239be0ac09cbuL)), byValue(s0, 8L)))
        }
    var includeSecondaryWindows: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGraphicsCaptureSession6_6(query(this@GraphicsCaptureSession.ptr, guidOf(0xd7419236u, 0xbe20u, 0x5e9fu, 0xbcd6c4e98fd6afdcuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIGraphicsCaptureSession6_7(query(this@GraphicsCaptureSession.ptr, guidOf(0xd7419236u, 0xbe20u, 0x5e9fu, 0xbcd6c4e98fd6afdcuL)), (if (value) 1 else 0).toUByte()))
        }
    val configurationIteration: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIGraphicsCaptureSession7_6(query(this@GraphicsCaptureSession.ptr, guidOf(0x82d1aa4du, 0x4366u, 0x543eu, 0xa6d0a4805e6bcf2cuL)), out.ptr))
        out.value
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_9995(query(this@GraphicsCaptureSession.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x814e42a9u, 0xf70fu, 0x4ad7u, 0x939bfddcc6eb880duL)
        fun isSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGraphicsCaptureSessionStatics_6(factory("Windows.Graphics.Capture.GraphicsCaptureSession", guidOf(0x2224a540u, 0x5974u, 0x49aau, 0xb2320882536f4cb5uL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

val IID_IIterable_WindowId: CValue<GUID> get() = guidOf(0x745698bfu, 0x22adu, 0x5c0du, 0xb0e007d35a1c9719uL)

val IID_IIterator_WindowId: CValue<GUID> get() = guidOf(0xba0a30a1u, 0xc082u, 0x5671u, 0xac077aaa4f269670uL)

private fun abiIIterator_1_6_10022(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_10023(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_10024(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_WindowId(ptr: COpaquePointer) : ComIterator<windows.ui.WindowId>(ptr) {
    override val current: windows.ui.WindowId get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIIterator_1_6_10022(ptr, out))
        windows.ui.WindowId.read(out)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_10023(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_10024(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xba0a30a1u, 0xc082u, 0x5671u, 0xac077aaa4f269670uL)
    }
}

private fun abiIIterable_1_6_10025(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_WindowId(ptr: COpaquePointer) : ComIterable<windows.ui.WindowId>(ptr) {
    override fun first(): windows.graphics.capture.IIterator_WindowId? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_10025(ptr, out.ptr))
        out.value?.let { windows.graphics.capture.IIterator_WindowId(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x745698bfu, 0x22adu, 0x5c0du, 0xb0e007d35a1c9719uL)
    }
}

private fun abiIDisplayGraphicsCaptureSession_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_WindowId: CValue<GUID> get() = guidOf(0xf49e7371u, 0xb31au, 0x5620u, 0xa42e7e969003f0ffuL)

class IVectorView_WindowId(ptr: COpaquePointer) : ComVector<windows.ui.WindowId>(ptr) {
    override operator fun get(index: UInt): windows.ui.WindowId = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVectorView_1_6_9990(ptr, index, out))
        windows.ui.WindowId.read(out)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_9991(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf49e7371u, 0xb31au, 0x5620u, 0xa42e7e969003f0ffuL)
    }
}

private fun abiIDisplayGraphicsCaptureSession_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IDisplayGraphicsCaptureSession(ptr: COpaquePointer) : Inspectable(ptr) {
    fun setWindowExclusionList(excludedWindows: Inspectable?): ULong = memScoped {
        val q0 = excludedWindows?.let { query(it.ptr, guidOf(0x745698bfu, 0x22adu, 0x5c0du, 0xb0e007d35a1c9719uL)) }
        val out = alloc<ULongVar>()
        checkHresult(abiIDisplayGraphicsCaptureSession_6(ptr, q0, out.ptr))
        out.value
    }
    fun getWindowExclusionList(): windows.graphics.capture.IVectorView_WindowId? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayGraphicsCaptureSession_7(ptr, out.ptr))
        out.value?.let { windows.graphics.capture.IVectorView_WindowId(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb91f61bu, 0x218au, 0x587du, 0x85802701a74c0525uL)
    }
}

