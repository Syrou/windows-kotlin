@file:OptIn(ExperimentalForeignApi::class)

package recorder

import kotlinx.cinterop.*
import platform.windows.GetModuleHandleW
import platform.windows.Sleep
import windows.graphics.capture.Direct3D11CaptureFramePool
import windows.graphics.capture.GraphicsCaptureItem
import windows.graphics.capture.GraphicsCaptureSession
import windows.graphics.directx.DirectXPixelFormat
import windows.runtime.GUID
import windows.runtime.Inspectable
import windows.runtime.activationFactory
import windows.runtime.checkHresult
import windows.win32.graphics.direct3d.D3D_DRIVER_TYPE_HARDWARE
import windows.win32.graphics.direct3d10.ID3D10Multithread
import windows.win32.graphics.direct3d11.D3D11CreateDevice
import windows.win32.graphics.direct3d11.D3D11_BIND_RENDER_TARGET
import windows.win32.graphics.direct3d11.D3D11_BIND_SHADER_RESOURCE
import windows.win32.graphics.direct3d11.D3D11_BOX
import windows.win32.graphics.direct3d11.D3D11_CREATE_DEVICE_BGRA_SUPPORT
import windows.win32.graphics.direct3d11.D3D11_CREATE_DEVICE_VIDEO_SUPPORT
import windows.win32.graphics.direct3d11.D3D11_SDK_VERSION
import windows.win32.graphics.direct3d11.D3D11_TEXTURE2D_DESC
import windows.win32.graphics.direct3d11.D3D11_USAGE_DEFAULT
import windows.win32.graphics.direct3d11.ID3D11Device
import windows.win32.graphics.direct3d11.ID3D11DeviceContext
import windows.win32.graphics.direct3d11.ID3D11Texture2D
import windows.win32.graphics.dxgi.IDXGIDevice
import windows.win32.graphics.dxgi.common.DXGI_FORMAT_B8G8R8A8_UNORM
import windows.win32.graphics.gdi.CreateSolidBrush
import windows.win32.graphics.gdi.DeleteObject
import windows.win32.graphics.gdi.FillRect
import windows.win32.graphics.gdi.GetDC
import windows.win32.graphics.gdi.MONITOR_DEFAULTTOPRIMARY
import windows.win32.graphics.gdi.MonitorFromWindow
import windows.win32.graphics.gdi.ReleaseDC
import windows.win32.media.mediafoundation.IMF2DBuffer
import windows.win32.media.mediafoundation.IMFAttributes
import windows.win32.media.mediafoundation.IMFDXGIDeviceManager
import windows.win32.media.mediafoundation.IMFMediaBuffer
import windows.win32.media.mediafoundation.IMFMediaType
import windows.win32.media.mediafoundation.IMFSample
import windows.win32.media.mediafoundation.IMFSinkWriter
import windows.win32.media.mediafoundation.IMFSourceReader
import windows.win32.media.mediafoundation.MFCreateAttributes
import windows.win32.media.mediafoundation.MFCreateDXGIDeviceManager
import windows.win32.media.mediafoundation.MFCreateDXGISurfaceBuffer
import windows.win32.media.mediafoundation.MFCreateMediaType
import windows.win32.media.mediafoundation.MFCreateSample
import windows.win32.media.mediafoundation.MFCreateSinkWriterFromURL
import windows.win32.media.mediafoundation.MFCreateSourceReaderFromURL
import windows.win32.media.mediafoundation.MFMediaType_Video
import windows.win32.media.mediafoundation.MFSTARTUP_FULL
import windows.win32.media.mediafoundation.MFShutdown
import windows.win32.media.mediafoundation.MFStartup
import windows.win32.media.mediafoundation.MFTranscodeContainerType_MPEG4
import windows.win32.media.mediafoundation.MFVideoFormat_ARGB32
import windows.win32.media.mediafoundation.MFVideoFormat_H264
import windows.win32.media.mediafoundation.MFVideoInterlace_Progressive
import windows.win32.media.mediafoundation.MF_MT_AVG_BITRATE
import windows.win32.media.mediafoundation.MF_MT_FRAME_RATE
import windows.win32.media.mediafoundation.MF_MT_FRAME_SIZE
import windows.win32.media.mediafoundation.MF_MT_INTERLACE_MODE
import windows.win32.media.mediafoundation.MF_MT_MAJOR_TYPE
import windows.win32.media.mediafoundation.MF_MT_PIXEL_ASPECT_RATIO
import windows.win32.media.mediafoundation.MF_MT_SUBTYPE
import windows.win32.media.mediafoundation.MF_PD_DURATION
import windows.win32.media.mediafoundation.MF_READWRITE_ENABLE_HARDWARE_TRANSFORMS
import windows.win32.media.mediafoundation.MF_SINK_WRITER_D3D_MANAGER
import windows.win32.media.mediafoundation.MF_SOURCE_READERF_ENDOFSTREAM
import windows.win32.media.mediafoundation.MF_SOURCE_READER_FIRST_VIDEO_STREAM
import windows.win32.media.mediafoundation.MF_SOURCE_READER_MEDIASOURCE
import windows.win32.media.mediafoundation.MF_TRANSCODE_CONTAINERTYPE
import windows.win32.media.mediafoundation.MF_VERSION
import windows.win32.system.winrt.direct3d11.CreateDirect3D11DeviceFromDXGIDevice
import windows.win32.system.winrt.direct3d11.IDirect3DDxgiInterfaceAccess
import windows.win32.system.winrt.graphics.capture.IGraphicsCaptureItemInterop
import windows.win32.ui.windowsandmessaging.CreateWindowExW
import windows.win32.ui.windowsandmessaging.DefWindowProcW
import windows.win32.ui.windowsandmessaging.DestroyWindow
import windows.win32.ui.windowsandmessaging.DispatchMessageW
import windows.win32.ui.windowsandmessaging.FindWindowW
import windows.win32.ui.windowsandmessaging.GetDesktopWindow
import windows.win32.ui.windowsandmessaging.MSG
import windows.win32.ui.windowsandmessaging.PM_REMOVE
import windows.win32.ui.windowsandmessaging.PeekMessageW
import windows.win32.ui.windowsandmessaging.RegisterClassExW
import windows.win32.ui.windowsandmessaging.SW_SHOWNOACTIVATE
import windows.win32.ui.windowsandmessaging.ShowWindow
import windows.win32.ui.windowsandmessaging.TranslateMessage
import windows.win32.ui.windowsandmessaging.WNDCLASSEXW
import windows.win32.ui.windowsandmessaging.WS_OVERLAPPEDWINDOW
import kotlin.time.TimeMark
import kotlin.time.TimeSource

private const val DEMO_WIDTH = 640
private const val DEMO_HEIGHT = 480
private const val FIRST_FRAME_MS = 3000L

private const val USAGE = """screen-recorder records a window or the whole screen to an H.264 MP4 file.

  screen-recorder --screen | --window TITLE | --demo [--seconds N] [--fps N] [--out FILE]

  --screen         the primary screen
  --window TITLE   the window whose title is TITLE
  --demo           a window of its own that it paints while it records
  --seconds N      how long to record, 1 to 3600, 5 by default
  --fps N          frames per second, 1 to 120, 30 by default
  --out FILE       the file to write, recording.mp4 by default"""

private class Options(val window: String?, val demo: Boolean, val seconds: Int, val fps: Int, val output: String)

private val windowProc = staticCFunction { window: COpaquePointer?, message: UInt, w: ULong, l: Long -> DefWindowProcW(window, message, w, l) }

fun main(args: Array<String>) {
    val options = options(args.toList()) ?: return println(USAGE)
    val found = options.window?.let { title -> findWindow(title) ?: return println("screen-recorder: no window has the title \"$title\"") }
    checkHresult(MFStartup(MF_VERSION, MFSTARTUP_FULL))
    val demo = if (options.demo) openWindow() else null
    val gpu = Gpu()
    val capture = Capture(gpu, demo ?: found)
    val writer = Writer(gpu, options.output, capture.width, capture.height, options.fps)
    val fresh = record(options, gpu, capture, writer, demo)
    writer.finish()
    capture.close()
    demo?.let { DestroyWindow(it) }
    gpu.release()
    val what = if (options.window == null && !options.demo) "screen" else "window"
    println(if (fresh > 0) "capture: the $what's frames arrived" else "capture: no frame arrived")
    println(readBack(options.output))
    MFShutdown()
}

private fun options(args: List<String>): Options? {
    val values = HashMap<String, String>()
    var screen = false
    var demo = false
    var i = 0
    while (i < args.size) {
        when (val name = args[i]) {
            "--screen" -> screen = true
            "--demo" -> demo = true
            "--window", "--seconds", "--fps", "--out" -> {
                values[name] = args.getOrNull(i + 1) ?: return null
                i++
            }
            else -> return null
        }
        i++
    }
    val window = values["--window"]
    if (listOf(screen, demo, window != null).count { it } != 1) return null
    val seconds = number(values["--seconds"], 5, 1..3600) ?: return null
    val fps = number(values["--fps"], 30, 1..120) ?: return null
    return Options(window, demo, seconds, fps, values["--out"] ?: "recording.mp4")
}

private fun number(text: String?, default: Int, range: IntRange): Int? = if (text == null) default else text.toIntOrNull()?.takeIf { it in range }

private fun findWindow(title: String): COpaquePointer? = memScoped { FindWindowW(null, title.wcstr.getPointer(this)) }

private fun record(options: Options, gpu: Gpu, capture: Capture, writer: Writer, demo: COpaquePointer?): Int {
    val frameTime = 10_000_000L / options.fps
    var clock = TimeSource.Monotonic.markNow()
    var last: ID3D11Texture2D? = null
    var fresh = 0
    for (i in 0 until options.seconds * options.fps) {
        demo?.let { paint(it, i) }
        val frame = if (i == 0) capture.first() else capture.newest(clock, i * 1000L / options.fps)
        if (i == 0) clock = TimeSource.Monotonic.markNow()
        if (frame != null) {
            last?.release()
            last = frame
            fresh++
        }
        writer.write(gpu.copy(last, capture.width, capture.height), i * frameTime, frameTime)
    }
    last?.release()
    return fresh
}

private fun created(make: (CPointer<COpaquePointerVar>) -> Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(make(out.ptr))
    out.value!!
}

private fun openWindow(): COpaquePointer = memScoped {
    val name = "windows-kotlin screen recorder demo".wcstr.getPointer(this)
    val type = alloc<WNDCLASSEXW>()
    type.cbSize = sizeOf<WNDCLASSEXW>().toUInt()
    type.lpfnWndProc = windowProc
    type.hInstance = GetModuleHandleW(null)
    type.lpszClassName = name
    RegisterClassExW(type.ptr)
    val window = CreateWindowExW(0u, name, name, WS_OVERLAPPEDWINDOW, 40, 40, DEMO_WIDTH, DEMO_HEIGHT, null, null, type.hInstance, null)!!
    ShowWindow(window, SW_SHOWNOACTIVATE)
    window
}

private fun paint(window: COpaquePointer, i: Int) = memScoped {
    val dc = GetDC(window)
    val rect = allocArray<IntVar>(4)
    rect[2] = DEMO_WIDTH
    rect[3] = DEMO_HEIGHT
    val brush = CreateSolidBrush(((i * 2) % 256).toUInt() or ((255 - (i * 2) % 256) shl 8).toUInt() or (128 shl 16).toUInt())
    FillRect(dc, rect, brush)
    DeleteObject(brush)
    ReleaseDC(window, dc)
    val message = alloc<MSG>()
    while (PeekMessageW(message.ptr, null, 0u, 0u, PM_REMOVE) != 0) {
        TranslateMessage(message.ptr)
        DispatchMessageW(message.ptr)
    }
}

private class Gpu {
    val device: ID3D11Device
    val context: ID3D11DeviceContext
    val direct3d: Inspectable

    init {
        val made = memScoped {
            val d = alloc<COpaquePointerVar>()
            val c = alloc<COpaquePointerVar>()
            checkHresult(D3D11CreateDevice(null, D3D_DRIVER_TYPE_HARDWARE, null, D3D11_CREATE_DEVICE_BGRA_SUPPORT or D3D11_CREATE_DEVICE_VIDEO_SUPPORT, null, 0u, D3D11_SDK_VERSION, d.ptr, null, c.ptr))
            d.value!! to c.value!!
        }
        device = ID3D11Device(made.first)
        context = ID3D11DeviceContext(made.second)
        val multithread = ID3D10Multithread(device.queryInterface(ID3D10Multithread.IID))
        multithread.SetMultithreadProtected(1)
        multithread.release()
        val dxgi = IDXGIDevice(device.queryInterface(IDXGIDevice.IID))
        direct3d = Inspectable(created { CreateDirect3D11DeviceFromDXGIDevice(dxgi.ptr, it) })
        dxgi.release()
    }

    fun copy(source: ID3D11Texture2D?, width: Int, height: Int): ID3D11Texture2D = memScoped {
        val desc = alloc<D3D11_TEXTURE2D_DESC>()
        desc.Width = width.toUInt()
        desc.Height = height.toUInt()
        desc.MipLevels = 1u
        desc.ArraySize = 1u
        desc.Format = DXGI_FORMAT_B8G8R8A8_UNORM
        desc.SampleDesc.Count = 1u
        desc.Usage = D3D11_USAGE_DEFAULT
        desc.BindFlags = (D3D11_BIND_RENDER_TARGET or D3D11_BIND_SHADER_RESOURCE).toUInt()
        val texture = ID3D11Texture2D(created { device.CreateTexture2D(desc.ptr, null, it) })
        if (source != null) {
            val from = alloc<D3D11_TEXTURE2D_DESC>()
            source.GetDesc(from.ptr)
            val box = alloc<D3D11_BOX>()
            box.right = minOf(from.Width, width.toUInt())
            box.bottom = minOf(from.Height, height.toUInt())
            box.back = 1u
            context.CopySubresourceRegion(texture.ptr, 0u, 0u, 0u, 0u, source.ptr, 0u, box.ptr)
        }
        texture
    }

    fun release() {
        direct3d.release()
        context.release()
        device.release()
    }
}

private class Capture(gpu: Gpu, window: COpaquePointer?) {
    private val item = captureItem(window)
    private val pool: Direct3D11CaptureFramePool
    private val session: GraphicsCaptureSession
    val width: Int
    val height: Int

    init {
        val size = item.size
        width = size.width and 1.inv()
        height = size.height and 1.inv()
        pool = Direct3D11CaptureFramePool.createFreeThreaded(gpu.direct3d, DirectXPixelFormat.B8G8R8A8UIntNormalized, 2, size)!!
        session = pool.createCaptureSession(item)!!
        session.startCapture()
    }

    fun first(): ID3D11Texture2D? {
        val began = TimeSource.Monotonic.markNow()
        while (began.elapsedNow().inWholeMilliseconds < FIRST_FRAME_MS) {
            taken()?.let { return it }
            Sleep(2u)
        }
        return null
    }

    fun newest(clock: TimeMark, dueMs: Long): ID3D11Texture2D? {
        var newest: ID3D11Texture2D? = null
        while (true) {
            val frame = taken()
            if (frame != null) {
                newest?.release()
                newest = frame
            } else if (clock.elapsedNow().inWholeMilliseconds >= dueMs) {
                return newest
            } else {
                Sleep(2u)
            }
        }
    }

    private fun taken(): ID3D11Texture2D? {
        val frame = pool.tryGetNextFrame() ?: return null
        val surface = frame.surface!!
        val access = IDirect3DDxgiInterfaceAccess(surface.queryInterface(IDirect3DDxgiInterfaceAccess.IID))
        val texture = ID3D11Texture2D(memScoped { created { access.GetInterface(ID3D11Texture2D.IID.getPointer(this), it) } })
        access.release()
        surface.release()
        frame.close()
        frame.release()
        return texture
    }

    fun close() {
        session.close()
        pool.close()
        session.release()
        pool.release()
        item.release()
    }
}

private fun captureItem(window: COpaquePointer?): GraphicsCaptureItem {
    val interop = IGraphicsCaptureItemInterop(activationFactory("Windows.Graphics.Capture.GraphicsCaptureItem", IGraphicsCaptureItemInterop.IID))
    val item = memScoped {
        val iid = GraphicsCaptureItem.IID.getPointer(this)
        created { if (window != null) interop.CreateForWindow(window, iid, it) else interop.CreateForMonitor(MonitorFromWindow(GetDesktopWindow(), MONITOR_DEFAULTTOPRIMARY), iid, it) }
    }
    interop.release()
    return GraphicsCaptureItem(item)
}

private class Writer(gpu: Gpu, path: String, private val width: Int, private val height: Int, private val fps: Int) {
    private val manager: IMFDXGIDeviceManager
    private val writer: IMFSinkWriter
    private val stream: UInt

    init {
        manager = memScoped {
            val token = alloc<UIntVar>()
            val m = IMFDXGIDeviceManager(created { MFCreateDXGIDeviceManager(token.ptr, it) })
            m.ResetDevice(gpu.device.ptr, token.value)
            m
        }
        val attributes = IMFAttributes(created { MFCreateAttributes(it, 3u) })
        attributes.SetUnknown(MF_SINK_WRITER_D3D_MANAGER, manager.ptr)
        attributes.SetUINT32(MF_READWRITE_ENABLE_HARDWARE_TRANSFORMS, 1u)
        attributes.SetGUID(MF_TRANSCODE_CONTAINERTYPE, MFTranscodeContainerType_MPEG4)
        writer = memScoped { IMFSinkWriter(created { MFCreateSinkWriterFromURL(path.wcstr.getPointer(this), null, attributes.ptr, it) }) }
        attributes.release()
        val output = videoType(MFVideoFormat_H264)
        output.SetUINT32(MF_MT_AVG_BITRATE, (width.toLong() * height * fps / 6).toUInt())
        val input = videoType(MFVideoFormat_ARGB32)
        stream = memScoped {
            val index = alloc<UIntVar>()
            writer.AddStream(output.ptr, index.ptr)
            writer.SetInputMediaType(index.value, input.ptr, null)
            index.value
        }
        output.release()
        input.release()
        writer.BeginWriting()
    }

    fun write(texture: ID3D11Texture2D, time: Long, duration: Long) {
        val buffer = IMFMediaBuffer(created { MFCreateDXGISurfaceBuffer(ID3D11Texture2D.IID, texture.ptr, 0u, 0, it) })
        val planar = IMF2DBuffer(buffer.queryInterface(IMF2DBuffer.IID))
        val length = memScoped {
            val n = alloc<UIntVar>()
            planar.GetContiguousLength(n.ptr)
            n.value
        }
        planar.release()
        buffer.SetCurrentLength(length)
        val sample = IMFSample(created { MFCreateSample(it) })
        sample.AddBuffer(buffer.ptr)
        sample.SetSampleTime(time)
        sample.SetSampleDuration(duration)
        writer.WriteSample(stream, sample.ptr)
        sample.release()
        buffer.release()
        texture.release()
    }

    fun finish() {
        writer.Finalize()
        writer.release()
        manager.release()
    }

    private fun videoType(subtype: CValue<GUID>): IMFMediaType {
        val type = IMFMediaType(created { MFCreateMediaType(it) })
        type.SetGUID(MF_MT_MAJOR_TYPE, MFMediaType_Video)
        type.SetGUID(MF_MT_SUBTYPE, subtype)
        type.SetUINT32(MF_MT_INTERLACE_MODE, MFVideoInterlace_Progressive.toUInt())
        type.SetUINT64(MF_MT_FRAME_SIZE, (width.toULong() shl 32) or height.toULong())
        type.SetUINT64(MF_MT_FRAME_RATE, (fps.toULong() shl 32) or 1uL)
        type.SetUINT64(MF_MT_PIXEL_ASPECT_RATIO, (1uL shl 32) or 1uL)
        return type
    }
}

private fun readBack(path: String): String = memScoped {
    val reader = IMFSourceReader(created { MFCreateSourceReaderFromURL(path.wcstr.getPointer(this), null, it) })
    val value = allocArray<LongVar>(3)
    reader.GetPresentationAttribute(MF_SOURCE_READER_MEDIASOURCE.toUInt(), MF_PD_DURATION, value)
    val duration = value[1]
    val video = MF_SOURCE_READER_FIRST_VIDEO_STREAM.toUInt()
    val type = IMFMediaType(created { reader.GetNativeMediaType(video, 0u, it) })
    val subtype = alloc<GUID>()
    type.GetGUID(MF_MT_SUBTYPE, subtype.ptr)
    type.release()
    val h264 = alloc<GUID>()
    MFVideoFormat_H264.place(h264.ptr)
    val codec = if (subtype.Data1 == h264.Data1 && subtype.Data2 == h264.Data2 && subtype.Data3 == h264.Data3) "H.264" else "subtype ${subtype.Data1.toString(16)}"
    val flags = alloc<UIntVar>()
    val time = alloc<LongVar>()
    val sample = alloc<COpaquePointerVar>()
    var frames = 0
    while (true) {
        reader.ReadSample(video, 0u, null, flags.ptr, time.ptr, sample.ptr)
        sample.value?.let {
            frames++
            IMFSample(it).release()
        }
        sample.value = null
        if ((flags.value.toInt() and MF_SOURCE_READERF_ENDOFSTREAM) != 0) break
    }
    reader.release()
    "file: $codec, $frames frames, ${(duration + 5_000) / 10_000} ms"
}
