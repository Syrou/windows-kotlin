@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.devices.nfp

import kotlinx.cinterop.*
import windows.runtime.*

val GUID_DEVINTERFACE_NFP: CValue<GUID> get() = guidOf(0xfb3842cdu, 0x9e2au, 0x4f83u, 0x8fcc4b0761139ae9uL)

val DEVPKEY_NFP_Capabilities: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xfb3842cdu, 0x9e2au, 0x4f83u, 0x8fcc4b0761139ae9uL).place(fmtid.ptr)
    pid = 0x2u
}

const val IOCTL_NFP_GET_NEXT_SUBSCRIBED_MESSAGE: UInt = 0x510040u

const val IOCTL_NFP_SET_PAYLOAD: UInt = 0x510044u

const val IOCTL_NFP_GET_NEXT_TRANSMITTED_MESSAGE: UInt = 0x510048u

const val IOCTL_NFP_DISABLE: UInt = 0x51004cu

const val IOCTL_NFP_ENABLE: UInt = 0x510050u

const val IOCTL_NFP_GET_MAX_MESSAGE_BYTES: UInt = 0x510080u

const val IOCTL_NFP_GET_KILO_BYTES_PER_SECOND: UInt = 0x510084u

class SUBSCRIBED_MESSAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cbPayloadHint: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val payload: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

