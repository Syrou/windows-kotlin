@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.COpaquePointerVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.alloc
import kotlinx.cinterop.memScoped
import kotlinx.cinterop.ptr
import kotlinx.cinterop.value
import platform.windows.Sleep
import windows.graphics.capture.Direct3D11CaptureFramePool
import windows.graphics.capture.GraphicsCaptureItem
import windows.graphics.directx.DirectXPixelFormat
import windows.runtime.Inspectable
import windows.runtime.activationFactory
import windows.runtime.checkHresult
import windows.win32.graphics.direct3d.D3D_DRIVER_TYPE_HARDWARE
import windows.win32.graphics.direct3d11.D3D11CreateDevice
import windows.win32.graphics.direct3d11.D3D11_CREATE_DEVICE_BGRA_SUPPORT
import windows.win32.graphics.direct3d11.D3D11_SDK_VERSION
import windows.win32.graphics.direct3d11.ID3D11Device
import windows.win32.graphics.dxgi.IDXGIDevice
import windows.win32.graphics.gdi.MONITOR_DEFAULTTOPRIMARY
import windows.win32.graphics.gdi.MonitorFromWindow
import windows.win32.system.winrt.direct3d11.CreateDirect3D11DeviceFromDXGIDevice
import windows.win32.system.winrt.graphics.capture.IGraphicsCaptureItemInterop
import windows.win32.ui.windowsandmessaging.GetDesktopWindow

fun main() {
    val device = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(D3D11CreateDevice(null, D3D_DRIVER_TYPE_HARDWARE, null, D3D11_CREATE_DEVICE_BGRA_SUPPORT, null, 0u, D3D11_SDK_VERSION, out.ptr, null, null))
        ID3D11Device(out.value!!)
    }
    val dxgi = IDXGIDevice(device.queryInterface(IDXGIDevice.IID))
    val direct3d = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(CreateDirect3D11DeviceFromDXGIDevice(dxgi.ptr, out.ptr))
        Inspectable(out.value!!)
    }
    dxgi.release()

    val interop = IGraphicsCaptureItemInterop(
        activationFactory("Windows.Graphics.Capture.GraphicsCaptureItem", IGraphicsCaptureItemInterop.IID)
    )
    val item = memScoped {
        val out = alloc<COpaquePointerVar>()
        val monitor = MonitorFromWindow(GetDesktopWindow(), MONITOR_DEFAULTTOPRIMARY)
        checkHresult(interop.CreateForMonitor(monitor, GraphicsCaptureItem.IID.getPointer(this), out.ptr))
        GraphicsCaptureItem(out.value!!)
    }
    interop.release()

    val pool = Direct3D11CaptureFramePool.createFreeThreaded(direct3d, DirectXPixelFormat.B8G8R8A8UIntNormalized, 2, item.size)!!
    val session = pool.createCaptureSession(item)!!
    session.startCapture()

    var frame = pool.tryGetNextFrame()
    var waited = 0
    while (frame == null && waited < 3000) {
        Sleep(10u)
        waited += 10
        frame = pool.tryGetNextFrame()
    }
    if (frame == null) {
        println("no frame arrived")
    } else {
        val size = frame.contentSize
        println("captured a ${size.width} x ${size.height} frame of the primary screen")
        frame.close()
        frame.release()
    }

    session.close()
    pool.close()
    session.release()
    pool.release()
    item.release()
    direct3d.release()
    device.release()
}
