@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.appointments

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAppointment_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIAppointment_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIAppointment_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_TimeSpan: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)

private fun abiIReference_1_6_698(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_TimeSpan(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_698(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)
    }
}

private fun abiIAppointment_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_AppointmentInvitee: CValue<GUID> get() = guidOf(0x70f4b32eu, 0xf91eu, 0x55bbu, 0x9a920246da734bb0uL)

private fun abiIVector_1_6_703(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_704(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_AppointmentInvitee: CValue<GUID> get() = guidOf(0xba2f633au, 0x5182u, 0x5edau, 0x8e2ea66e55b320ceuL)

private fun abiIVectorView_1_6_705(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_706(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_AppointmentInvitee(ptr: COpaquePointer) : ComVector<windows.applicationmodel.appointments.AppointmentInvitee?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.appointments.AppointmentInvitee? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_705(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.AppointmentInvitee(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_706(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xba2f633au, 0x5182u, 0x5edau, 0x8e2ea66e55b320ceuL)
    }
}

private fun abiIVector_1_8_707(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_708(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_709(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_710(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_711(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_712(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_713(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_AppointmentInvitee(ptr: COpaquePointer) : ComVector<windows.applicationmodel.appointments.AppointmentInvitee?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.appointments.AppointmentInvitee? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_703(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.AppointmentInvitee(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_704(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.appointments.IVectorView_AppointmentInvitee? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_707(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.IVectorView_AppointmentInvitee(it) }
    }
    operator fun set(index: UInt, value0: windows.applicationmodel.appointments.AppointmentInvitee?): Unit = memScoped {
        checkHresult(abiIVector_1_10_708(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.applicationmodel.appointments.AppointmentInvitee?): Unit = memScoped {
        checkHresult(abiIVector_1_11_709(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_710(ptr, index))
        Unit
    }
    fun append(value0: windows.applicationmodel.appointments.AppointmentInvitee?): Unit = memScoped {
        checkHresult(abiIVector_1_13_711(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_712(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_713(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70f4b32eu, 0xf91eu, 0x55bbu, 0x9a920246da734bb0uL)
    }
}

private fun abiIAppointment_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppointment_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment_26(self: COpaquePointer?, a0: UByte): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppointment_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment_28(self: COpaquePointer?, a0: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppointment_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_698(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIAppointment2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment2_12(self: COpaquePointer?, a0: UByte): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppointment2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment2_14(self: COpaquePointer?, a0: UByte): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppointment2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment2_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment2_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment2_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppointment2_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment2_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment2_23(self: COpaquePointer?, a0: UByte): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppointment2_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment2_25(self: COpaquePointer?, a0: UByte): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppointment3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment3_8(self: COpaquePointer?, a0: ULong): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIAppointment3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointment3_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class Appointment(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Appointments.Appointment"))
    var startTime: windows.foundation.DateTime
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppointment_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIAppointment_7(ptr, byValue(s0, 8L)))
        }
    var duration: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppointment_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIAppointment_9(ptr, byValue(s0, 8L)))
        }
    var location: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointment_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppointment_11(ptr, h0))
        }
    var subject: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointment_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppointment_13(ptr, h0))
        }
    var details: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointment_14(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppointment_15(ptr, h0))
        }
    var reminder: windows.applicationmodel.appointments.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointment_16(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIAppointment_17(ptr, q0))
        }
    var organizer: windows.applicationmodel.appointments.AppointmentOrganizer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointment_18(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.AppointmentOrganizer(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIAppointment_19(ptr, value?.ptr))
        }
    val invitees: windows.applicationmodel.appointments.IVector_AppointmentInvitee? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointment_20(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.IVector_AppointmentInvitee(it) }
    }
    var recurrence: windows.applicationmodel.appointments.AppointmentRecurrence?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointment_21(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.AppointmentRecurrence(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIAppointment_22(ptr, value?.ptr))
        }
    var busyStatus: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppointment_23(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppointment_24(ptr, value))
        }
    var allDay: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppointment_25(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppointment_26(ptr, (if (value) 1 else 0).toUByte()))
        }
    var sensitivity: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppointment_27(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppointment_28(ptr, value))
        }
    var uri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointment_29(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIAppointment_30(ptr, value?.ptr))
        }
    val localId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointment2_6(query(this@Appointment.ptr, guidOf(0x5e85983cu, 0x540fu, 0x3452u, 0x9b5c0dd7ad4c65a2uL)), out.ptr))
        takeHstring(out.value)
    }
    val calendarId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointment2_7(query(this@Appointment.ptr, guidOf(0x5e85983cu, 0x540fu, 0x3452u, 0x9b5c0dd7ad4c65a2uL)), out.ptr))
        takeHstring(out.value)
    }
    var roamingId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointment2_8(query(this@Appointment.ptr, guidOf(0x5e85983cu, 0x540fu, 0x3452u, 0x9b5c0dd7ad4c65a2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppointment2_9(query(this@Appointment.ptr, guidOf(0x5e85983cu, 0x540fu, 0x3452u, 0x9b5c0dd7ad4c65a2uL)), h0))
        }
    val originalStartTime: windows.applicationmodel.appointments.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointment2_10(query(this@Appointment.ptr, guidOf(0x5e85983cu, 0x540fu, 0x3452u, 0x9b5c0dd7ad4c65a2uL)), out.ptr))
        out.value?.let { windows.applicationmodel.appointments.IReference_DateTime(it) }
    }
    var isResponseRequested: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppointment2_11(query(this@Appointment.ptr, guidOf(0x5e85983cu, 0x540fu, 0x3452u, 0x9b5c0dd7ad4c65a2uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppointment2_12(query(this@Appointment.ptr, guidOf(0x5e85983cu, 0x540fu, 0x3452u, 0x9b5c0dd7ad4c65a2uL)), (if (value) 1 else 0).toUByte()))
        }
    var allowNewTimeProposal: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppointment2_13(query(this@Appointment.ptr, guidOf(0x5e85983cu, 0x540fu, 0x3452u, 0x9b5c0dd7ad4c65a2uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppointment2_14(query(this@Appointment.ptr, guidOf(0x5e85983cu, 0x540fu, 0x3452u, 0x9b5c0dd7ad4c65a2uL)), (if (value) 1 else 0).toUByte()))
        }
    var onlineMeetingLink: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointment2_15(query(this@Appointment.ptr, guidOf(0x5e85983cu, 0x540fu, 0x3452u, 0x9b5c0dd7ad4c65a2uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppointment2_16(query(this@Appointment.ptr, guidOf(0x5e85983cu, 0x540fu, 0x3452u, 0x9b5c0dd7ad4c65a2uL)), h0))
        }
    var replyTime: windows.applicationmodel.appointments.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointment2_17(query(this@Appointment.ptr, guidOf(0x5e85983cu, 0x540fu, 0x3452u, 0x9b5c0dd7ad4c65a2uL)), out.ptr))
        out.value?.let { windows.applicationmodel.appointments.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIAppointment2_18(query(this@Appointment.ptr, guidOf(0x5e85983cu, 0x540fu, 0x3452u, 0x9b5c0dd7ad4c65a2uL)), q0))
        }
    var userResponse: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppointment2_19(query(this@Appointment.ptr, guidOf(0x5e85983cu, 0x540fu, 0x3452u, 0x9b5c0dd7ad4c65a2uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppointment2_20(query(this@Appointment.ptr, guidOf(0x5e85983cu, 0x540fu, 0x3452u, 0x9b5c0dd7ad4c65a2uL)), value))
        }
    val hasInvitees: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppointment2_21(query(this@Appointment.ptr, guidOf(0x5e85983cu, 0x540fu, 0x3452u, 0x9b5c0dd7ad4c65a2uL)), out.ptr))
        out.value.toInt() != 0
    }
    var isCanceledMeeting: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppointment2_22(query(this@Appointment.ptr, guidOf(0x5e85983cu, 0x540fu, 0x3452u, 0x9b5c0dd7ad4c65a2uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppointment2_23(query(this@Appointment.ptr, guidOf(0x5e85983cu, 0x540fu, 0x3452u, 0x9b5c0dd7ad4c65a2uL)), (if (value) 1 else 0).toUByte()))
        }
    var isOrganizedByUser: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppointment2_24(query(this@Appointment.ptr, guidOf(0x5e85983cu, 0x540fu, 0x3452u, 0x9b5c0dd7ad4c65a2uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppointment2_25(query(this@Appointment.ptr, guidOf(0x5e85983cu, 0x540fu, 0x3452u, 0x9b5c0dd7ad4c65a2uL)), (if (value) 1 else 0).toUByte()))
        }
    val changeNumber: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIAppointment3_6(query(this@Appointment.ptr, guidOf(0xbfcc45a9u, 0x8961u, 0x4991u, 0x934bc48768e5a96cuL)), out.ptr))
        out.value
    }
    var remoteChangeNumber: ULong
        get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIAppointment3_7(query(this@Appointment.ptr, guidOf(0xbfcc45a9u, 0x8961u, 0x4991u, 0x934bc48768e5a96cuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppointment3_8(query(this@Appointment.ptr, guidOf(0xbfcc45a9u, 0x8961u, 0x4991u, 0x934bc48768e5a96cuL)), value))
        }
    var detailsKind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppointment3_9(query(this@Appointment.ptr, guidOf(0xbfcc45a9u, 0x8961u, 0x4991u, 0x934bc48768e5a96cuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppointment3_10(query(this@Appointment.ptr, guidOf(0xbfcc45a9u, 0x8961u, 0x4991u, 0x934bc48768e5a96cuL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd002f2fu, 0x2bddu, 0x4076u, 0x90a322c275312965uL)
    }
}

object AppointmentBusyStatus {
    const val Busy: Int = 0
    const val Tentative: Int = 1
    const val Free: Int = 2
    const val OutOfOffice: Int = 3
    const val WorkingElsewhere: Int = 4
}

private fun abiIAppointmentCalendar_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendar_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendar_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendar_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendar_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendar_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendar_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppointmentCalendar_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendar_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppointmentCalendar_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendar_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendar_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

val IID_IAsyncOperation_IVectorView_Appointment: CValue<GUID> get() = guidOf(0xa6bb6962u, 0xe2c1u, 0x5da2u, 0x993815ef82cbd1ccuL)

private fun abiIAppointmentCalendar_18(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class IVectorView_Appointment(ptr: COpaquePointer) : ComVector<windows.applicationmodel.appointments.Appointment?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.appointments.Appointment? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_705(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.Appointment(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_706(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61021758u, 0x9e37u, 0x5a86u, 0xa832aab31f32692buL)
    }
}

private fun abiIAppointmentCalendar_19(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

val IID_IAsyncOperation_IVectorView_AppointmentException: CValue<GUID> get() = guidOf(0x87e171acu, 0x53feu, 0x50eau, 0xbeb30589993ac984uL)

private fun abiIAppointmentCalendar_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IVectorView_AppointmentException(ptr: COpaquePointer) : ComVector<windows.applicationmodel.appointments.AppointmentException?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.appointments.AppointmentException? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_705(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.AppointmentException(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_706(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5030866u, 0x8d8u, 0x56beu, 0xa21bc5bf80d70360uL)
    }
}

private fun abiIAppointmentCalendar_21(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Long, a3: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiIAppointmentCalendar_22(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Long, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3), address(a4))

val IID_IAsyncOperation_Appointment: CValue<GUID> get() = guidOf(0xc5732f8u, 0x5bb9u, 0x5bb3u, 0x93e5b87e43e0cd6auL)

private fun abiIAppointmentCalendar_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppointmentCalendar_24(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIAppointmentCalendar_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendar_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppointmentCalendar_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendar_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendar_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppointmentCalendar_30(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIAppointmentCalendar_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppointmentCalendar2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendar2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendar2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendar2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendar2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendar2_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppointmentCalendar2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendar2_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppointmentCalendar2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendar2_17(self: COpaquePointer?, a0: UByte): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppointmentCalendar2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendar2_19(self: COpaquePointer?, a0: UByte): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppointmentCalendar2_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendar2_21(self: COpaquePointer?, a0: UByte): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppointmentCalendar2_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendar2_23(self: COpaquePointer?, a0: UByte): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppointmentCalendar2_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendar2_25(self: COpaquePointer?, a0: UByte): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIAppointmentCalendar2_26(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIAppointmentCalendar2_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UByte, a4: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4))

val IID_IIterable_AppointmentInvitee: CValue<GUID> get() = guidOf(0xfb9718a9u, 0xf059u, 0x52b0u, 0xa9041a65e4281e40uL)

val IID_IIterator_AppointmentInvitee: CValue<GUID> get() = guidOf(0x57e35198u, 0x1b41u, 0x54dau, 0xadaf50ef1e93fdeduL)

private fun abiIIterator_1_6_796(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_797(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_798(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_AppointmentInvitee(ptr: COpaquePointer) : ComIterator<windows.applicationmodel.appointments.AppointmentInvitee?>(ptr) {
    override val current: windows.applicationmodel.appointments.AppointmentInvitee? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_796(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.AppointmentInvitee(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_797(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_798(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x57e35198u, 0x1b41u, 0x54dau, 0xadaf50ef1e93fdeduL)
    }
}

private fun abiIIterable_1_6_799(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_AppointmentInvitee(ptr: COpaquePointer) : ComIterable<windows.applicationmodel.appointments.AppointmentInvitee?>(ptr) {
    override fun first(): windows.applicationmodel.appointments.IIterator_AppointmentInvitee? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_799(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.IIterator_AppointmentInvitee(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb9718a9u, 0xf059u, 0x52b0u, 0xa9041a65e4281e40uL)
    }
}

private fun abiIAppointmentCalendar2_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIAppointmentCalendar2_29(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Long, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3), address(a4), address(a5))

private fun abiIAppointmentCalendar2_30(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: UByte, a5: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), a4.toInt(), address(a5))

private fun abiIAppointmentCalendar3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentCalendar(ptr: COpaquePointer) : Inspectable(ptr) {
    val displayColor: windows.ui.Color get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppointmentCalendar_6(ptr, out))
        windows.ui.Color.read(out)
    }
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendar_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppointmentCalendar_8(ptr, h0))
        }
    val localId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendar_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isHidden: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppointmentCalendar_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var otherAppReadAccess: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppointmentCalendar_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppointmentCalendar_12(ptr, value))
        }
    var otherAppWriteAccess: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppointmentCalendar_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppointmentCalendar_14(ptr, value))
        }
    val sourceDisplayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendar_15(ptr, out.ptr))
        takeHstring(out.value)
    }
    var summaryCardView: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppointmentCalendar_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppointmentCalendar_17(ptr, value))
        }
    suspend fun findAppointmentsAsync(rangeStart: windows.foundation.DateTime, rangeLength: windows.foundation.TimeSpan): windows.applicationmodel.appointments.IVectorView_Appointment? {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(1)
            rangeStart.write(s0)
            val s1 = allocArray<LongVar>(1)
            rangeLength.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendar_18(ptr, byValue(s0, 8L), byValue(s1, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf626345fu, 0x7bfcu, 0x5418u, 0x9f47f1d86306e06buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.appointments.IVectorView_Appointment(it) }
            }
        }
    }
    suspend fun findAppointmentsAsync(rangeStart: windows.foundation.DateTime, rangeLength: windows.foundation.TimeSpan, options: windows.applicationmodel.appointments.FindAppointmentsOptions?): windows.applicationmodel.appointments.IVectorView_Appointment? {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(1)
            rangeStart.write(s0)
            val s1 = allocArray<LongVar>(1)
            rangeLength.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendar_19(ptr, byValue(s0, 8L), byValue(s1, 8L), options?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf626345fu, 0x7bfcu, 0x5418u, 0x9f47f1d86306e06buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.appointments.IVectorView_Appointment(it) }
            }
        }
    }
    suspend fun findExceptionsFromMasterAsync(masterLocalId: String): windows.applicationmodel.appointments.IVectorView_AppointmentException? {
        val operation = memScoped {
            val h0 = hstringOf(masterLocalId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendar_20(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x60e2023cu, 0xc2a9u, 0x5d3cu, 0x86b1cd221c308a5euL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.appointments.IVectorView_AppointmentException(it) }
            }
        }
    }
    suspend fun findAllInstancesAsync(masterLocalId: String, rangeStart: windows.foundation.DateTime, rangeLength: windows.foundation.TimeSpan): windows.applicationmodel.appointments.IVectorView_Appointment? {
        val operation = memScoped {
            val h0 = hstringOf(masterLocalId)
            val s1 = allocArray<LongVar>(1)
            rangeStart.write(s1)
            val s2 = allocArray<LongVar>(1)
            rangeLength.write(s2)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendar_21(ptr, h0, byValue(s1, 8L), byValue(s2, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf626345fu, 0x7bfcu, 0x5418u, 0x9f47f1d86306e06buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.appointments.IVectorView_Appointment(it) }
            }
        }
    }
    suspend fun findAllInstancesAsync(masterLocalId: String, rangeStart: windows.foundation.DateTime, rangeLength: windows.foundation.TimeSpan, pOptions: windows.applicationmodel.appointments.FindAppointmentsOptions?): windows.applicationmodel.appointments.IVectorView_Appointment? {
        val operation = memScoped {
            val h0 = hstringOf(masterLocalId)
            val s1 = allocArray<LongVar>(1)
            rangeStart.write(s1)
            val s2 = allocArray<LongVar>(1)
            rangeLength.write(s2)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendar_22(ptr, h0, byValue(s1, 8L), byValue(s2, 8L), pOptions?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf626345fu, 0x7bfcu, 0x5418u, 0x9f47f1d86306e06buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.appointments.IVectorView_Appointment(it) }
            }
        }
    }
    suspend fun getAppointmentAsync(localId: String): windows.applicationmodel.appointments.Appointment? {
        val operation = memScoped {
            val h0 = hstringOf(localId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendar_23(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb640ed04u, 0x9331u, 0x5b28u, 0x92470146bcf5b72auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.appointments.Appointment(it) }
            }
        }
    }
    suspend fun getAppointmentInstanceAsync(localId: String, instanceStartTime: windows.foundation.DateTime): windows.applicationmodel.appointments.Appointment? {
        val operation = memScoped {
            val h0 = hstringOf(localId)
            val s1 = allocArray<LongVar>(1)
            instanceStartTime.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendar_24(ptr, h0, byValue(s1, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb640ed04u, 0x9331u, 0x5b28u, 0x92470146bcf5b72auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.appointments.Appointment(it) }
            }
        }
    }
    suspend fun findUnexpandedAppointmentsAsync(): windows.applicationmodel.appointments.IVectorView_Appointment? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendar_25(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf626345fu, 0x7bfcu, 0x5418u, 0x9f47f1d86306e06buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.appointments.IVectorView_Appointment(it) }
            }
        }
    }
    suspend fun findUnexpandedAppointmentsAsync(options: windows.applicationmodel.appointments.FindAppointmentsOptions?): windows.applicationmodel.appointments.IVectorView_Appointment? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendar_26(ptr, options?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf626345fu, 0x7bfcu, 0x5418u, 0x9f47f1d86306e06buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.appointments.IVectorView_Appointment(it) }
            }
        }
    }
    suspend fun deleteAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendar_27(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun saveAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendar_28(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun deleteAppointmentAsync(localId: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(localId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendar_29(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun deleteAppointmentInstanceAsync(localId: String, instanceStartTime: windows.foundation.DateTime): Unit {
        val operation = memScoped {
            val h0 = hstringOf(localId)
            val s1 = allocArray<LongVar>(1)
            instanceStartTime.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendar_30(ptr, h0, byValue(s1, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun saveAppointmentAsync(pAppointment: windows.applicationmodel.appointments.Appointment?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendar_31(ptr, pAppointment?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val syncManager: windows.applicationmodel.appointments.AppointmentCalendarSyncManager? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendar2_6(query(this@AppointmentCalendar.ptr, guidOf(0x18e7e422u, 0x2467u, 0x4e1cu, 0xa459d8a29303d092uL)), out.ptr))
        out.value?.let { windows.applicationmodel.appointments.AppointmentCalendarSyncManager(it) }
    }
    var remoteId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendar2_7(query(this@AppointmentCalendar.ptr, guidOf(0x18e7e422u, 0x2467u, 0x4e1cu, 0xa459d8a29303d092uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppointmentCalendar2_8(query(this@AppointmentCalendar.ptr, guidOf(0x18e7e422u, 0x2467u, 0x4e1cu, 0xa459d8a29303d092uL)), h0))
        }
    val userDataAccountId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentCalendar2_11(query(this@AppointmentCalendar.ptr, guidOf(0x18e7e422u, 0x2467u, 0x4e1cu, 0xa459d8a29303d092uL)), out.ptr))
        takeHstring(out.value)
    }
    var canCreateOrUpdateAppointments: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppointmentCalendar2_12(query(this@AppointmentCalendar.ptr, guidOf(0x18e7e422u, 0x2467u, 0x4e1cu, 0xa459d8a29303d092uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppointmentCalendar2_13(query(this@AppointmentCalendar.ptr, guidOf(0x18e7e422u, 0x2467u, 0x4e1cu, 0xa459d8a29303d092uL)), (if (value) 1 else 0).toUByte()))
        }
    var canCancelMeetings: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppointmentCalendar2_14(query(this@AppointmentCalendar.ptr, guidOf(0x18e7e422u, 0x2467u, 0x4e1cu, 0xa459d8a29303d092uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppointmentCalendar2_15(query(this@AppointmentCalendar.ptr, guidOf(0x18e7e422u, 0x2467u, 0x4e1cu, 0xa459d8a29303d092uL)), (if (value) 1 else 0).toUByte()))
        }
    var canForwardMeetings: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppointmentCalendar2_16(query(this@AppointmentCalendar.ptr, guidOf(0x18e7e422u, 0x2467u, 0x4e1cu, 0xa459d8a29303d092uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppointmentCalendar2_17(query(this@AppointmentCalendar.ptr, guidOf(0x18e7e422u, 0x2467u, 0x4e1cu, 0xa459d8a29303d092uL)), (if (value) 1 else 0).toUByte()))
        }
    var canProposeNewTimeForMeetings: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppointmentCalendar2_18(query(this@AppointmentCalendar.ptr, guidOf(0x18e7e422u, 0x2467u, 0x4e1cu, 0xa459d8a29303d092uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppointmentCalendar2_19(query(this@AppointmentCalendar.ptr, guidOf(0x18e7e422u, 0x2467u, 0x4e1cu, 0xa459d8a29303d092uL)), (if (value) 1 else 0).toUByte()))
        }
    var canUpdateMeetingResponses: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppointmentCalendar2_20(query(this@AppointmentCalendar.ptr, guidOf(0x18e7e422u, 0x2467u, 0x4e1cu, 0xa459d8a29303d092uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppointmentCalendar2_21(query(this@AppointmentCalendar.ptr, guidOf(0x18e7e422u, 0x2467u, 0x4e1cu, 0xa459d8a29303d092uL)), (if (value) 1 else 0).toUByte()))
        }
    var canNotifyInvitees: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppointmentCalendar2_22(query(this@AppointmentCalendar.ptr, guidOf(0x18e7e422u, 0x2467u, 0x4e1cu, 0xa459d8a29303d092uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppointmentCalendar2_23(query(this@AppointmentCalendar.ptr, guidOf(0x18e7e422u, 0x2467u, 0x4e1cu, 0xa459d8a29303d092uL)), (if (value) 1 else 0).toUByte()))
        }
    var mustNofityInvitees: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppointmentCalendar2_24(query(this@AppointmentCalendar.ptr, guidOf(0x18e7e422u, 0x2467u, 0x4e1cu, 0xa459d8a29303d092uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppointmentCalendar2_25(query(this@AppointmentCalendar.ptr, guidOf(0x18e7e422u, 0x2467u, 0x4e1cu, 0xa459d8a29303d092uL)), (if (value) 1 else 0).toUByte()))
        }
    suspend fun tryCreateOrUpdateAppointmentAsync(appointment: windows.applicationmodel.appointments.Appointment?, notifyInvitees: Boolean): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendar2_26(query(this@AppointmentCalendar.ptr, guidOf(0x18e7e422u, 0x2467u, 0x4e1cu, 0xa459d8a29303d092uL)), appointment?.ptr, (if (notifyInvitees) 1 else 0).toUByte(), out.ptr))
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
    suspend fun tryCancelMeetingAsync(meeting: windows.applicationmodel.appointments.Appointment?, subject: String, comment: String, notifyInvitees: Boolean): Boolean {
        val operation = memScoped {
            val h1 = hstringOf(subject)
            val h2 = hstringOf(comment)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendar2_27(query(this@AppointmentCalendar.ptr, guidOf(0x18e7e422u, 0x2467u, 0x4e1cu, 0xa459d8a29303d092uL)), meeting?.ptr, h1, h2, (if (notifyInvitees) 1 else 0).toUByte(), out.ptr))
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
    suspend fun tryForwardMeetingAsync(meeting: windows.applicationmodel.appointments.Appointment?, invitees: Inspectable?, subject: String, forwardHeader: String, comment: String): Boolean {
        val operation = memScoped {
            val q1 = invitees?.let { query(it.ptr, guidOf(0xfb9718a9u, 0xf059u, 0x52b0u, 0xa9041a65e4281e40uL)) }
            val h2 = hstringOf(subject)
            val h3 = hstringOf(forwardHeader)
            val h4 = hstringOf(comment)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendar2_28(query(this@AppointmentCalendar.ptr, guidOf(0x18e7e422u, 0x2467u, 0x4e1cu, 0xa459d8a29303d092uL)), meeting?.ptr, q1, h2, h3, h4, out.ptr))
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
    suspend fun tryProposeNewTimeForMeetingAsync(meeting: windows.applicationmodel.appointments.Appointment?, newStartTime: windows.foundation.DateTime, newDuration: windows.foundation.TimeSpan, subject: String, comment: String): Boolean {
        val operation = memScoped {
            val s1 = allocArray<LongVar>(1)
            newStartTime.write(s1)
            val s2 = allocArray<LongVar>(1)
            newDuration.write(s2)
            val h3 = hstringOf(subject)
            val h4 = hstringOf(comment)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendar2_29(query(this@AppointmentCalendar.ptr, guidOf(0x18e7e422u, 0x2467u, 0x4e1cu, 0xa459d8a29303d092uL)), meeting?.ptr, byValue(s1, 8L), byValue(s2, 8L), h3, h4, out.ptr))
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
    suspend fun tryUpdateMeetingResponseAsync(meeting: windows.applicationmodel.appointments.Appointment?, response: Int, subject: String, comment: String, sendUpdate: Boolean): Boolean {
        val operation = memScoped {
            val h2 = hstringOf(subject)
            val h3 = hstringOf(comment)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendar2_30(query(this@AppointmentCalendar.ptr, guidOf(0x18e7e422u, 0x2467u, 0x4e1cu, 0xa459d8a29303d092uL)), meeting?.ptr, response, h2, h3, (if (sendUpdate) 1 else 0).toUByte(), out.ptr))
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
    suspend fun registerSyncManagerAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendar3_6(query(this@AppointmentCalendar.ptr, guidOf(0xeb23d22bu, 0xa685u, 0x42aeu, 0x8495b3119adb4167uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5273819du, 0x8339u, 0x3d4fu, 0xa02f64084452bb5duL)
    }
}

object AppointmentCalendarOtherAppReadAccess {
    const val SystemOnly: Int = 0
    const val Limited: Int = 1
    const val Full: Int = 2
    const val None: Int = 3
}

object AppointmentCalendarOtherAppWriteAccess {
    const val None: Int = 0
    const val SystemOnly: Int = 1
    const val Limited: Int = 2
}

private fun abiIAppointmentCalendarSyncManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarSyncManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarSyncManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentCalendarSyncManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentCalendarSyncManager(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppointmentCalendarSyncManager_6(ptr, out.ptr))
        out.value
    }
    val lastSuccessfulSyncTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppointmentCalendarSyncManager_7(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val lastAttemptedSyncTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppointmentCalendarSyncManager_8(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    suspend fun syncAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentCalendarSyncManager_9(ptr, out.ptr))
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
    fun onSyncStatusChanged(handler: (windows.applicationmodel.appointments.AppointmentCalendarSyncManager?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xbd1308deu, 0x6d2eu, 0x5541u, 0xb254bdb61839bac1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.appointments.AppointmentCalendarSyncManager(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b21b3a0u, 0x4affu, 0x4392u, 0xbc5f5645ffcffb17uL)
    }
}

object AppointmentCalendarSyncStatus {
    const val Idle: Int = 0
    const val Syncing: Int = 1
    const val UpToDate: Int = 2
    const val AuthenticationError: Int = 3
    const val PolicyError: Int = 4
    const val UnknownError: Int = 5
    const val ManualAccountRemovalRequired: Int = 6
}

private fun abiIAppointmentConflictResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentConflictResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentConflictResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppointmentConflictResult_6(ptr, out.ptr))
        out.value
    }
    val date: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppointmentConflictResult_7(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5cdf0beu, 0x2f2fu, 0x3b7du, 0xaf0aa7e20f3a46e3uL)
    }
}

object AppointmentConflictType {
    const val None: Int = 0
    const val Adjacent: Int = 1
    const val Overlap: Int = 2
}

object AppointmentDaysOfWeek {
    const val None: Int = 0
    const val Sunday: Int = 1
    const val Monday: Int = 2
    const val Tuesday: Int = 4
    const val Wednesday: Int = 8
    const val Thursday: Int = 16
    const val Friday: Int = 32
    const val Saturday: Int = 64
}

object AppointmentDetailsKind {
    const val PlainText: Int = 0
    const val Html: Int = 1
}

private fun abiIAppointmentException_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_705(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_706(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIAppointmentException_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentException_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentException(ptr: COpaquePointer) : Inspectable(ptr) {
    val appointment: windows.applicationmodel.appointments.Appointment? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentException_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.Appointment(it) }
    }
    val exceptionProperties: windows.applicationmodel.appointments.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentException_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.IVectorView_String(it) }
    }
    val isDeleted: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppointmentException_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2076767u, 0x16f6u, 0x4bceu, 0x9f5a8600b8019fcbuL)
    }
}

private fun abiIAppointmentInvitee_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentInvitee_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppointmentInvitee_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentInvitee_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppointmentParticipant_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentParticipant_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentParticipant_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentParticipant_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentInvitee(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Appointments.AppointmentInvitee"))
    var role: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppointmentInvitee_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppointmentInvitee_7(ptr, value))
        }
    var response: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppointmentInvitee_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppointmentInvitee_9(ptr, value))
        }
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentParticipant_6(query(this@AppointmentInvitee.ptr, guidOf(0x615e2902u, 0x9718u, 0x467bu, 0x83fbb293a19121deuL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppointmentParticipant_7(query(this@AppointmentInvitee.ptr, guidOf(0x615e2902u, 0x9718u, 0x467bu, 0x83fbb293a19121deuL)), h0))
        }
    var address: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentParticipant_8(query(this@AppointmentInvitee.ptr, guidOf(0x615e2902u, 0x9718u, 0x467bu, 0x83fbb293a19121deuL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppointmentParticipant_9(query(this@AppointmentInvitee.ptr, guidOf(0x615e2902u, 0x9718u, 0x467bu, 0x83fbb293a19121deuL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13bf0796u, 0x9842u, 0x495bu, 0xb0e7ef8f79c0701duL)
    }
}

private fun abiIAppointmentManagerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppointmentManagerStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

val IID_IAsyncOperation_String: CValue<GUID> get() = guidOf(0x3e1fe603u, 0xf897u, 0x5263u, 0xb3280806426b8a79uL)

private fun abiIAppointmentManagerStatics2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_AppointmentStore: CValue<GUID> get() = guidOf(0x63798415u, 0x4d1fu, 0x5fc7u, 0x872979a282bceca4uL)

private fun abiIAppointmentManagerStatics2_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAppointmentManagerStatics3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppointmentManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIAppointmentManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiIAppointmentManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIAppointmentManagerStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long, a3: Int, a4: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3, address(a4))

private fun abiIAppointmentManagerStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long, a3: Int, a4: Long, a5: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3, a4, address(a5))

private fun abiIAppointmentManagerStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIAppointmentManagerStatics_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiIAppointmentManagerStatics_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int, a3: Long, a4: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, address(a4))

private fun abiIAppointmentManagerStatics_14(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class AppointmentManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun showAppointmentDetailsAsync(appointmentId: String): Unit {
            val operation = memScoped {
                val h0 = hstringOf(appointmentId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAppointmentManagerStatics2_6(factory("Windows.ApplicationModel.Appointments.AppointmentManager", guidOf(0xa81f60du, 0xd04fu, 0x4034u, 0xaf72a36573b45ff0uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun showAppointmentDetailsAsync(appointmentId: String, instanceStartDate: windows.foundation.DateTime): Unit {
            val operation = memScoped {
                val h0 = hstringOf(appointmentId)
                val s1 = allocArray<LongVar>(1)
                instanceStartDate.write(s1)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAppointmentManagerStatics2_7(factory("Windows.ApplicationModel.Appointments.AppointmentManager", guidOf(0xa81f60du, 0xd04fu, 0x4034u, 0xaf72a36573b45ff0uL)), h0, byValue(s1, 8L), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun showEditNewAppointmentAsync(appointment: windows.applicationmodel.appointments.Appointment?): String {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAppointmentManagerStatics2_8(factory("Windows.ApplicationModel.Appointments.AppointmentManager", guidOf(0xa81f60du, 0xd04fu, 0x4034u, 0xaf72a36573b45ff0uL)), appointment?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    takeHstring(out.value)
                }
            }
        }
    
        suspend fun requestStoreAsync(options: Int): windows.applicationmodel.appointments.AppointmentStore? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAppointmentManagerStatics2_9(factory("Windows.ApplicationModel.Appointments.AppointmentManager", guidOf(0xa81f60du, 0xd04fu, 0x4034u, 0xaf72a36573b45ff0uL)), options, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xbccf6d2au, 0xab72u, 0x5f23u, 0xb7d54c2c9bd45b79uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.appointments.AppointmentStore(it) }
                }
            }
        }
    
        fun getForUser(user: windows.system.User?): windows.applicationmodel.appointments.AppointmentManagerForUser? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentManagerStatics3_6(factory("Windows.ApplicationModel.Appointments.AppointmentManager", guidOf(0x2f9ae09cu, 0xb34cu, 0x4dc7u, 0xa35dcafd88ae3ec6uL)), user?.ptr, out.ptr))
            out.value?.let { windows.applicationmodel.appointments.AppointmentManagerForUser(it) }
        }
    
        suspend fun showAddAppointmentAsync(appointment: windows.applicationmodel.appointments.Appointment?, selection: windows.foundation.Rect): String {
            val operation = memScoped {
                val s1 = allocArray<LongVar>(2)
                selection.write(s1)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAppointmentManagerStatics_6(factory("Windows.ApplicationModel.Appointments.AppointmentManager", guidOf(0x3a30fa01u, 0x5c40u, 0x499du, 0xb33fa43050f74fc4uL)), appointment?.ptr, byValue(s1, 16L), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    takeHstring(out.value)
                }
            }
        }
    
        suspend fun showAddAppointmentAsync(appointment: windows.applicationmodel.appointments.Appointment?, selection: windows.foundation.Rect, preferredPlacement: Int): String {
            val operation = memScoped {
                val s1 = allocArray<LongVar>(2)
                selection.write(s1)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAppointmentManagerStatics_7(factory("Windows.ApplicationModel.Appointments.AppointmentManager", guidOf(0x3a30fa01u, 0x5c40u, 0x499du, 0xb33fa43050f74fc4uL)), appointment?.ptr, byValue(s1, 16L), preferredPlacement, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    takeHstring(out.value)
                }
            }
        }
    
        suspend fun showReplaceAppointmentAsync(appointmentId: String, appointment: windows.applicationmodel.appointments.Appointment?, selection: windows.foundation.Rect): String {
            val operation = memScoped {
                val h0 = hstringOf(appointmentId)
                val s2 = allocArray<LongVar>(2)
                selection.write(s2)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAppointmentManagerStatics_8(factory("Windows.ApplicationModel.Appointments.AppointmentManager", guidOf(0x3a30fa01u, 0x5c40u, 0x499du, 0xb33fa43050f74fc4uL)), h0, appointment?.ptr, byValue(s2, 16L), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    takeHstring(out.value)
                }
            }
        }
    
        suspend fun showReplaceAppointmentAsync(appointmentId: String, appointment: windows.applicationmodel.appointments.Appointment?, selection: windows.foundation.Rect, preferredPlacement: Int): String {
            val operation = memScoped {
                val h0 = hstringOf(appointmentId)
                val s2 = allocArray<LongVar>(2)
                selection.write(s2)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAppointmentManagerStatics_9(factory("Windows.ApplicationModel.Appointments.AppointmentManager", guidOf(0x3a30fa01u, 0x5c40u, 0x499du, 0xb33fa43050f74fc4uL)), h0, appointment?.ptr, byValue(s2, 16L), preferredPlacement, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    takeHstring(out.value)
                }
            }
        }
    
        suspend fun showReplaceAppointmentAsync(appointmentId: String, appointment: windows.applicationmodel.appointments.Appointment?, selection: windows.foundation.Rect, preferredPlacement: Int, instanceStartDate: windows.foundation.DateTime): String {
            val operation = memScoped {
                val h0 = hstringOf(appointmentId)
                val s2 = allocArray<LongVar>(2)
                selection.write(s2)
                val s4 = allocArray<LongVar>(1)
                instanceStartDate.write(s4)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAppointmentManagerStatics_10(factory("Windows.ApplicationModel.Appointments.AppointmentManager", guidOf(0x3a30fa01u, 0x5c40u, 0x499du, 0xb33fa43050f74fc4uL)), h0, appointment?.ptr, byValue(s2, 16L), preferredPlacement, byValue(s4, 8L), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    takeHstring(out.value)
                }
            }
        }
    
        suspend fun showRemoveAppointmentAsync(appointmentId: String, selection: windows.foundation.Rect): Boolean {
            val operation = memScoped {
                val h0 = hstringOf(appointmentId)
                val s1 = allocArray<LongVar>(2)
                selection.write(s1)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAppointmentManagerStatics_11(factory("Windows.ApplicationModel.Appointments.AppointmentManager", guidOf(0x3a30fa01u, 0x5c40u, 0x499du, 0xb33fa43050f74fc4uL)), h0, byValue(s1, 16L), out.ptr))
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
    
        suspend fun showRemoveAppointmentAsync(appointmentId: String, selection: windows.foundation.Rect, preferredPlacement: Int): Boolean {
            val operation = memScoped {
                val h0 = hstringOf(appointmentId)
                val s1 = allocArray<LongVar>(2)
                selection.write(s1)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAppointmentManagerStatics_12(factory("Windows.ApplicationModel.Appointments.AppointmentManager", guidOf(0x3a30fa01u, 0x5c40u, 0x499du, 0xb33fa43050f74fc4uL)), h0, byValue(s1, 16L), preferredPlacement, out.ptr))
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
    
        suspend fun showRemoveAppointmentAsync(appointmentId: String, selection: windows.foundation.Rect, preferredPlacement: Int, instanceStartDate: windows.foundation.DateTime): Boolean {
            val operation = memScoped {
                val h0 = hstringOf(appointmentId)
                val s1 = allocArray<LongVar>(2)
                selection.write(s1)
                val s3 = allocArray<LongVar>(1)
                instanceStartDate.write(s3)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAppointmentManagerStatics_13(factory("Windows.ApplicationModel.Appointments.AppointmentManager", guidOf(0x3a30fa01u, 0x5c40u, 0x499du, 0xb33fa43050f74fc4uL)), h0, byValue(s1, 16L), preferredPlacement, byValue(s3, 8L), out.ptr))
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
    
        suspend fun showTimeFrameAsync(timeToShow: windows.foundation.DateTime, duration: windows.foundation.TimeSpan): Unit {
            val operation = memScoped {
                val s0 = allocArray<LongVar>(1)
                timeToShow.write(s0)
                val s1 = allocArray<LongVar>(1)
                duration.write(s1)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAppointmentManagerStatics_14(factory("Windows.ApplicationModel.Appointments.AppointmentManager", guidOf(0x3a30fa01u, 0x5c40u, 0x499du, 0xb33fa43050f74fc4uL)), byValue(s0, 8L), byValue(s1, 8L), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
    }
}

private fun abiIAppointmentManagerForUser_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIAppointmentManagerForUser_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiIAppointmentManagerForUser_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIAppointmentManagerForUser_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long, a3: Int, a4: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3, address(a4))

private fun abiIAppointmentManagerForUser_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long, a3: Int, a4: Long, a5: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3, a4, address(a5))

private fun abiIAppointmentManagerForUser_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIAppointmentManagerForUser_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiIAppointmentManagerForUser_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int, a3: Long, a4: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, address(a4))

private fun abiIAppointmentManagerForUser_14(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIAppointmentManagerForUser_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppointmentManagerForUser_16(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIAppointmentManagerForUser_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppointmentManagerForUser_18(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAppointmentManagerForUser_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentManagerForUser(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun showAddAppointmentAsync(appointment: windows.applicationmodel.appointments.Appointment?, selection: windows.foundation.Rect): String {
        val operation = memScoped {
            val s1 = allocArray<LongVar>(2)
            selection.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentManagerForUser_6(ptr, appointment?.ptr, byValue(s1, 16L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    suspend fun showAddAppointmentAsync(appointment: windows.applicationmodel.appointments.Appointment?, selection: windows.foundation.Rect, preferredPlacement: Int): String {
        val operation = memScoped {
            val s1 = allocArray<LongVar>(2)
            selection.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentManagerForUser_7(ptr, appointment?.ptr, byValue(s1, 16L), preferredPlacement, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    suspend fun showReplaceAppointmentAsync(appointmentId: String, appointment: windows.applicationmodel.appointments.Appointment?, selection: windows.foundation.Rect): String {
        val operation = memScoped {
            val h0 = hstringOf(appointmentId)
            val s2 = allocArray<LongVar>(2)
            selection.write(s2)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentManagerForUser_8(ptr, h0, appointment?.ptr, byValue(s2, 16L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    suspend fun showReplaceAppointmentAsync(appointmentId: String, appointment: windows.applicationmodel.appointments.Appointment?, selection: windows.foundation.Rect, preferredPlacement: Int): String {
        val operation = memScoped {
            val h0 = hstringOf(appointmentId)
            val s2 = allocArray<LongVar>(2)
            selection.write(s2)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentManagerForUser_9(ptr, h0, appointment?.ptr, byValue(s2, 16L), preferredPlacement, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    suspend fun showReplaceAppointmentAsync(appointmentId: String, appointment: windows.applicationmodel.appointments.Appointment?, selection: windows.foundation.Rect, preferredPlacement: Int, instanceStartDate: windows.foundation.DateTime): String {
        val operation = memScoped {
            val h0 = hstringOf(appointmentId)
            val s2 = allocArray<LongVar>(2)
            selection.write(s2)
            val s4 = allocArray<LongVar>(1)
            instanceStartDate.write(s4)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentManagerForUser_10(ptr, h0, appointment?.ptr, byValue(s2, 16L), preferredPlacement, byValue(s4, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    suspend fun showRemoveAppointmentAsync(appointmentId: String, selection: windows.foundation.Rect): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(appointmentId)
            val s1 = allocArray<LongVar>(2)
            selection.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentManagerForUser_11(ptr, h0, byValue(s1, 16L), out.ptr))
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
    suspend fun showRemoveAppointmentAsync(appointmentId: String, selection: windows.foundation.Rect, preferredPlacement: Int): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(appointmentId)
            val s1 = allocArray<LongVar>(2)
            selection.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentManagerForUser_12(ptr, h0, byValue(s1, 16L), preferredPlacement, out.ptr))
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
    suspend fun showRemoveAppointmentAsync(appointmentId: String, selection: windows.foundation.Rect, preferredPlacement: Int, instanceStartDate: windows.foundation.DateTime): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(appointmentId)
            val s1 = allocArray<LongVar>(2)
            selection.write(s1)
            val s3 = allocArray<LongVar>(1)
            instanceStartDate.write(s3)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentManagerForUser_13(ptr, h0, byValue(s1, 16L), preferredPlacement, byValue(s3, 8L), out.ptr))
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
    suspend fun showTimeFrameAsync(timeToShow: windows.foundation.DateTime, duration: windows.foundation.TimeSpan): Unit {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(1)
            timeToShow.write(s0)
            val s1 = allocArray<LongVar>(1)
            duration.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentManagerForUser_14(ptr, byValue(s0, 8L), byValue(s1, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun showAppointmentDetailsAsync(appointmentId: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(appointmentId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentManagerForUser_15(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun showAppointmentDetailsAsync(appointmentId: String, instanceStartDate: windows.foundation.DateTime): Unit {
        val operation = memScoped {
            val h0 = hstringOf(appointmentId)
            val s1 = allocArray<LongVar>(1)
            instanceStartDate.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentManagerForUser_16(ptr, h0, byValue(s1, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun showEditNewAppointmentAsync(appointment: windows.applicationmodel.appointments.Appointment?): String {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentManagerForUser_17(ptr, appointment?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    suspend fun requestStoreAsync(options: Int): windows.applicationmodel.appointments.AppointmentStore? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentManagerForUser_18(ptr, options, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xbccf6d2au, 0xab72u, 0x5f23u, 0xb7d54c2c9bd45b79uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.appointments.AppointmentStore(it) }
            }
        }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentManagerForUser_19(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70261423u, 0x73ccu, 0x4660u, 0xb318b01365302a03uL)
    }
}

class AppointmentOrganizer(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Appointments.AppointmentOrganizer"))
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentParticipant_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppointmentParticipant_7(ptr, h0))
        }
    var address: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentParticipant_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppointmentParticipant_9(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x615e2902u, 0x9718u, 0x467bu, 0x83fbb293a19121deuL)
    }
}

object AppointmentParticipantResponse {
    const val None: Int = 0
    const val Tentative: Int = 1
    const val Accepted: Int = 2
    const val Declined: Int = 3
    const val Unknown: Int = 4
}

object AppointmentParticipantRole {
    const val RequiredAttendee: Int = 0
    const val OptionalAttendee: Int = 1
    const val Resource: Int = 2
}

private fun abiIAppointmentPropertiesStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentPropertiesStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentPropertiesStatics2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentPropertiesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentPropertiesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentPropertiesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentPropertiesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentPropertiesStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentPropertiesStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentPropertiesStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentPropertiesStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentPropertiesStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentPropertiesStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentPropertiesStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentPropertiesStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentPropertiesStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentPropertiesStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentPropertiesStatics_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentPropertiesStatics_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentPropertiesStatics_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentPropertiesStatics_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentPropertiesStatics_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentPropertiesStatics_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentPropertiesStatics_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentPropertiesStatics_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_703(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_704(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.appointments.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_707(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_708(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_709(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_710(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_711(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_712(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_713(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIAppointmentPropertiesStatics_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentProperties(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val changeNumber: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentPropertiesStatics2_6(factory("Windows.ApplicationModel.Appointments.AppointmentProperties", guidOf(0xdffc434bu, 0xb017u, 0x45ddu, 0x8af5d163d10801bbuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val remoteChangeNumber: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentPropertiesStatics2_7(factory("Windows.ApplicationModel.Appointments.AppointmentProperties", guidOf(0xdffc434bu, 0xb017u, 0x45ddu, 0x8af5d163d10801bbuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val detailsKind: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentPropertiesStatics2_8(factory("Windows.ApplicationModel.Appointments.AppointmentProperties", guidOf(0xdffc434bu, 0xb017u, 0x45ddu, 0x8af5d163d10801bbuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val subject: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentPropertiesStatics_6(factory("Windows.ApplicationModel.Appointments.AppointmentProperties", guidOf(0x25141fe9u, 0x68aeu, 0x3aaeu, 0x855fbc4441caa234uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val location: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentPropertiesStatics_7(factory("Windows.ApplicationModel.Appointments.AppointmentProperties", guidOf(0x25141fe9u, 0x68aeu, 0x3aaeu, 0x855fbc4441caa234uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val startTime: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentPropertiesStatics_8(factory("Windows.ApplicationModel.Appointments.AppointmentProperties", guidOf(0x25141fe9u, 0x68aeu, 0x3aaeu, 0x855fbc4441caa234uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val duration: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentPropertiesStatics_9(factory("Windows.ApplicationModel.Appointments.AppointmentProperties", guidOf(0x25141fe9u, 0x68aeu, 0x3aaeu, 0x855fbc4441caa234uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val reminder: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentPropertiesStatics_10(factory("Windows.ApplicationModel.Appointments.AppointmentProperties", guidOf(0x25141fe9u, 0x68aeu, 0x3aaeu, 0x855fbc4441caa234uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val busyStatus: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentPropertiesStatics_11(factory("Windows.ApplicationModel.Appointments.AppointmentProperties", guidOf(0x25141fe9u, 0x68aeu, 0x3aaeu, 0x855fbc4441caa234uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sensitivity: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentPropertiesStatics_12(factory("Windows.ApplicationModel.Appointments.AppointmentProperties", guidOf(0x25141fe9u, 0x68aeu, 0x3aaeu, 0x855fbc4441caa234uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val originalStartTime: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentPropertiesStatics_13(factory("Windows.ApplicationModel.Appointments.AppointmentProperties", guidOf(0x25141fe9u, 0x68aeu, 0x3aaeu, 0x855fbc4441caa234uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val isResponseRequested: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentPropertiesStatics_14(factory("Windows.ApplicationModel.Appointments.AppointmentProperties", guidOf(0x25141fe9u, 0x68aeu, 0x3aaeu, 0x855fbc4441caa234uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val allowNewTimeProposal: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentPropertiesStatics_15(factory("Windows.ApplicationModel.Appointments.AppointmentProperties", guidOf(0x25141fe9u, 0x68aeu, 0x3aaeu, 0x855fbc4441caa234uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val allDay: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentPropertiesStatics_16(factory("Windows.ApplicationModel.Appointments.AppointmentProperties", guidOf(0x25141fe9u, 0x68aeu, 0x3aaeu, 0x855fbc4441caa234uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val details: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentPropertiesStatics_17(factory("Windows.ApplicationModel.Appointments.AppointmentProperties", guidOf(0x25141fe9u, 0x68aeu, 0x3aaeu, 0x855fbc4441caa234uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val onlineMeetingLink: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentPropertiesStatics_18(factory("Windows.ApplicationModel.Appointments.AppointmentProperties", guidOf(0x25141fe9u, 0x68aeu, 0x3aaeu, 0x855fbc4441caa234uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val replyTime: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentPropertiesStatics_19(factory("Windows.ApplicationModel.Appointments.AppointmentProperties", guidOf(0x25141fe9u, 0x68aeu, 0x3aaeu, 0x855fbc4441caa234uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val organizer: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentPropertiesStatics_20(factory("Windows.ApplicationModel.Appointments.AppointmentProperties", guidOf(0x25141fe9u, 0x68aeu, 0x3aaeu, 0x855fbc4441caa234uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val userResponse: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentPropertiesStatics_21(factory("Windows.ApplicationModel.Appointments.AppointmentProperties", guidOf(0x25141fe9u, 0x68aeu, 0x3aaeu, 0x855fbc4441caa234uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val hasInvitees: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentPropertiesStatics_22(factory("Windows.ApplicationModel.Appointments.AppointmentProperties", guidOf(0x25141fe9u, 0x68aeu, 0x3aaeu, 0x855fbc4441caa234uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val isCanceledMeeting: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentPropertiesStatics_23(factory("Windows.ApplicationModel.Appointments.AppointmentProperties", guidOf(0x25141fe9u, 0x68aeu, 0x3aaeu, 0x855fbc4441caa234uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val isOrganizedByUser: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentPropertiesStatics_24(factory("Windows.ApplicationModel.Appointments.AppointmentProperties", guidOf(0x25141fe9u, 0x68aeu, 0x3aaeu, 0x855fbc4441caa234uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val recurrence: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentPropertiesStatics_25(factory("Windows.ApplicationModel.Appointments.AppointmentProperties", guidOf(0x25141fe9u, 0x68aeu, 0x3aaeu, 0x855fbc4441caa234uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val uri: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentPropertiesStatics_26(factory("Windows.ApplicationModel.Appointments.AppointmentProperties", guidOf(0x25141fe9u, 0x68aeu, 0x3aaeu, 0x855fbc4441caa234uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val invitees: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentPropertiesStatics_27(factory("Windows.ApplicationModel.Appointments.AppointmentProperties", guidOf(0x25141fe9u, 0x68aeu, 0x3aaeu, 0x855fbc4441caa234uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val defaultProperties: windows.applicationmodel.appointments.IVector_String? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentPropertiesStatics_28(factory("Windows.ApplicationModel.Appointments.AppointmentProperties", guidOf(0x25141fe9u, 0x68aeu, 0x3aaeu, 0x855fbc4441caa234uL)), out.ptr))
            out.value?.let { windows.applicationmodel.appointments.IVector_String(it) }
        }
    
    }
}

private fun abiIAppointmentRecurrence_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentRecurrence_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

val IID_IReference_UInt32: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)

class IReference_UInt32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIReference_1_6_698(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)
    }
}

private fun abiIAppointmentRecurrence_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentRecurrence_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentRecurrence_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentRecurrence_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentRecurrence_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentRecurrence_13(self: COpaquePointer?, a0: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppointmentRecurrence_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentRecurrence_15(self: COpaquePointer?, a0: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppointmentRecurrence_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentRecurrence_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppointmentRecurrence_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentRecurrence_19(self: COpaquePointer?, a0: UInt): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppointmentRecurrence_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentRecurrence_21(self: COpaquePointer?, a0: UInt): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppointmentRecurrence2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentRecurrence2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentRecurrence2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentRecurrence3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentRecurrence(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Appointments.AppointmentRecurrence"))
    var unit: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppointmentRecurrence_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppointmentRecurrence_7(ptr, value))
        }
    var occurrences: windows.applicationmodel.appointments.IReference_UInt32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentRecurrence_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.IReference_UInt32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)) }
            checkHresult(abiIAppointmentRecurrence_9(ptr, q0))
        }
    var until: windows.applicationmodel.appointments.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentRecurrence_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIAppointmentRecurrence_11(ptr, q0))
        }
    var interval: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppointmentRecurrence_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppointmentRecurrence_13(ptr, value))
        }
    var daysOfWeek: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppointmentRecurrence_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppointmentRecurrence_15(ptr, value))
        }
    var weekOfMonth: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppointmentRecurrence_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppointmentRecurrence_17(ptr, value))
        }
    var month: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppointmentRecurrence_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppointmentRecurrence_19(ptr, value))
        }
    var day: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppointmentRecurrence_20(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppointmentRecurrence_21(ptr, value))
        }
    val recurrenceType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppointmentRecurrence2_6(query(this@AppointmentRecurrence.ptr, guidOf(0x3df3a2e0u, 0x5a7u, 0x4f50u, 0x9f86b03f9436254duL)), out.ptr))
        out.value
    }
    var timeZone: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentRecurrence2_7(query(this@AppointmentRecurrence.ptr, guidOf(0x3df3a2e0u, 0x5a7u, 0x4f50u, 0x9f86b03f9436254duL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppointmentRecurrence2_8(query(this@AppointmentRecurrence.ptr, guidOf(0x3df3a2e0u, 0x5a7u, 0x4f50u, 0x9f86b03f9436254duL)), h0))
        }
    val calendarIdentifier: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentRecurrence3_6(query(this@AppointmentRecurrence.ptr, guidOf(0x89ff96d9u, 0xda4du, 0x4a17u, 0x8dd21cebc2b5ff9duL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd87b3e83u, 0x15a6u, 0x487bu, 0xb9590c361e60e954uL)
    }
}

object AppointmentRecurrenceUnit {
    const val Daily: Int = 0
    const val Weekly: Int = 1
    const val Monthly: Int = 2
    const val MonthlyOnDay: Int = 3
    const val Yearly: Int = 4
    const val YearlyOnDay: Int = 5
}

object AppointmentSensitivity {
    const val Public: Int = 0
    const val Private: Int = 1
}

private fun abiIAppointmentStore_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_AppointmentCalendar: CValue<GUID> get() = guidOf(0x6bb17a95u, 0x918eu, 0x5ad0u, 0xbbc2bcc5fa1ff936uL)

private fun abiIAppointmentStore_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppointmentStore_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppointmentStore_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppointmentStore_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

val IID_IAsyncOperation_IVectorView_AppointmentCalendar: CValue<GUID> get() = guidOf(0xd26021acu, 0x99b4u, 0x5c40u, 0xb0d2d6835d2e9202uL)

private fun abiIAppointmentStore_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_AppointmentCalendar(ptr: COpaquePointer) : ComVector<windows.applicationmodel.appointments.AppointmentCalendar?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.appointments.AppointmentCalendar? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_705(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.AppointmentCalendar(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_706(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x774512d3u, 0xa564u, 0x5f8du, 0xb1043ec8f2a1104fuL)
    }
}

private fun abiIAppointmentStore_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIAppointmentStore_13(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIAppointmentStore_14(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

val IID_IAsyncOperation_AppointmentConflictResult: CValue<GUID> get() = guidOf(0xb376080fu, 0xe5b2u, 0x5ae2u, 0x990186cf77ba5d00uL)

private fun abiIAppointmentStore_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppointmentStore_16(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIAppointmentStore_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAppointmentStore_18(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIAppointmentStore_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long, a3: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIAppointmentStore_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long, a3: Int, a4: Long, a5: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3, a4, address(a5))

private fun abiIAppointmentStore_21(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIAppointmentStore_22(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int, a3: Long, a4: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, address(a4))

private fun abiIAppointmentStore_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppointmentStore_24(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIAppointmentStore_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_IVectorView_String: CValue<GUID> get() = guidOf(0x2f92b529u, 0x119bu, 0x575au, 0xa4193904b4e41af2uL)

private fun abiIAppointmentStore_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppointmentStore2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAppointmentStore3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class AppointmentStore(ptr: COpaquePointer) : Inspectable(ptr) {
    val changeTracker: windows.applicationmodel.appointments.AppointmentStoreChangeTracker? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentStore_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.AppointmentStoreChangeTracker(it) }
    }
    suspend fun createAppointmentCalendarAsync(name: String): windows.applicationmodel.appointments.AppointmentCalendar? {
        val operation = memScoped {
            val h0 = hstringOf(name)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentStore_7(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6d9cb651u, 0x5af6u, 0x51b0u, 0x9cd345dd51f17949uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.appointments.AppointmentCalendar(it) }
            }
        }
    }
    suspend fun getAppointmentCalendarAsync(calendarId: String): windows.applicationmodel.appointments.AppointmentCalendar? {
        val operation = memScoped {
            val h0 = hstringOf(calendarId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentStore_8(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6d9cb651u, 0x5af6u, 0x51b0u, 0x9cd345dd51f17949uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.appointments.AppointmentCalendar(it) }
            }
        }
    }
    suspend fun getAppointmentAsync(localId: String): windows.applicationmodel.appointments.Appointment? {
        val operation = memScoped {
            val h0 = hstringOf(localId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentStore_9(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb640ed04u, 0x9331u, 0x5b28u, 0x92470146bcf5b72auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.appointments.Appointment(it) }
            }
        }
    }
    suspend fun getAppointmentInstanceAsync(localId: String, instanceStartTime: windows.foundation.DateTime): windows.applicationmodel.appointments.Appointment? {
        val operation = memScoped {
            val h0 = hstringOf(localId)
            val s1 = allocArray<LongVar>(1)
            instanceStartTime.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentStore_10(ptr, h0, byValue(s1, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb640ed04u, 0x9331u, 0x5b28u, 0x92470146bcf5b72auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.appointments.Appointment(it) }
            }
        }
    }
    suspend fun findAppointmentCalendarsAsync(): windows.applicationmodel.appointments.IVectorView_AppointmentCalendar? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentStore_11(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf478469bu, 0x9777u, 0x553du, 0xbeab1bb5eee1ca8buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.appointments.IVectorView_AppointmentCalendar(it) }
            }
        }
    }
    suspend fun findAppointmentCalendarsAsync(options: UInt): windows.applicationmodel.appointments.IVectorView_AppointmentCalendar? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentStore_12(ptr, options, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf478469bu, 0x9777u, 0x553du, 0xbeab1bb5eee1ca8buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.appointments.IVectorView_AppointmentCalendar(it) }
            }
        }
    }
    suspend fun findAppointmentsAsync(rangeStart: windows.foundation.DateTime, rangeLength: windows.foundation.TimeSpan): windows.applicationmodel.appointments.IVectorView_Appointment? {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(1)
            rangeStart.write(s0)
            val s1 = allocArray<LongVar>(1)
            rangeLength.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentStore_13(ptr, byValue(s0, 8L), byValue(s1, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf626345fu, 0x7bfcu, 0x5418u, 0x9f47f1d86306e06buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.appointments.IVectorView_Appointment(it) }
            }
        }
    }
    suspend fun findAppointmentsAsync(rangeStart: windows.foundation.DateTime, rangeLength: windows.foundation.TimeSpan, options: windows.applicationmodel.appointments.FindAppointmentsOptions?): windows.applicationmodel.appointments.IVectorView_Appointment? {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(1)
            rangeStart.write(s0)
            val s1 = allocArray<LongVar>(1)
            rangeLength.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentStore_14(ptr, byValue(s0, 8L), byValue(s1, 8L), options?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf626345fu, 0x7bfcu, 0x5418u, 0x9f47f1d86306e06buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.appointments.IVectorView_Appointment(it) }
            }
        }
    }
    suspend fun findConflictAsync(appointment: windows.applicationmodel.appointments.Appointment?): windows.applicationmodel.appointments.AppointmentConflictResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentStore_15(ptr, appointment?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x82fb40feu, 0x5b1u, 0x523cu, 0x9b53b3dd759c9f75uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.appointments.AppointmentConflictResult(it) }
            }
        }
    }
    suspend fun findConflictAsync(appointment: windows.applicationmodel.appointments.Appointment?, instanceStartTime: windows.foundation.DateTime): windows.applicationmodel.appointments.AppointmentConflictResult? {
        val operation = memScoped {
            val s1 = allocArray<LongVar>(1)
            instanceStartTime.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentStore_16(ptr, appointment?.ptr, byValue(s1, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x82fb40feu, 0x5b1u, 0x523cu, 0x9b53b3dd759c9f75uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.appointments.AppointmentConflictResult(it) }
            }
        }
    }
    suspend fun moveAppointmentAsync(appointment: windows.applicationmodel.appointments.Appointment?, destinationCalendar: windows.applicationmodel.appointments.AppointmentCalendar?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentStore_17(ptr, appointment?.ptr, destinationCalendar?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun showAddAppointmentAsync(appointment: windows.applicationmodel.appointments.Appointment?, selection: windows.foundation.Rect): String {
        val operation = memScoped {
            val s1 = allocArray<LongVar>(2)
            selection.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentStore_18(ptr, appointment?.ptr, byValue(s1, 16L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    suspend fun showReplaceAppointmentAsync(localId: String, appointment: windows.applicationmodel.appointments.Appointment?, selection: windows.foundation.Rect): String {
        val operation = memScoped {
            val h0 = hstringOf(localId)
            val s2 = allocArray<LongVar>(2)
            selection.write(s2)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentStore_19(ptr, h0, appointment?.ptr, byValue(s2, 16L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    suspend fun showReplaceAppointmentAsync(localId: String, appointment: windows.applicationmodel.appointments.Appointment?, selection: windows.foundation.Rect, preferredPlacement: Int, instanceStartDate: windows.foundation.DateTime): String {
        val operation = memScoped {
            val h0 = hstringOf(localId)
            val s2 = allocArray<LongVar>(2)
            selection.write(s2)
            val s4 = allocArray<LongVar>(1)
            instanceStartDate.write(s4)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentStore_20(ptr, h0, appointment?.ptr, byValue(s2, 16L), preferredPlacement, byValue(s4, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    suspend fun showRemoveAppointmentAsync(localId: String, selection: windows.foundation.Rect): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(localId)
            val s1 = allocArray<LongVar>(2)
            selection.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentStore_21(ptr, h0, byValue(s1, 16L), out.ptr))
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
    suspend fun showRemoveAppointmentAsync(localId: String, selection: windows.foundation.Rect, preferredPlacement: Int, instanceStartDate: windows.foundation.DateTime): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(localId)
            val s1 = allocArray<LongVar>(2)
            selection.write(s1)
            val s3 = allocArray<LongVar>(1)
            instanceStartDate.write(s3)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentStore_22(ptr, h0, byValue(s1, 16L), preferredPlacement, byValue(s3, 8L), out.ptr))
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
    suspend fun showAppointmentDetailsAsync(localId: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(localId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentStore_23(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun showAppointmentDetailsAsync(localId: String, instanceStartDate: windows.foundation.DateTime): Unit {
        val operation = memScoped {
            val h0 = hstringOf(localId)
            val s1 = allocArray<LongVar>(1)
            instanceStartDate.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentStore_24(ptr, h0, byValue(s1, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun showEditNewAppointmentAsync(appointment: windows.applicationmodel.appointments.Appointment?): String {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentStore_25(ptr, appointment?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    suspend fun findLocalIdsFromRoamingIdAsync(roamingId: String): windows.applicationmodel.appointments.IVectorView_String? {
        val operation = memScoped {
            val h0 = hstringOf(roamingId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentStore_26(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7c7899beu, 0x5f2eu, 0x5bf3u, 0xade5ad98b772c7cduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.appointments.IVectorView_String(it) }
            }
        }
    }
    fun onStoreChanged(handler: (windows.applicationmodel.appointments.AppointmentStore?, windows.applicationmodel.appointments.AppointmentStoreChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@AppointmentStore.ptr, guidOf(0x25c48c20u, 0x1c41u, 0x424fu, 0x808467c1cfe0a854uL)), 6, 7, delegate2(guidOf(0x9e628351u, 0xc639u, 0x5cefu, 0xab1d8beae9d75d52uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.appointments.AppointmentStore(it) }
            val p1 = lent(a1) { windows.applicationmodel.appointments.AppointmentStoreChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun createAppointmentCalendarAsync(name: String, userDataAccountId: String): windows.applicationmodel.appointments.AppointmentCalendar? {
        val operation = memScoped {
            val h0 = hstringOf(name)
            val h1 = hstringOf(userDataAccountId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentStore2_8(query(this@AppointmentStore.ptr, guidOf(0x25c48c20u, 0x1c41u, 0x424fu, 0x808467c1cfe0a854uL)), h0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6d9cb651u, 0x5af6u, 0x51b0u, 0x9cd345dd51f17949uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.appointments.AppointmentCalendar(it) }
            }
        }
    }
    fun getChangeTracker(identity: String): windows.applicationmodel.appointments.AppointmentStoreChangeTracker? = memScoped {
        val h0 = hstringOf(identity)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentStore3_6(query(this@AppointmentStore.ptr, guidOf(0x4251940bu, 0xb078u, 0x470au, 0x9a40c2e01761f72fuL)), h0, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.AppointmentStoreChangeTracker(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa461918cu, 0x7a47u, 0x4d96u, 0x96c915cd8a05a735uL)
    }
}

object AppointmentStoreAccessType {
    const val AppCalendarsReadWrite: Int = 0
    const val AllCalendarsReadOnly: Int = 1
    const val AllCalendarsReadWrite: Int = 2
}

private fun abiIAppointmentStoreChange_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentStoreChange_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentStoreChange2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentStoreChange(ptr: COpaquePointer) : Inspectable(ptr) {
    val appointment: windows.applicationmodel.appointments.Appointment? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentStoreChange_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.Appointment(it) }
    }
    val changeType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppointmentStoreChange_7(ptr, out.ptr))
        out.value
    }
    val appointmentCalendar: windows.applicationmodel.appointments.AppointmentCalendar? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentStoreChange2_6(query(this@AppointmentStoreChange.ptr, guidOf(0xb37d0dceu, 0x5211u, 0x4402u, 0xa608a96fe70b8ee2uL)), out.ptr))
        out.value?.let { windows.applicationmodel.appointments.AppointmentCalendar(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5a6e035u, 0xa33u, 0x3654u, 0x8463b543e90c3b79uL)
    }
}

val IID_IAsyncOperation_IVectorView_AppointmentStoreChange: CValue<GUID> get() = guidOf(0xd54944b9u, 0xb72eu, 0x50bcu, 0xa64a19396e0d1bccuL)

private fun abiIAppointmentStoreChangeReader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_AppointmentStoreChange(ptr: COpaquePointer) : ComVector<windows.applicationmodel.appointments.AppointmentStoreChange?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.appointments.AppointmentStoreChange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_705(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.AppointmentStoreChange(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_706(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f9dd4e5u, 0xc3aeu, 0x5269u, 0xaff5fe35cd50c3bbuL)
    }
}

private fun abiIAppointmentStoreChangeReader_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAppointmentStoreChangeReader_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentStoreChangeReader(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun readBatchAsync(): windows.applicationmodel.appointments.IVectorView_AppointmentStoreChange? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentStoreChangeReader_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3fe84fc8u, 0xda80u, 0x5fabu, 0x8b463720f7646345uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.appointments.IVectorView_AppointmentStoreChange(it) }
            }
        }
    }
    fun acceptChanges(): Unit = memScoped {
        checkHresult(abiIAppointmentStoreChangeReader_7(ptr))
        Unit
    }
    fun acceptChangesThrough(lastChangeToAccept: windows.applicationmodel.appointments.AppointmentStoreChange?): Unit = memScoped {
        checkHresult(abiIAppointmentStoreChangeReader_8(ptr, lastChangeToAccept?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8b2409f1u, 0x65f3u, 0x42a0u, 0x961d4c209bf30370uL)
    }
}

private fun abiIAppointmentStoreChangeTracker_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentStoreChangeTracker_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAppointmentStoreChangeTracker_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAppointmentStoreChangeTracker2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentStoreChangeTracker(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getChangeReader(): windows.applicationmodel.appointments.AppointmentStoreChangeReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentStoreChangeTracker_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.AppointmentStoreChangeReader(it) }
    }
    fun enable(): Unit = memScoped {
        checkHresult(abiIAppointmentStoreChangeTracker_7(ptr))
        Unit
    }
    fun reset(): Unit = memScoped {
        checkHresult(abiIAppointmentStoreChangeTracker_8(ptr))
        Unit
    }
    val isTracking: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppointmentStoreChangeTracker2_6(query(this@AppointmentStoreChangeTracker.ptr, guidOf(0xb66aaf45u, 0x9542u, 0x4cf7u, 0x8550eb370e0c08d3uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b25f4b1u, 0x8eceu, 0x4f17u, 0x93c8e6412458fd5cuL)
    }
}

object AppointmentStoreChangeType {
    const val AppointmentCreated: Int = 0
    const val AppointmentModified: Int = 1
    const val AppointmentDeleted: Int = 2
    const val ChangeTrackingLost: Int = 3
    const val CalendarCreated: Int = 4
    const val CalendarModified: Int = 5
    const val CalendarDeleted: Int = 6
}

private fun abiIAppointmentStoreChangedDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class AppointmentStoreChangedDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiIAppointmentStoreChangedDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4cb82026u, 0xfedbu, 0x4bc3u, 0x966295a9befdf4dfuL)
    }
}

private fun abiIAppointmentStoreChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentStoreChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.applicationmodel.appointments.AppointmentStoreChangedDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentStoreChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.AppointmentStoreChangedDeferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2285f8b9u, 0x791u, 0x417eu, 0xbfeacc6d41636c8cuL)
    }
}

class AppointmentStoreNotificationTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b33cb11u, 0xc301u, 0x421eu, 0xafef047ecfa76adbuL)
    }
}

object AppointmentSummaryCardView {
    const val System: Int = 0
    const val App: Int = 1
}

object AppointmentWeekOfMonth {
    const val First: Int = 0
    const val Second: Int = 1
    const val Third: Int = 2
    const val Fourth: Int = 3
    const val Last: Int = 4
}

object FindAppointmentCalendarsOptions {
    const val None: Int = 0
    const val IncludeHidden: Int = 1
}

private fun abiIFindAppointmentsOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFindAppointmentsOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFindAppointmentsOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFindAppointmentsOptions_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFindAppointmentsOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFindAppointmentsOptions_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class FindAppointmentsOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Appointments.FindAppointmentsOptions"))
    val calendarIds: windows.applicationmodel.appointments.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFindAppointmentsOptions_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.IVector_String(it) }
    }
    val fetchProperties: windows.applicationmodel.appointments.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFindAppointmentsOptions_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.IVector_String(it) }
    }
    var includeHidden: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFindAppointmentsOptions_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIFindAppointmentsOptions_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var maxCount: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIFindAppointmentsOptions_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFindAppointmentsOptions_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55f7dc55u, 0x9942u, 0x3086u, 0x82b52cb29f64d5f5uL)
    }
}

class IAppointmentParticipant(ptr: COpaquePointer) : Inspectable(ptr) {
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentParticipant_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppointmentParticipant_7(ptr, h0))
        }
    var address: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentParticipant_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppointmentParticipant_9(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x615e2902u, 0x9718u, 0x467bu, 0x83fbb293a19121deuL)
    }
}

object RecurrenceType {
    const val Master: Int = 0
    const val Instance: Int = 1
    const val ExceptionInstance: Int = 2
}

