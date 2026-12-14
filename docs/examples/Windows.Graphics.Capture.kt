@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.graphics.capture.Direct3D11CaptureFramePool
import windows.graphics.capture.GraphicsCaptureItem
import windows.graphics.directx.DirectXPixelFormat
import windows.runtime.Inspectable
import windows.runtime.WindowsException
import windows.runtime.activationFactory
import windows.runtime.checkHresult
import windows.win32.graphics.direct3d.D3D_DRIVER_TYPE_HARDWARE
import windows.win32.graphics.direct3d11.D3D11CreateDevice
import windows.win32.graphics.direct3d11.D3D11_CREATE_DEVICE_BGRA_SUPPORT
import windows.win32.graphics.direct3d11.D3D11_SDK_VERSION
import windows.win32.graphics.direct3d11.ID3D11Device
import windows.win32.graphics.dxgi.IDXGIDevice
import windows.win32.system.threading.Sleep
import windows.win32.system.winrt.direct3d11.CreateDirect3D11DeviceFromDXGIDevice
import windows.win32.system.winrt.graphics.capture.IGraphicsCaptureItemInterop
import windows.win32.ui.windowsandmessaging.GetForegroundWindow

fun main() {
    val window = GetForegroundWindow()
    if (window == null) {
        println("no window is in the foreground")
        return
    }
    try {
        val device = direct3dDevice()
        try {
            println(captureOnce(window, device))
        } finally {
            device.release()
        }
    } catch (e: WindowsException) {
        println("cannot capture the window: ${e.message}")
    }
}

fun direct3dDevice(): Inspectable = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(D3D11CreateDevice(null, D3D_DRIVER_TYPE_HARDWARE, null, D3D11_CREATE_DEVICE_BGRA_SUPPORT, null, 0u, D3D11_SDK_VERSION, out.ptr, null, null))
    val device = ID3D11Device(out.value!!)
    try {
        val dxgi = IDXGIDevice(device.queryInterface(IDXGIDevice.IID))
        try {
            checkHresult(CreateDirect3D11DeviceFromDXGIDevice(dxgi.ptr, out.ptr))
        } finally {
            dxgi.release()
        }
    } finally {
        device.release()
    }
    Inspectable(out.value!!)
}

fun captureItem(window: COpaquePointer): GraphicsCaptureItem = memScoped {
    val interop = IGraphicsCaptureItemInterop(activationFactory("Windows.Graphics.Capture.GraphicsCaptureItem", IGraphicsCaptureItemInterop.IID))
    val out = alloc<COpaquePointerVar>()
    try {
        interop.CreateForWindow(window, GraphicsCaptureItem.IID.getPointer(this), out.ptr)
    } finally {
        interop.release()
    }
    GraphicsCaptureItem(out.value!!)
}

fun captureOnce(window: COpaquePointer, device: Inspectable): String {
    val item = captureItem(window)
    try {
        val pool = Direct3D11CaptureFramePool.createFreeThreaded(device, DirectXPixelFormat.B8G8R8A8UIntNormalized, 1, item.size)!!
        try {
            val session = pool.createCaptureSession(item)!!
            try {
                session.startCapture()
                return firstFrame(pool)
            } finally {
                session.close()
                session.release()
            }
        } finally {
            pool.close()
            pool.release()
        }
    } finally {
        item.release()
    }
}

fun firstFrame(pool: Direct3D11CaptureFramePool): String {
    repeat(100) {
        val frame = pool.tryGetNextFrame()
        if (frame != null) {
            try {
                val size = frame.contentSize
                return "captured a ${size.width} x ${size.height} frame of the foreground window"
            } finally {
                frame.close()
                frame.release()
            }
        }
        Sleep(10u)
    }
    return "no frame arrived within a second"
}
