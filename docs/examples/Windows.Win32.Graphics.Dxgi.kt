@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.runtime.WindowsException
import windows.runtime.checkHresult
import windows.win32.graphics.dxgi.CreateDXGIFactory1
import windows.win32.graphics.dxgi.DXGI_ADAPTER_DESC1
import windows.win32.graphics.dxgi.DXGI_ADAPTER_FLAG_SOFTWARE
import windows.win32.graphics.dxgi.DXGI_ERROR_NOT_FOUND
import windows.win32.graphics.dxgi.IDXGIAdapter1
import windows.win32.graphics.dxgi.IDXGIFactory1

fun main() = memScoped {
    val created = alloc<COpaquePointerVar>()
    checkHresult(CreateDXGIFactory1(IDXGIFactory1.IID, created.ptr))
    val factory = IDXGIFactory1(created.value!!)
    val desc = alloc<DXGI_ADAPTER_DESC1>()
    try {
        var index = 0u
        while (true) {
            val adapter = adapterAt(factory, index++) ?: break
            try {
                adapter.GetDesc1(desc.ptr)
            } finally {
                adapter.release()
            }
            if (desc.Flags.toInt() and DXGI_ADAPTER_FLAG_SOFTWARE != 0) continue
            println("${desc.Description.toKString()}: ${desc.DedicatedVideoMemory shr 20} MB of video memory")
        }
    } finally {
        factory.release()
    }
}

fun adapterAt(factory: IDXGIFactory1, index: UInt): IDXGIAdapter1? = memScoped {
    val found = alloc<COpaquePointerVar>()
    try {
        factory.EnumAdapters1(index, found.ptr)
    } catch (e: WindowsException) {
        if (e.hresult == DXGI_ERROR_NOT_FOUND) return null
        throw e
    }
    IDXGIAdapter1(found.value!!)
}
