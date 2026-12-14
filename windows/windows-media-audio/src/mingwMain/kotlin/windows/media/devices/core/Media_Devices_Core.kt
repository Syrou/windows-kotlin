@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.devices.core

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiICameraIntrinsics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICameraIntrinsics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICameraIntrinsics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICameraIntrinsics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICameraIntrinsics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICameraIntrinsics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICameraIntrinsics_12(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICameraIntrinsics_13(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICameraIntrinsics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICameraIntrinsics2_7(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICameraIntrinsics2_9(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICameraIntrinsicsFactory_6(self: COpaquePointer?, a0: Long, a1: Long, a2: Long, a3: Long, a4: UInt, a5: UInt, a6: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, a4.toInt(), a5.toInt(), address(a6))

class CameraIntrinsics(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(focalLength: windows.foundation.numerics.Vector2, principalPoint: windows.foundation.numerics.Vector2, radialDistortion: windows.foundation.numerics.Vector3, tangentialDistortion: windows.foundation.numerics.Vector2, imageWidth: UInt, imageHeight: UInt) : this(newCameraIntrinsics0(focalLength, principalPoint, radialDistortion, tangentialDistortion, imageWidth, imageHeight))
    val focalLength: windows.foundation.numerics.Vector2 get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICameraIntrinsics_6(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
    val principalPoint: windows.foundation.numerics.Vector2 get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICameraIntrinsics_7(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
    val radialDistortion: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiICameraIntrinsics_8(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
    val tangentialDistortion: windows.foundation.numerics.Vector2 get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICameraIntrinsics_9(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
    val imageWidth: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICameraIntrinsics_10(ptr, out.ptr))
        out.value
    }
    val imageHeight: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICameraIntrinsics_11(ptr, out.ptr))
        out.value
    }
    fun projectOntoFrame(coordinate: windows.foundation.numerics.Vector3): windows.foundation.Point = memScoped {
        val s0 = allocArray<LongVar>(2)
        coordinate.write(s0)
        val out = allocArray<LongVar>(1)
        checkHresult(abiICameraIntrinsics_12(ptr, byValue(s0, 12L), out))
        windows.foundation.Point.read(out)
    }
    fun unprojectAtUnitDepth(pixelCoordinate: windows.foundation.Point): windows.foundation.numerics.Vector2 = memScoped {
        val s0 = allocArray<LongVar>(1)
        pixelCoordinate.write(s0)
        val out = allocArray<LongVar>(1)
        checkHresult(abiICameraIntrinsics_13(ptr, byValue(s0, 8L), out))
        windows.foundation.numerics.Vector2.read(out)
    }
    val undistortedProjectionTransform: windows.foundation.numerics.Matrix4x4 get() = memScoped {
        val out = allocArray<LongVar>(8)
        checkHresult(abiICameraIntrinsics2_6(query(this@CameraIntrinsics.ptr, guidOf(0xcdaa447u, 0x798u, 0x4b4du, 0x839fc5ec414db27auL)), out))
        windows.foundation.numerics.Matrix4x4.read(out)
    }
    fun distortPoint(input: windows.foundation.Point): windows.foundation.Point = memScoped {
        val s0 = allocArray<LongVar>(1)
        input.write(s0)
        val out = allocArray<LongVar>(1)
        checkHresult(abiICameraIntrinsics2_7(query(this@CameraIntrinsics.ptr, guidOf(0xcdaa447u, 0x798u, 0x4b4du, 0x839fc5ec414db27auL)), byValue(s0, 8L), out))
        windows.foundation.Point.read(out)
    }
    fun undistortPoint(input: windows.foundation.Point): windows.foundation.Point = memScoped {
        val s0 = allocArray<LongVar>(1)
        input.write(s0)
        val out = allocArray<LongVar>(1)
        checkHresult(abiICameraIntrinsics2_9(query(this@CameraIntrinsics.ptr, guidOf(0xcdaa447u, 0x798u, 0x4b4du, 0x839fc5ec414db27auL)), byValue(s0, 8L), out))
        windows.foundation.Point.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa6ed32u, 0x6589u, 0x49dau, 0xafde594270ca0aacuL)
    }
}

private fun newCameraIntrinsics0(focalLength: windows.foundation.numerics.Vector2, principalPoint: windows.foundation.numerics.Vector2, radialDistortion: windows.foundation.numerics.Vector3, tangentialDistortion: windows.foundation.numerics.Vector2, imageWidth: UInt, imageHeight: UInt): COpaquePointer = memScoped {
    val s0 = allocArray<LongVar>(1)
    focalLength.write(s0)
    val s1 = allocArray<LongVar>(1)
    principalPoint.write(s1)
    val s2 = allocArray<LongVar>(2)
    radialDistortion.write(s2)
    val s3 = allocArray<LongVar>(1)
    tangentialDistortion.write(s3)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiICameraIntrinsicsFactory_6(factory("Windows.Media.Devices.Core.CameraIntrinsics", guidOf(0xc0ddc486u, 0x2132u, 0x4a34u, 0xa6599bfe2a055712uL)), byValue(s0, 8L), byValue(s1, 8L), byValue(s2, 12L), byValue(s3, 8L), imageWidth, imageHeight, out.ptr))
    out.value!!
}

private fun abiIDepthCorrelatedCoordinateMapper_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIDepthCorrelatedCoordinateMapper_8(self: COpaquePointer?, a0: Long, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIClosable_6_13886(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class DepthCorrelatedCoordinateMapper(ptr: COpaquePointer) : Inspectable(ptr) {
    fun unprojectPoint(sourcePoint: windows.foundation.Point, targetCoordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?): windows.foundation.numerics.Vector3 = memScoped {
        val s0 = allocArray<LongVar>(1)
        sourcePoint.write(s0)
        val out = allocArray<LongVar>(2)
        checkHresult(abiIDepthCorrelatedCoordinateMapper_6(ptr, byValue(s0, 8L), targetCoordinateSystem?.ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
    fun mapPoint(sourcePoint: windows.foundation.Point, targetCoordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?, targetCameraIntrinsics: windows.media.devices.core.CameraIntrinsics?): windows.foundation.Point = memScoped {
        val s0 = allocArray<LongVar>(1)
        sourcePoint.write(s0)
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDepthCorrelatedCoordinateMapper_8(ptr, byValue(s0, 8L), targetCoordinateSystem?.ptr, targetCameraIntrinsics?.ptr, out))
        windows.foundation.Point.read(out)
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_13886(query(this@DepthCorrelatedCoordinateMapper.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf95d89fbu, 0x8af0u, 0x4cb0u, 0x926d696866e5046auL)
    }
}

private fun abiIFrameControlCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameControlCapabilities_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameControlCapabilities_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameControlCapabilities_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameControlCapabilities_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameControlCapabilities2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FrameControlCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    val exposure: windows.media.devices.core.FrameExposureCapabilities? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameControlCapabilities_6(ptr, out.ptr))
        out.value?.let { windows.media.devices.core.FrameExposureCapabilities(it) }
    }
    val exposureCompensation: windows.media.devices.core.FrameExposureCompensationCapabilities? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameControlCapabilities_7(ptr, out.ptr))
        out.value?.let { windows.media.devices.core.FrameExposureCompensationCapabilities(it) }
    }
    val isoSpeed: windows.media.devices.core.FrameIsoSpeedCapabilities? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameControlCapabilities_8(ptr, out.ptr))
        out.value?.let { windows.media.devices.core.FrameIsoSpeedCapabilities(it) }
    }
    val focus: windows.media.devices.core.FrameFocusCapabilities? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameControlCapabilities_9(ptr, out.ptr))
        out.value?.let { windows.media.devices.core.FrameFocusCapabilities(it) }
    }
    val photoConfirmationSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFrameControlCapabilities_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val flash: windows.media.devices.core.FrameFlashCapabilities? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameControlCapabilities2_6(query(this@FrameControlCapabilities.ptr, guidOf(0xce9b0464u, 0x4730u, 0x440fu, 0xbd3eefe8a8f230a8uL)), out.ptr))
        out.value?.let { windows.media.devices.core.FrameFlashCapabilities(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8ffae60u, 0x4e9eu, 0x4377u, 0xa789e24c4ae7e544uL)
    }
}

private fun abiIFrameController_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameController_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameController_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameController_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Boolean: CValue<GUID> get() = guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)

private fun abiIReference_1_6_13897(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Boolean(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReference_1_6_13897(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)
    }
}

private fun abiIFrameController_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameController_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameController2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FrameController(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Devices.Core.FrameController"))
    val exposureControl: windows.media.devices.core.FrameExposureControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameController_6(ptr, out.ptr))
        out.value?.let { windows.media.devices.core.FrameExposureControl(it) }
    }
    val exposureCompensationControl: windows.media.devices.core.FrameExposureCompensationControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameController_7(ptr, out.ptr))
        out.value?.let { windows.media.devices.core.FrameExposureCompensationControl(it) }
    }
    val isoSpeedControl: windows.media.devices.core.FrameIsoSpeedControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameController_8(ptr, out.ptr))
        out.value?.let { windows.media.devices.core.FrameIsoSpeedControl(it) }
    }
    val focusControl: windows.media.devices.core.FrameFocusControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameController_9(ptr, out.ptr))
        out.value?.let { windows.media.devices.core.FrameFocusControl(it) }
    }
    var photoConfirmationEnabled: windows.media.devices.core.IReference_Boolean?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameController_10(ptr, out.ptr))
        out.value?.let { windows.media.devices.core.IReference_Boolean(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)) }
            checkHresult(abiIFrameController_11(ptr, q0))
        }
    val flashControl: windows.media.devices.core.FrameFlashControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameController2_6(query(this@FrameController.ptr, guidOf(0xd3bc75u, 0xd87cu, 0x485bu, 0x8a095c358568b427uL)), out.ptr))
        out.value?.let { windows.media.devices.core.FrameFlashControl(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc16459d9u, 0xbaefu, 0x4052u, 0x917748aff2af7522uL)
    }
}

private fun abiIFrameExposureCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameExposureCapabilities_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameExposureCapabilities_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameExposureCapabilities_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FrameExposureCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    val supported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFrameExposureCapabilities_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val min: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIFrameExposureCapabilities_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val max: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIFrameExposureCapabilities_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val step: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIFrameExposureCapabilities_9(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbdbe9ce3u, 0x3985u, 0x4e72u, 0x97c20590d61307a1uL)
    }
}

private fun abiIFrameExposureCompensationCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameExposureCompensationCapabilities_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameExposureCompensationCapabilities_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameExposureCompensationCapabilities_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FrameExposureCompensationCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    val supported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFrameExposureCompensationCapabilities_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val min: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIFrameExposureCompensationCapabilities_7(ptr, out.ptr))
        out.value
    }
    val max: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIFrameExposureCompensationCapabilities_8(ptr, out.ptr))
        out.value
    }
    val step: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIFrameExposureCompensationCapabilities_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb988a823u, 0x8065u, 0x41eeu, 0xb04f722265954500uL)
    }
}

val IID_IReference_Single: CValue<GUID> get() = guidOf(0x719cc2bau, 0x3e76u, 0x5defu, 0x9f1a38d85a145ea8uL)

class IReference_Single(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIReference_1_6_13897(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x719cc2bau, 0x3e76u, 0x5defu, 0x9f1a38d85a145ea8uL)
    }
}

private fun abiIFrameExposureCompensationControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameExposureCompensationControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FrameExposureCompensationControl(ptr: COpaquePointer) : Inspectable(ptr) {
    var value: windows.media.devices.core.IReference_Single?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameExposureCompensationControl_6(ptr, out.ptr))
        out.value?.let { windows.media.devices.core.IReference_Single(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x719cc2bau, 0x3e76u, 0x5defu, 0x9f1a38d85a145ea8uL)) }
            checkHresult(abiIFrameExposureCompensationControl_7(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe95896c9u, 0xf7f9u, 0x48cau, 0x8591a26531cb1578uL)
    }
}

private fun abiIFrameExposureControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameExposureControl_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IReference_TimeSpan: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)

class IReference_TimeSpan(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_13897(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)
    }
}

private fun abiIFrameExposureControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameExposureControl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FrameExposureControl(ptr: COpaquePointer) : Inspectable(ptr) {
    var auto: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFrameExposureControl_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIFrameExposureControl_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var value: windows.media.devices.core.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameExposureControl_8(ptr, out.ptr))
        out.value?.let { windows.media.devices.core.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIFrameExposureControl_9(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb1605a61u, 0xffafu, 0x4752u, 0xb621f5b6f117f432uL)
    }
}

private fun abiIFrameFlashCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameFlashCapabilities_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameFlashCapabilities_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FrameFlashCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    val supported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFrameFlashCapabilities_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val redEyeReductionSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFrameFlashCapabilities_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val powerSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFrameFlashCapabilities_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb9341a2u, 0x5ebeu, 0x4f62u, 0x82230e2b05bfbbd0uL)
    }
}

private fun abiIFrameFlashControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameFlashControl_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFrameFlashControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameFlashControl_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFrameFlashControl_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameFlashControl_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFrameFlashControl_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameFlashControl_13(self: COpaquePointer?, a0: Float): Int = method(self, 13).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

class FrameFlashControl(ptr: COpaquePointer) : Inspectable(ptr) {
    var mode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFrameFlashControl_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFrameFlashControl_7(ptr, value))
        }
    var auto: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFrameFlashControl_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIFrameFlashControl_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var redEyeReduction: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFrameFlashControl_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIFrameFlashControl_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var powerPercent: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIFrameFlashControl_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFrameFlashControl_13(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75d5f6c7u, 0xbd45u, 0x4fabu, 0x937545ac04b332c2uL)
    }
}

object FrameFlashMode {
    const val Disable: Int = 0
    const val Enable: Int = 1
    const val Global: Int = 2
}

private fun abiIFrameFocusCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameFocusCapabilities_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameFocusCapabilities_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameFocusCapabilities_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FrameFocusCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    val supported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFrameFocusCapabilities_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val min: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIFrameFocusCapabilities_7(ptr, out.ptr))
        out.value
    }
    val max: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIFrameFocusCapabilities_8(ptr, out.ptr))
        out.value
    }
    val step: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIFrameFocusCapabilities_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b25cd58u, 0x1c0u, 0x4065u, 0x9c40c1a721425c1auL)
    }
}

val IID_IReference_UInt32: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)

class IReference_UInt32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIReference_1_6_13897(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)
    }
}

private fun abiIFrameFocusControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameFocusControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FrameFocusControl(ptr: COpaquePointer) : Inspectable(ptr) {
    var value: windows.media.devices.core.IReference_UInt32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameFocusControl_6(ptr, out.ptr))
        out.value?.let { windows.media.devices.core.IReference_UInt32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)) }
            checkHresult(abiIFrameFocusControl_7(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x272df1d0u, 0xd912u, 0x4214u, 0xa67be38a8d48d8c6uL)
    }
}

private fun abiIFrameIsoSpeedCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameIsoSpeedCapabilities_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameIsoSpeedCapabilities_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameIsoSpeedCapabilities_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FrameIsoSpeedCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    val supported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFrameIsoSpeedCapabilities_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val min: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIFrameIsoSpeedCapabilities_7(ptr, out.ptr))
        out.value
    }
    val max: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIFrameIsoSpeedCapabilities_8(ptr, out.ptr))
        out.value
    }
    val step: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIFrameIsoSpeedCapabilities_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16bdff61u, 0x6df6u, 0x4ac9u, 0xb92a9f6ecd1ad2fauL)
    }
}

private fun abiIFrameIsoSpeedControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameIsoSpeedControl_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFrameIsoSpeedControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameIsoSpeedControl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FrameIsoSpeedControl(ptr: COpaquePointer) : Inspectable(ptr) {
    var auto: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFrameIsoSpeedControl_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIFrameIsoSpeedControl_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var value: windows.media.devices.core.IReference_UInt32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameIsoSpeedControl_8(ptr, out.ptr))
        out.value?.let { windows.media.devices.core.IReference_UInt32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)) }
            checkHresult(abiIFrameIsoSpeedControl_9(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a03efedu, 0x786au, 0x4c75u, 0xa5577ab9a85f588cuL)
    }
}

private fun abiIVariablePhotoSequenceController_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVariablePhotoSequenceController_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVariablePhotoSequenceController_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVariablePhotoSequenceController_9(self: COpaquePointer?, a0: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIVariablePhotoSequenceController_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVariablePhotoSequenceController_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVariablePhotoSequenceController_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_FrameController: CValue<GUID> get() = guidOf(0x1c8f8276u, 0xb89au, 0x5093u, 0xa1edaf49dfb72a89uL)

private fun abiIVector_1_6_13947(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_13948(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_FrameController: CValue<GUID> get() = guidOf(0xfcd6a2a3u, 0xb6ffu, 0x5572u, 0x912b99ebaf95165duL)

private fun abiIVectorView_1_6_13949(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_13950(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_FrameController(ptr: COpaquePointer) : ComVector<windows.media.devices.core.FrameController?>(ptr) {
    override operator fun get(index: UInt): windows.media.devices.core.FrameController? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_13949(ptr, index, out.ptr))
        out.value?.let { windows.media.devices.core.FrameController(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_13950(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcd6a2a3u, 0xb6ffu, 0x5572u, 0x912b99ebaf95165duL)
    }
}

private fun abiIVector_1_8_13951(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_13952(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_13953(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_13954(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_13955(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_13956(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_13957(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_FrameController(ptr: COpaquePointer) : ComVector<windows.media.devices.core.FrameController?>(ptr) {
    override operator fun get(index: UInt): windows.media.devices.core.FrameController? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_13947(ptr, index, out.ptr))
        out.value?.let { windows.media.devices.core.FrameController(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_13948(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.media.devices.core.IVectorView_FrameController? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_13951(ptr, out.ptr))
        out.value?.let { windows.media.devices.core.IVectorView_FrameController(it) }
    }
    operator fun set(index: UInt, value0: windows.media.devices.core.FrameController?): Unit = memScoped {
        checkHresult(abiIVector_1_10_13952(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.media.devices.core.FrameController?): Unit = memScoped {
        checkHresult(abiIVector_1_11_13953(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_13954(ptr, index))
        Unit
    }
    fun append(value0: windows.media.devices.core.FrameController?): Unit = memScoped {
        checkHresult(abiIVector_1_13_13955(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_13956(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_13957(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c8f8276u, 0xb89au, 0x5093u, 0xa1edaf49dfb72a89uL)
    }
}

private fun abiIVariablePhotoSequenceController_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VariablePhotoSequenceController(ptr: COpaquePointer) : Inspectable(ptr) {
    val supported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVariablePhotoSequenceController_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val maxPhotosPerSecond: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIVariablePhotoSequenceController_7(ptr, out.ptr))
        out.value
    }
    var photosPerSecondLimit: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIVariablePhotoSequenceController_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVariablePhotoSequenceController_9(ptr, value))
        }
    fun getHighestConcurrentFrameRate(captureProperties: Inspectable?): windows.media.mediaproperties.MediaRatio? = memScoped {
        val q0 = captureProperties?.let { query(it.ptr, guidOf(0xb4002af6u, 0xacd4u, 0x4e5au, 0xa24b5d7498a8b8c4uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVariablePhotoSequenceController_10(ptr, q0, out.ptr))
        out.value?.let { windows.media.mediaproperties.MediaRatio(it) }
    }
    fun getCurrentFrameRate(): windows.media.mediaproperties.MediaRatio? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVariablePhotoSequenceController_11(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.MediaRatio(it) }
    }
    val frameCapabilities: windows.media.devices.core.FrameControlCapabilities? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVariablePhotoSequenceController_12(ptr, out.ptr))
        out.value?.let { windows.media.devices.core.FrameControlCapabilities(it) }
    }
    val desiredFrameControllers: windows.media.devices.core.IVector_FrameController? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVariablePhotoSequenceController_13(ptr, out.ptr))
        out.value?.let { windows.media.devices.core.IVector_FrameController(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fbff880u, 0xed8cu, 0x43fdu, 0xa7c3b35809e4229auL)
    }
}

