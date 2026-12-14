@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.graphics.directx.direct3d11

import kotlinx.cinterop.*
import windows.runtime.*

object Direct3DBindings {
    const val VertexBuffer: Int = 1
    const val IndexBuffer: Int = 2
    const val ConstantBuffer: Int = 4
    const val ShaderResource: Int = 8
    const val StreamOutput: Int = 16
    const val RenderTarget: Int = 32
    const val DepthStencil: Int = 64
    const val UnorderedAccess: Int = 128
    const val Decoder: Int = 512
    const val VideoEncoder: Int = 1024
}

data class Direct3DMultisampleDescription(val count: Int, val quality: Int) {
    fun write(memory: COpaquePointer) {
        fieldAt<IntVar>(memory, 0L).value = count
        fieldAt<IntVar>(memory, 4L).value = quality
    }

    companion object {
        fun read(memory: COpaquePointer): Direct3DMultisampleDescription = Direct3DMultisampleDescription(fieldAt<IntVar>(memory, 0L).value, fieldAt<IntVar>(memory, 4L).value)
    }
}

data class Direct3DSurfaceDescription(val width: Int, val height: Int, val format: Int, val multisampleDescription: windows.graphics.directx.direct3d11.Direct3DMultisampleDescription) {
    fun write(memory: COpaquePointer) {
        fieldAt<IntVar>(memory, 0L).value = width
        fieldAt<IntVar>(memory, 4L).value = height
        fieldAt<IntVar>(memory, 8L).value = format
        multisampleDescription.write(shifted(memory, 12L))
    }

    companion object {
        fun read(memory: COpaquePointer): Direct3DSurfaceDescription = Direct3DSurfaceDescription(fieldAt<IntVar>(memory, 0L).value, fieldAt<IntVar>(memory, 4L).value, fieldAt<IntVar>(memory, 8L).value, windows.graphics.directx.direct3d11.Direct3DMultisampleDescription.read(shifted(memory, 12L)))
    }
}

object Direct3DUsage {
    const val Default: Int = 0
    const val Immutable: Int = 1
    const val Dynamic: Int = 2
    const val Staging: Int = 3
}

private fun abiIDirect3DDevice_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IDirect3DDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    fun trim(): Unit = memScoped {
        checkHresult(abiIDirect3DDevice_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa37624abu, 0x8d5fu, 0x4650u, 0x9d3e9eae3d9bc670uL)
    }
}

private fun abiIDirect3DSurface_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IDirect3DSurface(ptr: COpaquePointer) : Inspectable(ptr) {
    val description: windows.graphics.directx.direct3d11.Direct3DSurfaceDescription get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIDirect3DSurface_6(ptr, out))
        windows.graphics.directx.direct3d11.Direct3DSurfaceDescription.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf4a146u, 0x13c1u, 0x4694u, 0xbee37abf15eaf586uL)
    }
}

