@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.perception.people

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIEyesPose_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_SpatialRay: CValue<GUID> get() = guidOf(0x44dd686bu, 0xc7d8u, 0x582cu, 0x91c2d98e604dcfd4uL)

private fun abiIReference_1_6_16824(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_SpatialRay(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.perception.spatial.SpatialRay get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIReference_1_6_16824(ptr, out))
        windows.perception.spatial.SpatialRay.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x44dd686bu, 0xc7d8u, 0x582cu, 0x91c2d98e604dcfd4uL)
    }
}

private fun abiIEyesPose_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEyesPose_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEyesPoseStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_GazeInputAccessStatus: CValue<GUID> get() = guidOf(0x5764eb43u, 0xdb4fu, 0x5feau, 0x9bc5af0158f26929uL)

private fun abiIEyesPoseStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EyesPose(ptr: COpaquePointer) : Inspectable(ptr) {
    val isCalibrationValid: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEyesPose_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val gaze: windows.perception.people.IReference_SpatialRay? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEyesPose_7(ptr, out.ptr))
        out.value?.let { windows.perception.people.IReference_SpatialRay(it) }
    }
    val updateTimestamp: windows.perception.PerceptionTimestamp? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEyesPose_8(ptr, out.ptr))
        out.value?.let { windows.perception.PerceptionTimestamp(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x682a9b23u, 0x8a1eu, 0x5b86u, 0xa060906ffacb62a4uL)
        fun isSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIEyesPoseStatics_6(factory("Windows.Perception.People.EyesPose", guidOf(0x1cff7413u, 0xb21fu, 0x54c0u, 0x80c1e60d994ca58cuL)), out.ptr))
            out.value.toInt() != 0
        }
    
        suspend fun requestAccessAsync(): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIEyesPoseStatics_7(factory("Windows.Perception.People.EyesPose", guidOf(0x1cff7413u, 0xb21fu, 0x54c0u, 0x80c1e60d994ca58cuL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x27a0f2c4u, 0x461fu, 0x50abu, 0xaf8fd9d99f30b67duL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
    }
}

object HandJointKind {
    const val Palm: Int = 0
    const val Wrist: Int = 1
    const val ThumbMetacarpal: Int = 2
    const val ThumbProximal: Int = 3
    const val ThumbDistal: Int = 4
    const val ThumbTip: Int = 5
    const val IndexMetacarpal: Int = 6
    const val IndexProximal: Int = 7
    const val IndexIntermediate: Int = 8
    const val IndexDistal: Int = 9
    const val IndexTip: Int = 10
    const val MiddleMetacarpal: Int = 11
    const val MiddleProximal: Int = 12
    const val MiddleIntermediate: Int = 13
    const val MiddleDistal: Int = 14
    const val MiddleTip: Int = 15
    const val RingMetacarpal: Int = 16
    const val RingProximal: Int = 17
    const val RingIntermediate: Int = 18
    const val RingDistal: Int = 19
    const val RingTip: Int = 20
    const val LittleMetacarpal: Int = 21
    const val LittleProximal: Int = 22
    const val LittleIntermediate: Int = 23
    const val LittleDistal: Int = 24
    const val LittleTip: Int = 25
}

private fun abiIHandMeshObserver_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHandMeshObserver_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHandMeshObserver_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHandMeshObserver_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHandMeshObserver_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHandMeshObserver_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHandMeshObserver_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HandMeshObserver(ptr: COpaquePointer) : Inspectable(ptr) {
    val source: windows.ui.input.spatial.SpatialInteractionSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHandMeshObserver_6(ptr, out.ptr))
        out.value?.let { windows.ui.input.spatial.SpatialInteractionSource(it) }
    }
    val triangleIndexCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHandMeshObserver_7(ptr, out.ptr))
        out.value
    }
    val vertexCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHandMeshObserver_8(ptr, out.ptr))
        out.value
    }
    fun getVertexStateForPose(handPose: windows.perception.people.HandPose?): windows.perception.people.HandMeshVertexState? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHandMeshObserver_10(ptr, handPose?.ptr, out.ptr))
        out.value?.let { windows.perception.people.HandMeshVertexState(it) }
    }
    val neutralPose: windows.perception.people.HandPose? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHandMeshObserver_11(ptr, out.ptr))
        out.value?.let { windows.perception.people.HandPose(it) }
    }
    val neutralPoseVersion: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHandMeshObserver_12(ptr, out.ptr))
        out.value
    }
    val modelId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHandMeshObserver_13(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85ae30cbu, 0x6fc3u, 0x55c4u, 0xa7b429e33896ca69uL)
    }
}

data class HandMeshVertex(val position: windows.foundation.numerics.Vector3, val normal: windows.foundation.numerics.Vector3) {
    fun write(memory: COpaquePointer) {
        position.write(shifted(memory, 0L))
        normal.write(shifted(memory, 12L))
    }

    companion object {
        fun read(memory: COpaquePointer): HandMeshVertex = HandMeshVertex(windows.foundation.numerics.Vector3.read(shifted(memory, 0L)), windows.foundation.numerics.Vector3.read(shifted(memory, 12L)))
    }
}

private fun abiIHandMeshVertexState_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHandMeshVertexState_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HandMeshVertexState(ptr: COpaquePointer) : Inspectable(ptr) {
    val coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHandMeshVertexState_6(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.SpatialCoordinateSystem(it) }
    }
    val updateTimestamp: windows.perception.PerceptionTimestamp? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHandMeshVertexState_8(ptr, out.ptr))
        out.value?.let { windows.perception.PerceptionTimestamp(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x46c5fefu, 0x1d8bu, 0x55deu, 0xab2c1cd424886d8fuL)
    }
}

private fun abiIHandPose_8(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

data class JointPose(val orientation: windows.foundation.numerics.Quaternion, val position: windows.foundation.numerics.Vector3, val radius: Float, val accuracy: Int) {
    fun write(memory: COpaquePointer) {
        orientation.write(shifted(memory, 0L))
        position.write(shifted(memory, 16L))
        fieldAt<FloatVar>(memory, 28L).value = radius
        fieldAt<IntVar>(memory, 32L).value = accuracy
    }

    companion object {
        fun read(memory: COpaquePointer): JointPose = JointPose(windows.foundation.numerics.Quaternion.read(shifted(memory, 0L)), windows.foundation.numerics.Vector3.read(shifted(memory, 16L)), fieldAt<FloatVar>(memory, 28L).value, fieldAt<IntVar>(memory, 32L).value)
    }
}

class HandPose(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getRelativeJoint(joint: Int, referenceJoint: Int): windows.perception.people.JointPose = memScoped {
        val out = allocArray<LongVar>(5)
        checkHresult(abiIHandPose_8(ptr, joint, referenceJoint, out))
        windows.perception.people.JointPose.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d98e79au, 0xbb08u, 0x5d09u, 0x91dedf0dd3fae46cuL)
    }
}

private fun abiIHeadPose_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHeadPose_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHeadPose_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HeadPose(ptr: COpaquePointer) : Inspectable(ptr) {
    val position: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIHeadPose_6(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
    val forwardDirection: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIHeadPose_7(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
    val upDirection: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIHeadPose_8(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7f5ac5a5u, 0x49dbu, 0x379fu, 0x942932a2faf34fa6uL)
    }
}

object JointPoseAccuracy {
    const val High: Int = 0
    const val Approximate: Int = 1
}

