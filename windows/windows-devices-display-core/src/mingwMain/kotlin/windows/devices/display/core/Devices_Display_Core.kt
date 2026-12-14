@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.display.core

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIDisplayAdapter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayAdapter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayAdapter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayAdapter_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayAdapter_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayAdapter_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayAdapter_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_Guid_Object: CValue<GUID> get() = guidOf(0xe4d2c732u, 0xbbc1u, 0x5ef4u, 0x869f5007ceb55f6euL)

private fun abiIMapView_2_7_5525(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IMapView_Guid_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_5525(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4d2c732u, 0xbbc1u, 0x5ef4u, 0x869f5007ceb55f6euL)
    }
}

private fun abiIDisplayAdapter_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayAdapter2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayAdapter2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayAdapterStatics_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

class DisplayAdapter(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: windows.graphics.DisplayAdapterId get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDisplayAdapter_6(ptr, out))
        windows.graphics.DisplayAdapterId.read(out)
    }
    val deviceInterfacePath: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayAdapter_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val sourceCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDisplayAdapter_8(ptr, out.ptr))
        out.value
    }
    val pciVendorId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDisplayAdapter_9(ptr, out.ptr))
        out.value
    }
    val pciDeviceId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDisplayAdapter_10(ptr, out.ptr))
        out.value
    }
    val pciSubSystemId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDisplayAdapter_11(ptr, out.ptr))
        out.value
    }
    val pciRevision: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDisplayAdapter_12(ptr, out.ptr))
        out.value
    }
    val properties: windows.devices.display.core.IMapView_Guid_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayAdapter_13(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.IMapView_Guid_Object(it) }
    }
    val isIndirectDisplayDevice: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayAdapter2_6(query(this@DisplayAdapter.ptr, guidOf(0x9ab49b18u, 0xb3c7u, 0x5546u, 0x8374a9127111edd8uL)), out.ptr))
        out.value.toInt() != 0
    }
    val preferredRenderAdapter: windows.devices.display.core.DisplayAdapter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayAdapter2_7(query(this@DisplayAdapter.ptr, guidOf(0x9ab49b18u, 0xb3c7u, 0x5546u, 0x8374a9127111edd8uL)), out.ptr))
        out.value?.let { windows.devices.display.core.DisplayAdapter(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa56f5287u, 0xf000u, 0x5f2eu, 0xb5ac3783a2b69af5uL)
        fun fromId(id: windows.graphics.DisplayAdapterId): windows.devices.display.core.DisplayAdapter? = memScoped {
            val s0 = allocArray<LongVar>(1)
            id.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDisplayAdapterStatics_6(factory("Windows.Devices.Display.Core.DisplayAdapter", guidOf(0x1dac3cdau, 0x481fu, 0x5469u, 0x847082c4ba680a28uL)), byValue(s0, 8L), out.ptr))
            out.value?.let { windows.devices.display.core.DisplayAdapter(it) }
        }
    
    }
}

object DisplayBitsPerChannel {
    const val None: Int = 0
    const val Bpc6: Int = 1
    const val Bpc8: Int = 2
    const val Bpc10: Int = 4
    const val Bpc12: Int = 8
    const val Bpc14: Int = 16
    const val Bpc16: Int = 32
}

private fun abiIDisplayDevice_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDisplayDevice_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDisplayDevice_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayDevice_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIDisplayDevice_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayDevice_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), address(a4))

private fun abiIDisplayDevice_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IIterable_RectInt32: CValue<GUID> get() = guidOf(0xd6222360u, 0xb82eu, 0x5eedu, 0x9eab2e275b36e47euL)

val IID_IIterator_RectInt32: CValue<GUID> get() = guidOf(0x1abdf3f6u, 0x23f1u, 0x55adu, 0xbabdf4cd908406e7uL)

private fun abiIIterator_1_6_5537(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_5538(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_5539(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_RectInt32(ptr: COpaquePointer) : ComIterator<windows.graphics.RectInt32>(ptr) {
    override val current: windows.graphics.RectInt32 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIIterator_1_6_5537(ptr, out))
        windows.graphics.RectInt32.read(out)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_5538(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_5539(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1abdf3f6u, 0x23f1u, 0x55adu, 0xbabdf4cd908406e7uL)
    }
}

private fun abiIIterable_1_6_5540(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_RectInt32(ptr: COpaquePointer) : ComIterable<windows.graphics.RectInt32>(ptr) {
    override fun first(): windows.devices.display.core.IIterator_RectInt32? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_5540(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.IIterator_RectInt32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd6222360u, 0xb82eu, 0x5eedu, 0x9eab2e275b36e47euL)
    }
}

private fun abiIDisplayDevice2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), address(a4), a5.toInt(), address(a6))

private fun abiIDisplayDeviceRenderAdapter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DisplayDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createScanoutSource(target: windows.devices.display.core.DisplayTarget?): windows.devices.display.core.DisplaySource? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayDevice_6(ptr, target?.ptr, out.ptr))
        out.value?.let { windows.devices.display.core.DisplaySource(it) }
    }
    fun createPrimary(target: windows.devices.display.core.DisplayTarget?, desc: windows.devices.display.core.DisplayPrimaryDescription?): windows.devices.display.core.DisplaySurface? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayDevice_7(ptr, target?.ptr, desc?.ptr, out.ptr))
        out.value?.let { windows.devices.display.core.DisplaySurface(it) }
    }
    fun createTaskPool(): windows.devices.display.core.DisplayTaskPool? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayDevice_8(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayTaskPool(it) }
    }
    fun createPeriodicFence(target: windows.devices.display.core.DisplayTarget?, offsetFromVBlank: windows.foundation.TimeSpan): windows.devices.display.core.DisplayFence? = memScoped {
        val s1 = allocArray<LongVar>(1)
        offsetFromVBlank.write(s1)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayDevice_9(ptr, target?.ptr, byValue(s1, 8L), out.ptr))
        out.value?.let { windows.devices.display.core.DisplayFence(it) }
    }
    fun waitForVBlank(source: windows.devices.display.core.DisplaySource?): Unit = memScoped {
        checkHresult(abiIDisplayDevice_10(ptr, source?.ptr))
        Unit
    }
    fun createSimpleScanout(pSource: windows.devices.display.core.DisplaySource?, pSurface: windows.devices.display.core.DisplaySurface?, SubResourceIndex: UInt, SyncInterval: UInt): windows.devices.display.core.DisplayScanout? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayDevice_11(ptr, pSource?.ptr, pSurface?.ptr, SubResourceIndex, SyncInterval, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayScanout(it) }
    }
    fun isCapabilitySupported(capability: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayDevice_12(ptr, capability, out.ptr))
        out.value.toInt() != 0
    }
    fun createSimpleScanoutWithDirtyRectsAndOptions(source: windows.devices.display.core.DisplaySource?, surface: windows.devices.display.core.DisplaySurface?, subresourceIndex: UInt, syncInterval: UInt, dirtyRects: Inspectable?, options: UInt): windows.devices.display.core.DisplayScanout? = memScoped {
        val q4 = dirtyRects?.let { query(it.ptr, guidOf(0xd6222360u, 0xb82eu, 0x5eedu, 0x9eab2e275b36e47euL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayDevice2_6(query(this@DisplayDevice.ptr, guidOf(0x3fefe50cu, 0x940u, 0x54bdu, 0xa02ff9c7a536ad60uL)), source?.ptr, surface?.ptr, subresourceIndex, syncInterval, q4, options, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayScanout(it) }
    }
    val renderAdapterId: windows.graphics.DisplayAdapterId get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDisplayDeviceRenderAdapter_6(query(this@DisplayDevice.ptr, guidOf(0x41c86ce5u, 0xb18fu, 0x573fu, 0x9d5970463115e4ccuL)), out))
        windows.graphics.DisplayAdapterId.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4c9b62cu, 0x335fu, 0x5731u, 0x8cb4c1ccd4731070uL)
    }
}

object DisplayDeviceCapability {
    const val FlipOverride: Int = 0
}

class DisplayFence(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4dcf9efu, 0x3406u, 0x5700u, 0x8fec77eba4c5a74buL)
    }
}

val IID_IVectorView_DisplayTarget: CValue<GUID> get() = guidOf(0x5011224du, 0x182du, 0x5d88u, 0xa56bd543c6be3621uL)

private fun abiIVectorView_1_6_5543(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_5544(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_DisplayTarget(ptr: COpaquePointer) : ComVector<windows.devices.display.core.DisplayTarget?>(ptr) {
    override operator fun get(index: UInt): windows.devices.display.core.DisplayTarget? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5543(ptr, index, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayTarget(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5544(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5011224du, 0x182du, 0x5d88u, 0xa56bd543c6be3621uL)
    }
}

private fun abiIDisplayManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_DisplayAdapter: CValue<GUID> get() = guidOf(0xb491b91fu, 0x2107u, 0x5c1cu, 0xaa6407f39803e64cuL)

class IVectorView_DisplayAdapter(ptr: COpaquePointer) : ComVector<windows.devices.display.core.DisplayAdapter?>(ptr) {
    override operator fun get(index: UInt): windows.devices.display.core.DisplayAdapter? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5543(ptr, index, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayAdapter(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5544(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb491b91fu, 0x2107u, 0x5c1cu, 0xaa6407f39803e64cuL)
    }
}

private fun abiIDisplayManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDisplayManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayManager_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_DisplayTarget: CValue<GUID> get() = guidOf(0xccb2e527u, 0x3a37u, 0x50fdu, 0x8d2859e9db8cf9d9uL)

val IID_IIterator_DisplayTarget: CValue<GUID> get() = guidOf(0x69f9407u, 0x81b5u, 0x526bu, 0x8c63cdf8ed207edeuL)

class IIterator_DisplayTarget(ptr: COpaquePointer) : ComIterator<windows.devices.display.core.DisplayTarget?>(ptr) {
    override val current: windows.devices.display.core.DisplayTarget? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_5537(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayTarget(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_5538(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_5539(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69f9407u, 0x81b5u, 0x526bu, 0x8c63cdf8ed207edeuL)
    }
}

class IIterable_DisplayTarget(ptr: COpaquePointer) : ComIterable<windows.devices.display.core.DisplayTarget?>(ptr) {
    override fun first(): windows.devices.display.core.IIterator_DisplayTarget? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_5540(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.IIterator_DisplayTarget(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xccb2e527u, 0x3a37u, 0x50fdu, 0x8d2859e9db8cf9d9uL)
    }
}

private fun abiIDisplayManager_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDisplayManager_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDisplayManager_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDisplayManager_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDisplayManager_23(self: COpaquePointer?): Int = method(self, 23).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDisplayManager_24(self: COpaquePointer?): Int = method(self, 24).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDisplayManager2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayManager3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIClosable_6_5558(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDisplayManagerStatics_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class DisplayManager(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getCurrentTargets(): windows.devices.display.core.IVectorView_DisplayTarget? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayManager_6(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.IVectorView_DisplayTarget(it) }
    }
    fun getCurrentAdapters(): windows.devices.display.core.IVectorView_DisplayAdapter? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayManager_7(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.IVectorView_DisplayAdapter(it) }
    }
    fun tryAcquireTarget(target: windows.devices.display.core.DisplayTarget?): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDisplayManager_8(ptr, target?.ptr, out.ptr))
        out.value
    }
    fun releaseTarget(target: windows.devices.display.core.DisplayTarget?): Unit = memScoped {
        checkHresult(abiIDisplayManager_9(ptr, target?.ptr))
        Unit
    }
    fun tryReadCurrentStateForAllTargets(): windows.devices.display.core.DisplayManagerResultWithState? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayManager_10(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayManagerResultWithState(it) }
    }
    fun tryAcquireTargetsAndReadCurrentState(targets: Inspectable?): windows.devices.display.core.DisplayManagerResultWithState? = memScoped {
        val q0 = targets?.let { query(it.ptr, guidOf(0xccb2e527u, 0x3a37u, 0x50fdu, 0x8d2859e9db8cf9d9uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayManager_11(ptr, q0, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayManagerResultWithState(it) }
    }
    fun tryAcquireTargetsAndCreateEmptyState(targets: Inspectable?): windows.devices.display.core.DisplayManagerResultWithState? = memScoped {
        val q0 = targets?.let { query(it.ptr, guidOf(0xccb2e527u, 0x3a37u, 0x50fdu, 0x8d2859e9db8cf9d9uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayManager_12(ptr, q0, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayManagerResultWithState(it) }
    }
    fun tryAcquireTargetsAndCreateSubstate(existingState: windows.devices.display.core.DisplayState?, targets: Inspectable?): windows.devices.display.core.DisplayManagerResultWithState? = memScoped {
        val q1 = targets?.let { query(it.ptr, guidOf(0xccb2e527u, 0x3a37u, 0x50fdu, 0x8d2859e9db8cf9d9uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayManager_13(ptr, existingState?.ptr, q1, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayManagerResultWithState(it) }
    }
    fun createDisplayDevice(adapter: windows.devices.display.core.DisplayAdapter?): windows.devices.display.core.DisplayDevice? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayManager_14(ptr, adapter?.ptr, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayDevice(it) }
    }
    fun onEnabled(handler: (windows.devices.display.core.DisplayManager?, windows.devices.display.core.DisplayManagerEnabledEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 15, 16, delegate2(guidOf(0xa92a0c2bu, 0xf309u, 0x5bc8u, 0xbf6947c844d6da41uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.display.core.DisplayManager(it) }
            val p1 = lent(a1) { windows.devices.display.core.DisplayManagerEnabledEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDisabled(handler: (windows.devices.display.core.DisplayManager?, windows.devices.display.core.DisplayManagerDisabledEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 17, 18, delegate2(guidOf(0xd836ed01u, 0xb36eu, 0x574cu, 0x92d886a1b80ba56duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.display.core.DisplayManager(it) }
            val p1 = lent(a1) { windows.devices.display.core.DisplayManagerDisabledEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onChanged(handler: (windows.devices.display.core.DisplayManager?, windows.devices.display.core.DisplayManagerChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 19, 20, delegate2(guidOf(0x4d7559du, 0x5bbdu, 0x5b73u, 0x8782c2ceea70bd5duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.display.core.DisplayManager(it) }
            val p1 = lent(a1) { windows.devices.display.core.DisplayManagerChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPathsFailedOrInvalidated(handler: (windows.devices.display.core.DisplayManager?, windows.devices.display.core.DisplayManagerPathsFailedOrInvalidatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 21, 22, delegate2(guidOf(0x28c6cddbu, 0x754fu, 0x574du, 0xac7dbe8d773dd4dduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.display.core.DisplayManager(it) }
            val p1 = lent(a1) { windows.devices.display.core.DisplayManagerPathsFailedOrInvalidatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIDisplayManager_23(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIDisplayManager_24(ptr))
        Unit
    }
    fun tryReadCurrentStateForModeQuery(): windows.devices.display.core.DisplayManagerResultWithState? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayManager2_6(query(this@DisplayManager.ptr, guidOf(0xe001ec1eu, 0x7eb1u, 0x597fu, 0x9a3014d3fe3714cduL)), out.ptr))
        out.value?.let { windows.devices.display.core.DisplayManagerResultWithState(it) }
    }
    fun createDisplayDeviceForIndirectAdapter(indirectAdapter: windows.devices.display.core.DisplayAdapter?, renderAdapter: windows.devices.display.core.DisplayAdapter?): windows.devices.display.core.DisplayDevice? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayManager3_6(query(this@DisplayManager.ptr, guidOf(0x6f14cb89u, 0x7f49u, 0x587du, 0x93ce77487cbcb530uL)), indirectAdapter?.ptr, renderAdapter?.ptr, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayDevice(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_5558(query(this@DisplayManager.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ed9245bu, 0x15ecu, 0x56e2u, 0x90727fe5084a31a7uL)
        fun create(options: UInt): windows.devices.display.core.DisplayManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDisplayManagerStatics_6(factory("Windows.Devices.Display.Core.DisplayManager", guidOf(0x2b6b9446u, 0xb999u, 0x5535u, 0x9d6953f092c780a1uL)), options, out.ptr))
            out.value?.let { windows.devices.display.core.DisplayManager(it) }
        }
    
    }
}

private fun abiIDisplayManagerChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayManagerChangedEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDisplayManagerChangedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DisplayManagerChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayManagerChangedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDisplayManagerChangedEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayManagerChangedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6abfa285u, 0x6ccau, 0x5731u, 0xbcdc42e5d2f5c50fuL)
    }
}

private fun abiIDisplayManagerDisabledEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayManagerDisabledEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDisplayManagerDisabledEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DisplayManagerDisabledEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayManagerDisabledEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDisplayManagerDisabledEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayManagerDisabledEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8726dde4u, 0x6793u, 0x5973u, 0xa11f5ffbc93fdb90uL)
    }
}

private fun abiIDisplayManagerEnabledEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayManagerEnabledEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDisplayManagerEnabledEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DisplayManagerEnabledEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayManagerEnabledEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDisplayManagerEnabledEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayManagerEnabledEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0cf3f6fu, 0x42fau, 0x59a2u, 0xb29726e1713de848uL)
    }
}

object DisplayManagerOptions {
    const val None: Int = 0
    const val EnforceSourceOwnership: Int = 1
    const val VirtualRefreshRateAware: Int = 2
}

private fun abiIDisplayManagerPathsFailedOrInvalidatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayManagerPathsFailedOrInvalidatedEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDisplayManagerPathsFailedOrInvalidatedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DisplayManagerPathsFailedOrInvalidatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayManagerPathsFailedOrInvalidatedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDisplayManagerPathsFailedOrInvalidatedEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayManagerPathsFailedOrInvalidatedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a65659u, 0x1decu, 0x5c15u, 0xb2a28fe9129869feuL)
    }
}

object DisplayManagerResult {
    const val Success: Int = 0
    const val UnknownFailure: Int = 1
    const val TargetAccessDenied: Int = 2
    const val TargetStale: Int = 3
    const val RemoteSessionNotSupported: Int = 4
}

private fun abiIDisplayManagerResultWithState_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayManagerResultWithState_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayManagerResultWithState_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DisplayManagerResultWithState(ptr: COpaquePointer) : Inspectable(ptr) {
    val errorCode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDisplayManagerResultWithState_6(ptr, out.ptr))
        out.value
    }
    val extendedErrorCode: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDisplayManagerResultWithState_7(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val state: windows.devices.display.core.DisplayState? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayManagerResultWithState_8(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayState(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8e656aa6u, 0x6614u, 0x54beu, 0xbfef4994547f7be1uL)
    }
}

private fun abiIDisplayModeInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayModeInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayModeInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayModeInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayModeInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class DisplayPresentationRate(val verticalSyncRate: windows.foundation.numerics.Rational, val verticalSyncsPerPresentation: Int) {
    fun write(memory: COpaquePointer) {
        verticalSyncRate.write(shifted(memory, 0L))
        fieldAt<IntVar>(memory, 8L).value = verticalSyncsPerPresentation
    }

    companion object {
        fun read(memory: COpaquePointer): DisplayPresentationRate = DisplayPresentationRate(windows.foundation.numerics.Rational.read(shifted(memory, 0L)), fieldAt<IntVar>(memory, 8L).value)
    }
}

private fun abiIDisplayModeInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayModeInfo_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDisplayModeInfo_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDisplayModeInfo_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayModeInfo2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DisplayModeInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val sourceResolution: windows.graphics.SizeInt32 get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDisplayModeInfo_6(ptr, out))
        windows.graphics.SizeInt32.read(out)
    }
    val isStereo: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayModeInfo_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val sourcePixelFormat: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDisplayModeInfo_8(ptr, out.ptr))
        out.value
    }
    val targetResolution: windows.graphics.SizeInt32 get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDisplayModeInfo_9(ptr, out))
        windows.graphics.SizeInt32.read(out)
    }
    val presentationRate: windows.devices.display.core.DisplayPresentationRate get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIDisplayModeInfo_10(ptr, out))
        windows.devices.display.core.DisplayPresentationRate.read(out)
    }
    val isInterlaced: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayModeInfo_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getWireFormatSupportedBitsPerChannel(encoding: Int): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDisplayModeInfo_12(ptr, encoding, out.ptr))
        out.value
    }
    fun isWireFormatSupported(wireFormat: windows.devices.display.core.DisplayWireFormat?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayModeInfo_13(ptr, wireFormat?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    val properties: windows.devices.display.core.IMapView_Guid_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayModeInfo_14(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.IMapView_Guid_Object(it) }
    }
    val physicalPresentationRate: windows.devices.display.core.DisplayPresentationRate get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIDisplayModeInfo2_6(query(this@DisplayModeInfo.ptr, guidOf(0xc86fa386u, 0xddbu, 0x5473u, 0xbfb04b7807b5f909uL)), out))
        windows.devices.display.core.DisplayPresentationRate.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x48d513a0u, 0xf79bu, 0x5a74u, 0xa05eda821f470868uL)
    }
}

object DisplayModeQueryOptions {
    const val None: Int = 0
    const val OnlyPreferredResolution: Int = 1
}

private fun abiIDisplayMuxDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayMuxDevice_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayMuxDevice_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayMuxDevice_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayMuxDevice_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayMuxDevice_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayMuxDevice_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDisplayMuxDevice_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayMuxDeviceStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_DisplayMuxDevice: CValue<GUID> get() = guidOf(0x66c3b59u, 0x99bu, 0x5f37u, 0x89eb1d54fd93e9b3uL)

private fun abiIDisplayMuxDeviceStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class DisplayMuxDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayMuxDevice_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isActive: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayMuxDevice_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getAvailableMuxTargets(): windows.devices.display.core.IVectorView_DisplayTarget? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayMuxDevice_8(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.IVectorView_DisplayTarget(it) }
    }
    val currentTarget: windows.devices.display.core.DisplayTarget? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayMuxDevice_9(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayTarget(it) }
    }
    val preferredTarget: windows.devices.display.core.DisplayTarget? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayMuxDevice_10(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayTarget(it) }
    }
    val isAutomaticTargetSwitchingEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayMuxDevice_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun setPreferredTarget(target: windows.devices.display.core.DisplayTarget?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDisplayMuxDevice_12(ptr, target?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun setAutomaticTargetSwitching(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDisplayMuxDevice_13(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun onChanged(handler: (windows.devices.display.core.DisplayMuxDevice?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xf63ed5f6u, 0xc9fbu, 0x5876u, 0x9e02a31a9fee1157uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.display.core.DisplayMuxDevice(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_5558(query(this@DisplayMuxDevice.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd81c4925u, 0x83ddu, 0x52c9u, 0xab4ee0833fc75068uL)
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDisplayMuxDeviceStatics_6(factory("Windows.Devices.Display.Core.DisplayMuxDevice", guidOf(0x7b37a64au, 0x465u, 0x53dau, 0xbaee70028480ced0uL)), out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceInterfaceId: String): windows.devices.display.core.DisplayMuxDevice? {
            val operation = memScoped {
                val h0 = hstringOf(deviceInterfaceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDisplayMuxDeviceStatics_7(factory("Windows.Devices.Display.Core.DisplayMuxDevice", guidOf(0x7b37a64au, 0x465u, 0x53dau, 0xbaee70028480ced0uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x61c7b405u, 0xe1e1u, 0x53b9u, 0xa4404bae01636d23uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.display.core.DisplayMuxDevice(it) }
                }
            }
        }
    
    }
}

private fun abiIDisplayPath_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPath_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPath_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_SizeInt32: CValue<GUID> get() = guidOf(0xb77aa86du, 0x2d6eu, 0x55f1u, 0x8f9964ac5c05328buL)

private fun abiIReference_1_6_5598(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_SizeInt32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.graphics.SizeInt32 get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_5598(ptr, out))
        windows.graphics.SizeInt32.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb77aa86du, 0x2d6eu, 0x55f1u, 0x8f9964ac5c05328buL)
    }
}

private fun abiIDisplayPath_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPath_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPath_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPath_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDisplayPath_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPath_14(self: COpaquePointer?, a0: UByte): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDisplayPath_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPath_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_DisplayPresentationRate: CValue<GUID> get() = guidOf(0x8882ddbu, 0xa981u, 0x5887u, 0xb751106993d66229uL)

class IReference_DisplayPresentationRate(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.devices.display.core.DisplayPresentationRate get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIReference_1_6_5598(ptr, out))
        windows.devices.display.core.DisplayPresentationRate.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8882ddbu, 0xa981u, 0x5887u, 0xb751106993d66229uL)
    }
}

private fun abiIDisplayPath_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPath_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Boolean: CValue<GUID> get() = guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)

class IReference_Boolean(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReference_1_6_5598(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)
    }
}

private fun abiIDisplayPath_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPath_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPath_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPath_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPath_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPath_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDisplayPath_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPath_26(self: COpaquePointer?, a0: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

val IID_IVectorView_DisplayModeInfo: CValue<GUID> get() = guidOf(0x339be624u, 0xf7dcu, 0x562cu, 0xb5d21b4405bdb7e2uL)

class IVectorView_DisplayModeInfo(ptr: COpaquePointer) : ComVector<windows.devices.display.core.DisplayModeInfo?>(ptr) {
    override operator fun get(index: UInt): windows.devices.display.core.DisplayModeInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5543(ptr, index, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayModeInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5544(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x339be624u, 0xf7dcu, 0x562cu, 0xb5d21b4405bdb7e2uL)
    }
}

private fun abiIDisplayPath_27(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDisplayPath_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMap_Guid_Object: CValue<GUID> get() = guidOf(0x5ee3189cu, 0x7dbfu, 0x5998u, 0xad075414fb82567cuL)

private fun abiIMap_2_7_5619(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_9_5620(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_5621(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IMap_Guid_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_5619(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.display.core.IMapView_Guid_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_5620(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.IMapView_Guid_Object(it) }
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_5621(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ee3189cu, 0x7dbfu, 0x5998u, 0xad075414fb82567cuL)
    }
}

private fun abiIDisplayPath_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPath2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPath2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DisplayPath(ptr: COpaquePointer) : Inspectable(ptr) {
    val view: windows.devices.display.core.DisplayView? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayPath_6(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayView(it) }
    }
    val target: windows.devices.display.core.DisplayTarget? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayPath_7(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayTarget(it) }
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDisplayPath_8(ptr, out.ptr))
        out.value
    }
    var sourceResolution: windows.devices.display.core.IReference_SizeInt32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayPath_9(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.IReference_SizeInt32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xb77aa86du, 0x2d6eu, 0x55f1u, 0x8f9964ac5c05328buL)) }
            checkHresult(abiIDisplayPath_10(ptr, q0))
        }
    var sourcePixelFormat: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDisplayPath_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDisplayPath_12(ptr, value))
        }
    var isStereo: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayPath_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDisplayPath_14(ptr, (if (value) 1 else 0).toUByte()))
        }
    var targetResolution: windows.devices.display.core.IReference_SizeInt32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayPath_15(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.IReference_SizeInt32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xb77aa86du, 0x2d6eu, 0x55f1u, 0x8f9964ac5c05328buL)) }
            checkHresult(abiIDisplayPath_16(ptr, q0))
        }
    var presentationRate: windows.devices.display.core.IReference_DisplayPresentationRate?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayPath_17(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.IReference_DisplayPresentationRate(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x8882ddbu, 0xa981u, 0x5887u, 0xb751106993d66229uL)) }
            checkHresult(abiIDisplayPath_18(ptr, q0))
        }
    var isInterlaced: windows.devices.display.core.IReference_Boolean?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayPath_19(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.IReference_Boolean(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)) }
            checkHresult(abiIDisplayPath_20(ptr, q0))
        }
    var wireFormat: windows.devices.display.core.DisplayWireFormat?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayPath_21(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayWireFormat(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIDisplayPath_22(ptr, value?.ptr))
        }
    var rotation: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDisplayPath_23(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDisplayPath_24(ptr, value))
        }
    var scaling: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDisplayPath_25(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDisplayPath_26(ptr, value))
        }
    fun findModes(flags: UInt): windows.devices.display.core.IVectorView_DisplayModeInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayPath_27(ptr, flags, out.ptr))
        out.value?.let { windows.devices.display.core.IVectorView_DisplayModeInfo(it) }
    }
    fun applyPropertiesFromMode(modeResult: windows.devices.display.core.DisplayModeInfo?): Unit = memScoped {
        checkHresult(abiIDisplayPath_28(ptr, modeResult?.ptr))
        Unit
    }
    val properties: windows.devices.display.core.IMap_Guid_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayPath_29(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.IMap_Guid_Object(it) }
    }
    var physicalPresentationRate: windows.devices.display.core.IReference_DisplayPresentationRate?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayPath2_6(query(this@DisplayPath.ptr, guidOf(0xf32459c5u, 0xe994u, 0x570bu, 0x9ec8ef42c35a8547uL)), out.ptr))
        out.value?.let { windows.devices.display.core.IReference_DisplayPresentationRate(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x8882ddbu, 0xa981u, 0x5887u, 0xb751106993d66229uL)) }
            checkHresult(abiIDisplayPath2_7(query(this@DisplayPath.ptr, guidOf(0xf32459c5u, 0xe994u, 0x570bu, 0x9ec8ef42c35a8547uL)), q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb3dfd64au, 0x7460u, 0x5cdeu, 0x811bd5ae9f3d9f84uL)
    }
}

object DisplayPathScaling {
    const val Identity: Int = 0
    const val Centered: Int = 1
    const val Stretched: Int = 2
    const val AspectRatioStretched: Int = 3
    const val Custom: Int = 4
    const val DriverPreferred: Int = 5
}

object DisplayPathStatus {
    const val Unknown: Int = 0
    const val Succeeded: Int = 1
    const val Pending: Int = 2
    const val Failed: Int = 3
    const val FailedAsync: Int = 4
    const val InvalidatedAsync: Int = 5
}

object DisplayPresentStatus {
    const val Success: Int = 0
    const val SourceStatusPreventedPresent: Int = 1
    const val ScanoutInvalid: Int = 2
    const val SourceInvalid: Int = 3
    const val DeviceInvalid: Int = 4
    const val UnknownFailure: Int = 5
}

private fun abiIDisplayPrimaryDescription_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPrimaryDescription_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPrimaryDescription_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPrimaryDescription_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPrimaryDescription_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPrimaryDescription_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPrimaryDescription_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_IKeyValuePair_Guid_Object: CValue<GUID> get() = guidOf(0xf3b20528u, 0xe3b3u, 0x5331u, 0xb2d00c2623aee785uL)

val IID_IIterator_IKeyValuePair_Guid_Object: CValue<GUID> get() = guidOf(0x4f25059au, 0xb9au, 0x5f25u, 0x9b9e4b9f1d22ff65uL)

val IID_IKeyValuePair_Guid_Object: CValue<GUID> get() = guidOf(0x3bda1540u, 0xd089u, 0x5a1au, 0x8f0d94eba8068e58uL)

private fun abiIKeyValuePair_2_7_5632(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IKeyValuePair_Guid_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_5632(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3bda1540u, 0xd089u, 0x5a1au, 0x8f0d94eba8068e58uL)
    }
}

class IIterator_IKeyValuePair_Guid_Object(ptr: COpaquePointer) : ComIterator<windows.devices.display.core.IKeyValuePair_Guid_Object?>(ptr) {
    override val current: windows.devices.display.core.IKeyValuePair_Guid_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_5537(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.IKeyValuePair_Guid_Object(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_5538(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_5539(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f25059au, 0xb9au, 0x5f25u, 0x9b9e4b9f1d22ff65uL)
    }
}

class IIterable_IKeyValuePair_Guid_Object(ptr: COpaquePointer) : ComIterable<windows.devices.display.core.IKeyValuePair_Guid_Object?>(ptr) {
    override fun first(): windows.devices.display.core.IIterator_IKeyValuePair_Guid_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_5540(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.IIterator_IKeyValuePair_Guid_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf3b20528u, 0xe3b3u, 0x5331u, 0xb2d00c2623aee785uL)
    }
}

private fun abiIDisplayPrimaryDescriptionStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: Int, a4: Int, a5: UByte, a6: Long, a7: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3, a4, a5.toInt(), a6, address(a7))

private fun abiIDisplayPrimaryDescriptionFactory_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: Int, a4: UByte, a5: Long, a6: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2, a3, a4.toInt(), a5, address(a6))

class DisplayPrimaryDescription(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(width: UInt, height: UInt, pixelFormat: Int, colorSpace: Int, isStereo: Boolean, multisampleDescription: windows.graphics.directx.direct3d11.Direct3DMultisampleDescription) : this(newDisplayPrimaryDescription0(width, height, pixelFormat, colorSpace, isStereo, multisampleDescription))
    val width: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDisplayPrimaryDescription_6(ptr, out.ptr))
        out.value
    }
    val height: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDisplayPrimaryDescription_7(ptr, out.ptr))
        out.value
    }
    val format: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDisplayPrimaryDescription_8(ptr, out.ptr))
        out.value
    }
    val colorSpace: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDisplayPrimaryDescription_9(ptr, out.ptr))
        out.value
    }
    val isStereo: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayPrimaryDescription_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val multisampleDescription: windows.graphics.directx.direct3d11.Direct3DMultisampleDescription get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDisplayPrimaryDescription_11(ptr, out))
        windows.graphics.directx.direct3d11.Direct3DMultisampleDescription.read(out)
    }
    val properties: windows.devices.display.core.IMapView_Guid_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayPrimaryDescription_12(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.IMapView_Guid_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x872591d2u, 0xd533u, 0x50ffu, 0xa85e06696194b77cuL)
        fun createWithProperties(extraProperties: Inspectable?, width: UInt, height: UInt, pixelFormat: Int, colorSpace: Int, isStereo: Boolean, multisampleDescription: windows.graphics.directx.direct3d11.Direct3DMultisampleDescription): windows.devices.display.core.DisplayPrimaryDescription? = memScoped {
            val q0 = extraProperties?.let { query(it.ptr, guidOf(0xf3b20528u, 0xe3b3u, 0x5331u, 0xb2d00c2623aee785uL)) }
            val s6 = allocArray<LongVar>(1)
            multisampleDescription.write(s6)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDisplayPrimaryDescriptionStatics_6(factory("Windows.Devices.Display.Core.DisplayPrimaryDescription", guidOf(0xe60e4cfbu, 0x36c9u, 0x56ddu, 0x8fa16ff8c4e0ff07uL)), q0, width, height, pixelFormat, colorSpace, (if (isStereo) 1 else 0).toUByte(), byValue(s6, 8L), out.ptr))
            out.value?.let { windows.devices.display.core.DisplayPrimaryDescription(it) }
        }
    
    }
}

private fun newDisplayPrimaryDescription0(width: UInt, height: UInt, pixelFormat: Int, colorSpace: Int, isStereo: Boolean, multisampleDescription: windows.graphics.directx.direct3d11.Direct3DMultisampleDescription): COpaquePointer = memScoped {
    val s5 = allocArray<LongVar>(1)
    multisampleDescription.write(s5)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIDisplayPrimaryDescriptionFactory_6(factory("Windows.Devices.Display.Core.DisplayPrimaryDescription", guidOf(0x1a6aff7bu, 0x3637u, 0x5c46u, 0xb47976d576216e65uL)), width, height, pixelFormat, colorSpace, (if (isStereo) 1 else 0).toUByte(), byValue(s5, 8L), out.ptr))
    out.value!!
}

object DisplayRotation {
    const val None: Int = 0
    const val Clockwise90Degrees: Int = 1
    const val Clockwise180Degrees: Int = 2
    const val Clockwise270Degrees: Int = 3
}

class DisplayScanout(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3051828u, 0x1ba5u, 0x50e7u, 0x8a39bb1fd2f4f8b9uL)
    }
}

object DisplayScanoutOptions {
    const val None: Int = 0
    const val AllowTearing: Int = 2
}

private fun abiIDisplaySource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplaySource_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplaySource2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DisplaySource(ptr: COpaquePointer) : Inspectable(ptr) {
    val adapterId: windows.graphics.DisplayAdapterId get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDisplaySource_6(ptr, out))
        windows.graphics.DisplayAdapterId.read(out)
    }
    val sourceId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDisplaySource_7(ptr, out.ptr))
        out.value
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDisplaySource2_6(query(this@DisplaySource.ptr, guidOf(0x71e18952u, 0xb321u, 0x5af4u, 0xbfe803fbea31e40duL)), out.ptr))
        out.value
    }
    fun onStatusChanged(handler: (windows.devices.display.core.DisplaySource?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@DisplaySource.ptr, guidOf(0x71e18952u, 0xb321u, 0x5af4u, 0xbfe803fbea31e40duL)), 7, 8, delegate2(guidOf(0x65f431e8u, 0xefc4u, 0x552fu, 0x8404321531583839uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.display.core.DisplaySource(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xecd15fc1u, 0xeadcu, 0x51bcu, 0x971d3bc628db2dd4uL)
    }
}

object DisplaySourceStatus {
    const val Active: Int = 0
    const val PoweredOff: Int = 1
    const val Invalid: Int = 2
    const val OwnedByAnotherDevice: Int = 3
    const val Unowned: Int = 4
}

private fun abiIDisplayState_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayState_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayState_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_DisplayView: CValue<GUID> get() = guidOf(0x442a33f9u, 0x7b39u, 0x5c9eu, 0x84d7b43cf55171d4uL)

class IVectorView_DisplayView(ptr: COpaquePointer) : ComVector<windows.devices.display.core.DisplayView?>(ptr) {
    override operator fun get(index: UInt): windows.devices.display.core.DisplayView? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5543(ptr, index, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayView(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5544(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x442a33f9u, 0x7b39u, 0x5c9eu, 0x84d7b43cf55171d4uL)
    }
}

private fun abiIDisplayState_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayState_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayState_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDisplayState_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDisplayState_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDisplayState_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDisplayState_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDisplayState_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayState_17(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDisplayState_18(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDisplayState_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DisplayState(ptr: COpaquePointer) : Inspectable(ptr) {
    val isReadOnly: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayState_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isStale: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayState_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val targets: windows.devices.display.core.IVectorView_DisplayTarget? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayState_8(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.IVectorView_DisplayTarget(it) }
    }
    val views: windows.devices.display.core.IVectorView_DisplayView? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayState_9(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.IVectorView_DisplayView(it) }
    }
    val properties: windows.devices.display.core.IMap_Guid_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayState_10(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.IMap_Guid_Object(it) }
    }
    fun connectTarget(target: windows.devices.display.core.DisplayTarget?): windows.devices.display.core.DisplayPath? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayState_11(ptr, target?.ptr, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayPath(it) }
    }
    fun connectTarget(target: windows.devices.display.core.DisplayTarget?, view: windows.devices.display.core.DisplayView?): windows.devices.display.core.DisplayPath? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayState_12(ptr, target?.ptr, view?.ptr, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayPath(it) }
    }
    fun canConnectTargetToView(target: windows.devices.display.core.DisplayTarget?, view: windows.devices.display.core.DisplayView?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayState_13(ptr, target?.ptr, view?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getViewForTarget(target: windows.devices.display.core.DisplayTarget?): windows.devices.display.core.DisplayView? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayState_14(ptr, target?.ptr, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayView(it) }
    }
    fun getPathForTarget(target: windows.devices.display.core.DisplayTarget?): windows.devices.display.core.DisplayPath? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayState_15(ptr, target?.ptr, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayPath(it) }
    }
    fun disconnectTarget(target: windows.devices.display.core.DisplayTarget?): Unit = memScoped {
        checkHresult(abiIDisplayState_16(ptr, target?.ptr))
        Unit
    }
    fun tryFunctionalize(options: UInt): windows.devices.display.core.DisplayStateOperationResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayState_17(ptr, options, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayStateOperationResult(it) }
    }
    fun tryApply(options: UInt): windows.devices.display.core.DisplayStateOperationResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayState_18(ptr, options, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayStateOperationResult(it) }
    }
    fun clone(): windows.devices.display.core.DisplayState? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayState_19(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayState(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8129321u, 0x11b5u, 0x5cb2u, 0x99f8e90b479a8a1duL)
    }
}

object DisplayStateApplyOptions {
    const val None: Int = 0
    const val FailIfStateChanged: Int = 1
    const val ForceReapply: Int = 2
    const val ForceModeEnumeration: Int = 4
}

object DisplayStateFunctionalizeOptions {
    const val None: Int = 0
    const val FailIfStateChanged: Int = 1
    const val ValidateTopologyOnly: Int = 2
}

private fun abiIDisplayStateOperationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayStateOperationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DisplayStateOperationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDisplayStateOperationResult_6(ptr, out.ptr))
        out.value
    }
    val extendedErrorCode: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDisplayStateOperationResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcadbfdfu, 0xdc27u, 0x5638u, 0xb7f2ebdfa4f7ea93uL)
    }
}

object DisplayStateOperationStatus {
    const val Success: Int = 0
    const val PartialFailure: Int = 1
    const val UnknownFailure: Int = 2
    const val TargetOwnershipLost: Int = 3
    const val SystemStateChanged: Int = 4
    const val TooManyPathsForAdapter: Int = 5
    const val ModesNotSupported: Int = 6
    const val RemoteSessionNotSupported: Int = 7
}

class DisplaySurface(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x594f6cc6u, 0x139au, 0x56d6u, 0xa4b115fe2cb76adbuL)
    }
}

private fun abiIDisplayTarget_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayTarget_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayTarget_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayTarget_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayTarget_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayTarget_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayTarget_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayTarget_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayTarget_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayTarget_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayTarget_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayTarget_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayTarget_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDisplayTarget_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class DisplayTarget(ptr: COpaquePointer) : Inspectable(ptr) {
    val adapter: windows.devices.display.core.DisplayAdapter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayTarget_6(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayAdapter(it) }
    }
    val deviceInterfacePath: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayTarget_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val adapterRelativeId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDisplayTarget_8(ptr, out.ptr))
        out.value
    }
    val isConnected: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayTarget_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isVirtualModeEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayTarget_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isVirtualTopologyEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayTarget_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val usageKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDisplayTarget_12(ptr, out.ptr))
        out.value
    }
    val monitorPersistence: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDisplayTarget_13(ptr, out.ptr))
        out.value
    }
    val stableMonitorId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayTarget_14(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun tryGetMonitor(): windows.devices.display.DisplayMonitor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayTarget_15(ptr, out.ptr))
        out.value?.let { windows.devices.display.DisplayMonitor(it) }
    }
    val properties: windows.devices.display.core.IMapView_Guid_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayTarget_16(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.IMapView_Guid_Object(it) }
    }
    val isStale: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayTarget_17(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun isSame(otherTarget: windows.devices.display.core.DisplayTarget?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayTarget_18(ptr, otherTarget?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun isEqual(otherTarget: windows.devices.display.core.DisplayTarget?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayTarget_19(ptr, otherTarget?.ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaec57c6fu, 0x47b4u, 0x546bu, 0x987ce73fa791fe3auL)
    }
}

object DisplayTargetPersistence {
    const val None: Int = 0
    const val BootPersisted: Int = 1
    const val TemporaryPersisted: Int = 2
    const val PathPersisted: Int = 3
}

private fun abiIDisplayTask_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayTask_7(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong())

private fun abiIDisplayTask2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class DisplayTask(ptr: COpaquePointer) : Inspectable(ptr) {
    fun setScanout(scanout: windows.devices.display.core.DisplayScanout?): Unit = memScoped {
        checkHresult(abiIDisplayTask_6(ptr, scanout?.ptr))
        Unit
    }
    fun setWait(readyFence: windows.devices.display.core.DisplayFence?, readyFenceValue: ULong): Unit = memScoped {
        checkHresult(abiIDisplayTask_7(ptr, readyFence?.ptr, readyFenceValue))
        Unit
    }
    fun setSignal(signalKind: Int, fence: windows.devices.display.core.DisplayFence?): Unit = memScoped {
        checkHresult(abiIDisplayTask2_6(query(this@DisplayTask.ptr, guidOf(0x957ea19u, 0xbd55u, 0x55deu, 0x9267c97b61e71c37uL)), signalKind, fence?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e087448u, 0x135bu, 0x5bb0u, 0xbf63637f84227c7auL)
    }
}

private fun abiIDisplayTaskPool_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayTaskPool_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayTaskPool2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class DisplayTaskPool(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createTask(): windows.devices.display.core.DisplayTask? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayTaskPool_6(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayTask(it) }
    }
    fun executeTask(task: windows.devices.display.core.DisplayTask?): Unit = memScoped {
        checkHresult(abiIDisplayTaskPool_7(ptr, task?.ptr))
        Unit
    }
    fun tryExecuteTask(task: windows.devices.display.core.DisplayTask?): windows.devices.display.core.DisplayTaskResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayTaskPool2_6(query(this@DisplayTaskPool.ptr, guidOf(0x46b879b6u, 0x5d17u, 0x5955u, 0xa872eb38003db586uL)), task?.ptr, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayTaskResult(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc676253du, 0x237du, 0x5548u, 0xaafa3e517fefef1cuL)
    }
}

private fun abiIDisplayTaskResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayTaskResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayTaskResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DisplayTaskResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val presentStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDisplayTaskResult_6(ptr, out.ptr))
        out.value
    }
    val presentId: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIDisplayTaskResult_7(ptr, out.ptr))
        out.value
    }
    val sourceStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDisplayTaskResult_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6fbc7d67u, 0xf9b1u, 0x55e0u, 0x9d88d3a5197a3f59uL)
    }
}

object DisplayTaskSignalKind {
    const val OnPresentFlipAway: Int = 0
    const val OnPresentFlipTo: Int = 1
}

val IID_IVectorView_DisplayPath: CValue<GUID> get() = guidOf(0xeb9b91c4u, 0x3d7au, 0x52f6u, 0x882b4b850156e12buL)

class IVectorView_DisplayPath(ptr: COpaquePointer) : ComVector<windows.devices.display.core.DisplayPath?>(ptr) {
    override operator fun get(index: UInt): windows.devices.display.core.DisplayPath? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5543(ptr, index, out.ptr))
        out.value?.let { windows.devices.display.core.DisplayPath(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5544(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeb9b91c4u, 0x3d7au, 0x52f6u, 0x882b4b850156e12buL)
    }
}

private fun abiIDisplayView_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayView_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayView_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayView_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayView_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DisplayView(ptr: COpaquePointer) : Inspectable(ptr) {
    val paths: windows.devices.display.core.IVectorView_DisplayPath? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayView_6(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.IVectorView_DisplayPath(it) }
    }
    var contentResolution: windows.devices.display.core.IReference_SizeInt32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayView_7(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.IReference_SizeInt32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xb77aa86du, 0x2d6eu, 0x55f1u, 0x8f9964ac5c05328buL)) }
            checkHresult(abiIDisplayView_8(ptr, q0))
        }
    fun setPrimaryPath(path: windows.devices.display.core.DisplayPath?): Unit = memScoped {
        checkHresult(abiIDisplayView_9(ptr, path?.ptr))
        Unit
    }
    val properties: windows.devices.display.core.IMap_Guid_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayView_10(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.IMap_Guid_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0c98ca1u, 0xb759u, 0x5b59u, 0xb1adf0786aa9e53duL)
    }
}

private fun abiIDisplayWireFormat_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayWireFormat_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayWireFormat_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayWireFormat_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayWireFormat_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayWireFormat_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayWireFormatStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: Int, a4: Int, a5: Int, a6: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, a4, a5, address(a6))

private fun abiIDisplayWireFormatFactory_6(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: Int, a5: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, a4, address(a5))

class DisplayWireFormat(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(pixelEncoding: Int, bitsPerChannel: Int, colorSpace: Int, eotf: Int, hdrMetadata: Int) : this(newDisplayWireFormat0(pixelEncoding, bitsPerChannel, colorSpace, eotf, hdrMetadata))
    val pixelEncoding: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDisplayWireFormat_6(ptr, out.ptr))
        out.value
    }
    val bitsPerChannel: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDisplayWireFormat_7(ptr, out.ptr))
        out.value
    }
    val colorSpace: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDisplayWireFormat_8(ptr, out.ptr))
        out.value
    }
    val eotf: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDisplayWireFormat_9(ptr, out.ptr))
        out.value
    }
    val hdrMetadata: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDisplayWireFormat_10(ptr, out.ptr))
        out.value
    }
    val properties: windows.devices.display.core.IMapView_Guid_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayWireFormat_11(ptr, out.ptr))
        out.value?.let { windows.devices.display.core.IMapView_Guid_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1acc967du, 0x872cu, 0x5a38u, 0xbbb91d4872b76255uL)
        fun createWithProperties(extraProperties: Inspectable?, pixelEncoding: Int, bitsPerChannel: Int, colorSpace: Int, eotf: Int, hdrMetadata: Int): windows.devices.display.core.DisplayWireFormat? = memScoped {
            val q0 = extraProperties?.let { query(it.ptr, guidOf(0xf3b20528u, 0xe3b3u, 0x5331u, 0xb2d00c2623aee785uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDisplayWireFormatStatics_6(factory("Windows.Devices.Display.Core.DisplayWireFormat", guidOf(0xc575a22du, 0xc3e6u, 0x5f7au, 0xbdfb87c6ab8661d5uL)), q0, pixelEncoding, bitsPerChannel, colorSpace, eotf, hdrMetadata, out.ptr))
            out.value?.let { windows.devices.display.core.DisplayWireFormat(it) }
        }
    
    }
}

private fun newDisplayWireFormat0(pixelEncoding: Int, bitsPerChannel: Int, colorSpace: Int, eotf: Int, hdrMetadata: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIDisplayWireFormatFactory_6(factory("Windows.Devices.Display.Core.DisplayWireFormat", guidOf(0xb2efc8d5u, 0x9d6u, 0x55e6u, 0xad229014b3d25229uL)), pixelEncoding, bitsPerChannel, colorSpace, eotf, hdrMetadata, out.ptr))
    out.value!!
}

object DisplayWireFormatColorSpace {
    const val BT709: Int = 0
    const val BT2020: Int = 1
    const val ProfileDefinedWideColorGamut: Int = 2
}

object DisplayWireFormatEotf {
    const val Sdr: Int = 0
    const val HdrSmpte2084: Int = 1
}

object DisplayWireFormatHdrMetadata {
    const val None: Int = 0
    const val Hdr10: Int = 1
    const val Hdr10Plus: Int = 2
    const val DolbyVisionLowLatency: Int = 3
}

object DisplayWireFormatPixelEncoding {
    const val Rgb444: Int = 0
    const val Ycc444: Int = 1
    const val Ycc422: Int = 2
    const val Ycc420: Int = 3
    const val Intensity: Int = 4
}

