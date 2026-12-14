@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.perception

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIKnownCameraIntrinsicsPropertiesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownCameraIntrinsicsPropertiesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownCameraIntrinsicsPropertiesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownCameraIntrinsicsPropertiesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KnownCameraIntrinsicsProperties(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val focalLength: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownCameraIntrinsicsPropertiesStatics_6(factory("Windows.Devices.Perception.KnownCameraIntrinsicsProperties", guidOf(0x8c03978u, 0x437au, 0x4d97u, 0xa663fd3195600249uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val principalPoint: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownCameraIntrinsicsPropertiesStatics_7(factory("Windows.Devices.Perception.KnownCameraIntrinsicsProperties", guidOf(0x8c03978u, 0x437au, 0x4d97u, 0xa663fd3195600249uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val radialDistortion: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownCameraIntrinsicsPropertiesStatics_8(factory("Windows.Devices.Perception.KnownCameraIntrinsicsProperties", guidOf(0x8c03978u, 0x437au, 0x4d97u, 0xa663fd3195600249uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val tangentialDistortion: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownCameraIntrinsicsPropertiesStatics_9(factory("Windows.Devices.Perception.KnownCameraIntrinsicsProperties", guidOf(0x8c03978u, 0x437au, 0x4d97u, 0xa663fd3195600249uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIKnownPerceptionColorFrameSourcePropertiesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownPerceptionColorFrameSourcePropertiesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownPerceptionColorFrameSourcePropertiesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KnownPerceptionColorFrameSourceProperties(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val exposure: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionColorFrameSourcePropertiesStatics_6(factory("Windows.Devices.Perception.KnownPerceptionColorFrameSourceProperties", guidOf(0x5df1cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de4buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val autoExposureEnabled: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionColorFrameSourcePropertiesStatics_7(factory("Windows.Devices.Perception.KnownPerceptionColorFrameSourceProperties", guidOf(0x5df1cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de4buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val exposureCompensation: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionColorFrameSourcePropertiesStatics_8(factory("Windows.Devices.Perception.KnownPerceptionColorFrameSourceProperties", guidOf(0x5df1cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de4buL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIKnownPerceptionDepthFrameSourcePropertiesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownPerceptionDepthFrameSourcePropertiesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KnownPerceptionDepthFrameSourceProperties(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val minDepth: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionDepthFrameSourcePropertiesStatics_6(factory("Windows.Devices.Perception.KnownPerceptionDepthFrameSourceProperties", guidOf(0x5df1cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de4auL)), out.ptr))
            takeHstring(out.value)
        }
    
        val maxDepth: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionDepthFrameSourcePropertiesStatics_7(factory("Windows.Devices.Perception.KnownPerceptionDepthFrameSourceProperties", guidOf(0x5df1cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de4auL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIKnownPerceptionFrameSourcePropertiesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownPerceptionFrameSourcePropertiesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownPerceptionFrameSourcePropertiesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownPerceptionFrameSourcePropertiesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownPerceptionFrameSourcePropertiesStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownPerceptionFrameSourcePropertiesStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KnownPerceptionFrameSourceProperties(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val id: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionFrameSourcePropertiesStatics_6(factory("Windows.Devices.Perception.KnownPerceptionFrameSourceProperties", guidOf(0x5df1cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de47uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val physicalDeviceIds: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionFrameSourcePropertiesStatics_7(factory("Windows.Devices.Perception.KnownPerceptionFrameSourceProperties", guidOf(0x5df1cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de47uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val frameKind: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionFrameSourcePropertiesStatics_8(factory("Windows.Devices.Perception.KnownPerceptionFrameSourceProperties", guidOf(0x5df1cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de47uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val deviceModelVersion: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionFrameSourcePropertiesStatics_9(factory("Windows.Devices.Perception.KnownPerceptionFrameSourceProperties", guidOf(0x5df1cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de47uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val enclosureLocation: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionFrameSourcePropertiesStatics_10(factory("Windows.Devices.Perception.KnownPerceptionFrameSourceProperties", guidOf(0x5df1cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de47uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val deviceId: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionFrameSourcePropertiesStatics2_6(factory("Windows.Devices.Perception.KnownPerceptionFrameSourceProperties", guidOf(0xa9c86871u, 0x5dcu, 0x4a4du, 0x8a5ca4ecf26bbc46uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIKnownPerceptionInfraredFrameSourcePropertiesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownPerceptionInfraredFrameSourcePropertiesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownPerceptionInfraredFrameSourcePropertiesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownPerceptionInfraredFrameSourcePropertiesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownPerceptionInfraredFrameSourcePropertiesStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownPerceptionInfraredFrameSourcePropertiesStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownPerceptionInfraredFrameSourcePropertiesStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KnownPerceptionInfraredFrameSourceProperties(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val exposure: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionInfraredFrameSourcePropertiesStatics_6(factory("Windows.Devices.Perception.KnownPerceptionInfraredFrameSourceProperties", guidOf(0x5df1cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de49uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val autoExposureEnabled: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionInfraredFrameSourcePropertiesStatics_7(factory("Windows.Devices.Perception.KnownPerceptionInfraredFrameSourceProperties", guidOf(0x5df1cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de49uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val exposureCompensation: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionInfraredFrameSourcePropertiesStatics_8(factory("Windows.Devices.Perception.KnownPerceptionInfraredFrameSourceProperties", guidOf(0x5df1cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de49uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val activeIlluminationEnabled: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionInfraredFrameSourcePropertiesStatics_9(factory("Windows.Devices.Perception.KnownPerceptionInfraredFrameSourceProperties", guidOf(0x5df1cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de49uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val ambientSubtractionEnabled: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionInfraredFrameSourcePropertiesStatics_10(factory("Windows.Devices.Perception.KnownPerceptionInfraredFrameSourceProperties", guidOf(0x5df1cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de49uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val structureLightPatternEnabled: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionInfraredFrameSourcePropertiesStatics_11(factory("Windows.Devices.Perception.KnownPerceptionInfraredFrameSourceProperties", guidOf(0x5df1cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de49uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val interleavedIlluminationEnabled: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionInfraredFrameSourcePropertiesStatics_12(factory("Windows.Devices.Perception.KnownPerceptionInfraredFrameSourceProperties", guidOf(0x5df1cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de49uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIKnownPerceptionVideoFrameSourcePropertiesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownPerceptionVideoFrameSourcePropertiesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownPerceptionVideoFrameSourcePropertiesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownPerceptionVideoFrameSourcePropertiesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownPerceptionVideoFrameSourcePropertiesStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KnownPerceptionVideoFrameSourceProperties(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val videoProfile: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionVideoFrameSourcePropertiesStatics_6(factory("Windows.Devices.Perception.KnownPerceptionVideoFrameSourceProperties", guidOf(0x5df1cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de48uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val supportedVideoProfiles: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionVideoFrameSourcePropertiesStatics_7(factory("Windows.Devices.Perception.KnownPerceptionVideoFrameSourceProperties", guidOf(0x5df1cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de48uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val availableVideoProfiles: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionVideoFrameSourcePropertiesStatics_8(factory("Windows.Devices.Perception.KnownPerceptionVideoFrameSourceProperties", guidOf(0x5df1cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de48uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val isMirrored: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionVideoFrameSourcePropertiesStatics_9(factory("Windows.Devices.Perception.KnownPerceptionVideoFrameSourceProperties", guidOf(0x5df1cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de48uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val cameraIntrinsics: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionVideoFrameSourcePropertiesStatics_10(factory("Windows.Devices.Perception.KnownPerceptionVideoFrameSourceProperties", guidOf(0x5df1cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de48uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIKnownPerceptionVideoProfilePropertiesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownPerceptionVideoProfilePropertiesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownPerceptionVideoProfilePropertiesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownPerceptionVideoProfilePropertiesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownPerceptionVideoProfilePropertiesStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KnownPerceptionVideoProfileProperties(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val bitmapPixelFormat: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionVideoProfilePropertiesStatics_6(factory("Windows.Devices.Perception.KnownPerceptionVideoProfileProperties", guidOf(0x8f08e2e7u, 0x5a76u, 0x43e3u, 0xa13ada3d91a9ef98uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val bitmapAlphaMode: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionVideoProfilePropertiesStatics_7(factory("Windows.Devices.Perception.KnownPerceptionVideoProfileProperties", guidOf(0x8f08e2e7u, 0x5a76u, 0x43e3u, 0xa13ada3d91a9ef98uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val width: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionVideoProfilePropertiesStatics_8(factory("Windows.Devices.Perception.KnownPerceptionVideoProfileProperties", guidOf(0x8f08e2e7u, 0x5a76u, 0x43e3u, 0xa13ada3d91a9ef98uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val height: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionVideoProfilePropertiesStatics_9(factory("Windows.Devices.Perception.KnownPerceptionVideoProfileProperties", guidOf(0x8f08e2e7u, 0x5a76u, 0x43e3u, 0xa13ada3d91a9ef98uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val frameDuration: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionVideoProfilePropertiesStatics_10(factory("Windows.Devices.Perception.KnownPerceptionVideoProfileProperties", guidOf(0x8f08e2e7u, 0x5a76u, 0x43e3u, 0xa13ada3d91a9ef98uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIPerceptionColorFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_6491(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class PerceptionColorFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    val videoFrame: windows.media.VideoFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionColorFrame_6(ptr, out.ptr))
        out.value?.let { windows.media.VideoFrame(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_6491(query(this@PerceptionColorFrame.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe621549u, 0x2cbfu, 0x4f94u, 0x9861f817ea317747uL)
    }
}

private fun abiIPerceptionColorFrameArrivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionColorFrameArrivedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PerceptionColorFrameArrivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val relativeTime: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPerceptionColorFrameArrivedEventArgs_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    fun tryOpenFrame(): windows.devices.perception.PerceptionColorFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionColorFrameArrivedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionColorFrame(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8fad02d5u, 0x86f7u, 0x4d8du, 0xb9665a3761ba9f59uL)
    }
}

private fun abiIPerceptionColorFrameReader_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionColorFrameReader_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionColorFrameReader_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPerceptionColorFrameReader_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PerceptionColorFrameReader(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onFrameArrived(handler: (windows.devices.perception.PerceptionColorFrameReader?, windows.devices.perception.PerceptionColorFrameArrivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xa4a50ea5u, 0x778du, 0x5056u, 0xa1cf546a1be2c010uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionColorFrameReader(it) }
            val p1 = lent(a1) { windows.devices.perception.PerceptionColorFrameArrivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val source: windows.devices.perception.PerceptionColorFrameSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionColorFrameReader_8(ptr, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionColorFrameSource(it) }
    }
    var isPaused: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPerceptionColorFrameReader_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPerceptionColorFrameReader_10(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun tryReadLatestFrame(): windows.devices.perception.PerceptionColorFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionColorFrameReader_11(ptr, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionColorFrame(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_6491(query(this@PerceptionColorFrameReader.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7650f56eu, 0xb9f5u, 0x461bu, 0x83adf222af2aaadcuL)
    }
}

private fun abiIPerceptionColorFrameSource_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionColorFrameSource_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionColorFrameSource_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionColorFrameSource_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionColorFrameSource_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionColorFrameSource_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_Object: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)

private fun abiIMapView_2_6_6504(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_6505(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_6506(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_6504(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_6505(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_6506(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)
    }
}

private fun abiIPerceptionColorFrameSource_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_PerceptionVideoProfile: CValue<GUID> get() = guidOf(0x8dcb30e8u, 0x4ec1u, 0x51b7u, 0x999710f325f03d47uL)

private fun abiIVectorView_1_6_6508(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_6509(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_PerceptionVideoProfile(ptr: COpaquePointer) : ComVector<windows.devices.perception.PerceptionVideoProfile?>(ptr) {
    override operator fun get(index: UInt): windows.devices.perception.PerceptionVideoProfile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_6508(ptr, index, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionVideoProfile(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6509(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8dcb30e8u, 0x4ec1u, 0x51b7u, 0x999710f325f03d47uL)
    }
}

private fun abiIPerceptionColorFrameSource_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionColorFrameSource_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionColorFrameSource_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionColorFrameSource_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionColorFrameSource_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionColorFrameSource_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPerceptionColorFrameSource_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_PerceptionDepthCorrelatedCameraIntrinsics: CValue<GUID> get() = guidOf(0x702b0f49u, 0xa742u, 0x5c3au, 0xabd677f9999b8a09uL)

private fun abiIPerceptionColorFrameSource_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_PerceptionDepthCorrelatedCoordinateMapper: CValue<GUID> get() = guidOf(0xf04b9d99u, 0xc0d5u, 0x5b48u, 0x9ae59802093cb45euL)

private fun abiIPerceptionColorFrameSource_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_PerceptionFrameSourcePropertyChangeResult: CValue<GUID> get() = guidOf(0x4a7bcb69u, 0x2b09u, 0x55d1u, 0xaf68b5aa5c2c6471uL)

private fun abiIPerceptionColorFrameSource_33(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPerceptionColorFrameSource_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionColorFrameSource2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionColorFrameSourceStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_PerceptionColorFrameSource: CValue<GUID> get() = guidOf(0x33845b5fu, 0xd59eu, 0x5271u, 0xbb68f74e9d6a538duL)

private fun abiIPerceptionColorFrameSourceStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_PerceptionColorFrameSource(ptr: COpaquePointer) : ComVector<windows.devices.perception.PerceptionColorFrameSource?>(ptr) {
    override operator fun get(index: UInt): windows.devices.perception.PerceptionColorFrameSource? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_6508(ptr, index, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionColorFrameSource(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6509(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcbf2f698u, 0x31a0u, 0x53c7u, 0x927b8e1675f743bcuL)
    }
}

val IID_IAsyncOperation_PerceptionColorFrameSource: CValue<GUID> get() = guidOf(0x9647fec8u, 0x2c56u, 0x5348u, 0x86c8a9c3a97fb944uL)

private fun abiIPerceptionColorFrameSourceStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_PerceptionFrameSourceAccessStatus: CValue<GUID> get() = guidOf(0x2c2f22a8u, 0xf383u, 0x5802u, 0xba2c0cbbcd989c9auL)

private fun abiIPerceptionColorFrameSourceStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PerceptionColorFrameSource(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onAvailableChanged(handler: (windows.devices.perception.PerceptionColorFrameSource?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x23444d9u, 0x7b47u, 0x5497u, 0x95694399faf96717uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionColorFrameSource(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onActiveChanged(handler: (windows.devices.perception.PerceptionColorFrameSource?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x23444d9u, 0x7b47u, 0x5497u, 0x95694399faf96717uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionColorFrameSource(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPropertiesChanged(handler: (windows.devices.perception.PerceptionColorFrameSource?, windows.devices.perception.PerceptionFrameSourcePropertiesChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xb2c3a488u, 0x7ed9u, 0x5110u, 0x804a9792ef7f26beuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionColorFrameSource(it) }
            val p1 = lent(a1) { windows.devices.perception.PerceptionFrameSourcePropertiesChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onVideoProfileChanged(handler: (windows.devices.perception.PerceptionColorFrameSource?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x23444d9u, 0x7b47u, 0x5497u, 0x95694399faf96717uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionColorFrameSource(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCameraIntrinsicsChanged(handler: (windows.devices.perception.PerceptionColorFrameSource?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x23444d9u, 0x7b47u, 0x5497u, 0x95694399faf96717uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionColorFrameSource(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionColorFrameSource_16(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionColorFrameSource_17(ptr, out.ptr))
        takeHstring(out.value)
    }
    val deviceKind: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionColorFrameSource_18(ptr, out.ptr))
        takeHstring(out.value)
    }
    val available: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPerceptionColorFrameSource_19(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val active: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPerceptionColorFrameSource_20(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isControlled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPerceptionColorFrameSource_21(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val properties: windows.devices.perception.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionColorFrameSource_22(ptr, out.ptr))
        out.value?.let { windows.devices.perception.IMapView_String_Object(it) }
    }
    val supportedVideoProfiles: windows.devices.perception.IVectorView_PerceptionVideoProfile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionColorFrameSource_23(ptr, out.ptr))
        out.value?.let { windows.devices.perception.IVectorView_PerceptionVideoProfile(it) }
    }
    val availableVideoProfiles: windows.devices.perception.IVectorView_PerceptionVideoProfile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionColorFrameSource_24(ptr, out.ptr))
        out.value?.let { windows.devices.perception.IVectorView_PerceptionVideoProfile(it) }
    }
    val videoProfile: windows.devices.perception.PerceptionVideoProfile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionColorFrameSource_25(ptr, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionVideoProfile(it) }
    }
    val cameraIntrinsics: windows.media.devices.core.CameraIntrinsics? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionColorFrameSource_26(ptr, out.ptr))
        out.value?.let { windows.media.devices.core.CameraIntrinsics(it) }
    }
    fun acquireControlSession(): windows.devices.perception.PerceptionControlSession? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionColorFrameSource_27(ptr, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionControlSession(it) }
    }
    fun canControlIndependentlyFrom(targetId: String): Boolean = memScoped {
        val h0 = hstringOf(targetId)
        val out = alloc<UByteVar>()
        checkHresult(abiIPerceptionColorFrameSource_28(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun isCorrelatedWith(targetId: String): Boolean = memScoped {
        val h0 = hstringOf(targetId)
        val out = alloc<UByteVar>()
        checkHresult(abiIPerceptionColorFrameSource_29(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun tryGetDepthCorrelatedCameraIntrinsicsAsync(correlatedDepthFrameSource: windows.devices.perception.PerceptionDepthFrameSource?): windows.devices.perception.PerceptionDepthCorrelatedCameraIntrinsics? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPerceptionColorFrameSource_31(ptr, correlatedDepthFrameSource?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf396602au, 0x3d8du, 0x5fd5u, 0x99e31d3630be5938uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.perception.PerceptionDepthCorrelatedCameraIntrinsics(it) }
            }
        }
    }
    suspend fun tryGetDepthCorrelatedCoordinateMapperAsync(targetSourceId: String, correlatedDepthFrameSource: windows.devices.perception.PerceptionDepthFrameSource?): windows.devices.perception.PerceptionDepthCorrelatedCoordinateMapper? {
        val operation = memScoped {
            val h0 = hstringOf(targetSourceId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPerceptionColorFrameSource_32(ptr, h0, correlatedDepthFrameSource?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x48deeda0u, 0x684du, 0x51e6u, 0xb07cd234d1006bfcuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.perception.PerceptionDepthCorrelatedCoordinateMapper(it) }
            }
        }
    }
    suspend fun trySetVideoProfileAsync(controlSession: windows.devices.perception.PerceptionControlSession?, profile: windows.devices.perception.PerceptionVideoProfile?): windows.devices.perception.PerceptionFrameSourcePropertyChangeResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPerceptionColorFrameSource_33(ptr, controlSession?.ptr, profile?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3a06099cu, 0xdba6u, 0x58a5u, 0x8464e2326896841auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.perception.PerceptionFrameSourcePropertyChangeResult(it) }
            }
        }
    }
    fun openReader(): windows.devices.perception.PerceptionColorFrameReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionColorFrameSource_34(ptr, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionColorFrameReader(it) }
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionColorFrameSource2_6(query(this@PerceptionColorFrameSource.ptr, guidOf(0xf88008e5u, 0x5631u, 0x45edu, 0xad988c6aa04cfb91uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc6dba7cu, 0xb58u, 0x468du, 0x9ca16db04cc0477cuL)
        fun createWatcher(): windows.devices.perception.PerceptionColorFrameSourceWatcher? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPerceptionColorFrameSourceStatics_6(factory("Windows.Devices.Perception.PerceptionColorFrameSource", guidOf(0x5df3cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de49uL)), out.ptr))
            out.value?.let { windows.devices.perception.PerceptionColorFrameSourceWatcher(it) }
        }
    
        suspend fun findAllAsync(): windows.devices.perception.IVectorView_PerceptionColorFrameSource? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPerceptionColorFrameSourceStatics_7(factory("Windows.Devices.Perception.PerceptionColorFrameSource", guidOf(0x5df3cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de49uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa36a7afu, 0xda9eu, 0x553fu, 0x8dc5e89d705bb40buL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.perception.IVectorView_PerceptionColorFrameSource(it) }
                }
            }
        }
    
        suspend fun fromIdAsync(id: String): windows.devices.perception.PerceptionColorFrameSource? {
            val operation = memScoped {
                val h0 = hstringOf(id)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPerceptionColorFrameSourceStatics_8(factory("Windows.Devices.Perception.PerceptionColorFrameSource", guidOf(0x5df3cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de49uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x3b56acc2u, 0xe275u, 0x54fbu, 0xbe089fdc8f1a1e10uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.perception.PerceptionColorFrameSource(it) }
                }
            }
        }
    
        suspend fun requestAccessAsync(): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPerceptionColorFrameSourceStatics_9(factory("Windows.Devices.Perception.PerceptionColorFrameSource", guidOf(0x5df3cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de49uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x62744ea4u, 0x3447u, 0x5722u, 0xab5e02567b4fceebuL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
    }
}

private fun abiIPerceptionColorFrameSourceAddedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PerceptionColorFrameSourceAddedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val frameSource: windows.devices.perception.PerceptionColorFrameSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionColorFrameSourceAddedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionColorFrameSource(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd16bf4e6u, 0xda24u, 0x442cu, 0xbbd555549b5b94f3uL)
    }
}

private fun abiIPerceptionColorFrameSourceRemovedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PerceptionColorFrameSourceRemovedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val frameSource: windows.devices.perception.PerceptionColorFrameSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionColorFrameSourceRemovedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionColorFrameSource(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd277fa69u, 0xeb4cu, 0x42efu, 0xba4f288f615c93c1uL)
    }
}

private fun abiIPerceptionColorFrameSourceWatcher_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionColorFrameSourceWatcher_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPerceptionColorFrameSourceWatcher_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class PerceptionColorFrameSourceWatcher(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onSourceAdded(handler: (windows.devices.perception.PerceptionColorFrameSourceWatcher?, windows.devices.perception.PerceptionColorFrameSourceAddedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x7202e817u, 0x22b8u, 0x5e7bu, 0x86b5c4a90ccc23aauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionColorFrameSourceWatcher(it) }
            val p1 = lent(a1) { windows.devices.perception.PerceptionColorFrameSourceAddedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSourceRemoved(handler: (windows.devices.perception.PerceptionColorFrameSourceWatcher?, windows.devices.perception.PerceptionColorFrameSourceRemovedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xc7131dddu, 0xff22u, 0x5fb7u, 0xada0961e3b28917buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionColorFrameSourceWatcher(it) }
            val p1 = lent(a1) { windows.devices.perception.PerceptionColorFrameSourceRemovedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStopped(handler: (windows.devices.perception.PerceptionColorFrameSourceWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xb3f5bf64u, 0x7fc0u, 0x5d8cu, 0x978ca38d5b18a51duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionColorFrameSourceWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onEnumerationCompleted(handler: (windows.devices.perception.PerceptionColorFrameSourceWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xb3f5bf64u, 0x7fc0u, 0x5d8cu, 0x978ca38d5b18a51duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionColorFrameSourceWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPerceptionColorFrameSourceWatcher_14(ptr, out.ptr))
        out.value
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIPerceptionColorFrameSourceWatcher_15(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIPerceptionColorFrameSourceWatcher_16(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96bd1392u, 0xe667u, 0x40c4u, 0x89f91462dea6a9ccuL)
    }
}

private fun abiIPerceptionControlSession_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class PerceptionControlSession(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onControlLost(handler: (windows.devices.perception.PerceptionControlSession?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xabc21152u, 0x2495u, 0x5e8cu, 0xaed37dc55309ac08uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionControlSession(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun trySetPropertyAsync(name: String, value0: Inspectable?): windows.devices.perception.PerceptionFrameSourcePropertyChangeResult? {
        val operation = memScoped {
            val h0 = hstringOf(name)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPerceptionControlSession_8(ptr, h0, value0?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3a06099cu, 0xdba6u, 0x58a5u, 0x8464e2326896841auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.perception.PerceptionFrameSourcePropertyChangeResult(it) }
            }
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_6491(query(this@PerceptionControlSession.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x99998653u, 0x5a3du, 0x417fu, 0x9239f1889e548b48uL)
    }
}

private fun abiIPerceptionDepthCorrelatedCameraIntrinsics_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

class PerceptionDepthCorrelatedCameraIntrinsics(ptr: COpaquePointer) : Inspectable(ptr) {
    fun unprojectPixelAtCorrelatedDepth(pixelCoordinate: windows.foundation.Point, depthFrame: windows.devices.perception.PerceptionDepthFrame?): windows.foundation.numerics.Vector3 = memScoped {
        val s0 = allocArray<LongVar>(1)
        pixelCoordinate.write(s0)
        val out = allocArray<LongVar>(2)
        checkHresult(abiIPerceptionDepthCorrelatedCameraIntrinsics_6(ptr, byValue(s0, 8L), depthFrame?.ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6548ca01u, 0x86deu, 0x5be1u, 0x6582807fcf4c95cfuL)
    }
}

private fun abiIPerceptionDepthCorrelatedCoordinateMapper_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

class PerceptionDepthCorrelatedCoordinateMapper(ptr: COpaquePointer) : Inspectable(ptr) {
    fun mapPixelToTarget(sourcePixelCoordinate: windows.foundation.Point, depthFrame: windows.devices.perception.PerceptionDepthFrame?): windows.foundation.Point = memScoped {
        val s0 = allocArray<LongVar>(1)
        sourcePixelCoordinate.write(s0)
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPerceptionDepthCorrelatedCoordinateMapper_6(ptr, byValue(s0, 8L), depthFrame?.ptr, out))
        windows.foundation.Point.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b4d9d1du, 0xb5f6u, 0x469cu, 0xb8c2b97a45e6863buL)
    }
}

private fun abiIPerceptionDepthFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PerceptionDepthFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    val videoFrame: windows.media.VideoFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionDepthFrame_6(ptr, out.ptr))
        out.value?.let { windows.media.VideoFrame(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_6491(query(this@PerceptionDepthFrame.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa37b81fcu, 0x9906u, 0x4ffdu, 0x91610024b360b657uL)
    }
}

private fun abiIPerceptionDepthFrameArrivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionDepthFrameArrivedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PerceptionDepthFrameArrivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val relativeTime: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPerceptionDepthFrameArrivedEventArgs_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    fun tryOpenFrame(): windows.devices.perception.PerceptionDepthFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionDepthFrameArrivedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionDepthFrame(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x443d25b2u, 0xb282u, 0x4637u, 0x9173ac978435c985uL)
    }
}

private fun abiIPerceptionDepthFrameReader_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionDepthFrameReader_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionDepthFrameReader_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPerceptionDepthFrameReader_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PerceptionDepthFrameReader(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onFrameArrived(handler: (windows.devices.perception.PerceptionDepthFrameReader?, windows.devices.perception.PerceptionDepthFrameArrivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x4d529b7eu, 0xeea0u, 0x511bu, 0x828547e8c85d0295uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionDepthFrameReader(it) }
            val p1 = lent(a1) { windows.devices.perception.PerceptionDepthFrameArrivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val source: windows.devices.perception.PerceptionDepthFrameSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionDepthFrameReader_8(ptr, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionDepthFrameSource(it) }
    }
    var isPaused: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPerceptionDepthFrameReader_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPerceptionDepthFrameReader_10(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun tryReadLatestFrame(): windows.devices.perception.PerceptionDepthFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionDepthFrameReader_11(ptr, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionDepthFrame(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_6491(query(this@PerceptionDepthFrameReader.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb1a3c09fu, 0x299bu, 0x4612u, 0xa4f7270f25a096ecuL)
    }
}

private fun abiIPerceptionDepthFrameSource_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionDepthFrameSource_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionDepthFrameSource_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionDepthFrameSource_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionDepthFrameSource_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionDepthFrameSource_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionDepthFrameSource_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionDepthFrameSource_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionDepthFrameSource_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionDepthFrameSource_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionDepthFrameSource_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionDepthFrameSource_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionDepthFrameSource_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPerceptionDepthFrameSource_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPerceptionDepthFrameSource_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPerceptionDepthFrameSource_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPerceptionDepthFrameSource_33(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPerceptionDepthFrameSource_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionDepthFrameSource2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionDepthFrameSourceStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_PerceptionDepthFrameSource: CValue<GUID> get() = guidOf(0xe20a534du, 0xd406u, 0x5964u, 0x8465e6dc75c5821duL)

private fun abiIPerceptionDepthFrameSourceStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_PerceptionDepthFrameSource(ptr: COpaquePointer) : ComVector<windows.devices.perception.PerceptionDepthFrameSource?>(ptr) {
    override operator fun get(index: UInt): windows.devices.perception.PerceptionDepthFrameSource? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_6508(ptr, index, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionDepthFrameSource(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6509(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x574d3642u, 0x9f78u, 0x5125u, 0x851f8b67e0313e2fuL)
    }
}

val IID_IAsyncOperation_PerceptionDepthFrameSource: CValue<GUID> get() = guidOf(0x4382b038u, 0xd4b1u, 0x540bu, 0x859a7016626bb99duL)

private fun abiIPerceptionDepthFrameSourceStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPerceptionDepthFrameSourceStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PerceptionDepthFrameSource(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onAvailableChanged(handler: (windows.devices.perception.PerceptionDepthFrameSource?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x135ba76au, 0xab44u, 0x5f69u, 0xb208e732cce9403buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionDepthFrameSource(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onActiveChanged(handler: (windows.devices.perception.PerceptionDepthFrameSource?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x135ba76au, 0xab44u, 0x5f69u, 0xb208e732cce9403buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionDepthFrameSource(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPropertiesChanged(handler: (windows.devices.perception.PerceptionDepthFrameSource?, windows.devices.perception.PerceptionFrameSourcePropertiesChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x188fdef2u, 0xd829u, 0x548bu, 0xa89d38a34c5cb641uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionDepthFrameSource(it) }
            val p1 = lent(a1) { windows.devices.perception.PerceptionFrameSourcePropertiesChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onVideoProfileChanged(handler: (windows.devices.perception.PerceptionDepthFrameSource?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x135ba76au, 0xab44u, 0x5f69u, 0xb208e732cce9403buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionDepthFrameSource(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCameraIntrinsicsChanged(handler: (windows.devices.perception.PerceptionDepthFrameSource?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x135ba76au, 0xab44u, 0x5f69u, 0xb208e732cce9403buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionDepthFrameSource(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionDepthFrameSource_16(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionDepthFrameSource_17(ptr, out.ptr))
        takeHstring(out.value)
    }
    val deviceKind: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionDepthFrameSource_18(ptr, out.ptr))
        takeHstring(out.value)
    }
    val available: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPerceptionDepthFrameSource_19(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val active: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPerceptionDepthFrameSource_20(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isControlled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPerceptionDepthFrameSource_21(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val properties: windows.devices.perception.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionDepthFrameSource_22(ptr, out.ptr))
        out.value?.let { windows.devices.perception.IMapView_String_Object(it) }
    }
    val supportedVideoProfiles: windows.devices.perception.IVectorView_PerceptionVideoProfile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionDepthFrameSource_23(ptr, out.ptr))
        out.value?.let { windows.devices.perception.IVectorView_PerceptionVideoProfile(it) }
    }
    val availableVideoProfiles: windows.devices.perception.IVectorView_PerceptionVideoProfile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionDepthFrameSource_24(ptr, out.ptr))
        out.value?.let { windows.devices.perception.IVectorView_PerceptionVideoProfile(it) }
    }
    val videoProfile: windows.devices.perception.PerceptionVideoProfile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionDepthFrameSource_25(ptr, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionVideoProfile(it) }
    }
    val cameraIntrinsics: windows.media.devices.core.CameraIntrinsics? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionDepthFrameSource_26(ptr, out.ptr))
        out.value?.let { windows.media.devices.core.CameraIntrinsics(it) }
    }
    fun acquireControlSession(): windows.devices.perception.PerceptionControlSession? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionDepthFrameSource_27(ptr, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionControlSession(it) }
    }
    fun canControlIndependentlyFrom(targetId: String): Boolean = memScoped {
        val h0 = hstringOf(targetId)
        val out = alloc<UByteVar>()
        checkHresult(abiIPerceptionDepthFrameSource_28(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun isCorrelatedWith(targetId: String): Boolean = memScoped {
        val h0 = hstringOf(targetId)
        val out = alloc<UByteVar>()
        checkHresult(abiIPerceptionDepthFrameSource_29(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun tryGetDepthCorrelatedCameraIntrinsicsAsync(target: windows.devices.perception.PerceptionDepthFrameSource?): windows.devices.perception.PerceptionDepthCorrelatedCameraIntrinsics? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPerceptionDepthFrameSource_31(ptr, target?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf396602au, 0x3d8du, 0x5fd5u, 0x99e31d3630be5938uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.perception.PerceptionDepthCorrelatedCameraIntrinsics(it) }
            }
        }
    }
    suspend fun tryGetDepthCorrelatedCoordinateMapperAsync(targetId: String, depthFrameSourceToMapWith: windows.devices.perception.PerceptionDepthFrameSource?): windows.devices.perception.PerceptionDepthCorrelatedCoordinateMapper? {
        val operation = memScoped {
            val h0 = hstringOf(targetId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPerceptionDepthFrameSource_32(ptr, h0, depthFrameSourceToMapWith?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x48deeda0u, 0x684du, 0x51e6u, 0xb07cd234d1006bfcuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.perception.PerceptionDepthCorrelatedCoordinateMapper(it) }
            }
        }
    }
    suspend fun trySetVideoProfileAsync(controlSession: windows.devices.perception.PerceptionControlSession?, profile: windows.devices.perception.PerceptionVideoProfile?): windows.devices.perception.PerceptionFrameSourcePropertyChangeResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPerceptionDepthFrameSource_33(ptr, controlSession?.ptr, profile?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3a06099cu, 0xdba6u, 0x58a5u, 0x8464e2326896841auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.perception.PerceptionFrameSourcePropertyChangeResult(it) }
            }
        }
    }
    fun openReader(): windows.devices.perception.PerceptionDepthFrameReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionDepthFrameSource_34(ptr, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionDepthFrameReader(it) }
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionDepthFrameSource2_6(query(this@PerceptionDepthFrameSource.ptr, guidOf(0xe3d23d2eu, 0x6e2cu, 0x4e6du, 0x91d9704cd8dff79duL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79d433d6u, 0x47fbu, 0x4df1u, 0xbfc9f01d40bd9942uL)
        fun createWatcher(): windows.devices.perception.PerceptionDepthFrameSourceWatcher? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPerceptionDepthFrameSourceStatics_6(factory("Windows.Devices.Perception.PerceptionDepthFrameSource", guidOf(0x5df3cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de48uL)), out.ptr))
            out.value?.let { windows.devices.perception.PerceptionDepthFrameSourceWatcher(it) }
        }
    
        suspend fun findAllAsync(): windows.devices.perception.IVectorView_PerceptionDepthFrameSource? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPerceptionDepthFrameSourceStatics_7(factory("Windows.Devices.Perception.PerceptionDepthFrameSource", guidOf(0x5df3cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de48uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xc06e62a4u, 0x965bu, 0x5a29u, 0x97328ac8669b585euL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.perception.IVectorView_PerceptionDepthFrameSource(it) }
                }
            }
        }
    
        suspend fun fromIdAsync(id: String): windows.devices.perception.PerceptionDepthFrameSource? {
            val operation = memScoped {
                val h0 = hstringOf(id)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPerceptionDepthFrameSourceStatics_8(factory("Windows.Devices.Perception.PerceptionDepthFrameSource", guidOf(0x5df3cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de48uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb48cb886u, 0x3476u, 0x58d9u, 0xb76dfda6b3e81f54uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.perception.PerceptionDepthFrameSource(it) }
                }
            }
        }
    
        suspend fun requestAccessAsync(): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPerceptionDepthFrameSourceStatics_9(factory("Windows.Devices.Perception.PerceptionDepthFrameSource", guidOf(0x5df3cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de48uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x62744ea4u, 0x3447u, 0x5722u, 0xab5e02567b4fceebuL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
    }
}

private fun abiIPerceptionDepthFrameSourceAddedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PerceptionDepthFrameSourceAddedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val frameSource: windows.devices.perception.PerceptionDepthFrameSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionDepthFrameSourceAddedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionDepthFrameSource(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x93a48168u, 0x8bf8u, 0x45d2u, 0xa2f84ac0931cc7a6uL)
    }
}

private fun abiIPerceptionDepthFrameSourceRemovedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PerceptionDepthFrameSourceRemovedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val frameSource: windows.devices.perception.PerceptionDepthFrameSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionDepthFrameSourceRemovedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionDepthFrameSource(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0c0cc4du, 0xe96cu, 0x4d81u, 0x86dd38b95e49c6dfuL)
    }
}

private fun abiIPerceptionDepthFrameSourceWatcher_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionDepthFrameSourceWatcher_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPerceptionDepthFrameSourceWatcher_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class PerceptionDepthFrameSourceWatcher(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onSourceAdded(handler: (windows.devices.perception.PerceptionDepthFrameSourceWatcher?, windows.devices.perception.PerceptionDepthFrameSourceAddedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xa3c1e25fu, 0x3574u, 0x5a27u, 0xa79116e1bcc424f4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionDepthFrameSourceWatcher(it) }
            val p1 = lent(a1) { windows.devices.perception.PerceptionDepthFrameSourceAddedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSourceRemoved(handler: (windows.devices.perception.PerceptionDepthFrameSourceWatcher?, windows.devices.perception.PerceptionDepthFrameSourceRemovedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x5cf5faf7u, 0x785u, 0x5589u, 0xa621089d900412c8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionDepthFrameSourceWatcher(it) }
            val p1 = lent(a1) { windows.devices.perception.PerceptionDepthFrameSourceRemovedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStopped(handler: (windows.devices.perception.PerceptionDepthFrameSourceWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xc5efa976u, 0xd948u, 0x50c7u, 0x8555664190f9a968uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionDepthFrameSourceWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onEnumerationCompleted(handler: (windows.devices.perception.PerceptionDepthFrameSourceWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xc5efa976u, 0xd948u, 0x50c7u, 0x8555664190f9a968uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionDepthFrameSourceWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPerceptionDepthFrameSourceWatcher_14(ptr, out.ptr))
        out.value
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIPerceptionDepthFrameSourceWatcher_15(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIPerceptionDepthFrameSourceWatcher_16(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x780e96d1u, 0x8d02u, 0x4d2bu, 0xada45ba624a0eb10uL)
    }
}

object PerceptionFrameSourceAccessStatus {
    const val Unspecified: Int = 0
    const val Allowed: Int = 1
    const val DeniedByUser: Int = 2
    const val DeniedBySystem: Int = 3
}

private fun abiIPerceptionFrameSourcePropertiesChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionFrameSourcePropertiesChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PerceptionFrameSourcePropertiesChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val collectionChange: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPerceptionFrameSourcePropertiesChangedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionFrameSourcePropertiesChangedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c68e068u, 0xbcf1u, 0x4eccu, 0xb8917625d1244b6buL)
    }
}

private fun abiIPerceptionFrameSourcePropertyChangeResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionFrameSourcePropertyChangeResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PerceptionFrameSourcePropertyChangeResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPerceptionFrameSourcePropertyChangeResult_6(ptr, out.ptr))
        out.value
    }
    val newValue: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionFrameSourcePropertyChangeResult_7(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e33390au, 0x3c90u, 0x4d22u, 0xb898f42bba6418ffuL)
    }
}

object PerceptionFrameSourcePropertyChangeStatus {
    const val Unknown: Int = 0
    const val Accepted: Int = 1
    const val LostControl: Int = 2
    const val PropertyNotSupported: Int = 3
    const val PropertyReadOnly: Int = 4
    const val ValueOutOfRange: Int = 5
}

private fun abiIPerceptionInfraredFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PerceptionInfraredFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    val videoFrame: windows.media.VideoFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionInfraredFrame_6(ptr, out.ptr))
        out.value?.let { windows.media.VideoFrame(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_6491(query(this@PerceptionInfraredFrame.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0886276u, 0x849eu, 0x4c7au, 0x8ae6b56064532153uL)
    }
}

private fun abiIPerceptionInfraredFrameArrivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionInfraredFrameArrivedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PerceptionInfraredFrameArrivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val relativeTime: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPerceptionInfraredFrameArrivedEventArgs_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    fun tryOpenFrame(): windows.devices.perception.PerceptionInfraredFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionInfraredFrameArrivedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionInfraredFrame(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f77fac7u, 0xb4bdu, 0x4857u, 0x9d50be8ef075daefuL)
    }
}

private fun abiIPerceptionInfraredFrameReader_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionInfraredFrameReader_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionInfraredFrameReader_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPerceptionInfraredFrameReader_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PerceptionInfraredFrameReader(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onFrameArrived(handler: (windows.devices.perception.PerceptionInfraredFrameReader?, windows.devices.perception.PerceptionInfraredFrameArrivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x687fef67u, 0x8871u, 0x56feu, 0x8e7e1d2929cc6f42uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionInfraredFrameReader(it) }
            val p1 = lent(a1) { windows.devices.perception.PerceptionInfraredFrameArrivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val source: windows.devices.perception.PerceptionInfraredFrameSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionInfraredFrameReader_8(ptr, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionInfraredFrameSource(it) }
    }
    var isPaused: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPerceptionInfraredFrameReader_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPerceptionInfraredFrameReader_10(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun tryReadLatestFrame(): windows.devices.perception.PerceptionInfraredFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionInfraredFrameReader_11(ptr, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionInfraredFrame(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_6491(query(this@PerceptionInfraredFrameReader.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7960ce18u, 0xd39bu, 0x4fc8u, 0xa04a929734c6756cuL)
    }
}

private fun abiIPerceptionInfraredFrameSource_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionInfraredFrameSource_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionInfraredFrameSource_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionInfraredFrameSource_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionInfraredFrameSource_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionInfraredFrameSource_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionInfraredFrameSource_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionInfraredFrameSource_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionInfraredFrameSource_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionInfraredFrameSource_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionInfraredFrameSource_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionInfraredFrameSource_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionInfraredFrameSource_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPerceptionInfraredFrameSource_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPerceptionInfraredFrameSource_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPerceptionInfraredFrameSource_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPerceptionInfraredFrameSource_33(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPerceptionInfraredFrameSource_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionInfraredFrameSource2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionInfraredFrameSourceStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_PerceptionInfraredFrameSource: CValue<GUID> get() = guidOf(0xb11eecaau, 0x6f8cu, 0x5040u, 0x8d46c3204c562582uL)

private fun abiIPerceptionInfraredFrameSourceStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_PerceptionInfraredFrameSource(ptr: COpaquePointer) : ComVector<windows.devices.perception.PerceptionInfraredFrameSource?>(ptr) {
    override operator fun get(index: UInt): windows.devices.perception.PerceptionInfraredFrameSource? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_6508(ptr, index, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionInfraredFrameSource(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6509(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf272ae7au, 0xc5c4u, 0x5712u, 0x855201deb8b70e07uL)
    }
}

val IID_IAsyncOperation_PerceptionInfraredFrameSource: CValue<GUID> get() = guidOf(0x55122e42u, 0xcc65u, 0x5ccdu, 0x8f6c84ced09db24euL)

private fun abiIPerceptionInfraredFrameSourceStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPerceptionInfraredFrameSourceStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PerceptionInfraredFrameSource(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onAvailableChanged(handler: (windows.devices.perception.PerceptionInfraredFrameSource?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x31edabbdu, 0xd123u, 0x5e88u, 0x89d8c80ee8f0f2cauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionInfraredFrameSource(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onActiveChanged(handler: (windows.devices.perception.PerceptionInfraredFrameSource?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x31edabbdu, 0xd123u, 0x5e88u, 0x89d8c80ee8f0f2cauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionInfraredFrameSource(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPropertiesChanged(handler: (windows.devices.perception.PerceptionInfraredFrameSource?, windows.devices.perception.PerceptionFrameSourcePropertiesChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xb6c1b828u, 0xa157u, 0x54edu, 0x9c186919b9f91be9uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionInfraredFrameSource(it) }
            val p1 = lent(a1) { windows.devices.perception.PerceptionFrameSourcePropertiesChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onVideoProfileChanged(handler: (windows.devices.perception.PerceptionInfraredFrameSource?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x31edabbdu, 0xd123u, 0x5e88u, 0x89d8c80ee8f0f2cauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionInfraredFrameSource(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCameraIntrinsicsChanged(handler: (windows.devices.perception.PerceptionInfraredFrameSource?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x31edabbdu, 0xd123u, 0x5e88u, 0x89d8c80ee8f0f2cauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionInfraredFrameSource(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionInfraredFrameSource_16(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionInfraredFrameSource_17(ptr, out.ptr))
        takeHstring(out.value)
    }
    val deviceKind: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionInfraredFrameSource_18(ptr, out.ptr))
        takeHstring(out.value)
    }
    val available: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPerceptionInfraredFrameSource_19(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val active: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPerceptionInfraredFrameSource_20(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isControlled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPerceptionInfraredFrameSource_21(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val properties: windows.devices.perception.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionInfraredFrameSource_22(ptr, out.ptr))
        out.value?.let { windows.devices.perception.IMapView_String_Object(it) }
    }
    val supportedVideoProfiles: windows.devices.perception.IVectorView_PerceptionVideoProfile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionInfraredFrameSource_23(ptr, out.ptr))
        out.value?.let { windows.devices.perception.IVectorView_PerceptionVideoProfile(it) }
    }
    val availableVideoProfiles: windows.devices.perception.IVectorView_PerceptionVideoProfile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionInfraredFrameSource_24(ptr, out.ptr))
        out.value?.let { windows.devices.perception.IVectorView_PerceptionVideoProfile(it) }
    }
    val videoProfile: windows.devices.perception.PerceptionVideoProfile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionInfraredFrameSource_25(ptr, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionVideoProfile(it) }
    }
    val cameraIntrinsics: windows.media.devices.core.CameraIntrinsics? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionInfraredFrameSource_26(ptr, out.ptr))
        out.value?.let { windows.media.devices.core.CameraIntrinsics(it) }
    }
    fun acquireControlSession(): windows.devices.perception.PerceptionControlSession? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionInfraredFrameSource_27(ptr, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionControlSession(it) }
    }
    fun canControlIndependentlyFrom(targetId: String): Boolean = memScoped {
        val h0 = hstringOf(targetId)
        val out = alloc<UByteVar>()
        checkHresult(abiIPerceptionInfraredFrameSource_28(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun isCorrelatedWith(targetId: String): Boolean = memScoped {
        val h0 = hstringOf(targetId)
        val out = alloc<UByteVar>()
        checkHresult(abiIPerceptionInfraredFrameSource_29(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun tryGetDepthCorrelatedCameraIntrinsicsAsync(target: windows.devices.perception.PerceptionDepthFrameSource?): windows.devices.perception.PerceptionDepthCorrelatedCameraIntrinsics? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPerceptionInfraredFrameSource_31(ptr, target?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf396602au, 0x3d8du, 0x5fd5u, 0x99e31d3630be5938uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.perception.PerceptionDepthCorrelatedCameraIntrinsics(it) }
            }
        }
    }
    suspend fun tryGetDepthCorrelatedCoordinateMapperAsync(targetId: String, depthFrameSourceToMapWith: windows.devices.perception.PerceptionDepthFrameSource?): windows.devices.perception.PerceptionDepthCorrelatedCoordinateMapper? {
        val operation = memScoped {
            val h0 = hstringOf(targetId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPerceptionInfraredFrameSource_32(ptr, h0, depthFrameSourceToMapWith?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x48deeda0u, 0x684du, 0x51e6u, 0xb07cd234d1006bfcuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.perception.PerceptionDepthCorrelatedCoordinateMapper(it) }
            }
        }
    }
    suspend fun trySetVideoProfileAsync(controlSession: windows.devices.perception.PerceptionControlSession?, profile: windows.devices.perception.PerceptionVideoProfile?): windows.devices.perception.PerceptionFrameSourcePropertyChangeResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPerceptionInfraredFrameSource_33(ptr, controlSession?.ptr, profile?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3a06099cu, 0xdba6u, 0x58a5u, 0x8464e2326896841auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.perception.PerceptionFrameSourcePropertyChangeResult(it) }
            }
        }
    }
    fun openReader(): windows.devices.perception.PerceptionInfraredFrameReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionInfraredFrameSource_34(ptr, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionInfraredFrameReader(it) }
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionInfraredFrameSource2_6(query(this@PerceptionInfraredFrameSource.ptr, guidOf(0xdcd4d798u, 0x4b0bu, 0x4300u, 0x8d85410817faa032uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55b08742u, 0x1808u, 0x494eu, 0x9e309d2a7be8f700uL)
        fun createWatcher(): windows.devices.perception.PerceptionInfraredFrameSourceWatcher? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPerceptionInfraredFrameSourceStatics_6(factory("Windows.Devices.Perception.PerceptionInfraredFrameSource", guidOf(0x5df3cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de47uL)), out.ptr))
            out.value?.let { windows.devices.perception.PerceptionInfraredFrameSourceWatcher(it) }
        }
    
        suspend fun findAllAsync(): windows.devices.perception.IVectorView_PerceptionInfraredFrameSource? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPerceptionInfraredFrameSourceStatics_7(factory("Windows.Devices.Perception.PerceptionInfraredFrameSource", guidOf(0x5df3cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de47uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x3aac58a8u, 0x4454u, 0x57e5u, 0xa90b2449c5b7dfe8uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.perception.IVectorView_PerceptionInfraredFrameSource(it) }
                }
            }
        }
    
        suspend fun fromIdAsync(id: String): windows.devices.perception.PerceptionInfraredFrameSource? {
            val operation = memScoped {
                val h0 = hstringOf(id)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPerceptionInfraredFrameSourceStatics_8(factory("Windows.Devices.Perception.PerceptionInfraredFrameSource", guidOf(0x5df3cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de47uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa8d4cd8eu, 0xb210u, 0x54f7u, 0xae2b7770e19b3e36uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.perception.PerceptionInfraredFrameSource(it) }
                }
            }
        }
    
        suspend fun requestAccessAsync(): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPerceptionInfraredFrameSourceStatics_9(factory("Windows.Devices.Perception.PerceptionInfraredFrameSource", guidOf(0x5df3cca2u, 0x1f8u, 0x4a87u, 0xb859d5e5b7e1de47uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x62744ea4u, 0x3447u, 0x5722u, 0xab5e02567b4fceebuL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
    }
}

private fun abiIPerceptionInfraredFrameSourceAddedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PerceptionInfraredFrameSourceAddedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val frameSource: windows.devices.perception.PerceptionInfraredFrameSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionInfraredFrameSourceAddedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionInfraredFrameSource(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d334120u, 0x95ceu, 0x4660u, 0x907ad98035aa2b7cuL)
    }
}

private fun abiIPerceptionInfraredFrameSourceRemovedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PerceptionInfraredFrameSourceRemovedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val frameSource: windows.devices.perception.PerceptionInfraredFrameSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionInfraredFrameSourceRemovedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.perception.PerceptionInfraredFrameSource(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea1a8071u, 0x7a70u, 0x4a61u, 0xaf9407303853f695uL)
    }
}

private fun abiIPerceptionInfraredFrameSourceWatcher_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionInfraredFrameSourceWatcher_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPerceptionInfraredFrameSourceWatcher_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class PerceptionInfraredFrameSourceWatcher(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onSourceAdded(handler: (windows.devices.perception.PerceptionInfraredFrameSourceWatcher?, windows.devices.perception.PerceptionInfraredFrameSourceAddedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xa8180cd1u, 0xc25bu, 0x5c7fu, 0x94dd198423bb56d5uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionInfraredFrameSourceWatcher(it) }
            val p1 = lent(a1) { windows.devices.perception.PerceptionInfraredFrameSourceAddedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSourceRemoved(handler: (windows.devices.perception.PerceptionInfraredFrameSourceWatcher?, windows.devices.perception.PerceptionInfraredFrameSourceRemovedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x2ca3a9b7u, 0x3348u, 0x5953u, 0x8d0def8d78640b23uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionInfraredFrameSourceWatcher(it) }
            val p1 = lent(a1) { windows.devices.perception.PerceptionInfraredFrameSourceRemovedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStopped(handler: (windows.devices.perception.PerceptionInfraredFrameSourceWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x1555a628u, 0x3dffu, 0x5fd0u, 0xb10aca6adb2440c6uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionInfraredFrameSourceWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onEnumerationCompleted(handler: (windows.devices.perception.PerceptionInfraredFrameSourceWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x1555a628u, 0x3dffu, 0x5fd0u, 0xb10aca6adb2440c6uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.perception.PerceptionInfraredFrameSourceWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPerceptionInfraredFrameSourceWatcher_14(ptr, out.ptr))
        out.value
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIPerceptionInfraredFrameSourceWatcher_15(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIPerceptionInfraredFrameSourceWatcher_16(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x383cff99u, 0xd70cu, 0x444du, 0xa8b0720c2e66fe3buL)
    }
}

private fun abiIPerceptionVideoProfile_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionVideoProfile_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionVideoProfile_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionVideoProfile_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionVideoProfile_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionVideoProfile_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PerceptionVideoProfile(ptr: COpaquePointer) : Inspectable(ptr) {
    val bitmapPixelFormat: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPerceptionVideoProfile_6(ptr, out.ptr))
        out.value
    }
    val bitmapAlphaMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPerceptionVideoProfile_7(ptr, out.ptr))
        out.value
    }
    val width: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPerceptionVideoProfile_8(ptr, out.ptr))
        out.value
    }
    val height: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPerceptionVideoProfile_9(ptr, out.ptr))
        out.value
    }
    val frameDuration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPerceptionVideoProfile_10(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    fun isEqual(other: windows.devices.perception.PerceptionVideoProfile?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPerceptionVideoProfile_11(ptr, other?.ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75763ea3u, 0x11au, 0x470eu, 0x82256f05ade25648uL)
    }
}

