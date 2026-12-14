@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.appointments.appointmentsprovider

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAddAppointmentOperation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAddAppointmentOperation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAddAppointmentOperation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAddAppointmentOperation_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAddAppointmentOperation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAddAppointmentOperation_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class AddAppointmentOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val appointmentInformation: windows.applicationmodel.appointments.Appointment? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAddAppointmentOperation_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.Appointment(it) }
    }
    val sourcePackageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAddAppointmentOperation_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun reportCompleted(itemId: String): Unit = memScoped {
        val h0 = hstringOf(itemId)
        checkHresult(abiIAddAppointmentOperation_8(ptr, h0))
        Unit
    }
    fun reportCanceled(): Unit = memScoped {
        checkHresult(abiIAddAppointmentOperation_9(ptr))
        Unit
    }
    fun reportError(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIAddAppointmentOperation_10(ptr, h0))
        Unit
    }
    fun dismissUI(): Unit = memScoped {
        checkHresult(abiIAddAppointmentOperation_11(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec4a9af3u, 0x620du, 0x4c69u, 0xadd79794e918081fuL)
    }
}

private fun abiIAppointmentsProviderLaunchActionVerbsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentsProviderLaunchActionVerbsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentsProviderLaunchActionVerbsStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentsProviderLaunchActionVerbsStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentsProviderLaunchActionVerbsStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentsProviderLaunchActionVerbs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val addAppointment: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentsProviderLaunchActionVerbsStatics_6(factory("Windows.ApplicationModel.Appointments.AppointmentsProvider.AppointmentsProviderLaunchActionVerbs", guidOf(0x36dbba28u, 0x9e2eu, 0x49c6u, 0x8ef73ab7a5dcc8b8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val replaceAppointment: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentsProviderLaunchActionVerbsStatics_7(factory("Windows.ApplicationModel.Appointments.AppointmentsProvider.AppointmentsProviderLaunchActionVerbs", guidOf(0x36dbba28u, 0x9e2eu, 0x49c6u, 0x8ef73ab7a5dcc8b8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val removeAppointment: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentsProviderLaunchActionVerbsStatics_8(factory("Windows.ApplicationModel.Appointments.AppointmentsProvider.AppointmentsProviderLaunchActionVerbs", guidOf(0x36dbba28u, 0x9e2eu, 0x49c6u, 0x8ef73ab7a5dcc8b8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val showTimeFrame: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentsProviderLaunchActionVerbsStatics_9(factory("Windows.ApplicationModel.Appointments.AppointmentsProvider.AppointmentsProviderLaunchActionVerbs", guidOf(0x36dbba28u, 0x9e2eu, 0x49c6u, 0x8ef73ab7a5dcc8b8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val showAppointmentDetails: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppointmentsProviderLaunchActionVerbsStatics2_6(factory("Windows.ApplicationModel.Appointments.AppointmentsProvider.AppointmentsProviderLaunchActionVerbs", guidOf(0xef9049a4u, 0xaf21u, 0x473cu, 0x88dc76cd89f60ca5uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIRemoveAppointmentOperation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

private fun abiIReference_1_6_948(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_948(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIRemoveAppointmentOperation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoveAppointmentOperation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoveAppointmentOperation_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRemoveAppointmentOperation_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRemoveAppointmentOperation_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoveAppointmentOperation_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class RemoveAppointmentOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val appointmentId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoveAppointmentOperation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val instanceStartDate: windows.applicationmodel.appointments.appointmentsprovider.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoveAppointmentOperation_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.appointmentsprovider.IReference_DateTime(it) }
    }
    val sourcePackageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoveAppointmentOperation_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun reportCompleted(): Unit = memScoped {
        checkHresult(abiIRemoveAppointmentOperation_9(ptr))
        Unit
    }
    fun reportCanceled(): Unit = memScoped {
        checkHresult(abiIRemoveAppointmentOperation_10(ptr))
        Unit
    }
    fun reportError(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIRemoveAppointmentOperation_11(ptr, h0))
        Unit
    }
    fun dismissUI(): Unit = memScoped {
        checkHresult(abiIRemoveAppointmentOperation_12(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8b66abau, 0xfe33u, 0x46cdu, 0xa50ca8ffb3260537uL)
    }
}

private fun abiIReplaceAppointmentOperation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReplaceAppointmentOperation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReplaceAppointmentOperation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReplaceAppointmentOperation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReplaceAppointmentOperation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReplaceAppointmentOperation_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIReplaceAppointmentOperation_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReplaceAppointmentOperation_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class ReplaceAppointmentOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val appointmentId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIReplaceAppointmentOperation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val appointmentInformation: windows.applicationmodel.appointments.Appointment? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIReplaceAppointmentOperation_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.Appointment(it) }
    }
    val instanceStartDate: windows.applicationmodel.appointments.appointmentsprovider.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIReplaceAppointmentOperation_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.appointmentsprovider.IReference_DateTime(it) }
    }
    val sourcePackageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIReplaceAppointmentOperation_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun reportCompleted(itemId: String): Unit = memScoped {
        val h0 = hstringOf(itemId)
        checkHresult(abiIReplaceAppointmentOperation_10(ptr, h0))
        Unit
    }
    fun reportCanceled(): Unit = memScoped {
        checkHresult(abiIReplaceAppointmentOperation_11(ptr))
        Unit
    }
    fun reportError(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIReplaceAppointmentOperation_12(ptr, h0))
        Unit
    }
    fun dismissUI(): Unit = memScoped {
        checkHresult(abiIReplaceAppointmentOperation_13(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4903d9bu, 0x9e61u, 0x4de2u, 0xa7322687c07d1de8uL)
    }
}

