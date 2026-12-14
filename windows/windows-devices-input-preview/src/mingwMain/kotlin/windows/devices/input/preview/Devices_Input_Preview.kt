@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.input.preview

import kotlinx.cinterop.*
import windows.runtime.*

object GazeDeviceConfigurationStatePreview {
    const val Unknown: Int = 0
    const val Ready: Int = 1
    const val Configuring: Int = 2
    const val ScreenSetupNeeded: Int = 3
    const val UserCalibrationNeeded: Int = 4
}

private fun abiIGazeDevicePreview_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGazeDevicePreview_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGazeDevicePreview_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGazeDevicePreview_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIGazeDevicePreview_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_HidNumericControlDescription: CValue<GUID> get() = guidOf(0xe02ca66cu, 0x610au, 0x51b4u, 0xaef93707b697b985uL)

private fun abiIVectorView_1_6_6252(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_6253(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_HidNumericControlDescription(ptr: COpaquePointer) : ComVector<windows.devices.humaninterfacedevice.HidNumericControlDescription?>(ptr) {
    override operator fun get(index: UInt): windows.devices.humaninterfacedevice.HidNumericControlDescription? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_6252(ptr, index, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.HidNumericControlDescription(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6253(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe02ca66cu, 0x610au, 0x51b4u, 0xaef93707b697b985uL)
    }
}

private fun abiIGazeDevicePreview_11(self: COpaquePointer?, a0: UShort, a1: UShort, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

val IID_IVectorView_HidBooleanControlDescription: CValue<GUID> get() = guidOf(0xaab72786u, 0xec34u, 0x536fu, 0xa7c527394753df2cuL)

class IVectorView_HidBooleanControlDescription(ptr: COpaquePointer) : ComVector<windows.devices.humaninterfacedevice.HidBooleanControlDescription?>(ptr) {
    override operator fun get(index: UInt): windows.devices.humaninterfacedevice.HidBooleanControlDescription? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_6252(ptr, index, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.HidBooleanControlDescription(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6253(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaab72786u, 0xec34u, 0x536fu, 0xa7c527394753df2cuL)
    }
}

private fun abiIGazeDevicePreview_12(self: COpaquePointer?, a0: UShort, a1: UShort, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

class GazeDevicePreview(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGazeDevicePreview_6(ptr, out.ptr))
        out.value
    }
    val canTrackEyes: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGazeDevicePreview_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canTrackHead: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGazeDevicePreview_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val configurationState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGazeDevicePreview_9(ptr, out.ptr))
        out.value
    }
    suspend fun requestCalibrationAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGazeDevicePreview_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    fun getNumericControlDescriptions(usagePage: UShort, usageId: UShort): windows.devices.input.preview.IVectorView_HidNumericControlDescription? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGazeDevicePreview_11(ptr, usagePage, usageId, out.ptr))
        out.value?.let { windows.devices.input.preview.IVectorView_HidNumericControlDescription(it) }
    }
    fun getBooleanControlDescriptions(usagePage: UShort, usageId: UShort): windows.devices.input.preview.IVectorView_HidBooleanControlDescription? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGazeDevicePreview_12(ptr, usagePage, usageId, out.ptr))
        out.value?.let { windows.devices.input.preview.IVectorView_HidBooleanControlDescription(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe79e7ee9u, 0xb389u, 0x11e7u, 0xb201c8d3ffb75721uL)
    }
}

private fun abiIGazeDeviceWatcherAddedPreviewEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GazeDeviceWatcherAddedPreviewEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val device: windows.devices.input.preview.GazeDevicePreview? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGazeDeviceWatcherAddedPreviewEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.input.preview.GazeDevicePreview(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe79e7eedu, 0xb389u, 0x11e7u, 0xb201c8d3ffb75721uL)
    }
}

private fun abiIGazeDeviceWatcherPreview_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGazeDeviceWatcherPreview_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class GazeDeviceWatcherPreview(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onAdded(handler: (windows.devices.input.preview.GazeDeviceWatcherPreview?, windows.devices.input.preview.GazeDeviceWatcherAddedPreviewEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x5bf95725u, 0x6889u, 0x544fu, 0xba3bdda986add8aeuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.input.preview.GazeDeviceWatcherPreview(it) }
            val p1 = lent(a1) { windows.devices.input.preview.GazeDeviceWatcherAddedPreviewEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRemoved(handler: (windows.devices.input.preview.GazeDeviceWatcherPreview?, windows.devices.input.preview.GazeDeviceWatcherRemovedPreviewEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x6c67a46u, 0x34b3u, 0x53feu, 0x86dfceb52e2d12e7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.input.preview.GazeDeviceWatcherPreview(it) }
            val p1 = lent(a1) { windows.devices.input.preview.GazeDeviceWatcherRemovedPreviewEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUpdated(handler: (windows.devices.input.preview.GazeDeviceWatcherPreview?, windows.devices.input.preview.GazeDeviceWatcherUpdatedPreviewEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xfe8090acu, 0x7d5du, 0x50a7u, 0xa3d3f311648a7b89uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.input.preview.GazeDeviceWatcherPreview(it) }
            val p1 = lent(a1) { windows.devices.input.preview.GazeDeviceWatcherUpdatedPreviewEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onEnumerationCompleted(handler: (windows.devices.input.preview.GazeDeviceWatcherPreview?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x73a19afbu, 0x6081u, 0x551bu, 0xbf73d5d23155da8euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.input.preview.GazeDeviceWatcherPreview(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIGazeDeviceWatcherPreview_14(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIGazeDeviceWatcherPreview_15(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe79e7ee7u, 0xb389u, 0x11e7u, 0xb201c8d3ffb75721uL)
    }
}

private fun abiIGazeDeviceWatcherRemovedPreviewEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GazeDeviceWatcherRemovedPreviewEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val device: windows.devices.input.preview.GazeDevicePreview? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGazeDeviceWatcherRemovedPreviewEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.input.preview.GazeDevicePreview(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2631f08u, 0xe3fu, 0x431fu, 0xa60650b35af94a1cuL)
    }
}

private fun abiIGazeDeviceWatcherUpdatedPreviewEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GazeDeviceWatcherUpdatedPreviewEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val device: windows.devices.input.preview.GazeDevicePreview? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGazeDeviceWatcherUpdatedPreviewEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.input.preview.GazeDevicePreview(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fe830efu, 0x7f08u, 0x4737u, 0x88e14a83ae4e4885uL)
    }
}

private fun abiIGazeEnteredPreviewEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGazeEnteredPreviewEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGazeEnteredPreviewEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GazeEnteredPreviewEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGazeEnteredPreviewEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIGazeEnteredPreviewEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    val currentPoint: windows.devices.input.preview.GazePointPreview? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGazeEnteredPreviewEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.devices.input.preview.GazePointPreview(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2567bf43u, 0x1225u, 0x489fu, 0x9dd1daa7c50fbf4buL)
    }
}

private fun abiIGazeExitedPreviewEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGazeExitedPreviewEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGazeExitedPreviewEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GazeExitedPreviewEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGazeExitedPreviewEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIGazeExitedPreviewEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    val currentPoint: windows.devices.input.preview.GazePointPreview? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGazeExitedPreviewEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.devices.input.preview.GazePointPreview(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d0af07eu, 0x7d83u, 0x40efu, 0x9f0afbc1bbdcc5acuL)
    }
}

private fun abiIGazeInputSourcePreviewStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGazeInputSourcePreviewStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GazeInputSourcePreview(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onGazeMoved(handler: (windows.devices.input.preview.GazeInputSourcePreview?, windows.devices.input.preview.GazeMovedPreviewEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xe7c08e8fu, 0x1abau, 0x5952u, 0xaf5cd3a2707f4fe4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.input.preview.GazeInputSourcePreview(it) }
            val p1 = lent(a1) { windows.devices.input.preview.GazeMovedPreviewEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onGazeEntered(handler: (windows.devices.input.preview.GazeInputSourcePreview?, windows.devices.input.preview.GazeEnteredPreviewEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x3876b9c5u, 0x36a0u, 0x5221u, 0xbe044aeefb9870b2uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.input.preview.GazeInputSourcePreview(it) }
            val p1 = lent(a1) { windows.devices.input.preview.GazeEnteredPreviewEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onGazeExited(handler: (windows.devices.input.preview.GazeInputSourcePreview?, windows.devices.input.preview.GazeExitedPreviewEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xf19b16cu, 0x73d9u, 0x5775u, 0x92a30f6f942e4eb0uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.input.preview.GazeInputSourcePreview(it) }
            val p1 = lent(a1) { windows.devices.input.preview.GazeExitedPreviewEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe79e7ee8u, 0xb389u, 0x11e7u, 0xb201c8d3ffb75721uL)
        fun getForCurrentView(): windows.devices.input.preview.GazeInputSourcePreview? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGazeInputSourcePreviewStatics_6(factory("Windows.Devices.Input.Preview.GazeInputSourcePreview", guidOf(0xe79e7ee6u, 0xb389u, 0x11e7u, 0xb201c8d3ffb75721uL)), out.ptr))
            out.value?.let { windows.devices.input.preview.GazeInputSourcePreview(it) }
        }
    
        fun createWatcher(): windows.devices.input.preview.GazeDeviceWatcherPreview? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGazeInputSourcePreviewStatics_7(factory("Windows.Devices.Input.Preview.GazeInputSourcePreview", guidOf(0xe79e7ee6u, 0xb389u, 0x11e7u, 0xb201c8d3ffb75721uL)), out.ptr))
            out.value?.let { windows.devices.input.preview.GazeDeviceWatcherPreview(it) }
        }
    
    }
}

private fun abiIGazeMovedPreviewEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGazeMovedPreviewEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGazeMovedPreviewEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_GazePointPreview: CValue<GUID> get() = guidOf(0x446a643du, 0x387cu, 0x5ef6u, 0xa8accca9d8a793b4uL)

private fun abiIVector_1_6_6272(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_6273(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_GazePointPreview: CValue<GUID> get() = guidOf(0x3d3d6148u, 0xad02u, 0x56ebu, 0xacaf0ea9e47c0298uL)

class IVectorView_GazePointPreview(ptr: COpaquePointer) : ComVector<windows.devices.input.preview.GazePointPreview?>(ptr) {
    override operator fun get(index: UInt): windows.devices.input.preview.GazePointPreview? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_6252(ptr, index, out.ptr))
        out.value?.let { windows.devices.input.preview.GazePointPreview(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6253(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d3d6148u, 0xad02u, 0x56ebu, 0xacaf0ea9e47c0298uL)
    }
}

private fun abiIVector_1_8_6274(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_6275(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_6276(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_6277(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_6278(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_6279(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_6280(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_GazePointPreview(ptr: COpaquePointer) : ComVector<windows.devices.input.preview.GazePointPreview?>(ptr) {
    override operator fun get(index: UInt): windows.devices.input.preview.GazePointPreview? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_6272(ptr, index, out.ptr))
        out.value?.let { windows.devices.input.preview.GazePointPreview(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_6273(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.input.preview.IVectorView_GazePointPreview? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_6274(ptr, out.ptr))
        out.value?.let { windows.devices.input.preview.IVectorView_GazePointPreview(it) }
    }
    operator fun set(index: UInt, value0: windows.devices.input.preview.GazePointPreview?): Unit = memScoped {
        checkHresult(abiIVector_1_10_6275(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.devices.input.preview.GazePointPreview?): Unit = memScoped {
        checkHresult(abiIVector_1_11_6276(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_6277(ptr, index))
        Unit
    }
    fun append(value0: windows.devices.input.preview.GazePointPreview?): Unit = memScoped {
        checkHresult(abiIVector_1_13_6278(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_6279(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_6280(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x446a643du, 0x387cu, 0x5ef6u, 0xa8accca9d8a793b4uL)
    }
}

private fun abiIGazeMovedPreviewEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GazeMovedPreviewEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGazeMovedPreviewEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIGazeMovedPreviewEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    val currentPoint: windows.devices.input.preview.GazePointPreview? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGazeMovedPreviewEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.devices.input.preview.GazePointPreview(it) }
    }
    fun getIntermediatePoints(): windows.devices.input.preview.IVector_GazePointPreview? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGazeMovedPreviewEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.devices.input.preview.IVector_GazePointPreview(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe79e7eebu, 0xb389u, 0x11e7u, 0xb201c8d3ffb75721uL)
    }
}

private fun abiIGazePointPreview_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Point: CValue<GUID> get() = guidOf(0x84f14c22u, 0xa00au, 0x5272u, 0x8d3d82112e66df00uL)

private fun abiIReference_1_6_6283(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Point(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_6283(ptr, out))
        windows.foundation.Point.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84f14c22u, 0xa00au, 0x5272u, 0x8d3d82112e66df00uL)
    }
}

private fun abiIGazePointPreview_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGazePointPreview_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGazePointPreview_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGazePointPreview_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GazePointPreview(ptr: COpaquePointer) : Inspectable(ptr) {
    val sourceDevice: windows.devices.input.preview.GazeDevicePreview? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGazePointPreview_6(ptr, out.ptr))
        out.value?.let { windows.devices.input.preview.GazeDevicePreview(it) }
    }
    val eyeGazePosition: windows.devices.input.preview.IReference_Point? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGazePointPreview_7(ptr, out.ptr))
        out.value?.let { windows.devices.input.preview.IReference_Point(it) }
    }
    val headGazePosition: windows.devices.input.preview.IReference_Point? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGazePointPreview_8(ptr, out.ptr))
        out.value?.let { windows.devices.input.preview.IReference_Point(it) }
    }
    val timestamp: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIGazePointPreview_9(ptr, out.ptr))
        out.value
    }
    val hidInputReport: windows.devices.humaninterfacedevice.HidInputReport? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGazePointPreview_10(ptr, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.HidInputReport(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe79e7eeau, 0xb389u, 0x11e7u, 0xb201c8d3ffb75721uL)
    }
}

