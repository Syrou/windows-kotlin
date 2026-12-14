@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.devices

import kotlinx.cinterop.*
import windows.runtime.*

const val BUS1394_VIRTUAL_DEVICE_LIST_KEY: String = "Virtual Device List"

const val BUS1394_LOCAL_HOST_INSTANCE_KEY: String = "LOCAL HOST EUI64"

const val IOCTL_IEEE1394_API_REQUEST: UInt = 0x220400u

const val IEEE1394_API_ADD_VIRTUAL_DEVICE: UInt = 0x1u

const val IEEE1394_API_REMOVE_VIRTUAL_DEVICE: UInt = 0x2u

const val IEEE1394_API_DEVICE_ACCESS_TRANSFER: UInt = 0x3u

const val IEEE1394_API_SET_LOCAL_NODE_PROPERTIES: UInt = 0x4u

const val IEEE1394_REQUEST_FLAG_UNICODE: UInt = 0x1u

const val IEEE1394_REQUEST_FLAG_PERSISTENT: UInt = 0x2u

const val IEEE1394_REQUEST_FLAG_USE_LOCAL_HOST_EUI: UInt = 0x4u

const val IEEE1394API_NOTIFICATION_DEVICE_ACCESS: UInt = 0x1u

const val IEEE1394API_NOTIFICATION_BUS_RESET: UInt = 0x2u

const val IEEE1394API_DEVICE_OWNERSHIP_LOCAL_NODE: UInt = 0x1u

const val IEEE1394API_RESOURCE_OWNERSHIP_LOCAL_NODE: UInt = 0x2u

const val IEEE1394API_DEVICE_OWNERSHIP_REMOTE_NODE: UInt = 0x4u

const val IEEE1394API_RESOURCE_OWNERSHIP_REMOTE_NODE: UInt = 0x8u

const val IEEE1394API_ACCESS_SHARED_READ: UInt = 0x10u

const val IEEE1394API_ACCESS_SHARED_WRITE: UInt = 0x20u

const val IEEE1394API_ACCESS_EXCLUSIVE: UInt = 0x40u

const val IEEE1394API_REMOTE_ACCESS_TRANSFER_REQUEST: UInt = 0x1u

const val IEEE1394API_BUS_RESET_LOCAL_NODE_IS_ROOT: UInt = 0x1u

const val IEEE1394API_BUS_RESET_LOCAL_NODE_IS_IRM: UInt = 0x2u

const val IEEE1394API_BUS_RESET_LOCAL_NODE_INITIATED: UInt = 0x4u

class IEEE1394_API_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        val AddVirtualDevice: IEEE1394_VDEV_PNP_REQUEST get() = memberAt(0L)
        val RemoveVirtualDevice: IEEE1394_VDEV_PNP_REQUEST get() = memberAt(0L)
    }

    var RequestNumber: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val u: _u_e__Union get() = memberAt(8L)
}

class IEEE1394_VDEV_PNP_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var fulFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var InstanceId: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var DeviceId: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
}

