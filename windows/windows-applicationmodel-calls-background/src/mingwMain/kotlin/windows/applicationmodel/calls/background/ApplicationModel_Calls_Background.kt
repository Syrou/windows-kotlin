@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.calls.background

import kotlinx.cinterop.*
import windows.runtime.*

object PhoneCallBlockedReason {
    const val InCallBlockingList: Int = 0
    const val PrivateNumber: Int = 1
    const val UnknownNumber: Int = 2
}

private fun abiIPhoneCallBlockedTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallBlockedTriggerDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhoneCallBlockedTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val phoneNumber: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneCallBlockedTriggerDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val callBlockedReason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneCallBlockedTriggerDetails_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4a690a2u, 0xe4c1u, 0x427fu, 0x864ee470477ddb67uL)
    }
}

private fun abiIPhoneCallOriginDataRequestTriggerDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhoneCallOriginDataRequestTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val phoneNumber: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneCallOriginDataRequestTriggerDetails_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e9b5b3fu, 0xc54bu, 0x4e82u, 0x4cc9e329a4184592uL)
    }
}

object PhoneIncomingCallDismissedReason {
    const val Unknown: Int = 0
    const val CallRejected: Int = 1
    const val TextReply: Int = 2
    const val ConnectionLost: Int = 3
}

private fun abiIPhoneIncomingCallDismissedTriggerDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneIncomingCallDismissedTriggerDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneIncomingCallDismissedTriggerDetails_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneIncomingCallDismissedTriggerDetails_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneIncomingCallDismissedTriggerDetails_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhoneIncomingCallDismissedTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val phoneNumber: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneIncomingCallDismissedTriggerDetails_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneIncomingCallDismissedTriggerDetails_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val dismissalTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPhoneIncomingCallDismissedTriggerDetails_9(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val textReplyMessage: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneIncomingCallDismissedTriggerDetails_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val reason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneIncomingCallDismissedTriggerDetails_11(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbad30276u, 0x83b6u, 0x5732u, 0x9c380c206546196auL)
    }
}

private fun abiIPhoneIncomingCallNotificationTriggerDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhoneIncomingCallNotificationTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val callId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneIncomingCallNotificationTriggerDetails_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b0e6044u, 0x9b32u, 0x5d42u, 0x8222d2812e39fb21uL)
    }
}

object PhoneLineChangeKind {
    const val Added: Int = 0
    const val Removed: Int = 1
    const val PropertiesChanged: Int = 2
}

private fun abiIPhoneLineChangedTriggerDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLineChangedTriggerDetails_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class PhoneLineChangedTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val changeType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneLineChangedTriggerDetails_7(ptr, out.ptr))
        out.value
    }
    fun hasLinePropertyChanged(lineProperty: UInt): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhoneLineChangedTriggerDetails_8(ptr, lineProperty, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc6d321e7u, 0xd11du, 0x40d8u, 0xb2b7e40a01d66249uL)
    }
}

object PhoneLineProperties {
    const val None: Int = 0
    const val BrandingOptions: Int = 1
    const val CanDial: Int = 2
    const val CellularDetails: Int = 4
    const val DisplayColor: Int = 8
    const val DisplayName: Int = 16
    const val NetworkName: Int = 32
    const val NetworkState: Int = 64
    const val Transport: Int = 128
    const val Voicemail: Int = 256
}

private fun abiIPhoneNewVoicemailMessageTriggerDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneNewVoicemailMessageTriggerDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhoneNewVoicemailMessageTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val voicemailCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneNewVoicemailMessageTriggerDetails_7(ptr, out.ptr))
        out.value
    }
    val operatorMessage: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneNewVoicemailMessageTriggerDetails_8(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13a8c01bu, 0xb831u, 0x48d3u, 0x8ba98d22a6580dcfuL)
    }
}

object PhoneTriggerType {
    const val NewVoicemailMessage: Int = 0
    const val CallHistoryChanged: Int = 1
    const val LineChanged: Int = 2
    const val AirplaneModeDisabledForEmergencyCall: Int = 3
    const val CallOriginDataRequest: Int = 4
    const val CallBlocked: Int = 5
    const val IncomingCallDismissed: Int = 6
    const val IncomingCallNotification: Int = 7
}

