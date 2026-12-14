@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.devices

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAdvancedPhotoCaptureSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedPhotoCaptureSettings_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class AdvancedPhotoCaptureSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Devices.AdvancedPhotoCaptureSettings"))
    var mode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdvancedPhotoCaptureSettings_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAdvancedPhotoCaptureSettings_7(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f3863au, 0x18u, 0x445bu, 0x93d2646d1c5ed05cuL)
    }
}

private fun abiIAdvancedPhotoControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_AdvancedPhotoMode: CValue<GUID> get() = guidOf(0xd05843b6u, 0x3c8u, 0x523eu, 0xb6fb1fcb03218a54uL)

private fun abiIVectorView_1_6_13563(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_13564(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_AdvancedPhotoMode(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_13563(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13564(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd05843b6u, 0x3c8u, 0x523eu, 0xb6fb1fcb03218a54uL)
    }
}

private fun abiIAdvancedPhotoControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedPhotoControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedPhotoControl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AdvancedPhotoControl(ptr: COpaquePointer) : Inspectable(ptr) {
    val supported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAdvancedPhotoControl_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val supportedModes: windows.media.devices.IVectorView_AdvancedPhotoMode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedPhotoControl_7(ptr, out.ptr))
        out.value?.let { windows.media.devices.IVectorView_AdvancedPhotoMode(it) }
    }
    val mode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdvancedPhotoControl_8(ptr, out.ptr))
        out.value
    }
    fun configure(settings: windows.media.devices.AdvancedPhotoCaptureSettings?): Unit = memScoped {
        checkHresult(abiIAdvancedPhotoControl_9(ptr, settings?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc5b15486u, 0x9001u, 0x4682u, 0x930968eae0080eecuL)
    }
}

object AdvancedPhotoMode {
    const val Auto: Int = 0
    const val Standard: Int = 1
    const val Hdr: Int = 2
    const val LowLight: Int = 3
}

private fun abiIAudioDeviceController_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioDeviceController_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAudioDeviceController_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioDeviceController_8(self: COpaquePointer?, a0: Float): Int = method(self, 8).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

val IID_IVectorView_IMediaEncodingProperties: CValue<GUID> get() = guidOf(0xf6c3b8bu, 0x5818u, 0x5cbfu, 0xbf266616bfc308c4uL)

class IVectorView_IMediaEncodingProperties(ptr: COpaquePointer) : ComVector<windows.media.mediaproperties.IMediaEncodingProperties?>(ptr) {
    override operator fun get(index: UInt): windows.media.mediaproperties.IMediaEncodingProperties? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_13563(ptr, index, out.ptr))
        out.value?.let { windows.media.mediaproperties.IMediaEncodingProperties(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13564(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6c3b8bu, 0x5818u, 0x5cbfu, 0xbf266616bfc308c4uL)
    }
}

private fun abiIMediaDeviceController_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMediaDeviceController_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMediaDeviceController_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIAudioDeviceController2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AudioDeviceController(ptr: COpaquePointer) : Inspectable(ptr) {
    var muted: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAudioDeviceController_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAudioDeviceController_6(ptr, (if (value) 1 else 0).toUByte()))
        }
    var volumePercent: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIAudioDeviceController_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioDeviceController_8(ptr, value))
        }
    fun getAvailableMediaStreamProperties(mediaStreamType: Int): windows.media.devices.IVectorView_IMediaEncodingProperties? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaDeviceController_6(query(this@AudioDeviceController.ptr, guidOf(0xf6f8f5ceu, 0x209au, 0x48fbu, 0x86fcd44578f317e6uL)), mediaStreamType, out.ptr))
        out.value?.let { windows.media.devices.IVectorView_IMediaEncodingProperties(it) }
    }
    fun getMediaStreamProperties(mediaStreamType: Int): windows.media.mediaproperties.IMediaEncodingProperties? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaDeviceController_7(query(this@AudioDeviceController.ptr, guidOf(0xf6f8f5ceu, 0x209au, 0x48fbu, 0x86fcd44578f317e6uL)), mediaStreamType, out.ptr))
        out.value?.let { windows.media.mediaproperties.IMediaEncodingProperties(it) }
    }
    suspend fun setMediaStreamPropertiesAsync(mediaStreamType: Int, mediaEncodingProperties: Inspectable?): Unit {
        val operation = memScoped {
            val q1 = mediaEncodingProperties?.let { query(it.ptr, guidOf(0xb4002af6u, 0xacd4u, 0x4e5au, 0xa24b5d7498a8b8c4uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaDeviceController_8(query(this@AudioDeviceController.ptr, guidOf(0xf6f8f5ceu, 0x209au, 0x48fbu, 0x86fcd44578f317e6uL)), mediaStreamType, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val audioCaptureEffectsManager: windows.media.effects.AudioCaptureEffectsManager? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioDeviceController2_6(query(this@AudioDeviceController.ptr, guidOf(0x85326599u, 0x4c24u, 0x48b0u, 0x81dd0c5cc79ddf05uL)), out.ptr))
        out.value?.let { windows.media.effects.AudioCaptureEffectsManager(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xedd4a388u, 0x79c7u, 0x4f7cu, 0x90e8ef934b21580auL)
    }
}

private fun abiIAudioDeviceModule_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioDeviceModule_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioDeviceModule_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioDeviceModule_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioDeviceModule_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_ModuleCommandResult: CValue<GUID> get() = guidOf(0x2e1f3d72u, 0xa58du, 0x5b0au, 0xb42d3660c04cfeebuL)

private fun abiIAudioDeviceModule_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class AudioDeviceModule(ptr: COpaquePointer) : Inspectable(ptr) {
    val classId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioDeviceModule_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioDeviceModule_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val instanceId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAudioDeviceModule_8(ptr, out.ptr))
        out.value
    }
    val majorVersion: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAudioDeviceModule_9(ptr, out.ptr))
        out.value
    }
    val minorVersion: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAudioDeviceModule_10(ptr, out.ptr))
        out.value
    }
    suspend fun sendCommandAsync(Command: Inspectable?): windows.media.devices.ModuleCommandResult? {
        val operation = memScoped {
            val q0 = Command?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioDeviceModule_11(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xcb786404u, 0xf2e8u, 0x5e0bu, 0xbf1239e31483cfaeuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.devices.ModuleCommandResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86cfac36u, 0x47c1u, 0x4b33u, 0x98528773ec4be123uL)
    }
}

private fun abiIAudioDeviceModuleNotificationEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioDeviceModuleNotificationEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AudioDeviceModuleNotificationEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val module: windows.media.devices.AudioDeviceModule? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioDeviceModuleNotificationEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.devices.AudioDeviceModule(it) }
    }
    val notificationData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioDeviceModuleNotificationEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3e3ccafu, 0x224cu, 0x48beu, 0x956b9a13134e96e8uL)
    }
}

val IID_IVectorView_AudioDeviceModule: CValue<GUID> get() = guidOf(0xb9f55617u, 0x48ecu, 0x5ad7u, 0x95ca33395284f28buL)

class IVectorView_AudioDeviceModule(ptr: COpaquePointer) : ComVector<windows.media.devices.AudioDeviceModule?>(ptr) {
    override operator fun get(index: UInt): windows.media.devices.AudioDeviceModule? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_13563(ptr, index, out.ptr))
        out.value?.let { windows.media.devices.AudioDeviceModule(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13564(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9f55617u, 0x48ecu, 0x5ad7u, 0x95ca33395284f28buL)
    }
}

private fun abiIAudioDeviceModulesManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAudioDeviceModulesManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioDeviceModulesManagerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class AudioDeviceModulesManager(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(deviceId: String) : this(newAudioDeviceModulesManager0(deviceId))
    fun onModuleNotificationReceived(handler: (windows.media.devices.AudioDeviceModulesManager?, windows.media.devices.AudioDeviceModuleNotificationEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xb2f6b1fdu, 0x7092u, 0x5724u, 0xb2ce91b1176e80e1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.devices.AudioDeviceModulesManager(it) }
            val p1 = lent(a1) { windows.media.devices.AudioDeviceModuleNotificationEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun findAllById(moduleId: String): windows.media.devices.IVectorView_AudioDeviceModule? = memScoped {
        val h0 = hstringOf(moduleId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioDeviceModulesManager_8(ptr, h0, out.ptr))
        out.value?.let { windows.media.devices.IVectorView_AudioDeviceModule(it) }
    }
    fun findAll(): windows.media.devices.IVectorView_AudioDeviceModule? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioDeviceModulesManager_9(ptr, out.ptr))
        out.value?.let { windows.media.devices.IVectorView_AudioDeviceModule(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6aa40c4du, 0x960au, 0x4d1cu, 0xb3180022604547eduL)
    }
}

private fun newAudioDeviceModulesManager0(deviceId: String): COpaquePointer = memScoped {
    val h0 = hstringOf(deviceId)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIAudioDeviceModulesManagerFactory_6(factory("Windows.Media.Devices.AudioDeviceModulesManager", guidOf(0x8db03670u, 0xe64du, 0x4773u, 0x96c0bc7ebf0e063fuL)), h0, out.ptr))
    out.value!!
}

object AudioDeviceRole {
    const val Default: Int = 0
    const val Communications: Int = 1
}

object AutoFocusRange {
    const val FullRange: Int = 0
    const val Macro: Int = 1
    const val Normal: Int = 2
}

private fun abiICallControl_6(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiICallControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICallControl_8(self: COpaquePointer?, a0: ULong): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiICallControl_9(self: COpaquePointer?, a0: ULong): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiICallControl_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICallControlStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICallControlStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class CallControl(ptr: COpaquePointer) : Inspectable(ptr) {
    fun indicateNewIncomingCall(enableRinger: Boolean, callerId: String): ULong = memScoped {
        val h1 = hstringOf(callerId)
        val out = alloc<ULongVar>()
        checkHresult(abiICallControl_6(ptr, (if (enableRinger) 1 else 0).toUByte(), h1, out.ptr))
        out.value
    }
    fun indicateNewOutgoingCall(): ULong = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiICallControl_7(ptr, out.ptr))
        out.value
    }
    fun indicateActiveCall(callToken: ULong): Unit = memScoped {
        checkHresult(abiICallControl_8(ptr, callToken))
        Unit
    }
    fun endCall(callToken: ULong): Unit = memScoped {
        checkHresult(abiICallControl_9(ptr, callToken))
        Unit
    }
    val hasRinger: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICallControl_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun onAnswerRequested(handler: (windows.media.devices.CallControl?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate1(guidOf(0x596f759fu, 0x50dfu, 0x4454u, 0xbc634d3d01b61958uL)) { a0 ->
            val p0 = lent(a0) { windows.media.devices.CallControl(it) }
            handler(p0)
            p0?.release()
        })
    }
    fun onHangUpRequested(handler: (windows.media.devices.CallControl?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate1(guidOf(0x596f759fu, 0x50dfu, 0x4454u, 0xbc634d3d01b61958uL)) { a0 ->
            val p0 = lent(a0) { windows.media.devices.CallControl(it) }
            handler(p0)
            p0?.release()
        })
    }
    fun onDialRequested(handler: (windows.media.devices.CallControl?, windows.media.devices.DialRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 15, 16, delegate2(guidOf(0x5abbffdbu, 0xc21fu, 0x4bc4u, 0x891b257e28c1b1a4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.devices.CallControl(it) }
            val p1 = lent(a1) { windows.media.devices.DialRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRedialRequested(handler: (windows.media.devices.CallControl?, windows.media.devices.RedialRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 17, 18, delegate2(guidOf(0xbaf257d1u, 0x4ebdu, 0x4b84u, 0x9f476ec43d75d8b1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.devices.CallControl(it) }
            val p1 = lent(a1) { windows.media.devices.RedialRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onKeypadPressed(handler: (windows.media.devices.CallControl?, windows.media.devices.KeypadPressedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 19, 20, delegate2(guidOf(0xe637a454u, 0xc527u, 0x422cu, 0x8926c9af83b559a0uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.devices.CallControl(it) }
            val p1 = lent(a1) { windows.media.devices.KeypadPressedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onAudioTransferRequested(handler: (windows.media.devices.CallControl?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 21, 22, delegate1(guidOf(0x596f759fu, 0x50dfu, 0x4454u, 0xbc634d3d01b61958uL)) { a0 ->
            val p0 = lent(a0) { windows.media.devices.CallControl(it) }
            handler(p0)
            p0?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa520d0d6u, 0xae8du, 0x45dbu, 0x8011ca49d3b3e578uL)
        fun getDefault(): windows.media.devices.CallControl? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICallControlStatics_6(factory("Windows.Media.Devices.CallControl", guidOf(0x3945ad5u, 0x85abu, 0x40e1u, 0xaf1956c94303b019uL)), out.ptr))
            out.value?.let { windows.media.devices.CallControl(it) }
        }
    
        fun fromId(deviceId: String): windows.media.devices.CallControl? = memScoped {
            val h0 = hstringOf(deviceId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICallControlStatics_7(factory("Windows.Media.Devices.CallControl", guidOf(0x3945ad5u, 0x85abu, 0x40e1u, 0xaf1956c94303b019uL)), h0, out.ptr))
            out.value?.let { windows.media.devices.CallControl(it) }
        }
    
    }
}

private fun abiICameraOcclusionInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICameraOcclusionInfo_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class CameraOcclusionInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getState(): windows.media.devices.CameraOcclusionState? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICameraOcclusionInfo_6(ptr, out.ptr))
        out.value?.let { windows.media.devices.CameraOcclusionState(it) }
    }
    fun isOcclusionKindSupported(occlusionKind: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICameraOcclusionInfo_7(ptr, occlusionKind, out.ptr))
        out.value.toInt() != 0
    }
    fun onStateChanged(handler: (windows.media.devices.CameraOcclusionInfo?, windows.media.devices.CameraOcclusionStateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x71561417u, 0xe06eu, 0x54e7u, 0xb25e39213c4e65d6uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.devices.CameraOcclusionInfo(it) }
            val p1 = lent(a1) { windows.media.devices.CameraOcclusionStateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf6c4ad0u, 0xa84du, 0x5db6u, 0xbe58a5da21cfe011uL)
    }
}

object CameraOcclusionKind {
    const val Lid: Int = 0
    const val CameraHardware: Int = 1
}

private fun abiICameraOcclusionState_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICameraOcclusionState_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class CameraOcclusionState(ptr: COpaquePointer) : Inspectable(ptr) {
    val isOccluded: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICameraOcclusionState_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun isOcclusionKind(occlusionKind: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICameraOcclusionState_7(ptr, occlusionKind, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x430adeb8u, 0x6842u, 0x5e55u, 0x9bde04b4ef3a8a57uL)
    }
}

private fun abiICameraOcclusionStateChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CameraOcclusionStateChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val state: windows.media.devices.CameraOcclusionState? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICameraOcclusionStateChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.devices.CameraOcclusionState(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8512d848u, 0xc0deu, 0x57cau, 0xa1cafb2c3d23df55uL)
    }
}

object CameraStreamState {
    const val NotStreaming: Int = 0
    const val Streaming: Int = 1
    const val BlockedForPrivacy: Int = 2
    const val Shutdown: Int = 3
}

object CaptureSceneMode {
    const val Auto: Int = 0
    const val Manual: Int = 1
    const val Macro: Int = 2
    const val Portrait: Int = 3
    const val Sport: Int = 4
    const val Snow: Int = 5
    const val Night: Int = 6
    const val Beach: Int = 7
    const val Sunset: Int = 8
    const val Candlelight: Int = 9
    const val Landscape: Int = 10
    const val NightPortrait: Int = 11
    const val Backlit: Int = 12
}

object CaptureUse {
    const val None: Int = 0
    const val Photo: Int = 1
    const val Video: Int = 2
}

object ColorTemperaturePreset {
    const val Auto: Int = 0
    const val Manual: Int = 1
    const val Cloudy: Int = 2
    const val Daylight: Int = 3
    const val Flash: Int = 4
    const val Fluorescent: Int = 5
    const val Tungsten: Int = 6
    const val Candlelight: Int = 7
}

private fun abiIDefaultAudioDeviceChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDefaultAudioDeviceChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DefaultAudioCaptureDeviceChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDefaultAudioDeviceChangedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val role: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDefaultAudioDeviceChangedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x110f882fu, 0x1c05u, 0x4657u, 0xa18e47c9b69f07abuL)
    }
}

class DefaultAudioRenderDeviceChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDefaultAudioDeviceChangedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val role: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDefaultAudioDeviceChangedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x110f882fu, 0x1c05u, 0x4657u, 0xa18e47c9b69f07abuL)
    }
}

private fun abiIDialRequestedEventArgs_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDialRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DialRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun handled(): Unit = memScoped {
        checkHresult(abiIDialRequestedEventArgs_6(ptr))
        Unit
    }
    val contact: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDialRequestedEventArgs_7(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x37b929eu, 0x953cu, 0x4286u, 0x88664f0f376c855auL)
    }
}

private fun abiIDigitalWindowBounds_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDigitalWindowBounds_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIDigitalWindowBounds_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDigitalWindowBounds_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIDigitalWindowBounds_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDigitalWindowBounds_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

class DigitalWindowBounds(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Devices.DigitalWindowBounds"))
    var normalizedOriginTop: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIDigitalWindowBounds_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDigitalWindowBounds_7(ptr, value))
        }
    var normalizedOriginLeft: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIDigitalWindowBounds_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDigitalWindowBounds_9(ptr, value))
        }
    var scale: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIDigitalWindowBounds_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDigitalWindowBounds_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd4f21ddu, 0xd173u, 0x5c6bu, 0x8c25bdd26d5122b1uL)
    }
}

private fun abiIDigitalWindowCapability_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDigitalWindowCapability_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDigitalWindowCapability_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDigitalWindowCapability_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDigitalWindowCapability_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDigitalWindowCapability_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DigitalWindowCapability(ptr: COpaquePointer) : Inspectable(ptr) {
    val width: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDigitalWindowCapability_6(ptr, out.ptr))
        out.value
    }
    val height: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDigitalWindowCapability_7(ptr, out.ptr))
        out.value
    }
    val minScaleValue: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIDigitalWindowCapability_8(ptr, out.ptr))
        out.value
    }
    val maxScaleValue: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIDigitalWindowCapability_9(ptr, out.ptr))
        out.value
    }
    val minScaleValueWithoutUpsampling: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIDigitalWindowCapability_10(ptr, out.ptr))
        out.value
    }
    val normalizedFieldOfViewLimit: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIDigitalWindowCapability_11(ptr, out))
        windows.foundation.Rect.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd78bad2cu, 0xf721u, 0x5244u, 0xa196b56ccbec606cuL)
    }
}

private fun abiIDigitalWindowControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDigitalWindowControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDigitalWindowControl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDigitalWindowControl_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDigitalWindowControl_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IVectorView_DigitalWindowCapability: CValue<GUID> get() = guidOf(0x18cb0c91u, 0x2753u, 0x542fu, 0xa33ae4f9410f923buL)

class IVectorView_DigitalWindowCapability(ptr: COpaquePointer) : ComVector<windows.media.devices.DigitalWindowCapability?>(ptr) {
    override operator fun get(index: UInt): windows.media.devices.DigitalWindowCapability? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_13563(ptr, index, out.ptr))
        out.value?.let { windows.media.devices.DigitalWindowCapability(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13564(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18cb0c91u, 0x2753u, 0x542fu, 0xa33ae4f9410f923buL)
    }
}

private fun abiIDigitalWindowControl_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDigitalWindowControl_13(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class DigitalWindowControl(ptr: COpaquePointer) : Inspectable(ptr) {
    val isSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDigitalWindowControl_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val currentMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDigitalWindowControl_8(ptr, out.ptr))
        out.value
    }
    fun getBounds(): windows.media.devices.DigitalWindowBounds? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDigitalWindowControl_9(ptr, out.ptr))
        out.value?.let { windows.media.devices.DigitalWindowBounds(it) }
    }
    fun configure(digitalWindowMode: Int): Unit = memScoped {
        checkHresult(abiIDigitalWindowControl_10(ptr, digitalWindowMode))
        Unit
    }
    fun configure(digitalWindowMode: Int, digitalWindowBounds: windows.media.devices.DigitalWindowBounds?): Unit = memScoped {
        checkHresult(abiIDigitalWindowControl_11(ptr, digitalWindowMode, digitalWindowBounds?.ptr))
        Unit
    }
    val supportedCapabilities: windows.media.devices.IVectorView_DigitalWindowCapability? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDigitalWindowControl_12(ptr, out.ptr))
        out.value?.let { windows.media.devices.IVectorView_DigitalWindowCapability(it) }
    }
    fun getCapabilityForSize(width: Int, height: Int): windows.media.devices.DigitalWindowCapability? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDigitalWindowControl_13(ptr, width, height, out.ptr))
        out.value?.let { windows.media.devices.DigitalWindowCapability(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23b69effu, 0x65d2u, 0x53eau, 0x8780de582b48b544uL)
    }
}

object DigitalWindowMode {
    const val Off: Int = 0
    const val On: Int = 1
    const val Auto: Int = 2
}

private fun abiIExposureCompensationControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExposureCompensationControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExposureCompensationControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExposureCompensationControl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExposureCompensationControl_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExposureCompensationControl_11(self: COpaquePointer?, a0: Float, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Float, Long) -> Int>>()!!(address(self), a0, address(a1))

class ExposureCompensationControl(ptr: COpaquePointer) : Inspectable(ptr) {
    val supported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIExposureCompensationControl_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val min: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIExposureCompensationControl_7(ptr, out.ptr))
        out.value
    }
    val max: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIExposureCompensationControl_8(ptr, out.ptr))
        out.value
    }
    val step: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIExposureCompensationControl_9(ptr, out.ptr))
        out.value
    }
    val value: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIExposureCompensationControl_10(ptr, out.ptr))
        out.value
    }
    suspend fun setValueAsync(value0: Float): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIExposureCompensationControl_11(ptr, value0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81c8e834u, 0xdcecu, 0x4011u, 0xa6101f3847e64acauL)
    }
}

private fun abiIExposureControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExposureControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExposureControl_8(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIExposureControl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExposureControl_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExposureControl_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExposureControl_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExposureControl_13(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

class ExposureControl(ptr: COpaquePointer) : Inspectable(ptr) {
    val supported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIExposureControl_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val auto: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIExposureControl_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun setAutoAsync(value0: Boolean): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIExposureControl_8(ptr, (if (value0) 1 else 0).toUByte(), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val min: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIExposureControl_9(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val max: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIExposureControl_10(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val step: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIExposureControl_11(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val value: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIExposureControl_12(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    suspend fun setValueAsync(shutterDuration: windows.foundation.TimeSpan): Unit {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(1)
            shutterDuration.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIExposureControl_13(ptr, byValue(s0, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e8cbe2u, 0xad96u, 0x4f28u, 0xa0e096ed7e1b5fd2uL)
    }
}

private fun abiIExposurePriorityVideoControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExposurePriorityVideoControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExposurePriorityVideoControl_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class ExposurePriorityVideoControl(ptr: COpaquePointer) : Inspectable(ptr) {
    val supported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIExposurePriorityVideoControl_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var enabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIExposurePriorityVideoControl_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIExposurePriorityVideoControl_8(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cb240a3u, 0x5168u, 0x4271u, 0x9ea547621a98a352uL)
    }
}

private fun abiIFlashControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlashControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlashControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlashControl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlashControl_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFlashControl_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlashControl_12(self: COpaquePointer?, a0: UByte): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFlashControl_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlashControl_14(self: COpaquePointer?, a0: UByte): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFlashControl_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlashControl_16(self: COpaquePointer?, a0: Float): Int = method(self, 16).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIFlashControl2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlashControl2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlashControl2_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class FlashControl(ptr: COpaquePointer) : Inspectable(ptr) {
    val supported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFlashControl_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val powerSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFlashControl_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val redEyeReductionSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFlashControl_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var enabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFlashControl_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIFlashControl_10(ptr, (if (value) 1 else 0).toUByte()))
        }
    var auto: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFlashControl_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIFlashControl_12(ptr, (if (value) 1 else 0).toUByte()))
        }
    var redEyeReduction: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFlashControl_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIFlashControl_14(ptr, (if (value) 1 else 0).toUByte()))
        }
    var powerPercent: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIFlashControl_15(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFlashControl_16(ptr, value))
        }
    val assistantLightSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFlashControl2_6(query(this@FlashControl.ptr, guidOf(0x7d29cc9eu, 0x75e1u, 0x4af7u, 0xbd7d4e38e1c06cd6uL)), out.ptr))
        out.value.toInt() != 0
    }
    var assistantLightEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFlashControl2_7(query(this@FlashControl.ptr, guidOf(0x7d29cc9eu, 0x75e1u, 0x4af7u, 0xbd7d4e38e1c06cd6uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIFlashControl2_8(query(this@FlashControl.ptr, guidOf(0x7d29cc9eu, 0x75e1u, 0x4af7u, 0xbd7d4e38e1c06cd6uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdef41dbeu, 0x7d68u, 0x45e3u, 0x8c0fbe7bb32837d0uL)
    }
}

private fun abiIFocusControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_FocusPreset: CValue<GUID> get() = guidOf(0xd8a495e3u, 0xd7d4u, 0x5e9fu, 0xa9c26b250655a2e0uL)

class IVectorView_FocusPreset(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_13563(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13564(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8a495e3u, 0xd7d4u, 0x5e9fu, 0xa9c26b250655a2e0uL)
    }
}

private fun abiIFocusControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFocusControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFocusControl_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFocusControl_10(self: COpaquePointer?, a0: Int, a1: UByte, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIFocusControl_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFocusControl_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFocusControl_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFocusControl_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFocusControl_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIFocusControl_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFocusControl2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFocusControl2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_FocusMode: CValue<GUID> get() = guidOf(0xc877975cu, 0xf3c3u, 0x5b3du, 0x93e45787be9b7f58uL)

class IVectorView_FocusMode(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_13563(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13564(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc877975cu, 0xf3c3u, 0x5b3du, 0x93e45787be9b7f58uL)
    }
}

private fun abiIFocusControl2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_ManualFocusDistance: CValue<GUID> get() = guidOf(0x85f7663bu, 0x5467u, 0x5736u, 0x8d3434395aa6d123uL)

class IVectorView_ManualFocusDistance(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_13563(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13564(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85f7663bu, 0x5467u, 0x5736u, 0x8d3434395aa6d123uL)
    }
}

private fun abiIFocusControl2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_AutoFocusRange: CValue<GUID> get() = guidOf(0x5df64825u, 0xc9e1u, 0x525fu, 0x9aeb3c0f5f805f26uL)

class IVectorView_AutoFocusRange(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_13563(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13564(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5df64825u, 0xc9e1u, 0x525fu, 0x9aeb3c0f5f805f26uL)
    }
}

private fun abiIFocusControl2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFocusControl2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFocusControl2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFocusControl2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFocusControl2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFocusControl2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FocusControl(ptr: COpaquePointer) : Inspectable(ptr) {
    val supported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFocusControl_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val supportedPresets: windows.media.devices.IVectorView_FocusPreset? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFocusControl_7(ptr, out.ptr))
        out.value?.let { windows.media.devices.IVectorView_FocusPreset(it) }
    }
    val preset: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFocusControl_8(ptr, out.ptr))
        out.value
    }
    suspend fun setPresetAsync(preset: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFocusControl_9(ptr, preset, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun setPresetAsync(preset: Int, completeBeforeFocus: Boolean): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFocusControl_10(ptr, preset, (if (completeBeforeFocus) 1 else 0).toUByte(), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val min: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIFocusControl_11(ptr, out.ptr))
        out.value
    }
    val max: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIFocusControl_12(ptr, out.ptr))
        out.value
    }
    val step: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIFocusControl_13(ptr, out.ptr))
        out.value
    }
    val value: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIFocusControl_14(ptr, out.ptr))
        out.value
    }
    suspend fun setValueAsync(focus: UInt): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFocusControl_15(ptr, focus, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun focusAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFocusControl_16(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val focusChangedSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFocusControl2_6(query(this@FocusControl.ptr, guidOf(0x3f7cff48u, 0xc534u, 0x4e9eu, 0x94c352ef2afd5d07uL)), out.ptr))
        out.value.toInt() != 0
    }
    val waitForFocusSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFocusControl2_7(query(this@FocusControl.ptr, guidOf(0x3f7cff48u, 0xc534u, 0x4e9eu, 0x94c352ef2afd5d07uL)), out.ptr))
        out.value.toInt() != 0
    }
    val supportedFocusModes: windows.media.devices.IVectorView_FocusMode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFocusControl2_8(query(this@FocusControl.ptr, guidOf(0x3f7cff48u, 0xc534u, 0x4e9eu, 0x94c352ef2afd5d07uL)), out.ptr))
        out.value?.let { windows.media.devices.IVectorView_FocusMode(it) }
    }
    val supportedFocusDistances: windows.media.devices.IVectorView_ManualFocusDistance? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFocusControl2_9(query(this@FocusControl.ptr, guidOf(0x3f7cff48u, 0xc534u, 0x4e9eu, 0x94c352ef2afd5d07uL)), out.ptr))
        out.value?.let { windows.media.devices.IVectorView_ManualFocusDistance(it) }
    }
    val supportedFocusRanges: windows.media.devices.IVectorView_AutoFocusRange? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFocusControl2_10(query(this@FocusControl.ptr, guidOf(0x3f7cff48u, 0xc534u, 0x4e9eu, 0x94c352ef2afd5d07uL)), out.ptr))
        out.value?.let { windows.media.devices.IVectorView_AutoFocusRange(it) }
    }
    val mode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFocusControl2_11(query(this@FocusControl.ptr, guidOf(0x3f7cff48u, 0xc534u, 0x4e9eu, 0x94c352ef2afd5d07uL)), out.ptr))
        out.value
    }
    val focusState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFocusControl2_12(query(this@FocusControl.ptr, guidOf(0x3f7cff48u, 0xc534u, 0x4e9eu, 0x94c352ef2afd5d07uL)), out.ptr))
        out.value
    }
    suspend fun unlockAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFocusControl2_13(query(this@FocusControl.ptr, guidOf(0x3f7cff48u, 0xc534u, 0x4e9eu, 0x94c352ef2afd5d07uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun lockAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFocusControl2_14(query(this@FocusControl.ptr, guidOf(0x3f7cff48u, 0xc534u, 0x4e9eu, 0x94c352ef2afd5d07uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun configure(settings: windows.media.devices.FocusSettings?): Unit = memScoped {
        checkHresult(abiIFocusControl2_15(query(this@FocusControl.ptr, guidOf(0x3f7cff48u, 0xc534u, 0x4e9eu, 0x94c352ef2afd5d07uL)), settings?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0d889f6u, 0x5228u, 0x4453u, 0xb15385606592b238uL)
    }
}

object FocusMode {
    const val Auto: Int = 0
    const val Single: Int = 1
    const val Continuous: Int = 2
    const val Manual: Int = 3
}

object FocusPreset {
    const val Auto: Int = 0
    const val Manual: Int = 1
    const val AutoMacro: Int = 2
    const val AutoNormal: Int = 3
    const val AutoInfinity: Int = 4
    const val AutoHyperfocal: Int = 5
}

private fun abiIFocusSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFocusSettings_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFocusSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFocusSettings_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

val IID_IReference_UInt32: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)

private fun abiIReference_1_6_13678(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_UInt32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIReference_1_6_13678(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)
    }
}

private fun abiIFocusSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFocusSettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_ManualFocusDistance: CValue<GUID> get() = guidOf(0xb0060b8au, 0x1105u, 0x5ad4u, 0x963df6cf1905d349uL)

class IReference_ManualFocusDistance(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_13678(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0060b8au, 0x1105u, 0x5ad4u, 0x963df6cf1905d349uL)
    }
}

private fun abiIFocusSettings_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFocusSettings_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFocusSettings_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFocusSettings_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFocusSettings_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFocusSettings_17(self: COpaquePointer?, a0: UByte): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class FocusSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Devices.FocusSettings"))
    var mode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFocusSettings_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFocusSettings_7(ptr, value))
        }
    var autoFocusRange: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFocusSettings_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFocusSettings_9(ptr, value))
        }
    var value: windows.media.devices.IReference_UInt32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFocusSettings_10(ptr, out.ptr))
        out.value?.let { windows.media.devices.IReference_UInt32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)) }
            checkHresult(abiIFocusSettings_11(ptr, q0))
        }
    var distance: windows.media.devices.IReference_ManualFocusDistance?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFocusSettings_12(ptr, out.ptr))
        out.value?.let { windows.media.devices.IReference_ManualFocusDistance(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xb0060b8au, 0x1105u, 0x5ad4u, 0x963df6cf1905d349uL)) }
            checkHresult(abiIFocusSettings_13(ptr, q0))
        }
    var waitForFocus: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFocusSettings_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIFocusSettings_15(ptr, (if (value) 1 else 0).toUByte()))
        }
    var disableDriverFallback: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFocusSettings_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIFocusSettings_17(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79958f6bu, 0x3263u, 0x4275u, 0x85d6aeae891c96eeuL)
    }
}

private fun abiIHdrVideoControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_HdrVideoMode: CValue<GUID> get() = guidOf(0xad0a4bbdu, 0x7630u, 0x53a4u, 0xaa9b35a8c7d4958cuL)

class IVectorView_HdrVideoMode(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_13563(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13564(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad0a4bbdu, 0x7630u, 0x53a4u, 0xaa9b35a8c7d4958cuL)
    }
}

private fun abiIHdrVideoControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHdrVideoControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHdrVideoControl_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class HdrVideoControl(ptr: COpaquePointer) : Inspectable(ptr) {
    val supported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHdrVideoControl_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val supportedModes: windows.media.devices.IVectorView_HdrVideoMode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHdrVideoControl_7(ptr, out.ptr))
        out.value?.let { windows.media.devices.IVectorView_HdrVideoMode(it) }
    }
    var mode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHdrVideoControl_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHdrVideoControl_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55d8e2d0u, 0x30c0u, 0x43bfu, 0x9b9a9799d70ced94uL)
    }
}

object HdrVideoMode {
    const val Off: Int = 0
    const val On: Int = 1
    const val Auto: Int = 2
}

class IDefaultAudioDeviceChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDefaultAudioDeviceChangedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val role: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDefaultAudioDeviceChangedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x110f882fu, 0x1c05u, 0x4657u, 0xa18e47c9b69f07abuL)
    }
}

class IMediaDeviceController(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getAvailableMediaStreamProperties(mediaStreamType: Int): windows.media.devices.IVectorView_IMediaEncodingProperties? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaDeviceController_6(ptr, mediaStreamType, out.ptr))
        out.value?.let { windows.media.devices.IVectorView_IMediaEncodingProperties(it) }
    }
    fun getMediaStreamProperties(mediaStreamType: Int): windows.media.mediaproperties.IMediaEncodingProperties? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaDeviceController_7(ptr, mediaStreamType, out.ptr))
        out.value?.let { windows.media.mediaproperties.IMediaEncodingProperties(it) }
    }
    suspend fun setMediaStreamPropertiesAsync(mediaStreamType: Int, mediaEncodingProperties: Inspectable?): Unit {
        val operation = memScoped {
            val q1 = mediaEncodingProperties?.let { query(it.ptr, guidOf(0xb4002af6u, 0xacd4u, 0x4e5au, 0xa24b5d7498a8b8c4uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaDeviceController_8(ptr, mediaStreamType, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6f8f5ceu, 0x209au, 0x48fbu, 0x86fcd44578f317e6uL)
    }
}

private fun abiIInfraredTorchControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_InfraredTorchMode: CValue<GUID> get() = guidOf(0xb5af65deu, 0xbdf4u, 0x5155u, 0xb2b63139978e9c24uL)

class IVectorView_InfraredTorchMode(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_13563(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13564(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5af65deu, 0xbdf4u, 0x5155u, 0xb2b63139978e9c24uL)
    }
}

private fun abiIInfraredTorchControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInfraredTorchControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInfraredTorchControl_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInfraredTorchControl_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInfraredTorchControl_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInfraredTorchControl_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInfraredTorchControl_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInfraredTorchControl_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class InfraredTorchControl(ptr: COpaquePointer) : Inspectable(ptr) {
    val isSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInfraredTorchControl_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val supportedModes: windows.media.devices.IVectorView_InfraredTorchMode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInfraredTorchControl_7(ptr, out.ptr))
        out.value?.let { windows.media.devices.IVectorView_InfraredTorchMode(it) }
    }
    var currentMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInfraredTorchControl_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInfraredTorchControl_9(ptr, value))
        }
    val minPower: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInfraredTorchControl_10(ptr, out.ptr))
        out.value
    }
    val maxPower: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInfraredTorchControl_11(ptr, out.ptr))
        out.value
    }
    val powerStep: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInfraredTorchControl_12(ptr, out.ptr))
        out.value
    }
    var power: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInfraredTorchControl_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInfraredTorchControl_14(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1cba2c83u, 0x6cb6u, 0x5a04u, 0xa6fc3be7b33ff056uL)
    }
}

object InfraredTorchMode {
    const val Off: Int = 0
    const val On: Int = 1
    const val AlternatingFrameIllumination: Int = 2
}

private fun abiIIsoSpeedControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_IsoSpeedPreset: CValue<GUID> get() = guidOf(0xef6c9fe3u, 0x6f9u, 0x5effu, 0x98a8917d9644c946uL)

class IVectorView_IsoSpeedPreset(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_13563(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13564(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef6c9fe3u, 0x6f9u, 0x5effu, 0x98a8917d9644c946uL)
    }
}

private fun abiIIsoSpeedControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsoSpeedControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsoSpeedControl_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIIsoSpeedControl2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsoSpeedControl2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsoSpeedControl2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsoSpeedControl2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsoSpeedControl2_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIIsoSpeedControl2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsoSpeedControl2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IsoSpeedControl(ptr: COpaquePointer) : Inspectable(ptr) {
    val supported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIsoSpeedControl_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val supportedPresets: windows.media.devices.IVectorView_IsoSpeedPreset? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIsoSpeedControl_7(ptr, out.ptr))
        out.value?.let { windows.media.devices.IVectorView_IsoSpeedPreset(it) }
    }
    val preset: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIsoSpeedControl_8(ptr, out.ptr))
        out.value
    }
    suspend fun setPresetAsync(preset: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIsoSpeedControl_9(ptr, preset, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val min: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIIsoSpeedControl2_6(query(this@IsoSpeedControl.ptr, guidOf(0x6f1578f2u, 0x6d77u, 0x4f8au, 0x8c2f6130b6395053uL)), out.ptr))
        out.value
    }
    val max: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIIsoSpeedControl2_7(query(this@IsoSpeedControl.ptr, guidOf(0x6f1578f2u, 0x6d77u, 0x4f8au, 0x8c2f6130b6395053uL)), out.ptr))
        out.value
    }
    val step: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIIsoSpeedControl2_8(query(this@IsoSpeedControl.ptr, guidOf(0x6f1578f2u, 0x6d77u, 0x4f8au, 0x8c2f6130b6395053uL)), out.ptr))
        out.value
    }
    val value: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIIsoSpeedControl2_9(query(this@IsoSpeedControl.ptr, guidOf(0x6f1578f2u, 0x6d77u, 0x4f8au, 0x8c2f6130b6395053uL)), out.ptr))
        out.value
    }
    suspend fun setValueAsync(isoSpeed: UInt): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIsoSpeedControl2_10(query(this@IsoSpeedControl.ptr, guidOf(0x6f1578f2u, 0x6d77u, 0x4f8au, 0x8c2f6130b6395053uL)), isoSpeed, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val auto: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIsoSpeedControl2_11(query(this@IsoSpeedControl.ptr, guidOf(0x6f1578f2u, 0x6d77u, 0x4f8au, 0x8c2f6130b6395053uL)), out.ptr))
        out.value.toInt() != 0
    }
    suspend fun setAutoAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIsoSpeedControl2_12(query(this@IsoSpeedControl.ptr, guidOf(0x6f1578f2u, 0x6d77u, 0x4f8au, 0x8c2f6130b6395053uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27b6c322u, 0x25adu, 0x4f1bu, 0xaaab524ab376ca33uL)
    }
}

object IsoSpeedPreset {
    const val Auto: Int = 0
    const val Iso50: Int = 1
    const val Iso80: Int = 2
    const val Iso100: Int = 3
    const val Iso200: Int = 4
    const val Iso400: Int = 5
    const val Iso800: Int = 6
    const val Iso1600: Int = 7
    const val Iso3200: Int = 8
    const val Iso6400: Int = 9
    const val Iso12800: Int = 10
    const val Iso25600: Int = 11
}

private fun abiIKeypadPressedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KeypadPressedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val telephonyKey: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIKeypadPressedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3a43900u, 0xb4fau, 0x49cdu, 0x944289af6568f601uL)
    }
}

private fun abiILowLagPhotoControl_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILowLagPhotoControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILowLagPhotoControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILowLagPhotoControl_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILowLagPhotoControl_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILowLagPhotoControl_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiILowLagPhotoControl_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILowLagPhotoControl_13(self: COpaquePointer?, a0: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILowLagPhotoControl_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LowLagPhotoControl(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getHighestConcurrentFrameRate(captureProperties: Inspectable?): windows.media.mediaproperties.MediaRatio? = memScoped {
        val q0 = captureProperties?.let { query(it.ptr, guidOf(0xb4002af6u, 0xacd4u, 0x4e5au, 0xa24b5d7498a8b8c4uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILowLagPhotoControl_6(ptr, q0, out.ptr))
        out.value?.let { windows.media.mediaproperties.MediaRatio(it) }
    }
    fun getCurrentFrameRate(): windows.media.mediaproperties.MediaRatio? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILowLagPhotoControl_7(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.MediaRatio(it) }
    }
    var thumbnailEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILowLagPhotoControl_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiILowLagPhotoControl_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var thumbnailFormat: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILowLagPhotoControl_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILowLagPhotoControl_11(ptr, value))
        }
    var desiredThumbnailSize: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiILowLagPhotoControl_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILowLagPhotoControl_13(ptr, value))
        }
    val hardwareAcceleratedThumbnailSupported: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiILowLagPhotoControl_14(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d5c4dd0u, 0xfadfu, 0x415du, 0xaee63baa529300c9uL)
    }
}

private fun abiILowLagPhotoSequenceControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILowLagPhotoSequenceControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILowLagPhotoSequenceControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILowLagPhotoSequenceControl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILowLagPhotoSequenceControl_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILowLagPhotoSequenceControl_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILowLagPhotoSequenceControl_12(self: COpaquePointer?, a0: Float): Int = method(self, 12).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiILowLagPhotoSequenceControl_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILowLagPhotoSequenceControl_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILowLagPhotoSequenceControl_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILowLagPhotoSequenceControl_16(self: COpaquePointer?, a0: UByte): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILowLagPhotoSequenceControl_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILowLagPhotoSequenceControl_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiILowLagPhotoSequenceControl_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILowLagPhotoSequenceControl_20(self: COpaquePointer?, a0: UInt): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILowLagPhotoSequenceControl_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LowLagPhotoSequenceControl(ptr: COpaquePointer) : Inspectable(ptr) {
    val supported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILowLagPhotoSequenceControl_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val maxPastPhotos: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiILowLagPhotoSequenceControl_7(ptr, out.ptr))
        out.value
    }
    val maxPhotosPerSecond: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiILowLagPhotoSequenceControl_8(ptr, out.ptr))
        out.value
    }
    var pastPhotoLimit: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiILowLagPhotoSequenceControl_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILowLagPhotoSequenceControl_10(ptr, value))
        }
    var photosPerSecondLimit: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiILowLagPhotoSequenceControl_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILowLagPhotoSequenceControl_12(ptr, value))
        }
    fun getHighestConcurrentFrameRate(captureProperties: Inspectable?): windows.media.mediaproperties.MediaRatio? = memScoped {
        val q0 = captureProperties?.let { query(it.ptr, guidOf(0xb4002af6u, 0xacd4u, 0x4e5au, 0xa24b5d7498a8b8c4uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILowLagPhotoSequenceControl_13(ptr, q0, out.ptr))
        out.value?.let { windows.media.mediaproperties.MediaRatio(it) }
    }
    fun getCurrentFrameRate(): windows.media.mediaproperties.MediaRatio? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILowLagPhotoSequenceControl_14(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.MediaRatio(it) }
    }
    var thumbnailEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILowLagPhotoSequenceControl_15(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiILowLagPhotoSequenceControl_16(ptr, (if (value) 1 else 0).toUByte()))
        }
    var thumbnailFormat: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILowLagPhotoSequenceControl_17(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILowLagPhotoSequenceControl_18(ptr, value))
        }
    var desiredThumbnailSize: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiILowLagPhotoSequenceControl_19(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILowLagPhotoSequenceControl_20(ptr, value))
        }
    val hardwareAcceleratedThumbnailSupported: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiILowLagPhotoSequenceControl_21(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3dcf909du, 0x6d16u, 0x409cu, 0xbafeb9a594c6fde6uL)
    }
}

object ManualFocusDistance {
    const val Infinity: Int = 0
    const val Hyperfocal: Int = 1
    const val Nearest: Int = 2
}

object MediaCaptureFocusState {
    const val Uninitialized: Int = 0
    const val Lost: Int = 1
    const val Searching: Int = 2
    const val Focused: Int = 3
    const val Failed: Int = 4
}

object MediaCaptureOptimization {
    const val Default: Int = 0
    const val Quality: Int = 1
    const val Latency: Int = 2
    const val Power: Int = 3
    const val LatencyThenQuality: Int = 4
    const val LatencyThenPower: Int = 5
    const val PowerAndQuality: Int = 6
}

object MediaCapturePauseBehavior {
    const val RetainHardwareResources: Int = 0
    const val ReleaseHardwareResources: Int = 1
}

private fun abiIMediaDeviceStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaDeviceStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaDeviceStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaDeviceStatics_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMediaDeviceStatics_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class MediaDevice(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getAudioCaptureSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaDeviceStatics_6(factory("Windows.Media.Devices.MediaDevice", guidOf(0xaa2d9a40u, 0x909fu, 0x4bbau, 0xbf8b0c0d296f14f0uL)), out.ptr))
            takeHstring(out.value)
        }
    
        fun getAudioRenderSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaDeviceStatics_7(factory("Windows.Media.Devices.MediaDevice", guidOf(0xaa2d9a40u, 0x909fu, 0x4bbau, 0xbf8b0c0d296f14f0uL)), out.ptr))
            takeHstring(out.value)
        }
    
        fun getVideoCaptureSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaDeviceStatics_8(factory("Windows.Media.Devices.MediaDevice", guidOf(0xaa2d9a40u, 0x909fu, 0x4bbau, 0xbf8b0c0d296f14f0uL)), out.ptr))
            takeHstring(out.value)
        }
    
        fun getDefaultAudioCaptureId(role: Int): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaDeviceStatics_9(factory("Windows.Media.Devices.MediaDevice", guidOf(0xaa2d9a40u, 0x909fu, 0x4bbau, 0xbf8b0c0d296f14f0uL)), role, out.ptr))
            takeHstring(out.value)
        }
    
        fun getDefaultAudioRenderId(role: Int): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaDeviceStatics_10(factory("Windows.Media.Devices.MediaDevice", guidOf(0xaa2d9a40u, 0x909fu, 0x4bbau, 0xbf8b0c0d296f14f0uL)), role, out.ptr))
            takeHstring(out.value)
        }
    
        fun onDefaultAudioCaptureDeviceChanged(handler: (Inspectable?, windows.media.devices.DefaultAudioCaptureDeviceChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Media.Devices.MediaDevice", guidOf(0xaa2d9a40u, 0x909fu, 0x4bbau, 0xbf8b0c0d296f14f0uL)), 11, 12, delegate2(guidOf(0x97d07327u, 0x2c78u, 0x57bcu, 0x98e6a24cd024cf5buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.media.devices.DefaultAudioCaptureDeviceChangedEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onDefaultAudioRenderDeviceChanged(handler: (Inspectable?, windows.media.devices.DefaultAudioRenderDeviceChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Media.Devices.MediaDevice", guidOf(0xaa2d9a40u, 0x909fu, 0x4bbau, 0xbf8b0c0d296f14f0uL)), 13, 14, delegate2(guidOf(0xfd732acau, 0xdafcu, 0x5b7du, 0xbf72b560b78d260cuL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.media.devices.DefaultAudioRenderDeviceChangedEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
    }
}

private fun abiIMediaDeviceControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaDeviceControl_8(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMediaDeviceControl_10(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class MediaDeviceControl(ptr: COpaquePointer) : Inspectable(ptr) {
    val capabilities: windows.media.devices.MediaDeviceControlCapabilities? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaDeviceControl_6(ptr, out.ptr))
        out.value?.let { windows.media.devices.MediaDeviceControlCapabilities(it) }
    }
    fun trySetValue(value0: Double): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaDeviceControl_8(ptr, value0, out.ptr))
        out.value.toInt() != 0
    }
    fun trySetAuto(value0: Boolean): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaDeviceControl_10(ptr, (if (value0) 1 else 0).toUByte(), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xefa8dfa9u, 0x6f75u, 0x4863u, 0xba0b583f3036b4deuL)
    }
}

private fun abiIMediaDeviceControlCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaDeviceControlCapabilities_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaDeviceControlCapabilities_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaDeviceControlCapabilities_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaDeviceControlCapabilities_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaDeviceControlCapabilities_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaDeviceControlCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    val supported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaDeviceControlCapabilities_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val min: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMediaDeviceControlCapabilities_7(ptr, out.ptr))
        out.value
    }
    val max: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMediaDeviceControlCapabilities_8(ptr, out.ptr))
        out.value
    }
    val step: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMediaDeviceControlCapabilities_9(ptr, out.ptr))
        out.value
    }
    val default: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMediaDeviceControlCapabilities_10(ptr, out.ptr))
        out.value
    }
    val autoModeSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaDeviceControlCapabilities_11(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23005816u, 0xeb85u, 0x43e2u, 0xb92b8240d5ee70ecuL)
    }
}

private fun abiIModuleCommandResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIModuleCommandResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ModuleCommandResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIModuleCommandResult_6(ptr, out.ptr))
        out.value
    }
    val result: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIModuleCommandResult_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x520d1eb4u, 0x1374u, 0x4c7du, 0xb1e439dcdf3eae4euL)
    }
}

private fun abiIOpticalImageStabilizationControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_OpticalImageStabilizationMode: CValue<GUID> get() = guidOf(0x8c2658d8u, 0xacaau, 0x5a80u, 0xb2591ba0697c6138uL)

class IVectorView_OpticalImageStabilizationMode(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_13563(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13564(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c2658d8u, 0xacaau, 0x5a80u, 0xb2591ba0697c6138uL)
    }
}

private fun abiIOpticalImageStabilizationControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpticalImageStabilizationControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpticalImageStabilizationControl_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class OpticalImageStabilizationControl(ptr: COpaquePointer) : Inspectable(ptr) {
    val supported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIOpticalImageStabilizationControl_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val supportedModes: windows.media.devices.IVectorView_OpticalImageStabilizationMode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOpticalImageStabilizationControl_7(ptr, out.ptr))
        out.value?.let { windows.media.devices.IVectorView_OpticalImageStabilizationMode(it) }
    }
    var mode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIOpticalImageStabilizationControl_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIOpticalImageStabilizationControl_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbfad9c1du, 0xbcu, 0x423bu, 0x8eb2a0178ca94247uL)
    }
}

object OpticalImageStabilizationMode {
    const val Off: Int = 0
    const val On: Int = 1
    const val Auto: Int = 2
}

private fun abiIPanelBasedOptimizationControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPanelBasedOptimizationControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPanelBasedOptimizationControl_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class PanelBasedOptimizationControl(ptr: COpaquePointer) : Inspectable(ptr) {
    val isSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPanelBasedOptimizationControl_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var panel: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPanelBasedOptimizationControl_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPanelBasedOptimizationControl_8(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33323223u, 0x6247u, 0x5419u, 0xa5a43d808645d917uL)
    }
}

private fun abiIPhotoConfirmationControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoConfirmationControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoConfirmationControl_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPhotoConfirmationControl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoConfirmationControl_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class PhotoConfirmationControl(ptr: COpaquePointer) : Inspectable(ptr) {
    val supported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhotoConfirmationControl_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var enabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhotoConfirmationControl_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPhotoConfirmationControl_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    var pixelFormat: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhotoConfirmationControl_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPhotoConfirmationControl_10(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8f3f363u, 0xff5eu, 0x4582u, 0xa9a80550f85a4a76uL)
    }
}

private fun abiIRedialRequestedEventArgs_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class RedialRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun handled(): Unit = memScoped {
        checkHresult(abiIRedialRequestedEventArgs_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7eb55209u, 0x76abu, 0x4c31u, 0xb40e4b58379d580cuL)
    }
}

private fun abiIRegionOfInterest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegionOfInterest_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRegionOfInterest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegionOfInterest_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRegionOfInterest_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegionOfInterest_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRegionOfInterest_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegionOfInterest_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIRegionOfInterest2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegionOfInterest2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRegionOfInterest2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegionOfInterest2_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRegionOfInterest2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegionOfInterest2_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class RegionOfInterest(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Devices.RegionOfInterest"))
    var autoFocusEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRegionOfInterest_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIRegionOfInterest_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var autoWhiteBalanceEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRegionOfInterest_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIRegionOfInterest_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var autoExposureEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRegionOfInterest_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIRegionOfInterest_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var bounds: windows.foundation.Rect
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIRegionOfInterest_12(ptr, out))
        windows.foundation.Rect.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIRegionOfInterest_13(ptr, byValue(s0, 16L)))
        }
    var type: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRegionOfInterest2_6(query(this@RegionOfInterest.ptr, guidOf(0x19fe2a91u, 0x73aau, 0x4d51u, 0x8a9d56ccf7db7f54uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRegionOfInterest2_7(query(this@RegionOfInterest.ptr, guidOf(0x19fe2a91u, 0x73aau, 0x4d51u, 0x8a9d56ccf7db7f54uL)), value))
        }
    var boundsNormalized: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRegionOfInterest2_8(query(this@RegionOfInterest.ptr, guidOf(0x19fe2a91u, 0x73aau, 0x4d51u, 0x8a9d56ccf7db7f54uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIRegionOfInterest2_9(query(this@RegionOfInterest.ptr, guidOf(0x19fe2a91u, 0x73aau, 0x4d51u, 0x8a9d56ccf7db7f54uL)), (if (value) 1 else 0).toUByte()))
        }
    var weight: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIRegionOfInterest2_10(query(this@RegionOfInterest.ptr, guidOf(0x19fe2a91u, 0x73aau, 0x4d51u, 0x8a9d56ccf7db7f54uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRegionOfInterest2_11(query(this@RegionOfInterest.ptr, guidOf(0x19fe2a91u, 0x73aau, 0x4d51u, 0x8a9d56ccf7db7f54uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5ecc834u, 0xce66u, 0x4e05u, 0xa78fcf391a5ec2d1uL)
    }
}

object RegionOfInterestType {
    const val Unknown: Int = 0
    const val Face: Int = 1
}

private fun abiIRegionsOfInterestControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_RegionOfInterest: CValue<GUID> get() = guidOf(0xd73144c7u, 0x9d75u, 0x5dfbu, 0x8040626202dcf454uL)

val IID_IIterator_RegionOfInterest: CValue<GUID> get() = guidOf(0x8eb80e4eu, 0x9691u, 0x594fu, 0x8b3df52ecc0f7837uL)

private fun abiIIterator_1_6_13781(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_13782(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_13783(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_RegionOfInterest(ptr: COpaquePointer) : ComIterator<windows.media.devices.RegionOfInterest?>(ptr) {
    override val current: windows.media.devices.RegionOfInterest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_13781(ptr, out.ptr))
        out.value?.let { windows.media.devices.RegionOfInterest(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_13782(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_13783(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8eb80e4eu, 0x9691u, 0x594fu, 0x8b3df52ecc0f7837uL)
    }
}

private fun abiIIterable_1_6_13784(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_RegionOfInterest(ptr: COpaquePointer) : ComIterable<windows.media.devices.RegionOfInterest?>(ptr) {
    override fun first(): windows.media.devices.IIterator_RegionOfInterest? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_13784(ptr, out.ptr))
        out.value?.let { windows.media.devices.IIterator_RegionOfInterest(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd73144c7u, 0x9d75u, 0x5dfbu, 0x8040626202dcf454uL)
    }
}

private fun abiIRegionsOfInterestControl_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRegionsOfInterestControl_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIRegionsOfInterestControl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegionsOfInterestControl_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegionsOfInterestControl_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegionsOfInterestControl_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RegionsOfInterestControl(ptr: COpaquePointer) : Inspectable(ptr) {
    val maxRegions: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIRegionsOfInterestControl_6(ptr, out.ptr))
        out.value
    }
    suspend fun setRegionsAsync(regions: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = regions?.let { query(it.ptr, guidOf(0xd73144c7u, 0x9d75u, 0x5dfbu, 0x8040626202dcf454uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRegionsOfInterestControl_7(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun setRegionsAsync(regions: Inspectable?, lockValues: Boolean): Unit {
        val operation = memScoped {
            val q0 = regions?.let { query(it.ptr, guidOf(0xd73144c7u, 0x9d75u, 0x5dfbu, 0x8040626202dcf454uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRegionsOfInterestControl_8(ptr, q0, (if (lockValues) 1 else 0).toUByte(), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun clearRegionsAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRegionsOfInterestControl_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val autoFocusSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRegionsOfInterestControl_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val autoWhiteBalanceSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRegionsOfInterestControl_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val autoExposureSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRegionsOfInterestControl_12(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc323f527u, 0xab0bu, 0x4558u, 0x8b5bdf5693db0378uL)
    }
}

val IID_IVectorView_CaptureSceneMode: CValue<GUID> get() = guidOf(0x9b915d69u, 0xe718u, 0x5b48u, 0xbb9454bdf3737ea5uL)

class IVectorView_CaptureSceneMode(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_13563(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13564(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b915d69u, 0xe718u, 0x5b48u, 0xbb9454bdf3737ea5uL)
    }
}

private fun abiISceneModeControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneModeControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceneModeControl_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class SceneModeControl(ptr: COpaquePointer) : Inspectable(ptr) {
    val supportedModes: windows.media.devices.IVectorView_CaptureSceneMode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISceneModeControl_6(ptr, out.ptr))
        out.value?.let { windows.media.devices.IVectorView_CaptureSceneMode(it) }
    }
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISceneModeControl_7(ptr, out.ptr))
        out.value
    }
    suspend fun setValueAsync(sceneMode: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISceneModeControl_8(ptr, sceneMode, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd48e5af7u, 0x8d59u, 0x4854u, 0x8c6212c70ba89b7cuL)
    }
}

object SendCommandStatus {
    const val Success: Int = 0
    const val DeviceNotAvailable: Int = 1
}

object TelephonyKey {
    const val D0: Int = 0
    const val D1: Int = 1
    const val D2: Int = 2
    const val D3: Int = 3
    const val D4: Int = 4
    const val D5: Int = 5
    const val D6: Int = 6
    const val D7: Int = 7
    const val D8: Int = 8
    const val D9: Int = 9
    const val Star: Int = 10
    const val Pound: Int = 11
    const val A: Int = 12
    const val B: Int = 13
    const val C: Int = 14
    const val D: Int = 15
}

private fun abiITorchControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITorchControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITorchControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITorchControl_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITorchControl_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITorchControl_11(self: COpaquePointer?, a0: Float): Int = method(self, 11).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

class TorchControl(ptr: COpaquePointer) : Inspectable(ptr) {
    val supported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITorchControl_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val powerSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITorchControl_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var enabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITorchControl_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiITorchControl_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var powerPercent: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiITorchControl_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITorchControl_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6053665u, 0x8250u, 0x416cu, 0x919a724296afa306uL)
    }
}

private fun abiIVideoDeviceController_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoDeviceController_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoDeviceController_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoDeviceController_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoDeviceController_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoDeviceController_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoDeviceController_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoDeviceController_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoDeviceController_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoDeviceController_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoDeviceController_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoDeviceController_17(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAdvancedVideoCaptureDeviceController_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAdvancedVideoCaptureDeviceController_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAdvancedVideoCaptureDeviceController2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedVideoCaptureDeviceController2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedVideoCaptureDeviceController2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedVideoCaptureDeviceController2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedVideoCaptureDeviceController2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedVideoCaptureDeviceController2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedVideoCaptureDeviceController2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedVideoCaptureDeviceController2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedVideoCaptureDeviceController2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedVideoCaptureDeviceController2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedVideoCaptureDeviceController2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedVideoCaptureDeviceController2_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedVideoCaptureDeviceController2_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAdvancedVideoCaptureDeviceController3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedVideoCaptureDeviceController3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedVideoCaptureDeviceController3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedVideoCaptureDeviceController4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedVideoCaptureDeviceController4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedVideoCaptureDeviceController4_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAdvancedVideoCaptureDeviceController4_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedVideoCaptureDeviceController4_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedVideoCaptureDeviceController4_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedVideoCaptureDeviceController5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedVideoCaptureDeviceController5_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAdvancedVideoCaptureDeviceController5_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAdvancedVideoCaptureDeviceController6_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedVideoCaptureDeviceController7_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedVideoCaptureDeviceController8_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedVideoCaptureDeviceController9_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedVideoCaptureDeviceController10_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedVideoCaptureDeviceController11_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class VideoDeviceController(ptr: COpaquePointer) : Inspectable(ptr) {
    val brightness: windows.media.devices.MediaDeviceControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoDeviceController_6(ptr, out.ptr))
        out.value?.let { windows.media.devices.MediaDeviceControl(it) }
    }
    val contrast: windows.media.devices.MediaDeviceControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoDeviceController_7(ptr, out.ptr))
        out.value?.let { windows.media.devices.MediaDeviceControl(it) }
    }
    val hue: windows.media.devices.MediaDeviceControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoDeviceController_8(ptr, out.ptr))
        out.value?.let { windows.media.devices.MediaDeviceControl(it) }
    }
    val whiteBalance: windows.media.devices.MediaDeviceControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoDeviceController_9(ptr, out.ptr))
        out.value?.let { windows.media.devices.MediaDeviceControl(it) }
    }
    val backlightCompensation: windows.media.devices.MediaDeviceControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoDeviceController_10(ptr, out.ptr))
        out.value?.let { windows.media.devices.MediaDeviceControl(it) }
    }
    val pan: windows.media.devices.MediaDeviceControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoDeviceController_11(ptr, out.ptr))
        out.value?.let { windows.media.devices.MediaDeviceControl(it) }
    }
    val tilt: windows.media.devices.MediaDeviceControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoDeviceController_12(ptr, out.ptr))
        out.value?.let { windows.media.devices.MediaDeviceControl(it) }
    }
    val zoom: windows.media.devices.MediaDeviceControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoDeviceController_13(ptr, out.ptr))
        out.value?.let { windows.media.devices.MediaDeviceControl(it) }
    }
    val roll: windows.media.devices.MediaDeviceControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoDeviceController_14(ptr, out.ptr))
        out.value?.let { windows.media.devices.MediaDeviceControl(it) }
    }
    val exposure: windows.media.devices.MediaDeviceControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoDeviceController_15(ptr, out.ptr))
        out.value?.let { windows.media.devices.MediaDeviceControl(it) }
    }
    val focus: windows.media.devices.MediaDeviceControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoDeviceController_16(ptr, out.ptr))
        out.value?.let { windows.media.devices.MediaDeviceControl(it) }
    }
    fun trySetPowerlineFrequency(value0: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVideoDeviceController_17(ptr, value0, out.ptr))
        out.value.toInt() != 0
    }
    fun getAvailableMediaStreamProperties(mediaStreamType: Int): windows.media.devices.IVectorView_IMediaEncodingProperties? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaDeviceController_6(query(this@VideoDeviceController.ptr, guidOf(0xf6f8f5ceu, 0x209au, 0x48fbu, 0x86fcd44578f317e6uL)), mediaStreamType, out.ptr))
        out.value?.let { windows.media.devices.IVectorView_IMediaEncodingProperties(it) }
    }
    fun getMediaStreamProperties(mediaStreamType: Int): windows.media.mediaproperties.IMediaEncodingProperties? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaDeviceController_7(query(this@VideoDeviceController.ptr, guidOf(0xf6f8f5ceu, 0x209au, 0x48fbu, 0x86fcd44578f317e6uL)), mediaStreamType, out.ptr))
        out.value?.let { windows.media.mediaproperties.IMediaEncodingProperties(it) }
    }
    suspend fun setMediaStreamPropertiesAsync(mediaStreamType: Int, mediaEncodingProperties: Inspectable?): Unit {
        val operation = memScoped {
            val q1 = mediaEncodingProperties?.let { query(it.ptr, guidOf(0xb4002af6u, 0xacd4u, 0x4e5au, 0xa24b5d7498a8b8c4uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaDeviceController_8(query(this@VideoDeviceController.ptr, guidOf(0xf6f8f5ceu, 0x209au, 0x48fbu, 0x86fcd44578f317e6uL)), mediaStreamType, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun setDeviceProperty(propertyId: String, propertyValue: Inspectable?): Unit = memScoped {
        val h0 = hstringOf(propertyId)
        checkHresult(abiIAdvancedVideoCaptureDeviceController_6(query(this@VideoDeviceController.ptr, guidOf(0xde6ff4d3u, 0x2b96u, 0x4583u, 0x80abb5b01dc6a8d7uL)), h0, propertyValue?.ptr))
        Unit
    }
    fun getDeviceProperty(propertyId: String): Inspectable? = memScoped {
        val h0 = hstringOf(propertyId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController_7(query(this@VideoDeviceController.ptr, guidOf(0xde6ff4d3u, 0x2b96u, 0x4583u, 0x80abb5b01dc6a8d7uL)), h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val lowLagPhotoSequence: windows.media.devices.LowLagPhotoSequenceControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController2_6(query(this@VideoDeviceController.ptr, guidOf(0x8bb94f8fu, 0xf11au, 0x43dbu, 0xb40211930b80ae56uL)), out.ptr))
        out.value?.let { windows.media.devices.LowLagPhotoSequenceControl(it) }
    }
    val lowLagPhoto: windows.media.devices.LowLagPhotoControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController2_7(query(this@VideoDeviceController.ptr, guidOf(0x8bb94f8fu, 0xf11au, 0x43dbu, 0xb40211930b80ae56uL)), out.ptr))
        out.value?.let { windows.media.devices.LowLagPhotoControl(it) }
    }
    val sceneModeControl: windows.media.devices.SceneModeControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController2_8(query(this@VideoDeviceController.ptr, guidOf(0x8bb94f8fu, 0xf11au, 0x43dbu, 0xb40211930b80ae56uL)), out.ptr))
        out.value?.let { windows.media.devices.SceneModeControl(it) }
    }
    val torchControl: windows.media.devices.TorchControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController2_9(query(this@VideoDeviceController.ptr, guidOf(0x8bb94f8fu, 0xf11au, 0x43dbu, 0xb40211930b80ae56uL)), out.ptr))
        out.value?.let { windows.media.devices.TorchControl(it) }
    }
    val flashControl: windows.media.devices.FlashControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController2_10(query(this@VideoDeviceController.ptr, guidOf(0x8bb94f8fu, 0xf11au, 0x43dbu, 0xb40211930b80ae56uL)), out.ptr))
        out.value?.let { windows.media.devices.FlashControl(it) }
    }
    val whiteBalanceControl: windows.media.devices.WhiteBalanceControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController2_11(query(this@VideoDeviceController.ptr, guidOf(0x8bb94f8fu, 0xf11au, 0x43dbu, 0xb40211930b80ae56uL)), out.ptr))
        out.value?.let { windows.media.devices.WhiteBalanceControl(it) }
    }
    val exposureControl: windows.media.devices.ExposureControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController2_12(query(this@VideoDeviceController.ptr, guidOf(0x8bb94f8fu, 0xf11au, 0x43dbu, 0xb40211930b80ae56uL)), out.ptr))
        out.value?.let { windows.media.devices.ExposureControl(it) }
    }
    val focusControl: windows.media.devices.FocusControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController2_13(query(this@VideoDeviceController.ptr, guidOf(0x8bb94f8fu, 0xf11au, 0x43dbu, 0xb40211930b80ae56uL)), out.ptr))
        out.value?.let { windows.media.devices.FocusControl(it) }
    }
    val exposureCompensationControl: windows.media.devices.ExposureCompensationControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController2_14(query(this@VideoDeviceController.ptr, guidOf(0x8bb94f8fu, 0xf11au, 0x43dbu, 0xb40211930b80ae56uL)), out.ptr))
        out.value?.let { windows.media.devices.ExposureCompensationControl(it) }
    }
    val isoSpeedControl: windows.media.devices.IsoSpeedControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController2_15(query(this@VideoDeviceController.ptr, guidOf(0x8bb94f8fu, 0xf11au, 0x43dbu, 0xb40211930b80ae56uL)), out.ptr))
        out.value?.let { windows.media.devices.IsoSpeedControl(it) }
    }
    val regionsOfInterestControl: windows.media.devices.RegionsOfInterestControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController2_16(query(this@VideoDeviceController.ptr, guidOf(0x8bb94f8fu, 0xf11au, 0x43dbu, 0xb40211930b80ae56uL)), out.ptr))
        out.value?.let { windows.media.devices.RegionsOfInterestControl(it) }
    }
    var primaryUse: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController2_17(query(this@VideoDeviceController.ptr, guidOf(0x8bb94f8fu, 0xf11au, 0x43dbu, 0xb40211930b80ae56uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAdvancedVideoCaptureDeviceController2_18(query(this@VideoDeviceController.ptr, guidOf(0x8bb94f8fu, 0xf11au, 0x43dbu, 0xb40211930b80ae56uL)), value))
        }
    val variablePhotoSequenceController: windows.media.devices.core.VariablePhotoSequenceController? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController3_6(query(this@VideoDeviceController.ptr, guidOf(0xa98b8f34u, 0xee0du, 0x470cu, 0xb9f04229c4bbd089uL)), out.ptr))
        out.value?.let { windows.media.devices.core.VariablePhotoSequenceController(it) }
    }
    val photoConfirmationControl: windows.media.devices.PhotoConfirmationControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController3_7(query(this@VideoDeviceController.ptr, guidOf(0xa98b8f34u, 0xee0du, 0x470cu, 0xb9f04229c4bbd089uL)), out.ptr))
        out.value?.let { windows.media.devices.PhotoConfirmationControl(it) }
    }
    val zoomControl: windows.media.devices.ZoomControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController3_8(query(this@VideoDeviceController.ptr, guidOf(0xa98b8f34u, 0xee0du, 0x470cu, 0xb9f04229c4bbd089uL)), out.ptr))
        out.value?.let { windows.media.devices.ZoomControl(it) }
    }
    val exposurePriorityVideoControl: windows.media.devices.ExposurePriorityVideoControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController4_6(query(this@VideoDeviceController.ptr, guidOf(0xea9fbfafu, 0xd371u, 0x41c3u, 0x9a17824a87ebdfd2uL)), out.ptr))
        out.value?.let { windows.media.devices.ExposurePriorityVideoControl(it) }
    }
    var desiredOptimization: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController4_7(query(this@VideoDeviceController.ptr, guidOf(0xea9fbfafu, 0xd371u, 0x41c3u, 0x9a17824a87ebdfd2uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAdvancedVideoCaptureDeviceController4_8(query(this@VideoDeviceController.ptr, guidOf(0xea9fbfafu, 0xd371u, 0x41c3u, 0x9a17824a87ebdfd2uL)), value))
        }
    val hdrVideoControl: windows.media.devices.HdrVideoControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController4_9(query(this@VideoDeviceController.ptr, guidOf(0xea9fbfafu, 0xd371u, 0x41c3u, 0x9a17824a87ebdfd2uL)), out.ptr))
        out.value?.let { windows.media.devices.HdrVideoControl(it) }
    }
    val opticalImageStabilizationControl: windows.media.devices.OpticalImageStabilizationControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController4_10(query(this@VideoDeviceController.ptr, guidOf(0xea9fbfafu, 0xd371u, 0x41c3u, 0x9a17824a87ebdfd2uL)), out.ptr))
        out.value?.let { windows.media.devices.OpticalImageStabilizationControl(it) }
    }
    val advancedPhotoControl: windows.media.devices.AdvancedPhotoControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController4_11(query(this@VideoDeviceController.ptr, guidOf(0xea9fbfafu, 0xd371u, 0x41c3u, 0x9a17824a87ebdfd2uL)), out.ptr))
        out.value?.let { windows.media.devices.AdvancedPhotoControl(it) }
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController5_6(query(this@VideoDeviceController.ptr, guidOf(0x33512b17u, 0xb9cbu, 0x4a23u, 0xb875f9eaab535492uL)), out.ptr))
        takeHstring(out.value)
    }
    fun getDevicePropertyById(propertyId: String, maxPropertyValueSize: Inspectable?): windows.media.devices.VideoDeviceControllerGetDevicePropertyResult? = memScoped {
        val h0 = hstringOf(propertyId)
        val q1 = maxPropertyValueSize?.let { query(it.ptr, guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController5_7(query(this@VideoDeviceController.ptr, guidOf(0x33512b17u, 0xb9cbu, 0x4a23u, 0xb875f9eaab535492uL)), h0, q1, out.ptr))
        out.value?.let { windows.media.devices.VideoDeviceControllerGetDevicePropertyResult(it) }
    }
    fun setDevicePropertyById(propertyId: String, propertyValue: Inspectable?): Int = memScoped {
        val h0 = hstringOf(propertyId)
        val out = alloc<IntVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController5_8(query(this@VideoDeviceController.ptr, guidOf(0x33512b17u, 0xb9cbu, 0x4a23u, 0xb875f9eaab535492uL)), h0, propertyValue?.ptr, out.ptr))
        out.value
    }
    val videoTemporalDenoisingControl: windows.media.devices.VideoTemporalDenoisingControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController6_6(query(this@VideoDeviceController.ptr, guidOf(0xb6563a53u, 0x68a1u, 0x44b7u, 0x9f89b5fa97ac0cbeuL)), out.ptr))
        out.value?.let { windows.media.devices.VideoTemporalDenoisingControl(it) }
    }
    val infraredTorchControl: windows.media.devices.InfraredTorchControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController7_6(query(this@VideoDeviceController.ptr, guidOf(0x8d2927f0u, 0xa054u, 0x50e7u, 0xb7df7c04234d10f0uL)), out.ptr))
        out.value?.let { windows.media.devices.InfraredTorchControl(it) }
    }
    val panelBasedOptimizationControl: windows.media.devices.PanelBasedOptimizationControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController8_6(query(this@VideoDeviceController.ptr, guidOf(0xd843f010u, 0xe7fbu, 0x595bu, 0x9a780e54c4532b43uL)), out.ptr))
        out.value?.let { windows.media.devices.PanelBasedOptimizationControl(it) }
    }
    val digitalWindowControl: windows.media.devices.DigitalWindowControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController9_6(query(this@VideoDeviceController.ptr, guidOf(0x8bdca95du, 0x255u, 0x51bcu, 0xa10d5a169ec1625auL)), out.ptr))
        out.value?.let { windows.media.devices.DigitalWindowControl(it) }
    }
    val cameraOcclusionInfo: windows.media.devices.CameraOcclusionInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController10_6(query(this@VideoDeviceController.ptr, guidOf(0xc621b82du, 0xd6f0u, 0x5c1bu, 0xa388a6e938407146uL)), out.ptr))
        out.value?.let { windows.media.devices.CameraOcclusionInfo(it) }
    }
    fun tryAcquireExclusiveControl(deviceId: String, mode: Int): Boolean = memScoped {
        val h0 = hstringOf(deviceId)
        val out = alloc<UByteVar>()
        checkHresult(abiIAdvancedVideoCaptureDeviceController11_6(query(this@VideoDeviceController.ptr, guidOf(0xd5b65ae2u, 0x3772u, 0x580cu, 0xa630e75de9106904uL)), h0, mode, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x99555575u, 0x2e2eu, 0x40b8u, 0xb6c7f82d10013210uL)
    }
}

private fun abiIVideoDeviceControllerGetDevicePropertyResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoDeviceControllerGetDevicePropertyResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VideoDeviceControllerGetDevicePropertyResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVideoDeviceControllerGetDevicePropertyResult_6(ptr, out.ptr))
        out.value
    }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoDeviceControllerGetDevicePropertyResult_7(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc5d88395u, 0x6ed5u, 0x4790u, 0x8b5d0ef13935d0f8uL)
    }
}

object VideoDeviceControllerGetDevicePropertyStatus {
    const val Success: Int = 0
    const val UnknownFailure: Int = 1
    const val BufferTooSmall: Int = 2
    const val NotSupported: Int = 3
    const val DeviceNotAvailable: Int = 4
    const val MaxPropertyValueSizeTooSmall: Int = 5
    const val MaxPropertyValueSizeRequired: Int = 6
}

object VideoDeviceControllerSetDevicePropertyStatus {
    const val Success: Int = 0
    const val UnknownFailure: Int = 1
    const val NotSupported: Int = 2
    const val InvalidValue: Int = 3
    const val DeviceNotAvailable: Int = 4
    const val NotInControl: Int = 5
}

private fun abiIVideoTemporalDenoisingControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_VideoTemporalDenoisingMode: CValue<GUID> get() = guidOf(0x94d5da9u, 0x91ccu, 0x55d8u, 0xb7b752e597156987uL)

class IVectorView_VideoTemporalDenoisingMode(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_13563(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13564(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94d5da9u, 0x91ccu, 0x55d8u, 0xb7b752e597156987uL)
    }
}

private fun abiIVideoTemporalDenoisingControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoTemporalDenoisingControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoTemporalDenoisingControl_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class VideoTemporalDenoisingControl(ptr: COpaquePointer) : Inspectable(ptr) {
    val supported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVideoTemporalDenoisingControl_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val supportedModes: windows.media.devices.IVectorView_VideoTemporalDenoisingMode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoTemporalDenoisingControl_7(ptr, out.ptr))
        out.value?.let { windows.media.devices.IVectorView_VideoTemporalDenoisingMode(it) }
    }
    var mode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVideoTemporalDenoisingControl_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVideoTemporalDenoisingControl_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ab34735u, 0x3e2au, 0x4a32u, 0xbaff4358c4fbdd57uL)
    }
}

object VideoTemporalDenoisingMode {
    const val Off: Int = 0
    const val On: Int = 1
    const val Auto: Int = 2
}

private fun abiIWhiteBalanceControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWhiteBalanceControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWhiteBalanceControl_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWhiteBalanceControl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWhiteBalanceControl_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWhiteBalanceControl_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWhiteBalanceControl_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWhiteBalanceControl_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class WhiteBalanceControl(ptr: COpaquePointer) : Inspectable(ptr) {
    val supported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWhiteBalanceControl_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val preset: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWhiteBalanceControl_7(ptr, out.ptr))
        out.value
    }
    suspend fun setPresetAsync(preset: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWhiteBalanceControl_8(ptr, preset, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val min: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIWhiteBalanceControl_9(ptr, out.ptr))
        out.value
    }
    val max: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIWhiteBalanceControl_10(ptr, out.ptr))
        out.value
    }
    val step: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIWhiteBalanceControl_11(ptr, out.ptr))
        out.value
    }
    val value: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIWhiteBalanceControl_12(ptr, out.ptr))
        out.value
    }
    suspend fun setValueAsync(temperature: UInt): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWhiteBalanceControl_13(ptr, temperature, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x781f047eu, 0x7162u, 0x49c8u, 0xa8f99481c565363euL)
    }
}

private fun abiIZoomControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIZoomControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIZoomControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIZoomControl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIZoomControl_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIZoomControl_11(self: COpaquePointer?, a0: Float): Int = method(self, 11).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

val IID_IVectorView_ZoomTransitionMode: CValue<GUID> get() = guidOf(0x4d556155u, 0xd021u, 0x5a46u, 0x9a1cf401d61b8529uL)

class IVectorView_ZoomTransitionMode(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_13563(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13564(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d556155u, 0xd021u, 0x5a46u, 0x9a1cf401d61b8529uL)
    }
}

private fun abiIZoomControl2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIZoomControl2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIZoomControl2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ZoomControl(ptr: COpaquePointer) : Inspectable(ptr) {
    val supported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIZoomControl_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val min: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIZoomControl_7(ptr, out.ptr))
        out.value
    }
    val max: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIZoomControl_8(ptr, out.ptr))
        out.value
    }
    val step: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIZoomControl_9(ptr, out.ptr))
        out.value
    }
    var value: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIZoomControl_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIZoomControl_11(ptr, value))
        }
    val supportedModes: windows.media.devices.IVectorView_ZoomTransitionMode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIZoomControl2_6(query(this@ZoomControl.ptr, guidOf(0x69843db0u, 0x2e99u, 0x4641u, 0x8529184f319d1671uL)), out.ptr))
        out.value?.let { windows.media.devices.IVectorView_ZoomTransitionMode(it) }
    }
    val mode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIZoomControl2_7(query(this@ZoomControl.ptr, guidOf(0x69843db0u, 0x2e99u, 0x4641u, 0x8529184f319d1671uL)), out.ptr))
        out.value
    }
    fun configure(settings: windows.media.devices.ZoomSettings?): Unit = memScoped {
        checkHresult(abiIZoomControl2_8(query(this@ZoomControl.ptr, guidOf(0x69843db0u, 0x2e99u, 0x4641u, 0x8529184f319d1671uL)), settings?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a1e0b12u, 0x32dau, 0x4c17u, 0xbfd78d0c73c8f5a5uL)
    }
}

private fun abiIZoomSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIZoomSettings_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIZoomSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIZoomSettings_9(self: COpaquePointer?, a0: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

class ZoomSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Devices.ZoomSettings"))
    var mode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIZoomSettings_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIZoomSettings_7(ptr, value))
        }
    var value: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIZoomSettings_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIZoomSettings_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ad66b24u, 0x14b4u, 0x4bfdu, 0xb18f88fe24463b52uL)
    }
}

object ZoomTransitionMode {
    const val Auto: Int = 0
    const val Direct: Int = 1
    const val Smooth: Int = 2
}

