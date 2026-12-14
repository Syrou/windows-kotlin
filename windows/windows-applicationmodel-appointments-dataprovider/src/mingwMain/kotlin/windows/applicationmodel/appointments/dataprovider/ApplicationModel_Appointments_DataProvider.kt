@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.appointments.dataprovider

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAppointmentCalendarCancelMeetingRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarCancelMeetingRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

private fun abiIReference_1_6_965(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_965(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIAppointmentCalendarCancelMeetingRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarCancelMeetingRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarCancelMeetingRequest_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarCancelMeetingRequest_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarCancelMeetingRequest_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarCancelMeetingRequest_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentCalendarCancelMeetingRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val appointmentCalendarLocalId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarCancelMeetingRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val appointmentLocalId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarCancelMeetingRequest_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val appointmentOriginalStartTime: windows.applicationmodel.appointments.dataprovider.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarCancelMeetingRequest_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.dataprovider.IReference_DateTime(it) }
    }
    val subject: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarCancelMeetingRequest_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val comment: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarCancelMeetingRequest_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val notifyInvitees: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppointmentCalendarCancelMeetingRequest_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendarCancelMeetingRequest_12(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendarCancelMeetingRequest_13(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49460f8du, 0x6434u, 0x40d7u, 0xad466297419314d1uL)
    }
}

private fun abiIAppointmentCalendarCancelMeetingRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarCancelMeetingRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentCalendarCancelMeetingRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.appointments.dataprovider.AppointmentCalendarCancelMeetingRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarCancelMeetingRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.dataprovider.AppointmentCalendarCancelMeetingRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarCancelMeetingRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a79be16u, 0x7f30u, 0x4e35u, 0xbeef9d2c7b6dcae1uL)
    }
}

private fun abiIAppointmentCalendarCreateOrUpdateAppointmentRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarCreateOrUpdateAppointmentRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarCreateOrUpdateAppointmentRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_977(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_978(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_977(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_978(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIAppointmentCalendarCreateOrUpdateAppointmentRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarCreateOrUpdateAppointmentRequest_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppointmentCalendarCreateOrUpdateAppointmentRequest_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentCalendarCreateOrUpdateAppointmentRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val appointmentCalendarLocalId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarCreateOrUpdateAppointmentRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val appointment: windows.applicationmodel.appointments.Appointment? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarCreateOrUpdateAppointmentRequest_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.Appointment(it) }
    }
    val notifyInvitees: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppointmentCalendarCreateOrUpdateAppointmentRequest_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val changedProperties: windows.applicationmodel.appointments.dataprovider.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarCreateOrUpdateAppointmentRequest_9(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.dataprovider.IVectorView_String(it) }
    }
    suspend fun reportCompletedAsync(createdOrUpdatedAppointment: windows.applicationmodel.appointments.Appointment?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendarCreateOrUpdateAppointmentRequest_10(ptr, createdOrUpdatedAppointment?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendarCreateOrUpdateAppointmentRequest_11(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e62f2b2u, 0xca96u, 0x48acu, 0x9124406b19fefa70uL)
    }
}

private fun abiIAppointmentCalendarCreateOrUpdateAppointmentRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarCreateOrUpdateAppointmentRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentCalendarCreateOrUpdateAppointmentRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.appointments.dataprovider.AppointmentCalendarCreateOrUpdateAppointmentRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarCreateOrUpdateAppointmentRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.dataprovider.AppointmentCalendarCreateOrUpdateAppointmentRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarCreateOrUpdateAppointmentRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf8ded28u, 0x2eu, 0x4bf7u, 0x8e9d5e20d49aa3bauL)
    }
}

private fun abiIAppointmentCalendarForwardMeetingRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarForwardMeetingRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarForwardMeetingRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_AppointmentInvitee: CValue<GUID> get() = guidOf(0xba2f633au, 0x5182u, 0x5edau, 0x8e2ea66e55b320ceuL)

class IVectorView_AppointmentInvitee(ptr: COpaquePointer) : ComVector<windows.applicationmodel.appointments.AppointmentInvitee?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.appointments.AppointmentInvitee? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_977(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.AppointmentInvitee(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_978(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xba2f633au, 0x5182u, 0x5edau, 0x8e2ea66e55b320ceuL)
    }
}

private fun abiIAppointmentCalendarForwardMeetingRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarForwardMeetingRequest_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarForwardMeetingRequest_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarForwardMeetingRequest_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarForwardMeetingRequest_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarForwardMeetingRequest_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentCalendarForwardMeetingRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val appointmentCalendarLocalId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarForwardMeetingRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val appointmentLocalId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarForwardMeetingRequest_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val appointmentOriginalStartTime: windows.applicationmodel.appointments.dataprovider.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarForwardMeetingRequest_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.dataprovider.IReference_DateTime(it) }
    }
    val invitees: windows.applicationmodel.appointments.dataprovider.IVectorView_AppointmentInvitee? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarForwardMeetingRequest_9(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.dataprovider.IVectorView_AppointmentInvitee(it) }
    }
    val subject: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarForwardMeetingRequest_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val forwardHeader: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarForwardMeetingRequest_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val comment: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarForwardMeetingRequest_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendarForwardMeetingRequest_13(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendarForwardMeetingRequest_14(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82e5ee56u, 0x26b6u, 0x4253u, 0x8a8f6cf5f2ff7884uL)
    }
}

private fun abiIAppointmentCalendarForwardMeetingRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarForwardMeetingRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentCalendarForwardMeetingRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.appointments.dataprovider.AppointmentCalendarForwardMeetingRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarForwardMeetingRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.dataprovider.AppointmentCalendarForwardMeetingRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarForwardMeetingRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3109151au, 0x23a2u, 0x42fdu, 0x9c82c9a60d59f8a8uL)
    }
}

private fun abiIAppointmentCalendarProposeNewTimeForMeetingRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarProposeNewTimeForMeetingRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarProposeNewTimeForMeetingRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarProposeNewTimeForMeetingRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarProposeNewTimeForMeetingRequest_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarProposeNewTimeForMeetingRequest_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarProposeNewTimeForMeetingRequest_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarProposeNewTimeForMeetingRequest_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarProposeNewTimeForMeetingRequest_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentCalendarProposeNewTimeForMeetingRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val appointmentCalendarLocalId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarProposeNewTimeForMeetingRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val appointmentLocalId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarProposeNewTimeForMeetingRequest_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val appointmentOriginalStartTime: windows.applicationmodel.appointments.dataprovider.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarProposeNewTimeForMeetingRequest_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.dataprovider.IReference_DateTime(it) }
    }
    val newStartTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppointmentCalendarProposeNewTimeForMeetingRequest_9(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val newDuration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppointmentCalendarProposeNewTimeForMeetingRequest_10(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val subject: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarProposeNewTimeForMeetingRequest_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val comment: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarProposeNewTimeForMeetingRequest_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendarProposeNewTimeForMeetingRequest_13(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendarProposeNewTimeForMeetingRequest_14(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce1c63f5u, 0xedf6u, 0x43c3u, 0x82b7be6b368c6900uL)
    }
}

private fun abiIAppointmentCalendarProposeNewTimeForMeetingRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarProposeNewTimeForMeetingRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentCalendarProposeNewTimeForMeetingRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.appointments.dataprovider.AppointmentCalendarProposeNewTimeForMeetingRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarProposeNewTimeForMeetingRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.dataprovider.AppointmentCalendarProposeNewTimeForMeetingRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarProposeNewTimeForMeetingRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2d777d8u, 0xfed1u, 0x4280u, 0xa3ba2e1f47609aa2uL)
    }
}

private fun abiIAppointmentCalendarSyncManagerSyncRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarSyncManagerSyncRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarSyncManagerSyncRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentCalendarSyncManagerSyncRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val appointmentCalendarLocalId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarSyncManagerSyncRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendarSyncManagerSyncRequest_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendarSyncManagerSyncRequest_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12ab382bu, 0x7163u, 0x4a56u, 0x9a4e7223a84adf46uL)
    }
}

private fun abiIAppointmentCalendarSyncManagerSyncRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarSyncManagerSyncRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentCalendarSyncManagerSyncRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.appointments.dataprovider.AppointmentCalendarSyncManagerSyncRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarSyncManagerSyncRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.dataprovider.AppointmentCalendarSyncManagerSyncRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarSyncManagerSyncRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca17c6f7u, 0x284u, 0x4eddu, 0x87ba4d8f69dcf5c0uL)
    }
}

private fun abiIAppointmentCalendarUpdateMeetingResponseRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarUpdateMeetingResponseRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarUpdateMeetingResponseRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarUpdateMeetingResponseRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarUpdateMeetingResponseRequest_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarUpdateMeetingResponseRequest_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarUpdateMeetingResponseRequest_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarUpdateMeetingResponseRequest_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarUpdateMeetingResponseRequest_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentCalendarUpdateMeetingResponseRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val appointmentCalendarLocalId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarUpdateMeetingResponseRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val appointmentLocalId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarUpdateMeetingResponseRequest_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val appointmentOriginalStartTime: windows.applicationmodel.appointments.dataprovider.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarUpdateMeetingResponseRequest_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.dataprovider.IReference_DateTime(it) }
    }
    val response: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppointmentCalendarUpdateMeetingResponseRequest_9(ptr, out.ptr))
        out.value
    }
    val subject: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarUpdateMeetingResponseRequest_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val comment: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarUpdateMeetingResponseRequest_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val sendUpdate: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppointmentCalendarUpdateMeetingResponseRequest_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendarUpdateMeetingResponseRequest_13(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendarUpdateMeetingResponseRequest_14(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa36d608cu, 0xc29du, 0x4b94u, 0xb0867e9ff7bd84a0uL)
    }
}

private fun abiIAppointmentCalendarUpdateMeetingResponseRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarUpdateMeetingResponseRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentCalendarUpdateMeetingResponseRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.appointments.dataprovider.AppointmentCalendarUpdateMeetingResponseRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarUpdateMeetingResponseRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.dataprovider.AppointmentCalendarUpdateMeetingResponseRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendarUpdateMeetingResponseRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88759883u, 0x97bfu, 0x479du, 0xaed50be8ce567d1euL)
    }
}

private fun abiIAppointmentDataProviderConnection_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class AppointmentDataProviderConnection(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onSyncRequested(handler: (windows.applicationmodel.appointments.dataprovider.AppointmentDataProviderConnection?, windows.applicationmodel.appointments.dataprovider.AppointmentCalendarSyncManagerSyncRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x37f52677u, 0x5f3au, 0x57e6u, 0x82f5cbab2e4dbe8euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.appointments.dataprovider.AppointmentDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.appointments.dataprovider.AppointmentCalendarSyncManagerSyncRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCreateOrUpdateAppointmentRequested(handler: (windows.applicationmodel.appointments.dataprovider.AppointmentDataProviderConnection?, windows.applicationmodel.appointments.dataprovider.AppointmentCalendarCreateOrUpdateAppointmentRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xb45150b9u, 0xdf09u, 0x5c86u, 0xb57d3e6deff24767uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.appointments.dataprovider.AppointmentDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.appointments.dataprovider.AppointmentCalendarCreateOrUpdateAppointmentRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCancelMeetingRequested(handler: (windows.applicationmodel.appointments.dataprovider.AppointmentDataProviderConnection?, windows.applicationmodel.appointments.dataprovider.AppointmentCalendarCancelMeetingRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xe9cc1d8u, 0xd26u, 0x5207u, 0xb7d99ad1bf66e1e6uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.appointments.dataprovider.AppointmentDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.appointments.dataprovider.AppointmentCalendarCancelMeetingRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onForwardMeetingRequested(handler: (windows.applicationmodel.appointments.dataprovider.AppointmentDataProviderConnection?, windows.applicationmodel.appointments.dataprovider.AppointmentCalendarForwardMeetingRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x8961d738u, 0xecdcu, 0x53c8u, 0xb0ece729d8109459uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.appointments.dataprovider.AppointmentDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.appointments.dataprovider.AppointmentCalendarForwardMeetingRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onProposeNewTimeForMeetingRequested(handler: (windows.applicationmodel.appointments.dataprovider.AppointmentDataProviderConnection?, windows.applicationmodel.appointments.dataprovider.AppointmentCalendarProposeNewTimeForMeetingRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x4fe460a4u, 0xe875u, 0x5836u, 0x9eec273d52c86ab3uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.appointments.dataprovider.AppointmentDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.appointments.dataprovider.AppointmentCalendarProposeNewTimeForMeetingRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUpdateMeetingResponseRequested(handler: (windows.applicationmodel.appointments.dataprovider.AppointmentDataProviderConnection?, windows.applicationmodel.appointments.dataprovider.AppointmentCalendarUpdateMeetingResponseRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0x5370df2bu, 0x62cdu, 0x5133u, 0x93e6fc80a502af64uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.appointments.dataprovider.AppointmentDataProviderConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.appointments.dataprovider.AppointmentCalendarUpdateMeetingResponseRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIAppointmentDataProviderConnection_18(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf3dd9d83u, 0x3254u, 0x465fu, 0xabdb928046552cf4uL)
    }
}

private fun abiIAppointmentDataProviderTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentDataProviderTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val connection: windows.applicationmodel.appointments.dataprovider.AppointmentDataProviderConnection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentDataProviderTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.dataprovider.AppointmentDataProviderConnection(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb3283c01u, 0x7e12u, 0x4e5eu, 0xb1ef74fb68ac6f2auL)
    }
}

